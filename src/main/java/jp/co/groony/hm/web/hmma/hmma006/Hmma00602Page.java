/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma006;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 購読フォーム管理－PC用購読フォーム２　ページ
 * ※テキストリンクにより呼び出される独立ページ
 * @author T.Anzawa
 *
 */
public class Hmma00602Page extends HmmaPage {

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
	public String announceTextPclink;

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
	@DateTimeConverter(pattern="yyyy/MM/dd", target="doMgKariRegist")
	public Date birthday;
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

	/**
	 * 生年月日（年）
	 */
	@PageScope
	@Required(target="doMgKariRegist")
	public String birthdayYYYY;
	/**
	 * 生年月日（月）
	 */
	@PageScope
	@Required(target="doMgKariRegist")
	public String birthdayMM;
	/**
	 * 生年月日（日）
	 */
	@PageScope
	@Required(target="doMgKariRegist")
	public String birthdayDD;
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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00602Logic hmma00602Logic;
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

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		//this.setSessionObjects();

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

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		//this.setSessionObjects();

		//パラメータチェック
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
		} else {

			this.bgColor=mgDto.getMgBackGroundColor();
			if (GrStr.isBlank(this.bgColor)) {
				this.bgColor = HmConst.WHITE_COLOR_CD;
			}
			this.fontColor=mgDto.getMgCharColor();
			if (GrStr.isBlank(this.fontColor)) {
				this.fontColor = HmConst.BLACK_COLOR_CD;
			}
			this.bdColor=mgDto.getMgBoderColor();
			if (GrStr.isBlank(this.bdColor)) {
				this.bdColor = HmConst.BLACK_COLOR_CD;
			}
			this.maddflg=mgDto.isMgIMailaddress();
			this.nameflg=mgDto.isMgIName();
			this.telflg=mgDto.isMgITel();
			this.mphoneflg=mgDto.isMgICell_tel();
			this.birthflg=mgDto.isMgIBirthday();
			this.sexflg=mgDto.isMgISex();
			this.postflg=mgDto.isMgIPostNo();
			this.addcdflg=mgDto.isMgIAddCd();
			this.add1flg=mgDto.isMgIAdd1();
			this.add2flg=mgDto.isMgIAdd2();
			this.add3flg=mgDto.isMgIAdd3();
			this.jobflg=mgDto.isMgIJob();
			this.bikoflg=mgDto.isMgINote();
		}

    	// お知らせテキスト
    	this.announceTextPclink = mgDto.getAnnounceTextPcLink();
    	if (GrStr.isBlank(this.announceTextPclink)) {
       		this.announceTextPclink = this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_MG_ANNOUNCE_DEFULT_TEXT);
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
			if(null == this.makKbn) this.makKbn = HmConst.MAK_KBN_PC;	//メルマガ情報のアドレス区分未設定の場合は「PC」に設定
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
		if(null == this.mgNo){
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

		//メルアド登録チェック
		if(this.mailMagazineLogic.isMgKariRegist(this.companyCd, this.mgNo, this.kyaMailAddress1)){
			//仮購読登録済み
			FacesMessageUtil.addInfoMessage("Wapp1062");
			return null;
		}else if(this.mailMagazineLogic.isMgHonRegist(this.companyCd, this.mgNo, this.kyaMailAddress1)){
			//本購読登録済み
			FacesMessageUtil.addInfoMessage("Wapp1063");
			return null;
		}

		//仮登録
		this.hmma00602Logic.mgKariRegist(this);

		//認証用メール送信
		MailMagazineDto mgDto = this.mailMagazineLogic.selMailMagazineById(this.companyCd, this.mgNo);
		String makkbn = null;
		if(null == mgDto.getMgTargetTadd()){
			makkbn = this.makKbn; //画面入力値
		}else{
			makkbn = mgDto.getMgTargetTadd();
		}
		this.mailMagazineLogic.sendAuthenticationMail(this.companyCd, this.mgNo, this.kyaMailAddress1, makkbn);

		//仮登録＆認証用メール送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1061");

		return null;
	}

	/**
	 * 購読解除
	 * @return
	 */
	public Class doMgCancel(){

		//パラメータチェック
		if(null == this.mgNo){
			//ブラウザ操作により画面保持情報が失われた可能性あり。
			FacesMessageUtil.addInfoMessage("Eapp1064");
			return null;
		}

		//本登録済みかチェックする
		if(!this.mailMagazineLogic.isMgHonRegist(this.companyCd, this.mgNo, this.kyaMailAddress2)){
			FacesMessageUtil.addInfoMessage("Wapp1064");
			return null;
		}
/*
		//メルマガ配信対象になっているかチェック
		if(!this.mailMagazineLogic.isMgTargetForCancel(this.mgNo, this.kyaMailAddress2)){
			//メルマガ配信対象になっていなければ何もしない
			FacesMessageUtil.addInfoMessage("Wapp1064");
			return null;
		}
*/

		//購読解除
		this.mailMagazineLogic.mgRegistCancel(this.companyCd, this.mgNo, this.kyaMailAddress2);

		//購読解除メール送信
		this.mailMagazineLogic.sendRegistCancelMail(this.companyCd, this.mgNo, this.kyaMailAddress2);

		//解除完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1062");

		return null;
	}

	/**
	 * 背景色ダイナミックプロパティ
	 * @return
	 */
	public String getHmma00462BodyBgcolor(){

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
	public String getTablestyleBordercolor(){

		return "#" + this.bdColor;
	}
	/**
	 * 文字色ダイナミックプロパティ
	 * @return
	 */
	public String getTextfontColor(){

		return "#" + this.fontColor;
	}
}
