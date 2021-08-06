/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.IOException;
import java.io.Serializable;
import java.sql.Time;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrStr;

/**
 *	商品DTO
 *
 * @author Administrator
 */
@Bean(table="goods")
public class GoodsDto implements Serializable {


	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 259930029139888798L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 商品ID（オフィスコード+"-"+端末ID+"-"+シリアル）
	 * バックエンドから作成時 オフィスコード=0 端末ID=0
	 */
	private String gdsGoodsId;

	/**
	 * 店舗グループ
	 */
	private Integer tenpoGroupNo;

	/**
	 * 商品グループ
	 */
	private String gdsGoodsGroup;

	/**
	 * 商品名
	 */
	private String gdsGoodsName;

	/**
	 * フリガナ
	 */
	private String gdsGoodsNameKana;

	/**
	 * 頭文字
	 */
	private String gdsGoodsKashira;

	/**
	 * 画像
	 */
	private String gdsGoodsImage;

	/**
	 * レコメンド対応フラグ
	 */
	private boolean gdsRecomendFlg;

	/**
	 * 商品金額フラグ（0：一括、1：店舗ごと）
	 */
	private String gdsGoodsPriceFlg;

	/**
	 * ポイントフラグ（0：一括、1：店舗ごと）
	 */
	private String gdsPointFlg;

	/**
	 * 仕入先フラグ（0：一括、1：店舗ごと）
	 */
	private String gdsSupplierFlg;

	/**
	 * 売上区分
	 */
	private String gdsSalesKbn;

	/**
	 * ECサイト商品説明文
	 */
	private String gdsGoodsText;

	/**
	 * SD物販商品説明文
	 */
	private String gdsSdGoodsText;

	/**
	 * 顧客グループごと金額の設定有り:true
	 */
	private boolean gdsKokyakuGrpAmountFlg;

	/**
	 * チケット（回数券）区分
	 */
	private String gdsTicketKbn;

	/**
	 * 頭金最低金額
	 */
	private Integer gdsHandselMin;

	/**
	 * サービス表示区分
	 */
	private boolean gdsServiceDispKbn;

	/**
	 * 帳票区分
	 */
	private String gdsReportKbn;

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
	 * アプローチ商品フラグ（0：一括、1：店舗ごと）
	 */
	private String gdsApproachFlg;

	/**
	 * 公開商品コード
	 */
	private String gdsPublicGoodsCd;

	/**
	 * メーカー品番
	 */
	private String gdsManufacturerPartNumber;

	/**
	 * オプション商品フラグ
	 */
	private String gdsGomFlg;

	/**
	 * 商品略称
	 */
	private String gdsAbbreviateGoodsName;

	/**
	 * LiveMembersへの表示設定フラグ（0：一括、1：店舗ごと）
	 */
	private String gdsServiceDispFlg;

	/**
	 * 商品個別消費税コード
	 */
	private Integer gdsGoodsTaxCd;

	/**
	 * 保険診療区分
	 */
	private String gdsHealthInsuranceTreatmentKbn;

	/**
	 * 診療区分
	 */
	private String medicalKbn;

	/**
	 * トータル時間算出フラグ
	 */
	private String totalTimeFlg;

	/**
	 * 業務商品紐付フラグ
	 */
	private String goodsWorkLinkFlg;

	/**
	 * 実費・物販区分
	 */
	private String actualExpenseGoodsSaleKbn;

	/**
	 * 最低施術間隔（日数）
	 */
	private Integer medicalIntervalDays;

	/**
	 * SD物販商品説明文 形式区分(1:テキスト、2:html)
	 */
	private String gdsSdGoodsTextKbn;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;

	/**
	 * 商品グループ名称
	 */
	private String gdsGoodsGroupName;

	/**
	 * タイムセール期間区分名称
	 */
	private String gdsTimesaleOpeKbnName;

	/**
	 * 商品名カット
	 */
	private String gdsCutGoodsNameDsp;

	/**
	 * 店舗グループ名
	 */
	private String tenpoGroupName;

	/**
	 * 表示用店舗グループ名
	 */
	private String tenpoGroupNameDisp;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	private String tenpoGroupKbn;

	/**
	 * 商品金額(税込)
	 */
	private Integer gddGoodsPrice;

