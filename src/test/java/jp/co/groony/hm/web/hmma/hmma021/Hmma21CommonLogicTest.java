package jp.co.groony.hm.web.hmma.hmma021;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.sql.Date;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.dto.SalesApproachTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesCardTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesCompanyGroupDailySummaryDto;
import jp.co.groony.hm.dto.SalesDailySummaryDto;
import jp.co.groony.hm.dto.SalesGroupDailySummaryDto;
import jp.co.groony.hm.dto.SalesSpecialDiscountDailySummaryDto;
import jp.co.groony.hm.dto.SalesTicketDailySummaryDto;
import jp.co.groony.hm.dto.SalesTicketTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesTicketUsedDailySummaryDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic;
import jp.co.groony.util.GrDate;

import org.junit.runner.RunWith;
import org.seasar.framework.unit.Seasar2;

@RunWith(Seasar2.class)
public class Hmma21CommonLogicTest extends Hmma21CommonLogic {

	class TestTicketItems extends TicketItems {

		public TestTicketItems(Hmma21CommonDto inputVo,
				SalesDailySummaryDto salesDailySummary,
				DepositTax depositTax,
				TicketUse ticketUse) {
			super(inputVo, salesDailySummary, depositTax, ticketUse);
		}

		@Override
		protected List<SalesTicketDailySummaryDto> selectSalesTicketDailySummaryList() {
			List<SalesTicketDailySummaryDto> list = new ArrayList<SalesTicketDailySummaryDto>();
			SalesTicketDailySummaryDto item = new SalesTicketDailySummaryDto();
			item.setSellTicketSales(new Long(1));
			item.setCashSales(new Long(2));
			item.setCreditSales(new Long(3));
			item.setTicketSellSales(new Long(4));
			item.setNewCustomertSales(new Long(5));
			item.setRepeatCustomertSales(new Long(6));
			item.setSexFemaleSales(new Long(7));
			item.setSexManSales(new Long(8));
			item.setSexOtherSales(new Long(9));
			list.add(item);
			return list;
		}
	}

	class TestApproachZero extends Approach implements Execute<Approach> {

		public TestApproachZero(Hmma21CommonDto inputVo) {
			super(inputVo);
		}

		@Override
		public List<SalesApproachTypeDailySummaryDto> selectApproachList() {
			List<SalesApproachTypeDailySummaryDto> list = new ArrayList<SalesApproachTypeDailySummaryDto>();
			return list;
		}
	}

	class TestApproach extends Approach implements Execute<Approach> {

		public TestApproach(Hmma21CommonDto inputVo) {
			super(inputVo);
		}

		@Override
		public List<SalesApproachTypeDailySummaryDto> selectApproachList() {
			List<SalesApproachTypeDailySummaryDto> list = new ArrayList<SalesApproachTypeDailySummaryDto>();
			for (int i = 0; i < 5; i++) {
				SalesApproachTypeDailySummaryDto item = new SalesApproachTypeDailySummaryDto();
				item.setCompanyCd(322);
				item.setOfficeCd(519);
				item.setOpenDate("20140707");
				item.setApproachGoodsId(String.valueOf(i));
				item.setGoodsName("名前" + String.valueOf(i));
				item.setApproachCount(new Long(5));
				item.setContractsCount(new Long(2));
				item.setNotContractsCount(new Long(3));
				list.add(item);
			}
			return list;
		}
	}

	class TestCompanySaleGoodsGroupItems extends CompanySaleGoodsGroupItems {

		public TestCompanySaleGoodsGroupItems(Hmma21CommonDto inputVo,
				SalesDailySummaryDto salesDailySummary,
				DepositTax depositTax,
				TicketItems ticketItems) {
			super(inputVo, salesDailySummary, depositTax, ticketItems);
		}

		@Override
		public List<SalesCompanyGroupDailySummaryDto> selectCompanyGroupDailySummaryList() {
			List<SalesCompanyGroupDailySummaryDto> list = new ArrayList<SalesCompanyGroupDailySummaryDto>();
			for (int i = 0; i < 5; i++) {
				SalesCompanyGroupDailySummaryDto item = new SalesCompanyGroupDailySummaryDto();
				item.setCompanyCd(322);
				item.setOfficeCd(519);
				item.setOpenDate("20140707");
				item.setGoodsGroup(String.valueOf(i));
				item.setSellGroupName("グループ名" + String.valueOf(i));
				item.setSellGroupSales(new Long(i));
				list.add(item);
			}
			return list;
		}
	}

	class TestCompanySaleGoodsGroupItemsZero extends CompanySaleGoodsGroupItems {

		public TestCompanySaleGoodsGroupItemsZero(Hmma21CommonDto inputVo,
				SalesDailySummaryDto salesDailySummary,
				DepositTax depositTax,
				TicketItems ticketItems) {
			super(inputVo, salesDailySummary, depositTax, ticketItems);
		}

		@Override
		public List<SalesCompanyGroupDailySummaryDto> selectCompanyGroupDailySummaryList() {
			List<SalesCompanyGroupDailySummaryDto> list = new ArrayList<SalesCompanyGroupDailySummaryDto>();
			return list;
		}
	}

	class TestCreditCompany extends CreditCompany {
		public TestCreditCompany(Hmma21CommonDto inputVo) {
			super(inputVo);
		}

		@Override
		protected List<SalesCardTypeDailySummaryDto> selectSalesCardTypeDailySummaryList() {
			List<SalesCardTypeDailySummaryDto> list = new ArrayList<SalesCardTypeDailySummaryDto>();
			for (int i = 0; i < 5; i++) {
				SalesCardTypeDailySummaryDto item = new SalesCardTypeDailySummaryDto();
				item.setCardTypeCd(String.valueOf(i));
				item.setUsedCardName("カード会社" + String.valueOf(i));
				item.setUsedCardCount(new Long(i));
				item.setUsedCardPrice(new Long(i));
				list.add(item);
			}
			return list;
		}
	}

	class TestCreditCompanyZero extends CreditCompany {
		public TestCreditCompanyZero(Hmma21CommonDto inputVo) {
			super(inputVo);
		}

		@Override
		protected List<SalesCardTypeDailySummaryDto> selectSalesCardTypeDailySummaryList() {
			List<SalesCardTypeDailySummaryDto> list = new ArrayList<SalesCardTypeDailySummaryDto>();
			return list;
		}
	}

	class TestGoodsGroupItems extends GoodsGroupItems {

		@Override
		protected List<SalesGroupDailySummaryDto> selectSalesGroupDailySummary() {
			List<SalesGroupDailySummaryDto> list = new ArrayList<SalesGroupDailySummaryDto>();
			for (int i = 0; i < 5; i++) {
				SalesGroupDailySummaryDto item = new SalesGroupDailySummaryDto();
				item.setGoodsGroup(String.valueOf(i));
				item.setSellGroupName("グループ名" + String.valueOf(i));
				item.setSellGroupSales(new Long(1000 * i));
				list.add(item);
			}
			return list;
		}

