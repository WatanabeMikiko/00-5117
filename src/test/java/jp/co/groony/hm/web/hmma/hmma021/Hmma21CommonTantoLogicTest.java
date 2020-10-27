package jp.co.groony.hm.web.hmma.hmma021;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.SalesStaffApproachTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffGroupDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffTicketDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffTicketUsedDailySummaryDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonTantoLogic;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Maeuke;
import jp.co.groony.util.GrDate;

import org.junit.runner.RunWith;
import org.seasar.framework.unit.Seasar2;

@RunWith(Seasar2.class)
public class Hmma21CommonTantoLogicTest extends Hmma21CommonTantoLogic {

	public transient Hmma21CommonTantoLogic	hmma21CommonTantoLogic;

	private Hmma21CommonDto createHmma21CommonMAEUKE() throws ParseException {
		Hmma21CommonDto hmma21Common = new Hmma21CommonDto(
			322,
			519,
			"20140707",
			"20140707",
			GrDate.strToDate("2014-07-07"),
			Maeuke.MAEUKE,
			"testUser");
		return hmma21Common;
	}

	private Hmma21CommonDto createHmma21CommonNOTMAEUKE() throws ParseException {
		Hmma21CommonDto hmma21Common = new Hmma21CommonDto(
			322,
			519,
			"20140707",
			"20140707",
			GrDate.strToDate("2014-07-07"),
			Maeuke.NOT_MAEUKE,
			"testUser");
		return hmma21Common;
	}

	public void testCreateProceedsSummary正常処理() throws ParseException {
		Hmma21CommonDto hmma21Common = createHmma21CommonMAEUKE();

		TicketUse ticketUse = new TicketUse(hmma21Common);
		ProceedsSummary actual = hmma21CommonTantoLogic
				.createProceedsSummary(new SalesStaffDailySummaryDto(), new TicketItems(hmma21Common, ticketUse));
		assertNotNull(actual);
	}

	public void testCreateApproachItems正常処理() throws ParseException {
		Hmma21CommonDto hmma21Common;
		hmma21Common = createHmma21CommonMAEUKE();

		ApproachItems actual = hmma21CommonTantoLogic.createApproachItems(hmma21Common);
		assertNotNull(actual);
	}

	public void testCreateGoodsGroupItems正常処理() throws ParseException {
		Hmma21CommonDto hmma21Common;
		hmma21Common = createHmma21CommonMAEUKE();

		GoodsGroupItems actual = hmma21CommonTantoLogic.createGoodsGroupItems(hmma21Common);
		assertNotNull(actual);
	}

	public void testCreateScore正常処理() {
		Score actual = hmma21CommonTantoLogic.createScore(new SalesStaffDailySummaryDto());
		assertNotNull(actual);
	}

	public void testCreateStayTime正常処理() {
		StayTime actual = hmma21CommonTantoLogic.createStayTime(new SalesStaffDailySummaryDto());
		assertNotNull(actual);
	}

	public void testCreateTicketItems正常処理() throws ParseException {
		Hmma21CommonDto hmma21Common;
		hmma21Common = createHmma21CommonMAEUKE();

		TicketUse ticketUse = new TestTicketUse(hmma21Common).execute();
		TicketItems actual = hmma21CommonTantoLogic.createTicketItems(hmma21Common, ticketUse);
		assertNotNull(actual);
	}

	class TestGoodsGroupItems extends GoodsGroupItems {

		public TestGoodsGroupItems(Hmma21CommonDto hmma21Common) {
			super(hmma21Common);
		}

		@Override
		protected List<SalesStaffGroupDailySummaryDto> selectSalesStaffGroupDailySummaryList() {
			List<SalesStaffGroupDailySummaryDto> list = new ArrayList<SalesStaffGroupDailySummaryDto>();
			for (int i = 0; i < 5; i++) {
				SalesStaffGroupDailySummaryDto item = new SalesStaffGroupDailySummaryDto();
				item.setSellGroupName("グループ名" + String.valueOf(i));
				item.setSellGroupSales(new Long(1000 * i));
				list.add(item);
			}
			return list;
		}
	}

	class TestTicketItems extends TicketItems {

		public TestTicketItems(Hmma21CommonDto hmma21Common, TicketUse ticketUse) {
			super(hmma21Common, ticketUse);
		}

