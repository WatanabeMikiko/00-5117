/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * イベントで付与するポイントDTO
 * @author h.ikemoto
 *
 */
@Bean(table="rinx_event_point")
public class RinxEventPointDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1748032962605027488L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * イベントID
	 */
	private Integer eventId;
	/**
	 * 順位
	 */
	private Integer rank;
	/**
	 * ポイント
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
	 * 順位
	 */
	public RinxEventPointDto() {
		super();
	}

	/**
	 * 順位
	 * @param rank
	 */
	public RinxEventPointDto(Integer rank) {

		super();
		this.rank = rank;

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

}