		public TestGoodsGroupItems(Hmma21CommonDto inputVo,
				SalesDailySummaryDto salesDailySummaryDto,
				TicketItems ticketItems,
				DepositTax depositTax) {
			super(inputVo, salesDailySummaryDto, ticketItems, depositTax);
		}

	}

	class TestGoodsGroupItemsZero extends GoodsGroupItems {

		@Override
		protected List<SalesGroupDailySummaryDto> selectSalesGroupDailySummary() {
			List<SalesGroupDailySummaryDto> list = new ArrayList<SalesGroupDailySummaryDto>();
			return list;
		}

		public TestGoodsGroupItemsZero(Hmma21CommonDto inputVo,
				SalesDailySummaryDto salesDailySummaryDto,
				TicketItems ticketItems,
				DepositTax depositTax) {
			super(inputVo, salesDailySummaryDto, ticketItems, depositTax);
		}

	}

	class TestDiscountSammary extends DiscountSammary {

		public TestDiscountSammary(Hmma21CommonDto inputVo,
				SalesDailySummaryDto salesDailySummary) {
			super(inputVo, salesDailySummary);
		}

		@Override
		protected List<SalesSpecialDiscountDailySummaryDto> selectSalesSpecialDiscountDailySummaryList() {
			List<SalesSpecialDiscountDailySummaryDto> list = new ArrayList<SalesSpecialDiscountDailySummaryDto>();
			for (int i = 0; i < 1; i++) {
				SalesSpecialDiscountDailySummaryDto item = new SalesSpecialDiscountDailySummaryDto();
				item.setSpecialDiscountName("割引名" + String.valueOf(i));
				item.setSpecialDiscountCount(new Long(i));
				item.setSpecialDiscountPrice(new Long(i + 1));
				list.add(item);
			}
			return list;
		}
	}

	class TestDiscountSammaryZero extends DiscountSammary {

		public TestDiscountSammaryZero(Hmma21CommonDto inputVo,
				SalesDailySummaryDto salesDailySummary) {
			super(inputVo, salesDailySummary);
		}

		@Override
		protected List<SalesSpecialDiscountDailySummaryDto> selectSalesSpecialDiscountDailySummaryList() {
			List<SalesSpecialDiscountDailySummaryDto> list = new ArrayList<SalesSpecialDiscountDailySummaryDto>();
			return list;
		}
	}

	class TestTicketItemsZero extends TicketItems {

		public TestTicketItemsZero(Maeuke notMaeuke,
				Hmma21CommonDto inputVo,
				SalesDailySummaryDto salesDailySummaryDto,
				DepositTax depositTax,
				TicketUse ticketUse) {
			super(inputVo, salesDailySummaryDto, depositTax, ticketUse);
		}

		@Override
		protected List<SalesTicketDailySummaryDto> selectSalesTicketDailySummaryList() {
			List<SalesTicketDailySummaryDto> list = new ArrayList<SalesTicketDailySummaryDto>();
			SalesTicketDailySummaryDto item = new SalesTicketDailySummaryDto();
			item.setSellTicketSales(new Long(1));
			return list;
		}
	}

	class TestTicketCertificate extends TicketCertificate {

		public TestTicketCertificate(Hmma21CommonDto inputVo) {
			super(inputVo);
		}

		@Override
		protected List<SalesTicketTypeDailySummaryDto> selectSalesTicketTypeDailySummaryList() {
			List<SalesTicketTypeDailySummaryDto> list = new ArrayList<SalesTicketTypeDailySummaryDto>();
			SalesTicketTypeDailySummaryDto item = new SalesTicketTypeDailySummaryDto();
			item.setTicketTypeCd("カード種類");
			item.setUsedTicketName("カード名");
			item.setUsedTicketCount(1L);
			item.setUsedTicketPrice(2L);
			list.add(item);
			return list;
		}
	}

	class TestTicketCertificateZero extends TicketCertificate {

		public TestTicketCertificateZero(Hmma21CommonDto inputVo) {
			super(inputVo);
		}

		@Override
		protected List<SalesTicketTypeDailySummaryDto> selectSalesTicketTypeDailySummaryList() {
			List<SalesTicketTypeDailySummaryDto> list = new ArrayList<SalesTicketTypeDailySummaryDto>();
			return list;
		}
	}

	class TestTicketUse extends TicketUse {

		public TestTicketUse(Hmma21CommonDto inputVo) {
			super(inputVo);
		}

		@Override
		protected List<SalesTicketUsedDailySummaryDto> salesTicketUsedDailySummaryDao() {
			List<SalesTicketUsedDailySummaryDto> list = new ArrayList<SalesTicketUsedDailySummaryDto>();
			for (int i = 0; i < 5; i++) {
				SalesTicketUsedDailySummaryDto item = new SalesTicketUsedDailySummaryDto();
				item.setSellTicketName("チケット名" + String.valueOf(i));
				item.setUsedTicketCount(new Long(i));
				item.setUsedTicketPrice(new Long(i));
				item.setUsedTicketReceivable(new Long(i));
				list.add(item);
			}
			return list;
		}
	}

	class TestProceedsSummary extends ProceedsSummary {

		public TestProceedsSummary(SalesDailySummaryDto salesDailySummary,
				Integer companyCd,
				Integer officeCd,
				Date outputDate,
				TicketItems ticketItems,
				DepositTax depositTax) {
			super(salesDailySummary,
				companyCd,
				officeCd,
				outputDate,
				ticketItems,
				depositTax);
		}

		@Override
		protected Long getDailyProceeds(Integer i, Integer m, Date l) {
			return 500L;
		}
	}

	public Hmma21CommonLogic	hmma21CommonLogic	= new Hmma21CommonLogic();

