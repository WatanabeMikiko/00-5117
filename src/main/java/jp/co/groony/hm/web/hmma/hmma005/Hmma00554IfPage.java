/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MgTmpIndividualDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.LongRange;


/**
 * メルマガ管理－メルマガ個別指定顧客登録ウインドウ（インライン） ページ
 * @author T.Anzawa
 *
 */
public class Hmma00554IfPage extends Hmma005Page {
/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 配信日時区分
	 */
	@SubapplicationScope
	public String smgSendKbn;
	/**
	 * メルマガ番号
	 */
	@SubapplicationScope
	public Integer mgNoPd;
	/**
	 * メルマガテンプレート番号
	 */
	@SubapplicationScope
	public Integer mgtNoPd;
	/**
	 * 配信メルマガタイトル
	 */
	@SubapplicationScope
	public String smgTitle;
	/**
	 * 配信日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp smgSendDate;
	/**
	 * 配信時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp smgSendTime;
	/**
	 * 配信メルマガ本文
	 */
	@SubapplicationScope
	public String smgText;
	/**
	 * 配信メルマガフッター
	 */
	@SubapplicationScope
	public String smgFooter;

	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String smgTxtFormat;

	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;

	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg = false;

	/**
	 * 一時メール内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String smgTextText;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String smgTextHtml;

	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String smgFooterText;

	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String smgFooterHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String smgTempDir;

	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String mgTextMethod;

	/**
	 * サブウインドウの戻り先
	 */
	@PageScope
	public Class<?> windowRetPage;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客一覧Index
	 */
	@PageScope
	public int kokyakuIndex;
	/**
	 * 顧客一覧
	 */
	@SubapplicationScope
	public List<KokyakuDto> kokyakuItems;
	/**
	 * 顧客一覧、個別指定顧客リスト項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 顧客一覧、個別指定顧客リスト項目（住所）
	 */
	@PageScope
	public String kyaCutAddressDsp;
	/**
	 * 顧客一覧、個別指定顧客リスト項目（メルアド）
	 */
	@PageScope
	public String kyaMailAddress;
	/**
	 * 都道府県リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schKyaAddCdItems;
	/**
	 * 配信設定（顧客区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetKokbnItems;
	/**
	 * 配信設定（性別）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetSexItems;
	/**
	 * 配信設定（エリア）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetAreaItems;
	/**
	 * 配信設定（職業）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetJobItems;
	/**
	 * 配信設定（年代）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetGeneItems;
	/**
	 * 配信設定（対象メール）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetTaddItems;
	/**
	 * 配信設定（顧客グループ)リスト
	 */
	@SubapplicationScope
	public List<FormListDto> kyaKanriGrpCdItems;

	/**
	 * 配信設定（読者グループ)リスト
	 */
	@PageScope
	public List<FormListDto> mgTargetNoPdItems;

	/**
	 * 検索条件項目（会員ランクリスト）
	 */
	@PageScope
	public List<FormListDto> schMemberRankCdItems;

	/**
	 * メルマガ送信アカウント
	 */
	@SubapplicationScope
	public String mgFromMadd;
	/**
	 * 送信者表示名
	 */
	@SubapplicationScope
	public String mgFromName;

	/**
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;

	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;

	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;

	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int attachIdx;

	/**
	 * 配信除外顧客登録人数
	 */
	@SubapplicationScope
	public Integer mgExceptKokyakuCnt;
	/**
	 * 個別指定顧客登録人数
	 */
	@SubapplicationScope
	public Integer mgIndividualKokyakuCnt;

	/**
	 * 検索顧客数
	 */
	@PageScope
	public Integer kokyakuCnt;

	/**
	 * 選択顧客数
	 */
	@PageScope
	public Integer selectedKokyakuCnt;

	/**
	 * その他条件の表示
	 */
	@PageScope
	public boolean step1otherOpen;

	/**
	 * 所属店舗名（ラベル表示用）
	 */
	@PageScope
	public String schOfficeName;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客名（検索キー）
	 */
	@PageScope
	public String schKyaName;
	/**
	 * メールアドレス（検索キー）
	 */
	@PageScope
	public String schKyaMailAddress;
	/**
	 * 郵便番号（検索キー）
	 */
	@PageScope
	public String schKyaPostNo1;
	/**
	 * 住所（検索キー）
	 */
	@PageScope
	public String schKyaAddress;
	/**
	 * 備考（検索キー）
	 */
	@PageScope
	public String schKyaBikou;

	/**
	 * 顧客コード（追加ボタン押下時に渡される）
	 */
	@PageScope
	public Integer kokyakuCd;

	/**
	 * 会社コード（追加ボタン押下時に渡される）
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public String mgTargetKokbn;

	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	public String mgTargetSex;

	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String[] mgTargetArea;

	/**
	 * 配信設定（エリア）検索条件保持用
	 */
	@SubapplicationScope
	public String[] protectMgTargetAreaItems;

	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String[] mgTargetJob;

	/**
	 * 配信設定（職業）検索条件保持用
	 */
	@SubapplicationScope
	public String[] protectMgTargetJobItems;

	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String[] mgTargetGene;

	/**
	 * 配信設定（年代）検索条件保持用
	 */
	@SubapplicationScope
	public String[] protectMgTargetGeneItems;

	/**
	 * 配信設定（対象メール）
	 */
	@SubapplicationScope
	public String mgTargetTadd;

	/**
	 * 配信設定（顧客グループ)
	 */
	@SubapplicationScope
	public Integer[] kyaKanriGrpCd;

	/**
	 * 配信設定（顧客グループ)検索条件保持用
	 */
	@SubapplicationScope
	public Integer[] protectKyaKanriGrpCdItems;

	/**
	 * 配信設定（読者グループ）
	 */
	@SubapplicationScope
	public Integer[] mgTargetNoPd;

