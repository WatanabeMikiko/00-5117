package jp.co.groony.hm.web.hmmb.hmmb000;

import jp.co.groony.hm.dto.HuMobileInfoDto;
import jp.co.groony.hm.dto.RolePageMappingDto;

import org.junit.Test;
import org.seasar.teeda.core.unit.TeedaTestCase;

public class Hmmb00000LogicTest extends TeedaTestCase {


	public jp.co.groony.hm.web.hmmb.hmmb000.Hmmb00000Logic hmmb00000Logic;

	private static final String PATH = "app.dicon";

	@Override
	protected void setUp() throws Exception {
		super.setUp();
		this.include(PATH);
	}


	@Test
	public void testLoginProc() {
		assertNotNull( this.hmmb00000Logic.loginProc(173, "shima", "0"));
		assertEquals("hoge", "hoge"); // TODO
	}

	@Test
	public void testGetDefaultUserPage() {
		RolePageMappingDto dto = this.hmmb00000Logic.getDefaultUserPage("shima", 173);
		assertNotNull(dto);

	}

	@Test
	public void testIsExistHaUser() {
		boolean flg = this.hmmb00000Logic.isExistHaUser(173, "shima", "0");
		assertTrue(flg);
	}

	@Test
	public void testGetHuMobileInfoDto() {
		HuMobileInfoDto dto = this.hmmb00000Logic.getHuMobileInfoDto("07051060609455_ad.ezweb.ne.jp");
		assertNotNull(dto);
	}

	@Test
	public void testChkChangeCookieInfo() {
	}

	@Test
	public void testGetCompanyCdByCompanyKey() {
		Integer companyCd = this.hmmb00000Logic.getCompanyCdByCompanyKey("shimashima");
		assertNotNull(companyCd);
	}

}
