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
public class Hmma02477Logic extends Hmma024Logic {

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
	public int getChargeTicketsCnt(final Hmma02477Page page) {

		String schLimitDate = null;
		if (page.schLimitDateYear02477 != null && page.schLimitDateMonth02477 != null) {
			schLimitDate = String.valueOf(page.schLimitDateYear02477) + GrStr.fixStr(String.valueOf(page.schLimitDateMonth02477), 2, "0");
		}

		String kyaName = page.schKyaName02477;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}
		return this.salesChargeTicketsDao.selectCntTicketWithDeleteableFlg(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02477, kyaName, page.schGoodsId02477, page.schTicketsName02477,
				page.schOfficeCd02477, page.schSalesGoodsTantouName02477 ,schLimitDate,
				page.schLimitOverFlg02477, page.schUsesFlg02477,
				page.schContractDateSta02477,page.schContractDateEnd02477,
				page.schExpiredSta02477,page.schExpiredEnd02477,
				page.schNumberOfDaysElapsed02477
				,page.getSchEndMonth()															//n月時点
				,page.getHansokuUserDto().getHaUserId()
				,page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd
				);

	}

	/**
	 * チケット一覧取得
	 * @param
	 * @return
	 */
	public List<SalesChargeTicketsDto> getChargeTicketsDtoList(final Hmma02477Page page){

		String schLimitDate = null;
		if (page.schLimitDateYear02477 != null && page.schLimitDateMonth02477 != null) {
			schLimitDate = String.valueOf(page.schLimitDateYear02477) + GrStr.fixStr(String.valueOf(page.schLimitDateMonth02477), 2, "0");
		}

		String kyaName = page.schKyaName02477;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}

		// 検索
		List<SalesChargeTicketsDto> result =
			 this.salesChargeTicketsDao.selectTicketWithDeleteableFlg(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02477
				,kyaName, page.schGoodsId02477, page.schTicketsName02477
				,page.schOfficeCd02477, page.schSalesGoodsTantouName02477
				,schLimitDate, page.schLimitOverFlg02477, page.schUsesFlg02477
				,page.schContractDateSta02477,page.schContractDateEnd02477
				,page.schExpiredSta02477,page.schExpiredEnd02477
				,page.schNumberOfDaysElapsed02477
				,page.getSchEndMonth()															//n月時点
				,page.getHansokuUserDto().getHaUserId()
				,page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd
				,page.sortType02477
				,(page.dispCntFrom-1)
				,(page.dispCntTo-page.dispCntFrom+1));

		// 支払金種の内訳を設定
		setChargeTicketPaymentDetails(result);

		return result;
	}

	/**
	 * コースチケット削除
	 * @param
	 * @return
	 */
	public int deleteSalesChargeTickets(final List<SalesChargeTicketsDto> salesChargeTicketsDtoList, String userId){

		int delCnt = 0;
		SalesChargeTicketsDto cancelChargeTicketsDto = null;
		if(salesChargeTicketsDtoList != null){
	        for(SalesChargeTicketsDto salesChargeTicketsDto : (List<SalesChargeTicketsDto>) salesChargeTicketsDtoList){

	        	if(true == salesChargeTicketsDto.isDelflg()){

	        		cancelChargeTicketsDto = this.salesChargeTicketsDao.selectById(
	        				salesChargeTicketsDto.getCompanyCd(), salesChargeTicketsDto.getOfficeCd(), salesChargeTicketsDto.getTermId(), salesChargeTicketsDto.getSalesChargeTicketsNo());

	    			//論理削除
	    			cancelChargeTicketsDto.setUpdUser(userId);
	    			cancelChargeTicketsDto.setDeleteFlag(true);
	    			cancelChargeTicketsDto.setDeleteDate(GrDate.getSysTimestamp());
	    			this.salesChargeTicketsDao.update(cancelChargeTicketsDto);
	    			delCnt++;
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
	public void createExportFile(String tmpFolder, final Hmma02477Page page ) throws IOException {

		String schLimitDate = null;
		if (page.schLimitDateYear02477 != null && page.schLimitDateMonth02477 != null) {
			schLimitDate = String.valueOf(page.schLimitDateYear02477) + GrStr.fixStr(String.valueOf(page.schLimitDateMonth02477), 2, "0");
		}

		// 検索条件に合致する全件を取得する
		final Integer ALL_ITEMS = 0;
		List<SalesChargeTicketsDto> salesChargeTicketsExportItems = this.salesChargeTicketsDao.selectTicketWithDeleteableFlg(
				page.getHansokuUserDto().getCompanyCd(), page.schKaiinNo02477
				,page.schKyaName02477, page.schGoodsId02477, page.schTicketsName02477
				,page.schOfficeCd02477, page.schSalesGoodsTantouName02477
				,schLimitDate, page.schLimitOverFlg02477, page.schUsesFlg02477
				,page.schContractDateSta02477,page.schContractDateEnd02477
				,page.schExpiredSta02477,page.schExpiredEnd02477
				,page.schNumberOfDaysElapsed02477
				,page.getSchEndMonth()															//n月時点
				,page.getHansokuUserDto().getHaUserId()
				,page.isLimitedDisplayKokyaku1(), page.paymentType, page.cardTypeCd
				,page.sortType02477
				,0
				,ALL_ITEMS);

		// 支払金種の内訳を設定
		// setChargeTicketPaymentDetails(salesChargeTicketsExportItems);

		// 2018/6/19 変更
		// CSV出力ファイル内の金種全体をallPaymentsに格納
		List<TicketPaymentDetailsDto> allPayments = new ArrayList<TicketPaymentDetailsDto>();
		setChargeTicketPaymentDetails(salesChargeTicketsExportItems, allPayments);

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
		ttmpLine.add( "初回購入日" );
		ttmpLine.add( "有効期限" );
		ttmpLine.add( "購入店舗名" );
		ttmpLine.add( "担当者" );
		ttmpLine.add( "商品コード" );
		ttmpLine.add( "チケットID" );
		ttmpLine.add( "チケット名" );
		ttmpLine.add( "会員番号" );
		ttmpLine.add( "顧客名" );
		ttmpLine.add( "最後のチャージ" );
		ttmpLine.add( "購入金額累計" );

		// 2018/6/11 金種別に出力のためエクスポートごとの全金種出力
		// ttmpLine.add( "支払金種（内訳）" );
		for (TicketPaymentDetailsDto allPayment : allPayments) {
			ttmpLine.add( "支払金種（" + allPayment.getPaymentName() + "）");
		}

		ttmpLine.add( "利用可能金額累計" );
		ttmpLine.add( "利用額" );
		ttmpLine.add( "利用可能金額" );
		ttmpLine.add( "購入金額利用分" );
		ttmpLine.add( "購入金額残高" );
		ttmpLine.add( "最終来店日" );

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SalesChargeTicketsDto salesChargeTicketsDto : salesChargeTicketsExportItems ) {

			// CSVに出力する1行を作成（順番、画面表示に準拠する）
			tmpLine = new ArrayList<String>();	//1行

			// 1.初回購入日
			tmpLine.add(GrDate.dateToStr(salesChargeTicketsDto.getMinChargeDate(),"yyyy/MM/dd"));

			// 2.有効期限
			if(  null == salesChargeTicketsDto.getLimitDate() ) {
				tmpLine.add("無期限");
			} else {
				tmpLine.add(GrDate.dateToStr(salesChargeTicketsDto.getLimitDate(),"yyyy/MM/dd") );
			}

			// 3.購入店舗名
			tmpLine.add( GrStr.isBlank(salesChargeTicketsDto.getOfNameDisp()) ? "-" : salesChargeTicketsDto.getOfNameDisp() );

			// 4.担当者
			tmpLine.add( GrStr.isBlank( salesChargeTicketsDto.getSalesGoodsTantouName() ) ? "-" : salesChargeTicketsDto.getSalesGoodsTantouName() );

			// 5.商品コード
			tmpLine.add( this.getPublicGoodsCd(companyCd, salesChargeTicketsDto) );

			// 6.チケットID
			tmpLine.add( GrStr.isBlank( salesChargeTicketsDto.getTicketsNoRemarks() ) ? "-" : salesChargeTicketsDto.getTicketsNoRemarks() );

			// 7.チケット名
			tmpLine.add( salesChargeTicketsDto.getGoodsName() );

			// 8.会員番号
			tmpLine.add( this.getPublicKaiinNo(companyCd, salesChargeTicketsDto) );

			// 9.顧客名
			tmpLine.add( GrStr.isBlank( salesChargeTicketsDto.getKyaName() ) ? "[未登録]" : salesChargeTicketsDto.getKyaName() );

			//10.最後のチャージ
			tmpLine.add(GrDate.dateToStr(salesChargeTicketsDto.getLastestChargeDate() ,"yyyy/MM/dd") );

			//11.購入金額累計
			tmpLine.add( String.valueOf( salesChargeTicketsDto.getTotalPurchasePrice() ) );

			// 支払金種（内訳）
			// 2018/6/19 変更 金種別に列出力変更（全金種を横１列に出力）
			// tmpLine.add( convertPaymentDetailsToStr(salesChargeTicketsDto.getPaymentDetailsItems()) );
			for (TicketPaymentDetailsDto allPayment : allPayments) {
				// tmpLine.add( "test支払金種（" + allPayment.getPaymentName() + "）");
				tmpLine.add( convertPaymentDetailsToStr(salesChargeTicketsDto.getPaymentDetailsItems(), allPayment) );
			}

			//12.利用可能金額累計
			tmpLine.add(String.valueOf( salesChargeTicketsDto.getTotalAvailablePrice()));

			//13.利用額
			tmpLine.add(String.valueOf( salesChargeTicketsDto.getTotalUsedPrice()));

			//14.利用可能金額
			tmpLine.add(String.valueOf( salesChargeTicketsDto.getAvailableAmount()));

			//15.購入金額利用分
			tmpLine.add(String.valueOf( salesChargeTicketsDto.getPurchaseAmountAvailableMinutes()));

			//16.購入金額残高
			tmpLine.add(String.valueOf( salesChargeTicketsDto.getPurchasePriceBalance()));

			//17.最終来店日
			tmpLine.add(GrDate.dateToStr(salesChargeTicketsDto.getLastVisitDate(),"yyyy/MM/dd"));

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
		Timestamp minContractDate = this.salesChargeTicketsDao.selectMinContractDate(companyCd);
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
