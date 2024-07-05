/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.KoAtoneceTmpIndividualDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MemberRankDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 顧客の一括操作
 * @author matuda
 *
 */
public class Hmma01707Page extends Hmma017Page{

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmma01707Page.class);

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 顧客名検索KyaName
	 */
	public final int SEARCH_KYA_NAME = 1;
	/**
	 * 複数条件検索Multiple
	 */
	public final int SEARCH_MULTIPLE = 2;
	/**
	 * 基本検索名(全件)
	 */
	public final String SEARCH_NAME_ALL = "全件";
	/**
	 * 基本検索名(顧客名)
	 */
	public final String SEARCH_NAME_NAME = "あいまい";
	/**
	 * 当社担当区分（null:区分条件解除）
	 */
	public final String ROLE_KBN = null;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01707";

	/**
	 * 前画面ID 同一ページ
	 */
	private static final String PRE_PAGE_ID_01707 = "hmma01707";
	/**
	 * 前画面ID 「ユーザの登録・編集」ページ
	 */
	private static final String PRE_PAGE_ID_00100 = "hmma00100";

	/**
	 * 数値のNULL判断
	 * 画面のリストを必須にしたためNULL判断のための文字列
	 */
	private final String NUMBER_NULL = "999999999";

	/**
	 * 文字列のNULL判断
	 * 画面のリストを必須にしたためNULL判断のための文字列
	 */
	private final String STRING_NULL = "#'UH&'#JIHDYD&'Y";

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 検索条件項目（都道府県リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaAddCdCondItems;
	/**
	 * 検索条件項目（担当者リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaTantouCdCondItems;
	/**
	 * 検索条件項目（顧客グループリスト）
	 */
	@SubapplicationScope
	public List<FormListDto> kokyakuGroupCodeCondItems;
	/**
	 * 検索条件項目（顧客区分リスト　個人:1　企業:2　）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaKbnItems;
	/**
	 * 検索条件項目（顧客インポート履歴　）
	 */
	@SubapplicationScope
	public List<FormListDto> kirSearchKeyCondItems;
	/**
	 * 検索条件項目（月リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> birthdayMMCondItems;
	/**
	 * 検索条件項目（売上店舗リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schSalesTantouCdItems;
	/**
	 * 検索条件項目（売上担当者リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schOfficeCdItems;
	/**
	 * 検索条件項目（来店動機リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaDoukiCdCondItems;

	/**
	 * 検索条件項目（コースチケット有効期限切れリスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schCourseTicketsLimitItems;

	/**
	 * 検索条件項目（コースチケット残枚数リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schCourseTicketsRemnantCountItems;

	/**
	 * 検索条件項目（コースチケット有効期限切れリスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schChargeTicketsLimitItems;

	/**
	 * 所属店舗リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schKokyakuOfficeCdItems;

	/**
	 * 所属店舗
	 */
	@SubapplicationScope
	public String schKokyakuOfficeCd;

	//------一括設定START-------
	/**
	 * 設定顧客グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> kokyakuGroupCodeItems;
	/**
	 * 設定顧客グループコード
	 */
	@SubapplicationScope
	@Required(target="doSetting")
	public Integer kokyakuGroupCode;
	/**
	 * 設定担当者リスト
	 */
	@SubapplicationScope
	public List<FormListDto> kyaTantouCdItems;
	/**
	 * 設定担当者コード
	 */
	@SubapplicationScope
	@Required(target="doSetting")
	public String kyaTantouCd;

	/**
	 * メルマガ/ステップメール配信の対象者とする
	 */
	@SubapplicationScope
	public String kyaMgFlg;

	/**
	 * アフターフォローメール配信の対象者とする
	 */
	@SubapplicationScope
	public String kyaAfmailFlg;

	/**
	 * ニュースレター配信の対象者とする
	 */
	@SubapplicationScope
	public String kyaNlmailFlg;

	/**
	 * アンケート通知の対象者とする
	 */
	@SubapplicationScope
	public String kyaEnqFlg;

	/**
	 * [顧客グループ]を設定
	 */
	@SubapplicationScope
	public boolean setKokyakuGroupCodeFlg;

	/**
	 * [メルマガ/ステップメール配信の対象者とする]を設定
	 */
	@SubapplicationScope
	public boolean setKyaMgFlg;

	/**
	 * [アフターフォローメール配信の対象者とする]を設定
	 */
	@SubapplicationScope
	public boolean setKyaAfmailFlg;

	/**
	 * [ニュースレター配信の対象者とする]を設定
	 */
	@SubapplicationScope
	public boolean setKyaNlmailFlg;

	/**
	 * [アンケート通知の対象者とする]を設定
	 */
	@SubapplicationScope
	public boolean setKyaEnqFlg;

	/**
	 * [担当者]を設定
	 */
	@SubapplicationScope
	public boolean setKyaTantouCdFlg;

	/**
	 * [所属店舗]を設定
	 */
	@SubapplicationScope
	public boolean setKokyakuOfficeItemsFlg;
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
	 * 所属店舗リスト内の店舗が１件の場合は true
	 */
	@PageScope
	public Boolean singleOffice;

	/**
	 * 所属店舗名（ラベル表示用）
	 */
	@PageScope
	public String schOfficeName;

	/**
	 * [会員ランク]を設定
	 */
	@SubapplicationScope
	public boolean setMemberRankFlg;
	/**
	 * 会員ランクリスト
	 */
	@SubapplicationScope
	public List<FormListDto> memberRankCdItems;
	/**
	 * 会員ランクコード
	 */
	@SubapplicationScope
	@Required(target="doSetting")
	public Integer memberRankCd;
	/**
	 * 会員有効期間（開始）
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSetting")
	public Timestamp rankLimitStartDate;
	/**
	 * 会員有効期間（終了）
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSetting")
	public Timestamp rankLimitEndDate;


	//------一括設定END-------

	/**
	 * 宛先不明メールアドレスのみ（検索キー）
	 */
	@SubapplicationScope
	public boolean unKnownMailAdd;

	/**
	 * 検索条件項目（会員ランクリスト）
	 */
	@PageScope
	public List<FormListDto> schMemberRankCdItems;
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 顧客一覧のIndex
	 */
	public int kokyakuIndex;
	/**
	 * 顧客名null排除（表示用）
	 */
	@PageScope
	public String kyaNameDsp;
	/**
	 * 一覧表示項目（住所）
	 */
	@PageScope
	public String kyaCutAddressDsp2;
	/**
	 * 一覧表示項目（メールアドレス）
	 */
	@PageScope
	public String kyaCutMailAddressDsp;
	/**
	 * 一覧表示項目（メール区分）
	 */
	@PageScope
	public String makKbnDsp;
	/**
	 * 一覧表示項目(メルマガ/ステップメール読者フラグ)
	 */
	@PageScope
	public boolean mgFlg;
	/**
	 * 一覧表示項目(アフターフォローメール読者フラグ)
	 */
	@PageScope
	public boolean afmailFlg;
	/**
	 * 一覧表示項目(ニュースレター読者フラグ)
	 */
	@PageScope
	public boolean nlmailFlg;
	/**
	 * 一覧表示項目(アンケート通知フラグ)
	 */
	@PageScope
	public boolean enqFlg;
	/**
	 * 一覧表示項目(当社担当名)
	 */
	@PageScope
	public String kyaCutHaUserNameDsp;
	/**
	 * 一覧表示項目(公開会員番号)
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * 一覧表示項目(会員ランク名)
	 */
	@PageScope
	public String memberRankName;

	/**
	 * 一覧表示項目(所属店舗)
	 */
	@PageScope
	public String kokyakuOfficeStr;

	/**
	 * 来店動機
	 */
	@PageScope
	public String kyaDouki;

	/**
	 * 一覧表示項目(来店動機)
	 */
	@PageScope
	public String kyaDoukiDisp;

	/**
	 * 一覧表示項目(累計売上高)
	 */
	@PageScope
	public Integer total;

	/**
	 * 一覧表示項目(累計来店回数)
	 */
	@PageScope
	public Integer kviVisitCount;

	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 一括登録選択フラグ
	 */
	@PageScope
	public boolean selectFlg;
	/**
	 * 一括登録選択フラグ
	 */
	@PageScope
	public String kyaPostNo;
	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit01707Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01707Index;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * 一覧項目（顧客コード）
	 */
	@SubapplicationScope
	public Integer kokyakuCd;
	/**
	 * LlitBox戻りページ項目維持DTO
	 */
	@SubapplicationScope
	public PageBackUpDto pageBackUpDto;
	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01707;
	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01707;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01707;
	/**
	 * メッセージＩＤ(一括登録メッセージ用)
	 */
	@SubapplicationScope
	public String infoId;
	/**
	 * 一括登録メッセージリスト(一括登録メッセージ用)
	 */
	@SubapplicationScope
	public List<Object> olist;

	/*----------------------------------------------*/
	/* 検索条件保持項目								*/
	/*----------------------------------------------*/
	/**
	 * 保持している検索条件項目（検索顧客名）
	 */
	@SubapplicationScope
	public String kyaNameSearchedCondition;

	/**
	 * 保持している検索条件項目（検索住所）
	 */
	@SubapplicationScope
	public String kyaAddressSearchedCondition;

	/**
	 * 保持している検索条件項目（検索メールアドレス）
	 */
	@SubapplicationScope
	public String kyaMailAddressSearchedCondition;

	/**
	 * 保持している検索条件項目（都道府県コード）
	 */
	@SubapplicationScope
	public String kyaAddCdSearchedCondition;

	/**
	 * 保持している検索条件項目（担当営業コード）
	 */
	@SubapplicationScope
	public String kyaTantouCdSearchedCondition;

	/**
	 * 保持している検索条件項目（顧客グループコード）
	 */
	@SubapplicationScope
	// public Integer kokyakuGroupCodeSearchedCondition;
	public Integer[] kokyakuGroupCodeSearchedCondition;

	/**
	 * 保持している検索条件項目（顧客区分）
	 */
	@SubapplicationScope
	public String kyaKbnSearchedCondition;

	/**
	 * 保持している検索条件項目（顧客インポート履歴）
	 */
	@SubapplicationScope
	public String kirSearchKeySearchedCondition;

	/**
	 * 保持している検索条件項目（月リスト）
	 */
	@SubapplicationScope
	public String birthdayMMCondCondition;

	/**
	 * 保持している検索条件項目（宛先不明メールアドレスのみ）
	 */
	@SubapplicationScope
	public boolean unKnownMailAddSearchedCondition;

	/**
	 * 保持している検索条件項目（新規客）
	 */
	@SubapplicationScope
	public boolean newVisiterFlgCondition;

	/**
	 * 保持している検索条件項目（検索開始年月日）
	 */
	@SubapplicationScope
	public String schSalesTermStaCondition;

	/**
	 * 保持している検索条件項目（検索終了年月日）
	 */
	@SubapplicationScope
	public String schSalesTermEndCondition;

	/**
	 * 保持している検索条件項目（売上合計 開始）
	 */
	@SubapplicationScope
	public Integer schSalesTotalStaCondition;

	/**
	 * 保持している検索条件項目（売上合計 終了）
	 */
	@SubapplicationScope
	public Integer schSalesTotalEndCondition;

	/**
	 * 保持している検索条件項目（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsIdCondition;

	/**
	 * 保持している検索条件項目（最終来店日 開始）
	 */
	@SubapplicationScope
	public String schKyaLastPurchaseDateFromCondition;

	/**
	 * 保持している検索条件項目（最終来店日 終了）
	 */
	@SubapplicationScope
	public String schKyaLastPurchaseDateToCondition;

	/**
	 * 保持している検索条件項目（売上担当者）
	 */
	@SubapplicationScope
	public String schSalesTantouCdCondition;

	/**
	 * 保持している検索条件項目（売上店舗）
	 */
	@SubapplicationScope
	public String schOfficeCdCondition;

	/**
	 * 保持している検索条件項目（会員番号）
	 */
	@SubapplicationScope
	public String schKyaKaiinNoSearchedCondition;

	/**
	 * 保持している検索条件項目（来店動機）
	 */
	@SubapplicationScope
	public String kyaDoukiSearchedCondition;

	/**
	 * 保持している検索条件項目（所属店舗）
	 */
	@SubapplicationScope
	public String schKokyakuOfficeCdCondition;

	/**
	 * 保持している検索条件項目（コースチケット複数検索）
	 */
	@SubapplicationScope
	public boolean schCourseTicketsMultiFlgCondition;

	/**
	 * 保持している検索条件項目（コースチケット有効期限切れ）
	 */
	@SubapplicationScope
	public String schCourseTicketsLimitCondition;

	/**
	 * 保持している検索条件項目（コースチケット残枚数）
	 */
	@SubapplicationScope
	public String schCourseTicketsRemnantCountCondition;

	/**
	 * 保持している検索条件項目（チャージチケット複数検索）
	 */
	@SubapplicationScope
	public boolean schChargeTicketsMultiFlgCondition;

	/**
	 * 保持している検索条件項目（チャージチケット有効期限切れ）
	 */
	@SubapplicationScope
	public String schChargeTicketsLimitCondition;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class<?> windowRetPage;

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

	/**
	 * 更新対象の顧客CD、AJAXで使用
	 */
	@SubapplicationScope
	public Integer selectedKokyakuCd;

	/**
	 * 選択されたかどうか、AJAXで使用
	 */
	@PageScope
	public boolean blnTarget;

	/**
	 * すべて選択
	 */
	@PageScope
	public boolean allchk;

	@PageScope
	public boolean afterAllChkProc;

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

	/**
	 * 選択した会員ランクの有効期間有無
	 */
	@PageScope
	public boolean selectMemberRankLimitFlg;
	/*----------------------------------------------*/
	/* 選択商品情報項目								*/
	/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;

	/**
	 * 公開商品コード
	 */
	@PageScope
	public String gdsPublicGoodsCd;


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

	/**
	 * 所属店舗顧客検索フラグ
	 */
	@PageScope
	public boolean kokyakuOfficeSearchFlag;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01707;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01707;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01707;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01707;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01707;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01707Logic hmma01707Logic;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		//権限設定
		this.setAuthority();

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {
        	//検索条件
        	this.schMemberRankCdItems = this.hmma01707Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());
        	this.schMemberRankCdItems.add(new FormListDto("会員ランク未設定", HmConst.MEMBER_RANK_UNSET_CODE));

        	//設定項目
        	this.memberRankCdItems = this.schMemberRankCdItems;

			//選択した会員ランクの有効期間有無
        	if (this.memberRankCdItems != null && this.memberRankCdItems.size() > 0) {
        		this.memberRankCd = Integer.valueOf(memberRankCdItems.get(0).getValue());
        		this.doChangeMemberRank();
        	}
        }

