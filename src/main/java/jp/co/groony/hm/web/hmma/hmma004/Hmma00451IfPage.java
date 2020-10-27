/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MgTmpIndividualDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.GenerationLogic;
import net.arnx.jsonic.JSON;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;


/**
 * メルマガ管理－メルマガ個別指定顧客登録ウインドウ（インライン） ページ
 * @author T.Anzawa
 *
 */
public class Hmma00451IfPage extends Hmma004Page {

/*----------------------------------------------*/
/* 親画面からの入力パラメータ					*/
/*----------------------------------------------*/

	/**
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class<?> windowRetPage;

	/**
	 * メルマガ情報（更新用）
	 */
	@SubapplicationScope
	public List<MailMagazineDto> mgDtoForUpdItems;

	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String mgTargetKbn;

	/**
	 * 配信除外顧客リストへの追加リスト（モーダルウインドウにて編集される）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgExceptKokyakuAddItems;
	/**
	 * 配信除外顧客リストからの除外リスト（モーダルウインドウにて編集される）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgExceptKokyakuRemoveItems;
	/**
	 * メルマガ削除フラグ
	 */
	@SubapplicationScope
	public boolean mgDelflg;
	/**
	 * メルマガ名
	 */
	@SubapplicationScope
	public String mgName;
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
	 * アドレス区分
	 */
	@SubapplicationScope
	public String mgTargetTadd;
	/**
	 * メルマガサイトURL(PC)
	 */
	@SubapplicationScope
	public String mgPcwebUrl;
	/**
	 * メルマガサイトURL(モバイル)
	 */
	@SubapplicationScope
	public String mgMbwebUrl;
	/**
	 * 備考
	 */
	@SubapplicationScope
	public String mgNote;
	/**
	 * 購読顧客セットアップフラグ
	 */
	@SubapplicationScope
	public boolean readerSetupFlg;

	/**
	 * 購読希望者に配信フラグ
	 */
	@SubapplicationScope
	public boolean mgSubscribeFlg;

	/**
	 * アドレス区分リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetTaddItems;
	/**
	 * 配信状態テキスト
	 */
	@SubapplicationScope
	public String mgStatusText;
	/**
	 * 配信先区分名称
	 */
	@SubapplicationScope
	public String mgTargetKbnName;
	/**
	 * 配信済件数
	 */
	@SubapplicationScope
	public Integer mgAllSendCnt;
	/**
	 * 配信除外者登録人数（モーダルウインドウにて編集される）
	 */
	@SubapplicationScope
	public Integer mgExceptKokyakuCnt;
	/**
	 * 個別指定人数
	 */
	@SubapplicationScope
	public Integer mgIndividualKokyakuCnt;


	/**
	 * 登録日付
	 */
	@SubapplicationScope
	public Timestamp regDate;
	/**
	 * 購読フォームからの登録者数
	 */
	@SubapplicationScope
	public Integer mgFormRegistCnt;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 変更前のメルマガ名（hidden）
	 */
	@SubapplicationScope
	public String oldMgName;

	/**
	 * 配信除外顧客リスト（モーダルウインドウにて設定される）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgExceptKokyakuItems;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * ウインドウ制御変数(hidden)
	 */
	@PageScope
	public String windowCtrl;
	/**
	 * 配信先区分フラグ（顧客登録者に配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnKokyakuFlg;
	/**
	 * 配信先区分フラグ（顧客登録者から個別指定して配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnIndividualFlg;
	/**
	 * 配信先区分フラグ（購読登録フォームからの登録者のみに配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnFormregistFlg;

	/**
	 * その他条件の表示
	 */
	@PageScope
	public boolean step1otherOpen;
/*----------------------------------------------*/
/* 親画面との連携項目							*/
/*----------------------------------------------*/
	/**
	 * 配信顧客数
	 */
	@PageScope
	public Integer mgSendKokyakuCnt;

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
	 * 配信設定（顧客グループ）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> kyaKanriGrpCdItems;

	/**
	 * 検索条件項目（会員ランクリスト）
	 */
	@PageScope
	public List<FormListDto> schMemberRankCdItems;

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
	 * 配信設定（顧客グループ）
	 */
	@SubapplicationScope
	public Integer[] kyaKanriGrpCd;

	/**
	 * 配信設定（顧客グループ)検索条件保持用
	 */
	@SubapplicationScope
	public Integer[] protectKyaKanriGrpCdItems;

	/**
	 * ANDまたはOR
	 */
	@SubapplicationScope
	public String schAndor;

