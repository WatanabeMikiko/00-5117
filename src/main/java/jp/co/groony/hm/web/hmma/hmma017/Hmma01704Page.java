/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.ArrayUtils;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DisKigyoKokyakuItemDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.KokyakuMemberRankDto;
import jp.co.groony.hm.dto.KokyakuMileageDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.util.GrStr;

/**
 * 顧客企業詳細
 * @author matuda
 *
 */
public class Hmma01704Page extends Hmma017Page{


/*----------------------------------------------*/
/* FEJのためパスワード追加（後で消す）									*/
/*----------------------------------------------*/

	@PageScope
	public String kyaPass;

//	public boolean inputAblePass;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma017_hmma01704";

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * タブ用顧客グループ
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupDto> kokyakuKanriGroupDtoItems;

	@SubapplicationScope
	public int kokyakuKanriGroupDtoIndex;

	/*----------------------------------------------*/
	/* 表示のみ										*/
	/*----------------------------------------------*/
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
	 * 当社担当者
	 */
	@PageScope
	public String haUserName;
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
	public List<KokyakuKanriGroupLinkDto> kokyakuKanriGroupLinkItems;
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
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public Integer kyaVisitCount;
	/**
	 * 最新購入・来店日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp kyaLastPurchaseDate;
	/**
	 * 来店周期
	 */
	@PageScope
	public Integer kyaRaitenCycle;
	/**
	 * 支払額合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public BigDecimal kyaSalesTotal;
	/**
	 * 所属店舗リスト
	 */
	@PageScope
	public List<OfficeDto> kokyakuOfficeItems;
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;
	/**
	 * 表示用店舗名
	 * 略称有り：略称表示/略称無し：店舗名表示
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * マイレージ詳細リンク
	 */
	@PageScope
	public String mileageLink;

	/**
	 * 会員ランク名
	 */
	@PageScope
	public String memberRankName;

	/**
	 * 会員有効期間（開始）
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doInsert")
	public Timestamp rankLimitStartDate;

	/**
	 * 会員有効期間（終了）
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doInsert")
	public Timestamp rankLimitEndDate;

	/*----------------------------------------------*/
	/* ＤＢ項目										*/
	/*----------------------------------------------*/
	/**
	 * 顧客名（社名）
	 */
	@SubapplicationScope
	public String kyaName;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	public String kyaFurigana;
	/**
	 * 敬称（社名に追加する宛名）
	 */
	@SubapplicationScope
	public String kyaKeisyo;
	/**
	 * 生年月日（設立）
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
	 * メルマガ/ステップメール購読フラグ
	 */
	@SubapplicationScope
	public boolean mgFlg;
	/**
	 * アフターフォローメール購読フラグ
	 */
	@SubapplicationScope
	public boolean afmailFlg;
	/**
	 * ニュースレター購読フラグ
	 */
	@SubapplicationScope
	public boolean nlmailFlg;
	/**
	 * LMアプリプッシュ通知対象フラグ
	 */
	@SubapplicationScope
	public boolean lmappPushFlg;
	/**
	 * アンケート通知フラグ
	 */
	@SubapplicationScope
	public boolean enqFlg;
	/**
	 * 担当者名
	 */
	@SubapplicationScope
	public String kyaTanName;
	/**
	 * 決裁者名
	 */
	@SubapplicationScope
	public String kyaKetName;
	/**
	 * 代表者名
	 */
	@SubapplicationScope
	public String kyaDaiName;
	/**
	 * 資本金
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public long kyaShohonDsp;
	/**
	 * 従業員数
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public long kyaEmpDsp;
	/**
	 * 年商
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public long kyaNensyouDsp;
	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kyaKaiinNo;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@TextareaSeparatorCharacterConverter
	public String kyaBikou;
	/**
	 * 登録日付Ｍ
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp mRegDate;

	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String kyaPublicKaiinNo;

	/**
	 * LMアプリ使用可能フラグ
	 */
	@SubapplicationScope
	public boolean lmAppUseFlag;

	/**
	 * ダミー顧客フラグ
	 */
	@SubapplicationScope
	public boolean kyaDummyFlag;

