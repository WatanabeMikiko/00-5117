/**
 * HMMK 携帯版 Live Members
 * 予約サービス選択画面で使用する商品クラス
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Column;

/**
 * 予約サービス選択画面で使用する商品クラス
 *
 * @author abe
 *
 */
public class RsvGoodsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8755610767757008590L;

	/**
	 * 商品ID（オフィスコード+"-"+端末ID+"-"+シリアル）
	 * バックエンドから作成時 オフィスコード=0 端末ID=0
	 */
	private String goodsId;

	/**
	 * 商品名
	 */
	private String goodsName;

	/**
	 * 作業時間
	 */
	private Timestamp workingHours;

	/**
	 * 料金
	 */
	private int goodsPrice;

	/**
	 * 税込・税抜表示
	 */
	private String goodsPriceTax;

	/**
	 * 税率
	 */
	private Float goodsPriceTaxRate;

	/**
	 * 表示フラグ
	 */
	private Boolean goodsDisplayFlag;

	/**
	 * コースチケット回数
	 */
	private Integer salesRoundId;

	/**
	 * 商品説明文
	 */
	private String gdsSdGoodsText;

	/**
	 * チケット（回数券）区分
	 */
	private String gdsTicketKbn;

	/**
	 * true 金額を会計時に入力
	 */
	private boolean gddPriceInputFlg;

	/**
	 * 予約コード
	 */
	private Long reservationCd;

	/**
	 * 利用済み区分
	 */
	private String usedKbn;

	/**
	 * 利用日
	 */
	private Timestamp usedDate;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 利用した端末ID
	 */
	private String termId;

	/**
	 * 商品画像
	 */
	private String goodsImage;

	/**
	 * 販売チケットの端末ID
	 */
	private String sctTermId;

	/**
	 * 販売チケット番号
	 */
	private Integer salesCourseTicketsNo;

	/*----------------------------------------------*/
	/* 入力項目										*/
	/*----------------------------------------------*/
	/**
	 * チェック
	 */
	private Boolean goodsCheck;

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/
	/**
	 * 料金（表示用）
	 */
	private int goodsPriceDisp;

	/**
	 * 最終予約可能時間
	 */
	private Timestamp gddLastReservationTime;

	// 2018/10/11 追加
	/**
	 * 商品グループ内での商品複数選択不可フラグ（商品グループごとの情報）
	 */
	private boolean goodsGroupDoubleNoFlg;

	/**
	 * 料金（総額表示用）
	 */
	private int goodsPriceIncludeTaxDisp;

	/**
	 * コンストラクター
	 */
	public RsvGoodsDto() {
		super();
	}

	/**
	 * @return goodsId
	 */
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId 設定する goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return goodsName
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName 設定する goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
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
	 * @return goodsPrice
	 */
	public int getGoodsPrice() {
		return this.goodsPrice;
	}

	/**
	 * @param goodsPrice セットする goodsPrice
	 */
	public void setGoodsPrice(int goodsPrice) {
		this.goodsPrice = goodsPrice;
	}



	/**
	 * @return goodsCheck
	 */
	public Boolean getGoodsCheck() {
		return goodsCheck;
	}

	/**
	 * @param goodsCheck セットする goodsCheck
	 */
	public void setGoodsCheck(Boolean goodsCheck) {
		this.goodsCheck = goodsCheck;
	}

	/**
	 * @return goodsDisplayFlag
	 */
	public Boolean getGoodsDisplayFlag() {
		return goodsDisplayFlag;
	}

	/**
	 * @param goodsDisplayFlag セットする
	 */
	public void setGoodsDisplayFlag(Boolean goodsDisplayFlag) {
		this.goodsDisplayFlag = goodsDisplayFlag;
	}

	/**
	 * @return salesRoundId
	 */
	public Integer getSalesRoundId() {
		return salesRoundId;
	}

	/**
	 * @param salesRoundId セットする salesRoundId
	 */
	public void setSalesRoundId(Integer salesRoundId) {
		this.salesRoundId = salesRoundId;
	}

	/**
	 * @return goodsPriceDisp
	 */
	public int getGoodsPriceDisp() {
		return goodsPriceDisp;
	}

	/**
	 * @param goodsPriceDisp セットする goodsPriceDisp
	 */
	public void setGoodsPriceDisp(int goodsPriceDisp) {
		this.goodsPriceDisp = goodsPriceDisp;
	}

	/**
	 * @return goodsPriceTax
	 */
	public String getGoodsPriceTax() {
		return goodsPriceTax;
	}

	/**
	 * @param goodsPriceTax セットする goodsPriceTax
	 */
	public void setGoodsPriceTax(String goodsPriceTax) {
		this.goodsPriceTax = goodsPriceTax;
	}

	/**
	 * @return goodsPriceTaxRate
	 */
	public Float getGoodsPriceTaxRate() {
		return goodsPriceTaxRate;
	}

	/**
	 * @param goodsPriceTaxRate セットする goodsPriceTaxRate
	 */
	public void setGoodsPriceTaxRate(Float goodsPriceTaxRate) {
		this.goodsPriceTaxRate = goodsPriceTaxRate;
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
	 * @return gdsTicketKbn
	 */
	public String getGdsTicketKbn() {
		return gdsTicketKbn;
	}

	/**
	 * @param gdsTicketKbn セットする gdsTicketKbn
	 */
	public void setGdsTicketKbn(String gdsTicketKbn) {
		this.gdsTicketKbn = gdsTicketKbn;
	}

	/**
	 * @return gddPriceInputFlg
	 */
	public boolean isGddPriceInputFlg() {
		return gddPriceInputFlg;
	}

	/**
	 * @param gddPriceInputFlg セットする gddPriceInputFlg
	 */
	public void setGddPriceInputFlg(boolean gddPriceInputFlg) {
		this.gddPriceInputFlg = gddPriceInputFlg;
	}

	/**
	 * @return gddLastReservationTime
	 */
	public Timestamp getGddLastReservationTime() {
		return gddLastReservationTime;
	}

	/**
	 * @param gddLastReservationTime セットする gddLastReservationTime
	 */
	public void setGddLastReservationTime(Timestamp gddLastReservationTime) {
		this.gddLastReservationTime = gddLastReservationTime;
	}

	/**
	 * @return reservationCd
	 */
	@Column("reservation_cd")
	public Long getReservationCd() {
		return reservationCd;
	}

	/**
	 * @param reservationCd セットする reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
	}

	/**
	 * @return usedKbn
	 */
	@Column("used_kbn")
	public String getUsedKbn() {
		return usedKbn;
	}

	/**
	 * @param usedKbn セットする usedKbn
	 */
	public void setUsedKbn(String usedKbn) {
		this.usedKbn = usedKbn;
	}

	/**
	 * @return usedDate
	 */
	@Column("used_date")
	public Timestamp getUsedDate() {
		return usedDate;
	}

	/**
	 * @param usedDate セットする usedDate
	 */
	public void setUsedDate(Timestamp usedDate) {
		this.usedDate = usedDate;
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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return goodsImage
	 */
	public String getGoodsImage() {
		return goodsImage;
	}

	/**
	 * @param goodsImage セットする goodsImage
	 */
	public void setGoodsImage(String goodsImage) {
		this.goodsImage = goodsImage;
	}

	// 2018/10/11 追加
	public boolean getGoodsGroupDoubleNoFlg() {
		return goodsGroupDoubleNoFlg;
	}

	// 2018/10/11 追加
	public void setGoodsGroupDoubleNoFlg(boolean goodsGroupDoubleNoFlg){
		this.goodsGroupDoubleNoFlg = goodsGroupDoubleNoFlg;
	}

	/**
	 *
	 * @return goodsPriceIncludeTaxDisp
	 */
	public int getGoodsPriceIncludeTaxDisp() {
		return goodsPriceIncludeTaxDisp;
	}

	/**
	 *
	 * @param goodsPriceIncludeTaxDisp セットする goodsPriceIncludeTaxDisp
	 */
	public void setGoodsPriceIncludeTaxDisp(int goodsPriceIncludeTaxDisp) {
		this.goodsPriceIncludeTaxDisp = goodsPriceIncludeTaxDisp;
	}

	/**
	 * @return sctTermId
	 */
	public String getSctTermId() {
		return sctTermId;
	}

	/**
	 * @param sctTermId セットする sctTermId
	 */
	public void setSctTermId(String sctTermId) {
		this.sctTermId = sctTermId;
	}

	/**
	 * @return salesCourseTicketsNo
	 */
	public Integer getSalesCourseTicketsNo() {
		return salesCourseTicketsNo;
	}

	/**
	 * @param salesCourseTicketsNo 設定する salesCourseTicketsNo
	 */
	public void setSalesCourseTicketsNo(Integer salesCourseTicketsNo) {
		this.salesCourseTicketsNo = salesCourseTicketsNo;
	}


}