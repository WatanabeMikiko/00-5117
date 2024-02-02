/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import org.apache.commons.lang.StringUtils;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.StringUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsOptionMappingDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;
import jp.co.groony.hm.dto.KokyakuGroupGoodsAmountDto;
import jp.co.groony.hm.dto.MaterialExpDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.hm.logic.PublicGoodsCdLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 商品の新規登録
 * @author T.Anzawa
 *
 */
public class Hmma02401Page extends Hmma024Page {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 原材料グループリストIndex
	 */
	@PageScope
	public int materialGroupIndex;
	/**
	 * 原材料リスト
	 * ※原材料グループリストにネストされているリストです。
	 */
	@PageScope
	public List<MaterialExpDto> materialItems;
	/**
	 * 原材料リスト項目（指定商品がこの原材料を使用しているかフラグ）
	 */
	@PageScope
	public boolean goodsUseFlg;

	private List<GoodsDto>		goodsSellItems;
	private List<GoodsWorkDto>	goodsWorkItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/




	/**
	 * 所属店舗グループリスト
	 */
	@PageScope
	public List<FormListDto> tenpoGroupItems;
	/**
	 * 所属店舗グループリスト（業務商品用）
	 */
	@PageScope
	public List<FormListDto> tenpoGroupWorkItems;
	/**
	 * 商品グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> goodsGroupItems;
	/**
	 * 業務商品グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> goodsGroupWorkItems;
	/**
	 * 原材料グループリスト項目（原材料グループ名称）
	 */
	@PageScope
	public String itemName;
	/**
	 * 原材料リスト項目（原材料名）
	 */
	@PageScope
	public String matMaterialName;
	/**
	 * 仕入先リスト
	 */
	@PageScope
	public List<FormListDto> gddSupplierCdItems;
	/**
	 * 仕入先リスト（業務商品用）
	 */
	@PageScope
	public List<FormListDto> gwdSupplierCdItems;
	/**
	 * 同一業務商品リスト：表示は店販画面
	 */
	@PageScope
	public List<FormListDto> sameGoodsSellItems;
	/**
	 * 同一店販商品リスト：表示は業務画面
	 */
	@PageScope
	public List<FormListDto> sameGoodsWorkItems;

	/**
	 * 商品個別消費税リスト
	 */
	@PageScope
	public List<FormListDto> goodsTaxItems;

//	/**
//	 * 売上区分リスト
//	 */
//	@SubapplicationScope
//	public List<FormListDto> goodsSalesKbnItems;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/**
	 * 顧客グループごと商品金額
	 */
	@PageScope
	public int kokyakuGroupGoodsAmountIndex;

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;

	/**
	 * 顧客グループごと商品金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer kgaGoodsPrice;

	/**
	 * 詳細画像リストインデックス
	 */
	@PageScope
	public int goodsImageIndex;

	/**
	 * 保険商品支払
	 */
	@PageScope
	public String  insuranceFlag;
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
     * 月間チケット利用総額
     */
    @PageScope
    @NumberConverter(pattern="#,###")
    public Integer totalSubscriptionAvailablePrice;

	/**
	 * 帳票区分リスト
	 */
	@PageScope
	public List<FormListDto> gdsReportKbnItems;

	/**
	 * 領収書区分リスト
	 */
	@PageScope
	public List<FormListDto> receiptGroupingCdItems;

	/**
	 * 診療区分リスト
	 */
	@PageScope
	public List<FormListDto> medicalKbnItems;

	/**
	 * 実費・物販区分リスト
	 */
	@PageScope
	public List<FormListDto> actualExpenseGoodsSaleKbnItems;

	/**
	 * 一括用アプローチ商品一覧インデックス
	 */
	@PageScope
	public int lumpApproachGoodsDtoIndex;


	/**
	 * コースチケット施術一覧インデックス
	 */
	@PageScope
	public int courseTicketsDetailsDtoIndex;

	/**
	 * 月間チケット施術一覧インデックス
	 */
	@PageScope
	public int monthlyMembershipFeeGoodsDetailsDtoIndex;

	/**
	 * コースチケット施術名称
	 */
	@PageScope
	public String ctdName;

	/**
	 * 月会費商品施術名称
	 */
	@PageScope
	public String smmfgName;

	/**
	 * 工程名称
	 */
	@PageScope
	public String processName;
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
	 * 金額分配率区分（1:円、2:%）
	 */
	@PageScope
	public Integer moneyDivisionKbn;
	/**
	 * 削除フラグ
	 */
	@PageScope
	public Boolean deleteFlg;

	/**
	 * 除外店舗一覧インデックス
	 */
	@PageScope
	public int excludeShopDtoIndex;

	/**
	 * 一括用業務商品一覧インデックス
	 */
	@PageScope
	public int goodsWorkLinkIndex;

	/**
	 * 一括用業務商品一覧インデックス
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

	/**
	 * 選択アプローチ商品一覧
	 */
	@SubapplicationScope
	public List<GoodsDto> selected02481GoodsDtoItems;

	/**
	 * 店舗一覧
	 */
	@SubapplicationScope
	public List<FormListDto> tenpoDtoItems;

	/**
	 * 選択除外店舗一覧
	 */
	@SubapplicationScope
	public List<FormListDto> selected024B1ExcludeShopDtoItems;

	@SubapplicationScope
	public String excludeGoodsId;

	/**
	 * 一括選択業務商品一覧
	 */
	@SubapplicationScope
	public List<GoodsWorkDto> selectedGoodsWorkListItems;

	/**
	 * 店舗選択業務商品一覧
	 */
	@SubapplicationScope
	public List<GoodsWorkLinkDto> selectedGoodsWorkLinkItems;

	/**
	 * 業務商品一覧
	 */
	@SubapplicationScope
	public List<GoodsWorkDto> goodsWorkDtoItems;

	/**
	 * 業務商品一覧インデックス
	 */
	@SubapplicationScope
	public Integer goodsWorkDtoIndex;

	/**
	 * 業務商品並び替えリスト
	 */
	@SubapplicationScope
	public List<GoodsWorkDetailsDto> goodsWorkDetailsDtoItems;

	/**
	 * 業務商品並び替えリストインデックス
	 */
	@SubapplicationScope
	public Integer goodsWorkDetailsDtoIndex;

	/**
	 * 一括設定フラグ
	 */
	@SubapplicationScope
	public boolean setFlg;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 工程回目リスト
	 */
	@PageScope
	public List<ProcessRoundDto> processRoundItems;

	/**
	 * ECサイトの契約有無
	 */
	@PageScope
	public boolean ecSiteAble;

	/**
	 * 顧客グループ商品金額の設定有無
	 */
	@PageScope
	public boolean kokyakuGrpAmountDisp;

	/**
	 * 画像と説明タブのデフォルト表示
	 */
	@PageScope
	public boolean ecTabDisp;

	/**
	 * 詳細画像アップロード数
	 */
	@PageScope
	public int imageFileCnt;

	/**
	 * 詳細画像の並び順
	 */
	@PageScope
	public String imageSort;

	/**
	 * 削除詳細画像
	 */
	@PageScope
	public String delImageFileUrl;

	/**
	 * 選択したタブのindex
	 */
	@PageScope
	public Integer selectedTabIndex;

	/**
	 * 選択店舗グループ（業務商品グループの追加画面用）
	 */
	@SubapplicationScope
	public String insTenpoGroup;

	/**
	 * 特定機材タブ表示
	 */
	@PageScope
	public boolean equipmentTabFlg;

	/**
	 * 公開商品コードの商品グループ固定値が設定されていて、
	 * ""またはnullの商品グループ一覧（カンマ区切り）
	 */
	@PageScope
	public String goodsGroupFixedValueNotSetList;
	/**
	 * 商品ID
	 */
	@PageScope
	public String mcGoodsId;

	/**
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
	 * 追加オプション
	 * 対応商品
	 * 商品原価(税込)
	 */
	@NumberConverter(pattern="#,##0")
	public Integer taiouGoodsCost;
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
	 * 店舗グループコード
	 */
	public Integer schTenpoGroupNo;

	/**
	 * オプション商品全削除フラグ
	 */
	public Boolean goodsGroupDeleteFlg;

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

	/**
	 * true エクスパンド用
	 */
	@PageScope
	public boolean customizeEXPANDFlg = false;

	/**
	 * その他機能材タブ表示
	 */
	@PageScope
	public boolean otherTabFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02401Logic hmma02401Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02401";
	/**
	 * 公開会員番号ロジック
	 */
	public transient PublicGoodsCdLogic publicGoodsCdLogic;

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

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//編集区分の設定
		this.editKbn = 0;	//新規

		//所属店舗グループリストの設定
		this.tenpoGroupItems =
		this.tenpoGroupWorkItems =
			this.tenpoGroupLogic.getTenpoGroupShortNameLis(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					true,										//所属権限グループ表示
					true,										//権限内店舗グループ表示
					true);										//権限内単独店舗表示

