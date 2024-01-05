/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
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
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ChmMaterialGroupExpDto;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsOptionDto;
import jp.co.groony.hm.dto.GoodsOptionMappingDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;
import jp.co.groony.hm.dto.MaterialExpDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.hm.dto.ReceiptGroupingGoodsDto;
import jp.co.groony.hm.logic.PublicGoodsCdLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 商品の編集
 * @author T.Anzawa
 *
 */
public class Hmma02403Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	public List<GoodsOptionDto> productItems;
	public GoodsOptionDto product;
	public int productIndex;
	public int productNo;
	@Required
	public String gdsoptType;
	public List<FormListDto> gdsoptTypeItems;
	@Length(minimum = 0, maximum = 99)
	public String gdsoptTitle;
	@Length(minimum = 0, maximum = 99)
	public String gdsoptTitleElement01;
	@Length(minimum = 0, maximum = 99)
	public String gdsoptTitleElement02;
	@Length(minimum = 0, maximum = 99)
	public String gdsoptTitleElement03;
	@Length(minimum = 0, maximum = 99)
	public String gdsoptTitleElement04;
	@Length(minimum = 0, maximum = 99)
	public String gdsoptTitleElement05;
	@Length(minimum = 0, maximum = 99)
	public String gdsoptTitleElement06;
	@Length(minimum = 0, maximum = 99)
	public String gdsoptTitleElement07;
	@Length(minimum = 0, maximum = 99)
	public String gdsoptTitleElement08;
	@Length(minimum = 0, maximum = 99)
	public String gdsoptTitleElement09;
	@Length(minimum = 0, maximum = 99)
	public String gdsoptTitleElement10;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 画像削除チェック
	 */
	@PageScope
	public boolean delOption;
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

	/**
	 * 同一商品リスト
	 */
	private List<GoodsWorkDto>		goodsWorkItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 所属店舗グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> tenpoGroupItems;
	/**
	 * 商品グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> goodsGroupItems;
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
	 * 保険商品支払
	 */
	@PageScope
	public String insuranceFlag;
	/**
	 * 仕入先リスト
	 */
	@PageScope
	public List<FormListDto> gddSupplierCdItems;
	/**
	 * 同一業務商品リスト：表示は店販画面
	 */
	@PageScope
	public List<FormListDto> sameGoodsWorkItems;

	/**
	 * 商品個別消費税リスト
	 */
	@SubapplicationScope
	public List<FormListDto> goodsTaxItems;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/**
	 * 店舗が変更された際のフラグ
	 */
	@SubapplicationScope
	public boolean blnChangeTenpoFlg;
