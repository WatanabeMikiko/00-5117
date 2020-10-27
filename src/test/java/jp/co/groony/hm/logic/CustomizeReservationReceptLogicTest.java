package jp.co.groony.hm.logic;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CustomizeReservationReceptDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CustomizeReservationReceptDto;
import jp.co.groony.hm.dto.CustomizeReservationReceptLogicDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesExpHistoryDto;
import jp.co.groony.hm.dto.SalesHistoryDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma028.Hmma02804Logic;
import jp.co.groony.hm.web.hmma.hmma028.Hmma02810Logic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.junit.runner.RunWith;
import org.seasar.framework.unit.Seasar2;

@RunWith(Seasar2.class)
public class CustomizeReservationReceptLogicTest {
	public class CustomizeReservationReceptLogicStub extends CustomizeReservationReceptLogic {

		private OfficeDto office;
		private List<FormListDto> dataOfBody1;
		private List<SalesExpHistoryDto> dataOfBody2;
		private List<SalesHistoryDto> dataOfBody3;

		public CustomizeReservationReceptLogicStub(
				CustomizeReservationReceptLogicDto customizeReservationReceptLogic) {
			super(customizeReservationReceptLogic);
			office = customizeReservationReceptLogic.getOffice();
			dataOfBody1 = customizeReservationReceptLogic.getDataOfBody1();
			dataOfBody2 = customizeReservationReceptLogic.getDataOfBody2();
			dataOfBody3 = customizeReservationReceptLogic.getDataOfBody3();

		}

		protected OfficeDto getOffice() {
			return office;
		}

		public List<FormListDto> getDataOfBody1() {
			return dataOfBody1;
		}

		public List<SalesExpHistoryDto> getDataOfBody2() {
			return dataOfBody2;
		}

		protected List<SalesHistoryDto> getDataOfBody3() {
			return dataOfBody3;
		}
	}

	// goodsGroupName
	private List<GoodsGroupDto> setTestDataForBody1() {
		List<GoodsGroupDto> list = new ArrayList<GoodsGroupDto>();
		GoodsGroupDto item;
		item = new GoodsGroupDto();
		item.setGoodsGroupName("商品グループA");
		list.add(item);
		item.setGoodsGroupName("商品グループB");
		list.add(item);
		item.setGoodsGroupName("商品グループC");
		list.add(item);
		item.setGoodsGroupName("商品グループD");
		list.add(item);
		item.setGoodsGroupName("商品グループE");
		list.add(item);
		item.setGoodsGroupName("商品グループF");
		list.add(item);
		item.setGoodsGroupName("商品グループG");
		list.add(item);
		return list;
	}

	/**
	 * 会計伝票_使用薬品出力テストデータを作成する
	 *
	 * @return 会計伝票_使用薬品出力テストデータ
	 */
	private List<SalesHistoryDto> setTestDataForBody3() {
		List<SalesHistoryDto> list = new ArrayList<SalesHistoryDto>();
		SalesHistoryDto item = new SalesHistoryDto();
		item.setSalMemo("使用薬品を出力する項目とします。");
		item.setSalSalesDate(GrDate.strToTimestamp("2014-07-07", "yyyy-MM-dd"));
		list.add(item);

		return list;
	}

	private List<SalesExpHistoryDto> getTestDataForBody2() throws Exception {
		List<SalesExpHistoryDto> list = new ArrayList<SalesExpHistoryDto>();
		SalesExpHistoryDto salesExpHistoryItem = new SalesExpHistoryDto();
		List<SalesDetailsDto> salesDetailsList = new ArrayList<SalesDetailsDto>();

		SalesDetailsDto salesDetailsItem;
		salesDetailsItem = new SalesDetailsDto();
		salesDetailsItem.setSadGoodsName("商品１");
		salesDetailsList.add(salesDetailsItem);
		salesDetailsItem = new SalesDetailsDto();
		salesDetailsItem.setSadGoodsName("商品２");
		salesDetailsList.add(salesDetailsItem);

		List<SalesCourseTicketsDetailsDto> SalesCourseTicketsDetailsList = new ArrayList<SalesCourseTicketsDetailsDto>();
		SalesCourseTicketsDetailsDto SalesCourseTicketsDetailsItem;
		SalesCourseTicketsDetailsItem = new SalesCourseTicketsDetailsDto();
		SalesCourseTicketsDetailsItem.setGoodsName("チケット名１");
		SalesCourseTicketsDetailsList.add(SalesCourseTicketsDetailsItem);

		SalesCourseTicketsDetailsItem = new SalesCourseTicketsDetailsDto();
		SalesCourseTicketsDetailsItem.setGoodsName("チケット名２");
		SalesCourseTicketsDetailsList.add(SalesCourseTicketsDetailsItem);

		salesExpHistoryItem.setSalOpenDateYear(2014);
		salesExpHistoryItem.setSalOpenDateMonth(7);
		salesExpHistoryItem.setSalOpenDateDay(25);
		salesExpHistoryItem.setSalOpenDate(GrDate.strToDate("2014-07-25"));
		salesExpHistoryItem.setSalTotal(10000);
		salesExpHistoryItem.setCutSalHaUserName("テストユーザが施術した");
		salesExpHistoryItem.setSalesDetailsItems(salesDetailsList);
		salesExpHistoryItem.setSalesCourseTicketsDetailsDtoItems(SalesCourseTicketsDetailsList);

		list.add(salesExpHistoryItem);
		return list;
	}

