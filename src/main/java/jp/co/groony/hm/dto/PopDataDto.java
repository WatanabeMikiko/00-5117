/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author kakuta
 *
 */
@Bean(table="pop_data")
public class PopDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8878853791317713373L;

	/**
	 *
	 */
	private Integer pcNo;

	/**
	 *
	 */
	private Integer pdNo;

	/**
	 *
	 */
	private Integer pdtNo;

	/**
	 *
	 */
	private Integer companyCd;

	/**
	 *
	 */
	private String pdtName;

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
	private String imageUrl;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * キー情報設定
	 */
	public void setPkey(Integer pcNo, Integer pdNo, Integer pdtNo){

		this.pcNo = pcNo;
		this.pdNo = pdNo;
		this.pdtNo = pdtNo;
	}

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
	 * @return pcNo
	 */
	@Column("pc_no")
	public Integer getPcNo() {
		return pcNo;
	}

	/**
	 * @param pcNo 設定する pcNo
	 */
	public void setPcNo(Integer pcNo) {
		this.pcNo = pcNo;
	}

	/**
	 * @return pdNo
	 */
	@Column("pd_no")
	public Integer getPdNo() {
		return pdNo;
	}

	/**
	 * @param pdNo 設定する pdNo
	 */
	public void setPdNo(Integer pdNo) {
		this.pdNo = pdNo;
	}

	/**
	 * @return pdtNo
	 */
	@Column("pdt_no")
	public Integer getPdtNo() {
		return pdtNo;
	}

	/**
	 * @param pdtNo 設定する pdtNo
	 */
	public void setPdtNo(Integer pdtNo) {
		this.pdtNo = pdtNo;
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
	 * @return imageUrl
	 */
	public String getImageUrl() {
		return imageUrl;
	}

	/**
	 * @param imageUrl 設定する imageUrl
	 */
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	/**
	 * @return pdtName
	 */
	@Column("pdt_name")
	public String getPdtName() {
		return pdtName;
	}

	/**
	 * @param pdtName 設定する pdtName
	 */
	public void setPdtName(String pdtName) {
		this.pdtName = pdtName;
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
}