//	/**
//	 * 売上区分リスト
//	 */
//	@SubapplicationScope
//	public List<FormListDto> goodsSalesKbnItems;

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
     * チケット合計利用金額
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
	 * マンスリーチケット取扱い名（特定機器）
	 */
	@PageScope
	public String smmfgName;

	/**
	 * 表示用公開商品コード
	 */
	@PageScope
	public String gdsPublicGoodsCdDisp;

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

	/**
	 * 除外店舗オフィスコード一覧（更新用）
	 */
	@PageScope
	public List<String> listExcludeOfficeName;

	@SubapplicationScope
	public String excludeGoodsId;

	/**
	 * 同一業務商品（変更管理用）
	 */
	@SubapplicationScope
	public String oldSameGoodsWorkId;

	/**
	 * 商品ID（パラメータ用）
	 */
	@PageScope
	public String goodsId4Param;

	/**
	 * 選択業務商品一覧
	 */
	@SubapplicationScope
	public List<GoodsWorkLinkDto> selectedGoodsWorkLinkItems;

	/**
	 * 一括選択業務商品一覧
	 */
	@SubapplicationScope
	public List<GoodsWorkDto> selectedGoodsWorkListItems;

	/**
	 * トータル時間算出店舗選択一覧
	 */
	@SubapplicationScope
	public List<GoodsDetailsDto> selectedGoodsDetailsListItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/


	/**
	 * 画像の有無
	 */
	@PageScope
	public boolean goodsImageFlg;

	/**
	 * ポイントシステム商品単位使用区分
	 */
	@PageScope
	public boolean pointSystemGoods;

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
	 * 工程編集フラグ（0：一括、1：店舗ごと）
	 */
	@SubapplicationScope
	public String processSetFlg;
	/**
	 * 商品ID
	 */
	@PageScope
	public String mcGoodsId;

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
	 * 商品原価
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
	 * その他機能材タブ表示
	 */
	@PageScope
	public boolean otherTabFlg;

	/**
	 * 工程回目リスト
	 */
	@PageScope
	public List<ProcessRoundDto> processRoundItems;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02403Logic hmma02403Logic;
	/**
	 * 画面ロジック
	 */
	public transient Hmma02401Logic hmma02401Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02403";
	/**
	 * 公開会員番号ロジック
	 */
	public transient PublicGoodsCdLogic publicGoodsCdLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return pageクラス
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

		//画面入力パラメータチェック
		if(null == this.goodsDto4Upd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//商品情報の取得
		if(this.goodsId4Param != null){
			this.goodsDto4Upd =
				this.hmma02403Logic.selGoodsById(this.getHansokuUserDto().getCompanyCd(), this.goodsId4Param);
			//領収書区分を設定 ※商品情報取得で一緒に設置するとnullの時に"0000000050"が入ったので分けて取得
			List<ReceiptGroupingGoodsDto> rggList = this.hmma02403Logic.receiptGroupingGoodsDao.selectByGoodsId(this.getHansokuUserDto().getCompanyCd(), this.goodsDto4Upd.getGdsGoodsId());
			if (rggList.size() > 0) {
				this.goodsDto4Upd.setReceiptGroupingCd(rggList.get(0).getReceiptGroupingCd());
			} else {
				this.goodsDto4Upd.setReceiptGroupingCd(null);
			}
		}
		//編集区分の設定
		this.editKbn = 1;	//編集

		//所属店舗グループリストの設定
		this.tenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroupShortNameLis(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					true,										//所属権限グループ表示
					true,										//権限内店舗グループ表示
					true);										//限内単独店舗表示

		if(this.posRestrantFlg){
			//原材料グループリストの取得
			this.materialGroupItems =
				this.goodsLogic.selMaterialGroupItems(this.getHansokuUserDto().getCompanyCd(), null);
		}

		//仕入先リストの所得
		this.gddSupplierCdItems =
			this.hmma02403Logic.getSupplierList(this.getHansokuUserDto().getCompanyCd());

		//画面情報の初期設定
		if(GrStr.isBlank(this.goodsName)){
			if (this.blnInitFlg == false) {
				this.setInitPageInfo();
			}
		}

		// 店舗グループコードに対する店舗名をセット
		for (FormListDto formListDto : this.tenpoGroupItems) {
			if (Integer.parseInt(formListDto.getValue()) == this.tenpoGroup.intValue()) {
				this.tenpoGroupNameHid = formListDto.getLabel();
				break;
			}
		}

		// 2010/09/23 hamada
		// 店舗ごとの設定画面から戻るとＩＤが消える為、DtoがNULLでなければ表示するように変更
		if (this.goodsDto4Upd != null) {
			this.goodsId = this.goodsDto4Upd.getGdsGoodsId();
		}
		//商品グループリストの設定
		this.goodsGroupItems =
			this.goodsGroupLogic.getFormList(
					this.getHansokuUserDto().getCompanyCd(),
					Integer.valueOf(this.tenpoGroup));

		if(GrStr.isBlank(this.goodsGroupSelected)) {
			if (this.goodsGroupItems != null && this.goodsGroupItems.size() > 0) {
				this.goodsGroupSelected = this.goodsGroupItems.get(0).getValue();
			}
		}

		this.pointSystemGoods = this.hmma02403Logic.getPointSystemGoods(this.goodsDto4Upd.getCompanyCd(), this.goodsDto4Upd.getTenpoGroupNo());

		FormListDto fldto ;
		//同一商品リストの設定
		ArrayList<FormListDto> formWorkList = new ArrayList<FormListDto>();
		fldto = new FormListDto("なし","0");
		formWorkList.add(fldto);
		this.goodsWorkItems = this.hmma02403Logic.selectGoodsWorkList(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup);
		for(GoodsWorkDto goodsInfo : goodsWorkItems) {
			if (0 != goodsInfo.getTenpoGroupNo()) {
				fldto = new FormListDto(goodsInfo.getGwPublicGoodsCd() + "：" + goodsInfo.getGwGoodsWorkName(), goodsInfo.getGwGoodsWorkId());
				formWorkList.add(fldto);
			}
		}
		this.sameGoodsWorkItems = formWorkList ;

//		//売上区分リストの設定
//		if (this.goodsSalesKbnItems == null) {
//			this.goodsSalesKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_GOODS_SALES_KBN);
//		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma02403Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

    	//ECサイトの契約有無
    	ecSiteAble = hmma02403Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());
    	//顧客グループごとの料金
    	if (ecSiteAble) {
    		//初期値
    		if (this.blnInitFlg == false) {
    			kokyakuGroupGoodsAmountItems = hmma02403Logic.selectByKgaGoodsId(this.hansokuUserDto.getCompanyCd(), this.goodsDto4Upd.getGdsGoodsId());
    		}
    		if (kokyakuGroupGoodsAmountItems != null && kokyakuGroupGoodsAmountItems.size() > 0) {
    			kokyakuGrpAmountDisp = true;
    		} else {
    			kokyakuGrpAmountDisp = false;
    		}
    	}

		if (this.blnInitFlg == false) {
        	//画像ファイルをテンポラリにコピーと詳細画像リストの取得
    		if (tempFolder == null) {
    			tempFolder = createTempDirName();
    		}
    		goodsImageItems = hmma02403Logic.copyImageTotemp(this);
    		imageFileCnt = goodsImageItems.size();

    		if (!GrStr.isBlank(goodsDto4Upd.getGdsGoodsImage())) {

        		//サムネイル画像
        		thumbnailImageUrl =
        			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + "/" +
        			HmConst.COMPANY_FOLDER_NAME + "/" +
        			this.hansokuUserDto.getCompanyCd() + "/" +
        			HmConst.GOODS_FOLDER_NAME + "/" +
        			"temp" + "/" + tempFolder + "/" +
        			HmConst.GOODS_THUMBNAIL_FOLDER_NAME + "/" + goodsDto4Upd.getGdsGoodsImage();
    		}

		}

		if (tempFolder2 == null) {
			tempFolder2 = createTempDirName();
		}

	   	// 商品ごと作業時間
		if(this.blnInitFlg == false) {
			if(GrStr.isBlank(this.workTimeFlg)){
				// 一括／店舗ごと 判定
				this.workTimeFlg = HmConst.REGISTER_ALL;	// 一括
				Timestamp workTime = null;
				Timestamp lastReservationTime = null;
				int cnt = 0;
				for(GoodsDetailsDto gdDto : this.goodsDetailsItems) {
					if(0 == cnt) {
						workTime = gdDto.getWorkingHours();
						lastReservationTime = gdDto.getGddLastReservationTime();
						cnt++;
						continue;
					}
					Timestamp compTime = gdDto.getWorkingHours();
					Timestamp compReserveTime = gdDto.getGddLastReservationTime();
					if(null == workTime && null == compTime && null == lastReservationTime && null == compReserveTime)
						continue;
					if((null == workTime && null != compTime )|| (null == lastReservationTime && null != compReserveTime)) {
						this.workTimeFlg = HmConst.REGISTER_UNIT;	// 店舗ごと
						break;
					}
					if((null != workTime && null == compTime ) || (null != lastReservationTime && null == compReserveTime)) {
						this.workTimeFlg = HmConst.REGISTER_UNIT;	// 店舗ごと
						break;
					}
					if(null != workTime && null != compTime && true != workTime.equals(compTime)) {
						this.workTimeFlg = HmConst.REGISTER_UNIT;	// 店舗ごと
						break;
					}
					if(null != lastReservationTime && null != compReserveTime && true != lastReservationTime.equals(compReserveTime)) {
						this.workTimeFlg = HmConst.REGISTER_UNIT;	// 店舗ごと
						break;
					}
					cnt++;
				}

				this.workTimeHh = "-1";
				this.workTimeMm = "-1";
				if(null != workTime && HmConst.REGISTER_ALL.equals(this.workTimeFlg)) {
					SimpleDateFormat hhSdf = new SimpleDateFormat("HH");
					SimpleDateFormat mmSdf = new SimpleDateFormat("mm");
					this.workTimeHh = hhSdf.format(GrDate.calendarToTimestamp(GrDate.cnvTimestamp2Calendar(workTime)));
					this.workTimeMm = mmSdf.format(GrDate.calendarToTimestamp(GrDate.cnvTimestamp2Calendar(workTime)));
				}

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

				this.lastReservationTimeHh = "-1";
				this.lastReservationTimeMm = "-1";
				if(null != lastReservationTime && HmConst.REGISTER_ALL.equals(this.workTimeFlg)) {
					SimpleDateFormat hhSdf = new SimpleDateFormat("HH");
					SimpleDateFormat mmSdf = new SimpleDateFormat("mm");
					this.lastReservationTimeHh = hhSdf.format(GrDate.calendarToTimestamp(GrDate.cnvTimestamp2Calendar(lastReservationTime)));
					this.lastReservationTimeMm = mmSdf.format(GrDate.calendarToTimestamp(GrDate.cnvTimestamp2Calendar(lastReservationTime)));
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

		//チケット（回数券）区分
		if (gdsTicketKbn == null) {
    		gdsTicketKbn = HmConst.GDS_TICKET_KBN_NOT_TICKET;
		}

		//コースチケット利用可能日数の初期値は無期限
		if (limitDaysFlg == null) {
			limitDaysFlg = false;
		}

		//コースチケット詳細
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn)
				&& courseTicketsDetailsDtoItems != null && courseTicketsDetailsDtoItems.size() > 0) {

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

		// 月会費への表示設定
		if (monthlyMembershipFeeGoodsDetailsDtoItems == null) {
			monthlyMembershipFeeGoodsDetailsDtoItems = hmma02403Logic.selectMMFGoodsDetails(this.getHansokuUserDto().getCompanyCd(), this.goodsDto4Upd.getGdsGoodsId());
		}

		if (HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(gdsTicketKbn)
				&& monthlyMembershipFeeGoodsDetailsDtoItems != null && monthlyMembershipFeeGoodsDetailsDtoItems.size() > 0) {

        	//チケット合計回数
			totalSubscriptionRound = monthlyMembershipFeeGoodsDetailsDtoItems.size();
			totalSubscriptionWorkingMins = 0;
			totalSubscriptionAvailablePrice = 0;
    		for (MonthlyMembershipFeeGoodsDetailsDto monthlyMembershipFeeGoodsDetailsDto : this.monthlyMembershipFeeGoodsDetailsDtoItems) {
            	//チケット合計施術時間（分）
    			totalSubscriptionWorkingMins += monthlyMembershipFeeGoodsDetailsDto.getWorkingMins();
            	//チケット合計利用金額
    			totalSubscriptionAvailablePrice += monthlyMembershipFeeGoodsDetailsDto.getAvalablePrice();

    		}
		} else {

        	//チケット合計回数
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

    	//帳票区分リスト取得
    	gdsReportKbnItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_GDS_REPORT_KBN );

		// 領収書区分
		this.receiptGroupingCdItems = this.hmma02401Logic.selectListReceiptGrouping(this.getHansokuUserDto().getCompanyCd());

		//診療区分リスト取得
		this.medicalKbnItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_MEDICAL_KBN );
		this.medicalKbnItems.add(0, new FormListDto("－", null));

		//実費・物販区分リスト取得
		this.actualExpenseGoodsSaleKbnItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_ACTUAL_EXPENSE_GOODS_SALE_KBN );
		this.actualExpenseGoodsSaleKbnItems.add(0, new FormListDto("－", null));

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
		if ("/view/hmma/hmma024/hmma024A6.html".equals(this.previousViewId)) {
			this.equipmentTabFlg = true;
        	this.selectedTabIndex = this.currentTabIndex;
		}

    	//コースチケット特定機材設定範囲
		if (this.goodsEquipmentSettingFlg == null) {
			this.goodsEquipmentSettingFlg = 0;
		}
		this.goodsEquipmentSettingFlgBackup = this.goodsEquipmentSettingFlg;

		// 月間チケット特定機材設定範囲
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
		if (this.isCustomizeOMG()) {
			this.schTenpoGroupNo = this.goodsDto4Upd.getTenpoGroupNo();
			this.mcGoodsId = null;
			this.goodsGroupDeleteFlg = false;
			this.optionGoodsEnable = true;
			if (this.listExcludeOfficeName != null && this.listExcludeOfficeName.size() > 0) {
				this.selected024B1ExcludeShopDtoItems =
					this.tenpoGroupLogic.getExcludeShopNameList(this.getHansokuUserDto().getCompanyCd(), this.goodsDto4Upd.getGdsGoodsId(), "1");
			}
			this.excludeGoodsId = this.hmma02403Logic.getExcludeGoodsId(this);
		}

    	// 除外店舗リスト
		if(GrFile.getFnameFromUrl(this.previousViewId).equals("hmma024B1.html")){
			if (selected024B1ExcludeShopDtoItems != null) {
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
        			strExcludeShopListHid = strExcludeShopList;
        		}
                selected024B1ExcludeShopDtoItems = null;
			}
    	}

		// 商品個別消費税率一覧設定
		goodsTaxItems = this.hmma02403Logic.getGoodsTaxItems(this);

		//レセコン連携モードの取得
		this.rezeptLinkMode = this.hmma02403Logic.getRezeptLinkMode(this.getHansokuUserDto().getCompanyCd());

		//トータル時間算出店舗設定情報
		if(HmConst.REGISTER_ALL.equals(goodsWorkLinkFlg) && GrFile.getFnameFromUrl(this.previousViewId).equals("hmma024D2.html")){
			if (selectedGoodsDetailsListItems != null) {
				//選択された業務商品を受け取る
				goodsDetailsItems = null;
				goodsDetailsItems = new ArrayList<GoodsDetailsDto>();
				for (GoodsDetailsDto goodsdetailsDto : selectedGoodsDetailsListItems) {
					goodsDetailsItems.add(goodsdetailsDto.clone());
				}
				selectedGoodsDetailsListItems = null;

			}
		}
		//一括業務商品
		if(HmConst.REGISTER_ALL.equals(goodsWorkLinkFlg) && GrFile.getFnameFromUrl(this.previousViewId).equals("hmma024D3.html")){
			if (selectedGoodsWorkListItems != null) {
				//選択された業務商品を受け取る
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

		// コースチケットの登録
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn) && this.ticketAccountInputFlg
				&& (null == this.courseTicketsDetailsDto
						|| null == this.courseTicketsDetailsDto.getProcessRoundItems())) {
			this.courseTicketsDetailsDto = new CourseTicketsDetailsDto();
			Integer officeCd = 0;
			if (null != goodsDetailsItems && goodsDetailsItems.size() > 0) {
				officeCd = goodsDetailsItems.get(0).getOfficeCd();
			}
			List<ProcessRoundDto> prList = hmma02403Logic.getProcessRoundList(this.getHansokuUserDto().getCompanyCd(),
					officeCd, this.goodsId, 0);

			if (prList != null && prList.size() > 0) {

				// 編集時にHmma02406aで工程金額が表示されないので修正
				for (ProcessRoundDto processRoundDto : prList) {
					if (HmConst.MONEY_DIVISION_PRICE.equals(processRoundDto.getMoneyDivisionKbn())) {
						// 円
						processRoundDto.setMoney(processRoundDto.getMoneyDivision());
					} else {
						// %
						processRoundDto.setDivision(processRoundDto.getMoneyDivision());
					}
				}
				this.courseTicketsDetailsDto.setProcessRoundItems(prList);
			}
		}

		if ((this.processRoundEditKbn == 3 || this.ticketAccountInputFlg) && null != this.courseTicketsDetailsDto
				&& null != this.courseTicketsDetailsDto.getProcessRoundItems()) {
			this.processRoundItems = this.courseTicketsDetailsDto.getProcessRoundItems();
		} else {
			this.processRoundItems = new ArrayList<ProcessRoundDto>();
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

		List<GoodsOptionDto> list = hmma02403Logic.selectGoodsOption(getHansokuUserDto().getCompanyCd(), goodsDto4Upd.getGdsGoodsId());
		if(list.size() == 0) {
			List<GoodsOptionDto> workList = new ArrayList<GoodsOptionDto>();
			for(int i = 0; i < 5; i++) {
				GoodsOptionDto work = new GoodsOptionDto();
				workList.add(work);
			}
			list = workList;
		}
		for(GoodsOptionDto m : list) {
			m.setGdsoptTypeItems(ShowType.getListBox());
			m.setGdsoptType(m.getGdsoptTitleType());
		}
		productItems = list;

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		//変更前の所属店舗グループを保持
		if (!this.facesMessageHelper.hasMessages()) {
    		tenpoGroupHid = tenpoGroup;
    		this.schTenpoGroupNo = this.tenpoGroup;
		}

    	/*
    	 * 更新でnullのとき、リストの先頭（-1）が選択され、IEで値が取れたり、取れなかったりするので必須エラーに引っかかるから
    	 * RequiredのtargetからdoUpdateを外す
    	 * nullの場合は初期値（-1）を設定
    	 */
		if (this.workTimeMm == null) {
			this.workTimeMm = "-1";
		}
		return null;
	}

	/**
	 * 編集内容をクリアして初期表示状態に戻す
	 */
	public void doEditClear() throws IOException {

		this.setInitPageInfo();

    	//画像ファイルをテンポラリにコピーと詳細画像リストの取得
		goodsImageItems = hmma02403Logic.copyImageTotemp(this);
		imageFileCnt = goodsImageItems.size();

		if (!GrStr.isBlank(goodsDto4Upd.getGdsGoodsImage())) {

    		//サムネイル画像
    		thumbnailImageUrl =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + "/" +
    			HmConst.COMPANY_FOLDER_NAME + "/" +
    			this.hansokuUserDto.getCompanyCd() + "/" +
    			HmConst.GOODS_FOLDER_NAME + "/" +
    			"temp" + "/" + tempFolder + "/" +
    			HmConst.GOODS_THUMBNAIL_FOLDER_NAME + "/" + goodsDto4Upd.getGdsGoodsImage();
		}

	}

	/**
	 * 画面情報設定
	 */
	private void setInitPageInfo() {

		GoodsDetailsDto gdDto = new GoodsDetailsDto();

		//一括設定用に商品明細の最初のレコードの情報を設定
		if (this.goodsDetailsItems != null && this.goodsDetailsItems.size() > 0) {
			gdDto = this.goodsDetailsItems.get(0);
		}

		//画面表示情報
		this.regDate = this.goodsDto4Upd.getRegDate();						//登録日時
		this.tenpoGroup  = this.goodsDto4Upd.getTenpoGroupNo();				//所属店舗グループ（プルダウン）
		this.tenpoGroupHid  = this.goodsDto4Upd.getTenpoGroupNo();				//所属店舗グループ（変更前の比較用）
		this.goodsGroup  = this.goodsDto4Upd.getGdsGoodsGroup();			//所属店舗グループ（プルダウン）
		this.goodsGroupSelected  = this.goodsGroup;							//商品グループ（選択リストが空の場合、値がポストされないのでこちらに保存）
		this.goodsId = this.goodsDto4Upd.getGdsGoodsId();					//商品ID
		this.goodsName = this.goodsDto4Upd.getGdsGoodsName();				//商品名
		this.goodsNameKana = this.goodsDto4Upd.getGdsGoodsNameKana();		//商品名フリガナ
		this.abbreviateGoodsName = this.goodsDto4Upd.getGdsAbbreviateGoodsName();		//商品略称
		this.gdsPublicGoodsCd = this.goodsDto4Upd.getGdsPublicGoodsCd();	//公開商品コード
		this.gdsPublicGoodsCdDisp = this.goodsDto4Upd.getGdsPublicGoodsCd();//表示用公開商品コード
		this.gdsManufacturerPartNumber = this.goodsDto4Upd.getGdsManufacturerPartNumber();//メーカー品番
		this.sameGoodsWork = gdDto.getGddSameGoodsWorkId();						//同一店販商品ID
		this.sameGoodsWorkSelected	= this.sameGoodsWork ;
		this.oldSameGoodsWorkId		= this.sameGoodsWork ;

		this.gdsGoodsPriceFlg = this.goodsDto4Upd.getGdsGoodsPriceFlg();	//商品金額フラグ（0：一括、1：店舗ごと）
		if (HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg)) {
			this.gddGoodsPrice = gdDto.getGddGoodsPrice();					//商品金額
			this.gddGoodsCost = gdDto.getGddGoodsCost();					//商品原価
			this.gddPriceInputFlg = gdDto.isGddPriceInputFlg();				//金額手動入力フラグ
		}
		this.ticketAccountInputFlg = false;
		if(HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(goodsDto4Upd.getGdsTicketKbn())) {
			this.ticketAccountInputFlg = this.gddPriceInputFlg;
		}

		//除外店舗を全店にすると、商品詳細が存在しないため「会計時入力」フラグが取れない
		//当該商品がコースチケットでコースチケットテーブルにデータが存在しなければ、会計時入力とする
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(goodsDto4Upd.getGdsTicketKbn()) &&
				(this.goodsDetailsItems == null || this.goodsDetailsItems.size() == 0) && !this.ticketAccountInputFlg) {
			if (!this.hmma02403Logic.isExistsCourseTicket(this.getHansokuUserDto().getCompanyCd(), this.goodsId)) {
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

		this.gdsPointFlg = this.goodsDto4Upd.getGdsPointFlg();				//ポイントフラグ（0：一括、1：店舗ごと）
		if (HmConst.REGISTER_ALL.equals(this.gdsPointFlg)) {
			this.gddPointKbn = gdDto.getGddPointKbn();						//ポイント区分
//			this.gddManualPoint = gdDto.getGddManualPoint();				//手動設定ポイント
		}

		this.goodsSalesKbn = this.goodsDto4Upd.getGdsSalesKbn();			//売上区分

		this.goodsImage = this.goodsDto4Upd.getGdsGoodsImage();				//商品画像ファイル名
		this.recomendFlg = this.goodsDto4Upd.isGdsRecomendFlg();			//レコメンド対応フラグ

		if(this.posRestrantFlg){
			//原材料グループリストを表示用リストにコピー
			this.materialGroupItems = new ArrayList<ChmMaterialGroupExpDto>();
			for(ChmMaterialGroupExpDto cmgDto : (List<ChmMaterialGroupExpDto>) this.materialGroupItems4Upd){
				this.materialGroupItems.add(cmgDto.clone());
			}
		}

		//画面制御情報
		this.delOption = false;	//デフォルト
		this.goodsImageFlg = false;
		if(!GrStr.isBlank(this.goodsDto4Upd.getGdsGoodsImage())){
			this.goodsImageFlg = true;
		}
		//画面保持情報の設定
		this.goodsNameOld = this.goodsDto4Upd.getGdsGoodsName();

		//ECサイト商品説明
		goodsText = goodsDto4Upd.getGdsGoodsText();

		//商品フッタフリーペース
		gdsFooterFreeSpace = goodsDto4Upd.getGdsFooterFreeSpace();

		//仕入先
		this.gdsSupplierFlg = this.goodsDto4Upd.getGdsSupplierFlg();	//仕入先フラグ（0：一括、1：店舗ごと）
		if (HmConst.REGISTER_ALL.equals(this.gdsSupplierFlg)) {
			this.gddSupplierCd = gdDto.getGddSupplierCd();				//仕入先コード
		}

		//SD物販商品説明文 形式区分(1:テキスト、2:html)
		gdsSdGoodsTextKbn = goodsDto4Upd.getGdsSdGoodsTextKbn();

		//HTML形式
		if (this.isSdGoodsDiscriptionTextHtml()) {

			sdGoodsTextHtml = goodsDto4Upd.getGdsSdGoodsText();
		//テキスト形式
		} else {

			sdGoodsText = goodsDto4Upd.getGdsSdGoodsText();
		}



		//チケット（回数券）区分
		gdsTicketKbn = goodsDto4Upd.getGdsTicketKbn();

		//月会費への表示設定
		if (HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(gdsTicketKbn) && !this.ticketAccountInputFlg) {
			monthlyMembershipFeeGoodsDto = hmma02403Logic.selectMMFGoods(this.getHansokuUserDto().getCompanyCd(),
					this.goodsDto4Upd.getGdsGoodsId());
			//期限日
			deadLine=monthlyMembershipFeeGoodsDto.getDeadLine();
			//売上計上日
			salesPostingDate=monthlyMembershipFeeGoodsDto.getSalesPostingDates();
			//売上計上日
			usageFrequency=monthlyMembershipFeeGoodsDto.getUsageFrequency();

			if (usageFrequency == 0) {
				subscriptionUsageCountFlag = false;
			} else {
				subscriptionUsageCountFlag = true;
			}
	}


		//頭金最低金額
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn) && !this.ticketAccountInputFlg) {

			courseGdsHandselMin = goodsDto4Upd.getGdsHandselMin();
		} else if (HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(gdsTicketKbn)) {

			chargeGdsHandselMin = goodsDto4Upd.getGdsHandselMin();
			this.insuranceFlag = this.hmma02403Logic.getChargeTicketInsFlag(this.getHansokuUserDto().getCompanyCd(), this.goodsId); // 保険商品支払
		}

		// LiveMembersへの表示設定
		if (StringUtil.isEmpty(goodsDto4Upd.getGdsServiceDispFlg())) {
			this.gdsServiceDispFlg = HmConst.REGISTER_ALL;
		} else {
			this.gdsServiceDispFlg = goodsDto4Upd.getGdsServiceDispFlg();
		}

		//サービス表示区分
		gdsServiceDispKbn = goodsDto4Upd.isGdsServiceDispKbn();
		//帳票区分
		gdsReportKbn = goodsDto4Upd.getGdsReportKbn();
		//診療区分
		this.medicalKbn = goodsDto4Upd.getMedicalKbn();
		//実費・物販区分
		this.actualExpenseGoodsSaleKbn = goodsDto4Upd.getActualExpenseGoodsSaleKbn();
		//領収書区分
		this.receiptGroupingCd = goodsDto4Upd.getReceiptGroupingCd();

		// 除外店舗リスト
		if (HmConst.TENPO_GROUP_NAME_ALL.equals(this.tenpoGroupNameHid)) {
			excludeShopDtoItems = new ArrayList<FormListDto>();
	        for (FormListDto formListDto : this.tenpoGroupItems) {
	        	for (String excludeOfficeName : this.listExcludeOfficeName) {
	        		if (formListDto.getLabel().equals(excludeOfficeName)) {
	    	        	excludeShopDtoItems.add(formListDto);
	        		}
	        	}
			}

	        List<String> aryLabelList = new ArrayList<String>();
			for (FormListDto formListDto : excludeShopDtoItems) {
				 aryLabelList.add(formListDto.getLabel());
			}
			strExcludeShopList = StringUtils.join((String[])aryLabelList.toArray(new String[0]), "／");
		}

		// 商品個別消費税率一覧設定
		if(null == goodsDto4Upd.getGdsGoodsTaxCd()) {
			goodsTax = null;
		}
		else {
			goodsTax = goodsDto4Upd.getGdsGoodsTaxCd().toString();
		}

		// トータル時間算出フラグ（0：一括、1：店舗ごと）
		this.totalTimeFlg = this.goodsDto4Upd.getTotalTimeFlg();

		// トータル時間算出区分(true:設定する、false:設定しない)
		this.totalTimeKbn = gdDto.isTotalTimeKbn();

		// 業務商品紐付フラグ（0：一括、1：店舗ごと）
		this.goodsWorkLinkFlg = this.goodsDto4Upd.getGoodsWorkLinkFlg();

		// 業務商品
		if (HmConst.REGISTER_ALL.equals(this.goodsWorkLinkFlg)) {

			if (goodsWorkLinkItems != null && goodsWorkLinkItems.size() > 0) {
			    goodsWorkListItems = goodsWorkLinkItems.get(0).getGoodsWorkDtoItems();
			}
		}

		// 最低施術間隔（日数）
		this.medicalIntervalDays = goodsDto4Upd.getMedicalIntervalDays();

		//HPBクーポン名
		this.hpbCouponName = goodsDto4Upd.getHpbCouponName();
	}

	/**
	 * 編集ボタン処理
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doUpdate() throws SRuntimeException, IOException{

		// オプション設定はDELETE->INSERTで値を設定する
		hmma02403Logic.deleteGoodsOption(getHansokuUserDto().getCompanyCd(), goodsDto4Upd.getGdsGoodsId());
		int index = 0;
		if(productItems != null) {
			for(GoodsOptionDto m : productItems) {
				m.setCompanyCd(getHansokuUserDto().getCompanyCd());
				m.setGdsoptGoodsId(goodsDto4Upd.getGdsGoodsId());
				m.setGdsoptIndex(++index);
				m.setGdsoptTitleType(m.getGdsoptType());
				hmma02403Logic.insertGoodsOption(m);
			}
		}

    	/*
    	 * 更新でnullのとき、リストの先頭（-1）が選択され、IEで値が取れたり、取れなかったりするので必須エラーに引っかかるから
    	 * RequiredのtargetからdoUpdateを外す
    	 * nullの場合は初期値（-1）を設定
    	 */
		if (this.workTimeMm == null) {
			this.workTimeMm = "-1";
		}

		//詳細画像の並び変え
        sortImageFile();

		if (this.blnChangeTenpoFlg == true) {
			this.hmma02403Logic.setNewTenpoItems(this);
			this.blnChangeTenpoFlg = false;
		}

		//技術以外ならば、チケット区分を「チケット以外」にする
		if(!HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn)) {
			gdsTicketKbn = HmConst.GDS_TICKET_KBN_NOT_TICKET;
		}
		//コースチケットの商品金額（一括、金額入力）
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn) ) {
			if(this.ticketAccountInputFlg) { //フレキシブルチケットの場合
				gdsGoodsPriceFlg = HmConst.REGISTER_ALL;
				gddPriceInputFlg = true;
				gddGoodsPrice = 0;
				courseGdsHandselMin = 0; //頭金最低金額がnullになることがあるので0を設定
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

		//月会費の商品金額（一括、会計時に入力）
        else if(HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(gdsTicketKbn)) {
        	ticketAccountInputFlg=true;
			gdsGoodsPriceFlg = HmConst.REGISTER_ALL;
			gddPriceInputFlg = false;
			gddGoodsPrice = totalSubscriptionAvailablePrice;

        }


		//自前データチェック
		if(this.myValidate(true, true, true, true, true)) return null;

		//アプローチ商品用チェック
		if (this.hmma02403Logic.validateApproach(this)) return null;

		//商品更新
		this.hmma02403Logic.updGoods(this);

		// 売上区分が技術、作業時間が一括設定の場合は作業時間を設定
		if( HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && HmConst.REGISTER_ALL.equals(this.workTimeFlg) ) {
			if(this.goodsDetailsItems == null) {
				this.goodsDetailsItems = this.hmma02403Logic.getGoodsDetailsList(this.tenpoGroup);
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
		} else if (HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsSalesKbn)) {
			//店販商品の場合
			//作業時間・最終予約時間にnull(クリア)を設定
			//全店商品登録時LiveMembers非表示店舗フラグにfalse(デフォルト)を設定
			if(this.goodsDetailsItems == null) {	//nullの場合、取得する
				this.goodsDetailsItems = this.hmma02403Logic.getGoodsDetailsList(this.tenpoGroup);
			}
			for(GoodsDetailsDto gdDto : this.goodsDetailsItems) {
				gdDto.setWorkingHours(null);				//作業時間
				gdDto.setGddLastReservationTime(null);		//最終予約時間
				gdDto.setGddLivemembersExcludeShop(false);	//全店商品登録時LiveMembers非表示店舗フラグ
			}
		}


		//商品明細更新
		int ret[] = this.hmma02403Logic.updGoodsDetails(this);
		if ( 1 == ret[1] ) {
			throw new SRuntimeException("Eapp1297");
		}

        //店舗ごとのアプローチ商品で店舗グループが変更された場合はアプローチ商品を初期化
		if (HmConst.REGISTER_UNIT.equals(gdsApproachFlg) && (this.tenpoGroup != null && this.tenpoGroupHid != null && !tenpoGroupHid.equals(tenpoGroup))) {
			approachGoodsItems = null;
		}
		//アプローチ商品更新
    	this.hmma02403Logic.updApproachGoods(this);

		//コースチケットの更新
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn) && !this.ticketAccountInputFlg) {
    		this.hmma02403Logic.updCourseTickets(this);
    		this.hmma02403Logic.delProcessRound(this, 0);
		} else {
    		this.hmma02403Logic.delCourseTickets(this);
    		this.hmma02403Logic.delProcessRoundAfterRoundNo(this, 1);
			// 会計時指定ではないとき登録
			this.hmma02403Logic.upsertCourseTicketsDetailProcess(this);
		}

		//チャージチケットの更新
		if (HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(gdsTicketKbn) ) {
    		this.hmma02403Logic.updChargeTickets(this);
		} else {
    		this.hmma02403Logic.delChargeTickets(this);
		}

		//月会費の更新
	    if(HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(gdsTicketKbn)) {
	        this.hmma02403Logic.updateMonthlySubscription(this);
	    }else {
	        this.hmma02403Logic.delMonthlySubscription(this);
	    }

		//顧客グループごと商品金額
		if (ecSiteAble && kokyakuGrpAmountDisp) {
			hmma02403Logic.updKokyakuGroupGoodsAmount(this.getHansokuUserDto().getCompanyCd(), goodsId, kokyakuGroupGoodsAmountItems);
		}
		//前回登録有りで今回無い場合は削除
		if (ecSiteAble && this.goodsDto4Upd.isGdsKokyakuGrpAmountFlg() && !kokyakuGrpAmountDisp) {
			hmma02403Logic.delKokyakuGroupGoodsAmount(this.getHansokuUserDto().getCompanyCd(), goodsId);
		}

		//画像の登録
    	hmma02403Logic.updImageFile(this);

    	//特定機材利用商品の登録、更新
		if( HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && !HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(gdsTicketKbn)) {
			hmma02403Logic.updGoodsSpecificEquipment(this);
		} else {
			//技術以外または、チャージチケットならば特定機材を削除
			hmma02403Logic.delGoodsSpecificEquipment(this);
		}

		// 商品工程分配率の登録・更新・削除
		// 一般技術のみ商品工程が有効
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn)
				&& (HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(this.gdsTicketKbn)
						|| HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(this.gdsTicketKbn))) {
			hmma02403Logic.updProcessDetails(this);
		} else {
			hmma02403Logic.delProcessDetails(this);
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
					hmma02403Logic.updGoodsOption(this);
				} else {
					// オプション商品として扱わない
					hmma02403Logic.delGoodsOption(this);
				}
			}
		}

		//店舗ごとの業務紐付商品で店舗グループが変更された場合は業務紐付商品を初期化
		if (HmConst.REGISTER_UNIT.equals(goodsWorkLinkFlg) && (this.tenpoGroup != null && this.tenpoGroupHid != null && !tenpoGroupHid.equals(tenpoGroup))) {
			goodsWorkLinkItems = null;
		}

		//業務紐付商品更新
    	this.hmma02403Logic.updGoodsWorkLink(this);

		//一覧画面に遷移
		return Hmma02400Page.class;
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
			//this.hmma02403Logic.imageResize(wFilePath, 421, 545);

			thumbnailImageUrl = wFilePath.replace(realPath + File.separator, this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			thumbnailImageUrl = thumbnailImageUrl.replace(File.separator, "/");

		}

		//画面表示で「画像と説明」タブを表示
		ecTabDisp = true;

		return null;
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
        //チケット詳細設定画面遷移
        return Hmma024E4Page.class;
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
	public Class<?> doImageFileUpLoad() throws IOException, InterruptedException  {

		//詳細画像の並び変え
        sortImageFile();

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
			//this.hmma02403Logic.imageResize(wFilePath, 330, 430);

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



//
//	/**
//	 * 自前バリデーション
//	 * @return true : バリデーションエラーあり
//	 */
//	private boolean myValidate(){
//
//		boolean retflg = false;
//
//		//同一商品名チェック
//		if(!this.goodsName.equals(this.goodsNameOld) && this.goodsLogic.chkGoodsName(this.getHansokuUserDto().getCompanyCd(), this.goodsName,this.goodsGroup)){
//    		this.facesMessageHelper.addWarnMessage("Wapp1248");
//			retflg = true;
//		}
//		//金額入力チェック
//		if (HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg)) {
//			if(!this.gddPriceInputFlg){
//				if(this.gddGoodsPrice == null){
//					throw new SRuntimeException("Eapp1241");
//				}
//			}
//		}
//
//		//セール設定のチェック
//		if (HmConst.REGISTER_ALL.equals(this.gdsSaleFlg)) {
//			if(this.gddSaleActive){
//				if(GrStr.isBlank(this.gddSalePriceKbn)){
//					//金額設定が未指定
//		    		this.facesMessageHelper.addWarnMessage("Wapp1241");
//					retflg = true;
//				}
//
//				if(this.gddSaleTermFrom.after(this.gddSaleTermTo)){
//					//セール期間の開始・終了が不正
//		    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma02403Form:saleTermFrom", "Wapp1245");
//		    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma02403Form:saleTermTo", "");
//					retflg = true;
//				}
//			}
//		}
//
//		//タイムセール設定のチェック
//		if (HmConst.REGISTER_ALL.equals(this.gdsTimesaleFlg)) {
//			if(this.gddTimesaleActive){
//
//				if(GrStr.isBlank(this.gddTimesalePriceKbn)){
//					//金額設定が未指定
//		    		this.facesMessageHelper.addWarnMessage("Wapp1242");
//					retflg = true;
//				}
//
//				if(GrStr.isBlank(this.gddTimesaleOpeKbn)){
//					//タームセール実施区分設定が未指定
//		    		this.facesMessageHelper.addWarnMessage("Wapp1243");
//					retflg = true;
//				}
//
//				if(HmConst.GOODS_TSALEOPEKBN_WEEK.equals(this.gddTimesaleOpeKbn) &&
//					!this.gddTimesaleWeekMon && !this.gddTimesaleWeekTue && !this.gddTimesaleWeekWed && !this.gddTimesaleWeekThu && !this.gddTimesaleWeekFri && !this.gddTimesaleWeekSat && !this.gddTimesaleWeekSun){
//					//曜日フラグが1つも設定されていない
//		    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma02403Form:timesaleWeekMonFlg", "Wapp1244");
//					retflg = true;
//				}
//
//				if(HmConst.GOODS_TSALEOPEKBN_TERM.equals(this.gddTimesaleOpeKbn) &&
//					this.gddTimesaleOpeTermFrom.after(this.gddTimesaleOpeTermTo)){
//					//タイムセール期間の開始・終了が不正
//		    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma02403Form:timesaleOpeTermFrom", "Wapp1247");
//		    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma02403Form:timesaleOpeTermTo", "");
//					retflg = true;
//				}
//			}
//		}
//
//		return retflg;
//	}

	/**
	 * 商品情報の削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doDelete() throws IOException {

		//削除
		this.hmma02403Logic.deleteGoods(this);

		//一覧画面に遷移
		return Hmma02400Page.class;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02400() throws IOException {

		//画像テンポラリフォルダの削除
		hmma02403Logic.deleteImageTempDir(this);

		//一覧画面に遷移
		return Hmma02400Page.class;
	}

	/**
	 * 特定機材の選択画面遷移（通常技術、コースチケット一括設定用）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma024A6Goods() {

		//詳細画像の並び変え
        sortImageFile();

        //選択中のタブを保持
        this.currentTabIndex = this.selectedTabIndex;

        //コースチケット特定機材の設定対象回数
        this.goodsEquipmentSettingRoundNo = 0;

        //月額券ト特定機材の設定対象回数.
        this.mmgoodsEquipmentSettingRoundNo = 0;

		//商品価格画面に遷移
		return Hmma024A6Page.class;
	}

	/**
	 * 特定機材の選択画面遷移（コースチケット施術ごと用）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma024A6Course() {

		//詳細画像の並び変え
        sortImageFile();

        //選択中のタブを保持
        this.currentTabIndex = this.selectedTabIndex;

        //コースチケット特定機材の設定対象回数
        this.goodsEquipmentSettingRoundNo = this.courseTicketsDetailsDtoIndex+1;

		//商品価格画面に遷移
		return Hmma024A6Page.class;
	}

	/**
	 * 特定機材の選択画面遷移（月間チケット施術ごと用）
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = TAKE_OVER_PROPERTIES_02400 + ","
			+ TAKE_OVER_PROPERTIES_024010203 + "," + TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doHmma024A6Monthly() {

		// 詳細画像の並び変え
		sortImageFile();

		// 選択中のタブを保持
		this.currentTabIndex = this.selectedTabIndex;

		// 月間チケット特定機材の設定対象回数.
		this.mmgoodsEquipmentSettingRoundNo = this.monthlyMembershipFeeGoodsDetailsDtoIndex + 1;

		// 商品価格画面に遷移
		return Hmma024A6Page.class;
	}


	/**
	 * 商品価格画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809  + ",blnInitFlg")
	public Class<?> doHmma02406() {

		//詳細画像の並び変え
        sortImageFile();

		if (this.blnChangeTenpoFlg == true) {
			this.hmma02403Logic.setNewTenpoItems(this);
			this.blnChangeTenpoFlg = false;
		}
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
			             TAKE_OVER_PROPERTIES_02406070809 + ",goodsId,selected02481GoodsDtoItems")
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
			             TAKE_OVER_PROPERTIES_02406070809 + ",goodsId")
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
			             TAKE_OVER_PROPERTIES_02406070809  + ",blnInitFlg")
	public Class<?> doHmma02407() {

		//詳細画像の並び変え
        sortImageFile();

		if (this.blnChangeTenpoFlg == true) {
			this.hmma02403Logic.setNewTenpoItems(this);
			this.blnChangeTenpoFlg = false;
		}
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
			             TAKE_OVER_PROPERTIES_02406070809  + ",blnInitFlg")
	public Class<?> doHmma02425() {

		//詳細画像の並び変え
        sortImageFile();

		if (this.blnChangeTenpoFlg == true) {
			this.hmma02403Logic.setNewTenpoItems(this);
			this.blnChangeTenpoFlg = false;
		}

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
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class<?> doHmma02418() {

		//詳細画像の並び変え
        sortImageFile();

		//商品価格画面に遷移
		return Hmma02418Page.class;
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

		//詳細画像の並び変え
        sortImageFile();

        if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(this.gdsTicketKbn))
        	this.gdsGoodsPriceFlg = HmConst.REGISTER_ALL;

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
		this.processRoundEditKbn = 3;
		// コースチケットの登録
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn)) {
			if (this.ticketAccountInputFlg) {
				this.gddPriceInputFlg = true;
			}
		}

		if (null == this.courseTicketsDetailsDto) {
			this.courseTicketsDetailsDto = new CourseTicketsDetailsDto();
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
	 * トータル時間算出-設定(店舗ごと)

	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ", totalTimeKbn")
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
			             TAKE_OVER_PROPERTIES_02406070809 + ",selectedGoodsWorkListItems ,goodsWorkId" )
	public Class<?> doHmma024D3() {

		//詳細画像の並び変え
		sortImageFile();

		//商品を選択画面に渡す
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
			             TAKE_OVER_PROPERTIES_02406070809 + ",selectedGoodsWorkListItems ,goodsWorkId" )
	public Class<?> doHmma024D4() {

		//詳細画像の並び変え
		sortImageFile();

		//商品を選択画面に渡す
		selectedGoodsWorkListItems = new ArrayList<GoodsWorkDto>();
        if (goodsWorkListItems != null) {
            for (GoodsWorkDto goodsWorkDto : goodsWorkListItems) {
            	selectedGoodsWorkListItems.add(goodsWorkDto.clone());
    		}
        }

		//選択中のタブを保持
        this.currentTabIndex = this.selectedTabIndex;

		//商品価格画面に遷移
		return Hmma024D4Page.class;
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
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma02403Form:gdsPublicGoodsCd", "Iapp0014");
			}else{
				//桁数以外のエラーはExceptionをthrowする
				throw new Exception(e);
			}
		}

		return null;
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

		return this.hmma02403Logic.getPointSystemGoods(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.changeTenpoGroupNo));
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
	 * Live Membersへの表示（設定範囲）のValue
	 */
	public String getGdsServiceDispFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * Live Membersへの表示（設定範囲）のValue
	 */
	public String getGdsServiceDispFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}
	/**
	 * Live Membersへの表示（表示設定）のValue
	 */
	public boolean getGdsServiceDispKbn0Value(){

		return true;
	}

	/**
	 * Live Membersへの表示（表示設定）のValue
	 */
	public boolean getGdsServiceDispKbn1Value(){

		return false;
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

		return this.hmma02403Logic.getPointSystemGoods(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.tenpoGroup)) ? "display:;" : "display:none;";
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

		return "imageFileDellinkSubmit('includeChildBody:hmma02403Form:goodsImageItems:" + goodsImageIndex + ":doImageFileDel', '" + goodsImageItems.get(goodsImageIndex) + "');";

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
	 * 同一商品選択設定表示・非表示
	 */
	public boolean isSameGoodsSelectDisp(){

		if (HmConst.GOODS_SALES_KBN_SELL.equals(goodsSalesKbn) ) {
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
	public String getdoHmma024A6CourseLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma02403Form:courseTicketsDetailsDtoItems:"+this.courseTicketsDetailsDtoIndex+":doHmma024A6Course');";
	}

	/**
	 * 特定機材設定 月間チケッ回数
	 * @return
	 */
	public int getMmfgdRoundNo() {

		return monthlyMembershipFeeGoodsDetailsDtoIndex+1;
	}

	/**
	 * 特定機材設定
	 *
	 * @return
	 */
	public String getdoHmma024A6MonthlyLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma02403Form:monthlyMembershipFeeGoodsDetailsDtoItems:"+this.monthlyMembershipFeeGoodsDetailsDtoIndex+":doHmma024A6Monthly');";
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
			if (this.goodsId.equals(this.mcGoodsId)) {
				// オプション商品と同一の商品は選択できません。
				this.mcGoodsId = null;
				throw new AppFacesException("Eapp1272");
			}

			GoodsDto gDto = this.hmma02403Logic.selectGoods(this.getHansokuUserDto().getCompanyCd(), this.mcGoodsId);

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
		return "linkSubmit('includeChildBody:hmma02403Form:taiouGoodsItems:" + this.taiouGoodsIndex + ":doTaiouGoodsDelete');";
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

		return "callHmma02616('" + this.taiouGoodsItems.get(taiouGoodsIndex).getRltGoodsId() + "'," + goodsDto4Upd.getTenpoGroupNo() + ");";
	}
	/**
	 * タイトルの添え字をつける為の措置
	 * @return
	 */
	public boolean isOptionNo() {
		productNo = productIndex+1;
		return true;
	}
	public String clcClass;
	public String getClcClass() {
		return (clcClass = String.format("%s%d", "testtest", productIndex+1));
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

        // 除外店舗リストの候補
        tenpoDtoItems = new ArrayList<FormListDto>();
        // 既に選択された除外店舗リスト(初回遷移時はnull、繰り返し遷移時の前回情報)
        selected024B1ExcludeShopDtoItems = new ArrayList<FormListDto>();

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

		// 除外店舗設定画面に遷移
		return Hmma024B1Page.class;
	}

	/**
	 * 除外店舗名
	 * @return
	 */
	public String getexcludeShopNameDsp() {

		return strExcludeShopList;
	}

	/**
	 * 除外店舗の有無
	 *
	 * @return
	 */
	public boolean isExistsexcludeShopDtoItems() {

		if (excludeShopDtoItems != null && excludeShopDtoItems.size() > 0) {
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
			excludeGoodsId = this.hmma02403Logic.getExcludeGoodsId(this);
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

	/**
	 * SD物販商品説明文 がHTML形式 true
	 * @return
	 */
	public boolean isSdGoodsDiscriptionTextHtml() {

		//HTML形式
		return (gdsSdGoodsTextKbn != null && "2".equals(gdsSdGoodsTextKbn));
	}
}