	/**
	 * ANDまたはOR 検索条件保持用
	 */
	@PageScope
	public String protectSchAndor;

	/**
	 * キーワード
	 */
	@SubapplicationScope
	public String schKyaKeyWord;

	/**
	 * キーワード検索条件保持用
	 */
	@PageScope
	public String protectSchKyaKeyWord;

	/**
	 * 顧客区分（個人）
	 */
	@SubapplicationScope
	public boolean smgPersonal;

	/**
	 * 顧客区分（個人）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgPersonal;

	/**
	 * 顧客区分（企業）
	 */
	@SubapplicationScope
	public boolean smgCompany;

	/**
	 * 顧客区分（企業）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgCompany;

	/**
	 * 性別（男）
	 */
	@SubapplicationScope
	public boolean smgMan;

	/**
	 * 性別（男）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgMan;

	/**
	 * 性別（女）
	 */
	@SubapplicationScope
	public boolean smgWoman;

	/**
	 * 性別（女）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgWoman;

	/**
	 * メール種別（PC）
	 */
	@SubapplicationScope
	public boolean smgPc;

	/**
	 * メール種別（PC）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgPc;

	/**
	 * メール種別（携帯）
	 */
	@SubapplicationScope
	public boolean smgMobile;

	/**
	 * メール種別（携帯）検索条件保持用
	 */
	@PageScope
	public boolean protectSmgMobile;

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
	public transient Hmma00451IfLogic hmma00451IfLogic;
	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;
	/**
	 * 選択した顧客のセッションキー
	 */
	public static final String SELECTED_KOKYAKU_LIST_KEY = "hmma00451If_selected_kokyaku";

//	/**
//	 * セッションオブジェクト
//	 */
//	public HttpSession session;

	/**
	 * 選択顧客リスト
	 */
	@PageScope
	public List<KokyakuDto> selectedokyakuList;

	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma004_hmma00401";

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
	public Integer page00451If;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00451If;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00451If;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00451If;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00451If;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00451If;

	/**
	 * 配信リストの現在表示されているページ番号（ajaxで受け取る）
	 */
	public int tmpNowPageNum = 1;

	/**
	 * 限定検索設定
	 */
	@PageScope
	public boolean isLimitedDisplayKokyaku1;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() {

		if (this.companyCd == null) {
			this.companyCd  = this.getHansokuUserDto().getCompanyCd();
		}

		//検索結果の初期化
		this.kokyakuItems = new ArrayList<KokyakuDto>();

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {
        	this.schMemberRankCdItems = this.hmma00451IfLogic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());
        	this.schMemberRankCdItems.add(new FormListDto("会員ランク未設定", HmConst.MEMBER_RANK_UNSET_CODE));
        }

		// 限定検索設定の取得
		this.isLimitedDisplayKokyaku1 = super.isLimitedDisplayKokyaku1() & !isAllTenpoUser(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId());

		//配信顧客条件の設定
		hmma00451IfLogic.setmg_group_customer_cond(this);

    	//戻るボタン押下でデータを戻す必要があるため、テンポラリ配信リストからバックアップ
    	this.hmma00451IfLogic.regBakIndividual(this.request.getRequestedSessionId());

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

