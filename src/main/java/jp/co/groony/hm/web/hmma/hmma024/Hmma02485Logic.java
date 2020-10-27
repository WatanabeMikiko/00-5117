/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.TicketPaymentDetailsDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * 販売済コースチケット一覧
 * @author ikemoto
 *
 */
public class Hmma02485Logic extends Hmma024Logic {

	/**
	 * 販売済コースチケットTBL DAO
	 */
	public SalesCourseTicketsDao salesCourseTicketsDao;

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
	public int getCourseTicketsCnt(final Hmma02485Page page) {

		String regDateFr = null;
		if (page.schRegDateFr02485 != null && page.schRegDateFr02485 != null) {
			regDateFr = GrDate.timestampToStr(page.schRegDateFr02485, "yyyyMMdd");
		}

		String regDateTo = null;
		if (page.schRegDateTo02485 != null && page.schRegDateTo02485 != null) {
			regDateTo = GrDate.timestampToStr(page.schRegDateTo02485, "yyyyMMdd");
		}

		String cancelDateFr = null;
		if (page.schCancelDateFr02485 != null && page.schCancelDateFr02485 != null) {
			cancelDateFr = GrDate.timestampToStr(page.schCancelDateFr02485, "yyyyMMdd");
		}

		String cancelDateTo = null;
		if (page.schCancelDateTo02485 != null && page.schCancelDateTo02485 != null) {
			cancelDateTo = GrDate.timestampToStr(page.schCancelDateTo02485, "yyyyMMdd");
		}

		String kyaName = page.schKyaName02485;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}
		return this.salesCourseTicketsDao.selectCancelCourceTicketCnt(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02485, kyaName, page.schGoodsId02485, page.schTicketsName02485, page.schOfficeCd02485,
				page.schSalesGoodsTantouName02485 ,regDateFr ,regDateTo, cancelDateFr, cancelDateTo,
				String.format("%1$04d", page.year)+String.format("%1$02d", page.month), page.getHansokuUserDto().getHaUserId(), page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd);

	}

	/**
	 * チケット一覧取得
	 * @param
	 * @return
	 */
	public List<SalesCourseTicketsDto> getCourseTicketsDtoList(final Hmma02485Page page){

		String regDateFr = null;
		if (page.schRegDateFr02485 != null && page.schRegDateFr02485 != null) {
			regDateFr = GrDate.timestampToStr(page.schRegDateFr02485, "yyyyMMdd");
		}

		String regDateTo = null;
		if (page.schRegDateTo02485 != null && page.schRegDateTo02485 != null) {
			regDateTo = GrDate.timestampToStr(page.schRegDateTo02485, "yyyyMMdd");
		}

		String cancelDateFr = null;
		if (page.schCancelDateFr02485 != null && page.schCancelDateFr02485 != null) {
			cancelDateFr = GrDate.timestampToStr(page.schCancelDateFr02485, "yyyyMMdd");
		}

		String cancelDateTo = null;
		if (page.schCancelDateTo02485 != null && page.schCancelDateTo02485 != null) {
			cancelDateTo = GrDate.timestampToStr(page.schCancelDateTo02485, "yyyyMMdd");
		}

		String kyaName = page.schKyaName02485;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}

		// 検索
		List<SalesCourseTicketsDto> result =
				this.salesCourseTicketsDao.selectCancelCourceTicket(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02485, kyaName, page.schGoodsId02485, page.schTicketsName02485, page.schOfficeCd02485,
				page.schSalesGoodsTantouName02485 ,regDateFr ,regDateTo, cancelDateFr, cancelDateTo,
				String.format("%1$04d", page.year)+String.format("%1$02d", page.month), page.getHansokuUserDto().getHaUserId(), page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd,
				page.sortType02485,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));

		// 支払金種の内訳を設定
		setCourseTicketPaymentDetails(result);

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
	public void createExportFile(String tmpFolder, final Hmma02485Page page ) throws IOException {

		// 検索条件に合致する全件を取得する
		final Integer ALL_ITEMS = 0;

		String regDateFr = null;
		if (page.schRegDateFr02485 != null && page.schRegDateFr02485 != null) {
			regDateFr = GrDate.timestampToStr(page.schRegDateFr02485, "yyyyMMdd");
		}

		String regDateTo = null;
		if (page.schRegDateTo02485 != null && page.schRegDateTo02485 != null) {
			regDateTo = GrDate.timestampToStr(page.schRegDateTo02485, "yyyyMMdd");
		}

		String cancelDateFr = null;
		if (page.schCancelDateFr02485 != null && page.schCancelDateFr02485 != null) {
			cancelDateFr = GrDate.timestampToStr(page.schCancelDateFr02485, "yyyyMMdd");
		}

		String cancelDateTo = null;
		if (page.schCancelDateTo02485 != null && page.schCancelDateTo02485 != null) {
			cancelDateTo = GrDate.timestampToStr(page.schCancelDateTo02485, "yyyyMMdd");
		}

		String kyaName = page.schKyaName02485;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}

		List<SalesCourseTicketsDto> cancelCourseTicketsExportItems = this.salesCourseTicketsDao.selectCancelCourceTicket(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02485, page.schKyaName02485, page.schGoodsId02485, page.schTicketsName02485, page.schOfficeCd02485, page.schSalesGoodsTantouName02485 , regDateFr ,regDateTo, cancelDateFr, cancelDateTo,
				String.format("%1$04d", page.year)+String.format("%1$02d", page.month), page.getHansokuUserDto().getHaUserId(), page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd,
				page.sortType02485,
				0,
				ALL_ITEMS);

		// 支払金種の内訳を設定
		// setCourseTicketPaymentDetails(cancelCourseTicketsExportItems);

		// 2018/6/19 変更
		// CSV出力ファイル内の金種全体をallPaymentsに格納
		List<TicketPaymentDetailsDto> allPayments = new ArrayList<TicketPaymentDetailsDto>();
		setCourseTicketPaymentDetails(cancelCourseTicketsExportItems, allPayments);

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
		ttmpLine.add( "契約日" );
		ttmpLine.add( "解約日" );
		ttmpLine.add( "購入店舗名" );
		ttmpLine.add( "担当者" );
		ttmpLine.add( "商品コード" );
		ttmpLine.add( "チケットID" );
		ttmpLine.add( "チケット名" );
		ttmpLine.add( "回数" );
		ttmpLine.add( "会員番号" );
		ttmpLine.add( "顧客名" );
		ttmpLine.add( "最終来店日" );
		ttmpLine.add( "購入金額" );

		// 2018/6/19 金種別に出力のためエクスポートごとの全金種出力
		// ttmpLine.add( "支払金種（内訳）" );
		for (TicketPaymentDetailsDto allPayment : allPayments) {
			ttmpLine.add( "支払金種（" + allPayment.getPaymentName() + "）");
		}

		ttmpLine.add( "入金済み" );
		ttmpLine.add( "解約時売掛残" );
		ttmpLine.add( "初回消化日" );
		ttmpLine.add( "使用済" );
		ttmpLine.add( "消化金額" );
		ttmpLine.add( "役務残金額" );
		ttmpLine.add( "最終入金日" );
		ttmpLine.add( "最終消化日" );
		ttmpLine.add( "残" );
		//ttmpLine.add( "預かり残高" );
		ttmpLine.add( "実質売掛金" );
		ttmpLine.add( "解約金額" );
		ttmpLine.add( "解約料" );
		ttmpLine.add( "返金金額" );
		ttmpLine.add( "返金時売掛相殺分" );

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SalesCourseTicketsDto salesCourseTicketsDto : cancelCourseTicketsExportItems ) {

			// CSVに出力する1行を作成（順番は画面表示に準拠する）
			tmpLine = new ArrayList<String>();	//1行

			// 契約日
			tmpLine.add( GrDate.dateToStr(salesCourseTicketsDto.getOpenDate(), "yyyy/MM/dd") );

			// 解約日
			tmpLine.add( salesCourseTicketsDto.getCancelDateDisp() == null ? "-" : GrDate.dateToStr(salesCourseTicketsDto.getCancelDateDisp(), "yyyy/MM/dd") );

			// 購入店舗名
			tmpLine.add( GrStr.isBlank(salesCourseTicketsDto.getOfNameDisp() ) ? "-" : salesCourseTicketsDto.getOfNameDisp() );

			// 担当者
			tmpLine.add( GrStr.isBlank( salesCourseTicketsDto.getSalesGoodsTantouName() ) ? "-" : salesCourseTicketsDto.getSalesGoodsTantouName() );

			// 商品コード
			tmpLine.add( this.getPublicGoodsCd(companyCd, salesCourseTicketsDto) );

			// チケットＩＤ
			tmpLine.add( GrStr.isBlank( salesCourseTicketsDto.getTicketsNoRemarks() ) ? "-" : salesCourseTicketsDto.getTicketsNoRemarks() );

			// チケット名
			tmpLine.add( salesCourseTicketsDto.getGoodsName() );

			// 回数
			tmpLine.add( String.valueOf(salesCourseTicketsDto.getTotalRound()) );

			// 会員番号
			tmpLine.add( this.getPublicKaiinNo(companyCd, salesCourseTicketsDto) );

			// 顧客名
			tmpLine.add( GrStr.isBlank( salesCourseTicketsDto.getKyaName() ) ? "[未登録]" : salesCourseTicketsDto.getKyaName() );

			//最終来店日
			tmpLine.add(GrDate.dateToStr(salesCourseTicketsDto.getLastVisitDate(),"yyyy/MM/dd") );

			// 購入金額
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getTotalAvailablePrice() ) );

			// 支払金種（内訳）
			// 2018/6/19 変更 金種別に列出力変更（全金種を横１列に出力）
			// tmpLine.add( convertPaymentDetailsToStr(salesCourseTicketsDto.getPaymentDetailsItems()) );
			for (TicketPaymentDetailsDto allPayment : allPayments) {
				// tmpLine.add( "test支払金種（" + allPayment.getPaymentName() + "）");
				tmpLine.add( convertPaymentDetailsToStr(salesCourseTicketsDto.getPaymentDetailsItems(), allPayment) );
			}

			// 入金済み
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getPaidTotal() ) );

			// 売掛残
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getReceivable() ) );

			// 初回消化日
			tmpLine.add(GrDate.dateToStr(salesCourseTicketsDto.getFirstDigestionDate(),"yyyy/MM/dd") );

			// 使用済
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getUsedCnt() ) );

			// 消化金額
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getUsedAvailablePrice() ) );

			//役務残金額
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getSaleProceeds() - salesCourseTicketsDto.getUsedAvailablePrice()) );

			//最終入金日
			tmpLine.add(GrDate.dateToStr(salesCourseTicketsDto.getLastReceiptDate(),"yyyy/MM/dd") );

			//最終消化日
			tmpLine.add(GrDate.dateToStr(salesCourseTicketsDto.getFinalDigestionDate(),"yyyy/MM/dd") );

			// 残
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getRestCnt() ) );

			// 預かり残高
			//tmpLine.add( String.valueOf( salesCourseTicketsDto.getUnUsedAvailablePrice() ) );

			//実質売掛金
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getPaidTotal() - salesCourseTicketsDto.getUsedAvailablePrice() ) );

			// 解約金額
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getCancelPrice() ) );

			// 解約料
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getCancelPriceSum() ) );

			// 返金金額
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getReturnPrice() ) );

			// 返金時売掛相殺分
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getReturnOffset() ) );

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
	private String getPublicKaiinNo( final Integer companyCd , SalesCourseTicketsDto dto ) {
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
	private String getPublicGoodsCd( final Integer companyCd , SalesCourseTicketsDto dto ){
		if( dto == null ) {
			return null;
		}
		if( null == this.goodsLogic ) {
			return null;
		}
		return this.goodsLogic.getPublicGoodsCd( companyCd , dto.getGoodsId());
	}

	/**
	 * 年リストをフォーム用リストで作成
	 * @author matuda
	 * @param companyCd ：会社コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getYearFormList(final Integer companyCd) throws ParseException {

		if( null == companyCd ){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//初回売上データ取得
		Timestamp minContractDate = this.salesCourseTicketsDao.selectMinContractDate(companyCd);
		//初回売上データの1日を取得
		int fastYear;
		if( null == minContractDate ){
			//売上ない場合現在のデータ
			fastYear = Integer.parseInt(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYY));
		}else{
			fastYear = Integer.parseInt(GrDate.timestampToStr( minContractDate, HmConst.FORMAT_YYYY));
		}
		//現月の1日を取得
		int thisYear = Integer.valueOf(GrDate.dateToStr( GrDate.addDate(GrDate.getSysDate(), -1), HmConst.FORMAT_YYYY));//Integer.parseInt(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYY));

		for( int year = fastYear ; year <= thisYear ; year ++ ){
			//初回～現年までの年リスト取得
    		final FormListDto fldto = new FormListDto(Integer.toString(year), Integer.toString(year));
    		formList.add(fldto);

	     }

		return formList;
	}

}
