/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 会員情報 表示画面
 */
package jp.co.groony.hm.web.hmml.hmml001;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;
import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Equal;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.validator.TRequiredValidator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.converter.DateListConverter;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.KokyakuSelfRegistrationSettingDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － 会員情報 表示画面
 *
 * @author abe
 *
 */
public class Hmml00101Page extends Hmml001Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 顧客 姓
	 */
	@SubapplicationScope
	@Required(target="doHmml00102")
	@Length(maximum=50, target="doHmml00102")
	public String kyaNameSei;

	/**
	 * 顧客 名
	 */
	@SubapplicationScope
//	@Required(target="doHmml00102")
//	@Length(maximum=50, target="doHmml00102")
	public String kyaNameMei;
	/**
	 * 顧客　名必須フラグ
	 */
	@PageScope
	public boolean kyaNameMeiRequired;

	/**
	 * 顧客 フリガナ
	 */
	@SubapplicationScope
	@Required(target="doHmml00102")
	@Length(maximum=200, target="doHmml00102")
	@RegularExpression( messageId="Eapp5015",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doHmml00102")
	public String kyaFurigana;

	/**
	 * 顧客 パスワード
	 */
	@PageScope
	@Required(target="doHmml00102")
	@Length(maximum=30, target="doHmml00102")
	@RegularExpression( messageId="Eapp5016",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doHmml00102")
	public String kyaPass;

	/**
	 * 顧客 パスワード確認用
	 */
	@PageScope
	@Required(target="doHmml00102")
	@Equal(targetId = "kyaPass")
	@Length(maximum=30, target="doHmml00102")
	@RegularExpression( messageId="Eapp5017",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doHmml00102")
	public String kyaPass2;

	/**
	 * 性別
	 */
	@PageScope
//	@Required(target="doHmml00102")
	public String kyaSex;

	/**
	 * 年代
	 */
	@PageScope
	public String kyaNendai;

	/**
	 * 電話番号1
	 */
	@PageScope
//	@Length(maximum=30, target="doHmml00102")
//	@RegularExpression(messageId="Eapp5018",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doHmml00102")
	public String kyaTel1;

	/**
	 * 携帯電話番号1
	 */
	@PageScope
//	@Length(maximum=30, target="doHmml00102")
//	@RegularExpression(messageId="Eapp5024",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doHmml00102")
	public String kyaMTel1;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 性別リスト
	 */
	@PageScope
	public List<FormListDto> kyaSexItems;

	/**
	 * 年代リスト
	 */
	@PageScope
	public List<FormListDto> kyaNendaiItems;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 顧客 姓
	 */
	@PageScope
	public boolean kyaNameSeiFlag;

	/**
	 * 顧客 名
	 */
	@PageScope
	public boolean kyaNameMeiFlag;

	/**
	 * 顧客 フリガナ
	 */
	@PageScope
	public boolean kyaFuriganaFlag;

	/**
	 * 顧客 パスワード
	 */
	@PageScope
	public boolean kyaPassFlag;

	/**
	 * 顧客 確認用パスワード
	 */
	@PageScope
	public boolean kyaPass2Flag;

	/**
	 * 性別
	 */
	@PageScope
	public boolean kyaSexFlag;

	/**
	 * 年代
	 */
	@PageScope
	public boolean kyaNendaiFlag;

	/**
	 * 電話番号1
	 */
	@PageScope
	public boolean kyaTel1Flag;

	/**
	 * 携帯電話番号1
	 */
	@PageScope
	public boolean kyaMTel1Flag;

	/**
	 * 生年月日
	 */
	@PageScope
	public boolean kyaBirthdayFlag;
	/**
	 * 郵便番号
	 */
	@PageScope
	public boolean kyaPostNo1Flag;
	/**
	 * 都道府県
	 */
	@PageScope
	public boolean kyaAddCdFlag;
	/**
	 * 市・区
	 */
	@PageScope
	public boolean kyaAddress1Flag;
	/**
	 * 番地
	 */
	@PageScope
	public boolean kyaAddress2Flag;
	/**
	 * アパート・マンション
	 */
	@PageScope
	public boolean kyaAddress3Flag;

	/**
	 * 性別必須フラグ
	 */
	@PageScope
	public boolean kyaSexRequired;
	/**
	 * 生年月日 年リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayYearItems;

	/**
	 * 生年月日 月リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayMonthItems;

	/**
	 * 生年月日 日リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayDayItems;
	/**
	 * 生年月日 年
	 */
	@Required
	@PageScope
	public Integer kyaBirthdayYear;

	/**
	 * 生年月日 月
	 */
	@Required
	@PageScope
	public Integer kyaBirthdayMonth;

	/**
	 * 生年月日 日
	 */
	@Required
	@PageScope
	public Integer kyaBirthdayDay;
	/**
	 * 生年月日
	 */
	@PageScope
//	@DateTimeConverter(pattern="yyyy/MM/dd", target="doInsert")
	@DateListConverter(yearId="kyaBirthdayYear", monthId="kyaBirthdayMonth", dayId="kyaBirthdayDay", pattern="yyyy年MM月dd日", objectMessageId="Wapp5014")
	public Date kyaBirthday;
	/**
	 * 生年月日フラグ
	 */
	@PageScope
	public boolean kyaBirthdayRequired;
	/**
	 * 電話番号フラグ(電話or携帯)
	 */
	@PageScope
	public boolean kyaTelRequired;
	/**
	 * 電話番号フラグ
	 */
	@PageScope
	public boolean kyaTel1Required;
	/**
	 * 携帯電話番号フラグ
	 */
	@PageScope
	public boolean kyaMTel1Required;
	/**
	 * 郵便番号
	 */
	@PageScope
	public String kyaPostNo1;
	/**
	 * 郵便番号必須フラグ
	 */
	@PageScope
	public boolean kyaPostNo1Required;
	/**
	 * 都道府県リスト
	 */
	@PageScope
	public List<FormListDto> kyaAddCdItems;
	/**
	 * 都道府県
	 */
	@PageScope
	public String kyaAddCd;
	/**
	 * 都道府県必須フラグ
	 */
	@PageScope
	public boolean kyaAddCdRequired;
	/**
	 * 住所1(市町村)
	 */
	@PageScope
	public String kyaAddress1;
	/**
	 * 住所1(市町村)必須フラグ
	 */
	@PageScope
	public boolean kyaAddress1Required;
	/**
	 * 住所2(区番地建物)
	 */
	@PageScope
	public String kyaAddress2;
	/**
	 * 住所2(区番地建物)必須フラグ
	 */
	@PageScope
	public boolean kyaAddress2Required;
	/**
	 * 住所3(予備)
	 */
	@PageScope
	public String kyaAddress3;
	/**
	 * 住所3(予備)必須フラグ
	 */
	@PageScope
	public boolean kyaAddress3Required;

//	/**
//	 * メールアドレス区分リスト
//	 */
//	@PageScope
//	public List<FormListDto> makKbnItems;
//
//	/**
//	 * メールアドレス
//	 * バリデータはダイナミックバリデータで設定する
//	 */
//	@PageScope
//	public String kyaMailAddress;
//
//	/**
//	 * メールアドレス区分
//	 * バリデータはダイナミックバリデータで設定する
//	 */
//	@PageScope
//	@Required(target="doNext")
//	public String makKbn;

	/**
	 * 他社レセコン連携の有無
	 */
	@PageScope
	public boolean outsideRezeptLinkFlg;

	/**
	 * hmml01001スキップフラグ
	 */
	@PageScope
	public boolean hmml01001SkipFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	public transient Hmml00101Logic hmml00101Logic;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		// 担当者未定モード [パラメータ] hmml01001.skip = "on" でスキップ
		if (GrStr.compareString(this.hmCommonLogic.getStrParam(this.sCompanyCd, null, "hmml01001.skip"), HmConst.PARAM_ON)) {
			this.hmml01001SkipFlg = true;
		} else {
			this.hmml01001SkipFlg = false;
		}

		// スタイル指定
		this.hmmlDataDto.setStyleColor("signup");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示

		// 性別リストの設定
		this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		// 年代リストの設定
		this.kyaNendaiItems = this.generationLogic.getFormList(this.tempReservDto.getCompanyCd());

		// 追加情報設定
		setExtendedInfo();

        //他社レセコン連携の有無
        if (!GrStr.isBlank(this.getOutsideRezeptCd(this.tempReservDto.getCompanyCd()))) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}

	/**
	 * 追加顧客情報設定
	 */
	private void setExtendedInfo() {
		// 性別リストの設定
		this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

//		// メールアドレス区分選択肢
//		this.makKbnItems = new ArrayList<FormListDto>();
//		this.makKbnItems.add(new FormListDto("PC・スマホ", HmConst.MAK_KBN_PC));
//		this.makKbnItems.add(new FormListDto("携帯", HmConst.MAK_KBN_MB));

		// 都道府県コンボボックス設定
		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		// 生年月日処理
		this.kyaBirthdayYearItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_YEAR_CD);
		this.kyaBirthdayYearItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayMonthItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
		this.kyaBirthdayMonthItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayDayItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
		this.kyaBirthdayDayItems.add(0, new FormListDto("","0"));

		// 顧客セルフ属性登録設定取得
		KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto = this.hmml00101Logic.getKokyakuSelfRegistrationSetting(this.tempReservDto.getCompanyCd(), this.tempReservDto.getOfficeCd());
		if (null != kokyakuSelfRegistrationSettingDto) {
			this.kyaNameMeiRequired = kokyakuSelfRegistrationSettingDto.isKsrsKyaNameMeiRequired();
			this.kyaSexRequired = kokyakuSelfRegistrationSettingDto.isKsrsKyaSexRequired();
			this.kyaBirthdayRequired = kokyakuSelfRegistrationSettingDto.isKsrsKyaBirthdayRequired();
			this.kyaTel1Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaTel1Required();
			this.kyaMTel1Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaMTel1Required();
			this.kyaTelRequired = this.kyaTel1Required || this.kyaMTel1Required;
			this.kyaPostNo1Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaPostNo1Required();
			this.kyaAddCdRequired = kokyakuSelfRegistrationSettingDto.isKsrsKyaAddCdRequired();
			this.kyaAddress1Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress1Required();
			this.kyaAddress2Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress2Required();
//			this.kyaAddress3Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress3Required();
		}
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() {

		// メールアドレスの重複チェック
		if(this.hmml00101Logic.isNotUniqueMailAddress(this.tempReservDto.getCompanyCd(), this.tempReservDto.getKyaMailAddress())) {
			// メールアドレス重複エラー
			FacesMessageUtil.addErrorMessage("Eapp5011");
		}

		FacesContext context = FacesContext.getCurrentInstance();

		// 各画面項目のエラー判定
		int errorCnt = 0;
		// 顧客 姓
		this.kyaNameSeiFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaNameSei");
		if(this.kyaNameSeiFlag)
			errorCnt++;
		// 顧客 名
		this.kyaNameMeiFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaNameMei");
		if(this.kyaNameMeiFlag)
			errorCnt++;
		// 顧客 フリガナ
		this.kyaFuriganaFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaFurigana");
		if(this.kyaFuriganaFlag)
			errorCnt++;
		// 顧客 パスワード
		this.kyaPassFlag  = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaPass");
		if(this.kyaPassFlag)
			errorCnt++;
		// 顧客 確認用パスワード
		this.kyaPass2Flag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaPass2");
		if(this.kyaPass2Flag)
			errorCnt++;
		// 性別
		this.kyaSexFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaSex");
		if(this.kyaSexFlag)
			errorCnt++;
		// 年代
		this.kyaNendaiFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaNendai");
		if(this.kyaNendaiFlag)
			errorCnt++;
		// 電話番号1
		this.kyaTel1Flag  = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaTel1");
		if(this.kyaTel1Flag)
			errorCnt++;
		// 携帯電話番号1
		this.kyaMTel1Flag  = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaMTel1");
		if(this.kyaMTel1Flag)
			errorCnt++;

		// 生年月日
		this.kyaBirthdayFlag  = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaBirthday");
		if(this.kyaBirthdayFlag)
			errorCnt++;
		// 郵便番号
		this.kyaPostNo1Flag  = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaPostNo1");
		if(this.kyaPostNo1Flag)
			errorCnt++;
		// 都道府県
		this.kyaAddCdFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaAddCd");
		if(this.kyaAddCdFlag)
			errorCnt++;
		// 市・区
		this.kyaAddress1Flag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaAddress1");
		if(this.kyaAddress1Flag)
			errorCnt++;
		// 番地
		this.kyaAddress2Flag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaAddress2");
		if(this.kyaAddress2Flag)
			errorCnt++;
		// アパート・マンション
		this.kyaAddress3Flag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml00101Form:kyaAddress3");
		if(this.kyaAddress3Flag)
			errorCnt++;

		if(0 == errorCnt)
			this.hasMessages = FacesMessageUtil.hasMessages();
		else {
			// 入力項目エラーが存在する場合は非表示(エラーが発生しているはずがない)
			this.hasMessages = false;
		}
		return null;
	}

	/**
	 * 戻る
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml00100() {
		return Hmml00100Page.class;
	}

	/**
	 * 次へ
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml00102() throws IOException {

		// データチェック

		// メールアドレスの重複チェック
		if(this.hmml00101Logic.isNotUniqueMailAddress(this.tempReservDto.getCompanyCd(), this.tempReservDto.getKyaMailAddress())) {
			return null;	// エラーメッセージは prerender() にて設定
		}

		//他社レセコン連携
		if (this.outsideRezeptLinkFlg) {

			//レセコンにあわせて必須項目追加
			//患者名は必須
			if (GrStr.isBlank(this.kyaNameSei) || GrStr.isBlank(this.kyaNameMei)) {
				Object[] args = {"","お名前"};
				FacesMessageUtil.addErrorMessage("Eapp0048", args);
				return null;
			}
			//患者の性別は必須
			if (GrStr.isBlank(this.kyaSex)) {
				Object[] args = {"","性別"};
				FacesMessageUtil.addErrorMessage("Eapp0048", args);
				return null;
			}
		}

//		//電話番号か携帯電話番号のどちらかを必ず入力してください。
//		if (GrStr.isBlank(this.kyaTel1) && GrStr.isBlank(this.kyaMTel1)) {
//			throw new SRuntimeException("Wapp5017");
//		}

		// 会員登録
		KokyakuDto kokyakuDto = hmml00101Logic.registKokyakuData(this.tempReservDto, this);

		// ログイン処理
		KokyakuLoginDto kyaDto = this.hmml00101Logic.loginProc(kokyakuDto.getCompanyCd(), kokyakuDto.getKyaMailAddress(), kokyakuDto.getKyaPass());

		// 顧客ログイン情報をセッションスコープのメンバに設定
		this.kokyakuLoginDto.setKokyakuCd(kyaDto.getKokyakuCd());		// 顧客コード
		this.kokyakuLoginDto.setCompanyCd(kyaDto.getCompanyCd());		// 会社コード
		this.kokyakuLoginDto.setKyaName(GrStr.isBlank(kyaDto.getKyaName()) ? "" : kyaDto.getKyaName());			// 顧客名
		this.kokyakuLoginDto.setKyaFurigana(kyaDto.getKyaFurigana());	// フリガナ
		this.kokyakuLoginDto.setKyaMailAddress(kyaDto.getKyaMailAddress());	// メールアドレス
		this.kokyakuLoginDto.setKyaKaiinNo(kyaDto.getKyaKaiinNo());		// 会員番号

		this.kokyakuLoginDto.setKyaLastPurchaseDate(kyaDto.getKyaLastPurchaseDate());	// 最終購入日

		this.kokyakuLoginDto.setKyaPoint(kyaDto.getKyaPoint());		// 累計ポイント
		this.kokyakuLoginDto.setKyaMyTenpo(kyaDto.getKyaMyTenpo());		// マイ店舗（オフィスコード）

		// sessionにセット
		this.session.setAttribute(HmConst.HMML_LOGIN_USER_SESSION_KEY, this.kokyakuLoginDto);

		this.session.setAttribute( HmConst.LOGOUT_STATUS, false );

		// 会員情報完了画面へ
		return Hmml00102Page.class;
	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.kyaPostNo1);
		if (address != null) {
			//都道府県
			this.kyaAddCd = this.hmCommonLogic.getAreaCode(address[0]);
			//市・区
			this.kyaAddress1 = address[1] + address[2];
		} else {
			this.kyaAddCd = null;
			this.kyaAddress1 = null;
			if (!GrStr.isBlank(this.kyaPostNo1)) {
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmml00101Form:kyaPostNo1", "Eapp0047");
			}
		}
	}

	/**
	 * お名前 姓のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaNameSeiErrorStyle() {
		if(this.kyaNameSeiFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * お名前 名のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaNameMeiErrorStyle() {
		if(this.kyaNameMeiFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * お名前フリガナのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaFuriganaErrorStyle() {
		if(this.kyaFuriganaFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * パスワードのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaPassErrorStyle() {
		if(this.kyaPassFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * パスワード２のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaPass2ErrorStyle() {
		if(this.kyaPass2Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 性別のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaSexErrorStyle() {
		if(this.kyaSexFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 年代のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaNendaiErrorStyle() {
		if(this.kyaNendaiFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 電話番号のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaTel1ErrorStyle() {
		if(this.kyaTel1Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 携帯電話番号のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaMTel1ErrorStyle() {
		if(this.kyaMTel1Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 生年月日のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaBirthdayErrorStyle() {
		if(this.kyaBirthdayFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}
	/**
	 * 郵便番号のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaPostNo1ErrorStyle() {
		if(this.kyaPostNo1Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}
	/**
	 * 都道府県のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaAddCdErrorStyle() {
		if(this.kyaAddCdFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}
	/**
	 * 市・区のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaAddress1ErrorStyle() {
		if(this.kyaAddress1Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}
	/**
	 * 番地のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaAddress2ErrorStyle() {
		if(this.kyaAddress2Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}
	/**
	 * アパート・マンションのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getKyaAddress3ErrorStyle() {
		if(this.kyaAddress3Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}




	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

/*----------------------------------------------*/
/* ダイナミックバリデータ						*/
/*----------------------------------------------*/

	/**
	 * 性別のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaSexValidator() {
		if (!this.kyaSexRequired) {
			return getNotRequiredStringValidator("doHmml00102", 1, HmConst.PATTERN_HNKAKU_SUJI, "Eapp6037");
		}
		return getRequiredStringValidator("doHmml00102", 1, HmConst.PATTERN_HNKAKU_SUJI, "Eapp6037");
	}

	/**
	 * 氏名（名）のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaNameMeiValidator() {
		if (!this.kyaNameMeiRequired) {
			return getNotRequiredStringValidator("doHmml00102", 50, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp6030");
		}
		return getRequiredStringValidator("doHmml00102", 50, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp6030");
    }

	/**
	 * 生年月日のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaBirthdayValidator() {
		ValidatorChain validatorChain = new ValidatorChain();

		if(!this.kyaBirthdayRequired){
			return null;
		}

		TRequiredValidator required = new TRequiredValidator();
		required.setTarget("doHmml00102");
//		required.setMessageId("Wapp5008");
		validatorChain.add(required);

		return validatorChain;

    }

	/**
	 * 電話番号1のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaTel1Validator() {
		if (!this.kyaTel1Required) {
			return getNotRequiredStringValidator("doHmml00102", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0007");
		}
		return getRequiredStringValidator("doHmml00102", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0007");
    }

	/**
	 * 携帯電話番号のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaMTel1Validator() {
		if (!this.kyaMTel1Required) {
			return getNotRequiredStringValidator("doHmml00102", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0008");
		}
		return getRequiredStringValidator("doHmml00102", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0008");
    }

	/**
	 * 郵便番号1のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaPostNo1Validator() {
		if (!this.kyaPostNo1Required) {
			return getNotRequiredStringValidator("doHmml00102", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0020");
		}
		return getRequiredStringValidator("doHmml00102", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0020");
	}

	/**
	 * 都道府県のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaAddCdValidator() {
		if (!this.kyaAddCdRequired) {
			return getNotRequiredStringValidator("doHmml00102", 0, null, null);
		}
		return getRequiredStringValidator("doHmml00102", 0, null, null);
	}
	/**
	 * 住所1のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaAddress1Validator() {
		if (!this.kyaAddress1Required) {
			return getNotRequiredStringValidator("doHmml00102", 50, null, "Eapp0010");
		}
		return getRequiredStringValidator("doHmml00102", 50, null, "Eapp0010");
    }

	/**
	 * 住所2のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaAddress2Validator() {
		if (!this.kyaAddress2Required) {
			return getNotRequiredStringValidator("doHmml00102", 50, null, "Eapp0010");
		}
		return getRequiredStringValidator("doHmml00102", 50, null, "Eapp0010");
    }

	/**
	 * 住所3のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaAddress3Validator() {
		if (!this.kyaAddress3Required) {
			return getNotRequiredStringValidator("doHmml00102", 50, null, "Eapp0010");
		}
		return getRequiredStringValidator("doHmml00102", 50, null, "Eapp0010");
    }

//	/**
//	 * メールアドレスバリデータ
//	 * @return
//	 */
//	public Validator getKyaMailAddressValidator(){
//
//		ValidatorChain validatorChain = new ValidatorChain();
//
//		EmailValidator email = new EmailValidator();
//		email.setPattern(HmConst.EMAIL_VALIDATOR_PATTERN);
//		email.setTarget("doNext");
//		email.setMessageId("Wapp5015");
//		validatorChain.add(email);
//
//		return validatorChain;
//	}

}
