/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 基本カルテ画像DTO
 */
@Bean(table = "beauty_default_images")
public class BeautyDefaultImagesDto implements Serializable {

	/**
	 * 会社コード
	 */
	public Integer companyCd;

	/**
	 * 店舗コード
	 */
	public Integer officeCd;

	/**
	 * 画像番号
	 */
	private Integer imageSeq;

	/**
	 * 画像名称
	 */
	private String imageName;

	/**
	 * ファイル名
	 */
	private String fileName;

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
	private Timestamp updDate;

////////////////////////////////////////////////////
////////////////////////////////////////////////////

/**
* カルテ画像ファイル（一覧）
*/
public UploadedFile psmReceiptImageFile;

/**
* カルテ画像ファイル名（一覧）
*/
public String psmReceiptImageFileName;

/**
* カルテ画像ファイルの伸縮率（一覧）
*/
public Integer psmReceiptImageRate;

/**
* カルテ画像 元ファイル名（一覧）
*/
public String orgImageFileName;

/**
* カルテ画像 アップロードフラグ（一覧）
*/
public boolean uplImageFileFlg;

////////////////////////////////////////////////////
////////////////////////////////////////////////////



	/**
	 * 会社コードを取得します。
	 * @return 会社コード
	 */
	public Integer getCompanyCd() {
	    return companyCd;
	}

	/**
	 * 会社コードを設定します。
	 * @param companyCd 会社コード
	 */
	public void setCompanyCd(Integer companyCd) {
	    this.companyCd = companyCd;
	}

	/**
	 * 店舗コードを取得します。
	 * @return 店舗コード
	 */
	public Integer getOfficeCd() {
	    return officeCd;
	}

	/**
	 * 店舗コードを設定します。
	 * @param officeCd 店舗コード
	 */
	public void setOfficeCd(Integer officeCd) {
	    this.officeCd = officeCd;
	}

	/**
	 * 画像番号を取得します。
	 * @return 画像番号
	 */
	public Integer getImageSeq() {
	    return imageSeq;
	}

	/**
	 * 画像番号を設定します。
	 * @param imageSeq 画像番号
	 */
	public void setImageSeq(Integer imageSeq) {
	    this.imageSeq = imageSeq;
	}

	/**
	 * 画像名称を取得します。
	 * @return 画像名称
	 */
	public String getImageName() {
	    return imageName;
	}

	/**
	 * 画像名称を設定します。
	 * @param imageName 画像名称
	 */
	public void setImageName(String imageName) {
	    this.imageName = imageName;
	}

	/**
	 * ファイル名を取得します。
	 * @return ファイル名
	 */
	public String getFileName() {
	    return fileName;
	}

	/**
	 * ファイル名を設定します。
	 * @param fileName ファイル名
	 */
	public void setFileName(String fileName) {
	    this.fileName = fileName;
	}

	/**
	 * 登録ユーザを取得します。
	 * @return 登録ユーザ
	 */
	public String getRegUser() {
	    return regUser;
	}

	/**
	 * 登録ユーザを設定します。
	 * @param regUser 登録ユーザ
	 */
	public void setRegUser(String regUser) {
	    this.regUser = regUser;
	}

	/**
	 * 登録日付を取得します。
	 * @return 登録日付
	 */
	public Timestamp getRegDate() {
	    return regDate;
	}

	/**
	 * 登録日付を設定します。
	 * @param regDate 登録日付
	 */
	public void setRegDate(Timestamp regDate) {
	    this.regDate = regDate;
	}

	/**
	 * 更新ユーザを取得します。
	 * @return 更新ユーザ
	 */
	public String getUpdUser() {
	    return updUser;
	}

	/**
	 * 更新ユーザを設定します。
	 * @param updUser 更新ユーザ
	 */
	public void setUpdUser(String updUser) {
	    this.updUser = updUser;
	}

	/**
	 * 更新日付を取得します。
	 * @return 更新日付
	 */
	public Timestamp getUpdDate() {
	    return updDate;
	}

	/**
	 * 更新日付を設定します。
	 * @param updDate 更新日付
	 */
	public void setUpdDate(Timestamp updDate) {
	    this.updDate = updDate;
	}

	/**
	 * カルテ画像ファイル（一覧）を取得します。
	 * @return カルテ画像ファイル（一覧）
	 */
	public UploadedFile getPsmReceiptImageFile() {
	    return psmReceiptImageFile;
	}

	/**
	 * カルテ画像ファイル（一覧）を設定します。
	 * @param psmReceiptImageFile カルテ画像ファイル（一覧）
	 */
	public void setPsmReceiptImageFile(UploadedFile psmReceiptImageFile) {
	    this.psmReceiptImageFile = psmReceiptImageFile;
	}

	/**
	 * カルテ画像ファイル名（一覧）を取得します。
	 * @return カルテ画像ファイル名（一覧）
	 */
	public String getPsmReceiptImageFileName() {
	    return psmReceiptImageFileName;
	}

	/**
	 * カルテ画像ファイル名（一覧）を設定します。
	 * @param psmReceiptImageFileName カルテ画像ファイル名（一覧）
	 */
	public void setPsmReceiptImageFileName(String psmReceiptImageFileName) {
	    this.psmReceiptImageFileName = psmReceiptImageFileName;
	}

	/**
	 * カルテ画像ファイルの伸縮率（一覧）を取得します。
	 * @return カルテ画像ファイルの伸縮率（一覧）
	 */
	public Integer getPsmReceiptImageRate() {
	    return psmReceiptImageRate;
	}

	/**
	 * カルテ画像ファイルの伸縮率（一覧）を設定します。
	 * @param psmReceiptImageRate カルテ画像ファイルの伸縮率（一覧）
	 */
	public void setPsmReceiptImageRate(Integer psmReceiptImageRate) {
	    this.psmReceiptImageRate = psmReceiptImageRate;
	}

	/**
	 * カルテ画像 元ファイル名（一覧）を取得します。
	 * @return カルテ画像 元ファイル名（一覧）
	 */
	public String getOrgImageFileName() {
	    return orgImageFileName;
	}

	/**
	 * カルテ画像 元ファイル名（一覧）を設定します。
	 * @param orgImageFileName カルテ画像 元ファイル名（一覧）
	 */
	public void setOrgImageFileName(String orgImageFileName) {
	    this.orgImageFileName = orgImageFileName;
	}

	/**
	 * カルテ画像 アップロードフラグ（一覧）を取得します。
	 * @return カルテ画像 アップロードフラグ（一覧）
	 */
	public boolean isUplImageFileFlg() {
	    return uplImageFileFlg;
	}

	/**
	 * カルテ画像 アップロードフラグ（一覧）を設定します。
	 * @param uplImageFileFlg カルテ画像 アップロードフラグ（一覧）
	 */
	public void setUplImageFileFlg(boolean uplImageFileFlg) {
	    this.uplImageFileFlg = uplImageFileFlg;
	}

}
