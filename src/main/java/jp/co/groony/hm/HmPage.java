/**
 *
 */
package jp.co.groony.hm;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.seasar.teeda.core.context.servlet.ServletFacesContextImpl;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.FacesMessageHelper;
import org.seasar.teeda.extension.util.LabelHelper;

import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.HmPageMoveLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrStr;

/**
 * ページクラスのシステム階層スーパークラス
 * @author T.Anzawa
 *
 */
public abstract class HmPage {


	/**
	 * 前画面ID
	 */
	public String previousViewId;
	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public transient HmProp hmProp;
	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;
	/**
	 * ラベルヘルパー
	 */
	public transient LabelHelper labelHelper;
	/**
	 * バリデーション違反を検出した場合に メッセージを設定するためのヘルパー
	 */
	public transient FacesMessageHelper facesMessageHelper;
	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(HmPage.class);

/*----------------------------------------------*/
/* ページ遷移関連メンバ	ここから				*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト
	 */
	@PageScope
	public List<PageMoveDto> pageItems;
	/**
	 * ページ番号リスト インデックス
	 */
	@PageScope
	public int pageIndex;
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public int page;
	/**
	 * ページ番号リスト項目（現在表示中のページかどうかのフラグ）
	 */
	@PageScope
	public boolean nowPageFlg;
	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public boolean clkLastFlg;
	/**
	 * 最終ページ番号
	 */
	@PageScope
	public int lastPageNum;
	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public boolean clkPrevFlg;
	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public boolean clkNextFlg;
	/**
	 * 前へブロッククリックフラグ
	 */
	@PageScope
	public boolean clkPrevBlockFlg;
	/**
	 * 次へブロッククリックフラグ
	 */
	@PageScope
	public boolean clkNextBlockFlg;
	/**
	 * 前へ表示用フラグ
	 */
	@PageScope
	public boolean dspPrevFlg;
	/**
	 * 次へ表示用フラグ
	 */
	@PageScope
	public boolean dspNextFlg;
	/**
	 * 前ページブロックへ表示用フラグ
	 */
	@PageScope
	public boolean dspPrevBlockFlg;
	/**
	 * 次ページブロックへ表示用フラグ
	 */
	@PageScope
	public boolean dspNextBlockFlg;
	/**
	 * データ全件数
	 */
	@PageScope
	public int allDataCnt;
	/**
	 * ページ内の表示開始データカウント
	 */
	@PageScope
	public int dispCntFrom;
	/**
	 * ページ内の表示終了データ番カウント
	 */
	@PageScope
	public int dispCntTo;
	/**
	 * 1ページブロックのページ数
	 */
	@PageScope
	public int pageBlockLimit;

	/**
	 * メール
	 */
	@SubapplicationScope
	public String icoAccount;
	/**
	 * 本
	 */
	@SubapplicationScope
	public String icoFolder;
	/**
	 * mail to
	 */
	@SubapplicationScope
	public String icoNewMail;
	/**
	 * ひらめき
	 */
	@SubapplicationScope
	public String icoSituation;
	/**
	 * 目
	 */
	@SubapplicationScope
	public String icoComment;
	/**
	 * クリップ
	 */
	@SubapplicationScope
	public String icoClip;
	/**
	 * リサイクル
	 */
	@SubapplicationScope
	public String icoReceive;
	/**
	 * 0
	 */
	@SubapplicationScope
	public String ico00;
	/**
	 * 1
	 */
	@SubapplicationScope
	public String ico01;
	/**
	 * 2
	 */
	@SubapplicationScope
	public String ico02;
	/**
	 * 3
	 */
	@SubapplicationScope
	public String ico03;
	/**
	 * 4
	 */
	@SubapplicationScope
	public String ico04;
	/**
	 * 5
	 */
	@SubapplicationScope
	public String ico05;
	/**
	 * 6
	 */
	@SubapplicationScope
	public String ico06;
	/**
	 * 7
	 */
	@SubapplicationScope
	public String ico07;
	/**
	 * 8
	 */
	@SubapplicationScope
	public String ico08;
	/**
	 * 9
	 */
	@SubapplicationScope
	public String ico09;
	/**
	 * アスタリスク
	 */
	@SubapplicationScope
	public String icoAsterisk;
	/**
	 * シャープ
	 */
	@SubapplicationScope
	public String icoSharp;
	/**
	 * メモ
	 */
	@SubapplicationScope
	public String icoMemo;
	/**
	 * Good
	 */
	@SubapplicationScope
	public String icoGood;
	/**
	 * ルンルン
	 */
	@SubapplicationScope
	public String icoRun2;
	/**
	 * うれしい顔
	 */
	@SubapplicationScope
	public String icoUrec;
	/**
	 * エクスクラメーション
	 */
	@SubapplicationScope
	public String icoExclamation;

/*----------------------------------------------*/
/* ページ遷移関連メンバ	ここまで				*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* CTI着信関連メンバ							*/
/*----------------------------------------------*/

