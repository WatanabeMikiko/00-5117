/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.SalesDataTransitionDao;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.SalesDataTransitionDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 顧客データインポート ロジック
 * 
 * @author ootsubo
 * 
 */
public class Hmma0178CLogic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/
	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;
	/**
	 * 売上データ移行管理TBL DAO
	 */
	public SalesDataTransitionDao salesDataTransitionDao;
	
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	
	/**
	 * 売上データインポート設定
	 */
	public void importSales( final Hmma0178CPage page ) throws IOException {
		
		// 会社コード
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String haUserId = page.getHansokuUserDto().getHaUserId();
		
		// タスクに渡すパラメータ
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add( companyCd.toString() );								// 会社コード
		dtParamList.add( haUserId );											// 販促ユーザID
		dtParamList.add( GrFile.getFileName( page.uploadedSalesFile.getName() ) );	// アップロードファイル名
		dtParamList.add( GrFile.getFileName( page.uploadedDetailFile.getName() ) );	// アップロードファイル名
		dtParamList.add( page.encode );											// エンコード
		dtParamList.add( page.importType );										// インポートタイプ
		dtParamList.add( GrDate.getSysTimestamp().toString() );					// インポート指示日時
		dtParamList.add( getRefSalesData(page));								// 売上項目の関連付け
		dtParamList.add( getRefDetailData(page));								// 売上明細項目の関連付け

		// 売上データ管理テーブルの登録・更新
		salesDataTransition(page);
		
		// 売上データインポートタスクの登録
		this.hmDynamicTaskLogic.registNonDelayDTask(
				"hmma01793", 
				companyCd,
				"売上インポート", 
				dtParamList, 
				page.getHansokuUserDto().getHaUserId());
		
		// 売上データインポートステータスの更新(処理待ち)
		this.companyDao.updateImportStatus(
				companyCd, 
				HmConst.IMPORT_STATUS_INPECTED, 
				page.getHansokuUserDto().getHaUserId());
		// 売上データインポート処理パーセント設定
		this.companyDao.updateImpPercent(
				companyCd, 
				0, 
				page.getHansokuUserDto().getHaUserId(),
				null );
		
		return;
	}

	/**
	 * 売上データ管理テーブルの更新、レコードがなかった場合は登録
	 * @param page
	 */
	private void salesDataTransition(final Hmma0178CPage page) {
		//売上データ管理TBLの更新
		SalesDataTransitionDto sdtDto = this.salesDataTransitionDao.selectById(page.getHansokuUserDto().getCompanyCd()); 
		if(null == sdtDto){
			//はじめてのデータ移行処理の場合は登録
			sdtDto = new SalesDataTransitionDto();
			sdtDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			sdtDto.setSdtImportStatus(HmConst.SALES_IMPEXP_STS_INDICATE);	//処理指示
			
			sdtDto.setSdtImportDatetime(null);
			sdtDto.setSdtImportAllcnt(0);
			sdtDto.setSdtImportCnt(0);
			sdtDto.setSdtImportErrcnt(0);
			sdtDto.setSdtImportPercent(0);
			sdtDto.setSdtImportFile(GrFile.getFileName(page.uploadedSalesFile.getName()));
			sdtDto.setSdtImportDetailFile(GrFile.getFileName(page.uploadedDetailFile.getName()));
			sdtDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			sdtDto.setRegDate(GrDate.getSysTimestamp());
			sdtDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			sdtDto.setUpdDate(GrDate.getSysTimestamp());
			this.salesDataTransitionDao.insert(sdtDto);
		}else{
			//更新
			sdtDto.setSdtImportStatus(HmConst.SALES_IMPEXP_STS_INDICATE);	//処理指示
			sdtDto.setSdtImportDatetime(null);
			sdtDto.setSdtImportAllcnt(0);
			sdtDto.setSdtImportCnt(0);
			sdtDto.setSdtImportErrcnt(0);
			sdtDto.setSdtImportPercent(0);
			sdtDto.setSdtImportFile(GrFile.getFileName(page.uploadedSalesFile.getName()));
			sdtDto.setSdtImportDetailFile(GrFile.getFileName(page.uploadedDetailFile.getName()));
			sdtDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			sdtDto.setUpdDate(GrDate.getSysTimestamp());
			this.salesDataTransitionDao.update(sdtDto);
		}			
	}
	
	/**
	 * 売上項目との関連付け文字列を返す
	 * @param colOrderList
	 * @return
	 */
	private String getRefSalesData( final Hmma0178CPage page ) {
		
		String buf = "";
		//引数で受け取った配列は画面に表示されている項目に対しての並び順なので
		//これを汎用マスタに登録されている全項目に対する並び順に変える
		int selIdx = 0;
        for(HanyouMastDto hDto : (List<HanyouMastDto>) page.salesColumnItems){
        	if (hDto.isDelflg()) {
        		if (page.colSalesOrderList[selIdx] != null) {
        			buf += page.colSalesOrderList[selIdx].toString() + ",";
        		} else {
        			buf += ",";
        		}
        		selIdx++; 		
        	} else {
        		buf += ",";
        	}
        }
        
        //後の処理で文字列を,でsplitすると空白のカラムが無視されるので最後に適当な文字を入れる
        buf += "#";
        
		return buf;
	}

	/**
	 * 売上明細項目との関連付け文字列を返す
	 * @param colOrderList
	 * @return
	 */
	private String getRefDetailData( final Hmma0178CPage page ) {
		
		String buf = "";
		//引数で受け取った配列は画面に表示されている項目に対しての並び順なので
		//これを汎用マスタに登録されている全項目に対する並び順に変える
		int selIdx = 0;
        for(HanyouMastDto hDto : (List<HanyouMastDto>) page.salesDetailColumnItems){
        	if (hDto.isDelflg()) {
        		if (page.colDetailOrderList[selIdx] != null) {
        			buf += page.colDetailOrderList[selIdx].toString() + ",";
        		} else {
        			buf += ",";
        		}
        		selIdx++; 		
        	} else {
        		buf += ",";
        	}
        }
        
        //後の処理で文字列を,でsplitすると空白のカラムが無視されるので最後に適当な文字を入れる
        buf += "#";
        
		return buf;
	}

}
