/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn001;


import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KeiyakuAnnounceMailAddressDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;
import jp.co.groony.hm.dto.UserConnectionDto;
import jp.co.groony.hm.logic.HmKeiyakuHoukokuLogic;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 顧客登録(アプリ購入会社)
 * @author matuda
 *
 */
public class Hmmn00102Page extends Hmmn001Page {

	/**
	 * 契約報告共通ロジック
	 */
	public HmKeiyakuHoukokuLogic hmKeiyakuHoukokuLogic;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 担当営業名
	 */
	@PageScope
	public String coTaName;
	/**
	 * 契約区分名
	 */
	 @PageScope
	public String coKeiyakuKbnName;
	/**
	 * 会社名
	 */
	@SubapplicationScope
	public String coSyaMei;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	public String coFurigana;
	/**
	 * 会員向け会社名
	 */
	@SubapplicationScope
	public String coKaiinSyaMei;
	/**
	 * 頭文字
	 */
	@SubapplicationScope
	public String coKashira;
	/**
	 * 郵便番号
	 */
	@PageScope
	public String coPostNo;
	/**
	 * 住所
	 */
	@PageScope
	public String coAddress;
	/**
	 * 業種名
	 */
	 @PageScope
	public String coGyousyuName;
	/**
	 * 電話番号
	 */
	 @PageScope
	public String mCoTel;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	public String coMailAddress;
	/**
	 * WEBログインルート
	 */
	@SubapplicationScope
	public String hmLoginRoot;
	/**
	 * ログインＵＲＬ
	 */
	@SubapplicationScope
	public String coLoginUrl;
	/**
	 * 備考
	 */
	@SubapplicationScope
	public String coBikou;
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
	@SubapplicationScope
	public List<ServiceCategoryDto> kounyuServiceCatItems;
	/**
	 * 購入販売促進アプリサービス合計金額
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public Integer kounyuServicSumPrice;
	/**
	 * 購入販売促進アプリサービス合計金額割引後
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public Integer kounyuServicSumPriceOff;
	/**
	 * 基本アプリサービス割引金額
	 */
	@SubapplicationScope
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
	@SubapplicationScope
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
	 * 登録日付Ｍ
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp mRegDate;

	/**
	 * 契約種別
	 */
	@SubapplicationScope
	public String khKeiyakuSyubetu;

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
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 一覧表示項目（顧客名表示用）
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
	 * グループ企業ソート
	 */
	@PageScope
	public String gkiSort;

	//↑↑↑↑↑↑↑グループ企業一覧↑↑↑↑↑↑↑↑

	/**
	 * 詳細確認リンク表示
	 */
	@PageScope
	public boolean isDispConfirmLink;

/*----------------------------------------------*/
/* ログイン履歴									*/
/*----------------------------------------------*/
	/**
	 * ログイン情報リスト
	 */
	@PageScope
	public List<UserConnectionDto> userConnectionItems;

	/**
	 * ログイン日時
	 */
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp loginDate;

	/**
	 * ログインユーザ名
	 */
	public String loginUserName;