	/**
	 * 着信顧客番号
	 */
	@SubapplicationScope
	public String ctiKokyakuCd;

	/**
	 * 着信電話番号
	 */
	@SubapplicationScope
	public String ctiTelNo;

/*----------------------------------------------*/
/* CTI着信関連メンバ	ここまで				*/
/*----------------------------------------------*/

	/**
	 * コンストラクタ
	 */
	public HmPage() {
		super();

		//システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();

	}

	/**
	 * ページ遷移表示情報の設定
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * ※データ全件数（this.allDataCnt）を設定後にコールすること
	 */
	protected void setPageMoveInfo(final boolean initPageFlg){

		//１ページのデータ件数設定
		int pageLimit;
		if(GrStr.isBlank(this.getPageLimit())){
			//初期値を設定
			pageLimit = this.getIniPageLimit();
			this.setPageLimit(Integer.toString(pageLimit));
		}else{
			//画面入力値を設定
			pageLimit = Integer.parseInt(this.getPageLimit());
		}

		//１ページブロックのページ数設定
		final int pageBlockLimit = this.getPageBlockLimit();

		//ページ遷移ロジックの生成
		HmPageMoveLogic hmPageMoveLogic = new HmPageMoveLogic(pageLimit, pageBlockLimit);

		//現ページ番号の計算・設定
		this.setPageNum(hmPageMoveLogic.calPageNum(this, initPageFlg));

		//該当ページのページ遷移表示情報の作成
		hmPageMoveLogic.makePageMoveInfo(this.getPageNum(), this.allDataCnt);

		//ページ遷移表示情報の取得・設定
		this.pageItems = hmPageMoveLogic.getPageList();				//ページ番号リスト
		this.lastPageNum = hmPageMoveLogic.getLastPageNum();		//最終ページ番号
		this.dspPrevFlg = hmPageMoveLogic.isDspPrevFlg();			//前へ表示用フラグ
		this.dspNextFlg = hmPageMoveLogic.isDspNextFlg();			//次へ表示用フラグ
		this.dspPrevBlockFlg = hmPageMoveLogic.isDspPrevBlockFlg();	//前ページブロックへ表示用フラグ
		this.dspNextBlockFlg = hmPageMoveLogic.isDspNextBlockFlg();	//次ページブロックへ表示用フラグ
		this.dispCntFrom = hmPageMoveLogic.getDispCntFrom();		//ページ内の表示開始データカウント
		this.dispCntTo = hmPageMoveLogic.getDispCntTo();			//ページ内の表示終了データカウント
		this.pageBlockLimit = hmPageMoveLogic.getPageBlockLimit();	//1ページブロックのページ数

		//フラグ系メンバ変数を明示的にクリア
		this.page = 0;					//ページ番号クリック
		this.clkLastFlg = false;		//最終ページクリック
		this.clkPrevFlg = false;		//前へクリック
		this.clkNextFlg = false;		//次へクリック
		this.clkPrevBlockFlg = false;	//前のブロッククリック
		this.clkNextBlockFlg = false;	//次のブロッククリック

		if (this.dispCntFrom >  this.dispCntTo) {
			// ページ遷移情報を設定
			this.setPageMoveInfo(true);
		}
	}

