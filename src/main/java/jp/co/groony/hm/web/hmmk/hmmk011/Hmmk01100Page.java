/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk011;

import java.io.IOException;

import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.HmMobileLogic;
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
public class Hmmk01100Page extends HmmkPage {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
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
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk01100Logic hmmk01100Logic;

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

		CompanyDto companyDto = this.hmmk01100Logic.selectCompany(this.sessionCompanyCd);

		//会員向け会社名設定
		this.kaiinSyamei = companyDto.getCoKaiinSyaMei();

		if( this.kaiinSyamei == null ) {
			this.titleValue = "会員ﾍﾟｰｼﾞ";
		} else {
			this.titleValue = this.kaiinSyamei + "　会員ﾍﾟｰｼﾞ";
		}

		// 顧客に対応する店舗情報を取得する
		OfficeDto officeDto = this.hmmk01100Logic.getKokyakuOfficeDto(this.sessionCompanyCd, this.sessionKokyakuCd);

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

	/**
	 * 「パスワード送信結果画面」画面遷移
	 * @return
	 */
	public Class<?> doHmmk01101() {

		// メール送信
		hmmk01100Logic.sendMail(this.sessionCompanyCd, this.sessionKokyakuCd);

		return Hmmk01101Page.class;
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