	public void testCreateファクトリ正常処理() throws ParseException {
		Hmma21CommonDto inputVo = new Hmma21CommonDto(322,
				519,
				"20140707",
				"20140707",
				GrDate.strToDate("2014-07-07"),
				Maeuke.MAEUKE,
				"testUser");
		assertNotNull(hmma21CommonLogic.createHeader(null,
				null,
				null,
				null,
				null));
		assertNotNull(hmma21CommonLogic.createDepositTax(new SalesDailySummaryDto()));
		assertNotNull(hmma21CommonLogic.createProceedsSummary(new SalesDailySummaryDto(),
				null,
				null,
				null,
				new TicketItems(),
				null));
		assertNotNull(hmma21CommonLogic.createProceedsItems(new SalesDailySummaryDto(),
				new TicketItems(),
				null));
		assertNotNull(hmma21CommonLogic.createCustomerItems(new SalesDailySummaryDto(),
				new TicketItems(),
				null));
		assertNotNull(hmma21CommonLogic.createGoodsGroupItemsVo(inputVo,
				new SalesDailySummaryDto(),
				new TicketItems(),
				null));
		assertNotNull(hmma21CommonLogic.createCompanySaleGoodsGroupItems(inputVo,
				new SalesDailySummaryDto(),
				null,
				null));
		assertNotNull(hmma21CommonLogic.createTicketItems(inputVo,
				new SalesDailySummaryDto(),
				null,
				null));
		assertNotNull(hmma21CommonLogic.createDenomination(new SalesDailySummaryDto(),
				new TicketItems(),
				null));
		assertNotNull(hmma21CommonLogic.createApproach(inputVo));
		assertNotNull(hmma21CommonLogic.createChargeAccountDebit(new SalesDailySummaryDto()));
		assertNotNull(hmma21CommonLogic.createTicketUse(inputVo));
		assertNotNull(hmma21CommonLogic.createCustomer(new SalesDailySummaryDto(),
				new TicketItems()));
		assertNotNull(hmma21CommonLogic.createCreditCompany(inputVo));
		assertNotNull(hmma21CommonLogic.createTicketCertificate(inputVo));
		assertNotNull(hmma21CommonLogic.createStayTiem(new SalesDailySummaryDto()));
		assertNotNull(hmma21CommonLogic.createDiscountSammary(inputVo,
				new SalesDailySummaryDto()));

	}

	public void testApproach正常処理() throws ParseException {
		Hmma21CommonDto inputVo;
		inputVo = createHmma21CommonMAEUKE();
		Approach approach = new TestApproach(inputVo).execute();

		assertEquals(5, approach.approachItems.size());
		assertEquals(true, approach.existApproachItems);
		for (int i = 0; i < 5; i++) {
			assertEquals(new Long(5),
					approach.approachItems.get(i).getApproachTotalCount());
			assertEquals(new Long(2),
					approach.approachItems.get(i).getApproachContractCount());
			assertEquals(new Long(3),
					approach.approachItems.get(i).getApproachNocontractCount());
			assertEquals("名前" + String.valueOf(i),
					approach.approachItems.get(i).getApproachGoodsName());
		}
	}

	private Hmma21CommonDto createHmma21CommonMAEUKE() throws ParseException {
		Hmma21CommonDto inputVo = new Hmma21CommonDto(322,
				519,
				"20140707",
				"20140707",
				GrDate.strToDate("2014-07-07"),
				Maeuke.MAEUKE,
				"testUser");
		return inputVo;
	}

	private Hmma21CommonDto createHmma21CommonNOTMAEUKE() throws ParseException {
		Hmma21CommonDto inputVo = new Hmma21CommonDto(322,
				519,
				"20140707",
				"20140707",
				GrDate.strToDate("2014-07-07"),
				Maeuke.NOT_MAEUKE,
				"testUser");
		return inputVo;
	}

	public void testApproach０件処理() throws ParseException {

		Hmma21CommonDto inputVo;
		Approach approach;
		inputVo = createHmma21CommonMAEUKE();
		approach = new TestApproachZero(inputVo).execute();
		assertEquals(0, approach.approachItems.size());
		assertEquals(false, approach.existApproachItems);

		inputVo = createHmma21CommonNOTMAEUKE();
		approach = new TestApproachZero(inputVo).execute();
		assertEquals(0, approach.approachItems.size());
		assertEquals(false, approach.existApproachItems);
	}

	public void testChargeAccountDebit正常処理() {

		SalesDailySummaryDto salesDailySummaryDto = makeSalesDailySummaryDto();
		ChargeAccountDebit actual = new ChargeAccountDebit(salesDailySummaryDto).execute();

		assertEquals(new Long(-1), actual.todayReceivable);

	}

	public void tetCompanySaleGoodsGroupItems正常処理() throws ParseException {

		Hmma21CommonDto inputVo = createHmma21CommonMAEUKE();
		SalesDailySummaryDto salesDailySummary = makeSalesDailySummaryDto();

		DepositTax depositTax = new DepositTax(salesDailySummary).execute();
		TicketUse ticketUse = new TestTicketUse(inputVo).execute();
		TicketItems ticketItems = new TestTicketItems(inputVo,
				salesDailySummary,
				depositTax,
				ticketUse).execute();
		CompanySaleGoodsGroupItems actual = new TestCompanySaleGoodsGroupItems(inputVo,
				salesDailySummary,
				depositTax,
				ticketItems).execute();

		assertEquals(5, actual.companyGoodsGroupItems.size());

		assertEquals(new Long(0),
				actual.companyGoodsGroupItems.get(0).getSellGroupSales());
		assertEquals(new Long(0),
				actual.companyGoodsGroupItems.get(0).getSellGroupTax());
		assertEquals(new Float(0.0),
				actual.companyGoodsGroupItems.get(0).getSellGroupRate());
		assertEquals("0.0",
				actual.companyGoodsGroupItems.get(0).getSellGroupRateDsp());

		assertEquals(new Long(1),
				actual.companyGoodsGroupItems.get(1).getSellGroupSales());
		assertEquals(new Long(0),
				actual.companyGoodsGroupItems.get(1).getSellGroupTax());
		assertEquals(new Float(0.049776006),
				actual.companyGoodsGroupItems.get(1).getSellGroupRate());
		assertEquals("0.0",
				actual.companyGoodsGroupItems.get(1).getSellGroupRateDsp());

		assertEquals(new Long(2),
				actual.companyGoodsGroupItems.get(2).getSellGroupSales());
		assertEquals(new Long(0),
				actual.companyGoodsGroupItems.get(2).getSellGroupTax());
		assertEquals(new Float(0.09955201),
				actual.companyGoodsGroupItems.get(2).getSellGroupRate());
		assertEquals("0.1",
				actual.companyGoodsGroupItems.get(2).getSellGroupRateDsp());

		assertEquals(new Long(3),
				actual.companyGoodsGroupItems.get(3).getSellGroupSales());
		assertEquals(new Long(0),
				actual.companyGoodsGroupItems.get(3).getSellGroupTax());
		assertEquals(new Float(0.14932802),
				actual.companyGoodsGroupItems.get(3).getSellGroupRate());
		assertEquals("0.1",
				actual.companyGoodsGroupItems.get(3).getSellGroupRateDsp());

		assertEquals(new Long(4),
				actual.companyGoodsGroupItems.get(4).getSellGroupSales());
		assertEquals(new Long(0),
				actual.companyGoodsGroupItems.get(4).getSellGroupTax());
		assertEquals(new Float(0.19910403),
				actual.companyGoodsGroupItems.get(4).getSellGroupRate());
		assertEquals("0.2",
				actual.companyGoodsGroupItems.get(4).getSellGroupRateDsp());
	}

