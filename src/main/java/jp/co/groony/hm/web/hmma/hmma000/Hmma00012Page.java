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
import jp.co.groony.hm.dto.DisKigyoKokyakuItemDto;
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
 * 顧客（企業）詳細ウインドウ
 * @author matuda
 *
 */
public class Hmma00012Page extends Hmma0001Page{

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
	/**
	 * 親画面からの顧客コード（kokyakuCd重複対応用）
	 */
	@PageScope
	public Integer hmma00012kokyakuCd;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma000_hmma00012";
	/**
	 * 用途基本
	 */
	@PageScope
	public final int YOUTO_KIHON = 0;
	/**
	 * 用途メルマガ
	 */
	@PageScope
	public final int YOUTO_MG = 1;
	/**
	 * 用途ＤＭ
	 */
	@PageScope
	public final int YOUTO_DM = 2;
	/**
	 * 用途アンケート
	 */
	@PageScope
	public final int YOUTO_ENQ = 4;
	/**
	 * 用途メールＰＲＯ
	 */
	@PageScope
	public final int YOUTO_PRO = 5;
	/**
	 * 用途売上
	 */
	@PageScope
	public final int YOUTO_URIAGE = 9;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	//↓↓↓↓↓↓↓表示のみ↓↓↓↓↓↓↓↓↓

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
	 * 電話番号Ｍ
	 */
	@PageScope
	public String mKyaTelDsp;
	/**
	 * FAX番号
	 */
	@PageScope
	public String kyaFaxDsp;
	/**
	 * 当社担当名Ｍ
	 */
	@PageScope
	public String mHaUserName;
	/**
	 * メールアドレス区分名
	 */
	@PageScope
	public String makKbnDsp;
	/**
	 * 顧客グループ区分リスト
	 */
	@PageScope
	public List<KokyakuKanriGroupLinkRowDto> kokyakuKanriGroupLinkRowItems;
	/**
	 * 顧客グループ区分一覧列
	 */
	@PageScope
	public KokyakuKanriGroupLinkRowDto kokyakuKanriGroupLinkRow;
	/**
	 * 顧客グループ区分一覧行リスト
	 */
	@PageScope
	public List<KokyakuKanriGroupLinkDto> kokyakuKanriGroupLinkColItems;
	/**
	 * 顧客グループ区分一覧行
	 */
	@PageScope
	public KokyakuKanriGroupLinkDto kokyakuKanriGroupLinkCol;
	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;
	/**
	 * 業種
	 */
	@PageScope
	public String kyaGyosyuDsp;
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
	//↑↑↑↑↑↑↑表示のみ↑↑↑↑↑↑↑↑↑

	//↓↓↓↓↓↓↓ＤＢ項目↓↓↓↓↓↓↓↓↓

	/**
	 * 顧客名（社名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * フリガナ
	 */
	@PageScope
	public String kyaFurigana;
	/**
	 * 敬称（社名に追加する宛名）
	 */
	@SubapplicationScope
	public String kyaKeisyo;
	/**
	 * 生年月日（設立）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Date kyaBirthday;
	/**
	 * ホームページURL
	 */
	@PageScope
	public String kyaHpUrl;
	/**
	 * メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;
	/**
	 * メルマガ購読フラグ
	 */
	@PageScope
	public boolean mgFlg;
	/**
	 * アンケート通知フラグ
	 */
	@SubapplicationScope
	public boolean enqFlg;
	/**
	 * 担当者名
	 */
	@PageScope
	public String kyaTanName;
	/**
	 * 決裁者名
	 */
	@PageScope
	public String kyaKetName;
	/**
	 * 代表者名
	 */
	@PageScope
	public String kyaDaiName;
	/**
	 * 資本金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public String kyaShohon;
	/**
	 * 従業員数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public String kyaEmp;
	/**
	 * 年商
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public String kyaNensyou;
	/**
	 * 累計ポイント
	 */
	@SubapplicationScope
	public Integer kyaPoint;
	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kyaKaiinNo;
	/**
	 * 備考
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String kyaBikou;
	/**
	 * 登録日付Ｍ
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp mRegDate;
	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String kyaPublicKaiinNo;


	//↑↑↑↑↑↑↑ＤＢ項目↑↑↑↑↑↑↑↑↑

	//↓↓↓↓↓グループ企業一覧↓↓↓↓↓↓↓↓
	/**
	 * 顧客グループリストのIndex（グループ企業）
	 */
	 @PageScope
	public int kokyakuGroupIndex;
	/**
	 * 顧客グループリスト（グループ企業）
	 */
	 @PageScope
	public List<KokyakuDto> kokyakuGroupItems;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 一覧表示項目（顧客名表示用）
	 */
	@PageScope
	public String kyaCutNameDsp;
	/**
	 * 一覧表示項目（住所表示用）
	 */
	@PageScope
	public String kyaCutAddressDsp;
	/**
	 * 一覧表示フラグ（住所）
	 */
	@PageScope
	public boolean kyaAddressDspFlg;
	/**
	 * 一覧表示項目(電話番号)
	 */
	@PageScope
	public String kyaTelDsp;
	/**
	 * 一覧表示フラグ(電話番号)
	 */
	@PageScope
	public boolean kyaTelDspFlg;
	/**
	 * 一覧表示項目(当社担当名)
	 */
	@PageScope
	public String kyaCutHaUserNameDsp;

