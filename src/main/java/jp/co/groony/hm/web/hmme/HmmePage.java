/**
 *
 */
package jp.co.groony.hm.web.hmme;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPage;
import jp.co.groony.hm.dto.EcKokyakuLoginDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.web.hmme.hmme000.Hmme00000Page;
import jp.co.groony.hm.web.hmme.hmme001.BuyGoodsDto;
import jp.co.groony.hm.web.hmme.hmme001.Hmme00101Page;
import jp.co.groony.util.GrStr;

import org.seasar.framework.aop.annotation.RemoveSession;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ページクラスのサブシステム階層スーパークラス [Hmmeサブシステム]
 *
 * @author ikemoto
 *
 */
public abstract class HmmePage extends HmPage {

	public boolean loginBtnDispOn;

	public boolean autoLoginOn;

	/**
	 * 画面ロジック
	 */
	public transient HmmeCommonLogic hmmeCommonLogic;
	/*----------------------------------------------*/
	/* Layoutから移植 */
	/*----------------------------------------------*/

	/**
	 * 商品グループリスト
	 */
	@PageScope
	public List<GoodsGroupDto> goodsGroupDtoItems;
	@PageScope
	public int goodsGroupDtoIndex;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * ログインユーザ名
	 */
	@PageScope
	public String loginUserName;

	/**
	 * 共通ヘッダフリースペース
	 */
	@SubapplicationScope
	public String ecpCommonHeaderFreeSpace;

	/**
	 * 共通フッタフリースペース
	 */
	@SubapplicationScope
	public String ecpCommonFooterFreeSpace;

	/**
	 * 共通サイドフリースペース
	 */
	@SubapplicationScope
	public String ecpCommonSidebarFreeSpace;

	/**
	 * トップヘッダフリースペース
	 */
	@SubapplicationScope
	public String ecpTopHeaderFreeSpace;

	/**
	 * トップフッタフリーペース
	 */
	@SubapplicationScope
	public String ecpTopFooterFreeSpace;

	/*----------------------------------------------*/
	/* 定数 */
	/*----------------------------------------------*/
	public static final String SESSION_COMPANY_CD_NAME = "eCompanyCd";
	public static final String SESSION_OFFICE_CD_NAME = "eOfficeCd";
	public static final String SESSION_BASKET_LIST = "SESSION_BASKET_LIST";
	public static final String SESSION_NOT_UNIQUE_MAIL_ADDRESS = "SESSION_NOT_UNIQUE_MAIL_ADDRESS";

	public static final String SESSION_PREVIEW_LAYOUT_NO_NAME = "previewLayoutNo";
	public static final String SESSION_PREVIEW_LAYOUT_TMP_DIR_NAME = "previewLayoutTmpDir";
	public static final String SESSION_PREVIEW_LAYOUT_CSS_FILE_NAME = "previewLayoutCssFile";
	public static final String SESSION_PREVIEW_LAYOUT_USER_CSS_FLG_NAME = "previewLayoutUserCssFlg";
	public static final String SESSION_PREVIEW_IMAGE_TMP_DIR_NAME = "previewImageTmpDir";

	public static final String SESSION_ECP_LAYOUT_NO_NAME = "ecpLayoutNo";

	public static final String SESSION_LAYOUT_USER_CSS_FILE = "layoutUserCssFile";

	// 一見様許可セッションキー
	public static final String SESSION_ECP_NOT_REGULAR_CUSTOMER = "ecpNotRegularCustomer";
	public static final String SESSION_ECP_NOT_REGULAR_CUSTOMER_LOGINED = "ecpNotRegularCustomerLogined";

	/**
	 * HMMEレイアウト1HTML
	 */
	public static final String HMME_LAYOUT_1_HTML = "/layout/hmme/hmme1Layout.html";

	/**
	 * HMMEレイアウト2HTML
	 */
	public static final String HMME_LAYOUT_2_HTML = "/layout/hmme/hmme2Layout.html";

	/**
	 * HMMEレイアウト3HTML
	 */
	public static final String HMME_LAYOUT_3_HTML = "/layout/hmme/hmme3Layout.html";