		if(this.tenpoGroup == null) {
			this.tenpoGroup = this.hansokuUserDto.getTenpoGroupNo();
			// 店舗グループコードに対する店舗名をセット
			for (FormListDto formListDto : this.tenpoGroupItems) {
				if (Integer.parseInt(formListDto.getValue()) == this.tenpoGroup.intValue()) {
					this.tenpoGroupNameHid = formListDto.getLabel();
					break;
				}
			}
		}
		if(this.tenpoGroupWork == null) {
			this.tenpoGroupWork = this.hansokuUserDto.getTenpoGroupNo();
			// 店舗グループコードに対する店舗名をセット
			for (FormListDto formListDto : this.tenpoGroupWorkItems) {
				if (Integer.parseInt(formListDto.getValue()) == this.tenpoGroupWork.intValue()) {
					this.tenpoGroupWorkNameHid = formListDto.getLabel();
					break;
				}
			}
		}

		//商品グループリストの設定
		this.goodsGroupItems =
			this.goodsGroupLogic.getFormList(
					this.getHansokuUserDto().getCompanyCd(),
					this.tenpoGroup);

		if(GrStr.isBlank(this.goodsGroupSelected)) {
			if (this.goodsGroupItems != null && this.goodsGroupItems.size() > 0) {
				this.goodsGroupSelected = this.goodsGroupItems.get(0).getValue();
			}
		}

		//業務商品グループリストの設定
		this.goodsGroupWorkItems =
			this.goodsGroupWorkLogic.getFormList(
					this.getHansokuUserDto().getCompanyCd(),
					this.tenpoGroupWork);

		if(GrStr.isBlank(this.goodsGroupWorkSelected)) {
			if (this.goodsGroupWorkItems != null && this.goodsGroupWorkItems.size() > 0) {
				this.goodsGroupWorkSelected = this.goodsGroupWorkItems.get(0).getValue();
			}
		}

		//原材料グループリストの取得
		if(this.posRestrantFlg){
			this.materialGroupItems =
				this.goodsLogic.selMaterialGroupItems(this.getHansokuUserDto().getCompanyCd(), null);
		}

		//仕入先リストの所得
		this.gddSupplierCdItems =
			this.hmma02401Logic.getSupplierList(this.getHansokuUserDto().getCompanyCd());

		//仕入先リストの所得
		this.gwdSupplierCdItems =
			this.hmma02401Logic.getSupplierList(this.getHansokuUserDto().getCompanyCd());

		if (this.blnInitFlg == false) {
			//初期値設定
			if(GrStr.isBlank(this.gddPointKbn)){
				this.gddPointKbn = HmConst.GOODS_POINTKBN_NO;
			}
			// 商品金額を金額入力(false)にすると初期表示で商品金額に focus 設定されスクロール状態で表示されるため「会計時に入力」(true)にしておく。
			// JavaScriptで window.onload()時に 商品金額を金額入力に設定する。
			this.gddPriceInputFlg = false;
			//this.gddPriceInputFlg = true;
			//「会計時入力」にし、他画面から戻った時に「会計時入力」が解除されるのでjavascriptのonloadを修正。
			//それにより this.gddPriceInputFlg = true だと初期値が「会計時入力」になるので this.gddPriceInputFlg = false にした。

			//商品金額フラグ
			if(GrStr.isBlank(this.gdsGoodsPriceFlg)){
				this.gdsGoodsPriceFlg = HmConst.REGISTER_ALL;
			}

			//アプローチ商品フラグ
			if(GrStr.isBlank(this.gdsApproachFlg)){
				this.gdsApproachFlg = HmConst.REGISTER_ALL;
			}

			//ポイントフラグ
			if(GrStr.isBlank(this.gdsPointFlg)){
				this.gdsPointFlg = HmConst.REGISTER_ALL;
			}

			//仕入先フラグ
			if(GrStr.isBlank(this.gdsSupplierFlg)){
				this.gdsSupplierFlg = HmConst.REGISTER_ALL;
			}

			//仕入先フラグ（業務商品用）
			if(GrStr.isBlank(this.gwSupplierFlg)){
				this.gwSupplierFlg = HmConst.REGISTER_ALL;
			}

			//商品原価フラグ（業務商品用）
			if(GrStr.isBlank(this.gwGoodsCostFlg)){
				this.gwGoodsCostFlg = HmConst.REGISTER_ALL;
			}

			//トータル時間算出フラグ
			if(GrStr.isBlank(this.totalTimeFlg)){
				this.totalTimeFlg = HmConst.REGISTER_ALL;
			}
			this.totalTimeKbn = false;

			//業務商品紐付フラグ
			if(GrStr.isBlank(this.goodsWorkLinkFlg)){
				this.goodsWorkLinkFlg = HmConst.REGISTER_ALL;
			}
		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma02401Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

    	//ECサイトの契約有無
    	ecSiteAble = hmma02401Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());
    	//顧客グループごとの料金
    	if (ecSiteAble) {
    		//初期値
    		if (this.blnInitFlg == false) {
    			kokyakuGroupGoodsAmountItems = new ArrayList<KokyakuGroupGoodsAmountDto>();
    		}
    		if (kokyakuGroupGoodsAmountItems != null && kokyakuGroupGoodsAmountItems.size() > 0) {
    			kokyakuGrpAmountDisp = true;
    		} else {
    			kokyakuGrpAmountDisp = false;
    		}
    	}

    	// 商品ごと作業時間
		if (this.blnInitFlg == false) {
			if(GrStr.isBlank(this.workTimeFlg)){
				// 商品の新規追加では 一括、時間なしが default
				this.workTimeFlg = HmConst.REGISTER_ALL;
				this.workTimeHh = "-1";
				this.workTimeMm = "-1";
				this.lastReservationTimeHh = "-1";
				this.lastReservationTimeMm = "-1";

				// 作業時間（時）のリストボックス表示データ(select の option)作成
				this.workTimeHhItems = new ArrayList<HashMap<String, String>>();
				HashMap<String, String> hashMap = new HashMap<String, String>();
				hashMap.put("label", "－");
				hashMap.put("value", "-1");
				this.workTimeHhItems.add(hashMap);
				for(int i=0; i < 21; i++) {
					hashMap = new HashMap<String, String>();
					String dspStr = String.format("%1$02d", i);
					hashMap.put("label", dspStr);
					hashMap.put("value", dspStr);
					this.workTimeHhItems.add(hashMap);
				}

				// 作業時間（分）のリストボックス表示データ(select の option)作成
				this.workTimeMmItems = new ArrayList<HashMap<String, String>>();
				hashMap = new HashMap<String, String>();
				hashMap.put("label", "－");
				hashMap.put("value", "-1");
				this.workTimeMmItems.add(hashMap);
				for(int i=0; i < 60; i+=5) {
					hashMap = new HashMap<String, String>();
					String dspStr = String.format("%1$02d", i);
					hashMap.put("label", dspStr);
					hashMap.put("value", dspStr);
					this.workTimeMmItems.add(hashMap);
				}

				// 予約可能時間（時）のリストボックス表示データ(select の option)作成
				this.lastReservationTimeHhItems = new ArrayList<HashMap<String, String>>();
				hashMap = new HashMap<String, String>();
				hashMap.put("label", "－");
				hashMap.put("value", "-1");
				this.lastReservationTimeHhItems.add(hashMap);
				for(int i=0; i < 24; i++) {
					hashMap = new HashMap<String, String>();
					String dspStr = String.format("%1$02d", i);
					hashMap.put("label", dspStr);
					hashMap.put("value", dspStr);
					this.lastReservationTimeHhItems.add(hashMap);
				}

				// 予約可能時間（分）のリストボックス表示データ(select の option)作成
				this.lastReservationTimeMmItems = new ArrayList<HashMap<String, String>>();
				hashMap = new HashMap<String, String>();
				hashMap.put("label", "－");
				hashMap.put("value", "-1");
				this.lastReservationTimeMmItems.add(hashMap);
				for(int i=0; i < 60; i+=5) {
					hashMap = new HashMap<String, String>();
					String dspStr = String.format("%1$02d", i);
					hashMap.put("label", dspStr);
					hashMap.put("value", dspStr);
					this.lastReservationTimeMmItems.add(hashMap);
				}
			}
		}

		if(GrStr.isBlank(this.goodsSalesKbn))this.goodsSalesKbn = HmConst.GOODS_SALES_KBN_TECH;

		//チケット（回数券）区分
		if (gdsTicketKbn == null) {
    		gdsTicketKbn = HmConst.GDS_TICKET_KBN_NOT_TICKET;
		}

		//コースチケット利用可能日数の初期値は無期限
		if (limitDaysFlg == null) {
			limitDaysFlg = false;
		}

