package jp.co.groony.hm.batch.statical.hmma.hmma024;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.ChargeTicketsDao;
import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dao.SalesChargeTicketsHistoryDao;
import jp.co.groony.hm.dao.SalesChargeTicketsUsedHistoryDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dto.ChargeTicketsDto;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryDto;
import jp.co.groony.hm.dto.SalesChargeTicketsUsedHistoryDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;

/**
 * チャージチケット加減算バッチ
 *
 * @author kakuta
 *
 */
public abstract class Hmma02494STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma02494STask.class);

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	// プレミア算出パーツ
	HashMap<String, Integer> premium_map = new HashMap<String, Integer>();
	public SalesDao salesDao;
	public SalesDetailsDao salesDetailsDao;

    /**
     * チャージチケットDAO
     */
    public ChargeTicketsDao chargeTicketsDao;

    /**
     * 販売済チャージチケットDAO
     */
    public SalesChargeTicketsDao salesChargeTicketsDao;

    /**
     * 販売済チャージチケット履歴DAO
     */
    public SalesChargeTicketsHistoryDao salesChargeTicketsHistoryDao;

    /**
     * 販売済チャージチケット利用済み履歴DAO
     */
    public SalesChargeTicketsUsedHistoryDao salesChargeTicketsUsedHistoryDao;


    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() throws IOException {

		clog.info("■■■■■チャージチケット加減算バッチSTART■■■■■");

		boolean wBootFlg = false;
		String wbootFilePath = hmProp.rPropStr("stask.hmma02494.wbootfile.path");

   		// チャージチケット加減算バッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "チャージチケット加減算バッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("■■■■■チャージチケット加減算バッチEND■■■■■");
			return;		//プロセス終了
		} else {
			//２重起動制御ファイルの生成
				Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
				fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
				fw.close();
				clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
		}

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			this.salesChargeTicketsProc();
		} catch (Exception e) {
			this.exceptionPrint(e);

		} finally {

	        //２重起動制御ファイルの削除
	        if(false == wBootFlg){
				try {
		    		GrFile.del(wbootFilePath);
		    		clog.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					exceptionPrint(e);
				}
	        }
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

	/**
	 * 販売済チャージチケット加減算処理
	 *
	 */
	public void salesChargeTicketsProc() {
		this.salesChargeTicketsAdd();
		this.salesChargeTicketsSubstract();
	}

	/**
	 * 販売済チャージチケット加算処理
	 *
	 */
	public void salesChargeTicketsAdd() {
		clog.info("■■■■■チャージチケット加算処理START■■■■■");

		List<SalesChargeTicketsHistoryDto> scthList = this.salesChargeTicketsHistoryDao.selectByProcessedFlgFlase();

		for(SalesChargeTicketsHistoryDto scthDto:scthList){

			ChargeTicketsDto ctDto =
				this.chargeTicketsDao.selectById(scthDto.getCompanyCd(), scthDto.getGoodsId());

			SalesChargeTicketsDto sctDto = this.salesChargeTicketsDao.selectById(
					scthDto.getCompanyCd(),
					scthDto.getSctOfficeCd(),
					scthDto.getSctTermId(),
					scthDto.getSalesChargeTicketsNo());

			//チャージチケットが無い（同期処理前）の場合、チャージしない（できないから）
			if(ctDto == null)continue;

			//---------------------
			//チャージチケット取得
			//---------------------

			//利用可能日数
			Integer limitDays = ctDto.getLimitDays();

			//---------------------------
			//販売済チャージチケット取得
			//---------------------------

			//最新チャージ年月日
			//Timestamp lastestChargeDate = sctDto.getLastestChargeDate();

			//利用期限
			//Timestamp limitDate = sctDto.getLimitDate();

			//購入金額累計
			Integer totalPurchasePrice = sctDto.getTotalPurchasePrice();
			if(totalPurchasePrice == null)totalPurchasePrice = 0;

			//購入金額累計[現金]
			Integer totalPurchasePriceCash = sctDto.getTotalPurchasePriceCash();
			if(totalPurchasePriceCash == null)totalPurchasePriceCash = 0;

			//購入金額累計[クレジット]
			Integer totalPurchasePriceCredit = sctDto.getTotalPurchasePriceCredit();
			if(totalPurchasePriceCredit == null)totalPurchasePriceCredit = 0;

			//購入金額累計[金券]
			Integer totalPurchasePriceTicket = sctDto.getTotalPurchasePriceTicket();
			if(totalPurchasePriceTicket == null)totalPurchasePriceTicket = 0;

			//購入金額累計[売掛金]
			Integer totalPurchasePriceReceivable = sctDto.getTotalPurchasePriceReceivable();
			if(totalPurchasePriceReceivable == null)totalPurchasePriceReceivable = 0;

			//利用ポイント累計
			Integer totalUsePoint = sctDto.getTotalUsePoint();
			if(totalUsePoint == null)totalUsePoint = 0;

			//割引額累計
			Integer totalDiscount = sctDto.getTotalDiscount();
			if(totalDiscount == null)totalDiscount = 0;

			//会計割引額累計
			Integer totalDiscountSales = sctDto.getTotalDiscountSales();
			if(totalDiscountSales == null)totalDiscountSales = 0;

			//商品割引額累計
			Integer totalDiscountGoods = sctDto.getTotalDiscountGoods();
			if(totalDiscountGoods == null)totalDiscountGoods = 0;

			//会計クーポン割引額累計
			Integer totalDiscountCouponSales = sctDto.getTotalDiscountCouponSales();
			if(totalDiscountCouponSales == null)totalDiscountCouponSales = 0;

			//商品クーポン割引額累計
			Integer totalDiscountCouponGoods = sctDto.getTotalDiscountCouponGoods();
			if(totalDiscountCouponGoods == null)totalDiscountCouponGoods = 0;

			//特定名目会計割引金額累計
			Integer totalSpecialDiscountSalse = sctDto.getTotalSpecialDiscountSales();
			if(totalSpecialDiscountSalse == null)totalSpecialDiscountSalse = 0;

			//特定名目会計割引金額累計
			Integer totalSpecialDiscountGoods = sctDto.getTotalSpecialDiscountGoods();
			if(totalSpecialDiscountGoods == null)totalSpecialDiscountGoods = 0;

			//割引券会計割引金額累計
			Integer totalDiscountTicketSalse = sctDto.getTotalDiscountTicketSales();
			if(totalDiscountTicketSalse == null)totalDiscountTicketSalse = 0;

			//割引券会計割引金額累計
			Integer totalDiscountTicketGoods = sctDto.getTotalDiscountTicketGoods();
			if(totalDiscountTicketGoods == null)totalDiscountTicketGoods = 0;

			//利用可能金額累計
			Integer totalAvailablePrice = sctDto.getTotalAvailablePrice();
			if(totalAvailablePrice == null)totalAvailablePrice = 0;

			//マイレージ割引
			Integer totalDiscountKm = sctDto.getTotalDiscountKm();
			if(totalDiscountKm == null) totalDiscountKm = 0;

			//-------------------------------
			//販売済チャージチケット履歴取得
			//-------------------------------

			//チャージ年月日
			Timestamp chargeDate = scthDto.getChargeDate();

			//購入金額取得
			Integer purchasePrice = scthDto.getPurchasePrice();
			if(purchasePrice == null)totalPurchasePrice = 0;

			//購入金額[現金]取得
			Integer purchasePriceCash = scthDto.getPurchasePriceCash();
			if(purchasePriceCash == null)purchasePriceCash = 0;

			//購入金額[クレジット]取得
			Integer purchasePriceCredit = scthDto.getPurchasePriceCredit();
			if(purchasePriceCredit == null)purchasePriceCredit = 0;

			//購入金額累計[金券]
			Integer purchasePriceTicket = scthDto.getPurchasePriceTicket();
			if(purchasePriceTicket == null)purchasePriceTicket = 0;

			//購入金額累計[売掛金]
			Integer purchasePriceReceivable = scthDto.getPurchasePriceReceivable();
			if(purchasePriceReceivable == null)purchasePriceReceivable = 0;

			//利用ポイント
			Integer usePoint = scthDto.getUsePoint();
			if(usePoint == null)usePoint = 0;

			//割引額
			Integer discount = scthDto.getDiscount();
			if(discount == null)discount = 0;

			//会計割引額
			Integer discountSales = scthDto.getDiscountSales();
			if(discountSales == null)discountSales = 0;

			//商品割引額
			Integer discountGoods = scthDto.getDiscountGoods();
			if(discountGoods == null)discountGoods = 0;

			//会計クーポン割引額
			Integer discountCouponSales = scthDto.getDiscountCouponSales();
			if(discountCouponSales == null)discountCouponSales = 0;

			//商品クーポン割引額
			Integer discountCouponGoods = scthDto.getDiscountCouponGoods();
			if(discountCouponGoods == null)discountCouponGoods = 0;

			//特定名目会計割引金額
			Integer specialDiscountSalse = scthDto.getSpecialDiscountSales();
			if(specialDiscountSalse == null)specialDiscountSalse = 0;

			//特定名目商品割引金額
			Integer specialDiscountGoods = scthDto.getSpecialDiscountGoods();
			if(specialDiscountGoods == null)specialDiscountGoods = 0;

			//割引券会計割引金額
			Integer discountTicketSalse = scthDto.getDiscountTicketSales();
			if(discountTicketSalse == null)discountTicketSalse = 0;

			//割引券商品割引金額
			Integer discountTicketGoods = scthDto.getDiscountTicketGoods();
			if(discountTicketGoods == null)discountTicketGoods = 0;

			//利用可能金額
			Integer availablePrice = scthDto.getAvailablePrice();
			if(availablePrice == null)availablePrice = 0;

			//マイレージ割引額
			Integer discountKm = scthDto.getDiscountKm();
			if(discountKm == null) discountKm = 0;

			//-----------------------------
			//販売済チャージチケットに設定
			//-----------------------------

			//最新チャージ年月日・利用期限
			Timestamp maxChargeDate = this.salesChargeTicketsHistoryDao.selectMaxChargeDate(scthDto.getCompanyCd(), scthDto.getSctOfficeCd(), scthDto.getSctTermId(), scthDto.getSalesChargeTicketsNo());
			if (maxChargeDate != null) {

    			sctDto.setLastestChargeDate(maxChargeDate);

    			if (limitDays != null && limitDays != 0) {
    				sctDto.setLimitDate(GrDate.addDate(GrDate.rdownTimestamp(sctDto.getLastestChargeDate(), "HOUR"), limitDays));
    			} else {
    				sctDto.setLimitDate(null);
    			}
			}

			//購入金額累計
			sctDto.setTotalPurchasePrice(totalPurchasePrice + purchasePrice);

			//購入金額累計[現金]
			sctDto.setTotalPurchasePriceCash(totalPurchasePriceCash + purchasePriceCash);

			//購入金額累計[クレジット]
			sctDto.setTotalPurchasePriceCredit(totalPurchasePriceCredit + purchasePriceCredit);

			//購入金額累計[金券]
			sctDto.setTotalPurchasePriceTicket(totalPurchasePriceTicket + purchasePriceTicket);

			//購入金額累計[売掛金]
			sctDto.setTotalPurchasePriceReceivable(totalPurchasePriceReceivable + purchasePriceReceivable);

			//利用ポイント累計
			sctDto.setTotalUsePoint(totalUsePoint + usePoint);

			//割引額累計
			sctDto.setTotalDiscount(totalDiscount + discount);

			//会計割引額累計
			sctDto.setTotalDiscountSales(totalDiscountSales + discountSales);

			//商品割引額累計
			sctDto.setTotalDiscountGoods(totalDiscountGoods + discountGoods);

			//会計クーポン割引額累計
			sctDto.setTotalDiscountCouponSales(totalDiscountCouponSales + discountCouponSales);

			//商品クーポン割引額累計
			sctDto.setTotalDiscountCouponGoods(totalDiscountCouponGoods + discountCouponGoods);

			//特定名目会計割引金額累計
			sctDto.setTotalSpecialDiscountSales(totalSpecialDiscountSalse + specialDiscountSalse);

			//特定名目商品割引金額累計
			sctDto.setTotalSpecialDiscountGoods(totalSpecialDiscountGoods + specialDiscountGoods);

			//割引券会計割引金額累計
			sctDto.setTotalDiscountTicketSales(totalDiscountTicketSalse + discountTicketSalse);

			//割引券商品割引金額累計
			sctDto.setTotalDiscountTicketGoods(totalDiscountTicketGoods + discountTicketGoods);

			//利用可能金額累計
			sctDto.setTotalAvailablePrice(totalAvailablePrice + availablePrice);

			// 利用可能プレミア
			sctDto.setPremiumTotal(
					sctDto.getTotalAvailablePrice() - sctDto.getTotalPurchasePrice());

			// マイレージ割引
			sctDto.setTotalDiscountKm(totalDiscountKm + discountKm);

			//更新ユーザー設定
			sctDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);

			//ポイントの更新ログを残す
			clog.info("加算チャージチケット：" +
					  "会社コード［" + sctDto.getCompanyCd() + "］" +
					  "店舗コード［" + sctDto.getOfficeCd() + "］" +
					  "端末ID［" + sctDto.getTermId() + "］" +
					  "販売済チャージチケット番号［" + sctDto.getSalesChargeTicketsNo() + "］" +
					  "購入金額累計［" + sctDto.getTotalPurchasePrice() + "］" +
					  "利用可能金額累計［" + sctDto.getTotalAvailablePrice() + "］" +
					  "利用可能プレミア［" + sctDto.getPremiumTotal() + "］" +
					  "加算チャージ：" +
					  "会社コード［" + scthDto.getCompanyCd() + "］" +
					  "店舗コード［" + scthDto.getOfficeCd() + "］" +
					  "端末ID［" + scthDto.getTermId() + "］" +
					  "レシート番号［" + scthDto.getSalesNo() + "］" +
					  "売上明細NO［" + scthDto.getSalesDetailsNo() + "］" +
					  "購入金額［" + scthDto.getPurchasePrice() + "］" +
					  "利用可能金額［" + scthDto.getAvailablePrice() + "］");

			//販売済チャージチケットの更新
			this.salesChargeTicketsDao.update(sctDto);

			//処理済フラグを処理済(true)に設定
			scthDto.setProcessedFlg(true);
			//更新ユーザー設定
			scthDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			//販売済チャージチケット履歴の更新
			this.salesChargeTicketsHistoryDao.update(scthDto);
		}

		clog.info("■■■■■チャージチケット加算処理END■■■■■");
	}

	/**
	 * 販売済チャージチケット減算処理
	 *
	 */
	public void salesChargeTicketsSubstract() {
		clog.info("■■■■■チャージチケット減算処理START■■■■■");

		List<SalesChargeTicketsUsedHistoryDto> sctuhList = this.salesChargeTicketsUsedHistoryDao.selectByProcessedFlgFlase();

		for(SalesChargeTicketsUsedHistoryDto sctuhDto:sctuhList){

			SalesChargeTicketsDto sctDto = this.salesChargeTicketsDao.selectById(
					sctuhDto.getCompanyCd(),
					sctuhDto.getSctOfficeCd(),
					sctuhDto.getSctTermId(),
					sctuhDto.getSalesChargeTicketsNo());

			//販売済チャージチケットが無い（同期処理前）の場合、チャージしない（できないから）
			if(sctDto == null)continue;

			//---------------------------
			//販売済チャージチケット取得
			//---------------------------

			//利用済み金額累計
			Integer totalUsedPrice = sctDto.getTotalUsedPrice();
			if(totalUsedPrice == null)totalUsedPrice = 0;

			//---------------------------------------
			//販売済チャージチケット利用済み履歴取得
			//---------------------------------------

			//利用済み金額
			Integer usedPrice = sctuhDto.getUsedPrice();
			if(usedPrice == null)usedPrice = 0;

			//-----------------------------
			//販売済チャージチケットに設定
			//-----------------------------

			//利用済み金額累計
			sctDto.setTotalUsedPrice(totalUsedPrice + usedPrice);

			// 利用済みプレミア金額累計(丸めは切り上げ:ceil ※切捨ては:floor)
			Double usedOutOfPremiumDouble =
				Math.ceil((double)((sctDto.getTotalAvailablePrice() - sctDto.getTotalPurchasePrice()) * usedPrice)
								  / sctDto.getTotalAvailablePrice());
			Integer usedOutOfPremium = usedOutOfPremiumDouble.intValue();

			// 今回消費するプレミア金額の残高があるかを確認
			Integer premiumDraw = sctDto.getPremiumTotal() - sctDto.getPremiumUse();
			if (premiumDraw < usedOutOfPremium) {
				usedOutOfPremium = premiumDraw;
			}
			sctDto.setPremiumUse(sctDto.getPremiumUse() + usedOutOfPremium);

			// 利用済みプレミア金額累計の積み上げ（売上№単位）
			String hash_key = String.format("%1$05d", sctuhDto.getCompanyCd().intValue())
							+ String.format("%1$05d", sctuhDto.getOfficeCd().intValue())
							+ String.format("%1$010d", sctuhDto.getSalesNo().intValue())
							+ sctuhDto.getTermId();
			Integer pool_premium = usedOutOfPremium;
			if (premium_map.containsKey(hash_key)) {
				pool_premium += premium_map.get(hash_key);
			}
			premium_map.put(hash_key, pool_premium);

			//更新ユーザー設定
			sctDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);

			//ポイントの更新ログを残す
			clog.info("減算チャージチケット：" +
					  "会社コード［" + sctDto.getCompanyCd() + "］" +
					  "店舗コード［" + sctDto.getOfficeCd() + "］" +
					  "端末ID［" + sctDto.getTermId() + "］" +
					  "販売済チャージチケット番号［" + sctDto.getSalesChargeTicketsNo() + "］" +
					  "利用済み金額累計［" + sctDto.getTotalUsedPrice() + "］" +
					  "利用済みプレミア［" + sctDto.getPremiumUse() + "］" +
					  "減算チャージ：" +
					  "会社コード［" + sctuhDto.getCompanyCd() + "］" +
					  "店舗コード［" + sctuhDto.getOfficeCd() + "］" +
					  "端末ID［" + sctuhDto.getTermId() + "］" +
					  "レシート番号［" + sctuhDto.getSalesNo() + "］" +
					  "販売済チャージチケット利用済み履歴番号［" + sctuhDto.getSctuhNo() + "］" +
					  "利用済み金額［" + sctuhDto.getUsedPrice() + "］");

			//販売済チャージチケット更新
			this.salesChargeTicketsDao.update(sctDto);

			//処理済フラグを処理済(true)に設定
			sctuhDto.setProcessedFlg(true);
			//更新ユーザー設定
			sctuhDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			//販売済チャージチケット利用履歴の更新
			this.salesChargeTicketsUsedHistoryDao.update(sctuhDto);

		}

		this.salesDetailAdjust();

		clog.info("■■■■■チャージチケット減算処理END■■■■■");
	}

	/**
	 * 売上テーブル単位に分配されたプレミア消化分を売上明細テーブル単位に配分する。
	 */
	public void salesDetailAdjust() {
		clog.info("■■■■■プレミア消化分の売上明細単位配分処理START■■■■■");

		for (Map.Entry<String, Integer> e : premium_map.entrySet()) {

			// 売上テーブル単位の情報を収集する
			Integer company_cd = Integer.valueOf(e.getKey().substring(0, 5)).intValue();
			Integer office_cd = Integer.valueOf(e.getKey().substring(5, 10)).intValue();
			Integer sales_no = Integer.valueOf(e.getKey().substring(10, 20)).intValue();
			String term_id = e.getKey().substring(20);
			SalesDto salesDto = this.salesDao.selectById(company_cd, office_cd, term_id, sales_no);
			Integer sales_use_charge = salesDto.getSalUseCharge(); // Salesの利用チャージ
			Integer sales_use_premium = e.getValue(); // Salesの利用チャージに対するプレミア分
			Integer sales_use_premium_draw = sales_use_premium; // 売上全体のプレミア残高
			List<SalesDetailsDto> salesDetailsList =
				this.salesDetailsDao.selectBySalesNoSortCharge(company_cd, office_cd, term_id, sales_no);
			salesDto.getSalConsumptionTaxRate();

			// 売上テーブル単位の情報のログを残す
			if (salesDetailsList == null) continue;
			clog.info("売上テーブル単位の情報：" +
					  "会社コード［" + company_cd + "］" +
					  "店舗コード［" + office_cd + "］" +
					  "端末ID［" + term_id + "］" +
					  "レシート番号［" + sales_no + "］" +
					  "売上全体の利用チャージ［" + sales_use_charge + "］" +
					  "売上全体のプレミア消化［" + sales_use_premium + "］" +
					  "売上明細件数［" + salesDetailsList.size() + "］");

			// 売上明細テーブル単位の情報を収集する
			for (SalesDetailsDto salesDetailsDto : salesDetailsList) {
				Integer sad_use_charge = salesDetailsDto.getSadUseCharge();
				Double premiun_per = (double)sad_use_charge / (double)sales_use_charge;
				Integer sad_use_premium = (int)(Math.round((double) (premiun_per * sales_use_premium)));
				if (sales_use_premium_draw < sad_use_premium) {
					sad_use_premium = sales_use_premium_draw;
				}
				salesDetailsDto.setSadUsePremium(sad_use_premium);
				sales_use_premium_draw -= sad_use_premium;

				// 売上明細テーブル単位のログを残す
				clog.info("売上明細テーブル単位の情報：" +
						  "会社コード［" + salesDetailsDto.getCompanyCd() + "］" +
						  "店舗コード［" + salesDetailsDto.getOfficeCd() + "］" +
						  "端末ID［" + salesDetailsDto.getSadTermId() + "］" +
						  "レシート番号［" + salesDetailsDto.getSalesNo() + "］" +
						  "売上明細NO［" + salesDetailsDto.getSalesDetailsNo() + "］" +
						  "売上明細の利用チャージ［" + salesDetailsDto.getSadUseCharge() + "］" +
						  "売上明細のプレミア消化［" + salesDetailsDto.getSadUsePremium() + "］" +
						  "処理後：売上全体のプレミア残高［" + sales_use_premium_draw + "］");
			}

			// 端数分（売上全体のプレミア残高）を処理する
			for (SalesDetailsDto salesDetailsDto : salesDetailsList) {
				if (sales_use_premium_draw > 0) {
					salesDetailsDto.setSadUsePremium(salesDetailsDto.getSadUsePremium() + 1);
					sales_use_premium_draw--;

					// 端数処理のログを残す
					clog.info("１円の端数を処理[１円足す]：" +
							  "会社コード［" + salesDetailsDto.getCompanyCd() + "］" +
							  "店舗コード［" + salesDetailsDto.getOfficeCd() + "］" +
							  "端末ID［" + salesDetailsDto.getSadTermId() + "］" +
							  "レシート番号［" + salesDetailsDto.getSalesNo() + "］" +
							  "売上明細NO［" + salesDetailsDto.getSalesDetailsNo() + "］" +
							  "売上明細の利用チャージ［" + salesDetailsDto.getSadUseCharge() + "］" +
							  "処理後：売上明細のプレミア消化［" + salesDetailsDto.getSadUsePremium() + "］");
				} else if (sales_use_premium_draw < 0) {
					salesDetailsDto.setSadUsePremium(salesDetailsDto.getSadUsePremium() - 1);
					sales_use_premium_draw++;

					// 端数処理のログを残す
					clog.info("１円の端数を処理[１円引く]：" +
							  "会社コード［" + salesDetailsDto.getCompanyCd() + "］" +
							  "店舗コード［" + salesDetailsDto.getOfficeCd() + "］" +
							  "端末ID［" + salesDetailsDto.getSadTermId() + "］" +
							  "レシート番号［" + salesDetailsDto.getSalesNo() + "］" +
							  "売上明細NO［" + salesDetailsDto.getSalesDetailsNo() + "］" +
							  "売上明細の利用チャージ［" + salesDetailsDto.getSadUseCharge() + "］" +
							  "処理後：売上明細のプレミア消化［" + salesDetailsDto.getSadUsePremium() + "］");
				}
				salesDetailsDto.setSadDeductPremium(
						salesDetailsDto.getSadUseCharge() - salesDetailsDto.getSadUsePremium());

				// 消費税の算出（内税）
				Integer excluding_tax = (int) (Math.ceil((double) ((double) salesDetailsDto.getSadDeductPremium()
						/ (100 + salesDto.getSalConsumptionTaxRate()) * 100)));
				salesDetailsDto.setSadDeductTaxPremium(salesDetailsDto.getSadDeductPremium() - excluding_tax);

				// 更新ユーザー設定
				salesDetailsDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);

				// 売上明細テーブルの更新
				this.salesDetailsDao.update(salesDetailsDto);
			}
		}

		clog.info("■■■■■プレミア消化分の売上明細単位配分処理END■■■■■");
	}

    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
    	clog.error("############################################################");
    	clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
        	clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }
}
