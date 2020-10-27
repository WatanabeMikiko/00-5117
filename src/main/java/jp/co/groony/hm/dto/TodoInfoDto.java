/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ToDo情報TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="todo_info")
public class TodoInfoDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1974087910784750776L;

/*----------------------------------------------*/
/* DB項目	 									*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 販促ユーザID
	 */
	private String haUserId;

	/**
	 * ToDo ID
	 */
	private BigDecimal tiId;
	
	/**
	 * 関連するスケジュール情報を識別するコード
	 */
	private BigDecimal tiUnityCd;
	
	/**
	 * 相互データ登録区分
	 */
	private String tiMutualKbn;

	/**
	 * 年月日
	 */
	private Timestamp tiDate;

	/**
	 * 重要度区分
	 */
	private String tiImportantKbn;

	/**
	 * 本文
	 */
	private String tiText;

	/**
	 * 行動区分
	 */
	private String tiActionKbn;
	
	/**
	 * 会う人入力区分
	 */
	private String tiMeetingPersonKbn;

	/**
	 * 会う人顧客コード
	 */
	private Integer tiMeetingKokyakuCd;

	/**
	 * 会う人フリーワード
	 */
	private String tiMeetingPerson;
	
	/**
	 * アラート通知区分
	 */
	private boolean tiAlertKbn;

	/**
	 * 公開区分
	 */
	private String tiOpenKbn;

	/**
	 * 処理区分
	 */
	private boolean tiDisposeKbn;

	/**
	 * 表示順序
	 */
	private Integer tiDispOrder;
	
	/**
	 * 繰り越し済みフラグ
	 */
	private boolean tiTakeoverFlg;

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
	/**
	 * 選択フラグ
	 */
	private boolean selectedFlg;
	
	/**
	 * 本文(指定文字数でカット)
	 */
	private String tiTextLimitcut;
	
	/**
	 * 処理区分（名称）
	 */
	private String tiDisposeKbnStr;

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
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return tiId
	 */
	@Column("ti_id")
	public BigDecimal getTiId() {
		return tiId;
	}

	/**
	 * @param tiId 設定する tiId
	 */
	public void setTiId(BigDecimal tiId) {
		this.tiId = tiId;
	}

	/**
	 * @return tiDate
	 */
	@Column("ti_date")
	public Timestamp getTiDate() {
		return tiDate;
	}

	/**
	 * @param tiDate 設定する tiDate
	 */
	public void setTiDate(Timestamp tiDate) {
		this.tiDate = tiDate;
	}

	/**
	 * @return tiImportantKbn
	 */
	@Column("ti_important_kbn")
	public String getTiImportantKbn() {
		return tiImportantKbn;
	}

	/**
	 * @param tiImportantKbn 設定する tiImportantKbn
	 */
	public void setTiImportantKbn(String tiImportantKbn) {
		this.tiImportantKbn = tiImportantKbn;
	}

	/**
	 * @return tiText
	 */
	@Column("ti_text")
	public String getTiText() {
		return tiText;
	}

	/**
	 * @param tiText 設定する tiText
	 */
	public void setTiText(String tiText) {
		this.tiText = tiText;
	}

	/**
	 * @return tiActionKbn
	 */
	@Column("ti_action_kbn")
	public String getTiActionKbn() {
		return tiActionKbn;
	}

	/**
	 * @param tiActionKbn 設定する tiActionKbn
	 */
	public void setTiActionKbn(String tiActionKbn) {
		this.tiActionKbn = tiActionKbn;
	}

	/**
	 * @return tiMeetingKokyakuCd
	 */
	@Column("ti_meeting_kokyaku_cd")
	public Integer getTiMeetingKokyakuCd() {
		return tiMeetingKokyakuCd;
	}

	/**
	 * @param tiMeetingKokyakuCd 設定する tiMeetingKokyakuCd
	 */
	public void setTiMeetingKokyakuCd(Integer tiMeetingKokyakuCd) {
		this.tiMeetingKokyakuCd = tiMeetingKokyakuCd;
	}

	/**
	 * @return tiMeetingPerson
	 */
	@Column("ti_meeting_person")
	public String getTiMeetingPerson() {
		return tiMeetingPerson;
	}

	/**
	 * @param tiMeetingPerson 設定する tiMeetingPerson
	 */
	public void setTiMeetingPerson(String tiMeetingPerson) {
		this.tiMeetingPerson = tiMeetingPerson;
	}

	/**
	 * @return tiOpenKbn
	 */
	@Column("ti_open_kbn")
	public String getTiOpenKbn() {
		return tiOpenKbn;
	}

	/**
	 * @param tiOpenKbn 設定する tiOpenKbn
	 */
	public void setTiOpenKbn(String tiOpenKbn) {
		this.tiOpenKbn = tiOpenKbn;
	}

	/**
	 * @return tiDisposeKbn
	 */
	@Column("ti_dispose_kbn")
	public boolean getTiDisposeKbn() {
		return tiDisposeKbn;
	}

	/**
	 * @param tiDisposeKbn 設定する tiDisposeKbn
	 */
	public void setTiDisposeKbn(boolean tiDisposeKbn) {
		this.tiDisposeKbn = tiDisposeKbn;
	}

	/**
	 * @return tiDispOrder
	 */
	@Column("ti_disp_order")
	public Integer getTiDispOrder() {
		return tiDispOrder;
	}

	/**
	 * @param tiDispOrder 設定する tiDispOrder
	 */
	public void setTiDispOrder(Integer tiDispOrder) {
		this.tiDispOrder = tiDispOrder;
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
	 * @return selectedFlg
	 */
	public boolean isSelectedFlg() {
		return selectedFlg;
	}

	/**
	 * @param selectedFlg 設定する selectedFlg
	 */
	public void setSelectedFlg(boolean selectedFlg) {
		this.selectedFlg = selectedFlg;
	}

	/**
	 * @return tiDisposeKbnStr
	 */
	public String getTiDisposeKbnStr() {
		return tiDisposeKbnStr;
	}

	/**
	 * @param tiDisposeKbnStr 設定する tiDisposeKbnStr
	 */
	public void setTiDisposeKbnStr(String tiDisposeKbnStr) {
		this.tiDisposeKbnStr = tiDisposeKbnStr;
	}

	/**
	 * @return tiTextLimitcut
	 */
	public String getTiTextLimitcut() {
		return tiTextLimitcut;
	}

	/**
	 * @param tiTextLimitcut 設定する tiTextLimitcut
	 */
	public void setTiTextLimitcut(String tiTextLimitcut) {
		this.tiTextLimitcut = tiTextLimitcut;
	}

	/**
	 * @return tiMutualKbn
	 */
	@Column("ti_mutual_kbn")
	public String getTiMutualKbn() {
		return tiMutualKbn;
	}

	/**
	 * @param tiMutualKbn 設定する tiMutualKbn
	 */
	public void setTiMutualKbn(String tiMutualKbn) {
		this.tiMutualKbn = tiMutualKbn;
	}

	/**
	 * @return tiUnityCd
	 */
	@Column("ti_unity_cd")
	public BigDecimal getTiUnityCd() {
		return tiUnityCd;
	}

	/**
	 * @param tiUnityCd 設定する tiUnityCd
	 */
	public void setTiUnityCd(BigDecimal tiUnityCd) {
		this.tiUnityCd = tiUnityCd;
	}

	/**
	 * @return tiMeetingPersonKbn
	 */
	@Column("ti_meeting_person_kbn")
	public String getTiMeetingPersonKbn() {
		return tiMeetingPersonKbn;
	}

	/**
	 * @param tiMeetingPersonKbn 設定する tiMeetingPersonKbn
	 */
	public void setTiMeetingPersonKbn(String tiMeetingPersonKbn) {
		this.tiMeetingPersonKbn = tiMeetingPersonKbn;
	}

	/**
	 * @return tiAlertKbn
	 */
	@Column("ti_alert_kbn")
	public boolean isTiAlertKbn() {
		return tiAlertKbn;
	}

	/**
	 * @param tiAlertKbn 設定する tiAlertKbn
	 */
	public void setTiAlertKbn(boolean tiAlertKbn) {
		this.tiAlertKbn = tiAlertKbn;
	}

	/**
	 * @return tiTakeoverFlg
	 */
	@Column("ti_takeover_flg")
	public boolean isTiTakeoverFlg() {
		return tiTakeoverFlg;
	}

	/**
	 * @param tiTakeoverFlg 設定する tiTakeoverFlg
	 */
	public void setTiTakeoverFlg(boolean tiTakeoverFlg) {
		this.tiTakeoverFlg = tiTakeoverFlg;
	}

}