	/**
	 * 配信設定（読者グループ）検索条件保持用
	 */
	@SubapplicationScope
	public Integer[] protectMgTargetNoPdItems;

	/**
	 * ANDまたはOR
	 */
	@PageScope
	public String schAndor;

	/**
	 * ANDまたはOR 検索条件保持用
	 */
	@PageScope
	public String protectSchAndor;

	/**
	 * キーワード
	 */
	@PageScope
	public String schKyaKeyWord;

	/**
	 * キーワード検索条件保持用
	 */
	@PageScope
	public String protectSchKyaKeyWord;

	/**
	 * 解除リンク有無
	 */
	@SubapplicationScope
	public boolean smgQuitLink;

	/**
	 * 顧客区分（個人）
	 */
	@PageScope
	public boolean smgPersonal;

	/**
	 * 顧客区分（個人）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgPersonal;

	/**
	 * 顧客区分（企業）
	 */
	@PageScope
	public boolean smgCompany;

	/**
	 * 顧客区分（企業）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgCompany;

	/**
	 * 性別（男）
	 */
	@PageScope
	public boolean smgMan;

	/**
	 * 性別（男）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgMan;

	/**
	 * 性別（女）
	 */
	@PageScope
	public boolean smgWoman;

	/**
	 * 性別（女）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgWoman;

	/**
	 * メール種別（PC）
	 */
	@PageScope
	public boolean smgPc;

	/**
	 * メール種別（PC）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgPc;

	/**
	 * メール種別（携帯）
	 */
	@PageScope
	public boolean smgMobile;

	/**
	 * メール種別（携帯）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgMobile;

	/**
	 * 誕生日月
	 */
	@PageScope
	public String birthdayMMCond;

	/**
	 * 誕生日月 検索条件保持用
	 */
	@PageScope
	public String protectBirthdayMMCond;

	/**
	 * 誕生日月リスト
	 */
	@PageScope
	public List<FormListDto> birthdayMMCondItems;

	/**
	 * 誕生日月リスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectBirthdayMMCondItems;

	/**
	 * 新規客
	 */
	@PageScope
	public boolean newVisiterFlg;

	/**
	 * 新規客 検索条件保持用
	 */
	@PageScope
	public boolean protectNewVisiterFlg;

	/**
	 * 検索開始年月日 開始
	 */
	@PageScope
	public String schSalesTermSta;

	/**
	 * 検索開始年月日 開始 検索条件保持用
	 */
	@PageScope
	public String protectSchSalesTermSta;

	/**
	 * 検索終了年月日 終了
	 */
	@PageScope
	public String schSalesTermEnd;

	/**
	 * 検索終了年月日 終了 検索条件保持用
	 */
	@PageScope
	public String protectSchSalesTermEnd;

	/**
	 * 売上合計 開始
	 */
	@PageScope
	public Integer schSalesTotalSta;

	/**
	 * 売上合計 終了
	 */
	@PageScope
	public Integer schSalesTotalEnd;

	/**
	 * 売上合計 開始 検索条件保持用
	 */
	@PageScope
	public Integer protectSchSalesTotalSta;

	/**
	 * 売上合計 終了 検索条件保持用
	 */
	@PageScope
	public Integer protectSchSalesTotalEnd;

	/**
	 * 最終来店日 開始
	 */
	@PageScope
	public String schKyaLastPurchaseDateFrom;
	/**
	 * 最終来店日 終了
	 */
	@PageScope
	public String schKyaLastPurchaseDateTo;

	/**
	 * 最終来店日 開始 検索条件保持用
	 */
	@PageScope
	public String protectSchKyaLastPurchaseDateFrom;
	/**
	 * 最終来店日 終了 検索条件保持用
	 */
	@PageScope
	public String protectSchKyaLastPurchaseDateTo;

	/**
	 * 売上担当者コード
	 */
	@PageScope
	public String schSalesTantouCd;

	/**
	 * 売上担当者コード 検索条件保持用
	 */
	@PageScope
	public String protectSchSalesTantouCd;

	/**
	 * 売上店舗リスト
	 */
	@PageScope
	public List<FormListDto> schSalesTantouCdItems;

	/**
	 * 売上店舗リスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchSalesTantouCdItems;

	/**
	 * 売上店舗コード
	 */
	@PageScope
	public String schOfficeCd;

	/**
	 * 売上店舗コード 検索条件保持用
	 */
	@PageScope
	public String protectSchOfficeCd;

	/**
	 * 売上担当者リスト
	 */
	@PageScope
	public List<FormListDto> schOfficeCdItems;

	/**
	 * 売上担当者リスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchOfficeCdItems;

	/**
	 * 商品ID
	 */
	@PageScope
	public String schGoodsId;

	/**
	 * 商品ID 検索条件保持用
	 */
	@PageScope
	public String protectSchGoodsId;

	/**
	 * 来店動機コード
	 */
	@PageScope
	public String schDoukiCd;

	/**
	 * 来店動機コード 検索条件保持用
	 */
	@PageScope
	public String protectSchDoukiCd;

	/**
	 * 来店動機リスト
	 */
	@PageScope
	public List<FormListDto> schDoukiCdItems;

	/**
	 * 来店動機リスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchDoukiCdItems;

	/**
	 * Live Members
	 */
	@PageScope
	public boolean liveMembersFlg;

	/**
	 * Live Members 検索条件保持用
	 */
	@PageScope
	public boolean protectliveMembersFlg;

	/**
	 * コースチケット複数検索
	 */
	@PageScope
	public boolean schCourseTicketsMultiFlg;

	/**
	 * コースチケット複数検索 検索条件保持用
	 */
	@PageScope
	public boolean protectSchCourseTicketsMultiFlg;

	/**
	 * コースチケット有効期限切れ
	 */
	@PageScope
	public String schCourseTicketsLimit;