	/**
	 * Exception
	 */
	public Exception exception;
	/**
	 * FacesContext
	 */
	public FacesContext facesContext;
	/**
	 * 画面初期表示時、不要なメッセージを消去する
	 *
	 */
	protected void clearMessages() {

		try {
			if( null != exception ) {
				if( "[ETDA0027]JSP例外が発生しました。理由はjavax.servlet.jsp.JspException".equals( exception.getMessage() ) ) {

					ServletFacesContextImpl context = (ServletFacesContextImpl)facesContext;

					Field f = context.getClass().getDeclaredField( "messages" );
					f.setAccessible( true );
					List messages = (List)f.get( context );
					messages.clear();

					Field declaredField = context.getClass().getDeclaredField( "messageClientIds" );
					declaredField.setAccessible( true );
					List messageClientIds = (List)declaredField.get( context );
					messageClientIds.clear();
				}
			}
		} catch( Exception e ) {

		}
	}

	/**
	 * 各ブラウザに適したエンコード方式で文字列を返す。
	 * @author ootsubo
	 * @param str
	 * @return
	 */
	protected String getEncodedStringByBrowser( final String str ) {

		if( true == GrStr.isBlank( str ) ) {
			return "";
		}

		try {

			// IE
			if( 0 <= this.getUserAgent( true ).toLowerCase().indexOf( "msie" ) ) {
				return URLEncoder.encode( str, "utf-8" );
			// Firefox
			} else if( 0 <= this.getUserAgent( true ).toLowerCase().indexOf( "firefox" ) ) {
				return new String(str.getBytes("Windows-31J"), "ISO-8859-1");
			// safari
			} else if( 0 <= this.getUserAgent( true ).toLowerCase().indexOf( "safari" )
					&& 0 > this.getUserAgent( true ).toLowerCase().indexOf( "chrome" ) ) {
				return new String(str.getBytes("utf-8"), "ISO-8859-1");
			// chrome
			} else if( 0 <= this.getUserAgent( true ).toLowerCase().indexOf( "chrome" ) ) {
				return new String(str.getBytes("Windows-31J"), "ISO-8859-1");
			// ETC
			} else {
//				return str;
				return new String(str.getBytes("Windows-31J"), "ISO-8859-1");
			}
		} catch( UnsupportedEncodingException e ) {
			return str;
		}
	}