	/**
	 * userAgent
	 */
	public String userAgent;



/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 存在チェック用の変更前社名
	 */
	@SubapplicationScope
	public String coSyaMeiOld;
	/**
	 * 契約区分
	 */
	 @SubapplicationScope
	public String coKeiyakuKbn;
	/**
	 * 業種コード
	 */
	@SubapplicationScope
	public String coGyousyuCd;
	/**
	 * 会社コード(一覧からのパラメーター)
	 */
	@SubapplicationScope
	public Integer companyCd;
	/**
	 * 郵便番号1(編集画面用)
	 */
	@SubapplicationScope
	public String coPostNo1;
	/**
	 * 郵便番号2(編集画面用)
	 */
	@SubapplicationScope
	public String coPostNo2;
	/**
	 * 都道府県コード
	 */
	@SubapplicationScope
	public String coAddCd;
	/**
	 * 住所1(編集画面用)
	 */
	@SubapplicationScope
	public String coAddress1;
	/**
	 * 住所2(編集画面用)
	 */
	@SubapplicationScope
	public String coAddress2;
	/**
	 * 住所3(編集画面用)
	 */
	@SubapplicationScope
	public String coAddress3;
	/**
	 * 電話番号1(編集画面用)
	 */
	@SubapplicationScope
	public String coTel1;
	/**
	 * 電話番号2(編集画面用)
	 */
	@SubapplicationScope
	public String coTel2;
	/**
	 * 電話番号3(編集画面用)
	 */
	@SubapplicationScope
	public String coTel3;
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
	@SubapplicationScope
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
	 * 決裁者編集画面保持：電話番号(表示用)
	 */
	@SubapplicationScope
	public String coKetTel;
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
	 * 決裁者編集画面保持：携帯電話番号(表示用)
	 */
	@SubapplicationScope
	public String coKetMTel;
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
	@SubapplicationScope
	public Date coKetRegDate;
	/**
	 * アプリケーション利用アカウント数
	 */
	@SubapplicationScope
	public Integer coAppAccunt;
	/**
	 * メールＢＯＸサイズ
	 */
	@SubapplicationScope
	public Integer coMailBoxSize;
	/**
	 * アプリケーション数(アカウント数)
	 */
	@SubapplicationScope
	public Integer coMailAppCnt;
	/**
	 * メールフォルダ数
	 */
	@SubapplicationScope
	public Integer coMailFolderCnt;
	/**
	 * グループ
	 */
	@SubapplicationScope
	public boolean coAppGroup;
	/**
	 * メルマガ配信追加購入の総購入数
	 */
	@SubapplicationScope
	public Integer coMgKounyuCnt;
	/**
	 * メルマガ総配信数
	 */
	@SubapplicationScope
	public Integer coMgTotalSendcnt;
	/**
	 * 顧客管理レコード数
	 */
	@SubapplicationScope
	public Integer coKokyakuRecordCnt;
	/**
	 * 店舗数
	 */
	@SubapplicationScope
	public Integer coTenpoCnt;
	/**
	 * POS端末数
	 */
	@SubapplicationScope
	public Integer coPosTermCnt;
	/**
	 * 顧客営業コード
	 */
	@SubapplicationScope
	public String coTaEigyoCd;
	/**
	 * 登録ユーザ
	 */
	@SubapplicationScope
	public String regUser;
	/**
	 * 更新ユーザ
	 */
	@SubapplicationScope
	public String updUser;
	/**
	 * 更新日付
	 */
	@SubapplicationScope
	public Timestamp updDate;
	/**
	 * 販売促進アプリユーザー登録者(担当者)
	 */
	@SubapplicationScope
	public String haUserRegUser;
	/**
	 * 販売促進アプリユーザー登録日(担当者)
	 */
	@SubapplicationScope
	public Timestamp haUserRegDate;
	/**
	 * 販売促進アプリユーザー更新日(担当者)
	 */
	@SubapplicationScope
	public Timestamp haUserUpdDate;
	/**
	 * 担当者変更前DTO
	 */
	@SubapplicationScope
	public HansokuUserDto huDtoOld;


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 削除表示
	 */
	@SubapplicationScope
	public boolean delDispFlg;
	/**
	 * 割引フラグ
	 */
	@SubapplicationScope
	public boolean waribikiFlg;
	/**
	 * ログインＵＲＬリンクフラグ
	 */
	@PageScope
	public boolean goCoLoginUrlFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00102Logic hmmn00102Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize()throws Exception {

		//画面入力パラメータチェック
		if(null == this.companyCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		CompanyDto coDto = this.hmmn00102Logic.companySelectById( this.companyCd );
		// 責任者ユーザを取得
		this.huDtoOld = this.hmmn00102Logic.hansokuUserSelectByCompanyCd(this.companyCd);
		//WEBログインルート取得
		this.hmLoginRoot = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);
		//テーブルDTOからページ情報を設定する
		this.hmmn00102Logic.setPageInfo(this, coDto, huDtoOld);
		//購入サービスカテゴリー
		this.kounyuServiceCatItems = this.hmmn00102Logic.getKounyuService( this.companyCd);
		//購入サービス合計金額取得
		this.kounyuServicSumPrice = this.hmmn00102Logic.sumPrice(this.kounyuServiceCatItems);

		// 2010/11/24 hamada add
		// 現在割引は行っていない
//		//割引金額取得
//		this.priceOff = this.hmCommonLogic.getIntegerParam(null, null, "servic.price.off");
//		if( 0 < this.priceOff && this.hmmn00102Logic.waribikiFlg(this.companyCd) ){
//			//追加でアプリ購入時
//			this.kounyuServicSumPriceOff = this.kounyuServicSumPrice - this.priceOff;
//			//合計金額より割引が大き場合は0をセット
//			if( 0 > this.kounyuServicSumPriceOff )this.kounyuServicSumPriceOff = 0;
//			this.waribikiFlg = true;
//
//		}else{
//			//追加でアプリ追加されていない場合
//			this.waribikiFlg = false;
//		}
		this.priceOff = 0;
		this.waribikiFlg = false;

		//購入履歴取得
		this.kounyuRirekiItems = this.hmmn00102Logic.getKounyuRireki(this.companyCd,this.priceOff);

		//グループ企業取得
		this.companyGroup();

		// 契約情報送信先メールアドレス取得
		this.getKeiyakuAnnounceMailAddress();

		// ログイン履歴取得
		this.userConnectionItems = this.hmmn00102Logic.getUserConnectionList( this.companyCd );

		return null;
	}