		protected List<SalesStaffTicketDailySummaryDto> selectSalesStaffTicketDailySummaryList() {
			List<SalesStaffTicketDailySummaryDto> list = new ArrayList<SalesStaffTicketDailySummaryDto>();
			for (int i = 1; i < 5; i++) {
				SalesStaffTicketDailySummaryDto item = new SalesStaffTicketDailySummaryDto();
				item.setCompanyCd(322);
				item.setOfficeCd(519);
				item.setOpenDate("20140707");
				item.setHaUserId("999");
				item.setGoodsId(String.valueOf(i));
				item.setGoodsGroup(String.valueOf(i));
				item.setSellTicketName("チケット名" + String.valueOf(i));
				item.setSellTicketSales(new Long(1000 * i));
				item.setCashSales(new Long(2000 * i));
				item.setCreditSales(new Long(3000 * i));
				item.setTicketSellSales(new Long(4000 * i));
				item.setRegUser("miki");
				item.setRegDate(GrDate.strToTimestamp("2014/07/07 00:00:00", "yyyy/MM/dd hh:mm:ss"));
				item.setUpdUser("miki");
				list.add(item);
			}
			return list;
		}
	}

	private SalesStaffDailySummaryDto makeSalesStaffDailySummaryDto() {
		SalesStaffDailySummaryDto salesStaffDailySummaryDto = new SalesStaffDailySummaryDto();
		salesStaffDailySummaryDto.setTotalSales(1000L);
		salesStaffDailySummaryDto.setTotalVisitorCount(10L);
		salesStaffDailySummaryDto.setDiscountAll(999L);
		salesStaffDailySummaryDto.setNominateTechSales(998L);
		salesStaffDailySummaryDto.setNominateTechCount(11L);
		salesStaffDailySummaryDto.setFreeTechSales(997L);
		salesStaffDailySummaryDto.setFreeTechCount(12L);
		salesStaffDailySummaryDto.setTicketSales(10996L);
		salesStaffDailySummaryDto.setTicketSalesCount(13L);
		salesStaffDailySummaryDto.setStoreSellSales(995L);
		salesStaffDailySummaryDto.setStoreSellCount(14L);
		salesStaffDailySummaryDto.setCompanySales(994L);
		salesStaffDailySummaryDto.setNominateSales(993L);
		salesStaffDailySummaryDto.setEntrancePriceSales(992L);
		salesStaffDailySummaryDto.setCancellationPriceSales(991L);
		salesStaffDailySummaryDto.setReceivable(990L);
		salesStaffDailySummaryDto.setDiscountAll(989L);
		salesStaffDailySummaryDto.setNextReserveCount(988L);
//		salesStaffDailySummaryDto.setNextReservePercent(98.7f);

		return salesStaffDailySummaryDto;
	}

	public void testProceedsSummary正常処理前受機能有効() throws ParseException {
		Hmma21CommonDto hmma21Common;
		SalesStaffDailySummaryDto salesStaffDailySummaryDto;

		hmma21Common = createHmma21CommonMAEUKE();
		salesStaffDailySummaryDto = makeSalesStaffDailySummaryDto();

		TicketUse ticketUse = new TestTicketUse(hmma21Common).execute();
		TicketItems ticketItems = new TestTicketItems(hmma21Common, ticketUse).execute();
		ProceedsSummary actual = new ProceedsSummary(salesStaffDailySummaryDto, ticketItems)
				.execute();
		assertEquals(new Long(11000), actual.totalSales);
		assertEquals(new Long(10), actual.totalCount);
		assertEquals(new Float(1100.0), actual.totalCustomerUnitPrice);
		assertEquals("1100.0", actual.totalCustomerUnitPriceDisp);

		assertEquals(new Long(998), actual.totalNominate);
		assertEquals(new Long(11L), actual.totalNominateCount);
		assertEquals(new Float(90.727272), actual.totalNominateUnitPrice);
		assertEquals("90.7", actual.totalNominateUnitPriceDisp);

		assertEquals(new Long(997), actual.totalFree);
		assertEquals(new Long(12), actual.totalFreeCount);
		assertEquals(new Float(83.083333), actual.totalFreeUnitPrice);
		assertEquals("83.1", actual.totalFreeUnitPriceDisp);

		assertEquals(new Long(20996), actual.totalTicket);
		assertEquals(new Long(13), actual.totalTicketCount);
		assertEquals(new Float(1615.07692), actual.totalTicketUnitPrice);
		assertEquals("1615.1", actual.totalTicketUnitPriceDisp);

		assertEquals(new Long(995), actual.totalSell);
		assertEquals(new Long(14), actual.totalSellCount);
		assertEquals(new Float(71.071428), actual.totalSellUnitPrice);
		assertEquals("71.1", actual.totalSellUnitPriceDisp);

		assertEquals(new Long(994), actual.companySales);
		assertEquals(new Long(993), actual.totalNominatePrice);
		assertEquals(new Long(992), actual.nyukaikinUriage);
		assertEquals(new Long(991), actual.cancellationFee);
		assertEquals(new Long(990), actual.totalReceivable);
		assertEquals(new Long(989), actual.totalDiscount);

		assertTrue(actual.existNextReserveItems);
		assertEquals(new Long(988), actual.nextReserveCount);
//		assertEquals("98.7", actual.nextReservePercentDisp);

	}

