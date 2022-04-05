package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.text.ParseException;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuSelfRegistrationSettingDto;

/**
 * セルフ属性登録必須設定
 * @author shirokawa
 */
public class Hmma090K1Page extends Hmma090Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 名前（名）必須
	 */
	@PageScope
	public boolean ksrsKyaNameMeiRequired;
	/**
	 * 性別必須
	 */
	@PageScope
	public boolean ksrsKyaSexRequired;
	/**
	 * 生年月日必須
	 */
	@PageScope
	public boolean ksrsKyaBirthdayRequired;
	/**
	 * 郵便番号必須
	 */
	@PageScope
	public boolean ksrsKyaPostNo1Required;
	/**
	 * 都道府県必須
	 */
	@PageScope
	public boolean ksrsKyaAddCdRequired;
	/**
	 * 市・区必須
	 */
	@PageScope
	public boolean ksrsKyaAddress1Required;
	/**
	 * 番地必須
	 */
	@PageScope
	public boolean ksrsKyaAddress2Required;
	/**
	 * アパート・マンション必須
	 */
	@PageScope
	public boolean ksrsKyaAddress3Required;
	/**
	 * 電話番号必須
	 */
	@PageScope
	public boolean ksrsKyaTel1Required;
	/**
	 * 携帯番号必須
	 */
	@PageScope
	public boolean ksrsKyaMTel1Required;
	/**
	 * 来店動機表示
	 */
	@PageScope
	public boolean ksrsKyaDoukiVisibled;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客セルフ属性登録設定DTO
	 */
	public KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 一括設定フラグ
	 */
	@PageScope
	public boolean allConfigurationFlag;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer selectOffice;

	/**
	 * インサートフラグ
	 */
	@PageScope
	public boolean insertFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090K1";

	/**
	 * 画面ロジック
	 */
	public transient Hmma090K1Logic hmma090K1Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090K1Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma090K1Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//一括設定フラグ設定（selectOfficeがnullのとき一括設定）
		this.allConfigurationFlag = this.selectOffice == null;

		//店舗名（一括設定じゃないとき設定）
		if(!this.allConfigurationFlag){
			this.officeName = this.hmma090K1Logic.officeDao.selectById(this.selectOffice).getOfName();
		}

		//セルフ属性登録必須設定を取得して画面項目に設定する
		this.setkokyakuSelfRegistrationSetting();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws ParseException{
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();

		return null;

	}

	/**
	 * セルフ属性登録必須設定を取得して画面項目に設定する
	 */
	private void setkokyakuSelfRegistrationSetting(){

		if(this.allConfigurationFlag){
			this.kokyakuSelfRegistrationSettingDto = null;
		}else{
			this.kokyakuSelfRegistrationSettingDto = this.hmma090K1Logic.getKokyakuSelfRegistrationSetting(this.getHansokuUserDto().getCompanyCd(), this.selectOffice); 
		}

		if(this.kokyakuSelfRegistrationSettingDto == null){
			this.ksrsKyaNameMeiRequired = false;
			this.ksrsKyaSexRequired = false;
			this.ksrsKyaBirthdayRequired = false;
			this.ksrsKyaPostNo1Required = false;
			this.ksrsKyaAddCdRequired = false;
			this.ksrsKyaAddress1Required = false;
			this.ksrsKyaAddress2Required = false;
			this.ksrsKyaAddress3Required = false;
			this.ksrsKyaTel1Required = false;
			this.ksrsKyaMTel1Required = false;
			this.ksrsKyaDoukiVisibled = false;
			this.insertFlag = true;
		}else{
			this.ksrsKyaNameMeiRequired = this.kokyakuSelfRegistrationSettingDto.isKsrsKyaNameMeiRequired();
			this.ksrsKyaSexRequired = this.kokyakuSelfRegistrationSettingDto.isKsrsKyaSexRequired();
			this.ksrsKyaBirthdayRequired = this.kokyakuSelfRegistrationSettingDto.isKsrsKyaBirthdayRequired();
			this.ksrsKyaPostNo1Required = this.kokyakuSelfRegistrationSettingDto.isKsrsKyaPostNo1Required();
			this.ksrsKyaAddCdRequired = this.kokyakuSelfRegistrationSettingDto.isKsrsKyaAddCdRequired();
			this.ksrsKyaAddress1Required = this.kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress1Required();
			this.ksrsKyaAddress2Required = this.kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress2Required();
			this.ksrsKyaAddress3Required = this.kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress3Required();
			this.ksrsKyaTel1Required = this.kokyakuSelfRegistrationSettingDto.isKsrsKyaTel1Required();
			this.ksrsKyaMTel1Required = this.kokyakuSelfRegistrationSettingDto.isKsrsKyaMTel1Required();
			this.ksrsKyaDoukiVisibled = this.kokyakuSelfRegistrationSettingDto.isKsrsKyaDoukiVisibled();
			this.insertFlag = false;
		}

	}

	/**
	 * 設定反映ボタン
	 * @return
	 * @throws IOException
	 */
	public Class<?> doSetting() throws IOException{

		if(this.allConfigurationFlag){
			this.hmma090K1Logic.allConfigurationKokyakuSelfRegistrationSetting(this);
		}else{
			if(this.insertFlag){
				this.hmma090K1Logic.insertKokyakuSelfRegistrationSetting(this);
			}else{
				this.hmma090K1Logic.updateKokyakuSelfRegistrationSetting(this);
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1977");
		return null;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}



/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

}
