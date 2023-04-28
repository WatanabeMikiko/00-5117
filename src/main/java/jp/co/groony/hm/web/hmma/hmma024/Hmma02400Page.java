/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsGroupWorkDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsGroupWorkDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrStr;

/**
 * 商品一覧
 * @author T.Anzawa
 *
 */
public class Hmma02400Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 商品一覧のIndex
	 */
	@PageScope
	public int goodsIndex;
	/**
	 * 商品一覧
	 */
	@PageScope
	public List<GoodsDto> goodsItems;
	/**
	 * 商品一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 商品一覧項目（商品ID）
	 */
	@PageScope
	public String gdsGoodsId;
	/**
	 * 商品一覧項目（公開商品コード）
	 */
	@PageScope
	public String gdsPublicGoodsCd;
	/**
	 * 商品一覧項目（商品名）
	 */
	@PageScope
	public String gdsGoodsName;
	/**
	 * 商品一覧項目（商品グループ名称）
	 */
	@PageScope
	public String gdsGoodsGroupName;
	/**
	 * 商品一覧項目（金額）
	 */
	@NumberConverter(pattern="\\#,##0")
	@PageScope
	public Integer gdsGoodsPrice;
	/**
	 * 商品一覧項目（原価）
	 */
	@NumberConverter(pattern="\\#,##0")
	@PageScope
	public Integer gdsGoodsCost;
	/**
	 * 商品一覧項目（ポイント区分名称）
	 */
	@PageScope
	public String gddPointKbnName;
	/**
	 * 商品一覧項目（ポイント）
	 */
	@PageScope
	public Integer gdsManualPoint;

	/**
	 * 商品一覧項目（店舗グループ名称）
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * 商品一覧項目（表示用店舗グループ名称）
	 */
	@PageScope
	public String tenpoGroupNameDisp;

	/**
	 * 商品一覧項目（編集可否フラグ）
	 */
	@PageScope
	public boolean editFlg;

	/**
	 * 商品一覧項目（部門名）
	 */
	@PageScope
	public String sectionName;

	/**
	 * 商品一覧項目（診療区分）
	 */
	@PageScope
	public String medicalKbnName;

	/**
	 * ポイントシステム商品単位利用有無
	 */
	@PageScope
	public boolean pointSystemGoods;

	/**
	 * 検索条件項目（商品グループリスト）
	 */
	@PageScope
	public List<FormListDto> schGoodsGroupItems;

	/**
	 * 検索条件項目（診療区分リスト）
	 */
	@PageScope
	public List<FormListDto> schMedicalKbnItems;

	/**
	 * 検索条件項目（原材料グループリスト）
	 */
	@PageScope
	public List<FormListDto> schMaterialGroupItems;

	/**
	 * 検索条件項目（店舗リスト）
	 */
	@PageScope
	public List<FormListDto> schOfficeCdItems;

	/**
	 * 検索条件項目（所属店舗グループ）
	 */
	@PageScope
	public List<FormListDto> schTenpoGroupNoSingleItems;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02400Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02400Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 商品一覧項目（消費税率）
	 */
	@PageScope
	public String goodsTaxName;

	/**
	 * 検索条件項目（部門リスト）
	 */
	@PageScope
	public List<FormListDto> schSectionCdItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 商品ID（パラメータ用）
	 */
	@SubapplicationScope
	public String goodsId4Param;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客グループごと金額の設定有り:true
	 */
	@PageScope
	public boolean gdsKokyakuGrpAmountFlg;

	/**
	 * 自分を除いた親店舗グループ格納リスト
	 */
	@PageScope
	public List<Integer> parentTenpoGroupList;

	/**
	 * 自分を含めた子店舗グループ格納リスト
	 */
	@PageScope
	public List<Integer> childTenpoGroupList;

	/**
	 * ポイントシステム使用区分
	 */
	@PageScope
	public boolean pointSystem;

	/**
	 * ECサイトの契約有無
	 */
	@PageScope
	public boolean ecSiteAble;

	/**
	 * バーコード
	 */
	@SubapplicationScope
	public String gdsManufacturerPartNumber;

//	/**
//	 * 選択中売上区分タブ
//	 */
//	@PageScope
//	public String selectSalesKbnTab;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

	/**
	 * 商品管理編集権限フラグ
	 */
	@PageScope
	public boolean authGoodsEdit;

