/**
 *
 */
package jp.co.groony.hm.web.hmme.hmme001;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.GoodsDto;

import org.seasar.dao.annotation.tiger.Bean;

/**
 *	購入商品DTO
 *
 */
@Bean(table="goods")
public class BuyGoodsDto extends GoodsDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4040986014041988815L;

	/**
	 * 数量
	 */
	private Integer amount;

	/**
	 * 商品備考
	 */
	private List<BuyGoodsOptionDto> noteList = new ArrayList<BuyGoodsOptionDto>();

	/**
	 * 在庫設定有無
	 * true:在庫設定なし（棚卸しされていない商品）
	 */
	private boolean stockFlg;

	/**
	 * 消費税率
	 */
	private Double consumptionTaxRate;

	/**
	 * 消費税対象額
	 */
	private Integer consumptionTaxPrice;

	/**
	 * 消費税額
	 */
	private Integer consumptionTax;

	/**
	 * 税区分
	 */
	private String consumptionTaxKbn;

	/**
	 * @return amount
	 */
	public Integer getAmount() {
		return amount;
	}

	/**
	 * @param amount セットする amount
	 */
	public void setAmount(Integer amount) {
		this.amount = amount;
	}

	/**
	 * @return stockFlg
	 */
	public boolean isStockFlg() {
		return stockFlg;
	}

	/**
	 * @param stockFlg セットする stockFlg
	 */
	public void setStockFlg(boolean stockFlg) {
		this.stockFlg = stockFlg;
	}

	/**
	 * @return notes
	 */
	public String getNotes() {
		String work = "";
		for(BuyGoodsOptionDto m : noteList) {
			work = work + String.format("%s%s\n", m.getTitle(), m.getElement());
		}
		return work;
	}

	/**
	 * @return noteList
	 */
	public List<BuyGoodsOptionDto> getNoteList() {
		return noteList;
	}

	/**
	 * @param noteList セットする noteList
	 */
	public void setNoteList(List<BuyGoodsOptionDto> noteList) {
		this.noteList = noteList;
	}

	/**
	 * @return consumptionTaxRate
	 */
	public Double getConsumptionTaxRate() {
		return consumptionTaxRate;
	}

	/**
	 * @param consumptionTaxRate セットする consumptionTaxRate
	 */
	public void setConsumptionTaxRate(Double consumptionTaxRate) {
		this.consumptionTaxRate = consumptionTaxRate;
	}

	/**
	 * @return consumptionTaxPrice
	 */
	public Integer getConsumptionTaxPrice() {
		return consumptionTaxPrice;
	}

	/**
	 * @param consumptionTaxPrice セットする consumptionTaxPrice
	 */
	public void setConsumptionTaxPrice(Integer consumptionTaxPrice) {
		this.consumptionTaxPrice = consumptionTaxPrice;
	}

	/**
	 * @return consumptionTax
	 */
	public Integer getConsumptionTax() {
		return consumptionTax;
	}

	/**
	 * @param consumptionTax セットする consumptionTax
	 */
	public void setConsumptionTax(Integer consumptionTax) {
		this.consumptionTax = consumptionTax;
	}

	/**
	 * @return consumptionTaxKbn
	 */
	public String getConsumptionTaxKbn() {
		return consumptionTaxKbn;
	}

	/**
	 * @param consumptionTaxKbn セットする consumptionTaxKbn
	 */
	public void setConsumptionTaxKbn(String consumptionTaxKbn) {
		this.consumptionTaxKbn = consumptionTaxKbn;
	}


}
