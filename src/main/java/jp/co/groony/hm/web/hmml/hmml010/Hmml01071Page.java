/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 会員情報変更画面
 */
package jp.co.groony.hm.web.hmml.hmml010;


import java.io.IOException;
import java.util.Calendar;
import java.util.List;
import java.util.zip.ZipException;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 *  PC用会員ページ － 会員情報変更画面
 *
 * @author abe
 *
 */
public class Hmml01071Page extends HmmlPage {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * マイ店舗
	 */
	@PageScope
	@Required(target="doUpdate")
	public Integer kyaMyTenpo;

	/**
	 * メールアドレス
	 */
	@PageScope
	@Required(target="doUpdate")
	@Email(pattern=HmConst.EMAIL_VALIDATOR_PATTERN, target="doUpdate")
	public String kyaMailAddress;

	/**
	 * パスワード
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=30, target="doUpdate")
	@RegularExpression( messageId="Eapp5019",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doUpdate")
	public String kyaPass;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 累計ポイント
	 */
	@PageScope
	public Integer kyaPoint;

	/**
	 * 顧客　姓
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=50, target="doUpdate")
	public String kyaNameSei;

	/**
	 * 顧客　名
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=50, target="doUpdate")
	public String kyaNameMei;

	/**
	 * 顧客フリガナ
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=200, target="doUpdate")
	@RegularExpression( messageId="Eapp5022",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doUpdate")
	public String kyaFurigana;

	/**
	 * 性別
	 */
	@PageScope
	@Required(target="doUpdate")
	public String kyaSex;

	/**
	 * 年代
	 */
	@PageScope
	public String kyaNendai;

	/**
	 * 生年月日 年
	 */
	@PageScope
	public Integer kyaBirthdayYear;

	/**
	 * 生年月日 月
	 */
	@PageScope
	public Integer kyaBirthdayMonth;

	/**
	 * 生年月日 日
	 */
	@PageScope
	public Integer kyaBirthdayDay;

	/**
	 * 電話番号1
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp5023",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String kyaTel1;

	/**
	 * 携帯電話番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp5024",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String kyaMTel1;

	/**
	 * 郵便番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@Required(target="doUpdate")
	@RegularExpression(messageId="Eapp5031",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String kyaPostNo1;

	/**
	 * 都道府県コード
	 */
	@PageScope
	public String kyaAddCd;

	/**
	 * 住所1(市町村)
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
	public String kyaAddress1;

	/**
	 * 住所2(区番地建物)
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
	public String kyaAddress2;

	/**
	 * 住所3(予備)
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
	public String kyaAddress3;

	/**
	 * メルマガ/ステップメール購読フラグ
	 */
	@PageScope
	public boolean mgFlg;

	/**
	 * アフターフォローメール購読フラグ
	 */
	@PageScope
	public boolean afmailFlg;

	/**
	 * ニュースレター購読フラグ
	 */
	@PageScope
	public boolean nlmailFlg;

	/**
	 * アンケート対象フラグ
	 */
	@PageScope
	public boolean enqFlg;

	/**
	 * 予約メール事前通知日数（0は通知しない）
	 */
	@PageScope
	@Required(target="doUpdate")
	public Integer kyaReservationMailDays;

	/**
	 * 年代（更新前）
	 */
	@PageScope
	public String kyaNendaiBefore;

	/**
	 * 性別（更新前）
	 */
	@PageScope
	public String kyaSexBefore;


	/*----------------------------------------------*/
	/* 画面表示項目 select用 Items					*/
	/*----------------------------------------------*/
	/**
	 * 都道府県リスト
	 */
	@PageScope
//	@Required
	public List<FormListDto> kyaAddCdItems;

	/**
	 * 性別リスト
	 */
	@PageScope
	public List<FormListDto> kyaSexItems;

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
	 * 年代 リスト
	 */
	@PageScope
	public List<FormListDto> kyaNendaiItems;

	/**
	 * 予約通知リスト
	 */
	@PageScope
	public List<FormListDto> kyaReservationMailDaysItems;

