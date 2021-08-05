/**
 *
 */
package jp.co.groony.hm.batch.statical.hmmk.hmmk010;

import java.sql.Timestamp;

import org.junit.Test;
import org.seasar.teeda.core.unit.TeedaTestCase;

import jp.co.groony.hm.batch.statical.hmmk.hmmk010.Hmmk010HtbMailDto;
import jp.co.groony.hm.batch.statical.hmmk.hmmk010.Hmmk010HtbMailReceiver;
import jp.co.groony.util.GrDate;

/**
 * @author kakuta
 *
 */
public class Hmmk010HtbMailReceiverTest extends TeedaTestCase {

	public Hmmk010HtbMailReceiver hmmk010HtbMailReceiver;

	private static final String PATH = "Hmmk010HtbMailReceiverTest.dicon";

	@Override
	protected void setUp() throws Exception {
		super.setUp();
		this.include(PATH);
	}

	/**
	 *
	 */
	@Test
	public void testConvertMailBodyText() {

		String subject = "";
		String bodyText =
				"kawakami様\r\n" +
				"\r\n" +
				"Hot Pepper Beauty「SALON BOARD」にお客様から\r\n" +
				"ご予約が入りました。\r\n" +
				"\r\n" +
				"◇ご予約内容\r\n" +
				"■予約番号\r\n" +
				"B031804815\r\n" +
				"■氏名\r\n" +
				"沼田 テスト（ヌマタ）\r\n" +
				"■来店日時\r\n" +
				"2021年7月30日（金）14:00\r\n" +
				"■指名スタイリスト\r\n" +
				"なし\r\n" +
//				"テスト3\r\n" +
				"■メニュー\r\n" +
				"カットテスト\r\n" +
				"（施術時間目安：1時間）\r\n" +
				"■ご利用クーポン\r\n" +
				"デザインカット\\2160【Open記念☆】\r\n" +
				"【定価\\2700】 ●ブロー込 ●シャンプー代別途 ●個人指名の場合は指名料\\540か\r\n" +
				"かります。 ●イメージチェンジができる自慢のデザインカット♪\r\n" +
				"■合計金額\r\n" +
				"予約時合計金額 2,160円\r\n" +
				"今回の利用ポイント 利用なし\r\n" +
				"お支払い予定金額 2,160円\r\n" +
				"\r\n" +
				"◇ご予約付加情報\r\n" +
				"■なりたいスタイル\r\n" +
				"なし\r\n" +
				"■カウンセリングで知りたいこと\r\n" +
				"\r\n" +
				"■接客への希望\r\n" +
				"\r\n" +
				"■ご要望・ご相談\r\n" +
				"-\r\n" +
				"\r\n" +
				"SALON BOARD\r\n" +
				"https://salonboard.com/login/\r\n" +
				"\r\n" +
				"予約受付日時：2014年05月28日（水）23:16\r\n" +
				"\r\n" +
				"=============================================\r\n" +
				"ホットペッパービューティー ヘルプデスク\r\n" +
				"電話：0120-36-0493（サロン ノ レスキューサン）\r\n" +
				"受付時間：10:00～21:00（年中無休）\r\n" +
				" =============================================";

		hmmk010HtbMailReceiver.setCompanyCd(38);
		hmmk010HtbMailReceiver.setOfficeCd(141);
		hmmk010HtbMailReceiver.setTermId("1");

		Hmmk010HtbMailDto dtoMailBody = hmmk010HtbMailReceiver.convertMailBodyText(subject, bodyText);
//		assertEquals("カットテスト", dtoMailBody.getGoodName());
//		assertEquals("デザインカット\\2160【Open記念☆】【定価\\2700】 ●ブロー込 ●シャンプー代別途 ●個人指名の場合は指名料\\540かかります。 ●イメージチェンジができる自慢のデザインカット♪", dtoMailBody.getCouponName());

		Timestamp sysDate = GrDate.getSysTimestamp();
		hmmk010HtbMailReceiver.insTentativeReservation(bodyText, sysDate, dtoMailBody);
	}
}
