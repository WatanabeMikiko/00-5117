package jp.co.groony.hm.logic;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesReportTotalUpDao;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDto;
import jp.co.groony.hm.dto.SalesReportTotalUpGoodsDto;

import org.seasar.framework.util.StringUtil;

/**
 * 会計詳細ロジック
 * @author shirokawa
 */
public class SalesReportTotalUpLogic {

	/**
	 * システム共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;

	/**
	 * 集計帳票 店舗別 Dao
	 */
	public SalesReportTotalUpDao salesReportTotalUpDao;

	/**
	 * 指定された期間の集計データを店舗グループごとに取得する
	 * @param 会社コード
	 * @param 店舗グループ番号
	 * @param 期間の開始日
	 * @param 期間の終了日
	 * @return 店舗別集計データ
	 */
	public List<SalesReportTotalUpDataDto> selectSalesReportTotalUpData( Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, Timestamp endDate,
			Integer dispCntFrom, Integer dispCntTo, String showAccountReceivable, Integer officeCd, String termId, Integer salesNo ) {

		// 経過日数
		long daysCount = 0;
		if (startDate != null && endDate != null) {
			daysCount = ((endDate.getTime() - startDate.getTime()) / 86400000) + 1;	// 86400000 = 1000 * 60 * 60 * 24
		}

		if(dispCntFrom != null && dispCntTo != null){
			return this.selectSalesReportTotalUpDataCommon(companyCd, tenpoGroupNo, startDate, daysCount, (dispCntFrom-1), (dispCntTo-dispCntFrom+1),
					showAccountReceivable, officeCd, termId, salesNo);
		} else {
			return this.selectSalesReportTotalUpDataCommon(companyCd, tenpoGroupNo, startDate, daysCount, 0, 0, showAccountReceivable, officeCd, termId, salesNo);
		}
	}