	//↑↑↑↑↑↑↑グループ企業一覧↑↑↑↑↑↑↑↑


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
	 * メルマガ配信履歴のIndex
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
	@PageScope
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
	 * 配信メルマガタイトル(Subject)
	 */
	@PageScope
	public String smgTitle;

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
	 * 用途別顧客情報表示項目(企業）DTO
	 */
	@PageScope
	public DisKigyoKokyakuItemDto itemDto;
	/**
	 * 購入回数（売上データ）
	 */
	@PageScope
	public Integer uriCnt;
	/**
	 * 最新購入・来店日（売上データ）
	 */
	@PageScope
	public Timestamp uriTimeMax;
	/**
	 * 顧客管理グループリンク情報（更新用）
	 */
	@SubapplicationScope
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
	public boolean dkiKokyakuGrp;

	/**
	 * 登録日付表示フラグ
	 */
	@PageScope
	public boolean dkiRegDate;

	/**
	 * 担当表示フラグ（当社担当）
	 */
	@PageScope
	public boolean dkiTantou;

	/**
	 * 社名表示フラグ
	 */
	@PageScope
	public boolean dkiName;

	/**
	 * フリガナ表示フラグ
	 */
	@PageScope
	public boolean dkiFurigana;

	/**
	 * 敬称(社名に追加する宛名)表示フラグ
	 */
	@PageScope
	public boolean dkiKeisyo;

	/**
	 * 郵便番号表示フラグ
	 */
	@PageScope
	public boolean dkiPostNo;

	/**
	 * 都道府県表示フラグ
	 */
	@PageScope
	public boolean dkiAdd;

	/**
	 * 住所表示フラグ
	 */
	@PageScope
	public boolean dkiAddress;
	/**
	 * 電話番号表示フラグ
	 */
	@PageScope
	public boolean dkiTel;

	/**
	 * FAX番号表示フラグ
	 */
	@PageScope
	public boolean dkiFax;

	/**
	 * ホームページURL表示フラグ
	 */
	@PageScope
	public boolean dkiHpUrl;

	/**
	 * メールアドレス表示フラグ
	 */
	@PageScope
	public boolean dkiMailAddress;

	/**
	 * 設立表示フラグ
	 */
	@PageScope
	public boolean dkiEstDate;

	/**
	 * 業種表示フラグ
	 */
	@PageScope
	public boolean dkiGyousyu;

	/**
	 * グループ企業表示フラグ
	 */
	@PageScope
	public boolean dkiGrpKgyo;

	/**
	 * 担当者表示フラグ
	 */
	@PageScope
	public boolean dkiTan;

	/**
	 * 決裁者表示フラグ
	 */
	@PageScope
	public boolean dkiKet;

	/**
	 * 代表者表示フラグ
	 */
	@PageScope
	public boolean dkiDaih;

	/**
	 * 資本金表示フラグ
	 */
	@PageScope
	public boolean dkiShihon;

	/**
	 * 従業員表示フラグ
	 */
	@PageScope
	public boolean dkiEmp;

	/**
	 * 年商表示フラグ
	 */
	@PageScope
	public boolean dkiNensyo;

	/**
	 * 会員番号表示フラグ
	 */
	@PageScope
	public boolean dkiKaiinNo;

	/**
	 * 備考表示フラグ
	 */
	@PageScope
	public boolean dkiBikou;

//	↑↑↑↑↑用途別情報表示項目フラグ↑↑↑↑↑


//　↓↓↓↓↓項目notNull表示フラグ↓↓↓↓↓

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
	 * 住所（郵便番号・都道府県・住所）
	 */
	@PageScope
	public boolean kyaAddressNotNullDspFlg;
	/**
	 * 電話番号
	 */
	@PageScope
	public boolean kyaTelNotNullDspFlg;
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
	 * 設立日
	 */
	@PageScope
	public boolean kyaBirthdayDspFlg;
	/**
	 * 業種
	 */
	@PageScope
	public boolean kyaGyosyuDspFlg;
	/**
	 * 担当者名
	 */
	@PageScope
	public boolean kyaTanNameDspFlg;
	/**
	 * 決裁者名
	 */
	@PageScope
	public boolean kyaKetNameDspFlg;
	/**
	 * 代表者名
	 */
	@PageScope
	public boolean kyaDaiNameDspFlg;
	/**
	 * 資本金
	 */
	@PageScope
	public boolean kyaShohonDspFlg;
	/**
	 * 従業員数
	 */
	@PageScope
	public boolean kyaEmpDspFlg;
	/**
	 * 年商
	 */
	@PageScope
	public boolean kyaNensyouDspFlg;
	/**
	 * 会員番号
	 */
	@PageScope
	public boolean kyaKaiinNoDspFlg;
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
	 * グループ企業
	 */
	@PageScope
	public boolean kokyakuGroupDspFlg;

//	↑↑↑↑↑項目IsNotNull表示フラグ↑↑↑↑↑

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00012Logic hmma00012Logic;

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
		if((null == this.kokyakuCd && null == this.hmma00012kokyakuCd ) || null == this.viewKbn ) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//ビュー区分選択用途区分にセット
		this.selectYoutoType = this.viewKbn;

		//表示ボタン設定
		this.hmma00012Logic.getKokyakuItem(this);

		//親画面と詳細画面のkokyakuCd重複対応(顧客管理で使用)
		if( null != this.hmma00012kokyakuCd )this.kokyakuCd = this.hmma00012kokyakuCd;
		//選択用途設定
		this.selyouType();

		//顧客情報の取得
		KokyakuDto kyaDto = this.hmma00012Logic.getKokyakuDspData(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
		//顧客管理グループリンク情報の取得
		kkglDtoForUpd = this.hmma00012Logic.getKokyakuKanriGropupLinkData(this.kokyakuCd);
		//ＰＯＳシステム管理取得
		this.posSysDto = this.hmma00012Logic.getPosSystemManage(this.hansokuUserDto.getCompanyCd());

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
		this.kyaPostNo = kyaDto.getKyaPostNo();
		this.kyaAddDsp = kyaDto.getKyaAddDsp();
		this.kyaAddressDsp = kyaDto.getKyaAddressDsp();
		this.mKyaTelDsp = kyaDto.getKyaTelDsp();
		this.kyaFaxDsp = kyaDto.getKyaFaxDsp();
		this.mHaUserName = kyaDto.getHaUserName();
		this.makKbnDsp = kyaDto.getMakKbnDsp();
		this.kokyakuKanriGroupLinkRowItems = this.hmma00012Logic.selectKokyakuKanriGroupLinkCol(this.kkglDtoForUpd, this.hmCommonLogic.getIntegerParam( null, null, "kokyaku.group.disp.row" ));
		this.kyaName = kyaDto.getKyaName();
		this.kyaFurigana = kyaDto.getKyaFurigana();
		this.kyaKeisyo = kyaDto.getKyaKeisyo();
		this.kyaBirthday = kyaDto.getKyaBirthday();
		this.kyaHpUrl = kyaDto.getKyaHpUrl();
		this.kyaMailAddress = kyaDto.getKyaMailAddress();
		this.mgFlg = kyaDto.isMgFlg();
		this.enqFlg = kyaDto.isEnqFlg();
		this.kyaGyosyuDsp = kyaDto.getKyaGyosyuDsp();
		this.kyaTanName = kyaDto.getKyaTanName();
		this.kyaKetName = kyaDto.getKyaKetName();
		this.kyaDaiName = kyaDto.getKyaDaiName();
		this.kyaShohon = kyaDto.getKyaShohon();
		this.kyaEmp = kyaDto.getKyaEmp();
		this.kyaNensyou = kyaDto.getKyaNensyou();
		//初回購入数 + 売上データ
		this.kyaVisitCount = kyaDto.getKyaVisitCount();
		this.kyaLastPurchaseDate = kyaDto.getKyaLastPurchaseDate();
		this.kyaBikou = kyaDto.getKyaBikou();
		this.kyaKaiinNo = kyaDto.getKyaKaiinNo();
		this.mRegDate = kyaDto.getRegDate();
		this.kyaPoint = kyaDto.getKyaPoint();
		this.kyaPublicKaiinNo = kyaDto.getKyaPublicKaiinNo();
		//ホームページリンクフラグセット
		if( !GrStr.isBlank(this.kyaHpUrl) )this.goKyaHpUrlFlg = true;
		//notNullフラグセット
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
		this.dkiKokyakuGrp = this.itemDto.isDkiKokyakuGrp();
		this.dkiRegDate = this.itemDto.isDkiRegDate();
		this.dkiTantou = this.itemDto.isDkiTantou();
		this.dkiName = this.itemDto.isDkiName();
		this.dkiFurigana = this.itemDto.isDkiFurigana();
		this.dkiKeisyo = this.itemDto.isDkiKeisyo();
		this.dkiPostNo = this.itemDto.isDkiPostNo();
		this.dkiAdd = this.itemDto.isDkiAdd();
		this.dkiAddress = this.itemDto.isDkiAddress();
		this.dkiTel = this.itemDto.isDkiTel();
		this.dkiFax = this.itemDto.isDkiFax();
		this.dkiHpUrl = this.itemDto.isDkiHpUrl();
		this.dkiMailAddress = this.itemDto.isDkiMailAddress();
		this.dkiEstDate = this.itemDto.isDkiEstDate();
		this.dkiGrpKgyo = this.itemDto.isDkiGrpKgyo();
		this.dkiTan = this.itemDto.isDkiTan();
		this.dkiKet = this.itemDto.isDkiKet();
		this.dkiDaih = this.itemDto.isDkiDaih();
		this.dkiShihon = this.itemDto.isDkiShihon();
		this.dkiEmp = this.itemDto.isDkiEmp();
		this.dkiNensyo = this.itemDto.isDkiNensyo();
		this.dkiKaiinNo = this.itemDto.isDkiKaiinNo();
		this.dkiBikou = this.itemDto.isDkiBikou();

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

		//用途選択タイプセット
		this.selectYoutoType = this.YOUTO_KIHON;
		//選択表示ボタン基本情報用セット
		this.kihonnSelectFlg = true;
		this.dmSelectFlg = false;
		this.mgSelectFlg = false;
		this.ankeitoSelectFlg = false;
		this.mailProSelectFlg = false;
		this.uriageSelectFlg = false;
		this.kihonDmSelCommonFlg = true;
		//全項目表示
		this.itemDto = this.hmma00012Logic.itemAllTrue(this);
		//表示項目セット
		this.setDispFlg();
		//社名表示文字数取得
		int nameCutSize = this.hmCommonLogic.getIntegerParam( this.hansokuUserDto.getCompanyCd(), null, "hmma00012.name.cutsize");
		//住所表示数取得
		int addCutSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma00012.add.cutsize");
		//当社担当者名カットサイズの取得
		int huNameCutSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma00012.huName.cutsize");
		//グループ企業
		this.kokyakuGroupItems = this.hmma00012Logic.kokyakuGroup( this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd, nameCutSize, addCutSize, huNameCutSize, HmConst.SORT_KYANAME_ASC);

		//グループ企業
		if( 0 < this.kokyakuGroupItems.size() ){
			this.kokyakuGroupDspFlg = true;
		}else{
			this.kokyakuGroupDspFlg = false;
		}
		return null;
	}

	/**
	 * ＤＭ用
	 * @return
	 */
	public Class doDm(){

		//用途選択タイプセット
		this.selectYoutoType = this.YOUTO_DM;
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
			this.itemDto = this.hmma00012Logic.getDipItem(
					this.hansokuUserDto.getCompanyCd(),
					HmConst.INIT_KOKYAKU_YOUTO_DM);
		}else{
			//用途別表示項目設定ない為全項目表示
			this.itemDto = this.hmma00012Logic.itemAllTrue(this);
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

		//用途選択タイプセット
		this.selectYoutoType = this.YOUTO_MG;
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
			this.itemDto = this.hmma00012Logic.getDipItem(
					this.hansokuUserDto.getCompanyCd(),
					HmConst.INIT_KOKYAKU_YOUTO_MG);
		}else{
			//用途別表示項目設定ない為全項目表示
			this.itemDto = this.hmma00012Logic.itemAllTrue(this);
		}
		if( null == itemDto ){
			//用途項目が存在しない場合は「用途基本」に変更
			return this.doKihon();
		}
		//表示項目セット
		this.setDispFlg();
		//メルマガタイトル表示文字数取得
		int smgTitleCutSize = this.hmCommonLogic.getIntegerParam( this.hansokuUserDto.getCompanyCd(), null, "hmma00012.smg.title.cutsize");
		//メルマガ配信最新履歴表示数取得
		int smgLimit = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "smg.rireki.limit");
		//メルマガ配信履歴取得
		this.sendMgRirekiItems = this.mailMagazineLogic.sendMgRireki(this.getHansokuUserDto().getCompanyCd(), smgTitleCutSize, kokyakuCd, HmConst.SORT_SMG_SENDDATE_DESC, smgLimit);
		this.sendMgRirekiCnt = this.sendMgRirekiItems.size();
		//メールマガ購読リスト取得
		List<String> tkbnList = new ArrayList<String>();
		tkbnList.add(HmConst.MG_TARGETKBN_FORMREGIST);
		this.mailMagazineItems = this.hmma00012Logic.getMailMagazineLis(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd, tkbnList);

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

