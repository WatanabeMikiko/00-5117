/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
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
 * 顧客編集(アプリ購入会社)
 * @author matuda
 *
 */
public class Hmmn00103Page extends Hmmn001Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 担当営業コード
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	public String coTaEigyoCd;
	/**
	 * 契約区分
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	public String coKeiyakuKbn;
	/**
	 * 会社名
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	@Length(maximum=200, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0022",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String coSyaMei;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	@Length(maximum=200, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　]*$", target="doOnceUpdate")
	public String coFurigana;
	/**
	 * 頭文字
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	@Length(maximum=1, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0018",pattern = "^[ぁ-ん]*$", target="doOnceUpdate")
	public String coKashira;
	/**
	 * 会員向け会社名
	 */
	@SubapplicationScope
	@Length(maximum=200, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0040",pattern = HmConst.PATTERN_ZENKAKU , target="doOnceUpdate")
	public String coKaiinSyaMei;
	/**
	 * 郵便番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceUpdate")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceUpdate")
	public String coPostNo1;
//	/**
//	 * 郵便番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceUpdate")
//	@RegularExpression(messageId="Eapp0020",pattern = "[0-9]+" , target="doOnceUpdate")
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
	@Length(maximum=50, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String coAddress1;
	/**
	 * 住所2(区番地建物)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String coAddress2;
	/**
	 * 住所3(予備)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String coAddress3;
	/**
	 * 業種
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	public String coGyousyuCd;
	/**
	 * 電話番号(市外局番)
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceUpdate")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceUpdate")
	public String coTel1;
//	/**
//	 * 電話番号(市内局番)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceUpdate")
//	public String coTel2;
//	/**
//	 * 電話番号(加入者番号)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceUpdate")
//	public String coTel3;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	@Email(target="doOnceUpdate", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doOnceUpdate")
	public String coMailAddress;
	/**
	 * ログインＵＲＬ
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0023",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doOnceInsert")
	public String coLoginUrl;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=2000, target="doOnceUpdate")
	public String coBikou;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 担当営業リスト
	 */
	@PageScope
	public List coTaEigyoCdItems;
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
	 * 登録日付
	 */
	@PageScope
	public String coRegDate;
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
	 * 購入販売促進アプリサービのIndex
	 */
	 @PageScope
	public int kounyuServiceCatIndex;
	/**
	 * 購入販売促進アプリサービスリスト
	 */
	 @PageScope
	public List<ServiceCategoryDto> kounyuServiceCatItems;
	/**
	 * 購入販売促進アプリサービス合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer kounyuServicSumPrice;
	/**
	 * 購入販売促進アプリサービス合計金額割引後
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer kounyuServicSumPriceOff;
	/**
	 * 基本アプリサービス割引金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer priceOff;
	/**
	 * 購入販売促進アプリサービス(カテゴリーコード)
	 */
	 @PageScope
	public String serviceCatCd;
	/**
	 * 購入販売促進アプリサービス(区分)
	 */
	 @PageScope
	public String serviceKbn;
	/**
	 * 購入販売促進アプリサービス(カテゴリー名)
	 */
	 @PageScope
	public String serviceCatName;
	/**
	 * 購入販売促進アプリサービス(価格)
	 */
	 @PageScope
	 @NumberConverter(pattern="#,##0")
	public Integer servicePrice;
	/**
	 * 価格表示フラグ
	 */
	 @PageScope
	public boolean priceFlg;
	/**
	 * 購入履歴のIndex
	 */
	 @PageScope
	public int kounyuRirekiIndex;
	/**
	 * 購入履歴リスト
	 */
	 @PageScope
	public List<MonthlyDto> kounyuRirekiItems;
	/**
	 * 表示月
	 */
	 @PageScope
	public String dispMonth;
	/**
	 * 合計金額
	 */
	 @PageScope
	 @NumberConverter(pattern="#,##0")
	public Integer goukeiPrice;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp mRegDate;
	/**
	 * WEBログインルート
	 */
	@PageScope
	public String hmLoginRoot;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 存在チェック用の変更前社名
	 */
	@PageScope
	public String coSyaMeiOld;
	/**
	 * 存在チェック用の変更前ログインＵＲＬ
	 */
	@PageScope
	public String coLoginUrlOld;
	/**
	 * 会社コード(一覧からのパラメーター)
	 */
	@SubapplicationScope
	public Integer companyCd;
	/**
	 * 担当編集画面保持：ユーザーＩＤ
	 */
	@SubapplicationScope
	public String haUserId;
	/**
	 * 担当編集画面保持：ユーザーＩＤ(変更前)
	 */
	@SubapplicationScope
	public String haUserIdOld;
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
	 * 担当編集画面保持：担当者性別
	 */
	@SubapplicationScope
	public String coTanSex;
	/**
	 * 担当編集画面保持：担当者役職
	 */
	@SubapplicationScope
	public String coTanYaku;
	/**
	 * 担当編集画面保持：担当者登録日付
	 */
	@PageScope
	public Date coTanRegDate;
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
	 * 決裁者編集画面保持：性別
	 */
	@SubapplicationScope
	public String coKetSex;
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
	 * 決裁者編集画面保持：決裁者登録日付
	 */
	@PageScope
	public Date coKetRegDate;
	/**
	 * アプリケーション利用アカウント数
	 */
	@PageScope
	public Integer coAppAccunt;
	/**
	 * メールＢＯＸサイズ
	 */
	@PageScope
	public Integer coMailBoxSize;
	/**
	 * アプリケーション数(アカウント数)
	 */
	@PageScope
	public Integer coMailAppCnt;
	/**
	 * メールフォルダ数
	 */
	@PageScope
	public Integer coMailFolderCnt;
	/**
	 * グループ
	 */
	@PageScope
	public boolean coAppGroup;
	/**
	 * メルマガ配信追加購入の総購入数
	 */
	@PageScope
	public Integer coMgKounyuCnt;
	/**
	 * メルマガ総配信数
	 */
	@PageScope
	public Integer coMgTotalSendcnt;
	/**
	 * 顧客管理レコード数
	 */
	@PageScope
	public Integer coKokyakuRecordCnt;
	/**
	 * 店舗数
	 */
	@PageScope
	public Integer coTenpoCnt;
	/**
	 * POS端末数
	 */
	@PageScope
	public Integer coPosTermCnt;
	/**
	 * 登録ユーザ
	 */
	@PageScope
	public String regUser;
	/**
	 * 更新ユーザ
	 */
	@PageScope
	public String updUser;
	/**
	 * 更新日付
	 */
	@PageScope
	public Timestamp updDate;
	/**
	 * 販売促進アプリユーザー登録者(担当者)
	 */
	@PageScope
	public String haUserRegUser;
	/**
	 * 販売促進アプリユーザー登録日(担当者)
	 */
	@PageScope
	public Timestamp haUserRegDate;
	/**
	 * 販売促進アプリユーザー更新日(担当者)
	 */
	@PageScope
	public Timestamp haUserUpdDate;
	/**
	 * 担当者変更前DTO
	 */
	@SubapplicationScope
	public HansokuUserDto huDtoOld;

//	↓↓↓↓↓グループ企業一覧↓↓↓↓↓↓↓↓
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

//	↑↑↑↑↑↑↑グループ企業一覧↑↑↑↑↑↑↑↑

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 更新フラグ(戻る画面判断)
	 */
	@SubapplicationScope
	public boolean upDateFlg = true;
	/**
	 * 削除表示
	 */
	@PageScope
	public boolean delDispFlg;
	/**
	 * 割引フラグ
	 */
	@PageScope
	public boolean waribikiFlg;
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
	public transient Hmmn00103Logic hmmn00103Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize()throws Exception {

		//画面入力パラメータチェック
		if(null == this.companyCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmmn00103Page.class;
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
		this.coTaEigyoCdItems =
			this.hmTantouEigyouLogic.getTaEigyouList(null);

		return null;
	}

	/**
	 * 描画前処理
	 */
	public Class prerender() {
		CompanyDto dto = this.hmmn00103Logic.companySelectById(this.companyCd);
		//社名（更新前）を設定
		this.coSyaMeiOld = dto.getCoSyaMei();
		//ログインＵＲＬ（更新前）を設定
		this.coLoginUrlOld = dto.getCoLoginUrl();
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
	 * アプリ購入会社更新トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_001 + ",companyCd")
	public Class doOnceUpdate()throws Exception {
		//担当者登録チェック
		if( GrStr.isBlank(haUserId) )throw new SRuntimeException("Eapp2017");

		//ログインＵＲＬのチェック
		if( !GrStr.isBlank(this.coLoginUrl) && !this.coLoginUrl.equals(this.coLoginUrlOld) ){
			if(this.companyLogic.chkCoLoginUrl(this.coLoginUrl))throw new SRuntimeException("Eapp2019");
		}
		//更新
		this.hmmn00103Logic.doUpdate(this);

		// 11/01/31 ootsubo リライトによる運用を廃止。
//		//削除は切断されない
//		if( !GrStr.isBlank(this.coLoginUrlOld) && GrStr.isBlank(this.coLoginUrl)
//				|| ( !GrStr.isBlank(this.coLoginUrlOld) && !GrStr.isBlank(this.coLoginUrl) && !this.coLoginUrlOld.equals(this.coLoginUrl) )){
//			//外部コマンド削除
//			String[] args = {"/etc/httpd/vhosts/comdel.sh", this.coLoginUrlOld };
//			//外部コマンド実行
//			String[] re = Hmmn001Logic.execCommand( args );
//			//ログインＵＲＬ設定エラー
//			if( !GrStr.isBlank(re[1]) )throw new SRuntimeException("Eapp2018");
//		}
//
//		if( !GrStr.isBlank(this.coLoginUrl) && !this.coLoginUrl.equals(this.coLoginUrlOld)){
//			//外部コマンドセット(新規登録)
//			String[] args = {"/etc/httpd/vhosts/comadd.sh", this.coLoginUrl , String.valueOf( this.companyCd ) };
//			//外部コマンド実行
//			String[] re = Hmmn001Logic.execCommand( args );
//			//ログインＵＲＬ設定エラー
//			if( !GrStr.isBlank(re[1]) )throw new SRuntimeException("Eapp2018");
//		}

		//詳細画面に遷移
		return Hmmn00102Page.class;

	}

	/**
	 * 販売促進アプリ購入会社の削除
	 * 販売促進ユーザーの削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_001)
	public Class doOnceDelete()
	throws Exception{

		//削除
		this.hmmn00103Logic.deleteById(this);

		// 11/01/31 ootsubo リライトによる運用を廃止。
//		if( !GrStr.isBlank(this.coLoginUrlOld) ){
//			//外部コマンド削除
//			String[] args = {"/etc/httpd/vhosts/comdel.sh", this.coLoginUrlOld };
//			//外部コマンド実行
//			String[] re = Hmmn001Logic.execCommand( args );
//			//ログインＵＲＬ設定エラー
//			if( !GrStr.isBlank(re[1]) )throw new SRuntimeException("Eapp2018");
//		}

		//会社ごとのパーティションテーブルを削除
		this.hmmn00103Logic.deleteCompanyPartTables(this.companyCd);

		//一覧画面に遷移
		return Hmmn00100Page.class;
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(取引サービス)
	 * @return　cssのクラス名
	 */
	public String getKounyuServiceCatrow_1StyleClass() {
		return (kounyuServiceCatIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getKounyuServiceCatrow_2StyleClass() {
		return (kounyuServiceCatIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(購入履歴)
	 * @return　cssのクラス名
	 */
	public String getKounyuRirekirow_1StyleClass() {
		return (kounyuRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getKounyuRirekirow_2StyleClass() {
		return (kounyuRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getKounyuRirekirow_3StyleClass() {
		return (kounyuRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}

	/**
     * ダイナミックプロパティdoOnceDelete
     * @return
     */
    public boolean getDoOnceDeleteDisabled() {

    	if(this.delDispFlg){
    		 return false;
    	}else{
    		 return true;
    	}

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

		//ソート初期化
		this.gkiSort = null;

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

	/**
	 * POSを契約している
	 * @return true:契約している、false：契約していない
	 */
	public boolean isKeiyakuServicePos() {

		return companyLogic.isKeiyakuService(this.companyCd, HmConst.SERVICE_CD_POS);
	}
}
