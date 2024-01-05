/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.ProcessDetailsDao;
import jp.co.groony.hm.dto.ApproachGoodsDto;
import jp.co.groony.hm.dto.ChargeTicketsDto;
import jp.co.groony.hm.dto.ChmMaterialGroupExpDto;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.CourseTicketsDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsOptionMappingDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;
import jp.co.groony.hm.dto.MaterialExpDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ProcessDto;
import jp.co.groony.hm.dto.ReceiptGroupingGoodsDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 商品詳細
 * @author T.Anzawa
 *
 */
public class Hmma02402Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public String goodsId4Param;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 登録日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp regDate;
	/**
	 * 店舗グループ名称
	 */
	@PageScope
	public String tenpoGroupName;
	/**
	 * 商品グループ名称
	 */
	@PageScope
	public String goodsGroupName;
	/**
	 * 商品ID
	 */
	@PageScope
	public String goodsId;
	/**
	 * 公開商品コード
	 */
	@PageScope
	public String publicGoodsCd;
	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;
	/**
	 * 商品名フリガナ
	 */
	@PageScope
	public String goodsNameKana;
	/**
	 * 商品略称
	 */
	@PageScope
	public String abbreviateGoodsName;
	/**
	 * メーカー品番
	 */
	@PageScope
	public String manufacturerPartNumber;
	/**
	 * 商品金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer goodsPrice;
	/**
	 * 商品原価
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer goodsCost;
	/**
	 * ポイント区分名称
	 */
	@PageScope
	public String pointKbnName;
	/**
	 * 商品画像ファイル名
	 */
	@PageScope
	public String goodsImage;
	/**
	 * 原材料グループリスト
	 */
	@PageScope
	public List<ChmMaterialGroupExpDto> materialGroupItems;
	/**
	 * 原材料グループリスト項目（原材料グループ名称）
	 */
	@PageScope
	public String itemName;
	/**
	 * 原材料リスト
	 * ※原材料グループリストにネストされているリストです。
	 */
	@PageScope
	public List<MaterialExpDto> materialItems;
	/**
	 * 原材料リスト項目（原材料名）
	 */
	@PageScope
	public String matMaterialName;
	/**
	 * 原材料リスト項目（指定商品がこの原材料を使用しているかフラグ）
	 */
	@PageScope
	public boolean goodsUseFlg;
	/**
	 * 商品区分名称
	 */
	@PageScope
	public String goodsSalesKbnName;

	/**
	 * 商品個別消費税名称
	 */
	@PageScope
	public String goodsTaxName;

	/**
	 * ECサイト商品説明
	 * iframeに渡すためSubapplicationScope
	 */
	@SubapplicationScope
	public String goodsText;

	/**
	 * SD物販商品説明（テキスト形式）
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String sdGoodsText;

	/**
	 * SD物販商品説明（HTML形式）
	 * iframeに渡すためSubapplicationScope
	 */
	@SubapplicationScope
	public String sdGoodsTextHtml;

	/**
	 * 商品画像
	 */
	@PageScope
	public List<String> goodsImageItems;
	@PageScope
	public int goodsImageIndex;

	/**
	 * サムネイル画像URL
	 */
	@PageScope
	public String thumbnailImageUrl;

	/**
	 * 作業時間
	 */
	@PageScope
	public String workTimeDisp;

	/**
	 * 最終予約可能時間
	 */
	@PageScope
	public String lastReservationTimeDisp;

	/**
	 * 仕入先名
	 */
	@PageScope
	public String supplierName;
	/**
	 * 同一業務商品ID
	 */
	@PageScope
	public String sameGoodsWork;

	/**
	 * チケット合計回数
	 */
	@PageScope
	public Integer totalRound;

	/**
	 * チケット合計施術時間（分）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalWorkingMins;

	/**
	 * チケット合計利用金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalAvailablePrice;

	/**
	 * 一括用アプローチ商品一覧インデックス
	 */
	@PageScope
	public int lumpApproachGoodsDtoIndex;

	/**
	 * 特定機材
	 */
	@PageScope
	public List<GoodsSpecificEquipmentDto> goodsSpecificEquipmentItems;
	@PageScope
	public int goodsSpecificEquipmentIndex;

	/**
	 * 特定機材名
	 */
	@PageScope
	public String seEquipmentName;

	/**
	 * コースチケット施術名（特定機材）
	 */
	@PageScope
	public String ctdName;

	/**
	 * マンスリーチケット取扱い名（特定機器）
	 */
	@PageScope
	public String smmfgName;

	/**
	 * コースチケット回数（特定機材）
	 */
	@PageScope
	public Integer roundNo;

	/**
	 * 毎月チケット回数（特定機材）
	 */
	@PageScope
	public Integer mmfgdRoundNo;

	/**
	 * 工程
	 */
	@SubapplicationScope
	public List<ProcessDetailsDto> processDetailsItems;
	@PageScope
	public int processDetailsIndex;

	/**
	 * 工程名称
	 */
	@PageScope
	public String processName;

	/**
	 * 利用回数/月間
	 */
	@PageScope
	public Integer usageFrequency;
	/**
	 * 期限日
	 */
	@PageScope
	public Integer deadLine;
	/**
	 * 売上計上日
	 */
	@PageScope
	public Integer salesPostingDate;
	/**
	 * 分配率
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer moneyDivision;
	/**
	 * スコア
	 */
	@PageScope
	public Integer workPoint;
	/**
	 * 削除フラグ
	 */
	@PageScope
	public Boolean deleteFlg;

//TODO 変数
	public Integer goodsPrice024A7;

	/**
	 * 部門名
	 */
	@PageScope
	public String sectionName;
	
	/**
	 * 保険商品支払
	 */
	@PageScope
	public String insuranceFlag;

	/**
	 * 業務商品一覧インデックス
	 */
	@PageScope
	public int goodsWorkListIndex;

	/**
	 * 最低施術間隔（日数）
	 */
	@PageScope
	public Integer medicalIntervalDays;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
