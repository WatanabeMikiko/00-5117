/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.dto.TicketPaymentDetailsDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * 販売済チャージチケット一覧
 * @author ikemoto
 *
 */
public class Hmma02486Logic extends Hmma024Logic {

	/**
	 * 販売済チャージチケットTBL DAO
	 */
	public SalesChargeTicketsDao salesChargeTicketsDao;

	/**
	 * 顧客ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

	/**
	 * 商品ロジック
	 */
	public transient GoodsLogic goodsLogic;

	/**
	 * 店舗TBL DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 会社に紐付く店舗をすべて取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getSchOfficeList(Integer companyCd, String haUserId, boolean isLimitedDisplayKokyaku1) {

		List<OfficeDto> OfficeDtoList = null;
		if (isLimitedDisplayKokyaku1) {
			OfficeDtoList = officeDao.selectByUserId2(companyCd, haUserId);
		} else {
			OfficeDtoList = officeDao.selectByCompanyCd(companyCd);
		}

		if (OfficeDtoList == null) {
			return null;
		}
		List<FormListDto> list = new ArrayList<FormListDto>();
		for (OfficeDto officeDto : OfficeDtoList) {
			list.add(new FormListDto(officeDto.getOfNameDisp(), officeDto.getOfficeCd().toString()));
		}

		return list;
	}

	/**
	 * 全件数取得
	 * @return
	 */
	public int getChargeTicketsCnt(final Hmma02486Page page) {

		String regDateFr = null;
		if (page.schRegDateFr02486 != null && page.schRegDateFr02486 != null) {
			regDateFr = GrDate.timestampToStr(page.schRegDateFr02486, "yyyyMMdd");
		}

		String regDateTo = null;
		if (page.schRegDateTo02486 != null && page.schRegDateTo02486 != null) {
			regDateTo = GrDate.timestampToStr(page.schRegDateTo02486, "yyyyMMdd");
		}

		String cancelDateFr = null;
		if (page.schCancelDateFr02486 != null && page.schCancelDateFr02486 != null) {
			cancelDateFr = GrDate.timestampToStr(page.schCancelDateFr02486, "yyyyMMdd");
		}

		String cancelDateTo = null;
		if (page.schCancelDateTo02486 != null && page.schCancelDateTo02486 != null) {
			cancelDateTo = GrDate.timestampToStr(page.schCancelDateTo02486, "yyyyMMdd");
		}

		String kyaName = page.schKyaName02486;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}
		return this.salesChargeTicketsDao.selectCancelChargeTicketCnt(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02486, kyaName, page.schGoodsId02486, page.schTicketsName02486, page.schOfficeCd02486, page.schSalesGoodsTantouName02486 ,regDateFr ,regDateTo, cancelDateFr, cancelDateTo, page.getHansokuUserDto().getHaUserId(), page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd);

	}

	/**
	 * チケット一覧取得
	 * @param
	 * @return
	 */
	public List<SalesChargeTicketsDto> getChargeTicketsDtoList(final Hmma02486Page page){

		String regDateFr = null;
		if (page.schRegDateFr02486 != null && page.schRegDateFr02486 != null) {
			regDateFr = GrDate.timestampToStr(page.schRegDateFr02486, "yyyyMMdd");
		}

		String regDateTo = null;
		if (page.schRegDateTo02486 != null && page.schRegDateTo02486 != null) {
			regDateTo = GrDate.timestampToStr(page.schRegDateTo02486, "yyyyMMdd");
		}

		String cancelDateFr = null;
		if (page.schCancelDateFr02486 != null && page.schCancelDateFr02486 != null) {
			cancelDateFr = GrDate.timestampToStr(page.schCancelDateFr02486, "yyyyMMdd");
		}

		String cancelDateTo = null;
		if (page.schCancelDateTo02486 != null && page.schCancelDateTo02486 != null) {
			cancelDateTo = GrDate.timestampToStr(page.schCancelDateTo02486, "yyyyMMdd");
		}

		String kyaName = page.schKyaName02486;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}

		// 検索
		List<SalesChargeTicketsDto> result =
				this.salesChargeTicketsDao.selectCancelChargeTicket(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02486, kyaName, page.schGoodsId02486, page.schTicketsName02486, page.schOfficeCd02486, page.schSalesGoodsTantouName02486 ,regDateFr ,regDateTo, cancelDateFr, cancelDateTo, page.getHansokuUserDto().getHaUserId(), page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd,
				page.sortType02486,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));

		// 支払金種の内訳を設定
		setChargeTicketPaymentDetails(result);

		return result;
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author kakuta
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salesTechSellItems エクスポートするデータ
	 * @throws IOException
	 */
	public void createExportFile(String tmpFolder, final Hmma02486Page page ) throws IOException {

		// 検索条件に合致する全件を取得する
		final Integer ALL_ITEMS = 0;

		String regDateFr = null;
		if (page.schRegDateFr02486 != null && page.schRegDateFr02486 != null) {
			regDateFr = GrDate.timestampToStr(page.schRegDateFr02486, "yyyyMMdd");
		}

		String regDateTo = null;
		if (page.schRegDateTo02486 != null && page.schRegDateTo02486 != null) {
			regDateTo = GrDate.timestampToStr(page.schRegDateTo02486, "yyyyMMdd");
		}

		String cancelDateFr = null;
		if (page.schCancelDateFr02486 != null && page.schCancelDateFr02486 != null) {
			cancelDateFr = GrDate.timestampToStr(page.schCancelDateFr02486, "yyyyMMdd");
		}

		String cancelDateTo = null;
		if (page.schCancelDateTo02486 != null && page.schCancelDateTo02486 != null) {
			cancelDateTo = GrDate.timestampToStr(page.schCancelDateTo02486, "yyyyMMdd");
		}

		String kyaName = page.schKyaName02486;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}

		List<SalesChargeTicketsDto> cancelChargeTicketsExportItems = this.salesChargeTicketsDao.selectCancelChargeTicket(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02486, page.schKyaName02486, page.schGoodsId02486, page.schTicketsName02486, page.schOfficeCd02486, page.schSalesGoodsTantouName02486 ,regDateFr ,regDateTo, cancelDateFr, cancelDateTo, page.getHansokuUserDto().getHaUserId(), page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd,
				page.sortType02486,
				0,
				ALL_ITEMS);

		// 支払金種の内訳を設定
		// setChargeTicketPaymentDetails(cancelChargeTicketsExportItems);

		// 2018/6/19 変更
		// CSV出力ファイル内の金種全体をallPaymentsに格納
		List<TicketPaymentDetailsDto> allPayments = new ArrayList<TicketPaymentDetailsDto>();
		setChargeTicketPaymentDetails(cancelChargeTicketsExportItems, allPayments);

		// 2018/6/19 追加
		// 支払金種を右記の順でソート：paymentType,cardDispOrder,cardTypeCd
		// TicketPaymentDetailsDtoクラスのcompareTo指定
		Collections.sort(allPayments);

		// エクスポートファイルパスの作成
		//ファイル削除(exportdataを利用する)
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String dir = getExportResultDirectoryPath( companyCd ) + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add( "解約日" );
		ttmpLine.add( "購入店舗名" );
		ttmpLine.add( "担当者" );
		ttmpLine.add( "契約日" );
		ttmpLine.add( "商品コード" );
		ttmpLine.add( "チケットID" );
		ttmpLine.add( "チケット名" );
		ttmpLine.add( "会員番号" );
		ttmpLine.add( "顧客名" );
		ttmpLine.add( "購入金額累計" );

		// 2018/6/19 金種別に出力のためエクスポートごとの全金種出力
		// ttmpLine.add( "支払金種（内訳）" );
		for (TicketPaymentDetailsDto allPayment : allPayments) {
			ttmpLine.add( "支払金種（" + allPayment.getPaymentName() + "）");
		}

		ttmpLine.add( "利用可能金額累計" );
		ttmpLine.add( "利用可能金額" );
		ttmpLine.add( "購入金額残高" );
		ttmpLine.add( "売掛残" );
		ttmpLine.add( "解約金額" );
		ttmpLine.add( "解約料" );
		ttmpLine.add( "返金金額" );
		ttmpLine.add( "返金時売掛相殺分" );
		ttmpLine.add( "返品・取消日時" );

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SalesChargeTicketsDto salesChargeTicketsDto : cancelChargeTicketsExportItems ) {

			// CSVに出力する1行を作成（順番は画面表示に準拠する）
			tmpLine = new ArrayList<String>();	//1行

			// 1.解約日
			tmpLine.add( salesChargeTicketsDto.getCancelDateDisp() == null ? "-" : GrDate.dateToStr(salesChargeTicketsDto.getCancelDateDisp(), "yyyy/MM/dd") );

			// 2.購入店舗名
			tmpLine.add( GrStr.isBlank(salesChargeTicketsDto.getOfNameDisp() ) ? "-" : salesChargeTicketsDto.getOfNameDisp() );

			// 3.担当者
			tmpLine.add( GrStr.isBlank( salesChargeTicketsDto.getSalesGoodsTantouName() ) ? "-" : salesChargeTicketsDto.getSalesGoodsTantouName() );

			// 4.契約日
			tmpLine.add( GrDate.dateToStr(salesChargeTicketsDto.getMinChargeDate(), "yyyy/MM/dd") );

			// 5.商品コード
			tmpLine.add( this.getPublicGoodsCd(companyCd, salesChargeTicketsDto) );

			// 6.チケットＩＤ
			tmpLine.add( GrStr.isBlank( salesChargeTicketsDto.getTicketsNoRemarks() ) ? "-" : salesChargeTicketsDto.getTicketsNoRemarks() );

			// 7.チケット名
			tmpLine.add( salesChargeTicketsDto.getGoodsName() );

			// 8.会員番号
			tmpLine.add( this.getPublicKaiinNo(companyCd, salesChargeTicketsDto) );

			// 9.顧客名
			tmpLine.add( GrStr.isBlank( salesChargeTicketsDto.getKyaName() ) ? "[未登録]" : salesChargeTicketsDto.getKyaName() );

			// 10.購入金額累計
			tmpLine.add( String.valueOf( salesChargeTicketsDto.getTotalPurchasePrice() ) );

			// 支払金種（内訳）
			// 2018/6/19 変更 金種別に列出力変更（全金種を横１列に出力）
			// tmpLine.add( convertPaymentDetailsToStr(salesChargeTicketsDto.getPaymentDetailsItems()) );
			for (TicketPaymentDetailsDto allPayment : allPayments) {
				// tmpLine.add( "test支払金種（" + allPayment.getPaymentName() + "）");
				tmpLine.add( convertPaymentDetailsToStr(salesChargeTicketsDto.getPaymentDetailsItems(), allPayment) );
			}

			// 11.利用可能金額累計
			tmpLine.add( String.valueOf( salesChargeTicketsDto.getTotalAvailablePrice() ) );

			// 12.利用可能金額
			tmpLine.add( String.valueOf( salesChargeTicketsDto.getUseablePrice() ) );

			// 13.購入金額残高
			tmpLine.add( String.valueOf( salesChargeTicketsDto.getTotalPurchaseRestPrice() ) );

			// 14.売掛残
			tmpLine.add( String.valueOf( salesChargeTicketsDto.getReceivable() ) );

			// 15.解約金額
			tmpLine.add( String.valueOf( salesChargeTicketsDto.getCancelPrice() ) );

			// 16.解約料
			tmpLine.add( String.valueOf( salesChargeTicketsDto.getCancelPriceSum() ) );

			// 17.返金金額
			tmpLine.add( String.valueOf( salesChargeTicketsDto.getReturnPrice() ) );

			// 18.返金時売掛相殺分
			tmpLine.add( String.valueOf( salesChargeTicketsDto.getReturnOffset() ) );

			// 19.返品・取消日時
			tmpLine.add( String.valueOf( salesChargeTicketsDto.getDeleteDate() ) );

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}
	/**
	 * 商品情報エクスポート処理結果ディレクトリーパスの取得
	 * @throws IOException
	 */
	public String getExportResultDirectoryPath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			HmConst.TICHKETS_FOLDER_NAME + File.separator +
			HmConst.TICHKETS_EXPORT_FOLDER_NAME;

		return ret;
	}

	/**
	 * 公開会員番号取得(エクスポート用)
	 * @return
	 */
	private String getPublicKaiinNo( final Integer companyCd , SalesChargeTicketsDto dto ) {
		if( dto == null ) {
			return null;
		}
		if( null == this.kokyakuLogic ) {
			return null;
		}
		return this.kokyakuLogic.getPublicKaiinNo( companyCd , dto.getKaiinNo());
	}

	/**
	 * 公開商品コード取得(エクスポート用)
	 * @return
	 */
	private String getPublicGoodsCd( final Integer companyCd , SalesChargeTicketsDto dto ){
		if( dto == null ) {
			return null;
		}
		if( null == this.goodsLogic ) {
			return null;
		}
		return this.goodsLogic.getPublicGoodsCd( companyCd , dto.getGoodsId());
	}
}