//			//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma01707Page.class;
		//検索条件の取得
		//１ページのデータ件数リストの設定
		this.pageLimit01707Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		//都道府県リストを取得
		this.kyaAddCdCondItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//顧客区分リストを取得
		this.kyaKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYAKU_KBN);
		//担当者リストの取得
		this.kyaTantouCdCondItems = this.hmma01707Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		//顧客グループリストの取得
		this.kokyakuGroupCodeCondItems =
			this.hmma01707Logic.getKokyakuGroupList(this.hansokuUserDto.getCompanyCd());
		//顧客インポート履歴リストの取得
		this.kirSearchKeyCondItems = this.hmma01707Logic.getKyaImportRirekiList(this.hansokuUserDto.getCompanyCd());
		// 月リスト取得
    	this.birthdayMMCondItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
    	// 売上担当者リストの取得
		this.schSalesTantouCdItems = this.hmma01707Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		// 来店動機リストの取得
		this.kyaDoukiCdCondItems = this.hmCommonLogic.getFormList(this.hansokuUserDto.getCompanyCd(), HmConst.HCD_RAITEN_CD);

		List<FormListDto> officeList = this.hmma01707Logic.getOfficeList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.isLimitedDisplayKokyaku1());
		// 所属店舗リストの取得
		this.schKokyakuOfficeCdItems = new ArrayList<FormListDto>(officeList);
		// 売上店舗リストの取得
		this.schOfficeCdItems = new ArrayList<FormListDto>(officeList);
		// 店舗リストに含まれている店舗が１件かどうかを確認
		this.singleOffice = (officeList.size() == 1);
		// 店舗リストに含まれている店舗が１件の場合、店舗名のラベルと店舗コードを取得
		if (this.singleOffice) this.schOfficeName = officeList.get(0).getLabel();

		// ログインユーザーの所属店舗グループが単独かどうかを確認
		TenpoGroupDto dto = this.hmma01707Logic.getUserTenpoGroup(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		this.affiliationNotAllOffice = (dto != null && !"0".equals(dto.getTenpoGroupKbn()));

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

		//設定用顧客グループリストセット
		this.kokyakuGroupCodeItems = this.hmma01707Logic.getKokyakuGroupList(this.hansokuUserDto.getCompanyCd());
		FormListDto kGrpCdDto = new FormListDto("なし", this.NUMBER_NULL);
		if (this.kokyakuGroupCodeItems == null) {
			this.kokyakuGroupCodeItems = new ArrayList<FormListDto>();
		}
		this.kokyakuGroupCodeItems.add(0, kGrpCdDto);
		//設定担当者リストセット
		this.kyaTantouCdItems = this.hmma01707Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		FormListDto kTanDto = new FormListDto("なし", this.STRING_NULL);
		if (this.kyaTantouCdItems == null) {
			this.kyaTantouCdItems = new ArrayList<FormListDto>();
		}
		this.kyaTantouCdItems.add(0, kTanDto);

		//システム利用会社TBL 検索キー初期化
		if( null == this.skey)this.skey = new KokyakuSKey();

		//初期検索
		if(GrStr.isBlank(this.sortType01707)){
			//デフォルトソート登録日付の昇順
			this.sortType01707= HmConst.SORT_REGDATE_ASC;
			//基本検索項目(全件)
			this.kihonSerchName = this.SEARCH_NAME_ALL;
			//複数条件による検索ボタン処理
			//this.doSerchByMultiple();
		}else{
			//this.sortSearchType(false);
		}

		//一括設定内容の初期化
		this.kyaMgFlg = "1";
		this.kyaAfmailFlg = "1";
		this.kyaNlmailFlg = "1";
		this.kyaEnqFlg = "1";
		this.setKokyakuGroupCodeFlg = false;
		this.setKyaMgFlg = false;
		this.setKyaAfmailFlg = false;
		this.setKyaNlmailFlg = false;
		this.setKyaEnqFlg = false;
		this.setKyaTantouCdFlg = false;
		this.setKokyakuOfficeItemsFlg = false;

		//前画面が「ユーザの登録・編集」ページ である場合の検索条件
		if (this.previousViewId.indexOf(PRE_PAGE_ID_00100) > 0) {
			this.kyaMgFlg = "2";
			this.kyaAfmailFlg = "2";
			this.kyaNlmailFlg = "2";
			this.kyaEnqFlg = "2";
			this.setKokyakuGroupCodeFlg = false;
			this.setKyaMgFlg = false;
			this.setKyaAfmailFlg = false;
			this.setKyaNlmailFlg = false;
			this.setKyaEnqFlg = false;
			this.setKyaTantouCdFlg = true;
			this.setKokyakuOfficeItemsFlg = false;
		}

		//一括データインフォ
		if( !GrStr.isBlank(this.infoId) ){
			//メッセージ表示
			FacesMessageUtil.addInfoMessage( this.infoId , this.olist.toArray());
			//メッセージ解除
			this.infoId = null;
			this.olist = new ArrayList<Object>();
		}

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01707Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		if (request.getRequestedSessionId() != null) {
			this.hmma01707Logic.initKokyakuAtonece(request.getRequestedSessionId());
		}

		if (this.isLimitedDisplayKokyaku1()) {
			// 限定検索設定が有効の場合は、ログインユーザーが所属している店舗のみ検索する
			this.kokyakuOfficeItems = this.officeDao.selectByUserId2(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
		} else {
			// 限定検索設定が無効の場合は、自社内の全店舗を検索する
			this.kokyakuOfficeItems = this.officeDao.selectByCoCd(this.getHansokuUserDto().getCompanyCd());
		}

		this.afterAllChkProc = false;

		//前画面が「ユーザの登録・編集」ページ である場合は検索を行う
		if (this.previousViewId.indexOf(PRE_PAGE_ID_00100) > 0) {
			this.doSerchByMultiple();	//検索
		}

		// 選択商品情報取得
        this.getGoodsInfo();

        //所属店舗検索フラグ取得
        this.kokyakuOfficeSearchFlag = this.hmma01707Logic.isKokyakuOfficeSearchFlag(this.getHansokuUserDto().getCompanyCd());

		//詳細画面・編集画面以外から戻ってきた場合、「他店舗の顧客を一覧」ボタンを非表示
		if(this.kokyakuItems == null){
			this.otherOfficeSearchFlag = false;
		}

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

        return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		FacesMessageUtil.getAllMessages();

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		// 検索実行前の場合
		if (this.kokyakuItems == null) {
			return null;
		}
		// 前画面が同一ページ、「ユーザの登録・編集」ページの場合、ページ遷移したとみなす
		if((this.previousViewId.indexOf(PRE_PAGE_ID_01707) > 0) || (this.previousViewId.indexOf(PRE_PAGE_ID_00100) > 0)) {
			// テンポラリテーブル取得
			List<KoAtoneceTmpIndividualDto> kTmpList = this.hmma01707Logic.kTmpSelectBySessionId(request.getRequestedSessionId());
			// テンポラリに存在していれば選択チェック
			for(KokyakuDto kyaDto : (List<KokyakuDto>) this.kokyakuItems){
				for(KoAtoneceTmpIndividualDto kTmpDto : (List<KoAtoneceTmpIndividualDto>) kTmpList){
					if (kyaDto.getKokyakuCd().equals(kTmpDto.getKokyakuCd())) {
						kyaDto.setSelectFlg(true);
					}
				}
			}
		}

		//パラメータの復元
		loadSearchSetting();

		return null;
	}

//		/**
//		 * 詳細検索条件の表示
//		 * @return
//		 */
//		public void doOpenSearch() {
//
//    		this.searchOpendFlg = this.searchOpendFlg == true ? false : true;
//
//    		// 検索ボックスが閉じている場合は検索条件を初期化して再検索。
//    		if(this.searchOpendFlg ) {
//        		this.schKyaKaiinNo = null;
//        		this.schKyaTel1 = null;
//        		this.schKyaTel2 = null;
//        		this.schKyaTel3 = null;
//        		this.schKyaBirthday = null;
//        		this.schKyaLastPurchaseDateFrom = null;
//        		this.schKyaLastPurchaseDateTo = null;
//        		this.schKyaFax1 = null;
//        		this.schKyaFax2 = null;
//        		this.schKyaFax3 = null;
//        		this.schKyaSyokugyoCd = null;
//        		this.schKyaGyosyuCd = null;
//        		this.schKyaPostNo1 = null;
//        		this.schKyaPostNo2 = null;
//        		this.schKyaBType = null;
//        		this.unKnownMailAdd	 = false;
//        		this.newVisiterFlg	 = false;
//        		this.schSalesTermSta = null;
//        		this.schSalesTermEnd = null;
//        		this.schSalesTotalSta = null;
//        		this.schSalesTotalEnd = null;
//        		this.schGoodsId = null;
//        		this.schSalesTantouCd = null;
//        		this.schOfficeCd = null;
//    			this.schCourseTicketsMultiFlg = true;
//    			this.schCourseTicketsLimit = null;
//    			this.schCourseTicketsRemnantCount = null;
//    			this.schChargeTicketsMultiFlg = true;
//    			this.schChargeTicketsLimit = null;
//    			this.serchByKyaName( true );
//    		}
//		}


	/**
	 * 汎用検索条件入力項目（1行目）表示・非表示
	 * @return
	 */
	public String getSyousaiRow1Style() {

		if( false == this.searchOpendFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 汎用検索条件入力項目（2行目）表示・非表示
	 * @return
	 */
	public String getSyousaiRow2Style() {

		if( false == this.searchOpendFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}
	/**
	 * 汎用検索条件入力項目（3行目）表示・非表示
	 * @return
	 */
	public String getSyousaiRow3Style() {

		if( false == this.searchOpendFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}
	/**
	 * 汎用検索条件入力項目（4行目）表示・非表示
	 * @return
	 */
	public String getSyousaiRow4Style() {

		if( false == this.searchOpendFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}
	/**
	 * 汎用検索条件入力項目（5行目）表示・非表示
	 * @return
	 */
	public String getSyousaiRow5Style() {

		if( false == this.searchOpendFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 顧客名検索ボタン処理
	 */
	public Class<?> doSerchByKyaName() {
		// データ検索
		this.serchByKyaName( true );

		//検索後は顧客を全て選択する
		for(KokyakuDto kyaDto : (List<KokyakuDto>) this.kokyakuItems){
			kyaDto.setSelectFlg(true);
		}

		return null;
	}

	/**
	 * 複数条件による検索ボタン処理
	 */
	public Class<?> doSerchByMultiple() {

		if( this.newVisiterFlg == true ) {
			if( GrStr.isBlank( this.schSalesTermSta ) == true || GrStr.isBlank( this.schSalesTermEnd ) == true ) {
				throw new SRuntimeException("Wapp1179");
			}
		}

		//検索条件を保管
		this.saveSearchSetting();

		//売上に関する絞込みの入力チェック
		validateSalesCondition();

		//検索タイプセット
		this.searchType = this.SEARCH_MULTIPLE;

		//他店舗顧客検索：非対象
		this.otherOfficeSearchFlag = false;
		//他店舗顧客検索フラグ取得
        boolean isAllOfficeSearchFlg = this.hmma01707Logic.getOtherOfficeSearchFlag(this.hansokuUserDto.getCompanyCd());
        if (isAllOfficeSearchFlg && this.schKokyakuOfficeCd != null) {
        	//他店舗顧客検索：対象
        	this.otherOfficeSearchFlag = true;
        }

//			// データ検索
//			this.kokyakuSerchByMultiple( true );

		//検索一覧取得
		this.serch(true);

		// pagerでページ移動した際にチェック状態を保持したくて
		// prerenderでテンポラリテーブルと一致しているものはチェックをつけるようにしたのでコメントアウト
//			//検索後は顧客を全て選択する
//			for(KokyakuDto kyaDto : (List<KokyakuDto>) this.kokyakuItems){
//				kyaDto.setSelectFlg(true);
//			}

		// 更新処理後の再取得でテンポラリテーブルを初期化したくないのでここで処理
		// 更新対象テーブルで同一sessionIdのものを削除
		this.hmma01707Logic.initKokyakuAtonece(request.getRequestedSessionId());
//			// 検索条件と同じ条件でselectInsert実行
//			this.hmma01707Logic.makeKoAtOnece(skey,
//					this.sortType01707,request.getRequestedSessionId(),this.hansokuUserDto.getHaUserId());
		this.allchk = false;
		this.afterAllChkProc = false;
		return null;
	}

	/**
	 * 複数条件による検索ボタン処理(他店舗全て)
	 */
	public Class<?> doSerchByOtherOffice() {

		if( this.newVisiterFlg == true ) {
			if( GrStr.isBlank( this.schSalesTermSta ) == true || GrStr.isBlank( this.schSalesTermEnd ) == true ) {
				throw new SRuntimeException("Wapp1179");
			}
		}

		//検索条件を保管
		this.saveSearchSetting();
		//検索タイプセット
		this.searchType = this.SEARCH_MULTIPLE;

		//所属店舗コード：縛りをなくす
		this.schKokyakuOfficeCd = null;
		//他店舗顧客検索：対象
		this.otherOfficeSearchFlag = false;

//			// データ検索
//			this.kokyakuSerchByMultiple( true );

		//検索一覧取得
		this.serch(true);

		// 更新処理後の再取得でテンポラリテーブルを初期化したくないのでここで処理
		// 更新対象テーブルで同一sessionIdのものを削除
		this.hmma01707Logic.initKokyakuAtonece(request.getRequestedSessionId());

		this.afterAllChkProc = false;
		return null;
	}

	/**
	 * 検索条件を保存
	 * @return
	 */
	public Class<?> saveSearchSetting() {
		// 顧客名
		this.kyaNameSearchedCondition = this.kyaNameCond;
		// メールアドレス
		this.kyaMailAddressSearchedCondition = this.kyaMailAddressCond;
		// 都道府県
		this.kyaAddCdSearchedCondition = this.kyaAddCdCond;
		// 住所
		this.kyaAddressSearchedCondition = this.kyaAddressCond;
		// 担当者コード
		this.kyaTantouCdSearchedCondition = this.kyaTantouCdCond;
		// 顧客グループコード
		this.kokyakuGroupCodeSearchedCondition = this.kokyakuGroupCodeCond;
		// 顧客区分
		this.kyaKbnSearchedCondition = this.kyaKbn;
		// 顧客インポート履歴
		this.kirSearchKeySearchedCondition = this.kirSearchKeyCond;
		// 誕生月
		this.birthdayMMCondCondition = this.birthdayMMCond;
		// 宛先不明メールアドレスのみ
		this.unKnownMailAddSearchedCondition = this.unKnownMailAdd;
		// 新規客
		this.newVisiterFlgCondition = this.newVisiterFlg;
		// 検索開始年月日
		this.schSalesTermStaCondition = this.schSalesTermSta;
		// 検索終了年月日
		this.schSalesTermEndCondition = this.schSalesTermEnd;
		// 合計金額 下限
		this.schSalesTotalStaCondition = this.schSalesTotalSta;
		// 合計金額 上限
		this.schSalesTotalEndCondition = this.schSalesTotalEnd;
		// 商品ID
		this.schGoodsIdCondition = this.schGoodsId;
		// 最終来店日 開始
		this.schKyaLastPurchaseDateFromCondition = this.schKyaLastPurchaseDateFrom;
		// 最終来店日 終了
		this.schKyaLastPurchaseDateToCondition = this.schKyaLastPurchaseDateTo;
		// 売上担当者
		this.schSalesTantouCdCondition = this.schSalesTantouCd;
		// 売上店舗
		this.schOfficeCdCondition = this.schOfficeCd;
		// 会員番号
		this.schKyaKaiinNoSearchedCondition = this.schKyaKaiinNo;
		// 来店動機
		this.kyaDoukiSearchedCondition = this.kyaDoukiCdCond;
		// 所属店舗
		this.schKokyakuOfficeCdCondition = this.schKokyakuOfficeCd;
		// コースチケット複数検索
		if( GrStr.isBlank(this.schCourseTicketsLimit) && GrStr.isBlank(this.schCourseTicketsRemnantCount) ) {
			this.schCourseTicketsMultiFlgCondition = true;
		} else {
			this.schCourseTicketsMultiFlgCondition = this.schCourseTicketsMultiFlg;
		}
	    // コースチケット有効期限切れ
	    this.schCourseTicketsLimitCondition = this.schCourseTicketsLimit;
	    // コースチケット残枚数
	    this.schCourseTicketsRemnantCountCondition = this.schCourseTicketsRemnantCount;
	    // チャージチケット複数検索
		if( GrStr.isBlank( this.schChargeTicketsLimit ) ) {
			this.schChargeTicketsMultiFlgCondition = true;
		} else {
			this.schChargeTicketsMultiFlgCondition = this.schChargeTicketsMultiFlg;
		}
	    // チャージチケット有効期限切れ
	    this.schChargeTicketsLimitCondition =  this.schChargeTicketsLimit;

		return null;
	}

	/**
	 * 検索条件を読み込み
	 * @return
	 */
	public Class<?> loadSearchSetting() {
		// 顧客名
		this.kyaNameCond = this.kyaNameSearchedCondition;
		// メールアドレス
		this.kyaMailAddressCond = this.kyaMailAddressSearchedCondition;
		// 住所
		this.kyaAddCdCond = this.kyaAddCdSearchedCondition;
		// 担当者コード
		this.kyaTantouCdCond = this.kyaTantouCdSearchedCondition;
		// 顧客グループコード
		this.kokyakuGroupCodeCond = this.kokyakuGroupCodeSearchedCondition;
		// 顧客区分
		this.kyaKbn = this.kyaKbnSearchedCondition;
		// 顧客インポート履歴
		this.kirSearchKeyCond = this.kirSearchKeySearchedCondition;
		// 誕生月
		this.birthdayMMCond = this.birthdayMMCondCondition;
		// 宛先不明メールアドレスのみ
		this.unKnownMailAdd = this.unKnownMailAddSearchedCondition;
		// 新規客
		this.newVisiterFlg = this.newVisiterFlgCondition;
		// 検索開始年月日
		this.schSalesTermSta = this.schSalesTermStaCondition;
		// 検索終了年月日
		this.schSalesTermEnd = this.schSalesTermEndCondition;
		// 合計金額 下限
		this.schSalesTotalSta = this.schSalesTotalStaCondition;
		// 合計金額 上限
		this.schSalesTotalEnd = this.schSalesTotalEndCondition;
		// 商品ID
		this.schGoodsId = this.schGoodsIdCondition;
		// 最終来店日 開始
		this.schKyaLastPurchaseDateFrom = this.schKyaLastPurchaseDateFromCondition;
		// 最終来店日 終了
		this.schKyaLastPurchaseDateTo = this.schKyaLastPurchaseDateToCondition;
		// 売上担当者
		this.schSalesTantouCd = this.schSalesTantouCdCondition;
		// 売上店舗
		this.schOfficeCd = this.schOfficeCdCondition;
		// 会員番号
		this.schKyaKaiinNo = this.schKyaKaiinNoSearchedCondition;
		// 来店動機
		this.kyaDoukiCdCond = this.kyaDoukiSearchedCondition;
		// コースチケット複数検索
		this.schCourseTicketsMultiFlg = this.schCourseTicketsMultiFlgCondition;
		// コースチケット有効期限切れ
		this.schCourseTicketsLimit = this.schCourseTicketsLimitCondition;
		// コースチケット残枚数
		this.schCourseTicketsRemnantCount = this.schCourseTicketsRemnantCountCondition;
		// チャージチケット複数検索
		this.schChargeTicketsMultiFlg = this.schChargeTicketsMultiFlgCondition;
		// チャージチケット有効期限切れ
		this.schChargeTicketsLimit = this.schChargeTicketsLimitCondition;

		return null;
	}

	/**
	 * チェックボックスクリック時のajax処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> ajaxAddKokyakuAtonece() throws Exception {
		// ajax更新メソッド
		if (request.getRequestedSessionId() != null) {
			this.hmma01707Logic.addAjaxKokyakuAtonece(this, request.getRequestedSessionId());
		}
		return null;
	}

	/**
	 * 適用ボタンの処理
	 *
	 * @return
	 */
	public Class<?> doSetting() throws Exception {


		//会員ランク機能が有効、かつランク有、ランクに有効期限有
		if (this.customizeMemberRankFlg && this.memberRankCd != null && this.selectMemberRankLimitFlg) {

			//有効期間 開始があって終了が無い
			if (this.rankLimitStartDate != null && this.rankLimitEndDate == null) {
				throw new SRuntimeException("Eapp117t");

			//開始が無くて、終了がある
			} else if (this.rankLimitStartDate == null && this.rankLimitEndDate != null) {

				throw new SRuntimeException("Eapp117s");

			//両方入力有
			} else if (this.rankLimitStartDate != null && this.rankLimitEndDate != null) {

				if (GrDate.compareToTimestamp(this.rankLimitStartDate, this.rankLimitEndDate) == 1) {
					throw new SRuntimeException("Eapp117u");
				}
			}
		}


		clog.info("適用ボタン押下 会社コード:" + this.hansokuUserDto.getCompanyCd());

		//顧客グループ、担当者を必須にしたため
		//NULLとして扱う文字が画面から選択されたら各変数をnullにする
		if (this.NUMBER_NULL.equals(this.kokyakuGroupCode.toString())) {
			this.kokyakuGroupCode = null;
		}
		if (this.STRING_NULL.equals(kyaTantouCd)) {
			this.kyaTantouCd = null;
		}
		//設定処理
//			List<KokyakuDto> selKokyakuList = this.hmma01707Logic.setting(this);
		this.hmma01707Logic.setting(this, request.getRequestedSessionId());

		this.sortSearchType(false);//ソートタイプが変更された場合は1ページ目表示

//			// テンポラリテーブル取得
//			List<KoAtoneceTmpIndividualDto> kTmpList = this.hmma01707Logic.kTmpSelectBySessionId(request.getRequestedSessionId());
//
//			// テンポラリに存在していれば選択チェック
//			for(KokyakuDto kyaDto : (List<KokyakuDto>) this.kokyakuItems){
//				for(KoAtoneceTmpIndividualDto kTmpDto : (List<KoAtoneceTmpIndividualDto>) kTmpList){
//					if (kyaDto.getKokyakuCd().equals(kTmpDto.getKokyakuCd())) {
//						kyaDto.setSelectFlg(true);
//					}
//				}
//			}

		// 保存した検索条件をもどす
		this.loadSearchSetting();
		this.afterAllChkProc = false;
		//再描画無し（チェックリスト維持）
		return null;
	}

	/**
	 * 検索キーセット(顧客名検索)
	 * @return
	 */
	private void serchByKyaName( final boolean initPageFlg ){

		//検索タイプセット
		this.searchType = this.SEARCH_KYA_NAME;

		//基本検索項目
		if(GrStr.isBlank(this.kyaNameCond)
				&& GrStr.isBlank(this.kyaMailAddressCond)
				&& GrStr.isBlank(this.kyaAddressCond) ){
			//顧客名nullの場合に全件検索セット
			this.kihonSerchName = this.SEARCH_NAME_ALL;;
		}else{
			//顧客名検索セット
			this.kihonSerchName = this.SEARCH_NAME_NAME;
		}
		//頭文字検索解除
		this.kashiraMoji = null;
		//複数条件検索（絞込）解除
		this.hmma01707Logic.newSerchMultiple(this);

		//検索一覧取得
		this.serch(initPageFlg);
	}

//		/**
//		 * 検索キーセット(複数検索条件検索)
//		 * @return
//		 */
//		private void kokyakuSerchByMultiple( final boolean initPageFlg ){
///*
//			if( !this.SEARCH_NAME_NAME.equals(this.kihonSerchName) ){
//				//顧客名検索実行無く絞込した場合、顧客名検索解除
//				//this.kyaNameCond = null;
//				//this.kyaMailAddressCond = null;
//				//this.kyaAddressCond = null;
//				//詳細検索条件解除
//				this.skey = new KokyakuSKey();
//
//			}else{
//				//顧客名nullの場合に全件検索
////				if(GrStr.isBlank(this.kyaNameCond)
////						&& GrStr.isBlank(this.kyaMailAddressCond)
////						&& GrStr.isBlank(this.kyaAddressCond) )this.kihonSerchName = this.SEARCH_NAME_ALL;
//				if(GrStr.isBlank(this.kyaNameSearchedCondition)
//						&& GrStr.isBlank(this.kyaMailAddressSearchedCondition)
//						&& GrStr.isBlank(this.kyaAddressSearchedCondition) )this.kihonSerchName = this.SEARCH_NAME_ALL;
//			}
//*/
//			//検索一覧取得
//			this.serch(initPageFlg);
//		}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void serch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();


		//住所カットサイズの取得
		Integer addCutSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma01707.add.cutsize");
		//メールアドレスカットサイズの取得
		Integer mailCutSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma01707.mail.cutsize");
		//当社担当者名カットサイズの取得
		Integer huNameCutSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma01707.huName.cutsize");


		//顧客TBL 検索キー
		//ログイン者会社コードセット
		this.skey.setSchCompanyCd(this.hansokuUserDto.getCompanyCd());
		//顧客区分セット
		this.skey.setSchKyaKbn(this.kyaKbnSearchedCondition);
		//住所表示文字数
		this.skey.setCutAddressSize(addCutSize.intValue());
		//メールアドレス表示文字数
		this.skey.setCutMeilSize(mailCutSize.intValue());
		//当社担当者名表示文字文字数
		this.skey.setCutHuNameSize(huNameCutSize.intValue());
		//顧客名セット
		String kyaName = this.kyaNameSearchedCondition;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}
		this.skey.setSchKyaName(kyaName);
		//メールアドレスセット
		this.skey.setSchKyaMailAddress(this.kyaMailAddressSearchedCondition);
		//住所セット
		this.skey.setSchKyaAddress(this.kyaAddressSearchedCondition);
		//頭文字セット
		this.skey.setSchKyaKashira(this.kashiraMoji);
		//絞込条件（都道府県コード）セット
		this.skey.setSchKyaAddCd(this.kyaAddCdSearchedCondition);
		//絞込条件（担当者コード）セット
		this.skey.setSchKyaTantouCd(this.kyaTantouCdSearchedCondition);
		//絞込条件（顧客グループコード）セット
		// this.skey.setSchKyaGrpCd(this.kokyakuGroupCodeSearchedCondition);
		// 2018/5/29 複数化 5/30 変更
		this.skey.setSchKyaGrpCd(null);
		if(this.kokyakuGroupCodeSearchedCondition == null || this.kokyakuGroupCodeSearchedCondition.length == 0){
			this.skey.setSchKyaGrpCdMultiple(null);
		} else {
			this.skey.setSchKyaGrpCdMultiple(this.kokyakuGroupCodeSearchedCondition);
		}
		//絞込条件（顧客インポート履歴コード）セット
		this.skey.setSchKirSearchKey(this.kirSearchKeySearchedCondition);
		//絞込条件（誕生月ド）セット
		this.skey.setSchBirthdayMM(this.birthdayMMCondCondition);
		//絞込条件（読者コード）セット
		this.skey.setMgNoSearchKey(null);
		//絞込条件（来店動機）
		this.skey.setSchKyaDouki(this.kyaDoukiSearchedCondition);
		//絞込条件（所属店舗）
		if (this.schKokyakuOfficeCd != null) {
			this.skey.setSchKokyakuOfficeCd(Integer.valueOf(this.schKokyakuOfficeCdCondition));
		} else {
			this.skey.setSchKokyakuOfficeCd(null);
		}
		this.skey.setUnKnownMailAdd(this.unKnownMailAddSearchedCondition);
		this.skey.setNewVisiterFlg(this.newVisiterFlgCondition);
		this.skey.setSchSalesTermSta(this.schSalesTermStaCondition);
		this.skey.setSchSalesTermEnd(this.schSalesTermEndCondition);
		this.skey.setSchSalesTotalSta(this.schSalesTotalStaCondition);
		this.skey.setSchSalesTotalEnd(this.schSalesTotalEndCondition);
		this.skey.setSchGoodsId(this.schGoodsIdCondition);
		this.skey.setSchKyaLastPurchaseDateFrom(this.schKyaLastPurchaseDateFromCondition);
		this.skey.setSchKyaLastPurchaseDateTo(this.schKyaLastPurchaseDateToCondition);
		this.skey.setSchSalesTantouCd(this.schSalesTantouCdCondition);
		this.skey.setSchOfficeCd(this.schOfficeCdCondition);

		//絞込条件（読者コード）セット
		this.skey.setSchKyaKaiinNo(this.schKyaKaiinNoSearchedCondition);


		// コースチケット検索
		if( GrStr.isBlank(this.schCourseTicketsLimitCondition) && GrStr.isBlank(this.schCourseTicketsRemnantCountCondition) ) {
			this.skey.setSchCourseTicketsFlg(false);
		} else {
			this.skey.setSchCourseTicketsFlg(true);
		}
		this.skey.setSchCourseTicketsMultiFlg(this.schCourseTicketsMultiFlgCondition);
		if( !GrStr.isBlank( this.schCourseTicketsLimitCondition ) ) {
			this.skey.setSchCourseTicketsLimit(Integer.valueOf(this.schCourseTicketsLimitCondition) );
		} else {
			this.skey.setSchCourseTicketsLimit(null);
		}
		if( !GrStr.isBlank( this.schCourseTicketsRemnantCountCondition ) ) {
			this.skey.setSchCourseTicketsRemnantCount(Integer.valueOf(this.schCourseTicketsRemnantCountCondition) );
		} else {
			this.skey.setSchCourseTicketsRemnantCount(null);
		}

		// チャージチケット検索
		if( GrStr.isBlank( this.schChargeTicketsLimitCondition ) ) {
			this.skey.setSchChargeTicketsFlg(false);
		} else {
			this.skey.setSchChargeTicketsFlg(true);
		}
		this.skey.setSchChargeTicketsMultiFlg(this.schChargeTicketsMultiFlgCondition);
		if(!GrStr.isBlank( this.schChargeTicketsLimitCondition ) ) {
			this.skey.setSchChargeTicketsLimit( Integer.valueOf(this.schChargeTicketsLimitCondition) );
		} else {
			this.skey.setSchChargeTicketsLimit(null);
		}

		// 限定検索設定
		// Ｃパラメータで限定検索設定されており、かつ単独店舗ユーザーの場合に限定検索を行う
		this.skey.setLimitedDisplayKokyaku1(this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice);

		// 販促ユーザーＩＤ
		this.skey.setHansokuUserId(this.hansokuUserDto.getHaUserId());

		//会員ランク
		if (this.customizeMemberRankFlg) {
			this.skey.setMemberRankEnableFlg(true);

			this.skey.setMemberRankCd(null);
			this.skey.setMemberRankUnsetFlg(false);
			this.skey.setMemberRankNoticeFlg(false);
			this.skey.setMemberRankLimitOverDay(null);

			//会員ランク名
			if (this.schMemberRankCd != null) {
				//会員ランク未設定
				if (HmConst.MEMBER_RANK_UNSET_CODE.equals(this.schMemberRankCd.toString())) {

					this.skey.setMemberRankCd(null);
					this.skey.setMemberRankUnsetFlg(true);
				} else {
					this.skey.setMemberRankCd(this.schMemberRankCd);
					this.skey.setMemberRankUnsetFlg(false);
				}
			}

			//会員ランク 期限切れ間近
			if (this.schMemberRankLimitFlg) {

				//会員ランクごとに設定した日付で絞込み
				if ("1".equals(this.schMemberRankLimitNoticeKbn)) {

					this.skey.setMemberRankNoticeFlg(true);
					this.skey.setMemberRankLimitOverDay(null);

				//日後に期限切れ
				} else if ("2".equals(this.schMemberRankLimitNoticeKbn)) {

					if (this.schMemberRankLimitOverDay == null) {
						throw new SRuntimeException("Eapp117v");
					}

					this.skey.setMemberRankNoticeFlg(false);
					this.skey.setMemberRankLimitOverDay(this.schMemberRankLimitOverDay);
				}
			}

		} else {
			this.skey.setMemberRankEnableFlg(false);
		}

		// 全件数取得
		this.allDataCnt =
			this.hmma01707Logic.cntBySkey(skey);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//2010-05-31 ikemoto 選択した顧客をすべて更新対象とするためページ遷移をやめて、全件表示にする
		// 顧客一覧の取得（ページ単位）
		this.kokyakuItems =
			this.hmma01707Logic.selectBySkey(
					skey,
					this.sortType01707,
					this.dispCntFrom-1,
					this.dispCntTo-this.dispCntFrom+1);

		this.hmma01707Logic.setKokyakuOfficeStr(this.hansokuUserDto.getCompanyCd(), this.kokyakuItems);

//			// 顧客一覧の取得（全件）
//			this.kokyakuItems =
//				this.hmma01707Logic.selectBySkey(
//						skey,
//						this.sortType01707,
//						0,
//						9999999);

		//検索結果にないレコードを顧客一括設定リストの一時テーブルから削除
		this.hmma01707Logic.deleteUnmatchKokyakuCd(request.getRequestedSessionId(), skey);

		//ページ維持項目セット
		this.pageBackUp();
	}

	/**
	 * ページ維持項目セット
	 */
	public void pageBackUp(){

		//ページ維持項目ＤＴＯnull対策
		if( null == this.pageBackUpDto )this.pageBackUpDto = new PageBackUpDto();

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
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01707 == null ? 0 : this.page01707;
		this.clkPrevFlg = this.clkPrevFlg01707 == null ? false : this.clkPrevFlg01707;
		this.clkNextFlg = this.clkNextFlg01707 == null ? false : this.clkNextFlg01707;
		this.clkLastFlg = this.clkLastFlg01707 == null ? false : this.clkLastFlg01707;
		this.lastPageNum = this.lastPageNum01707 == null ? 0 : this.lastPageNum01707;

		this.page01707 = null;
		this.clkPrevFlg01707 = null;
		this.clkNextFlg01707 = null;
		this.clkLastFlg01707 = null;
		this.lastPageNum01707 = null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01707Form:pageLimit01707Items:" + this.pageLimit01707Index + ":doSelectPageLimit');";
	}

	/**
	 * すべて選択クリック時
	 * @return
	 */
	public Class<?> doItemsAllCheck() {
		this.serch(false);
		if (allchk == true) {
			// 検索条件に一致するもの全てをチェック済みにしたいため、再取得
			// 更新処理後の再取得でテンポラリテーブルを初期化したくないのでここで処理
			// 更新対象テーブルで同一sessionIdのものを削除
			this.hmma01707Logic.initKokyakuAtonece(request.getRequestedSessionId());
			// 検索条件と同じ条件でselectInsert実行
			this.hmma01707Logic.makeKoAtOnece(skey,
					this.sortType01707,request.getRequestedSessionId(),this.hansokuUserDto.getHaUserId());

			// テンポラリテーブル取得
			List<KoAtoneceTmpIndividualDto> kTmpList = this.hmma01707Logic.kTmpSelectBySessionId(request.getRequestedSessionId());

			// テンポラリに存在していれば選択チェック
			for(KokyakuDto kyaDto : (List<KokyakuDto>) this.kokyakuItems){
				for(KoAtoneceTmpIndividualDto kTmpDto : (List<KoAtoneceTmpIndividualDto>) kTmpList){
					if (kyaDto.getKokyakuCd().equals(kTmpDto.getKokyakuCd())) {
						kyaDto.setSelectFlg(allchk);
					}
				}
			}
		} else {
			// 検索条件に一致するもの全てのチェックを外したいため、セッションIDでテンポラリ削除
			this.hmma01707Logic.initKokyakuAtonece(request.getRequestedSessionId());
			// すべて選択解除
			for(KokyakuDto kyaDto : (List<KokyakuDto>) this.kokyakuItems){
				kyaDto.setSelectFlg(allchk);
			}
		}

		this.afterAllChkProc = true;
		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		this.serch(false);
		return null;
//			return Hmma01707Page.class;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01707Items.get( this.pageLimit01707Index );

		this.pageLimit01707 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01707Items.get( this.pageLimit01707Index );

		if( null == this.pageLimit01707 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01707 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 商品選択ボタン押下
	 * @return
	 */
	public Class<Hmma01700Page> doSelectGoods() {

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
			GoodsDto goodsDto = this.hmma01707Logic.getGoods( this.getHansokuUserDto().getCompanyCd(), this.schGoodsId );
			if( goodsDto != null ) {
				this.gdsGoodsId = goodsDto.getGdsGoodsId();
				this.gdsPublicGoodsCd = goodsDto.getGdsPublicGoodsCd();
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
		this.schGoodsIdCondition = this.schGoodsId;
	}

	/**
	 * 登録日付リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getRegDateLinkOnclick(){

		String ret = null;

		//顧客情報取得
		KokyakuDto kyaDto = this.kokyakuItems.get(this.kokyakuIndex);
		if(HmConst.KYA_KBN_KOJIN.equals(kyaDto.getKyaKbn())){
			//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KOKYAKUKJ + "(" + kyaDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}else{
			//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KIGYO + "(" + kyaDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}
		return ret;
	}

	/**
	 * 顧客区分アイコンのダイナミックプロパティ
	 * @return
	 */
	public String getkyaKbnImgSrc(){

		String ret = null;

		//顧客情報取得
		KokyakuDto kyaDto = this.kokyakuItems.get(this.kokyakuIndex);
		if(HmConst.KYA_KBN_KOJIN.equals(kyaDto.getKyaKbn())){
			//個人
			ret = "../../../img/hmma/icon/personal.gif";
		}else{
			//法人
			ret = "../../../img/hmma/icon/bill.gif";
		}
		return ret;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01707','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01707','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 登録日付ソートボタン処理
	 * @return
	 */
	public Class<?> doRegDateSort() throws Exception {

		// データ検索
		this.sortType01707 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType01707 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 登録日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 登録日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客名ソートボタン処理
	 * @return
	 */
	public Class<?> doKyaNameSort() throws Exception {

		// データ検索
		this.sortType01707 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType01707 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 顧客名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortAscStyle(){

		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortDescStyle(){

		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客住所ソートボタン処理
	 * @return
	 */
	public Class<?> doKyaAddressSort() throws Exception {

		//データ検索
		this.sortType01707 = true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType01707 ) ? HmConst.SORT_KYA_ADDRESS_DESC : HmConst.SORT_KYA_ADDRESS_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 顧客住所ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddressSortAscStyle(){

		return true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客住所ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddressSortDescStyle(){

		return true == HmConst.SORT_KYA_ADDRESS_DESC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 当社担当名ソートボタン処理
	 * @return
	 */
	public Class<?> doHaUserNameSort() throws Exception {

		//データ検索
		this.sortType01707 = true == HmConst.SORT_HA_USERNAME_ASC.equals( this.sortType01707 ) ? HmConst.SORT_HA_USERNAME_DESC : HmConst.SORT_HA_USERNAME_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 当社担当名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getHaUserNameSortAscStyle(){

		return true == HmConst.SORT_HA_USERNAME_ASC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 当社担当名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getHaUserNameSortDescStyle(){

		return true == HmConst.SORT_HA_USERNAME_DESC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 会員番号ソートボタン処理
	 * @return
	 */
	public Class<?> doKyakaiinNoSort() throws Exception {

		//データ検索
		this.sortType01707 = true == HmConst.SORT_KYA_KAIIN_NO_ASC.equals( this.sortType01707 ) ? HmConst.SORT_KYA_KAIIN_NO_DESC : HmConst.SORT_KYA_KAIIN_NO_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 会員番号ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyakaiinNoSortAscStyle(){

		return true == HmConst.SORT_KYA_KAIIN_NO_ASC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 会員番号ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyakaiinNoSortDescStyle(){

		return true == HmConst.SORT_KYA_KAIIN_NO_DESC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	/**
	 * 会員ランク順ソートボタン処理
	 * @return
	 */
	public Class<?> doMemberRankSort() throws Exception {

		//データ検索
		this.sortType01707 = true == HmConst.SORT_MEMBER_RANK_NUMBER_ASC.equals( this.sortType01707 ) ? HmConst.SORT_MEMBER_RANK_NUMBER_DESC : HmConst.SORT_MEMBER_RANK_NUMBER_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 会員ランク順ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getmemberRankSortAscStyle(){

		return true == HmConst.SORT_MEMBER_RANK_NUMBER_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 会員ランク順ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getmemberRankSortDescStyle(){

		return true == HmConst.SORT_MEMBER_RANK_NUMBER_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}


	/**
	 * Live Members 登録の有無 ソートボタン処理
	 * @return
	 */
	public Class<Hmma01707Page> doLiveMembersSort() throws Exception {

		//データ検索
		this.sortType01707 = true == HmConst.SORT_KYA_LIVE_MEMBERS_ASC.equals( this.sortType01707 ) ? HmConst.SORT_KYA_LIVE_MEMBERS_DESC : HmConst.SORT_KYA_LIVE_MEMBERS_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * Live Members 登録の有無 ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getLiveMembersSortAscStyle(){

		return true == HmConst.SORT_KYA_LIVE_MEMBERS_ASC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * Live Members 登録の有無 ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getLiveMembersSortDescStyle(){

		return true == HmConst.SORT_KYA_LIVE_MEMBERS_DESC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 累計売上高 ソートボタン処理
	 * @return
	 */
	public Class<Hmma01707Page> doTotalSort() throws Exception {

		//データ検索
		this.sortType01707 = true == HmConst.SORT_TOTAL_SALES_ASC.equals( this.sortType01707 ) ? HmConst.SORT_TOTAL_SALES_DESC : HmConst.SORT_TOTAL_SALES_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 累計売上高 ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTotalSortAscStyle(){

		return true == HmConst.SORT_TOTAL_SALES_ASC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 累計売上高 ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTotalSortDescStyle(){

		return true == HmConst.SORT_TOTAL_SALES_DESC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 累計来店回数 ソートボタン処理
	 * @return
	 */
	public Class<Hmma01707Page> doVisitCountSort() throws Exception {

		//データ検索
		this.sortType01707 = true == HmConst.SORT_VISIT_COUNT_ASC.equals( this.sortType01707 ) ? HmConst.SORT_VISIT_COUNT_DESC : HmConst.SORT_VISIT_COUNT_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 累計来店回数 ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getVisitCountSortAscStyle(){

		return true == HmConst.SORT_VISIT_COUNT_ASC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 累計来店回数 ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getVisitCountSortDescStyle(){

		return true == HmConst.SORT_VISIT_COUNT_DESC.equals( this.sortType01707 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 検索タイプ分析(ソート・ページ遷移・削除)
	 *
	 */
	private void sortSearchType( final boolean initPageFlg ) throws Exception {

		switch (this.searchType) {// searchTypeの値によって検索タイプを分岐します

		case 1:
			//顧客名検索
			this.serchByKyaName( initPageFlg );

			break;

		case 2:
//				//複数条件検索
//				this.kokyakuSerchByMultiple( initPageFlg );

			//検索一覧取得
			this.serch(true);

			break;

		default:
			//ソートタイプ初期化
			this.sortType01707 = null;
			//初期表示
			this.initialize();

			break;
		}


	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01707 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01707;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01707;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01707 = pageLimit;
	}

	/**
	 *  顧客リストの住所ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTpTitle() {
		return this.kokyakuItems.get(this.kokyakuIndex).getKyaAddressDsp();
	}

	/**
	 *  顧客リストのメールアドレスツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMailTpTitle() {
		return this.kokyakuItems.get(this.kokyakuIndex).getKyaMailAddress();
	}

	/**
	 *  顧客リストのメールアドレス区分画像表示のダイナミックプロパティ
	 * @return
	 */
	public boolean iskyaMailKbnImg() {

		String makKbn = this.kokyakuItems.get(this.kokyakuIndex).getMakKbn();
		if (GrStr.isBlank(makKbn)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 *  顧客リストのメールアドレス区分画像のダイナミックプロパティ
	 * @return
	 */
	public String getkyaMailKbnImgSrc() {

		String makKbn = this.kokyakuItems.get(this.kokyakuIndex).getMakKbn();

    	//顧客メールアドレス区分のアイコン画像（PC）
		if (HmConst.MAK_KBN_PC.equals(makKbn)) {
			return HmConst.MAIL_ADDRESS_KBN_IMG_PC;
		} else if (HmConst.MAK_KBN_MB.equals(makKbn)) {
    	//顧客メールアドレス区分のアイコン画像（携帯）
			return HmConst.MAIL_ADDRESS_KBN_IMG_MOBILE;
		} else {
			return "";
		}
	}

	/**
	 *  顧客リストのメールアドレス区分画像ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getkyaMailKbnImgAlt() {
		return this.kokyakuItems.get(this.kokyakuIndex).getMakKbnDsp();
	}

	/**
	 *  顧客リストの当社担当者名ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getHuNameTpTitle() {
		return this.kokyakuItems.get(this.kokyakuIndex).getHaUserName();
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKokyakurowStyleClass() {
		return (kokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02616Onclick() {

		return "callHmma02410('" + this.gdsGoodsId + "');";
	}


	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 顧客名の有無
	 * @return
	 */
	public boolean isKyaNameEmpty() {
		if (GrStr.isBlank(this.kokyakuItems.get(this.kokyakuIndex).getKyaNameDsp())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * live members の登録有無
	 * @return
	 */
	public boolean isLiveMembers() {
		if( GrStr.isBlank( this.kokyakuItems.get( this.kokyakuIndex ).getKyaPass() ) == false ) {
			return true;
		} else {
			return false;
		}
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
	public String getKokyakuOfficeStrDispCutTitle() {
		return this.kokyakuOfficeStr;
	}

	/**
	 * @return
	 */
	public String getKokyakuOfficeStrDispCut() {
		if (this.kokyakuOfficeStr != null && this.kokyakuOfficeStr.length() > 18) {
			return this.kokyakuOfficeStr.substring(0, 17) + "...";
		}
		return this.kokyakuOfficeStr;
	}


	/**
	 * 売上に関する絞込みの入力チェック
	 */
	private void validateSalesCondition() {

		//売上期間の入力
		if (this.schSalesTermSta == null && this.schSalesTermEnd != null) {
			throw new SRuntimeException("Wapp117d");
		}
		if (this.schSalesTermSta != null && this.schSalesTermEnd == null) {
			throw new SRuntimeException("Wapp117e");
		}

		//売上期間が入力され、売上店舗が未入力
		if (this.schSalesTermSta != null && this.schSalesTermEnd != null && this.schOfficeCd == null) {
			throw new SRuntimeException("Wapp117f");
		}
	}

	/**
	 * 会員ランクの選択
	 *
	 * @return
	 */
	public Class<?> doChangeMemberRank() {

		//選択した会員ランクに有効期間があれば、有効期間の入力項目を表示する
		if (this.memberRankCd != null) {
			MemberRankDto memberRankDto = this.hmma01707Logic.getMemberRankDto(this.getHansokuUserDto().getCompanyCd(), this.memberRankCd);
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
}