	public void testProceedsSummary正常処理前受機能無効() throws ParseException {
		Hmma21CommonDto hmma21Common;
		SalesStaffDailySummaryDto salesStaffDailySummaryDto;

		hmma21Common = createHmma21CommonNOTMAEUKE();
		salesStaffDailySummaryDto = makeSalesStaffDailySummaryDto();

		TicketUse ticketUse = new TestTicketUse(hmma21Common).execute();
		TicketItems ticketItems = new TestTicketItems(hmma21Common, ticketUse).execute();
		ProceedsSummary actual = new ProceedsSummary(salesStaffDailySummaryDto, ticketItems)
				.execute();
		assertEquals(new Long(1000), actual.totalSales);
		assertEquals(new Long(10), actual.totalCount);
		assertEquals(new Float(100.0), actual.totalCustomerUnitPrice);
		assertEquals("100.0", actual.totalCustomerUnitPriceDisp);

		assertEquals(new Long(998), actual.totalNominate);
		assertEquals(new Long(11L), actual.totalNominateCount);
		assertEquals(new Float(90.727272), actual.totalNominateUnitPrice);
		assertEquals("90.7", actual.totalNominateUnitPriceDisp);

		assertEquals(new Long(997), actual.totalFree);
		assertEquals(new Long(12), actual.totalFreeCount);
		assertEquals(new Float(83.083333), actual.totalFreeUnitPrice);
		assertEquals("83.1", actual.totalFreeUnitPriceDisp);

		assertEquals(new Long(10996), actual.totalTicket);
		assertEquals(new Long(13), actual.totalTicketCount);
		assertEquals(new Float(845.8461), actual.totalTicketUnitPrice);
		assertEquals("845.8", actual.totalTicketUnitPriceDisp);

		assertEquals(new Long(995), actual.totalSell);
		assertEquals(new Long(14), actual.totalSellCount);
		assertEquals(new Float(71.071428), actual.totalSellUnitPrice);
		assertEquals("71.1", actual.totalSellUnitPriceDisp);

		assertEquals(new Long(994), actual.companySales);
		assertEquals(new Long(993), actual.totalNominatePrice);
		assertEquals(new Long(992), actual.nyukaikinUriage);
		assertEquals(new Long(991), actual.cancellationFee);
		assertEquals(new Long(990), actual.totalReceivable);
		assertEquals(new Long(989), actual.totalDiscount);

		assertTrue(actual.existNextReserveItems);
		assertEquals(new Long(988), actual.nextReserveCount);
//		assertEquals("98.7", actual.nextReservePercentDisp);

	}

	public void testGoodsGroupItems正常処理() throws ParseException {
		Hmma21CommonDto hmma21Common;
		hmma21Common = createHmma21CommonMAEUKE();

		GoodsGroupItems actual = new TestGoodsGroupItems(hmma21Common).execute();
		for (int i = 0; i < actual.goodsGroupItems.size(); i++) {
			assertEquals("グループ名" + String.valueOf(i), actual.goodsGroupItems.get(i)
					.getSellGroupName());
			assertEquals(new Long(1000 * i), actual.goodsGroupItems.get(i).getSellGroupSales());
		}
	}

	class TestGoodsGroupItemsZero extends GoodsGroupItems {

		public TestGoodsGroupItemsZero(Hmma21CommonDto hmma21Common) {
			super(hmma21Common);
		}

		@Override
		protected List<SalesStaffGroupDailySummaryDto> selectSalesStaffGroupDailySummaryList() {
			List<SalesStaffGroupDailySummaryDto> list = new ArrayList<SalesStaffGroupDailySummaryDto>();
			return list;
		}
	}

	public void testGoodsGroupItems０件処理() throws ParseException {
		Hmma21CommonDto hmma21Common;
		hmma21Common = createHmma21CommonMAEUKE();

		GoodsGroupItems actual = new TestGoodsGroupItemsZero(hmma21Common).execute();
		assertEquals(0, actual.goodsGroupItems.size());
	}

	class TestApproachItems extends ApproachItems {

		public TestApproachItems(Hmma21CommonDto hmma21Common) {
			super(hmma21Common);
		}

		protected List<SalesStaffApproachTypeDailySummaryDto> selectSalesStaffApproachTypeDailySummaryList() {
			List<SalesStaffApproachTypeDailySummaryDto> list = new ArrayList<SalesStaffApproachTypeDailySummaryDto>();
			for (int i = 0; i < 5; i++) {
				SalesStaffApproachTypeDailySummaryDto item = new SalesStaffApproachTypeDailySummaryDto();
				item.setCompanyCd(322);
				item.setOfficeCd(519);
				item.setOpenDate("20140707");
				item.setHaUserId("test");
				item.setApproachGoodsId(String.valueOf(i));
				item.setGoodsName("アプローチ商品名" + String.valueOf(i));
				item.setApproachCount(new Long(5 * i));
				item.setContractsCount(new Long(3 * i));
				item.setNotContractsCount(new Long(2 * i));
				item.setRegUser("miki");
				item.setRegDate(GrDate.strToTimestamp("2014/07/07 00:00:00", "yyyy/MM/dd hh:mm:ss"));
				item.setUpdUser("miki");
				list.add(item);
			}
			return list;
		}
	}

