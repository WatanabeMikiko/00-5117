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
@Bean(table="pop_category")
public class PopCategoryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 797469955311632138L;

	/**
	 *
	 */
	private Integer pcNo;

	/**
	 *
	 */
	private String pcName;

	/**
	 *
	 */
	private Integer pcDesignCol;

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
	 *
	 */
	private Integer pcDispOrder;


	private Integer pdCount;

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
	 * @return timestamp
	 */
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return pcNo
	 */
	@Column("pc_no")
	public Integer getPcNo() {
		return pcNo;
	}

	/**
	 * @param pcNo 設定する pcNo
	 */
	public void setPcNo(Integer pcNo) {
		this.pcNo = pcNo;
	}

	/**
	 * @return pcName
	 */
	@Column("pc_name")
	public String getPcName() {
		return pcName;
	}

	/**
	 * @param pcName 設定する pcName
	 */
	public void setPcName(String pcName) {
		this.pcName = pcName;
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
	 * @return pcDispOrder
	 */
	@Column("pc_disp_order")
	public Integer getPcDispOrder() {
		return pcDispOrder;
	}

	/**
	 * @param pcDispOrder 設定する pcDispOrder
	 */
	public void setPcDispOrder(Integer pcDispOrder) {
		this.pcDispOrder = pcDispOrder;
	}

	/**
	 * @return pcDesignCol
	 */
	public Integer getPcDesignCol() {
		return pcDesignCol;
	}

	/**
	 * @param pcDesignCol 設定する pcDesignCol
	 */
	public void setPcDesignCol(Integer pcDesignCol) {
		this.pcDesignCol = pcDesignCol;
	}

	/**
	 * @return pdCount
	 */
	public Integer getPdCount() {
		return pdCount;
	}

	/**
	 * @param pdCount 設定する pdCount
	 */
	public void setPdCount(Integer pdCount) {
		this.pdCount = pdCount;
	}

}
