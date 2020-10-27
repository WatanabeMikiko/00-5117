/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="kokyaku_group_goods_amount")
public class KokyakuGroupGoodsAmountDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -5199757834971750410L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer kokyakuGroupCode;
	/**
	 *
	 */
	private String kgaGoodsId;
	/**
	 *
	 */
	private Integer kgaGoodsPrice;

	/**
	 * 送料無料フラグ
	 */
	private boolean kgaPostageFreeFlg;


	/**
	 * 顧客グループ名
	 */
	private String kokyakuGroupName;

	/**
	 * 選択
	 */
	private boolean selected;

	/**
	 * 選択されて、金額が未入力
	 */
	private boolean errSelectedAmountNull;

	/**
	 * クローン
	 */
	public KokyakuGroupGoodsAmountDto clone() {

		KokyakuGroupGoodsAmountDto dto = new KokyakuGroupGoodsAmountDto();

		dto.setCompanyCd(this.companyCd);
		dto.setKokyakuGroupCode(this.kokyakuGroupCode);
		dto.setKgaGoodsId(this.kgaGoodsId);
		dto.setKgaGoodsPrice(this.kgaGoodsPrice);
		dto.setKokyakuGroupName(this.kokyakuGroupName);
		dto.setKgaPostageFreeFlg(this.kgaPostageFreeFlg);

		return dto;
	}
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
	 * @return kokyakuGroupCode
	 */
	@Column("kokyaku_group_code")
	public Integer getKokyakuGroupCode() {
		return kokyakuGroupCode;
	}

	/**
	 * @param kokyakuGroupCode セットする kokyakuGroupCode
	 */
	public void setKokyakuGroupCode(Integer kokyakuGroupCode) {
		this.kokyakuGroupCode = kokyakuGroupCode;
	}

	/**
	 * @return kgaGoodsId
	 */
	@Column("kga_goods_id")
	public String getKgaGoodsId() {
		return kgaGoodsId;
	}

	/**
	 * @param kgaGoodsId セットする kgaGoodsId
	 */
	public void setKgaGoodsId(String kgaGoodsId) {
		this.kgaGoodsId = kgaGoodsId;
	}

	/**
	 * @return kgaGoodsPrice
	 */
	@Column("kga_goods_price")
	public Integer getKgaGoodsPrice() {
		return kgaGoodsPrice;
	}

	/**
	 * @param kgaGoodsPrice セットする kgaGoodsPrice
	 */
	public void setKgaGoodsPrice(Integer kgaGoodsPrice) {
		this.kgaGoodsPrice = kgaGoodsPrice;
	}
	/**
	 * @return kokyakuGroupName
	 */
	public String getKokyakuGroupName() {
		return kokyakuGroupName;
	}
	/**
	 * @param kokyakuGroupName セットする kokyakuGroupName
	 */
	public void setKokyakuGroupName(String kokyakuGroupName) {
		this.kokyakuGroupName = kokyakuGroupName;
	}
	/**
	 * @return selected
	 */
	public boolean isSelected() {
		return selected;
	}
	/**
	 * @param selected セットする selected
	 */
	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	/**
	 * @return errSelectedAmountNull
	 */
	public boolean isErrSelectedAmountNull() {
		return errSelectedAmountNull;
	}
	/**
	 * @param errSelectedAmountNull セットする errSelectedAmountNull
	 */
	public void setErrSelectedAmountNull(boolean errSelectedAmountNull) {
		this.errSelectedAmountNull = errSelectedAmountNull;
	}
	/**
	 * @return kgaPostageFreeFlg
	 */
	public boolean isKgaPostageFreeFlg() {
		return kgaPostageFreeFlg;
	}
	/**
	 * @param kgaPostageFreeFlg セットする kgaPostageFreeFlg
	 */
	public void setKgaPostageFreeFlg(boolean kgaPostageFreeFlg) {
		this.kgaPostageFreeFlg = kgaPostageFreeFlg;
	}

}