	public void tetCompanySaleGoodsGroupItems０件処理() throws ParseException {

		Hmma21CommonDto inputVo;

		inputVo = createHmma21CommonMAEUKE();
		SalesDailySummaryDto salesDailySummaryDto = makeSalesDailySummaryDto();

		DepositTax depositTax = new DepositTax(salesDailySummaryDto).execute();
		TicketUse ticketUse = new TestTicketUse(inputVo).execute();
		TicketItems ticketItems = new TestTicketItems(inputVo,
				salesDailySummaryDto,
				depositTax,
				ticketUse).execute();

		CompanySaleGoodsGroupItems actual = new TestCompanySaleGoodsGroupItemsZero(inputVo,
				salesDailySummaryDto,
				depositTax,
				ticketItems).execute();

		assertEquals(0, actual.companyGoodsGroupItems.size());
	}

	public void testCreateTankaDisp正常処理() {
		CreateTankaDispVo actual;
		actual = createTankaDisp(new Long(100), new Long(200));
		assertEquals(100, actual.count);
		assertEquals(new Float(2.0), new Float(actual.unitPrice));
		assertEquals("2.0", actual.PriceDsp);

		actual = createTankaDisp(new Long(-100), new Long(200));
		assertEquals(-100, actual.count);
		assertEquals(new Float(0.0), new Float(actual.unitPrice));
		assertEquals("0.0", actual.PriceDsp);

	}

	public void testCreditCompany正常処理() throws ParseException {
		Hmma21CommonDto inputVo;
		inputVo = createHmma21CommonMAEUKE();

		CreditCompany actual = new TestCreditCompany(inputVo).execute();
		assertEquals(5, actual.cardItems.size());
		assertEquals(true, actual.existCardItems);
		for (int i = 0; i < actual.cardItems.size(); i++) {
			assertEquals("カード会社" + String.valueOf(i),
					actual.cardItems.get(i).getUsedCardName());
			assertEquals(new Long(i),
					actual.cardItems.get(i).getUsedCardCount());
			assertEquals(new Long(i),
					actual.cardItems.get(i).getUsedCardPrice());
		}
	}

	public void testCreditCompany０件処理() throws ParseException {
		Hmma21CommonDto inputVo;
		inputVo = createHmma21CommonMAEUKE();

		CreditCompany actual = new TestCreditCompanyZero(inputVo).execute();
		assertEquals(0, actual.cardItems.size());
		assertEquals(false, actual.existCardItems);
	}

	public void testGoodsGroupItems正常処理() throws ParseException {

		Hmma21CommonDto inputVo;

		inputVo = createHmma21CommonMAEUKE();
		SalesDailySummaryDto salesDailySummary = makeSalesDailySummaryDto();

		DepositTax depositTax = new DepositTax(salesDailySummary).execute();
		TicketUse ticketUse = new TestTicketUse(inputVo).execute();
		TicketItems ticketItems = new TestTicketItems(inputVo,
				salesDailySummary,
				depositTax,
				ticketUse).execute();

		Map<String, Long> map = new HashMap<String, Long>();
		map.put("1", new Long(1));
		ticketItems.map = map;

		GoodsGroupItems actual = new TestGoodsGroupItems(inputVo,
				salesDailySummary,
				ticketItems,
				depositTax).execute();
		assertEquals(5, actual.goodsGroupItems.size());
		assertEquals(true, actual.existGoodsGroupItems);

		assertEquals("グループ名0", actual.goodsGroupItems.get(0).getSellGroupName());
		assertEquals(new Long(0),
				actual.goodsGroupItems.get(0).getSellGroupSales());
		assertEquals(new Long(0),
				actual.goodsGroupItems.get(0).getSellGroupTax());
		assertEquals(new Float(0.0),
				actual.goodsGroupItems.get(0).getSellGroupRate());
		assertEquals("0.0", actual.goodsGroupItems.get(0).getSellGroupRateDsp());

		assertEquals("グループ名1", actual.goodsGroupItems.get(1).getSellGroupName());
		assertEquals(new Long(999),
				actual.goodsGroupItems.get(1).getSellGroupSales());
		assertEquals(new Long(74),
				actual.goodsGroupItems.get(1).getSellGroupTax());
		assertEquals(new Float(49.726234),
				actual.goodsGroupItems.get(1).getSellGroupRate());
		assertEquals("49.7",
				actual.goodsGroupItems.get(1).getSellGroupRateDsp());

		assertEquals("グループ名2", actual.goodsGroupItems.get(2).getSellGroupName());
		assertEquals(new Long(2000),
				actual.goodsGroupItems.get(2).getSellGroupSales());
		assertEquals(new Long(148),
				actual.goodsGroupItems.get(2).getSellGroupTax());
		assertEquals(new Float(99.552015),
				actual.goodsGroupItems.get(2).getSellGroupRate());
		assertEquals("99.6",
				actual.goodsGroupItems.get(2).getSellGroupRateDsp());

		assertEquals("グループ名3", actual.goodsGroupItems.get(3).getSellGroupName());
		assertEquals(new Long(3000),
				actual.goodsGroupItems.get(3).getSellGroupSales());
		assertEquals(new Long(222),
				actual.goodsGroupItems.get(3).getSellGroupTax());
		assertEquals(new Float(149.32803),
				actual.goodsGroupItems.get(3).getSellGroupRate());
		assertEquals("149.3",
				actual.goodsGroupItems.get(3).getSellGroupRateDsp());

		assertEquals("グループ名4", actual.goodsGroupItems.get(4).getSellGroupName());
		assertEquals(new Long(4000),
				actual.goodsGroupItems.get(4).getSellGroupSales());
		assertEquals(new Long(296),
				actual.goodsGroupItems.get(4).getSellGroupTax());
		assertEquals(new Float(199.10403),
				actual.goodsGroupItems.get(4).getSellGroupRate());
		assertEquals("199.1",
				actual.goodsGroupItems.get(4).getSellGroupRateDsp());
	}

	public void testGoodsGroupItems０件処理() throws ParseException {

		Hmma21CommonDto inputVo;

		inputVo = createHmma21CommonMAEUKE();
		SalesDailySummaryDto salesDailySummaryDto = makeSalesDailySummaryDto();

		DepositTax depositTax = new DepositTax(salesDailySummaryDto).execute();
		TicketItems ticketItems = new TestTicketItems(inputVo,
				salesDailySummaryDto,
				depositTax,
				new TestTicketUse(inputVo).execute()).execute();
		Map<String, Long> map = new HashMap<String, Long>();
		map.put("1", new Long(1));
		ticketItems.map = map;

		GoodsGroupItems actual = new TestGoodsGroupItemsZero(inputVo,
				salesDailySummaryDto,
				ticketItems,
				depositTax).execute();
		assertEquals(0, actual.goodsGroupItems.size());
		assertEquals(false, actual.existGoodsGroupItems);

	}