	/**
	 * 絵文字コード
	 * @throws IOException
	 */
	public void createIco(final HttpServletRequest request) throws IOException{
		// ユーザエージェント
		String agent = request.getHeader("user-agent");
		// docomo
		if( agent.matches( ".*DoCoMo.*" ) ){

			this.icoAccount	= "&#xE6D3;";
			this.icoFolder	= "&#xE683;";
			this.icoNewMail	= "<font color='#2752c0'>&#xE6CF;</font>";
			this.icoSituation = "&#xE6FB;";
			this.icoComment	= "&#xE691;";
			this.icoClip = "&#xE730;";
			this.icoReceive	="&#xE735;";
			this.ico00 = "<font color='#333333'>&#xE6EB;</font>";
			this.ico01 = "<font color='#333333'>&#xE6E2;</font>";
			this.ico02 = "<font color='#333333'>&#xE6E3;</font>";
			this.ico03 = "<font color='#333333'>&#xE6E4;</font>";
			this.ico04 = "<font color='#333333'>&#xE6E5;</font>";
			this.ico05 = "<font color='#333333'>&#xE6E6;</font>";
			this.ico06 = "<font color='#333333'>&#xE6E7;</font>";
			this.ico07 = "<font color='#333333'>&#xE6E8;</font>";
			this.ico08 = "<font color='#333333'>&#xE6E9;</font>";
			this.ico09 = "<font color='#333333'>&#xE6EA;</font>";
			this.icoAsterisk = "<font color='#333333'>[*]</font>";
			this.icoSharp = "<font color='#333333'>[#]</font>";
			this.icoMemo = "<font color='#333333'>&#xE689;</font>";
			this.icoGood = "<font color='#5c5c5c'>&#xE6F5;</font>";
			this.icoRun2 = "<font color='#5c5c5c'>&#xE6F6;</font>";
			this.icoUrec = "<font color='#5c5c5c'>&#xE6F0;</font>";
			this.icoExclamation = "&#xE702;";

		}
		// au
		else if( agent.matches( ".*KDDI.*|.*UP\\.Browser.*" ) ){

			this.icoAccount	= "<img localsrc='129'/>";
			this.icoFolder	= "<img localsrc='79'/>";
			this.icoNewMail	= "<img localsrc='151'/>";
			this.icoSituation = "<img localsrc='2'/>";
			this.icoComment	= "<img localsrc='86'/>";
			this.icoClip = "<img localsrc='143'/>";
			this.icoReceive	= "<img localsrc='154'/>";
			this.ico00 = "<img localsrc='325'/>";
			this.ico01 = "<img localsrc='180'/>";
			this.ico02 = "<img localsrc='181'/>";
			this.ico03 = "<img localsrc='182'/>";
			this.ico04 = "<img localsrc='183'/>";
			this.ico05 = "<img localsrc='184'/>";
			this.ico06 = "<img localsrc='185'/>";
			this.ico07 = "<img localsrc='186'/>";
			this.ico08 = "<img localsrc='187'/>";
			this.ico09 = "<img localsrc='188'/>";
			this.icoAsterisk = "[*]";
			this.icoSharp = "[#]";
			this.icoMemo = "<img localsrc='103'/>";
			this.icoGood = "<img localsrc='319' />";
			this.icoRun2 = "<img localsrc='343' />";
			this.icoUrec = "<img localsrc='68' />";
			this.icoExclamation = "<img localsrc='2' />";

		}
		// j-phone・vodafone・softbank
		else if( agent.matches( ".*J-PHONE.*|.*SoftBank.*|.*Vodafone.*" ) ){

			this.icoAccount	= "&#xE03F;";
			this.icoFolder	= "&#xE11E;";
			this.icoNewMail	= "&#xE102;";
			this.icoSituation = "&#xE021;";
			this.icoComment	= "&#xE057;";
			this.icoClip = "&#xE112;";
			this.icoReceive	="&#xE101;";
			this.ico00 = "&#xE225;";
			this.ico01 = "&#xE21C;";
			this.ico02 = "&#xE21D;";
			this.ico03 = "&#xE21E;";
			this.ico04 = "&#xE21F;";
			this.ico05 = "&#xE220;";
			this.ico06 = "&#xE221;";
			this.ico07 = "&#xE222;";
			this.ico08 = "&#xE223;";
			this.ico09 = "&#xE224;";
			this.icoAsterisk = "[*]";
			this.icoSharp = "[#]";
			this.icoMemo = "&#xE301;";
			this.icoGood = "&#xE00E;";
			this.icoRun2 = "&#xE326;";
			this.icoUrec = "&#xE056;";
			this.icoExclamation = "&#xE021;";

		} else {
			this.icoGood = "<img src='" + this.hmCommonLogic.getImageUrl() + "mobile/icoCooponPC01.png' border='0' />";
			this.icoRun2 = "<img src='" + this.hmCommonLogic.getImageUrl() + "mobile/icoCooponPC02.png' border='0' />";
			this.icoUrec = "<img src='" + this.hmCommonLogic.getImageUrl() + "mobile/icoCooponPC03.png' border='0' />";

		}

	}

	/**
	 * ダウンロードするファイルのstreamをnewする。
	 * @param path
	 * @param fileName
	 * @throws FileNotFoundException
	 */
	protected void makeDlFileStream( final String path, final String fileName )
	throws FileNotFoundException, UnsupportedEncodingException {

		File fileToDownload = new File( path + File.separator + fileName );
		new FileInputStream( fileToDownload );
	}

	/**
	 * ユーザエージェントを返す
	 * @return
	 */
	protected String getUserAgent( final boolean allLength ){
		//子クラスで実装
		return null;
	}

	/**
	 * 現ページ番号設定
	 * ※画面子クラスで実装する
	 */
	public void setPageNum(int pageNum){
		//画面子クラスで実装
	}
	/**
	 * 現ページ番号取得
	 * ※画面子クラスで実装する
	 */
	public int getPageNum(){
		//画面子クラスで実装
		return 0;
	}

