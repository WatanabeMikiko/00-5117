/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ガジェットマスタTBL　DTO
 * @author ootsubo
 *
 */
@Bean(table="gadget")
public class GadgetDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = 6116452031795804829L;

	/*----------------------------------------------*/
/* DB項目	 									*/
/*----------------------------------------------*/
	/**
	 * ガジェットコード
	 */
	private String gadgetCd;

	/**
	 * サービスコード
	 */
	private String serviceCd;

	/**
	 * ガジェット名称
	 */
	private String gadgetName;

	/**
	 * ガジェットhtmlパス
	 */
	private String gadgetSrcPath;

	/**
	 * ガジェットからの遷移先ページパス
	 */
	private String gadgetLinkPath;

	/**
	 * 備考
	 */
	private String gadgetNote;

	/**
	 * 横幅
	 */
	private Integer gadgetWidth;

	/**
	 * 縦幅
	 */
	private Integer gadgetHeight;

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
/* 表示項目等 									*/
/*----------------------------------------------*/
	/**
	 * 各ユーザにとって、
	 * 対象のガジェットが追加されているかどうかの判断フラグ
	 */
	private boolean add_flg;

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
	 * @return gadgetName
	 */
	@Column("gadget_name")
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
	 * @return gadgetNote
	 */
	@Column("gadget_note")
	public String getGadgetNote() {
		return gadgetNote;
	}

	/**
	 * @param gadgetNote 設定する gadgetNote
	 */
	public void setGadgetNote(String gadgetNote) {
		this.gadgetNote = gadgetNote;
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
	 * @return gadgetSrcPath
	 */
	public String getGadgetSrcPath() {
		return gadgetSrcPath;
	}

	/**
	 * @param gadgetSrcPath 設定する gadgetSrcPath
	 */
	public void setGadgetSrcPath(String gadgetSrcPath) {
		this.gadgetSrcPath = gadgetSrcPath;
	}

	/**
	 * @return add_flg
	 */
	public boolean isAdd_flg() {
		return add_flg;
	}

	/**
	 * @param add_flg 設定する add_flg
	 */
	public void setAdd_flg(boolean add_flg) {
		this.add_flg = add_flg;
	}

	/**
	 * @return gadgetLinkPath
	 */
	@Column("gadget_link_path")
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
	 * @return gadgetWidth
	 */
	@Column("gadget_width")
	public Integer getGadgetWidth() {
		return gadgetWidth;
	}

	/**
	 * @param gadgetWidth 設定する gadgetWidth
	 */
	public void setGadgetWidth(Integer gadgetWidth) {
		this.gadgetWidth = gadgetWidth;
	}

	/**
	 * @return gadgetHeight
	 */
	@Column("gadget_height")
	public Integer getGadgetHeight() {
		return gadgetHeight;
	}

	/**
	 * @param gadgetHeight 設定する gadgetHeight
	 */
	public void setGadgetHeight(Integer gadgetHeight) {
		this.gadgetHeight = gadgetHeight;
	}

}
