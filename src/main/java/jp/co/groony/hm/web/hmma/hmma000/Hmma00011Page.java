/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma000;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DisKojinKokyakuItemDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.SendMgControlExpDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmma.hmma017.KokyakuKanriGroupLinkRowDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 顧客個人詳細
 * @author matuda
 *
 */
public class Hmma00011Page extends Hmma0001Page{

/*----------------------------------------------*/
/* 親画面との連携項目							*/
/*----------------------------------------------*/
		/**
		 * 顧客コード(選択中の顧客コード)
		 */
		@PageScope
		public Integer kokyakuCd;
		/**
		 * ビュー区分（メルマガビュー、DMビューなど）
		 */
		@PageScope
		public Integer viewKbn;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01703";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	//↓↓↓↓↓↓↓表示のみ↓↓↓↓↓↓↓↓↓

	/**
	 * 担当者名
	 */
	@PageScope
	public String mHaUserName;

	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp mRegDate;

	/**
	 * 郵便番号
	 */
	@PageScope
	public String kyaPostNo;
	/**
	 * 都道府県名
	 */
	@PageScope
	public String kyaAddDsp;
	/**
	 * 住所
	 */
	@PageScope
	public String kyaAddressDsp;
	/**
	 * 年代
	 */
	@PageScope
	public String kyaNendaiDsp;
	/**
	 * 勤務先郵便番号
	 */
	@PageScope
	public String kyaKinmuSakiPostDsp;
	/**
	 * 勤務先住所
	 */
	@PageScope
	public String kyaKinmuSakiAddDsp;
	/**
	 * 勤務先電話番号
	 */
	@PageScope
	public String kyaKinmuSakiTelDsp;
	/**
	 * 電話番号
	 */
	@PageScope
	public String kyaTelDsp;
	/**
	 * 携帯電話番号
	 */
	@PageScope
	public String kyaMTelDsp;
	/**
	 * FAX番号
	 */
	@PageScope
	public String kyaFaxDsp;
	/**
	 * 当社担当名
	 */
	@PageScope
	public String haUserName;
	/**
	 * メールアドレス区分名
	 */
	@PageScope
	public String makKbnDsp;
	/**
	 * 顧客グループリスト
	 */
	@PageScope
	public List<KokyakuKanriGroupLinkRowDto> kokyakuKanriGroupLinkRowItems;
	/**
	 * 顧客グループ一覧列
	 */
	@PageScope
	public KokyakuKanriGroupLinkRowDto kokyakuKanriGroupLinkRow;
	/**
	 * 顧客グループ一覧行リスト
	 */
	@PageScope
	public List<KokyakuKanriGroupLinkDto> kokyakuKanriGroupLinkColItems;
	/**
	 * 顧客グループ一覧行
	 */
	@PageScope
	public KokyakuKanriGroupLinkDto kokyakuKanriGroupLinkCol;
	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;
	/**
	 * 性別
	 */
	@PageScope
	public String kyaSexDsp;
	/**
	 * 血液型
	 */
	@PageScope
	public String kyaBtypeDsp;
	/**
	 * 職業
	 */
	@PageScope
	public String kyaSyokugyoDsp;
	/**
	 * DM宛先住所 個人：1　勤務先：2
	 */
	@PageScope
	public String dmAddressKbnDsp;
	//↑↑↑↑↑↑↑表示のみ↑↑↑↑↑↑↑↑↑

	//↓↓↓↓↓↓↓ＤＢ項目↓↓↓↓↓↓↓↓↓

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	public String kyaFurigana;
	/**
	 * 敬称
	 */
	@SubapplicationScope
	public String kyaKeisyo;
	/**
	 * 生年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Date kyaBirthday;
	/**
	 * ホームページURL
	 */
	@SubapplicationScope
	public String kyaHpUrl;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	public String kyaMailAddress;
	/**
	 * メルマガ購読フラグ
	 */
	@SubapplicationScope
	public boolean mgFlg;
	/**
	 * アンケート通知フラグ
	 */
	@SubapplicationScope
	public boolean enqFlg;
	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kyaKaiinNo;
	/**
	 * 勤務先名
	 */
	@SubapplicationScope
	public String kyaKinmuSakiMei;
	/**
	 * 部署名
	 */
	@SubapplicationScope
	public String kyaBsyo;
	/**
	 * 役職名
	 */
	@SubapplicationScope
	public String kyaYakusyoku;
	/**
	 * 連名１(姓)
	 */
	@SubapplicationScope
	public String kyaRenmei1Sei;
	/**
	 * 連名１(名)
	 */
	@SubapplicationScope
	public String kyaRenmei1Mei;
	/**
	 * 連名２(姓)
	 */
	@SubapplicationScope
	public String kyaRenmei2Sei;
	/**
	 * 連名２(名)
	 */
	@SubapplicationScope
	public String kyaRenmei2Mei;
	/**
	 * 連名３(姓)
	 */
	@SubapplicationScope
	public String kyaRenmei3Sei;
	/**
	 * 連名３(名)
	 */
	@SubapplicationScope
	public String kyaRenmei3Mei;
	/**
	 * 連名４(姓)
	 */
	@SubapplicationScope
	public String kyaRenmei4Sei;
	/**
	 * 連名４(名)
	 */
	@SubapplicationScope
	public String kyaRenmei4Mei;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@TextareaSeparatorCharacterConverter
	public String kyaBikou;
	/**
	 * DM配信フラグ
	 */
	@SubapplicationScope
	public boolean kyaDmFlg;
	/**
	 * DM宛先住所 個人：1　勤務先：2
	 */
	@SubapplicationScope
	public String dmAddressKbn;
	/**
	 * DM宛先に勤務先名を表示フラグ
	 */
	@SubapplicationScope
	public boolean kyaKinmuSakiDmFlg;
	/**
	 * DM宛先に部署名を表示フラグ
	 */
	@SubapplicationScope
	public boolean kyaBsyoDmFlg;
	/**
	 * DM宛先に役職名を表示フラグ
	 */
	@SubapplicationScope
	public boolean kyaYakusyokuDmFlg;
	/**
	 * 登録日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 累計ポイント
	 */
	@SubapplicationScope
	public Integer kyaPoint;
	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String kyaPublicKaiinNo;


