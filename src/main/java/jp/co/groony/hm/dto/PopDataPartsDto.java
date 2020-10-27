/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author kakuta
 *
 */
@Bean(table="pop_data_parts")
public class PopDataPartsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 28175341240319630L;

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
	private Integer pdtNo;

	/**
	 *
	 */
	private Integer pptNo;

	/**
	 *
	 */
	private String fileName;

	/**
	 *
	 */
	private Double posX;

	/**
	 *
	 */
	private Double posY;

	/**
	 * テキスト文字列
	 */
	private String userComment;

	/**
	 * フォント
	 */
	private String putFont;

	/**
	 * 縦書きフラグ
	 */
	private boolean tateFlg;

	/**
	 *
	 */
	private Integer zIndex;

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

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * キー情報設定
	 */
	public void setPkey(Integer pcNo, Integer pdNo, Integer pdtNo, Integer pptNo){

		this.pcNo = pcNo;
		this.pdNo = pdNo;
		this.pdtNo = pdtNo;
		this.pptNo = pptNo;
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
	 * @return pdtNo
	 */
	@Column("pdt_no")
	public Integer getPdtNo() {
		return pdtNo;
	}

	/**
	 * @param pdtNo 設定する pdtNo
	 */
	public void setPdtNo(Integer pdtNo) {
		this.pdtNo = pdtNo;
	}

	/**
	 * @return pptNo
	 */
	@Column("ppt_no")
	public Integer getPptNo() {
		return pptNo;
	}

	/**
	 * @param pptNo 設定する pptNo
	 */
	public void setPptNo(Integer pptNo) {
		this.pptNo = pptNo;
	}

	/**
	 * @return fileName
	 */
	@Column("file_name")
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName 設定する fileName
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return posX
	 */
	@Column("pos_x")
	public Double getPosX() {
		return posX;
	}

	/**
	 * @param posX 設定する posX
	 */
	public void setPosX(Double posX) {
		this.posX = posX;
	}

	/**
	 * @return posY
	 */
	@Column("pos_y")
	public Double getPosY() {
		return posY;
	}

	/**
	 * @param posY 設定する posY
	 */
	public void setPosY(Double posY) {
		this.posY = posY;
	}

	/**
	 * @return userComment
	 */
	@Column("user_comment")
	public String getUserComment() {
		return userComment;
	}

	/**
	 * @param userComment 設定する userComment
	 */
	public void setUserComment(String userComment) {
		this.userComment = userComment;
	}

	/**
	 * @return putFont
	 */
	@Column("put_font")
	public String getPutFont() {
		return putFont;
	}

	/**
	 * @param putFont 設定する putFont
	 */
	public void setPutFont(String putFont) {
		this.putFont = putFont;
	}

	/**
	 * @return tateFlg
	 */
	@Column("tate_flg")
	public boolean isTateFlg() {
		return tateFlg;
	}

	/**
	 * @param tateFlg 設定する tateFlg
	 */
	public void setTateFlg(boolean tateFlg) {
		this.tateFlg = tateFlg;
	}

	/**
	 * @return zIndex
	 */
	@Column("z_index")
	public Integer getZIndex() {
		return zIndex;
	}

	/**
	 * @param index 設定する zIndex
	 */
	public void setZIndex(Integer index) {
		zIndex = index;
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
}
