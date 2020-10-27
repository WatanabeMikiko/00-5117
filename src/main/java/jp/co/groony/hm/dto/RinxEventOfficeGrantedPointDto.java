/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 店舗獲得ポイントDTO
 * @author h.ikemoto
 *
 */
@Bean(table="rinx_event_office_granted_point")
public class RinxEventOfficeGrantedPointDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 2782101448659882419L;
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
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 順位
	 */
	private Integer rank;
	/**
	 * 獲得ポイント
	 */
	private Integer point;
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
	 * 店舗名
	 */
	private String ofName;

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
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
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

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

}