	public void testDiscountSammary正常処理() throws ParseException {

		Hmma21CommonDto inputVo;
		inputVo = createHmma21CommonMAEUKE();

		SalesDailySummaryDto salesDailySummary = new SalesDailySummaryDto();
		salesDailySummary.setDiscountCount(new Long(1));
		salesDailySummary.setDiscount(new Long(2));
		salesDailySummary.setDiscountCouponCount(new Long(3));
		salesDailySummary.setDiscountCoupon(new Long(4));
		salesDailySummary.setDiscountPointCount(new Long(5));
		salesDailySummary.setDiscountPoint(new Long(6));
		salesDailySummary.setDiscountCompanyCount(new Long(7));
		salesDailySummary.setDiscountCompany(new Long(8));

		DiscountSammary actual = new TestDiscountSammary(inputVo,
				salesDailySummary).execute();
		assertEquals(new Long(1),
				actual.totalDiscountItems.get(0).getTotalDiscountCount());
		assertEquals(new Long(2),
				actual.totalDiscountItems.get(0).getTotalDiscountPrice());
		assertEquals(new Long(3),
				actual.totalDiscountItems.get(1).getTotalDiscountCount());
		assertEquals(new Long(4),
				actual.totalDiscountItems.get(1).getTotalDiscountPrice());
		assertEquals(new Long(5),
				actual.totalDiscountItems.get(2).getTotalDiscountCount());
		assertEquals(new Long(-6),
				actual.totalDiscountItems.get(2).getTotalDiscountPrice());
		assertEquals(new Long(7),
				actual.totalDiscountItems.get(3).getTotalDiscountCount());
		assertEquals(new Long(8),
				actual.totalDiscountItems.get(3).getTotalDiscountPrice());

		for (int i = 4; i < actual.totalDiscountItems.size(); i++) {
			assertEquals("割引名" + String.valueOf(i - 4),
					actual.totalDiscountItems.get(i).getTotalDiscountName());
			assertEquals(new Long(i - 4),
					actual.totalDiscountItems.get(i).getTotalDiscountCount());
			assertEquals(new Long(i - 4 + 1),
					actual.totalDiscountItems.get(i).getTotalDiscountPrice());
		}
	}

	public void testDiscountSammary０件処理() throws ParseException {

		Hmma21CommonDto inputVo;
		inputVo = createHmma21CommonMAEUKE();

		SalesDailySummaryDto salesDailySummary = new SalesDailySummaryDto();
		salesDailySummary.setDiscountCount(new Long(1));
		salesDailySummary.setDiscount(new Long(2));
		salesDailySummary.setDiscountCouponCount(new Long(3));
		salesDailySummary.setDiscountCoupon(new Long(4));
		salesDailySummary.setDiscountPointCount(new Long(5));
		salesDailySummary.setDiscountPoint(new Long(6));
		salesDailySummary.setDiscountCompanyCount(new Long(7));
		salesDailySummary.setDiscountCompany(new Long(8));

		DiscountSammary actual = new TestDiscountSammaryZero(inputVo,
				salesDailySummary).execute();
		assertEquals(new Long(1),
				actual.totalDiscountItems.get(0).getTotalDiscountCount());
		assertEquals(new Long(2),
				actual.totalDiscountItems.get(0).getTotalDiscountPrice());
		assertEquals(new Long(3),
				actual.totalDiscountItems.get(1).getTotalDiscountCount());
		assertEquals(new Long(4),
				actual.totalDiscountItems.get(1).getTotalDiscountPrice());
		assertEquals(new Long(5),
				actual.totalDiscountItems.get(2).getTotalDiscountCount());
		assertEquals(new Long(-6),
				actual.totalDiscountItems.get(2).getTotalDiscountPrice());
		assertEquals(new Long(7),
				actual.totalDiscountItems.get(3).getTotalDiscountCount());
		assertEquals(new Long(8),
				actual.totalDiscountItems.get(3).getTotalDiscountPrice());

		assertEquals(4, actual.totalDiscountItems.size());
	}

	public void testTicketItems前受け機能有効０件処理() throws ParseException {

		Hmma21CommonDto inputVo;
		inputVo = createHmma21CommonMAEUKE();

		SalesDailySummaryDto salesDailySummaryDto = makeSalesDailySummaryDto();

		DepositTax depositTax = new DepositTax(salesDailySummaryDto).execute();

		TicketItems actual = new TestTicketItemsZero(Maeuke.NOT_MAEUKE,
				inputVo,
				salesDailySummaryDto,
				depositTax,
				new TestTicketUse(inputVo)).execute();
		assertEquals(0, actual.ticketSellItems.size());
		assertEquals(false, actual.existTicketSellItems);
		assertEquals(0, actual.map.size());
	}

	public void testTicketItems前受け機能有効の正常処理() throws ParseException {

		Hmma21CommonDto inputVo;

		inputVo = createHmma21CommonMAEUKE();
		SalesDailySummaryDto salesDailySummary = makeSalesDailySummaryDto();

		DepositTax depositTax = new DepositTax(salesDailySummary).execute();
		TicketUse ticketUse = new TestTicketUse(inputVo).execute();
		TicketItems actual = new TestTicketItems(inputVo,
				salesDailySummary,
				depositTax,
				ticketUse).execute();

		assertEquals(1, actual.ticketSellItems.size());
		assertEquals(true, actual.existTicketSellItems);
		assertEquals(new Long(1),
				actual.ticketSellItems.get(0).getSellTicketSales());
		assertEquals(new Long(0),
				actual.ticketSellItems.get(0).getSellTicketTax());
		assertEquals(new Float(0.0),
				actual.ticketSellItems.get(0).getSellTicketRate());
		assertEquals("0.0",
				actual.ticketSellItems.get(0).getSellTicketRateDsp());

		assertEquals(1, actual.map.size());
	}

	public void testTicketCertificate正常処理() throws ParseException {

		Hmma21CommonDto inputVo;
		inputVo = createHmma21CommonMAEUKE();

		TicketCertificate actual = new TestTicketCertificate(inputVo).execute();
		assertEquals(true, actual.existTicketItems);
		assertEquals(1, actual.ticketItems.size());
		assertEquals("カード名", actual.ticketItems.get(0).getUsedTicketName());
		assertEquals(new Long(1),
				actual.ticketItems.get(0).getUsedTicketCount());
		assertEquals(new Long(2),
				actual.ticketItems.get(0).getUsedTicketPrice());
	}

	public void testTicketCertificate０件処理() throws ParseException {

		Hmma21CommonDto inputVo;
		inputVo = createHmma21CommonMAEUKE();

		TicketCertificate actual = new TestTicketCertificateZero(inputVo).execute();
		assertEquals(false, actual.existTicketItems);
		assertEquals(0, actual.ticketItems.size());
	}