	/**
	 * 診察券番号
	 */
	@SubapplicationScope
	public String patientRegistrationCardNumber;

	/*----------------------------------------------*/
	/* 編集画面で使用								*/
	/*----------------------------------------------*/
	/**
	 * 郵便番号1
	 */
	@SubapplicationScope
	public String kyaPostNo1;
	/**
	 * 郵便番号2
	 */
	@SubapplicationScope
	public String kyaPostNo2;
	/**
	 * 都道府県コード
	 */
	@SubapplicationScope
	public String kyaAddCd;
	/**
	 * 住所1(市町村)
	 */
	@SubapplicationScope
	public String kyaAddress1;
	/**
	 * 住所2(区番地建物)
	 */
	@SubapplicationScope
	public String kyaAddress2;
	/**
	 * 住所3(予備)
	 */
	@SubapplicationScope
	public String kyaAddress3;
	/**
	 * 電話番号1
	 */
	@SubapplicationScope
	public String kyaTel1;
	/**
	 * 電話番号1
	 */
	@SubapplicationScope
	public String kyaTel2;
	/**
	 * 電話番号1
	 */
	@SubapplicationScope
	public String kyaTel3;
	/**
	 * FAX番号1
	 */
	@SubapplicationScope
	public String kyaFax1;
	/**
	 * FAX番号1
	 */
	@SubapplicationScope
	public String kyaFax2;
	/**
	 * FAX番号1
	 */
	@SubapplicationScope
	public String kyaFax3;
	/**
	 * 担当者コード(当社担当者)
	 */
	@SubapplicationScope
	public String kyaTantouCd;
	/**
	 * メールアドレス区分
	 */
	@SubapplicationScope
	public String makKbn;
	/**
	 * メールグループ(メール区分コード)
	 */
	@SubapplicationScope
	public Integer kyaMailGrpCd;
	/**
	 * 業種コード
	 */
	@SubapplicationScope
	public String kyaGyosyuCd;
	/**
	 * 資本金
	 */
	@SubapplicationScope
	public String kyaShohon;
	/**
	 * 従業員数
	 */
	@SubapplicationScope
	public String kyaEmp;
	/**
	 * 年商
	 */
	@SubapplicationScope
	public String kyaNensyou;
	/**
	 * 累計ポイント
	 */
	@SubapplicationScope
	public Integer kyaPoint;

	/*----------------------------------------------*/
	/* グループ企業一覧								*/
	/*----------------------------------------------*/
	/**
	 * 顧客グループリストのIndex（グループ企業）
	 */
	 @PageScope
	public int kokyakuGroupIndex;
	/**
	 * 顧客グループリスト（グループ企業）
	 */
	@SubapplicationScope
	public List<KokyakuDto> kokyakuGroupItems;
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
	/**
	 * グループ企業ソート
	 */
	@SubapplicationScope
	public String gkiSort;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;
	/**
	 * 顧客情報（担当者・決裁者・代表者）
	 */
	@SubapplicationScope
	public KokyakuDto kyaDtoFor;

	/**
	 * 用途別顧客情報表示項目(企業）DTO
	 */
	@PageScope
	public DisKigyoKokyakuItemDto itemDto;

	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;
//-----編集画面で使用↓↓↓
	/**
	 * 最新購入・来店日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp kyaLastPurchaseDay;
	/**
	 * 最新購入・来店時間(HH:mm)
	 */
	@SubapplicationScope
	public Timestamp kyaLastPurchaseTime;
	/**
	 * 顧客管理グループリンク情報（更新用）
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupLinkDto> kkglDtoForUpd;
//	/**
//	 * ＰＯＳ管理システム情報(累計ポイント表示フラグ条件に使用)
//	 */
//	@PageScope
//	public PosSystemManageDto posSysDto;

	/**
	 * LiveMembers 登録済フラグ
	 */
	@PageScope
	public boolean liveMembersRegisterFlag;

	/**
	 * LiveMembers 登録URL
	 */
	@PageScope
	public String liveMembersRegisterUrl;

	/**
	 * LiveMembers ログインURL
	 */
	@PageScope
	public String liveMembersLoginUrl;

	/**
	 * 有効機能
	 */
	@PageScope
	public String[] appFunctionCds;

