/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.hm.dto.GoodsGroupDto;

/**
 * 商品グループ 拡張DTO
 * @author shirokawa
 *
 */
public class GoodsGroupExpDto extends GoodsGroupDto implements Serializable  {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8860965909234583535L;

	/**
	 * 日付
	 */
	private Timestamp ggeOpenDate;

	/**
	 * 時間帯
	 */
	private Timestamp ggeTimely;

	/**
	 * 消費者種別
	 */
	private String ggeConsumerKbn;

	/**
	 * 売上
	 */
	private Integer ggeSalTotal;

	// 2018/7/13 追加
	/*
	 * 売上数量
	 */
	private Integer ggeSalAmountTotal;

	/**
	 * チャージチケット利用
	 */
	private Long goodsGroupChargeTicketsUsed;

	/**
	 * @return ggeConsumerKbn
	 */
	public String getGgeConsumerKbn() {
		return ggeConsumerKbn;
	}

	/**
	 * @param ggeConsumerKbn 設定する ggeConsumerKbn
	 */
	public void setGgeConsumerKbn(String ggeConsumerKbn) {
		this.ggeConsumerKbn = ggeConsumerKbn;
	}

	/**
	 * @return ggeTimely
	 */
	public Timestamp getGgeTimely() {
		return ggeTimely;
	}

	/**
	 * @param ggeTimely 設定する ggeTimely
	 */
	public void setGgeTimely(Timestamp ggeTimely) {
		this.ggeTimely = ggeTimely;
	}

	/**
	 * @return ggeOpenDate
	 */
	public Timestamp getGgeOpenDate() {
		return ggeOpenDate;
	}

	/**
	 * @param ggeOpenDate 設定する ggeOpenDate
	 */
	public void setGgeOpenDate(Timestamp ggeOpenDate) {
		this.ggeOpenDate = ggeOpenDate;
	}

	/**
	 * @return ggeSalTotal
	 */
	public Integer getGgeSalTotal() {
		return ggeSalTotal;
	}

	/**
	 * @param ggeSalTotal 設定する ggeSalTotal
	 */
	public void setGgeSalTotal(Integer ggeSalTotal) {
		this.ggeSalTotal = ggeSalTotal;
	}

	// 2018/7/13 追加(start)
	/**
	 * @return ggeSalAmountTotal
	 */
	public Integer getGgeSalAmountTotal() {
		return ggeSalAmountTotal;
	}

	/**
	 * @param ggeSalAmountTotal 設定する ggeSalAmountTotal
	 */
	public void setGgeSalAmountTotal(Integer ggeSalAmountTotal) {
		this.ggeSalAmountTotal = ggeSalAmountTotal;
	}
	// 2018/7/13 追加(end)

	/**
	 * @return goodsGroupChargeTicketsUsed
	 */
	public Long getGoodsGroupChargeTicketsUsed() {
		return goodsGroupChargeTicketsUsed;
	}

	/**
	 * @param goodsGroupChargeTicketsUsed セットする goodsGroupChargeTicketsUsed
	 */
	public void setGoodsGroupChargeTicketsUsed(Long goodsGroupChargeTicketsUsed) {
		this.goodsGroupChargeTicketsUsed = goodsGroupChargeTicketsUsed;
	}

}