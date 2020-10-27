/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.ChargeTicketsDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dao.SalesChargeTicketsHistoryDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dto.ChargeTicketsDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;



/**
 * 販売済チャージチケット登録
 * @author ikemoto
 *
 */
public class Hmma02480Logic extends Hmma024Logic {

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * チャージチケットTBL DAO
	 */
	public ChargeTicketsDao chargeTicketsDao;

	/**
	 * 販売済チャージチケットTBL DAO
	 */
	public SalesChargeTicketsDao salesChargeTicketsDao;

	/**
	 * 販売済チャージチケット履歴TBL DAO
	 */
	public SalesChargeTicketsHistoryDao salesChargeTicketsHistoryDao;

	/**
	 * 店舗TBL DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 販促ユーザDAO
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * 売上DAO
	 */
	public SalesDao salesDao;

	/**
	 * 売上明細DAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 商品の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDto getGoodsIdDto(Integer companyCd, String goodsId) {

		return goodsDao.selectById(companyCd, goodsId);
	}

	/**
	 * チャージチケットの取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public ChargeTicketsDto getChargeTicketsDto(Integer companyCd, String goodsId) {

		return chargeTicketsDao.selectById(companyCd, goodsId);

	}

	/**
	 * チケットIDの重複チェック（会社で一意）
	 *
	 * @param companyCd
	 * @param ticketsNoRemarks
	 */
	public void checkTicketId(Integer companyCd, String ticketsNoRemarks) {

		if (GrStr.isBlank(ticketsNoRemarks)) {
			return;
		}

		int cnt = salesChargeTicketsDao.selectCntByTicketsNoRemarks(companyCd, ticketsNoRemarks);
		if (cnt > 0) {

   			List<Object> olist = new ArrayList<Object>();
			olist.add(ticketsNoRemarks);
			throw new SRuntimeException("Eapp1259", olist.toArray());
		}

	}

	public Integer getSalesChargeTicketsNo() {
		return salesChargeTicketsDao.getSalesChargeTicketsNo();
	}

	/**
	 * 販売済みチャージチケットの登録
	 *
	 * @param page
	 */
	public void insertSalesChargeTickets(Hmma02480Page page, Integer salesChargeTicketsNo) {

		SalesChargeTicketsDto salesChargeTicketsDto = new SalesChargeTicketsDto();

		//会社コード
		salesChargeTicketsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//店舗コード
		if (page.officeCd != null) {
			salesChargeTicketsDto.setOfficeCd(page.officeCd);
		} else {
			salesChargeTicketsDto.setOfficeCd(0);
		}
		//端末ID
		salesChargeTicketsDto.setTermId("0");
		//販売済チャージチケット番号
		salesChargeTicketsDto.setSalesChargeTicketsNo(salesChargeTicketsNo);
		//チケットID
		salesChargeTicketsDto.setTicketsNoRemarks(page.ticketsNoRemarks);
		//会員番号
		salesChargeTicketsDto.setKaiinNo(page.kaiinNo);
		//商品グループ
		salesChargeTicketsDto.setGoodsGroup(page.goodsGroup);
		//商品ID
		salesChargeTicketsDto.setGoodsId(page.ticketGoodsId);
		//商品名
		salesChargeTicketsDto.setGoodsName(page.goodsName);
		//最新チャージ年月日
		salesChargeTicketsDto.setLastestChargeDate(page.lastestChargeDate);
		//購入金額累計
		salesChargeTicketsDto.setTotalPurchasePrice(page.totalPurchasePrice);
		//購入金額累計[現金]
		salesChargeTicketsDto.setTotalPurchasePriceCash(page.totalPurchasePrice);
		//購入金額累計[クレジット]
		salesChargeTicketsDto.setTotalPurchasePriceCredit(0);
		//購入金額累計[金券]
		salesChargeTicketsDto.setTotalPurchasePriceTicket(0);
		//購入金額累計[売掛金]
		salesChargeTicketsDto.setTotalPurchasePriceReceivable(0);
		//利用可能金額累計
		salesChargeTicketsDto.setTotalAvailablePrice(page.totalAvailablePrice);
		//登録ユーザ
		salesChargeTicketsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		if (page.regDate != null) {
			//登録日付
			salesChargeTicketsDto.setRegDate(page.regDate);
		} else {
			//登録日付
			salesChargeTicketsDto.setRegDate(GrDate.getSysTimestamp());
		}
		//更新ユーザ
		salesChargeTicketsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		//更新日付
		salesChargeTicketsDto.setTimestamp(GrDate.getSysTimestamp());
		//利用期限
		if (page.limitDays != null && page.limitDays > 0) {
			salesChargeTicketsDto.setLimitDate(GrDate.addDate(page.lastestChargeDate, page.limitDays));
		}
		//利用済み金額累計
		salesChargeTicketsDto.setTotalUsedPrice(page.totalAvailablePrice - page.totalUseablePrice );
		//顧客名
		salesChargeTicketsDto.setKyaName(page.kyaName);
		if (!GrStr.isBlank(page.tantouId)) {
			//担当ID(インポートのみ、通常は売上明細にある)
			salesChargeTicketsDto.setTantouId(page.tantouId);
			//担当名(インポートのみ、通常は売上明細にある)
			salesChargeTicketsDto.setTantouName(page.tantouIdLabel);
		} else {
			//担当ID(インポートのみ、通常は売上明細にある)
			salesChargeTicketsDto.setTantouId(null);
			//担当名(インポートのみ、通常は売上明細にある)
			salesChargeTicketsDto.setTantouName(null);
		}

		salesChargeTicketsDao.insert(salesChargeTicketsDto);
	}