	/**
	 * companyCd:322 kyaKaiinNo:381-0-111725 sortType01703:SALES_DATE_DESC
	 */
	public transient OfficeDao officeDao;
	public transient CustomizeReservationReceptDao customizeReservationReceptDao;
	public transient HmCommonLogic hmCommonLogic;
	public transient Hmma02804Logic hmma02804Logic;
	public transient Hmma02810Logic hmma02810Logic;
	public String tmpFolder;
	private CustomizeReservationReceptLogic createCustomizeReservationReceptTag(Integer companyCd,
			Integer officeCd, String kyaKaiinNo, String publicKaiinNo, String kyaName) throws Exception {
		this.tmpFolder = "temp" + "/" + GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_"
				+ String.valueOf(322) + "_" + GrStr.getRandomStr();
		HmProp hmProp = new HmProp();
		String dir =  hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		// 通し番号を取得（会社コード毎）
		CustomizeReservationReceptDto customizeReservationRecept = customizeReservationReceptDao.selectById(companyCd);
		customizeReservationRecept.setSeqNo(customizeReservationRecept.getSeqNo()+1);
		customizeReservationReceptDao.update(customizeReservationRecept);

		// オフィスコードからオフィス名を取得
		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);

		// 科目（商品グループ）
		List<FormListDto> goodsGroupItems = this.hmCommonLogic.getFormList(companyCd, HmConst.HCD_CUSTOMIZE_RESRVATION_RECEPT_GOODS);

		// 会計伝票_売上履歴
		List<SalesExpHistoryDto> salesItems = this.hmma02804Logic.selectSalesHistoryByKaiinNo(
				companyCd, officeCd, kyaKaiinNo, false);

		// 会計伝票_使用薬品
		List<SalesHistoryDto> SalesHistoryItems = this.hmCommonLogic.getSalesHistoryList(companyCd,
				kyaKaiinNo, "SALES_DATE_DESC", 0, 0, true);

		CustomizeReservationReceptLogicDto customizeReservationReceptLogicDto = new CustomizeReservationReceptLogicDto();
		customizeReservationReceptLogicDto.setDenNo(customizeReservationRecept.getSeqNo());
		customizeReservationReceptLogicDto.setPublicKaiinNo(publicKaiinNo);
		customizeReservationReceptLogicDto.setKyaName(kyaName);
		customizeReservationReceptLogicDto.setDir(dir);
		customizeReservationReceptLogicDto.setOffice(officeDto);
		customizeReservationReceptLogicDto.setDataOfBody1(goodsGroupItems);
		customizeReservationReceptLogicDto.setDataOfBody2(salesItems);
		customizeReservationReceptLogicDto.setDataOfBody3(SalesHistoryItems);

		return new CustomizeReservationReceptLogicStub(customizeReservationReceptLogicDto);
	}

	/**
	 * companyCd:322 officeCd:482 kyaKaiinNo:381-0-111725
	 * sortType01703:SALES_DATE_DESC
	 */
	public void ＰＤＦを作成する() throws Exception {
		// 公開会員番号
		String publicKaiinNo = "公開会員番号";
		// 顧客名
		String kyaName = "お客様の名前";

		CustomizeReservationReceptLogic customizeReservationReceptTag = createCustomizeReservationReceptTag(
				322, 603, "381-0-111725", publicKaiinNo, kyaName);
		String fileName = customizeReservationReceptTag.execute();
	}

}
