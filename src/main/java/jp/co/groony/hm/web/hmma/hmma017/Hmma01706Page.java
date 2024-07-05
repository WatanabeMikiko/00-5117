/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.KokyakuMemberRankDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MemberRankDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.OfficeDtoComparatorByOfSortNo;
import jp.co.groony.hm.logic.PublicKaiinNoLogic;
import jp.co.groony.util.GrStr;

/**
 * 顧客企業編集
 * @author matuda
 *
 */
public class Hmma01706Page extends Hmma017Page{


/*----------------------------------------------*/
/* FEJのためパスワード追加（後で消す）			*/
/*----------------------------------------------*/

	@SubapplicationScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression( messageId="Eapp0006",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doUpdate")
	public String kyaPass;

//	public boolean inputAblePass;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 当社担当区分（null:区分条件解除）
	 */
	public final String ROLE_KBN = null;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01706";
	/**
	 * メールnullフラグ
	 */
	@PageScope
	public boolean mailNullFlg;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 担当者コード(当社担当者)
	 */
	@SubapplicationScope
	public String kyaTantouCd;
	/**
	 * 社名
	 */
	@SubapplicationScope
	@Length(maximum=200, target="doUpdate")
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doUpdate")
	public String kyaName;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	@Length(maximum=200, target="doUpdate")
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA_ZENKAKKO, target="doUpdate")
	public String kyaFurigana;
	/**
	 * 敬称
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
	public String kyaKeisyo;
	/**
	 * 郵便番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String kyaPostNo1;
//	/**
//	 * 郵便番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaPostNo2;
	/**
	 * 都道府県コード
	 */
	@SubapplicationScope
	public String kyaAddCd;
	/**
	 * 都道府県名
	 */
	@SubapplicationScope
	public String kyaAddNm;
	/**
	 * 住所1(市町村)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doUpdate")
	public String kyaAddress1;
	/**
	 * 住所2(区番地建物)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doUpdate")
	public String kyaAddress2;
	/**
	 * 住所3(予備)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doUpdate")
	public String kyaAddress3;
	/**
	 * 電話番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String kyaTel1;
//	/**
//	 * 電話番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaTel2;
//	/**
//	 * 電話番号3
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaTel3;
	/**
	 * FAX番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String kyaFax1;
//	/**
//	 * FAX番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaFax2;
//	/**
//	 * FAX番号3
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaFax3;
	/**
	 * ホームページURL
	 */
	@SubapplicationScope
	@RegularExpression( messageId="Eapp0023",pattern = HmConst.PATTERN_URL, target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	public String kyaHpUrl;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	@Email(target="doUpdate", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doUpdate")
	public String kyaMailAddress;
	/**
	 * メールアドレス区分
	 */
	@SubapplicationScope
	public String makKbn;
	/**
	 * メールアドレス区分名
	 */
	@SubapplicationScope
	public String makKbnNm;
	/**
	 * 顧客グループ一覧リストインデックス
	 */
	public int kokyakuKanriGroupIndex;
	/**
	 * 顧客グループリスト
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupDto> kokyakuKanriGroupItems;
	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;
	/**
	 * 顧客グループチェックフラグ
	 */
	@PageScope
	public boolean checkFlag;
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
	 * 設立
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd", target="doUpdate,doHmma01751,doHmma01754,doHmma01757")
	public Date kyaBirthday;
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
	 * 会員番号（表向きの会員番号は公開会員番号になったため、保持させておくだけ）
	 */
	@SubapplicationScope
//	@Length(maximum=20, target="doUpdate")
//	@RegularExpression( messageId="Eapp0005",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doUpdate")
	public String kyaKaiinNo;
	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	@Length(maximum=20, target="doUpdate")
	@RegularExpression(messageId="Wapp0021",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doUpdate")
	public String kyaPublicKaiinNo;
	/**
	 * 購入回数
	 */
	@SubapplicationScope
	@Length(maximum=2000, target="doUpdate")
	public Integer kyaVisitCount;
	/**
	 * ポイント残高
	 */
	@SubapplicationScope
	@Length(maximum=2000, target="doUpdate")
	public Integer kyaPoint;
	/**
	 * 最新購入・来店日(yyyy/MM/dd)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd", target="doUpdate,doHmma01751,doHmma01754,doHmma01757")
	@SubapplicationScope
	public Timestamp kyaLastPurchaseDay;
	/**
	 * 最新購入・来店時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm", target="doUpdate,doHmma01751,doHmma01754,doHmma01757")
	public Timestamp kyaLastPurchaseTime;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doUpdate")
	public String kyaBikou;

	/**
	 * 会員番号発行用オフィスコード
	 */
	@SubapplicationScope
	public Integer kaiinNoOfficeCd;

	/**
	 * 所属店舗リストインデックス
	 */
	public int kokyakuOfficeIndex;
	/**
	 * 所属店舗リスト
	 */
	@SubapplicationScope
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
	 * 所属店舗フラグ
	 */
	@PageScope
	public boolean komFlg;

	/**
	 * 所属店舗の変更可フラグ
	 * true 変更不可
	 */
	public boolean komDisableFlg;

	/**
	 * ダミー顧客フラグ
	 */
	@SubapplicationScope
	public boolean kyaDummyFlag;

	/**
	 * 診察券番号
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doUpdate")
	public String patientRegistrationCardNumber;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 当社担当者リスト
	 */
	@PageScope
	public List<FormListDto> kyaTantouCdItems;
	/**
	 * 都道府県リスト
	 */
	@PageScope
	public List<FormListDto> kyaAddCdItems;
	/**
	 * メールアドレス区分リスト
	 */
	@PageScope
	public List<FormListDto> makKbnItems;
	/**
	 * メール区分リスト
	 */
	@PageScope
	public List<FormListDto> kyaMailGrpCdItems;
	/**
	 * 業種リスト
	 */
	@PageScope
	public List<FormListDto> kyaGyosyuCdItems;

//↓↓↓↓↓グループ企業一覧↓↓↓↓↓↓↓↓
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
	 * グループ顧客コード
	 */
	@PageScope
	public Integer grpKokyakuCd;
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

//	↑↑↑↑↑↑↑グループ企業一覧↑↑↑↑↑↑↑↑

//	↓↓↓↓↓↓↓↓メールマガジンリスト↓↓↓↓↓↓↓↓↓
	/**
	 * メールマガジンIndx
	 */
	@PageScope
	public int mailMagazineIndex;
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
	/**
	 * チェックボックスダミー
	 */
	@PageScope
	public String dummyChk;
//	↑↑↑↑↑↑↑↑メールマガジンリスト↑↑↑↑↑↑↑↑↑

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
	 * 会員番号発行用オフィスコードリスト
	 */
	@SubapplicationScope
	public List<FormListDto> kaiinNoOfficeCdItems;

 	/**
	 * 会員ランクリスト
	 */
	@PageScope
	public List<FormListDto> memberRankCdItems;

	/**
	 * 会員ランクコード
	 */
	@PageScope
	public Integer memberRankCd;

	/**
	 * 会員有効期間（開始）
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doUpdate")
	public Timestamp rankLimitStartDate;

	/**
	 * 会員有効期間（終了）
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doUpdate")
	public Timestamp rankLimitEndDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客情報（担当者・決裁者・代表者）
	 */
	@SubapplicationScope
	public KokyakuDto kyaDtoFor;
	/**
	 * 一覧項目（顧客コード）
	 */
	@SubapplicationScope
	public Integer kokyakuCd;
	/**
	 * グループ企業一覧ソート
	 */
	@PageScope
	public String sortType01750;
	/**
	 * 存在チェック用の変更前名前
	 */
	@PageScope
	public String kyaNameOld;
	/**
	 * 存在チェック用の変更前メールアドレス
	 */
	@PageScope
	public String kyaMailAddressOld;
//	/**
//	 * 存在チェック用の変更前会員番号
//	 */
//	@PageScope
//	public String kyaKaiinNoOld;
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;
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
	 * 顧客管理グループリンク情報（更新用）
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupLinkDto> kkglDtoForUpd;

	/**
	 * グループ企業ソート
	 */
	@SubapplicationScope
	public String gkiSort;

//	/**
//	 * ＰＯＳ管理システム情報
//	 */
//	@PageScope
//	public PosSystemManageDto posSysDto;

	/**
	 * 元ポイント残高
	 */
	@PageScope
	public Integer kyaPointOrg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 更新フラグ
	 */
	@SubapplicationScope
	public boolean upDateFlg;
	/**
	 * メルマガリスト表示フラグ
	 */
	@PageScope
	public boolean mgLisDspFlg;

	/**
	 * 累計ポイント
	 */
	@PageScope
	public boolean kyaPointDspFlg;

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

	/**
	 * 店舗毎の公開会員番号設定があるかどうかのフラグ
	 */
	@PageScope
	public boolean publicKaiinNoOfficeFlg;

	/**
	 * 公開会員番号の店舗毎固定値が設定されていて、
	 * ""またはnullのオフィスコード一覧（カンマ区切り）
	 */
	@PageScope
	public String officeFixedValueNotSetList;

	/**
	 * 所属店舗顧客検索フラグ
	 */
	@PageScope
	public boolean kokyakuOfficeSearchFlag;

	/**
	 * LMアプリ登録フラグ
	 */
	@PageScope
	public boolean lmappRegistrationFlag;

	/**
	 * ダミー顧客フラグ表示
	 */
	@PageScope
	public boolean dummyflagDisp;

/*----------------------------------------------*/
/* 顧客詳細										*/
/*----------------------------------------------*/

		/**
		 * ビュー区分（メルマガビュー、DMビューなど）
		 */
		@SubapplicationScope
		public Integer viewKbn;
		/**
		 * 詳細表示フラグ
		 */
		@PageScope
		public boolean kigyouDataFlg;
		/**
		 * サブウインドウの戻り先
		 */
		@SubapplicationScope
		public Class<?> windowRetPage;
		/**
		 * 表示選択顧客コード（kokyakuCd重複対応用）
		 */
		@SubapplicationScope
		public Integer hmma00012kokyakuCd;

		/**
		 * 会員ランク機能フラグ
		 */
		@PageScope
		public boolean customizeMemberRankFlg;

		/**
		 * 選択した会員ランクの有効期間有無
		 */
		@PageScope
		public boolean selectMemberRankLimitFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01706Logic hmma01706Logic;

	/**
	 * 選択した顧客のセッションキー
	 */
	public static final String SELECTED_KOKYAKU_LIST_KEY = "hmma01750If_selected_kokyaku";

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmma01706Page.class);

	/**
	 * 公開会員番号ロジック
	 */
	public transient PublicKaiinNoLogic publicKaiinNoLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma01706Page.class;
		//担当者リストの取得
		this.kyaTantouCdItems = this.hmma01706Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		//都道府県リストを取得
		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//メールアドレス区分リスト
		this.makKbnItems =  this.hmCommonLogic.getFormList(null, HmConst.HCD_TARGET_KBN);
		//メール区分リスト
		this.kyaMailGrpCdItems = this.hmma01706Logic.getMailGroupLis(this.hansokuUserDto.getCompanyCd());
		//業種リストを取得
		this.kyaGyosyuCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_GYOUSYU_CD);
		//当社担当者初期値ログイン者ＩＤセット
		if(GrStr.isBlank(this.kyaTantouCd)) this.kyaTantouCd = getHansokuUserDto().getHaUserId();
		//購入回数初期値セット
		if( null == this.kyaVisitCount) this.kyaVisitCount = 0;
		//累計ポイント初期値セット
		if( null == this.kyaPoint) this.kyaPoint = 0;
		//グループ企業null対応
		if( null == this.kokyakuGroupItems ) this.kokyakuGroupItems = new ArrayList<KokyakuDto>();
		//顧客グループリスト
		if( null == this.kokyakuKanriGroupItems ) this.kokyakuKanriGroupItems =
			this.hmma01706Logic.getKokyakuKanriGropupData(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd, kkglDtoForUpd);
		//メールマガ購読リスト取得
		List<String> tkbnList = new ArrayList<String>();
		tkbnList.add(HmConst.MG_TARGETKBN_FORMREGIST);
		this.mailMagazineItems = this.hmma01706Logic.getMailMagazineLis(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd, tkbnList);
		//メールマガジンリスト表示フラグセット
		if( this.mailMagazineItems.size() >0 )this.mgLisDspFlg = true;
		//更新フラグセット
		this.upDateFlg = true;
		//顧客管理グループリンク情報の取得 同条件の顧客（個人）編集画面01705でも未使用の為削除10-01-21matuda
		//kkglDtoForUpd = this.hmma01706Logic.getKokyakuKanriGropupLinkData(this.kokyakuCd);
		//詳細画面ページ情報セット
		this.setPageInfo();

		if (GrStr.isBlank(this.sortType01750)) {
			this.sortType01750 = this.gkiSort;
		}

//		//ＰＯＳシステム管理取得
//		this.posSysDto = this.hmma01706Logic.getPosSystemManage(this.hansokuUserDto.getCompanyCd());
//		//累計ポイント (ＰＯＳ管理TBLのポイントシステム有効を確認)
//		if(  null != this.posSysDto && this.posSysDto.isPsmPointActive()){
//			this.kyaPointDspFlg = true;
//		}else{
//			this.kyaPointDspFlg = false;
//		}
		this.kyaPointDspFlg = this.hmma01706Logic.getPointActive(this.hansokuUserDto.getCompanyCd());

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01706Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//元ポイント設定
		this.kyaPointOrg = this.kyaPoint;

		//FEJのためパスワード追加
//		this.inputAblePass = hmma01706Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());
//		if (this.inputAblePass) {
			if( null == this.kyaPass ) this.kyaPass = this.kyaDtoFor.getKyaPass();
//		}

		//店舗毎の公開会員番号設定があるかどうかのフラグ設定
		this.publicKaiinNoOfficeFlg = this.publicKaiinNoLogic.isOfficePublicKaiinNoSetting(this.getHansokuUserDto().getCompanyCd());

		//店舗毎の設定の有無で処理を分ける
		if(this.publicKaiinNoOfficeFlg){

			//店舗一覧取得
			this.kaiinNoOfficeCdItems = this.hmma01706Logic.getOfficeList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.isLimitedDisplayKokyaku1());

			//店舗毎固定値の設定が""またはnullのオフィスコード一覧を作成
			this.officeFixedValueNotSetList = null;
			for(FormListDto flDto : this.kaiinNoOfficeCdItems){
				if(!this.publicKaiinNoLogic.isOfficeFixedValue(this.getHansokuUserDto().getCompanyCd(), Integer.parseInt(flDto.getValue()))){
					if(this.officeFixedValueNotSetList == null){
						this.officeFixedValueNotSetList = flDto.getValue();
					}else{
						this.officeFixedValueNotSetList += "," + flDto.getValue();
					}
				}
			}

		}

