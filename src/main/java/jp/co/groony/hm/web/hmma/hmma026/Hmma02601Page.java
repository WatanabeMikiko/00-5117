/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;


import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuExpRfmAnalyzeDto;
import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.hm.dto.NewsLetterPeriodDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.RfValuesDto;
import jp.co.groony.hm.web.hmma.logic.RfmAnalyzeLogic;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ニュースレターメニュー
 * @author shirokawa
 *
 */
public class Hmma02601Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * RFMグループ
	 */
	@SubapplicationScope
	public Integer rfgCd;


	/**
	 * ニュースレターリストインデックス
	 */
	@PageScope
	public int nlIndex;
	/**
	 * ニュースレターリスト
	 */
	@PageScope
	public List<NewsLetterDto> nlItems;
	/**
	 * ニュースレターリスト項目（ニュースレター番号）
	 */
	@SubapplicationScope
	public Integer nlNo;
	/**
	 * ニュースレターリスト項目（タイトル））
	 */
	@SubapplicationScope
	public String nlTitle;
	/**
	 * ニュースレターリスト項目（本文）
	 */
	@SubapplicationScope
	public String nlText;
	/**
	 * ニュースレターリスト項目（署名）
	 */
	@SubapplicationScope
	public String nlSign;
	/**
	 * ニュースレターリスト項目（配信日時-区分）
	 */
	@SubapplicationScope
	public String nlSendKbn;
	/**
	 * ニュースレターリスト項目（配信日時-日））
	 */
	@SubapplicationScope
	public String nlSendDay;
	/**
	 * ニュースレターリスト項目（配信日時-時））
	 */
	@SubapplicationScope
	public String nlSendHour;
	/**
	 * ニュースレターリスト項目（配信日時-分））
	 */
	@SubapplicationScope
	public String nlSendMin;
	/**
	 * ニュースレターリスト項目（書式区分）
	 */
	@SubapplicationScope
	public String nlTextFormat;
	/**
	 * ニュースレターリスト項目（送信元メールアドレス）
	 */
	@SubapplicationScope
	public String nlFromMadd;
	/**
	 * ニュースレターリスト項目（送信者名）
	 */
	@SubapplicationScope
	public String nlFromName;
	/**
	 * ニュースレターリスト項目（有効）
	 */
	@SubapplicationScope
	public boolean nlActive;
	/**
	 * ニュースレターリスト項目（配信日時-区分（表示用））
	 */
	@PageScope
	public String nlSendKbnDsp;
	/**
	 * ニュースレターリスト項目（最終更新者）
	 */
	@PageScope
	public String updUser;
	/**
	 * ニュースレターリスト項目（最終更新日時）
	 */
	@PageScope
	public Timestamp timestamp;
	/**
	 * ニュースレター項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * ニュースレター項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;
	/**
	 * ニュースレターリスト（値保存用）
	 */
	@SubapplicationScope
	public List<NewsLetterDto> nlDtoList;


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
	 * 顧客名
	 */
	@PageScope
	public String kyaMailAddress;
	/**
	 * 最新購入日
	 */
	@PageScope
	public Timestamp kyaexrfmaLastSalOpenDate;
	/**
	 * 購入回数（RFM分析期間中）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer kyaexrfmaPurchaseFrequency;
	/**
	 * 購入回数（累計）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer kyaexrfmaPurchaseFrequencyTotal;
	/**
	 * 購入金額（RFM分析期間中）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer kyaexrfmaPurchasingPrice;
	/**
	 * 購入金額（累計）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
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
	public String sortType02601;

	/**
	 * １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02601;

	/**
	 * RFMグループ(他サブアプリケーションからの遷移用)
	 * 受け取るだけなので@PageScope
	 */
	@PageScope
	public Integer rfgCdRedirect;

	/**
	 * 店舗グループコード(他サブアプリケーションからの遷移用)
	 * 受け取るだけなので@PageScope
	 */
	@PageScope
	public String schTenpoGroupRedirect;

	/**
	 * 選択中分析設定（エリア）(他サブアプリケーションからの遷移用) (hmma02501)
	 */
	@PageScope
	public String targetAreaRedirect;
	/**
	 * 選択中配信設定（性別）(他サブアプリケーションからの遷移用) (hmma02501)
	 */
	@PageScope
	public String targetSexRedirect;
	/**
	 * 選択中分析設定（担当）(他サブアプリケーションからの遷移用) (hmma02501)
	 */
	@PageScope
	public String targetTantouRedirect;
	/**
	 * 選択中分析設定（職業）(他サブアプリケーションからの遷移用) (hmma02501)
	 */
	@PageScope
	public String targetJobRedirect;
	/**
	 * 選択中分析設定（年代）(他サブアプリケーションからの遷移用) (hmma02501)
	 */
	@PageScope
	public String targetGeneRedirect;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 自動マーケティング管理
	 */
	@PageScope
	public NewsLetterPeriodDto nlPeriodDto;

	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02601;
	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit02601Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02601Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * ニュースレター配信開始日
	 * @author shimajiri;2010/12/29
	 */
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Timestamp psmNewsLetterStart;
	/**
	 * ニュースレター配信終了日
	 * @author shimajiri;2010/12/29
	 */
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Timestamp psmNewsLetterEnd;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02601;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02601;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02601;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02601;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02601;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02601Logic hmma02601Logic;

	/**
	 * RFM分析ロジック
	 */
	public RfmAnalyzeLogic rfmAnalyzeLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02601";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//他サブアプリケーションから受け取ったRFMグループを設定
		if(this.rfgCdRedirect != null)this.rfgCd = this.rfgCdRedirect;

		//他サブアプリケーションから受け取った店舗グループを設定
		if(this.schTenpoGroupRedirect != null)this.schTenpoGroup = this.schTenpoGroupRedirect;

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		// 選択中分析設定（エリア）
		if(null != this.targetAreaRedirect)
			this.analyzeTargetArea = this.targetAreaRedirect;
		// 選択中配信設定（性別）
		if(null != this.targetSexRedirect)
			this.analyzeTargetSex = this.targetSexRedirect;
		// 選択中分析設定（担当）
		if(null != this.targetTantouRedirect)
			this.analyzeTargetTantou = this.targetTantouRedirect;
		// 選択中分析設定（職業）
		if(null != this.targetJobRedirect)
			this.analyzeTargetJob = this.targetJobRedirect;
		// 選択中分析設定（年代）
		if(null != this.targetGeneRedirect)
			this.analyzeTargetGene = this.targetGeneRedirect;

		//１ページのデータ件数リストの設定
		this.pageLimit02601Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType02601)){
			//デフォルトソート最新購入日の昇順
			this.sortType02601 = HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_ASC;
			this.serch(true);
		}else{
			this.serch(false);
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//必要な値が設定されていない場合エラーにする
		if(this.rfgCd == null) throw new NullPointerException();

		//ニュースレターの取得
		this.nlItems = this.hmma02601Logic.selNewsLetterByCompanyCdRfgCd(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.schTenpoGroup), this.rfgCd);

		NewsLetterPeriodDto dto = this.hmma02601Logic.selNewsLetterPiriodByTenpoGroupNo(Integer.parseInt(this.schTenpoGroup));
		if(dto != null){
			this.psmNewsLetterStart = dto.getPsmNewsLetterStart();
			this.psmNewsLetterEnd = dto.getPsmNewsLetterEnd();
		}
		return null;
	}

	/**
	 * 検索一覧取得処理（RF値による顧客検索）
	 */
	private void serch(final boolean initPageFlg) throws Exception{

		//RF値・現在設定取得
		RfValuesDto rfvDto = this.rfmAnalyzeLogic.selectRFValues(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup));

		//RF値が存在しない場合、1か月を設定する
		if(rfvDto == null){
			//1ヵ月を設定
			this.rfmAnalyzeLogic.setRfValues("1", rfvDto, this.getHansokuUserDto(), Integer.valueOf(this.schTenpoGroup),"Iapp1265");
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.rfmAnalyzeLogic.getCnt(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.schTenpoGroup), this.rfgCd,
														this.analyzeTargetArea, this.analyzeTargetSex, this.analyzeTargetTantou, this.analyzeTargetJob, this.analyzeTargetGene);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// データ検索
		this.kokyakuExpRfmAnaItems = this.rfmAnalyzeLogic.getKokyakuExp(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.schTenpoGroup), this.rfgCd,
												this.analyzeTargetArea, this.analyzeTargetSex, this.analyzeTargetTantou, this.analyzeTargetJob, this.analyzeTargetGene,
												this.sortType02601, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

