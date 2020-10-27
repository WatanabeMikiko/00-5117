/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客マイレージマッピングの一時テーブルDTO
 * @author kyoya
 *
 */
@Bean(table="kokyaku_mileage_mapping_temp")
public class KokyakuMileageMappingTempDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8113688596590900653L;

	/**
	 * 顧客顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * 顧客マイレージNo.
	 */
	private Integer kyaMileageNo;

	/**
	 * 更新ユーザ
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
	private Timestamp updDate;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/*-------------------------------------------*/
	/*-画面表示用								-*/
	/*-------------------------------------------*/

	/*-------------------------------------------*/
	/*-メソッド									-*/
	/*-------------------------------------------*/

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return kyaMileageNo
	 */
	@Column("kya_mileage_no")
	public Integer getKyaMileageNo() {
		return kyaMileageNo;
	}

	/**
	 * @param kyaMileageNo セットする kyaMileageNo
	 */
	public void setKyaMileageNo(Integer kyaMileageNo) {
		this.kyaMileageNo = kyaMileageNo;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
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
	 * @param regDate セットする regDate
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
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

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

}