		//用途選択タイプセット
		this.selectYoutoType = this.YOUTO_ENQ;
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
			this.itemDto = this.hmma00012Logic.getDipItem(
					this.hansokuUserDto.getCompanyCd(),
					HmConst.INIT_KOKYAKU_YOUTO_ENQ);
		}else{
			//用途別表示項目設定ない為全項目表示
			this.itemDto = this.hmma00012Logic.itemAllTrue(this);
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

		//用途選択タイプセット
		this.selectYoutoType = this.YOUTO_PRO;
		//選択表示ボタン基本情報用セット
		this.kihonnSelectFlg = false;
		this.dmSelectFlg = false;
		this.mgSelectFlg = false;
		this.ankeitoSelectFlg = false;
		this.mailProSelectFlg = true;
		this.uriageSelectFlg = false;
		this.kihonDmSelCommonFlg = false;
		if( this.mailProDspFlg ){
			//メールＰＲＯ表示項目取得
			this.itemDto = this.hmma00012Logic.getDipItem(
					this.hansokuUserDto.getCompanyCd(),
					HmConst.INIT_KOKYAKU_YOUTO_PRO);
		}else{
			//用途別表示項目設定ない為全項目表示
			this.itemDto = this.hmma00012Logic.itemAllTrue(this);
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

		//用途選択タイプセット
		this.selectYoutoType = this.YOUTO_URIAGE;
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
			this.itemDto = this.hmma00012Logic.getDipItem(
					this.hansokuUserDto.getCompanyCd(),
					HmConst.INIT_KOKYAKU_YOUTO_URIAGE);
		}else{
			//用途別表示項目設定ない為全項目表示
			this.itemDto = this.hmma00012Logic.itemAllTrue(this);
		}
		if( null == itemDto ){
			//用途項目が存在しない場合は「用途基本」に変更
			return this.doKihon();
		}
		//表示項目セット
		this.setDispFlg();
		//売上表示文字数取得
		int cutGdsNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma01704.gds.name.cutsize");
		//売上最新履歴表示数取得
		int uriLimit = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "uri.rireki.limit");
