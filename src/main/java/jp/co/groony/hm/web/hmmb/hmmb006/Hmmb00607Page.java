/**
 *
 */
package jp.co.groony.hm.web.hmmb.hmmb006;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MgKariKokyakuDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmmb.HmmbPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 購読フォーム管理－モバイル用購読フォーム　ページ
 * @author T.Anzawa
 *
 */
public class Hmmb00607Page extends HmmbPage {

/*----------------------------------------------*/
/* 画面パラメータ								*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;
	/**
	 * メルマガ番号
	 */
	@SubapplicationScope
	public Integer mgNo;
	/**
	 * メールアドレスフラグ
	 */
	@SubapplicationScope
	public boolean maddflg;
	/**
	 * 名前フラグ
	 */
	@SubapplicationScope
	public boolean nameflg;
	/**
	 * 電話番号フラグ
	 */
	@SubapplicationScope
	public boolean telflg;
	/**
	 * 携帯番号フラグ
	 */
	@SubapplicationScope
	public boolean mphoneflg;
	/**
	 * 生年月日フラグ
	 */
	@SubapplicationScope
	public boolean birthflg;
	/**
	 * 性別フラグ
	 */
	@SubapplicationScope
	public boolean sexflg;
	/**
	 * 郵便番号フラグ
	 */
	@SubapplicationScope
	public boolean postflg;
	/**
	 * 都道府県フラグ
	 */
	@SubapplicationScope
	public boolean addcdflg;
	/**
	 * 住所１フラグ
	 */
	@SubapplicationScope
	public boolean add1flg;
	/**
	 * 住所２フラグ
	 */
	@SubapplicationScope
	public boolean add2flg;
	/**
	 * 住所３フラグ
	 */
	@SubapplicationScope
	public boolean add3flg;
	/**
	 * 職業フラグ
	 */
	@SubapplicationScope
	public boolean jobflg;
	/**
	 * 備考フラグ
	 */
	@SubapplicationScope
	public boolean bikoflg;
	/**
	 * バックグラウンドカラー
	 */
	@SubapplicationScope
	public String bgColor;
	/**
	 * フォントカラー
	 */
	@SubapplicationScope
	public String fontColor;
	/**
	 * ボーダーカラー
	 */
	@SubapplicationScope
	public String bdColor;
	/**
	 * 仮登録ランダムキー
	 */
	@SubapplicationScope
	public String mkkRandomKey;

	/**
	 * 空メールフラグ
	 */
	@SubapplicationScope
	public boolean empMailflg;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ名
	 */
	@SubapplicationScope
	public String mgName;
	/**
	 * アドレス区分名称
	 */
	@SubapplicationScope
	public String makKbnName;
	/**
	 * アドレス区分リスト（プルダウン用）
	 */
	@SubapplicationScope
	public List<FormListDto> makKbnItems;
	/**
	 * 性別リスト（プルダウン用）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaSexItems;
	/**
	 * 都道府県リスト（プルダウン用）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaAddCdItems;
	/**
	 * 職業リスト（プルダウン用）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaSyokugyoCdItems;

	/**
	 * 年リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> birthdayYYYYItems;

	/**
	 * 月リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> birthdayMMItems;

	/**
	 * 日リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> birthdayDDItems;

	/**
	 * お知らせテキスト
	 */
	public String announceTextEmpt;

