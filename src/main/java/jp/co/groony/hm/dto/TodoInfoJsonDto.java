/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.groony.util.GrDate;

/**
 * ToDo情報 JSON形式データ DTO
 * @author ootsubo
 *
 */
public class TodoInfoJsonDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7658222019480046590L;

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
	 * 会う人に設定されている顧客名
	 */
	private String tiMeetingPersonSelected;
	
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
	 * 更新日付(文字列)
	 */
	private String timestampStr;

	/**
	 * @return companyCd
	 */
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
	 * @return regDate
	 */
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
	 * @return regUser
	 */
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
	 * @return tiDate
	 */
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
	 * @return tiDispOrder
	 */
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
	 * @return tiDisposeKbn
	 */
	public boolean isTiDisposeKbn() {
		return tiDisposeKbn;
	}

	/**
	 * @param tiDisposeKbn 設定する tiDisposeKbn
	 */
	public void setTiDisposeKbn(boolean tiDisposeKbn) {
		this.tiDisposeKbn = tiDisposeKbn;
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
	 * @return tiId
	 */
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
	 * @return tiImportantKbn
	 */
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
	 * @return timestamp
	 */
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
	 * @return tiText
	 */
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
	 * @return updUser
	 */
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
	 * @return timestampStr
	 */
	public String getTimestampStr() {
		timestampStr = GrDate.timestampToStr( timestamp, "yyyy/MM/dd HH:mm:ss.SSS" );
		return timestampStr;
	}

	/**
	 * @param timestampStr 設定する timestampStr
	 */
	public void setTimestampStr(String timestampStr) {
		this.timestampStr = timestampStr;
	}

	/**
	 * @return tiActionKbn
	 */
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
	 * @return tiMeetingPersonKbn
	 */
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
	 * @return tiMeetingPerson
	 */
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
	 * @return tiAlertKbn
	 */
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
	 * @return tiMeetingPersonSelected
	 */
	public String getTiMeetingPersonSelected() {
		return tiMeetingPersonSelected;
	}

	/**
	 * @param tiMeetingPersonSelected 設定する tiMeetingPersonSelected
	 */
	public void setTiMeetingPersonSelected(String tiMeetingPersonSelected) {
		this.tiMeetingPersonSelected = tiMeetingPersonSelected;
	}
}
