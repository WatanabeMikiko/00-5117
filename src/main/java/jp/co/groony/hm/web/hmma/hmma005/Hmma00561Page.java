/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.hmma090.UpLoadFileDto;
import jp.co.groony.util.GrStr;

/**
 * ステップメール商品一覧
 *
 * @author ikemoto
 *
 */
public class Hmma00561Page extends Hmma005Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 商品一覧画面の検索キー（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsId;
	/**
	 * 商品一覧画面の検索キー（商品名）
	 */
	@SubapplicationScope
	public String schGoodsName;
	/**
	 * 商品一覧画面の検索キー（頭文字 ※正規表現）
	 */
	@SubapplicationScope
	public String schKashira;
	/**
	 * 商品一覧画面の絞込みキー（商品グループ）
	 */
	@SubapplicationScope
	public String schGoodsGroup;

	/**
	 * 選択中売上区分タブ
	 */
	@SubapplicationScope
	public String selectSalesKbnTab02400;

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
	 * 商品一覧項目（店舗グループ名称表示用）
	 */
	@PageScope
	public String tenpoGroupNameDisp;

	/**
	 * 商品一覧項目（編集可否フラグ）
	 */
	@PageScope
	public boolean editFlg;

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
	 * 検索条件項目（原材料グループリスト）
	 */
	@PageScope
	public List<FormListDto> schMaterialGroupItems;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00561Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00561Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 商品金額フラグ（0：一括、1：店舗ごと）
	 */
	@PageScope
	public String gdsGoodsPriceFlg;

	/**
	 * ポイントフラグ（0：一括、1：店舗ごと）
	 */
	@PageScope
	public String gdsPointFlg;

	/**
	 * 商品金額
	 */
	@PageScope
	public Integer gddGoodsPrice;

	/**
	 * 金額手動入力フラグ
	 */
	@PageScope
	public boolean gddPriceInputFlg;

	//以下、メルマガ関連

	/**
	 * メルマガ送信アカウント
	 */
	@SubapplicationScope
	public String mgFromMadd;
	/**
	 * 送信者表示名
	 */
	@SubapplicationScope
	public String mgFromName;
	/**
	 * メルマガテンプレート番号（プルダウン）
	 */
	@SubapplicationScope
	public Integer mgtNoPd;
	/**
	 * 配信メルマガタイトル
	 */
	@SubapplicationScope
	public String smgTitle;

	/**
	 * 配信メルマガ本文
	 */
	@SubapplicationScope
	public String smgText;
	/**
	 * 配信メルマガフッター
	 */
	@SubapplicationScope
	public String smgFooter;

	/**
	 * 添付ファイル
	 */
	@PageScope
	public UploadedFile attachFile;

	/**
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;

	/**
	 * 添付ファイル名リストインデックス
	 */
	public int attachFileNameIndex;

	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;

	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;

	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int attachIdx;


	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String smgTxtFormat;

	/**
	 * メール画像
	 */
	@PageScope
	public UploadedFile attachFileHtmlImg;

	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;

	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg = false;

	/**
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@PageScope
	public boolean attachFileHtmlImgFlgOffsetTop = false;

	/**
	 * 一時メール内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String smgTextText;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String smgTextHtml;

	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String smgFooterText;

	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String smgFooterHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String smgTempDir;

	/**
	 * 解除リンク有無
	 */
	@SubapplicationScope
	public boolean smgQuitLink;

	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String mgTextMethod;

	/**
	 * 配信条件日数
	 */
	@SubapplicationScope
	public Integer stmgStepDay;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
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

