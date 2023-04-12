/**
 * HMMK 携帯版 Live Members
 * 予約サービス選択画面で使用する商品グループクラス
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;


/**
 * 予約サービス選択画面で使用する商品グループクラス
 *
 * @author abe
 *
 */
public class RsvGoodsGroupDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 678896111648860989L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;

	/**
	 * 表示順序
	 */
	private Integer dspOrder;

	/**
	 * 作業時間
	 */
	private Timestamp workingHours;

	/**
	 * 商品 List
	 */
	private List<RsvGoodsDto> rsvGoodsDtoItems;

	/**
	 * SD物販商品説明文
	 */
	private String gdsSdGoodsText;

	/**
	 * 商品画像
	 */
	private String gdsGoodsImage;

	/**
	 * 商品ID
	 */
	private String gdsGoodsId;

	/**
	 * LM背景色(#ffffff)
	 */
	private String lmBackgroundColor;

	/**
	 * LMフォント色(#ffffff)
	 */
	private String lmFontColor;

	// 2018/10/11 追加
	/**
	 * 商品グループ内での商品複数選択不可フラグ
	 */
	private boolean goodsGroupDoubleNoFlg;
	
	/**
	 * 有効開始日
	 */
	private Date effectiveStartDate;
	
	/**
	 * 有効期限
	 */
	private Date expirationDate;

	/**
	 * コンストラクター
	 */
	public RsvGoodsGroupDto() {
		super();
	}

	/**
	 * @return companyCd
	 */
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return goodsGroup
	 */
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup 設定する goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return goodsGroupName
	 */
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param goodsGroupName 設定する goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return dspOrder
	 */
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder 設定する dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return workingHours
	 */
	public Timestamp getWorkingHours() {
		return workingHours;
	}

	/**
	 * @param workingHours セットする workingHours
	 */
	public void setWorkingHours(Timestamp workingHours) {
		this.workingHours = workingHours;
	}

	/**
	 * @return rsvGoodsDtoItems
	 */
	public List<RsvGoodsDto> getRsvGoodsDtoItems() {
		return rsvGoodsDtoItems;
	}

	/**
	 * @param rsvGoodsDtoItems セットする rsvGoodsDtoItems
	 */
	public void setRsvGoodsDtoItems(List<RsvGoodsDto> rsvGoodsDtoItems) {
		this.rsvGoodsDtoItems = rsvGoodsDtoItems;
	}

	/**
	 * @return gdsSdGoodsText
	 */
	public String getGdsSdGoodsText() {
		return gdsSdGoodsText;
	}

	/**
	 * @param gdsSdGoodsText セットする gdsSdGoodsText
	 */
	public void setGdsSdGoodsText(String gdsSdGoodsText) {
		this.gdsSdGoodsText = gdsSdGoodsText;
	}

	/**
	 * @return gdsGoodsImage
	 */
	public String getGdsGoodsImage() {
		return gdsGoodsImage;
	}

	/**
	 * @param gdsGoodsImage セットする gdsGoodsImage
	 */
	public void setGdsGoodsImage(String gdsGoodsImage) {
		this.gdsGoodsImage = gdsGoodsImage;
	}

	/**
	 * @return gdsGoodsId
	 */
	public String getGdsGoodsId() {
		return gdsGoodsId;
	}

	/**
	 * @param gdsGoodsId セットする gdsGoodsId
	 */
	public void setGdsGoodsId(String gdsGoodsId) {
		this.gdsGoodsId = gdsGoodsId;
	}

	public String getLmBackgroundColor() {
		return lmBackgroundColor;
	}

	public void setLmBackgroundColor(String lmBackgroundColor) {
		this.lmBackgroundColor = lmBackgroundColor;
	}

	public String getLmFontColor() {
		return lmFontColor;
	}

	public void setLmFontColor(String lmFontColor) {
		this.lmFontColor = lmFontColor;
	}

	// 2018/10/11 追加
	public boolean getGoodsGroupDoubleNoFlg() {
		return goodsGroupDoubleNoFlg;
	}

	// 2018/10/11 追加
	public void setGoodsGroupDoubleNoFlg(boolean goodsGroupDoubleNoFlg){
		this.goodsGroupDoubleNoFlg = goodsGroupDoubleNoFlg;
	}
	
	public Date getEffectiveStartDate() {
		return effectiveStartDate;
	}

	public void setEffectiveStartDate(Date effectiveStartDate) {
		this.effectiveStartDate = effectiveStartDate;
	}

	public Date getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(Date expirationDate) {
		this.expirationDate = expirationDate;
	}

}

