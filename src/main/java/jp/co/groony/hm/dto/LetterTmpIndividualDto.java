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
@Bean(table="letter_tmp_individual")
public class LetterTmpIndividualDto implements Serializable {



/**
	 *
	 */
	private static final long serialVersionUID = 6946874382099302039L;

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
	 * 選択順
	 */
	private Integer selectionOrder;

	/**
	 *
	 */
	private Timestamp timestamp;

	/**
	 *
	 */
	private Integer companyCd;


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
	 * @return selectionOrder
	 */
	@Column("selection_order")
	public Integer getSelectionOrder() {
		return selectionOrder;
	}

	/**
	 * @param selectionOrder セットする selectionOrder
	 */
	public void setSelectionOrder(Integer selectionOrder) {
		this.selectionOrder = selectionOrder;
	}

}