	public void testStayTiem正常処理() {

		SalesDailySummaryDto salesDailySummaryDto = new SalesDailySummaryDto();
		salesDailySummaryDto.setStayTimeTotal(10);
		salesDailySummaryDto.setStayTimeStandard(8);
		StayTime actual = new StayTime(salesDailySummaryDto).execute();
		assertEquals(true, actual.existStayTimeItems);
		assertEquals("2", actual.stayTimeDiff);
	}

	public void testTicketUse正常処理() throws ParseException {
		Hmma21CommonDto inputVo;
		inputVo = createHmma21CommonMAEUKE();

		TicketUse actual = new TestTicketUse(inputVo).execute();
		for (int i = 0; i < actual.ticketUsedItems.size(); i++) {
			assertEquals("チケット名" + String.valueOf(i),
					actual.ticketUsedItems.get(i).getUsedTicketName());
			assertEquals(new Long(i),
					actual.ticketUsedItems.get(i).getUsedTicketCount());
			assertEquals(new Long(i),
					actual.ticketUsedItems.get(i).getUsedTicketPrice());
			assertEquals(new Long(i),
					actual.ticketUsedItems.get(i).getUsedTicketReceivable());
		}
	}

	public void testMaeuke正常処理() {
		Maeuke actual;
		actual = Maeuke.getMaeukeValue(0);
		assertEquals(Maeuke.NOT_MAEUKE, actual);

		actual = Maeuke.getMaeukeValue(1);
		assertEquals(Maeuke.MAEUKE, actual);

		boolean actual2;
		actual2 = Maeuke.getMaeukeOn(0);
		assertEquals(false, actual2);

		actual2 = Maeuke.getMaeukeOn(1);
		assertEquals(true, actual2);

		String actual3 = Maeuke.MAEUKE.getTicketTitleOfUriageMaeuke();
		assertEquals("前受", actual3);

		actual3 = Maeuke.NOT_MAEUKE.getTicketTitleOfUriageMaeuke();
		assertEquals("売上", actual3);
	}

	public void testCustomerItems正常処理() throws ParseException {
		Hmma21CommonDto inputVo;

		inputVo = createHmma21CommonMAEUKE();
		SalesDailySummaryDto salesDailySummaryDto = makeSalesDailySummaryDto();

		DepositTax depositTax = new DepositTax(salesDailySummaryDto).execute();
		TicketItems ticketItems = new TestTicketItems(inputVo,
				salesDailySummaryDto,
				depositTax,
				new TestTicketUse(inputVo).execute()).execute();
		CustomerItems actual = new CustomerItems(salesDailySummaryDto,
				ticketItems,
				depositTax).execute();

		assertEquals(new Long(995), actual.newCustomertSales);
		assertEquals(new Long(73), actual.newCustomertSalesTax);
		assertEquals(new Float(49.527126), actual.newCustomertSalesRate);
		assertEquals("49.5", actual.newCustomertSalesRateDsp);

		assertEquals(new Long(994), actual.repeatCustomertSales);
		assertEquals(new Long(73), actual.repeatCustomertSalesTax);
		assertEquals(new Float(49.477352), actual.repeatCustomertSalesRate);
		assertEquals("49.5", actual.repeatCustomertSalesRateDsp);

		assertEquals(new Long(993), actual.sexFemaleCustomerSales);
		assertEquals(new Long(73), actual.sexFemaleCustomerSalesTax);
		assertEquals(new Float(49.427574), actual.sexFemaleCustomerSalesRate);
		assertEquals("49.4", actual.sexFemaleCustomerSalesRateDsp);

		assertEquals(new Long(992), actual.sexManCustomerSales);
		assertEquals(new Long(73), actual.sexManCustomerSalesTax);
		assertEquals(new Float(49.3778), actual.sexManCustomerSalesRate);
		assertEquals("49.4", actual.sexManCustomerSalesRateDsp);

		assertEquals(new Long(991), actual.sexOtherCustomerSales);
		assertEquals(new Long(73), actual.sexOtherCustomerSalesTax);
		assertEquals(new Float(49.328023), actual.sexOtherCustomerSalesRate);
		assertEquals("49.3", actual.sexOtherCustomerSalesRateDsp);

	}

	public void testDenomination正常処理() throws ParseException {

		Hmma21CommonDto inputVo;
		SalesDailySummaryDto salesDailySummary;

		inputVo = createHmma21CommonMAEUKE();
		salesDailySummary = makeSalesDailySummaryDto();

		DepositTax depositTax = new DepositTax(salesDailySummary).execute();

		TicketItems ticketItems = new TestTicketItems(inputVo,
				salesDailySummary,
				depositTax,
				new TestTicketUse(inputVo).execute()).execute();
		Denomination actual = new Denomination(salesDailySummary,
				ticketItems,
				depositTax).execute();

		assertEquals(new Long(900), actual.cashSales);
		assertEquals(new Long(66), actual.cashSalesTax);
		assertEquals(new Float(45.0), actual.cashSalesRate);
		assertEquals("45.0", actual.cashSalesRateDsp);

		assertEquals(new Long(800), actual.creditSales);
		assertEquals(new Long(59), actual.creditSalesTax);
		assertEquals(new Float(40.0), actual.creditSalesRate);
		assertEquals("40.0", actual.creditSalesRateDsp);

		assertEquals(new Long(1613), actual.ticketSellSales);
		assertEquals(new Long(119), actual.ticketSellSalesTax);
		assertEquals(new Float(80.65), actual.ticketSellSalesRate);
		assertEquals("80.7", actual.ticketSellSalesRateDsp);

	}