	/**
	 * 商品原価
	 */
	private Integer gddGoodsCost;

	/**
	 * 価格入力フラグ（ture：価格を入力する。false：価格固定）
	 */
	private boolean gddPriceInputFlg;

	/**
	 * ポイント区分（無、自動、手動）
	 */
	private String gddPointKbn;

	/**
	 * 手動設定ポイント
	 */
	private Integer gddManualPoint;
	/**
	 * ポイント区分名称
	 */
	private String gddPointKbnName;

	/**
	 * ポイントシステム商品単位利用有無
	 */
	private boolean pointSystemGoods;

	/**
	 * 売上区分名称
	 */
	private String gdsSalesKbnName;

	/**
	 * EC商品金額(税込)
	 */
	private Integer kgaGoodsPrice;

	/**
	 * EC商品送料無料
	 */
	private boolean kgaPostageFreeFlg;

	/**
	 * 編集可否フラグ
	 */
	private boolean editFlg;

	/**
	 * 特定機材数量
	 */
	private Integer equipmentCnt;

	/**
	 * 店舗ごと特定商品ステップメール登録数
	 */
	private Integer stepMailCnt;

	/**
	 * 商品フッタフリーペース
	 */
	private String gdsFooterFreeSpace;

	/**
	 * 商品個別消費税名称
	 */
	private String goodsTaxName;

	/**
	 * 作業時間
	 */
	private Time workingHours;

	/**
	 * 施術目安時間調整
	 */
	private Integer adjustmentTime;

	/**
	 * 領収書区分
	 */
	private String receiptGroupingCd;

	/**
	 * 部門コード
	 */
	private Integer sectionCd;

	/**
	 * 部門名
	 */
	private String sectionName;

	/**
	 * 最終予約可能時間
	 */
	private Timestamp gddLastReservationTime;

	/**
	 * 消費税分
	 */
	private Integer tax;

	/**
	 * 診療区分名
	 */
	private String medicalKbnName;

	/**
	 * 消費税分
	 */
	private String taxKbn;

