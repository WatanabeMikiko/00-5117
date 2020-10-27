/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 顧客登録(アプリ購入会社)
 * @author matuda
 *
 */
public class Hmmn00101Page extends Hmmn001Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 担当営業コード
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	public String coTaEigyouCd;
	/**
	 * 契約区分
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	public String coKeiyakuKbn;
	/**
	 * 会社名
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Length(maximum=200, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0022",pattern = HmConst.PATTERN_ZENKAKU , target="doOnceInsert")
	public String coSyaMei;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Length(maximum=200, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doOnceInsert")
	public String coFurigana;
	/**
	 * 頭文字
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Length(maximum=1, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0018",pattern = "^[ぁ-ん]*$", target="doOnceInsert")
	public String coKashira;
	/**
	 * 郵便番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceInsert")
	public String coPostNo1;
//	/**
//	 * 郵便番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0020",pattern = "[0-9]+" , target="doOnceInsert")
//	public String coPostNo2;
	/**
	 * 都道府県コード
	 */
	@SubapplicationScope
	public String coAddCd;
	/**
	 * 住所1(市町村)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String coAddress1;
	/**
	 * 住所2(区番地建物)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String coAddress2;
	/**
	 * 住所3(予備)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String coAddress3;
	/**
	 * 業種
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	public String coGyousyuCd;
	/**
	 * 電話番号(市外局番)
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceInsert")
	public String coTel1;
//	/**
//	 * 電話番号(市内局番)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceInsert")
//	public String coTel2;
//	/**
//	 * 電話番号(加入者番号)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceInsert")
//	public String coTel3;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Email(target="doOnceInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doOnceInsert")
	public String coMailAddress;
	/**
	 * ログインＵＲＬ
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0023",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doOnceInsert")
	public String coLoginUrl;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=2000, target="doOnceInsert")
	public String coBikou;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 担当営業リスト
	 */
	@PageScope
	public List coTaEigyouCdItems;
	/**
	 * 契約区分リスト
	 */
	@PageScope
	public List coKeiyakuKbnItems;
	/**
	 * 業種リスト
	 */
	@PageScope
	public List coGyousyuCdItems;
	/**
	 * 都道府県リスト
	 */
	@PageScope
	public List coAddCdItems;
	/**
	 * 担当者名
	 */
	@SubapplicationScope
	public String haUserName;
	/**
	 * 決裁者名
	 */
	@SubapplicationScope
	public String coKetName;
	/**
	 * 担当者電話番号(表示用)
	 */
	@SubapplicationScope
	public String coTanTel;
	/**
	 * 担当者携帯番号(表示用)
	 */
	@SubapplicationScope
	public String coTanMTel;
	/**
	 * WEBログインルート
	 */
	@SubapplicationScope
	public String hmLoginRoot;
//↓↓↓↓↓グループ企業一覧↓↓↓↓↓↓↓↓
	/**
	 * 会社グループリストのIndex（グループ企業）
	 */
	 @PageScope
	public int companyGroupIndex;
	/**
	 * 会社グループリスト（グループ企業）
	 */
	@SubapplicationScope
	public List<CompanyDto> companyGroupItems;
	/**
	 * グループ会社コード
	 */
	@PageScope
	public Integer grpCompanyCd;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 一覧表示項目（社名表示用）
	 */
	@PageScope
	public String coCutSyaMeiDsp;
	/**
	 * 一覧表示項目（住所表示用）
	 */
	@PageScope
	public String coCutAddDsp;
	/**
	 * 一覧表示項目(電話番号)
	 */
	@PageScope
	public String coTel;
	/**
	 * 一覧表示項目(当社担当名)
	 */
	@PageScope
	public String coCutTaNameDsp;

