/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

/**
 * 新商品金額DTO
 * @author kakuta
 *
 */
//@Bean(table="goods_goods_price_new")
public class ProcessDetails4DspDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3413223302572062956L;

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
	 * 店舗名称
	 */
	private String ofName;
	/**
	 * 表示用店舗名称
	 */
	private String ofNameDisp;
	/**
	 * 新商品金額(税込)
	 */
	private Integer goodsPrice;
	/**
	 * 価格入力フラグ（ture：価格を入力する。false：価格固定）
	 */
	private boolean gddPriceInputFlg;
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
	 * 工程詳細DTOリスト
	 */
	private List<ProcessDetailsDto> processDetailsItems;
	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}
	/**
	 * @return companyCd
	 */
	public Integer getCompanyCd() {
		return companyCd;
	}
	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}
	/**
	 * @return goodsId
	 */
	public String getGoodsId() {
		return goodsId;
	}
	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}
	/**
	 * @return officeCd
	 */
	public Integer getOfficeCd() {
		return officeCd;
	}
	/**
	 * @param goodsPrice セットする goodsPrice
	 */
	public void setGoodsPrice(Integer goodsPrice) {
		this.goodsPrice = goodsPrice;
	}
	/**
	 * @return goodsPrice
	 */
	public Integer getGoodsPrice() {
		return goodsPrice;
	}
	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}
	/**
	 * @return regUser
	 */
	public String getRegUser() {
		return regUser;
	}
	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}
	/**
	 * @return regDate
	 */
	public Timestamp getRegDate() {
		return regDate;
	}
	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}
	/**
	 * @return updUser
	 */
	public String getUpdUser() {
		return updUser;
	}
	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}
	/**
	 * @return timestamp
	 */
	public Timestamp getTimestamp() {
		return timestamp;
	}
	/**
	 * @param processDetailsItems セットする processDetailsItems
	 */
	public void setProcessDetailsItems(List<ProcessDetailsDto> processDetailsItems) {
		this.processDetailsItems = processDetailsItems;
	}
	/**
	 * @return processDetailsItems
	 */
	public List<ProcessDetailsDto> getProcessDetailsItems() {
		return processDetailsItems;
	}
	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}
	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}
	/**
	 * @param ofNameDisp セットする ofNameDisp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}
	/**
	 * @return ofNameDisp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}
	/**
	 * @param gddPriceInputFlg セットする gddPriceInputFlg
	 */
	public void setGddPriceInputFlg(boolean gddPriceInputFlg) {
		this.gddPriceInputFlg = gddPriceInputFlg;
	}
	/**
	 * @return gddPriceInputFlg
	 */
	public boolean isGddPriceInputFlg() {
		return gddPriceInputFlg;
	}

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/

}