	/**
	 * グループ企業取得
	 */
	public void companyGroup(){

		//初期表示名前の昇順
		if( GrStr.isBlank(this.gkiSort) )this.gkiSort = HmConst.SORT_CO_SYAMEI_ASC;
		//社名カットサイズの取得
		Integer coSyaMeiCutSize = this.hmCommonLogic.getIntegerParam(null, null, "hmmn00150If.coSyaMei.cutsize");
		//住所カットサイズの取得
		Integer coAddCutSize = this.hmCommonLogic.getIntegerParam(null, null, "hmmn00150If.coAdd.cutsize");
		//営業当者名カットサイズの取得
		Integer coTaNameCutSize = this.hmCommonLogic.getIntegerParam(null, null, "hmmn00150If.coTaEigyoName.cutsize");

		//グループ企業
		this.companyGroupItems = this.hmmn00102Logic.companyGroup( this.companyCd, coSyaMeiCutSize, coAddCutSize, coTaNameCutSize,gkiSort);

	}

	/**
	 * 契約情報送信先メールアドレス取得
	 */
	private void getKeiyakuAnnounceMailAddress() {

		List<KeiyakuAnnounceMailAddressDto> list =
			this.hmmn00102Logic.selectKeiyakuAnnounceMailAddress( this.companyCd );

		if( 0 < list.size() && null != list.get( 0 ) ) {
			this.keiyakuAnnounceMailTo1 =
				((KeiyakuAnnounceMailAddressDto)list.get( 0 )).getKamaMailAddress();
		}

		if( 1 < list.size() && null != list.get( 1 ) ) {
			this.keiyakuAnnounceMailTo2 =
				((KeiyakuAnnounceMailAddressDto)list.get( 1 )).getKamaMailAddress();
		}

		if( 2 < list.size() && null != list.get( 2 ) ) {
			this.keiyakuAnnounceMailTo3 =
				((KeiyakuAnnounceMailAddressDto)list.get( 2 )).getKamaMailAddress();
		}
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
	 * 利用開始メールを送信
	 * @return
	 */
	public Class doLoginMail() throws IOException {

		//宛先
		List<String> mailRecList = new ArrayList<String>();
		if( false == GrStr.isBlank( keiyakuAnnounceMailTo1 ) ) {
			mailRecList.add( keiyakuAnnounceMailTo1 );
		}
		if( false == GrStr.isBlank( keiyakuAnnounceMailTo2 ) ) {
			mailRecList.add( keiyakuAnnounceMailTo2 );
		}
		if( false == GrStr.isBlank( keiyakuAnnounceMailTo3 ) ) {
			mailRecList.add( keiyakuAnnounceMailTo3 );
		}

		//利用開始メール送信
		this.hmKeiyakuHoukokuLogic.mailSendKeiyakuInfo(
				mailRecList,
				this.coSyaMei,
				this.coLoginUrl,
				this.haUserId,
				this.haPass,
				HmConst.KEIYAKU_MAIL_DATE_TODAY,
				HmConst.KEIYAKU_NEW_MAIL_SUBJECT,
				HmConst.KEIYAKU_NEW_MAIL_BODY,
				null,
				this.companyCd
				);

		//throw new SRuntimeException( "Iapp2011" );
		FacesMessageUtil.addInfoMessage("Iapp2011");

		//自画面に戻る
		return null;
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
	 * 変更画面遷移
	 * @return
	 */
	public Class doHmmn00103() {

		//変更画面に遷移
		return Hmmn00103Page.class;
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
	 * 担当者編集画面遷移
	 * @return
	 */
	public Class doHmmn00105() {

		//決裁担当者編集画面に遷移
		return Hmmn00105Page.class;
	}
	/**
	 * 担当者編集画面遷移
	 * @return
	 */
	public Class doHmmn00106() {

		//決裁担当者編集画面に遷移
		return Hmmn00106Page.class;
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
	public String getKounyuServiceCatrow_3StyleClass() {
		return (kounyuServiceCatIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 契約種別名表示
	 * @return
	 */
	public String getKeiyakuSyubetuString() {
		String strRet = "";
		if (kounyuServiceCatItems != null) {
			strRet = this.hmCommonLogic.getItemName(HmConst.HCD_KH_KEIYAKU_SYUBETU
					,GrStr.nullChanged(kounyuServiceCatItems.get(kounyuServiceCatIndex).getKeiyakuSyubetu(),""));
		}
		return	strRet = GrStr.nullChanged(strRet,"オプション");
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
	 * ログインＵＲＬにリンクgoCoLoginUrl
	 * get + 先頭大文字にしてId名　＋Href
	 */
	  public String getGoCoLoginUrlHref() {
	    return this.hmLoginRoot + this.coLoginUrl;
	  }

//	↓↓↓↓↓↓↓↓グループ企業一覧↓↓↓↓↓↓↓↓↓↓↓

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
	 * 登録日付ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doRegDateSortAsc(){

		this.gkiSort = HmConst.SORT_REGDATE_ASC;
		//グループ企業取得
		this.companyGroup();
		return null;
	}

	/**
	 * 登録日付ソートボタン▼（降順）処理
	 * @return
	 */
	public Class doRegDateSortDesc(){

		this.gkiSort = HmConst.SORT_REGDATE_DESC;
		//グループ企業取得
		this.companyGroup();
		return null;
	}

	/**
	 * 社名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doCoSyaMeiSortAsc(){

		this.gkiSort = HmConst.SORT_CO_SYAMEI_ASC;
		//グループ企業取得
		this.companyGroup();
		return null;
	}

	/**
	 * 社名ソートボタン▼（降順）処理
	 * @return
	 */
	public Class doCoSyaMeiSortDesc() throws Exception {

		this.gkiSort = HmConst.SORT_CO_SYAMEI_DESC;
		//グループ企業取得
		this.companyGroup();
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

	/**
	 * ログインユーザがメンテナンスかどうかの判断
	 */
	public boolean isMainte() {

		return HmConst.TANTOU_ROLE_KBN_MAINTE.equals( this.tantouEigyouDto.getTaRole());
	}

}