	/**
	 * HPBクーポン名
	 */
	private String hpbCouponName;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	public GoodsDto clone() {

		GoodsDto cloneDto = new GoodsDto();

    	cloneDto.companyCd = this.companyCd;
    	cloneDto.gdsGoodsId = this.gdsGoodsId;
    	cloneDto.tenpoGroupNo = this.tenpoGroupNo;
    	cloneDto.gdsGoodsGroup = this.gdsGoodsGroup;
    	cloneDto.gdsGoodsName = this.gdsGoodsName;
    	cloneDto.gdsAbbreviateGoodsName = this.gdsAbbreviateGoodsName;
    	cloneDto.gdsServiceDispFlg = this.gdsServiceDispFlg;
    	cloneDto.gdsGoodsTaxCd = this.gdsGoodsTaxCd;
    	cloneDto.gdsHealthInsuranceTreatmentKbn = this.gdsHealthInsuranceTreatmentKbn;
    	cloneDto.gddLastReservationTime = this.gddLastReservationTime;
    	cloneDto.medicalIntervalDays = this.medicalIntervalDays;
    	cloneDto.hpbCouponName = this.hpbCouponName;

    	return cloneDto;
	}

	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}


	@Column("gds_goods_id")
	public String getGdsGoodsId() {
		return gdsGoodsId;
	}

	public void setGdsGoodsId(String gdsGoodsId) {
		this.gdsGoodsId = gdsGoodsId;
	}

	/**
	 * @return gdsGoodsGroup
	 */
	@Column("gds_goods_group")
	public String getGdsGoodsGroup() {
		return gdsGoodsGroup;
	}

	/**
	 * @param gdsGoodsGroup 設定する gdsGoodsGroup
	 */
	public void setGdsGoodsGroup(String gdsGoodsGroup) {
		this.gdsGoodsGroup = gdsGoodsGroup;
	}

	/**
	 * @return gdsGoodsName
	 */
	@Column("gds_goods_name")
	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	/**
	 * @param gdsGoodsName 設定する gdsGoodsName
	 */
	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
	}

	/**
	 * @return gdsGoodsNameKana
	 */
	@Column("gds_goods_name_kana")
	public String getGdsGoodsNameKana() {
		return gdsGoodsNameKana;
	}

	/**
	 * @param gdsGoodsNameKana 設定する gdsGoodsNameKana
	 */
	public void setGdsGoodsNameKana(String gdsGoodsNameKana) {
		this.gdsGoodsNameKana = gdsGoodsNameKana;
	}

	/**
	 * @return gdsGoodsKashira
	 */
	@Column("gds_goods_kashira")
	public String getGdsGoodsKashira() {
		return gdsGoodsKashira;
	}

	/**
	 * @param gdsGoodsKashira 設定する gdsGoodsKashira
	 */
	public void setGdsGoodsKashira(String gdsGoodsKashira) {
		this.gdsGoodsKashira = gdsGoodsKashira;
	}

	/**
	 * @return gdsGoodsImage
	 */
	@Column("gds_goods_image")
	public String getGdsGoodsImage() {
		return gdsGoodsImage;
	}

	/**
	 * @param gdsGoodsImage 設定する gdsGoodsImage
	 */
	public void setGdsGoodsImage(String gdsGoodsImage) {
		this.gdsGoodsImage = gdsGoodsImage;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param regDate 設定する regDate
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
	 * @param updUser 設定する updUser
	 */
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	@Column("gds_recomend_flg")
	public boolean isGdsRecomendFlg() {
		return gdsRecomendFlg;
	}

	public void setGdsRecomendFlg(boolean gdsRecomendFlg) {
		this.gdsRecomendFlg = gdsRecomendFlg;
	}


	public String getGdsGoodsGroupName() {
		return gdsGoodsGroupName;
	}

	public void setGdsGoodsGroupName(String gdsGoodsGroupName) {
		this.gdsGoodsGroupName = gdsGoodsGroupName;
	}

	public boolean isDelflg() {
		return delflg;
	}

	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	public String getGdsTimesaleOpeKbnName() {
		return gdsTimesaleOpeKbnName;
	}

	public void setGdsTimesaleOpeKbnName(String gdsTimesaleOpeKbnName) {
		this.gdsTimesaleOpeKbnName = gdsTimesaleOpeKbnName;
	}

	public String getGdsCutGoodsNameDsp() {
		return gdsCutGoodsNameDsp;
	}

	public void setGdsCutGoodsNameDsp(String gdsCutGoodsNameDsp) {
		this.gdsCutGoodsNameDsp = gdsCutGoodsNameDsp;
	}

	/**
	 * @return gdsGoodsPriceFlg
	 */
	@Column("gds_goods_price_flg")
	public String getGdsGoodsPriceFlg() {
		return gdsGoodsPriceFlg;
	}

	/**
	 * @param gdsGoodsPriceFlg 設定する gdsGoodsPriceFlg
	 */
	public void setGdsGoodsPriceFlg(String gdsGoodsPriceFlg) {
		this.gdsGoodsPriceFlg = gdsGoodsPriceFlg;
	}

	/**
	 * @return gdsPointFlg
	 */
	@Column("gds_point_flg")
	public String getGdsPointFlg() {
		return gdsPointFlg;
	}

	/**
	 * @param gdsPointFlg 設定する gdsPointFlg
	 */
	public void setGdsPointFlg(String gdsPointFlg) {
		this.gdsPointFlg = gdsPointFlg;
	}

	/**
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @param tenpoGroupNo 設定する tenpoGroupNo
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @return tenpoGroupName
	 */
	public String getTenpoGroupName() {
		return tenpoGroupName;
	}

	/**
	 * @param tenpoGroupName 設定する tenpoGroupName
	 */
	public void setTenpoGroupName(String tenpoGroupName) {
		this.tenpoGroupName = tenpoGroupName;
	}

	/**
	 * @return tenpoGroupNameDisp
	 */
	public String getTenpoGroupNameDisp() {
		return tenpoGroupNameDisp;
	}

	/**
	 * @param tenpoGroupNameDisp 設定する tenpoGroupNameDisp
	 */
	public void setTenpoGroupNameDisp(String tenpoGroupNameDisp) {
		this.tenpoGroupNameDisp = tenpoGroupNameDisp;
	}

	/**
	 * @return tenpoGroupKbn
	 */
	public String getTenpoGroupKbn() {
		return tenpoGroupKbn;
	}

	/**
	 * @param tenpoGroupKbn セットする tenpoGroupKbn
	 */
	public void setTenpoGroupKbn(String tenpoGroupKbn) {
		this.tenpoGroupKbn = tenpoGroupKbn;
	}

	public Integer getGddGoodsPrice() {
		return gddGoodsPrice;
	}

	public void setGddGoodsPrice(Integer gddGoodsPrice) {
		this.gddGoodsPrice = gddGoodsPrice;
	}

	public Integer getGddGoodsCost() {
		return gddGoodsCost;
	}

	public void setGddGoodsCost(Integer gddGoodsCost) {
		this.gddGoodsCost = gddGoodsCost;
	}

	public Integer getGddManualPoint() {
		return gddManualPoint;
	}

	public void setGddManualPoint(Integer gddManualPoint) {
		this.gddManualPoint = gddManualPoint;
	}

	public String getGddPointKbn() {
		return gddPointKbn;
	}

	public void setGddPointKbn(String gddPointKbn) {
		this.gddPointKbn = gddPointKbn;
	}

	public boolean isGddPriceInputFlg() {
		return gddPriceInputFlg;
	}

	public void setGddPriceInputFlg(boolean gddPriceInputFlg) {
		this.gddPriceInputFlg = gddPriceInputFlg;
	}

	public String getGddPointKbnName() {
		return gddPointKbnName;
	}

	public void setGddPointKbnName(String gddPointKbnName) {
		this.gddPointKbnName = gddPointKbnName;
	}

	/**
	 * @return pointSystemGoods
	 */
	public boolean isPointSystemGoods() {
		return pointSystemGoods;
	}

	/**
	 * @param pointSystemGoods セットする pointSystemGoods
	 */
	public void setPointSystemGoods(boolean pointSystemGoods) {
		this.pointSystemGoods = pointSystemGoods;
	}

	/**
	 * @return gdsSalesKbn
	 */
	public String getGdsSalesKbn() {
		return gdsSalesKbn;
	}

	/**
	 * @param gdsSalesKbn セットする gdsSalesKbn
	 */
	public void setGdsSalesKbn(String gdsSalesKbn) {
		this.gdsSalesKbn = gdsSalesKbn;
	}

	/**
	 * @return gdsSalesKbnName
	 */
	public String getGdsSalesKbnName() {
		return gdsSalesKbnName;
	}

	/**
	 * @param gdsSalesKbnName セットする gdsSalesKbnName
	 */
	public void setGdsSalesKbnName(String gdsSalesKbnName) {
		this.gdsSalesKbnName = gdsSalesKbnName;
	}

	/**
	 * @return gdsGoodsText
	 */
	public String getGdsGoodsText() {
		return gdsGoodsText;
	}

	/**
	 * @param gdsGoodsText セットする gdsGoodsText
	 */
	public void setGdsGoodsText(String gdsGoodsText) {
		this.gdsGoodsText = gdsGoodsText;
	}

	/**
	 * @return gdsKokyakuGrpAmountFlg
	 */
	public boolean isGdsKokyakuGrpAmountFlg() {
		return gdsKokyakuGrpAmountFlg;
	}

	/**
	 * @param gdsKokyakuGrpAmountFlg セットする gdsKokyakuGrpAmountFlg
	 */
	public void setGdsKokyakuGrpAmountFlg(boolean gdsKokyakuGrpAmountFlg) {
		this.gdsKokyakuGrpAmountFlg = gdsKokyakuGrpAmountFlg;
	}

	/**
	 * @return kgaGoodsPrice
	 */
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

	/**
	 * @return thumbnailImageUrl
	 */
	public String getThumbnailImageUrl() throws IOException {

		//画像無し
		if (GrStr.isBlank(gdsGoodsImage)) {
			return null;
		} else {

    		HmProp hmProp = new HmProp();
    		String url =
   			hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
    			HmConst.COMPANY_FOLDER_NAME + "/" +
    			companyCd + "/" +
    			HmConst.GOODS_FOLDER_NAME + "/" +
    			gdsGoodsId + "/" +
    			HmConst.GOODS_IMG_FOLDER_NAME + "/" + gdsGoodsImage;
			return url;
		}
	}

	/**
	 * @return editFlg
	 */
	public boolean isEditFlg() {
		return editFlg;
	}

	/**
	 * @param editFlg セットする editFlg
	 */
	public void setEditFlg(boolean editFlg) {
		this.editFlg = editFlg;
	}

	/**
	 * @return gdsSupplierFlg
	 */
	public String getGdsSupplierFlg() {
		return gdsSupplierFlg;
	}

	/**
	 * @param gdsSupplierFlg セットする gdsSupplierFlg
	 */
	public void setGdsSupplierFlg(String gdsSupplierFlg) {
		this.gdsSupplierFlg = gdsSupplierFlg;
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
	@Column("gds_ticket_kbn")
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
	 * @return gdsHandselMin
	 */
	@Column("gds_handsel_min")
	public Integer getGdsHandselMin() {
		return gdsHandselMin;
	}

	/**
	 * @param gdsHandselMin セットする gdsHandselMin
	 */
	public void setGdsHandselMin(Integer gdsHandselMin) {
		this.gdsHandselMin = gdsHandselMin;
	}

	/**
	 * @return gdsServiceDispKbn
	 */
	public boolean isGdsServiceDispKbn() {
		return gdsServiceDispKbn;
	}

	/**
	 * @param gdsServiceDispKbn セットする gdsServiceDispKbn
	 */
	public void setGdsServiceDispKbn(boolean gdsServiceDispKbn) {
		this.gdsServiceDispKbn = gdsServiceDispKbn;
	}

	/**
	 * @return gdsReportKbn
	 */
	public String getGdsReportKbn() {
		return gdsReportKbn;
	}

	/**
	 * @param gdsReportKbn セットする gdsReportKbn
	 */
	public void setGdsReportKbn(String gdsReportKbn) {
		this.gdsReportKbn = gdsReportKbn;
	}

	/**
	 * @return gdsApproachFlg
	 */
	public String getGdsApproachFlg() {
		return gdsApproachFlg;
	}

	/**
	 * @param gdsApproachFlg セットする gdsApproachFlg
	 */
	public void setGdsApproachFlg(String gdsApproachFlg) {
		this.gdsApproachFlg = gdsApproachFlg;
	}

	/**
	 * @return equipmentCnt
	 */
	public Integer getEquipmentCnt() {
		return equipmentCnt;
	}

	/**
	 * @param equipmentCnt セットする equipmentCnt
	 */
	public void setEquipmentCnt(Integer equipmentCnt) {
		this.equipmentCnt = equipmentCnt;
	}

	/**
	 * @return stepMailCnt
	 */
	public Integer getStepMailCnt() {
		return stepMailCnt;
	}

	/**
	 * @param stepMailCnt セットする stepMailCnt
	 */
	public void setStepMailCnt(Integer stepMailCnt) {
		this.stepMailCnt = stepMailCnt;
	}

	/**
	 * @return gdsPublicGoodsCd
	 */
	@Column("gds_public_goods_cd")
	public String getGdsPublicGoodsCd() {
		if (null != gdsPublicGoodsCd) {
			return gdsPublicGoodsCd;
		} else {
			return "";
		}
	}

	/**
	 * @param gdsPublicGoodsCd セットする gdsPublicGoodsCd
	 */
	public void setGdsPublicGoodsCd(String gdsPublicGoodsCd) {
		this.gdsPublicGoodsCd = gdsPublicGoodsCd;
	}

	/**
	 * @return gdsManufacturerPartNumber
	 */
	@Column("gds_manufacturer_part_number")
	public String getGdsManufacturerPartNumber() {
		return gdsManufacturerPartNumber;
	}

	/**
	 * @param gdsManufacturerPartNumber セットする gdsManufacturerPartNumber
	 */
	public void setGdsManufacturerPartNumber(String gdsManufacturerPartNumber) {
		this.gdsManufacturerPartNumber = gdsManufacturerPartNumber;
	}

	/**
	 * @return gdsGomFlg
	 */
	public String getGdsGomFlg() {
		return gdsGomFlg;
	}

	/**
	 * @param gdsGomFlg セットする gdsGomFlg
	 */
	public void setGdsGomFlg(String gdsGomFlg) {
		this.gdsGomFlg = gdsGomFlg;
	}

	/**
	 * @return gdsFooterFreeSpace
	 */
	@Column("gds_footer_free_space")
	public String getGdsFooterFreeSpace() {
		return gdsFooterFreeSpace;
	}

	/**
	 * @param gdsFooterFreeSpace セットする gdsFooterFreeSpace
	 */
	public void setGdsFooterFreeSpace(String gdsFooterFreeSpace) {
		this.gdsFooterFreeSpace = gdsFooterFreeSpace;
	}

	/**
	 * @return gdsAbbreviateGoodsName
	 */
	@Column("gds_abbreviate_goods_name")
	public String getGdsAbbreviateGoodsName() {
		return gdsAbbreviateGoodsName;
	}

	/**
	 * @param gdsAbbreviateGoodsName セットする gdsAbbreviateGoodsName
	 */
	public void setGdsAbbreviateGoodsName(String gdsAbbreviateGoodsName) {
		this.gdsAbbreviateGoodsName = gdsAbbreviateGoodsName;
	}

	/**
	 * LiveMembersへの表示設定フラグ取得処理
	 * @return LiveMembersへの表示設定フラグ（0：一括、1：店舗ごと）
	 */
	public String getGdsServiceDispFlg() {
		return gdsServiceDispFlg;
	}

	/**
	 * LiveMembersへの表示設定フラグ設定処理
	 * @param LiveMembersへの表示設定フラグ（0：一括、1：店舗ごと）
	 */
	public void setGdsServiceDispFlg(String gdsServiceDispFlg) {
		this.gdsServiceDispFlg = gdsServiceDispFlg;
	}

	/**
	 * @return gdsGoodsTaxCd
	 */
	@Column("gds_goods_tax_cd")
	public Integer getGdsGoodsTaxCd() {
		return gdsGoodsTaxCd;
	}

	/**
	 * @param gdsGoodsTaxCd セットする gdsGoodsTaxCd
	 */
	public void setGdsGoodsTaxCd(Integer gdsGoodsTaxCd) {
		this.gdsGoodsTaxCd = gdsGoodsTaxCd;
	}

	/**
	 * 商品個別消費税名称を取得
	 * @return goodsTaxName
	 */
	@Column("goods_tax_name")
	public String getGoodsTaxName() {
		return goodsTaxName;
	}

	/**
	 * 商品個別消費税名称を設定
	 * @param gdsPublicGoodsCd
	 */
	public void setGoodsTaxName(String goodsTaxName) {
		this.goodsTaxName = goodsTaxName;
	}

	/**
	 * 作業時間を設定
	 * @return workingHours
	 */
	public Time getWorkingHours() {
		return workingHours;
	}

	/**
	 * 作業時間を設定
	 * @param workingHours セットする workingHours
	 */
	public void setWorkingHours(Time workingHours) {
		this.workingHours = workingHours;
	}

	/**
	 * @return adjustmentTime
	 */
	public Integer getAdjustmentTime() {
		return adjustmentTime;
	}

	/**
	 * @param adjustmentTime セットする adjustmentTime
	 */
	public void setAdjustmentTime(Integer adjustmentTime) {
		this.adjustmentTime = adjustmentTime;
	}

	/**
	 * @return receiptGroupingCd
	 */
	public String getReceiptGroupingCd() {
		return receiptGroupingCd;
	}

	/**
	 * @param receiptGroupingCd セットする receiptGroupingCd
	 */
	public void setReceiptGroupingCd(String receiptGroupingCd) {
		this.receiptGroupingCd = receiptGroupingCd;
	}

	/**
	 * @return gdsHealthInsuranceTreatmentKbn
	 */
	@Column("gds_health_insurance_treatment_kbn")
	public String getGdsHealthInsuranceTreatmentKbn() {
		if(gdsHealthInsuranceTreatmentKbn == null){
			return "0";
		}else{
			return gdsHealthInsuranceTreatmentKbn;
		}
	}

	/**
	 * @param gdsHealthInsuranceTreatmentKbn セットする gdsHealthInsuranceTreatmentKbn
	 */
	public void setGdsHealthInsuranceTreatmentKbn(String gdsHealthInsuranceTreatmentKbn) {
		this.gdsHealthInsuranceTreatmentKbn = gdsHealthInsuranceTreatmentKbn;
	}

	/**
	 * @return sectionCd
	 */
	public Integer getSectionCd() {
		return sectionCd;
	}

	/**
	 * @param sectionCd セットする sectionCd
	 */
	public void setSectionCd(Integer sectionCd) {
		this.sectionCd = sectionCd;
	}

	/**
	 * @return sectionName
	 */
	public String getSectionName() {
		return sectionName;
	}

	/**
	 * @param sectionName セットする sectionName
	 */
	public void setSectionName(String sectionName) {
		this.sectionName = sectionName;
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
	 * @return tax
	 */
	public Integer getTax() {
		return tax;
	}
	/**
	 * @param gddLastReservationTime セットする gddLastReservationTime
	 */
	public void setTax(Integer tax) {
		this.tax = tax;
	}

	/**
	 * @return medicalKbn
	 */
	public String getMedicalKbn() {
		return medicalKbn;
	}

	/**
	 * @param medicalKbn セットする medicalKbn
	 */
	public void setMedicalKbn(String medicalKbn) {
		this.medicalKbn = medicalKbn;
	}

	/**
	 * @return medicalKbnName
	 */
	public String getMedicalKbnName() {
		return medicalKbnName;
	}

	/**
	 * @param medicalKbnName セットする medicalKbnName
	 */
	public void setMedicalKbnName(String medicalKbnName) {
		this.medicalKbnName = medicalKbnName;
	}

	/**
	 * @return totalTimeFlg
	 */
	@Column("total_time_flg")
	public String getTotalTimeFlg() {
		return totalTimeFlg;
	}

	/**
	 * @param totalTimeFlg セットする totalTimeFlg
	 */
	public void setTotalTimeFlg(String totalTimeFlg) {
		this.totalTimeFlg = totalTimeFlg;
	}

	/**
	 * @return goodsWorkLinkFlg
	 */
	@Column("goods_work_link_flg")
	public String getGoodsWorkLinkFlg() {
		return goodsWorkLinkFlg;
	}

	/**
	 * @param goodsWorkLinkFlg セットする goodsWorkLinkFlg
	 */
	public void setGoodsWorkLinkFlg(String goodsWorkLinkFlg) {
		this.goodsWorkLinkFlg = goodsWorkLinkFlg;
	}

	/**
	 * @return taxKbn
	 */
	public String getTaxKbn() {
		return taxKbn;
	}

	/**
	 * @param taxKbn セットする taxKbn
	 */
	public void setTaxKbn(String taxKbn) {
		this.taxKbn = taxKbn;
	}

	/**
	 * @return actualExpenseGoodsSaleKbn
	 */
	@Column("actual_expense_goods_sale_kbn")
	public String getActualExpenseGoodsSaleKbn() {
		return actualExpenseGoodsSaleKbn;
	}

	/**
	 * @param actualExpenseGoodsSaleKbn セットする actualExpenseGoodsSaleKbn
	 */
	public void setActualExpenseGoodsSaleKbn(String actualExpenseGoodsSaleKbn) {
		this.actualExpenseGoodsSaleKbn = actualExpenseGoodsSaleKbn;
	}

	/**
	 * @return medicalIntervalDays
	 */
	@Column("medical_interval_days")
	public Integer getMedicalIntervalDays() {
		return medicalIntervalDays;
	}

	/**
	 * @param medicalIntervalDays セットする medicalIntervalDays
	 */
	public void setMedicalIntervalDays(Integer medicalIntervalDays) {
		this.medicalIntervalDays = medicalIntervalDays;
	}

	public String getGdsSdGoodsTextKbn() {
		return gdsSdGoodsTextKbn;
	}

	public void setGdsSdGoodsTextKbn(String gdsSdGoodsTextKbn) {
		this.gdsSdGoodsTextKbn = gdsSdGoodsTextKbn;
	}

	/**
	 * @return hpbCouponName
	 */
	public String getHpbCouponName() {
		return hpbCouponName;
	}

	/**
	 * @param hpbCouponName セットする hpbCouponName
	 */
	public void setHpbCouponName(String hpbCouponName) {
		this.hpbCouponName = hpbCouponName;
	}

}