	/**
	 * マイレージ 一覧
	 */
	@SubapplicationScope
	public List<KokyakuMileageDto> kmMileageItems;

	/**
	 * 施術履歴画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma01797BackPage;

	/**
	 * Live Membersアプリ利用状況確認画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma01713BackPage;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客編集（個人）ボタンの権限フラグ
	 */
	@PageScope
	public boolean doHmma01706999AuthFlg;
	/**
	 * ホームページリンクフラグ
	 */
	@PageScope
	public boolean goKyaHpUrlFlg;

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

	/**
	 * 顧客グループ項目の編集有効
	 */
	@PageScope
	public boolean itemAble;

	/**
	 * メルマガ用表示フラグ（購読メルマガリンクの表示）
	 */
	@PageScope
	public boolean mgDspFlg;

	/**
	 * メルマガ用表示フラグ（配信履歴リンクの表示）
	 */
	@PageScope
	public boolean mgSendDspFlg;

	/**
	 * 売上用表示フラグ
	 */
	@PageScope
	public boolean salesDspFlg;

	/**
	 * 所属店舗顧客検索フラグ
	 */
	@PageScope
	public boolean kokyakuOfficeSearchFlag;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * 会員ランク 有効期間表示有無
	 */
	@PageScope
	public boolean rankLimitDspFlg;

	/**
	 * ダミー顧客フラグ表示
	 */
	@PageScope
	public boolean dummyflagDisp;

	/*----------------------------------------------*/
	/* 用途別情報表示項目フラグ						*/
	/*----------------------------------------------*/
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
	public boolean dkiAddress;
	/**
	 * 電話番号表示フラグ
	 */
	public boolean dkiTel;

	/**
	 * FAX番号表示フラグ
	 */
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

	/**
	 * 来店周期表示フラグ
	 */
	@PageScope
	public boolean dkiRaitenCycle;

	/**
	 * 支払額合計表示フラグ
	 */
	@PageScope
	public boolean dkiSalesTotal;

	/*----------------------------------------------*/
	/* 項目notNull表示フラグ						*/
	/*----------------------------------------------*/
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

	/**
	 * メール配信対象除外フラグ
	 */
	@PageScope
	public boolean sendMailJyogaiFlg;

	/**
	 * 来店周期表示フラグ
	 */
	@PageScope
	public boolean kyaRaitenCycleFlg;