	/**
	 * 会社コード（クッキー）
	 */
	protected static final String COOKIE_COMPANY_CD = "9ji7qevr723";

	/**
	 * 店舗コード（クッキー）
	 */
	protected static final String COOKIE_OFFICE_CD = "rfe87faowp32";

	/**
	 * オートログイン（クッキー）
	 */
	public final static String COOKIE_SESSION_MANAGEMENT = "5zSmzWpPfhd9";

	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer eCompanyCd;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer eOfficeCd;

	/**
	 * 顧客ログイン情報 Dto (Session毎にInstance生成と保存) InstanceType.SESSION
	 */
	protected EcKokyakuLoginDto ecKokyakuLoginDto;

	/**
	 * HttpSession
	 */
	public transient HttpSession session;

	/**
	 * HttpServletResponse
	 */
	public HttpServletResponse response;

	/**
	 * HttpServletRequest
	 */
	public HttpServletRequest request;

	/**
	 * ログアウト状態
	 */
	@SubapplicationScope
	public Boolean logoutStatus;

	/**
	 * エラーメッセージ有無フラグ
	 */
	@PageScope
	public boolean hasMessages;

	/**
	 * 送料コード
	 */
	@SubapplicationScope
	public Integer selCspPostageCd;

	/**
	 * 決済方法
	 */
	@SubapplicationScope
	public String selCsfMethodCd;

	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;
	/**
	 * ロゴ画像URL（ECサイト）
	 */
	@PageScope
	public String ecpLogoFileImage;
	/**
	 * メイン画像URL（ECサイト）
	 */
	@PageScope
	public String ecpMainimgFileImage;
	/**
	 * 商品ノーイメージ画像URL（ECサイト）
	 */
	@PageScope
	public String ecpNoimageFileImage;
	/**
	 * 商品ノーイメージサムネイル画像URL（ECサイト）
	 */
	@PageScope
	public String ecpNoimageSFileImage;

	/**
	 * レイアウト番号
	 */
	@SubapplicationScope
	public Integer ecpLayoutNo;

	/**
	 * プレビューフラグ
	 */
	@SubapplicationScope
	public Boolean previewLayoutFlg;

	/**
	 * プレビューレイアウト番号
	 */
	@SubapplicationScope
	public Integer previewLayoutNo;

	/**
	 * プレビューレイアウトcssテンポラリフォルダ
	 */
	@SubapplicationScope
	public String previewLayoutTmpDir;

	/**
	 * プレビューレイアウトcssファイル
	 */
	@SubapplicationScope
	public String previewLayoutCssFile;

	/**
	 * ユーザcssフラグ
	 */
	@SubapplicationScope
	public Boolean previewLayoutUserCssFlg;

	/**
	 * 画像テンポラリフォルダ
	 */
	@SubapplicationScope
	public String previewImageTmpDir;

	/**
	 * ユーザ登録cssファイル
	 */
	@SubapplicationScope
	public String layoutUserCssFile;

	/**
	 * 選択商品グループ （ページ遷移が有るとPageScopeが消えるのでSubapplicationScope）
	 */
	@SubapplicationScope
	public String selGoodsGroup;

	/**
	 * 検索キーワード （ページ遷移が有るとPageScopeが消えるのでSubapplicationScope）
	 */
	@SubapplicationScope
	public String searchKeyWord;

	/**
	 * 全商品を見る
	 */
	@SubapplicationScope
	public boolean allGoodsGroup;

	/**
	 * 商品検索、カテゴリ検索：true
	 */
	@PageScope
	public boolean layoutSearchFlg;

	/**
	 * 一見様許可:true
	 */
	@SubapplicationScope
	public Boolean ecpNotRegularCustomer;

	/**
	 * 残り在庫表示数
	 */
	@SubapplicationScope
	public Integer ecpStockDisplayLimit;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド Layoutから移植
	 *
	 * @return Class
	 * @throws Exception
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