	/**
	 * 店舗リスト
	 */
	@PageScope
	public List<FormListDto> kyaMyTenpoItems;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * マイ店舗
	 */
	@PageScope
	public boolean kyaMyTenpoFlag;

	/**
	 * メールアドレス
	 */
	@PageScope
	public boolean kyaMailAddressFlag;

	/**
	 * パスワード
	 */
	@PageScope
	public boolean kyaPassFlag;

	/**
	 * 会員番号
	 */
	@PageScope
	public boolean kyaKaiinNoFlag;

	/**
	 * 累計ポイント
	 */
	@PageScope
	public boolean kyaPointFlag;

	/**
	 * 顧客　姓
	 */
	@PageScope
	public boolean kyaNameSeiFlag;

	/**
	 * 顧客　名
	 */
	@PageScope
	public boolean kyaNameMeiFlag;

	/**
	 * 顧客フリガナ
	 */
	@PageScope
	public boolean kyaFuriganaFlag;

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
	 * 生年月日 年
	 */
	@PageScope
	public boolean kyaBirthdayYearFlag;

	/**
	 * 生年月日 月
	 */
	@PageScope
	public boolean kyaBirthdayMonthFlag;

	/**
	 * 生年月日 日
	 */
	@PageScope
	public boolean kyaBirthdayDayFlag;

	/**
	 * 電話番号1
	 */
	@PageScope
	public boolean kyaTel1Flag;

	/**
	 * 携帯電話番号
	 */
	@PageScope
	public boolean kyaMTel1Flag;

	/**
	 * 郵便番号
	 */
	@PageScope
	public boolean kyaPostNo1Flag;

	/**
	 * 都道府県コード
	 */
	@PageScope
	public boolean kyaAddCdFlag;

	/**
	 * 住所1(市町村)
	 */
	@PageScope
	public boolean kyaAddress1Flag;

	/**
	 * 住所2(区番地建物)
	 */
	@PageScope
	public boolean kyaAddress2Flag;

	/**
	 * 住所3(予備)
	 */
	@PageScope
	public boolean kyaAddress3Flag;

	/**
	 * メルマガ購読フラグ
	 */
	@PageScope
	public boolean mgFlgFlag;

	/**
	 * アフターフォローメール購読フラグ
	 */
	@PageScope
	public boolean afmailFlgFlag;

	/**
	 * ニュースレター購読フラグ
	 */
	@PageScope
	public boolean nlmailFlgFlag;

	/**
	 * アンケート対象フラグ
	 */
	@PageScope
	public boolean enqFlgFlag;

	/**
	 * 予約メール事前通知日数（0は通知しない）
	 */
	@PageScope
	public boolean kyaReservationMailDaysFlag;

	/**
	 * 他社レセコン連携の有無
	 */
	@PageScope
	public boolean outsideRezeptLinkFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml01071Logic hmml01071Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		// スタイル指定
		this.hmmlDataDto.setStyleColor("profile");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示

		this.kokyakuLoginDto = this.hmml01071Logic.getKokyakuData(this.kokyakuLoginDto.getKokyakuCd());

		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		this.kyaBirthdayYearItems = this.hmml01071Logic.getYearFormList();
		this.kyaBirthdayMonthItems = this.hmml01071Logic.getMonthFormList();
		this.kyaBirthdayDayItems = this.hmml01071Logic.getDayFormList();
		this.kyaReservationMailDaysItems = this.hmml01071Logic.getReservationMailDaysFormList();
		this.kyaMyTenpoItems = this.hmml01071Logic.getKyaMyTenpoFormList(this.kokyakuLoginDto.getCompanyCd());
		this.kyaNendaiItems = this.hmml01071Logic.getKyaNendaiFormList(this.kokyakuLoginDto.getCompanyCd());

