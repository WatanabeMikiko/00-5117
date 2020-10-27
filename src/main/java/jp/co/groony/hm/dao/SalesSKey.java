/**
 *
 */
package jp.co.groony.hm.dao;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.List;


/**
 * 売上TBL 検索キー
 * @author matuda
 *
 */
public class SalesSKey implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2981721825205661984L;

	/*----------------------------------------------*/
	/* 検索キー										*/
	/*----------------------------------------------*/

	/**
	 * 会社コード
	 */
	private Integer schCompanyCd;
	/**
	 * 会員番号
	 */
	private String schKyaKaiinNo;
	/**
	 * グループ企業顧客コードリスト
	 */
	private List<Integer> schGrpKokyakuCdLis;

	/**
	 * 売上集計開始時間
	 */
	private Timestamp startTimestamp;
	/**
	 * 売上集計終了時間
	 */
	private Timestamp endTimestamp;
	/**
	 * 集計開始営業日
	 */
	private Date startOpenDate;
	/**
	 * 集計終了営業日
	 */
	private Date endOpenDate;
	/**
	 * 時間帯
	 */
	private String timely;
	/**
	 * 曜日コード
	 */
	private String weekCd;
	/**
	 * 集計売上営業日
	 */
	private Date schOpenDate;
	/**
	 * 集計売上営業月
	 */
	private String schOpenMonth;
	/**
	 * 集計売上営業年
	 */
	private String schOpenYear;
	/**
	 * 検索日付フォーマット
	 */
	private String format;
	/**
	 * 商品グループ
	 */
	private String schGoodsGroup;
	/**
	 * 商品ＩＤ
	 */
	private String schSadGoodsId;
	/**
	 * 販促ユーザーグループ
	 */
	private String schHaUserGrpCd;
	/**
	 * 販促ユーザＩＤ（顧客担当ＩＤ）
	 */
	private String schSalKyaTantouCd;
	/**
	 * 集計母体数
	 */
	private Integer schAveCount;
	/**
	 * 返品伝票区分（売上：0、返品：1、返品元：2）
	 */
	private String schSalReturnedFlg;
	/**
	 * 消費者種別
	 */
	private String schSalConsumerKbn;
	/**
	 * 支店コード
	 */
	private Integer schOfficeCd;
	/**
	 * 端末コード
	 */
	private String schTermId;
	/**
	 * 税抜判定
	 */
	private Boolean isZeinuki;

	/*----------------------------------------------*/
	/* 表示制御										*/
	/*----------------------------------------------*/

	/**
	 * 顧客名のカットサイズ
	 */
	private int cutKyaNameSize;
	/**
	 * 購入商品名のカットサイズcutGdsNameSize
	 */
	private int cutSalGdsNameSize;
	/**
	 * 当社担当名のカットサイズ
	 */
	private int cutSalHuNameSize;

	/*----------------------------------------------*/
	/* 取得項目フラグ								*/
	/*----------------------------------------------*/

	/**
	 * 新規・リピート取得フラグ
	 */
	private boolean firstAndRepeaterFlg;

	/**
	 * 指名取得フラグ
	 */
	private boolean nominateFlg;

	public int getCutKyaNameSize() {
		return cutKyaNameSize;
	}
	public void setCutKyaNameSize(int cutKyaNameSize) {
		this.cutKyaNameSize = cutKyaNameSize;
	}
	public int getCutSalGdsNameSize() {
		return cutSalGdsNameSize;
	}
	public void setCutSalGdsNameSize(int cutSalGdsNameSize) {
		this.cutSalGdsNameSize = cutSalGdsNameSize;
	}
	public int getCutSalHuNameSize() {
		return cutSalHuNameSize;
	}
	public void setCutSalHuNameSize(int cutSalHuNameSize) {
		this.cutSalHuNameSize = cutSalHuNameSize;
	}
	public Integer getSchCompanyCd() {
		return schCompanyCd;
	}
	public void setSchCompanyCd(Integer schCompanyCd) {
		this.schCompanyCd = schCompanyCd;
	}
	public String getSchKyaKaiinNo() {
		return schKyaKaiinNo;
	}
	public void setSchKyaKaiinNo(String schKyaKaiinNo) {
		this.schKyaKaiinNo = schKyaKaiinNo;
	}
	public List<Integer> getSchGrpKokyakuCdLis() {
		return schGrpKokyakuCdLis;
	}
	public void setSchGrpKokyakuCdLis(List<Integer> schGrpKokyakuCdLis) {
		this.schGrpKokyakuCdLis = schGrpKokyakuCdLis;
	}
	public Timestamp getEndTimestamp() {
		return endTimestamp;
	}
	public void setEndTimestamp(Timestamp endDate) {
		this.endTimestamp = endDate;
	}
	public Timestamp getStartTimestamp() {
		return startTimestamp;
	}
	public void setStartTimestamp(Timestamp startDate) {
		this.startTimestamp = startDate;
	}
	public String getTimely() {
		return timely;
	}
	public void setTimely(String timely) {
		this.timely = timely;
	}
	public String getWeekCd() {
		return weekCd;
	}
	public void setWeekCd(String weekCd) {
		this.weekCd = weekCd;
	}
	public Date getSchOpenDate() {
		return schOpenDate;
	}
	public void setSchOpenDate(Date schOpenDate) {
		this.schOpenDate = schOpenDate;
	}
	public Date getEndOpenDate() {
		return endOpenDate;
	}
	public void setEndOpenDate(Date endOpenDate) {
		this.endOpenDate = endOpenDate;
	}
	public Date getStartOpenDate() {
		return startOpenDate;
	}
	public void setStartOpenDate(Date startOpenDate) {
		this.startOpenDate = startOpenDate;
	}
	public String getSchOpenMonth() {
		return schOpenMonth;
	}
	public void setSchOpenMonth(String schOpenManth) {
		this.schOpenMonth = schOpenManth;
	}
	public String getSchOpenYear() {
		return schOpenYear;
	}
	public void setSchOpenYear(String schOpenYear) {
		this.schOpenYear = schOpenYear;
	}
	public String getFormat() {
		return format;
	}
	public void setFormat(String format) {
		this.format = format;
	}
	public String getSchGoodsGroup() {
		return schGoodsGroup;
	}
	public void setSchGoodsGroup(String schGoodsGroup) {
		this.schGoodsGroup = schGoodsGroup;
	}
	public Integer getSchAveCount() {
		return schAveCount;
	}
	public void setSchAveCount(Integer schAveCount) {
		this.schAveCount = schAveCount;
	}
	public String getSchHaUserGrpCd() {
		return schHaUserGrpCd;
	}
	public void setSchHaUserGrpCd(String schHaUserGrpCd) {
		this.schHaUserGrpCd = schHaUserGrpCd;
	}
	public String getSchSalKyaTantouCd() {
		return schSalKyaTantouCd;
	}
	public void setSchSalKyaTantouCd(String schSalKyaTantouCd) {
		this.schSalKyaTantouCd = schSalKyaTantouCd;
	}
	public String getSchSadGoodsId() {
		return schSadGoodsId;
	}
	public void setSchSadGoodsId(String schSadGoodsId) {
		this.schSadGoodsId = schSadGoodsId;
	}
	public String getSchSalReturnedFlg() {
		return schSalReturnedFlg;
	}
	public void setSchSalReturnedFlg(String schSalReturnedFlg) {
		this.schSalReturnedFlg = schSalReturnedFlg;
	}
	public String getSchSalConsumerKbn() {
		return schSalConsumerKbn;
	}
	public void setSchSalConsumerKbn(String schSalConsumerKbn) {
		this.schSalConsumerKbn = schSalConsumerKbn;
	}
	public String getSchTermId() {
		return schTermId;
	}
	public void setSchTermId(String schTermId) {
		this.schTermId = schTermId;
	}
	public Integer getSchOfficeCd() {
		return schOfficeCd;
	}
	public void setSchOfficeCd(Integer schOfficeCd) {
		this.schOfficeCd = schOfficeCd;
	}
	public Boolean getIsZeinuki() {
		return isZeinuki;
	}
	public void setIsZeinuki(Boolean isZeinuki) {
		this.isZeinuki = isZeinuki;
	}

	/**
	 * @return firstAndRepeaterFlg
	 */
	public boolean isFirstAndRepeaterFlg() {
		return firstAndRepeaterFlg;
	}

	/**
	 * @param firstAndRepeaterFlg セットする firstAndRepeaterFlg
	 */
	public void setFirstAndRepeaterFlg(boolean firstAndRepeaterFlg) {
		this.firstAndRepeaterFlg = firstAndRepeaterFlg;
	}

	/**
	 * @return nominateFlg
	 */
	public boolean isNominateFlg() {
		return nominateFlg;
	}

	/**
	 * @param nominateFlg セットする nominateFlg
	 */
	public void setNominateFlg(boolean nominateFlg) {
		this.nominateFlg = nominateFlg;
	}

	/**
	 * 集計売上営業月から集計開始営業日(1日)、集計終了営業日(末日)を設定
	 */
	public void setOpenMonth2Day() {
		if (this.schOpenMonth == null) {
			return;
		}
		Calendar cal = Calendar.getInstance();
		cal.set(Integer.parseInt(this.schOpenMonth.substring(0, 4)),
				Integer.parseInt(this.schOpenMonth.substring(5, 7)) -1, 1); // 1日で設定
		this.setStartOpenDate(new Date(cal.getTimeInMillis()));
		cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DATE)); // 末日で設定
		this.setEndOpenDate(new Date(cal.getTimeInMillis()));
	}
}