//	↑↑↑↑↑↑↑グループ企業一覧↑↑↑↑↑↑↑↑
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 担当編集画面保持：ユーザーＩＤ
	 */
	@SubapplicationScope
	public String haUserId;
	/**
	 * 担当編集画面保持：パスワード
	 */
	@SubapplicationScope
	public String haPass;
	/**
	 * 担当編集画面保持：メールアドレス
	 */
	@SubapplicationScope
	public String haUserMail;
	/**
	 * 担当者電話番号(市外局番)
	 */
	@SubapplicationScope
	public String coTanTel1;
	/**
	 * 担当者電話番号(市内局番)
	 */
	@SubapplicationScope
	public String coTanTel2;
	/**
	 * 担当者電話番号(加入者番号)
	 */
	@SubapplicationScope
	public String coTanTel3;
	/**
	 * 担当者携帯番号(1～3桁)
	 */
	@SubapplicationScope
	public String coTanMTel1;
	/**
	 * 担当者携帯番号(4～7桁)
	 */
	@SubapplicationScope
	public String coTanMTel2;
	/**
	 * 担当者携帯番号(8～11桁)
	 */
	@SubapplicationScope
	public String coTanMTel3;
	/**
	 * 担当編集画面保持：担当者年齢
	 */
	@SubapplicationScope
	public Integer coTanAge;
	/**
	 * 担当編集画面保持：担当者性別コード
	 */
	@SubapplicationScope
	public String coTanSexCd;
	/**
	 * 担当編集画面保持：担当者役職
	 */
	@SubapplicationScope
	public String coTanYaku;
	/**
	 * 担当編集画面保持：備考
	 */
	@SubapplicationScope
	public String haUserBikou;
	/**
	 * 決裁者編集画面保持：決裁者メールアドレス
	 */
	@SubapplicationScope
	public String coKetMail;
	/**
	 * 決裁者編集画面保持：電話番号(市外局番)
	 */
	@SubapplicationScope
	public String coKetTel1;
	/**
	 * 決裁者編集画面保持：電話番号(市内局番)
	 */
	@SubapplicationScope
	public String coKetTel2;
	/**
	 * 決裁者編集画面保持：電話番号(加入者番号)
	 */
	@SubapplicationScope
	public String coKetTel3;
	/**
	 * 決裁者編集画面保持：携帯電話番号(0から3桁)
	 */
	@SubapplicationScope
	public String coKetMTel1;
	/**
	 * 決裁者編集画面保持：携帯電話番号(4から7桁)
	 */
	@SubapplicationScope
	public String coKetMTel2;
	/**
	 * 決裁者編集画面保持：携帯電話番号(8から11桁)
	 */
	@SubapplicationScope
	public String coKetMTel3;
	/**
	 * 決裁者編集画面保持：決裁者年齢
	 */
	@SubapplicationScope
	public Integer coKetAge;
	/**
	 * 決裁者編集画面保持：性別コード
	 */
	@SubapplicationScope
	public String coKetSexCd;
	/**
	 * 決裁者編集画面保持：決裁者役職
	 */
	@SubapplicationScope
	public String coKetYaku;
	/**
	 * 決裁者編集画面保持：備考(決裁者)
	 */
	@SubapplicationScope
	public String coKetBikou;
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;
	/**
	 * グループ企業一覧ソート
	 */
	@PageScope
	public String gkiSort;


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * ウインドウ制御変数(hidden)
	 */
	@PageScope
	public String windowCtrl;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00101Logic hmmn00101Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize()throws Exception {


		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmmn00101Page.class;
		//都道府県リストを取得
		this.coAddCdItems =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//業種リストの取得
		this.coGyousyuCdItems =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_GYOUSYU_CD);
		//契約区分リストの取得
		this.coKeiyakuKbnItems =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_KEIYAKU_KBN);
		//担当者リストの取得
		this.coTaEigyouCdItems =
			this.hmTantouEigyouLogic.getTaEigyouList(null);
		//WEBログインルート取得
		this.hmLoginRoot = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);

		if( GrStr.isBlank(this.coTaEigyouCd ) ){
			//担当営業コードセット(ログイン者)
			this.coTaEigyouCd = this.tantouEigyouDto.getTaEigyoCd();
		}

		return null;
	}

	/**
	 * 描画前処理
	 */
	public Class prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.coPostNo1);
		if (address != null) {
    		//都道府県
			this.coAddCd = this.hmCommonLogic.getAreaCode(address[0]);
    		//市・区
    		this.coAddress1 = address[1] + address[2];
		} else {
			this.coAddCd = null;
    		this.coAddress1 = null;
    		if (!GrStr.isBlank(this.coPostNo1)) {
    			throw new SRuntimeException("Eapp0047");
    		}
		}
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_001)
	public Class doHmmn00100() {

		//一覧画面に遷移
		return Hmmn00100Page.class;
	}

	/**
	 * 担当者編集画面遷移
	 * @return
	 */
	public Class doHmmn00104() {

		//担当者編集画面に遷移
		return Hmmn00104Page.class;
	}

	/**
	 * 決裁担当者編集画面遷移
	 * @return
	 */
	public Class doHmmn00105() {

		//決裁担当者編集画面に遷移
		return Hmmn00105Page.class;
	}

	/**
	 * 利用会社登録
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doOnceInsert() throws IOException,InterruptedException {

		//担当者登録チェック
		if( GrStr.isBlank(haUserId) )throw new SRuntimeException("Eapp2017");

		if( !GrStr.isBlank(this.coLoginUrl) ){
		//ログインＵＲＬ存在チェック
		if(this.companyLogic.chkCoLoginUrl(this.coLoginUrl))throw new SRuntimeException("Eapp2019");
		}
		//登録
		Integer companyCd = this.hmmn00101Logic.doInsert(this);

		// 11/01/31 ootsubo リライトによる運用を廃止。
//		if( !GrStr.isBlank(this.coLoginUrl) ){
//			//外部コマンドセット(新規登録)
//			String[] args = {"/etc/httpd/vhosts/comadd.sh", this.coLoginUrl , String.valueOf( companyCd ) };
//			//外部コマンド実行
//			String[] re = Hmmn001Logic.execCommand( args );
//			//ログインＵＲＬ設定エラー
//			if( !GrStr.isBlank(re[1]) )throw new SRuntimeException("Eapp2018");
//
//			// 11/01/27 ootsubo
//			// hm11のcomadd.shの実行後、perlのsetuidを利用し、hmap01とhmap02のapacheを再起動する。
//		}

    	// 会社ごとのパーティションテーブル作成
    	this.hmmn00101Logic.createCompanyPartTables(companyCd);

		//一覧画面に遷移
		return Hmmn00100Page.class;
	}



	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}

//↓↓↓↓↓↓↓↓↓↓グループ企業↓↓↓↓↓↓↓↓↓↓

	/**
	 * 社名名onclickのダイナミックプロパティ
	 * @return
	 */
	public String getCoSyaMeiLinkOnclick(){

		String ret = null;

		//アプリ利用会社詳細ウインドウの呼び出しJavaScript関数を指定
		ret = HmConst.JS_CALL_COMPANY + "(" + this.companyGroupItems.get(this.companyGroupIndex).getCompanyCd() + ")";

		return ret;
	}

	/**
	 * グループ企業編集
	 */
	@TakeOver(type=TakeOverType.INCLUDE)
	public Class doComRef() {

		//一覧画面に遷移
		this.windowCtrl = "GROUP_WINDOW";

		return null;
	}

	/**
	 * 登録日付ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doRegDateSortAsc(){

		this.gkiSort = HmConst.SORT_REGDATE_ASC;

		// regDateの昇順でソート
		Collections.sort(this.companyGroupItems, new Comparator<CompanyDto>() {
			public int compare(CompanyDto tc1, CompanyDto tc2) {
				Timestamp tc1RegDate = tc1.getRegDate();
				Timestamp tc2RegDate = tc2.getRegDate();
				if (tc1RegDate.before(tc2RegDate)) {
					return -1;
				} else if (tc1RegDate.after(tc2RegDate)) {
					return 1;
				}
				return 0;
			}
		});

		return null;
	}

	/**
	 * 登録日付ソートボタン▼（降順）処理
	 * @return
	 */
	public Class doRegDateSortDesc(){

		this.gkiSort = HmConst.SORT_REGDATE_DESC;

		// regDateの降順でソート
		Collections.sort(this.companyGroupItems, new Comparator<CompanyDto>() {
			public int compare(CompanyDto tc1, CompanyDto tc2) {
				Timestamp tc1RegDate = tc1.getRegDate();
				Timestamp tc2RegDate = tc2.getRegDate();
				if (tc1RegDate.after(tc2RegDate)) {
					return -1;
				} else if (tc1RegDate.before(tc2RegDate)) {
					return 1;
				}
				return 0;
			}
		});

		return null;
	}

	/**
	 * 社名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doCoSyaMeiSortAsc(){

		this.gkiSort = HmConst.SORT_CO_SYAMEI_ASC;

		// kyaNameの昇順でソート
		Collections.sort(this.companyGroupItems, new Comparator<CompanyDto>() {
			public int compare(CompanyDto tc1, CompanyDto tc2) {
				String tc1Name = tc1.getCoSyaMei();
				String tc2Name = tc2.getCoSyaMei();
				if (tc1Name.compareTo(tc2Name) < 0) {
					return -1;
				} else if (tc1Name.compareTo(tc2Name) > 0) {
					return 1;
				}
				return 0;
			}
		});

		return null;
	}

	/**
	 * 社名ソートボタン▼（降順）処理
	 * @return
	 */
	public Class doCoSyaMeiSortDesc() throws Exception {

		this.gkiSort = HmConst.SORT_CO_SYAMEI_DESC;

		// kyaNameの降順順でソート
		Collections.sort(this.companyGroupItems, new Comparator<CompanyDto>() {
			public int compare(CompanyDto tc1, CompanyDto tc2) {
				String tc1Name = tc1.getCoSyaMei();
				String tc2Name = tc2.getCoSyaMei();
				if (tc1Name.compareTo(tc2Name) < 0) {
					return 1;
				} else if (tc1Name.compareTo(tc2Name) > 0) {
					return -1;
				}
				return 0;
			}
		});

		return null;
	}



	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(グループ企業)
	 * @return　cssのクラス名
	 */
	public String getCompanyGrouprow_1StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getCompanyGrouprow_2StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getCompanyGrouprow_3StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getCompanyGrouprow_4StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getCompanyGrouprow_5StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getCompanyGrouprow_6StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 *  グループ企業（社名）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoSyaMeiTpTitle() {
		return this.companyGroupItems.get(this.companyGroupIndex).getCoSyaMei();
	}

	/**
	 *  グループ企業（住所）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoAddTpTitle() {
		return this.companyGroupItems.get(this.companyGroupIndex).getCoAddress();
	}

	/**
	 *  グループ企業（当社担当者名)ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoTaNameTpTitle() {
		return this.companyGroupItems.get(this.companyGroupIndex).getCoTaName();
	}

	/**
	 * 登録日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoRegDateSortAscDisabled(){

		if(HmConst.SORT_REGDATE_ASC.equals(this.gkiSort)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 登録日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoRegDateSortDescDisabled(){

		if(HmConst.SORT_REGDATE_DESC.equals(this.gkiSort)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 社名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoSyaMeiSortAscDisabled(){

		if(HmConst.SORT_CO_SYAMEI_ASC.equals(this.gkiSort)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 社名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoSyaMeiSortDescDisabled(){

		if(HmConst.SORT_CO_SYAMEI_DESC.equals(this.gkiSort)){
			return true;
		}else{
			return false;
		}
	}
//	↑↑↑↑↑↑↑↑グループ企業一覧↑↑↑↑↑↑↑↑↑↑↑

}