//	/**
//	 * 消費税増税の商品金額事前登録ボタンの表示フラグ
//	 */
//	@PageScope
//	public boolean hmma02484DispFlag;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02400;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02400;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02400;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02400;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02400;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02400;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02400;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02400Logic hmma02400Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02400";

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 業務商品グループDAO
	 */
	public GoodsGroupWorkDao goodsGroupWorkDao;

	/**
	 * 売上区分タブ名「すべて」
	 */
	public static final String SALES_KBN_TAB_ALL = "salesKbnTabAll";

	/**
	 * 売上区分タブ名「技術・店販」
	 */
	public static final String SALES_KBN_TAB_TECH_AND_SELL = "salesKbnTabTechAndSell";

	/**
	 * 売上区分タブ名「技術」
	 */
	public static final String SALES_KBN_TAB_TECH = "salesKbnTabTech";

	/**
	 * 売上区分タブ名「店販」
	 */
	public static final String SALES_KBN_TAB_SELL = "salesKbnTabSell";

	/**
	 * 売上区分タブ名「業務」
	 */
	public static final String SALES_KBN_TAB_WORK = "salesKbnTabWork";

	/**
	 * コストチケット
	 */
	public static final String SALES_KBN_TAB_TICKETS = "salesKbnTabTickets";

	/**
	 * チャージチケット
	 */
	public static final String SALES_KBN_TAB_CHARGE =	"salesKbnTabCharge";
	/**
	 * 月会費チケット
	 */
	public static final String SALES_KBN_TAB_MONTHLY=	"salesKbnTabMonthly";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(!this.isTenpo()){

			throw new SRuntimeException("Wapp0015");
		}

		this.famTenpoGroup();

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma02400Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

    	//ECサイトの契約有無
    	ecSiteAble = hmma02400Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());

		//選択中売上区分タブが設定されていないとき、すべてを設定
		if(this.selectSalesKbnTab02400 == null)this.selectSalesKbnTab02400 = SALES_KBN_TAB_ALL;

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();


		if(this.isTenpo()){

			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02400Items){
				this.pageLimit02400Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

//				//詳細検索条件を隠す
//				this.searchOpendFlg = true;
			}
			//商品グループリストの設定
			if(null == this.schGoodsGroupItems){

				List<GoodsGroupDto> gdsGrpItems = new ArrayList<GoodsGroupDto>();
				List<GoodsGroupWorkDto> gdsGrpWorkItems = new ArrayList<GoodsGroupWorkDto>();

				//商品グループの取得
				//自分を除いた親店舗のサイズが０＝全店　
				if(this.parentTenpoGroupList != null && this.parentTenpoGroupList.size() != 0)
				{
					gdsGrpItems = this.goodsGroupDao.selectByFamCoTenpoNo(
							this.getHansokuUserDto().getCompanyCd(),
							this.childTenpoGroupList.toArray(new Integer[0]),
							this.parentTenpoGroupList.toArray(new Integer[0]));
					gdsGrpWorkItems = this.goodsGroupWorkDao.selectByFamCoTenpoNo(
							this.getHansokuUserDto().getCompanyCd(),
							this.childTenpoGroupList,
							this.parentTenpoGroupList);
				}else{
					gdsGrpItems	= this.goodsGroupDao.selectByCoNo(this.getHansokuUserDto().getCompanyCd());
					gdsGrpWorkItems = this.goodsGroupWorkDao.selectByCompanyCd(this.getHansokuUserDto().getCompanyCd());
				}

				this.schGoodsGroupItems = new ArrayList<FormListDto>();
				for (GoodsGroupDto ggDto : gdsGrpItems) {
                	String label = ggDto.getGoodsGroupName();
                	if (!GrStr.isBlank(ggDto.getSectionName())) {
                		label += " （部門：" + ggDto.getSectionName() + "）";
                	}
					this.schGoodsGroupItems.add(new FormListDto(label, ggDto.getGoodsGroup()));
				}
				for(GoodsGroupWorkDto ggwDto : gdsGrpWorkItems){
					this.schGoodsGroupItems.add(new FormListDto(ggwDto.getGoodsGroupWorkName() + "（業務）", ggwDto.getGoodsGroupWork()));
				}
				//			this.schGoodsGroupItems = this.hmCommonLogic.getFormList(this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_GOODS_GROUP);

    			//部門リスト
    			if (this.schSectionCdItems == null) {
    				this.schSectionCdItems = new ArrayList<FormListDto>();
    				if (gdsGrpItems != null) {
    					HashMap<Integer ,String> map = new HashMap<Integer ,String>();
    					for (GoodsGroupDto goodsGroupDto : gdsGrpItems) {
    						if (goodsGroupDto.getSectionCd() != null) {
    							map.put(goodsGroupDto.getSectionCd(), goodsGroupDto.getSectionName());
    						}
    					}
    					for(Map.Entry<Integer, String> entry : map.entrySet()) {
                            this.schSectionCdItems.add(new FormListDto(entry.getValue(), entry.getKey().toString()));
                        }
                		Collections.sort(this.schSectionCdItems, new Comparator<FormListDto>() {
                            public int compare(FormListDto arg0, FormListDto arg1) {
                            	return arg0.getValue().compareTo(arg1.getValue());
                            }
                		});
    				}
    			}
			}
			//診療区分リストの設定
			if(null == this.schMedicalKbnItems){
				this.schMedicalKbnItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_MEDICAL_KBN );
			}

			//原材料グループリストの設定
			if(null == this.schMaterialGroupItems){
				this.schMaterialGroupItems = this.hmCommonLogic.getFormList(this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_MATERIAL_GROUP);
			}
			//店舗リストの設定
			if(null == this.schOfficeCdItems){
				//店舗の取得
				List<OfficeDto> oList = this.officeDao.selectByCoCd(this.getHansokuUserDto().getCompanyCd());
				this.schOfficeCdItems = new ArrayList<FormListDto>();
				for (OfficeDto oDto : oList) {
					this.schOfficeCdItems.add(new FormListDto(oDto.getOfNameDisp(), String.valueOf(oDto.getOfficeCd())));
				}
			}
			//所属店舗グループリストの設定
			if(null == this.schTenpoGroupNoSingleItems){
				this.schTenpoGroupNoSingleItems = this.tenpoGroupLogic.getTenpoGroupShortNameLis(
						this.getHansokuUserDto().getCompanyCd(),	//会社コード
						this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
						true,										//所属権限グループ表示
						true,										//権限内店舗グループ表示
						true);										//権限内単独店舗表示
			}

			if(GrStr.isBlank(this.sortType02400)){
				//デフォルトソートは商品名の昇順
				this.sortType02400 = HmConst.SORT_GOODSNAME_ASC;
			}

			if(null == this.goodsItems){
				//商品検索
				this.goodsSerch(false);
			}
		}

		this.pointSystem = this.hmma02400Logic.getPointSystem(this.hansokuUserDto.getCompanyCd());

