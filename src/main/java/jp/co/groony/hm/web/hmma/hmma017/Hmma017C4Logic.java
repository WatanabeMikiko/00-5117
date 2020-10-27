/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.HirePurchaseImportDataTransitionDao;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.HirePurchaseImportDataTransitionDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.logic.HmHirePurchaseImportDataLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 売掛金データインポート ロジック
 *
 * @author k.watabe
 *
 */
public class Hmma017C4Logic extends Hmma017Logic {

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
	 * 売掛金データ移行管理DAO
	 */
	public transient HirePurchaseImportDataTransitionDao hirePurchaseImportDataTransitionDao;

	/**
	 * 売掛金インポート情報共通ロジック
	 */
	public transient HmHirePurchaseImportDataLogic hmHirePurchaseImportDataLogic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 売掛金データインポート設定
	 */
	public void importReceivable(final Hmma017C4Page page) throws IOException {

		String retFilePath =
			hmHirePurchaseImportDataLogic.getImportResultFilePath(page.getHansokuUserDto().getCompanyCd(), null);
		GrFile.del(retFilePath);

		// 会社コード
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String haUserId = page.getHansokuUserDto().getHaUserId();

		// 売上データ管理テーブルの登録・更新
		hirePurchaseImportDataTransition(page);

		// タスクに渡すパラメータ
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(companyCd.toString());										// 会社コード
		dtParamList.add(haUserId);													// 販促ユーザID
		dtParamList.add(GrFile.getFileName(page.uploadedReceivableFile.getName()));	// アップロードファイル名
		dtParamList.add(page.encode);												// エンコード
		dtParamList.add(null);														// インポートタイプ
		dtParamList.add(GrDate.getSysTimestamp().toString());						// インポート指示日時
		dtParamList.add(getRefData(page));											// 項目の関連付け

		// 売掛金データインポートタスクの登録
		this.hmDynamicTaskLogic.registNonDelayDTask(
				"hmma017C4",
				companyCd,
				"売掛金インポート",
				dtParamList,
				page.getHansokuUserDto().getHaUserId());

		// 売掛金データインポートステータスの更新(処理待ち)
		this.hirePurchaseImportDataTransitionDao.updateImportStatus(
				companyCd,
				HmConst.IMPORT_STATUS_INPECTED,
				page.getHansokuUserDto().getHaUserId());
		// 売掛金データインポート処理パーセント設定
		this.hirePurchaseImportDataTransitionDao.updateImportPercent(
				companyCd,
				0,
				page.getHansokuUserDto().getHaUserId());

		return;
	}

	/**
	 * 売上データ管理テーブルの更新、レコードがなかった場合は登録
	 * @param page
	 */
	private void hirePurchaseImportDataTransition(final Hmma017C4Page page) {
		//売上データ管理TBLの更新
		HirePurchaseImportDataTransitionDto hidDto =
			this.hirePurchaseImportDataTransitionDao.selectById(page.getHansokuUserDto().getCompanyCd());
		if(null == hidDto){
			//はじめてのデータ移行処理の場合は登録
			hidDto = new HirePurchaseImportDataTransitionDto();
			hidDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			hidDto.setHdtImportStatus(HmConst.IMPORT_STATUS_INPECTED);	//処理待ち
			hidDto.setHdtImportDatetime(null);
			hidDto.setHdtImportAllcnt(0);
			hidDto.setHdtImportCnt(0);
			hidDto.setHdtImportErrcnt(0);
			hidDto.setHdtImportPercent(0);
			hidDto.setHdtImportFile(GrFile.getFileName(page.uploadedReceivableFile.getName()));
			hidDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			hidDto.setRegDate(GrDate.getSysTimestamp());
			hidDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			hidDto.setUpdDate(GrDate.getSysTimestamp());
			this.hirePurchaseImportDataTransitionDao.insert(hidDto);
		}else{
			//更新
			hidDto.setHdtImportStatus(HmConst.IMPORT_STATUS_INPECTED);	//処理待ち
			hidDto.setHdtImportDatetime(null);
			hidDto.setHdtImportAllcnt(0);
			hidDto.setHdtImportCnt(0);
			hidDto.setHdtImportErrcnt(0);
			hidDto.setHdtImportPercent(0);
			hidDto.setHdtImportFile(GrFile.getFileName(page.uploadedReceivableFile.getName()));
			hidDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			hidDto.setUpdDate(GrDate.getSysTimestamp());
			this.hirePurchaseImportDataTransitionDao.update(hidDto);
		}
	}

	/**
	 * 売掛金項目との関連付け文字列を返す
	 * @param colOrderList
	 * @return
	 */
	private String getRefData( final Hmma017C4Page page ) {

		String buf = "";
		//引数で受け取った配列は画面に表示されている項目に対しての並び順なので
		//これを汎用マスタに登録されている全項目に対する並び順に変える
		int selIdx = 0;
        for(HanyouMastDto hDto : (List<HanyouMastDto>) page.receivableColumnItems){
        	if (hDto.isDelflg()) {
        		if (page.colReceivableOrderList[selIdx] != null) {
        			buf += page.colReceivableOrderList[selIdx].toString() + ",";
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