	//↑↑↑↑↑↑↑ＤＢ項目↑↑↑↑↑↑↑↑↑

	//↓↓↓↓↓↓↓↓メルマガ配信履歴↓↓↓↓↓↓↓↓
	/**
	 * メルマガ配信履歴のIndex
	 */
	@PageScope
	public int sendMgRirekiIndex;
	/**
	 * メルマガ配信履歴
	 */
	@PageScope
	public List<SendMgControlExpDto> sendMgRirekiItems;
	/**
	 * メルマガ配信履歴件数
	 */
	@PageScope
	public int sendMgRirekiCnt;

	/**
	 * ステップメール配信履歴のIndex
	 */
	@PageScope
	public int stepSendMgRirekiIndex;

	/**
	 * 配信顧客一覧項目（送信ステータス名称）
	 */
	@PageScope
	public String smcSendStatusName;

	/**
	 * ステップメール配信顧客一覧項目（送信ステータス名称）
	 */
	@PageScope
	public String stmcSendStatusName;

	/**
	 * メルマガ配信ステータス
	 */
	@PageScope
	public String smcSendStatus;
	/**
	 * メルマガ番号
	 */
	public Integer mgNo;
	/**
	 * 配信日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp smcSendDatetime;

	/**
	 * ステップメール配信日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp stmcSendDatetime;

	/**
	 * 文字数カット配信メルマガタイトル(Subject)
	 */
	@PageScope
	public String smgCutTitleDsp;

	/**
	 * ステップメール
	 * 文字数カット配信メルマガタイトル(Subject)
	 */
	@PageScope
	public String stmgCutTitleDsp;

	/**
	 * ステップメール
	 * 特定商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 購入回数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer kyaVisitCount;
	/**
	 * 最新購入・来店日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp kyaLastPurchaseDate;
	//↑↑↑↑↑↑↑↑メルマガ配信履歴↑↑↑↑↓↑↑↑

//	↓↓↓↓↓↓↓↓メールマガジンリスト↓↓↓↓↓↓↓↓↓
	/**
	 * メールマガジンリスト
	 */
	@PageScope
	public List<MailMagazineDto> mailMagazineItems;
	/**
	 * 配信先（アドレスＰＣ or 携帯）名称
	 */
	@PageScope
	public String mgTargetTaddName;
	/**
	 * セレクトフラグ
	 */
	@PageScope
	public boolean selectFlg;
	/**
	 * メルマガ名称
	 */
	@PageScope
	public String mgName;
//	↑↑↑↑↑↑↑↑メールマガジンリスト↑↑↑↑↑↑↑↑↑

	//↓↓↓↓↓↓↓↓売上履歴↓↓↓↓↓↓↓↓
	/**
	 * 売上履歴のIndex
	 */
	@PageScope
	public int uriageRirekiIndex;
//	/**
//	 * 売上履歴
//	 */
//	@PageScope
//	public List<UriageDto> uriageRirekiItems;
	/**
	 * 売上時間
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp uriTime;
	/**
	 * 文字数カットした売上商品名
	 */
	@PageScope
	public String uriCutGosNameDsp;
	/**
	 * 合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public long uriSum;
	/**
	 * 当社担当者名
	 */
	@PageScope
	public String uriTanName;
	/**
	 * 売上備考
	 */
	@PageScope
	public String uriNote;
	/**
	 * 売上商品表示フラグ
	 */
	@PageScope
	public boolean uriGosNameDspFlg;
	/**
	 * 備考表示フラグ
	 */
	@PageScope
	public boolean uriNoteDspFlg;
	/**
	 * 当社担当者表示フラグ
	 */
	@PageScope
	public boolean haUserIdDspFlg;
	//↑↑↑↑↑↑↑↑売上履歴↑↑↑↑↓↑↑↑