	/**
	 * コースチケット有効期限切れ 検索条件保持用
	 */
	@PageScope
	public String protectSchCourseTicketsLimit;

	/**
	 * コースチケット有効期限切れリスト
	 */
	@SubapplicationScope
	public List<FormListDto> schCourseTicketsLimitItems;

	/**
	 * コースチケット有効期限切れリスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchCourseTicketsLimitItems;

	/**
	 * コースチケット残枚数
	 */
	@PageScope
	public String schCourseTicketsRemnantCount;

	/**
	 * コースチケット残枚数 検索条件保持用
	 */
	@PageScope
	public String protectSchCourseTicketsRemnantCount;

	/**
	 * コースチケット残枚数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schCourseTicketsRemnantCountItems;

	/**
	 * コースチケット残枚数リスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchCourseTicketsRemnantCountItems;

	/**
	 * チャージチケット複数検索
	 */
	@PageScope
	public boolean schChargeTicketsMultiFlg;

	/**
	 * チャージチケット複数検索 検索条件保持用
	 */
	@PageScope
	public boolean protectSchChargeTicketsMultiFlg;

	/**
	 * チャージチケット有効期限切れ
	 */
	@PageScope
	public String schChargeTicketsLimit;

	/**
	 * チャージチケット有効期限切れ 検索条件保持用
	 */
	@PageScope
	public String protectSchChargeTicketsLimit;

	/**
	 * コースチケット有効期限切れリスト
	 */
	@SubapplicationScope
	public List<FormListDto> schChargeTicketsLimitItems;

	/**
	 * コースチケット有効期限切れリスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchChargeTicketsLimitItems;

	/**
	 * 検索条件項目（会員ランクコード）
	 */
	@PageScope
	public Integer schMemberRankCd;

	/**
	 * 検索条件項目（期限切れ間近）
	 */
	@PageScope
	public boolean schMemberRankLimitFlg;

	/**
	 * 検索条件項目（期限切れ間近 区分）
	 * 1:会員ランクごとに設定した日付で絞込み
	 * 2:日後に期限切れ
	 */
	@PageScope
	public String schMemberRankLimitNoticeKbn;

	/**
	 * 検索条件項目（期限切れ間近 日後）
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 99999999)
	public Integer schMemberRankLimitOverDay;

/*----------------------------------------------*/
/* 選択商品情報項目								*/
/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 商品グループ名称
	 */
	@PageScope
	public String gdsGoodsGroupName;

	/**
	 * 商品金額フラグ
	 */
	@PageScope
	public boolean goodsPriceFlg;

	/**
	 * 商品金額
	 */
	@NumberConverter(pattern="#,##0円")
	@PageScope
	public Integer gddGoodsPrice;

	/**
	 * 金額手動入力フラグ
	 */
	@PageScope
	public boolean gddPriceInputFlg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String mgTargetKbn;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ配信先区分が「顧客登録者に配信する」かどうかのフラグ
	 */
	@SubapplicationScope
	public boolean mgTargetkbnKokyakuFlg;
	/**
	 * 配信先区分フラグ（顧客登録者から個別指定して配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnIndividualFlg;

	/**
	 * 「2. 送信元情報の入力」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = false;
	/**
	 * 「3. 本文の作成」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan3Flg = false;
	/**
	 * 「4. 配信日時の入力」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan4Flg = false;
	/**
	 * 「5. 登録内容の確認」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan5Flg = false;

	/**
	 * 所属店舗リスト内の店舗が１件の場合は true
	 */
	@PageScope
	public Boolean singleOffice;

	/**
	 * 全店以外所属フラグ
	 */
	@PageScope
	public Boolean affiliationNotAllOffice;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00554IfLogic hmma00554IfLogic;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

//	/**
//	 * セッションオブジェクト
//	 */
//	public HttpSession session;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00501";

	/**
	 * 配信リストの１画面表示件数
	 */
	private static final Integer TMP_INDIVIDUAL_DISP_CNT = 100;


	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00554If;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00554If;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00554If;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00554If;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00554If;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00554If;

	/**
	 * 配信リストの現在表示されているページ番号（ajaxで受け取る）
	 */
	public int tmpNowPageNum = 1;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() {

		//検索結果の初期化
		this.kokyakuItems = new ArrayList<KokyakuDto>();

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {
        	this.schMemberRankCdItems = this.hmma00554IfLogic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());
        	this.schMemberRankCdItems.add(new FormListDto("会員ランク未設定", HmConst.MEMBER_RANK_UNSET_CODE));
        }

    	// 選択商品情報取得
        this.getGoodsInfo();

