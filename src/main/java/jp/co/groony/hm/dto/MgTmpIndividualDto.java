/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author ikemoto
 *
 */
@Bean(table="mg_tmp_individual")
public class MgTmpIndividualDto implements Serializable {


/**
	 *
	 */
	private static final long serialVersionUID = -43051859030606567L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 *
	 */
	private String sessionId;

	/**
	 *
	 */
	private Integer kokyakuCd;

	/**
	 *
	 */
	private String regUser;

	/**
	 *
	 */
	private Timestamp regDate;

	/**
	 *
	 */
	private String updUser;

	/**
	 *
	 */
	private Timestamp timestamp;

	/**
	 *
	 */
	private Integer companyCd;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/

	/**
	 *
	 */
	private String kyaName;

	/**
	 *
	 */
	private String kyaNameCut;

	/**
	 *
	 */
	private String kyaMailAddress;

	/**
	 *
	 */
	private String kyaCutAddressDsp;

	/**
	 *
	 */
	private String kyaKbn;

	/**
	 * 初回来店動機
	 */
	private String kyaDouki;

	/**
	 * 初回来店動機(表示用)
	 */
	private String kyaDoukiDisp;

	/**
	 * 累計売上高
	 */
	private Integer total;

	/**
	 * 累計来店回数
	 */
	private Integer kviVisitCount;

	/**
	 * 性別
	 */
	private String kyaSex;

	/**
	 * 電話番号
	 */
	private String kyaTel1;

	/**
	 * 携帯電話番号
	 */
	private String kyaMTel1;

	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;

	/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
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
	 * @return sessionId
	 */
	@Column("session_id")
	public String getSessionId() {
		return sessionId;
	}

	/**
	 * @param sessionId 設定する sessionId
	 */
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd 設定する kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return kyaName
	 */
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
	 * @return kyaMailAddress
	 */
	public String getKyaMailAddress() {
		return kyaMailAddress;
	}

	/**
	 * @param kyaMailAddress セットする kyaMailAddress
	 */
	public void setKyaMailAddress(String kyaMailAddress) {
		this.kyaMailAddress = kyaMailAddress;
	}

	/**
	 * @return companyCd
	 */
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
	 * @return kyaNameCut
	 */
	public String getKyaNameCut() {
		return kyaNameCut;
	}

	/**
	 * @param kyaNameCut セットする kyaNameCut
	 */
	public void setKyaNameCut(String kyaNameCut) {
		this.kyaNameCut = kyaNameCut;
	}

	/**
	 * @return kyaCutAddressDsp
	 */
	public String getKyaCutAddressDsp() {
		return kyaCutAddressDsp;
	}

	/**
	 * @param kyaCutAddressDsp セットする kyaCutAddressDsp
	 */
	public void setKyaCutAddressDsp(String kyaCutAddressDsp) {
		this.kyaCutAddressDsp = kyaCutAddressDsp;
	}

	/**
	 * @return kyaKbn
	 */
	public String getKyaKbn() {
		return kyaKbn;
	}

	/**
	 * @param kyaKbn セットする kyaKbn
	 */
	public void setKyaKbn(String kyaKbn) {
		this.kyaKbn = kyaKbn;
	}

	/**
	 * @param kyaDouki セットする kyaDouki
	 */
	public void setKyaDouki(String kyaDouki) {
		this.kyaDouki = kyaDouki;
	}

	/**
	 * @return kyaDouki
	 */
	public String getKyaDouki() {
		return kyaDouki;
	}

	/**
	 * @param kyaDoukiDisp セットする kyaDoukiDisp
	 */
	public void setKyaDoukiDisp(String kyaDoukiDisp) {
		this.kyaDoukiDisp = kyaDoukiDisp;
	}

	/**
	 * @return kyaDoukiDisp
	 */
	public String getKyaDoukiDisp() {
		return kyaDoukiDisp;
	}

	/**
	 * @param total セットする total
	 */
	public void setTotal(Integer total) {
		this.total = total;
	}

	/**
	 * @return total
	 */
	public Integer getTotal() {
		return total;
	}

	/**
	 * @param kviVisitCount セットする kviVisitCount
	 */
	public void setKviVisitCount(Integer kviVisitCount) {
		this.kviVisitCount = kviVisitCount;
	}

	/**
	 * @return kviVisitCount
	 */
	public Integer getKviVisitCount() {
		return kviVisitCount;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg セットする delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return kyaSex
	 */
	public String getKyaSex() {
		return kyaSex;
	}

	/**
	 * @param kyaSex セットする kyaSex
	 */
	public void setKyaSex(String kyaSex) {
		this.kyaSex = kyaSex;
	}

	/**
	 * @return kyaTel1
	 */
	public String getKyaTel1() {
		return kyaTel1;
	}

	/**
	 * @param kyaTel1 セットする kyaTel1
	 */
	public void setKyaTel1(String kyaTel1) {
		this.kyaTel1 = kyaTel1;
	}

	/**
	 * @return kyaMTel1
	 */
	public String getKyaMTel1() {
		return kyaMTel1;
	}

	/**
	 * @param kyaMTel1 セットする kyaMTel1
	 */
	public void setKyaMTel1(String kyaMTel1) {
		this.kyaMTel1 = kyaMTel1;
	}

}
