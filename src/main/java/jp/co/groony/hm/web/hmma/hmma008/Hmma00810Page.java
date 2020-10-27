/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;

import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrStr;

/**
 * 差出人の編集（宛名面）
 *
 * @author ikemoto
 *
 */
public class Hmma00810Page extends Hmma008Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * 差出人有無
	 */
	@SubapplicationScope
	public Boolean putSashi;

	/**
	 * 差出人
	 */
	@SubapplicationScope
	public Integer pDmSender;




/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 会社名
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doSenderValue")
	public String dmsCoName;

	/**
	 * 部署
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doSenderValue")
	public String dmsBusyo;

	/**
	 * 部課名
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doSenderValue")
	public String dmsBuka;

	/**
	 * 名前
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doSenderValue")
	public String dmsName;

	/**
	 * 郵便番号
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doSenderValue")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doSenderValue")
	public String dmsPostNo1;

	/**
	 * 都道府県
	 */
	@SubapplicationScope
	public String dmsAddcd;

	/**
	 * 市・区
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doSenderValue")
	public String dmsAddress1;

	/**
	 * 番地
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doSenderValue")
	public String dmsAddress2;

	/**
	 * アパート・マンション
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doSenderValue")
	public String dmsAddress3;

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doSenderValue")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doSenderValue")
	public String dmsTel1;

	/**
	 * 差出人住所改行入力領域
	 */
	@SubapplicationScope
	public String putTextSashiAddress;

	/**
	 * 差出人住所改行入力領域
	 */
	@SubapplicationScope
	public String putTextSashi;

	/**
	 * 差出人住所変更フラグ
	 */
	@SubapplicationScope
	public boolean dmsAddressConfirmFlg;

	/**
	 * 差出人氏名変更フラグ
	 */
	@SubapplicationScope
	public boolean dmsNameConfirmFlg;

	/**
	 * プレビュー画像作成
	 */
	@SubapplicationScope
	public boolean initFlg;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 都道府県（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> dmsAddcdItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 会社名
	 */
	@PageScope
	public String dmsCoNameBack;

	/**
	 * 部署
	 */
	@PageScope
	public String dmsBusyoBack;

	/**
	 * 部課名
	 */
	@PageScope
	public String dmsBukaBack;

	/**
	 * 名前
	 */
	@PageScope
	public String dmsNameBack;

	/**
	 * 郵便番号
	 */
	@PageScope
	public String dmsPostNo1Back;

	/**
	 * 都道府県
	 */
	@PageScope
	public String dmsAddcdBack;

	/**
	 * 市・区
	 */
	@PageScope
	public String dmsAddress1Back;

	/**
	 * 番地
	 */
	@PageScope
	public String dmsAddress2Back;

	/**
	 * アパート・マンション
	 */
	@PageScope
	public String dmsAddress3Back;

	/**
	 * 電話番号
	 */
	@PageScope
	public String dmsTel1Back;

	/**
	 * 差出人住所改行入力領域(初期化用)
	 */
	@SubapplicationScope
	public String putTextSashiAddressInit;

	/**
	 * 差出人住所改行入力領域(初期化用)
	 */
	@SubapplicationScope
	public String putTextSashiInit;

	/**
	 * 差出人住所改行入力領域(戻し用)
	 */
	@SubapplicationScope
	public String putTextSashiAddressBack;

	/**
	 * 差出人住所改行入力領域(戻し用)
	 */
	@SubapplicationScope
	public String putTextSashiBack;

	/**
	 * 差出人Dto
	 */
	@SubapplicationScope
	public DmSenderDto dmSenderDto;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma00810Logic hmma00810Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma008_hmma00802";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//初期状態保持
		this.dmsCoNameBack = this.dmsCoName;
		this.dmsBusyoBack = this.dmsBusyo;
    	this.dmsBukaBack = this.dmsBuka;
    	this.dmsNameBack = this.dmsName;
    	this.dmsPostNo1Back = this.dmsPostNo1;
    	this.dmsAddcdBack = this.dmsAddcd;
    	this.dmsAddress1Back = this.dmsAddress1;
    	this.dmsAddress2Back = this.dmsAddress2;
    	this.dmsAddress3Back = this.dmsAddress3;
    	this.dmsTel1Back = this.dmsTel1;

		//都道府県リスト（プルダウン）の設定
		this.dmsAddcdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		//差出人有りかつ変更未入力の場合は登録内容を表示
		if (this.pDmSender != null && this.putSashi && GrStr.isBlank(dmsCoName) && GrStr.isBlank(dmsBusyo) &&
        	GrStr.isBlank(dmsBuka) && GrStr.isBlank(dmsName) && GrStr.isBlank(dmsPostNo1) &&
        	GrStr.isBlank(dmsAddcd) && GrStr.isBlank(dmsAddress1) && GrStr.isBlank(dmsAddress2) &&
        	GrStr.isBlank(dmsAddress3) && GrStr.isBlank(dmsTel1)) {

			DmSenderDto dmSenderDto = this.hmma00810Logic.getDmSender(this.getHansokuUserDto().getCompanyCd(), this.pDmSender);

			this.dmsCoName = dmSenderDto.getDmsCoName();
			this.dmsBusyo = dmSenderDto.getDmsBusyo();
        	this.dmsBuka = dmSenderDto.getDmsBuka();
        	this.dmsName = dmSenderDto.getDmsName();
        	this.dmsPostNo1 = dmSenderDto.getDmsPostNo1();
        	this.dmsAddcd = dmSenderDto.getDmsAddCd();
        	this.dmsAddress1 = dmSenderDto.getDmsAddress1();
        	this.dmsAddress2 = dmSenderDto.getDmsAddress2();
        	this.dmsAddress3 = dmSenderDto.getDmsAddress3();
        	this.dmsTel1 = dmSenderDto.getDmsTel1();
		}

		// 差出人住所変更フラグを初期化
		this.dmsAddressConfirmFlg = false;
		// 差出人氏名変更フラグを初期化
		this.dmsNameConfirmFlg = false;

		// 差出人住所→戻る用保持
		this.putTextSashiAddressBack = this.putTextSashiAddress;
		// 差出人氏名→戻る用保持
		this.putTextSashiBack = this.putTextSashi;

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority(PAGE_ID);

		return null;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doHmma00808() {

		this.dmsCoName = this.dmsCoNameBack;
		this.dmsBusyo = this.dmsBusyoBack;
    	this.dmsBuka = this.dmsBukaBack;
    	this.dmsName = this.dmsNameBack;
    	this.dmsPostNo1 = this.dmsPostNo1Back;
    	this.dmsAddcd = this.dmsAddcdBack;
    	this.dmsAddress1 = this.dmsAddress1Back;
    	this.dmsAddress2 = this.dmsAddress2Back;
    	this.dmsAddress3 = this.dmsAddress3Back;
    	this.dmsTel1 = this.dmsTel1Back;
    	this.putTextSashiAddress = this.putTextSashiAddressBack;
    	this.putTextSashi = this.putTextSashiBack;

		this.initFlg = false;

		return Hmma00808Page.class;
	}

	/**
	 * 変更前に戻す
	 * @return
	 */
	public Class<?> doCancel() {

		this.dmsCoName = null;
		this.dmsBusyo = null;
    	this.dmsBuka = null;
    	this.dmsName = null;
    	this.dmsPostNo1 = null;
    	this.dmsAddcd = null;
    	this.dmsAddress1 = null;
    	this.dmsAddress2 = null;
    	this.dmsAddress3 = null;
    	this.dmsTel1 = null;
    	this.putTextSashiAddress = this.putTextSashiAddressInit;
    	this.putTextSashi = this.putTextSashiInit;

		this.initFlg = false;

		return Hmma00808Page.class;
	}

	/**
	 * 変更を反映
	 * @return
	 */
	public Class<?> doSenderValue() {

		// 差出人氏名にかかわる部分が変更となった場合
		if (!GrStr.compareString(this.dmsCoName, this.dmSenderDto.getDmsCoName())
				|| !GrStr.compareString(this.dmsBusyo, this.dmSenderDto.getDmsBusyo())
				|| !GrStr.compareString(this.dmsBuka, this.dmSenderDto.getDmsBuka())
				|| !GrStr.compareString(this.dmsName, this.dmSenderDto.getDmsName())) {
			this.dmsNameConfirmFlg = true;
		}

		// 差出人住所にかかわる部分が変更となった場合
		if (!GrStr.compareString(this.dmsAddcd, this.dmSenderDto.getDmsAddCd())
				|| !GrStr.compareString(this.dmsAddress1, this.dmSenderDto.getDmsAddress1())
				|| !GrStr.compareString(this.dmsAddress2, this.dmSenderDto.getDmsAddress2())
				|| !GrStr.compareString(this.dmsAddress3, this.dmSenderDto.getDmsAddress3())
				|| !GrStr.compareString(this.dmsTel1, this.dmSenderDto.getDmsTel1())) {
			this.dmsAddressConfirmFlg = true;
		}

		this.initFlg = false;

		return Hmma00808Page.class;
	}


	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
