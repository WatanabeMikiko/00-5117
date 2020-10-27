/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 *
 * ECサイトデザインレイアウト
 *
 * @author h.ikemoto
 *
 */
@Bean(table="ec_site_layout")
public class EcSiteLayoutDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -2877082253768321282L;
	/**
	 *
	 */
	private Integer layoutNo;
	/**
	 *
	 */
	private String layoutTitle;
	/**
	 *
	 */
	private String layoutThumbnailFile;
	/**
	 *
	 */
	private String layoutCssFile;

//以下DB項目以外
	/**
	 * レイアウトの選択
	 */
	private boolean layoutSelectFlg;

	/**
	 * レイアウトのオリジナルcssファイル
	 */
	private String layoutCssFileOrg;

	/**
	 * 店舗がアップロードしたcssファイル
	 */
	private String layoutCssFileTenpo;

	/**
	 * レイアウトcss（ECサイト）
	 */
	private UploadedFile ecSiteLayoutCssFile;

	/**
	 * @return layoutNo
	 */
	@Column("layout_no")
	public Integer getLayoutNo() {
		return layoutNo;
	}

	/**
	 * @param layoutNo セットする layoutNo
	 */
	public void setLayoutNo(Integer layoutNo) {
		this.layoutNo = layoutNo;
	}

	/**
	 * @return layoutTitle
	 */
	@Column("layout_title")
	public String getLayoutTitle() {
		return layoutTitle;
	}

	/**
	 * @param layoutTitle セットする layoutTitle
	 */
	public void setLayoutTitle(String layoutTitle) {
		this.layoutTitle = layoutTitle;
	}

	/**
	 * @return layoutThumbnailFile
	 */
	@Column("layout_thumbnail_file")
	public String getLayoutThumbnailFile() {
		return layoutThumbnailFile;
	}

	/**
	 * @param layoutThumbnailFile セットする layoutThumbnailFile
	 */
	public void setLayoutThumbnailFile(String layoutThumbnailFile) {
		this.layoutThumbnailFile = layoutThumbnailFile;
	}

	/**
	 * @return layoutCssFile
	 */
	@Column("layout_css_file")
	public String getLayoutCssFile() {
		return layoutCssFile;
	}

	/**
	 * @param layoutCssFile セットする layoutCssFile
	 */
	public void setLayoutCssFile(String layoutCssFile) {
		this.layoutCssFile = layoutCssFile;
	}

	/**
	 * @return layoutSelectFlg
	 */
	public boolean isLayoutSelectFlg() {
		return layoutSelectFlg;
	}

	/**
	 * @param layoutSelectFlg セットする layoutSelectFlg
	 */
	public void setLayoutSelectFlg(boolean layoutSelectFlg) {
		this.layoutSelectFlg = layoutSelectFlg;
	}

	/**
	 * @return layoutCssFileOrg
	 */
	public String getLayoutCssFileOrg() {
		return layoutCssFileOrg;
	}

	/**
	 * @param layoutCssFileOrg セットする layoutCssFileOrg
	 */
	public void setLayoutCssFileOrg(String layoutCssFileOrg) {
		this.layoutCssFileOrg = layoutCssFileOrg;
	}

	/**
	 * @return layoutCssFileTenpo
	 */
	public String getLayoutCssFileTenpo() {
		return layoutCssFileTenpo;
	}

	/**
	 * @param layoutCssFileTenpo セットする layoutCssFileTenpo
	 */
	public void setLayoutCssFileTenpo(String layoutCssFileTenpo) {
		this.layoutCssFileTenpo = layoutCssFileTenpo;
	}

	/**
	 * @return ecSiteLayoutCssFile
	 */
	public UploadedFile getEcSiteLayoutCssFile() {
		return ecSiteLayoutCssFile;
	}

	/**
	 * @param ecSiteLayoutCssFile セットする ecSiteLayoutCssFile
	 */
	public void setEcSiteLayoutCssFile(UploadedFile ecSiteLayoutCssFile) {
		this.ecSiteLayoutCssFile = ecSiteLayoutCssFile;
	}

}
