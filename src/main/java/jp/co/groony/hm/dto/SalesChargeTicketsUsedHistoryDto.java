/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 販売済チャージチケット利用済み履歴DTO
 * @author kakuta
 *
 */
@Bean(table="sales_charge_tickets_used_history")
public class SalesChargeTicketsUsedHistoryDto implements Serializable, SalesChargeTicketsHistoryCommonInterface {
	/**
	 * シリアル化バージョンＩＤ
	 */
	private static final long serialVersionUID = 8935425710718952640L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * レシート番号
	 */
	private Integer salesNo;
	/**
	 * 販売済チャージチケット利用済み履歴番号
	 */
	private Integer sctuhNo;
	/**
	 * 販売済チャージチケット店舗コード
	 */
	private Integer sctOfficeCd;
	/**
	 * 販売済チャージチケット端末ID
	 */
	private String sctTermId;
	/**
	 * 販売済チャージチケット番号
	 */
	private Integer salesChargeTicketsNo;
	/**
	 * 会員番号
	 */
	private String kaiinNo;
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 商品名
	 */
	private String goodsName;
	/**
	 * 利用済み金額
	 */
	private Integer usedPrice;
	/**
	 * 処理済フラグ
	 */
	private Boolean processedFlg;
	/**
	 * 返品フラグ
	 */
	private Boolean returnedFlg;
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
	 * @return companyCd
	 */
	@Column("company_cd")
	@Override
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	@Override
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	@Override
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	@Override
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return termId
	 */
	@Column("term_id")
	@Override
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	@Override
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	@Override
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする salesNo
	 */
	@Override
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 * @return sctuhNo
	 */
	public Integer getSctuhNo() {
		return sctuhNo;
	}

	/**
	 * @param sctuhNo セットする sctuhNo
	 */
	public void setSctuhNo(Integer sales_charge_tickets_no) {
		this.sctuhNo = sales_charge_tickets_no;
	}

	/**
	 * @return sctOfficeCd
	 */
	@Column("sct_office_cd")
	@Override
	public Integer getSctOfficeCd() {
		return sctOfficeCd;
	}

	/**
	 * @param sctOfficeCd セットする sctOfficeCd
	 */
	@Override
	public void setSctOfficeCd(Integer sctOfficeCd) {
		this.sctOfficeCd = sctOfficeCd;
	}

	/**
	 * @return sctTermId
	 */
	@Column("sct_term_id")
	@Override
	public String getSctTermId() {
		return sctTermId;
	}

	/**
	 * @param sctTermId セットする sctTermId
	 */
	@Override
	public void setSctTermId(String sctTermId) {
		this.sctTermId = sctTermId;
	}

	/**
	 * @return salesChargeTicketsNo
	 */
	@Column("sales_charge_tickets_no")
	@Override
	public Integer getSalesChargeTicketsNo() {
		return salesChargeTicketsNo;
	}

	/**
	 * @param salesChargeTicketsNo セットする salesChargeTicketsNo
	 */
	@Override
	public void setSalesChargeTicketsNo(Integer salesChargeTicketsNo) {
		this.salesChargeTicketsNo = salesChargeTicketsNo;
	}

	/**
	 * @return kaiinNo
	 */
	@Column("kaiin_no")
	@Override
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	@Override
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

	/**
	 * @return goodsGroup
	 */
	@Column("goods_group")
	@Override
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	@Override
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return goodsId
	 */
	@Column("goods_id")
	@Override
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	@Override
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return goodsName
	 */
	@Column("goods_name")
	@Override
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName セットする goodsName
	 */
	@Override
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return usedPrice
	 */
	@Column("used_price")
	public Integer getUsedPrice() {
		return usedPrice;
	}

	/**
	 * @param usedPrice セットする usedPrice
	 */
	public void setUsedPrice(Integer usedPrice) {
		this.usedPrice = usedPrice;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	@Override
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
	 */
	@Override
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	@Override
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	@Override
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	@Override
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser セットする updUser
	 */
	@Override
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
	 * @return processedFlg
	 */
	@Column("processed_flg")
	@Override
	public Boolean getProcessedFlg() {
		return processedFlg;
	}

	/**
	 * @param processedFlg セットする processedFlg
	 */
	@Override
	public void setProcessedFlg(Boolean processedFlg) {
		this.processedFlg = processedFlg;
	}

	/**
	 * @return returnedFlg
	 */
	@Column("returned_flg")
	public Boolean getReturnedFlg() {
		return returnedFlg;
	}

	/**
	 * @param returnedFlg セットする returnedFlg
	 */
	public void setReturnedFlg(Boolean returnedFlg) {
		this.returnedFlg = returnedFlg;
	}
}