		// 住所編集権限がないとき都道府県名称を設定
		if(!this.doHmma017AddrModAuthFlg) {
			// 住所
			for(FormListDto kyaAddDto : kyaAddCdItems) {
				if(kyaAddDto.getValue().equals(this.kyaAddCd)) {
					kyaAddNm = kyaAddDto.getLabel();
					break;
				}
			}
		}

		// メール編集権限がないとき区分名称を設定
		if (!this.doHmma017MailModAuthFlg) {
			for(FormListDto kbnDto : makKbnItems) {
				if(kbnDto.getValue().equals(makKbn)) {
					makKbnNm = kbnDto.getLabel();
					break;
				}
			}
		}

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        this.kokyakuOfficeSearchFlag = this.hmma01706Logic.isKokyakuOfficeSearchFlag(this.getHansokuUserDto().getCompanyCd());
        if (this.kokyakuOfficeItems == null) {

            //[RINX] 顧客の参照範囲を店舗グループに限定
            if (this.isLimitedDisplayKokyaku1()) {
            	//ログイン者の所属店舗
            	this.kokyakuOfficeItems = this.officeDao.selectByUserId2(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());

            	//顧客の所属店舗
            	List<OfficeDto> kokyakuMapOfficeDtoList = this.officeDao.selectKomFlg(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
            	for (OfficeDto kyaOfficeDto : kokyakuMapOfficeDtoList) {
            		if (kyaOfficeDto.isKomFlg()) {

                		//ログイン者の所属店舗に含まれる
                		boolean existsFlg = false;
                		for (OfficeDto userOfficeDto : this.kokyakuOfficeItems) {
                			if (kyaOfficeDto.getOfficeCd().equals(userOfficeDto.getOfficeCd())) {
                				existsFlg = true;
                				userOfficeDto.setKomFlg(true);
                				break;
                			}
                		}
                		//ログイン者の所属店舗に含まれない
                		if (!existsFlg) {
                			//変更不可
                			kyaOfficeDto.setKomDisableFlg(true);
                			this.kokyakuOfficeItems.add(kyaOfficeDto);
                		}
            		}
            	}

            	Collections.sort(this.kokyakuOfficeItems, new OfficeDtoComparatorByOfSortNo());

            } else {
            	this.kokyakuOfficeItems = this.officeDao.selectKomFlg(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
            }
        }

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {
        	this.memberRankCdItems = this.hmma01706Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());

        	KokyakuMemberRankDto kokyakuMemberRankDto = this.hmma01706Logic.getKokyakuMemberRankDto(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
        	if (kokyakuMemberRankDto != null) {

				//会員ランクコード
				this.memberRankCd = kokyakuMemberRankDto.getMemberRankCd();

				//有効期間
				if (kokyakuMemberRankDto.isMemberRankLimitFlg()) {
					//会員有効期間（開始）
					this.rankLimitStartDate = kokyakuMemberRankDto.getRankLimitStartDate();
					//会員有効期間（終了）
					this.rankLimitEndDate = kokyakuMemberRankDto.getRankLimitEndDate();
				} else {
					this.rankLimitStartDate = null;
					//会員有効期間（終了）
					this.rankLimitEndDate = null;
				}

				//選択した会員ランクの有効期間有無
				this.selectMemberRankLimitFlg = kokyakuMemberRankDto.isMemberRankLimitFlg();

        	}
        }

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		//LMアプリ登録フラグ
		this.lmappRegistrationFlag = this.hmma01706Logic.getLmappRegistrationFlag(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);

		//ダミー顧客フラグ表示
		this.dummyflagDisp = this.isDummyflagDisp();

		return null;
	}


	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 権限設定
		this.setAuthority();

//		if( this.kigyouDataFlg ){
//			//ビュー区分セット
//			this.viewKbn = Integer.valueOf(HmConst.KOKYAKU_VIEWKBN_KIHON);
//			//企業詳細画面へ
//			return Hmma017KokyakuDetailKigyoPage.class;
//		}
		//名前（更新前）を設定
		this.kyaNameOld = this.kyaName;
		//メールアドレス（変更前）を設定
		this.kyaMailAddressOld = this.kyaMailAddress;
//		//会員番号（変更前）を設定
//		this.kyaKaiinNoOld = this.kyaKaiinNo;
		//レイアウト情報設定
		this.setInfoForLayout();
		return null;
	}

