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
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MemberRankDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.PublicKaiinNoLogic;
import jp.co.groony.util.GrStr;

/**
 * 顧客企業新規登録
 * @author matuda
 *
 */
public class Hmma01702Page extends Hmma017Page{


/*----------------------------------------------*/
/* FEJのためパスワード追加（後で消す）									*/
/*----------------------------------------------*/

	@SubapplicationScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression( messageId="Eapp0006",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doInsert")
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
	private static final String PAGE_ID = "hmma_hmma017_hmma01702";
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
	@Length(maximum=200, target="doInsert")
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doInsert")
	public String kyaName;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	@Length(maximum=200, target="doInsert")
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA_ZENKAKKO, target="doInsert")
	public String kyaFurigana;
	/**
	 * 敬称
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	public String kyaKeisyo;
	/**
	 * 郵便番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
	public String kyaPostNo1;
//	/**
//	 * 郵便番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaPostNo2;
	/**
	 * 都道府県コード
	 */
	@SubapplicationScope
	public String kyaAddCd;
	/**
	 * 住所1(市町村)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doInsert")
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doInsert")
	public String kyaAddress1;
	/**
	 * 住所2(区番地建物)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doInsert")
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doInsert")
	public String kyaAddress2;
	/**
	 * 住所3(予備)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doInsert")
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doInsert")
	public String kyaAddress3;
	/**
	 * 電話番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
	public String kyaTel1;
//	/**
//	 * 電話番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaTel2;
//	/**
//	 * 電話番号3
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaTel3;
	/**
	 * FAX番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
	public String kyaFax1;
//	/**
//	 * FAX番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaFax2;
//	/**
//	 * FAX番号3
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaFax3;
	/**
	 * ホームページURL
	 */
	@SubapplicationScope
	@RegularExpression( messageId="Eapp0023",pattern = HmConst.PATTERN_URL, target="doInsert")
	@Length(maximum=100, target="doInsert")
	public String kyaHpUrl;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	@Email(target="doInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN_CHECK)
	@Length(maximum=100, target="doInsert")
	public String kyaMailAddress;
	/**
	 * メールアドレス区分
	 */
	@SubapplicationScope
	public String makKbn;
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
	@DateTimeConverter(pattern="yyyy/MM/dd", target="doInsert,doHmma01751,doHmma01754,doHmma01757")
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
//	/**
//	 * 会員番号
//	 */
//	@SubapplicationScope
//	@Length(maximum=20, target="doInsert")
//	@RegularExpression( messageId="Eapp0005",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doInsert")
//	public String kyaKaiinNo;
	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	@Length(maximum=20, target="doInsert")
	@RegularExpression(messageId="Wapp0021",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doInsert")
	public String kyaPublicKaiinNo;
	/**
	 * 購入回数
	 */
	@SubapplicationScope
	@Length(maximum=2000, target="doInsert")
	public Integer kyaVisitCount;
	/**
	 * ポイント残高
	 */
	@SubapplicationScope
	@Length(maximum=2000, target="doInsert")
	public Integer kyaPoint;
	/**
	 * 最新購入・来店日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doInsert,doHmma01751,doHmma01754,doHmma01757")
	public Timestamp kyaLastPurchaseDay;
	/**
	 * 最新購入・来店時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm", target="doInsert,doHmma01751,doHmma01754,doHmma01757")
	public Timestamp kyaLastPurchaseTime;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doInsert")
	public String kyaBikou;

	/**
	 * 会員番号発行用オフィスコード
	 */
	@SubapplicationScope
	public Integer kaiinNoOfficeCd;

	/**
	 * ダミー顧客フラグ
	 */
	@PageScope
	public boolean kyaDummyFlag;


	/**
	 * 診察券番号
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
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
	public List kyaAddCdItems;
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

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaNameGrp;

	/**
	 * 住所
	 */
	@PageScope
	public String kyaAddressDsp;

	/**
	 * 担当者
	 */
	@PageScope
	public String haUserName;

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
	 * 会員番号発行用オフィスコードリスト
	 */
	@SubapplicationScope
	public List<FormListDto> kaiinNoOfficeCdItems;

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
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doInsert")
	public Timestamp rankLimitStartDate;

	/**
	 * 会員有効期間（終了）
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doInsert")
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

// ↓↓↓↓↓↓担当者項目↓↓↓↓↓↓↓↓↓↓↓
	/**
	 * 担当者名
	 */
	@SubapplicationScope
	public String kyaTanName;
//	 ↑↑↑↑↑↑担当者項目↑↑↑↑↑↑

//	 ↓↓↓↓↓↓決裁者項目↓↓↓↓↓↓↓↓↓↓↓
	/**
	 * 決裁者名
	 */
	@SubapplicationScope
	public String kyaKetName;

//	 ↑↑↑↑↑↑決裁者項目↑↑↑↑↑↑

//	 ↓↓↓↓↓↓代表者項目↓↓↓↓↓↓↓↓↓↓↓
	/**
	 * 代表者名
	 */
	@SubapplicationScope
	public String kyaDaiName;
//
//	 ↑↑↑↑↑↑代表者項目↑↑↑↑↑↑

//	/**
//	 * ＰＯＳ管理システム情報
//	 */
//	@PageScope
//	public PosSystemManageDto posSysDto;


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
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
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * 選択した会員ランクの有効期間有無
	 */
	@PageScope
	public boolean selectMemberRankLimitFlg;

	/**
	* ダミー顧客フラグ表示
	*/
	@PageScope
	public boolean dummyflagDisp;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01702Logic hmma01702Logic;

	/**
	 * 公開会員番号ロジック
	 */
	public transient PublicKaiinNoLogic publicKaiinNoLogic;

/*----------------------------------------------*/
/* 顧客詳細										*/
/*----------------------------------------------*/

	/**
	 * ビュー区分（メルマガビュー、DMビューなど）
	 */
	@SubapplicationScope
	public Integer viewKbn;
//	/**
//	 * 詳細表示フラグ
//	 */
//	@PageScope
//	public boolean kigyouDataFlg;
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
		//共通画面戻り値を設定
		this.windowRetPage = Hmma01702Page.class;
		//担当者リストの取得
		this.kyaTantouCdItems = this.hmma01702Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		//都道府県リストを取得
		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//メールアドレス区分リスト
		this.makKbnItems =  this.hmCommonLogic.getFormList(null, HmConst.HCD_TARGET_KBN);
		//メール区分リスト
		this.kyaMailGrpCdItems = this.hmma01702Logic.getMailGroupLis(this.hansokuUserDto.getCompanyCd());
		//顧客グループリスト
		if( null == this.kokyakuKanriGroupItems ) this.kokyakuKanriGroupItems =
			this.hmma01702Logic.getKokyakuKanriGropupData(this.hansokuUserDto.getCompanyCd());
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
		//メールマガ購読リスト取得
		List<String> tkbnList = new ArrayList<String>();
		tkbnList.add(HmConst.MG_TARGETKBN_FORMREGIST);
		this.mailMagazineItems = this.hmma01702Logic.getMailMagazineLis(this.hansokuUserDto.getCompanyCd(), null, tkbnList);
		//メールマガジンリスト表示フラグセット
		if( this.mailMagazineItems.size() >0 )this.mgLisDspFlg = true;
		//グループ企業詳細画面表示項目設定

		if (GrStr.isBlank(this.sortType01750)) {
			this.sortType01750 = HmConst.SORT_REGDATE_ASC;
		}

//		//ＰＯＳシステム管理取得
//		this.posSysDto = this.hmma01702Logic.getPosSystemManage(this.hansokuUserDto.getCompanyCd());
//		//累計ポイント (ＰＯＳ管理TBLのポイントシステム有効を確認)
//		if(  null != this.posSysDto && this.posSysDto.isPsmPointActive()){
//			this.kyaPointDspFlg = true;
//		}else{
//			this.kyaPointDspFlg = false;
//		}
		this.kyaPointDspFlg = this.hmma01702Logic.getPointActive(this.hansokuUserDto.getCompanyCd());

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01702Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//FEJのためパスワード追加
//		this.inputAblePass = hmma01702Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());

		//店舗毎の公開会員番号設定があるかどうかのフラグ設定
		this.publicKaiinNoOfficeFlg = this.publicKaiinNoLogic.isOfficePublicKaiinNoSetting(this.getHansokuUserDto().getCompanyCd());

		//店舗毎の設定の有無で処理を分ける
		if(this.publicKaiinNoOfficeFlg){

			//店舗一覧取得
			this.kaiinNoOfficeCdItems = this.hmma01702Logic.getOfficeList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.isLimitedDisplayKokyaku1());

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

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        this.kokyakuOfficeSearchFlag = this.hmma01702Logic.isKokyakuOfficeSearchFlag(this.getHansokuUserDto().getCompanyCd());
        if (this.kokyakuOfficeItems == null) {

            //[RINX] 顧客の参照範囲を店舗グループに限定
            if (this.isLimitedDisplayKokyaku1()) {
            	this.kokyakuOfficeItems = this.officeDao.selectByUserId2(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
            	//初期値選択済み
            	if (this.kokyakuOfficeItems != null) {
            		for (OfficeDto officeDto : this.kokyakuOfficeItems) {
            			officeDto.setKomFlg(true);
            		}
            	}

            } else {
            	this.kokyakuOfficeItems = this.officeDao.selectByCoCd(this.getHansokuUserDto().getCompanyCd());
            }
        }

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {
        	this.memberRankCdItems = this.hmma01702Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());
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
		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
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
			MemberRankDto memberRankDto = this.hmma01702Logic.getMemberRankDto(this.getHansokuUserDto().getCompanyCd(), this.memberRankCd);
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
	 * 顧客登録トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kyaKbn")
	public Class<?> doInsert()
	throws SRuntimeException, IOException {

		//データチェック
		this.hmma01702Logic.validateData(this);
		//登録
		this.hmma01702Logic.doInsert(this);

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
	 * @return hmma01702Form windowCtrl kigyouDataFlg
	 */
	public String getKyaNameLinkOnclick(){

		String ret = null;

		//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
		ret = HmConst.JS_CALL_KIGYO + "(" + this.kokyakuGroupItems.get(this.kokyakuGroupIndex).getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";

		return ret;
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
	 * 登録ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoInsertLinkDisabled(){

		if(GrStr.isBlank(this.kyaName) || "NG".equals( this.ngKyaMailAddress ) ){
			return true;
		}else{
			return false;
		}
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
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma01702Form:kyaPublicKaiinNo", "Iapp0013");
			}else{
				//桁数以外のエラーはExceptionをthrowする
				throw new Exception(e);
			}
		}

		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMailMagazinerowStyleClass() {
		return (this.mailMagazineIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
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

