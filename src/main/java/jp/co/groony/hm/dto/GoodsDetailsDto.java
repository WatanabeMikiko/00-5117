/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dto/GoodsDetailsDto.java,v 1.4 2010/08/20 05:27:55 anzawa Exp $
 * VERSION   : $Revision: 1.4 $
 * DATE      : $Date: 2010/08/20 05:27:55 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 商品明細
 *
 * @author kakuta
 */
@Bean(table="goods_details")
public class GoodsDetailsDto implements Serializable {


	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4747590044209616498L;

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
	private String gddGoodsId;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 商品金額(税込)
	 */
	private Integer gddGoodsPrice;

	/**
	 * 商品税種別（税込・税抜）
	 */
	private String gddGoodsPriceTax;

	/**
	 * 商品税率
	 */
	private Float gddGoodsPriceTaxRate;

	/**
	 * ポイント区分（無、自動、手動）
	 */
	private String gddPointKbn;

	/**
	 * [未使用]手動設定ポイント
	 */
	private Integer gddManualPoint;

	/**
	 * 価格入力フラグ（ture：価格を入力する。false：価格固定）
	 */
	private boolean gddPriceInputFlg;

	/**
	 * 同一業務用商品ID
	 */
	private String gddSameGoodsWorkId;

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
	 * 予約可能時間
	 */
	private Timestamp gddLastReservationTime;

	/**
	 * 作業時間
	 */
	private Timestamp workingHours;

	/**
	 * 商品グループ作業時間
	 */
	private Timestamp groupWorkingHours;

	/**
	 * 仕入先コード
	 */
	private Integer gddSupplierCd;

	/**
	 * 商品略称
	 */
	private String abbreviateGoodsName;

	/**
	 * 商品原価
	 */
	private Integer gddGoodsCost;

	/**
	 * トータル時間算出区分(true:設定する、false:設定しない)
	 */
	private Boolean totalTimeKbn;

	/**
	 * 税区分(0:税込 1:税抜 2:非課税)
	 */
	private String stkTaxKbn;

	/**
	 * 軽減税率フラグ 軽減税率:true、軽減税率以外:false
	 */
	private Boolean vatReliefFlag;

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/

	/**
	 * 店舗名
	 */
	private String ofName;
	/**
	 * 表示用店舗名
	 */
	private String ofNameDisp;
	/**
	 * ポイント区分名称
	 */
	private String gddPointKbnName;
	/**
	 * 商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
	 */
	private String gdsGoodsId;
	/**
	 * 商品グループ
	 */
	private String gdsGoodsGroup;
	/**
	 * 商品グループ名称
	 */
	private String gdsGoodsGroupName;
	/**
	 *商品名
	 */
	private String gdsGoodsName;
	/**
	 * フリガナ
	 */
	private String gdsGoodsNameKana;

	/**
	 * POS端末有り
	 */
	private boolean ofUsePosTerm;

	/**
	 * 仕入先名
	 */
	private String gddSupplierName;

	/**
	 * 売上区分
	 */
	private String gdsSalesKbn;

	/**
	 * 店舗グループ名
	 */
	private String tenpoGroupName;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	private String tenpoGroupKbn;

	/**
	 * 商品金額フラグ（0：一括、1：店舗ごと）
	 */
	private String gdsGoodsPriceFlg;

	/**
	 * ポイントシステム商品単位利用有無
	 */
	private boolean pointSystemGoods;

	/**
	 * ポイントフラグ（0：一括、1：店舗ごと）
	 */
	private String gdsPointFlg;

	/**
	 * 店舗グループ
	 */
	private Integer tenpoGroupNo;

	/**
	 * 公開商品コード
	 */
	private String gdsPublicGoodsCd;

	/**
	 * 工程詳細リスト
	 */
	private List<ProcessDetailsDto> processDetailsItems;

	/**
	 * 商品のLiveMembarsへの表示/非表示(1:表示、2:非表示)
	 */
	private String liveMembersDispKbn;

//	/**
//	 * [未使用]全店商品登録時商品非登録店舗フラグ
//	 */
//	private boolean gddGoodsExcludeShop;

	/**
	 * 全店商品登録時LiveMembers非表示店舗フラグ
	 */
	private boolean gddLivemembersExcludeShop;

	/**
	 * 商品個別消費税コード
	 */
	private Integer gdsGoodsTaxCd;