	/**
	 * テーブルDTOからページ情報を設定する(顧客詳細画面から)
	 */
	public void setPageInfo(){

		//顧客情報ページにセット
		this.companyCd = this.kyaDtoFor.getCompanyCd();

		//各担当名取得
		if(GrStr.isBlank(this.kyaTanName)) this.kyaTanName = this.kyaDtoFor.getKyaTanName();
		if(GrStr.isBlank(this.kyaKetName)) this.kyaKetName = this.kyaDtoFor.getKyaKetName();
		if(GrStr.isBlank(this.kyaDaiName)) this.kyaDaiName = this.kyaDtoFor.getKyaDaiName();

		if(GrStr.isBlank(this.kyaKaiinNo)) this.kyaKaiinNo = this.kyaDtoFor.getKyaKaiinNo();
		if(GrStr.isBlank(this.kyaPublicKaiinNo)) this.kyaPublicKaiinNo = this.kyaDtoFor.getKyaPublicKaiinNo();

	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.kyaPostNo1);
		if (address != null) {
    		//都道府県
			this.kyaAddCd = this.hmmaCommonLogic.hmCommonLogic.getAreaCode(address[0]);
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
	 * 担当登録
	 */
	@TakeOver(type=TakeOverType.INCLUDE)
	public Class<?> doHmma01751() {

		return Hmma01751Page.class;
	}

	/**
	 * 決裁者登録
	 */
	@TakeOver(type=TakeOverType.INCLUDE)
	public Class<?> doHmma01754() {

		return Hmma01754Page.class;

	}

	/**
	 * 代表者登録
	 */
	@TakeOver(type=TakeOverType.INCLUDE)
	public Class<?> doHmma01757() {

		return Hmma01757Page.class;

	}

	/**
	 * グループ企業編集
	 */
	@TakeOver(type=TakeOverType.INCLUDE)
	public Class<?> doKyaRef() {

		//次画面で選択済に表示させるため選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma01706Page.SELECTED_KOKYAKU_LIST_KEY, this.kokyakuGroupItems);

		return Hmma01750IfPage.class;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01700() {

		//一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * 会員ランクの選択
	 *
	 * @return
	 */
	public Class<?> doChangeMemberRank() {

		//選択した会員ランクに有効期間があれば、有効期間の入力項目を表示する
		if (this.memberRankCd != null) {
			MemberRankDto memberRankDto = this.hmma01706Logic.getMemberRankDto(this.getHansokuUserDto().getCompanyCd(), this.memberRankCd);
			if (memberRankDto != null) {
				this.selectMemberRankLimitFlg = memberRankDto.isMemberRankLimitFlg();
			} else {
				this.selectMemberRankLimitFlg = false;
			}
		} else {
			this.selectMemberRankLimitFlg = false;
		}

		return null;
	}

	/**
	 * 顧客編集トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017 + ",kokyakuCd")
	public Class<?> doUpdate()
	throws SRuntimeException, IOException {

		//データチェック
		this.hmma01706Logic.validateData(this);
		//編集
		this.hmma01706Logic.doUpdate(this);

		//ポイントに変更がある場合はログを残す
		if(!this.kyaPointOrg.equals(this.kyaPoint)){
			clog.info( "[hmma01706Page]ポイント変更：会社コード［" + this.getHansokuUserDto().getCompanyCd() + "］顧客コード［" + this.kokyakuCd + "］変更前ポイント［" + this.kyaPointOrg + "］変更後ポイント［" + this.kyaPoint + "］" );
		}

		//一覧画面に遷移
		return Hmma01704Page.class;
	}

	/**
	 * 顧客企業の削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doDelete()
	throws Exception{

		//削除
		this.hmma01706Logic.deleteById(this);

		//一覧画面に遷移
		return Hmma01700Page.class;
	}

//	↓↓↓↓↓↓↓↓グループ企業一覧↓↓↓↓↓↓↓↓↓↓↓

	/**
	 * 登録日付ソートボタン処理
	 * @return
	 */
	public Class<?> doRegDateSort(){

		if (HmConst.SORT_REGDATE_ASC.equals(this.sortType01750)) {
    		// regDateの昇順でソート
    		Collections.sort(this.kokyakuGroupItems, new Comparator<KokyakuDto>() {
    			public int compare(KokyakuDto tc1, KokyakuDto tc2) {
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
		} else {
    		// regDateの降順でソート
    		Collections.sort(this.kokyakuGroupItems, new Comparator<KokyakuDto>() {
    			public int compare(KokyakuDto tc1, KokyakuDto tc2) {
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
		}

		this.sortType01750 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType01750 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;

		return null;
	}

	/**
	 * 会員番号自動発行ボタン
	 * @return
	 */
	public Class<?> doPublicKaiinNo() throws Exception{

		try{
			//公開会員番号を発行する
			this.kyaPublicKaiinNo = this.publicKaiinNoLogic.getNewPublicKaiinNo(this.getHansokuUserDto().getCompanyCd(), this.kaiinNoOfficeCd, this.getHansokuUserDto().getHaUserId());
		}catch(PublicKaiinNoLogic.PublicKaiinNoLogicException e){
			int exceptionCode = e.getExceptionCode();
			if(exceptionCode == PublicKaiinNoLogic.EXCEPTION_CODE_SEQUENCE_DIGIT_OVER){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma01706Form:kyaPublicKaiinNo", "Iapp0013");
			}else{
				//桁数以外のエラーはExceptionをthrowする
				throw new Exception(e);
			}
		}

		return null;
	}

	/**
	 * 登録日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType01750 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 登録日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType01750 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 社名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class<?> doKyaNameSort(){

		if (HmConst.SORT_KYANAME_ASC.equals(this.sortType01750)) {
    		// kyaNameの昇順でソート
    		Collections.sort(this.kokyakuGroupItems, new Comparator<KokyakuDto>() {
    			public int compare(KokyakuDto tc1, KokyakuDto tc2) {
    				String tc1Name = tc1.getKyaName();
    				String tc2Name = tc2.getKyaName();
    				if (tc1Name.compareTo(tc2Name) < 0) {
    					return -1;
    				} else if (tc1Name.compareTo(tc2Name) > 0) {
    					return 1;
    				}
    				return 0;
    			}
    		});
		} else {
    		// kyaNameの降順順でソート
    		Collections.sort(this.kokyakuGroupItems, new Comparator<KokyakuDto>() {
    			public int compare(KokyakuDto tc1, KokyakuDto tc2) {
    				String tc1Name = tc1.getKyaName();
    				String tc2Name = tc2.getKyaName();
    				if (tc1Name.compareTo(tc2Name) < 0) {
    					return 1;
    				} else if (tc1Name.compareTo(tc2Name) > 0) {
    					return -1;
    				}
    				return 0;
    			}
    		});
		}

		this.sortType01750 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType01750 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;

		return null;
	}

	/**
	 * 社名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortAscStyle(){

		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType01750 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 社名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortDescStyle(){

		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType01750 ) ? "display:inline;" : "display:none;";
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
	 * メールグループのダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaMailGrpCdDisabled(){

		if(GrStr.isBlank(this.kyaMailAddress)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * メルマガ購入フラグのダイナミックプロパティ
	 * @return
	 */
	public boolean getMgFlgDisabled(){

		if(GrStr.isBlank(this.kyaMailAddress)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 登録ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoInsertDisabled(){

		if(GrStr.isBlank(this.kyaName) || "NG".equals( this.ngKyaMailAddress ) ){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	/*
	public String getMailMagazinerowStyleClass() {
		return (this.mailMagazineIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(グループ企業)
	 * @return　cssのクラス名
	 */
	public String getKokyakuGrouprowStyleClass() {
		return (this.kokyakuGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 住所表示styleダイナミックプロパティ
	 * @return
	 */
	public String getRowAddrStyle() {
		// 住所閲覧権限がない場合は非表示
		return this.doHmma017AddrRefAuthFlg ? "" : "display:none";
	}

	/**
	 * メールアドレス表示styleダイナミックプロパティ
	 * @return
	 */
	public String getRowMailStyle() {
		// メール閲覧権限がない場合は非表示
		return this.doHmma017MailRefAuthFlg ? "" : "display:none";
	}

	/**
	 * ログインパスワード表示styleダイナミックプロパティ
	 * @return
	 */
	public String getRowLoginPwStyle() {
		// 住所閲覧権限がない場合は非表示
		return this.doHmma017PwAuthFlg ? "" : "display:none";
	}

	/**
	 * 郵便番号readonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaPostNo1Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
	}

	/**
	 * 市・区readonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaAddress1Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
	}

	/**
	 * 番地readonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaAddress2Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
	}

	/**
	 * アパート・マンションreadonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaAddress3Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
	}

	/**
	 * メールアドレスreadonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaMailAddressReadonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017MailModAuthFlg;
	}

	/**
	 * ポイントreadonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaPointReadonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017PointAuthFlg;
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
}

