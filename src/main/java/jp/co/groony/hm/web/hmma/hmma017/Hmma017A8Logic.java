/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dao.HirePurchaseDetailsDao;
import jp.co.groony.hm.dao.HirePurchaseImportDetailsDao;
import jp.co.groony.hm.dao.HirePurchaseSearchKey;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.ReceivableDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 売掛管理 - 売掛入金一覧
 * @author css m.fujiwara
 * @since 2014.06.16
 *
 */
public class Hmma017A8Logic extends Hmma017Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 分割払 DAO
	 */
	public HirePurchaseDao hirePurchaseDao;

	/**
	 * POS管理（会社単位）DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 売掛金支払履歴 DAO
	 */
	public HirePurchaseDetailsDao hirePurchaseDetailsDao;

	/**
	 * インポート売掛金支払履歴DAO
	 */
	public HirePurchaseImportDetailsDao hirePurchaseImportantDetailsDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 一時テーブル作成
	 *  getHirePurchaseCnt,selectAcountsReceivableList,selectReceiptsTotal前に使う
	 * @param companyCd
	 */
	public void createTempTable(Integer companyCd){

		this.hirePurchaseDao.createSalReturnTemp(companyCd);
		this.hirePurchaseDao.createSalReturnTempPkey();
		this.hirePurchaseDao.createCourseCancelTemp(companyCd);
		this.hirePurchaseDao.createCourseCancelTempPkey();
		this.hirePurchaseDao.createChargeCancelTemp(companyCd);
		this.hirePurchaseDao.createChargeCancelTempPkey();

	}

	/**
	 * 一時テーブル削除
	 */
	public void deleteTempTable(){

		this.hirePurchaseDao.deleteSalReturnTemp();
		this.hirePurchaseDao.deleteCourseCancelTemp();
		this.hirePurchaseDao.deleteChargeCancelTemp();

	}

	/**
	 * 売掛入金一覧の数を取得
	 * @param hirePurchaseSKey
	 * @return int
	 */
	public int getHirePurchaseCnt(HirePurchaseSearchKey hirePurchaseSKey){

		Integer cnt = hirePurchaseDao.selectAccountsReceivableListCount(
				hirePurchaseSKey.getSchCompanyCd(),
				hirePurchaseSKey.getSchReceivableDateFrom(),
				hirePurchaseSKey.getSchReceivableDateTo(),
				hirePurchaseSKey.getSchOfficeCd(),
				hirePurchaseSKey.getSchKyaName(),
				hirePurchaseSKey.getSchSalesTantouCd(),
				hirePurchaseSKey.getSchRegTantouCd(),
				hirePurchaseSKey.getSchKyaKashira(),
				hirePurchaseSKey.getSchGoodsId(),
				hirePurchaseSKey.getSchPaidDateFrom(),
				hirePurchaseSKey.getSchPaidDateTo(),
				hirePurchaseSKey.isSchReturnExclude(),
				hirePurchaseSKey.isSchCancelExclude(),
				hirePurchaseSKey.getHaUserId(),
				hirePurchaseSKey.isLimitedDisplayKokyaku1()
				);
		return cnt;
	}

	/**
	 * 売掛入金一覧のデータを取得（ページ単位）
	 * @param hirePurchaseSKey
	 * @param dcf
	 * @param dct
	 * @return
	 */
	public List<ReceivableDto> selectAcountsReceivableList(
			HirePurchaseSearchKey hirePurchaseSKey,
			int dcf,
			int dct
		) {

			List<ReceivableDto> recDto = hirePurchaseDao.selectAccountsReceivableList(
					hirePurchaseSKey.getSchCompanyCd(),
					hirePurchaseSKey.getSchReceivableDateFrom(),
					hirePurchaseSKey.getSchReceivableDateTo(),
					hirePurchaseSKey.getSchOfficeCd(),
					hirePurchaseSKey.getSchKyaName(),
					hirePurchaseSKey.getSchSalesTantouCd(),
					hirePurchaseSKey.getSchRegTantouCd(),
					hirePurchaseSKey.getSchKyaKashira(),
					hirePurchaseSKey.getSchGoodsId(),
					hirePurchaseSKey.getSchPaidDateFrom(),
					hirePurchaseSKey.getSchPaidDateTo(),
					hirePurchaseSKey.isSchReturnExclude(),
					hirePurchaseSKey.isSchCancelExclude(),
					hirePurchaseSKey.isSchDummyExclude(),
					hirePurchaseSKey.getHaUserId(),
					hirePurchaseSKey.isLimitedDisplayKokyaku1(),
					dcf,
					dct
			);

			return recDto;

	}

	/**
	 * 顧客情報を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public Integer getKyaNameByKyaNo(Integer companyCd, String kaiinNo){

		Integer ret = 0;
		ret = this.hirePurchaseDao.getKokyakuCdByKaiinNo(companyCd, kaiinNo);
		return ret;
	}

	/**
	 * エクスポートするCSVデータ作成
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param receivableItems 売掛入金データ
	 * @throws IOException
	 */
	public void createExportFile(String tmpFolder, List<ReceivableDto> receivableItems) throws IOException {

		CSVWriter csvWriter = null;
		try{
			// ファイル削除
			String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
			String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
			GrFile.del(filename);

			// ディレクトリの作成
			GrFile.makeDirectory(dir);

			// エクスポートCSVファイルライターの生成
			csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

			// タイトルデータ
			List<String> titleLine = new ArrayList<String>();
			// タイトル
			titleLine.add( "売掛発生店舗" );
			titleLine.add( "会員番号" );
			titleLine.add( "顧客名" );
			titleLine.add( "商品コード" );
			titleLine.add( "商品名" );
			titleLine.add( "金額" );
			titleLine.add( "返品／解約" );
			titleLine.add( "数量" );
			titleLine.add( "合計金額" );
			titleLine.add( "頭金" );
			titleLine.add( "入金日" );
			titleLine.add( "売掛金入金" );
			titleLine.add( "売掛金残高" );
			titleLine.add( "前回入金日" );
			titleLine.add( "レジ担当者" );
			titleLine.add( "施術担当者" );

			// 明細データ
			List<String>  oneLineData = new ArrayList<String>();

			int cnt = 0;
			for( ReceivableDto srcDto : receivableItems ) {

				if(0 == cnt) {
					// タイトル出力
					csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );
					titleLine.clear();
				}

				// 1.店舗
				oneLineData.add( srcDto.getOfName() );
				// 2.会員番号
				oneLineData.add( srcDto.getKaiinNo() );
				// 3.顧客名
				oneLineData.add( srcDto.getKyaName() );
				// 4.商品コード
				oneLineData.add( srcDto.getGoodsId() );
				// 5.商品名
				oneLineData.add( srcDto.getGoodsName() );
				// 6.金額
				oneLineData.add( String.valueOf(srcDto.getGoodsPrice()) );
				// 6.5 .返品／解約
				String retcan;
				if(srcDto.isReturnFlag()){
					retcan = "返品";
				}else if(srcDto.isCourseCancelFlag() || srcDto.isChargeCancelFlag()){
					retcan = "解約";
				}else{
					retcan = "";
				}
				oneLineData.add( retcan );
				// 7.数量
				oneLineData.add( String.valueOf(srcDto.getAmount()) );
				// 8.合計金額
				oneLineData.add( String.valueOf(srcDto.getTotal()) );
				// 10.頭金
				oneLineData.add( String.valueOf(srcDto.getHandsel()) );
				// 9.支払日
				oneLineData.add( GrDate.dateToStr(srcDto.getReceivableDate(), "yyyy/MM/dd") );
				// 11.売掛金入金
				oneLineData.add( String.valueOf(srcDto.getReceipts()) );
				// 12.当日売掛金残高
				oneLineData.add( String.valueOf(srcDto.getReceivable()) );
				// 13.前回売掛金入金日
				oneLineData.add( GrDate.dateToStr(srcDto.getReceivableLastUpdate(), "yyyy/MM/dd") );
				// 14.レジ担当者
				oneLineData.add( srcDto.getHaUserName() );
				// 15.施術担当者
				oneLineData.add( srcDto.getSalHaUserName() );

				// 明細出力
				csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
				oneLineData.clear();

				cnt++;
			}
		}catch(Exception e){

		}finally{
			if( null != csvWriter ) {
				csvWriter.close();	//エクスポートCSVファイルのクローズ
				csvWriter = null;
			}
		}
	}

	/**
	 * クレジットカード消込使用状態取得
	 * @param companyCd  会社コード
	 * @return
	 */
	public boolean getCardReconciliationUse(Integer companyCd) {
		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);
		if (posSystemManageCompanyDto != null && posSystemManageCompanyDto.getCardReconciliationFlag() != null) {
			return posSystemManageCompanyDto.getCardReconciliationFlag();
		} else {
			return false;
		}
	}


	/**
	 * 売掛金入金合計取得
	 * @param hirePurchaseSKey
	 * @return
	 */
	public Long getReceiptsTotal(HirePurchaseSearchKey hirePurchaseSKey){

		Long receiptsTotal = hirePurchaseDao.selectReceiptsTotal(
				hirePurchaseSKey.getSchCompanyCd(),
				hirePurchaseSKey.getSchReceivableDateFrom(),
				hirePurchaseSKey.getSchReceivableDateTo(),
				hirePurchaseSKey.getSchOfficeCd(),
				hirePurchaseSKey.getSchKyaName(),
				hirePurchaseSKey.getSchSalesTantouCd(),
				hirePurchaseSKey.getSchRegTantouCd(),
				hirePurchaseSKey.getSchKyaKashira(),
				hirePurchaseSKey.getSchGoodsId(),
				hirePurchaseSKey.getSchPaidDateFrom(),
				hirePurchaseSKey.getSchPaidDateTo()
		);

		return receiptsTotal;
	}

	/**
	 * ダミー入金フラグ保存
	 * @param
	 * @return
	 */
	public void dummyFlagPaymentSave(List<ReceivableDto>receivableItems, String haUserId) {

		List<ReceivableDto> receivableDtoList = receivableItems;

		for(ReceivableDto receivableData : receivableDtoList) {
			if(receivableData.isSelectFlag()) {
				if(receivableData.getSalesNo() != 0) {
					//売掛金支払履歴
					hirePurchaseDetailsDao.updateDummyFlagPayment(receivableData.getCompanyCd(),receivableData.getOfficeCd(),receivableData.getTermId(),receivableData.getSalesNo(),receivableData.getSalesDetailsNo(),receivableData.getHpRoundNo(),!receivableData.isDummyPaymentFlag(),haUserId);
				} else if(receivableData.getHirePurchaseImportNo() != 0) {
					//インポート売掛金支払履歴
					hirePurchaseImportantDetailsDao.updateDummyFlagPayment(receivableData.getCompanyCd(),receivableData.getOfficeCd(),receivableData.getHirePurchaseImportNo(), receivableData.getHpRoundNo(),!receivableData.isDummyPaymentFlag(),haUserId);
				}
			}
		}
	}

}
