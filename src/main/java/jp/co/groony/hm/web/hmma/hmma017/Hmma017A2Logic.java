/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma017;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CardSettlementInfoDao;
import jp.co.groony.hm.dao.CashbookDao;
import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dao.HirePurchaseDetailsCreditDao;
import jp.co.groony.hm.dao.HirePurchaseDetailsDao;
import jp.co.groony.hm.dao.HirePurchaseDetailsTicketDao;
import jp.co.groony.hm.dao.HirePurchaseImportDao;
import jp.co.groony.hm.dao.HirePurchaseImportDetailsCreditDao;
import jp.co.groony.hm.dao.HirePurchaseImportDetailsDao;
import jp.co.groony.hm.dao.HirePurchaseImportDetailsTicketDao;
import jp.co.groony.hm.dao.HirePurchaseReceiptDao;
import jp.co.groony.hm.dao.HirePurchaseSalesTicketDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dao.SalesTaxDao;
import jp.co.groony.hm.dto.CashbookDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HirePurchaseDetailsCreditDto;
import jp.co.groony.hm.dto.HirePurchaseDetailsDto;
import jp.co.groony.hm.dto.HirePurchaseDetailsTicketDto;
import jp.co.groony.hm.dto.HirePurchaseDto;
import jp.co.groony.hm.dto.HirePurchaseImportDetailsCreditDto;
import jp.co.groony.hm.dto.HirePurchaseImportDetailsDto;
import jp.co.groony.hm.dto.HirePurchaseImportDetailsTicketDto;
import jp.co.groony.hm.dto.HirePurchaseImportDto;
import jp.co.groony.hm.dto.HirePurchaseReceiptDto;
import jp.co.groony.hm.dto.HirePurchaseSalesTicketDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesTaxDto;
import jp.co.groony.util.GrDate;

/**
 * 未払い商品一覧 ロジック
 *
 * @author t.minamikawa
 */
public class Hmma017A2Logic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 売上消費税DAO
	 */
	public transient SalesTaxDao salesTaxDao;

	/**
	 * 分割払レシートDAO
	 */
	public transient HirePurchaseReceiptDao hirePurchaseReceiptDao;

	/**
	 * 分割払DAO
	 */
	public transient HirePurchaseDao hirePurchaseDao;

	/**
	 * 売掛金支払履歴DAO
	 */
	public transient HirePurchaseDetailsDao hirePurchaseDetailsDao;

	/**
	 * インポート売掛金DAO
	 */
	public transient HirePurchaseImportDao hirePurchaseImportDao;

	/**
	 * インポート売掛金支払履歴DAO
	 */
	public transient HirePurchaseImportDetailsDao hirePurchaseImportDetailsDao;

	/**
	 * 顧客DAO
	 */
//	public transient KokyakuDao kokyakuDao;

	/**
	 * POS管理（会社単位）DAO
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * クレジットカード決済情報DAO
	 */
	public transient CardSettlementInfoDao cardSettlementInfoDao;

	/**
	 * 売掛金支払履歴（クレジットカード・電子マネー）DAO
	 */
	public transient HirePurchaseDetailsCreditDao hirePurchaseDetailsCreditDao;

	/**
	 * インポート売掛金支払履歴（クレジットカード・電子マネー）DAO
	 */
	public transient HirePurchaseImportDetailsCreditDao hirePurchaseImportDetailsCreditDao;

	/**
	 * 売掛金支払履歴（商品券）DAO
	 */
	public transient HirePurchaseDetailsTicketDao hirePurchaseDetailsTicketDao;

	/**
	 * インポート売掛金支払履歴（商品券）DAO
	 */
	public transient HirePurchaseImportDetailsTicketDao hirePurchaseImportDetailsTicketDao;

	/**
	 * 売掛金支払（商品券）DAO
	 */
	public transient HirePurchaseSalesTicketDao hirePurchaseSalesTicketDao;

	/**
	 * 出納簿DAO
	 */
	public transient CashbookDao cashbookDao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

