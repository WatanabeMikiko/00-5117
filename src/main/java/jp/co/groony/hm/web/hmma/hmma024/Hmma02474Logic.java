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

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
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
public class Hmma02474Logic extends Hmma024Logic {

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
	 * 当年から前後param[tickets.limit.date.year]の年リスト
	 * @return
	 */
	public List<FormListDto> getSchLimitDateYearList() {

		int limYear = this.hmCommonLogic.getIntegerParam( null, null, "tickets.limit.date.year");
		int currentYear = GrDate.getNowYear();
		List<FormListDto> list = new ArrayList<FormListDto>();

		for (int i = 0; i < limYear; i++) {
			list.add(new FormListDto(String.valueOf(currentYear-limYear+i), String.valueOf(currentYear-limYear+i)));
		}

		list.add(new FormListDto(String.valueOf(currentYear), String.valueOf(currentYear)));

		for (int i = 1; i <= limYear; i++) {
			list.add(new FormListDto(String.valueOf(currentYear+i), String.valueOf(currentYear+i)));
		}

		return list;
	}

	/**
	 * 全件数取得
	 * @return
	 */
	public int getCourseTicketsCnt(final Hmma02474Page page) {

		String schLimitDate = null;
		if (page.schLimitDateYear02474 != null && page.schLimitDateMonth02474 != null) {
			schLimitDate = String.valueOf(page.schLimitDateYear02474) + GrStr.fixStr(String.valueOf(page.schLimitDateMonth02474), 2, "0");
		}

		String kyaName = page.schKyaName02474;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}

		//指定月が現在月
		boolean present = false;
		if (GrDate.getSysDateTimeStr("yyyyMM").equals(String.format("%1$04d", page.year)+String.format("%1$02d", page.month))) {
			present = true;
		}

