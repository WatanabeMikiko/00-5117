/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk000;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KaiinMailRegisterDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * モバイル－会員情報入力　ページ
 *
 *
 * @author fukuie
 *
 */
public class Hmmk00000Page extends HmmkPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * オフィスコード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 端末番号
	 */
	@PageScope
	public String termId;

	/**
	 * 会計番号
	 */
	@PageScope
	public Integer salesNo;

	/**
	 * 顧客　姓
	 */
	@PageScope
	@Required(target="doNext")
	@Length(maximum=50, target="doNext")
	public String kyaNameSei;

	/**
	 * 顧客　名
	 */
	@PageScope
	@Required(target="doNext")
	@Length(maximum=50, target="doNext")
	public String kyaNameMei;

	/**
	 * 顧客フリガナ
	 */
	@PageScope
	@Required(target="doNext")
	@Length(maximum=200, target="doNext")
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doNext")
	public String kyaFurigana;

	/**
	 * 客のパスワード
	 */
	@PageScope
	@Required(target="doNext")
	@Length(maximum=30, target="doNext")
	@RegularExpression( messageId="Eapp0006",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doNext")
	public String kyaPass;

	/**
	 * 店名
	 */
	@SubapplicationScope
	public String kaiinSyamei;

	/**
	 * 会社のロゴ画像のパス
	 */
	@SubapplicationScope
	public String kaiinSyaLogoImagePath;

	/**
	 * URLが正しいか判断するフラグ
	 */
	@PageScope
	public boolean checkUrlFlg;

	/**
	 * 登録したことがあるかどうか
	 */
	@PageScope
	public boolean checkInsFlg;

	/**
	 * 会社コード（暗号化）
	 */
	@PageScope
	public String p1;

	/**
	 * オフィスコード（暗号化）
	 */
	@PageScope
	public String p2;

	/**
	 * 端末番号（暗号化）
	 */
	@PageScope
	public String p3;

	/**
	 * 会計番号（暗号化）
	 */
	@PageScope
	public String p4;

	/**
	 * 会員メール登録番号
	 */
	@SubapplicationScope
	public Integer kaiinMailRegisterNo;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00000Logic hmmk00000Logic;

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmmk00000Page.class);

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		if (this.isUrlRedirect()) {
			this.replaceUrlRedirect();
			return null;
		}

		try{
			clog.info( "[hmmk00000Page]暗号パラメータ(p1)：" + this.p1);
			//暗号化対応
			String strCode[] = this.hmmk00000Logic.decrypt(this.p1).split("-");
			this.companyCd = Integer.valueOf(strCode[0]);
			this.officeCd = Integer.valueOf(strCode[1]);
			this.termId = strCode[2];
			this.salesNo = Integer.valueOf(strCode[3]);
			clog.info( "[hmmk00000Page]復号会社コード：" + this.companyCd + "　復号オフィスコード：" + this.officeCd + "　復号端末ID：" + this.termId + "　復号会計番号：" + this.salesNo);
		}catch(Exception e2){
			clog.warn( "[hmmk00000Page]復号化処理失敗　暗号パラメータ(p1)：" + this.p1);
			this.checkUrlFlg=true;
			FacesMessageUtil.addInfoMessage("Eapp4001");
			return null;
		}

		if(this.salesNo != null){
			int pointAddCnt = this.hmmk00000Logic.getPointAddCnt(this.companyCd, this.officeCd, this.termId, this.salesNo);
			if(pointAddCnt > 0){
				this.checkInsFlg=true;
				FacesMessageUtil.addInfoMessage("Eapp4002");
				return null;
			}
		}

		if(this.companyCd==null || this.officeCd==null || this.termId==null){
			this.checkUrlFlg=true;
			FacesMessageUtil.addInfoMessage("Eapp4001");
			return null;
		}

		//会員向け会社名設定
		CompanyDto companyDto = this.hmmk00000Logic.selectCompany(this.companyCd);
		this.kaiinSyamei = companyDto.getCoKaiinSyaMei();
		this.kaiinSyaLogoImagePath = this.getCompanyLogoImagePath(companyDto);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender()throws IOException{
		return null;
	}

	/**
	 * 次へボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kaiinMailRegisterNo,kaiinSyamei,kaiinSyaLogoImagePath")
	public Class doNext(){

		KaiinMailRegisterDto kmrDto = new KaiinMailRegisterDto();

		kmrDto.setKaiinMailRegisterKbn(HmConst.KAIIN_MAIL_REGISTER_KBN_NEW);
		kmrDto.setKyaMailAddress(null);
		kmrDto.setCompanyCd(this.companyCd);
		kmrDto.setOfficeCd(this.officeCd);
		kmrDto.setSalTermId(this.termId);
		kmrDto.setSalesNo(this.salesNo);
		kmrDto.setKyaNameSei(this.kyaNameSei);
		kmrDto.setKyaNameMei(this.kyaNameMei);
		kmrDto.setKyaFurigana(this.kyaFurigana);
		kmrDto.setKyaPass(this.kyaPass);
		kmrDto.setKyaKaiinNo(null);
		kmrDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
		kmrDto.setRegDate(GrDate.getSysTimestamp());
		kmrDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		kmrDto.setTimestamp(GrDate.getSysTimestamp());

		this.hmmk00000Logic.insertKaiinMailRegister(kmrDto);

		this.kaiinMailRegisterNo = this.hmmk00000Logic.getCurrvalKaiinMailRegisterNo();

		return Hmmk00001Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像
	 * @return
	 */
	public String getkaiinSyaLogoImageSrc()throws IOException{
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk009/hmmk00900.html?dataPath=" + this.kaiinSyaLogoImagePath + "&newwindow=true";
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像表示可否
	 * @return
	 */
	public boolean isKaiinSyaLogoImageDisp(){
		return !GrStr.isBlank(this.kaiinSyaLogoImagePath);
	}

}
