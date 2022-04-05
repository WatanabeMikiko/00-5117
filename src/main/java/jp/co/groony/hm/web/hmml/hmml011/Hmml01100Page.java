package jp.co.groony.hm.web.hmml.hmml011;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.util.GrStr;

/**
 * セルフ属性登録 LiveMembers登録選択
 * @author shirokawa
 */
public class Hmml01100Page extends Hmml011Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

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
	 * 会社コード（パラメータ）
	 */
	@PageScope
	public Integer companyCd;
	/**
	 * 顧客コード（パラメータ）
	 */
	@PageScope
	public Integer kokyakuCd;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmml01100Logic hmml01100Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize() {

		if(this.companyCd != null && this.officeCd != null && this.kokyakuCd != null){
			this.kokyakuDto = this.hmml01100Logic.getKokyaku(this.companyCd, this.kokyakuCd);
			this.kokyakuSelfRegistrationSettingDto = this.hmml01100Logic.getKokyakuSelfRegistrationSetting(this.kokyakuDto.getCompanyCd(), this.officeCd);
			//LiveMembers登録済みの場合、セルフ属性登録しない
			if(!GrStr.isBlank(this.kokyakuDto.getKyaPass())){
				this.kokyakuDto = null;
				return null;
			}
			this.ksrsKyaDoukiVisibledFlag = kokyakuSelfRegistrationSettingDto.isKsrsKyaDoukiVisibled();
			this.kaiinRecruitFlag = this.hmml01100Logic.isKaiinRecruit(this.companyCd, this.officeCd);
			if(!this.kaiinRecruitFlag)return this.doRegistration();
		}

		return null;
	}

	public Class<?> prerender() {

		if(!this.isKokyaku()){
			throw new SRuntimeException("Eapp5001");
		}

		return null;
	}

	/**
	 * 会員登録へ
	 * @return
	 */
	public Class<?> doRegistration(){
		this.liveMembersFlag = false;
		if(!GrStr.isBlank(this.kokyakuDto.getKyaPass())){
			this.kokyakuDto.setKyaPass(null);
		}
		this.doConfirmFlag = !this.liveMembersFlag && !this.ksrsKyaDoukiVisibledFlag;
		return Hmml01101Page.class;
	}

	/**
	 * Live Members・会員登録へ
	 * @return
	 */
	public Class<?> doRegistrationLiveMembers(){
		this.liveMembersFlag = true;
		this.doConfirmFlag = !this.liveMembersFlag && !this.ksrsKyaDoukiVisibledFlag;
		return Hmml01101Page.class;
	}
}
