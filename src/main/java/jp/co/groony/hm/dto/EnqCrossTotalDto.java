/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * アンケートクロス集計
 * @author h.ikemoto
 *
 */
@Bean(table="enq_cross_total")
public class EnqCrossTotalDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = 1775489608125623884L;

	/**
	 * アンケート基本項目区分
	 */
	private String enqBitemKbn;

	/**
	 * 基本項目コード
	 */
	private String bitemCdval;

	/**
	 * 回答番号
	 */
	private Integer aitemNo;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * アンケート番号
	 */
	private Integer enqNo;

	/**
	 * 設問番号
	 */
	private Integer enqqNo;

	/**
	 * 集計数
	 */
	private Integer totalCnt;

	/**
	 * 集計割合
	 */
	private Integer totalRate;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
	 */
	private Timestamp timestamp;

	/**
	 * 回答項目テキスト
	 */
	private String aitemText;


	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}

	/**
	 * @return enqBitemKbn
	 */
	@Column("enq_bitem_kbn")
	public String getEnqBitemKbn() {
		return enqBitemKbn;
	}

	/**
	 * @param enqBitemKbn 設定する enqBitemKbn
	 */
	public void setEnqBitemKbn(String enqBitemKbn) {
		this.enqBitemKbn = enqBitemKbn;
	}

	/**
	 * @return bitemCdval
	 */
	@Column("bitem_cdval")
	public String getBitemCdval() {
		return bitemCdval;
	}

	/**
	 * @param bitemCdval 設定する bitemCdval
	 */
	public void setBitemCdval(String bitemCdval) {
		this.bitemCdval = bitemCdval;
	}

	/**
	 * @return aitemNo
	 */
	@Column("aitem_no")
	public Integer getAitemNo() {
		return aitemNo;
	}

	/**
	 * @param aitemNo 設定する aitemNo
	 */
	public void setAitemNo(Integer aitemNo) {
		this.aitemNo = aitemNo;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return enqNo
	 */
	@Column("enq_no")
	public Integer getEnqNo() {
		return enqNo;
	}

	/**
	 * @param enqNo 設定する enqNo
	 */
	public void setEnqNo(Integer enqNo) {
		this.enqNo = enqNo;
	}

	/**
	 * @return enqqNo
	 */
	@Column("enqq_no")
	public Integer getEnqqNo() {
		return enqqNo;
	}

	/**
	 * @param enqqNo 設定する enqqNo
	 */
	public void setEnqqNo(Integer enqqNo) {
		this.enqqNo = enqqNo;
	}

	/**
	 * @return totalCnt
	 */
	@Column("total_cnt")
	public Integer getTotalCnt() {
		return totalCnt;
	}

	/**
	 * @param totalCnt 設定する totalCnt
	 */
	public void setTotalCnt(Integer totalCnt) {
		this.totalCnt = totalCnt;
	}

	/**
	 * @return totalRate
	 */
	@Column("total_rate")
	public Integer getTotalRate() {
		return totalRate;
	}

	/**
	 * @param totalRate 設定する totalRate
	 */
	public void setTotalRate(Integer totalRate) {
		this.totalRate = totalRate;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate 設定する updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return aitemText
	 */
	public String getAitemText() {
		return aitemText;
	}

	/**
	 * @param aitemText 設定する aitemText
	 */
	public void setAitemText(String aitemText) {
		this.aitemText = aitemText;
	}

}
