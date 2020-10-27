/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma025;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuExpRfmAnalyzeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00554IfPage;
import jp.co.groony.hm.web.hmma.hmma008.Hmma00800Page;
import jp.co.groony.hm.web.hmma.hmma013.Hmma013100Page;
import jp.co.groony.hm.web.hmma.hmma017.PageBackUpDto;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02206Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02219Page;
import jp.co.groony.hm.web.hmma.hmma026.Hmma02601Page;
import jp.co.groony.util.GrStr;

/**
 * RFM分析顧客一覧
 *
 * @author shirokawa
 *
 */
public class Hmma02501Page extends Hmma025Page {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * 表示中分析設定名（エリア）
	 */
	@PageScope
	public String selAnalyzeTargetAreaName;
	/**
	 * 表示中分析設定名（性別）
	 */
	@PageScope
	public String selAnalyzeTargetSexName;
	/**
	 * 表示中分析設定名（担当）
	 */
	@PageScope
	public String selAnalyzeTargetTantouName;
	/**
	 * 表示中分析設定名（職業）
	 */
	@PageScope
	public String selAnalyzeTargetJobName;
	/**
	 * 表示中分析設定名（年代）
	 */
	@PageScope
	public String selAnalyzeTargetGeneName;

	/**
	 * 顧客Expリスト
	 */
	@PageScope
	public List<KokyakuExpRfmAnalyzeDto> kokyakuExpRfmAnaItems;
	/**
	 * 顧客ExpDto
	 */
	@PageScope
	public KokyakuExpRfmAnalyzeDto kokyakuExpRfmAna;
	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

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
	 * アンケート対象フラグ
	 */
	@PageScope
	public boolean enqFlg;
	/**
	 * DM配信フラグ
	 */
	@PageScope
	public boolean kyaDmFlg;
	/**
	 * 最新購入日
	 */
	@PageScope
	public Timestamp kyaexrfmaLastSalOpenDate;
	/**
	 * 購入回数（RFM分析期間中）
	 */
	@PageScope
	@NumberConverter(pattern = "#,###")
	public Integer kyaexrfmaPurchaseFrequency;
	/**
	 * 購入回数（累計）
	 */
	@PageScope
	@NumberConverter(pattern = "#,###")
	public Integer kyaexrfmaPurchaseFrequencyTotal;
	/**
	 * 購入金額（RFM分析期間中）
	 */
	@PageScope
	@NumberConverter(pattern = "#,###")
	public Integer kyaexrfmaPurchasingPrice;
	/**
	 * 購入金額（累計）
	 */
	@PageScope
	@NumberConverter(pattern = "#,###")
	public Integer kyaexrfmaPurchasingPriceTotal;

	/**
	 * 顧客Expインデックス
	 */
	@PageScope
	public int kokyakuExpRfmAnaIndex;

	/**
	 * 一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02501;

	/**
	 * １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02501;

	/**
	 * 表示フラグ
	 */
	@PageScope
	public boolean dispFlg;

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02501;
	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit02501Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02501Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * LlitBox戻りページ項目維持DTO
	 */
	@SubapplicationScope
	public PageBackUpDto pageBackUpDto;

	/**
	 * 分析開始年月日（他サブアプリケーション遷移用）
	 */
	@RedirectScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp analyzeStaRedirect;

	/**
	 * 分析終了年月日（他サブアプリケーション遷移用）
	 */
	@RedirectScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp analyzeEndRedirect;

	/*----------------------------------------------*/
	/* 他サブアプリケーションへ受け渡す項目 */
	/*----------------------------------------------*/
	/**
	 * 配信先区分(hmma00554If)
	 */
	@RedirectScope
	public String mgTargetKbn;
	/**
	 * 個別指定顧客リスト（モーダルウインドウにて設定される）(hmma00554If,hmma00851If)
	 */
	@RedirectScope
	public List<KokyakuDto> mgIndividualKokyakuItems;

	/**
	 * サブウインドウの戻り先(hmma00851If)
	 */
	@RedirectScope
	public Class<?> windowRetPage;

