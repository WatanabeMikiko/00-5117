/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.io.Serializable;


/**
 * @author h.ikemoto
 *
 */
public class PopUpLoadImgDto implements Serializable  {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1033733115120973251L;

	/**
	 * imgタグにつけられたsrc属性
	 */
	public String imgSrc;

	/**
	 * 物理パス
	 */
	public String imgDeskPath;

	
	
	public String imgPdf;
	
	
	/**
	 * HTMLのimgタグにつけられたid属性
	 */
	public String imgId;

	/**
	 * imgの横位置 
	 */
	public double posX;

	/**
	 * imgの縦位置 
	 */
	public double posY;

	/**
	 * imgの縦幅 
	 */
	public double height;

	/**
	 * imgの横幅 
	 */
	public double width;
	
	/**
	 * imgの縦幅 
	 */
	public double baseHeight;

	/**
	 * imgの横幅 
	 */
	public double baseWidth;	
	
	/**
	 * テキスト文字列
	 */
	public String userComment;
	
	/**
	 * 縦書きフラグ
	 */
	public boolean tateFlg;
	
	/**
	 * imgタグ
	 */
	public String imgTag;
	
	/**
	 * パーツ番号
	 */
	public Integer pptNo;
	
	/**
	 * 重なり順
	 */
	private Integer zIndex;
	
	/**
	 * フォント
	 */
	private String putFont;
	
	/**
	 * 基本画像物理Path
	 */
	public String imgBaseDeskPath;	

	/**
	 * 基本画像物理Path
	 */
	public String imgBaseDeskRatioPath;	
	
	
	public String imgBase;
	
	/**
	 * @return height
	 */
	public double getHeight() {
		return height;
	}

	/**
	 * @param height 設定する height
	 */
	public void setHeight(double height) {
		this.height = height;
	}

	/**
	 * @return height
	 */
	public double getBaseHeight() {
		return baseHeight;
	}

	/**
	 * @param height 設定する height
	 */
	public void setBaseHeight(double baseHeight) {
		this.baseHeight = baseHeight;
	}	
	
	/**
	 * @return imgId
	 */
	public String getImgId() {
		return imgId;
	}

	/**
	 * @param imgId 設定する imgId
	 */
	public void setImgId(String imgId) {
		this.imgId = imgId;
	}

	/**
	 * @return imgSrc
	 */
	public String getImgSrc() {
		return imgSrc;
	}

	/**
	 * @param imgSrc 設定する imgSrc
	 */
	public void setImgSrc(String imgSrc) {
		this.imgSrc = imgSrc;
	}

	/**
	 * @return posX
	 */
	public double getPosX() {
		return posX;
	}

	/**
	 * @param posX 設定する posX
	 */
	public void setPosX(double posX) {
		this.posX = posX;
	}

	/**
	 * @return posY
	 */
	public double getPosY() {
		return posY;
	}

	/**
	 * @param posY 設定する posY
	 */
	public void setPosY(double posY) {
		this.posY = posY;
	}

	/**
	 * @return width
	 */
	public double getWidth() {
		return width;
	}

	/**
	 * @param width 設定する width
	 */
	public void setWidth(double width) {
		this.width = width;
	}

	/**
	 * @return width
	 */
	public double getBaseWidth() {
		return baseWidth;
	}

	/**
	 * @param width 設定する width
	 */
	public void setBaseWidth(double baseWidth) {
		this.baseWidth = baseWidth;
	}	
	
	
	/**
	 * @return imgDeskPath
	 */
	public String getImgDeskPath() {
		return imgDeskPath;
	}

	/**
	 * @param imgDeskPath 設定する imgDeskPath
	 */
	public void setImgDeskPath(String imgDeskPath) {
		this.imgDeskPath = imgDeskPath;
	}

	/**
	 * @return userComment
	 */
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
	 * @return tateFlg
	 */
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
	 * @return imgTag
	 */
	public String getImgTag() {
		return imgTag;
	}

	/**
	 * @param imgTag 設定する imgTag
	 */
	public void setImgTag(String imgTag) {
		this.imgTag = imgTag;
	}

	/**
	 * @return pptNo
	 */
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
	 * @return zIndex
	 */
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
	 * @return putFont
	 */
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
	 * @return imgBaseDeskPath
	 */
	public String getImgBaseDeskPath() {
		return imgBaseDeskPath;
	}

	/**
	 * @param imgBaseDeskPath 設定する imgBaseDeskPath
	 */
	public void setimgBaseDeskPath(String imgBaseDeskPath) {
		this.imgBaseDeskPath = imgBaseDeskPath;
	}

	/**
	 * @return imgBaseDeskRatioPath
	 */
	public String getImgBaseDeskRatioPath() {
		return imgBaseDeskRatioPath;
	}

	/**
	 * @param imgBaseDeskRatioPath 設定する imgBaseDeskRatioPath
	 */
	public void setImgBaseDeskRatioPath(String imgBaseDeskRatioPath) {
		this.imgBaseDeskRatioPath = imgBaseDeskRatioPath;
	}

	/**
	 * @return imgBaseDeskRatioPath
	 */
	public String getImgBase() {
		return imgBase;
	}

	/**
	 * @param imgBaseDeskRatioPath 設定する imgBaseDeskRatioPath
	 */
	public void setImgBase(String imgBase) {
		this.imgBase = imgBase;
	}
	
	/**
	 * @return imgBaseDeskRatioPath
	 */
	public String getImgPdf() {
		return imgPdf;
	}

	/**
	 * @param imgBaseDeskRatioPath 設定する imgBaseDeskRatioPath
	 */
	public void setImgPdf(String imgPdf) {
		this.imgPdf = imgPdf;
	}
	
}
