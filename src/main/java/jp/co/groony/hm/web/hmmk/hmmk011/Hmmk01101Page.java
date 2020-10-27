/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk011;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 *
 * Mobile Live Members パスワード送信画面 ページクラス
 *
 * @author kakuta
 *
 */
public class Hmmk01101Page extends HmmkPage {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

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

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01101Logic hmmk01101Logic;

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

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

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

		CompanyDto companyDto = this.hmmk01101Logic.selectCompany(this.sessionCompanyCd);

		//会員向け会社名設定
		this.kaiinSyamei = companyDto.getCoKaiinSyaMei();

		if( this.kaiinSyamei == null ) {
			this.titleValue = "会員ﾍﾟｰｼﾞ";
		} else {
			this.titleValue = this.kaiinSyamei + "　会員ﾍﾟｰｼﾞ";
		}

		// 顧客に対応する店舗情報を取得する
		OfficeDto officeDto = this.hmmk01101Logic.getKokyakuOfficeDto(this.sessionCompanyCd, this.sessionKokyakuCd);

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

		this.kaiinSyaLogoImagePath = this.getCompanyLogoImagePath(companyDto);

		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像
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
	 * 会社のロゴ画像表示可否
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
		return !GrStr.isBlank(this.kaiinSyaLogoImagePath);
	}

	/**
	 * 店名表示可否
	 * @return
	 */
	public boolean isOfNameNotBlank(){
		return !GrStr.isBlank(this.ofName);
	}
}
