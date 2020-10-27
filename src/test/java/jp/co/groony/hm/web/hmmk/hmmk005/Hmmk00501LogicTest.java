package jp.co.groony.hm.web.hmmk.hmmk005;

import org.junit.Test;
import org.seasar.teeda.core.unit.TeedaTestCase;

/**
 * @author kakuta
 *
 */
public class Hmmk00501LogicTest extends TeedaTestCase {

	public Hmmk00501Logic hmmk00505Logic;

	private static final String PATH = "app.dicon";

	@Override
	protected void setUp() throws Exception {
		super.setUp();
		this.include(PATH);
	}

	/**
	 * {@link jp.co.groony.hm.web.hmmk.hmmk005.Hmmk00501Logic#getSendToMailAddress()} のためのテスト・メソッド。
	 */
	@Test
	public void testGetSendToMailAddress() {
		
		assertNull(hmmk00505Logic.getSendToMailAddress(null, null));
		assertNull(hmmk00505Logic.getSendToMailAddress(182, null));
		assertNull(hmmk00505Logic.getSendToMailAddress(182, 154));
		assertEquals(hmmk00505Logic.getSendToMailAddress(191, null), "h.ikemoto@groony.co.jp");
		assertEquals(hmmk00505Logic.getSendToMailAddress(191, 90), "kakuta@groony.co.jp");
		assertEquals(hmmk00505Logic.getSendToMailAddress(191, 91), "h.ikemoto@groony.co.jp");
	}
}
