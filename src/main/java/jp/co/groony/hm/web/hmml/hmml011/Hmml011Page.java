package jp.co.groony.hm.web.hmml.hmml011;

import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.InterviewSheetAnswerDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuSelfRegistrationSettingDto;
import jp.co.groony.hm.web.hmml.HmmlPage;

/**
 * セルフ属性登録 スーパークラス
 * @author shirokawa
 */
public class Hmml011Page extends HmmlPage {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 編集する顧客データ
	 */
	@SubapplicationScope
	public KokyakuDto kokyakuDto;

	/**
	 * 顧客セルフ属性登録設定
	 */
	@SubapplicationScope
	public KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto;

	/**
	 * 顧客セルフ属性登録設定
	 */
	@SubapplicationScope
	public List<InterviewSheetAnswerDto> interviewSheetAnswerDtoItems = new ArrayList<InterviewSheetAnswerDto>();

	/**
	 * LiveMembers登録フラグ
	 */
	@SubapplicationScope
	public boolean liveMembersFlag;
	
	/**
	 * LiveMembers登録フラグ
	 */
	@SubapplicationScope
	public boolean ksrsKyaDoukiVisibledFlag;

	/**
	 * Confirm button display flag
	 */
	@SubapplicationScope
	public boolean doConfirmFlag;
	
	/**
	 * 会員募集設定フラグ
	 */
	@SubapplicationScope
	public boolean kaiinRecruitFlag;

	/**
	 * Already registered
	 */
	@SubapplicationScope
	public boolean registeredFlag;

	/**
	 * Back to first page of questions
	 */
	@SubapplicationScope
	public boolean goBackToFirstPage = true;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 顧客データが存在するか？
	 * @return
	 */
	public boolean isKokyaku(){
		if(this.kokyakuDto != null){
			if(this.kokyakuDto.getCompanyCd() != null && this.kokyakuDto.getKokyakuCd() != null){
				return true;
			}else{
				return false;
			}
		}else{
			return false;
		}
	}

	/**
	 * 名前（名）必須
	 * @return
	 */
	public boolean isKsrsKyaNameMeiRequired(){
		if(this.kokyakuSelfRegistrationSettingDto == null)return false;
		else return this.kokyakuSelfRegistrationSettingDto.isKsrsKyaNameMeiRequired();
	}

	/**
	 * 性別必須
	 */
	public boolean isKsrsKyaSexRequired(){
		if(this.kokyakuSelfRegistrationSettingDto == null)return false;
		else return this.kokyakuSelfRegistrationSettingDto.isKsrsKyaSexRequired();
	}

	/**
	 * 生年月日必須
	 */
	public boolean isKsrsKyaBirthdayRequired(){
		if(this.kokyakuSelfRegistrationSettingDto == null)return false;
		else return this.kokyakuSelfRegistrationSettingDto.isKsrsKyaBirthdayRequired();
	}

	/**
	 * 郵便番号必須
	 */
	public boolean isKsrsKyaPostNo1Required(){
		if(this.kokyakuSelfRegistrationSettingDto == null)return false;
		else return this.kokyakuSelfRegistrationSettingDto.isKsrsKyaPostNo1Required();
	}

	/**
	 * 都道府県必須
	 */
	public boolean isKsrsKyaAddCdRequired(){
		if(this.kokyakuSelfRegistrationSettingDto == null)return false;
		else return this.kokyakuSelfRegistrationSettingDto.isKsrsKyaAddCdRequired();
	}

	/**
	 * 市・区必須
	 */
	public boolean isKsrsKyaAddress1Required(){
		if(this.kokyakuSelfRegistrationSettingDto == null)return false;
		else return this.kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress1Required();
	}

	/**
	 * 番地必須
	 */
	public boolean isKsrsKyaAddress2Required(){
		if(this.kokyakuSelfRegistrationSettingDto == null)return false;
		else return this.kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress2Required();
	}

	/**
	 * アパート・マンション必須
	 */
	public boolean isKsrsKyaAddress3Required(){
		if(this.kokyakuSelfRegistrationSettingDto == null)return false;
		else return this.kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress3Required();
	}

	/**
	 * 電話番号必須
	 */
	public boolean isKsrsKyaTel1Required(){
		if(this.kokyakuSelfRegistrationSettingDto == null)return false;
		else return this.kokyakuSelfRegistrationSettingDto.isKsrsKyaTel1Required();
	}

	/**
	 * 携帯番号必須
	 */
	public boolean isKsrsKyaMTel1Required(){
		if(this.kokyakuSelfRegistrationSettingDto == null)return false;
		else return this.kokyakuSelfRegistrationSettingDto.isKsrsKyaMTel1Required();
	}

	/**
	 * ビューティラッシュ様カスタマイズ セルフ属性登録 LMアプリ登録QRコード表示判定
	 * @return
	 */
	public boolean isCustomizeLmAppRegQrDisp() {

		String customizeLmAppRegQrDisp =
			this.hmCommonLogic.getStrParam(this.kokyakuDto.getCompanyCd(), null, HmConst.CUSTOMIZE_LM_APP_REG_QR_DISP);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customizeLmAppRegQrDisp)) {
			return true;
		}

		return false;
	}
}
