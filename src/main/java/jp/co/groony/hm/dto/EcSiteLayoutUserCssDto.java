/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ECサイトデザインレイアウトの店舗アップロードcss
 *
 * @author h.ikemoto
 *
 */
@Bean(table="ec_site_layout_user_css")
public class EcSiteLayoutUserCssDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4697615199572279971L;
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
	private Integer layoutNo;
	/**
	 *
	 */
	private String layoutCssFile;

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

}