		// コースチケット複数検索の初期状態を有効
		this.schCourseTicketsMultiFlg = true;
		// コースチケット有効期限切れリストの取得
		this.schCourseTicketsLimitItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TICKETS_LIMIT_MONTH);
		// コースチケット残枚数リストの取得
		this.schCourseTicketsRemnantCountItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TICKETS_REMNANT_COUNT);
		// チャージチケット複数検索の初期状態を有効
		this.schChargeTicketsMultiFlg = true;
		// チャージチケット有効期限切れリストの取得
		this.schChargeTicketsLimitItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TICKETS_LIMIT_MONTH);

		// パラメータの保存
		saveSearchParameter();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

        //前画面での情報が入力されていればリンクを有効にする
    	//「2. 送信元情報の入力」のリンクを有効にするか否か
        if ( this.mgFromMadd != null && this.mgFromName != null) {
        	this.pan2Flg = true;
        } else {
        	this.pan2Flg = false;
        }
    	//「3. 本文の作成」のリンクを有効にするか否か
        if (this.pan2Flg && this.mgFromMadd != null && this.mgFromName != null) {
        	this.pan3Flg = true;
        } else {
        	this.pan3Flg = false;
        }
    	//「4. 配信日時の入力」のリンクを有効にするか否か
        if (this.pan3Flg && (this.mgTextMethod != null || this.mgtNoPd != null)
        		&& this.smgTxtFormat != null && this.smgTitle != null && this.smgText != null
        		&& this.smgSendKbn != null) {
        	this.pan4Flg = true;
        } else {
        	this.pan4Flg = false;
        }
    	//「5. 登録内容の確認」のリンクを有効にするか否か
        if (this.pan4Flg && this.smgSendKbn != null) {
        	this.pan5Flg = true;
        } else {
        	this.pan5Flg = false;
        }

		//20100121 ikemoto
		//顧客の選択方法を「読者グループ、顧客絞り込み、個別」の3つから「個別」のみにする
		this.mgTargetKbn = HmConst.MG_TARGETKBN_INDIVIDUAL;

		//都道府県リストの設定
		this.schKyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		//アドレス区分リストの設定
		if(null == this.mgTargetTaddItems) this.mgTargetTaddItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TARGET_KBN);

		//配信設定（顧客区分）リストの設定
		if(null == this.mgTargetKokbnItems) this.mgTargetKokbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYAKU_KBN);
		//配信設定（性別）リストの設定
		if(null == this.mgTargetSexItems) this.mgTargetSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		//配信設定（エリア）リストの設定
		if(null == this.mgTargetAreaItems) this.mgTargetAreaItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//選択なし
		if (this.mgTargetAreaItems != null && this.mgTargetAreaItems.size() > 0
				&& !this.mgTargetAreaItems.get(0).getValue().equals("0")) {
			this.mgTargetAreaItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.mgTargetArea == null) {
			this.mgTargetArea = new String[1];
			this.mgTargetArea[0] = "0";
		}
		//配信設定（職業）リストの設定
		if(null == this.mgTargetJobItems) this.mgTargetJobItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//選択なし
		if (this.mgTargetJobItems != null && this.mgTargetJobItems.size() > 0
				&& !this.mgTargetJobItems.get(0).getValue().equals("0")) {
			this.mgTargetJobItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.mgTargetJob == null) {
			this.mgTargetJob = new String[1];
			this.mgTargetJob[0] = "0";
		}
		//配信設定（年代）リストの設定
		if(null == this.mgTargetGeneItems) this.mgTargetGeneItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());
		//選択なし
		if (this.mgTargetGeneItems != null && this.mgTargetGeneItems.size() > 0
				&& !this.mgTargetGeneItems.get(0).getValue().equals("0")) {
			this.mgTargetGeneItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.mgTargetGene == null) {
			this.mgTargetGene = new String[1];
			this.mgTargetGene[0] = "0";
		}

		// 顧客グループリスト
		this.kyaKanriGrpCdItems =
			this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() );
		//選択なし
		if (this.kyaKanriGrpCdItems != null && this.kyaKanriGrpCdItems.size() > 0
				&& !this.kyaKanriGrpCdItems.get(0).getValue().equals("0")) {
			this.kyaKanriGrpCdItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.kyaKanriGrpCd == null) {
			this.kyaKanriGrpCd = new Integer[1];
			this.kyaKanriGrpCd[0] = 0;
		}

		//読者グループリスト
		this.mgTargetNoPdItems = this.mailMagazineLogic.getMgFormList2(this.hansokuUserDto.getCompanyCd());
		//選択なし
		if (this.mgTargetNoPdItems != null && this.mgTargetNoPdItems.size() > 0
				&& !this.mgTargetNoPdItems.get(0).getValue().equals("0")) {
			this.mgTargetNoPdItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.mgTargetNoPd == null) {
			this.mgTargetNoPd = new Integer[1];
			this.mgTargetNoPd[0] = 0;
		}

		// ログインユーザーの所属店舗グループが単独かどうかを確認
		TenpoGroupDto dto = this.hmma00554IfLogic.getUserTenpoGroup(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		this.affiliationNotAllOffice = (dto != null && !"0".equals(dto.getTenpoGroupKbn()));

		// 誕生日月リスト取得
    	this.birthdayMMCondItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
    	// 売上担当者リストの取得
		this.schSalesTantouCdItems = this.hmma00554IfLogic.getTantouList(this.hansokuUserDto.getCompanyCd(), null, this.hansokuUserDto.getHaUserId(), this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice);
		// 売上店舗リストの取得
		this.schOfficeCdItems = this.hmma00554IfLogic.getOfficeList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice);
		// 来店動機リストの取得
		this.schDoukiCdItems = this.hmCommonLogic.getFormList(this.hansokuUserDto.getCompanyCd(), HmConst.HCD_RAITEN_CD);

		// 店舗リストに含まれている店舗が１件かどうかを確認
		this.singleOffice = (schOfficeCdItems.size() == 1);
		// 店舗リストに含まれている店舗が１件の場合、店舗名のラベルと店舗コードを取得
		/*
		if (this.singleOffice) {
			this.schOfficeCd = schOfficeCdItems.get(0).getValue();
			this.schOfficeName = schOfficeCdItems.get(0).getLabel();
		}
		*/

		// パラメータの読込み
		loadSearchParameter();

		return null;
	}

	/**
	 * 画面からの顧客検索処理
	 * @return
	 */
	public Class<?> doTargetSerch() throws IOException {
		return doSerch(true);
	}

	/**
	 * 顧客検索処理
	 * @return
	 */
	private Class<?> doSerch(final boolean initPageFlg) throws IOException {

		if( this.newVisiterFlg == true ) {
			if( GrStr.isBlank( this.schSalesTermSta ) == true || GrStr.isBlank( this.schSalesTermEnd ) == true ) {
				throw new SRuntimeException("Wapp1179");
			}
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.hmma00554IfLogic.selCountKokyakuPage(this.hansokuUserDto.getCompanyCd(), this);
		this.kokyakuCnt = this.allDataCnt;

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 顧客一覧の取得（ページ単位）
		this.kokyakuItems = null;
		this.kokyakuItems =
			this.hmma00554IfLogic.selKokyakuPage(this.hansokuUserDto.getCompanyCd(), this, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

        //検索条件の保持
        if (this.mgTargetArea != null) {
            this.protectMgTargetAreaItems = new String[this.mgTargetArea.length];
            System.arraycopy(this.mgTargetArea, 0, this.protectMgTargetAreaItems, 0, this.mgTargetArea.length);
        } else {
        	this.protectMgTargetAreaItems = null;
        }
        if (this.mgTargetJob != null) {
            this.protectMgTargetJobItems = new String[this.mgTargetJob.length];
            System.arraycopy(this.mgTargetJob, 0, this.protectMgTargetJobItems, 0, this.mgTargetJob.length);
        } else {
        	this.protectMgTargetJobItems = null;
        }
        if (this.mgTargetGene != null) {
            this.protectMgTargetGeneItems = new String[this.mgTargetGene.length];
            System.arraycopy(this.mgTargetGene, 0, this.protectMgTargetGeneItems, 0, this.mgTargetGene.length);
        } else {
        	this.protectMgTargetGeneItems = null;
        }
        if (this.kyaKanriGrpCd != null) {
            this.protectKyaKanriGrpCdItems =new Integer[this.kyaKanriGrpCd.length];
            System.arraycopy(this.kyaKanriGrpCd, 0, this.protectKyaKanriGrpCdItems, 0, this.kyaKanriGrpCd.length);
        } else {
        	this.protectKyaKanriGrpCdItems = null;
        }
        if (this.mgTargetNoPd != null) {
            this.protectMgTargetNoPdItems = new Integer[this.mgTargetNoPd.length];
            System.arraycopy(this.mgTargetNoPd, 0, this.protectMgTargetNoPdItems, 0, this.mgTargetNoPd.length);
        } else {
        	this.protectMgTargetNoPdItems = null;
        }
    	this.protectSmgPersonal = this.smgPersonal;
    	this.protectSmgCompany = this.smgCompany;
    	this.protectSmgMan = this.smgMan;
    	this.protectSmgWoman = this.smgWoman;
    	this.protectSmgPc = this.smgPc;
    	this.protectSmgMobile = this.smgMobile;
    	this.protectNewVisiterFlg = this.newVisiterFlg;
    	this.protectSchSalesTermSta = this.schSalesTermSta;
    	this.protectSchSalesTermEnd = this.schSalesTermEnd;
    	if (this.birthdayMMCond != null) {
            this.protectBirthdayMMCond = this.birthdayMMCond;
        } else {
        	this.protectBirthdayMMCond = null;
        }
    	this.protectSchSalesTotalSta = this.schSalesTotalSta;
    	this.protectSchSalesTotalEnd = this.schSalesTotalEnd;
    	this.protectSchKyaLastPurchaseDateFrom = this.schKyaLastPurchaseDateFrom;
    	this.protectSchKyaLastPurchaseDateTo = this.schKyaLastPurchaseDateTo;
    	if (this.schSalesTantouCd != null) {
            this.protectSchSalesTantouCd = this.schSalesTantouCd;
        } else {
        	this.protectSchSalesTantouCd = null;
        }
    	if (this.schOfficeCd != null) {
            this.protectSchOfficeCd = this.schOfficeCd;
        } else {
        	this.protectSchOfficeCd = null;
        }
    	if (this.schDoukiCd != null) {
            this.protectSchDoukiCd = this.schDoukiCd;
        } else {
        	this.protectSchDoukiCd = null;
        }
    	this.protectSchGoodsId = this.schGoodsId;
    	this.protectliveMembersFlg = this.liveMembersFlg;

    	// パラメータの保存
    	saveSearchParameter();

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() throws IOException {

        //検索条件が変更されている可能性があるため保持してたものを戻す
        if (this.protectMgTargetAreaItems != null) {
            this.mgTargetArea = new String[this.protectMgTargetAreaItems.length];
            System.arraycopy(this.protectMgTargetAreaItems, 0, this.mgTargetArea, 0, this.protectMgTargetAreaItems.length);
        } else {
        	this.mgTargetArea = null;
        }
        if (this.protectMgTargetJobItems != null) {
            this.mgTargetJob = new String[this.protectMgTargetJobItems.length];
            System.arraycopy(this.protectMgTargetJobItems, 0, this.mgTargetJob, 0, this.protectMgTargetJobItems.length);
        } else {
        	this.mgTargetJob = null;
        }
        if (this.protectMgTargetGeneItems != null) {
            this.mgTargetGene = new String[this.protectMgTargetGeneItems.length];
            System.arraycopy(this.protectMgTargetGeneItems, 0, this.mgTargetGene, 0, this.protectMgTargetGeneItems.length);
        } else {
        	this.mgTargetGene = null;
        }
        if (this.protectKyaKanriGrpCdItems != null) {
            this.kyaKanriGrpCd =new Integer[this.protectKyaKanriGrpCdItems.length];
            System.arraycopy(this.protectKyaKanriGrpCdItems, 0, this.kyaKanriGrpCd, 0, this.protectKyaKanriGrpCdItems.length);
        } else {
        	this.kyaKanriGrpCd = null;
        }
        if (this.protectMgTargetNoPdItems != null) {
            this.mgTargetNoPd = new Integer[this.protectMgTargetNoPdItems.length];
            System.arraycopy(this.protectMgTargetNoPdItems, 0, this.mgTargetNoPd, 0, this.protectMgTargetNoPdItems.length);
        } else {
        	this.mgTargetNoPd = null;
        }
    	this.smgPersonal = this.protectSmgPersonal;
    	this.smgCompany = this.protectSmgCompany;
    	this.smgMan = this.protectSmgMan;
    	this.smgWoman = this.protectSmgWoman;
    	this.smgPc = this.protectSmgPc;
    	this.smgMobile = this.protectSmgMobile;
    	this.newVisiterFlg = this.protectNewVisiterFlg;
    	this.schSalesTermSta = this.protectSchSalesTermSta;
    	this.schSalesTermEnd = this.protectSchSalesTermEnd;
    	if (this.protectBirthdayMMCond != null) {
            this.birthdayMMCond = this.protectBirthdayMMCond;
        } else {
        	this.birthdayMMCond = null;
        }
    	this.schSalesTotalSta = this.protectSchSalesTotalSta;
    	this.schSalesTotalEnd = this.protectSchSalesTotalEnd;
    	this.schKyaLastPurchaseDateFrom = this.protectSchKyaLastPurchaseDateFrom;
    	this.schKyaLastPurchaseDateTo = this.protectSchKyaLastPurchaseDateTo;
    	if (this.protectSchSalesTantouCd != null) {
            this.schSalesTantouCd = this.protectSchSalesTantouCd;
        } else {
        	this.schSalesTantouCd = null;
        }
    	if (this.protectSchOfficeCd != null) {
            this.schOfficeCd = this.protectSchOfficeCd;
        } else {
        	this.schOfficeCd = null;
        }
    	if (this.protectSchDoukiCd != null) {
            this.schDoukiCd = this.protectSchDoukiCd;
        } else {
        	this.schDoukiCd = null;
        }
    	this.schGoodsId = this.protectSchGoodsId;
    	this.liveMembersFlg = this.protectliveMembersFlg;

    	// パラメータの読込み
    	loadSearchParameter();

		return this.doSerch(false);
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00554If == null ? 0 : this.page00554If;
		this.clkPrevFlg = this.clkPrevFlg00554If == null ? false : this.clkPrevFlg00554If;
		this.clkNextFlg = this.clkNextFlg00554If == null ? false : this.clkNextFlg00554If;
		this.clkLastFlg = this.clkLastFlg00554If == null ? false : this.clkLastFlg00554If;
		this.lastPageNum = this.lastPageNum00554If == null ? 0 : this.lastPageNum00554If;

		this.page00554If = null;
		this.clkPrevFlg00554If = null;
		this.clkNextFlg00554If = null;
		this.clkLastFlg00554If = null;
		this.lastPageNum00554If = null;
	}

	/**
	 * 検索情報の保持<br>
	 * MEMO: Update 2014/8/27 m.kayahara<br>
	 * 現状コースチケット・チャージチケットのみ対応。<br>
	 * JavascriptでチェックボックスをDisableにしている関係により再描画時のチェックボックスが強制的に値がfalseとなってしまう。<br>
	 * 本関数では他の項目にて初期状態であれば有効、設定済みであれば値を保持する処理を行う<br>
	 * <br>
	 * 【保存タイミング】
	 * <li>初期化時</li>
	 * <li>検索時</li>
	 */
	private void saveSearchParameter() {

		// コースチケット複数検索フラグ
		if( GrStr.isBlank(this.schCourseTicketsLimit) && GrStr.isBlank(this.schCourseTicketsRemnantCount) ) {
			// コースチケットの検索を行わない場合は初期値(true)に戻す
			this.protectSchCourseTicketsMultiFlg = true;
		} else {
			this.protectSchCourseTicketsMultiFlg = this.schCourseTicketsMultiFlg;
		}

    	// コースチケット有効期限切れ
    	this.protectSchCourseTicketsLimit = this.schCourseTicketsLimit;

    	// コースチケット残枚数
    	this.protectSchCourseTicketsRemnantCount = this.schCourseTicketsRemnantCount;

		if( GrStr.isBlank( this.schChargeTicketsLimit ) ) {
			// チャージチケットの検索を行わない場合は初期値(true)に戻す
			this.protectSchChargeTicketsMultiFlg = true;
		} else {
			this.protectSchChargeTicketsMultiFlg = this.schChargeTicketsMultiFlg;
		}
    	// チャージチケット有効期限切れ
    	this.protectSchChargeTicketsLimit = this.schChargeTicketsLimit;
	}

	/**
	 * 検索情報の読込み<br>
	 * MEMO: Update 2014/8/27 m.kayahara<br>
	 * 現行、コースチケット・チャージチケットの複数所持フラグのみ対応<br>
	 * <br>
	 * 【保存タイミング】
	 * <li>描画前処理</li>
	 * <li>自ページ遷移時</li>
	 */
	private void loadSearchParameter() {
    	// コースチケット複数検索
    	this.schCourseTicketsMultiFlg = this.protectSchCourseTicketsMultiFlg;

    	// コースチケット有効期限切れ
    	this.schCourseTicketsLimit = this.protectSchCourseTicketsLimit;

    	// コースチケット残枚数
    	this.schCourseTicketsRemnantCount = this.protectSchCourseTicketsRemnantCount;

    	// チャージチケット複数検索
    	this.schChargeTicketsMultiFlg = this.protectSchChargeTicketsMultiFlg;

    	// チャージチケット有効期限切れ
    	this.schChargeTicketsLimit = this.protectSchChargeTicketsLimit;
	}

	/**
	 * 「2. 送信元情報の入力」のリンク
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod")
	public Class<?> doHmma00509() {

		this.clearMgTarget();

		//送信元情報
		return Hmma00509Page.class;
	}

	/**
	 * 「3. 本文の作成」のリンク
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod")
	public Class<?> doHmma00510() {
		//本文作成方法
		return Hmma00510Page.class;
	}

	/**
	 * 「4. 配信日時の入力」のリンク
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod")
	public Class<?> doHmma00516() {

		return Hmma00516Page.class;
	}

	/**
	 * 「5. 登録内容の確認」のリンク
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod")
	public Class<?> doHmma00502() {
		//登録内容の確認
		return Hmma00502Page.class;
	}

	/**
	 * 顧客検索結果のクリア
	 * @return
	 */
	public Class<?> doClear() {

		this.kokyakuItems.clear();

		return null;
	}

	/**
	 * 個別指定顧客リスト編集内容を初期状態に戻す
	 * @return
	 */
	public Class<?> doEditClear() throws IOException {

		//一覧の再検索
		if (this.kokyakuItems != null) {
			this.doSerch(false);
		}

		return null;
	}

	/**
	 * 個別指定顧客リストの初期化
	 * @return
	 */
	public String ajaxInitSelectedList() {

		// 全件数取得
		int tmpAllDataCnt = mailMagazineLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

   		//ページ番号が0ならば、最後のページを表示
		if (this.tmpNowPageNum == 0) {
			if ((tmpAllDataCnt%Hmma00554IfPage.TMP_INDIVIDUAL_DISP_CNT) == 0) {
				this.tmpNowPageNum = tmpAllDataCnt/Hmma00554IfPage.TMP_INDIVIDUAL_DISP_CNT;
			} else {
				this.tmpNowPageNum = (int)Math.floor(tmpAllDataCnt/Hmma00554IfPage.TMP_INDIVIDUAL_DISP_CNT)+1;
			}
		}

		List<MgTmpIndividualDto> list;
		int tmpDispCntFrom = 0;
		if (tmpAllDataCnt > 0) {
   			tmpDispCntFrom =(this.tmpNowPageNum-1)*Hmma00554IfPage.TMP_INDIVIDUAL_DISP_CNT;
    		list = mailMagazineLogic.selTmpIndividualBySessionId(
    				this.request.getRequestedSessionId(), tmpDispCntFrom, Hmma00554IfPage.TMP_INDIVIDUAL_DISP_CNT);
		} else {
			list = new ArrayList<MgTmpIndividualDto>();
		}
		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("allcnt", tmpAllDataCnt);
		map.put("list", list);
		map.put("tmpNowPageNum", this.tmpNowPageNum);

        String ret = JSON.encode(map);
        list = null;
		return ret;
	}

	/**
	 * 個別指定顧客リストからの除外処理
	 * @return
	 */
	public String ajaxDelSelectedList() {

		MgTmpIndividualDto dto = this.mailMagazineLogic.delTmpIndividualByKokyakuCd(this.request.getRequestedSessionId(), this.kokyakuCd);
		int tmpAllDataCnt = this.mailMagazineLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("allcnt", tmpAllDataCnt);
		map.put("dto", dto);

        String ret = JSON.encode(map);
		return ret;
	}

	/**
	 * すべて取消ボタン
	 * @return
	 */
	public Class<?> doAllDelButton() throws IOException {

		//メルマガ登録画面の共通初期処理
		mailMagazineLogic.delTmpIndividualBySessionId(this.request.getRequestedSessionId());

		//検索し直してボタンの状態を変える
		this.doSerch(false);

		return null;
	}

	/**
	 * 個別指定顧客リストへの追加処理
	 * @return
	 */
	public MgTmpIndividualDto ajaxAddSelectedList() {

		//個別指定顧客リストにいるかチェック
		if(this.hmma00554IfLogic.isExistTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd)){
			return null;
		}
		//テンポラリ配信リストに追加
		this.hmma00554IfLogic.regTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd, this.getHansokuUserDto().getHaUserId());

		return this.mailMagazineLogic.selTmpIndividualByKokyakuCd(this.request.getRequestedSessionId(), this.kokyakuCd);

	}

	/**
	 * すべて追加ボタン
	 * @return
	 */
	public Class<?> doAllAddButton() throws IOException {

		this.hmma00554IfLogic.addAllTmpIndividual(this.hansokuUserDto.getCompanyCd(), this);

		//検索し直してボタンの状態を変える
		this.doSerch(false);

		return null;
	}

	/**
	 *  宛先不明、メール受信拒否のメールアドレス
	 * @return
	 */
	public String getkyaMailAddressStyle() {
		if (!this.kokyakuItems.get(this.kokyakuIndex).isMgFlg()) {
			return "color:red;";
		} else {
			return "";
		}
	}

	/**
	 *  追加ボタンのラベルのダイナミックプロパティ
	 * @return　function名
	 */
	public boolean getAddButtonDisabled() {
		if (this.kokyakuItems.get(this.kokyakuIndex).isAddFlg()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 *  追加ボタンのラベルのダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonClass() {
		if (this.kokyakuItems.get(this.kokyakuIndex).isAddFlg()) {
			return "addButtonMG_off";
		} else {
			return "addButtonMG";
		}
	}

	/**
	 *  追加ボタンの名のダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonName() {
		return "addButton"+this.kokyakuItems.get(this.kokyakuIndex).getCompanyCd()+"_"+this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd();
	}

	/**
	 *  追加ボタンの押下ダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonOnclick() {
		return "addTableRow(" + this.kokyakuItems.get(this.kokyakuIndex).getCompanyCd()+", "+this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd() + ");";
	}

	/**
	 *  顧客一覧の住所ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTp1Title() {
		return this.kokyakuItems.get(this.kokyakuIndex).getKyaAddressDsp();
	}

	/**
	 * 顧客一覧の偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKorowStyleClass() {
		return (this.kokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 *  その他検索条件の表示
	 * @return　cssのクラス名
	 */
	public String getstep1otherStyle() {
		if (this.step1otherOpen) {
			return "";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 顧客一覧のメルマガ購読フラグがtrueかどうか判定
	 * @return　
	 */
	public boolean isMgFlg1() {

		if(true == this.kokyakuItems.get(this.kokyakuIndex).isMgFlg()){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * 顧客一覧のメルマガ購読フラグがfalseかどうか判定
	 * @return　
	 */
	public boolean isNotMgFlg1() {

		if(true == this.kokyakuItems.get(this.kokyakuIndex).isMgFlg()){
			return false;
		}else{
			return true;
		}
	}
	/**
	 * 顧客検索結果の有無
	 * @return　
	 */
	public boolean isableKokyakuList() {

    	//検索顧客数
        if (this.kokyakuItems != null && this.kokyakuItems.size() > 0) {
        	return true;
        } else {
        	return false;
        }
	}

	/**
	 * step1と2の矢印画像
	 * @return　
	 */
	public String getstep1to2ImgSrc() {

        if (this.pan2Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}
	/**
	 * step2のパン屑クラス
	 * @return　
	 */
	public String getstep2PanClass() {

        if (this.pan2Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step2と3の矢印画像
	 * @return　
	 */
	public String getstep2to3ImgSrc() {

        if (this.pan2Flg && this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan2Flg && !this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}

	/**
	 * step3のパン屑クラス
	 * @return　
	 */
	public String getstep3PanClass() {

        if (this.pan3Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	public String getstep3to4ImgSrc() {

        if (this.pan3Flg && this.pan4Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan3Flg && !this.pan4Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}
	/**
	 * step4のパン屑クラス
	 * @return　
	 */
	public String getstep4PanClass() {

        if (this.pan4Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step4と5の矢印画像
	 * @return　
	 */
	public String getstep4to5ImgSrc() {

        if (this.pan4Flg && this.pan5Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan4Flg && !this.pan5Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}

	/**
	 * step5のパン屑クラス
	 * @return　
	 */
	public String getstep5PanClass() {

        if (this.pan5Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * 決定ボタン処理
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod")
	public Class<?> doHmma00555() {

		this.clearMgTarget();

		//return this.windowRetPage;
		return Hmma00555Page.class;
	}

	/**
	 * 戻るボタン処理
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod")
	public Class<?> doFinishHmma00554If() throws IOException {

		//編集を元に戻す
		this.doEditClear();

		this.clearMgTarget();

		//メルマガ登録画面の共通初期処理
		mailMagazineLogic.delTmpIndividualBySessionId(this.request.getRequestedSessionId());

		//return this.windowRetPage;
		return Hmma00554IfPage.class;
	}

	/**
	 * 検索条件クリア
	 * @return　
	 */
	private void clearMgTarget() {

		mgTargetKokbn = null;
		mgTargetSex = null;
		mgTargetArea = null;
		mgTargetJob = null;
		mgTargetGene = null;
		mgTargetTadd = null;
		kyaKanriGrpCd = null;
		smgQuitLink = false;
		this.newVisiterFlg = false;
    	this.schSalesTermSta = null;
    	this.schSalesTermEnd = null;
    	this.schSalesTotalSta = null;
    	this.schSalesTotalEnd = null;
    	this.schKyaLastPurchaseDateFrom = null;
    	this.schKyaLastPurchaseDateTo = null;
    	this.schSalesTantouCd = null;
    	this.schOfficeCd = null;
    	this.schGoodsId = null;
    	this.schDoukiCd = null;
		this.liveMembersFlg = false;
		this.schCourseTicketsMultiFlg = true;
		this.schCourseTicketsLimit = null;
		this.schCourseTicketsRemnantCount = null;
		this.schChargeTicketsMultiFlg = true;
		this.schChargeTicketsLimit = null;
	}

	/**
	 * 商品選択ボタン押下
	 * @return
	 */
	public Class<Hmma00554IfPage> doSelectGoods() {

		this.getGoodsInfo();

		return null;
	}

	/**
	 * 商品情報取得
	 */
	private void getGoodsInfo() {

		// 選択された商品情報を取得
		if( GrStr.isBlank( this.schGoodsId ) == true ) {
			this.schGoodsId = null;
		} else {
			if( this.schGoodsId != null ) {
				GoodsDto goodsDto = this.hmma00554IfLogic.getGoods( this.getHansokuUserDto().getCompanyCd(), this.schGoodsId );
				if( goodsDto != null ) {
					this.gdsGoodsId = goodsDto.getGdsGoodsId();
					this.gdsGoodsGroupName = goodsDto.getGdsGoodsGroupName();
					this.gdsGoodsName = goodsDto.getGdsGoodsName();

					if( HmConst.REGISTER_ALL.equals( goodsDto.getGdsGoodsPriceFlg() ) ) {
						this.goodsPriceFlg = true;
						this.gddGoodsPrice = goodsDto.getGddGoodsPrice();
						this.gddPriceInputFlg = goodsDto.isGddPriceInputFlg();
					} else {
						this.goodsPriceFlg = false;
					}
				}
			}
		}
	}

	/**
	 * 読者グループ選択のdisabled
	 * @return
	 */
	public boolean getMgTargetNoPdDisabled() {
		if( this.mgTargetNoPdItems == null || this.mgTargetNoPdItems.size() == 0 ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 顧客グループ選択のdisabled
	 * @return
	 */
	public boolean getKyaKanriGrpCdDisabled() {
		if( this.kyaKanriGrpCdItems == null || this.kyaKanriGrpCdItems.size() == 0 ) {
			return true;
		} else {
			return false;
		}
	}



    /*----------------------------------------------*/
    /* プロパティ								　　*/
    /*----------------------------------------------*/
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
	private void setAuthority(){

		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage005('00554If','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage005('00554If','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00554If = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00554If;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return Hmma00554IfPage.TMP_INDIVIDUAL_DISP_CNT.toString();
	}

    /**
	 * 商品情報表示フラグ
	 * @return
	 */
	public boolean isGoodsSelected() {

		if( GrStr.isBlank( this.schGoodsId ) == true ) {
			return false;
		} else {
			return true;
		}
	}
}
