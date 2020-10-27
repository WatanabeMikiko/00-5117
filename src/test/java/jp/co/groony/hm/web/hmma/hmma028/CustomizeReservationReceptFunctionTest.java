package jp.co.groony.hm.web.hmma.hmma028;

import static org.junit.Assert.assertEquals;
import static org.seasar.framework.unit.S2Assert.*;
import jp.co.groony.hm.logic.HmCommonLogic;

import org.junit.runner.RunWith;
import org.seasar.framework.unit.Seasar2;

@RunWith(Seasar2.class)
public class CustomizeReservationReceptFunctionTest {

	public void ENUMのテスト() {
		assertEquals(CustomizeReservationReceptFunction.SERVICE_OFF,
				CustomizeReservationReceptFunction.getCustom(null));
		assertEquals(CustomizeReservationReceptFunction.SERVICE_OFF,
				CustomizeReservationReceptFunction.getCustom("off"));
		assertEquals(CustomizeReservationReceptFunction.SERVICE_ON,
				CustomizeReservationReceptFunction.getCustom("on"));
	}

	public transient HmCommonLogic hmCommonLogic;

	public void データベースから値を取得してENUMのオブジェクト判定テスト() {
		CustomizeReservationReceptFunction custom;
		custom = CustomizeReservationReceptFunction.getCustom(hmCommonLogic.getStrParam(322, null,
				"customizereservationrecept_on"));
		assertEquals(CustomizeReservationReceptFunction.SERVICE_ON, custom);
		custom = CustomizeReservationReceptFunction.getCustom(hmCommonLogic.getStrParam(323, null,
				"customizereservationrecept_on"));
		assertEquals(CustomizeReservationReceptFunction.SERVICE_OFF, custom);
	}

	public void データベースから値を取得してENUMのフラグ判定テスト() {
		CustomizeReservationReceptFunction custom;
		custom = CustomizeReservationReceptFunction.getCustom(hmCommonLogic.getStrParam(322, null,
				"customizereservationrecept_on"));
		assertTrue(custom.getCustomDispON());
		custom = CustomizeReservationReceptFunction.getCustom(hmCommonLogic.getStrParam(323, null,
				"customizereservationrecept_on"));
		assertFalse(custom.getCustomDispON());
	}
}
