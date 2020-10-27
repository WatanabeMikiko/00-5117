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

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsTaxDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsTaxDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 税率一括設定
 * @author T.Obara
 *
 */
public class Hmma024B2Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 税率リスト
	 */
	@SubapplicationScope
	public String schTaxGroup;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 検索条件項目（技術チェックボックス）
	 */
	@PageScope
	public boolean schTeq = true;

	/**
	 * 検索条件項目（店販チェックボックス）
	 */
	@PageScope
	public boolean schGoods = true;
	/**
	 * 検索条件項目（所属店舗グループリスト）
	 */
	@PageScope
	public List<FormListDto> tenpoGroupItems;
	/**
	 * 検索条件項目（商品グループリスト）
	 */
	@PageScope
	public List<FormListDto> schGoodsGroupItems;

	/**
	 * 税率グループリスト
	 */
	@PageScope
	public List<FormListDto> schTaxGroupItems;
	/**
	 * 商品一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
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
	 * ポイントシステム商品単位利用有無
	 */
	@PageScope
	public boolean pointSystemGoods;

	/**
	 * 商品一覧項目（消費税率）
	 */
	@PageScope
	public String goodsTaxName;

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
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024B2Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024B2Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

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

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024B2;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024B2;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024B2;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024B2;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024B2;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg024B2;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg024B2;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma024B2Logic hmma024B2Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024B2";

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 商品個別消費税DAO
	 */
	public GoodsTaxDao goodsTaxDao;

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
			appFunctionCds = hmma024B2Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

    	//ECサイトの契約有無
    	ecSiteAble = hmma024B2Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());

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
			if(null == this.pageLimit024B2Items){
				this.pageLimit024B2Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}
			//商品グループリストの設定
			if(null == this.schGoodsGroupItems){

				List<GoodsGroupDto> gdsGrpItems = new ArrayList<GoodsGroupDto>();

				//商品グループの取得
				//自分を除いた親店舗のサイズが０＝全店　
				if(this.parentTenpoGroupList != null && this.parentTenpoGroupList.size() != 0)
				{
					gdsGrpItems = this.goodsGroupDao.selectByFamCoTenpoNo(
							this.getHansokuUserDto().getCompanyCd(),
							this.childTenpoGroupList.toArray(new Integer[0]),
							this.parentTenpoGroupList.toArray(new Integer[0]));
				}else{
					gdsGrpItems	= this.goodsGroupDao.selectByCoNo(this.getHansokuUserDto().getCompanyCd());
				}

				this.schGoodsGroupItems = new ArrayList<FormListDto>();
				for (GoodsGroupDto ggDto : gdsGrpItems) {
                	String label = ggDto.getGoodsGroupName();
                	if (!GrStr.isBlank(ggDto.getSectionName())) {
                		label += " （部門：" + ggDto.getSectionName() + "）";
                	}
					this.schGoodsGroupItems.add(new FormListDto(label, ggDto.getGoodsGroup()));
				}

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

			//所属店舗グループリストの設定
			this.tenpoGroupItems =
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

			//店舗リストの設定
			if(null == this.schOfficeCdItems){
				//店舗の取得
				List<OfficeDto> oList = this.officeDao.selectByCoCd(this.getHansokuUserDto().getCompanyCd());
				this.schOfficeCdItems = new ArrayList<FormListDto>();
				for (OfficeDto oDto : oList) {
					this.schOfficeCdItems.add(new FormListDto(oDto.getOfNameDisp(), String.valueOf(oDto.getOfficeCd())));
				}
			}

			// 商品個別消費税マスタより税率を取得
			if (null == this.schTaxGroupItems) {
				this.schTaxGroupItems = new ArrayList<FormListDto>();
				this.schTaxGroupItems.add(new FormListDto("消費税", null));
				// 税率を取得
				List<GoodsTaxDto> goodsTaxDtoList = this.goodsTaxDao.selectListByCompanyCd(this.getHansokuUserDto().getCompanyCd());
				for (GoodsTaxDto goodsTaxDto : goodsTaxDtoList) {
					this.schTaxGroupItems.add(new FormListDto(goodsTaxDto.getGoodsTaxName(), goodsTaxDto.getGoodsTaxCd().toString()));
				}
			}

			if(GrStr.isBlank(this.sortType024B2)){
				//デフォルトソートは商品名の昇順
				this.sortType024B2 = HmConst.SORT_GOODSNAME_ASC;
			}

			if(null == this.goodsItems){
				//商品検索
				this.goodsSerch(false);
			}
		}

		this.pointSystem = this.hmma024B2Logic.getPointSystem(this.hansokuUserDto.getCompanyCd());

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

		this.page = this.page024B2 == null ? 0 : this.page024B2;
		this.clkPrevFlg = this.clkPrevFlg024B2 == null ? false : this.clkPrevFlg024B2;
		this.clkNextFlg = this.clkNextFlg024B2 == null ? false : this.clkNextFlg024B2;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg024B2 == null ? false : this.clkPrevBlockFlg024B2;
		this.clkNextBlockFlg = this.clkNextBlockFlg024B2 == null ? false : this.clkNextBlockFlg024B2;
		this.clkLastFlg = this.clkLastFlg024B2 == null ? false : this.clkLastFlg024B2;
		this.lastPageNum = this.lastPageNum024B2 == null ? 0 : this.lastPageNum024B2;

		this.page024B2 = null;
		this.clkPrevFlg024B2 = null;
		this.clkNextFlg024B2 = null;
		this.clkPrevBlockFlg024B2 = null;
		this.clkNextBlockFlg024B2 = null;
		this.clkLastFlg024B2 = null;
		this.lastPageNum024B2 = null;
	}

	/**
	 * 検索ボタン処理
	 */
	public Class<?> doSerchNormal() {

		//検索キー、絞込みキーの解除
		this.schKashira = null;	//検索キー（頭文字）

		//データ検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * 適用ボタン処理
	 */
	public Class<?> doUpdateTax() {

		// 税率未選択の場合、エラー
		if (this.schTaxGroup == null) {
			FacesMessageUtil.addErrorMessage("Eapp1304");
			return null;
		}

		// 商品がすべて未チェックの場合、エラー
		int targetCnt = 0;
        for(GoodsDto gdDto : (List<GoodsDto>) goodsItems){
        	// チェックをカウント
        	if(gdDto.isDelflg()){
        		targetCnt++;
        	}
        }
        if (targetCnt == 0) {
        	FacesMessageUtil.addErrorMessage("Eapp1305");
        	return null;
        }

        // 税率を一括更新
        this.hmma024B2Logic.updateTax(this, goodsItems);
        FacesMessageUtil.addInfoMessage("Iapp1253");

        // 画面表示更新
        this.goodsSerch(false);

		return null;
	}

	/**
	 * 商品IDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsIdSort() {

		// データ検索
		this.sortType024B2 = true == HmConst.SORT_GOODSID_ASC.equals( this.sortType024B2 ) ? HmConst.SORT_GOODSID_DESC : HmConst.SORT_GOODSID_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsNameSort() {

		// データ検索
		this.sortType024B2 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType024B2 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品金額ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsPriceSort() {

		// データ検索
		this.sortType024B2 = true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType024B2 ) ? HmConst.SORT_GOODSPRICE_DESC : HmConst.SORT_GOODSPRICE_ASC;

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
		this.allDataCnt = this.hmma024B2Logic.selectGoodsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.goodsItems = this.hmma024B2Logic.selectGoodsBySkey(this);

	}

	/**
	 * 自画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma024B2() {

		return Hmma024B2Page.class;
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

	/**
	 * セール設定ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02450Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02450")){
			return true;
		}
		return false;
	}

	/**
	 * 商品IDソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortAscStyle(){

		return true == HmConst.SORT_GOODSID_ASC.equals( this.sortType024B2 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品IDソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortDescStyle(){

		return true == HmConst.SORT_GOODSID_DESC.equals( this.sortType024B2 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType024B2 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType024B2 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortAscStyle(){

		return true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType024B2 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortDescStyle(){

		return true == HmConst.SORT_GOODSPRICE_DESC.equals( this.sortType024B2 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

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
		return Hmma024B2Page.class;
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
		this.pageNum024B2 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum024B2;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit024B2;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024B2 = pageLimit;
	}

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
	 * バーコード有りの場合true、それ以外false
	 * @return
	 */
	public boolean isBarCodeValidFlg(){
		return !GrStr.isBlank(this.gdsManufacturerPartNumber);
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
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
			return "movePage024('024B2','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('024B2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('024B2','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('024B2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('024B2','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('024B2','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma024B2Form:pageLimit024B2Items:" + this.pageLimit024B2Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit024B2Items.get( this.pageLimit024B2Index );

		this.pageLimit024B2 = formListDto.getValue();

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
			this.pageLimit024B2Items.get( this.pageLimit024B2Index );

		if( null == this.pageLimit024B2 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit024B2 ) == Integer.parseInt( formListDto.getValue() ) ) {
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

		return 	"linkSubmit('includeChildBody:hmma024B2Form:goodsItems:" + this.goodsIndex + ":doHmma02402');";

	}

	/**
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma02450LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma024B2Form:goodsItems:" + this.goodsIndex + ":doHmma02450');";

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
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn())){
			return "icoItemTeq";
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

		if (this.goodsItems.get(this.goodsIndex).getGdsGoodsTaxCd() != null) {
			return true;
		} else {
			return false;
		}
	}
}

