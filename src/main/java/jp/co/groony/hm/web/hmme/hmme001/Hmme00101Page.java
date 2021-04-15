package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcPropertyDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.hm.web.hmme.hmme000.Hmme00000Page;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ECサイト － トップ 画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00101Page extends HmmePage {

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * 商品リスト
	 */
	@PageScope
	public List<GoodsDto> goodsDtoItems;
	@PageScope
	public int goodsDtoIndex;

	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 選択商品グループ名
	 */
	@PageScope
	public String selGoodsGroupName;

	/**
	 * 商品価格
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer gddGoodsPrice;

	/**
	 * 商品会員価格
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer kgaGoodsPrice;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/


    /*----------------------------------------------*/
    /* ページ遷移操作情報							*/
    /*----------------------------------------------*/

	/**
	 *
	 */
	public static final String PAGE_LIMIT = "12";
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00101;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00101;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00101;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00101;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00101;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum00101;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00101Logic hmme00101Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

		// 直接TOPページを開かれた場合用に一見様設定値を取得し直す
		ecpNotRegularCustomer = hmme00101Logic.isEcpNotRegularCustomer(eCompanyCd, eOfficeCd);
		session.setAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER, ecpNotRegularCustomer);

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmme00101Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "ネットショップ│" + officeName;

    	//画像の取得
    	hmme00101Logic.setEcProperty(this);

    	// 直接TOPページを開かれた場合のためセッションに値を保存する
    	setSessionParam();

    	// 全フリースペース
    	EcPropertyDto ecPropertyDto = hmme00101Logic.selectEcPropertyById(eCompanyCd, eOfficeCd);
    	if (ecPropertyDto != null) {
        	ecpCommonHeaderFreeSpace = ecPropertyDto.getEcpCommonHeaderFreeSpace();
        	ecpCommonFooterFreeSpace = ecPropertyDto.getecpCommonFooterFreeSpace();
        	ecpCommonSidebarFreeSpace = ecPropertyDto.getEcpCommonSidebarFreeSpace();
        	ecpTopHeaderFreeSpace = ecPropertyDto.getEcpTopHeaderFreeSpace();
        	ecpTopFooterFreeSpace = ecPropertyDto.getEcpTopFooterFreeSpace();
    	}

    	//プレビュー時
    	if (previewLayoutFlg) {

        	//前ページがnullならば「店舗・営業所の編集」からの遷移、
        	//ログインユーザを設定し買い物カゴをクリア
    		//商品検索するとpreviousViewIdがnullになるので条件にlayoutSearchFlgを追加
    		if (GrStr.isBlank(previousViewId) && !layoutSearchFlg) {

            	//顧客メールアドレス
            	ecKokyakuLoginDto.setKyaMailAddress("preview@power-k.jp");
            	//パスワード
            	ecKokyakuLoginDto.setKyaPass("1234");
            	//顧客　姓
            	ecKokyakuLoginDto.setKyaNameSei("札幌");
            	//顧客　名
            	ecKokyakuLoginDto.setKyaNameMei("太郎");
            	//氏名
            	ecKokyakuLoginDto.setKyaName("札幌 太郎");
            	//顧客フリガナ
            	ecKokyakuLoginDto.setKyaFurigana("サッポロ タロウ");
            	//電話番号1
            	ecKokyakuLoginDto.setKyaTel1("011-1234-5678");
            	//携帯電話番号
            	ecKokyakuLoginDto.setKyaMTel1("090-1234-5678");
            	//都道府県コード
            	ecKokyakuLoginDto.setKyaAddCd("1");
            	//住所1
            	ecKokyakuLoginDto.setKyaAddress1("札幌市北区北７条西４丁目");
            	//住所2
            	ecKokyakuLoginDto.setKyaAddress2("１－２");
            	//住所3
            	ecKokyakuLoginDto.setKyaAddress3("北７条ＳＩＡビル７Ｆ");
            	//郵便番号1
            	ecKokyakuLoginDto.setKyaPostNo1("060-0807");

            	ecKokyakuLoginDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);

            	//パラメータをセッションに保持
            	setSessionParam();

            	//注文番号クリア
            	ecKokyakuLoginDto.setOrderNo(null);

        		//カゴをクリア
        		List<BuyGoodsDto> buyGoodsDtoList = getGoodsBasket();
                if (buyGoodsDtoList != null) {
            		buyGoodsDtoList.clear();
                }
        	}
    	}

    	//全商品を見るならば検索条件をクリア
    	if (allGoodsGroup) {
            selGoodsGroup = null;
            searchKeyWord = null;
   		}

		if (layoutSearchFlg || allGoodsGroup) {
			this.goodsSearch(true);
			layoutSearchFlg = false;
			allGoodsGroup = false;
		} else {
			this.goodsSearch(false);
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() throws IOException {

		// 一見様お断りかつ未ログイン時はログイン画面に遷移する
		Boolean logined = false;
		if (this.ecKokyakuLoginDto != null) {
			logined = this.ecKokyakuLoginDto.getKokyakuCd() == null ? false : true;
		}
		if (!this.ecpNotRegularCustomer && !logined) {
			return Hmme00000Page.class;
		}
    	//カテゴリが選択された
    	if (selGoodsGroup != null) {
    		GoodsGroupDto goodsGroupDto = hmme00101Logic.getGoodsGroupDto(eCompanyCd, selGoodsGroup);
    		if (goodsGroupDto != null) {
        		selGoodsGroupName = goodsGroupDto.getGoodsGroupName();
    		}
    	} else {
    		selGoodsGroupName = null;
    	}

		//レイアウト情報設定
		this.setInfoForLayout();

		// URLに会社コード・店舗コードを付与する
		this.addUrlParam();

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmme00101Page.class;
	}

	/**
	 * 商品検索
	 *
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 *
	 * @return Class
	 */
	private Class<?> goodsSearch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		if ("".equals(searchKeyWord)) {
			searchKeyWord = null;
		}
		if ("".equals(selGoodsGroup)) {
			selGoodsGroup = null;
		}

		//全件数取得
		this.allDataCnt = hmme00101Logic.getGoodsDtoListCount(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

    	//商品リストの取得
    	goodsDtoItems = hmme00101Logic.getGoodsDtoList(this);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00101 == null ? 0 : this.page00101;
		this.clkPrevFlg = this.clkPrevFlg00101 == null ? false : this.clkPrevFlg00101;
		this.clkNextFlg = this.clkNextFlg00101 == null ? false : this.clkNextFlg00101;
		this.clkLastFlg = this.clkLastFlg00101 == null ? false : this.clkLastFlg00101;
		this.lastPageNum = this.lastPageNum00101 == null ? 0 : this.lastPageNum00101;

		this.page00101 = null;
		this.clkPrevFlg00101 = null;
		this.clkNextFlg00101 = null;
		this.clkLastFlg00101 = null;
		this.lastPageNum00101 = null;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage001('00101','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage001('00101','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 商品グループが選択されているか否か
	 * @return
	 */
	public boolean isSelectedGoodsGroup() {

		if (selGoodsGroup != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * キーワードの有無
	 * @return
	 */
	public boolean isNullSearchKeyWord() {
		if (GrStr.isBlank(searchKeyWord)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品サムネイル画像
	 * @return
	 */
	public String getthumbnailImageSrc() throws IOException {

		if (goodsDtoItems != null) {
			return getGoodsThumbnailImageSrc(this, goodsDtoItems.get(goodsDtoIndex).getThumbnailImageUrl());
		}

		return null;
	}

	/**
	 * 商品名
	 * @return
	 */
	public String getgoHmme00104Title() throws IOException {

		if (goodsDtoItems != null) {
			return goodsDtoItems.get(goodsDtoIndex).getGdsGoodsName();
		}

		return null;
	}


	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00101 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00101;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return PAGE_LIMIT;
	}

	/**
	 * 検索結果の有無
	 *
	 * @return
	 */
	public boolean isExistGoodsList() {

		if (allDataCnt > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		if (this.ecpLayoutNo == null) {
			getCompanyParamFromSession();
			try {
				this.hmme00101Logic.setEcProperty(this);
			} catch(IOException e) {
				// throwしない
			}
		}

		super.getLayout();

		if (this.isLayoutTemplate1()) {

			return HMME_LAYOUT_1_HTML;

		} else if (this.isLayoutTemplate2()) {

			return HMME_LAYOUT_2_HTML;

		} else if (this.isLayoutTemplate3()) {

			return HMME_LAYOUT_3_HTML;

		} else {

			return null;
		}

	}

}