//		//売上履歴取得
//		this.uriageRirekiItems = this.hmma00012Logic.uriRireki(this.kokyakuCd, cutGdsNameSize, HmConst.SORT_URI_TIME_DESC, uriLimit);
//
		return null;
	}


	/**
	 * notNullフラグセット
	 */
	public void notNulFlgSet(){

		//当社担当名
		if(!GrStr.isBlank(this.mHaUserName)){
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
		//郵便番号・都道府県・住所
		if( !GrStr.isBlank(this.kyaPostNo) || !GrStr.isBlank(this.kyaAddDsp) || !GrStr.isBlank(this.kyaAddressDsp)){
			this.kyaAddressNotNullDspFlg = true;
		}else{
			this.kyaAddressNotNullDspFlg = false;
		}
		//電話番号
		if(!GrStr.isBlank(this.mKyaTelDsp)){
			this.kyaTelNotNullDspFlg = true;
		}else{
			this.kyaTelNotNullDspFlg = false;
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
		//設立日
		if(null != this.kyaBirthday){
			this.kyaBirthdayDspFlg = true;
		}else{
			this.kyaBirthdayDspFlg = false;
		}
		//業種
		if(!GrStr.isBlank(this.kyaGyosyuDsp)){
			this.kyaGyosyuDspFlg = true;
		}else{
			this.kyaGyosyuDspFlg = false;
		}
		//担当者名
		if(!GrStr.isBlank(this.kyaTanName)){
			this.kyaTanNameDspFlg = true;
		}else{
			this.kyaTanNameDspFlg = false;
		}
		//決裁者名
		if(!GrStr.isBlank(this.kyaKetName)){
			this.kyaKetNameDspFlg = true;
		}else{
			this.kyaKetNameDspFlg = false;
		}
		//代表者名
		if(!GrStr.isBlank(this.kyaDaiName)){
			this.kyaDaiNameDspFlg = true;
		}else{
			this.kyaDaiNameDspFlg = false;
		}
		//資本金
		if(!GrStr.isBlank(this.kyaShohon)){
			this.kyaShohonDspFlg = true;
		}else{
			this.kyaShohonDspFlg = false;
		}
		//従業員数
		if(!GrStr.isBlank(this.kyaEmp)){
			this.kyaEmpDspFlg = true;
		}else{
			this.kyaEmpDspFlg = false;
		}
		//年商
		if(!GrStr.isBlank(this.kyaNensyou)){
			this.kyaNensyouDspFlg = true;
		}else{
			this.kyaNensyouDspFlg = false;
		}
		//会員番号
		if(!GrStr.isBlank(this.kyaPublicKaiinNo)){
			this.kyaKaiinNoDspFlg = true;
		}else{
			this.kyaKaiinNoDspFlg = false;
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


	}


//	↓↓↓↓↓↓↓↓グループ企業一覧↓↓↓↓↓↓↓↓↓↓↓

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(グループ企業)
	 * @return　cssのクラス名
	 */
	public String getKokyakuGrouprow_1StyleClass() {
		return (this.kokyakuGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getKokyakuGrouprow_2StyleClass() {
		return (this.kokyakuGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getKokyakuGrouprow_3StyleClass() {
		return (this.kokyakuGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getKokyakuGrouprow_4StyleClass() {
		return (this.kokyakuGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getKokyakuGrouprow_5StyleClass() {
		return (this.kokyakuGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getKokyakuGrouprow_6StyleClass() {
		return (this.kokyakuGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 *  グループ企業（社名）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameTpTitle() {
		return this.kokyakuGroupItems.get(this.kokyakuGroupIndex).getKyaName();
	}

	/**
	 *  グループ企業（住所）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTpTitle() {
		return this.kokyakuGroupItems.get(this.kokyakuGroupIndex).getKyaAddressDsp();
	}
	/**
	 *  グループ企業（当社担当者名)ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getHuNameTpTitle() {
		return this.kokyakuGroupItems.get(this.kokyakuGroupIndex).getHaUserName();
	}

//	↑↑↑↑↑↑↑↑グループ企業一覧↑↑↑↑↑↑↑↑↑↑↑

//	↓↓↓↓↓↓↓↓メルマガ配信履歴↓↓↓↓↓↓↓↓↓↓↓

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(メルマガ配信履歴）
	 * @return　cssのクラス名
	 */
	public String getmgRirekiRowClass() {
		return (this.sendMgRirekiIndex + 1) % 2 == 0 ? "" : "table_alt";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(メルマガ配信履歴）
	 * @return　cssのクラス名
	 */
	public String getmtgRirekiRowClass() {
		return (this.stepSendMgRirekiIndex + 1) % 2 == 0 ? "" : "table_alt";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(ステップメール配信履歴）
	 * @return　cssのクラス名
	 */
	public String geturiRirekiRowClass() {
		return (this.uriageRirekiIndex + 1) % 2 == 0 ? "" : "table_alt";
	}

	/**
	 *  メルマガタイトルツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getSmgTitleTpTitle() {
		return this.sendMgRirekiItems.get(this.sendMgRirekiIndex).getSmgTitle();
	}

//	↑↑↑↑↑↑↑↑メルマガ配信履歴↑↑↑↑↑↑↑↑↑↑↑

//	↓↓↓↓↓↓↓↓↓↓売上履歴↓↓↓↓↓↓↓↓↓↓↓↓↓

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

//	↑↑↑↑↑↑↑↑↑↑売上履歴↑↑↑↑↑↑↑↑↑↑↑↑↑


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