    	//検索顧客数
        if (this.kokyakuItems != null) {
        	this.kokyakuCnt = this.kokyakuItems.size();
        } else {
        	this.kokyakuCnt = 0;
        }
    	//選択顧客数
        if (this.selectedokyakuList != null) {
        	this.selectedKokyakuCnt = this.selectedokyakuList.size();
        } else {
        	this.selectedKokyakuCnt = 0;
        }

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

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
	public Class<?> doSerch(final boolean initPageFlg) throws IOException {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.hmma00451IfLogic.selCountKokyakuPage(this.hansokuUserDto.getCompanyCd(), this);
		this.kokyakuCnt = this.allDataCnt;

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 顧客一覧の取得（ページ単位）
		this.kokyakuItems =
			this.hmma00451IfLogic.selKokyakuPage(this.hansokuUserDto.getCompanyCd(), this, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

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

    	this.protectSmgPersonal = this.smgPersonal;
    	this.protectSmgCompany = this.smgCompany;
    	this.protectSmgMan = this.smgMan;
    	this.protectSmgWoman = this.smgWoman;
    	this.protectSmgPc = this.smgPc;
    	this.protectSmgMobile = this.smgMobile;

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

    	this.smgPersonal = this.protectSmgPersonal;
    	this.smgCompany = this.protectSmgCompany;
    	this.smgMan = this.protectSmgMan;
    	this.smgWoman = this.protectSmgWoman;
    	this.smgPc = this.protectSmgPc;
    	this.smgMobile = this.protectSmgMobile;

		return this.doSerch(false);
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00451If == null ? 0 : this.page00451If;
		this.clkPrevFlg = this.clkPrevFlg00451If == null ? false : this.clkPrevFlg00451If;
		this.clkNextFlg = this.clkNextFlg00451If == null ? false : this.clkNextFlg00451If;
		this.clkLastFlg = this.clkLastFlg00451If == null ? false : this.clkLastFlg00451If;
		this.lastPageNum = this.lastPageNum00451If == null ? 0 : this.lastPageNum00451If;

		this.page00451If = null;
		this.clkPrevFlg00451If = null;
		this.clkNextFlg00451If = null;
		this.clkLastFlg00451If = null;
		this.lastPageNum00451If = null;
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
			if ((tmpAllDataCnt%Hmma00451IfPage.TMP_INDIVIDUAL_DISP_CNT) == 0) {
				this.tmpNowPageNum = tmpAllDataCnt/Hmma00451IfPage.TMP_INDIVIDUAL_DISP_CNT;
			} else {
				this.tmpNowPageNum = (int)Math.floor(tmpAllDataCnt/Hmma00451IfPage.TMP_INDIVIDUAL_DISP_CNT)+1;
			}
		}

		List<MgTmpIndividualDto> list;
		int tmpDispCntFrom = 0;
		if (tmpAllDataCnt > 0) {
   			tmpDispCntFrom =(this.tmpNowPageNum-1)*Hmma00451IfPage.TMP_INDIVIDUAL_DISP_CNT;
    		list = mailMagazineLogic.selTmpIndividualBySessionId(
    				this.request.getRequestedSessionId(), tmpDispCntFrom, Hmma00451IfPage.TMP_INDIVIDUAL_DISP_CNT);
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
		mailMagazineLogic.regMailMagazineInit(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId(), this.request.getRequestedSessionId(), this.hmProp);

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
		if(this.hmma00451IfLogic.isExistTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd)){
			return null;
		}
		//テンポラリ配信リストに追加
		this.hmma00451IfLogic.regTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd, this.getHansokuUserDto().getHaUserId());

		return this.mailMagazineLogic.selTmpIndividualByKokyakuCd(this.request.getRequestedSessionId(), this.kokyakuCd);


	}

	/**
	 * すべて追加ボタン
	 * @return
	 */
	public Class<?> doAllAddButton() throws IOException {

		this.hmma00451IfLogic.addAllTmpIndividual(this.hansokuUserDto.getCompanyCd(), this);

		//検索し直してボタンの状態を変える
		this.doSerch(false);

		return null;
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
	 * その他検索条件画像表示
	 * @return
	 */
	public String getopenCloseSrc() {
		if (this.step1otherOpen) {
			return "../../../img/hmma/buttons/close_detail.gif";
		} else {
			return "../../../img/hmma/buttons/open_detail.gif";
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
		return "addTableRow(" + this.kokyakuItems.get(this.kokyakuIndex).getCompanyCd() +", " + this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd() + ");";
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
	 * 決定ボタン処理
	 */
	public Class<?> doDecide() {

		//選択顧客リストをNULL
		this.session.setAttribute(Hmma00451IfPage.SELECTED_KOKYAKU_LIST_KEY, null);

		this.clearMgTarget();

		//バックアップ配信リストの削除
		this.hmma00451IfLogic.delBakIndividual(this.request.getRequestedSessionId());

		return this.windowRetPage;
	}

	/**
	 * 戻るボタン処理
	 */
	public Class<?> doBackPage() throws IOException {

		//編集を元に戻す
		this.doEditClear();

		//選択顧客リストをNULL
		this.session.setAttribute(Hmma00451IfPage.SELECTED_KOKYAKU_LIST_KEY, null);

		this.clearMgTarget();

		//バックアップからテンポラリ配信リストへ戻す
		this.hmma00451IfLogic.restrTmpIndividual(this.request.getRequestedSessionId());

		return this.windowRetPage;
	}

	/**
	 * 検索条件クリア
	 * @return　
	 */
	private void clearMgTarget() {

		mgTargetKokbn = null;
		mgTargetSex = null;
		//mgTargetArea = null;
		//mgTargetJob = null;
		//mgTargetGene = null;
		//kyaKanriGrpCd = null;

	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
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
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage004('00451If','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage004('00451If','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00451If = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00451If;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return Hmma00451IfPage.TMP_INDIVIDUAL_DISP_CNT.toString();
	}

}
