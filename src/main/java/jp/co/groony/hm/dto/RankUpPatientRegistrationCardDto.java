package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * ランクアップ診察券DTO
 * @author shirokawa
 */
@Bean(table="rank_up_patient_registration_card")
public class RankUpPatientRegistrationCardDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -690510393382675446L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ランクアップ診察券NO
	 */
	private Integer ruprcNo;

	/**
	 * ランクアップ診察券優先順位
	 */
	private Integer ruprcPriority;

	/**
	 * 店舗グループNO
	 */
	private Integer tenpoGroupNo;

	/**
	 * ランクアップ診察券画像絶対URL
	 */
	private String ruprcImgUrl;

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

	/**
	 * ofName
	 */
	private String ofName;
	/**
	 * editFlag
	 */
	private boolean editFlag;
	/**
	 * goodsName
	 */
	private String goodsName;
	/**
	 * ruprcImage
	 */
	private UploadedFile ruprcImage;
	/**
	 * ruprcImgDisp
	 */
	private boolean ruprcImgDisp;
	/**
	 * tenpoGroupNameDisp
	 */
	private String tenpoGroupNameDisp;
	/**
	 * goodsList
	 */
	private List<GoodsDto> goodsList;

	/**
	 * tenpoGroupBackUp
	 */
	private Integer tenpoGroupBackUp;

	/**
	 * priorityBackup
	 */
	private Integer priorityBackup;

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
	 * @return ruprcNo
	 */
	@Column("ruprc_no")
	public Integer getRuprcNo() {
		return ruprcNo;
	}

	/**
	 * @param ruprcNo セットする ruprcNo
	 */
	public void setRuprcNo(Integer ruprcNo) {
		this.ruprcNo = ruprcNo;
	}

	/**
	 * @return ruprcPriority
	 */
	@Column("ruprc_priority")
	public Integer getRuprcPriority() {
		return ruprcPriority;
	}

	/**
	 * @param ruprcPriority セットする ruprcPriority
	 */
	public void setRuprcPriority(Integer ruprcPriority) {
		this.ruprcPriority = ruprcPriority;
	}

	/**
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @param tenpoGroupNo セットする tenpoGroupNo
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @return ruprcImgUrl
	 */
	@Column("ruprc_img_url")
	public String getRuprcImgUrl() {
		return ruprcImgUrl;
	}

	/**
	 * @param ruprcImgUrl セットする ruprcImgUrl
	 */
	public void setRuprcImgUrl(String ruprcImgUrl) {
		this.ruprcImgUrl = ruprcImgUrl;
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * ofName
	 * @return
	 */
	@Column("of_name")
	public String getOfName() {
		return ofName;
	}

	/**
	 *
	 * @param ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * editFlag
	 * @return
	 */
	public boolean isEditFlag() {
		return editFlag;
	}

	/**
	 *
	 * @param editFlag
	 */
	public void setEditFlag(boolean editFlag) {
		this.editFlag = editFlag;
	}

	/**
	 * goodsName
	 * @return
	 */
	@Column("gds_goods_name")
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 *
	 * @param goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * ruprcImage
	 * @return
	 */
	public UploadedFile getRuprcImage() {
		return ruprcImage;
	}

	/**
	 *
	 * @param ruprcImage
	 */
	public void setRuprcImage(UploadedFile ruprcImage) {
		this.ruprcImage = ruprcImage;
	}

	/**
	 * ruprcImgDisp
	 * @return
	 */
	public boolean isRuprcImgDisp() {
		return ruprcImgDisp;
	}

	/**
	 *
	 * @param ruprcImgDisp
	 */
	public void setRuprcImgDisp(boolean ruprcImgDisp) {
		this.ruprcImgDisp = ruprcImgDisp;
	}

	/**
	 * tenpoGroupNameDisp
	 * @return
	 */
	@Column("tenpo_group_name_disp")
	public String getTenpoGroupNameDisp() {
		return tenpoGroupNameDisp;
	}

	/**
	 *
	 * @param tenpoGroupNameDisp
	 */
	public void setTenpoGroupNameDisp(String tenpoGroupNameDisp) {
		this.tenpoGroupNameDisp = tenpoGroupNameDisp;
	}

	/**
	 * goodsList
	 * @return
	 */
	@Column("goods_list")
	public List<GoodsDto> getGoodsList() {
		return goodsList;
	}

	/**
	 *
	 * @param goodsList
	 */
	public void setGoodsList(List<GoodsDto> goodsList) {
		this.goodsList = goodsList;
	}

	/**
	 *
	 * @return
	 */
	public Integer getTenpoGroupBackUp() {
		return tenpoGroupBackUp;
	}

	/**
	 *
	 * @param tenpoGroupBackUp
	 */
	public void setTenpoGroupBackUp(Integer tenpoGroupBackUp) {
		this.tenpoGroupBackUp = tenpoGroupBackUp;
	}

	/**
	 *
	 * @return
	 */
	@Column("priorityBackup")
	public Integer getPriorityBackup() {
		return priorityBackup;
	}

	/**
	 *
	 * @param priorityBackup
	 */
	public void setPriorityBackup(Integer priorityBackup) {
		this.priorityBackup = priorityBackup;
	}

}