		return this.salesCourseTicketsDao.selectCntTicketWithUsedCnt(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02474, kyaName, page.schGoodsId02474,
				page.schTicketsName02474, page.schOfficeCd02474, page.schSalesGoodsTantouName02474 ,schLimitDate,
				page.schLimitOverFlg02474, page.schUsesFlg02474,
				page.schContractDateSta02474,page.schContractDateEnd02474,
				page.schFinalDigestionDateSta02474,page.schFinalDigestionDateEnd02474,
				page.schNumberOfDaysElapsed02474,
				page.schExpiredSta02474,page.schExpiredEnd02474,
				page.schUndigestedTicket02474,page.schDigestedTicket02474, page.schKokyakuGroupCode02474,
				present, String.format("%1$04d", page.year)+String.format("%1$02d", page.month),
				page.schUnUsedAvailablePriceSta02474, page.schUnUsedAvailablePriceEnd02474, page.getHansokuUserDto().getHaUserId(), page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd);
	}

	/**
	 * チケット一覧取得
	 * @param
	 * @return
	 */
	public List<SalesCourseTicketsDto> getCourseTicketsDtoList(final Hmma02474Page page){

		String schLimitDate = null;
		if (page.schLimitDateYear02474 != null && page.schLimitDateMonth02474 != null) {
			schLimitDate = String.valueOf(page.schLimitDateYear02474) + GrStr.fixStr(String.valueOf(page.schLimitDateMonth02474), 2, "0");
		}

		String kyaName = page.schKyaName02474;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}

		//指定月が現在月
		boolean present = false;
		if (GrDate.getSysDateTimeStr("yyyyMM").equals(String.format("%1$04d", page.year)+String.format("%1$02d", page.month))) {
			present = true;
		}

		// 検索
		List<SalesCourseTicketsDto> result =
				this.salesCourseTicketsDao.selectTicketWithUsedCnt(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02474, kyaName, page.schGoodsId02474,
				page.schTicketsName02474, page.schOfficeCd02474, page.schSalesGoodsTantouName02474 ,schLimitDate,
				page.schLimitOverFlg02474, page.schUsesFlg02474,
				page.schContractDateSta02474,page.schContractDateEnd02474,
				page.schFinalDigestionDateSta02474,page.schFinalDigestionDateEnd02474,
				page.schNumberOfDaysElapsed02474,
				page.schExpiredSta02474,page.schExpiredEnd02474,
				page.schUndigestedTicket02474,page.schDigestedTicket02474, page.schKokyakuGroupCode02474,
				present, String.format("%1$04d", page.year)+String.format("%1$02d", page.month),
				page.schUnUsedAvailablePriceSta02474, page.schUnUsedAvailablePriceEnd02474, page.getHansokuUserDto().getHaUserId(), page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd,
				page.sortType02474,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));

		// 支払金種の内訳を設定
		setCourseTicketPaymentDetails(result);

		return result;
	}

	/**
	 * コースチケット削除
	 * @param
	 * @return
	 */
	public int deleteSalesCourseTickets(final List<SalesCourseTicketsDto> salesCourseTicketsDtoList){

		int delCnt = 0;
		if(salesCourseTicketsDtoList != null){
	        for(SalesCourseTicketsDto salesCourseTicketsDto : (List<SalesCourseTicketsDto>) salesCourseTicketsDtoList){

	        	if(true == salesCourseTicketsDto.isDelflg()){
	        		try{
	        			//論理削除
	        			salesCourseTicketsDto.setDeleteFlag(true);
	        			this.salesCourseTicketsDao.update(salesCourseTicketsDto);
	        			delCnt++;
	        		}catch (NotSingleRowUpdatedRuntimeException e){
		    			//排他エラー
		    			delCnt = 0;	//初期化
		    			List<Object> olist = new ArrayList<Object>();
		    			String ticket = salesCourseTicketsDto.getGoodsName();
		    			if (!GrStr.isBlank(salesCourseTicketsDto.getTicketsNoRemarks())) {
		    				ticket += "[チケットID=" + salesCourseTicketsDto.getTicketsNoRemarks() + "]";
		    			}
		    			olist.add(ticket);
		    			throw new SRuntimeException("Wapp0007", olist.toArray());
	        		}
	        	}
	        }
		}

		return delCnt;
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author kakuta
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salesTechSellItems エクスポートするデータ
	 * @throws IOException
	 */
	public void createExportFile(String tmpFolder, final Hmma02474Page page ) throws IOException {

		String schLimitDate = null;
		if (page.schLimitDateYear02474 != null && page.schLimitDateMonth02474 != null) {
			schLimitDate = String.valueOf(page.schLimitDateYear02474) + GrStr.fixStr(String.valueOf(page.schLimitDateMonth02474), 2, "0");
		}

		//指定月が現在月
		boolean present = false;
		if (GrDate.getSysDateTimeStr("yyyyMM").equals(String.format("%1$04d", page.year)+String.format("%1$02d", page.month))) {
			present = true;
		}

		// 検索条件に合致する全件を取得する
		final Integer ALL_ITEMS = 0;
		List<SalesCourseTicketsDto> salesCourseTicketsExportItems = this.salesCourseTicketsDao.selectTicketWithUsedCnt(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02474, page.schKyaName02474, page.schGoodsId02474,
				page.schTicketsName02474, page.schOfficeCd02474, page.schSalesGoodsTantouName02474 , schLimitDate,
				page.schLimitOverFlg02474, page.schUsesFlg02474,
				page.schContractDateSta02474,page.schContractDateEnd02474,
				page.schFinalDigestionDateSta02474,page.schFinalDigestionDateEnd02474,
				page.schNumberOfDaysElapsed02474,
				page.schExpiredSta02474,page.schExpiredEnd02474,
				page.schUndigestedTicket02474,page.schDigestedTicket02474, page.schKokyakuGroupCode02474,
				present, String.format("%1$04d", page.year)+String.format("%1$02d", page.month),
				page.schUnUsedAvailablePriceSta02474, page.schUnUsedAvailablePriceEnd02474, page.getHansokuUserDto().getHaUserId(), page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd,
				page.sortType02474,
				0,
				ALL_ITEMS);

		// 支払金種の内訳を設定
		// setCourseTicketPaymentDetails(salesCourseTicketsExportItems);

		// 2018/6/11 変更
		// CSV出力ファイル内の金種全体をallPaymentsに格納
		List<TicketPaymentDetailsDto> allPayments = new ArrayList<TicketPaymentDetailsDto>();
		setCourseTicketPaymentDetails(salesCourseTicketsExportItems, allPayments);

		// 2018/6/11 追加
		// 支払金種を右記の順でソート：paymentType,cardDispOrder,cardTypeCd
		// TicketPaymentDetailsDtoクラスのcompareTo使用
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
		ttmpLine.add( "有効期限" );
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

		// 2018/6/11 金種別に出力のためエクスポートごとの全金種出力
		// ttmpLine.add( "支払金種（内訳）" );
		for (TicketPaymentDetailsDto allPayment : allPayments) {
			ttmpLine.add( "支払金種（" + allPayment.getPaymentName() + "）");
		}

		ttmpLine.add( "入金済み" );
		ttmpLine.add( "売掛残" );
		ttmpLine.add( "初回消化日" );
		ttmpLine.add( "使用済" );
		ttmpLine.add( "消化金額" );
		ttmpLine.add( "役務残金額" );
		ttmpLine.add( "最終入金日" );
		ttmpLine.add( "最終消化日" );
		ttmpLine.add( "残" );
		//ttmpLine.add( "預かり残高" );
		ttmpLine.add( "実質売掛金" );

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SalesCourseTicketsDto salesCourseTicketsDto : salesCourseTicketsExportItems ) {

			// CSVに出力する1行を作成（順番は画面表示に準拠する）
			tmpLine = new ArrayList<String>();	//1行

			// 契約日
			tmpLine.add( GrDate.dateToStr(salesCourseTicketsDto.getOpenDate(), "yyyy/MM/dd") );

			// 有効期限
			if(  null == salesCourseTicketsDto.getLimitDate() ) {
				tmpLine.add("無期限");
			} else {
				tmpLine.add(GrDate.dateToStr(salesCourseTicketsDto.getLimitDate(),"yyyy/MM/dd") );
			}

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
			tmpLine.add( String.valueOf(salesCourseTicketsDto.getSaleProceeds()) );

			// 支払金種（内訳）
			// 2018/6/11 変更 金種別に列出力変更（全金種を横１列に出力）
			// tmpLine.add( convertPaymentDetailsToStr(salesCourseTicketsDto.getPaymentDetailsItems()) );
			for (TicketPaymentDetailsDto allPayment : allPayments) {
				// tmpLine.add( "test支払金種（" + allPayment.getPaymentName() + "）");
				tmpLine.add( convertPaymentDetailsToStr(salesCourseTicketsDto.getPaymentDetailsItems(), allPayment) );
			}

			// 入金済み
			tmpLine.add( String.valueOf(salesCourseTicketsDto.getPaidTotal()) );

			// 売掛残
			tmpLine.add( String.valueOf(salesCourseTicketsDto.getReceivable()) );

			// 初回消化日
			tmpLine.add(GrDate.dateToStr(salesCourseTicketsDto.getFirstDigestionDate(),"yyyy/MM/dd") );

			//使用済
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getUsedCnt() ) );

			//消化金額
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getUsedAvailablePrice() ) );

			//役務残金額
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getSaleProceeds() - salesCourseTicketsDto.getUsedAvailablePrice()) );

			//最終入金日
			tmpLine.add(GrDate.dateToStr(salesCourseTicketsDto.getLastReceiptDate(),"yyyy/MM/dd") );

			//最終消化日
			tmpLine.add(GrDate.dateToStr(salesCourseTicketsDto.getFinalDigestionDate(),"yyyy/MM/dd") );

			//残
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getRestCnt() ) );

			//預かり残高
			//tmpLine.add( String.valueOf( salesCourseTicketsDto.getUnUsedAvailablePrice() ) );

			//実質売掛金
			tmpLine.add( String.valueOf( salesCourseTicketsDto.getPaidTotal() - salesCourseTicketsDto.getUsedAvailablePrice() ) );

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
	 * 顧客グループリスト取得
	 * @param 	companyCd：会社コード
	 * @return	顧客グループリスト
	 */
	public List<FormListDto> getKokyakuGroupList( Integer companyCd ){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//顧客グループ取得
		List<KokyakuKanriGroupDto> kkglist = this.kokyakuKanriGroupDao.selectByCompanyCd( companyCd );
		for(KokyakuKanriGroupDto kkgdto : (List<KokyakuKanriGroupDto>) kkglist) {
				final FormListDto fldto = new FormListDto(
						kkgdto.getKokyakuGroupName(),
						kkgdto.getKokyakuGroupCode().toString());
	    		formList.add(fldto);
		}

		return formList;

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
