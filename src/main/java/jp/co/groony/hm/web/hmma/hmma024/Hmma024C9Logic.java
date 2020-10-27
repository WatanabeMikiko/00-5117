/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.SalesTicketsImportDataTransitionDao;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.SalesTicketsImportDataTransitionDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.util.StringUtil;


/**
 * 販売済みチャージチケットインポート ロジック
 *
 * @author ikemoto
 *
 */
public class Hmma024C9Logic extends Hmma024Logic {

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
	 * データ移行管理DAO
	 */
	public transient SalesTicketsImportDataTransitionDao salesTicketsImportDataTransitionDao;


/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * データインポート設定
	 */
	public void importReceivable(final Hmma024C9Page page) throws IOException {

		String retFilePath =
			this.getImportResultFilePath(page.getHansokuUserDto().getCompanyCd(), null);
		GrFile.del(retFilePath);

		// 会社コード
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String haUserId = page.getHansokuUserDto().getHaUserId();

		// データ管理テーブルの登録・更新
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

		// データインポートタスクの登録
		this.hmDynamicTaskLogic.registNonDelayDTask(
				"hmma024C9",
				companyCd,
				"販売済チャージチケットインポート",
				dtParamList,
				page.getHansokuUserDto().getHaUserId());

		// データインポートステータスの更新(処理待ち)
		this.salesTicketsImportDataTransitionDao.updateImportStatus(
				companyCd,
				HmConst.IMPORT_STATUS_INPECTED,
				page.getHansokuUserDto().getHaUserId(), HmConst.GDS_TICKET_KBN_CHARGE_TICKET);
		// データインポート処理パーセント設定
		this.salesTicketsImportDataTransitionDao.updateImportPercent(
				companyCd,
				0,
				page.getHansokuUserDto().getHaUserId(), HmConst.GDS_TICKET_KBN_CHARGE_TICKET);

		return;
	}

	/**
	 * インポート処理結果ファイルパスの取得
	 * @param companyCd
	 * @param fileName
	 * @throws IOException
	 */
	private String getImportResultFilePath(final Integer companyCd, final String fileName) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.SALES_CHARGE_TICKETS_KANRI_FOLDER_NAME +
			File.separator +
			HmConst.IMPORT_DATA_FOLDER_NAME;
		if (StringUtil.isNotEmpty(fileName)) ret += File.separator + HmConst.RESULT_TXT_PATH;

		return ret;
	}


	/**
	 * データ管理テーブルの更新、レコードがなかった場合は登録
	 * @param page
	 */
	private void hirePurchaseImportDataTransition(final Hmma024C9Page page) {
		//売上データ管理TBLの更新
		SalesTicketsImportDataTransitionDto salesTicketsImportDataTransitionDto =
			this.salesTicketsImportDataTransitionDao.selectById(page.getHansokuUserDto().getCompanyCd(), HmConst.GDS_TICKET_KBN_CHARGE_TICKET);
		if(null == salesTicketsImportDataTransitionDto){
			//はじめてのデータ移行処理の場合は登録
			salesTicketsImportDataTransitionDto = new SalesTicketsImportDataTransitionDto();
			salesTicketsImportDataTransitionDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			salesTicketsImportDataTransitionDto.setTdtTicketsKbn(HmConst.GDS_TICKET_KBN_CHARGE_TICKET);
			salesTicketsImportDataTransitionDto.setTdtImportStatus(HmConst.IMPORT_STATUS_INPECTED);	//処理待ち
			salesTicketsImportDataTransitionDto.setTdtImportDatetime(null);
			salesTicketsImportDataTransitionDto.setTdtImportAllcnt(0);
			salesTicketsImportDataTransitionDto.setTdtImportCnt(0);
			salesTicketsImportDataTransitionDto.setTdtImportErrcnt(0);
			salesTicketsImportDataTransitionDto.setTdtImportPercent(0);
			salesTicketsImportDataTransitionDto.setTdtImportFile(GrFile.getFileName(page.uploadedReceivableFile.getName()));
			salesTicketsImportDataTransitionDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			salesTicketsImportDataTransitionDto.setRegDate(GrDate.getSysTimestamp());
			salesTicketsImportDataTransitionDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			salesTicketsImportDataTransitionDto.setTimestamp(GrDate.getSysTimestamp());
			this.salesTicketsImportDataTransitionDao.insert(salesTicketsImportDataTransitionDto);
		}else{
			//更新
			salesTicketsImportDataTransitionDto.setTdtImportStatus(HmConst.IMPORT_STATUS_INPECTED);	//処理待ち
			salesTicketsImportDataTransitionDto.setTdtImportDatetime(null);
			salesTicketsImportDataTransitionDto.setTdtImportAllcnt(0);
			salesTicketsImportDataTransitionDto.setTdtImportCnt(0);
			salesTicketsImportDataTransitionDto.setTdtImportErrcnt(0);
			salesTicketsImportDataTransitionDto.setTdtImportPercent(0);
			salesTicketsImportDataTransitionDto.setTdtImportFile(GrFile.getFileName(page.uploadedReceivableFile.getName()));
			salesTicketsImportDataTransitionDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			//ticketsImportDataTransitionDto.setTimestamp(GrDate.getSysTimestamp());
			this.salesTicketsImportDataTransitionDao.update(salesTicketsImportDataTransitionDto);
		}
	}

	/**
	 * 項目との関連付け文字列を返す
	 * @param colOrderList
	 * @return
	 */
	private String getRefData( final Hmma024C9Page page ) {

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

	/**
	 * インポート情報移行管理情報取得
	 * @param companyCd
	 * @throws IOException
	 */
	public SalesTicketsImportDataTransitionDto selectTicketsImportDataTransitionDto(final Integer companyCd) throws IOException {

		SalesTicketsImportDataTransitionDto salesTicketsImportDataTransitionDto = this.salesTicketsImportDataTransitionDao.selectById(companyCd, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);

		if(null == salesTicketsImportDataTransitionDto) salesTicketsImportDataTransitionDto= new SalesTicketsImportDataTransitionDto();

		// インポート処理結果ファイルの内容を設定
		String impRet = GrFile.readTextFile(this.getImportResultFilePath(companyCd, HmConst.RESULT_TXT_PATH), "UTF-8", true, 1000);
		salesTicketsImportDataTransitionDto.setTdtImportResult(impRet);

		return salesTicketsImportDataTransitionDto;
	}
}