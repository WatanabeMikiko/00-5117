/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MgTmpIndividualDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.logic.HmKokyakuDataIOLogic;
import jp.co.groony.hm.logic.HmKokyakuKanriGroupLogic;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;


/**
 * LiveMembers設定
 * 顧客選択
 *
 * @author ikemoto
 *
 */
public class Hmma090M9Page extends Hmma090Page {
/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * お知らせID
	 */
	@SubapplicationScope
	public Integer reservationOshiraseId;

	/**
	 * 操作区分 1:編集、2:コピー
	 */
	@SubapplicationScope
	public String opeKbn;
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
	@PageScope
	public List<KokyakuDto> kokyakuItems;
	/**
	 * 顧客一覧、個別指定顧客リスト項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 都道府県リスト
	 */
	@PageScope
	public List<FormListDto> schKyaAddCdItems;
	/**
	 * 配信設定（顧客区分）リスト
	 */
	@PageScope
	public List<FormListDto> mgTargetKokbnItems;
	/**
	 * 配信設定（性別）リスト
	 */
	@PageScope
	public List<FormListDto> mgTargetSexItems;
	/**
	 * 配信設定（エリア）リスト
	 */
	@PageScope
	public List<FormListDto> mgTargetAreaItems;
	/**
	 * 配信設定（職業）リスト
	 */
	@PageScope
	public List<FormListDto> mgTargetJobItems;
	/**
	 * 配信設定（年代）リスト
	 */
	@PageScope
	public List<FormListDto> mgTargetGeneItems;
	/**
	 * 配信設定（対象メール）リスト
	 */
	@PageScope
	public List<FormListDto> mgTargetTaddItems;
	/**
	 * 配信設定（顧客グループ)リスト
	 */
	@PageScope
	public List<FormListDto> kyaKanriGrpCdItems;

	/**
	 * 配信除外顧客登録人数
	 */
	@PageScope
	public Integer mgExceptKokyakuCnt;
	/**
	 * 個別指定顧客登録人数
	 */
	@PageScope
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
	 * 検索条件項目（会員ランクリスト）
	 */
	@PageScope
	public List<FormListDto> schMemberRankCdItems;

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
	@PageScope
	public String mgTargetKokbn;

	/**
	 * 配信設定（性別）
	 */
	@PageScope
	public String mgTargetSex;

	/**
	 * 配信設定（エリア）
	 */
	@PageScope
	public String[] mgTargetArea;

	/**
	 * 配信設定（エリア）検索条件保持用
	 */
	@PageScope
	public String[] protectMgTargetAreaItems;

	/**
	 * 配信設定（職業）
	 */
	@PageScope
	public String[] mgTargetJob;

	/**
	 * 配信設定（職業）検索条件保持用
	 */
	@PageScope
	public String[] protectMgTargetJobItems;

	/**
	 * 配信設定（年代）
	 */
	@PageScope
	public String[] mgTargetGene;

	/**
	 * 配信設定（年代）検索条件保持用
	 */
	@PageScope
	public String[] protectMgTargetGeneItems;

	/**
	 * 配信設定（対象メール）
	 */
	@PageScope
	public String mgTargetTadd;

	/**
	 * 配信設定（顧客グループ)
	 */
	@PageScope
	public Integer[] kyaKanriGrpCd;

	/**
	 * 配信設定（顧客グループ)検索条件保持用
	 */
	@PageScope
	public Integer[] protectKyaKanriGrpCdItems;

	/**
	 * 配信設定（読者グループ）
	 */
	@PageScope
	public Integer[] mgTargetNoPd;

	/**
	 * 配信設定（読者グループ）検索条件保持用
	 */
	@PageScope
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
	@PageScope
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
	@PageScope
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
	@PageScope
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
	@PageScope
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
	@PageScope
	public List<FormListDto> schCourseTicketsLimitItems;

	/**
	 * コースチケット有効期限切れリスト 検索条件保持用
	 */
	@PageScope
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
	@PageScope
	public List<FormListDto> schCourseTicketsRemnantCountItems;

	/**
	 * コースチケット残枚数リスト 検索条件保持用
	 */
	@PageScope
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
	@PageScope
	public List<FormListDto> schChargeTicketsLimitItems;

	/**
	 * コースチケット有効期限切れリスト 検索条件保持用
	 */
	@PageScope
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

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * コピー済み
	 */
	@PageScope
	public boolean copyFlg;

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
	public transient Hmma090M9Logic hmma090M9Logic;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

	/**
	 * 顧客グループテーブル共通ロジック
	 */
	public transient HmKokyakuKanriGroupLogic hmKokyakuKanriGroupLogic;

	/**
	 * 顧客移行処理共通ロジック
	 */
	public transient HmKokyakuDataIOLogic hmKokyakuDataIOLogic;

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

//	/**
//	 * セッションオブジェクト
//	 */
//	public HttpSession session;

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
	@PageScope
	public Integer page090M9;

	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg090M9;

	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum090M9;

	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg090M9;

	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg090M9;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@PageScope
	public int pageNum090M9;