	/**
	 * 販売済みチャージチケット履歴の登録
	 * チケット #607 の改修の一環として作成
	 * @param page
	 */
	public void insertSalesChargeTicketsHistory(Hmma02480Page page, Integer salesChargeTicketsNo) {
		SalesChargeTicketsHistoryDto dto = new SalesChargeTicketsHistoryDto();

		//会社コード
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//店舗コード
		Integer newOfficeCd = (page.officeCd != null) ? page.officeCd : 0;
		dto.setOfficeCd(newOfficeCd);
		//端末ID
		dto.setTermId("0");

		// ↓レシート番号と売上明細番号については売上を登録していないため意味のない番号となるが、
		//   この２項目も販売済みチャージチケット履歴テーブルのＰＫに含まれているため、ＰＫ違反を回避する目的で採番を行う
		//   ここで新規採番を行わないと、購入済みチャージチケットを１件追加した顧客に２件目以降のチャージチケット追加が行えなくなる
		// レシート番号
		dto.setSalesNo(this.salesDao.getNextvalSalesNoSeq());
		// 売上明細番号
		dto.setSalesDetailsNo(this.salesDetailsDao.getNextvalSalesDetailsNoSeq());

		//販売済チャージチケット店舗コード
		dto.setSctOfficeCd(newOfficeCd);
		//販売済チャージチケット端末ID
		dto.setSctTermId("0");
		//販売済チャージチケット番号
		dto.setSalesChargeTicketsNo(salesChargeTicketsNo);
		//会員番号
		dto.setKaiinNo(page.kaiinNo);
		//商品グループ
		dto.setGoodsGroup(page.goodsGroup);
		//商品ID
		dto.setGoodsId(page.ticketGoodsId);
		//商品名
		dto.setGoodsName(page.goodsName);
		//チャージ年月日
		dto.setChargeDate(page.lastestChargeDate);
		//購入金額
		dto.setPurchasePrice(page.totalPurchasePrice);
		//購入金額[現金]
		dto.setPurchasePriceCash(page.totalPurchasePrice);
		//購入金額[クレジット]
		dto.setPurchasePriceCredit(0);
		//購入金額[金券]
		dto.setPurchasePriceTicket(0);
		//購入金額[売掛金]
		dto.setPurchasePriceReceivable(0);
		//利用可能
		dto.setAvailablePrice(page.totalAvailablePrice);
		//登録ユーザ
		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
		if (page.regDate != null) {
			//登録日付
			dto.setRegDate(page.regDate);
		} else {
			//登録日付
			dto.setRegDate(GrDate.getSysTimestamp());
		}
		//更新ユーザ
		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		//更新日付
		dto.setTimestamp(GrDate.getSysTimestamp());
		//利用ポイント
		dto.setUsePoint(0);
		//割引額
		dto.setDiscount(0);
		//会計割引額
		dto.setDiscountSales(0);
		//商品割引額
		dto.setDiscountGoods(0);
		//会計クーポン割引額
		dto.setDiscountCouponSales(0);
		//商品クーポン割引額
		dto.setDiscountCouponGoods(0);
		//特定名目会計割引金額
		dto.setSpecialDiscountSales(0);
		//特定名目商品割引金額
		dto.setSpecialDiscountGoods(0);
		//処理済フラグ
		dto.setProcessedFlg(true);
		//マイレージ割引
		dto.setDiscountKm(0);
		//送金金額
		dto.setPurchasePriceRemittance(0);
		//振込金額
		dto.setPurchasePriceTransfer(0);
		//振替金額
		dto.setPurchasePriceChange(0);
		//割引券会計割引金額
		dto.setDiscountTicketSales(0);
		//割引券商品割引金額
		dto.setDiscountTicketGoods(0);

		//チャージチケット履歴を登録
		salesChargeTicketsHistoryDao.insert(dto);
	}

	/**
	 * 会社に紐付く店舗をすべて取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getOfficeList(Integer companyCd) {

		List<OfficeDto> OfficeDtoList = officeDao.selectByCompanyCd(companyCd);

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
	 * 会社に紐付くユーザをすべて取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getTantouList(Integer companyCd) {

		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByCompanyCd(companyCd, null);

		if (hansokuUserDtoList == null) {
			return null;
		}
		List<FormListDto> list = new ArrayList<FormListDto>();
		for (HansokuUserDto huDto : hansokuUserDtoList) {
			list.add(new FormListDto(huDto.getHaUserName(), huDto.getHaUserId()));
		}

		return list;
	}
}
