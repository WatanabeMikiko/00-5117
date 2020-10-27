/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="goods_rank_by_consumer_kbn")
public class GoodsRankByConsumerKbnDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 2231880011755703821L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private String grcConsumerKbn;
	/**
	 *
	 */
	private Integer grcAmount;
	/**
	 *
	 */
	private String grcGoodsId;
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
	 * @return grcConsumerKbn
	 */
	@Column("grc_consumer_kbn")
	public String getGrcConsumerKbn() {
		return grcConsumerKbn;
	}

	/**
	 * @param grcConsumerKbn セットする grcConsumerKbn
	 */
	public void setGrcConsumerKbn(String grcConsumerKbn) {
		this.grcConsumerKbn = grcConsumerKbn;
	}

	/**
	 * @return grcAmount
	 */
	@Column("grc_amount")
	public Integer getGrcAmount() {
		return grcAmount;
	}

	/**
	 * @param grcAmount セットする grcAmount
	 */
	public void setGrcAmount(Integer grcAmount) {
		this.grcAmount = grcAmount;
	}

	/**
	 * @return grcGoodsId
	 */
	@Column("grc_goods_id")
	public String getGrcGoodsId() {
		return grcGoodsId;
	}

	/**
	 * @param grcGoodsId セットする grcGoodsId
	 */
	public void setGrcGoodsId(String grcGoodsId) {
		this.grcGoodsId = grcGoodsId;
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}


}