	/**
	 * メール配信対象除外フラグ
	 */
	@PageScope
	public boolean sendMailJyogaiFlg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 用途別顧客情報表示項目(個人）DTO
	 */
	@PageScope
	public DisKojinKokyakuItemDto itemDto;

	/**
	 * 顧客管理グループリンク情報
	 */
	@PageScope
	public List<KokyakuKanriGroupLinkDto> kkglDtoForUpd;

	/**
	 * ＰＯＳ管理システム情報
	 */
	@PageScope
	public PosSystemManageDto posSysDto;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客情報表示フラグ
	 */
	@PageScope
	public boolean kokyakuDspFlg;
	/**
	 * ホームページリンクフラグ
	 */
	@PageScope
	public boolean goKyaHpUrlFlg;
	/**
	 * 用途選択タイプ
	 */
	@PageScope
	public int selectYoutoType;
//	↓↓↓↓↓↓顧客用途選択フラグ↓↓↓↓↓↓↓
	/**
	 * 基本情報用選択フラグ
	 */
	@PageScope
	public boolean kihonnSelectFlg;
	/**
	 * ＤＭ用選択フラグ
	 */
	@PageScope
	public boolean dmSelectFlg;
	/**
	 * メルマガ用選択フラグ
	 */
	@PageScope
	public boolean mgSelectFlg;
	/**
	 * アンケート用選択フラグ
	 */
	@PageScope
	public boolean ankeitoSelectFlg;
	/**
	 * メールＰＲＯ用選択フラグ
	 */
	@PageScope
	public boolean mailProSelectFlg;
	/**
	 * 売上用選択フラグ
	 */
	@PageScope
	public boolean uriageSelectFlg;
	/**
	 * 基本・ＤＭ共通フラグ
	 */
	@PageScope
	public boolean kihonDmSelCommonFlg;
//	↑↑↑↑↑↑顧客用途選択フラグ↑↑↑↑↑↑↑

//	↓↓↓↓↓↓顧客用途表示フラグ↓↓↓↓↓↓↓
	/**
	 * ＤＭ用表示フラグ
	 */
	@PageScope
	public boolean dmDspFlg;
	/**
	 * メルマガ用表示フラグ
	 */
	@PageScope
	public boolean mgDspFlg;
	/**
	 * アンケート用表示フラグ
	 */
	@PageScope
	public boolean ankeitoDspFlg;
	/**
	 * メールＰＲＯ用表示フラグ
	 */
	@PageScope
	public boolean mailProDspFlg;
	/**
	 * 売上用表示フラグ
	 */
	@PageScope
	public boolean uriageDspFlg;

//	↑↑↑↑↑↑顧客用途表示フラグ↑↑↑↑↑↑↑

//	↓↓↓↓↓用途別情報表示項目フラグ↓↓↓↓↓
	/**
	 * 顧客グループ表示フラグ
	 */
	@PageScope
	public boolean dkoKokyakuGrp;

	/**
	 * 登録日付表示フラグ
	 */
	@PageScope
	public boolean dkoRegDate;

	/**
	 * 担当表示フラグ（当社担当）
	 */
	@PageScope
	public boolean dkoTantou;

	/**
	 * 氏名表示フラグ
	 */
	@PageScope
	public boolean dkoName;

	/**
	 * フリガナ表示フラグ
	 */
	@PageScope
	public boolean dkoFurigana;

	/**
	 * 敬称表示フラグ
	 */
	@PageScope
	public boolean dkoKeisyo;

	/**
	 * 性別表示フラグ
	 */
	@PageScope
	public boolean dkoSex;

	/**
	 * 血液型表示フラグ
	 */
	@PageScope
	public boolean dkoBType;

	/**
	 * 郵便番号表示フラグ
	 */
	@PageScope
	public boolean dkoPostNo;

	/**
	 * 都道府県表示フラグ
	 */
	@PageScope
	public boolean dkoAdd;

	/**
	 * 住所表示フラグ
	 */
	public boolean dkoAddress;

	/**
	 * 生年月日表示フラグ
	 */
	@PageScope
	public boolean dkoBirthday;

	/**
	 * 電話番号表示フラグ
	 */
	public boolean dkoTel;

	/**
	 * 携帯電話番号表示フラグ
	 */
	@PageScope
	public boolean dkoMTel;

	/**
	 * FAX番号表示フラグ
	 */
	public boolean dkoFax;

	/**
	 * ホームページURL表示フラグ
	 */
	@PageScope
	public boolean dkoHpUrl;

	/**
	 * メールアドレス表示フラグ
	 */
	@PageScope
	public boolean dkoMailAddress;

	/**
	 * 会員番号表示フラグ
	 */
	@PageScope
	public boolean dkoKaiinNo;

	/**
	 * 職業表示フラグ
	 */
	@PageScope
	public boolean dkoSyokugyo;

	/**
	 * 勤務先名表示フラグ
	 */
	@PageScope
	public boolean dkoKinmuSakiMei;

	/**
	 * 部署名表示フラグ
	 */
	@PageScope
	public boolean dkoBusyo;

	/**
	 * 役職表示フラグ
	 */
	@PageScope
	public boolean dkoYakus;

	/**
	 * 勤務先住所表示フラグ
	 */
	@PageScope
	public boolean dkoKinmuSakiAdd;

	/**
	 * 勤務先電話番号表示フラグ
	 */
	@PageScope
	public boolean dkoKinmuSakiTel;

	/**
	 * 備考表示フラグ
	 */
	@PageScope
	public boolean dkoBikou;

//	↑↑↑↑↑用途別情報表示項目フラグ↑↑↑↑↑


//	↓↓↓↓↓項目notNull表示フラグ↓↓↓↓↓

	/**
	 * 当社担当名
	 */
	@PageScope
	public boolean haUserNameDspFlg;
	/**
	 * フリガナ
	 */
	@PageScope
	public boolean kyaFuriganaDspFlg;
	/**
	 * 敬称
	 */
	@PageScope
	public boolean kyaKeisyoDspFlg;
	/**
	 * 性別
	 */
	@PageScope
	public boolean kyaSexDspFlg;
	/**
	 * 血液型
	 */
	@PageScope
	public boolean kyaBtypeDspFlg;
	/**
	 * 住所（郵便番号・都道府県・住所）
	 */
	@PageScope
	public boolean kyaAddressDspFlg;
	/**
	 * 生年月日
	 */
	@PageScope
	public boolean kyaBirthdayDspFlg;
	/**
	 * 年代
	 */
	@PageScope
	public boolean kyaNendaiDspFlg;
	/**
	 * 電話番号
	 */
	@PageScope
	public boolean kyaTelDspFlg;
	/**
	 * 携帯電話番号
	 */
	@PageScope
	public boolean kyaMTelDspFlg;
	/**
	 * FAX番号
	 */
	@PageScope
	public boolean kyaFaxDspFlg;
	/**
	 * ホームページURL
	 */
	@PageScope
	public boolean kyaHpUrlDspFlg;
	/**
	 * メールアドレス
	 */
	@PageScope
	public boolean kyaMailAddressDspFlg;
	/**
	 * メールアドレス区分名
	 */
	@PageScope
	public boolean makKbnDspFlg;
	/**
	 * 顧客グループリスト
	 */
	@PageScope
	public boolean kokyakuKanriGroupDspFlg;
	/**
	 * メルマガ購読フラグ
	 */
	@PageScope
	public boolean mgFlgDspFlg;
	/**
	 * アンケート通知フラグ
	 */
	@PageScope
	public boolean enqFlgDspFlg;
	/**
	 * 会員番号
	 */
	@PageScope
	public boolean kyaKaiinNoDspFlg;
	/**
	 * 職業
	 */
	@PageScope
	public boolean kyaSyokugyoDspFlg;
	/**
	 * 勤務先名
	 */
	@PageScope
	public boolean kyaKinmuSakiMeiDspFlg;
	/**
	 * 部署名
	 */
	@PageScope
	public boolean kyaBsyoDspFlg;
	/**
	 * 役職名
	 */
	@PageScope
	public boolean kyaYakusyokuDspFlg;
	/**
	 * 勤務先電話番号
	 */
	@PageScope
	public boolean kyaKinmuSakiTelDspFlg;
	/**
	 * 勤務先住所(郵便番号住所)
	 */
	@PageScope
	public boolean kyaKinmuSakiAddDspFlg;
	/**
	 * 連名１(姓/名)
	 */
	@PageScope
	public boolean kyaRenmei1DspFlg;
	/**
	 * 連名２(姓/名)
	 */
	@PageScope
	public boolean kyaRenmei2DspFlg;
	/**
	 * 連名３(姓/名)
	 */
	@PageScope
	public boolean kyaRenmei3DspFlg;
	/**
	 * 連名４(姓/名)
	 */
	@PageScope
	public boolean kyaRenmei4DspFlg;
	/**
	 * 購入回数
	 */
	@PageScope
	public boolean kyaVisitCountDspFlg;
	/**
	 * 最新購入・来店日
	 */
	@PageScope
	public boolean kyaLastPurchaseDateDspFlg;
	/**
	 * 累計ポイント
	 */
	@PageScope
	public boolean kyaPointDspFlg;
	/**
	 * 備考
	 */
	@PageScope
	public boolean kyaBikouDspFlg;
	/**
	 * DM配信フラグ
	 */
	@PageScope
	public boolean kyaDmFlgDspFlg;
	/**
	 * DM宛先住所 個人：1　勤務先：2
	 */
	@PageScope
	public boolean dmAddressKbnDspFlg;
	/**
	 * DM宛先表示フラグ（勤務先・部署・役職名）
	 */
	@PageScope
	public boolean kyaDmAitesakiDspFlg;

//	↑↑↑↑↑項目IsNotNull表示フラグ↑↑↑↑↑

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00011Logic hmma00011Logic;

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * @return
	 */
	public Class initialize() throws IOException,Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//2010/07/10 ikemoto メルマガ読者グループ権限のみで、顧客閲覧権限が無い場合メールアドレスからの顧客詳細が見れない
		//読者グループ作成時に顧客を選択することができるので詳細は権限無しで見れるようにする
		/*
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		*/

		//画面入力パラメータチェック
		if(null == this.kokyakuCd || null == this.viewKbn ) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//ビュー区分選択用途区分にセット
		this.selectYoutoType = this.viewKbn;

		//表示ボタン設定
		this.hmma00011Logic.getKokyakuItem(this);

		//選択用途設定
		this.selyouType();

		//顧客情報の取得
		KokyakuDto kyaDto = this.hmma00011Logic.getKokyakuDspData(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
		//顧客管理グループリンク情報の取得
		kkglDtoForUpd = this.hmma00011Logic.getKokyakuKanriGropupLinkData(this.kokyakuCd);
		//ＰＯＳシステム管理取得
		this.posSysDto = this.hmma00011Logic.getPosSystemManage(this.hansokuUserDto.getCompanyCd());
		if( null == kyaDto ){
			//顧客情報非表示（顧客存在しない）
			this.kokyakuDspFlg = false;
			//処理終了
			return null;
		}else{
			//顧客情報表示
			this.kokyakuDspFlg = true;
		}

		//ページにセット
		this.setPageInfo(kyaDto);


		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//権限設定
		this.setAuthority();

		//レイアウト情報設定
//		this.setInfoForLayout();
		this.clearMessages();

		return null;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(KokyakuDto kyaDto){

		//顧客情報ページにセット

    	this.mHaUserName = kyaDto.getHaUserName();
    	this.mRegDate = kyaDto.getRegDate();
		this.kyaPostNo = kyaDto.getKyaPostNo();
		this.kyaAddDsp = kyaDto.getKyaAddDsp();
		this.kyaAddressDsp = kyaDto.getKyaAddressDsp();
		this.kyaNendaiDsp = kyaDto.getKyaNendaiDsp();
		this.kyaKinmuSakiPostDsp = kyaDto.getKyaKinmuSakiPostDsp();
		this.kyaKinmuSakiAddDsp = kyaDto.getKyaKinmuSakiAddDsp();
		this.kyaKinmuSakiTelDsp = kyaDto.getKyaKinmuSakiTelDsp();
		this.kyaTelDsp = kyaDto.getKyaTelDsp();
		this.kyaMTelDsp = kyaDto.getKyaMTelDsp();
		this.kyaFaxDsp = kyaDto.getKyaFaxDsp();
		this.haUserName = kyaDto.getHaUserName();
		this.makKbnDsp = kyaDto.getMakKbnDsp();
		// 顧客グループ
		this.kokyakuKanriGroupLinkRowItems = this.hmma00011Logic.selectKokyakuKanriGroupLinkCol(this.kkglDtoForUpd, this.hmCommonLogic.getIntegerParam( null, null, "kokyaku.group.disp.row" ));
		this.kyaSexDsp = kyaDto.getKyaSexDsp();
		this.kyaBtypeDsp = kyaDto.getKyaBtypeDsp();
		this.kyaSyokugyoDsp = kyaDto.getKyaSyokugyoDsp();
		this.kyaName = kyaDto.getKyaName();
		this.kyaFurigana = kyaDto.getKyaFurigana();
		this.kyaKeisyo = kyaDto.getKyaKeisyo();
		this.kyaBirthday = kyaDto.getKyaBirthday();
		this.kyaHpUrl = kyaDto.getKyaHpUrl();
		this.kyaMailAddress = kyaDto.getKyaMailAddress();
		this.mgFlg = kyaDto.isMgFlg();
		this.enqFlg = kyaDto.isEnqFlg();
		this.kyaKaiinNo = kyaDto.getKyaKaiinNo();
		this.kyaKinmuSakiMei = kyaDto.getKyaKinmuSakiMei();
		this.kyaBsyo = kyaDto.getKyaBsyo();
		this.kyaYakusyoku = kyaDto.getKyaYakusyoku();
		this.kyaRenmei1Sei = kyaDto.getKyaRenmei1Sei();
		this.kyaRenmei1Mei = kyaDto.getKyaRenmei1Mei();
		this.kyaRenmei2Sei = kyaDto.getKyaRenmei2Sei();
		this.kyaRenmei2Mei = kyaDto.getKyaRenmei2Mei();
		this.kyaRenmei3Sei = kyaDto.getKyaRenmei3Sei();
		this.kyaRenmei3Mei = kyaDto.getKyaRenmei3Mei();
		this.kyaRenmei4Sei = kyaDto.getKyaRenmei4Sei();
		this.kyaRenmei4Mei = kyaDto.getKyaRenmei4Mei();
		this.kyaVisitCount = kyaDto.getKyaVisitCount();
		this.kyaLastPurchaseDate = kyaDto.getKyaLastPurchaseDate();
		this.kyaBikou = kyaDto.getKyaBikou();
		this.kyaDmFlg = kyaDto.isKyaDmFlg();
		this.dmAddressKbn = kyaDto.getDmAddressKbn();
		this.kyaKinmuSakiDmFlg = kyaDto.isKyaKinmuSakiDmFlg();
		this.kyaBsyoDmFlg = kyaDto.isKyaBsyoDmFlg();
		this.kyaYakusyokuDmFlg = kyaDto.isKyaYakusyokuDmFlg();
		this.regDate = kyaDto.getRegDate();
		this.kyaPoint = kyaDto.getKyaPoint();
		this.kyaPublicKaiinNo = kyaDto.getKyaPublicKaiinNo();
		if( !GrStr.isBlank(this.kyaHpUrl) )this.goKyaHpUrlFlg = true;
		if( HmConst.DM_KYA_ADD_KBN_KOJIN.equals(this.dmAddressKbn) )this.dmAddressKbnDsp = "個人";
		if( HmConst.DM_KYA_ADD_KBN_KINMU.equals(this.dmAddressKbn) )this.dmAddressKbnDsp = "勤務先";

		//notNullセット
		this.notNulFlgSet();

		//メール送信対象からの除外表示
   	   	int limitErrCnt = this.hmCommonLogic.getIntegerParam( null, null, "err.mail.limit.count" );
		if ((!this.mgFlg || !this.enqFlg) && kyaDto.getKyaMailSendErrorCount() >= limitErrCnt) {
			this.sendMailJyogaiFlg = true;
		} else {
			this.sendMailJyogaiFlg = false;
		}

	}

	/**
	 * 項目表示フラグセット
	 */
	public void setDispFlg(){

		//項目表示フラグセット
		this.dkoKokyakuGrp = this.itemDto.isDkoKokyakuGrp();
		this.dkoRegDate = this.itemDto.isDkoRegDate();
		this.dkoTantou = this.itemDto.isDkoTantou();
		this.dkoName = this.itemDto.isDkoName();
		this.dkoFurigana = this.itemDto.isDkoFurigana();
		this.dkoKeisyo = this.itemDto.isDkoKeisyo();
		this.dkoSex = this.itemDto.isDkoSex();
		this.dkoBType = this.itemDto.isDkoBType();
		this.dkoPostNo = this.itemDto.isDkoPostNo();
		this.dkoAdd = this.itemDto.isDkoAdd();
		this.dkoAddress = this.itemDto.isDkoAddress();
		this.dkoBirthday = this.itemDto.isDkoBirthday();
		this.dkoTel = this.itemDto.isDkoTel();
		this.dkoMTel = this.itemDto.isDkoMTel();
		this.dkoFax = this.itemDto.isDkoFax();
		this.dkoHpUrl = this.itemDto.isDkoHpUrl();
		this.dkoMailAddress = this.itemDto.isDkoMailAddress();
		this.dkoKaiinNo = this.itemDto.isDkoKaiinNo();
		this.dkoSyokugyo = this.itemDto.isDkoSyokugyo();
		this.dkoKinmuSakiMei = this.itemDto.isDkoKinmuSakiMei();
		this.dkoBusyo = this.itemDto.isDkoBusyo();
		this.dkoYakus = this.itemDto.isDkoYakus();
		this.dkoKinmuSakiAdd = this.itemDto.isDkoKinmuSakiAdd();
		this.dkoKinmuSakiTel = this.itemDto.isDkoKinmuSakiTel();
		this.dkoBikou = this.itemDto.isDkoBikou();

	}
	/**
	 * 選択用途タイプ分析(担当・決裁・代表の詳細画面からの戻り)
	 */
	private void selyouType(){

		switch (this.selectYoutoType) {// selectYoutoTypeの値によって選択用途タイプを分岐します

		case 0:
			//用途基本
			this.doKihon();
			break;

		case 1:
			//用途メルマガ
			this.doMg();
			break;

		case 2:
			//用途ＤＭ
			this.doDm();
			break;

		case 4:
			//用途アンケート
			this.doAnkeito();
			break;

		case 5:
			//用途メールＰＲＯ
			this.doMailPro();
			break;

		case 9:
			//用途売上
			this.doUriage();
			break;

		default:
			//用途基本
			this.doKihon();
			break;
		}


	}
	/**
	 * 基本情報表示
	 * @return
	 */
	public Class doKihon(){

		//選択表示ボタン基本情報用セット
		this.kihonnSelectFlg = true;
		this.dmSelectFlg = false;
		this.mgSelectFlg = false;
		this.ankeitoSelectFlg = false;
		this.mailProSelectFlg = false;
		this.uriageSelectFlg = false;
		this.kihonDmSelCommonFlg = true;
		//全項目表示
		this.itemDto = this.hmma00011Logic.itemAllTrue(this);
		//表示項目セット
		this.setDispFlg();
		return null;
	}

	/**
	 * ＤＭ用
	 * @return
	 */
	public Class doDm(){

		//選択表示ボタンＤＭ用セット
		this.kihonnSelectFlg = false;
		this.dmSelectFlg = true;
		this.mgSelectFlg = false;
		this.ankeitoSelectFlg = false;
		this.mailProSelectFlg = false;
		this.uriageSelectFlg = false;
		this.kihonDmSelCommonFlg = true;
		if( this.dmDspFlg ){
			//ＤＭ表示項目取得
			this.itemDto = this.hmma00011Logic.getDipItem(
					this.hansokuUserDto.getCompanyCd(),
					HmConst.INIT_KOKYAKU_YOUTO_DM);
		}else{
			//用途別表示項目設定ない為全項目表示
			this.itemDto = this.hmma00011Logic.itemAllTrue(this);
		}
		if( null == itemDto ){
			//用途項目が存在しない場合は「用途基本」に変更
			return this.doKihon();
		}
		//表示項目セット
		this.setDispFlg();

		return null;
	}

	/**
	 * メルマガ表示
	 * @return
	 */
	public Class doMg(){

		//選択表示ボタンメルマガ用セット
		this.kihonnSelectFlg = false;
		this.dmSelectFlg = false;
		this.mgSelectFlg = true;
		this.ankeitoSelectFlg = false;
		this.mailProSelectFlg = false;
		this.uriageSelectFlg = false;
		this.kihonDmSelCommonFlg = false;
		if( this.mgDspFlg ){
			//メルマガ表示項目取得
			this.itemDto = this.hmma00011Logic.getDipItem(
					this.hansokuUserDto.getCompanyCd(),
					HmConst.INIT_KOKYAKU_YOUTO_MG);
		}else{
			//用途別表示項目設定ない為全項目表示
			this.itemDto = this.hmma00011Logic.itemAllTrue(this);
		}
		if( null == itemDto ){
			//用途項目が存在しない場合は「用途基本」に変更
			return this.doKihon();
		}
		//表示項目セット
		this.setDispFlg();
		//メルマガタイトル表示文字数取得
		int smgTitleCutSize = this.hmCommonLogic.getIntegerParam( this.hansokuUserDto.getCompanyCd(), null, "hmma00011.smg.title.cutsize");
		//メルマガ配信最新履歴表示数取得
		int smgLimit = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "smg.rireki.limit");
		//メルマガ配信履歴取得
		this.sendMgRirekiItems = this.mailMagazineLogic.sendMgRireki(this.getHansokuUserDto().getCompanyCd(), smgTitleCutSize, kokyakuCd, HmConst.SORT_SMG_SENDDATE_DESC, smgLimit);
		this.sendMgRirekiCnt = this.sendMgRirekiItems.size();
		//メールマガ購読リスト取得
		List<String> tkbnList = new ArrayList<String>();
		tkbnList.add(HmConst.MG_TARGETKBN_FORMREGIST);
		tkbnList.add(HmConst.MG_TARGETKBN_INDIVIDUAL);
		this.mailMagazineItems = this.hmma00011Logic.getMailMagazineLis(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd, tkbnList);

		/*
		//ステップメール配信履歴取得
		this.stepSendMgRirekiItems = this.mailMagazineLogic.stepSendMgRireki(this.getHansokuUserDto().getCompanyCd(), smgTitleCutSize, kokyakuCd, smgLimit);
		this.stepSendMgRirekiCnt = this.stepSendMgRirekiItems.size();
		*/

		return null;
	}

	/**
	 * アンケート用表示
	 * @return
	 */
	public Class doAnkeito(){

		//選択表示ボタン基本情報用セット
		this.kihonnSelectFlg = false;
		this.dmSelectFlg = false;
		this.mgSelectFlg = false;
		this.ankeitoSelectFlg = true;
		this.mailProSelectFlg = false;
		this.uriageSelectFlg = false;
		this.kihonDmSelCommonFlg = false;
		if( this.ankeitoDspFlg ){
			//アンケート表示項目取得
			this.itemDto = this.hmma00011Logic.getDipItem(
					this.hansokuUserDto.getCompanyCd(),
					HmConst.INIT_KOKYAKU_YOUTO_ENQ);
		}else{
			//用途別表示項目設定ない為全項目表示
			this.itemDto = this.hmma00011Logic.itemAllTrue(this);
		}
		if( null == itemDto ){
			//用途項目が存在しない場合は「用途基本」に変更
			return this.doKihon();
		}
		//表示項目セット
		this.setDispFlg();

		return null;
	}

	/**
	 * ジョイントメール用表示
	 * @return
	 */
	public Class doMailPro(){

		//選択表示ボタン基本情報用セット
		this.kihonnSelectFlg = false;
		this.dmSelectFlg = false;
		this.mgSelectFlg = false;
		this.ankeitoSelectFlg = false;
		this.mailProSelectFlg = true;
		this.uriageSelectFlg = false;
		this.kihonDmSelCommonFlg = false;
		if( mailProDspFlg ){
			//メールＰＲＯ表示項目取得
			this.itemDto = this.hmma00011Logic.getDipItem(
					this.hansokuUserDto.getCompanyCd(),
					HmConst.INIT_KOKYAKU_YOUTO_PRO);
		}else{
			//用途別表示項目設定ない為全項目表示
			this.itemDto = this.hmma00011Logic.itemAllTrue(this);
		}
		if( null == itemDto ){
			//用途項目が存在しない場合は「用途基本」に変更
			return this.doKihon();
		}
		//表示項目セット
		this.setDispFlg();

		return null;
	}

	/**
	 * 売上用表示
	 * @return
	 */
	public Class doUriage(){

		//選択表示ボタン売上用セット
		this.kihonnSelectFlg = false;
		this.dmSelectFlg = false;
		this.mgSelectFlg = false;
		this.ankeitoSelectFlg = false;
		this.mailProSelectFlg = false;
		this.uriageSelectFlg = true;
		this.kihonDmSelCommonFlg = false;
		if( this.uriageDspFlg ){
			//売上表示項目取得
			this.itemDto = this.hmma00011Logic.getDipItem(
					this.hansokuUserDto.getCompanyCd(),
					HmConst.INIT_KOKYAKU_YOUTO_URIAGE);
		}else{
			//用途別表示項目設定ない為全項目表示
			this.itemDto = this.hmma00011Logic.itemAllTrue(this);
		}
		if( null == itemDto ){
			//用途項目が存在しない場合は「用途基本」に変更
			return this.doKihon();
		}
		//表示項目セット
		this.setDispFlg();
		//売上表示文字数取得
		int cutGdsNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma01703.gds.name.cutsize");
		//売上最新履歴表示数取得
		int uriLimit = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "uri.rireki.limit");
//		//売上履歴取得
//		this.uriageRirekiItems = this.hmma00011Logic.uriRireki(this.kokyakuCd, cutGdsNameSize, HmConst.SORT_URI_TIME_DESC, uriLimit);
//
		return null;
	}