	public void testApproachItems正常処理() throws ParseException {
		Hmma21CommonDto hmma21Common;
		hmma21Common = createHmma21CommonMAEUKE();

		ApproachItems actual = new TestApproachItems(hmma21Common).execute();
		assertTrue(actual.existApproachItems);
		assertEquals(5, actual.approachItems.size());
	}

	class TestApproachItemsZero extends ApproachItems {

		public TestApproachItemsZero(Hmma21CommonDto hmma21Common) {
			super(hmma21Common);
		}

		protected List<SalesStaffApproachTypeDailySummaryDto> selectSalesStaffApproachTypeDailySummaryList() {
			List<SalesStaffApproachTypeDailySummaryDto> list = new ArrayList<SalesStaffApproachTypeDailySummaryDto>();
			return list;
		}
	}

	public void testApproachItems０件処理() throws ParseException {
		Hmma21CommonDto hmma21Common;
		hmma21Common = createHmma21CommonMAEUKE();

		ApproachItems actual = new TestApproachItemsZero(hmma21Common).execute();
		assertEquals(0, actual.approachItems.size());
	}

	public void testStayTime正常処理() {

		SalesStaffDailySummaryDto salesStaffDailySummaryDto = new SalesStaffDailySummaryDto();
		salesStaffDailySummaryDto.setStayTimeTotal(1000L);
		salesStaffDailySummaryDto.setStayTimeStandard(300L);

		StayTime actual = new StayTime(salesStaffDailySummaryDto).execute();
		assertTrue(actual.existStayTimeItems);
		assertEquals("1000", actual.stayTimeTotal);
		assertEquals("300", actual.stayTimeStandard);
		assertEquals("700", actual.stayTimeDiff);
	}

	public void testScore正常終了() {
		SalesStaffDailySummaryDto salesStaffDailySummaryDto = new SalesStaffDailySummaryDto();
		salesStaffDailySummaryDto.setWorkPointTotal(100f);
		Score actual = new Score(salesStaffDailySummaryDto).execute();
		assertEquals(new Float(100), actual.workPointTotal);
	}

	public void testTicketItems正常処理() throws ParseException {
		Hmma21CommonDto hmma21Common;
		hmma21Common = createHmma21CommonMAEUKE();

		TicketUse ticketUse = new TestTicketUse(hmma21Common).execute();
		TicketItems actual = new TestTicketItems(hmma21Common, ticketUse).execute();
		assertEquals(4, actual.selectSalesStaffTicketDailySummaryList().size());

		assertEquals(new Long(25000), actual.totalSalesMaeukeCalc(15000L));
	}

	class TestTicketUse extends TicketUse {

		public TestTicketUse(Hmma21CommonDto TicketUse) {
			super(TicketUse);
		}

		protected List<SalesStaffTicketUsedDailySummaryDto> salesStaffTicketUsedDailySummaryList() {
			List<SalesStaffTicketUsedDailySummaryDto> list = new ArrayList<SalesStaffTicketUsedDailySummaryDto>();
			for (int i = 1; i < 5; i++) {
				SalesStaffTicketUsedDailySummaryDto item = new SalesStaffTicketUsedDailySummaryDto();
				list.add(item);
				item.setCompanyCd(322);
				item.setOfficeCd(519);
				item.setOpenDate("20140707");
				item.setHaUserId("999");
				item.setGoodsId(String.valueOf(i));
				item.setGoodsGroup(String.valueOf(i));
				item.setSellTicketName("利行チケット名" + String.valueOf(i));
				item.setUsedTicketCount(new Long(1000 * i));
				item.setUsedTicketPrice(new Long(2000 * i));
				item.setUsedTicketReceivable(new Long(3000 * i));
				item.setRegUser("miki");
				item.setRegDate(GrDate.strToTimestamp("2014/07/07 00:00:00", "yyyy/MM/dd hh:mm:ss"));
				item.setUpdUser("miki");
			}
			return list;
		}
	}

	public void testTicketUse正常処理() throws ParseException {
		Hmma21CommonDto hmma21Common;
		hmma21Common = createHmma21CommonMAEUKE();

		TicketUse actual = new TestTicketUse(hmma21Common).execute();
		assertEquals(4, actual.salesStaffTicketUsedDailySummaryList.size());
	}
}