//		//ページ維持項目セット
//		this.pageBackUp();

		return;

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02601 == null ? 0 : this.page02601;
		this.clkPrevFlg = this.clkPrevFlg02601 == null ? false : this.clkPrevFlg02601;
		this.clkNextFlg = this.clkNextFlg02601 == null ? false : this.clkNextFlg02601;
		this.clkLastFlg = this.clkLastFlg02601 == null ? false : this.clkLastFlg02601;
		this.lastPageNum = this.lastPageNum02601 == null ? 0 : this.lastPageNum02601;

		this.page02601 = null;
		this.clkPrevFlg02601 = null;
		this.clkNextFlg02601 = null;
		this.clkLastFlg02601 = null;
		this.lastPageNum02601 = null;
	}

	/**
	 * 追加
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="rfgCd,schTenpoGroup,selectTenpoGroupName")
	public Class<?> doHmma02602(){

		//追加画面に遷移
		return Hmma02602Page.class;
	}

	/**
	 * ニュースレター削除ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="rfgCd,schTenpoGroup,selectTenpoGroupName")
	public Class<?> doDelete() throws IOException{

		//データ削除
		int cnt = this.hmma02601Logic.deleteNl(this.nlItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

		//ニュースレターの再取得
		this.nlItems = this.hmma02601Logic.selNewsLetterByCompanyCdRfgCd(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.schTenpoGroup), rfgCd);

		return null;
	}

	/**
	 * 詳細
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="rfgCd,nlDtoList,schTenpoGroup,selectTenpoGroupName")
	public Class<?> doHmma02611(){

		//ニュースレターの設定
		this.nlDtoList = new ArrayList<NewsLetterDto>();
		this.nlDtoList.add(this.nlItems.get(this.nlIndex));

		//詳細画面に遷移
		return Hmma02611Page.class;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
	public Class<?> doHmma02640() {

		//自動マーケティングTOP画面に遷移
		return Hmma02640Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma02601Page.class;
	}

	/**
	 * 最新購入日ソートボタン
	 * @return
	 */
	public Class<?> doKyaexrfmaLastSalOpenDateSort() throws Exception {

		this.sortType02601 = HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_ASC.equals(this.sortType02601) ? HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_DESC : HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 購入回数（RFM分析期間）ソートボタン
	 * @return
	 */
	public Class<?> doKyaexrfmaPurchaseFrequencySort() throws Exception {

		this.sortType02601 = HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_ASC.equals(this.sortType02601) ? HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_DESC : HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 購入回数（累計）ソートボタン
	 * @return
	 */
	public Class<?> doKyaexrfmaPurchaseFrequencyTotalSort() throws Exception {

		this.sortType02601 = HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_ASC.equals(this.sortType02601) ? HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_DESC : HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 購入金額（RFM分析期間）ソートボタン
	 * @return
	 */
	public Class<?> doKyaexrfmaPurchasingPriceSort() throws Exception {

		this.sortType02601 = HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_ASC.equals(this.sortType02601) ? HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_DESC : HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 購入金額（累計）ソートボタン
	 * @return
	 */
	public Class<?> doKyaexrfmaPurchasingPriceTotalSort() throws Exception {

		this.sortType02601 = HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_ASC.equals(this.sortType02601) ? HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_DESC : HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02601 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02601;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit02601;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02601 = pageLimit;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws Exception {

		FormListDto formListDto =
			this.pageLimit02601Items.get( this.pageLimit02601Index );

		this.pageLimit02601 = formListDto.getValue();

		//再検索
		this.serch(false);

		return null;
	}
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * RFMグループの顧客名設定
	 * @return
	 */
	public String getRfgKokyakuName(){
		return this.rfmAnalyzeLogic.getRfgKokyakuName(this.rfgCd);
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * ニュースレタータイトルonclickのダイナミックプロパティ
	 * @return
	 */
	public String gethmma02611LinkOnclick(){

		return "linkSubmit('includeChildBody:hmma02601Form:nlItems:" + this.nlIndex + ":doHmma02611')";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（顧客Exp）
	 * @return　cssのクラス名
	 */
	public String getkokyakuExpRfmAnaRowStyleClass() {
		return (this.kokyakuExpRfmAnaIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（ニュースレター）
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {
		return (this.nlIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 最新購入日ソート（昇順）活性・不活性
	 * @return
	 */
	public String getkyaexrfmaLastSalOpenDateSortAscStyle(){

		return HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_ASC.equals(this.sortType02601) ? "display:inline;" : "display:none;";

	}

	/**
	 * 最新購入日ソート（降順）活性・不活性
	 * @return
	 */
	public String getkyaexrfmaLastSalOpenDateSortDescStyle(){

		return HmConst.SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_DESC.equals(this.sortType02601) ? "display:inline;" : "display:none;";

	}

	/**
	 * 購入回数（RFM分析期間）ソート（昇順）活性・不活性
	 * @return
	 */
	public String getkyaexrfmaPurchaseFrequencySortAscStyle(){

		return HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_ASC.equals(this.sortType02601) ? "display:inline;" : "display:none;";

	}

	/**
	 * 購入回数（RFM分析期間）ソート（降順）活性・不活性
	 * @return
	 */
	public String getkyaexrfmaPurchaseFrequencySortDescStyle(){

		return HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_DESC.equals(this.sortType02601) ? "display:inline;" : "display:none;";

	}


	/**
	 * 購入回数（累計）ソート（昇順）活性・不活性
	 * @return
	 */
	public String getkyaexrfmaPurchaseFrequencyTotalSortAscStyle(){

		return HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_ASC.equals(this.sortType02601) ? "display:inline;" : "display:none;";

	}

	/**
	 * 購入回数（累計）ソート（降順）活性・不活性
	 * @return
	 */
	public String getkyaexrfmaPurchaseFrequencyTotalSortDescStyle(){

		return HmConst.SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_DESC.equals(this.sortType02601) ? "display:inline;" : "display:none;";

	}


	/**
	 * 購入金額（RFM分析期間）ソート（昇順）活性・不活性
	 * @return
	 */
	public String getkyaexrfmaPurchasingPriceSortAscStyle(){

		return HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_ASC.equals(this.sortType02601) ? "display:inline;" : "display:none;";

	}

	/**
	 * 購入金額（RFM分析期間）ソート（降順）活性・不活性
	 * @return
	 */
	public String getkyaexrfmaPurchasingPriceSortDescStyle(){

		return HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_DESC.equals(this.sortType02601) ? "display:inline;" : "display:none;";

	}


	/**
	 * 購入金額（累計）ソート（昇順）活性・不活性
	 * @return
	 */
	public String getkyaexrfmaPurchasingPriceTotalSortAscStyle(){

		return HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_ASC.equals(this.sortType02601) ? "display:inline;" : "display:none;";

	}

	/**
	 * 購入金額（累計）ソート（降順）活性・不活性
	 * @return
	 */
	public String getkyaexrfmaPurchasingPriceTotalSortDescStyle(){

		return HmConst.SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_DESC.equals(this.sortType02601) ? "display:inline;" : "display:none;";

	}

//	/**
//	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
//	 * @return
//	 */
//	public String getpageNumLinksTopOnclick() {
//
//		if( null == this.pageItems || 0 == this.pageItems.size() ) {
//			return "movePage026('02601','doMoveSelfPage',0,false,false,false,0)";
//		}
//
//		PageMoveDto pageMoveDto =
//			this.pageItems.get( this.pageIndex );
//
//		return "movePage026('02601','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
//	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage026('02601','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage026('02601','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

//	/**
//	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
//	 * @return
//	 */
//	public String getlastPageLinksTopOnclick() {
//
//		return "movePage026('02601','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
//	}

//	/**
//	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
//	 * @return
//	 */
//	public String getlastPageLinksBottomOnclick() {
//
//		return "movePage026('02601','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
//	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02601Form:pageLimit02601Items:" + this.pageLimit02601Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListStyleClass() {

		FormListDto formListDto =
			this.pageLimit02601Items.get( this.pageLimit02601Index );

		if( null == this.pageLimit02601 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02601 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 顧客区分アイコンのダイナミックプロパティ
	 * @return
	 */
	public String getkyaKbnImgSrc(){

		String ret = null;

		//顧客情報取得
		KokyakuDto kyaDto = this.kokyakuExpRfmAnaItems.get(this.kokyakuExpRfmAnaIndex);
		if(HmConst.KYA_KBN_KOJIN.equals(kyaDto.getKyaKbn())){
			//個人
			ret = "../../../img/hmma/icon/personal.png";
		}else{
			//法人
			ret = "../../../img/hmma/icon/company.png";
		}
		return ret;
	}
}
