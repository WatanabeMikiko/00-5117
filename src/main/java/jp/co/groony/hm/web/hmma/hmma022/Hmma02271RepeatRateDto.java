package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * Hmma02271リピート率集計Dto
 * 葉山一色様カスタマイズ
 * @author shirokawa
 */
@Bean(table="hmma02271_repeat_rate_temp")
public class Hmma02271RepeatRateDto  implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6968337299461811914L;

	/**
	 * 会社コード
	 *  一時テーブルで使用
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 *  一時テーブルで使用
	 */
	private Integer officeCd;

	/**
	 * 予約年月日
	 *  一時テーブルで使用
	 */
	private Timestamp reservationDate;

	/**
	 * 会員番号
	 *  一時テーブルで使用
	 */
	private String kaiinNo;

	/**
	 * 顧客名（新患名）
	 *  一時テーブルで使用
	 */
	private String kyaName;

	/**
	 * 担当者ID
	 *  一時テーブルで使用
	 */
	private String tantouId;

	/**
	 * 集計終了年月日
	 *  一時テーブルで使用
	 */
	private Timestamp endDate;

	/**
	 * 担当者名
	 */
	private String tantouName;

	/**
	 * リピートカウント
	 */
	private int repeatCount;

	/**
	 * 最終担当者ID
	 */
	private String lastTantouId;

	/**
	 * 最終担当者名
	 */
	private String lastTantouName;

	/**
	 * 1回目
	 */
	private String count1;

	/**
	 * 2回目
	 */
	private String count2;

	/**
	 * 3回目
	 */
	private String count3;

	/**
	 * 4回目
	 */
	private String count4;

	/**
	 * 5回目
	 */
	private String count5;

	/**
	 * 6回目
	 */
	private String count6;

	/**
	 * 7回目
	 */
	private String count7;

	/**
	 * 8回目
	 */
	private String count8;

	/**
	 * 9回目
	 */
	private String count9;

	/**
	 * 10回目
	 */
	private String count10;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return reservationDate
	 */
	@Column("reservation_date")
	public Timestamp getReservationDate() {
		return reservationDate;
	}

	/**
	 * @param reservationDate セットする reservationDate
	 */
	public void setReservationDate(Timestamp reservationDate) {
		this.reservationDate = reservationDate;
	}

	/**
	 * @return kaiinNo
	 */
	@Column("kaiin_no")
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

	/**
	 * @return kyaName
	 */
	@Column("kya_name")
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return tantouId
	 */
	@Column("tantou_id")
	public String getTantouId() {
		return tantouId;
	}

	/**
	 * @param tantouId セットする tantouId
	 */
	public void setTantouId(String tantouId) {
		this.tantouId = tantouId;
	}

	/**
	 * @return endDate
	 */
	@Column("end_date")
	public Timestamp getEndDate() {
		return endDate;
	}

	/**
	 * @param endDate セットする endDate
	 */
	public void setEndDate(Timestamp endDate) {
		this.endDate = endDate;
	}

	/**
	 * @return tantouName
	 */
	public String getTantouName() {
		return tantouName;
	}

	/**
	 * @param tantouName セットする tantouName
	 */
	public void setTantouName(String tantouName) {
		this.tantouName = tantouName;
	}

	/**
	 * @return repeatCount
	 */
	public int getRepeatCount() {
		return repeatCount;
	}

	/**
	 * @param repeatCount セットする repeatCount
	 */
	public void setRepeatCount(int repeatCount) {
		this.repeatCount = repeatCount;
	}

	/**
	 * @return lastTantouId
	 */
	public String getLastTantouId() {
		return lastTantouId;
	}

	/**
	 * @param lastTantouId セットする lastTantouId
	 */
	public void setLastTantouId(String lastTantouId) {
		this.lastTantouId = lastTantouId;
	}

	/**
	 * @return lastTantouName
	 */
	public String getLastTantouName() {
		return lastTantouName;
	}

	/**
	 * @param lastTantouName セットする lastTantouName
	 */
	public void setLastTantouName(String lastTantouName) {
		this.lastTantouName = lastTantouName;
	}

	/**
	 * @return count1
	 */
	public String getCount1() {
		return count1;
	}

	/**
	 * @param count1 セットする count1
	 */
	public void setCount1(String count1) {
		this.count1 = count1;
	}

	/**
	 * @return count2
	 */
	public String getCount2() {
		return count2;
	}

	/**
	 * @param count2 セットする count2
	 */
	public void setCount2(String count2) {
		this.count2 = count2;
	}

	/**
	 * @return count3
	 */
	public String getCount3() {
		return count3;
	}

	/**
	 * @param count3 セットする count3
	 */
	public void setCount3(String count3) {
		this.count3 = count3;
	}

	/**
	 * @return count4
	 */
	public String getCount4() {
		return count4;
	}

	/**
	 * @param count4 セットする count4
	 */
	public void setCount4(String count4) {
		this.count4 = count4;
	}

	/**
	 * @return count5
	 */
	public String getCount5() {
		return count5;
	}

	/**
	 * @param count5 セットする count5
	 */
	public void setCount5(String count5) {
		this.count5 = count5;
	}

	/**
	 * @return count6
	 */
	public String getCount6() {
		return count6;
	}

	/**
	 * @param count6 セットする count6
	 */
	public void setCount6(String count6) {
		this.count6 = count6;
	}

	/**
	 * @return count7
	 */
	public String getCount7() {
		return count7;
	}

	/**
	 * @param count7 セットする count7
	 */
	public void setCount7(String count7) {
		this.count7 = count7;
	}

	/**
	 * @return count8
	 */
	public String getCount8() {
		return count8;
	}

	/**
	 * @param count8 セットする count8
	 */
	public void setCount8(String count8) {
		this.count8 = count8;
	}

	/**
	 * @return count9
	 */
	public String getCount9() {
		return count9;
	}

	/**
	 * @param count9 セットする count9
	 */
	public void setCount9(String count9) {
		this.count9 = count9;
	}

	/**
	 * @return count10
	 */
	public String getCount10() {
		return count10;
	}

	/**
	 * @param count10 セットする count10
	 */
	public void setCount10(String count10) {
		this.count10 = count10;
	}

}
