package jp.co.groony.hm.web.hmma.hmma022;


import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.List;

import jp.co.groony.hm.web.hmma.hmma021.Hmma021Logic;
import jp.co.groony.util.GrDate;

/**
 * リピート率集計 ロジック
 * 葉山一色様カスタマイズ
 * @author shirokawa
 */
public class Hmma02271Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * Hmma02271リピート率集計Dao 葉山一色様カスタマイズ
	 */
	public Hmma02271RepeatRateDao hmma02271RepeatRateDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * リピート率集計
	 * @param companyCd
	 * @param offceCd
	 * @param year
	 * @param month
	 * @return
	 */
	public List<Hmma02271RepeatRateDto> createRepeatRate(Integer companyCd, Integer officeCd, Integer year, Integer month) {

		List<Hmma02271RepeatRateDto> repeatRateList = null;

		try {

			//Hmma02271リピート率集計一時テーブル作成
			this.hmma02271RepeatRateDao.createHmma02271RepeatRateTemp();

			//Hmma02271リピート率集計一時テーブルに新患インサート
			this.hmma02271RepeatRateDao.insertHmma02271RepeatRateTempSinkan(companyCd, officeCd, year, month);

			//インサートした新患のリストを取得
			List<Hmma02271RepeatRateDto> sinkanList = this.hmma02271RepeatRateDao.selectHmma02271RepeatRateTempAll();
			//集計終了日を設定する
			for(Hmma02271RepeatRateDto sinkan : sinkanList) {
				//予約日から1か月後を終了日に設定
				Timestamp endDate = GrDate.getMonthLaterMinpo143(sinkan.getReservationDate(), 1);
				//集計終了日を入れてアップデートする
				this.hmma02271RepeatRateDao.updateHmma02271RepeatRateTempEndDate(
						sinkan.getCompanyCd(), sinkan.getOfficeCd(), sinkan.getReservationDate(), sinkan.getKaiinNo(), endDate);
			}

			//集計する
			repeatRateList = this.hmma02271RepeatRateDao.selectHmma02271RepeatRateTally(companyCd);

		}finally {

			//一時テーブル削除
			this.hmma02271RepeatRateDao.deleteHmma02271RepeatRateTemp();

		}

		//集計結果を表示用に成形する
		for(Hmma02271RepeatRateDto repeatRate : repeatRateList) {

			int cnt = repeatRate.getRepeatCount();

			repeatRate.setCount1("1");

			if(cnt >= 1) {
				if(cnt == 1) {
					repeatRate.setCount2(repeatRate.getLastTantouName());
				}else {
					repeatRate.setCount2("1");
				}
			}

			if(cnt >= 2) {
				if(cnt == 2) {
					repeatRate.setCount3(repeatRate.getLastTantouName());
				}else {
					repeatRate.setCount3("1");
				}
			}else {
				repeatRate.setCount3("");
			}

			if(cnt >= 3) {
				if(cnt == 3) {
					repeatRate.setCount4(repeatRate.getLastTantouName());
				}else {
					repeatRate.setCount4("1");
				}
			}else {
				repeatRate.setCount4("");
			}

			if(cnt >= 4) {
				if(cnt == 4) {
					repeatRate.setCount5(repeatRate.getLastTantouName());
				}else {
					repeatRate.setCount5("1");
				}
			}else {
				repeatRate.setCount5("");
			}

			if(cnt >= 5) {
				if(cnt == 5) {
					repeatRate.setCount6(repeatRate.getLastTantouName());
				}else {
					repeatRate.setCount6("1");
				}
			}else {
				repeatRate.setCount6("");
			}

			if(cnt >= 6) {
				if(cnt == 6) {
					repeatRate.setCount7(repeatRate.getLastTantouName());
				}else {
					repeatRate.setCount7("1");
				}
			}else {
				repeatRate.setCount7("");
			}

			if(cnt >= 7) {
				if(cnt == 7) {
					repeatRate.setCount8(repeatRate.getLastTantouName());
				}else {
					repeatRate.setCount8("1");
				}
			}else {
				repeatRate.setCount8("");
			}

			if(cnt >= 8) {
				if(cnt == 8) {
					repeatRate.setCount9(repeatRate.getLastTantouName());
				}else {
					repeatRate.setCount9("1");
				}
			}else {
				repeatRate.setCount9("");
			}

			if(cnt >= 9) {
				if(cnt == 9) {
					repeatRate.setCount10(repeatRate.getLastTantouName());
				}else {
					repeatRate.setCount10("1");
				}
			}else {
				repeatRate.setCount10("");
			}

		}

		return repeatRateList;
	}

	/**
	 * パーセントのフォーマット
	 * 小数第2位まで表示
	 * @param base
	 * @param divisor
	 * @return
	 */
	public String formatPercent(Integer base, Integer divisor) {

		BigDecimal big = new BigDecimal(base);
		big.setScale(2, BigDecimal.ROUND_HALF_UP);

		if(!BigDecimal.ZERO.equals(big)) {
			big = big.multiply(new BigDecimal(100)).divide(new BigDecimal(divisor), 2, BigDecimal.ROUND_HALF_UP);
		}

		DecimalFormat df = new DecimalFormat("0.00");
		return df.format(big);
	}

}
