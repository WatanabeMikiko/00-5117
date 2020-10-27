/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk001;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;

import jp.co.groony.hm.dto.ReservationDto;

import org.junit.Test;

/**
 * @author kakuta
 *
 */
public class Hmmk00101PageTest {

	/**
	 * {@link jp.co.groony.hm.web.hmmk.hmmk001.Hmmk00101Page#isReservation()} のためのテスト・メソッド。
	 */
	@Test
	public void testIsReservation() {
		
		Hmmk00101Page hmmk00101Page = new Hmmk00101Page();
		
		hmmk00101Page.reservationItems = null;
		assertFalse(hmmk00101Page.isReservation());
		
		hmmk00101Page.reservationItems = new ArrayList<ReservationDto>();
		assertFalse(hmmk00101Page.isReservation());

		hmmk00101Page.reservationItems.add(new ReservationDto());
		hmmk00101Page.reservationItems.add(new ReservationDto());
		hmmk00101Page.reservationItems.add(new ReservationDto());
		assertTrue(hmmk00101Page.isReservation());
	}

}
