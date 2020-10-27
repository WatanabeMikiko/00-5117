/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk008;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KaiinMailRegisterDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * モバイル－既存会員用会員情報入力　ページ
 * @author shirokawa
 *
 */
public class Hmmk00801Page extends HmmkPage {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
	/**
	 * 顧客　姓
	 */
	@PageScope
	@Required(target="doNext")
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doNext")
	public String kyaNameSei;
	
	/**
	 * 顧客　名
	 */
	@PageScope
	@Required(target="doNext")
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doNext")
	public String kyaNameMei;
	
	/**
	 * 顧客フリガナ
	 */
	@PageScope
	@Required(target="doNext")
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
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	
	/**
	 * 会員向け会社名
	 */
	@SubapplicationScope
	public String kaiinSyamei;
	
	/**
	 * 会社のロゴ画像のパス
	 */
	@SubapplicationScope
	public String kaiinSyaLogoImagePath;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	
	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;
	
	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;
	
	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kyaKaiinNo;
	
	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String kyaPublicKaiinNo;
	
	/**
	 * 顧客DtoList（hiddenに保存する用）
	 */
	@PageScope
	public List<KokyakuDto> kokyakuList;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
	/**
	 * 会員メール登録番号
	 */
	@SubapplicationScope
	public Integer kaiinMailRegisterNo;
	
	/**
	 * 前画面からの引き継ぎ項目が正しいか判断するフラグ
	 */
	@SubapplicationScope
	public boolean checkTakeOverFlg;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00801Logic hmmk00801Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 初期処理
	 * @return
	 * @throws Exception
	 */
	public Class initialize()throws IOException{

		if (this.isUrlRedirect()) {
			this.replaceUrlRedirect();
			return null;
		}

		//引き継ぎ項目チェック
		if(this.companyCd == null || this.kyaKaiinNo == null){
			this.checkTakeOverFlg = true;
			FacesMessageUtil.addInfoMessage("Eapp4084");
			return null;
		}
		
		//会員向け会社名設定
		CompanyDto companyDto = this.hmmk00801Logic.selectCompany(this.companyCd);
		this.kaiinSyamei = companyDto.getCoKaiinSyaMei();
		this.kaiinSyaLogoImagePath = this.getCompanyLogoImagePath(companyDto);
		
		//顧客取得
		KokyakuDto kokyakuDto = this.hmmk00801Logic.selectKokyakuByKaiinNo(this.companyCd,this.kyaKaiinNo);
		
		//パスワード入力済みチェック
		if(!(kokyakuDto.getKyaPass() == null || "".equals(kokyakuDto.getKyaPass()))){
			//パスワード登録済み
			this.checkTakeOverFlg = true;
			FacesMessageUtil.addInfoMessage("Eapp4084");
			return null;
		}
		
		//画面保持用リスト
		this.kokyakuList = new ArrayList<KokyakuDto>();
		this.kokyakuList.add(kokyakuDto);
		
		//顧客Dtoから画面情報へ展開
		this.kyaPublicKaiinNo = kokyakuDto.getKyaPublicKaiinNo();
		this.kyaNameSei = kokyakuDto.getKyaNameSei();
		this.kyaNameMei = kokyakuDto.getKyaNameMei();
		this.kyaFurigana = kokyakuDto.getKyaFurigana();
		this.kyaPass = kokyakuDto.getKyaPass();
		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender(){
		return null;
	}
	
	/**
	 * 次へボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kaiinMailRegisterNo,kaiinSyamei,kaiinSyaLogoImagePath")
	public Class doNext(){
		
		KaiinMailRegisterDto kmrDto = new KaiinMailRegisterDto();
		
		kmrDto.setKaiinMailRegisterKbn(HmConst.KAIIN_MAIL_REGISTER_KBN_EXISTING);
		kmrDto.setKyaMailAddress(null);
		kmrDto.setCompanyCd(this.companyCd);
		kmrDto.setOfficeCd(this.officeCd);
		kmrDto.setSalTermId(null);
		kmrDto.setSalesNo(null);
		kmrDto.setKyaNameSei(this.kyaNameSei);
		kmrDto.setKyaNameMei(this.kyaNameMei);
		kmrDto.setKyaFurigana(this.kyaFurigana);
		kmrDto.setKyaPass(this.kyaPass);
		kmrDto.setKyaKaiinNo(this.kyaKaiinNo);
		kmrDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
		kmrDto.setRegDate(GrDate.getSysTimestamp());
		kmrDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		kmrDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmk00801Logic.insertKaiinMailRegister(kmrDto);
		
		this.kaiinMailRegisterNo = this.hmmk00801Logic.getCurrvalKaiinMailRegisterNo();
		
		return Hmmk00802Page.class;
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