	/**
	 * 配信リストの現在表示されているページ番号（ajaxで受け取る）
	 */
	@PageScope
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
        	this.schMemberRankCdItems = this.hmma090M9Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());
        	this.schMemberRankCdItems.add(new FormListDto("会員ランク未設定", HmConst.MEMBER_RANK_UNSET_CODE));
        }

    	//キーワード初期値
    	this.schKyaKeyWord = "";
    	this.schAndor = "AND";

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

		//テンポラリのコピー
		if (!this.copyFlg) {
			this.copyFlg = true;
			this.hmma090M9Logic.insertCopy(this.request.getRequestedSessionId());
		}

    	//LM設定の権限
    	this.hmma090M9Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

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

		// 誕生日月リスト取得
    	this.birthdayMMCondItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
    	// 売上担当者リストの取得
		this.schSalesTantouCdItems = this.hmma090M9Logic.getTantouList(this.hansokuUserDto.getCompanyCd(), null);
		// 売上店舗リストの取得
		this.schOfficeCdItems = this.hmma090M9Logic.getOfficeList(this.hansokuUserDto.getCompanyCd());
		// 来店動機リストの取得
		this.schDoukiCdItems = this.hmCommonLogic.getFormList(this.hansokuUserDto.getCompanyCd(), HmConst.HCD_RAITEN_CD);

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
			this.hmma090M9Logic.selCountKokyakuPage(this.hansokuUserDto.getCompanyCd(), this);
		this.kokyakuCnt = this.allDataCnt;

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 顧客一覧の取得（ページ単位）
		this.kokyakuItems = null;
		this.kokyakuItems =
			this.hmma090M9Logic.selKokyakuPage(this.hansokuUserDto.getCompanyCd(), this, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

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
        this.protectSchAndor = this.schAndor;
        this.protectSchKyaKeyWord = this.schKyaKeyWord;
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
	 * 選択
	 * @return
	 */
	public Class<?> doSave() {

		//コピー削除
		this.hmma090M9Logic.deleteCopy(this.request.getRequestedSessionId());
		return Hmma090M7Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doHmma090M7() {

		//コピーから戻す
		this.hmma090M9Logic.undo(this.request.getRequestedSessionId());
		return Hmma090M7Page.class;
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
        this.schAndor = this.protectSchAndor;
        this.schKyaKeyWord = this.protectSchKyaKeyWord;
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

		this.page = this.page090M9 == null ? 0 : this.page090M9;
		this.clkPrevFlg = this.clkPrevFlg090M9 == null ? false : this.clkPrevFlg090M9;
		this.clkNextFlg = this.clkNextFlg090M9 == null ? false : this.clkNextFlg090M9;
		this.clkLastFlg = this.clkLastFlg090M9 == null ? false : this.clkLastFlg090M9;
		this.lastPageNum = this.lastPageNum090M9 == null ? 0 : this.lastPageNum090M9;

		this.page090M9 = null;
		this.clkPrevFlg090M9 = null;
		this.clkNextFlg090M9 = null;
		this.clkLastFlg090M9 = null;
		this.lastPageNum090M9 = null;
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
		int tmpAllDataCnt = this.hmma090M9Logic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

   		//ページ番号が0ならば、最後のページを表示
		if (this.tmpNowPageNum == 0) {
			if ((tmpAllDataCnt%Hmma090M9Page.TMP_INDIVIDUAL_DISP_CNT) == 0) {
				this.tmpNowPageNum = tmpAllDataCnt/Hmma090M9Page.TMP_INDIVIDUAL_DISP_CNT;
			} else {
				this.tmpNowPageNum = (int)Math.floor(tmpAllDataCnt/Hmma090M9Page.TMP_INDIVIDUAL_DISP_CNT)+1;
			}
		}

		List<MgTmpIndividualDto> list;
		int tmpDispCntFrom = 0;
		if (tmpAllDataCnt > 0) {
   			tmpDispCntFrom =(this.tmpNowPageNum-1)*Hmma090M9Page.TMP_INDIVIDUAL_DISP_CNT;
    		list = this.hmma090M9Logic.selTmpIndividualBySessionId(
    				this.request.getRequestedSessionId(), tmpDispCntFrom, Hmma090M9Page.TMP_INDIVIDUAL_DISP_CNT);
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
		int tmpAllDataCnt = this.hmma090M9Logic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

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
		if(this.hmma090M9Logic.isExistTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd)){
			return null;
		}
		//テンポラリ配信リストに追加
		this.hmma090M9Logic.regTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd, this.getHansokuUserDto().getHaUserId());

		return this.mailMagazineLogic.selTmpIndividualByKokyakuCd(this.request.getRequestedSessionId(), this.kokyakuCd);

	}

	/**
	 * すべて追加ボタン
	 * @return
	 */
	public Class<?> doAllAddButton() throws IOException {

		this.hmma090M9Logic.addAllTmpIndividual(this.hansokuUserDto.getCompanyCd(), this);

		//検索し直してボタンの状態を変える
		this.doSerch(false);

		return null;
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
	 * 商品選択ボタン押下
	 * @return
	 */
	public Class<Hmma090M9Page> doSelectGoods() {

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
				GoodsDto goodsDto = this.hmma090M9Logic.getGoods( this.getHansokuUserDto().getCompanyCd(), this.schGoodsId );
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

	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage005('090M9','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage005('090M9','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum090M9 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090M9;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return Hmma090M9Page.TMP_INDIVIDUAL_DISP_CNT.toString();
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

	/**
	 * 編集
	 * @return
	 *
	 */
	public boolean isEdit() {

		if (this.reservationOshiraseId != null && !GrStr.isBlank(this.opeKbn) && "1".equals(this.opeKbn)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * コピーして新規作成
	 *
	 * @return
	 */
	public boolean isCopy() {

		if (this.reservationOshiraseId != null && !GrStr.isBlank(this.opeKbn) && "2".equals(this.opeKbn)) {
			return true;
		} else {
			return false;
		}
	}
}
