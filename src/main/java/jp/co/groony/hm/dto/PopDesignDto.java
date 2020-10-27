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
@Bean(table="pop_design")
public class PopDesignDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8152009343705595056L;

	/**
	 *
	 */
	private Integer pcNo;

	/**
	 *
	 */
	private Integer pdNo;

	/**
	 *
	 */
	private String pdName;

	/**
	 *
	 */
	private String pdImage;

	/**
	 *
	 */
	private boolean pdTateFlg;

	/**
	 *
	 */
	private String imageUrl;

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
	private Double pdSizeX;

	/**
	 *
	 */
	private Double pdSizeY;

	/**
	 *
	 */
	private Double pdDispRate;

	/**
	 *
	 */
	private Integer pdDispOrder;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;

	/**
	 * カテゴリ名
	 */
	private String pcName;


	/**
	 * @return pcName
	 */
	public String getPcName() {
		return pcName;
	}

	/**
	 * @param pcName セットする pcName
	 */
	public void setPcName(String pcName) {
		this.pcName = pcName;
	}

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
	 * @return pcNo
	 */
	@Column("pc_no")
	public Integer getPcNo() {
		return pcNo;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg セットする delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @param pcNo 設定する pcNo
	 */
	public void setPcNo(Integer pcNo) {
		this.pcNo = pcNo;
	}

	/**
	 * @return pdNo
	 */
	@Column("pd_no")
	public Integer getPdNo() {
		return pdNo;
	}

	/**
	 * @param pdNo 設定する pdNo
	 */
	public void setPdNo(Integer pdNo) {
		this.pdNo = pdNo;
	}

	/**
	 * @return pdName
	 */
	@Column("pd_name")
	public String getPdName() {
		return pdName;
	}

	/**
	 * @param pdName 設定する pdName
	 */
	public void setPdName(String pdName) {
		this.pdName = pdName;
	}

	/**
	 * @return pdImage
	 */
	@Column("pd_image")
	public String getPdImage() {
		return pdImage;
	}

	/**
	 * @param pdImage 設定する pdImage
	 */
	public void setPdImage(String pdImage) {
		this.pdImage = pdImage;
	}

	/**
	 * @return pdTateFlg
	 */
	@Column("pd_tate_flg")
	public boolean isPdTateFlg() {
		return pdTateFlg;
	}

	/**
	 * @param pdTateFlg 設定する pdTateFlg
	 */
	public void setPdTateFlg(boolean pdTateFlg) {
		this.pdTateFlg = pdTateFlg;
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}


	/**
	 * @return pdSizeX
	 */
	@Column("pd_size_x")
	public Double getPdSizeX() {
		return pdSizeX;
	}

	/**
	 * @param pdSizeX 設定する pdSizeX
	 */
	public void setPdSizeX(Double pdSizeX) {
		this.pdSizeX = pdSizeX;
	}

	/**
	 * @return pdSizeY
	 */
	@Column("pd_size_y")
	public Double getPdSizeY() {
		return pdSizeY;
	}

	/**
	 * @param pdSizeY 設定する pdSizeY
	 */
	public void setPdSizeY(Double pdSizeY) {
		this.pdSizeY = pdSizeY;
	}

	/**
	 * @return pdDispRate
	 */
	@Column("pd_disp_rate")
	public Double getPdDispRate() {
		return pdDispRate;
	}

	/**
	 * @param pdDispRate 設定する pdDispRate
	 */
	public void setPdDispRate(Double pdDispRate) {
		this.pdDispRate = pdDispRate;
	}

	/**
	 * @return pdDispOrder
	 */
	@Column("pd_disp_order")
	public Integer getPdDispOrder() {
		return pdDispOrder;
	}

	/**
	 * @param pdDispOrder 設定する pdDispOrder
	 */
	public void setPdDispOrder(Integer pdDispOrder) {
		this.pdDispOrder = pdDispOrder;
	}

	/**
	 * @return imageUrl
	 */
	public String getImageUrl() {
		return imageUrl;
	}

	/**
	 * @param imageUrl 設定する imageUrl
	 */
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

}
