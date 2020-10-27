/**
 *
 */
package jp.co.groony.hm.batch.statical.hmmk.hmmk000;

import static org.junit.Assert.*;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Calendar;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PCouponTicketDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PCouponTicketDto;
import jp.co.groony.hm.logic.HmCommonLogic;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.SingletonS2ContainerFactory;

/**
 * @author kakuta
 *
 */
public class Hmmk000EmpKaiinMailReceiverTest extends Hmmk000EmpKaiinMailReceiver {

	private S2Container container = null;
	private Hmmk000EmpKaiinMailReceiverTest hmmk000EmpKaiinMailReceiverTest = null;

	@Before
    public void before() {

		SingletonS2ContainerFactory.setConfigPath("jp/co/groony/hm/batch/statical/hmmk/hmmk000/Hmmk000EmpKaiinMailReceiverTest.dicon");
		SingletonS2ContainerFactory.init();
		this.container = SingletonS2ContainerFactory.getContainer();

		this.hmmk000EmpKaiinMailReceiverTest = new Hmmk000EmpKaiinMailReceiverTest();
		this.hmmk000EmpKaiinMailReceiverTest.hmCommonLogic = (HmCommonLogic)this.container.getComponent("HmCommonLogic");
		this.hmmk000EmpKaiinMailReceiverTest.pCouponTicketDao = (PCouponTicketDao)this.container.getComponent("PCouponTicketDao");
	}

	/**
	 * {@link jp.co.groony.hm.batch.statical.hmmk.hmmk000.Hmmk000EmpKaiinMailReceiver#replaceMessage(java.lang.String, jp.co.groony.hm.dto.CompanyDto, jp.co.groony.hm.dto.OfficeDto, jp.co.groony.hm.dto.KokyakuDto, jp.co.groony.hm.dto.PCouponTicketDto)} のためのテスト・メソッド。
	 * @throws IOException
	 */
	@Test
	public void testReplaceMessage() throws IOException {

		String s = null;
		CompanyDto companyDto = new CompanyDto();
		OfficeDto officeDto = new OfficeDto();
		KokyakuDto kokyakuDto = new KokyakuDto();
		PCouponTicketDto pCouponTicketDto = new PCouponTicketDto();

		s = this.hmmk000EmpKaiinMailReceiverTest.replaceMessage(s, companyDto, officeDto, kokyakuDto, pCouponTicketDto, "shopName");

		assertEquals(null, s);

		s = "{coKaiinSyaMei}";
		companyDto.setCoKaiinSyaMei("テスト会社");
		s = this.hmmk000EmpKaiinMailReceiverTest.replaceMessage(s, companyDto, officeDto, kokyakuDto, pCouponTicketDto, "shopName");

		assertEquals("テスト会社", s);

		s = "{ofName},{ofTel1},{ofAddName},{ofAddress1},{ofAddress2},{ofAddress3}";
		officeDto.setOfName("テスト店舗");
		officeDto.setOfTel1("123-456-7890");
		officeDto.setOfAddCd("1");
		officeDto.setOfAddress1("住所１");
		officeDto.setOfAddress2("住所２");
		officeDto.setOfAddress3("住所３");
		s = this.hmmk000EmpKaiinMailReceiverTest.replaceMessage(s, companyDto, officeDto, kokyakuDto, pCouponTicketDto, "shopName");

		assertEquals("テスト店舗,123-456-7890,北海道,住所１,住所２,住所３", s);

		s = "{kyaName},{kloginUrl}";
		kokyakuDto.setKyaName("名前");
		kokyakuDto.setCompanyCd(11111);
		kokyakuDto.setKokyakuCd(22222);
		s = this.hmmk000EmpKaiinMailReceiverTest.replaceMessage(s, companyDto, officeDto, kokyakuDto, pCouponTicketDto, "shopName");

		assertEquals("名前,http://localhost:8080/klogin/11111/22222/", s);

		s = "{pctLimit},{kcouponUrl}";
		pCouponTicketDto.setPctLimitFlg(false);
		pCouponTicketDto.setCompanyCd(11111);
		pCouponTicketDto.setOfficeCd(22222);
		pCouponTicketDto.setTermId("33333");
		Integer pctPrintCouponNo = hmmk000EmpKaiinMailReceiverTest.pCouponTicketDao.getNextvalPctPrintCouponNoSeq();
		pCouponTicketDto.setPctCouponKey("44444");
		s = this.hmmk000EmpKaiinMailReceiverTest.replaceMessage(s, companyDto, officeDto, kokyakuDto, pCouponTicketDto, "shopName");

		assertEquals(",http://localhost:8080/kcoupon?couponKey=11111-22222-33333-" + pctPrintCouponNo.toString() + "-44444", s);

		s = "{pctLimit},{kcouponUrl}";
		pCouponTicketDto.setPctLimitFlg(true);
		Calendar cal = Calendar.getInstance();
		cal.set(2111,11,12);
		pCouponTicketDto.setPctLimitDate(new Timestamp(cal.getTimeInMillis()));
		s = this.hmmk000EmpKaiinMailReceiverTest.replaceMessage(s, companyDto, officeDto, kokyakuDto, pCouponTicketDto, "shopName");

		assertEquals(HmConst.NEW_LINE + "◆ｸｰﾎﾟﾝ期限" + HmConst.NEW_LINE + "2111年12月12日まで" + HmConst.NEW_LINE +
				",http://localhost:8080/kcoupon?couponKey=11111-22222-33333-" + pctPrintCouponNo.toString() + "-44444", s);
	}

    @After
    public void after() {
    	this.hmmk000EmpKaiinMailReceiverTest = null;
    	this.container = null;
    }
}