	/**
	 * 備考項目名
	 */
	public String bikouItemName;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * メールアドレス１（購読登録用）
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	@Email(target="doMgKariRegist", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doMgKariRegist")
	public String kyaMailAddress1;
	/**
	 * アドレス区分
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	public String makKbn;
	/**
	 * 名前(姓)
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	@Length(maximum=50, target="doMgKariRegist")
	@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doMgKariRegist")
	public String kyaNameSei;
	/**
	 * 名前(名)
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	@Length(maximum=50, target="doMgKariRegist")
	@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doMgKariRegist")
	public String kyaNameMei;
	/**
	 * 電話番号1
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	@Length(maximum=30, target="doMgKariRegist")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doMgKariRegist")
	public String kyaTel1;
	/**
	 * 電話番号2
	 */
	@SubapplicationScope
	@Length(maximum=4, target="doMgKariRegist")
	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doMgKariRegist")
	public String kyaTel2;
	/**
	 * 電話番号3
	 */
	@SubapplicationScope
	@Length(maximum=4, target="doMgKariRegist")
	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doMgKariRegist")
	public String kyaTel3;
	/**
	 * 携帯電話番号1
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	@Length(maximum=30, target="doMgKariRegist")
	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doMgKariRegist")
	public String kyaMTel1;
	/**
	 * 携帯電話番号2
	 */
	@SubapplicationScope
	@Length(maximum=4, target="doMgKariRegist")
	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doMgKariRegist")
	public String kyaMTel2;
	/**
	 * 携帯電話番号3
	 */
	@SubapplicationScope
	@Length(maximum=4, target="doMgKariRegist")
	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doMgKariRegist")
	public String kyaMTel3;
	/**
	 * 生年月日
	 */
	@SubapplicationScope
	public Date birthday;

	/**
	 * 生年月日（年）
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	public String birthdayYYYY;

	/**
	 * 生年月日（月）
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	public String birthdayMM;

	/**
	 * 生年月日（日）
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	public String birthdayDD;

	/**
	 * 性別コード
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	public String kyaSex;

	/**
	 * 郵便番号1
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	@Length(maximum=30, target="doMgKariRegist")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doMgKariRegist")
	public String kyaPostNo1;

	/**
	 * 都道府県コード
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	public String kyaAddCd;
	/**
	 * 住所１
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	@Length(maximum=50, target="doMgKariRegist")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doMgKariRegist")
	public String kyaAddress1;
	/**
	 * 住所２
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doMgKariRegist")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doMgKariRegist")
	public String kyaAddress2;
	/**
	 * 住所３
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doMgKariRegist")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doMgKariRegist")
	public String kyaAddress3;
	/**
	 * 職業コード
	 */
	@SubapplicationScope
	@Required(target="doMgKariRegist")
	public String kyaSyokugyoCd;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doMgKariRegist")
	public String kyaBikou;
	/**
	 * メールアドレス２（購読解除用）
	 */
	@SubapplicationScope
	@Required(target="doMgCancel")
	@Email(target="doMgCancel", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doMgCancel")
	public String kyaMailAddress2;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * メールアドレス（購読解除用）表示フラグ
	 */
	@SubapplicationScope
	public boolean madd2flg = true;
	/**
	 * アドレス区分指定有無フラグ
	 */
	@SubapplicationScope
	public boolean makKbnflg;
	/**
	 * モバイルアドレス向けメッセージ表示フラグ（true 表示する）
	 */
	@SubapplicationScope
	public boolean mbmesDspflg;

	/**
	 * 完了フラグ
	 */
	@PageScope
	public boolean commitedflg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmb00607Logic hmmb00607Logic;
	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;
	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//パラメータチェック
		if(null == this.mgNo || null == this.companyCd){
			//ブラウザ操作により画面保持情報が失われた可能性あり。
			FacesMessageUtil.addInfoMessage("Eapp1064");
			return null;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//パラメータチェック
		//2010/09/30 ikemoto  お知らせテキストと備考項目名をDBから取得。そのためthis.mkkRandomKeyが無いと項目が出ないからthis.mkkRandomKeyを削除
		//if(null == this.mgNo || this.mkkRandomKey == null){
		if(null == this.mgNo){
			//ブラウザ操作により画面保持情報が失われた可能性あり。
			this.madd2flg = false;
			return null;
		}

		//メルマガチェック
		MailMagazineDto mgDto = this.mailMagazineLogic.selMailMagazineById(this.companyCd, this.mgNo);
		if(null == mgDto || mgDto.isMgDelflg()){
			//メルマガが削除された、または削除フラグが立っている。
			FacesMessageUtil.addInfoMessage("Wapp1061");
			//項目表示フラグをすべてOFFに設定
			this.maddflg = false;
			this.nameflg = false;
			this.telflg = false;
			this.mphoneflg = false;
			this.birthflg = false;
			this.sexflg = false;
			this.postflg = false;
			this.addcdflg = false;
			this.add1flg = false;
			this.add2flg = false;
			this.add3flg = false;
			this.jobflg = false;
			this.bikoflg = false;
			this.madd2flg = false;

			this.mbmesDspflg = false;

			return null;
		}

		//空メール
		if ("4".equals(mgDto.getMgHtmltype())) {
			this.empMailflg = true;
		} else {
			this.empMailflg = false;
		}
    	// メールアドレスフラグ
    	this.maddflg = mgDto.isMgIMailaddress();
    	// 名前フラグ
    	this.nameflg = mgDto.isMgIName();
    	// 電話番号フラグ
    	this.telflg = mgDto.isMgITel();
    	// 携帯番号フラグ
    	this.mphoneflg = mgDto.isMgICell_tel();
    	// 生年月日フラグ
    	this.birthflg = mgDto.isMgIBirthday();
    	// 性別フラグ
    	this.sexflg = mgDto.isMgISex();
    	// 郵便番号フラグ
    	this.postflg = mgDto.isMgIPostNo();
    	// 都道府県フラグ
    	this.addcdflg = mgDto.isMgIAddCd();
    	// 住所１フラグ
    	this.add1flg = mgDto.isMgIAdd1();
    	// 住所２フラグ
    	this.add2flg = mgDto.isMgIAdd2();
    	// 住所３フラグ
    	this.add3flg = mgDto.isMgIAdd3();
    	// 職業フラグ
    	this.jobflg = mgDto.isMgIJob();
    	// 備考フラグ
    	this.bikoflg = mgDto.isMgINote();
    	// バックグラウンドカラー
    	this.bgColor = mgDto.getMgBackGroundColor();
    	if (GrStr.isBlank(this.bgColor)) {
    		this.bgColor = HmConst.WHITE_COLOR_CD;
    	}
    	// フォントカラー
    	this.fontColor = mgDto.getMgCharColor();
    	if (GrStr.isBlank(this.fontColor)) {
    		this.fontColor = HmConst.BLACK_COLOR_CD;
    	}
    	// ボーダーカラー
    	this.bdColor = mgDto.getMgBoderColor();
    	if (GrStr.isBlank(this.bdColor)) {
    		this.bdColor = HmConst.BLACK_COLOR_CD;
    	}

    	// お知らせテキスト
    	this.announceTextEmpt = mgDto.getAnnounceTextEmpt();
    	if (GrStr.isBlank(this.announceTextEmpt)) {
       		this.announceTextEmpt = this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_MG_ANNOUNCE_DEFULT_TEXT);
    	}
    	// 備考項目名
    	this.bikouItemName = mgDto.getBikouItemName();
    	if (GrStr.isBlank(this.bikouItemName)) {
       		this.bikouItemName = this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_MG_BIKOU_ITEM_NAME);
    	}

		//メルマガ名の設定
		this.mgName = mgDto.getMgName();
		//アドレス区分指定の設定
		if(null == mgDto.getMgTargetTadd()){
			this.makKbnflg = false;
			this.makKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TARGET_KBN);
			if(null == this.makKbn) this.makKbn = HmConst.MAK_KBN_MB;	//メルマガ情報にアドレス区分の指定が無い場合、初期値"モバイル"に設定
			this.mbmesDspflg = true;	//モバイルアドレス向けメッセージを表示する
		}else{
			this.makKbnflg = true;
			this.makKbnName = mgDto.getMgTargetTaddName();
			if(HmConst.MAK_KBN_MB.equals(mgDto.getMgTargetTadd())){
				this.mbmesDspflg = true;
			}else{
				this.mbmesDspflg = false;
			}
		}
		//性別リストの設定
		this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		//都道府県リストの設定
		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//職業リストの設定
		this.kyaSyokugyoCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);

    	//年リスト（プルダウン用）
    	this.birthdayYYYYItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_YEAR_CD);
    	//月リスト（プルダウン用）
    	this.birthdayMMItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
    	//日リスト（プルダウン用）
    	this.birthdayDDItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
    	//生年月日初期値
    	if (GrStr.isBlank(this.birthdayYYYY)) {
    		this.birthdayYYYY = "1980";
    	}
    	if (GrStr.isBlank(this.birthdayMM)) {
    		this.birthdayMM = "6";
    	}
    	if (GrStr.isBlank(this.birthdayDD)) {
    		this.birthdayDD = "15";
    	}

		return null;
	}

	/**
	 * 購読登録
	 * @return
	 * @throws IOException
	 */
	public Class doMgKariRegist() throws IOException, java.text.ParseException {

		//パラメータチェック
		if(null == this.mgNo || this.mkkRandomKey == null){
			//ブラウザ操作により画面保持情報が失われた可能性あり。
			FacesMessageUtil.addInfoMessage("Eapp1064");
			return null;
		}

		//生年月日チェック
		if (!GrDate.isParseDate(this.birthdayYYYY + "-" + this.birthdayMM + "-" + this.birthdayDD, "yyyy-MM-dd")) {
			FacesMessageUtil.addInfoMessage("Eapp1065");
			return null;
		}
		birthday = GrDate.strToDate(this.birthdayYYYY + "-" + this.birthdayMM + "-" + this.birthdayDD);

		//仮登録の内容から顧客のメールアドレスを取得
		MgKariKokyakuDto kariDto = this.mailMagazineLogic.getKyakuInfoFromRandomKey(this.companyCd, this.mkkRandomKey);
		this.kyaMailAddress1 = kariDto.getMkkMailAddress();

		//ランダムキーからメルマガ情報取得
		MailMagazineDto mgDto = this.mailMagazineLogic.getMgFromRandomKey(this.companyCd, this.mkkRandomKey);
		if(null == mgDto || true == mgDto.isMgDelflg()){
			FacesMessageUtil.addInfoMessage("Wapp1061");
			return null;
		}

		//メールマガジン名
		this.mgName = mgDto.getMgName();

		//仮登録
		this.hmmb00607Logic.mgKariUpdate(this);

		//本登録処理
		this.mailMagazineLogic.mgHonRegist(this.companyCd, this.mkkRandomKey);

		//購読登録完了メッセージ
		//FacesMessageUtil.addInfoMessage("Iapp1063");
		//docomoでメッセージが表示できないためhtmlにメッセージを記述
		this.commitedflg = true;

		return null;
	}

	/**
	 * 背景色ダイナミックプロパティ
	 * @return
	 */
	public String getHmmb00607BodyBgcolor(){

		return "#" + this.bgColor;
	}
	/**
	 * 背景色ダイナミックプロパティ
	 * @return
	 */
	public String getTablestyleBgcolor(){

		return "#" + this.bgColor;
	}
	/**
	 * ボーダー色ダイナミックプロパティ
	 * @return
	 */
	public String getmbBorderStyle(){

		return "border:solid #" + this.bdColor + " 1px";
	}
	/**
	 * 文字色ダイナミックプロパティ
	 * @return
	 */
	public String getTextfontColor(){

		return "#" + this.fontColor;
	}
}

