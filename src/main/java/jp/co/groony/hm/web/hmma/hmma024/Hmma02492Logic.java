/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDataTransitionDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.GoodsDataTransitionDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;



/**
 * 商品インポート　ロジック
 * @author ootsubo
 *
 */
public class Hmma02492Logic extends Hmma024Logic {
	
/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/
	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	
	/**
	 * 商品情報インポートタスク機能ID
	 */
	public static final String DTASK_GOODS_IMPORT_FID = "hmma02490";
	
	/**
	 * 商品インポートタスク情報テーブルDAO
	 */
	public transient GoodsDataTransitionDao goodsDataTransitionDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 商品データインポート設定
	 */
	public void importGoods( final Hmma02492Page page ) throws IOException {
		
		// 会社コード
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		
		// タスクに渡すパラメータ
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add( companyCd.toString() );								// 会社コード
		HanyouMastDto hanyouMastDto = this.hanyouMastDao.selectById( HmConst.HCD_GOODS_IMPORT_CHARSET, page.encode );
		dtParamList.add( hanyouMastDto.getItemName() );											// エンコード
		dtParamList.add( page.importType );										// インポートタイプ
		dtParamList.add( page.schTenpoGroup );									// 店舗グループNO
		dtParamList.add( GrFile.getFileName( page.uploadedFile.getName() ) );	// アップロードファイル名
		dtParamList.add( GrDate.getSysTimestamp().toString() );					// インポート指示日時
		dtParamList.add( getRefData(page));										// 項目の関連付け

		// 商品データインポートタスクの登録
		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_GOODS_IMPORT_FID, 
				companyCd,
				"商品インポート",
				dtParamList,
				page.getHansokuUserDto().getHaUserId() );
		
		//商品情報移行管理TBLの更新
		GoodsDataTransitionDto gdtDto = this.goodsDataTransitionDao.selectById(page.getHansokuUserDto().getCompanyCd()); 
		if(null == gdtDto){
			//はじめてのデータ移行処理の場合は登録
			gdtDto = new GoodsDataTransitionDto();
			gdtDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			gdtDto.setGdtImportStatus(HmConst.GOODS_IMPEXP_STS_INDICATE);	//処理指示
			gdtDto.setGdtImportDatetime(null);
			gdtDto.setGdtImportAllcnt(0);
			gdtDto.setGdtImportCnt(0);
			gdtDto.setGdtImportErrcnt(0);
			gdtDto.setGdtImportPercent(0);
			gdtDto.setGdtImportFile(GrFile.getFileName(page.uploadedFile.getName()));
			gdtDto.setSysInfo(
    				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
			this.goodsDataTransitionDao.insert(gdtDto);
		}else{
			//更新
			gdtDto.setGdtImportStatus(HmConst.GOODS_IMPEXP_STS_INDICATE);	//処理指示
			gdtDto.setGdtImportDatetime(null);
			gdtDto.setGdtImportAllcnt(0);
			gdtDto.setGdtImportCnt(0);
			gdtDto.setGdtImportErrcnt(0);
			gdtDto.setGdtImportPercent(0);
			gdtDto.setGdtImportFile(GrFile.getFileName(page.uploadedFile.getName()));
			gdtDto.setSysInfo(
					gdtDto.getRegUser(), gdtDto.getRegDate(), page.getHansokuUserDto().getHaUserId(), gdtDto.getTimestamp());
			this.goodsDataTransitionDao.update(gdtDto);
		}
		
		return;
	}
	
	/**
	 * 顧客項目との関連付け文字列を返す
	 * @param colOrderList
	 * @return
	 */
	private String getRefData( final Hmma02492Page page ) {
		
		String buf = "";
		//引数で受け取った配列は画面に表示されている項目に対しての並び順なので
		//これを汎用マスタに登録されている全項目に対する並び順に変える
		int selIdx = 0;
        for(HanyouMastDto hDto : (List<HanyouMastDto>) page.goodsColumnItems){
        	if (hDto.isDelflg()) {
        		if (page.colOrderList[selIdx] != null) {
        			buf += page.colOrderList[selIdx].toString() + ",";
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