	/**
	 * 商品個別消費税名称
	 */
	private String goodsTaxName;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * クローン
	 */
	public GoodsDetailsDto clone() {

		GoodsDetailsDto cloneDto = new GoodsDetailsDto();

		cloneDto.companyCd = this.companyCd;							//会社コード
		cloneDto.gddGoodsId = this.gddGoodsId;							//商品ID（オフィスコード+"-"+端末ID+"-"+シリアル）
		cloneDto.officeCd = this.officeCd;								//オフィスコード
		cloneDto.gddGoodsPrice = this.gddGoodsPrice;					//商品金額(税込)
		cloneDto.gddGoodsCost = this.gddGoodsCost;						//商品原価
		cloneDto.gddPointKbn = this.gddPointKbn;						//ポイント区分（無、自動、手動）
		cloneDto.gddManualPoint = this.gddManualPoint;					//手動設定ポイント
		cloneDto.gddPriceInputFlg = this.gddPriceInputFlg;				//価格入力フラグ（ture：価格を入力する。false：価格固定）
		cloneDto.gddSameGoodsWorkId = this.gddSameGoodsWorkId;			//同一業務用商品ID
		cloneDto.regUser = this.regUser;								//登録ユーザ
		cloneDto.regDate = this.regDate;								//登録日付
		cloneDto.updUser = this.updUser;								//更新ユーザ
		cloneDto.timestamp = this.timestamp;							//更新日付
		cloneDto.ofName = this.ofName;									//店舗名
		cloneDto.ofNameDisp = this.ofNameDisp;							//表示用店舗名
		cloneDto.ofUsePosTerm = this.ofUsePosTerm;									//POS端末有り


		cloneDto.workingHours = this.workingHours;						// 作業時間
		cloneDto.gddLastReservationTime = this.gddLastReservationTime;	// 最終予約可能時間
		cloneDto.groupWorkingHours = this.groupWorkingHours;			// 商品グループ作業時間

		cloneDto.gddSupplierCd = this.gddSupplierCd;					// 仕入先コード
		cloneDto.abbreviateGoodsName = this.abbreviateGoodsName;		// 商品略称

//		cloneDto.gddGoodsExcludeShop =this.gddGoodsExcludeShop;			// 全店商品登録時商品非登録店舗フラグ
		cloneDto.gddLivemembersExcludeShop = this.gddLivemembersExcludeShop;	// 全店商品登録時LiveMembers非表示店舗フラグ
		cloneDto.totalTimeKbn = this.totalTimeKbn;						// トータル時間算出区分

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

	/**
	 * @return gddGoodsId
	 */
	@Column("gdd_goods_id")
	public String getGddGoodsId() {
		return gddGoodsId;
	}

	/**
	 * @param gddGoodsId 設定する gddGoodsId
	 */
	public void setGddGoodsId(String gddGoodsId) {
		this.gddGoodsId = gddGoodsId;
	}

	/**
	 * @return gddGoodsPrice
	 */
	@Column("gdd_goods_price")
	public Integer getGddGoodsPrice() {
		if(gddGoodsPrice == null){
			return 0;
		}else{
			return gddGoodsPrice;
		}
	}

	/**
	 * @param gddGoodsPrice 設定する gddGoodsPrice
	 */
	public void setGddGoodsPrice(Integer gddGoodsPrice) {
		this.gddGoodsPrice = gddGoodsPrice;
	}

	/**
	 * @return gddGoodsCost
	 */
	@Column("gdd_goods_cost")
	public Integer getGddGoodsCost() {
		if(gddGoodsCost == null){
			return 0;
		}else{
			return gddGoodsCost;
		}
	}

	/**
	 * @param gddGoodsCost 設定する gddGoodsCost
	 */
	public void setGddGoodsCost(Integer gddGoodsCost) {
		this.gddGoodsCost = gddGoodsCost;
	}

	/**
	 * @return gddManualPoint
	 */
	@Column("gdd_manual_point")
	public Integer getGddManualPoint() {
		return gddManualPoint;
	}

	/**
	 * @param gddManualPoint 設定する gddManualPoint
	 */
	public void setGddManualPoint(Integer gddManualPoint) {
		this.gddManualPoint = gddManualPoint;
	}

	/**
	 * @return gddPointKbn
	 */
	@Column("gdd_point_kbn")
	public String getGddPointKbn() {
		return gddPointKbn;
	}

	/**
	 * @param gddPointKbn 設定する gddPointKbn
	 */
	public void setGddPointKbn(String gddPointKbn) {
		this.gddPointKbn = gddPointKbn;
	}

	/**
	 * @return gddPriceInputFlg
	 */
	@Column("gdd_price_input_flg")
	public boolean isGddPriceInputFlg() {
		return gddPriceInputFlg;
	}

	/**
	 * @param gddPriceInputFlg 設定する gddPriceInputFlg
	 */
	public void setGddPriceInputFlg(boolean gddPriceInputFlg) {
		this.gddPriceInputFlg = gddPriceInputFlg;
	}


	/**
	 * @return gddSameGoodsWorkId
	 */
	@Column("gdd_same_goods_work_id")
	public String getGddSameGoodsWorkId() {
		return gddSameGoodsWorkId;
	}

	/**
	 * @param gddSameGoodsWorkId 設定する gddSameGoodsWorkId
	 */
	public void setGddSameGoodsWorkId(String gddSameGoodsWorkId) {
		this.gddSameGoodsWorkId = gddSameGoodsWorkId;
	}


	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param workingHours セットする workingHours
	 */
	public void setWorkingHours(Timestamp workingHours) {
		this.workingHours = workingHours;
	}

	/**
	 * @return workingHours
	 */
	@Column("working_hours")
	public Timestamp getWorkingHours() {
		return workingHours;
	}

	/**
	 * @param groupWorkingHours セットする groupWorkingHours
	 */
	public void setGroupWorkingHours(Timestamp groupWorkingHours) {
		this.groupWorkingHours = groupWorkingHours;
	}

	/**
	 * @return groupWorkingHours
	 */
	public Timestamp getGroupWorkingHours() {
		return groupWorkingHours;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName 設定する ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return ofNameDisp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}

	/**
	 * @param ofNameDisp 設定する ofNameDisp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}

	public String getGddPointKbnName() {
		return gddPointKbnName;
	}

	public void setGddPointKbnName(String gddPointKbnName) {
		this.gddPointKbnName = gddPointKbnName;
	}

	public String getGdsGoodsGroup() {
		return gdsGoodsGroup;
	}

	public void setGdsGoodsGroup(String gdsGoodsGroup) {
		this.gdsGoodsGroup = gdsGoodsGroup;
	}

	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
	}

	public String getGdsGoodsNameKana() {
		return gdsGoodsNameKana;
	}

	public void setGdsGoodsNameKana(String gdsGoodsNameKana) {
		this.gdsGoodsNameKana = gdsGoodsNameKana;
	}

	public String getGdsGoodsGroupName() {
		return gdsGoodsGroupName;
	}

	public void setGdsGoodsGroupName(String gdsGoodsGroupName) {
		this.gdsGoodsGroupName = gdsGoodsGroupName;
	}

	public String getGdsGoodsId() {
		return gdsGoodsId;
	}

	public void setGdsGoodsId(String gdsGoodsId) {
		this.gdsGoodsId = gdsGoodsId;
	}

	/**
	 * @return ofUsePosTerm
	 */
	public boolean isOfUsePosTerm() {
		return ofUsePosTerm;
	}

	/**
	 * @param ofUsePosTerm セットする ofUsePosTerm
	 */
	public void setOfUsePosTerm(boolean ofUsePosTerm) {
		this.ofUsePosTerm = ofUsePosTerm;
	}

	/**
	 * @return gddSupplierCd
	 */
	public Integer getGddSupplierCd() {
		return gddSupplierCd;
	}

	/**
	 * @param gddSupplierCd セットする gddSupplierCd
	 */
	public void setGddSupplierCd(Integer gddSupplierCd) {
		this.gddSupplierCd = gddSupplierCd;
	}

	/**
	 * @return gddSupplierName
	 */
	public String getGddSupplierName() {
		return gddSupplierName;
	}

	/**
	 * @param gddSupplierName セットする gddSupplierName
	 */
	public void setGddSupplierName(String gddSupplierName) {
		this.gddSupplierName = gddSupplierName;
	}

	/**
	 * @return gdsSalesKbn
	 */
	@Column("gds_sales_kbn")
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
	 * 店舗グループ名
	 * @return
	 */
	public String getTenpoGroupName() {
		return tenpoGroupName;
	}
	public void setTenpoGroupName(String tenpoGroupName) {
		this.tenpoGroupName = tenpoGroupName;
	}

	/**
	 * 店舗グループ区分
	 * @return
	 */
	public String getTenpoGroupKbn() {
		return tenpoGroupKbn;
	}
	public void setTenpoGroupKbn(String tenpoGroupKbn) {
		this.tenpoGroupKbn = tenpoGroupKbn;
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
	 * @return gdsPublicGoodsCd
	 */
	@Column("gds_public_goods_cd")
	public String getGdsPublicGoodsCd() {
		return gdsPublicGoodsCd;
	}

	/**
	 * @param gdsPublicGoodsCd セットする gdsPublicGoodsCd
	 */
	public void setGdsPublicGoodsCd(String gdsPublicGoodsCd) {
		this.gdsPublicGoodsCd = gdsPublicGoodsCd;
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
	 * @return abbreviateGoodsName
	 */
	@Column("gds_abbreviate_goods_name")
	public String getAbbreviateGoodsName() {
		return abbreviateGoodsName;
	}

	/**
	 * @param abbreviateGoodsName セットする abbreviateGoodsName
	 */
	public void setAbbreviateGoodsName(String abbreviateGoodsName) {
		this.abbreviateGoodsName = abbreviateGoodsName;
	}

//	/**
//	 * [未使用]全店商品登録時商品非登録店舗フラグ取得処理
//	 * @return 全店商品登録時商品非登録店舗フラグ
//	 */
//	public Boolean isGddGoodsExcludeShop() {
//		return gddGoodsExcludeShop;
//	}
//
//	/**
//	 * [未使用]全店商品登録時商品非登録店舗フラグ設定処理
//	 * @param gddGoodsExcludeShop 全店商品登録時商品非登録店舗フラグ
//	 */
//	public void setGddGoodsExcludeShop(Boolean gddGoodsExcludeShop) {
//		this.gddGoodsExcludeShop = gddGoodsExcludeShop;
//	}

	/**
	 * 全店商品登録時LiveMembers非表示店舗フラグ取得処理
	 * @return 全店商品登録時LiveMembers非表示店舗フラグ
	 */
	public Boolean isGddLivemembersExcludeShop() {
		return gddLivemembersExcludeShop;
	}

	/**
	 * 全店商品登録時LiveMembers非表示店舗フラグ設定処理
	 * @param gddLivemembersExcludeShop 全店商品登録時LiveMembers非表示店舗フラグ
	 */
	public void setGddLivemembersExcludeShop(Boolean gddLivemembersExcludeShop) {
		if (null == gddLivemembersExcludeShop) {
			// 未設定の場合は表示設定
			this.gddLivemembersExcludeShop = true;
		} else {
			// 設定されている場合は設定値をそのまま設定
			this.gddLivemembersExcludeShop = gddLivemembersExcludeShop;
		}
	}

	/**
	 * 商品税種別を取得
	 * @param gddGoodsPriceTax
	 */
	public String getGddGoodsPriceTax() {
		return gddGoodsPriceTax;
	}

	/**
	 * 商品税種別を設定
	 * @param gddGoodsPriceTax
	 */
	public void setGddGoodsPriceTax(String gddGoodsPriceTax) {
		this.gddGoodsPriceTax = gddGoodsPriceTax;
	}

	/**
	 * 商品税率を取得
	 * @param gddGoodsPriceTaxRate
	 */
	public Float getGddGoodsPriceTaxRate() {
		return gddGoodsPriceTaxRate;
	}

	/**
	 * 商品税率を設定
	 * @param gddGoodsPriceTaxRate
	 */
	public void setGddGoodsPriceTaxRate(Float gddGoodsPriceTaxRate) {
		this.gddGoodsPriceTaxRate = gddGoodsPriceTaxRate;
	}

	/**
	 * 商品個別消費税コードを取得
	 * @return gdsGoodsTaxCd
	 */
	@Column("gds_goods_tax_cd")
	public Integer getGdsGoodsTaxCd() {
		return gdsGoodsTaxCd;
	}

	/**
	 * 商品個別消費税コードを設定
	 * @param gdsGoodsTaxCd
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
	 * @return gddLastReservationTime
	 */
	@Column("gdd_last_reservation_time")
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
	 * @return totalTimeKbn
	 */
	@Column("total_time_kbn")
	public Boolean isTotalTimeKbn() {
		return totalTimeKbn;
	}

	/**
	 * @param totalTimeKbn セットする totalTimeKbn
	 */
	public void setTotalTimeKbn(Boolean totalTimeKbn) {
		this.totalTimeKbn = totalTimeKbn;
	}

	/**
	 * @return LiveMembersDispKbn
	 */
	@Column("livemembers_disp_kbn")
	public String getLiveMembersDispKbn() {
		return liveMembersDispKbn;
	}

	/**
	 * @param liveMembersDispKbn セットする liveMembersDispKbn
	 */
	public void setLiveMembersDispKbn(String liveMembersDispKbn) {
		this.liveMembersDispKbn = liveMembersDispKbn;
	}

	/**
	 * @return stkTaxKbn
	 */
	public String getStkTaxKbn() {
		return stkTaxKbn;
	}

	/**
	 * @param stkTaxKbn セットする stkTaxKbn
	 */
	public void setStkTaxKbn(String stkTaxKbn) {
		this.stkTaxKbn = stkTaxKbn;
	}

	/**
	 * @return vatReliefFlag
	 */
	public Boolean getVatReliefFlag() {
		return vatReliefFlag;
	}

	/**
	 * @param vatReliefFlag セットする vatReliefFlag
	 */
	public void setVatReliefFlag(Boolean vatReliefFlag) {
		this.vatReliefFlag = vatReliefFlag;
	}
}