		this.kyaKaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();
		this.kyaNameSei= this.kokyakuLoginDto.getKyaNameSei();
		this.kyaNameMei = this.kokyakuLoginDto.getKyaNameMei();
		this.kyaFurigana = this.kokyakuLoginDto.getKyaFurigana();
		this.kyaMailAddress = this.kokyakuLoginDto.getKyaMailAddress();
		this.kyaTel1 = this.kokyakuLoginDto.getKyaTel1();
		this.kyaPostNo1 = this.kokyakuLoginDto.getKyaPostNo1();
		this.kyaAddCd = this.kokyakuLoginDto.getKyaAddCd();
		this.kyaAddress1 = this.kokyakuLoginDto.getKyaAddress1();
		this.kyaAddress2 = this.kokyakuLoginDto.getKyaAddress2();
		this.kyaAddress3 = this.kokyakuLoginDto.getKyaAddress3();
		this.kyaPass = this.kokyakuLoginDto.getKyaPass();
		this.kyaSex = this.kokyakuLoginDto.getKyaSex();
		this.kyaMTel1 = this.kokyakuLoginDto.getKyaMTel1();
		this.mgFlg = this.kokyakuLoginDto.isMgFlg();
		this.afmailFlg = this.kokyakuLoginDto.isAfmailFlg();
		this.nlmailFlg = this.kokyakuLoginDto.isNlmailFlg();
		this.enqFlg = this.kokyakuLoginDto.isEnqFlg();

		Calendar calBirthday = GrDate.cnvDate2Calendar(this.kokyakuLoginDto.getKyaBirthday());
		if (calBirthday != null) {
			// 生年月日 年
			this.kyaBirthdayYear = calBirthday.get(Calendar.YEAR);
			// 生年月日 月
			this.kyaBirthdayMonth = calBirthday.get(Calendar.MONTH) + 1;
			// 生年月日 日
			this.kyaBirthdayDay = calBirthday.get(Calendar.DAY_OF_MONTH);
		}

		// 年代
		this.kyaNendai = this.kokyakuLoginDto.getKyaNendai();
		// 予約メール事前通知日数
		this.kyaReservationMailDays = this.kokyakuLoginDto.getKyaReservationMaildays();
		// My店舗
		this.kyaMyTenpo = this.kokyakuLoginDto.getKyaMyTenpo();

		// [sales]テーブルの消費者区分更新の判断の為、更新前の以下の値を保持。
		this.kyaNendaiBefore = this.kokyakuLoginDto.getKyaNendai();
		this.kyaSexBefore = this.kokyakuLoginDto.getKyaSex();

        //他社レセコン連携の有無
        if (!GrStr.isBlank(this.getOutsideRezeptCd(this.kokyakuLoginDto.getCompanyCd()))) {
        	this.outsideRezeptLinkFlg = true;
        }


		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		FacesContext context = FacesContext.getCurrentInstance();