		//コースチケット詳細
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn) && courseTicketsDetailsDtoItems != null && courseTicketsDetailsDtoItems.size() > 0) {

        	//チケット合計回数
        	totalRound = courseTicketsDetailsDtoItems.size();
        	totalWorkingMins = 0;
        	totalAvailablePrice = 0;
    		for (CourseTicketsDetailsDto courseTicketsDetailsDto : this.courseTicketsDetailsDtoItems) {
            	//チケット合計施術時間（分）
            	totalWorkingMins += courseTicketsDetailsDto.getInputWorkingMins();
            	//チケット合計利用金額
            	totalAvailablePrice += courseTicketsDetailsDto.getAvailablePrice();
    		}
		} else {

        	//チケット合計回数
        	totalRound = null;
        	//チケット合計施術時間（分）
        	totalWorkingMins = null;
        	//チケット合計利用金額
        	totalAvailablePrice = null;
		}

		//月会費詳細
		if (HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(gdsTicketKbn) &&
				monthlyMembershipFeeGoodsDetailsDtoItems != null && monthlyMembershipFeeGoodsDetailsDtoItems.size() > 0) {

        	//チケット合計回数
			totalSubscriptionRound = monthlyMembershipFeeGoodsDetailsDtoItems.size();
			// チケット合計施術時間（分）
			totalSubscriptionWorkingMins = 0;
			// チケット合計利用金額
			totalSubscriptionAvailablePrice = 0;

			for (MonthlyMembershipFeeGoodsDetailsDto monthlyMembershipFeeGoodsDetailsDto : this.monthlyMembershipFeeGoodsDetailsDtoItems) {
				// チケット合計施術時間（分）
				totalSubscriptionWorkingMins += monthlyMembershipFeeGoodsDetailsDto.getWorkingMins();
				// チケット合計利用金額
				totalSubscriptionAvailablePrice += monthlyMembershipFeeGoodsDetailsDto.getAvalablePrice();

			}

		}
		else {

        	//合計回数
			totalSubscriptionRound = null;
        	//チケット合計施術時間（分）
			totalSubscriptionWorkingMins = null;
        	//チケット合計利用金額
			totalSubscriptionAvailablePrice = null;

		}

		//チャージチケット利用可能日数の初期値は無期限
		if (chargeLimitDaysFlg == null) {
			chargeLimitDaysFlg = false;
		}

		// LiveMembersへの表示 初期設定
		if (StringUtil.isEmpty(this.gdsServiceDispFlg)) {
			this.gdsServiceDispFlg = HmConst.REGISTER_ALL;
		}

		//サービス表示区分
		if (gdsServiceDispKbn == null) {
			gdsServiceDispKbn = true;
		}

    	//帳票区分リスト取得
    	gdsReportKbnItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_GDS_REPORT_KBN );
    	if (gdsReportKbn == null) {
    		gdsReportKbn = HmConst.GDS_REPORT_KBN_OTHER;
    	}

		// 領収書区分
		this.receiptGroupingCdItems = this.hmma02401Logic.selectListReceiptGrouping(this.getHansokuUserDto().getCompanyCd());

		//診療区分リスト取得
		this.medicalKbnItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_MEDICAL_KBN );
		this.medicalKbnItems.add(0, new FormListDto("－", null));

		//実費・物販区分リスト取得
		this.actualExpenseGoodsSaleKbnItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_ACTUAL_EXPENSE_GOODS_SALE_KBN );
		this.actualExpenseGoodsSaleKbnItems.add(0, new FormListDto("－", null));

    	//コースチケット頭金最低金額
    	if (courseGdsHandselMin == null) {
    		courseGdsHandselMin = 0;
    	}

    	//チャージチケット頭金最低金額
    	if (chargeGdsHandselMin == null) {
    		chargeGdsHandselMin = 0;
    	}

    	//チャージチケット チケット販売金額
    	if (chargeInitialGoodsPrice == null) {
    		chargeInitialGoodsPrice = 0;
    	}

    	//チャージチケット チャージ(入金)金額
    	if (chargeInitialAvailablePrice == null) {
    		chargeInitialAvailablePrice = 0;
    	}

    	//一括アプローチ商品
		if(HmConst.REGISTER_ALL.equals(gdsApproachFlg) && GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02481.html")){
			if (selected02481GoodsDtoItems != null) {
				//選択されたアプローチ商品を受け取る
				lumpApproachGoodsDtoItems = null;
				lumpApproachGoodsDtoItems = new ArrayList<GoodsDto>();
                for (GoodsDto goodsDto : selected02481GoodsDtoItems) {
                	lumpApproachGoodsDtoItems.add(goodsDto.clone());
        		}
                selected02481GoodsDtoItems = null;
			}
    	}

		//「特定機材を選択する」画面からの戻りならば特定機材タブを表示
		if ("/view/hmma/hmma024/hmma024A5.html".equals(this.previousViewId)) {
			this.equipmentTabFlg = true;
        	this.selectedTabIndex = this.currentTabIndex;
		}

    	//コースチケット特定機材設定範囲
		if (this.goodsEquipmentSettingFlg == null) {
			this.goodsEquipmentSettingFlg = 0;
		}
		this.goodsEquipmentSettingFlgBackup = this.goodsEquipmentSettingFlg;

    	//月間チケット特定機材設定範囲
		if (this.mmgoodsEquipmentSettingFlg == null) {
			this.mmgoodsEquipmentSettingFlg = 0;
		}
		this.mmgoodsEquipmentSettingFlgBackup = this.mmgoodsEquipmentSettingFlg;

		//商品グループ固定値の設定が""またはnullの商品グループ一覧を作成
		this.goodsGroupFixedValueNotSetList = null;
		for(FormListDto flDto : this.goodsGroupItems){
			if(!this.publicGoodsCdLogic.isGoodsGroupFixedValue(this.getHansokuUserDto().getCompanyCd(), flDto.getValue())){
				if(this.goodsGroupFixedValueNotSetList == null){
					this.goodsGroupFixedValueNotSetList = flDto.getValue();
				}else{
					this.goodsGroupFixedValueNotSetList += "," + flDto.getValue();
				}
			}
		}
		for(FormListDto flDto : this.goodsGroupWorkItems){
			if(!this.publicGoodsCdLogic.isGoodsGroupFixedValue(this.getHansokuUserDto().getCompanyCd(), flDto.getValue())){
				if(this.goodsGroupFixedValueNotSetList == null){
					this.goodsGroupFixedValueNotSetList = flDto.getValue();
				}else{
					this.goodsGroupFixedValueNotSetList += "," + flDto.getValue();
				}
			}
		}
		if (this.isCustomizeOMG()) {
			this.schTenpoGroupNo = this.tenpoGroup;
			this.mcGoodsId = null;
			this.goodsGroupDeleteFlg = false;
			this.optionGoodsEnable = true;
			this.excludeGoodsId = this.hmma02401Logic.getExcludeGoodsId(this);
		}

    	// 除外店舗リスト
		if(GrFile.getFnameFromUrl(this.previousViewId).equals("hmma024B1.html")){
			if (selected024B1ExcludeShopDtoItems != null) {
		        // 商品区分が「業務」かそれ以外でhtmlの表示処理が分岐しているため、IDを別にしている
		        if (HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSalesKbn)) {
					//選択された除外店舗リストを受け取る
					excludeBusinessUseShopDtoItems = null;
					excludeBusinessUseShopDtoItems = new ArrayList<FormListDto>();
	                for (FormListDto formListDto : selected024B1ExcludeShopDtoItems) {
	                	excludeBusinessUseShopDtoItems.add(formListDto);
	        		}

	                List<String> aryLabelList = new ArrayList<String>();
	        		for (FormListDto formListDto : excludeBusinessUseShopDtoItems) {
	        			 aryLabelList.add(formListDto.getLabel());
	        		}
	        		strExcludeBusinessUseShopList = StringUtils.join((String[])aryLabelList.toArray(new String[0]), "／");

	        		if (!strExcludeBusinessUseShopList.equals(strExcludeBusinessUseShopListHid)) {
	        			getSubApplicationList();
	        			removeSubApplicationList();
	        			getSubApplicationListWork();
	        			removeSubApplicationListWork();
	    				strExcludeBusinessUseShopListHid = strExcludeBusinessUseShopList;
	    			}

		        } else {
					//選択された除外店舗リストを受け取る
					excludeShopDtoItems = null;
					excludeShopDtoItems = new ArrayList<FormListDto>();
	                for (FormListDto formListDto : selected024B1ExcludeShopDtoItems) {
	                	excludeShopDtoItems.add(formListDto);
	        		}

	                List<String> aryLabelList = new ArrayList<String>();
	        		for (FormListDto formListDto : excludeShopDtoItems) {
	        			 aryLabelList.add(formListDto.getLabel());
	        		}
	        		strExcludeShopList = StringUtils.join((String[])aryLabelList.toArray(new String[0]), "／");

	        		if (!strExcludeShopList.equals(strExcludeShopListHid)) {
	        			getSubApplicationList();
	        			removeSubApplicationList();
	        			getSubApplicationListWork();
	        			removeSubApplicationListWork();
	    				strExcludeShopListHid = strExcludeShopList;
	    			}
		        }

                selected024B1ExcludeShopDtoItems = null;
			}
    	}

		// 商品個別消費税率一覧設定
		goodsTaxItems = this.hmma02401Logic.getGoodsTaxItems(this);
    	if (goodsTax == null) {
    		goodsTax = "0";
    	}

		//レセコン連携モードの取得
		this.rezeptLinkMode = this.hmma02401Logic.getRezeptLinkMode(this.getHansokuUserDto().getCompanyCd());

		//一括業務商品
		if(HmConst.REGISTER_ALL.equals(goodsWorkLinkFlg) && GrFile.getFnameFromUrl(this.previousViewId).equals("hmma024D3.html")){
			if (selectedGoodsWorkListItems != null) {
				//選択されたアプローチ商品を受け取る
				goodsWorkListItems = null;
				goodsWorkListItems = new ArrayList<GoodsWorkDto>();
                for (GoodsWorkDto goodsWorkDto : selectedGoodsWorkListItems) {
                	goodsWorkListItems.add(goodsWorkDto.clone());
        		}
                selectedGoodsWorkListItems = null;
			}
    	}

		//「店舗ごとに設定」画面からの戻りならばその他機能タブを表示
		if ("/view/hmma/hmma024/hmma024D2.html".equals(this.previousViewId)) {
			this.otherTabFlg = true;
        	this.selectedTabIndex = this.currentTabIndex;
		} else if ("/view/hmma/hmma024/hmma024D4.html".equals(this.previousViewId)) {
			this.otherTabFlg = true;
        	this.selectedTabIndex = this.currentTabIndex;
		} else 	if ("/view/hmma/hmma024/hmma024D5.html".equals(this.previousViewId)) {
			this.otherTabFlg = true;
        	this.selectedTabIndex = this.currentTabIndex;
		} else 	if ("/view/hmma/hmma024/hmma02471.html".equals(this.previousViewId)) {
			this.otherTabFlg = true;
        	this.selectedTabIndex = this.currentTabIndex;
		} else 	if ("/view/hmma/hmma024/hmma024D3.html".equals(this.previousViewId)) { //「商品を選択する」画面からの戻りならばその他機能タブを表示
			this.otherTabFlg = true;
        	this.selectedTabIndex = this.currentTabIndex;
		} else 	if ("/view/hmma/hmma024/hmma02481.html".equals(this.previousViewId)) { //「商品を選択する」画面からの戻りならばその他機能タブを表示
			this.otherTabFlg = true;
        	this.selectedTabIndex = this.currentTabIndex;
		}

		// エクスパンド
		this.customizeEXPANDFlg = this.isCustomizeExpand();

		//商品説明 形式テキスト
		if (this.gdsSdGoodsTextKbn == null) {
			this.gdsSdGoodsTextKbn = "1";
		}

		// コースチケットの登録
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn) && this.ticketAccountInputFlg) {
			if (null != this.courseTicketsDetailsDto && null != this.courseTicketsDetailsDto.getProcessRoundItems()) {
				this.processRoundItems = this.courseTicketsDetailsDto.getProcessRoundItems();
			} else if(null == this.processRoundItems) {
				this.processRoundItems = new ArrayList<ProcessRoundDto>();
			}
		}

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

		//変更前の所属店舗グループを保持
		if (!this.facesMessageHelper.hasMessages()) {

    		tenpoGroupHid = tenpoGroup;
    		tenpoGroupWorkHid = tenpoGroupWork;
    		this.schTenpoGroupNo = this.tenpoGroup;
    		this.goodsGroupDeleteFlg = false;
		}

		return null;
	}


	/**
	 * 登録ボタン処理
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	//@TakeOver(type=TakeOverType.NEVER)
	@TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
	public Class<?> doInsert() throws IOException, SRuntimeException {

		//詳細画像の並び変え
        sortImageFile();

		//技術以外ならば、チケット区分を「チケット以外」にする
		if(!HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn)) {
			gdsTicketKbn = HmConst.GDS_TICKET_KBN_NOT_TICKET;
		}

		//コースチケットの商品金額（一括、金額入力）
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn) ) {
			if(this.ticketAccountInputFlg) {
				// 会計時指定
				gdsGoodsPriceFlg = HmConst.REGISTER_ALL;
				gddPriceInputFlg = true;
				gddGoodsPrice = 0;
			} else {
				gdsGoodsPriceFlg = HmConst.REGISTER_ALL;
				gddPriceInputFlg = false;
				gddGoodsPrice = totalAvailablePrice;
			}

		//チャージチケットの商品金額（一括、会計時に入力）
		} else if (HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(gdsTicketKbn) ) {

			gdsGoodsPriceFlg = HmConst.REGISTER_ALL;
			gddPriceInputFlg = true;
		}
		//月会費の商品金額（一括、金額入力）
		else if(HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(gdsTicketKbn)) {
			ticketAccountInputFlg=true;
			gdsGoodsPriceFlg = HmConst.REGISTER_ALL;
			gddPriceInputFlg = false;
			gddGoodsPrice = totalSubscriptionAvailablePrice;

		}

		//自前データチェック
		if(this.myValidate(true, true, true, true, true)) return null;

		//アプローチ商品用チェック
		if (this.hmma02401Logic.validateApproach(this)) return null;

		//商品登録
		this.hmma02401Logic.insGoods(this);


		// 売上区分が技術、作業時間が一括設定の場合は作業時間を設定
		if( HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && HmConst.REGISTER_ALL.equals(this.workTimeFlg) ) {

			if(this.goodsDetailsItems == null) {
				this.goodsDetailsItems = this.hmma02401Logic.getGoodsDetailsList(this.tenpoGroup);
			}

			Timestamp workTime;
			if(null ==  this.workTimeHh  || null ==  this.workTimeMm)
				workTime = null;
			else if(0 > Integer.parseInt(this.workTimeHh) || 0 > Integer.parseInt(this.workTimeMm))
				workTime = null;
			else
				workTime = GrDate.strToTimestamp(this.workTimeHh + ":" + this.workTimeMm, "HH:mm");

			for(GoodsDetailsDto gdDto : this.goodsDetailsItems) {
				gdDto.setWorkingHours(workTime);
			}
			if (HmConst.TENPO_GROUP_NAME_ALL.equals(this.tenpoGroupNameHid)) {
				if (this.removedGoodsDetailsItems != null && this.removedGoodsDetailsItems.size() > 0) {
					for(GoodsDetailsDto rgdDto : this.removedGoodsDetailsItems) {
						rgdDto.setWorkingHours(workTime);
					}
				}
			}

			// 予約可能時間
			Timestamp lastReservationTime;
			if(null ==  this.lastReservationTimeHh  || null ==  this.lastReservationTimeMm)
				lastReservationTime = null;
			else if(0 > Integer.parseInt(this.lastReservationTimeHh) || 0 > Integer.parseInt(this.lastReservationTimeMm))
				lastReservationTime = null;
			else
				lastReservationTime = GrDate.strToTimestamp(this.lastReservationTimeHh + ":" + this.lastReservationTimeMm, "HH:mm");

			for(GoodsDetailsDto gdDto : this.goodsDetailsItems) {
				gdDto.setGddLastReservationTime(lastReservationTime);
			}
			if (HmConst.TENPO_GROUP_NAME_ALL.equals(this.tenpoGroupNameHid)) {
				if (this.removedGoodsDetailsItems != null && this.removedGoodsDetailsItems.size() > 0) {
					for(GoodsDetailsDto rgdDto : this.removedGoodsDetailsItems) {
						rgdDto.setGddLastReservationTime(lastReservationTime);
					}
				}
			}
		}

		//商品明細
		int ret[] = this.hmma02401Logic.insGoodsDetails(this);
		if ( 1 == ret[1] ) {
			throw new SRuntimeException("Eapp1297");
		}

        //店舗ごとのアプローチ商品で店舗グループが変更された場合はアプローチ商品を初期化
		if (HmConst.REGISTER_UNIT.equals(gdsApproachFlg) && (this.tenpoGroup != null && this.tenpoGroupHid != null && !tenpoGroupHid.equals(tenpoGroup))) {
			approachGoodsItems = null;
		}
		//アプローチ商品登録
    	this.hmma02401Logic.insApproachGoods(this);

		// コースチケットの登録
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn)) {
			if (!this.ticketAccountInputFlg) {
				// 会計時指定ではないとき登録
				this.hmma02401Logic.insCourseTickets(this);
			} else {
				// 会計時指定ではないとき登録
				this.hmma02401Logic.upsertCourseTicketsDetailProcess(this);
			}

    		//チャージチケットの登録
		} else if (HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(gdsTicketKbn) ) {

    		this.hmma02401Logic.insChargeTickets(this);
		}
		//月会費の登録
		else if(HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(gdsTicketKbn)) {

			this.hmma02401Logic.insSubscriptionTickets(this);
				}

		//顧客グループごと商品金額
		if (ecSiteAble && kokyakuGrpAmountDisp) {
			hmma02401Logic.insKokyakuGroupGoodsAmount(kokyakuGroupGoodsAmountItems);
		}

		//画像の登録
    	hmma02401Logic.insImageFile(this, hmma02401Logic.getInsGoodsId());

    	//特定機材利用商品の登録
		if( HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && !HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(gdsTicketKbn)) {
    		hmma02401Logic.insGoodsSpecificEquipment(this);
    	}

		//商品工程分配率の登録・更新・削除
		//一般技術のみ商品工程が有効
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn)
				&& (HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(this.gdsTicketKbn)
						|| HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(this.gdsTicketKbn))) {
			hmma02401Logic.insProcessDetails(this);
		}

		// オプション商品の登録・更新・削除
		if (this.isCustomizeOMG()) {
			if (this.goodsGroupDeleteFlg) {
				this.taiouGoodsItems = null;
				this.taiouGoodsIndex = 0;
				this.goodsGroupDeleteFlg = false;
			}

			if (this.taiouGoodsItems != null
					&& this.taiouGoodsItems.size() > 0) {

				if (this.optionCheck) {
					// オプション商品として扱う
					hmma02401Logic.updGoodsOption(this);
				} else {
					// オプション商品として扱わない
					hmma02401Logic.delGoodsOption(this);
				}
			}
		}

		//業務紐付商品登録
    	this.hmma02401Logic.insGoodsWorkLink(this);

		//一覧画面に遷移
		return Hmma02400Page.class;
	}
	/**
	 * 登録ボタン処理（業務商品用）
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	//@TakeOver(type=TakeOverType.NEVER)
	@TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
	public Class<?> doInsertGoodsWork() throws IOException, SRuntimeException {
		//自前データチェック
		if(this.myValidateGoodsWork(true)) return null;

		//商品登録
		this.hmma02401Logic.insGoodsWork(this);

		//商品明細
		int ret[] = this.hmma02401Logic.insGoodsWorkDetails(this);

		if ( 1 == ret[1] ) {
			throw new SRuntimeException("Eapp1297");
		}

		return Hmma02400Page.class ;
	}
	/**
	 * テンポラリフォルダ名の作成
	 * @return
	 */
	private String createTempDirName() {
		return GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" + GrStr.getRandomStr();
	}

	/**
	 * サムネイル画像のアップロード（アップロードファイルは一つのみ）
	 * @return
	 * @throws IOException
	 */
	public Class<?> doThumbnailFileUpLoad() throws IOException, InterruptedException {

		//詳細画像の並び変え
        sortImageFile();

		if (tempFolder == null) {
			tempFolder = createTempDirName();
		}
		//ファイルアップロード
		if(null != this.uploadThumbnailFile){

			//画像ファイルの拡張子チェック
			if (!GrFile.isImageFile(uploadThumbnailFile.getName(), false)) {
        		//画面表示で「画像と説明」タブを表示
        		ecTabDisp = true;
				throw new SRuntimeException("Eapp1244");
			}
			//画像ファイルのサイズチェック100KB
			if (uploadThumbnailFile.getSize() > 100000) {
        		//画面表示で「画像と説明」タブを表示
        		ecTabDisp = true;
				throw new SRuntimeException("Eapp1246");
			}

			String realPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);

			String wFilePath =
				realPath + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				this.hansokuUserDto.getCompanyCd() + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				"temp" + File.separator + tempFolder + File.separator +
				HmConst.GOODS_THUMBNAIL_FOLDER_NAME;

			//アップロード済みファイルの削除
    		GrFile.del(wFilePath);
    		GrFile.makeDirectory(wFilePath);

			wFilePath = wFilePath + File.separator +
				GrStr.getRandomStr() + "." + GrFile.getExtention(uploadThumbnailFile.getName());

			//アップロード
			this.hmCommonLogic.uploadFile(this.uploadThumbnailFile, wFilePath);
			//画像のリサイズ
			//this.hmma02401Logic.imageResize(wFilePath, 421, 545);

			thumbnailImageUrl = wFilePath.replace(realPath + File.separator, this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			thumbnailImageUrl = thumbnailImageUrl.replace(File.separator, "/");

		}

		//画面表示で「画像と説明」タブを表示
		ecTabDisp = true;

		return null;
	}

	/**
	 * サムネイル画像の削除
	 * @return
	 * @throws IOException
	 */
	public Class<?> doThumbnaiFileDel() throws IOException {

		//詳細画像の並び変え
        sortImageFile();

		String wFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			"temp" + File.separator + tempFolder + File.separator +
			HmConst.GOODS_THUMBNAIL_FOLDER_NAME + File.separator +
			GrFile.getFnameFromUrl(thumbnailImageUrl);

		//アップロード済みファイルの削除
		GrFile.del(wFilePath);

		thumbnailImageUrl = null;

		//画面表示で「画像と説明」タブを表示
		ecTabDisp = true;

		return null;
	}

	/**
	 * 詳細画像のアップロード（複数ファイルのアップロード可）
	 * @return
	 * @throws IOException
	 */
	public Class<?> doImageFileUpLoad() throws IOException, InterruptedException {

		//詳細画像の並び変え
        sortImageFile();

		if (tempFolder == null) {
			tempFolder = createTempDirName();
		}

		//F5が押されたら終了
		if (goodsImageItems != null && goodsImageItems.size() != imageFileCnt) {
			imageFileCnt++;
    		//画面表示で「画像と説明」タブを表示
    		ecTabDisp = true;
			return null;
		}
		//ファイルアップロード
		if(null != this.uploadImageFile){

			//画像ファイルの拡張子チェック
			if (!GrFile.isImageFile(uploadImageFile.getName(), false)) {
        		//画面表示で「画像と説明」タブを表示
        		ecTabDisp = true;
				throw new SRuntimeException("Eapp1245");
			}
			//画像ファイルのサイズチェック100KB
			if (uploadImageFile.getSize() > 100000) {
        		//画面表示で「画像と説明」タブを表示
        		ecTabDisp = true;
				throw new SRuntimeException("Eapp1247");
			}

			String realPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
			//アップロードパス生成
			String wFilePath =
				realPath + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				this.hansokuUserDto.getCompanyCd() + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				"temp" + File.separator + tempFolder + File.separator +
				HmConst.GOODS_IMG_FOLDER_NAME + File.separator +
				GrStr.getRandomStr() + "." + GrFile.getExtention(uploadImageFile.getName());
			//アップロード
			this.hmCommonLogic.uploadFile(this.uploadImageFile, wFilePath);
			//画像のリサイズ
			//this.hmma02401Logic.imageResize(wFilePath, 330, 430);

			if (goodsImageItems == null) {
				goodsImageItems = new ArrayList<String>();
			}
			String imageUrl = wFilePath.replace(realPath + File.separator, this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			imageUrl = imageUrl.replace(File.separator, "/");
			goodsImageItems.add(imageUrl);

			imageFileCnt++;
		}

		//画面表示で「画像と説明」タブを表示
		ecTabDisp = true;


		return null;
	}

	/**
	 * 詳細画像のソート
	 */
	private void sortImageFile() {

		//画像の並び変え
		if (goodsImageItems != null && imageSort != null) {
			String[] list = null;
			//ブラウザによってタグの出力が違う
			if (imageSort.indexOf("<IMG") > -1) {
				list = imageSort.split("<IMG");
			} else if (imageSort.indexOf("<img") > -1) {
				list = imageSort.split("<img");
			}

			goodsImageItems = new ArrayList<String>();

			for (String imgSrc : list) {
				if (imgSrc.indexOf("src=") > -1) {
    				String buf = imgSrc.substring(imgSrc.indexOf("src=")+5, imgSrc.length());
    				buf = buf.substring(0, buf.indexOf("\""));
        			goodsImageItems.add(buf);
				}
			}
			imageSort = null;
		}

	}

	/**
	 * 詳細画像の削除
	 * @return
	 * @throws IOException
	 */
	public Class<?> doImageFileDel() throws IOException {

		//詳細画像の並び変え
        sortImageFile();

        //indexを合わせる
        for (int i = 0; i < goodsImageItems.size(); i++) {
        	if (delImageFileUrl.equals(goodsImageItems.get(i))) {
        		goodsImageIndex = i;
        		break;
        	}
		}
		String fileUrl = goodsImageItems.get(goodsImageIndex);
		String realPath = fileUrl.replace(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY), this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator);
		realPath = realPath.replace("/", File.separator);
		GrFile.del(realPath);

		goodsImageItems.remove(goodsImageIndex);
		imageFileCnt--;

		//画面表示で「画像と説明」タブを表示
		ecTabDisp = true;

		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02400() {

		//一覧画面に遷移
		return Hmma02400Page.class;
	}

	/**
	 * 商品インポート画面遷移
	 * @return
	 */
	public Class<?> doHmma02404() {

		return Hmma02404Page.class;
	}

	/**
	 * 商品エクスポート画面遷移
	 * @return
	 */
	public Class<?> doHmma02405() {

		return Hmma02405Page.class;
	}

	/**
	 * 特定機材の選択画面遷移（通常技術、コースチケット一括設定用）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma024A5Goods() {

		//詳細画像の並び変え
        sortImageFile();

        //選択中のタブを保持
        this.currentTabIndex = this.selectedTabIndex;

        //コースチケット特定機材の設定対象回数
        this.goodsEquipmentSettingRoundNo = 0;

        //月額券ト特定機材の設定対象回数.
        this.mmgoodsEquipmentSettingRoundNo = 0;

		//商品価格画面に遷移
		return Hmma024A5Page.class;
	}

	/**
	 * 特定機材の選択画面遷移（コースチケット施術ごと用）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma024A5Course() {

		//詳細画像の並び変え
        sortImageFile();

        //選択中のタブを保持
        this.currentTabIndex = this.selectedTabIndex;

        //コースチケット特定機材の設定対象回数
        this.goodsEquipmentSettingRoundNo = this.courseTicketsDetailsDtoIndex+1;

		//商品価格画面に遷移
		return Hmma024A5Page.class;
	}

	/**
	 * 特定機材の選択画面遷移（月間チケット施術ごと用）
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = TAKE_OVER_PROPERTIES_02400 + ","
			+ TAKE_OVER_PROPERTIES_024010203 + "," + TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma024A5Monthly() {

		// 詳細画像の並び変え
		sortImageFile();

		// 選択中のタブを保持
		this.currentTabIndex = this.selectedTabIndex;

		// 月間チケット特定機材の設定対象回数.
		this.mmgoodsEquipmentSettingRoundNo = this.monthlyMembershipFeeGoodsDetailsDtoIndex + 1;

		// 商品価格画面に遷移
		return Hmma024A5Page.class;
	}

	/**
	 * 商品価格画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma02406() {

		//詳細画像の並び変え
        sortImageFile();

		//商品価格画面に遷移
		return Hmma02406Page.class;
	}

	/**
	 * 一括アプローチ商品設定画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",selected02481GoodsDtoItems")
	public Class<?> doHmma02481() {

		//詳細画像の並び変え
        sortImageFile();

        //アプローチ商品を選択画面に渡す
        selected02481GoodsDtoItems = new ArrayList<GoodsDto>();
        if (lumpApproachGoodsDtoItems != null) {
            for (GoodsDto goodsDto : lumpApproachGoodsDtoItems) {
            	selected02481GoodsDtoItems.add(goodsDto.clone());
    		}
        }

        //選択中のタブを保持
        this.currentTabIndex = this.selectedTabIndex;

		//商品価格画面に遷移
		return Hmma02481Page.class;
	}

	/**
	 * アプローチ商品店舗ごと画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma02471() {

		//詳細画像の並び変え
        sortImageFile();

        //選択中のタブを保持
        this.currentTabIndex = this.selectedTabIndex;

		//商品価格画面に遷移
		return Hmma02471Page.class;
	}

	/**
	 * チケット詳細設定画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma02470() {

		//詳細画像の並び変え
        sortImageFile();

		//商品価格画面に遷移
		return Hmma02470Page.class;
	}


	/**
	 * チケット詳細設定画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma024E4() {
		//詳細画像の並び変え
        sortImageFile();

        if(this.usageFrequency== null) {
        	this.usageFrequency = monthlyMembershipFeeGoodsDetailsDtoItems.size();
        }

        //チケット詳細設定画面遷移
		return Hmma024E4Page.class;
	}

	/**
	 * 顧客グループごと商品価格画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma02423() {

		//詳細画像の並び変え
        sortImageFile();

		//商品価格画面に遷移
		return Hmma02423Page.class;
	}

	/**
	 * ポイント画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma02407() {

		//詳細画像の並び変え
        sortImageFile();

		//ポイント画面に遷移
		return Hmma02407Page.class;
	}

	/**
	 * 店舗ごと作業時間設定画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma02425() {

		//詳細画像の並び変え
        sortImageFile();

		//作業時間設定画面に遷移
		return Hmma02425Page.class;
	}

	/**
	 * 店舗ごとLive Membersへの表示設定画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma02427() {
		//詳細画像の並び変え
        sortImageFile();

		// Live Membersへの表示設定画面に遷移
		return Hmma02427Page.class;
	}

	/**
	 * 店舗ごと仕入先画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma02418() {

		//詳細画像の並び変え
        sortImageFile();

		//商品価格画面に遷移
		return Hmma02418Page.class;
	}

	/**
	 * 業務商品グループ画面遷移
	 * @return
	 */
	public Class<?> doHmma02426(){

		//選択中の店舗グループを設定
		if(this.tenpoGroupWork != null)this.insTenpoGroup = this.tenpoGroupWork.toString();

		//業務商品グループに遷移
		return Hmma02426Page.class;
	}
	/**
	 * 画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class<?> doHmma02406a() {

		// 詳細画像の並び変え
		sortImageFile();
		this.gdsGoodsPriceFlg = HmConst.REGISTER_ALL;

		// 金額入力チェック
		// コースチケット 会計時指定でない場合
		if (!this.ticketAccountInputFlg) {
			if (HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg)) {
				if (!this.gddPriceInputFlg) {
					if (this.gddGoodsPrice == null) {
						throw new SRuntimeException("Eapp1241");
					}
				}
			} else {
				if (this.goodsDetailsItems != null && this.goodsDetailsItems.size() > 0) {
					for (GoodsDetailsDto gdDto : this.goodsDetailsItems) {
						if (gdDto.isOfUsePosTerm() && !gdDto.isGddPriceInputFlg() && gdDto.getGddGoodsPrice() == null) {
							throw new SRuntimeException("Eapp1241");
						}
					}
				} else {
					throw new SRuntimeException("Eapp1241");
				}
			}
		}

		// コースチケットの登録
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn)) {
			if (this.ticketAccountInputFlg) {
				this.gddPriceInputFlg = true;
			}
		}
		//商品価格画面に遷移
		return Hmma02406aPage.class;
	}

	/**
	 * 画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma02406c() {

		// 詳細画像の並び変え
		// sortImageFile();
		this.gdsCourseTicketPriceFlg = HmConst.REGISTER_ALL;
		this.processRoundEditKbn = 2;
		// コースチケットの登録
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn)) {
			if (this.ticketAccountInputFlg) {
				this.gddPriceInputFlg = true;
			}
		}
		// 施術名称
		if (!GrStr.isBlank(goodsName)) {
			this.courseTicketsDetailsDto.setCtdName(goodsName);
		}
		// 利用金額
			this.courseTicketsDetailsDto.setAvailablePrice(0);
		// 商品工程
		if (this.processRoundItems != null) {
			this.courseTicketsDetailsDto.setProcessRoundItems(this.processRoundItems);
		}

		// 商品価格画面に遷移
		return Hmma02406cPage.class;
	}

	/**
	 * 商品コード自動発行ボタン
	 * @return
	 */
	public Class<?> doGdsPublicGoodsCd() throws Exception{

		try{
			//公開商品コードを発行する
			this.gdsPublicGoodsCd = this.publicGoodsCdLogic.getNewPublicGoodsCd(this.getHansokuUserDto().getCompanyCd(), this.goodsGroup, this.getHansokuUserDto().getHaUserId(), false);
		}catch(PublicGoodsCdLogic.PublicGoodsCdLogicException e){
			int exceptionCode = e.getExceptionCode();
			if(exceptionCode == PublicGoodsCdLogic.EXCEPTION_CODE_SEQUENCE_DIGIT_OVER){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma02401Form:gdsPublicGoodsCd", "Iapp0014");
			}else{
				//桁数以外のエラーはExceptionをthrowする
				throw new Exception(e);
			}
		}

		return null;
	}

	/**
	 * 商品コード自動発行ボタン（業務商品）
	 * @return
	 */
	public Class<?> doGwPublicGoodsCd() throws Exception{

		try{
			//公開商品コードを発行する
			this.gwPublicGoodsCd = this.publicGoodsCdLogic.getNewPublicGoodsCd(this.getHansokuUserDto().getCompanyCd(), this.goodsGroupWork, this.getHansokuUserDto().getHaUserId(), true);
		}catch(PublicGoodsCdLogic.PublicGoodsCdLogicException e){
			int exceptionCode = e.getExceptionCode();
			if(exceptionCode == PublicGoodsCdLogic.EXCEPTION_CODE_SEQUENCE_DIGIT_OVER){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma02401Form:gwPublicGoodsCd", "Iapp0014");
			}else{
				//桁数以外のエラーはExceptionをthrowする
				throw new Exception(e);
			}
		}

		return null;
	}

	/**
	 * トータル時間算出-設定(店舗ごと)

	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma024D2() {

		//詳細画像の並び変え
		sortImageFile();

		//選択中のタブを保持
        this.currentTabIndex = this.selectedTabIndex;

		//商品価格画面に遷移
		return Hmma024D2Page.class;
	}

	/**
	 * 業務商品紐付-業務商品選択(一括・店舗ごと共通)

	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 )
	public Class<?> doHmma024D3() {

		//詳細画像の並び変え
		sortImageFile();

		selectedGoodsWorkListItems = new ArrayList<GoodsWorkDto>();
        if (goodsWorkListItems != null) {
            for (GoodsWorkDto goodsWorkDto : goodsWorkListItems) {
            	selectedGoodsWorkListItems.add(goodsWorkDto.clone());
    		}
        }
		//選択中のタブを保持
        this.currentTabIndex = this.selectedTabIndex;

		//商品価格画面に遷移
		return Hmma024D3Page.class;
	}

	/**
	 * 業務商品紐付-店舗選択
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",goodsWorkLinkItems")
	public Class<?> doHmma024D4() {

		//詳細画像の並び変え
		sortImageFile();

		//選択中のタブを保持
        this.currentTabIndex = this.selectedTabIndex;

		//商品価格画面に遷移
		return Hmma024D4Page.class;
	}

	/**
	 * 使用回数算出-表示設定
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",goodsWorkDetailsDtoItems")
	public Class<?> doHmma024D5() {

		//詳細画像の並び変え
		sortImageFile();

		//選択中のタブを保持
        this.currentTabIndex = this.selectedTabIndex;

		//使用回数算出-表示設定(店舗ごと)画面に遷移
		return Hmma024D5Page.class;
	}

	/**
	 * ポイントシステム商品単位有無の取得
	 *
	 * @return 商品グループリスト
	 */
	public boolean ajaxChangeTenpoGroupPointSystemGoods(){

		if(GrStr.isBlank(this.changeTenpoGroupNo)) {
			return true;
		}

		return this.hmma02401Logic.getPointSystemGoods(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.changeTenpoGroupNo));
	}

	/**
	 * 同一商品(業務)候補リストの取得
	 *
	 * @return 同一商品(業務)候補リスト
	 */
	public ArrayList<FormListDto> ajaxChangeTenpoGroupSameGoodsWorkList(){
		if(GrStr.isBlank(this.changeTenpoGroupNo)) {
			return null;
		}

		FormListDto fldto ;
		//同一商品リストの設定
		ArrayList<FormListDto> formWorkList = new ArrayList<FormListDto>();
		fldto = new FormListDto("なし","0");
		formWorkList.add(fldto);
		this.goodsWorkItems = this.hmma02401Logic.selectGoodsWorkList(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.changeTenpoGroupNo));
		for(GoodsWorkDto goodsInfo : goodsWorkItems) {
			fldto = new FormListDto(goodsInfo.getGwPublicGoodsCd() + "：" + goodsInfo.getGwGoodsWorkName(), goodsInfo.getGwGoodsWorkId());
			formWorkList.add(fldto);
		}

		return formWorkList ;
	}

	/**
	 * 同一商品(店販)候補リストの取得
	 *
	 * @return 同一商品(店販)候補リスト
	 */
	public ArrayList<FormListDto> ajaxChangeTenpoGroupSameGoodsSellList(){
		if(GrStr.isBlank(this.changeTenpoGroupNo)) {
			return null;
		}

		FormListDto fldto ;
		//同一商品リストの設定
		ArrayList<FormListDto> formSellList = new ArrayList<FormListDto>();
		fldto = new FormListDto("なし","0");
		formSellList.add(fldto);
		this.goodsSellItems = this.hmma02401Logic.selectGoodsSellList(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.changeTenpoGroupNo));
		for(GoodsDto goodsInfo : goodsSellItems) {
			fldto = new FormListDto(goodsInfo.getGdsPublicGoodsCd() + "：" + goodsInfo.getGdsGoodsName(), goodsInfo.getGdsGoodsId());
			formSellList.add(fldto);
		}

		return formSellList ;
	}

	/**
	 * ポイント設定区分：[設定なし]のValue
	 */
	public String getGddPointKbn0Value(){

		return HmConst.GOODS_POINTKBN_NO;
	}
	/**
	 * ポイント設定区分：[自動]のValue
	 */
	public String getGddPointKbn1Value(){

		return HmConst.GOODS_POINTKBN_AUTO;
	}
	/**
	 * ポイント設定区分：[手動]のValue
	 */
	public String getGddPointKbn2Value(){

		return HmConst.GOODS_POINTKBN_MANUAL;
	}

	/**
	 * セール金額区分：[金額指定]のValue
	 */
	public String getGddSalePriceKbn1Value(){

		return HmConst.GOODS_SALEPRICEKBN_PRICE;
	}

	/**
	 * セール金額区分：[割引率指定]のValue
	 */
	public String getGddSalePriceKbn2Value(){

		return HmConst.GOODS_SALEPRICEKBN_PERCENT;
	}

	/**
	 * タイムセール金額区分：[金額指定]のValue
	 */
	public String getGddTimesalePriceKbn1Value(){

		return HmConst.GOODS_TSALEPRICEKBN_PRICE;
	}

	/**
	 * タイムセール金額区分：[割引率指定]のValue
	 */
	public String getGddTimesalePriceKbn2Value(){

		return HmConst.GOODS_TSALEPRICEKBN_PERCENT;
	}

	/**
	 * タイムセール実施区分：[毎日]のValue
	 */
	public String getGddTimesaleOpeKbn1Value(){

		return HmConst.GOODS_TSALEOPEKBN_DAY;
	}

	/**
	 * タイムセール実施区分：[曜日指定]のValue
	 */
	public String getGddTimesaleOpeKbn2Value(){

		return HmConst.GOODS_TSALEOPEKBN_WEEK;
	}

	/**
	 * タイムセール実施区分：[期間指定]のValue
	 */
	public String getGddTimesaleOpeKbn3Value(){

		return HmConst.GOODS_TSALEOPEKBN_TERM;
	}

	/**
	 * 商品金額フラグのValue
	 */
	public String getGdsGoodsPriceFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * 商品金額フラグのValue
	 */
	public String getGdsGoodsPriceFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * アプローチ商品フラグのValue
	 */
	public String getgdsApproachFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * アプローチ商品フラグのValue
	 */
	public String getgdsApproachFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * ポイントフラグのValue
	 */
	public String getGdsPointFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * ポイントフラグのValue
	 */
	public String getGdsPointFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * セールフラグのValue
	 */
	public String getGdsSaleFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * セールフラグのValue
	 */
	public String getGdsSaleFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * タイムセールフラグのValue
	 */
	public String getGdsTimesaleFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * タイムセールフラグのValue
	 */
	public String getGdsTimesaleFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * トータル時間算出フラグのValue
	 */
	public String getTotalTimeFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * トータル時間算出フラグのValue
	 */
	public String getTotalTimeFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * 業務商品紐付フラグのValue
	 */
	public String getGoodsWorkLinkFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * 業務商品紐付フラグのValue
	 */
	public String getGoodsWorkLinkFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * ポイント設定表示・非表示
	 */
	public String getPointSystemGoodsDispStyle(){

		return this.hmma02401Logic.getPointSystemGoods(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.tenpoGroup)) ? "display:;" : "display:none;";
	}

	/**
	 * 作業時間フラグのValue
	 */
	public String getWorkTimeFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * 作業時間フラグのValue
	 */
	public String getWorkTimeFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * Live Membersへの表示設定フラグのValue
	 */
	public String getGdsServiceDispFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * Live Membersへの表示設定フラグのValue
	 */
	public String getGdsServiceDispFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * 仕入先フラグのValue
	 */
	public String getGdsSupplierFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * 仕入先フラグのValue
	 */
	public String getGdsSupplierFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * 仕入先（業務用）フラグのValue
	 */
	public String getGwSupplierFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * 仕入先（業務用）フラグのValue
	 */
	public String getGwSupplierFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * 商品原価（業務用）フラグのValue
	 */
	public String getGwGoodsCostFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * 商品原価（業務用）フラグのValue
	 */
	public String getGwGoodsCostFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * サムネイル画像の有無
	 * @return
	 */
	public boolean isUpedthumbnailImage(){

		if (GrStr.isBlank(thumbnailImageUrl)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * サムネイル画像のurl
	 * @return
	 */
	public String getthumbnailImageSrc(){

		return thumbnailImageUrl;
	}

	/**
	 * 詳細画像のurl
	 * @return
	 */
	public String getGoodsImageSrc(){

		return goodsImageItems.get(goodsImageIndex);
	}

	/**
	 * 詳細画像の削除
	 * @return
	 */
	public String getdoImageFileDelLinkOnclick(){

		return "imageFileDellinkSubmit('includeChildBody:hmma02401Form:goodsImageItems:" + goodsImageIndex + ":doImageFileDel', '" + goodsImageItems.get(goodsImageIndex) + "');";

	}

	/**
	 * 詳細画像の登録可否
	 * @return
	 */
	public boolean isUploadAbleGoodsImage(){

		if (imageFileCnt >= 5) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 顧客グループごと金額:偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGroupGoodsAmountRowsClass() {

		return (kokyakuGroupGoodsAmountIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 顧客グループごと送料の有無
	 * @return
	 */
	public boolean isFreePostage() {

		if (kokyakuGroupGoodsAmountItems != null && kokyakuGroupGoodsAmountItems.size() > 0) {
			if (kokyakuGroupGoodsAmountItems.get(kokyakuGroupGoodsAmountIndex).isKgaPostageFreeFlg()) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	/**
	 * チケット合計回数の有無
	 * @return
	 */
	public boolean isNullTotalRound() {

		if (totalRound == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * チケット合計施術時間（分）の有無
	 * @return
	 */
	public boolean isNullTotalWorkingMins() {

		if (totalWorkingMins == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * チケット合計回数の有無
	 * @return
	 */
	public boolean isNullTotalAvailablePrice() {

		if (totalAvailablePrice == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * コースチケット設定表示・非表示
	 */
	public String getcourseTicketsDispStyle(){

		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn) ) {
			return "display:block;";
		} else {
			return "display:none;";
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
	 * アプローチ商品の有無
	 *
	 * @return
	 */
	public boolean isExistslumpApproachGoodsDtoItems() {

		if (lumpApproachGoodsDtoItems != null && lumpApproachGoodsDtoItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 特定機材設定 コースチケット回数
	 * @return
	 */
	public int getCtRoundNo() {

		return courseTicketsDetailsDtoIndex+1;
	}

	/**
	 * 特定機材設定
	 *
	 * @return
	 */
	public String getdoHmma024A5CourseLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma02401Form:courseTicketsDetailsDtoItems:"+this.courseTicketsDetailsDtoIndex+":doHmma024A5Course');";
	}

	/**
	 * 特定機材設定 月間チケッ回数
	 * @return
	 */
	public int getmmfgdRoundNo() {

		return monthlyMembershipFeeGoodsDetailsDtoIndex+1;
	}

	/**
	 * 特定機材設定
	 *
	 * @return
	 */
	public String getdoHmma024A5MonthlyLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma02401Form:monthlyMembershipFeeGoodsDetailsDtoItems:"+this.monthlyMembershipFeeGoodsDetailsDtoIndex+":doHmma024A5Monthly');";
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
	 * 商品IDで商品情報を設定
	 * @return
	 */
	public Class<?> doGoodsSet() {

		if (this.goodsGroupDeleteFlg) {
			this.taiouGoodsItems = null;
			this.taiouGoodsIndex = 0;
			this.goodsGroupDeleteFlg = false;
		}
		if(this.mcGoodsId != null){

			GoodsDto gDto = this.hmma02401Logic.selectGoods(this.getHansokuUserDto().getCompanyCd(), this.mcGoodsId);

			if(gDto != null){
				if (this.taiouGoodsItems != null) {
					for (GoodsOptionMappingDto dto : this.taiouGoodsItems) {
						if(gDto.getGdsGoodsId().equals(dto.getRltGoodsId())
								&& !dto.isTaiouGoodsDeleteFlg()) {
							// 既に対応商品に追加されている商品は選択できません。
							this.mcGoodsId = null;
							throw new AppFacesException("Eapp1273");
						}
					}
				} else {
					this.taiouGoodsItems = new ArrayList<GoodsOptionMappingDto>();
				}

				GoodsOptionMappingDto gom = new GoodsOptionMappingDto();
				gom.setRltGoodsId(gDto.getGdsGoodsId());
				gom.setTaiouPublicGoodsCd(gDto.getGdsPublicGoodsCd());
				gom.setTaiouGoodsGroupName(gDto.getGdsGoodsGroupName());
				gom.setTaiouGoodsName(gDto.getGdsGoodsName());
				gom.setTaiouGoodsDeleteFlg(false);
				gom.setTaiouGoodsPriceInputFlg(gDto.isGddPriceInputFlg());
				gom.setTaiouGoodsPrice(gDto.getGddGoodsPrice());
				gom.setTaiouGoodsCost(gDto.getGddGoodsCost());
				if(HmConst.REGISTER_ALL.equals(gDto.getGdsGoodsPriceFlg())){
					gom.setTaiouGoodsPriceFlg(true);
				} else {
					gom.setTaiouGoodsPriceFlg(false);
				}

				this.taiouGoodsItems.add(gom);
				this.mcGoodsId = null;
			}
		}
		return null;
	}

	/**
	 * 削除するボタンオンクリックイベント
	 * @return
	 */
	public String getDoTaiouGoodsDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02401Form:taiouGoodsItems:" + this.taiouGoodsIndex + ":doTaiouGoodsDelete');";
	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?> doTaiouGoodsDelete() {

		if (this.taiouGoodsItems != null
				&& this.taiouGoodsItems.get(taiouGoodsIndex) != null) {

			this.taiouGoodsItems.get(taiouGoodsIndex).setTaiouGoodsDeleteFlg(true);
		}
		return null;
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02616Onclick() {

		return "callHmma02616('" + this.taiouGoodsItems.get(taiouGoodsIndex).getRltGoodsId() + "'," + this.schTenpoGroupNo + ");";
	}

	/**
	 * 除外店舗設定画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ", tenpoDtoItems, selected024B1ExcludeShopDtoItems")
	public Class<?> doHmma024B1() {

		//詳細画像の並び変え
        sortImageFile();

        // 編集前情報保持
		strExcludeShopListHid = strExcludeShopList;
		strExcludeBusinessUseShopListHid = strExcludeBusinessUseShopList;

        // 除外店舗リストの候補
        tenpoDtoItems = new ArrayList<FormListDto>();
        // 既に選択された除外店舗リスト(初回遷移時はnull、繰り返し遷移時の前回情報)
        selected024B1ExcludeShopDtoItems = new ArrayList<FormListDto>();

        // 商品区分が「業務」かそれ以外でhtmlの表示処理が分岐しているため、IDを別にしている
        if (HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSalesKbn)) {
            if (tenpoGroupWorkItems != null) {
            	for (int i = 0; i < tenpoGroupWorkItems.size(); i++) {
            		FormListDto formListDto = tenpoGroupWorkItems.get(i);
            		if (!HmConst.TENPO_GROUP_NAME_ALL.equals(formListDto.getLabel())) {
            			tenpoDtoItems.add(formListDto);
            		}
            	}
            }
            if (excludeBusinessUseShopDtoItems != null) {
            	for (FormListDto formListDto : excludeBusinessUseShopDtoItems) {
            		selected024B1ExcludeShopDtoItems.add(formListDto);
            	}
            }
        } else {
            if (tenpoGroupItems != null) {
            	for (int i = 0; i < tenpoGroupItems.size(); i++) {
            		FormListDto formListDto = tenpoGroupItems.get(i);
            		if (!HmConst.TENPO_GROUP_NAME_ALL.equals(formListDto.getLabel())) {
            			tenpoDtoItems.add(formListDto);
            		}
            	}
            }
            if (excludeShopDtoItems != null) {
            	for (FormListDto formListDto : excludeShopDtoItems) {
            		selected024B1ExcludeShopDtoItems.add(formListDto);
            	}
            }
        }

        this.taiouGoodsItems = new ArrayList<GoodsOptionMappingDto>();
		// 除外店舗設定画面に遷移
		return Hmma024B1Page.class;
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

		return isExistsexcludeShopDtoItems_Common(excludeShopDtoItems);
	}

	/**
	 * 除外店舗名(商品区分が業務の場合)
	 *
	 * @return String
	 */
	public String getexcludeBusinessUseShopNameDsp() {

		return strExcludeBusinessUseShopList;
	}

	/**
	 * 除外店舗の有無(商品区分が業務の場合)
	 *
	 * @return
	 */
	public boolean isExistsexcludeBusinessUseShopDtoItems() {

		return isExistsexcludeShopDtoItems_Common(excludeBusinessUseShopDtoItems);
	}

	/**
	 * 除外店舗の有無
	 *
	 * @param formListDto
	 * @return boolean
	 */
	public boolean isExistsexcludeShopDtoItems_Common(List<FormListDto> formListDto) {

		if (formListDto != null && formListDto.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 取り扱い対象外商品ID取得処理
	 *
	 * @param formListDto
	 * @return 商品ID
	 */
	public String ajaxChangeTenpoGroupSetExGoodsId() throws Exception {
		if (this.isCustomizeOMG()) {
			excludeGoodsId = this.hmma02401Logic.getExcludeGoodsId(this);
		}
		return excludeGoodsId;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}

	/**
	 * 保険診療区分のValue
	 */
	public String getGdsHealthInsuranceTreatmentKbn0Value(){

		return HmConst.INSURANCE_PRACTICE_OUTSIDE;
	}

	/**
	 * 保険診療区分のValue
	 */
	public String getGdsHealthInsuranceTreatmentKbn1Value(){

		return HmConst.HEALTH_INSURANCE_TREATMENT;
	}

	/**
	 * 診療区分必要か否か
	 * @return
	 */
	public boolean isNeedHealthInsuranceTreatmentKbn(){
		if(this.rezeptLinkMode){
			return true;
		}

		if(this.isCustomizeNotKeizAndJyusei()){
			return true;
		}

		if(this.isCustomizeExpand()){
			return true;
		}

		return false;
	}

	/**
	 * 業務商品名
	 * @return
	 */
	public String getgoodsWorkListNameDsp() {
		return goodsWorkListItems.get(goodsWorkListIndex).getGwGoodsWorkName();
	}

	/**
	 * 業務商品商品一覧の最後か否か
	 * @return
	 */
	public boolean isLastgoodsWorkListDtoItems() {

		if (goodsWorkListItems == null) {
			return true;
		}
		if (goodsWorkListItems.size()-1 == goodsWorkListIndex) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 業務商品の有無
	 *
	 * @return
	 */
	public boolean isExistsGoodsWorkListItems() {

		if (goodsWorkListItems != null && goodsWorkListItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}
}