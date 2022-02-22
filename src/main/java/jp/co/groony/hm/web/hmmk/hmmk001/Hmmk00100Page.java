/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk001;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.framework.aop.annotation.RemoveSession;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.core.context.servlet.ServletFacesContextImpl;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.exception.DoubleSubmittedException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.KyaMobileInfoDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.HmMobileLogic;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrStr;

/**
 * モバイル-　ログイン画面　ページ
 *
 *
 * @author fukuie
 *
 */
public class Hmmk00100Page extends HmmkPage {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmmk00100Page.class);

	/**
	 *
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 客のパスワード
	 */
	//@Required(target="doLogin")
	@PageScope
	public String kyaPass;

	/**
	 * URLが正しいか判断するフラグ
	 */
	@PageScope
	public boolean checkUrlFlg;

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/


	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * 会員向け会社名
	 */
	@PageScope
	public String kaiinSyamei;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;


	/**
	 * 会社のロゴ画像のパス
	 */
	public String kaiinSyaLogoImagePath;

	/**
	 * 店舗ロゴ画像のパス
	 */
	public String ofLogoImagePath;

	/**
	 * 店舗ロゴ画像 表示有無
	 */
	public boolean displayOfLogoImage;


	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * メッセージID
	 */
	@PageScope
	public String msgId;

	/**
	 * 簡単ログインフラグ
	 */
	public boolean sLoginFlag = false;

	/**
	 * メンテナンスメッセージ
	 */
	@PageScope
	public String maintenanceMsg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00100Logic hmmk00100Logic;

	/**
	 * 携帯用ロジック
	 */
	public transient HmMobileLogic hmMobileLogic;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		if (this.isUrlRedirect()) {
			this.checkUrlFlg = true;
			this.replaceUrlRedirect();

			return null;
		}

		// 会社コードセット
		if(this.sessionCompanyCd == null){

			KokyakuLoginDto kokyaDto = (KokyakuLoginDto)this.session.getAttribute(HmConst.HMMK_LOGIN_USER_SESSION_KEY);

			if(kokyaDto==null){
				this.checkUrlFlg = true;
				FacesMessageUtil.addInfoMessage("Eapp4001");
				return null;
			}

			Integer companyCd= kokyaDto.getCompanyCd();
			Integer kokyakuCd= kokyaDto.getKokyakuCd();

			this.sessionCompanyCd = companyCd;
			this.sessionKokyakuCd = kokyakuCd;
		}

		//ライブメンバーズアクセスログ登録
		try {
			this.hmmk00100Logic.insLmAccessLog(this.sessionCompanyCd, 2, request, this.getUserAgent(true));
		} catch (Exception e) {
			clog.warn("ライブメンバーズアクセスログ登録失敗", e);
		}

        //会員ランク 機能有なら携帯版は無効
        if (this.isCustomizeMemberRank()) {
			this.checkUrlFlg = true;
			FacesMessageUtil.addInfoMessage("Eapp4004");
			return null;
        }

		if (this.sLoginFlag) return this.doSimpleLogin();

		if(null != this.exception){
			this.clearKyaLoginUserDto();
		}

		// メンテナンスメッセージ取得
		String mntMsgDispFlg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMAINTENANCEMESSAGE_DISP_FLG);
		if (HmConst.PARAM_ON.equals(mntMsgDispFlg)) {
			this.maintenanceMsg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMK00100_MAINTENANCEMESSAGE);
		}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		this.sLoginFlag = false;

		if( null != this.exception ) {

			String errorMsgId = "Eapp0001";

			if( true == "画面権限がありません。".equals( this.exception.getMessage() ) ) {
				errorMsgId = "Eapp0034";
			} else if( true == NullPointerException.class.equals( this.exception.getClass() )
					|| ( null != this.exception.getCause()
							&& true == "java.lang.NullPointerException".equals( this.exception.getCause().toString() ) ) ) {
				errorMsgId = "Eapp0033";
				//			} else if( true == HmmkSessionTimeoutException.class.equals( this.exception.getClass() ) ) {
			} else if( null == this.kokyakuLoginDto || null == this.kokyakuLoginDto.getKokyakuCd() ) {
				errorMsgId = "Eapp0031";
			} else if( true == DoubleSubmittedException.class.equals( this.exception.getClass() ) ) {
				errorMsgId = "Eapp0036";
			}

			this.msgId = errorMsgId;
			//this.clearMessages();
			//FacesMessageUtil.addInfoMessage( errorMsgId );
		}

		if(!this.checkUrlFlg){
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
			if(paramCd == null || paramCd.indexOf("sessionCompanyCd=") == -1){
				paramList.add("sessionCompanyCd=" + this.sessionCompanyCd.toString());
				redirectFlag = true;
			}
			if(paramCd == null || paramCd.indexOf("sessionKokyakuCd=") == -1){
				paramList.add("sessionKokyakuCd=" + this.sessionKokyakuCd.toString());
				redirectFlag = true;
			}
			if(redirectFlag && !GrStr.isBlank(this.msgId)){
				paramList.add("msgId=" + this.msgId);
			}
			if(redirectFlag){
				for (int i = 0; i < paramList.size(); i++) {
					reqURL += ( (i == 0) ? "?" : "&" ) + paramList.get(i);
				}
			}

			if(redirectFlag){
				try {
					response.sendRedirect(reqURL);
					this.facesContext.responseComplete();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}else{
				//リダイレクトしない時、メッセージIDと前画面が設定されていたら、メッセージを表示する
				if(!GrStr.isBlank(this.msgId)){
					this.clearMessages();
					FacesMessageUtil.addInfoMessage(this.msgId);
					this.msgId = null;
				}
			}
		}

		CompanyDto companyDto = this.hmmk00100Logic.selectCompany(this.sessionCompanyCd);

		//会員向け会社名設定
		this.kaiinSyamei = companyDto.getCoKaiinSyaMei();

		//会員向け会社ロゴの取得
		this.kaiinSyaLogoImagePath = this.getCompanyLogoImagePath(companyDto);


		// 顧客に対応する店舗情報を取得する
		OfficeDto officeDto = this.hmmk00100Logic.getKokyakuOfficeDto(this.sessionCompanyCd, this.sessionKokyakuCd);

		// 店舗情報の取得
		if( officeDto != null ) {
			ofName = officeDto.getOfName();
		}

//		//OMGカスタマイズ
//		if(this.isCustomizeOMG()){
			this.ofLogoImagePath = this.getOfficeLogoImagePath(officeDto);
			if(null != this.ofLogoImagePath){
				this.displayOfLogoImage = true;
			}else{
				this.displayOfLogoImage = false;
			}
//		}

		if( this.kaiinSyamei == null ) {
			this.titleValue = "会員ﾍﾟｰｼﾞ";
		} else {
			this.titleValue = this.kaiinSyamei + "　会員ﾍﾟｰｼﾞ";
		}

		return null;
	}

	/**
	 * ログイン処理
	 * @return
	 * @throws IOException
	 */
	public Class doLogin() throws IOException {

		if(GrStr.isBlank(this.kyaPass)){
			this.msgId = "Wapp4012";
			return null;
		}

		KokyakuLoginDto koDto = null;

		//ログイン処理　※ログイン不可の場合、SRuntimeExceptionをスローしてきます。
		try{
			koDto = this.hmmk00100Logic.loginProc(this.sessionCompanyCd, this.sessionKokyakuCd, this.kyaPass);
		}catch(SRuntimeException e){
			this.msgId = e.getMessageCode();
			//FacesMessageUtil.addInfoMessage(e.getMessageCode());
			return null;
		}

		//顧客ログイン情報をセッションスコープのメンバに設定
		this.kokyakuLoginDto.setKokyakuCd(koDto.getKokyakuCd());
		this.kokyakuLoginDto.setCompanyCd(koDto.getCompanyCd());
		//		this.kokyakuLoginDto.setKyaKbn(koDto.getKyaKbn());
		//		this.kokyakuLoginDto.setKyaTantouCd(koDto.getKyaTantouCd());
		this.kokyakuLoginDto.setKyaName(koDto.getKyaName());
		//		this.kokyakuLoginDto.setKyaFurigana(koDto.getKyaFurigana());
		//		this.kokyakuLoginDto.setKyaKeisyo(koDto.getKyaKeisyo());
		//		this.kokyakuLoginDto.setKyaSex(koDto.getKyaSex());
		//		this.kokyakuLoginDto.setKyaPostNo1(koDto.getKyaPostNo1());
		//		this.kokyakuLoginDto.setKyaAddCd(koDto.getKyaAddCd());
		//		this.kokyakuLoginDto.setKyaAddress1(koDto.getKyaAddress1());
		//		this.kokyakuLoginDto.setKyaAddress2(koDto.getKyaAddress2());
		//		this.kokyakuLoginDto.setKyaTel1(koDto.getKyaTel1());
		//		this.kokyakuLoginDto.setKyaMTel1(koDto.getKyaMTel1());
		//		this.kokyakuLoginDto.setKyaFax1(koDto.getKyaFax1());
		//		this.kokyakuLoginDto.setKyaHpUrl(koDto.getKyaHpUrl());
		this.kokyakuLoginDto.setKyaMailAddress(koDto.getKyaMailAddress());
		this.kokyakuLoginDto.setKyaKaiinNo(koDto.getKyaKaiinNo());
		this.kokyakuLoginDto.setKyaPublicKaiinNo(koDto.getKyaPublicKaiinNo());

		this.kokyakuLoginDto.setKyaPoint(koDto.getKyaPoint());
		this.kokyakuLoginDto.setKyaLastPurchaseDate(koDto.getKyaLastPurchaseDate());

		this.kokyakuLoginDto.setKyaPass(koDto.getKyaPass());
		this.kokyakuLoginDto.setKyaMyTenpo(koDto.getKyaMyTenpo());

		this.kokyakuLoginDto.setKyaKaiinFirstLoginFlg(koDto.isKyaKaiinFirstLoginFlg());

		// sessionにセット
		this.session.setAttribute(HmConst.HMMK_LOGIN_USER_SESSION_KEY, this.kokyakuLoginDto);

		this.loginFlg = true;
		this.session.setAttribute( HmConst.LOGOUT_STATUS, false );

		if (request.getRequestURL().indexOf(this.getHmWebappRootPropkeyHttpsIgnore()) == -1) {
			// リダイレクトすると「prerenderメソッド」の「URL適正チェック」でエラーになります。
			// 「URL適正チェック」をスルーする為に「checkUrlFlg」を「ture」にする。
			this.checkUrlFlg = true;
			response.sendRedirect(this.hmCommonLogic.getViewUrl() + HmConst.HMMK00101_URL + this.getUrlParam());
			facesContext.renderResponse();
			return null;
		} else {
			return Hmmk00101Page.class;
		}

	}


	/**
	 * 簡単ログイン
	 * @author shimajiri
	 * @return
	 * @throws IOException
	 */
	public Class doSimpleLogin() throws IOException{
		// 端末NO取得
		String mobileNo = this.hmMobileLogic.getMobileSerialNo(this.request);

		//取れなかった時メッセージを表示する
		if(mobileNo == null){
			this.msgId = this.hmMobileLogic.getMobileSerialNoErrorMessage(this.request);
			//FacesMessageUtil.addInfoMessage(this.hmMobileLogic.getMobileSerialNoErrorMessage(this.request));
			return null;
		}

		// 端末NOで簡単ログイン設定の検索
		KyaMobileInfoDto dto =
			this.hmmk00100Logic.getKyaMobileInfoDto(this.sessionCompanyCd, this.sessionKokyakuCd);

		// 簡単ログイン設定がされているとき
		if(dto != null && mobileNo.equals(dto.getKmiMobileNo())){
			// 販促ユーザ情報
			//ログインIDでユーザ取得
			KokyakuLoginDto koDto = this.hmmk00100Logic.kokyakuLoginDao.selectByCoKyaNo(this.sessionCompanyCd, this.sessionKokyakuCd);
			//顧客ログイン情報をセッションスコープのメンバに設定
			this.kokyakuLoginDto.setKokyakuCd(koDto.getKokyakuCd());
			this.kokyakuLoginDto.setCompanyCd(koDto.getCompanyCd());
			//			this.kokyakuLoginDto.setKyaKbn(koDto.getKyaKbn());
			//			this.kokyakuLoginDto.setKyaTantouCd(koDto.getKyaTantouCd());
			this.kokyakuLoginDto.setKyaName(koDto.getKyaName());
			//			this.kokyakuLoginDto.setKyaFurigana(koDto.getKyaFurigana());
			//			this.kokyakuLoginDto.setKyaKeisyo(koDto.getKyaKeisyo());
			//			this.kokyakuLoginDto.setKyaSex(koDto.getKyaSex());
			//			this.kokyakuLoginDto.setKyaPostNo1(koDto.getKyaPostNo1());
			//			this.kokyakuLoginDto.setKyaAddCd(koDto.getKyaAddCd());
			//			this.kokyakuLoginDto.setKyaAddress1(koDto.getKyaAddress1());
			//			this.kokyakuLoginDto.setKyaAddress2(koDto.getKyaAddress2());
			//			this.kokyakuLoginDto.setKyaTel1(koDto.getKyaTel1());
			//			this.kokyakuLoginDto.setKyaMTel1(koDto.getKyaMTel1());
			//			this.kokyakuLoginDto.setKyaFax1(koDto.getKyaFax1());
			//			this.kokyakuLoginDto.setKyaHpUrl(koDto.getKyaHpUrl());
			this.kokyakuLoginDto.setKyaMailAddress(koDto.getKyaMailAddress());
			this.kokyakuLoginDto.setKyaKaiinNo(koDto.getKyaKaiinNo());
			this.kokyakuLoginDto.setKyaPublicKaiinNo(koDto.getKyaPublicKaiinNo());

			this.kokyakuLoginDto.setKyaPoint(koDto.getKyaPoint());
			this.kokyakuLoginDto.setKyaLastPurchaseDate(koDto.getKyaLastPurchaseDate());

			this.kokyakuLoginDto.setKyaPass(koDto.getKyaPass());
			this.kokyakuLoginDto.setKyaMyTenpo(koDto.getKyaMyTenpo());

			this.kokyakuLoginDto.setKyaKaiinFirstLoginFlg(koDto.isKyaKaiinFirstLoginFlg());

			// sessionにセット
			this.session.setAttribute(HmConst.HMMK_LOGIN_USER_SESSION_KEY, this.kokyakuLoginDto);

			this.loginFlg = true;
			this.session.setAttribute( HmConst.LOGOUT_STATUS, false );

			if (request.getRequestURL().indexOf(this.getHmWebappRootPropkeyHttpsIgnore()) == -1) {
				// リダイレクトすると「prerenderメソッド」の「URL適正チェック」でエラーになります。
				// 「URL適正チェック」をスルーする為に「checkUrlFlg」を「ture」にする。
				this.checkUrlFlg = true;
				response.sendRedirect(this.hmCommonLogic.getViewUrl() + HmConst.HMMK00101_URL + this.getUrlParam());
				facesContext.renderResponse();
				return null;
			} else {
				return Hmmk00101Page.class;
			}
		}
		//携帯電話が変更されている時
		else if(dto != null && !mobileNo.equals(dto.getKmiMobileNo())){
			//ログイン不可
			this.msgId = "Wapp4011";
			return null;
		}
		// 簡単ログイン設定がされていないとき
		else{
			//ログイン不可
			this.msgId = "Wapp0013";
			//FacesMessageUtil.addInfoMessage("Wapp0013");
			return null;
		}
	}

	/**
	 * セッションにあるユーザ情報を削除
	 */
	@RemoveSession(name={"HMMK_LOGIN_USER_SESSION_KEY"})
	public void clearKyaLoginUserDto() {

		this.kokyakuLoginDto = null;
		this.session.setAttribute( HmConst.LOGOUT_STATUS, true );

	}
	/**
	 * 各画面でエラー発生後にログイン画面に自動遷移する際、
	 * エラーの内容に関わらず、メッセージ文言を統一して出力する。
	 *
	 */
	protected void clearMessages() {

		try {

			ServletFacesContextImpl context = (ServletFacesContextImpl)this.facesContext;

			Field f = context.getClass().getDeclaredField( "messages" );
			f.setAccessible( true );
			List messages = (List)f.get( context );
			messages.clear();

			Field declaredField = context.getClass().getDeclaredField( "messageClientIds" );
			declaredField.setAccessible( true );
			List messageClientIds = (List)declaredField.get( context );
			messageClientIds.clear();
		} catch( Exception e ) {

		}
	}

//	public Class doTekitou() {
//		return null;
//	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * ロゴ画像
	 * @return
	 */
	public String getkaiinSyaLogoImageSrc()throws IOException{
		String tmpStr = this.kaiinSyaLogoImagePath;
//		if(this.isCustomizeOMG()){
			if(this.displayOfLogoImage)
			// 店舗ロゴが設定されていれば店舗ロゴ表示
			tmpStr = this.ofLogoImagePath;
//		}
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk009/hmmk00900.html?dataPath=" + tmpStr + "&newwindow=true";

	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * ロゴ画像表示可否
	 * @return
	 */
	public boolean isKaiinSyaLogoImageDisp(){
//		//OMGカスタマイズ
//		if(this.isCustomizeOMG()){
			boolean ret = !GrStr.isBlank(this.ofLogoImagePath);
			if(ret){
				return ret;
			}
			// 店舗ロゴが設定されていなけらば会社ロゴ表示
//		}
		return !GrStr.isBlank(this.kaiinSyaLogoImagePath);//
	}

	/**
	 * 店名表示可否
	 * @return
	 */
	public boolean isOfNameNotBlank(){
		return !GrStr.isBlank(this.ofName);
	}

}