		// 各画面項目のエラー判定
		int errorCnt = 0;
		// マイ店舗
		this.kyaMyTenpoFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaMyTenpo");
		if(this.kyaMyTenpoFlag)
			errorCnt++;
		// メールアドレス
		this.kyaMailAddressFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaMailAddress");
		if(this.kyaMailAddressFlag)
			errorCnt++;
		// パスワード
		this.kyaPassFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaPass");
		if(this.kyaPassFlag)
			errorCnt++;
		// 会員番号
		this.kyaKaiinNoFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaKaiinNo");
		if(this.kyaKaiinNoFlag)
			errorCnt++;
		// 累計ポイント
		this.kyaPointFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaPointFlag");
		if(this.kyaPointFlag)
			errorCnt++;
		// 顧客　姓
		this.kyaNameSeiFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaNameSei");
		if(this.kyaNameSeiFlag)
			errorCnt++;
		// 顧客　名
		this.kyaNameMeiFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaNameMei");
		if(this.kyaNameMeiFlag)
			errorCnt++;
		// 顧客フリガナ
		this.kyaFuriganaFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaFurigana");
		if(this.kyaFuriganaFlag)
			errorCnt++;
		// 性別
		this.kyaSexFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaSex");
		if(this.kyaSexFlag)
			errorCnt++;
		// 年代
		this.kyaNendaiFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaNendai");
		if(this.kyaNendaiFlag)
			errorCnt++;
		// 生年月日 年
		this.kyaBirthdayYearFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaBirthdayYear");
		if(this.kyaBirthdayYearFlag)
			errorCnt++;
		// 生年月日 月
		this.kyaBirthdayMonthFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaBirthdayMonth");
		if(this.kyaBirthdayMonthFlag)
			errorCnt++;
		// 生年月日 日
		this.kyaBirthdayDayFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaBirthdayDay");
		if(this.kyaBirthdayDayFlag)
			errorCnt++;
		// 電話番号1
		this.kyaTel1Flag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaTel1");
		if(this.kyaTel1Flag)
			errorCnt++;
		// 携帯電話番号
		this.kyaMTel1Flag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaMTel1");
		if(this.kyaMTel1Flag)
			errorCnt++;
		// 郵便番号
		this.kyaPostNo1Flag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaPostNo1");
		if(this.kyaPostNo1Flag)
			errorCnt++;
		// 都道府県コード
		this.kyaAddCdFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaAddCd");
		if(this.kyaAddCdFlag)
			errorCnt++;
		// 住所1(市町村)
		this.kyaAddress1Flag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaAddress1");
		if(this.kyaAddress1Flag)
			errorCnt++;
		// 住所2(区番地建物)
		this.kyaAddress2Flag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaAddress2");
		if(this.kyaAddress2Flag)
			errorCnt++;
		// 住所3(予備)
		this.kyaAddress3Flag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaAddress3");
		if(this.kyaAddress3Flag)
			errorCnt++;
		// メルマガ購読フラグ
		this.mgFlgFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:mgFlg");
		if(this.mgFlgFlag)
			errorCnt++;
		// アフターフォローメール購読フラグ
		this.afmailFlgFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:afmailFlg");
		if(this.afmailFlgFlag)
			errorCnt++;
		// ニュースレター購読フラグ
		this.nlmailFlgFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:nlmailFlg");
		if(this.nlmailFlgFlag)
			errorCnt++;
		// アンケート対象フラグ
		this.enqFlgFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:enqFlg");
		if(this.enqFlgFlag)
			errorCnt++;
		// 予約メール事前通知日数（0は通知しない）
		this.kyaReservationMailDaysFlag = FacesMessageUtil.hasMessagesByClientId(context, "includeChildBody:hmml01071Form:kyaReservationMailDays");
		if(this.kyaReservationMailDaysFlag)
			errorCnt++;

		if(false == this.kyaReservationMailDaysFlag && false == this.enqFlgFlag)
			this.hasMessages = FacesMessageUtil.hasMessages();
		else {
			// 入力項目エラーが存在する場合は非表示(エラーが発生しているはずがない)
			this.hasMessages = false;
		}