	/**
	 * 支払額合計表示フラグ
	 */
	@PageScope
	public boolean kyaSalesTotalFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01704Logic hmma01704Logic;

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class doHmma01700() {

		//一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * 変更画面遷移
	 * @return
	 */
	public Class doHmma01706() {

		//変更画面に遷移
		return Hmma01706Page.class;
	}

	/**
	 * 担当者詳細画面遷移
	 * @return
	 */
	public Class doHmma01752() {

		//一覧画面に遷移
		return Hmma01752Page.class;
	}

	/**
	 * 決裁者詳細画面遷移
	 * @return
	 */
	public Class doHmma01755() {

		//一覧画面に遷移
		return Hmma01755Page.class;
	}

	/**
	 * 代表者詳細画面遷移
	 * @return
	 */
	public Class doHmma01758() {

		//一覧画面に遷移
		return Hmma01758Page.class;
	}

	/**
	 * Live Members利用状況確認画面
	 * @return
	 */
	public Class<?> doHmma01713() {
		this.hmma01713BackPage = Hmma01704Page.class;
		//Live Members利用状況確認画面に遷移
		return Hmma01713Page.class;
	}

	/**
	 * @return
	 */
	public Class initialize() throws IOException,Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		//画面入力パラメータチェック
		if(null == this.kokyakuCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//表示ボタン設定
		//this.hmma01704Logic.getKokyakuItem(this);
		//共通画面戻り値を設定
		this.windowRetPage = Hmma01704Page.class;

		//顧客情報の取得
		kyaDtoFor = this.hmma01704Logic.getKokyakuDspData(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
		//顧客管理グループリンク情報の取得
		kkglDtoForUpd = this.hmma01704Logic.getKokyakuKanriGropupLinkData(this.kokyakuCd);

		//顧客グループのタブ表示用
		kokyakuKanriGroupDtoItems = this.hmma01704Logic.getKokyakuGrpTub(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);

//		//ＰＯＳシステム管理取得
//		this.posSysDto = this.hmma01704Logic.getPosSystemManage(this.hansokuUserDto.getCompanyCd());

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01704Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//初期表示基本情報
		this.doKihon();

		// 表示データ取得
		this.kmMileageItems = this.hmma01704Logic.getKmMileageItems(this, 0, 0);

		// マイレージのリンク文字列を設定
		this.setMileageDetailsSrc();

		//ページにセット
		this.setPageInfo();

		//顧客グループ項目の編集権限（とりあえずはFEJのみで利用可、最終的には全ての会社で使う
		itemAble = this.hmma01704Logic.isItemAble(this.hansokuUserDto.getCompanyCd());

		//顧客グループタブの選択を初期化
       	selKokyakuGroupCode = null;

		//FEJのためパスワード追加
//		this.inputAblePass = hmma01704Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());
//		if (this.inputAblePass) {
			this.kyaPass = this.kyaDtoFor.getKyaPass();
//		}

		if (kyaDtoFor.getKyaPass() != null && !"".equals(kyaDtoFor.getKyaPass())) {
			this.liveMembersRegisterFlag = true;
			this.liveMembersLoginUrl = this.hmCommonLogic.getLiveMembersLoginUrl(kyaDtoFor.getCompanyCd(), kyaDtoFor.getKokyakuCd());
		} else {
			this.liveMembersRegisterFlag = false;
			//所属店舗グループ内の一番小さいオフィスコードを取得
			this.liveMembersRegisterUrl = this.hmma01704Logic.getLiveMembersRegisterUrl(kyaDtoFor.getCompanyCd(), kyaDtoFor.getKyaKaiinNo(), this.hansokuUserDto.getTenpoGroupNo());
		}


		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma01704Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        this.kokyakuOfficeSearchFlag = this.hmma01704Logic.isKokyakuOfficeSearchFlag(this.getHansokuUserDto().getCompanyCd());
		this.kokyakuOfficeItems = this.officeDao.selectByKomKokyakuCd(kyaDtoFor.getCompanyCd(), kyaDtoFor.getKokyakuCd());


        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {

        	KokyakuMemberRankDto kokyakuMemberRankDto = this.hmma01704Logic.getKokyakuMemberRankDto(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
        	if (kokyakuMemberRankDto != null) {

				//会員ランク名
				this.memberRankName = kokyakuMemberRankDto.getMemberRankName();

				//有効期間
				if (kokyakuMemberRankDto.isMemberRankLimitFlg()) {
					//会員有効期間（開始）
					this.rankLimitStartDate = kokyakuMemberRankDto.getRankLimitStartDate();
					//会員有効期間（終了）
					this.rankLimitEndDate = kokyakuMemberRankDto.getRankLimitEndDate();
				} else {
					this.rankLimitStartDate = null;
					this.rankLimitEndDate = null;
				}

				//有効期間表示有無
				if (this.rankLimitStartDate != null && this.rankLimitEndDate != null) {
					this.rankLimitDspFlg = true;
				} else {
					this.rankLimitDspFlg = false;
				}
        	}
        }

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		//ダミー顧客フラグ表示
        this.dummyflagDisp = this.isDummyflagDisp();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//ページにセット
		this.setPageInfo();

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(){

		//顧客情報ページにセット
		this.kyaPostNo = this.kyaDtoFor.getKyaPostNo();
		this.kyaAddDsp = this.kyaDtoFor.getKyaAddDsp();
		this.kyaAddressDsp = this.kyaDtoFor.getKyaAddressDsp();
		this.mKyaTelDsp = this.kyaDtoFor.getKyaTelDsp();
		this.kyaFaxDsp = this.kyaDtoFor.getKyaFaxDsp();
		this.mHaUserName = this.kyaDtoFor.getHaUserName();
		this.makKbnDsp = this.kyaDtoFor.getMakKbnDsp();
		this.kokyakuKanriGroupLinkItems = this.kkglDtoForUpd;
		this.kyaName = this.kyaDtoFor.getKyaName();
		this.kyaFurigana = this.kyaDtoFor.getKyaFurigana();
		this.kyaKeisyo = this.kyaDtoFor.getKyaKeisyo();
		this.kyaBirthday = this.kyaDtoFor.getKyaBirthday();
		this.kyaHpUrl = this.kyaDtoFor.getKyaHpUrl();
		this.kyaMailAddress = this.kyaDtoFor.getKyaMailAddress();
		this.mgFlg = this.kyaDtoFor.isMgFlg();
		this.afmailFlg = this.kyaDtoFor.isAfmailFlg();
		this.nlmailFlg = this.kyaDtoFor.isNlmailFlg();
		this.lmappPushFlg = this.kyaDtoFor.isLmappPushFlg();
		this.enqFlg = this.kyaDtoFor.isEnqFlg();
		this.kyaGyosyuDsp = this.kyaDtoFor.getKyaGyosyuDsp();
		this.kyaTanName = this.kyaDtoFor.getKyaTanName();
		this.kyaKetName = this.kyaDtoFor.getKyaKetName();
		this.kyaDaiName = this.kyaDtoFor.getKyaDaiName();
		if( !GrStr.isBlank(this.kyaDtoFor.getKyaShohon()) ){
			this.kyaShohonDsp = Long.valueOf(this.kyaDtoFor.getKyaShohon());
		}
		if( !GrStr.isBlank(this.kyaDtoFor.getKyaEmp()) ){
			this.kyaEmpDsp = Long.valueOf(this.kyaDtoFor.getKyaEmp());
		}
		if( !GrStr.isBlank(this.kyaDtoFor.getKyaNensyou()) ){
			this.kyaNensyouDsp = Long.valueOf(this.kyaDtoFor.getKyaNensyou());
		}
		//来店数
		this.kyaVisitCount = this.kyaDtoFor.getKyaVisitCount();
		this.kyaLastPurchaseDate = this.kyaDtoFor.getKyaLastPurchaseDate();
		this.kyaBikou = this.kyaDtoFor.getKyaBikou();
		this.mRegDate = this.kyaDtoFor.getRegDate();
		this.kyaKaiinNo = this.kyaDtoFor.getKyaKaiinNo();
		this.kyaPublicKaiinNo = this.kyaDtoFor.getKyaPublicKaiinNo();
		this.lmAppUseFlag = this.kyaDtoFor.getLmAppUseFlag();
		this.kyaDummyFlag = this.kyaDtoFor.isKyaDummyFlag();
		this.patientRegistrationCardNumber = this.kyaDtoFor.getPatientRegistrationCardNumber();
		//ホームページリンクフラグセット
		if( !GrStr.isBlank(this.kyaHpUrl) )this.goKyaHpUrlFlg = true;


		//顧客編集で使用データの配置
		this.kyaPostNo1 = this.kyaDtoFor.getKyaPostNo1();
		this.kyaPostNo2 = this.kyaDtoFor.getKyaPostNo2();
		this.kyaAddCd = this.kyaDtoFor.getKyaAddCd();
		this.kyaAddress1 = this.kyaDtoFor.getKyaAddress1();
		this.kyaAddress2 = this.kyaDtoFor.getKyaAddress2();
		this.kyaAddress3 = this.kyaDtoFor.getKyaAddress3();
		this.kyaTel1 = this.kyaDtoFor.getKyaTel1();
		this.kyaTel2 = this.kyaDtoFor.getKyaTel2();
		this.kyaTel3 = this.kyaDtoFor.getKyaTel3();
		this.kyaFax1 = this.kyaDtoFor.getKyaFax1();
		this.kyaFax2 = this.kyaDtoFor.getKyaFax2();
		this.kyaFax3 = this.kyaDtoFor.getKyaFax3();
		this.kyaTantouCd = this.kyaDtoFor.getKyaTantouCd();
		this.makKbn = this.kyaDtoFor.getMakKbn();
		this.kyaMailGrpCd = this.kyaDtoFor.getKyaMailGrpCd();
		this.kyaGyosyuCd = this.kyaDtoFor.getKyaGyosyuCd();
		this.kyaShohon = this.kyaDtoFor.getKyaShohon();
		this.kyaEmp = this.kyaDtoFor.getKyaEmp();
		this.kyaNensyou = this.kyaDtoFor.getKyaNensyou();
		this.regDate = this.kyaDtoFor.getRegDate();
		this.kyaPoint = this.kyaDtoFor.getKyaPoint();
		//最新購入・来店日を日付入力と時間入力に分割
		if( null != this.kyaDtoFor.getKyaLastPurchaseDate()){
			this.kyaLastPurchaseDay = this.hmma01704Logic.getDay(this.kyaDtoFor.getKyaLastPurchaseDate());
			this.kyaLastPurchaseTime = this.hmma01704Logic.getTime(this.kyaDtoFor.getKyaLastPurchaseDate());
		}

		//メール送信対象からの除外表示
   	   	int limitErrCnt = this.hmCommonLogic.getIntegerParam( null, null, "err.mail.limit.count" );
		if ((!this.mgFlg || !this.enqFlg) && this.kyaDtoFor.getKyaMailSendErrorCount() >= limitErrCnt) {
			this.sendMailJyogaiFlg = true;
		} else {
			this.sendMailJyogaiFlg = false;
		}

		if (this.doPosUseFlg) {
    		//来店周期
    		kyaRaitenCycle = this.kyaDtoFor.getKyaVisitAvg();
		}

		//notNullセット
		this.notNulFlgSet();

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
		this.dkiRaitenCycle = this.itemDto.isDkiRaitenCycle();
		this.dkiSalesTotal = this.itemDto.isDkiSalesTotal();

	}


	/**
	 * 基本情報表示
	 * @return
	 */
	public Class doKihon(){

		//ページにセット
		this.setPageInfo();

		//全項目表示
		this.itemDto = this.hmma01704Logic.itemAllTrue(this);
		//表示項目セット
		this.setDispFlg();
		//グループ企業ソート設定(顧客名の50音昇順)
		if(GrStr.isBlank(this.gkiSort))this.gkiSort = HmConst.SORT_KYANAME_ASC;
		//社名表示文字数取得
		int nameCutSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma01704.name.cutsize");
		//住所表示数取得
		int addCutSize = this.hmCommonLogic.getIntegerParam(null, null, "hmma01704.add.cutsize");
		//当社担当者名カットサイズの取得
		int huNameCutSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma00012.huName.cutsize");
		//グループ企業
		this.kokyakuGroupItems = this.hmma01704Logic.kokyakuGroup( this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd, nameCutSize, addCutSize, huNameCutSize,gkiSort);

//		//購入表示項目取得
//		DisKigyoKokyakuItemDto posItemDto = this.hmma01704Logic.getDipItem(
//				this.hansokuUserDto.getCompanyCd(),
//				HmConst.INIT_KOKYAKU_YOUTO_URIAGE);
//		if (posItemDto != null) {
//    		itemDto.setDkiRaitenCycle(posItemDto.isDkiRaitenCycle());
//    		itemDto.setDkiSalesTotal(posItemDto.isDkiSalesTotal());
//		}

		if (this.doPosUseFlg) {
    		this.kyaSalesTotal =
    			this.hmma01704Logic.getKyaSalesTotal(this.hansokuUserDto.getCompanyCd(), this.kyaDtoFor.getKyaKaiinNo());
		}

		//グループ企業再度
		if( 0 < kokyakuGroupItems.size()  ){
			this.kokyakuGroupDspFlg = true;
		}else{
			this.kokyakuGroupDspFlg = false;
		}

		//表示項目セット
		this.setDispFlg();

		return null;
	}

	/**
	 * 顧客グループタブ項目
	 * @return
	 */
	public Class doHmma01793() {

		if (kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {
        	selKokyakuGroupCode = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
    		return Hmma01793Page.class;
		} else {
			return null;
		}
	}

	/**
	 * 施術履歴画面へ遷移
	 * @return
	 */
	public Class doHmma01797() {

		this.hmma01797BackPage = Hmma01704Page.class;
    	return Hmma01797Page.class;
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
		//敬称
		if(!GrStr.isBlank(this.kyaKeisyo)){
			this.kyaKeisyoDspFlg = true;
		}else{
			this.kyaKeisyoDspFlg = false;
		}
		//郵便番号・都道府県・住所
		if( !GrStr.isBlank(this.kyaPostNo) || !GrStr.isBlank(this.kyaAddDsp) || !GrStr.isBlank(this.kyaAddressDsp)){
			this.kyaAddressNotNullDspFlg = true;
		}else{
			this.kyaAddressNotNullDspFlg = false;
		}
		//電話番号Ｍ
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
		if( null != this.kyaVisitCount){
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
//		if(  null != this.posSysDto && this.posSysDto.isPsmPointActive()){
//			this.kyaPointDspFlg = true;
//			//累計ポイントnullチェック
//			if( null == this.kyaPoint )this.kyaPoint = 0;
//		}else{
//			this.kyaPointDspFlg = false;
//		}
		this.kyaPointDspFlg = this.hmma01704Logic.getPointActive(this.hansokuUserDto.getCompanyCd());
		if (this.kyaPointDspFlg && null == this.kyaPoint ) this.kyaPoint = 0;
		//備考
		if( !GrStr.isBlank(this.kyaBikou)){
			this.kyaBikouDspFlg = true;
		}else{
			this.kyaBikouDspFlg = false;
		}
		//来店周期
		if( null != this.kyaRaitenCycle ){
			this.kyaRaitenCycleFlg = true;
		}else{
			this.kyaRaitenCycleFlg = false;
		}
		//支払額合計
		if( null != this.kyaSalesTotal ){
			this.kyaSalesTotalFlg = true;
		}else{
			this.kyaSalesTotalFlg = false;
		}
	}


	/**
	 * 企業名onclickのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameLinkOnclick(){

		String ret = null;

		//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
		ret = HmConst.JS_CALL_KIGYO + "(" + this.kokyakuGroupItems.get(this.kokyakuGroupIndex).getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";

		return ret;
	}

	/**
	 * 登録日付ソートボタン処理
	 * @return
	 */
	public Class doRegDateSort(){

		// データ検索
		this.gkiSort = true == HmConst.SORT_REGDATE_ASC.equals( this.gkiSort ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		//基本情報取得
		this.doKihon();

		return null;
	}

	/**
	 * 登録日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.gkiSort ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 登録日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.gkiSort ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 社名ソートボタン処理
	 * @return
	 */
	public Class doKyaNameSort(){

		// データ検索
		this.gkiSort = true == HmConst.SORT_KYANAME_ASC.equals( this.gkiSort ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		//基本情報取得
		this.doKihon();

		return null;
	}

	/**
	 * 社名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortAscStyle(){

		return true == HmConst.SORT_KYANAME_ASC.equals( this.gkiSort ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 社名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortDescStyle(){

		return true == HmConst.SORT_KYANAME_DESC.equals( this.gkiSort ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(グループ企業)
	 * @return　cssのクラス名
	 */
	public String getKokyakuGrouprowStyleClass() {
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

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 権限設定
	 */
	public void setAuthority(){

		super.setAuthority();

		this.doHmma01706999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01706-999");

		//メルマガ用表示
		this.mgDspFlg = this.hmma01704Logic.getDspRole(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_MM);
		if (mgDspFlg) {

			//購読メルマガ件数
    		List<String> tkbnList = new ArrayList<String>();
    		tkbnList.add(HmConst.MG_TARGETKBN_FORMREGIST);
    		int mgCnt = this.hmma01704Logic.getMailMagazineLisCnt(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd, tkbnList);
    		if (mgCnt == 0) {
    			mgDspFlg = false;
    		}
    		//メルマガ配信履歴件数
    		int mgSendCnt = this.mailMagazineLogic.sendMgRirekiCnt(this.getHansokuUserDto().getCompanyCd(), kokyakuCd);
    		if (mgSendCnt == 0) {
    			mgSendDspFlg = false;
    		} else {
    			mgSendDspFlg = true;
    		}
		}

		//購入用表示
		this.salesDspFlg = this.hmma01704Logic.getDspRole(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_URIAGE);
		if (salesDspFlg) {
    		// 全件数取得
    		int salesCnt = this.hmma01704Logic.getSalesAllCount(this.hansokuUserDto.getCompanyCd(), this.kyaDtoFor.getKyaKaiinNo());
    		if (salesCnt == 0) {
    			salesDspFlg = false;
    		}

		}

	}

	/**
	 * ＨＰアドレスリンクgoKyaHpUrl
	 * get + 先頭大文字にしてId名　＋Href
	 */
	  public String getGoKyaHpUrlHref() {
	    return this.kyaHpUrl;
	  }


	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * 顧客グループタブオンクリックイベント
	 * @return
	 */
	public String getkokyakuGroupTubOnclick() {

		//自画面以外はオンクリック可能
		if (selKokyakuGroupCode != null && kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {

        	Integer tubKGrpCd = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
			if (tubKGrpCd.compareTo(selKokyakuGroupCode) == 0) {
				return "";
			}
		}
		return 	"linkSubmit('includeChildBody:hmma01704Form:kokyakuKanriGroupDtoItems:" + this.kokyakuKanriGroupDtoIndex + ":doHmma01793');";
	}

	/**
	 * 顧客グループタブ選択の有無表示
	 * @return
	 */
	public String getkokyakuGroupTubClass() {

		//自画面の場合タブの色を変える
		if (selKokyakuGroupCode != null && kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {

        	Integer tubKGrpCd = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
			if (tubKGrpCd.compareTo(selKokyakuGroupCode) == 0) {
				return "stay";
			}
		}
		return "";
	}

	/**
	 * メールアドレス区分の画像
	 * @return
	 */
	public String getMakKbnImgSrc() {

		if (kyaMailAddressDspFlg) {
			if (HmConst.MAK_KBN_PC.equals(makKbn)) {
				return "../../../img/hmma/icon/pc.png";
			} else {
				return "../../../img/hmma/icon/mobile.png";
			}
		}
		return "";
	}

	/**
	 * 顧客名の有無
	 *
	 * @return
	 */
	public boolean isNullNameValue() {
		if (GrStr.isBlank(kyaName)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * メールアドレスmailto
	 * @return
	 */
	public String getKyaMailAddressMailToHref() {

		if (kyaMailAddressDspFlg) {
			return "mailto:" + kyaMailAddress;
		}
		return "";
	}

	/**
	 * 会員番号の有無
	 * @return
	 */
	public boolean isBlankKyaKaiinNo() {

		if (GrStr.isBlank(this.kyaPublicKaiinNo)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 会員募集設定の有効
	 * @return
	 */
	public boolean isKaiinBosyu() {

		if (ArrayUtils.indexOf(appFunctionCds, HmConst.APP_FUNCTION_CTRL_KAIIN_BOSYU) >= 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * @return
	 */
	public String getOfNameDispCutTitle() {
		return this.ofName;
	}

	/**
	 * @return
	 */
	public String getOfNameDispCut() {
		if (this.ofNameDisp != null && this.ofNameDisp.length() > 14) {
			return this.ofNameDisp.substring(0, 13) + "...";
		}
		return this.ofNameDisp;
	}

	/**
	 * @return
	 */
	public String getKokyakuGroupNameCutTitle() {
		return this.kokyakuGroupName;
	}

	/**
	 * @return
	 */
	public String getKokyakuGroupNameCut() {
		if (this.kokyakuGroupName != null && this.kokyakuGroupName.length() > 14) {
			return this.kokyakuGroupName.substring(0, 13) + "...";
		}
		return this.kokyakuGroupName;
	}

	/**
	 * マイレージ詳細のソースを設定する
	 * @return
	 */
	private void setMileageDetailsSrc() {
		StringBuffer src = new StringBuffer();

		for (KokyakuMileageDto dto:this.kmMileageItems){
			src = src.delete(0, src.length());
			src.append("<a onclick=openMileageDetail(");
			src.append(dto.getKyaMileageNo());
			src.append(");>");
			src.append(dto.getKyaMileageName());
			src.append("</a>");

			dto.setMileageLink(src.toString());
		}
	}

	/**
	 * 会員ランクの有無
	 *
	 * @return
	 */
	public boolean isNullMemberRankName() {
		return (this.memberRankName == null);
	}
}
