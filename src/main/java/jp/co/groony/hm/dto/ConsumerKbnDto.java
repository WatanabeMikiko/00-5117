/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 年代マスタテーブルDTO
 * @author n.shinki
 *
 */
@Bean(table="consumer_kbn")
public class ConsumerKbnDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4255727089358811254L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 年代種別連番
	 */
	private Integer consumerKbnNo;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 年代種別コード
	 */
	private String consumerKbnCd;

	/**
	 * 年代種別名称
	 */
	private String consumerKbnName;

	/**
	 * 年代コード
	 */
	private String generationCd;

	/**
	 * 性別(男性:0、女性:1、男女:2)
	 */
	private String sex;

	/**
	 * 並び順
	 */
	private Integer dspOrder;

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
	private Timestamp updDate;

	/**
	 * 消費者種別ＩＤ
	 */
	@PageScope
	public String itemCd;

	/**
	 * 消費者種別名文字数カット
	 */
	@PageScope
	public String cutItemNameDsp;

	/**
	 * 消費者種別名
	 */
	@PageScope
	public String itemName;

	/**
	 * 年代種別チェック状態
	 */
	private boolean chkConsumerKbn;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * クローン
	 */
	public ConsumerKbnDto clone() {

		ConsumerKbnDto cloneDto = new ConsumerKbnDto();

		cloneDto.consumerKbnNo = this.consumerKbnNo;
		cloneDto.companyCd = this.companyCd;
		cloneDto.consumerKbnCd = this.consumerKbnCd;
		cloneDto.consumerKbnName = this.consumerKbnName;
		cloneDto.generationCd = this.generationCd;
		cloneDto.dspOrder = this.dspOrder;
		cloneDto.sex = this.sex;
		cloneDto.dspOrder = this.dspOrder;
		cloneDto.syncKeyDate = this.syncKeyDate;
		cloneDto.syncKbn = this.syncKbn;
		cloneDto.regUser = this.regUser;
		cloneDto.regDate = this.regDate;
		cloneDto.updUser = this.updUser;
		cloneDto.updDate = this.updDate;
		cloneDto.chkConsumerKbn = this.chkConsumerKbn;

		return cloneDto;
	}

	/**
	 * キー情報設定
	 */
	public void setPkey(Integer consumerKbnNo){

		this.consumerKbnNo = consumerKbnNo;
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
			this.updDate = timestamp;
		}
	}

	/**
	 * @return consumerKbnNo
	 */
	@Column("consumer_kbn_no")
	public Integer getConsumerKbnNo() {
		return consumerKbnNo;
	}

	/**
	 * @param consumerKbnNo 設定する consumerKbnNo
	 */
	public void setConsumerKbnNo(Integer consumerKbnNo) {
		this.consumerKbnNo = consumerKbnNo;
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
	 * @return consumerKbnCd
	 */
	@Column("consumer_kbn_cd")
	public String getConsumerKbnCd() {
		return consumerKbnCd;
	}

	/**
	 * @param consumerKbnCd 設定する consumerKbnCd
	 */
	public void setConsumerKbnCd(String consumerKbnCd) {
		this.consumerKbnCd = consumerKbnCd;
	}

	/**
	 * @return consumerKbnName
	 */
	@Column("consumer_kbn_name")
	public String getConsumerKbnName() {
		return consumerKbnName;
	}

	/**
	 * @param consumerKbnName 設定する consumerKbnName
	 */
	public void setConsumerKbnName(String consumerKbnName) {
		this.consumerKbnName = consumerKbnName;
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
	 * @return sex
	 */
	@Column("sex")
	public String getSex() {
		return sex;
	}

	/**
	 * @param sex 設定する sex
	 */
	public void setSex(String sex) {
		this.sex = sex;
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

	public String getCutItemNameDsp() {
		return cutItemNameDsp;
	}

	public void setCutItemNameDsp(String cutItemNameDsp) {
		this.cutItemNameDsp = cutItemNameDsp;
	}

	public String getItemCd() {
		return itemCd;
	}

	public void setItemCd(String itemCd) {
		this.itemCd = itemCd;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	/**
	 * @return chkConsumerKbn
	 */
	public boolean isChkConsumerKbn() {
		return chkConsumerKbn;
	}

	/**
	 * @param chkConsumerKbn セットする chkConsumerKbn
	 */
	public void setChkConsumerKbn(boolean chkConsumerKbn) {
		this.chkConsumerKbn = chkConsumerKbn;
	}
}
