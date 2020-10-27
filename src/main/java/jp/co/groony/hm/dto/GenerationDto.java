/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 年代マスタテーブルDTO
 * @author n.shinki
 *
 */
@Bean(table="generation")
public class GenerationDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4255727089358811254L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 年代コード
	 */
	private String generationCd;

	/**
	 * 年代名称
	 */
	private String genName;

	/**
	 * 年齢幅
	 */
	private Integer genHaba;

	/**
	 * 並び順
	 */
	private Integer dspOrder;

	/**
	 * 比較演算子(未満:0、以上:1)
	 */
	private String operatorKbn;

	/**
	 * 同期日時
	 */
	private Timestamp syncKeyDate;

	/**
	 * 同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
	 */
	private String syncKbn;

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

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * クローン
	 */
	public GenerationDto clone() {

		GenerationDto cloneDto = new GenerationDto();

		cloneDto.companyCd = this.companyCd;
		cloneDto.generationCd = this.generationCd;
		cloneDto.genName = this.genName;
		cloneDto.genHaba = this.genHaba;
		cloneDto.dspOrder = this.dspOrder;
		cloneDto.operatorKbn = this.operatorKbn;
		cloneDto.syncKeyDate = this.syncKeyDate;
		cloneDto.syncKbn = this.syncKbn;
		cloneDto.regUser = this.regUser;
		cloneDto.regDate = this.regDate;
		cloneDto.updUser = this.updUser;
		cloneDto.timestamp = this.timestamp;

		return cloneDto;

	}

	/**
	 * キー情報設定
	 */
	public void setPkey(Integer companyCd, String generationCd){

		this.companyCd = companyCd;
		this.generationCd = generationCd;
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
	 * @return generationCd
	 */
	@Column("generation_cd")
	public String getGenerationCd() {
		return generationCd;
	}

	/**
	 * @param generationCd 設定する generationCd
	 */
	public void setGenerationCd(String generationCd) {
		this.generationCd = generationCd;
	}

	/**
	 * @return genName
	 */
	@Column("gen_name")
	public String getGenName() {
		return genName;
	}

	/**
	 * @param genName 設定する genName
	 */
	public void setGenName(String genName) {
		this.genName = genName;
	}

	/**
	 * @return genHaba
	 */
	@Column("gen_haba")
	public Integer getGenHaba() {
		return genHaba;
	}

	/**
	 * @param genHaba 設定する genHaba
	 */
	public void setGenHaba(Integer genHaba) {
		this.genHaba = genHaba;
	}

	/**
	 * @return dspOrder
	 */
	@Column("dsp_order")
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder 設定する dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return operatorKbn
	 */
	@Column("operator_kbn")
	public String getOperatorKbn() {
		return operatorKbn;
	}

	/**
	 * @param operatorKbn 設定する operatorKbn
	 */
	public void setOperatorKbn(String operatorKbn) {
		this.operatorKbn = operatorKbn;
	}

	/**
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate 設定する syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * @param syncKbn 設定する syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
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
}