	/**
	 * notNullフラグセット
	 */
	public void notNulFlgSet(){

		//当社担当名
		if(!GrStr.isBlank(this.haUserName)){
			this.haUserNameDspFlg = true;
		}else{
			this.haUserNameDspFlg = false;
		}
		//フリガナ
		if(!GrStr.isBlank(this.kyaFurigana)){
			this.kyaFuriganaDspFlg = true;
		}else{
			this.kyaFuriganaDspFlg = false;
		}
		//敬称
		if(!GrStr.isBlank(this.kyaKeisyo)){
			this.kyaKeisyoDspFlg = true;
		}else{
			this.kyaKeisyoDspFlg = false;
		}
		//性別
		if(!GrStr.isBlank(this.kyaSexDsp)){
			this.kyaSexDspFlg = true;
		}else{
			this.kyaSexDspFlg = false;
		}
		//血液型
		if(!GrStr.isBlank(this.kyaBtypeDsp)){
			this.kyaBtypeDspFlg = true;
		}else{
			this.kyaBtypeDspFlg = false;
		}
		//郵便番号・都道府県・住所
		if( !GrStr.isBlank(this.kyaPostNo) || !GrStr.isBlank(this.kyaAddDsp) || !GrStr.isBlank(this.kyaAddressDsp)){
			this.kyaAddressDspFlg = true;
		}else{
			this.kyaAddressDspFlg = false;
		}
		//生年月日
		if(null != this.kyaBirthday){
			this.kyaBirthdayDspFlg = true;
		}else{
			this.kyaBirthdayDspFlg = false;
		}
		//年代
		if(!GrStr.isBlank(this.kyaNendaiDsp)){
			this.kyaNendaiDspFlg = true;
		}else{
			this.kyaNendaiDspFlg = false;
		}
		//電話番号
		if(!GrStr.isBlank(this.kyaTelDsp)){
			this.kyaTelDspFlg = true;
		}else{
			this.kyaTelDspFlg = false;
		}
		//携帯電話番号
		if(!GrStr.isBlank(this.kyaMTelDsp)){
			this.kyaMTelDspFlg = true;
		}else{
			this.kyaMTelDspFlg = false;
		}
		//FAX番号
		if(!GrStr.isBlank(this.kyaFaxDsp)){
			this.kyaFaxDspFlg = true;
		}else{
			this.kyaFaxDspFlg = false;
		}
		//ホームページURL
		if(!GrStr.isBlank(this.kyaHpUrl)){
			this.kyaHpUrlDspFlg = true;
		}else{
			this.kyaHpUrlDspFlg = false;
		}
		//メールアドレス
		if(!GrStr.isBlank(this.kyaMailAddress)){
			this.kyaMailAddressDspFlg = true;
		}else{
			this.kyaMailAddressDspFlg = false;
		}
		//メールアドレス区分名
		if(!GrStr.isBlank(this.makKbnDsp)){
			this.makKbnDspFlg = true;
		}else{
			this.makKbnDspFlg = false;
		}
		//顧客グループリスト
		if( 0 < this.kkglDtoForUpd.size() ){
			this.kokyakuKanriGroupDspFlg = true;
		}else{
			this.kokyakuKanriGroupDspFlg = false;
		}
		//メルマガ購読フラグ(必須boolean)
		this.mgFlgDspFlg = true;
		//アンケート通知フラグ(必須boolean)
		this.enqFlgDspFlg = true;
		//会員番号
		if(!GrStr.isBlank(this.kyaPublicKaiinNo)){
			this.kyaKaiinNoDspFlg = true;
		}else{
			this.kyaKaiinNoDspFlg = false;
		}
		//職業
		if(!GrStr.isBlank(this.kyaSyokugyoDsp)){
			this.kyaSyokugyoDspFlg = true;
		}else{
			this.kyaSyokugyoDspFlg = false;
		}
		//勤務先名
		if(!GrStr.isBlank(this.kyaKinmuSakiMei)){
			this.kyaKinmuSakiMeiDspFlg = true;
		}else{
			this.kyaKinmuSakiMeiDspFlg = false;
		}
		//部署名
		if(!GrStr.isBlank(this.kyaBsyo)){
			this.kyaBsyoDspFlg = true;
		}else{
			this.kyaBsyoDspFlg = false;
		}
		//役職名
		if(!GrStr.isBlank(this.kyaYakusyoku)){
			this.kyaYakusyokuDspFlg = true;
		}else{
			this.kyaYakusyokuDspFlg = false;
		}
		//勤務先電話番号
		if(!GrStr.isBlank(this.kyaKinmuSakiTelDsp)){
			this.kyaKinmuSakiTelDspFlg = true;
		}else{
			this.kyaKinmuSakiTelDspFlg = false;
		}
		//勤務先　郵便番号・住所
		if( !GrStr.isBlank(this.kyaKinmuSakiPostDsp) || !GrStr.isBlank(this.kyaKinmuSakiAddDsp) ){
			this.kyaAddressDspFlg = true;
		}else{
			this.kyaAddressDspFlg = false;
		}
		//連名１(姓/名)
		if( !GrStr.isBlank(this.kyaRenmei1Sei) || !GrStr.isBlank(this.kyaRenmei1Mei) ){
			this.kyaRenmei1DspFlg = true;
		}else{
			this.kyaRenmei1DspFlg = false;
		}
		//連名２(姓/名)
		if( !GrStr.isBlank(this.kyaRenmei2Sei) || !GrStr.isBlank(this.kyaRenmei2Mei) ){
			this.kyaRenmei2DspFlg = true;
		}else{
			this.kyaRenmei2DspFlg = false;
		}
		//連名３(姓/名)
		if( !GrStr.isBlank(this.kyaRenmei3Sei) || !GrStr.isBlank(this.kyaRenmei3Mei) ){
			this.kyaRenmei3DspFlg = true;
		}else{
			this.kyaRenmei3DspFlg = false;
		}
		//連名４姓/名)
		if( !GrStr.isBlank(this.kyaRenmei4Sei) || !GrStr.isBlank(this.kyaRenmei4Mei) ){
			this.kyaRenmei4DspFlg = true;
		}else{
			this.kyaRenmei4DspFlg = false;
		}
		//購入回数
		if( null == this.kyaVisitCount){
			this.kyaVisitCountDspFlg = true;
		}else{
			this.kyaVisitCountDspFlg = false;
		}
		//最新購入・来店日
		if(null != this.kyaLastPurchaseDate){
			this.kyaLastPurchaseDateDspFlg = true;
		}else{
			this.kyaLastPurchaseDateDspFlg = false;
		}
		//累計ポイント (ＰＯＳ管理TBLのポイントシステム有効を確認)
		if(  null != this.posSysDto && this.posSysDto.isPsmPointActive()){
			this.kyaPointDspFlg = true;
			//累計ポイントnullチェック
			if( null == this.kyaPoint )this.kyaPoint = 0;
		}else{
			this.kyaPointDspFlg = false;
		}
		//備考
		if( !GrStr.isBlank(this.kyaBikou)){
			this.kyaBikouDspFlg = true;
		}else{
			this.kyaBikouDspFlg = false;
		}
		//DM配信フラグ(必須boolean)
		this.kyaDmFlgDspFlg = true;
		//DM宛先住所(必須項目)
		this.dmAddressKbnDspFlg = true;
		//DM宛先表示フラグ
		if( kyaKinmuSakiDmFlg || kyaBsyoDmFlg || kyaYakusyokuDmFlg ){
			this.kyaDmAitesakiDspFlg = true;
		}else{
			this.kyaDmAitesakiDspFlg = false;
		}



	}


//	↓↓↓↓↓↓↓↓メルマガ配信履歴↓↓↓↓↓↓↓↓↓↓↓

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(メルマガ配信履歴）
	 * @return　cssのクラス名
	 */
	public String getSendMgRirekirow_0StyleClass() {
		return (this.sendMgRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getSendMgRirekirow_1StyleClass() {
		return (this.sendMgRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getSendMgRirekirow_2StyleClass() {
		return (this.sendMgRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getmgRirekiRowStyleClass() {
		return (this.sendMgRirekiIndex + 1) % 2 == 0 ? "table_alt" : "";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getmtgRirekiRowStyleClass() {
		return (this.stepSendMgRirekiIndex + 1) % 2 == 0 ? "table_alt" : "";
	}

	/**
	 *  メルマガタイトルツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getSmgTitleTpTitle() {
		return this.sendMgRirekiItems.get(this.sendMgRirekiIndex).getSmgTitle();
	}

//	↑↑↑↑↑↑↑↑メルマガ配信履歴↑↑↑↑↑↑↑↑↑↑↑



	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(売上履歴)
	 * @return　cssのクラス名
	 */
	public String getUriageRirekirow_1StyleClass() {
		return (this.uriageRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getUriageRirekirow_2StyleClass() {
		return (this.uriageRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getUriageRirekirow_3StyleClass() {
		return (this.uriageRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getUriageRirekirow_4StyleClass() {
		return (this.uriageRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getUriageRirekirow_5StyleClass() {
		return (this.uriageRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

//	/**
//	 * 売上履歴（売上商品名）ツールチップのダイナミックプロパティ
//	 * @return
//	 */
//	public String getUriGdsNameTpTitle() {
//		return this.uriageRirekiItems.get(this.uriageRirekiIndex).getUriGdsName();
//	}


	/**
	 * ＨＰアドレスリンクgoKyaHpUrl
	 * get + 先頭大文字にしてId名　＋Href
	 */
	  public String getGoKyaHpUrlHref() {
	    return this.kyaHpUrl;
	  }

	/**
	 * 送信ステータス画像のダイナミックプロパティ
	 * @return
	 */
	public String getSmcSendStatusImgSrc() throws IOException{

		String ret = null;
		ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
				"/hmma000/smcSendStatus_" + this.sendMgRirekiItems.get(this.sendMgRirekiIndex).getSmcSendStatus() + ".gif";

		return ret;
	}

	/**
	 * POS契約有り
	 *
	 * @return
	 */
	public boolean isContractPos() {

		return mailMagazineLogic.isPosUse(hansokuUserDto.getCompanyCd());
	}
}