		return null;
	}

	/**
	 * 描画前メソッド Layoutから移植
	 *
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() throws IOException {

		return null;
	}

	/**
	 * allMessagesの表示/非表示スタイルを取得
	 *
	 * @return スタイル文字列
	 */
	public String getallMessagesDispStyle() {

		if (this.hasMessages) {
			return ""; // 表示
		} else {
			return "display:none;"; // 非表示
		}
	}

	/**
	 * 会社コード、オフィスコードをセッションから取得
	 */
	public void getCompanyParamFromSession() {

		if (eCompanyCd == null) {
			eCompanyCd = (Integer) this.session
					.getAttribute(SESSION_COMPANY_CD_NAME);
		}
		if (eOfficeCd == null) {
			eOfficeCd = (Integer) this.session
					.getAttribute(SESSION_OFFICE_CD_NAME);
		}

		// プレビュー変数
		if (this.previewLayoutFlg == null) {
			if ((Boolean) this.session
					.getAttribute(HmConst.SESSION_PREVIEW_LAYOUT_FLG_NAME) != null) {
				this.previewLayoutFlg = (Boolean) this.session
						.getAttribute(HmConst.SESSION_PREVIEW_LAYOUT_FLG_NAME);
			} else {
				this.previewLayoutFlg = false;
			}
		}

		// 一見様情報
		if (ecpNotRegularCustomer == null) {
			ecpNotRegularCustomer = (Boolean) this.session
					.getAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER) == null ? false
					: (Boolean) this.session.getAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER);
		}

		// 未ログインの場合は、ゲスト画面表示設定
		if (!this.previewLayoutFlg) {
			loginBtnDispOn = ecKokyakuLoginDto.getKokyakuCd() == null ? true
					: false;
		}

		if (this.previewLayoutNo == null) {
			this.previewLayoutNo = (Integer) this.session
					.getAttribute(SESSION_PREVIEW_LAYOUT_NO_NAME);
		}
		if (this.previewLayoutTmpDir == null) {
			this.previewLayoutTmpDir = (String) this.session
					.getAttribute(SESSION_PREVIEW_LAYOUT_TMP_DIR_NAME);
		}
		if (this.previewLayoutCssFile == null) {
			this.previewLayoutCssFile = (String) this.session
					.getAttribute(SESSION_PREVIEW_LAYOUT_CSS_FILE_NAME);
		}
		if (this.previewLayoutUserCssFlg == null) {
			this.previewLayoutUserCssFlg = (Boolean) this.session
					.getAttribute(SESSION_PREVIEW_LAYOUT_USER_CSS_FLG_NAME);
		}
		if (this.previewImageTmpDir == null) {
			this.previewImageTmpDir = (String) this.session
					.getAttribute(SESSION_PREVIEW_IMAGE_TMP_DIR_NAME);
		}
	}

	/**
	 * １ページブロックのページ数取得 ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getPageBlockLimit() {

		// パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(eCompanyCd,
				null, "defalt.pageblock.limit");
		return integerParam.intValue();
	}

	/**
	 * １ページのデータ件数リストの初期値取得 ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit() {

		// パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(eCompanyCd,
				null, "defalt.page.limit");
		return integerParam.intValue();
	}

	/**
	 * レイアウト情報設定
	 *
	 */
	protected void setInfoForLayout() {

		// 不要なメッセージを消去
		this.clearMessages();
	}

	/**
	 * ログイン情報に必要な項目のみセット
	 *
	 * @param kyaDto
	 */
	protected void initKokyakuLoginDto(KokyakuLoginDto kyaDto) {

		if (this.ecKokyakuLoginDto == null) {
			this.ecKokyakuLoginDto = new EcKokyakuLoginDto();
		}
		this.ecKokyakuLoginDto.setKokyakuCd(kyaDto.getKokyakuCd()); // 顧客コード
		this.ecKokyakuLoginDto.setCompanyCd(kyaDto.getCompanyCd()); // 会社コード
		this.ecKokyakuLoginDto.setKyaName(kyaDto.getKyaName()); // 顧客名
		this.ecKokyakuLoginDto.setKyaFurigana(kyaDto.getKyaFurigana()); // フリガナ
		this.ecKokyakuLoginDto.setKyaMailAddress(kyaDto.getKyaMailAddress()); // メールアドレス

		this.ecKokyakuLoginDto.setKyaPass(kyaDto.getKyaPass()); // パスワード
		this.ecKokyakuLoginDto.setKyaNameSei(kyaDto.getKyaNameSei()); // 顧客　姓
		this.ecKokyakuLoginDto.setKyaNameMei(kyaDto.getKyaNameMei()); // 顧客　名
		this.ecKokyakuLoginDto.setKyaFurigana(kyaDto.getKyaFurigana()); // 顧客フリガナ
		this.ecKokyakuLoginDto.setKyaTel1(kyaDto.getKyaTel1()); // 電話番号1
		this.ecKokyakuLoginDto.setKyaMTel1(kyaDto.getKyaMTel1()); // 携帯電話番号
		this.ecKokyakuLoginDto.setKyaAddCd(kyaDto.getKyaAddCd()); // 都道府県コード
		this.ecKokyakuLoginDto.setKyaAddress1(kyaDto.getKyaAddress1()); // 住所1
		this.ecKokyakuLoginDto.setKyaAddress2(kyaDto.getKyaAddress2()); // 住所2
		this.ecKokyakuLoginDto.setKyaAddress3(kyaDto.getKyaAddress3()); // 住所3
		this.ecKokyakuLoginDto.setKyaPostNo1(kyaDto.getKyaPostNo1()); // 郵便番号1

		this.ecKokyakuLoginDto.setKyaKaiinNo(kyaDto.getKyaKaiinNo()); // 会員番号
		this.ecKokyakuLoginDto.setKyaSex(kyaDto.getKyaSex()); // 性別
		this.ecKokyakuLoginDto.setKyaNendai(kyaDto.getKyaNendai()); // 年代
		this.ecKokyakuLoginDto.setKyaTantouCd(kyaDto.getKyaTantouCd()); // 担当者コード

		this.ecKokyakuLoginDto.setKyaLastPurchaseDate(kyaDto
				.getKyaLastPurchaseDate()); // 最終購入日

		this.ecKokyakuLoginDto.setKyaKbn(kyaDto.getKyaKbn()); // 顧客区分

	}

	/**
	 * 商品カゴの取得
	 *
	 * @param goodsId
	 * @param amount
	 */
	protected List<BuyGoodsDto> getGoodsBasket() {

		List<BuyGoodsDto> list = (List<BuyGoodsDto>) this.session
				.getAttribute(SESSION_BASKET_LIST + this.getCompanyOfficeKey());

		if (list == null) {
			list = new ArrayList<BuyGoodsDto>();
			this.session.setAttribute(
					SESSION_BASKET_LIST + this.getCompanyOfficeKey(), list);
		}

		return list;
	}
	/**
	 * 商品カゴの再設定
	 * @param buyGoodsDtoItems
	 */
	protected void resetGoodsBasket(List<BuyGoodsDto> buyGoodsDtoItems) {

		if(buyGoodsDtoItems.size() == 0) {
			this.session.setAttribute(SESSION_BASKET_LIST + this.getCompanyOfficeKey(), new ArrayList<BuyGoodsDto>());
		} else {
			this.session.setAttribute(SESSION_BASKET_LIST + this.getCompanyOfficeKey(), buyGoodsDtoItems);
		}
		return;
	}

	/**
	 * 商品カゴから商品削除
	 *
	 * @param goodsId
	 * @param amount
	 */
	protected void removeGoods(int idx) {

		List<BuyGoodsDto> list = getGoodsBasket();
		list.remove(idx);
	}

	/**
	 * ログイン処理
	 *
	 * @param kyaDto
	 */
	protected void userLogin(KokyakuLoginDto kyaDto) {

		// 顧客ログイン情報をセッションスコープのメンバに設定
		initKokyakuLoginDto(kyaDto);

		// sessionにセット
		this.session.setAttribute(HmConst.HMME_LOGIN_USER_SESSION_KEY,
				this.ecKokyakuLoginDto);

		this.session.setAttribute(HmConst.LOGOUT_STATUS_EC, false);
		this.logoutStatus = false;

		// パラメータをセッションに保持
		setSessionParam();

		// カゴを初期化
		if (autoLoginOn) {
			// オートログインの場合はセッション情報をそのまま使う為、買い物情報はクリアせず引き継ぐ
		} else if (ecpNotRegularCustomer) {
			// 一見様許可の場合にログインした場合は一見様の買い物情報はクリアせず引き継ぐ
		} else {
			this.session.setAttribute(
					SESSION_BASKET_LIST + this.getCompanyOfficeKey(), null);
			//購入商品をDBから削除
			hmmeCommonLogic.delGooodsFromSessionDBCartBySession(eCompanyCd, eOfficeCd, session.getId());
		}

		Cookie cookieCompanyCd = new Cookie(COOKIE_COMPANY_CD,
				eCompanyCd.toString());
		Cookie cookieOfficeCd = new Cookie(COOKIE_OFFICE_CD,
				eOfficeCd.toString());
		cookieCompanyCd.setMaxAge(Integer.MAX_VALUE);
		cookieOfficeCd.setMaxAge(Integer.MAX_VALUE);
		// ドメイン設定
		String domain = this.hmCommonLogic.getStrParam(null, null,
				"cookie_domain");
		if (false == GrStr.isBlank(domain)) {
			cookieCompanyCd.setDomain(domain);
			cookieOfficeCd.setDomain(domain);
		}
		// 暗号化された通信時のみcookieを使用するかどうかの設定
		if (true == "true".equals(this.hmCommonLogic.getStrParam(null, null,
				"cookie_secure_flg"))) {
			cookieCompanyCd.setSecure(true);
			cookieOfficeCd.setSecure(true);
		} else {
			cookieCompanyCd.setSecure(false);
			cookieOfficeCd.setSecure(false);
		}
		// パスの設定
		cookieCompanyCd.setPath("/");
		cookieOfficeCd.setPath("/");
		// クッキーを発行
		this.response.addCookie(cookieCompanyCd);
		this.response.addCookie(cookieOfficeCd);
	}

	/**
	 * パラメータをセッションに保持
	 */
	public void setSessionParam() {

		if (eCompanyCd != null) {
			this.session.setAttribute(SESSION_COMPANY_CD_NAME, eCompanyCd);
		} else {
			eCompanyCd = (Integer) this.session
					.getAttribute(SESSION_COMPANY_CD_NAME);
		}
		if (eOfficeCd != null) {
			this.session.setAttribute(SESSION_OFFICE_CD_NAME, eOfficeCd);
		} else {
			eOfficeCd = (Integer) this.session
					.getAttribute(SESSION_OFFICE_CD_NAME);
		}

		// プレビュー変数
		if (previewLayoutFlg != null) {
			this.session.setAttribute(HmConst.SESSION_PREVIEW_LAYOUT_FLG_NAME,
					previewLayoutFlg);
		} else {
			if ((Boolean) this.session
					.getAttribute(HmConst.SESSION_PREVIEW_LAYOUT_FLG_NAME) != null) {
				previewLayoutFlg = (Boolean) this.session
						.getAttribute(HmConst.SESSION_PREVIEW_LAYOUT_FLG_NAME);
			} else {
				previewLayoutFlg = false;
			}
		}
		if (previewLayoutNo != null) {
			this.session.setAttribute(SESSION_PREVIEW_LAYOUT_NO_NAME,
					previewLayoutNo);
		} else {
			previewLayoutNo = (Integer) this.session
					.getAttribute(SESSION_PREVIEW_LAYOUT_NO_NAME);
		}
		if (previewLayoutTmpDir != null) {
			this.session.setAttribute(SESSION_PREVIEW_LAYOUT_TMP_DIR_NAME,
					previewLayoutTmpDir);
		} else {
			previewLayoutTmpDir = (String) this.session
					.getAttribute(SESSION_PREVIEW_LAYOUT_TMP_DIR_NAME);
		}
		if (previewLayoutCssFile != null) {
			this.session.setAttribute(SESSION_PREVIEW_LAYOUT_CSS_FILE_NAME,
					previewLayoutCssFile);
		} else {
			previewLayoutCssFile = (String) this.session
					.getAttribute(SESSION_PREVIEW_LAYOUT_CSS_FILE_NAME);
		}
		if (previewLayoutUserCssFlg != null) {
			this.session.setAttribute(SESSION_PREVIEW_LAYOUT_USER_CSS_FLG_NAME,
					previewLayoutUserCssFlg);
		} else {
			previewLayoutUserCssFlg = (Boolean) this.session
					.getAttribute(SESSION_PREVIEW_LAYOUT_USER_CSS_FLG_NAME);
		}
		if (previewImageTmpDir != null) {
			this.session.setAttribute(SESSION_PREVIEW_IMAGE_TMP_DIR_NAME,
					previewImageTmpDir);
		} else {
			previewImageTmpDir = (String) this.session
					.getAttribute(SESSION_PREVIEW_IMAGE_TMP_DIR_NAME);
		}
		// this.session.setAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER_LOGINED,
		// true);
	}

	/**
	 * @return ecKokyakuLoginDto
	 */
	public EcKokyakuLoginDto getEcKokyakuLoginDto() {
		return ecKokyakuLoginDto;
	}

	/**
	 * @param ecKokyakuLoginDto
	 *            セットする ecKokyakuLoginDto
	 */
	public void setEcKokyakuLoginDto(EcKokyakuLoginDto ecKokyakuLoginDto) {
		this.ecKokyakuLoginDto = ecKokyakuLoginDto;
	}

	/**
	 * ロゴ画像の有無
	 *
	 * @return
	 */
	public boolean isUpedEcpLogoFileImage() {

		if (GrStr.isBlank(ecpLogoFileImage)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * ロゴ画像のURL
	 *
	 * @return
	 */
	public String getecpLogoFileImageSrc() {

		return ecpLogoFileImage;
	}

	/**
	 * ロゴ画像の代替文字
	 *
	 * @return
	 */
	public String getecpLogoFileImageAlt() {

		return officeName;
	}

	/**
	 * メイン画像の有無
	 *
	 * @return
	 */
	public boolean isUpedEcpMainimgFile() {

		if (GrStr.isBlank(ecpMainimgFileImage)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * メイン画像のURL
	 *
	 * @return
	 */
	public String getecpMainimgFileImageSrc() {

		return ecpMainimgFileImage;
	}

	/**
	 * 商品ノーイメージ画像のURL
	 *
	 * @return
	 */
	public String getecpNoimageFileImageSrc() {

		return ecpNoimageFileImage;
	}

	/**
	 * 商品ノーイメージ（サムネイル）画像のURL
	 *
	 * @return
	 */
	public String getecpNoimageSFileImageSrc() {

		return ecpNoimageSFileImage;
	}

	/**
	 * 店舗の識別子
	 *
	 * @return
	 */
	public String getCompanyOfficeKey() {

		return eCompanyCd + "-" + eOfficeCd;
	}

	/**
	 * ログアウト Layoutから移植
	 *
	 * @return
	 */
	public Class doLogout() throws IOException {

		// ログアウト処理
		this.session.setAttribute(HmConst.LOGOUT_STATUS_EC, true);
		this.logoutStatus = true;
		clearKokyakuLoginDto();

		// カゴを初期化
		this.session.setAttribute(
				SESSION_BASKET_LIST + this.getCompanyOfficeKey(), null);
		//購入商品をDBから削除
		hmmeCommonLogic.delGooodsFromSessionDBCartBySession(eCompanyCd, eOfficeCd, session.getId());

		this.session.setAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER_LOGINED,
				true);

		hmmeCommonLogic.clearEcSessionManagementFromCookie(this);

		return Hmme00000Page.class;
	}

	/**
	 * Sessinの顧客ログイン情報をクリア Layoutから移植
	 */
	@RemoveSession(name = "ecKokyakuLoginDto")
	public void clearKokyakuLoginDto() {
		this.ecKokyakuLoginDto = null;
	}

	/**
	 * スタイルシートファイル Layoutから移植
	 *
	 * @return
	 * @throws IOException
	 */
	public String getmasterCssHref() throws IOException {

		// プレビュー時
		if (this.previewLayoutFlg) {
			// バックエンドでcssファイルをアップロードされたが、まだ登録されていない
			if (!GrStr.isBlank(this.previewLayoutTmpDir)) {

				return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY)
						+ HmConst.EC_SITE_DIR + "/temp/"
						+ this.previewLayoutTmpDir + "/ec_site_layout/"
						+ this.previewLayoutNo + "/"
						+ this.previewLayoutCssFile;

			} else {

				// cssファイルをアップロードされ、登録済み
				if (this.previewLayoutUserCssFlg) {

					return this.hmProp
							.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY)
							+ HmConst.COMPANY_FOLDER_NAME
							+ "/"
							+ this.eCompanyCd
							+ "/"
							+ HmConst.EC_SITE_DIR
							+ "/"
							+ this.eOfficeCd
							+ "/"
							+ "ec_site_layout/"
							+ this.previewLayoutNo
							+ "/"
							+ this.previewLayoutCssFile;

				} else {
					// cssファイルはアップロードされていない

					return "../../../css/hmme/ec_site_layout/"
							+ this.previewLayoutNo + "/"
							+ this.previewLayoutCssFile;
				}
			}

		} else {

			if (this.ecpLayoutNo != null) {

				// ユーザが登録したcssファイルが有る
				if (this.layoutUserCssFile != null) {
					return this.hmProp
							.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY)
							+ HmConst.COMPANY_FOLDER_NAME
							+ "/"
							+ this.eCompanyCd
							+ "/"
							+ HmConst.EC_SITE_DIR
							+ "/"
							+ this.eOfficeCd
							+ "/"
							+ "ec_site_layout/"
							+ this.ecpLayoutNo + "/" + this.layoutUserCssFile;
				} else {
					return "../../../css/hmme/ec_site_layout/"
							+ this.ecpLayoutNo + "/master.css";
				}
			} else {

				return "../../../css/hmme/ec_site_layout/1/master.css";
			}
		}
	}

	/**
	 * 商品サムネイル画像
	 *
	 * @param page
	 * @param thumbnailImageUrl
	 * @return
	 */
	protected String getGoodsThumbnailImageSrc(HmmePage page,
			String thumbnailImageUrl) {

		// 商品画像有り
		if (!GrStr.isBlank(thumbnailImageUrl)) {
			return thumbnailImageUrl;
		} else {
			// プレビュー時
			if (this.previewLayoutFlg) {

				// ユーザ画像有り
				if (!GrStr.isBlank(ecpNoimageSFileImage)) {

					return ecpNoimageSFileImage;

					// ユーザ画像無し
				} else {

					return "../../../img/hmme/ec_site_layout/"
							+ previewLayoutNo + "/"
							+ HmConst.EC_GOODS_NO_IMAGE_THUMBNAIL;

				}
			} else {

				// 登録されたノーイメージ画像
				if (!GrStr.isBlank(ecpNoimageSFileImage)) {
					return ecpNoimageSFileImage;
				} else {

					if (ecpLayoutNo != null) {
						return "../../../img/hmme/ec_site_layout/"
								+ ecpLayoutNo + "/"
								+ HmConst.EC_GOODS_NO_IMAGE_THUMBNAIL;
					} else {
						return "../../../img/hmme/ec_site_layout/1/"
								+ HmConst.EC_GOODS_NO_IMAGE_THUMBNAIL;
					}
				}
			}
		}
	}

	/**
	 * HMML用のレイアウトHTML指定
	 *
	 * @return String
	 */
	public String getLayout() {

		// 会社コード、オフィスコードをセッションから取得
		getCompanyParamFromSession();

		// レイアウト番号が無ければ取得（SubapplicationScopeにしてもgetLayoutでは取れない）
		if (this.ecpLayoutNo == null) {
			this.ecpLayoutNo = (Integer) this.session
					.getAttribute(SESSION_ECP_LAYOUT_NO_NAME);
		}

		return null;
	}

	/**
	 * レイアウトテンプレート1
	 *
	 * @return
	 */
	public boolean isLayoutTemplate1() {

		return isLayoutTemplate(1);
	}

	/**
	 * レイアウトテンプレート2
	 *
	 * @return
	 */
	public boolean isLayoutTemplate2() {

		return isLayoutTemplate(2);
	}

	/**
	 * レイアウトテンプレート3
	 *
	 * @return
	 */
	public boolean isLayoutTemplate3() {

		return isLayoutTemplate(3);
	}

	/**
	 * レイアウトテンプレート
	 *
	 * @return
	 */
	private boolean isLayoutTemplate(int templateNo) {

		// プレビュー
		if (this.previewLayoutFlg != null && this.previewLayoutFlg) {

			if (this.previewLayoutNo.equals(templateNo)) {
				return true;
			} else {
				return false;
			}
		} else {

			if (this.ecpLayoutNo == null) {
				return false;
			}
			if (this.ecpLayoutNo.equals(templateNo)) {
				return true;
			} else {
				return false;
			}
		}
	}

	/**
	 * 買い物を続けるボタン処理
	 *
	 * @return
	 */
	public Class<? extends HmmePage> doHmme00101() throws IOException {

		// 全ての商品
		this.allGoodsGroup = true;

		return Hmme00101Page.class;
	}

	/**
	 * ログイン Layoutから移植
	 *
	 * @return
	 */
	public Class doLogin() throws IOException {
		this.session.setAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER_LOGINED,
				true);
		return Hmme00000Page.class;
	}

	/**
	 * 共通ヘッダフリースペースの有無
	 * @return
	 */
	public boolean isEcpCommonHeaderFreeSpaceNotNull() {
		if (GrStr.isBlank(ecpCommonHeaderFreeSpace)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 共通フッタフリースペースの有無
	 * @return
	 */
	public boolean isEcpCommonFooterFreeSpaceNotNull() {
		if (GrStr.isBlank(ecpCommonFooterFreeSpace)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 共通サイドフリースペースの有無
	 * @return
	 */
	public boolean isEcpCommonSidebarFreeSpaceNotNull() {
		if (GrStr.isBlank(ecpCommonSidebarFreeSpace)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * トップヘッダフリースペースの有無
	 * @return
	 */
	public boolean isEcpTopHeaderFreeSpaceNotNull() {
		if (GrStr.isBlank(ecpTopHeaderFreeSpace)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * トップフッタフリーペースの有無
	 * @return
	 */
	public boolean isEcpTopFooterFreeSpaceNotNull() {
		if (GrStr.isBlank(ecpTopFooterFreeSpace)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * セッションからログイン状態を取得し返す
	 * @return ログイン状態(true＝ログイン中)
	 */
	public boolean isEcLogined() {
		Boolean logined = (Boolean) session.getAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER_LOGINED);
    	return logined == null ? false : logined;
	}

	/**
	 * URLにパラメータを追加
	 */
	protected void addUrlParam() {

		String reqURL = request.getRequestURL().toString();
		String paramCd = this.request.getQueryString();
		List<String> paramList = new ArrayList<String>();
		boolean redirectFlag = false;

		if (paramCd != null) {
			// パラメータを分ける
			String[] paramArr = paramCd.split("&");
			for (String param : paramArr) {
				paramList.add(param);
			}
		}

		if (paramCd != null && paramCd.indexOf(SESSION_OFFICE_CD_NAME) == -1) {
			paramList.add(0, SESSION_OFFICE_CD_NAME + "=" + this.eOfficeCd.toString());
			redirectFlag = true;
		}

		if (paramCd != null && paramCd.indexOf(SESSION_COMPANY_CD_NAME) == -1) {
			paramList.add(0, SESSION_COMPANY_CD_NAME + "=" + this.eCompanyCd.toString());
			redirectFlag = true;
		}

		for (int i = 0; i < paramList.size(); i++) {
			String param = paramList.get(i);
			reqURL += (i == 0 ? "?" : "&") + param;
		}

		if (exception == null && redirectFlag) {
			try {
				response.sendRedirect(reqURL);
				this.facesContext.responseComplete();
			} catch (IOException e) {
				// TODO 自動生成された catch ブロック
				e.printStackTrace();
			}
		}
	}
}