//	/**
//	 * 選択中売上区分タブ
//	 */
//	@PageScope
//	public String selectSalesKbnTab;

	/**
	 * 「2. 送信元情報の入力」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = false;
	/**
	 * 「3. 本文の作成」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan3Flg = false;
	/**
	 * 「4. 配信日時の入力」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan4Flg = false;
	/**
	 * 「5. 登録内容の確認」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan5Flg = false;

	/**
	 * ステップ項目
	 */
	@SubapplicationScope
	public Integer stmgStepItemCd;

	/**
	 * ステップメールの登録店舗
	 */
	@SubapplicationScope
	public Integer stmgOfficeCd;

	/**
	 * 特定商品ID（パラメータ用）
	 */
	@SubapplicationScope
	public String goodsId4Param;

	/**
	 * ステップメール特定商品
	 */
	@SubapplicationScope
	public List<StepMailGoodsRankDto> stepMailGoodsRankItems;

	/**
	 * お知らせフラグ
	 */
	@SubapplicationScope
	public boolean oshiraseFlag = false;

	/**
	 * タイトル
	 */
	@SubapplicationScope
	public String roTitle;

	/**
	 * 本文（本文に含まれる画像リンクは絶対URL）
	 */
	@SubapplicationScope
	public String roText;

	/**
	 * 投稿店舗コード
	 */
	@SubapplicationScope
	public Integer roToukouOfficeCd;

	/**
	 * 投稿スタッフID
	 */
	@SubapplicationScope
	public String roToukouUserId;

	/**
	 * カテゴリコード
	 * 複数選択
	 */
	@SubapplicationScope
	public Integer[] categoryCd;

	/**
	 * アイキャッチ画像 絶対URL
	 */
	@SubapplicationScope
	public String roEyeCatchingImgUrl;

	/**
	 * htmlアップロード画像リスト
	 */
	@SubapplicationScope
	public List<UpLoadFileDto> htmlImageFileItems;

	/**
	 * 画像の一時フォルダ
	 */
	@SubapplicationScope
	public String tempDir;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00561;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00561;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00561;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00561;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00561;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg00561;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg00561;

	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00561;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00561;

	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00561;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00561Logic hmma00561Logic;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00557";

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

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

		this.famTenpoGroup();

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
			if(null == this.pageLimit00561Items){
				this.pageLimit00561Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

//				//詳細検索条件を隠す
//				this.searchOpendFlg = true;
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
					this.schGoodsGroupItems.add(new FormListDto(ggDto.getGoodsGroupName(), ggDto.getGoodsGroup()));
				}
				//			this.schGoodsGroupItems = this.hmCommonLogic.getFormList(this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_GOODS_GROUP);
			}

			if(GrStr.isBlank(this.sortType00561)){
				//デフォルトソートは商品名の昇順
				this.sortType00561 = HmConst.SORT_GOODSNAME_ASC;
			}

			if(null == this.goodsItems){
				//商品検索
				this.goodsSerch(false);
			}
		}

		this.pointSystem = this.hmma00561Logic.getPointSystem(this.hansokuUserDto.getCompanyCd());


        //前画面での情報が入力されていればリンクを有効にする
    	//「2. 送信元情報の入力」のリンクを有効にするか否か
        if ( this.mgFromMadd != null && this.mgFromName != null) {
        	this.pan2Flg = true;
        } else {
        	this.pan2Flg = false;
        }
    	//「3. 本文の作成」のリンクを有効にするか否か
        if (this.pan2Flg && this.mgFromMadd != null && this.mgFromName != null) {
        	this.pan3Flg = true;
        } else {
        	this.pan3Flg = false;
        }
    	//「4. 配信日時の入力」のリンクを有効にするか否か
        if (this.pan3Flg && (this.mgTextMethod != null || this.mgtNoPd != null)
        		&& this.smgTxtFormat != null && this.smgTitle != null && this.smgText != null
        		&& this.stmgStepDay != null) {
        	this.pan4Flg = true;
        } else {
        	this.pan4Flg = false;
        }
    	//「5. 登録内容の確認」のリンクを有効にするか否か
        if (this.pan4Flg && this.stmgStepDay != null) {
        	this.pan5Flg = true;
        } else {
        	this.pan5Flg = false;
        }


		return null;
	}

	public Class<?> famTenpoGroup(){

		//親店舗用リスト
		this.parentTenpoGroupList = new ArrayList<Integer>();
		//子店舗用リスト
		this.childTenpoGroupList = new ArrayList<Integer>();

		//自分を含めた親店舗一覧を取得する。
		Integer tenpoGroupNo = this.tenpoGroupLogic.tenpoGroupNo(this.stmgOfficeCd, this.getHansokuUserDto().getCompanyCd());
		List<TenpoGroupDto> tnpList = this.tenpoGroupLogic.getUpTenpoGroupList(tenpoGroupNo);

		for(TenpoGroupDto tgDto:tnpList){
			//自分を除いた親店舗情報を追加する。
			if (!tenpoGroupNo.equals(tgDto.getTenpoGroupNo())) {
				this.parentTenpoGroupList.add(tgDto.getTenpoGroupNo());
			}
		}

		this.childTenpoGroupList.add(tenpoGroupNo);
		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00561 == null ? 0 : this.page00561;
		this.clkPrevFlg = this.clkPrevFlg00561 == null ? false : this.clkPrevFlg00561;
		this.clkNextFlg = this.clkNextFlg00561 == null ? false : this.clkNextFlg00561;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg00561 == null ? false : this.clkPrevBlockFlg00561;
		this.clkNextBlockFlg = this.clkNextBlockFlg00561 == null ? false : this.clkNextBlockFlg00561;
		this.clkLastFlg = this.clkLastFlg00561 == null ? false : this.clkLastFlg00561;
		this.lastPageNum = this.lastPageNum00561 == null ? 0 : this.lastPageNum00561;

		this.page00561 = null;
		this.clkPrevFlg00561 = null;
		this.clkNextFlg00561 = null;
		this.clkPrevBlockFlg00561 = null;
		this.clkNextBlockFlg00561 = null;
		this.clkLastFlg00561 = null;
		this.lastPageNum00561 = null;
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
	}

	// 2010/10/27 hamada add
	/**
	 * 商品IDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsIdSort() {

		// データ検索
		this.sortType00561 = true == HmConst.SORT_GOODSID_ASC.equals( this.sortType00561 ) ? HmConst.SORT_GOODSID_DESC : HmConst.SORT_GOODSID_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsNameSort() {

		// データ検索
		this.sortType00561 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType00561 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.goodsSerch( true );

		return null;
	}

	/**
	 * 商品金額ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsPriceSort() {

		// データ検索
		this.sortType00561 = true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType00561 ) ? HmConst.SORT_GOODSPRICE_DESC : HmConst.SORT_GOODSPRICE_ASC;

		this.goodsSerch( true );

		return null;
	}

	/**
	 * 配信メルマガ作成画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgtNoPd,smgTitle,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgFromMadd,mgFromName,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00559() {

		return Hmma00559Page.class;
	}

	/**
	 * 配信メルマガ一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500")
	public Class doHmma00500() {

		return Hmma00500Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgtNoPd,smgTitle,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgFromMadd,mgFromName,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00509() {
		//送信元情報
		return Hmma00509Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgtNoPd,smgTitle,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgFromMadd,mgFromName,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00510() {
		//本文作成方法
		return Hmma00510Page.class;
	}

	/**
	 * 「4. 登録内容の確認」のリンク（ステップメール）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgtNoPd,smgTitle,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgFromMadd,mgFromName,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00560() {
		//登録内容の確認
		return Hmma00560Page.class;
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
		this.allDataCnt = this.hmma00561Logic.selectGoodsCnt(this, this.hansokuUserDto);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.goodsItems = this.hmma00561Logic.selectGoodsBySkey(this, this.hansokuUserDto);

	}

	/**
	 * 自画面遷移
	 * @return
	 */
	public Class<?> doHmma00561() {

		return Hmma00561Page.class;
	}

	/**
	 * 商品選択
	 * @return
	 */
	public Class<?> doHmma00562() {

		//商品が変更された場合
		if (!this.goodsItems.get(this.goodsIndex).getGdsGoodsId().equals(this.goodsId4Param)) {

    		//登録済み特定商品＋選択商品
    		this.stepMailGoodsRankItems = null;
    		this.stepMailGoodsRankItems = hmma00561Logic.getStepMailGoodsRankDtoList(this.hansokuUserDto.getCompanyCd(), this.stmgOfficeCd, this.goodsItems.get(this.goodsIndex).getGdsGoodsId());

		}

		//パラメータの設定
		this.goodsId4Param = this.goodsItems.get(this.goodsIndex).getGdsGoodsId();

		//特定商品順位が未登録ならば送信元情報入力へ遷移
		if (this.stepMailGoodsRankItems != null && this.stepMailGoodsRankItems.size() == 1) {

			return Hmma00509Page.class;
		} else {
			//優先順の設定
			return Hmma00562Page.class;
		}

	}

	// 2010/10/27 hamada add
	/**
	 * 商品IDソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortAscStyle(){

		return true == HmConst.SORT_GOODSID_ASC.equals( this.sortType00561 ) ? "display:inline;" : "display:none;";
	}
	// 2010/10/27 hamada add
	/**
	 * 商品IDソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortDescStyle(){

		return true == HmConst.SORT_GOODSID_DESC.equals( this.sortType00561 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType00561 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType00561 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortAscStyle(){

		return true == HmConst.SORT_GOODSPRICE_ASC.equals( this.sortType00561 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 金額ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsPriceSortDescStyle(){

		return true == HmConst.SORT_GOODSPRICE_DESC.equals( this.sortType00561 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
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
		return Hmma00561Page.class;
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
		this.pageNum00561 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00561;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00561;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00561 = pageLimit;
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
			return "movePage024('00561','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('00561','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('00561','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('00561','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('00561','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('00561','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00561Form:pageLimit00561Items:" + this.pageLimit00561Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00561Items.get( this.pageLimit00561Index );

		this.pageLimit00561 = formListDto.getValue();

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
			this.pageLimit00561Items.get( this.pageLimit00561Index );

		if( null == this.pageLimit00561 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00561 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 選択ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma00562LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00561Form:goodsItems:" + this.goodsIndex + ":doHmma00562');";

	}

	/**
	 * 売上区分タブ「すべて」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabAllStyleClass(){
		if(this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_ALL)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「技術・店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabTechAndSellStyleClass(){
		if(this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_TECH_AND_SELL)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「技術」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabTechStyleClass(){
		if(this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_TECH)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabSellStyleClass(){
		if(this.selectSalesKbnTab02400.equals(SALES_KBN_TAB_SELL)) return "stay";
		else return "";
	}

	/**
	 * 商品名のマスのクラス指定
	 * @return
	 */
	public String getGoodsNameTdStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn())){
			return "nowrap itemTxtTeq";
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
	 * 商品金額登録一括
	 */
	public boolean isGoodsPriceAll(){

		return HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg);
	}

	/**
	 * 商品金額店舗ごと登録
	 */
	public boolean isGoodsPriceUnit(){

		return HmConst.REGISTER_UNIT.equals(this.gdsGoodsPriceFlg);
	}

	/**
	 * ポイント一括登録
	 */
	public boolean isPointAll(){

		return HmConst.REGISTER_ALL.equals(this.gdsPointFlg);
	}

	/**
	 * ポイント店舗ごと登録
	 */
	public boolean isPointUnit(){

		return HmConst.REGISTER_UNIT.equals(this.gdsPointFlg);
	}

	/**
	 * step1と2の矢印画像
	 * @return　
	 */
	public String getstep1to2ImgSrc() {

        if (this.pan2Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}
	/**
	 * step2のパン屑クラス
	 * @return　
	 */
	public String getstep2PanClass() {

        if (this.pan2Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step2と3の矢印画像
	 * @return　
	 */
	public String getstep2to3ImgSrc() {

        if (this.pan2Flg && this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan2Flg && !this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}

	/**
	 * step3のパン屑クラス
	 * @return　
	 */
	public String getstep3PanClass() {

        if (this.pan3Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	public String getstep3to4ImgSrc() {

        if (this.pan3Flg && this.pan4Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan3Flg && !this.pan4Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}
	/**
	 * step4のパン屑クラス
	 * @return　
	 */
	public String getstep4PanClass() {

        if (this.pan4Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step4と5の矢印画像
	 * @return　
	 */
	public String getstep4to5ImgSrc() {

        if (this.pan4Flg && this.pan5Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan4Flg && !this.pan5Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}

	/**
	 * step5のパン屑クラス
	 * @return　
	 */
	public String getstep5PanClass() {

        if (this.pan5Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * ステップメール登録済み
	 *
	 * @return
	 */
	public boolean isRegisteredStepMail() {

		if (this.goodsItems.get(this.goodsIndex).getStepMailCnt() != null && this.goodsItems.get(this.goodsIndex).getStepMailCnt() > 0) {
			return true;
		} else {
			return false;
		}
	}

}