//	/**
//	 * 商品情報（更新用）
//	 */
//	@SubapplicationScope
//	public GoodsDto goodsDto4Upd;
	/**
	 * 工程情報
	 */
	@SubapplicationScope
	public ProcessDto processDto;
	/**
	 * 工程詳細情報
	 */
	@SubapplicationScope
	public ProcessDetailsDto processDetailsDto;
	/**
	 * 工程詳細Dao
	 */
	public ProcessDetailsDao processDetailsDao;
	/**
	 * 原材料グループリスト（更新用）
	 */
	@SubapplicationScope
	public List<ChmMaterialGroupExpDto> materialGroupItems4Upd;
	/**
	 * 汎用マスタDTO
	 */
	public HanyouMastDao hanyouMastDao;
	/**
	 * 月会費DTO
	 */
	public MonthlyMembershipFeeGoodsDto  monthlyMembershipFeeGoodsDto;

	/**
	 * 月会費商品DTO
	 */
	public MonthlyMembershipFeeGoodsDetailsDto monthlyMembershipFeeGoodsDetailsDto;


	/**
	 * 除外店舗オフィス名一覧（更新用）
	 */
	@SubapplicationScope
	public List<String> listExcludeOfficeName;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客グループごと金額の設定有り:true
	 */
	@PageScope
	public boolean gdsKokyakuGrpAmountFlg;

	/**
	 * ECサイトの契約有無
	 */
	@PageScope
	public boolean ecSiteAble;

	/**
	 * 商品フッタフリーペース
	 */
	@PageScope
	public String gdsFooterFreeSpace;

	/**
	 * 画像の有無
	 */
	@PageScope
	public boolean goodsImageFlg;
	/**
	 * 金額手動入力フラグ
	 */
	@PageScope
	public boolean priceInputFlg;

	/**
	 * ポイントシステム使用区分
	 */
	@PageScope
	public boolean pointSystem;

	/**
	 * ポイントシステム商品単位使用区分
	 */
	@PageScope
	public boolean pointSystemGoods;

	/**
	 * 売上区分フラグ
	 */
	@PageScope
	public boolean gdsSalesKbnFlg;

	/**
	 * 作業時間
	 */
	@PageScope
	public boolean workTimeFlg;

	/**
	 * 工程分配率（１：金額  ２：パーセント）
	 */
	@PageScope
	public Integer moneyDivisionKbn;

	/**
	 * 商品工程の有無
	 */
	@PageScope
	public boolean pocessExistsFlg;
	/**
	 * 対応商品
	 */
	public Integer taiouGoodsIndex;

	/**
	 * 追加オプション
	 * 対応商品
	 * 商品ID
	 */
	public String rltGoodsId;

	/**
	 * 追加オプション
	 * 対応商品
	 * 公開商品コード
	 */
	public String taiouPublicGoodsCd;

	/**
	 * 追加オプション
	 * 対応商品
	 * 商品グループ名称
	 */
	public String taiouGoodsGroupName;

	/**
	 * 追加オプション
	 * 対応商品
	 * 商品名
	 */
	public String taiouGoodsName;

	/**
	 * 追加オプション
	 * 対応商品
	 * 商品金額(税込)
	 */
	@NumberConverter(pattern="#,###")
	public Integer taiouGoodsPrice;
	/**
	 * 削除フラグ
	 */
	public Boolean taiouGoodsDeleteFlg;
	/**
	 * 商品金額フラグ（0：一括、1：店舗ごと）
	 */
	public Boolean taiouGoodsPriceFlg;

	/**
	 * 価格入力フラグ（ture：価格を入力する。false：価格固定）
	 */
	public Boolean taiouGoodsPriceInputFlg;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

	/**
	 * レセコン連携モード
	 */
	@PageScope
	public boolean rezeptLinkMode;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02402Logic hmma02402Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02402";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//画面入力パラメータチェック
		if(null == this.goodsId4Param){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//商品情報を取得し画面表示項目に設定

		//商品情報の取得
		this.goodsDto4Upd =
			this.hmma02402Logic.selGoodsById(this.getHansokuUserDto().getCompanyCd(), this.goodsId4Param);
		//編集権限の設定
		this.goodsDto4Upd.setEditFlg(this.isEditFlg(this.goodsDto4Upd.getTenpoGroupNo()));
		//領収書区分を設定 ※商品情報取得で一緒に設置するとnullの時に"0000000050"が入ったので分けて取得
		List<ReceiptGroupingGoodsDto> rggList = this.hmma02402Logic.receiptGroupingGoodsDao.selectByGoodsId(this.getHansokuUserDto().getCompanyCd(), this.goodsDto4Upd.getGdsGoodsId());
		if (rggList.size() > 0) {
			this.goodsDto4Upd.setReceiptGroupingCd(rggList.get(0).getReceiptGroupingCd());
		} else {
			this.goodsDto4Upd.setReceiptGroupingCd(null);
		}

		if(this.posRestrantFlg){
			//原材料グループリストの取得
			this.materialGroupItems4Upd =
				this.goodsLogic.selMaterialGroupItems(this.getHansokuUserDto().getCompanyCd(), this.goodsId4Param);
		}
		//商品詳細情報の取得
		this.goodsDetailsItems =
			this.goodsLogic.selGoodsDetailsWorkingHoursByTenpoGroup(
					goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId(), goodsDto4Upd.getGdsGoodsGroup(), goodsDto4Upd.getTenpoGroupNo());

		//アプローチ商品の取得
		approachGoodsItems = hmma02402Logic.getApproachGoodsDtoList(goodsDto4Upd.getTenpoGroupNo(), goodsDto4Upd.getGdsGoodsId());

		//紐付業務商品の取得
		goodsWorkLinkItems = hmma02402Logic.getGoodsWorkLinkDtoList(goodsDto4Upd.getTenpoGroupNo(), goodsDto4Upd.getGdsGoodsId());

		//画面情報の初期設定
		this.setInitPageInfo();

		this.pointSystem = this.hmma02402Logic.getPointSystem(this.goodsDto4Upd.getCompanyCd());

		this.pointSystemGoods = this.hmma02402Logic.getPointSystemGoods(this.goodsDto4Upd.getCompanyCd(), this.goodsDto4Upd.getTenpoGroupNo());

		//コースチケットの取得
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(goodsDto4Upd.getGdsTicketKbn())
				&& !this.ticketAccountInputFlg) {
			CourseTicketsDto courseTicketsDto = goodsLogic.getCourseTicketsDto(this.getHansokuUserDto().getCompanyCd(), this.goodsId4Param);

			if (courseTicketsDto != null) {

				//コースチケット利用期限
				limitDays = courseTicketsDto.getLimitDays();
				if (limitDays != null && limitDays > 0) {
					limitDaysFlg = true;
				} else {
					//無期限
					limitDaysFlg = false;
					limitDays = null;
				}

				Integer officeCd = 0;
				if (null != goodsDetailsItems && goodsDetailsItems.size() > 0) {
					officeCd = goodsDetailsItems.get(0).getOfficeCd();
				}
				//コースチケット詳細の取得
				courseTicketsDetailsDtoItems = goodsLogic.getCourseTicketsDetailsDtoList(this.getHansokuUserDto().getCompanyCd(), officeCd, this.goodsId4Param);
				//チケット合計回数
				totalRound = courseTicketsDetailsDtoItems.size();
				totalWorkingMins = 0;
				totalAvailablePrice = 0;
				for (CourseTicketsDetailsDto courseTicketsDetailsDto : this.courseTicketsDetailsDtoItems) {
					//チケット合計施術時間（分）
					courseTicketsDetailsDto.setInputWorkingMins(GrDate.TimestampToMinute(courseTicketsDetailsDto.getWorkingMins()));
					totalWorkingMins += courseTicketsDetailsDto.getInputWorkingMins();
					//チケット合計利用金額
					totalAvailablePrice += courseTicketsDetailsDto.getAvailablePrice();
				}

				//コースチケット特定機材設定範囲
				this.goodsEquipmentSettingFlg = courseTicketsDto.getGoodsEquipmentSettingFlg();
			}

		//チャージチケット
		} else if (HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(goodsDto4Upd.getGdsTicketKbn()) ) {

			ChargeTicketsDto chargeTicketsDto = goodsLogic.getChargeTicketsDto(this.getHansokuUserDto().getCompanyCd(), this.goodsId4Param);

			if (chargeTicketsDto != null) {

				//コースチケット利用期限
				chargeLimitDays = chargeTicketsDto.getLimitDays();
				if (chargeLimitDays != null && chargeLimitDays > 0) {
					chargeLimitDaysFlg = true;
				} else {
					//無期限
					chargeLimitDaysFlg = false;
					chargeLimitDays = null;
				}
				insuranceFlag=chargeTicketsDto.getInsuranceFlag();
				chargeInitialGoodsPrice = chargeTicketsDto.getInitialGoodsPrice();
				chargeInitialAvailablePrice = chargeTicketsDto.getInitialAvailablePrice();
			}


		//月会費
		} else if (HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(goodsDto4Upd.getGdsTicketKbn())) {
			MonthlyMembershipFeeGoodsDto monthlyMembershipFeeGoodsDto =
					this.hmma02402Logic.getMonthlyMembershipFeeGoodsDto(goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId());
			//期限日
			deadLine = monthlyMembershipFeeGoodsDto.getDeadLine();
			//利用回数/月間
			usageFrequency = monthlyMembershipFeeGoodsDto.getUsageFrequency();
			//売上計上日
			salesPostingDate = monthlyMembershipFeeGoodsDto.getSalesPostingDates();

			//月会費商品特定機材設定範囲
			this.mmgoodsEquipmentSettingFlg = monthlyMembershipFeeGoodsDto.getGoodsEquipmentSettingFlg();
		}


		//工程の取得
		this.processDetailsItems = null;
		if (this.goodsDetailsItems != null) {

			List<ProcessDetailsDto> pdList = null;

			for( GoodsDetailsDto gdDto: this.goodsDetailsItems) {

				pdList = processDetailsDao.getProcessListByGoodsIdAndOfficeCd(
						gdDto.getCompanyCd(), gdDto.getOfficeCd(), gdDto.getGddGoodsId());
				gdDto.setProcessDetailsItems(null);

				if (pdList != null && pdList.size() > 0) {

					//編集時にHmma02406aで工程金額が表示されないので修正
					for (ProcessDetailsDto processDetailsDto : pdList) {
						//円
						if (HmConst.MONEY_DIVISION_PRICE.equals(processDetailsDto.getMoneyDivisionKbn())) {
							processDetailsDto.setMoney(processDetailsDto.getMoneyDivision());
						} else {
						//%
							processDetailsDto.setDivision(processDetailsDto.getMoneyDivision());
						}
					}

					if(HmConst.REGISTER_ALL.endsWith(pdList.get(0).getProcessSetFlg())) {

						this.processDetailsItems = pdList;
						break;

					} else {

						gdDto.setProcessDetailsItems(pdList);

					}
				}
			}
		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma02402Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//ECサイトの契約有無
		ecSiteAble = hmma02402Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());

		//サムネイル画像
		if(!GrStr.isBlank(this.goodsDto4Upd.getGdsGoodsImage())){

			thumbnailImageUrl =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				goodsDto4Upd.getCompanyCd() + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				goodsDto4Upd.getGdsGoodsId() + File.separator +
				HmConst.GOODS_IMG_FOLDER_NAME + File.separator + goodsDto4Upd.getGdsGoodsImage();

		}

		//詳細画像
		goodsImageItems = hmma02402Logic.getImageFileList(goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId());

		if (HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(goodsDto4Upd.getGdsTicketKbn()) || HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(goodsDto4Upd.getGdsTicketKbn())) {
			//特定機材
			this.goodsSpecificEquipmentItems = hmma02402Logic.getGoodsSpecificEquipmentDtoList(goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId());
		}

		if (HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(goodsDto4Upd.getGdsTicketKbn())) {
			//特定機材
			this.goodsSpecificEquipmentItems = hmma02402Logic.getMmGoodsSpecificEquipmentDtoList(goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId());
		}

		//オプション商品
		if (this.isCustomizeOMG()) {
			this.taiouGoodsItems = this.hmma02402Logic.getTaiouGoodsList(goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId(), goodsDto4Upd.getTenpoGroupNo());
			if (this.taiouGoodsItems != null
					&& this.taiouGoodsItems.size() > 0) {
				this.optionCheck = true;
			} else {
				this.optionCheck = false;
			}
		}

		//商品個別消費税
		this.goodsTaxName = this.hmma02402Logic.getGoodsTaxName(this);

		//レセコン連携モードの取得
		this.rezeptLinkMode = this.hmma02402Logic.getRezeptLinkMode(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender() throws IOException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//権限設定
		this.setAuthority();

		//レイアウト情報設定
		this.setInfoForLayout();

		//商品工程の有無
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsDto4Upd.getGdsSalesKbn())
				&& (HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(this.gdsTicketKbn)
						|| HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(this.gdsTicketKbn))) {
			this.pocessExistsFlg = true;
		} else {
			this.pocessExistsFlg = false;
		}

		return null;
	}

	/**
	 * 画面情報設定
	 */
	private void setInitPageInfo() throws IOException {

		GoodsDetailsDto gdDto = new GoodsDetailsDto();

		//一括設定用に商品明細の最初のレコードの情報を設定
		if (this.goodsDetailsItems != null && this.goodsDetailsItems.size() > 0) {
			gdDto = this.goodsDetailsItems.get(0);
		}

		//画面表示情報
		this.regDate = this.goodsDto4Upd.getRegDate();
		this.tenpoGroupName = this.goodsDto4Upd.getTenpoGroupName();
		this.goodsGroupName = this.goodsDto4Upd.getGdsGoodsGroupName();
		this.goodsId = this.goodsDto4Upd.getGdsGoodsId();
		this.publicGoodsCd = this.goodsDto4Upd.getGdsPublicGoodsCd();
		this.goodsName = this.goodsDto4Upd.getGdsGoodsName();
		this.goodsNameKana = this.goodsDto4Upd.getGdsGoodsNameKana();
		this.abbreviateGoodsName = this.goodsDto4Upd.getGdsAbbreviateGoodsName();
		this.manufacturerPartNumber = this.goodsDto4Upd.getGdsManufacturerPartNumber();

		//商品金額
		this.gdsGoodsPriceFlg = this.goodsDto4Upd.getGdsGoodsPriceFlg();
		if (HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg)) {
			this.priceInputFlg = gdDto.isGddPriceInputFlg();
			this.goodsPrice = gdDto.getGddGoodsPrice();
		}
		if(HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(goodsDto4Upd.getGdsTicketKbn())) {
			this.ticketAccountInputFlg = this.priceInputFlg;
		}
		//商品原価
		this.goodsCost = gdDto.getGddGoodsCost();

		//除外店舗を全店にすると、商品詳細が存在しないため「会計時入力」フラグが取れない
		//当該商品がコースチケットでコースチケットテーブルにデータが存在しなければ、会計時入力とする
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(goodsDto4Upd.getGdsTicketKbn()) &&
				(this.goodsDetailsItems == null || this.goodsDetailsItems.size() == 0) && !this.ticketAccountInputFlg) {
			if (!this.hmma02402Logic.isExistsCourseTicket(this.getHansokuUserDto().getCompanyCd(), this.goodsId)) {
				this.ticketAccountInputFlg = true;
			}
		}

		//アプローチ商品
		this.gdsApproachFlg = this.goodsDto4Upd.getGdsApproachFlg();
		if (HmConst.REGISTER_ALL.equals(this.gdsApproachFlg)) {

			if (approachGoodsItems != null && approachGoodsItems.size() > 0) {
				lumpApproachGoodsDtoItems = approachGoodsItems.get(0).getOfficeApproachGoodsItems();
			}
		}

		//商品画像
		this.goodsImage = this.goodsDto4Upd.getGdsGoodsImage();
		this.goodsImageFlg = false;
		if(!GrStr.isBlank(this.goodsDto4Upd.getGdsGoodsImage())){
			this.goodsImageFlg = true;
		}

		//ポイント
		this.gdsPointFlg = this.goodsDto4Upd.getGdsPointFlg();
		if (HmConst.REGISTER_ALL.equals(this.gdsPointFlg)) {
			if(HmConst.GOODS_POINTKBN_NO.equals(gdDto.getGddPointKbn())
					|| HmConst.GOODS_POINTKBN_AUTO.equals(gdDto.getGddPointKbn())){
				this.pointKbnName =
					this.hanyouMastDao.selectById("0240000004",gdDto.getGddPointKbn()).getItemName();
			}
		}

		//売上区分名称
		this.goodsSalesKbnName = this.goodsDto4Upd.getGdsSalesKbnName();

		// 売上区分フラグ
		if( HmConst.GOODS_SALES_KBN_TECH.contains(this.goodsDto4Upd.getGdsSalesKbn()) ) {
			this.gdsSalesKbnFlg = true;	// 売上区分 技術
		} else {
			this.gdsSalesKbnFlg = false;	// 売上区分 技術以外(店販)
		}

		this.recomendFlg = this.goodsDto4Upd.isGdsRecomendFlg();

		if(this.posRestrantFlg){
			//原材料グループリストを表示用リストにコピー
			this.materialGroupItems = new ArrayList<ChmMaterialGroupExpDto>();
			for(ChmMaterialGroupExpDto cmgDto : (List<ChmMaterialGroupExpDto>) this.materialGroupItems4Upd){
				this.materialGroupItems.add(cmgDto.clone());
			}
		}

		//ECサイト商品説明
		goodsText = goodsDto4Upd.getGdsGoodsText();

		//商品フッタフリーペース
		gdsFooterFreeSpace = goodsDto4Upd.getGdsFooterFreeSpace();

		//SD物販商品説明文 形式区分(1:テキスト、2:html)
		gdsSdGoodsTextKbn = goodsDto4Upd.getGdsSdGoodsTextKbn();

		//HTML形式
		if (this.isSdGoodsDiscriptionTextHtml()) {

			sdGoodsTextHtml = goodsDto4Upd.getGdsSdGoodsText();
		//テキスト形式
		} else {

			sdGoodsText = goodsDto4Upd.getGdsSdGoodsText();
		}

    	//顧客グループごと金額の設定有り:true
    	gdsKokyakuGrpAmountFlg = goodsDto4Upd.isGdsKokyakuGrpAmountFlg();


    	// 作業時間
    	if(true != this.gdsSalesKbnFlg) {
    		// 売上区分が技術以外
	    	this.workTimeFlg = true;	// 一括
    	} else {
	    	this.workTimeFlg = true;	// 一括
	    	Timestamp workTime = null;
	    	Timestamp lastReservationTime = null;
			int cnt = 0;
			for(GoodsDetailsDto detailDto : this.goodsDetailsItems) {
				if(0 == cnt) {
					workTime = detailDto.getWorkingHours();
					lastReservationTime = detailDto.getGddLastReservationTime();
					cnt++;
					continue;
				}
				Timestamp compTime = detailDto.getWorkingHours();
				Timestamp compReserveTime = detailDto.getGddLastReservationTime();
				if(null == workTime && null == compTime && null == lastReservationTime && null == compReserveTime)
					continue;
				if((null == workTime && null != compTime) || (null == lastReservationTime && null != compReserveTime)) {
			    	this.workTimeFlg = false;	// 店舗ごと
					break;
				}
				if((null != workTime && null == compTime) || (null != lastReservationTime && null == compReserveTime)) {
					this.workTimeFlg = false;	// 店舗ごと
					break;
				}
				if(null != workTime && null != compTime && true != workTime.equals(compTime)) {
					this.workTimeFlg = false;	// 店舗ごと
					break;
				}
				if(null != lastReservationTime && null != compReserveTime && true != lastReservationTime.equals(compReserveTime)) {
					this.workTimeFlg = false;	// 店舗ごと
					break;
				}
				cnt++;
			}
			if(null == workTime) {
				this.workTimeDisp = "設定なし";
			} else {
				this.workTimeDisp = GrDate.timestampToStr(workTime, "HH:mm");
			}

			if(null == lastReservationTime) {
				this.lastReservationTimeDisp = "設定なし";
			} else {
				this.lastReservationTimeDisp = GrDate.timestampToStr(lastReservationTime, "HH:mm");
			}
    	}

		//仕入先
		this.gdsSupplierFlg = this.goodsDto4Upd.getGdsSupplierFlg();
		if (HmConst.REGISTER_ALL.equals(this.gdsSupplierFlg)) {
			this.supplierName = gdDto.getGddSupplierName();
		}

		//同一商品
		String goodsWorkId	= gdDto.getGddSameGoodsWorkId();
		if (null != goodsWorkId && true != goodsWorkId.equals(0) ) {
			GoodsWorkDto goodsWorkDto	= this.goodsWorkLogic.selGoodsWorkById(this.getHansokuUserDto().getCompanyCd(), goodsWorkId);
			if ( null != goodsWorkDto ) {
				this.sameGoodsWork	=  goodsWorkDto.getGwPublicGoodsCd() + "：" + goodsWorkDto.getGwGoodsWorkName();
			}
		}

		//チケット（回数券）区分
		gdsTicketKbn = goodsDto4Upd.getGdsTicketKbn();

		//頭金最低金額
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn)) {

			courseGdsHandselMin = goodsDto4Upd.getGdsHandselMin();
		} else if (HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(gdsTicketKbn)) {

			chargeGdsHandselMin = goodsDto4Upd.getGdsHandselMin();
		}

		this.gdsServiceDispFlg = goodsDto4Upd.getGdsServiceDispFlg();

		//サービス表示区分
		gdsServiceDispKbn = goodsDto4Upd.isGdsServiceDispKbn();
		//帳票区分
		gdsReportKbn = goodsDto4Upd.getGdsReportKbn();

		if (HmConst.TENPO_GROUP_NAME_ALL.equals(this.tenpoGroupName)) {
			this.listExcludeOfficeName = new ArrayList<String>();
			List<FormListDto> tgList = this.tenpoGroupLogic.getExcludeShopNameList(this.getHansokuUserDto().getCompanyCd(), this.goodsId4Param, "1");
			for (FormListDto dto : tgList) {
				this.listExcludeOfficeName.add(dto.getLabel());
			}
			strExcludeShopList = StringUtils.join((String[])this.listExcludeOfficeName.toArray(new String[0]), "／");
		}

		//部門名
		this.sectionName = this.goodsDto4Upd.getSectionName();

		// トータル時間算出フラグ（0：一括、1：店舗ごと）
		totalTimeFlg = goodsDto4Upd.getTotalTimeFlg();

		// トータル時間算出区分(true:設定する、false:設定しない)
		totalTimeKbn = gdDto.isTotalTimeKbn();
		// 業務商品
		this.goodsWorkLinkFlg = this.goodsDto4Upd.getGoodsWorkLinkFlg();
		if (HmConst.REGISTER_ALL.equals(this.goodsWorkLinkFlg)) {

			if (goodsWorkLinkItems != null && goodsWorkLinkItems.size() > 0) {
			    goodsWorkListItems = goodsWorkLinkItems.get(0).getGoodsWorkDtoItems();
			}
		}

		// 最低施術間隔（日数）
		this.medicalIntervalDays = goodsDto4Upd.getMedicalIntervalDays();
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02400() {

		//一覧画面に遷移
		return Hmma02400Page.class;
	}

	/**
	 * 編集画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809
			             + ",listExcludeOfficeName"+ ",goodsId4Param"+ ",goodsWorkLinkItems"+ ",goodsDto4Upd")
	public Class<?> doHmma02403() {

		this.tenpoGroupNameHid = this.tenpoGroupName;

		// オプション商品の存在チェック
		if (this.isCustomizeOMG()) {
			if (this.taiouGoodsItems != null
					&& this.taiouGoodsItems.size() > 0) {
				this.optionCheck = false;
				for (GoodsOptionMappingDto dto : this.taiouGoodsItems) {
					if(!dto.isTaiouGoodsDeleteFlg()) {
						this.optionCheck = true;
						break;
					}
				}
			} else {
				this.optionCheck = false;
			}
		}
		//編修画面に遷移
		return Hmma02403Page.class;
	}

	/**
	 * 画像ファイル参照ボタン
	 * @return
	 * @throws IOException
	 */
	public Class<?> doRefImageFile() throws IOException{

		this.refGoodsImageFile(this.goodsDto4Upd);

		return null;
	}

	/**
	 * 店舗グループNOから編集可能商品かを求める
	 * @param tenpoGroupNo
	 * @return
	 */
	private boolean isEditFlg(Integer tenpoGroupNo){
		//自店舗の権限内にある店舗一覧を取得する。
		List<TenpoGroupDto> childList =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(), true, true, true);

		for(TenpoGroupDto tgDto:childList){
			if(tgDto.getTenpoGroupNo().equals(tenpoGroupNo)) return true;
		}

		return false;
	}

	/**
	 * 編集ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02403Disabled() throws IOException{

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02403")
				|| !this.goodsDto4Upd.isEditFlg()){
			return true;
		}
		return false;
	}

//	/**
//	 * 編集ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 * @throws IOException
//	 */
//	public boolean getDoHmma02403LinkDisabled() throws IOException{
//
//		//権限チェック
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02403")
//				|| !this.goodsDto4Upd.isEditFlg()){
//			return true;
//		}
//		return false;
//	}

	/**
	 * 編集ボタン 活性・不活性化によるクラス指定
	 * @return
	 * @throws IOException
	 */
	public String getDoHmma02403LinkStyleClass() throws IOException{

		if (this.getDoHmma02403Disabled()) {
			return "btn btn_5c_disabled centerAuto";
		} else {
			return "btn btn_5c centerAuto";
		}

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 業務商品紐付-店舗選択
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",goodsWorkLinkItems, goodsDto4Upd, goodsId4Param")
	public Class<?> doHmma024D4() {

		//商品価格画面に遷移
		return Hmma024D4Page.class;
	}

	/**
	 * トータル時間算出-設定(店舗ごと)

	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",goodsWorkLinkItems, goodsDto4Upd, goodsId4Param")
	public Class<?> doHmma024D2() {

		//商品価格画面に遷移
		return Hmma024D2Page.class;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ								*/
	/*----------------------------------------------*/
		/**
		 * 工程詳細にonclickイベントを設定
		 * @return
		 */
		public String getDoHmma024A7Onclick() {

			return "callHmma024A7('" + goodsDto4Upd.getGdsGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + ");";
		}
		/**
		 * 商品金額詳細にonclickイベントを設定
		 * @return
		 */
		public String getDoHmma02410Onclick() {

			return "callHmma02410('" + goodsDto4Upd.getGdsGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + ");";
		}

		/**
		 * アプローチ商品詳細にonclickイベントを設定
		 * @return
		 */
		public String getDoHmma02473Onclick() {

			return "callHmma02473('" + goodsDto4Upd.getGdsGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + ");";
		}
		/**
		 * 顧客グループごと商品金額詳細にonclickイベントを設定
		 * @return
		 */
		public String getDoHmma02424Onclick() {

			return "callHmma02424('" + goodsDto4Upd.getGdsGoodsId() + "','" + goodsDto4Upd.getGdsGoodsName() + "');";
		}
		/**
		 * ポイント詳細にonclickイベントを設定
		 * @return
		 */
		public String getDoHmma02411Onclick() {

			return "callHmma02411('" + goodsDto4Upd.getGdsGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + ");";
		}
		/**
		 * セール詳細にonclickイベントを設定
		 * @return
		 */
		public String getDoHmma02412Onclick() {

			return "callHmma02412('" + goodsDto4Upd.getGdsGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + ");";
		}
		/**
		 * タイムセール詳細にonclickイベントを設定
		 * @return
		 */
		public String getDoHmma02413Onclick() {

			return "callHmma02413('" + goodsDto4Upd.getGdsGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + ");";
		}

		/**
		 * 作業時間 onclickイベントを設定
		 * @return
		 */
		public String getDoHmma02415Onclick() {

			return "callHmma02415('" + goodsDto4Upd.getGdsGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + ");";
		}

		/**
		 * 仕入先 onclickイベントを設定
		 * @return
		 */
		public String getDoHmma02419Onclick() {

			return "callHmma02419('" + goodsDto4Upd.getGdsGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + "," + goodsDto4Upd.getGdsSalesKbn() + ");";
		}
		/**
		 * トータル時間算出詳細にonclickイベントを設定
		 * @return
		 */
		public String getDoHmma024D8Onclick() {

			return "callHmma024D8('" + goodsDto4Upd.getGdsGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + ");";
		}
		/**
		 * 業務商品紐付詳細にonclickイベントを設定
		 * @return
		 */
		public String getDoHmma024D9Onclick() {

			return "callHmma024D9('" + goodsDto4Upd.getGdsGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + ");";
		}

	/**
	 * Live Membersへの表示設定 onclickイベントを設定
	 * @return
	 */
	public String getDoHmma02428Onclick() {

		return "callHmma02428('" + goodsDto4Upd.getGdsGoodsId() + "');";
	}

	/**
	 * サムネイル画像のurl
	 * @return
	 */
	public String getthumbnailImageSrc(){

		return thumbnailImageUrl+"?"+GrStr.getRandomStr();
	}

	/**
	 * 詳細画像のurl
	 * @return
	 */
	public String getGoodsImageSrc(){

		return goodsImageItems.get(goodsImageIndex);
	}

	/**
	 * ECサイト商品説明の有無
	 * @return
	 */
	public boolean isGoodsTextNotNull() {
		if (GrStr.isBlank(goodsText)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 商品フッタフリーペースの有無
	 * @return
	 */
	public boolean isGdsFooterFreeSpaceNotNull() {
		if (GrStr.isBlank(gdsFooterFreeSpace)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * SD物販商品説明の有無
	 * @return
	 */
	public boolean isSdGoodsTextNotNull() {

		//HTML形式
		if (this.isSdGoodsDiscriptionTextHtml()) {

			return !GrStr.isBlank(sdGoodsTextHtml);
		//テキスト形式
		} else {
			return !GrStr.isBlank(sdGoodsText);
		}

	}

	/**
	 * 詳細画像の有無
	 * @return
	 */
	public boolean isGoodsImageListNotNull() {

		if (goodsImageItems != null && goodsImageItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * コースチケットか否か
	 * @return
	 */
	public boolean isCourseTicket() {

		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(goodsDto4Upd.getGdsTicketKbn()) ) {
			return true;
		} else {
			return false;
		}
	}
	/**
	 *月会費チケットか否か
	 * @return
	 */
	public boolean isMonthlySubscription() {

		if (HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(goodsDto4Upd.getGdsTicketKbn()) ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * コースチケット利用期限の有無
	 * @return
	 */
	public boolean isCourseTicketLimit() {

		if (limitDays != null && limitDays > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * チャージチケットか否か
	 * @return
	 */
	public boolean isChargeTicket() {

		if (HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(goodsDto4Upd.getGdsTicketKbn()) ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * チャージチケット利用期限の有無
	 * @return
	 */
	public boolean isChargeTicketLimit() {

		if (chargeLimitDays != null && chargeLimitDays > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 帳票区分名
	 * @return
	 */
	public String getGdsReportKbnName() {
		if (goodsDto4Upd.getGdsReportKbn() != null) {

			return GrStr.convNull(hmCommonLogic.getItemName(HmConst.HCD_GDS_REPORT_KBN, goodsDto4Upd.getGdsReportKbn()), goodsDto4Upd.getGdsReportKbn());
		} else {
			return "";
		}
	}

	/**
	 * 診療区分名
	 * @return
	 */
	public String getMedicalKbnName() {
		if (goodsDto4Upd.getMedicalKbn() != null) {

			return GrStr.convNull(hmCommonLogic.getItemName(HmConst.HCD_MEDICAL_KBN, goodsDto4Upd.getMedicalKbn()), goodsDto4Upd.getMedicalKbn());
		} else {
			return "";
		}
	}

	/**
	 * 実費・物販区分名
	 * @return
	 */
	public String getActualExpenseGoodsSaleKbnName() {
		if (goodsDto4Upd.getActualExpenseGoodsSaleKbn() != null) {

			return GrStr.convNull(hmCommonLogic.getItemName(HmConst.HCD_ACTUAL_EXPENSE_GOODS_SALE_KBN, goodsDto4Upd.getActualExpenseGoodsSaleKbn()), goodsDto4Upd.getActualExpenseGoodsSaleKbn());
		} else {
			return "";
		}
	}

	/**
	 * 領収書区分名
	 * @return
	 */
	public String getReceiptGroupingCdName() {
		if (goodsDto4Upd.getReceiptGroupingCd() != null) {

			return GrStr.convNull(hmCommonLogic.getItemNameCHanyouMast(this.hansokuUserDto.getCompanyCd(), HmConst.SALES_GROUPING_CD_RECEIPT_ITEM_TITLE, goodsDto4Upd.getReceiptGroupingCd()), goodsDto4Upd.getReceiptGroupingCd());
		} else {
			return "";
		}
	}

	/**
	 * アプローチ商品の有無
	 */
	public boolean isExistsApproachGoods() {

		if (approachGoodsItems != null && approachGoodsItems.size() > 0) {
			int acnt = 0;
    		for (ApproachGoodsDto approachGoodsDto : approachGoodsItems) {
    			if (approachGoodsDto.getOfficeApproachGoodsItems() != null && approachGoodsDto.getOfficeApproachGoodsItems().size() > 0) {
    				acnt++;
    			}
    		}
    		if (acnt > 0) {
    			return true;
    		} else {
    			return false;
    		}
		} else {
			return false;
		}
	}

	/**
	 * アプローチ商品が一括設定か否か
	 * @return
	 */
	public boolean isApproachGoodsAll() {
		if (HmConst.REGISTER_ALL.equals(gdsApproachFlg)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * アプローチ商品名
	 * @return
	 */
	public String getapproachGoodsNameDsp() {
		return lumpApproachGoodsDtoItems.get(lumpApproachGoodsDtoIndex).getGdsGoodsName();
	}

	/**
	 * アプローチ商品一覧の最後か否か
	 * @return
	 */
	public boolean isLastlumpApproachGoodsDtoItems() {

		if (lumpApproachGoodsDtoItems == null) {
			return true;
		}
		if (lumpApproachGoodsDtoItems.size()-1 == lumpApproachGoodsDtoIndex) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 売上区分アイコン
	 * @return
	 */
	public String getgoodsSalesKbnIconStyleClass() {

		if (this.goodsDto4Upd == null) {
			return "";
		}
		// 売上区分フラグ
		if( HmConst.GOODS_SALES_KBN_TECH.contains(this.goodsDto4Upd.getGdsSalesKbn()) ) {
			return "icoItemTeq fleft";		// 売上区分 技術
		} else {
			return "icoItemGoods fleft";	// 売上区分 技術以外(店販)
		}
	}

	/**
	 * 特定機材の有無
	 *
	 * @return
	 */
	public boolean isExistGoodsEquipment() {

		if (goodsSpecificEquipmentItems != null && goodsSpecificEquipmentItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * コースチケット施術名（特定機材）の有無
	 *
	 * @return
	 */
	public boolean isExistctdName() {

		if (GrStr.isBlank(goodsSpecificEquipmentItems.get(goodsSpecificEquipmentIndex).getCtdName())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 月額券取扱名義（特定設備）の有無.
	 *
	 * @return
	 */
	public boolean isExistsmmfgName() {

		if (GrStr.isBlank(goodsSpecificEquipmentItems.get(goodsSpecificEquipmentIndex).getSmmfgName())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 金額分配率区分が「円」の場合にtrue
	 *
	 * @return
	 */
	public boolean isMoneyDivisionMoney() {
		if (HmConst.MONEY_DIVISION_PRICE.equals(this.moneyDivisionKbn)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 金額分配率区分が「%」の場合にtrue
	 *
	 * @return
	 */
	public boolean isMoneyDivisionDivision() {
		if (HmConst.MONEY_DIVISION_PERCENT.equals(this.moneyDivisionKbn)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 金額分配率が null以外はtrue
	 *
	 * @return
	 */
	public boolean isMoneyDivisionValue() {
		if (this.moneyDivision != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 作業ポイントが null以外はtrue
	 *
	 * @return
	 */
	public boolean isWorkPointValue() {
		if (this.workPoint != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02616Onclick() {

		return "callHmma02616('" + this.taiouGoodsItems.get(taiouGoodsIndex).getRltGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + ");";
	}

	/**
	 * 除外店舗名
	 *
	 * @return String
	 */
	public String getexcludeShopNameDsp() {

		return strExcludeShopList;
	}

	/**
	 * 除外店舗の有無
	 *
	 * @return boolean
	 */
	public boolean isExistsexcludeShopDtoItems() {

		if (strExcludeShopList != null && strExcludeShopList.length() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品個別消費税名称の有無
	 *
	 * @return
	 */
	public boolean isExistsGoodsTaxCd() {

		if (this.goodsTaxName != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}

	/**
	 * 商品部門の有無
	 *
	 * @return
	 */
	public boolean isExistsGoodsSection() {
		if (!GrStr.isBlank(this.sectionName)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 保険診療区分必要か否か
	 * @return
	 */
	public boolean isNeedHealthInsuranceTreatmentKbn(){
		if(this.rezeptLinkMode){
			return true;
		}

		if(this.isCustomizeNotKeizAndJyusei()){
			return true;
		}

		return false;
	}

	/**
	 * トータル時間算出設定
	 * @return
	 */
	public boolean isTotalTimeKbnSet() {
		if(this.goodsDetailsItems != null && this.goodsDetailsItems.size() > 0 && this.goodsDetailsItems.get(0).isTotalTimeKbn()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * トータル時間算出区分
	 * @return
	 */
	public boolean isTotalTimeKbn() {
		if (goodsDto4Upd != null && "0".equals(goodsDto4Upd.getTotalTimeFlg())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 紐付業務商品の有無
	 */
	public boolean isExistsGoodsWorkLink() {

		if (goodsWorkLinkItems != null && goodsWorkLinkItems.size() > 0) {
			int acnt = 0;
    		for (GoodsWorkLinkDto gwlDto : goodsWorkLinkItems) {
    			if (gwlDto.getGoodsWorkDtoItems() != null && gwlDto.getGoodsWorkDtoItems().size() > 0) {
    				acnt++;
    			}
    		}
    		if (acnt > 0) {
    			return true;
    		} else {
    			return false;
    		}
		} else {
			return false;
		}
	}

	/**
	 * 紐付業務商品が一括設定か否か
	 * @return
	 */
	public boolean isGoodsWorkLinkAll() {
		if (HmConst.REGISTER_ALL.equals(goodsWorkLinkFlg)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 紐付業務商品名
	 * @return
	 */
	public String getgoodsWorkNameDsp() {
		return goodsWorkListItems.get(goodsWorkListIndex).getGwGoodsWorkName();
	}

	/**
	 * 紐付業務商品商品一覧の最後か否か
	 * @return
	 */
	public boolean isLastlumpGoodsWorkDtoItems() {

		if (goodsWorkListItems == null) {
			return true;
		}
		if (goodsWorkListItems.size()-1 == goodsWorkListIndex) {
			return true;
		} else {
			return false;
		}
	}

	public String getTechItemDispStyle() {
		boolean result = true;
		result &= HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsDto4Upd.getGdsSalesKbn());
		result &= (HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(this.goodsDto4Upd.getGdsTicketKbn()));
		return (result) ? "" : "display:none;";
	}

	/**
	 * SD物販商品説明文 がHTML形式 true
	 * @return
	 */
	public boolean isSdGoodsDiscriptionTextHtml() {

		//HTML形式
		return (gdsSdGoodsTextKbn != null && "2".equals(gdsSdGoodsTextKbn));
	}
}
