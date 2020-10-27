/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * マイポータル表示ガジェットTBL DTO
 * @author ootsubo
 *
 */
@Bean(table="portal_disp_gadget")
public class PortalDispGadgetDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3311227544276236811L;

/*----------------------------------------------*/
/* DB項目										*/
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
	 * ガジェットコード
	 */
	private String gadgetCd;

	/**
	 * サービスコード
	 */
	private String serviceCd;

	/**
	 * 表示列番号
	 */
	private Integer pdgDispColumn;

	/**
	 * 列内での表示順序
	 */
	private Integer pdgDispOrder;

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
	 * ガジェット名称
	 */
	private String gadgetName;
	
	/**
	 * ガジェット表示ソース
	 */
	private String gadgetSrc;
	
	/**
	 * ガジェット表示タグ
	 */
	private String gadgetTags;
	
	/**
	 * ガジェットからの遷移先ページパス
	 */
	private String gadgetLinkPath;
	
	/**
	 * 横幅
	 */
	private Integer gadgetWidth;
	
	/**
	 * 縦幅
	 */
	private Integer gadgetHeight;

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
	 * @return gadgetCd
	 */
	@Column("gadget_cd")
	public String getGadgetCd() {
		return gadgetCd;
	}

	/**
	 * @param gadgetCd 設定する gadgetCd
	 */
	public void setGadgetCd(String gadgetCd) {
		this.gadgetCd = gadgetCd;
	}

	/**
	 * @return serviceCd
	 */
	@Column("service_cd")
	public String getServiceCd() {
		return serviceCd;
	}

	/**
	 * @param serviceCd 設定する serviceCd
	 */
	public void setServiceCd(String serviceCd) {
		this.serviceCd = serviceCd;
	}

	/**
	 * @return pdgDispColumn
	 */
	@Column("pdg_disp_column")
	public Integer getPdgDispColumn() {
		return pdgDispColumn;
	}

	/**
	 * @param pdgDispColumn 設定する pdgDispColumn
	 */
	public void setPdgDispColumn(Integer pdgDispColumn) {
		this.pdgDispColumn = pdgDispColumn;
	}

	/**
	 * @return pdgDispOrder
	 */
	@Column("pdg_disp_order")
	public Integer getPdgDispOrder() {
		return pdgDispOrder;
	}

	/**
	 * @param pdgDispOrder 設定する pdgDispOrder
	 */
	public void setPdgDispOrder(Integer pdgDispOrder) {
		this.pdgDispOrder = pdgDispOrder;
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
	 * @return gadgetName
	 */
	public String getGadgetName() {
		return gadgetName;
	}

	/**
	 * @param gadgetName 設定する gadgetName
	 */
	public void setGadgetName(String gadgetName) {
		this.gadgetName = gadgetName;
	}

	/**
	 * @return gadgetTags
	 */
	public String getGadgetTags() {
		return gadgetTags;
	}

	/**
	 * @param gadgetTags 設定する gadgetTags
	 */
	public void setGadgetTags(String gadgetTags) {
		this.gadgetTags = gadgetTags;
	}

	/**
	 * @return gadgetSrc
	 */
	@Column("gadget_src")
	public String getGadgetSrc() {
		return gadgetSrc;
	}

	/**
	 * @param gadgetSrc 設定する gadgetSrc
	 */
	public void setGadgetSrc(String gadgetSrc) {
		this.gadgetSrc = gadgetSrc;
	}

	/**
	 * @return gadgetLinkPath
	 */
	public String getGadgetLinkPath() {
		return gadgetLinkPath;
	}

	/**
	 * @param gadgetLinkPath 設定する gadgetLinkPath
	 */
	public void setGadgetLinkPath(String gadgetLinkPath) {
		this.gadgetLinkPath = gadgetLinkPath;
	}

	/**
	 * @return gadgetHeight
	 */
	public Integer getGadgetHeight() {
		return gadgetHeight;
	}

	/**
	 * @param gadgetHeight 設定する gadgetHeight
	 */
	public void setGadgetHeight(Integer gadgetHeight) {
		this.gadgetHeight = gadgetHeight;
	}

	/**
	 * @return gadgetWidth
	 */
	public Integer getGadgetWidth() {
		return gadgetWidth;
	}

	/**
	 * @param gadgetWidth 設定する gadgetWidth
	 */
	public void setGadgetWidth(Integer gadgetWidth) {
		this.gadgetWidth = gadgetWidth;
	}

}