	/**
	 * RFMグループ(hmma02601)
	 */
	@RedirectScope
	public Integer rfgCdRedirect;

	/**
	 * 店舗グループコード(hmma02601)
	 */
	@RedirectScope
	public String schTenpoGroupRedirect;

	/**
	 * 選択中分析設定（エリア）(hmma02601)
	 */
	@RedirectScope
	public String targetAreaRedirect;
	/**
	 * 選択中配信設定（性別）(hmma02601)
	 */
	@RedirectScope
	public String targetSexRedirect;
	/**
	 * 選択中分析設定（担当）(hmma02601)
	 */
	@RedirectScope
	public String targetTantouRedirect;
	/**
	 * 選択中分析設定（職業）(hmma02601)
	 */
	@RedirectScope
	public String targetJobRedirect;
	/**
	 * 選択中分析設定（年代）(hmma02601)
	 */
	@RedirectScope
	public String targetGeneRedirect;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * メルマガを送るリンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00554999AuthFlg;

	/**
	 * DM用宛名作成をするリンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00851999AuthFlg;

	/**
	 * アンケートを行うリンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma013100999AuthFlg;

	// /**
	// * 自動マーケティングを行うリンクの権限フラグ
	// */
	// @PageScope
	// public boolean doHmma02601999AuthFlg;

	/**
	 * 営業分析編集権限フラグ
	 */
	@PageScope
	public boolean authAnalyzeEdit;

	/**
	 * 店舗グループ対応フラグ
	 */
	@PageScope
	public boolean tenpoGroupSupportFlag;

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02501;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02501;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02501;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02501;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02501;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public Hmma02501Logic hmma02501Logic;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma025_hmma02501";

	// /**
	// * 当社担当区分（null:区分条件解除）
	// */
	// private static final String ROLE_KBN = null;

	// /**
	// * 選択した顧客のセッションキー（hmma013100遷移時使用）
	// */
	// private static final String SELECTED_KOKYAKU_LIST_KEY =
	// "hmma01360If_selected_kokyaku";

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * ※サブウインドウから戻ったときもコールされます。
	 *
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//店舗グループ対応フラグ
		this.tenpoGroupSupportFlag = this.isTenpoGroupSupport(this.hansokuUserDto.getCompanyCd());

		// 店舗グループセット
		this.initTenpoGroup(this.tenpoGroupSupportFlag);

