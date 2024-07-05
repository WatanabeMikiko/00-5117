/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk004;

import java.io.IOException;
import java.util.Calendar;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * モバイル－会員情報編集　ページ
 *
 *
 * @author fukuie
 *
 */
public class Hmmk00401Page extends HmmkPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 公開会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * 顧客名
	 */
	//@Required
	@PageScope
	public String kyaName;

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
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doUpdate")
	public String kyaFurigana;

	/**
	 * メールアドレス
	 */
	@PageScope
	@Required(target="doUpdate")
	@Email(pattern=HmConst.EMAIL_VALIDATOR_PATTERN, target="doUpdate")
	public String kyaMailAddress;

	/**
	 * 電話番号1
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String kyaTel1;

	/**
	 * 郵便番号
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0046",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String kyaPostNo1;

	/**
	 * 都道府県コード
	 */
	//@Required
	@PageScope
	public String kyaAddCd;

	/**
	 * 客のパスワード
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=30, target="doUpdate")
	@RegularExpression( messageId="Eapp0006",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doUpdate")
	public String kyaPass;

	/**
	 * 市町村区
	 */
	@PageScope
	//@Required
	@Length(maximum=50, target="doUpdate")
	public String kyaAddress1;

	/**
	 * 番地
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
	public String kyaAddress2;

	/**
	 * ﾏﾝｼｮﾝ・ﾋﾞﾙ名
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
	public String kyaAddress3;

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
	 * 携帯電話番号（1～3桁）
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String kyaMTel1;

	/**
	 * 生年月日 年
	 */
	@Required(target="doUpdate")
	@PageScope
	public Integer kyaBirthdayYear;

	/**
	 * 生年月日 月
	 */
	@Required(target="doUpdate")
	@PageScope
	public Integer kyaBirthdayMonth;

	/**
	 * 生年月日 日
	 */
	@Required(target="doUpdate")
	@PageScope
	public Integer kyaBirthdayDay;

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
	 * 累計ポイント
	 */
	@PageScope
	public Integer kyaPoint;

	/**
	 * 予約メール事前通知日数（0は通知しない）
	 */
	@Required(target="doUpdate")
	@PageScope
	public Integer kyaReservationMailDays;

	/**
	 * マイ店舗
	 */
	@Required(target="doUpdate")
	@PageScope
	public Integer kyaMyTenpo;

	/**
	 * 配信設定（エリア）リスト
	 */
	@PageScope
	@Required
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

	/**
	 * セッションID
	 */
	@PageScope
	public String sessionid;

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
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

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
	public transient Hmmk00401Logic hmmk00401Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		if (this.isUrlRedirect()) {
			this.replaceUrlRedirect();
			return null;
		}

		//配信設定（エリア）リストの設定
		if(null == this.kyaAddCdItems) this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		//性別リストの設定
		if(null == this.kyaSexItems) this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

		this.kokyakuLoginDto = this.hmmk00401Logic.getKokyakuData(this.kokyakuLoginDto.getKokyakuCd());

		this.kyaBirthdayYearItems = this.hmmk00401Logic.getYearFormList();
		this.kyaBirthdayYearItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayMonthItems = this.hmmk00401Logic.getMonthFormList();
		this.kyaBirthdayMonthItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayDayItems = this.hmmk00401Logic.getDayFormList();
		this.kyaBirthdayDayItems.add(0, new FormListDto("","0"));
		this.kyaReservationMailDaysItems = this.hmmk00401Logic.getReservationMailDaysFormList();
		this.kyaMyTenpoItems = this.hmmk00401Logic.getKyaMyTenpoFormList(this.kokyakuLoginDto.getCompanyCd());
		this.kyaNendaiItems = this.hmmk00401Logic.getKyaNendaiFormList(this.kokyakuLoginDto.getCompanyCd());

		this.kyaKaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();
		this.kyaPublicKaiinNo = this.kokyakuLoginDto.getKyaPublicKaiinNo();
		this.kyaName = this.kokyakuLoginDto.getKyaName();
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

		Calendar calBirthday = GrDate.cnvDate2Calendar(this.kokyakuLoginDto.getKyaBirthday());
		if (calBirthday != null) {
			//生年月日 年
			this.kyaBirthdayYear = calBirthday.get(Calendar.YEAR);
			//生年月日 月
			this.kyaBirthdayMonth = calBirthday.get(Calendar.MONTH) + 1;
			//生年月日 日
			this.kyaBirthdayDay = calBirthday.get(Calendar.DAY_OF_MONTH);
		} else {
			//生年月日 年
			this.kyaBirthdayYear = this.hmCommonLogic.getIntegerParam(null, null, "list.defalt.year");
		}
		this.mgFlg = this.kokyakuLoginDto.isMgFlg();
		this.afmailFlg = this.kokyakuLoginDto.isAfmailFlg();
		this.nlmailFlg = this.kokyakuLoginDto.isNlmailFlg();
		this.enqFlg = this.kokyakuLoginDto.isEnqFlg();

		// 年代
		this.kyaNendai = this.kokyakuLoginDto.getKyaNendai();

		//予約メール事前通知日数
		this.kyaReservationMailDays = this.kokyakuLoginDto.getKyaReservationMaildays();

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
	 * @return
	 */
	public Class prerender() {

		if (this.replaceUrlRedirectFlg) return null;

		this.addUrlParam();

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

	public Class doUpdate() throws IOException{

		//生年月日入力チェック
		if(this.kyaBirthdayYear == 0 || this.kyaBirthdayMonth == 0 || this.kyaBirthdayDay == 0){
			FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(),"includeChildBody:hmmk00401Form:kyaBirthdayYear","Wapp4041");
			return null;
		}
		//生年月日整合性チェック
		String kyaBirthday = this.kyaBirthdayYear.toString() + "/" + this.kyaBirthdayMonth.toString() + "/" + this.kyaBirthdayDay.toString();
		if(!GrDate.isParseDate(kyaBirthday, HmConst.FORMAT_YYYYMMDD)){
			String[] args = {kyaBirthday};
			FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmmk00401Form:kyaBirthdayYear", "Wapp4042", args);
			return null;
		}

		//電話番号か携帯電話番号のどちらかを必ず入力してください。
		if (GrStr.isBlank(this.kyaTel1) && GrStr.isBlank(this.kyaMTel1)) {
			throw new SRuntimeException("Wapp5018");
		}

		//他社レセコン連携
		if (this.outsideRezeptLinkFlg) {
			//保険情報有り
			KokyakuRezeptDto kokyakuRezeptDto = this.hmmk00401Logic.getKokyakuRezeptDto(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKokyakuCd());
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

		if (request.getRequestURL().indexOf(this.getHmWebappRootPropkeyHttpsIgnore()) == -1) {
			this.hmmk00401Logic.updKokyaku(this);
			response.sendRedirect(this.hmCommonLogic.getViewUrl() + HmConst.HMMK00402_URL + this.getUrlParam());
			facesContext.renderResponse();
			return null;
		} else {
			return this.hmmk00401Logic.updKokyaku(this);
		}
	}

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

	/**
	 * 都道府県と市区町村が入力されているか
	 * @return
	 */
	public boolean isAddressInput(){
		KokyakuLoginDto kokyakuLoginDto = this.hmmk00401Logic.getKokyakuData(this.kokyakuLoginDto.getKokyakuCd());
		return !(GrStr.isBlank(kokyakuLoginDto.getKyaAddCd()) || GrStr.isBlank(kokyakuLoginDto.getKyaAddress1()));
	}


}