	private SalesDailySummaryDto makeSalesDailySummaryDto() {
		SalesDailySummaryDto salesDailySummary = new SalesDailySummaryDto();
		salesDailySummary.setTotalSales(1000L);
		salesDailySummary.setTotalSales(2000L);
		salesDailySummary.setCashSales(902L);
		salesDailySummary.setCreditSales(803L);
		salesDailySummary.setTicketSellSales(1604L);
		salesDailySummary.setSalesProceedsTaxfree(1000L);
		salesDailySummary.setNominateTechSales(1000L);
		salesDailySummary.setNominateSales(1100L);
		salesDailySummary.setFreeTechSales(1200L);
		salesDailySummary.setEntrancePriceSales(1300L);
		salesDailySummary.setCancellationPriceSales(1400L);
		salesDailySummary.setStoreSellSales(1500L);
		salesDailySummary.setTicketSales(1604L);
		salesDailySummary.setCompanySales(1700L);
		salesDailySummary.setTotalPostage(900L);
		salesDailySummary.setTotalSettlementFee(800L);
		salesDailySummary.setSalesVisitorCount(9L);
		salesDailySummary.setUseTicketCount(10L);
		salesDailySummary.setUseTicket(300L);
		salesDailySummary.setTotalVisitorCount(11L);
		salesDailySummary.setTicketSalesCount(12L);
		salesDailySummary.setNominateTechCount(13L);
		salesDailySummary.setFreeTechCount(14L);
		salesDailySummary.setStoreSellCount(15L);
		salesDailySummary.setCompanySalesCount(16L);
		salesDailySummary.setNewCustomertCount(17L);
		salesDailySummary.setNewCustomertSales(1000L);
		salesDailySummary.setRepeatCustomertCount(18L);
		salesDailySummary.setRepeatCustomertSales(1000L);
		salesDailySummary.setSexFemaleCount(19L);
		salesDailySummary.setSexFemaleCustomerSales(1000L);
		salesDailySummary.setSexManCount(20L);
		salesDailySummary.setSexManCustomerSales(1000L);
		salesDailySummary.setSexOtherCount(21L);
		salesDailySummary.setSexOtherCustomerSales(1000L);
		salesDailySummary.setBeforeReceivable(new Long(1));
		salesDailySummary.setPaymentReceivable(new Long(2));
		salesDailySummary.setConsumptionTaxRate(new Float(8));
		return salesDailySummary;
	}

	public void testProceedsItems正常処理前受機能有効() throws ParseException {

		Hmma21CommonDto inputVo;
		SalesDailySummaryDto salesDailySummary;

		inputVo = createHmma21CommonMAEUKE();
		salesDailySummary = makeSalesDailySummaryDto();

		DepositTax depositTax = new DepositTax(salesDailySummary).execute();
		TicketItems ticketItems = new TestTicketItems(inputVo,
				salesDailySummary,
				depositTax,
				new TestTicketUse(inputVo).execute()).execute();
		ProceedsItems actual = new ProceedsItems(salesDailySummary,
				ticketItems,
				depositTax).execute();

		assertEquals(new Long(1000), actual.nominateTechSales);
		assertEquals(new Long(74), actual.nominateTechSalesTax);
		assertEquals(new Float(49.77601), actual.nominateTechRate);
		assertEquals("49.8", actual.nominateTechRateDsp);

		assertEquals(new Long(1100), actual.nominateSales);
		assertEquals(new Long(81), actual.nominateSalesTax);
		assertEquals(new Float(54.75361), actual.nominateSalesRate);
		assertEquals("54.8", actual.nominateSalesRateDsp);

		assertEquals(new Long(1200), actual.freeTechSales);
		assertEquals(new Long(88), actual.freeTechSalesTax);
		assertEquals(new Float(59.73121), actual.freeTechSalesRate);
		assertEquals("59.7", actual.freeTechSalesRateDsp);

		assertEquals(new Long(1300), actual.entrancePriceSales);
		assertEquals(new Long(96), actual.entrancePriceSalesTax);
		assertEquals(new Float(64.708810), actual.entrancePriceSalesRate);
		assertEquals("64.7", actual.entrancePriceSalesRateDsp);

		assertEquals(new Long(1400), actual.cancellationPriceSales);
		assertEquals(new Long(103), actual.cancellationPriceSalesTax);
		assertEquals(new Float(69.68642), actual.cancellationPriceSalesRate);
		assertEquals("69.7", actual.cancellationPriceSalesRateDsp);

		assertEquals(new Long(1500), actual.storeSellSales);
		assertEquals(new Long(111), actual.storeSellSalesTax);
		assertEquals(new Float(74.66402), actual.storeSellSalesRate);
		assertEquals("74.7", actual.storeSellSalesRateDsp);

		assertEquals(new Long(1613), actual.ticketSales);
		assertEquals(new Long(119), actual.ticketSalesTax);
		assertEquals(new Float(80.288704), actual.ticketSalesRate);
		assertEquals("80.3", actual.ticketSalesRateDsp);

		assertEquals(new Long(1700), actual.companySales);
		assertEquals(new Long(125), actual.companySalesTax);
		assertEquals(new Float(84.61921), actual.companySalesRate);
		assertEquals("84.6", actual.companySalesRateDsp);
	}

	public void testProceedsItems正常処理前受機能無効() throws ParseException {

		Hmma21CommonDto inputVo;
		SalesDailySummaryDto salesDailySummary;

		inputVo = createHmma21CommonNOTMAEUKE();
		salesDailySummary = makeSalesDailySummaryDto();

		DepositTax depositTax = new DepositTax(salesDailySummary).execute();
		TicketItems ticketItems = new TestTicketItems(inputVo,
				salesDailySummary,
				depositTax,
				new TestTicketUse(inputVo).execute()).execute();
		ProceedsItems actual = new ProceedsItems(salesDailySummary,
				ticketItems,
				depositTax).execute();

		assertEquals(new Long(1000), actual.nominateTechSales);
		assertEquals(new Long(74), actual.nominateTechSalesTax);
		assertEquals(new Float(50.0), actual.nominateTechRate);
		assertEquals("50.0", actual.nominateTechRateDsp);

		assertEquals(new Long(1100), actual.nominateSales);
		assertEquals(new Long(81), actual.nominateSalesTax);
		assertEquals(new Float(55.0), actual.nominateSalesRate);
		assertEquals("55.0", actual.nominateSalesRateDsp);

		assertEquals(new Long(1200), actual.freeTechSales);
		assertEquals(new Long(88), actual.freeTechSalesTax);
		assertEquals(new Float(60.000004), actual.freeTechSalesRate);
		assertEquals("60.0", actual.freeTechSalesRateDsp);

		assertEquals(new Long(1300), actual.entrancePriceSales);
		assertEquals(new Long(96), actual.entrancePriceSalesTax);
		assertEquals(new Float(65.0), actual.entrancePriceSalesRate);
		assertEquals("65.0", actual.entrancePriceSalesRateDsp);

		assertEquals(new Long(1400), actual.cancellationPriceSales);
		assertEquals(new Long(103), actual.cancellationPriceSalesTax);
		assertEquals(new Float(70.0), actual.cancellationPriceSalesRate);
		assertEquals("70.0", actual.cancellationPriceSalesRateDsp);

		assertEquals(new Long(1500), actual.storeSellSales);
		assertEquals(new Long(111), actual.storeSellSalesTax);
		assertEquals(new Float(75.0), actual.storeSellSalesRate);
		assertEquals("75.0", actual.storeSellSalesRateDsp);

		assertEquals(new Long(1604), actual.ticketSales);
		assertEquals(new Long(118), actual.ticketSalesTax);
		assertEquals(new Float(80.2), actual.ticketSalesRate);
		assertEquals("80.2", actual.ticketSalesRateDsp);

		assertEquals(new Long(1700), actual.companySales);
		assertEquals(new Long(125), actual.companySalesTax);
		assertEquals(new Float(85.0), actual.companySalesRate);
		assertEquals("85.0", actual.companySalesRateDsp);
	}

