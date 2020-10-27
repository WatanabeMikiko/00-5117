/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 新商品金額DTO
 * @author kakuta
 *
 */
@Bean(table="goods_goods_price_new")
public class GoodsGoodsPriceNewDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3075660867854199264L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 新商品金額(税込)
	 */
	private Integer goodsPriceNew;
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
	 * 新商品個別消費税コード
	 */
	private Integer goodsTaxCdNew;
	/**
	 * 新商品原価
	 */
	private Integer goodsCostNew;
	/**
	 * 工程詳細金額分配率DTOリスト
	 */
	private List<ProcessDetailsMoneyDivisionNewDto> processDetailsMoneyDivisionNewItems;
	/**
	 * 新コースチケット利用額DTOリスト
	 */
	private List<CourseTicketsAvailablePriceNewDto> courseTicketsAvailablePriceNewItems;

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/

	/**
	 * 商品区分
	 */
	private String salesKbn;

	/**
	 * 商品区分名
	 */
	private String salesKbnName;

	/**
	 * チケット（回数券）区分
	 */
	private String ticketKbn;

	/**
	 * 商品名
	 */
	private String goodsName;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;

	/**
	 * 店舗名
	 */
	private String officeName;

	/**
	 * 商品金額フラグ（0：一括、1：店舗ごと）
	 */
	private String goodsPriceFlg;

	/**
	 * 旧商品金額(税込)
	 */
	private Integer goodsPriceOld;

	/**
	 * 旧商品個別消費税コード
	 */
	private Integer goodsTaxCdOld;

	/**
	 * 旧商品個別消費税コード表示名
	 */
	private String goodsTaxCdOldDispName;

	/**
	 * 旧商品原価
	 */
	private Integer goodsCostOld;

	/**
	 * 商品テーブルフラグ
	 */
	private boolean goodsTableFlag;

	/**
	 * 商品明細テーブルフラグ
	 */
	private boolean goodsDetailsTableFlag;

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
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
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
	 * @return goodsPriceNew
	 */
	@Column("goods_price_new")
	public Integer getGoodsPriceNew() {
		return goodsPriceNew;
	}

	/**
	 * @param goodsPriceNew セットする goodsPriceNew
	 */
	public void setGoodsPriceNew(Integer goodsPriceNew) {
		this.goodsPriceNew = goodsPriceNew;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @param processDetailsMoneyDivisionNewItems セットする processDetailsMoneyDivisionNewList
	 */
	public void setProcessDetailsMoneyDivisionNewItems(
			List<ProcessDetailsMoneyDivisionNewDto> processDetailsMoneyDivisionNewItems) {
		this.processDetailsMoneyDivisionNewItems = processDetailsMoneyDivisionNewItems;
	}

	/**
	 * @return processDetailsMoneyDivisionNewList
	 */
	public List<ProcessDetailsMoneyDivisionNewDto> getProcessDetailsMoneyDivisionNewItems() {
		return processDetailsMoneyDivisionNewItems;
	}

	/**
	 * @param courseTicketsAvailablePriceNewItems セットする courseTicketsAvailablePriceNewList
	 */
	public void setCourseTicketsAvailablePriceNewItems(
			List<CourseTicketsAvailablePriceNewDto> courseTicketsAvailablePriceNewItems) {
		this.courseTicketsAvailablePriceNewItems = courseTicketsAvailablePriceNewItems;
	}

	/**
	 * @return courseTicketsAvailablePriceNewList
	 */
	public List<CourseTicketsAvailablePriceNewDto> getCourseTicketsAvailablePriceNewItems() {
		return courseTicketsAvailablePriceNewItems;
	}

	/**
	 * @param gdsSalesKbn セットする gdsSalesKbn
	 */
	public void setSalesKbn(String salesKbn) {
		this.salesKbn = salesKbn;
	}

	/**
	 * @return gdsSalesKbn
	 */
	public String getSalesKbn() {
		return salesKbn;
	}

	/**
	 * @param gdsSalesKbnName セットする gdsSalesKbnName
	 */
	public void setSalesKbnName(String salesKbnName) {
		this.salesKbnName = salesKbnName;
	}

	/**
	 * @return gdsSalesKbnName
	 */
	public String getSalesKbnName() {
		return salesKbnName;
	}

	/**
	 * @param gdsGoodsName セットする gdsGoodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return gdsGoodsName
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return gdsGoodsGroup
	 */
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroupName セットする goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return goodsGroupName
	 */
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param officeName セットする officeName
	 */
	public void setOfName(String officeName) {
		this.officeName = officeName;
	}

	/**
	 * @return officeName
	 */
	public String getOfficeName() {
		return officeName;
	}

	/**
	 * @param goodsPriceOld セットする goodsPriceOld
	 */
	public void setGoodsPriceOld(Integer goodsPriceOld) {
		this.goodsPriceOld = goodsPriceOld;
	}

	/**
	 * @return goodsPriceOld
	 */
	public Integer getGoodsPriceOld() {
		return goodsPriceOld;
	}

	/**
	 * @param ticketKbn セットする ticketKbn
	 */
	public void setTicketKbn(String ticketKbn) {
		this.ticketKbn = ticketKbn;
	}

	/**
	 * @return ticketKbn
	 */
	public String getTicketKbn() {
		return ticketKbn;
	}

	/**
	 * @param goodsPriceFlg セットする goodsPriceFlg
	 */
	public void setGoodsPriceFlg(String goodsPriceFlg) {
		this.goodsPriceFlg = goodsPriceFlg;
	}

	/**
	 * @return goodsPriceFlg
	 */
	public String getGoodsPriceFlg() {
		return goodsPriceFlg;
	}

	/**
	 * @return goodsTaxCdNew
	 */
	@Column("goods_tax_cd_new")
	public Integer getGoodsTaxCdNew() {
		return goodsTaxCdNew;
	}

	/**
	 * @param goodsTaxCdNew セットする goodsTaxCdNew
	 */
	public void setGoodsTaxCdNew(Integer goodsTaxCdNew) {
		this.goodsTaxCdNew = goodsTaxCdNew;
	}

	/**
	 * @return goodsCostNew
	 */
	@Column("goods_cost_new")
	public Integer getGoodsCostNew() {
		return goodsCostNew;
	}

	/**
	 * @param goodsCostNew セットする goodsCostNew
	 */
	public void setGoodsCostNew(Integer goodsCostNew) {
		this.goodsCostNew = goodsCostNew;
	}

	/**
	 * @return goodsTaxCdOld
	 */
	public Integer getGoodsTaxCdOld() {
		return goodsTaxCdOld;
	}

	/**
	 * @param goodsTaxCdOld セットする goodsTaxCdOld
	 */
	public void setGoodsTaxCdOld(Integer goodsTaxCdOld) {
		this.goodsTaxCdOld = goodsTaxCdOld;
	}

	/**
	 * @return goodsTaxCdOldDispName
	 */
	public String getGoodsTaxCdOldDispName() {
		return goodsTaxCdOldDispName;
	}

	/**
	 * @param goodsTaxCdOldDispName セットする goodsTaxCdOldDispName
	 */
	public void setGoodsTaxCdOldDispName(String goodsTaxCdOldDispName) {
		this.goodsTaxCdOldDispName = goodsTaxCdOldDispName;
	}

	/**
	 * @return goodsCostOld
	 */
	public Integer getGoodsCostOld() {
		return goodsCostOld;
	}

	/**
	 * @param goodsCostOld セットする goodsCostOld
	 */
	public void setGoodsCostOld(Integer goodsCostOld) {
		this.goodsCostOld = goodsCostOld;
	}

	/**
	 * @return goodsTableFlag
	 */
	public boolean isGoodsTableFlag() {
		return goodsTableFlag;
	}

	/**
	 * @param goodsTableFlag セットする goodsTableFlag
	 */
	public void setGoodsTableFlag(boolean goodsTableFlag) {
		this.goodsTableFlag = goodsTableFlag;
	}

	/**
	 * @return goodsDetailsTableFlag
	 */
	public boolean isGoodsDetailsTableFlag() {
		return goodsDetailsTableFlag;
	}

	/**
	 * @param goodsDetailsTableFlag セットする goodsDetailsTableFlag
	 */
	public void setGoodsDetailsTableFlag(boolean goodsDetailsTableFlag) {
		this.goodsDetailsTableFlag = goodsDetailsTableFlag;
	}
}