//	/**
//	 * 履歴数を取得
//	 * @param companyCd
//	 * @param kaiinNo
//	 * @return
//	 */
//	public Integer selectAcountsReceivableGoodsPaymentCount(Integer companyCd, Integer officeCd, String termId, Integer salesNo,Integer salesDetailsNo){
//
//		Integer ret = null;
//		ret = this.hirePurchaseDetailsDao.selectAcountsReceivableGoodsPaymentCount(companyCd, officeCd, termId, salesNo,salesDetailsNo);
//		return ret;
//	}

	/**
	 * 顧客情報を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public KokyakuDto getKyaNameByKyaNo(Integer companyCd, String kaiinNo){

		KokyakuDto ret = null;
		ret = this.kokyakuDao.selectByCoKyaNo(companyCd, kaiinNo);
		return ret;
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
	 * 売掛入金取消
	 * @param hpdDto
	 * @param huDto
	 * @return 売掛金支払回
	 */
	public Integer hirePurchaseDetailsCancel(HirePurchaseDetailsDto hpdDto, HansokuUserDto huDto) {

		if (hpdDto == null || hpdDto.isCancelFromReceivableFlag() || hpdDto.isCancelToReceivableFlag()) {
			return null;
		}

		Timestamp now = GrDate.getSysTimestamp();

		//--------------------
		//売掛元売上更新
		//--------------------
		updateSales(hpdDto, huDto);

		//--------------------
		//売掛元売上明細更新
		//--------------------
		updateSalesDetails(hpdDto, huDto);

		//--------------------
		//売上登録
		//--------------------
		insertSales(hpdDto, huDto, now);

		// 登録売上番号
		Integer regSalesNo = salesDao.getCurrvalSalesNoSeq();

		//--------------------
		//売上消費税登録
		//--------------------
		insertSalesTax(hpdDto, huDto, now, regSalesNo);

		//--------------------
		//分割払レシート登録
		//--------------------
		insertHirePurchaseReceipt(hpdDto, huDto, now, regSalesNo);

		HirePurchaseDto hp = hirePurchaseDao.selectById(
				hpdDto.getCompanyCd(),
				hpdDto.getOfficeCd(),
				hpdDto.getTermId(),
				hpdDto.getSalesNo(),
				hpdDto.getSalesDetailsNo());
		HirePurchaseDetailsDto hpd = hirePurchaseDetailsDao.selectById(
				hpdDto.getCompanyCd(),
				hpdDto.getOfficeCd(),
				hpdDto.getTermId(),
				hpdDto.getSalesNo(),
				hpdDto.getSalesDetailsNo(),
				hp.getPaidCount() + 1);

		//--------------------
		//売掛金支払履歴登録(取消先）
		//--------------------
		boolean insHpdFlg = false;
		if (hpd == null) {
			insHpdFlg = true;
			hpd = new HirePurchaseDetailsDto();
			//会社コード
			hpd.setCompanyCd(hpdDto.getCompanyCd());
			//店舗コード
			hpd.setOfficeCd(hpdDto.getOfficeCd());
			//端末ID
			hpd.setTermId(hpdDto.getTermId());
			//レシート番号
			hpd.setSalesNo(hpdDto.getSalesNo());
			//売上明細NO
			hpd.setSalesDetailsNo(hpdDto.getSalesDetailsNo());
			//売掛金支払回
			hpd.setHpRoundNo(hp.getPaidCount() + 1);
			//レシートフォーマット
			hpd.setReceivableReceiptFormat(1);
			//売掛金
			hpd.setReceivable(hp.getReceivable());
			//登録ユーザ
			hpd.setRegUser(hpdDto.getRegUser());
			//登録日付
			hpd.setRegDate(GrDate.getSysTimestamp());
		}
		//売掛金支払店舗コード
		hpd.setReceivableOfficeCd(hpdDto.getReceivableOfficeCd());
		//売掛金支払端末ID
		hpd.setReceivableTermId("0");
		//売掛金支払レシート番号
		hpd.setReceivableSalesNo(regSalesNo);
		//売掛金支払レシート順序
		hpd.setReceivableReceiptOrder(hp.getPaidCount() + 1);
		//売掛金支払[現金]
		hpd.setReceivableCash(-hpdDto.getReceivableCash());
		//売掛金支払[クレジット]
		hpd.setReceivableCredit(-hpdDto.getReceivableCredit());
		//売掛金支払[金券]
		hpd.setReceivableTicket(-hpdDto.getReceivableTicket());
		//売掛金支払日
		hpd.setReceivableDate(hpdDto.getReceivableDate());
		//送金金額
		hpd.setReceivableRemittance(-hpdDto.getReceivableRemittance());
		//振込金額
		hpd.setReceivableTransfer(-hpdDto.getReceivableTransfer());
		//振替金額
		hpd.setReceivableChange(-hpdDto.getReceivableChange());
		//売掛入金取消元フラグ
		hpd.setCancelToReceivableFlag(false);
		//売掛入金取消先支払回
		hpd.setCancelFromRoundNo(null);
		//売掛入金取消先フラグ
		hpd.setCancelToReceivableFlag(true);
		//売掛入金取消元支払回
		hpd.setCancelFromRoundNo(hpdDto.getHpRoundNo());
		//売掛入金取消ユーザ
		hpd.setCancelUser(huDto.getHaUserId());
		//売掛入金取消日時
		hpd.setCancelDate(now);
		//更新ユーザ
		hpd.setUpdUser(hpdDto.getRegUser());

		if (insHpdFlg) {
			//更新日時
			hpd.setTimestamp(now);
			hirePurchaseDetailsDao.insert(hpd);
		} else {
			hirePurchaseDetailsDao.update(hpd);
		}

		//--------------------
		//売掛金支払履歴登録（売掛分）
		//--------------------
		{
			HirePurchaseDetailsDto e = new HirePurchaseDetailsDto();
			//会社コード
			e.setCompanyCd(hpd.getCompanyCd());
			//店舗コード
			e.setOfficeCd(hpd.getOfficeCd());
			//端末ID
			e.setTermId(hpd.getTermId());
			//レシート番号
			e.setSalesNo(hpd.getSalesNo());
			//売上明細NO
			e.setSalesDetailsNo(hpd.getSalesDetailsNo());
			//売掛金支払回
			e.setHpRoundNo(hpd.getHpRoundNo() + 1);
			//売掛金支払店舗コード
			e.setReceivableOfficeCd(0);
			//売掛金支払端末ID
			e.setReceivableTermId(null);
			//売掛金支払レシート番号
			e.setReceivableSalesNo(0);
			//売掛金支払レシート順序
			e.setReceivableReceiptOrder(0);
			//レシートフォーマット
			e.setReceivableReceiptFormat(1);
			//売掛金
			e.setReceivable(hp.getReceivable() + (hpdDto.getReceivableCash() + hpdDto.getReceivableCredit() + hpdDto.getReceivableTicket()
				+ hpdDto.getReceivableRemittance() + hpdDto.getReceivableTransfer() + hpdDto.getReceivableChange()));
			//売掛金支払[現金]
			e.setReceivableCash(0);
			//売掛金支払[クレジット]
			e.setReceivableCredit(0);
			//売掛金支払[金券]
			e.setReceivableTicket(0);
			//売掛金支払日
			e.setReceivableDate(null);
			//削除フラグ
			e.setDeleteFlg(false);
			//登録ユーザ
			e.setRegUser(huDto.getHaUserId());
			//登録日時
			e.setRegDate(now);
			//更新ユーザ
			e.setUpdUser(huDto.getHaUserId());
			//更新日時
			e.setTimestamp(now);
			//送金金額
			e.setReceivableRemittance(0);
			//振込金額
			e.setReceivableTransfer(0);
			//振替金額
			e.setReceivableChange(0);
			//チケット解約フラグ
			e.setCancelTicketFlag(false);
			//売掛入金取消元フラグ
			hpd.setCancelToReceivableFlag(false);
			//売掛入金取消先支払回
			hpd.setCancelFromRoundNo(null);
			//売掛入金取消先フラグ
			hpd.setCancelToReceivableFlag(false);
			//売掛入金取消元支払回
			hpd.setCancelFromRoundNo(null);
			//売掛入金取消ユーザ
			e.setCancelUser(null);
			//売掛入金取消日時
			e.setCancelDate(null);

			hirePurchaseDetailsDao.insert(e);
		}

		//--------------------
		//売掛金支払履歴更新(取消元）
		//--------------------
		//売掛入金取消元フラグ
		hpdDto.setCancelFromReceivableFlag(true);
		//売掛入金取消先支払回
		hpdDto.setCancelToRoundNo(hpd.getHpRoundNo());
		//売掛入金取消ユーザ
		hpdDto.setCancelUser(huDto.getHaUserId());
		//売掛入金取消日時
		hpdDto.setCancelDate(now);
		//更新ユーザ
		hpdDto.setUpdUser(huDto.getHaUserId());

		hirePurchaseDetailsDao.update(hpdDto);

		//--------------------
		//分割払更新
		//--------------------
		//支払済回数 (頭金含まず)
		hp.setPaidCount(hp.getPaidCount() + 1);
		//支払済金額 (頭金含む)
		hp.setPaidTotal(hp.getPaidTotal() - (hpdDto.getReceivableCash() + hpdDto.getReceivableCredit() + hpdDto.getReceivableTicket()
			+ hpdDto.getReceivableRemittance() + hpdDto.getReceivableTransfer() + hpdDto.getReceivableChange()));
		//売掛金
		hp.setReceivable(hp.getReceivable() + (hpdDto.getReceivableCash() + hpdDto.getReceivableCredit() + hpdDto.getReceivableTicket()
			+ hpdDto.getReceivableRemittance() + hpdDto.getReceivableTransfer() + hpdDto.getReceivableChange()));
		//売掛金支払[現金]
		hp.setReceivableCash(hp.getReceivableCash() - hpdDto.getReceivableCash());
		//売掛金支払[クレジット]
		hp.setReceivableCredit(hp.getReceivableCredit() - hpdDto.getReceivableCredit());
		//売掛金支払[金券]
		hp.setReceivableTicket(hp.getReceivableTicket() - hpdDto.getReceivableTicket());
		//送金金額
		hp.setReceivableRemittance(hp.getReceivableRemittance() - hpdDto.getReceivableRemittance());
		//振込金額
		hp.setReceivableTransfer(hp.getReceivableTransfer() - hpdDto.getReceivableTransfer());
		//振替金額
		hp.setReceivableChange(hp.getReceivableChange() - hpdDto.getReceivableChange());
		//最新支払日
		hp.setReceivableLastUpdate(hirePurchaseDetailsDao.getReceivableDateMax(hp.getCompanyCd(), hp.getOfficeCd(), hp.getTermId(),
				hp.getSalesNo(), hp.getSalesDetailsNo()));
		//売掛金支払完了日
		hp.setReceivableCompletedDate(null);
		//売掛金支払完了フラグ
		hp.setReceivableCompletedFlg(false);
		//更新ユーザ
		hp.setUpdUser(huDto.getHaUserId());
		hirePurchaseDao.update(hp);

		//--------------------
		//売掛金支払履歴（クレジットカード・電子マネー）の取消し
		//--------------------
		List<HirePurchaseDetailsCreditDto> creditList = hirePurchaseDetailsCreditDao.selectByRound(hpdDto.getCompanyCd(), hpdDto.getOfficeCd(), hpdDto.getTermId(), hpdDto.getSalesNo(), hpdDto.getSalesDetailsNo(), hpdDto.getHpRoundNo());
		if (creditList != null && creditList.size() > 0) {
			String regUser = huDto.getHaUserId();
			Timestamp regDate = GrDate.getSysTimestamp();
			for (HirePurchaseDetailsCreditDto credit : creditList) {
				credit.setHpRoundNo(hp.getPaidCount());
				credit.setDeposit(-1 * credit.getDeposit());
				credit.setRegUser(regUser);
				credit.setRegDate(regDate);
				credit.setUpdUser(regUser);
				credit.setUpdDate(regDate);
				hirePurchaseDetailsCreditDao.insert(credit);
			}
		}

		//--------------------
		//売掛金支払履歴（商品券）の取消し
		//--------------------
		List<HirePurchaseDetailsTicketDto> ticketList = hirePurchaseDetailsTicketDao.selectByRound(hpdDto.getCompanyCd(), hpdDto.getOfficeCd(), hpdDto.getTermId(), hpdDto.getSalesNo(), hpdDto.getSalesDetailsNo(), hpdDto.getHpRoundNo());
		if (ticketList != null && ticketList.size() > 0) {
			String regUser = huDto.getHaUserId();
			Timestamp regDate = GrDate.getSysTimestamp();
			for (HirePurchaseDetailsTicketDto ticket : ticketList) {
				List<HirePurchaseSalesTicketDto> salesList = hirePurchaseSalesTicketDao.selectBySales(ticket.getCompanyCd(), ticket.getReceivableOfficeCd(), ticket.getReceivableTermId(), ticket.getReceivableSalesNo());

				ticket.setHpRoundNo(hp.getPaidCount());
				ticket.setReceivableTermId("0");
				ticket.setReceivableSalesNo(regSalesNo);
				ticket.setRegUser(regUser);
				ticket.setRegDate(regDate);
				ticket.setUpdUser(regUser);
				ticket.setUpdDate(regDate);
				hirePurchaseDetailsTicketDao.insert(ticket);

				if (salesList == null || salesList.size() == 0) continue;
				for (HirePurchaseSalesTicketDto sales : salesList) {
					sales.setTermId("0");
					sales.setSalesNo(regSalesNo);
					sales.setDeposit(-1 * sales.getDeposit());
					if (sales.getChange() != null) sales.setChange(-1 * sales.getChange());
					sales.setRegUser(regUser);
					sales.setRegDate(regDate);
					sales.setUpdUser(regUser);
					sales.setUpdDate(regDate);
					hirePurchaseSalesTicketDao.insert(sales);
				}
			}
		}

		return hpd.getHpRoundNo();
	}

	/**
	 * 売掛入金取消
	 * @param hpdDto
	 * @param huDto
	 * @return 売掛金支払回
	 */
	public Integer hirePurchaseImportDetailsCancel(HirePurchaseDetailsDto hpdDto, HansokuUserDto huDto) {

		if (hpdDto == null || hpdDto.isCancelFromReceivableFlag() || hpdDto.isCancelToReceivableFlag()) {
			return null;
		}

		Timestamp now = GrDate.getSysTimestamp();

		// 登録売上番号
		Integer regSalesNo = salesDao.getNextvalSalesNoSeq();

		//--------------------
		//分割払レシート登録
		//--------------------
		insertHirePurchaseReceipt(hpdDto, huDto, now, regSalesNo);

		HirePurchaseImportDto hpi = hirePurchaseImportDao.selectById(
				hpdDto.getCompanyCd(),
				hpdDto.getOfficeCd(),
				hpdDto.getHirePurchaseImportNo());
		HirePurchaseImportDetailsDto hpid = hirePurchaseImportDetailsDao.selectById(
				hpdDto.getCompanyCd(),
				hpdDto.getOfficeCd(),
				hpdDto.getHirePurchaseImportNo(),
				hpi.getPaidCount() + 1);

		//--------------------
		//売掛金支払履歴登録(取消先）
		//--------------------
		boolean insHpdFlg = false;
		if (hpid == null) {
			insHpdFlg = true;
			hpid = new HirePurchaseImportDetailsDto();
			//会社コード
			hpid.setCompanyCd(hpdDto.getCompanyCd());
			//店舗コード
			hpid.setOfficeCd(hpdDto.getOfficeCd());
			//売掛インポートNO
			hpid.setHirePurchaseImportNo(hpdDto.getHirePurchaseImportNo());
			//売掛金支払回
			hpid.setHpRoundNo(hpi.getPaidCount() + 1);
			//レシートフォーマット
			hpid.setReceivableReceiptFormat(1);
			//売掛金
			hpid.setReceivable(hpi.getReceivable());
			//登録ユーザ
			hpid.setRegUser(huDto.getHaUserId());
			//登録日付
			hpid.setRegDate(GrDate.getSysTimestamp());
		}
		//担当コード
		hpid.setUserId(hpdDto.getSalUserId());
		//売掛金支払店舗コード
		hpid.setReceivableOfficeCd(hpdDto.getReceivableOfficeCd());
		//売掛金支払端末ID
		hpid.setReceivableTermId("0");
		//売掛金支払レシート番号
		hpid.setReceivableSalesNo(regSalesNo);
		//売掛金支払レシート順序
		hpid.setReceivableReceiptOrder(hpi.getPaidCount() + 1);
		//売掛金支払[現金]
		hpid.setReceivableCash(-hpdDto.getReceivableCash());
		//売掛金支払[クレジット]
		hpid.setReceivableCredit(-hpdDto.getReceivableCredit());
		//売掛金支払[金券]
		hpid.setReceivableTicket(-hpdDto.getReceivableTicket());
		//売掛金支払日
		hpid.setReceivableDate(hpdDto.getReceivableDate());
		//送金金額
		hpid.setReceivableRemittance(-hpdDto.getReceivableRemittance());
		//振込金額
		hpid.setReceivableTransfer(-hpdDto.getReceivableTransfer());
		//振替金額
		hpid.setReceivableChange(-hpdDto.getReceivableChange());
		//売掛入金取消元フラグ
		hpid.setCancelToReceivableFlag(false);
		//売掛入金取消先支払回
		hpid.setCancelFromRoundNo(null);
		//売掛入金取消先フラグ
		hpid.setCancelToReceivableFlag(true);
		//売掛入金取消元支払回
		hpid.setCancelFromRoundNo(hpdDto.getHpRoundNo());
		//売掛入金取消ユーザ
		hpid.setCancelUser(huDto.getHaUserId());
		//売掛入金取消日時
		hpid.setCancelDate(now);
		//更新ユーザ
		hpid.setUpdUser(huDto.getHaUserId());

		if (insHpdFlg) {
			//更新日時
			hpid.setTimestamp(now);
			hirePurchaseImportDetailsDao.insert(hpid);
		} else {
			hirePurchaseImportDetailsDao.update(hpid);
		}

		//--------------------
		//売掛金支払履歴登録（売掛分）
		//--------------------
		{
			HirePurchaseImportDetailsDto e = new HirePurchaseImportDetailsDto();
			//会社コード
			e.setCompanyCd(hpid.getCompanyCd());
			//店舗コード
			e.setOfficeCd(hpid.getOfficeCd());
			//売掛インポートNO
			e.setHirePurchaseImportNo(hpid.getHirePurchaseImportNo());
			//売掛金支払回
			e.setHpRoundNo(hpid.getHpRoundNo() + 1);
			//売掛金支払店舗コード
			e.setReceivableOfficeCd(0);
			//売掛金支払端末ID
			e.setReceivableTermId(null);
			//売掛金支払レシート番号
			e.setReceivableSalesNo(0);
			//売掛金支払レシート順序
			e.setReceivableReceiptOrder(0);
			//レシートフォーマット
			e.setReceivableReceiptFormat(1);
			//売掛金
			e.setReceivable(hpi.getReceivable() + (hpdDto.getReceivableCash() + hpdDto.getReceivableCredit() + hpdDto.getReceivableTicket()
				+ hpdDto.getReceivableRemittance() + hpdDto.getReceivableTransfer() + hpdDto.getReceivableChange()));
			//売掛金支払[現金]
			e.setReceivableCash(0);
			//売掛金支払[クレジット]
			e.setReceivableCredit(0);
			//売掛金支払[金券]
			e.setReceivableTicket(0);
			//売掛金支払日
			e.setReceivableDate(null);
			//削除フラグ
			e.setDeleteFlg(false);
			//登録ユーザ
			e.setRegUser(huDto.getHaUserId());
			//登録日時
			e.setRegDate(now);
			//更新ユーザ
			e.setUpdUser(huDto.getHaUserId());
			//更新日時
			e.setTimestamp(now);
			//送金金額
			e.setReceivableRemittance(0);
			//振込金額
			e.setReceivableTransfer(0);
			//振替金額
			e.setReceivableChange(0);
			//チケット解約フラグ
			e.setCancelTicketFlag(false);
			//売掛入金取消元フラグ
			hpid.setCancelToReceivableFlag(false);
			//売掛入金取消先支払回
			hpid.setCancelFromRoundNo(null);
			//売掛入金取消先フラグ
			hpid.setCancelToReceivableFlag(false);
			//売掛入金取消元支払回
			hpid.setCancelFromRoundNo(null);
			//売掛入金取消ユーザ
			e.setCancelUser(null);
			//売掛入金取消日時
			e.setCancelDate(null);

			hirePurchaseImportDetailsDao.insert(e);
		}

		//--------------------
		//売掛金支払履歴更新(取消元）
		//--------------------
		{
			HirePurchaseImportDetailsDto e = hirePurchaseImportDetailsDao.selectById(
					hpdDto.getCompanyCd(),
					hpdDto.getOfficeCd(),
					hpdDto.getHirePurchaseImportNo(),
					hpdDto.getHpRoundNo());

			//売掛入金取消元フラグ
			e.setCancelFromReceivableFlag(true);
			//売掛入金取消先支払回
			e.setCancelToRoundNo(hpid.getHpRoundNo());
			//売掛入金取消ユーザ
			e.setCancelUser(huDto.getHaUserId());
			//売掛入金取消日時
			e.setCancelDate(now);
			//更新ユーザ
			e.setUpdUser(huDto.getHaUserId());

			hirePurchaseImportDetailsDao.update(e);
		}

		//--------------------
		//分割払更新
		//--------------------
		//支払済回数 (頭金含まず)
		hpi.setPaidCount(hpi.getPaidCount() + 1);
		//支払済金額 (頭金含む)
		hpi.setPaidTotal(hpi.getPaidTotal() - (hpdDto.getReceivableCash() + hpdDto.getReceivableCredit() + hpdDto.getReceivableTicket()
			+ hpdDto.getReceivableRemittance() + hpdDto.getReceivableTransfer() + hpdDto.getReceivableChange()));
		//売掛金
		hpi.setReceivable(hpi.getReceivable() + (hpdDto.getReceivableCash() + hpdDto.getReceivableCredit() + hpdDto.getReceivableTicket()
			+ hpdDto.getReceivableRemittance() + hpdDto.getReceivableTransfer() + hpdDto.getReceivableChange()));
		//売掛金支払[現金]
		hpi.setReceivableCash(hpi.getReceivableCash() - hpdDto.getReceivableCash());
		//売掛金支払[クレジット]
		hpi.setReceivableCredit(hpi.getReceivableCredit() - hpdDto.getReceivableCredit());
		//売掛金支払[金券]
		hpi.setReceivableTicket(hpi.getReceivableTicket() - hpdDto.getReceivableTicket());
		//送金金額
		hpi.setReceivableRemittance(hpi.getReceivableRemittance() - hpdDto.getReceivableRemittance());
		//振込金額
		hpi.setReceivableTransfer(hpi.getReceivableTransfer() - hpdDto.getReceivableTransfer());
		//振替金額
		hpi.setReceivableChange(hpi.getReceivableChange() - hpdDto.getReceivableChange());
		//最新支払日
		hpi.setReceivableLastUpdate(hirePurchaseImportDetailsDao.getReceivableDateMax(hpi.getCompanyCd(), hpi.getOfficeCd(), hpi.getHirePurchaseImportNo()));
		//売掛金支払完了日
		hpi.setReceivableCompletedDate(null);
		//売掛金支払完了フラグ
		hpi.setReceivableCompletedFlg(false);
		//更新ユーザ
		hpi.setUpdUser(huDto.getHaUserId());

		hirePurchaseImportDao.update(hpi);

		//--------------------
		//インポート売掛金支払履歴（クレジットカード・電子マネー）の取消し
		//--------------------
		List<HirePurchaseImportDetailsCreditDto> creditList = hirePurchaseImportDetailsCreditDao.selectByRound(hpdDto.getCompanyCd(), hpdDto.getOfficeCd(), hpdDto.getHirePurchaseImportNo(), hpdDto.getHpRoundNo());
		if (creditList != null && creditList.size() > 0) {
			String regUser = huDto.getHaUserId();
			Timestamp regDate = GrDate.getSysTimestamp();
			for (HirePurchaseImportDetailsCreditDto credit : creditList) {
				credit.setHpRoundNo(hpi.getPaidCount() + 1);
				credit.setDeposit(-1 * credit.getDeposit());
				credit.setRegUser(regUser);
				credit.setRegDate(regDate);
				credit.setUpdUser(regUser);
				credit.setUpdDate(regDate);
				hirePurchaseImportDetailsCreditDao.insert(credit);
			}
		}

		//--------------------
		//インポート売掛金支払履歴（商品券）の取消し
		//--------------------
		List<HirePurchaseImportDetailsTicketDto> ticketList = hirePurchaseImportDetailsTicketDao.selectByRound(hpdDto.getCompanyCd(), hpdDto.getOfficeCd(), hpdDto.getHirePurchaseImportNo(), hpdDto.getHpRoundNo());
		if (ticketList != null && ticketList.size() > 0) {
			String regUser = huDto.getHaUserId();
			Timestamp regDate = GrDate.getSysTimestamp();
			for (HirePurchaseImportDetailsTicketDto ticket : ticketList) {
				List<HirePurchaseSalesTicketDto> salesList = hirePurchaseSalesTicketDao.selectBySales(ticket.getCompanyCd(), ticket.getReceivableOfficeCd(), ticket.getReceivableTermId(), ticket.getReceivableSalesNo());

				ticket.setHpRoundNo(hpi.getPaidCount() + 1);
				ticket.setReceivableTermId("0");
				ticket.setReceivableSalesNo(regSalesNo);
				ticket.setRegUser(regUser);
				ticket.setRegDate(regDate);
				ticket.setUpdUser(regUser);
				ticket.setUpdDate(regDate);
				hirePurchaseImportDetailsTicketDao.insert(ticket);

				if (salesList == null || salesList.size() == 0) continue;
				for (HirePurchaseSalesTicketDto sales : salesList) {
					sales.setTermId("0");
					sales.setSalesNo(regSalesNo);
					sales.setDeposit(-1 * sales.getDeposit());
					if (sales.getChange() != null) sales.setChange(-1 * sales.getChange());
					sales.setRegUser(regUser);
					sales.setRegDate(regDate);
					sales.setUpdUser(regUser);
					sales.setUpdDate(regDate);
					hirePurchaseSalesTicketDao.insert(sales);
				}
			}
		}

		return hpid.getHpRoundNo();
	}

	/**
	 * 分割払レシート登録
	 * @param hpdDto
	 * @param huDto
	 * @param now
	 * @param regSalesNo
	 */
	public void insertHirePurchaseReceipt(HirePurchaseDetailsDto hpdDto, HansokuUserDto huDto, Timestamp now,
			Integer regSalesNo) {
		HirePurchaseReceiptDto e = hirePurchaseReceiptDao.selectById(
				hpdDto.getCompanyCd(),
				hpdDto.getReceivableOfficeCd(),
				hpdDto.getReceivableTermId(),
				hpdDto.getReceivableSalesNo());
		//端末ID
		e.setTermId("0");
		//レシート番号
		e.setSalesNo(regSalesNo);
		//登録ユーザ
		e.setRegUser(huDto.getHaUserId());
		//登録日時
		e.setRegDate(now);
		//更新ユーザ
		e.setUpdUser(huDto.getHaUserId());
		//更新日時
		e.setTimestamp(now);

		hirePurchaseReceiptDao.insert(e);
	}

	/**
	 * 売上消費税登録
	 * @param hpdDto
	 * @param huDto
	 * @param now
	 * @param regSalesNo
	 */
	public void insertSalesTax(HirePurchaseDetailsDto hpdDto, HansokuUserDto huDto, Timestamp now, Integer regSalesNo) {
		SalesTaxDto st = salesTaxDao.selectById(
				hpdDto.getCompanyCd(),
				hpdDto.getReceivableOfficeCd(),
				hpdDto.getReceivableTermId(),
				hpdDto.getReceivableSalesNo());
		//端末ID
		st.setTermId("0");
		//レシート番号
		st.setSalesNo(regSalesNo);
		//登録ユーザ
		st.setRegUser(huDto.getHaUserId());
		//登録日時
		st.setRegDate(now);
		//更新ユーザ
		st.setUpdUser(huDto.getHaUserId());
		//更新日時
		st.setTimestamp(now);

		salesTaxDao.insert(st);
	}

	/**
	 * 売上登録
	 * @param hpdDto
	 * @param huDto
	 * @param now
	 */
	public void insertSales(HirePurchaseDetailsDto hpdDto, HansokuUserDto huDto, Timestamp now) {
		SalesDto s = salesDao.selectById(
				hpdDto.getCompanyCd(),
				hpdDto.getReceivableOfficeCd(),
				hpdDto.getReceivableTermId(),
				hpdDto.getReceivableSalesNo());
		//端末ID
		s.setSalTermId("0");
		//来店人数
		s.setSalHeadCount(-s.getSalHeadCount());
		//登録ユーザ
		s.setRegUser(huDto.getHaUserId());
		//登録日時
		s.setRegDate(now);
		//更新ユーザ
		s.setUpdUser(huDto.getHaUserId());
		//更新日時
		s.setTimestamp(now);

		salesDao.insert(s);
	}

	/**
	 * 売掛元売上明細更新
	 * @param hpdDto
	 * @param huDto
	 */
	public void updateSalesDetails(HirePurchaseDetailsDto hpdDto, HansokuUserDto huDto) {
		SalesDetailsDto sd = salesDetailsDao.selectById(
				hpdDto.getCompanyCd(),
				hpdDto.getOfficeCd(),
				hpdDto.getTermId(),
				hpdDto.getSalesNo(),
				hpdDto.getSalesDetailsNo());

		//売掛金
		sd.setSadReceivable(sd.getSadReceivable() - (hpdDto.getReceivableCash() + hpdDto.getReceivableCredit() + hpdDto.getReceivableTicket()
			+ hpdDto.getReceivableRemittance() + hpdDto.getReceivableTransfer() + hpdDto.getReceivableChange()));
		//更新ユーザ
		sd.setUpdUser(huDto.getHaUserId());

		salesDetailsDao.update(sd);
	}

	/**
	 * 売掛元売上更新
	 * @param hpdDto
	 * @param huDto
	 */
	public void updateSales(HirePurchaseDetailsDto hpdDto, HansokuUserDto huDto) {

		SalesDto s = salesDao.selectById(
				hpdDto.getCompanyCd(),
				hpdDto.getOfficeCd(),
				hpdDto.getTermId(),
				hpdDto.getSalesNo());

		//預かり金（現金）
		s.setSalDepositCash(s.getSalDepositCash() + hpdDto.getReceivableCash());
		//預かり金（クレジット）
		s.setSalDepositCredit(s.getSalDepositCredit() + hpdDto.getReceivableCredit());
		//預かり金（金券）
		s.setSalDepositTicket(s.getSalDepositTicket() + hpdDto.getReceivableTicket());
		//売掛金
		s.setSalReceivable(s.getSalReceivable() - (hpdDto.getReceivableCash() + hpdDto.getReceivableCredit() + hpdDto.getReceivableTicket()
			+ hpdDto.getReceivableRemittance() + hpdDto.getReceivableTransfer() + hpdDto.getReceivableChange()));
		//送金金額
		s.setSalDepositRemittance(s.getSalDepositRemittance() + hpdDto.getReceivableRemittance());
		//振込金額
		s.setSalDepositTransfer(s.getSalDepositTransfer() + hpdDto.getReceivableTransfer());
		//振替金額
		s.setSalDepositChange(s.getSalDepositChange() + hpdDto.getReceivableChange());
		//更新ユーザ
		s.setUpdUser(huDto.getHaUserId());

		salesDao.update(s);
	}

	/**
	 * クレジットカード決済有無を判断
	 * @author kakuta
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 端末ID
	 * @param レシート番号
	 * @return
	 */
	public boolean isCreditSettlement(Integer companyCd, Integer officeCd, String termId, Integer salesNo) {
		return cardSettlementInfoDao.isCardSettlementInfo(companyCd, officeCd, termId, salesNo);
	}

	/**
	 * 出納簿登録
	 * @author kakuta
	 *
	 * @param hpdDto
	 * @throws ParseException
	 */
	public void insertCashbook(HirePurchaseDetailsDto hpdDto, Integer hpRoundNo, HansokuUserDto huDto) throws ParseException {
		String userId = huDto.getHaUserId();
		Timestamp currentTimestamp = GrDate.getSysTimestamp();

		CashbookDto cashbookDto = new CashbookDto();
		cashbookDto.setCompanyCd(hpdDto.getCompanyCd());
		cashbookDto.setOfficeCd(hpdDto.getOfficeCd());
		cashbookDto.setPtTermId("0");
		cashbookDto.setCreateDate(GrDate.timestampToDate(hpdDto.getReceivableDate()));
		cashbookDto.setJournalName(HmConst.JOURNAL_TYPE_SALES);
		cashbookDto.setRemarksName(HmConst.REMARKS_TYPE_SKILL_CANCEL);
		cashbookDto.setAmountKbn(HmConst.AMOUNT_KBN_OUT);
		cashbookDto.setAmount(hpdDto.getReceivableCash());
		cashbookDto.setDeleteFlag(HmConst.DELETE_FLAG_OFF);
		cashbookDto.setNote(HmConst.NOTE_AUTOMATIC);
		cashbookDto.setEditableFlag(HmConst.EDITABLE_FLAG_OFF);
		if(hpdDto.getSalesNo() == null || 0 == hpdDto.getSalesNo()) {
			//インポート売掛金支払履歴
			cashbookDto.setCancelHpImpOfficeCd(hpdDto.getOfficeCd());
			cashbookDto.setCancelHpImpHirePurchaseImportNo(hpdDto.getHirePurchaseImportNo());
			cashbookDto.setCancelHpImpHpRoundNo(hpRoundNo);
		} else {
			//売掛金支払履歴
			cashbookDto.setCancelHpOfficeCd(hpdDto.getOfficeCd());
			cashbookDto.setCancelHpTermId(hpdDto.getTermId());
			cashbookDto.setCancelHpSalesNo(hpdDto.getSalesNo());
			cashbookDto.setCancelHpSalesDetailsNo(hpdDto.getSalesDetailsNo());
			cashbookDto.setCancelHpHpRoundNo(hpRoundNo);
		}
		cashbookDto.setRegUser(huDto.getHaUserId());
		cashbookDto.setRegDate(currentTimestamp);
		cashbookDto.setUpdUser(userId);
		cashbookDto.setUpdDate(currentTimestamp);

		this.cashbookDao.insert(cashbookDto);
	}

	/**
	 * 売掛入金取消 商品券釣銭 出納簿登録
	 * @author kakuta
	 *
	 * @param hpdDto
	 * @param hpRoundNo
	 * @param hansokuUserDto
	 * @throws ParseException
	 */
	public void insertCashbookChange(HirePurchaseDetailsDto hpdDto, HansokuUserDto huDto) throws ParseException {

		//既に売掛入金取消で作成した商品券釣銭がある場合、出納簿登録しない。
		if (this.cashbookDao.isCancelHpChange(hpdDto.getCompanyCd(), hpdDto.getReceivableOfficeCd(), hpdDto.getReceivableTermId(), hpdDto.getReceivableSalesNo())) {
			return;
		}

		HirePurchaseReceiptDto hprDto = hirePurchaseReceiptDao.selectById(hpdDto.getCompanyCd(), hpdDto.getReceivableOfficeCd(),
				hpdDto.getReceivableTermId(), hpdDto.getReceivableSalesNo());
		//商品券釣銭がある場合、出納簿登録する。
		if (hprDto != null && hprDto.getChange() != 0) {
			String userId = huDto.getHaUserId();
			Timestamp currentTimestamp = GrDate.getSysTimestamp();

			CashbookDto cashbookDto = new CashbookDto();
			cashbookDto.setCompanyCd(hpdDto.getCompanyCd());
			cashbookDto.setOfficeCd(hpdDto.getOfficeCd());
			cashbookDto.setPtTermId("0");
			cashbookDto.setCreateDate(GrDate.timestampToDate(hpdDto.getReceivableDate()));
			cashbookDto.setJournalName(HmConst.JOURNAL_TYPE_TICKET_CHANGE);
			cashbookDto.setRemarksName(HmConst.REMARKS_TYPE_TICKET_CHANGE);
			cashbookDto.setAmountKbn(HmConst.AMOUNT_KBN_IN);
			cashbookDto.setAmount(hprDto.getChange());
			cashbookDto.setDeleteFlag(HmConst.DELETE_FLAG_OFF);
			cashbookDto.setNote(HmConst.NOTE_AUTOMATIC);
			cashbookDto.setEditableFlag(HmConst.EDITABLE_FLAG_OFF);
			cashbookDto.setCancelHpChangeOfficeCd(hpdDto.getReceivableOfficeCd());	//売掛入金取消 商品券釣銭 店舗コード
			cashbookDto.setCancelHpChangeTermId(hpdDto.getReceivableTermId());		//売掛入金取消 商品券釣銭 端末ID
			cashbookDto.setCancelHpChangeSalesNo(hpdDto.getReceivableSalesNo());	//売掛入金取消 商品券釣銭 レシート番号

			cashbookDto.setRegUser(huDto.getHaUserId());
			cashbookDto.setRegDate(currentTimestamp);
			cashbookDto.setUpdUser(userId);
			cashbookDto.setUpdDate(currentTimestamp);

			this.cashbookDao.insert(cashbookDto);
		}
	}

	/**
	 * 売掛商品が解約チケットならtrue
	 */
	public boolean getCancelledTicketFlag(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo) {
		return hirePurchaseDao.isExistsCancelTicket(companyCd, officeCd, termId, salesNo, salesDetailsNo);

	}
}