	/**
	 * レシート番号から取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	public List<SalesReportTotalUpDataDto> selectSalesReportTotalUpBySalesNo(Integer companyCd, Integer officeCd, String termId, Integer salesNo){
		return this.selectSalesReportTotalUpDataCommon(companyCd, null, null, 0, 0, 0, null, officeCd, termId, salesNo);
	}

	/**
	 * 会計詳細データ取得共通処理
	 *  取得する会計をsales_key_tempに入れてから呼び出す
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startDate
	 * @param daysCount
	 * @param dispCntFrom
	 * @param dispCnt
	 * @param showAccountReceivable
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	private List<SalesReportTotalUpDataDto> selectSalesReportTotalUpDataCommon(Integer companyCd, Integer tenpoGroupNo,
			Timestamp startDate, long daysCount, Integer dispCntFrom, Integer dispCnt, String showAccountReceivable,
			Integer officeCd, String termId, Integer salesNo){

		List<SalesReportTotalUpDto> srcDtoItems = this.salesReportTotalUpDao.selectSalesReportTotalUpData2(companyCd, tenpoGroupNo, startDate, daysCount,
				dispCntFrom, dispCnt, showAccountReceivable, officeCd, termId, salesNo);

		List<SalesReportTotalUpDataDto> dstDtoItems = new ArrayList<SalesReportTotalUpDataDto>();

		// 前受け機能として、消費時売上計上型を判断する
		boolean deposit_flag = false;
		String ret_param = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HM_MAEUKE_SERVICE_ON);
		if (ret_param != null) {
			if (ret_param.equals("on")) {
				deposit_flag = true;
			}
		}

		// データの詰め替え
		Integer beforeSalesNo = null;
		Integer beforeSalesDetailNo = null;
		SalesReportTotalUpDataDto dstDto = null;
		List<SalesReportTotalUpGoodsDto>  gdsDtoItems;
		SalesReportTotalUpGoodsDto gdsDto;
		Integer beforeNo = null;
		String beforeRoundNo = null;
		Integer meisaiBango = 1;
		for(SalesReportTotalUpDto srcDto : srcDtoItems) {
//			// 売掛入金レシート番号が設定されており、売掛入力表示切替フラグが「非表示」の場合はレコードを読み飛ばす.
//			if (!StringUtil.isEmpty(srcDto.getAccountsReceivableResheetNo()) && HmConst.DSP_KBN_OFF.equals(showAccountReceivable)) continue;

			if(null == beforeSalesNo || false == beforeSalesNo.equals(srcDto.getSales_no())) {
				// 別の会計データの場合
				meisaiBango = 1;	// 別会計に移ったときに明細番号をリセットする
				dstDto = new SalesReportTotalUpDataDto();
				// 会計データコピー
				dstDto.setCompany_cd(srcDto.getCompany_cd());
				dstDto.setOffice_cd(srcDto.getOffice_cd());
				dstDto.setSal_term_id(srcDto.getSal_term_id());
				dstDto.setSales_no(srcDto.getSales_no());
				dstDto.setOf_name(srcDto.getOf_name());
				dstDto.setSal_sales_date(srcDto.getSal_sales_date());
				dstDto.setSal_open_date(srcDto.getSal_open_date());
				dstDto.setSal_kaiin_no(srcDto.getSal_kaiin_no());
				dstDto.setKya_name(srcDto.getKya_name());
				dstDto.setSal_company_sales_flag(srcDto.getSal_company_sales_flag());
				dstDto.setSal_ha_user_name(srcDto.getSal_ha_user_name());
				dstDto.setSal_nominate_flg(srcDto.getSal_nominate_flg());
				if(srcDto.getSal_nominate_flg()) {
					dstDto.setSal_nominate_flg_name(SalesReportTotalUpDataDto.SAL_NOMINATE);	// 指名
				}
				else {
					dstDto.setSal_nominate_flg_name(SalesReportTotalUpDataDto.SAL_NOMINATE_FREE);	// フリー
				}
//				dstDto.setSal_goods_discount_subtotal(srcDto.getSal_goods_discount_subtotal());		//商品合計金額
				dstDto.setSal_subtotal(srcDto.getSal_subtotal());		//小計
				dstDto.setSal_discount_all(srcDto.getSal_discount_all());							//総割引額
				dstDto.setSal_use_point(srcDto.getSal_use_point());									//利用ポイント
				beforeNo = srcDto.getSales_details_no();
				beforeRoundNo = srcDto.getSales_round_no_ctd_name();


				dstDto.setSal_sale_proceeds(srcDto.getSal_sale_proceeds());
				dstDto.setSal_sale_proceeds_cash(srcDto.getSal_sale_proceeds_cash());
				dstDto.setSal_sale_proceeds_credit(srcDto.getSal_sale_proceeds_credit());
				dstDto.setSal_sale_proceeds_ticket(srcDto.getSal_sale_proceeds_ticket());
				dstDto.setSal_sale_proceeds_receivable(srcDto.getSal_sale_proceeds_receivable());
				dstDto.setSal_consumption_tax(srcDto.getSal_consumption_tax());
//				dstDto.setSal_course_used((long)srcDto.getSal_course_used());
				dstDto.setSal_course_used((long)srcDto.getSad_course_used());

				dstDto.setSal_use_charge(srcDto.getSal_use_charge());
				dstDto.setSal_sale_proceeds_taxfree(srcDto.getSal_sale_proceeds_taxfree());
				dstDto.setReg_user_name(srcDto.getReg_user_name());
				dstDto.setSal_group_sales_no(srcDto.getSal_group_sales_no());

				dstDto.setSal_working_mins(srcDto.getSad_working_mins());

				if(true == dstDto.getSal_company_sales_flag()) {
					dstDto.setKya_name("社販");
					dstDto.setSal_nominate_flg_name(SalesReportTotalUpDataDto.SAL_NOMINATE_OTHER);
				}
				//送料
				dstDto.setSalPostage(srcDto.getSalPostage());
				//手数料
				dstDto.setSalSettlementFee(srcDto.getSalSettlementFee());

				//売掛金入金の場合は会計内訳を作らない。
				if (!StringUtil.isEmpty(srcDto.getAccountsReceivableResheetNo())) {
					srcDto.setNoneDetailsFlag(true);
				}

				dstDto.setKya_public_kaiin_no(srcDto.getKya_public_kaiin_no());

				dstDto.setFv_open_date(srcDto.getFv_open_date());

				if(!srcDto.isNoneDetailsFlag()){
					//明細がある場合

					gdsDto = new SalesReportTotalUpGoodsDto();
					// 商品データコピー
					gdsDto.setSales_details_no(srcDto.getSales_details_no());
					gdsDto.setSad_goods_name(srcDto.getSad_goods_name());
					gdsDto.setSales_round_no_ctd_name(srcDto.getSales_round_no_ctd_name());	//回目 + ". " + 販売時施術名称
					gdsDto.setSad_amount(srcDto.getSad_amount());
					gdsDto.setSad_goods_price(srcDto.getSad_goods_price());
					gdsDto.setSad_discount_all(srcDto.getSad_discount_all());
					gdsDto.setSad_goods_total(srcDto.getSad_goods_total());

					gdsDto.setSad_course_used(srcDto.getSad_course_used());
					gdsDto.setSad_working_mins(srcDto.getSad_working_mins());
					gdsDto.setSad_ha_user_name(srcDto.getSad_ha_user_name());
					gdsDto.setSad_nominate_flg(srcDto.getSad_nominate_flg());
					gdsDto.setGds_public_goods_cd(srcDto.getGds_public_goods_cd());
					gdsDto.setSal_kaiin_no(srcDto.getSal_kaiin_no());
					gdsDto.setMeisaiBango(meisaiBango);
					if(true == dstDto.getSal_company_sales_flag()) {
						gdsDto.setSad_nominate_flg_name(SalesReportTotalUpGoodsDto.SAD_NOMINATE_OTHER);	// 社販
					}
					else {
						if(srcDto.getSad_nominate_flg())
							gdsDto.setSad_nominate_flg_name(SalesReportTotalUpGoodsDto.SAD_NOMINATE);	// 指名
						else
							gdsDto.setSad_nominate_flg_name(SalesReportTotalUpGoodsDto.SAD_NOMINATE_FREE);	// フリー
					}

					gdsDto.setGds_sales_kbn(srcDto.getGds_sales_kbn());
					if(HmConst.GOODS_SALES_KBN_TECH.equals(srcDto.getGds_sales_kbn())) {
						gdsDto.setGds_sales_kbn_name(SalesReportTotalUpGoodsDto.GDS_SALES_TECH);	// 技術
					}
					else {
						gdsDto.setGds_sales_kbn_name(SalesReportTotalUpGoodsDto.GDS_SALES_SELL);	// 店販
					}

					// 前受け機能
					gdsDto.setSad_discount(srcDto.getSad_discount());
					gdsDto.setSad_proceeds(srcDto.getSad_proceeds());
					gdsDto.setSad_use_prem(srcDto.getSad_use_prem());
					gdsDto.setSad_ded_prem(srcDto.getSad_ded_prem());

					if (null == beforeSalesDetailNo || false == beforeSalesDetailNo.equals(srcDto.getSales_details_no())) {
						if (srcDto.getVatReliefFlag() == null) {
							gdsDto.setVatReliefFlag(false);
						} else {
							gdsDto.setVatReliefFlag(srcDto.getVatReliefFlag());
							dstDto.addTaxGroupSalesProceeds(Float.toString(srcDto.getConsumptionTaxRate()), new Long(srcDto.getSad_proceeds()));
							dstDto.addTaxGroupSalesTax(Float.toString(srcDto.getConsumptionTaxRate()), srcDto.getConsumptionTax());
						}
					}

					if (dstDto.getSal_deposit() == null) {
						dstDto.setSal_deposit(new Integer(0));
					}

					gdsDtoItems = new ArrayList<SalesReportTotalUpGoodsDto>();
					gdsDtoItems.add(gdsDto);

				}else{
					//明細が無い場合、空のリストを作成しておく
					gdsDtoItems = new ArrayList<SalesReportTotalUpGoodsDto>();

					if (dstDto.getSal_deposit() == null) {
						dstDto.setSal_deposit(new Integer(0));
					}

				}

				dstDto.setSalReportTotalUpGoodsDtoItems(gdsDtoItems);
				dstDtoItems.add(dstDto);
			}
			else {
				//売掛金入金の場合は会計内訳を作らない。
				if (!StringUtil.isEmpty(srcDto.getAccountsReceivableResheetNo())) {
					continue;
				}
				meisaiBango += 1;
				//コースチケット利用合計 ※販売チケット番号・チケット名が代わったら加算する。
				if (dstDto != null && srcDto.getSales_details_no() !=null && srcDto.getSales_round_no_ctd_name() !=null
						&& (!srcDto.getSales_details_no().equals(beforeNo) || !srcDto.getSales_round_no_ctd_name().equals(beforeRoundNo))) {
					dstDto.setSal_course_used(dstDto.getSal_course_used() + (long)srcDto.getSad_course_used());
					beforeNo = srcDto.getSales_details_no();
					beforeRoundNo = srcDto.getSales_round_no_ctd_name();
				}

				// 同一会計(別商品)の場合
				gdsDto = new SalesReportTotalUpGoodsDto();
				// 商品データコピー
				gdsDto.setSales_details_no(srcDto.getSales_details_no());
				gdsDto.setSad_goods_name(srcDto.getSad_goods_name());
				gdsDto.setSales_round_no_ctd_name(srcDto.getSales_round_no_ctd_name());	//回目 + ". " + 販売時施術名称
				gdsDto.setSad_amount(srcDto.getSad_amount());
				gdsDto.setSad_goods_price(srcDto.getSad_goods_price());
				gdsDto.setSad_discount_all(srcDto.getSad_discount_all());
				gdsDto.setSad_goods_total(srcDto.getSad_goods_total());

				gdsDto.setSad_course_used(srcDto.getSad_course_used());
				gdsDto.setSad_working_mins(srcDto.getSad_working_mins());
				gdsDto.setSad_ha_user_name(srcDto.getSad_ha_user_name());
				gdsDto.setGds_public_goods_cd(srcDto.getGds_public_goods_cd());
				gdsDto.setSal_kaiin_no(srcDto.getSal_kaiin_no());
				gdsDto.setMeisaiBango(meisaiBango);
				gdsDto.setSad_nominate_flg(srcDto.getSad_nominate_flg());
				if(srcDto.getSad_nominate_flg()) {
					gdsDto.setSad_nominate_flg_name(SalesReportTotalUpGoodsDto.SAD_NOMINATE);	// 指名
				}
				else {
					gdsDto.setSad_nominate_flg_name(SalesReportTotalUpGoodsDto.SAD_NOMINATE_FREE);	// フリー
				}

				gdsDto.setGds_sales_kbn(srcDto.getGds_sales_kbn());
				if(HmConst.GOODS_SALES_KBN_TECH.equals(srcDto.getGds_sales_kbn())) {
					gdsDto.setGds_sales_kbn_name(SalesReportTotalUpGoodsDto.GDS_SALES_TECH);	// 技術
				}
				else {
					gdsDto.setGds_sales_kbn_name(SalesReportTotalUpGoodsDto.GDS_SALES_SELL);	// 店販
				}

				dstDto = dstDtoItems.get(dstDtoItems.size()-1);

				dstDto.setSal_working_mins(dstDto.getSal_working_mins() + srcDto.getSad_working_mins());

				if(true == dstDto.getSal_company_sales_flag()) {
					gdsDto.setSad_nominate_flg_name(SalesReportTotalUpGoodsDto.SAD_NOMINATE_OTHER);	// 社販
				}

				// 前受け機能
				gdsDto.setSad_discount(srcDto.getSad_discount());
				gdsDto.setSad_proceeds(srcDto.getSad_proceeds());
				gdsDto.setSad_use_prem(srcDto.getSad_use_prem());
				gdsDto.setSad_ded_prem(srcDto.getSad_ded_prem());

				if (null == beforeSalesDetailNo || false == beforeSalesDetailNo.equals(srcDto.getSales_details_no())) {
					if (srcDto.getVatReliefFlag() == null) {
						gdsDto.setVatReliefFlag(false);
					} else {
						gdsDto.setVatReliefFlag(srcDto.getVatReliefFlag());
						dstDto.addTaxGroupSalesProceeds(Float.toString(srcDto.getConsumptionTaxRate()), new Long(srcDto.getSad_proceeds()));
						dstDto.addTaxGroupSalesTax(Float.toString(srcDto.getConsumptionTaxRate()), srcDto.getConsumptionTax());
					}
				}

				if (dstDto.getSal_deposit() == null) {
					dstDto.setSal_deposit(new Integer(0));
				}

				gdsDtoItems = dstDto.getSalReportTotalUpGoodsDtoItems();
				gdsDtoItems.add(gdsDto);
			}

			// 組客のレシート番号は同じレシート番号（実レシート番号でなく）を使用する
			if (srcDto.getSal_group_sales_no() != null) {
				dstDto.setSales_no(srcDto.getSal_group_sales_no());
			}

			// 売上計上型に応じた処理を行う（前受け機能）
			if ((null == beforeSalesNo || false == beforeSalesNo.equals(srcDto.getSales_no())) &&
				(null == beforeSalesDetailNo || false == beforeSalesDetailNo.equals(srcDto.getSales_details_no()))) {

				// コースチケット利用を売上に計上する【消費時売上計上型のみ】
				if (srcDto.getSad_course_used() != 0 && deposit_flag == true) {
					Integer use_cource = srcDto.getSad_course_used();
					double use_cource_tax_double =
						use_cource * srcDto.getSal_tax_rate() / (100 + srcDto.getSal_tax_rate());
					BigDecimal use_cource_tax_BD = new BigDecimal(String.valueOf(use_cource_tax_double));
					Long use_cource_tax = use_cource_tax_BD.setScale(0,BigDecimal.ROUND_HALF_UP).longValue();
					dstDto.setSal_sale_proceeds(dstDto.getSal_sale_proceeds() + use_cource);
					dstDto.setSal_consumption_tax(dstDto.getSal_consumption_tax() + use_cource_tax);
				}
			}

			// 売上計上型に応じた処理を行う（前受け機能）
			if ((null == beforeSalesNo || false == beforeSalesNo.equals(srcDto.getSales_no())) ||
				(null == beforeSalesDetailNo || false == beforeSalesDetailNo.equals(srcDto.getSales_details_no()))) {

				// チャージ支払を売上に計上する【消費時売上計上型のみ】
				if (srcDto.getSal_use_charge() != 0 && deposit_flag == true) {
					//Long use_charge = srcDto.getSal_use_charge();
					Long use_charge = srcDto.getSad_ded_prem().longValue();
					double use_charge_tax_double =
						use_charge * srcDto.getSal_tax_rate() / (100 + srcDto.getSal_tax_rate());
					BigDecimal use_charge_tax_BD = new BigDecimal(String.valueOf(use_charge_tax_double));
					Long use_charge_tax = use_charge_tax_BD.setScale(0,BigDecimal.ROUND_HALF_UP).longValue();
					dstDto.setSal_sale_proceeds(dstDto.getSal_sale_proceeds() + use_charge);
					dstDto.setSal_consumption_tax(dstDto.getSal_consumption_tax() + use_charge_tax);
				}

				// チケットの売上調整（計上を取り消す、前受け金に加算する）
				if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(srcDto.getSad_tckt_kbn()) ||
						HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(srcDto.getSad_tckt_kbn())) {

					// チケット購入分を減額
					Integer buy_ticket = srcDto.getSad_proceeds();
					double buy_ticket_tax_double =
						buy_ticket * srcDto.getSal_tax_rate() / (100 + srcDto.getSal_tax_rate());
					BigDecimal buy_ticket_tax_BD = new BigDecimal(String.valueOf(buy_ticket_tax_double));
					Long buy_ticket_tax = buy_ticket_tax_BD.setScale(0, BigDecimal.ROUND_HALF_UP).longValue();
					if (deposit_flag == true) { // 【消費時売上計上型のみ】
						dstDto.setSal_sale_proceeds(dstDto.getSal_sale_proceeds() - buy_ticket);
						dstDto.setSal_consumption_tax(dstDto.getSal_consumption_tax() - buy_ticket_tax);
						//dstDto.setSal_deposit(dstDto.getSal_deposit() + buy_ticket);
						//dstDto.setSal_deposit(dstDto.getSal_deposit() + srcDto.getSad_goods_total());
						dstDto.setSal_deposit(dstDto.getSal_deposit() + srcDto.getSad_proceeds());
					}
				}
			}

			beforeSalesNo = srcDto.getSales_no();
			beforeSalesDetailNo = srcDto.getSales_details_no();

        	//組番号
			dstDto.setSalGroupNo(srcDto.getSalGroupNo());
        	//組客支払者会員番号
			dstDto.setSalKumikyakuPayerKaiinNo(srcDto.getSalKumikyakuPayerKaiinNo());
        	//合算回数
			dstDto.setSalCombineAddCount(srcDto.getSalCombineAddCount());
        	//クレジット合算回数
			dstDto.setSalCombineRenewCount(srcDto.getSalCombineRenewCount());
        	//合算会計回数（予約テーブル）
			dstDto.setRsvSalesCombineCnt(srcDto.getRsvSalesCombineCnt());

        	//返品元レシート番号
			dstDto.setSalReturnedResheetNo(srcDto.getSalReturnedResheetNo());
        	//返品元オフィスコード
			dstDto.setSalReturnedOfficeCd(srcDto.getSalReturnedOfficeCd());
        	//返品元端末ID
			dstDto.setSalReturnedTermId(srcDto.getSalReturnedTermId());

        	//解約販売済コースチケット番号
			dstDto.setCancelSalesCourseTicketsNo(srcDto.getCancelSalesCourseTicketsNo());
        	//解約販売済チャージチケット番号
			dstDto.setCancelSalesChargeTicketsNo(srcDto.getCancelSalesChargeTicketsNo());
			//売掛金入金チケット番号
			dstDto.setAccountsReceivableResheetNo(srcDto.getAccountsReceivableResheetNo());

		}

		// Mapから、データをdtoに入れて、ソートする
		for(SalesReportTotalUpDataDto dto : dstDtoItems) {
			dto.sortTaxGroupDataDtoItemsByTaxRate();
		}

		return dstDtoItems;

	}
	
	/**
	 * Returns the count of number of sales export for Synergy Japan
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startDate
	 * @param endDate
	 * @param showAccountReceivable
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return Integer
	 */
	public Integer selectSalesReportTotalUpDataCountForP1Dtask( Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, Timestamp endDate,
			String showAccountReceivable, Integer officeCd, String termId, Integer salesNo ) {
		
		// 経過日数
		long daysCount = 0;
		if (startDate != null && endDate != null) {
			daysCount = ((endDate.getTime() - startDate.getTime()) / 86400000) + 1;	// 86400000 = 1000 * 60 * 60 * 24
		}

		List<SalesReportTotalUpDto> srcDtoItems = this.salesReportTotalUpDao.selectSalesReportTotalUpData2(companyCd, tenpoGroupNo, startDate, daysCount,
				null, null, showAccountReceivable, officeCd, termId, salesNo);	
		Integer totalCount = 0;
		// データの詰め替え
		Integer beforeSalesNo = null;
		for(SalesReportTotalUpDto srcDto : srcDtoItems) {
			if(null == beforeSalesNo || false == beforeSalesNo.equals(srcDto.getSales_no())) {
				totalCount++;
			}
			beforeSalesNo = srcDto.getSales_no();
		}
		return totalCount;
	}

}