		// 配信設定（エリア）リストの設定
		if (null == this.analyzeTargetAreaItems)
			this.analyzeTargetAreaItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		// 配信設定（性別）リストの設定
		if (null == this.analyzeTargetSexItems)
			this.analyzeTargetSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		// //配信設定（担）リストの設定
		// if(null == this.analyzeTargetTantouItems)
		// this.analyzeTargetTantouItems =
		// this.hmma02501Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(),
		// ROLE_KBN);
		// 配信設定（職業）リストの設定
		if (null == this.analyzeTargetJobItems)
			this.analyzeTargetJobItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		// 配信設定（年代）リストの設定
		if (null == this.analyzeTargetGeneItems)
			this.analyzeTargetGeneItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());

		// １ページのデータ件数リストの設定
		this.pageLimit02501Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// 初期検索
		if (GrStr.isBlank(this.sortType02501)) {
			// デフォルトソート最新購入日の昇順
			this.sortType02501 = HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_ASC;
			this.serch(true);
		} else {
			this.serch(false);
		}

		//営業分析編集権限取得
		this.authAnalyzeEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_ANALYZE, HmConst.FUNC_CD_ANALYZE_EDIT);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 権限設定
		this.setAuthority();

		// 対象日数から各調査範囲を選択状態にする
		switch (this.rfvFDays) {
		case 30:// 1ヵ月
			this.rfMonthlyDisp = "1ヵ月";
			break;
		case 90:// 3ヵ月
			this.rfMonthlyDisp = "3ヵ月";
			break;
		case 180:// 6ヵ月
			this.rfMonthlyDisp = "6ヵ月";
			break;
		case 360:// 1年
			this.rfMonthlyDisp = "1年";
			break;
		case 720:// 2年
			this.rfMonthlyDisp = "2年";
			break;
		default:
			// 対象日数が想定外の場合1ヵ月を選択状態にする
			this.rfMonthlyDisp = "1ヵ月";
		}

		// 配信設定（担）リストの設定
		if (GrStr.isNumeric(this.schTenpoGroup)) {
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			this.analyzeTargetTantouItems = this.hmma02501Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(),
					officeCd);
		}

		// 店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}

	/**
	 * 検索一覧取得処理
	 */
	private void serch(final boolean initPageFlg) {

		if ((this.schTenpoGroup != null && !this.schTenpoGroup.equals(this.schTenpoGroupBackup)) || this.schTenpoGroupBackup == null) {
			setRfvFDays();
			this.schTenpoGroupBackup = this.schTenpoGroup;
		}

		// 検索前に表示フラグオフ
		this.dispFlg = false;

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		// this.allDataCnt =
		// this.hmma02501Logic.getCnt(this.getHansokuUserDto().getCompanyCd(),
		// this.rfgCd, this.mgTargetArea, this.mgTargetSex, this.mgTargetTantou,
		// this.mgTargetJob, this.mgTargetGene,
		// Integer.valueOf(this.schTenpoGroup));
		this.allDataCnt = this.rfmAnalyzeLogic.getCnt2(this.getHansokuUserDto().getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), this.rfgCd, this.getRfvDto(), this.analyzeTargetArea,
				this.analyzeTargetSex, this.analyzeTargetTantou, this.analyzeTargetJob, this.analyzeTargetGene);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// データ検索
		this.kokyakuExpRfmAnaItems = this.rfmAnalyzeLogic.getKokyakuExp2(this.getHansokuUserDto().getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), this.rfgCd, this.getRfvDto(), this.analyzeTargetArea,
				this.analyzeTargetSex, this.analyzeTargetTantou, this.analyzeTargetJob, this.analyzeTargetGene,
				this.sortType02501, this.dispCntFrom - 1, this.dispCntTo - this.dispCntFrom + 1);

		// ページ維持項目セット
		this.pageBackUp();

		// 表示用の検索条件設定
		this.selAnalyzeTargetAreaName = (this.analyzeTargetArea != null)
				? this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, this.analyzeTargetArea) : "条件なし";
		this.selAnalyzeTargetSexName = (this.analyzeTargetSex != null)
				? this.hmCommonLogic.getItemName(HmConst.HCD_SEX_CD, this.analyzeTargetSex) : "条件なし";
		this.selAnalyzeTargetTantouName = (this.analyzeTargetTantou != null)
				? this.hmma02501Logic.getTantouName(this.hansokuUserDto.getCompanyCd(), this.analyzeTargetTantou)
				: "条件なし";
		this.selAnalyzeTargetJobName = (this.analyzeTargetJob != null)
				? this.hmCommonLogic.getItemName(HmConst.HCD_JOB_CD, this.analyzeTargetJob) : "条件なし";
		this.selAnalyzeTargetGeneName = (this.analyzeTargetGene != null)
				? this.generationLogic.getGenerationName(this.hansokuUserDto.getCompanyCd(), this.analyzeTargetGene)
				: "条件なし";
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup))
				.getTenpoGroupName();

		// 検索完了時表示フラグオン
		this.dispFlg = true;

		return;

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02501 == null ? 0 : this.page02501;
		this.clkPrevFlg = this.clkPrevFlg02501 == null ? false : this.clkPrevFlg02501;
		this.clkNextFlg = this.clkNextFlg02501 == null ? false : this.clkNextFlg02501;
		this.clkLastFlg = this.clkLastFlg02501 == null ? false : this.clkLastFlg02501;
		this.lastPageNum = this.lastPageNum02501 == null ? 0 : this.lastPageNum02501;

		this.page02501 = null;
		this.clkPrevFlg02501 = null;
		this.clkNextFlg02501 = null;
		this.clkLastFlg02501 = null;
		this.lastPageNum02501 = null;
	}

	/**
	 * ページ維持項目セット
	 */
	public void pageBackUp() {

		// ページ維持項目ＤＴＯnull対策
		if (null == this.pageBackUpDto)
			this.pageBackUpDto = new PageBackUpDto();

		this.pageBackUpDto.setPageItems(this.pageItems);
		this.pageBackUpDto.setPage(this.page);
		this.pageBackUpDto.setNowPageFlg(this.nowPageFlg);
		this.pageBackUpDto.setClkLastFlg(this.clkLastFlg);
		this.pageBackUpDto.setLastPageNum(this.lastPageNum);
		this.pageBackUpDto.setClkPrevFlg(this.clkPrevFlg);
		this.pageBackUpDto.setClkNextFlg(this.clkNextFlg);
		this.pageBackUpDto.setClkPrevBlockFlg(this.clkPrevBlockFlg);
		this.pageBackUpDto.setClkNextBlockFlg(this.clkNextBlockFlg);
		this.pageBackUpDto.setDspPrevFlg(this.dspPrevFlg);
		this.pageBackUpDto.setDspNextFlg(this.dspNextFlg);
		this.pageBackUpDto.setDspPrevBlockFlg(this.dspPrevBlockFlg);
		this.pageBackUpDto.setDspNextBlockFlg(this.dspNextBlockFlg);
		this.pageBackUpDto.setAllDataCnt(this.allDataCnt);
		this.pageBackUpDto.setDispCntFrom(this.dispCntFrom);
		this.pageBackUpDto.setDispCntTo(this.dispCntTo);

	}

	/**
	 * 権限設定
	 */
	private void setAuthority() {

		this.doHmma00554999AuthFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(),
				this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_MM, HmConst.FUNC_CD_MM_SAKUSEI);
		this.doHmma00851999AuthFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(),
				this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_DM, HmConst.FUNC_CD_DM_SAKUSEI);
		this.doHmma013100999AuthFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(),
				this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CAT_CD_ENQ, HmConst.FUNC_CD_ENQ_SAKUSEI);
		// this.doHmma02601999AuthFlg =
		// this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(),this.hansokuUserDto.getCompanyCd(),HmConst.SERVICE_CD_AUTOMARKETING,HmConst.FUNC_CD_AUTOMARKETING_USE);

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma02501Page.class;
	}

	/**
	 * メルマガ送信(hmma00554If)
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = "mgTargetKbn")
	public Class<?> doHmma00554If() {

		// //配信顧客の選択方法を「顧客を選択して配信する。」の状態にするための項目
		// this.mgTargetKbn = "2";

		// テンポラリ配信リストに顧客を追加
		this.rfmAnalyzeLogic.deleteMgTmpIndividual(this.request.getRequestedSessionId());
		this.rfmAnalyzeLogic.regKokyakuToMgTmp(this.getHansokuUserDto().getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), this.rfgCd, this.getRfvDto(), this.analyzeTargetArea, this.analyzeTargetSex,
				this.analyzeTargetTantou, this.analyzeTargetJob, this.analyzeTargetGene,
				this.request.getRequestedSessionId(), this.hansokuUserDto.getHaUserId());

		return Hmma00554IfPage.class;

	}

	/**
	 * DM用宛名作成(hmma00851If)
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = "windowRetPage")
	public Class<?> doHmma00800() {

		// 戻る先ページの設定
		this.windowRetPage = Hmma00800Page.class;

		// テンポラリ配信リストに顧客を追加
		this.rfmAnalyzeLogic.deleteLetterTmpIndividual(this.request.getRequestedSessionId());
		this.rfmAnalyzeLogic.regKokyakuToLetterTmp(this.getHansokuUserDto().getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), this.rfgCd, this.getRfvDto(), this.analyzeTargetArea, this.analyzeTargetSex,
				this.analyzeTargetTantou, this.analyzeTargetJob, this.analyzeTargetGene,
				this.request.getRequestedSessionId(), this.hansokuUserDto.getHaUserId());

		return Hmma00800Page.class;

	}

	/**
	 * アンケートを行う(hmma013100)
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public Class<?> doHmma013100() {

		// テンポラリ配信リストに顧客を追加
		this.rfmAnalyzeLogic.deleteEnqTmpKokyaku(this.request.getRequestedSessionId());
		this.rfmAnalyzeLogic.regKokyakuToEnqTmp(this.getHansokuUserDto().getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), this.rfgCd, this.getRfvDto(), this.analyzeTargetArea, this.analyzeTargetSex,
				this.analyzeTargetTantou, this.analyzeTargetJob, this.analyzeTargetGene,
				this.request.getRequestedSessionId(), this.hansokuUserDto.getHaUserId());

		return Hmma013100Page.class;

	}

	/**
	 * 自動マーケティングを行う(hmma02601)
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = "rfgCdRedirect,schTenpoGroupRedirect,targetAreaRedirect,targetSexRedirect,targetTantouRedirect,targetJobRedirect,targetGeneRedirect")
	public Class<?> doHmma02601() {

		// hmma025xxとhmma026xxの両方でrfgCdとschTenpoGroupを使用しているため別名のリダイレクトスコープに入れてから遷移する
		// 遷移先でrfgCdとschTenpoGroupに戻す
		this.rfgCdRedirect = this.rfgCd;
		this.schTenpoGroupRedirect = this.schTenpoGroup;

		// 選択中分析設定（エリア）
		this.targetAreaRedirect = this.analyzeTargetArea;
		// 選択中配信設定（性別）
		this.targetSexRedirect = this.analyzeTargetSex;
		// 選択中分析設定（担当）
		this.targetTantouRedirect = this.analyzeTargetTantou;
		// 選択中分析設定（職業）
		this.targetJobRedirect = this.analyzeTargetJob;
		// 選択中分析設定（年代）
		this.targetGeneRedirect = this.analyzeTargetGene;

		return Hmma02601Page.class;

	}

	/**
	 * 最新購入日ソートボタン
	 *
	 * @return
	 */
	public Class<?> doKyaexrfmaLastSalOpenDateSort() throws Exception {

		this.sortType02501 = HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_ASC.equals(this.sortType02501)
				? HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_DESC : HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_ASC;
		this.serch(true);// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 購入回数（RFM分析期間）ソートボタン
	 *
	 * @return
	 */
	public Class<?> doKyaexrfmaPurchaseFrequencySort() throws Exception {

		this.sortType02501 = HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_ASC.equals(this.sortType02501)
				? HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_DESC : HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_ASC;
		this.serch(true);// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 購入回数（累計）ソートボタン
	 *
	 * @return
	 */
	public Class<?> doKyaexrfmaPurchaseFrequencyTotalSort() throws Exception {

		this.sortType02501 = HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_ASC.equals(this.sortType02501)
				? HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_DESC
				: HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_ASC;
		this.serch(true);// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 購入金額（RFM分析期間）ソートボタン
	 *
	 * @return
	 */
	public Class<?> doKyaexrfmaPurchasingPriceSort() throws Exception {

		this.sortType02501 = HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_ASC.equals(this.sortType02501)
				? HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_DESC : HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_ASC;
		this.serch(true);// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 購入金額（累計）ソートボタン
	 *
	 * @return
	 */
	public Class<?> doKyaexrfmaPurchasingPriceTotalSort() throws Exception {

		this.sortType02501 = HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_ASC.equals(this.sortType02501)
				? HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_DESC
				: HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_ASC;
		this.serch(true);// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 絞込ボタン処理
	 */
	public Class<?> doSerch() {

		this.serch(true);

		return null;
	}

	/**
	 * [購入動向分析]ページ遷移
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class<?> doHmma02219() {

		// 分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02219Page.class;
	}

	/**
	 * [RFM分析]ページ遷移
	 *
	 * @return
	 */
	public Class<?> doHmma02500() {

		return Hmma02500Page.class;
	}

	/**
	 * [再来店分析]ページ遷移
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class<?> doHmma02206() {

		// 分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02206Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum02501 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum02501;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit02501;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02501 = pageLimit;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit02501Items.get(this.pageLimit02501Index);

		this.pageLimit02501 = formListDto.getValue();

		// 再検索
		this.serch(false);

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 店舗切り替えボタン表示可否
	 *
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup() {

		if (!HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn)) {
			// 表示
			return true;
		} else {
			// 非表示
			return false;
		}

	}

	/**
	 * RFMグループの顧客名設定
	 *
	 * @return
	 */
	public String getRfgKokyakuName() {
		return this.rfmAnalyzeLogic.getRfgKokyakuName(this.rfgCd);
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
	/*----------------------------------------------*/

	/**
	 * 店舗グループアイコン設定
	 *
	 * @return
	 */
	public String gettenpoGroupIconStyleClass() {
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP
				: HmConst.CLASS_ICO_GROUP;
	}

	/**
	 * RFGのダイナミックプロパティ
	 *
	 * @return
	 */
	public String getrfgSrc() {
		if (this.rfgCd == 1) {
			return "../../../img/hmma025/rfm_pr01.png;";
		} else if (this.rfgCd == 2) {
			return "../../../img/hmma025/rfm_pr02.png;";
		} else if (this.rfgCd == 3) {
			return "../../../img/hmma025/rfm_pr03.png;";
		} else if (this.rfgCd == 4) {
			return "../../../img/hmma025/rfm_pr04.png;";
		} else if (this.rfgCd == 5) {
			return "../../../img/hmma025/rfm_pr05.png;";
		} else if (this.rfgCd == 6) {
			return "../../../img/hmma025/rfm_pr06.png;";
		} else if (this.rfgCd == 7) {
			return "../../../img/hmma025/rfm_pr07.png;";
		} else {
			return null;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getkokyakuExpRfmAnaRowStyleClass() {
		return (this.kokyakuExpRfmAnaIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 最新購入日ソート（昇順）活性・不活性
	 *
	 * @return
	 */
	public String getKyaexrfmaLastSalOpenDateSortAscStyle() {

		return HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_ASC.equals(this.sortType02501) ? "display:inline;"
				: "display:none;";

	}

	/**
	 * 最新購入日ソート（降順）活性・不活性
	 *
	 * @return
	 */
	public String getKyaexrfmaLastSalOpenDateSortDescStyle() {

		return HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_DESC.equals(this.sortType02501) ? "display:inline;"
				: "display:none;";

	}

	/**
	 * 購入回数（RFM分析期間）ソート（昇順）活性・不活性
	 *
	 * @return
	 */
	public String getKyaexrfmaPurchaseFrequencySortAscStyle() {

		return HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_ASC.equals(this.sortType02501) ? "display:inline;"
				: "display:none;";

	}

	/**
	 * 購入回数（RFM分析期間）ソート（降順）活性・不活性
	 *
	 * @return
	 */
	public String getKyaexrfmaPurchaseFrequencySortDescStyle() {

		return HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_DESC.equals(this.sortType02501) ? "display:inline;"
				: "display:none;";

	}

	/**
	 * 購入回数（累計）ソート（昇順）活性・不活性
	 *
	 * @return
	 */
	public String getKyaexrfmaPurchaseFrequencyTotalSortAscStyle() {

		return HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_ASC.equals(this.sortType02501) ? "display:inline;"
				: "display:none;";

	}

	/**
	 * 購入回数（累計）ソート（降順）活性・不活性
	 *
	 * @return
	 */
	public String getKyaexrfmaPurchaseFrequencyTotalSortDescStyle() {

		return HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_DESC.equals(this.sortType02501) ? "display:inline;"
				: "display:none;";

	}

	/**
	 * 購入金額（RFM分析期間）ソート（昇順）活性・不活性
	 *
	 * @return
	 */
	public String getKyaexrfmaPurchasingPriceSortAscStyle() {

		return HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_ASC.equals(this.sortType02501) ? "display:inline;"
				: "display:none;";

	}

	/**
	 * 購入金額（RFM分析期間）ソート（降順）活性・不活性
	 *
	 * @return
	 */
	public String getKyaexrfmaPurchasingPriceSortDescStyle() {

		return HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_DESC.equals(this.sortType02501) ? "display:inline;"
				: "display:none;";

	}

	/**
	 * 購入金額（累計）ソート（昇順）活性・不活性
	 *
	 * @return
	 */
	public String getKyaexrfmaPurchasingPriceTotalSortAscStyle() {

		return HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_ASC.equals(this.sortType02501) ? "display:inline;"
				: "display:none;";

	}

	/**
	 * 購入金額（累計）ソート（降順）活性・不活性
	 *
	 * @return
	 */
	public String getKyaexrfmaPurchasingPriceTotalSortDescStyle() {

		return HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_DESC.equals(this.sortType02501) ? "display:inline;"
				: "display:none;";

	}

	// /**
	// * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	// * @return
	// */
	// public String getpageNumLinksTopOnclick() {
	//
	// if( null == this.pageItems || 0 == this.pageItems.size() ) {
	// return "movePage026('02501','doMoveSelfPage',0,false,false,false,0)";
	// }
	//
	// PageMoveDto pageMoveDto =
	// this.pageItems.get( this.pageIndex );
	//
	// return "movePage025('02501','doMoveSelfPage'," + pageMoveDto.getPage() +
	// ",false,false,false,0)";
	// }

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage025('02501','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage025('02501','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	// /**
	// * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	// * @return
	// */
	// public String getlastPageLinksTopOnclick() {
	//
	// return "movePage025('02501','doMoveSelfPage',0,false,false,true," +
	// this.lastPageNum + ")";
	// }

	// /**
	// * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	// * @return
	// */
	// public String getlastPageLinksBottomOnclick() {
	//
	// return "movePage025('02501','doMoveSelfPage',0,false,false,true," +
	// this.lastPageNum + ")";
	// }

	/**
	 * 表示件数選択項目オンクリックイベント
	 *
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma02501Form:pageLimit02501Items:" + this.pageLimit02501Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 *
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit02501Items.get(this.pageLimit02501Index);

		if (null == this.pageLimit02501) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit02501) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 顧客区分アイコンのダイナミックプロパティ
	 *
	 * @return
	 */
	public String getkyaKbnImgSrc() {

		String ret = null;

		// 顧客情報取得
		KokyakuDto kyaDto = this.kokyakuExpRfmAnaItems.get(this.kokyakuExpRfmAnaIndex);
		if (HmConst.KYA_KBN_KOJIN.equals(kyaDto.getKyaKbn())) {
			// 個人
			ret = "../../../img/hmma/icon/personal.png";
		} else {
			// 法人
			ret = "../../../img/hmma/icon/company.png";
		}
		return ret;
	}

	/*----------------------------------------*/
	/*-----------権限で表示画像変更-----------*/
	/*----------------------------------------*/
	/**
	 * メルマガ
	 *
	 * @author shimajiri;2010/12/23
	 * @return
	 */
	public String getmlMagaSrc() {

		if (this.doHmma00554999AuthFlg) {
			return "../../../img/hmma025/btn_rfm_how01_off.png";
		}
		return "../../../img/hmma025/btn_rfm_how01_disabled.png";
	}

	/**
	 * DM用宛名作成
	 *
	 * @author shimajiri;2010/12/23
	 * @return
	 */
	public String getdmAtenaSrc() {

		if (this.doHmma00851999AuthFlg) {
			return "../../../img/hmma025/btn_rfm_how02_off.png";
		}
		return "../../../img/hmma025/btn_rfm_how02_disabled.png";
	}

	/**
	 * アンケート
	 *
	 * @author shimajiri;2010/12/23
	 * @return
	 */
	public String getquestionsSrc() {

		if (this.doHmma013100999AuthFlg) {
			return "../../../img/hmma025/btn_rfm_how03_off.png";
		}
		return "../../../img/hmma025/btn_rfm_how03_disabled.png";
	}

}