	/**
	 * １ページブロックのページ数取得
	 * ※サブシステム子クラス or 画面子クラスで実装する
	 */
	protected int getPageBlockLimit(){
		//サブシステム子クラス or 画面子クラスで実装する
		return 0;
	}
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※サブシステム子クラス or 画面子クラスで実装する
	 */
	protected int getIniPageLimit(){
		//サブシステム子クラス or 画面子クラスで実装する
		return 0;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	public String getPageLimit() {
		//画面子クラスで実装
		return null;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	public void setPageLimit(String pageLimit) {
		//画面子クラスで実装
	}


	/**
	 * 一覧表示するデータの有無
	 * @return
	 */
	public boolean isEmptyList() {

		if( 0 < this.allDataCnt ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 一覧表示するデータの有無（否）
	 * @return
	 */
	public boolean isNotEmptyList() {

		if( 0 < this.allDataCnt ) {
			return true;
		} else {
			return false;
		}
	}

	public enum ShowType {
		NONDISP("nondisp", "表示しない"),
		CHECKBOX("listbox", "リストボックスで表示"),
		RADIOBOX("radio", "ラジオボタンで表示"),
		;
		private String value;
		private String label;

		private ShowType(String value, String  label) {
			this.value = value;
			this.label = label;
		}
		public static List<FormListDto> getListBox() {
			ArrayList<FormListDto> list = new ArrayList<FormListDto>();
			for(ShowType m : values()) {
				list.add(new FormListDto(m.label, m.value));
			}
			return list;
		}
		public static ShowType getShowType(String value) {
			if(value == null) return NONDISP;
			for(ShowType m : values()) {
				if(value.equals(m.value)) return m;
			}
			return NONDISP;
		}
	}

	/**
	 * Androidか判別
	 * @return
	 */
	public boolean isAndroid(){

		String userAgent = this.getUserAgent(true);

		if(GrStr.isBlank(userAgent))return false;

		if(userAgent.indexOf("Android") > 0){
			return true;
		}else{
			return false;
		}

	}

	/**
	 * iPhoneか判別
	 *
	 * @return
	 */
	public boolean isiPhone() {
		String userAgent = this.getUserAgent(true);

		if (GrStr.isBlank(userAgent)) {
			return false;
		}

		if (userAgent.indexOf("iPhone") > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * iPadか判別
	 * 非推奨互換性のため残す
	 * @return
	 */
	@Deprecated
	public boolean isiPad() {
		return this.isMacOriPad();
	}

	/**
	 * MacまたはiPadか判別
	 * @return
	 */
	public boolean isMacOriPad() {

		String userAgent = this.getUserAgent(true);

		if (GrStr.isBlank(userAgent)) {
			return false;
		}

		if (userAgent.indexOf("iPad") > 0) {
			return true;
		} else if(userAgent.indexOf("Macintosh") > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * WEBアプリケーションルート(https)除外文字列を取得
	 *
	 * @return WEBアプリケーションルート(https)除外文字列
	 * @throws IOException
	 */
	public String getHmWebappRootPropkeyHttpsIgnore() throws IOException {

		String hmWebappRootPropkeyHttpsIgnore = null;
		try {
			hmWebappRootPropkeyHttpsIgnore = System.getenv(HmConst.HM_HTTPS_IGNORE);
			HmPage.clog.info("hmWebappRootPropkeyHttpsIgnore(環境変数)=" + hmWebappRootPropkeyHttpsIgnore);

			if (hmWebappRootPropkeyHttpsIgnore == null || hmWebappRootPropkeyHttpsIgnore.isEmpty()) {
				hmWebappRootPropkeyHttpsIgnore = hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY_HTTPS_IGNORE);
				HmPage.clog.info("hmWebappRootPropkeyHttpsIgnore(プロパティ)=" + hmWebappRootPropkeyHttpsIgnore);
			}
		} catch (Exception ex) {
			HmPage.clog.error("getHmWebappRootPropkeyHttpsIgnoreでException発生", ex);
		}
		return hmWebappRootPropkeyHttpsIgnore;
	}

	/**
	 * PostgreSQLのメジャーバージョンを返す
	 *
	 * @param hmProp
	 * @return
	 */
	public int getPostgreSqlVersion(HmProp hmProp) {
		try {
			String resultString = hmProp.rPropStr(HmConst.DB_VERSION);
			if (resultString == null) {
				return 8;
			} else {
				return Integer.parseInt(resultString);
			}
		} catch (Exception e) {
			return 0;
		}
	}

	/**
	 * データベースのバージョンが9未満(8.x)であるかを判断 [事実上8.xの場合のみtrue]
	 *
	 * @return
	 */
	public boolean isDbVerUnder9() {
		int resultVar = this.getPostgreSqlVersion(new HmProp());
		if (resultVar < 8) {
			HmPage.clog.info("isDbVerUnder9()で異常値発生[" + resultVar + "]");
			return false;
		} else {
			if (resultVar < 9) {
				return true;
			}
		}
		return false;
	}
}
