package jp.co.groony.hm.dto;

import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="goods_option")
public class GoodsOptionDto {

	private Integer companyCd;
	private String gdsoptGoodsId;
	private Integer gdsoptIndex;
	private String gdsoptTitleType;
	private String gdsoptTitle;
	private String gdsoptTitleElement01;
	private String gdsoptTitleElement02;
	private String gdsoptTitleElement03;
	private String gdsoptTitleElement04;
	private String gdsoptTitleElement05;
	private String gdsoptTitleElement06;
	private String gdsoptTitleElement07;
	private String gdsoptTitleElement08;
	private String gdsoptTitleElement09;
	private String gdsoptTitleElement10;
	public String gdsoptType;
	public List<FormListDto> gdsoptTypeItems;

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("gdsopt_goods_id")
	public String getGdsoptGoodsId() {
		return gdsoptGoodsId;
	}

	public void setGdsoptGoodsId(String gdsoptGoodsId) {
		this.gdsoptGoodsId = gdsoptGoodsId;
	}

	@Column("gdsopt_index")
	public Integer getGdsoptIndex() {
		return gdsoptIndex;
	}

	public void setGdsoptIndex(Integer gdsoptIndex) {
		this.gdsoptIndex = gdsoptIndex;
	}

	@Column("gdsopt_title_type")
	public String getGdsoptTitleType() {
		return gdsoptTitleType;
	}

	public void setGdsoptTitleType(String gdsoptTitleType) {
		this.gdsoptTitleType = gdsoptTitleType;
	}

	@Column("gdsopt_title")
	public String getGdsoptTitle() {
		return gdsoptTitle;
	}

	public void setGdsoptTitle(String gdsoptTitle) {
		this.gdsoptTitle = gdsoptTitle;
	}

	@Column("gdsopt_title_element01")
	public String getGdsoptTitleElement01() {
		return gdsoptTitleElement01;
	}

	public void setGdsoptTitleElement01(String gdsoptTitleElement01) {
		this.gdsoptTitleElement01 = gdsoptTitleElement01;
	}

	@Column("gdsopt_title_element02")
	public String getGdsoptTitleElement02() {
		return gdsoptTitleElement02;
	}

	public void setGdsoptTitleElement02(String gdsoptTitleElement02) {
		this.gdsoptTitleElement02 = gdsoptTitleElement02;
	}

	@Column("gdsopt_title_element03")
	public String getGdsoptTitleElement03() {
		return gdsoptTitleElement03;
	}

	public void setGdsoptTitleElement03(String gdsoptTitleElement03) {
		this.gdsoptTitleElement03 = gdsoptTitleElement03;
	}

	@Column("gdsopt_title_element04")
	public String getGdsoptTitleElement04() {
		return gdsoptTitleElement04;
	}

	public void setGdsoptTitleElement04(String gdsoptTitleElement04) {
		this.gdsoptTitleElement04 = gdsoptTitleElement04;
	}

	@Column("gdsopt_title_element05")
	public String getGdsoptTitleElement05() {
		return gdsoptTitleElement05;
	}

	public void setGdsoptTitleElement05(String gdsoptTitleElement05) {
		this.gdsoptTitleElement05 = gdsoptTitleElement05;
	}

	@Column("gdsopt_title_element06")
	public String getGdsoptTitleElement06() {
		return gdsoptTitleElement06;
	}

	public void setGdsoptTitleElement06(String gdsoptTitleElement06) {
		this.gdsoptTitleElement06 = gdsoptTitleElement06;
	}

	@Column("gdsopt_title_element07")
	public String getGdsoptTitleElement07() {
		return gdsoptTitleElement07;
	}

	public void setGdsoptTitleElement07(String gdsoptTitleElement07) {
		this.gdsoptTitleElement07 = gdsoptTitleElement07;
	}

	@Column("gdsopt_title_element08")
	public String getGdsoptTitleElement08() {
		return gdsoptTitleElement08;
	}

	public void setGdsoptTitleElement08(String gdsoptTitleElement08) {
		this.gdsoptTitleElement08 = gdsoptTitleElement08;
	}

	/**
	 * @return gdsoptType
	 */
	public String getGdsoptType() {
		return gdsoptType;
	}

	/**
	 * @param gdsoptType セットする gdsoptType
	 */
	public void setGdsoptType(String gdsoptType) {
		this.gdsoptType = gdsoptType;
	}

	@Column("gdsopt_title_element09")
	public String getGdsoptTitleElement09() {
		return gdsoptTitleElement09;
	}

	public void setGdsoptTitleElement09(String gdsoptTitleElement09) {
		this.gdsoptTitleElement09 = gdsoptTitleElement09;
	}

	@Column("gdsopt_title_element10")
	public String getGdsoptTitleElement10() {
		return gdsoptTitleElement10;
	}

	public void setGdsoptTitleElement10(String gdsoptTitleElement10) {
		this.gdsoptTitleElement10 = gdsoptTitleElement10;
	}

	/**
	 * @return gdsoptTypeItems
	 */
	public List<FormListDto> getGdsoptTypeItems() {
		return gdsoptTypeItems;
	}

	/**
	 * @param gdsoptTypeItems セットする gdsoptTypeItems
	 */
	public void setGdsoptTypeItems(List<FormListDto> gdsoptTypeItems) {
		this.gdsoptTypeItems = gdsoptTypeItems;
	}

}
