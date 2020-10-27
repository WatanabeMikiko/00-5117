/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * イベントチームに所属するイベント用店舗グループDTO
 * @author h.ikemoto
 *
 */
@Bean(table="rinx_event_team_group")
public class RinxEventTeamGroupDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8961230880620440398L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * イベントID
	 */
	private Integer eventId;
	/**
	 * イベントチームID
	 */
	private Integer eventTeamId;
	/**
	 * イベント用店舗グループコード
	 */
	private Integer rinxEventGroupCd;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
	 */
	private Timestamp timestamp;

	/**
	 * グループ名
	 */
	private String rinxEventGroupName;

	/**
	 * イベント用店舗グループに所属する店舗名リスト
	 */
	private List<OfficeDto> officeDtoItems;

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

	/**
	 * @return eventId
	 */
	@Column("event_id")
	public Integer getEventId() {
		return eventId;
	}

	/**
	 * @param eventId セットする eventId
	 */
	public void setEventId(Integer eventId) {
		this.eventId = eventId;
	}

	/**
	 * @return eventTeamId
	 */
	@Column("event_team_id")
	public Integer getEventTeamId() {
		return eventTeamId;
	}

	/**
	 * @param eventTeamId セットする eventTeamId
	 */
	public void setEventTeamId(Integer eventTeamId) {
		this.eventTeamId = eventTeamId;
	}

	/**
	 * @return rinxEventGroupCd
	 */
	@Column("rinx_event_group_cd")
	public Integer getRinxEventGroupCd() {
		return rinxEventGroupCd;
	}

	/**
	 * @param rinxEventGroupCd セットする rinxEventGroupCd
	 */
	public void setRinxEventGroupCd(Integer rinxEventGroupCd) {
		this.rinxEventGroupCd = rinxEventGroupCd;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestampセットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public List<OfficeDto> getOfficeDtoItems() {
		return officeDtoItems;
	}

	public void setOfficeDtoItems(List<OfficeDto> officeDtoItems) {
		this.officeDtoItems = officeDtoItems;
	}

	public String getRinxEventGroupName() {
		return rinxEventGroupName;
	}

	public void setRinxEventGroupName(String rinxEventGroupName) {
		this.rinxEventGroupName = rinxEventGroupName;
	}

}
