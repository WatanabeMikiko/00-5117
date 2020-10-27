/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import org.seasar.teeda.core.unit.TeedaTestCase;

/**
 * @author shirokawa
 *
 */
public class Hmmk010LogicTest extends TeedaTestCase {

		public Hmmk010Logic hmmk010Logic;

		private static final String PATH = "app.dicon";

		@Override
		protected void setUp() throws Exception {
			super.setUp();
			this.include(PATH);
		}

	/**
	 * {@link jp.co.groony.hm.web.hmmk.hmmk010.Hmmk010Logic#replaceKaiinMessage(java.lang.String, jp.co.groony.hm.dto.OfficeDto, jp.co.groony.hm.dto.KokyakuDto, jp.co.groony.hm.dto.ReservationDto, java.util.List)} のためのテスト・メソッド。
	 */
//	@Test
//	public void testReplaceMessage() {
//
//		String message = null;
//
//		OfficeDto officeDto = new OfficeDto();
//		KokyakuDto kokyakuDto = new KokyakuDto();
//		ReservationDto reservationDto = new ReservationDto();
//		List<ReservationDetailsDto> reservationDetailsList = null;
//
//
//		message = hmmk010Logic.replaceKaiinMessage(message, officeDto, kokyakuDto, reservationDto, reservationDetailsList);
//		assertNull(message);
//
//		message = "{coKaiinSyaMei},{ofName},{ofTel1},{ofAddName},{ofAddress1},{ofAddress2},{ofAddress3}";
//		officeDto.setCompanyCd(53);
//		officeDto.setOfName("テスト店舗");
//		officeDto.setOfTel1("123-456-7890");
//		officeDto.setOfAddCd("1");
//		officeDto.setOfAddress1("住所１");
//		officeDto.setOfAddress2("住所２");
//		officeDto.setOfAddress3("住所３");
//		message = hmmk010Logic.replaceKaiinMessage(message, officeDto, kokyakuDto, reservationDto, reservationDetailsList);
//		assertEquals("会員テスト,テスト店舗,123-456-7890,北海道,住所１,住所２,住所３", message);
//
//		message = "{kyaName},{kyaNameSei},{kaiinNo}";
//		kokyakuDto.setKyaName("名前");
//		kokyakuDto.setKyaNameSei("性");
//		kokyakuDto.setKyaKaiinNo("会員番号");
//		message = hmmk010Logic.replaceKaiinMessage(message, officeDto, kokyakuDto, reservationDto, reservationDetailsList);
//		assertEquals("名前,性,会員番号", message);
//
//
//		message = "{serviceList}";
//		reservationDetailsList = new ArrayList<ReservationDetailsDto>();
//		message = hmmk010Logic.replaceKaiinMessage(message, officeDto, kokyakuDto, reservationDto, reservationDetailsList);
//		assertEquals("", message);
//
//		message = "{serviceList}";
//		ReservationDetailsDto reservationDetailsDto1 = new ReservationDetailsDto();
//		reservationDetailsDto1.setGoodsGroupName("商品グループ１");
//		reservationDetailsList.add(reservationDetailsDto1);
//		ReservationDetailsDto reservationDetailsDto2 = new ReservationDetailsDto();
//		reservationDetailsDto2.setGoodsGroupName("商品グループ２");
//		reservationDetailsList.add(reservationDetailsDto2);
//		ReservationDetailsDto reservationDetailsDto3 = new ReservationDetailsDto();
//		reservationDetailsDto3.setGoodsGroupName("商品グループ３");
//		reservationDetailsList.add(reservationDetailsDto3);
//		message = hmmk010Logic.replaceKaiinMessage(message, officeDto, kokyakuDto, reservationDto, reservationDetailsList);
//		assertEquals("商品グループ１\n商品グループ２\n商品グループ３\n", message);
//
//	}

}