//		this.hmma02484DispFlag =
//				HmConst.USER_ROLE_ADMIN.equals(this.getHansokuUserDto().getRoleKbn())
//				&& this.tenpoGroupLogic.getAllTenpoGroupNo(this.hansokuUserDto.getCompanyCd()).equals(this.getHansokuUserDto().getTenpoGroupNo());

		return null;
	}

	public Class<?> famTenpoGroup(){

		//親店舗用リスト
		this.parentTenpoGroupList = new ArrayList<Integer>();
		//子店舗用リスト
		this.childTenpoGroupList = new ArrayList<Integer>();

		//自分を含めた親店舗一覧を取得する。
		List<TenpoGroupDto> tnpList = this.tenpoGroupLogic.getUpTenpoGroupList(this.getHansokuUserDto().getTenpoGroupNo());

		for(TenpoGroupDto tgDto:tnpList){
			//自分を除いた親店舗情報を追加する。
			if(!tgDto.getTenpoGroupNo().equals(this.hansokuUserDto.getTenpoGroupNo())){
				this.parentTenpoGroupList.add(tgDto.getTenpoGroupNo());
			}
		}

		//自店舗の権限内にある店舗一覧を取得する。
		List<TenpoGroupDto> tgList =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(), true, true, true);


		for(TenpoGroupDto tgDto:tgList){
			this.childTenpoGroupList.add(tgDto.getTenpoGroupNo());
		}

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02400 == null ? 0 : this.page02400;
		this.clkPrevFlg = this.clkPrevFlg02400 == null ? false : this.clkPrevFlg02400;
		this.clkNextFlg = this.clkNextFlg02400 == null ? false : this.clkNextFlg02400;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02400 == null ? false : this.clkPrevBlockFlg02400;
		this.clkNextBlockFlg = this.clkNextBlockFlg02400 == null ? false : this.clkNextBlockFlg02400;
		this.clkLastFlg = this.clkLastFlg02400 == null ? false : this.clkLastFlg02400;
		this.lastPageNum = this.lastPageNum02400 == null ? 0 : this.lastPageNum02400;

		this.page02400 = null;
		this.clkPrevFlg02400 = null;
		this.clkNextFlg02400 = null;
		this.clkPrevBlockFlg02400 = null;
		this.clkNextBlockFlg02400 = null;
		this.clkLastFlg02400 = null;
		this.lastPageNum02400 = null;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchNormal() {

//		this.searchOpendFlg = this.searchOpendFlg == true ? false : true;

//		// 検索ボックスが閉じている場合は検索条件を初期化して再検索。
//		if(this.searchOpendFlg ) {
//			this.schGoodsGroup = null;
//			this.schMaterialGroup = null;
//		}

		//検索キー、絞込みキーの解除
		this.schKashira = null;	//検索キー（頭文字）

		//データ検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ア行)
	 */
	public Class<?> doSerchByKashiraMojiA() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[あいうえおアイウエオ]";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(カ行)
	 */
	public Class<?> doSerchByKashiraMojiKa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[かきくけこがぎぐげごカキクケコガギグゲゴ]";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(サ行)
	 */
	public Class<?> doSerchByKashiraMojiSa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[さしすせそざじずぜぞサシスセソザジズゼゾ]";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(タ行)
	 */
	public Class<?> doSerchByKashiraMojiTa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[たちつてとだぢづでどタチツテトダヂズデド]";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ナ行)
	 */
	public Class<?> doSerchByKashiraMojiNa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[なにぬねのナニヌネノ]";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ハ行)
	 */
	public Class<?> doSerchByKashiraMojiHa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[はひふへほばびぶべぼぱぴぷぺぽハヒフヘホバビブベボパピプペポ]";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(マ行)
	 */
	public Class<?> doSerchByKashiraMojiMa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[まみむめもマミムメモ]";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ヤ行)
	 */
	public Class<?> doSerchByKashiraMojiYa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[やゆよヤユヨ]";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ラ行)
	 */
	public Class<?> doSerchByKashiraMojiRa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[らりるれろラリルレロ]";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ワ行)
	 */
	public Class<?> doSerchByKashiraMojiWa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schKashira = "[わをんワヲン]";
		// データ検索
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 頭文字検索の共通設定処理
	 */
	private void settingSerchByKashira(){

		//検索キー、絞込みキーの解除
		this.schGoodsId = null;
		this.schGoodsName = null;
		this.schGoodsGroup = null;
		this.schMaterialGroup = null;
		this.schMakerCd = null;
	}

	// 2010/10/27 hamada add
	/**
	 * 商品IDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsIdSort() {

		// データ検索
		this.sortType02400 = true == HmConst.SORT_GOODSID_ASC.equals( this.sortType02400 ) ? HmConst.SORT_GOODSID_DESC : HmConst.SORT_GOODSID_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsNameSort() {

		// データ検索
		this.sortType02400 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02400 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品金額ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsPriceSort() {

		// データ検索
		this.sortType02400 = true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType02400 ) ? HmConst.SORT_GOODSPRICE_DESC : HmConst.SORT_GOODSPRICE_ASC;

		this.goodsSerch( true );

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void goodsSerch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02400Logic.selectGoodsCnt(this, this.hansokuUserDto);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.goodsItems = this.hmma02400Logic.selectGoodsBySkey(this, this.hansokuUserDto);

	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class<?> doDelete()throws Exception {

		//データ削除
		int cnt = this.hmma02400Logic.deleteGoods(this,this.goodsItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.goodsSerch(true);

		return null;
	}

	/**
	 * 自画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02400() {

		return Hmma02400Page.class;
	}

	/**
	 * 新規登録画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02401() {

		return Hmma02401Page.class;
	}

	/**
	 * 商品詳細画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400 + ",goodsId4Param")
	public Class<?> doHmma02402() {

		//パラメータの設定
		this.goodsId4Param = this.goodsItems.get(this.goodsIndex).getGdsGoodsId();

		return Hmma02402Page.class;
	}

	/**
	 * 商品グループ
	 * @return
	 */
	public Class<?> doHmma02420(){
		return Hmma02420Page.class;
	}

	/**
	 * 原材料グループ
	 * @return
	 */
	public Class<?> doHmma02421(){
		return Hmma02421Page.class;
	}

	/**
	 * 原材料
	 * @return
	 */
	public Class<?> doHmma02422(){
		return Hmma02422Page.class;
	}

	/**
	 * 新商品金額登録画面遷移
	 * @return
	 */
	public Class<?> doHmma02484() {
		return Hmma02484Page.class;
	}

	/**
	 * 税率一括設定画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma024B2() {

		return Hmma024B2Page.class;
	}

//	/**
//	 * 商品インポート画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
//	public Class doHmma02404() {
//
//		return Hmma02404Page.class;
//	}
//
//	/**
//	 * 商品エクスポート画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
//	public Class doHmma02405() {
//
//		return Hmma02405Page.class;
//	}

	/**
	 * 新商品金額登録画面遷移
	 * @return
	 */
	public Class<?> doHmma024D1() {
		return Hmma024D1Page.class;
	}

	/**
	 * 新規登録ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02401Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02401")){
			return true;
		}
		return false;
	}

	/**
	 * 削除ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean isAllchkDisplay() throws IOException{

		//権限チェック
		//doDeleteの権限が無かったのでdoHmma02401で代用。権限は「追加、編集、削除」でまとめて渡される
		//if(true == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doDelete")){
		if(true == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02401")){
			return true;
		}
		return false;
	}

	/**
	 * 商品インポートボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02404Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02404")){
			return true;
		}
		return false;
	}

	/**
	 * 商品エクスポートのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02405Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02405")){
			return true;
		}
		return false;
	}

//	/**
//	 * セール設定ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 * @throws IOException
//	 */
//	public boolean getDoHmma02450Disabled() {
//
//		//権限チェック
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02450")){
//			return true;
//		}
//		return false;
//	}

	/**
	 * 領収書区分登録ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma024D1Disabled() {
		return !this.authGoodsEdit;
	}

	// 2010/10/27 hamada add
	/**
	 * 商品IDソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortAscStyle(){

		return true == HmConst.SORT_GOODSID_ASC.equals( this.sortType02400 ) ? "display:inline;" : "display:none;";
	}
	// 2010/10/27 hamada add
	/**
	 * 商品IDソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortDescStyle(){

		return true == HmConst.SORT_GOODSID_DESC.equals( this.sortType02400 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02400 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02400 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortAscStyle(){

		return true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType02400 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortDescStyle(){

		return true == HmConst.SORT_GOODSPRICE_DESC.equals( this.sortType02400 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 税率一括設定ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma024B2Disabled() {
		return !this.authGoodsEdit;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		//商品原価閲覧権限取得
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);

		//商品管理編集権限取得
		this.authGoodsEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_EDIT);
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsrowStyleClass() {
		return (goodsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * ポイント付与対象判定
	 */
	public boolean isTargetPoint(){
		GoodsDto gDto = this.goodsItems.get(goodsIndex);
		return HmConst.GOODS_POINTKBN_AUTO.equals( gDto.getGddPointKbn() );
	}

	/**
	 * ポイント手動判定
	 */
	public boolean isManualPoint(){
		GoodsDto gDto = this.goodsItems.get(goodsIndex);
		return HmConst.GOODS_POINTKBN_MANUAL.equals( gDto.getGddPointKbn() );
	}

	/**
	 * 店舗グループ区分が単独店舗の判定
	 */
	public boolean isTenpoGroupKbnOne(){
		GoodsDto gDto = this.goodsItems.get(goodsIndex);
		return HmConst.TENPO_GROUP_KBN_ONE.equals( gDto.getTenpoGroupKbn() );
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma02400Page.class;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02400 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02400;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02400;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02400 = pageLimit;
	}

//	/**
//	 * 詳細検索条件の表示
//	 * @return
//	 */
//	public void doOpenSearch() {
//
//		this.searchOpendFlg = this.searchOpendFlg == true ? false : true;
//
//		// 検索ボックスが閉じている場合は検索条件を初期化して再検索。
//		if(this.searchOpendFlg ) {
//    		this.schGoodsGroup = null;
//    		this.schMaterialGroup = null;
//		}
//	}

	/**
	 * 業務商品の場合true、それ以外false
	 * @return
	 */
	public boolean isGoodsSalesKbnWork(){
		return HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn());
	}

	/**
	 * 商品0件の場合true、それ以外false
	 * @return
	 */
	public boolean isGoodsItemsZero(){
		if(this.goodsItems == null || this.goodsItems.size() == 0)return true;
		return false;
	}

	/**
	 * 売上区分タブ「すべて」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabAllFlg(){
		if(this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_ALL)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「技術・店販」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabTechAndSellFlg(){
		if(this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_TECH_AND_SELL)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「技術」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabTechFlg(){
		if(this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_TECH)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「店販」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabSellFlg(){
		if(this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_SELL)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「業務」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabWorkFlg(){
		if(this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_WORK)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「コースチケット」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabTicketsFlg() {
		if (this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_TICKETS)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「チャージチケット」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabChargeFlg() {
		if (this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_CHARGE)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「月会費商品」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabMonthlyFlg() {
		if (this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_MONTHLY)) return true;
		else return false;
	}

	/**
	 * バーコード有りの場合true、それ以外false
	 * @return
	 */
	public boolean isBarCodeValidFlg(){
		return !GrStr.isBlank(this.gdsManufacturerPartNumber);
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/
	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02410Onclick() {

		GoodsDto gDto =  goodsItems.get(this.goodsIndex);

		return "callHmma02410('" + gDto.getGdsGoodsId() + "'," + gDto.getTenpoGroupNo() + ");";
	}
	/**
	 * 顧客グループごと商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02424Onclick() {

		GoodsDto gDto =  goodsItems.get(this.goodsIndex);

		return "callHmma02424('" + gDto.getGdsGoodsId() + "');";
	}

	/**
	 * ポイント詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02411Onclick() {

		GoodsDto gDto =  goodsItems.get(this.goodsIndex);

		return "callHmma02411('" + gDto.getGdsGoodsId() + "'," + gDto.getTenpoGroupNo() + ");";
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02400','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02400','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02400','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02400','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('02400','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('02400','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02400Form:pageLimit02400Items:" + this.pageLimit02400Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02400Items.get( this.pageLimit02400Index );

		this.pageLimit02400 = formListDto.getValue();

		//再検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02400Items.get( this.pageLimit02400Index );

		if( null == this.pageLimit02400 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02400 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma02402LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02400Form:goodsItems:" + this.goodsIndex + ":doHmma02402');";

	}

	/**
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma02450LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02400Form:goodsItems:" + this.goodsIndex + ":doHmma02450');";

	}

//	/**
//	 * 設定ボタン 活性・不活性化によるクラス指定
//	 * @return
//	 */
//	public String getDoHmma02450LinkClass() {
//
//		if (this.getDoHmma02450Disabled()) {
//			return "btn btn_3c_disabled";
//		} else {
//			return "btn btn_3c";
//		}
//	}

	/**
	 * 新規登録ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02401LinkClass() {

		if (this.getDoHmma02401Disabled()) {
			return "btn btn_10c_disabled fleft mr10 bold";
		} else {
			return "btn btn_10c fleft mr10 bold";
		}
	}

	/**
	 * インポートボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02404LinkClass() {

		if (this.getDoHmma02404Disabled()) {
			return "btn btn_10c_disabled mr2 fleft";
		} else {
			return "btn btn_10c mr2 fleft";
		}
	}

	/**
	 * エクスポートボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02405LinkClass() {

		if (this.getDoHmma02405Disabled()) {
			return "btn btn_10c_disabled fleft ie6hackFloat";
		} else {
			return "btn btn_10c fleft ie6hackFloat";
		}
	}

	/**
	 * 税率一括設定ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma024B2LinkClass() {

		if (this.getDoHmma024B2Disabled()) {
			return "btn btn_10c_disabled fleft mr10 bold";
		} else {
			return "btn btn_10c fleft mr10 bold";
		}
	}

	/**
	 * 領収書区分登録ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma024D1LinkClass() {

		if (this.getDoHmma024D1Disabled()) {
			return "btn btn_10c_disabled fleft mr10 bold";
		} else {
			return "btn btn_10c fleft mr10 bold";
		}
	}

    /**
     * 商品名のマスのクラス指定
     * @return
     */
    public String getGoodsNameTdStyleClass(){
        if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn())){
            //コースチケット
            if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(this.goodsItems.get(this.goodsIndex).getGdsTicketKbn())) {
                return "nowrap itemTxtCourseTic";
            //チャージチケット
            } else if (HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(this.goodsItems.get(this.goodsIndex).getGdsTicketKbn())) {
                return "nowrap itemTxtChargeTic";
			//月会費
			}else if (HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(this.goodsItems.get(this.goodsIndex).getGdsTicketKbn())) {
				return "nowrap itemTxtMonthlyTic";
            } else {
                return "nowrap itemTxtTeq";
            }
        }
        else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn())){
            return "nowrap itemTxtGoods";
        }
        else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn())){
            return "nowrap itemTxtUses";
        }
        return "";
    }
	/**
	 * 売上区分タブ「すべて」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabAllStyleClass(){
		if(SALES_KBN_TAB_ALL.equals(this.selectSalesKbnTab02400)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「技術・店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabTechAndSellStyleClass(){
		if(SALES_KBN_TAB_TECH_AND_SELL.equals(this.selectSalesKbnTab02400)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「技術」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabTechStyleClass(){
		if(SALES_KBN_TAB_TECH.equals(this.selectSalesKbnTab02400)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabSellStyleClass(){
		if(SALES_KBN_TAB_SELL.equals(this.selectSalesKbnTab02400)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「業務」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabWorkStyleClass(){
		if(SALES_KBN_TAB_WORK.equals(this.selectSalesKbnTab02400)) return "stay";
		else return "";
	}

	/**
	 *コースチケットタブのタブ選択用CSSスタイル
	 * @return
	 */
	public String getSalesKbnTabTicketsStyleClass(){
		return SALES_KBN_TAB_TICKETS.equals(this.selectSalesKbnTab02400) ? "stay":"";
	}

	/**
	 *チャージチケットタブのタブ選択用CSSスタイル
	 * @return
	 */
	public String getSalesKbnTabChargeStyleClass(){
		return SALES_KBN_TAB_CHARGE.equals(this.selectSalesKbnTab02400) ? "stay":"";
	}

	/**
	 *月会費タブのタブ選択用CSSスタイル
	 * @return
	 */
	public String getSalesKbnTabMonthlyStyleClass(){
		return SALES_KBN_TAB_MONTHLY.equals(this.selectSalesKbnTab02400) ? "stay":"";
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn())){
			//コースチケット
			if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(this.goodsItems.get(this.goodsIndex).getGdsTicketKbn())) {
					return "icoItemTeqTicket";
			//チャージチケット
			} else if (HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(this.goodsItems.get(this.goodsIndex).getGdsTicketKbn())) {
				return "icoItemTeqTicket";
			//月会費
			}else if (HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(this.goodsItems.get(this.goodsIndex).getGdsTicketKbn())) {
				return "icoItemTeqTicket";
			} else {
				return "icoItemTeq";
			}
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}
	/**
     *月会費制-購入一覧画面遷移
     * @return
     */
    public Class<?> doHmma024E5() {
        return Hmma024E5Page.class;
    }
	/**
	 * 削除チェックボックスのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDelflgDisabled(){
		if(this.goodsItems.get(this.goodsIndex).isEditFlg()) return false;
		else return true;
	}

	/**
	 * 特定機材の有無
	 *
	 * @return
	 */
	public boolean isExistsEquipment() {

		if (this.goodsItems.get(this.goodsIndex).getEquipmentCnt() != null && this.goodsItems.get(this.goodsIndex).getEquipmentCnt() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品個別消費税コードの有無
	 *
	 * @return
	 */
	public boolean isExistsGoodsTaxCd() {

		if (this.goodsItems.get(this.goodsIndex).getGoodsTaxName() != null) {
			return true;
		} else {
			return false;
		}
	}
}