		return null;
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
    			throw new SRuntimeException("Eapp0047");
    		}
		}
	}

	/**
	 * 戻る処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> doPrevious() {
		return Hmml01070Page.class;
	}

	/**
	 * 変更処理
	 * @return Class
	 * @throws SRuntimeException
	 * @throws IOException
	 * @throws ZipException
	 */
	public Class<? extends HmmlPage> doUpdate()  throws SRuntimeException, ZipException, IOException {
		// 生年月日入力チェック
		if (null != this.kyaBirthdayYear && null != this.kyaBirthdayMonth && null != this.kyaBirthdayDay) {
			// 生年月日整合性チェック
			String kyaBirthday = this.kyaBirthdayYear.toString() + "/" + this.kyaBirthdayMonth.toString() + "/" + this.kyaBirthdayDay.toString();
			if(!GrDate.isParseDate(kyaBirthday, HmConst.FORMAT_YYYYMMDD)){
				String[] args = {kyaBirthday};
				FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmml01071Form:kyaBirthdayYear", "Eapp5026", args);
				return null;
			}
		} else if (null != this.kyaBirthdayYear || null != this.kyaBirthdayMonth || null != this.kyaBirthdayDay) {
			FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(),"includeChildBody:hmml01071Form:kyaBirthdayYear","Eapp5025");
			return null;
		}

		//電話番号か携帯電話番号のどちらかを必ず入力してください。
		if (GrStr.isBlank(this.kyaTel1) && GrStr.isBlank(this.kyaMTel1)) {
			throw new SRuntimeException("Wapp5018");
		}

		//他社レセコン連携
		if (this.outsideRezeptLinkFlg) {
			//保険情報有り
			KokyakuRezeptDto kokyakuRezeptDto = this.hmml01071Logic.getKokyakuRezeptDto(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKokyakuCd());
			if (kokyakuRezeptDto != null && kokyakuRezeptDto.isInsuranceFlg()) {

				//保険者情報の入力はさせないので
				//就学前、高齢者の場合、負担割合と生年月日で不整合が出る場合もあるが、まれなのでチェックはしないが必須
				if (this.kyaBirthdayYear == null || this.kyaBirthdayMonth == null || this.kyaBirthdayDay == null) {
					Object[] args = {"","生年月日"};
					throw new SRuntimeException("Eapp0048", args);
				}

				//住所は必須（都道府県、市町村区）
				if (GrStr.isBlank(this.kyaAddCd)) {
					Object[] args = {"","都道府県"};
					throw new SRuntimeException("Eapp0048", args);
				}
				if (GrStr.isBlank(this.kyaAddress1)) {
					Object[] args = {"","市町村区"};
					throw new SRuntimeException("Eapp0048", args);
				}
			}
		}

		this.hmml01071Logic.updKokyaku(this);

		return Hmml01072Page.class;
	}

	/**
	 * マイ店舗のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaMyTenpoErrorStyle() {
		if(this.kyaMyTenpoFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * メールアドレスのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaMailAddressErrorStyle() {
		if(this.kyaMailAddressFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * パスワードのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaPassErrorStyle() {
		if(this.kyaPassFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 会員番号のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaKaiinNoErrorStyle() {
		if(this.kyaKaiinNoFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 累計ポイントのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaPointErrorStyle() {
		if(this.kyaPointFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 顧客　姓のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaNameSeiErrorStyle() {
		if(this.kyaNameSeiFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 顧客　名のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaNameMeiErrorStyle() {
		if(this.kyaNameMeiFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 顧客フリガナのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaFuriganaErrorStyle() {
		if(this.kyaFuriganaFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 性別のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaSexErrorStyle() {
		if(this.kyaSexFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 年代のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaNendaiErrorStyle() {
		if(this.kyaNendaiFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 生年月日 年のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaBirthdayYearErrorStyle() {
		if(this.kyaBirthdayYearFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 生年月日 月のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaBirthdayMonthErrorStyle() {
		if(this.kyaBirthdayMonthFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 生年月日 日のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaBirthdayDayErrorStyle() {
		if(this.kyaBirthdayDayFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 電話番号のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaTel1ErrorStyle() {
		if(this.kyaTel1Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 携帯電話番号のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaMTel1ErrorStyle() {
		if(this.kyaMTel1Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 郵便番号のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaPostNo1ErrorStyle() {
		if(this.kyaPostNo1Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 都道府県コードのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaAddCdErrorStyle() {
		if(this.kyaAddCdFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 住所1(市町村)のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaAddress1ErrorStyle() {
		if(this.kyaAddress1Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 住所2(区番地建物)のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaAddress2ErrorStyle() {
		if(this.kyaAddress2Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 住所3(予備)のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaAddress3ErrorStyle() {
		if(this.kyaAddress3Flag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * メルマガ/ステップメール購読フラグのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getmgFlgErrorStyle() {
		if(this.mgFlgFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * アフターフォローメール購読フラグのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getafmailFlgErrorStyle() {
		if(this.afmailFlgFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * ニュースレター購読フラグのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getnlmailFlgErrorStyle() {
		if(this.nlmailFlgFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * アンケート対象フラグのエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getenqFlgErrorStyle() {
		if(this.enqFlgFlag)
			return "";	// 表示
		else
			return "display:none;";	// 非表示
	}

	/**
	 * 予約メール事前通知日数（0は通知しない）のエラーメッセージスタイルを取得
	 * @return スタイル文字列
	 */
	public String getkyaReservationMailDaysErrorStyle() {
		if(this.kyaReservationMailDaysFlag)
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
}