	public void testProceedsSummary正常処理() throws ParseException {
		Hmma21CommonDto inputVo;
		SalesDailySummaryDto salesDailySummary;

		inputVo = createHmma21CommonMAEUKE();
		salesDailySummary = makeSalesDailySummaryDto();

		DepositTax depositTax = new DepositTax(salesDailySummary).execute();
		TicketItems ticketItems = new TestTicketItems(inputVo,
				salesDailySummary,
				depositTax,
				new TestTicketUse(inputVo).execute()).execute();
		ProceedsSummary actual = new TestProceedsSummary(salesDailySummary,
				inputVo.companyCd,
				inputVo.officeCd,
				inputVo.kijyunDate,
				ticketItems,
				depositTax).execute();
		assertEquals(new Long(500), actual.objectsProceeds);
		assertEquals(new Long(37), actual.objectsProceedsTax);
		assertEquals(new Long(2009), actual.totalSales);
		assertEquals(new Long(148), actual.totalSalesTax);
		assertEquals(new Long(1509), actual.difference);
		assertEquals(new Long(111), actual.differenceTax);
		assertEquals(new Long(900), actual.totalPostage);
		assertEquals(new Long(66), actual.totalPostageTax);
		assertEquals(new Float(44.79841), actual.totalPostageRate);
		assertEquals("44.8", actual.totalPostageRateDsp);
		assertEquals(new Long(800), actual.totalSettlementFee);
		assertEquals(new Long(59), actual.totalSettlementFeeTax);
		assertEquals(new Float(39.820805), actual.totalSettlementFeeRate);
		assertEquals("39.8", actual.totalSettlementFeeRateDsp);
	}

	public void testCustomer正常処理() throws ParseException {

		Hmma21CommonDto inputVo;
		SalesDailySummaryDto salesDailySummary;

		salesDailySummary = makeSalesDailySummaryDto();

		inputVo = createHmma21CommonMAEUKE();
		DepositTax depositTax = new DepositTax(salesDailySummary).execute();
		TicketItems ticketItems = new TestTicketItems(inputVo,
				salesDailySummary,
				depositTax,
				new TestTicketUse(inputVo).execute()).execute();

		Customer actual = new Customer(salesDailySummary, ticketItems).execute();

		assertEquals(new Long(9), actual.salesVisitorCount);
		assertEquals(new Float(223.22223), actual.salesVisitorUnitPrice);
		assertEquals("223.2", actual.salesVisitorUnitPriceDsp);

		assertEquals(new Long(10), actual.useTicketCount);
		assertEquals(new Float(30.0), actual.useTicketUnitPrice);
		assertEquals("30.0", actual.useTicketUnitPriceDsp);

		assertEquals(new Long(11), actual.totalVisitorCount);

		assertEquals(new Long(12), actual.ticketSalesCount);
		assertEquals(new Float(133.66667), actual.ticketSalesUnitPrice);
		assertEquals("133.7", actual.ticketSalesUnitPriceDsp);
		assertEquals(new Float(133.33334), actual.ticketSalesCountRate);
		assertEquals("133.3", actual.ticketSalesCountRateDsp);

		assertEquals(new Long(13), actual.nominateTechCount);
		assertEquals(new Float(76.92308), actual.nominateTechUnitPrice);
		assertEquals("76.9", actual.nominateTechUnitPriceDsp);
		assertEquals(new Float(144.44444), actual.nominateTechCountRate);
		assertEquals("144.4", actual.nominateTechCountRateDsp);

		assertEquals(new Long(14), actual.freeTechCount);
		assertEquals(new Float(85.71429), actual.freeTechUnitPrice);
		assertEquals("85.7", actual.freeTechUnitPriceDsp);
		assertEquals(new Float(155.55556), actual.freeTechCountRate);
		assertEquals("155.6", actual.freeTechCountRateDsp);

		assertEquals(new Long(15), actual.storeSellCount);
		assertEquals(new Float(100.0), actual.storeSellUnitPrice);
		assertEquals("100.0", actual.storeSellUnitPriceDsp);
		assertEquals(new Float(166.66666), actual.storeSellCountRate);
		assertEquals("166.7", actual.storeSellCountRateDsp);

		assertEquals(new Long(16), actual.companySalesCount);
		assertEquals(new Float(106.25), actual.companySalesUnitPrice);
		assertEquals("106.3", actual.companySalesUnitPriceDsp);
		assertEquals(new Float(177.77779), actual.companySalesCountRate);
		assertEquals("177.8", actual.companySalesCountRateDsp);

		assertEquals(new Long(17), actual.newCustomertCount);
		assertEquals(new Float(58.82353), actual.newCustomertUnitPrice);
		assertEquals("58.8", actual.newCustomertUnitPriceDsp);
		assertEquals(new Float(188.88889), actual.newCustomertCountRate);
		assertEquals("188.9", actual.newCustomertCountRateDsp);

		assertEquals(new Long(18), actual.repeatCustomertCount);
		assertEquals(new Float(55.22222), actual.repeatCustomertUnitPrice);
		assertEquals("55.2", actual.repeatCustomertUnitPriceDsp);
		assertEquals(new Float(200.0), actual.repeatCustomertCountRate);
		assertEquals("200.0", actual.repeatCustomertCountRateDsp);

		assertEquals(new Long(19), actual.sexFemaleCount);
		assertEquals(new Float(52.263157), actual.sexFemaleUnitPrice);
		assertEquals("52.3", actual.sexFemaleUnitPriceDsp);
		assertEquals(new Float(211.11111), actual.sexFemaleCountRate);
		assertEquals("211.1", actual.sexFemaleCountRateDsp);

		assertEquals(new Long(20), actual.sexManCount);
		assertEquals(new Float(49.6), actual.sexManUnitPrice);
		assertEquals("49.6", actual.sexManUnitPriceDsp);
		assertEquals(new Float(222.22223), actual.sexManCountRate);
		assertEquals("222.2", actual.sexManCountRateDsp);

		assertEquals(new Long(21), actual.sexOtherCount);
		assertEquals(new Float(47.190475), actual.sexOtherUnitPrice);
		assertEquals("47.2", actual.sexOtherUnitPriceDsp);
		assertEquals(new Float(233.33333), actual.sexOtherCountRate);
		assertEquals("233.3", actual.sexOtherCountRateDsp);

	}

	public void testDepositTax正常終了() {
		SalesDailySummaryDto salesDailySummary;
		salesDailySummary = makeSalesDailySummaryDto();
		DepositTax depositTax = new DepositTax(salesDailySummary).execute();

		assertEquals(new Long(7), new Long(depositTax.calcTax(100L)));
	}
}
