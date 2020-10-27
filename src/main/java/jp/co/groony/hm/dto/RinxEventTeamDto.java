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
 * イベントに参加するチームDTO
 * @author h.ikemoto
 *
 */
@Bean(table="rinx_event_team")
public class RinxEventTeamDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -7202180977788015955L;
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
	 * イベントチーム名
	 */
	private String eventTeamName;
	/**
	 * 順位
	 */
	private Integer rank;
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
	 * 集計値
	 */
	private Integer sumVal;

	/**
	 * ポイント
	 */
	private Integer point;

	/**
	 * チームに所属する店舗
	 */
	private List<RinxEventTeamOfficeDto> rinxEventTeamOfficeDtoItems;

	/**
	 * チームに所属する店舗グループ
	 */
	private List<RinxEventTeamGroupDto> rinxEventTeamGroupDtoItems;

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
	 * @return eventTeamName
	 */
	@Column("event_team_name")
	public String getEventTeamName() {
		return eventTeamName;
	}

	/**
	 * @param eventTeamName セットする eventTeamName
	 */
	public void setEventTeamName(String eventTeamName) {
		this.eventTeamName = eventTeamName;
	}

	/**
	 * @return rank
	 */
	public Integer getRank() {
		return rank;
	}

	/**
	 * @param rank セットする rank
	 */
	public void setRank(Integer rank) {
		this.rank = rank;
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

	public List<RinxEventTeamOfficeDto> getRinxEventTeamOfficeDtoItems() {
		return rinxEventTeamOfficeDtoItems;
	}

	public void setRinxEventTeamOfficeDtoItems(
			List<RinxEventTeamOfficeDto> rinxEventTeamOfficeDtoItems) {
		this.rinxEventTeamOfficeDtoItems = rinxEventTeamOfficeDtoItems;
	}

	public List<RinxEventTeamGroupDto> getRinxEventTeamGroupDtoItems() {
		return rinxEventTeamGroupDtoItems;
	}

	public void setRinxEventTeamGroupDtoItems(
			List<RinxEventTeamGroupDto> rinxEventTeamGroupDtoItems) {
		this.rinxEventTeamGroupDtoItems = rinxEventTeamGroupDtoItems;
	}

	public Integer getSumVal() {
		return sumVal;
	}

	public void setSumVal(Integer sumVal) {
		this.sumVal = sumVal;
	}

	/**
	 * @return point
	 */
	public Integer getPoint() {
		return point;
	}

	/**
	 * @param point セットする point
	 */
	public void setPoint(Integer point) {
		this.point = point;
	}


}
