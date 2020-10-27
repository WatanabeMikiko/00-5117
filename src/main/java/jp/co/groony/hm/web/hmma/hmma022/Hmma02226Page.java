/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupDto;

/**
 * 商品グループ別購買層分析
 * @author shirokawa
 */
public class Hmma02226Page extends Hmma022Page {
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 分析開始年月日
	 */
	@SubapplicationScope
	@Required(target="doCreate")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 */
	@SubapplicationScope
	@Required(target="doCreate")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 商品グループ別（商品別）購買層分析リスト
	 */
	@SubapplicationScope
	public List<GoodsGroupConsumerAnalyzeDto> ggcaItems;

	/**
	 * 商品グループ別（商品別）購買層分析リストインデックス
	 */
	@PageScope
	public Integer ggcaIndex;

	/**
	 * 消費者種別
	 */
	@PageScope
	public String ggcaConsumerKbn;

	/**
	 * 消費者種別名
	 */
	@PageScope
	public String ggcaConsumerKbnName;

	/**
	 * 売上金額合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer ggcaTotal;

	// 2018/7/19 追加(start)
	/**
	 * 売上数量合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer ggcaAmountTotal;
	// 2018/7/19 追加(end)

	/**
	 * 商品グループ別（商品別）売上リスト
	 */
	@PageScope
	// 2018/7/16 変更
	// public List<Integer> ggcaGoodsGroupTotalItems;
	public List<GoodsGroupConsumerAnalyzeInternalDto> ggcaGoodsGroupTotalItems;

	/**
	 * 商品グループ別（商品別）売上リストIndex
	 * @author shimajiri;2010/07/26
	 */
	public int ggcaGoodsGroupTotalIndex;

	/**
	 * 商品グループ別（商品別）売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer ggcaGoodsGroupTotal;

	// 2018/7/16 追加(start)
	/**
	 * 商品グループ別（商品別）売上数量
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer ggcaGoodsGroupAmountTotal;
	// 2018/7/16 追加(end)

	/**
	 * 売上金額合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer totalGgcaTotal;

	// 2018/7/16 追加(start)
	/**
	 * 売上数量合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer totalGgcaAmountTotal;
	// 2018/7/16 追加(end)

	/**
	 * 商品グループ別（商品別）売上リスト
	 */
	@SubapplicationScope
	// public List<Integer> totalGgcaGoodsGroupTotalItems;
	public List<GoodsGroupConsumerAnalyzeInternalDto> totalGgcaGoodsGroupTotalItems;

	/**
	 * 商品グループ別（商品別）売上リスト
	 */
	@SubapplicationScope
	public int totalGgcaGoodsGroupTotalIndex;

	// 2018/7/25 削除(start)
	// 従来はtotalGgcaGoodsGroupTotalItemsがList<Integer>であったため
//	/**
//	 * 商品グループ別（商品別）売上金額
//	 */
//	@SubapplicationScope
//	@NumberConverter(pattern="#,##0")
//	public Integer totalGgcaGoodsGroupTotal;
	// 2018/7/25 削除(end)


	/**
	 * 商品グループリスト
	 */
	@SubapplicationScope
	public List<GoodsGroupDto> ggItems;

	/**
	 * 商品グループリストインデックス
	 */
	@PageScope
	public Integer ggIndex;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;


	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	public Timestamp analyzeStaPara;

	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	public Timestamp analyzeEndPara;

	/**
	 * 商品グループ
	 */
	@SubapplicationScope
	public String goodsGroup;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02226;

	/**
	 * メルマガを送るリンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma02229999AuthFlg;

	/**
	 * 消費者種別
	 */
	@SubapplicationScope
	public String consumerKbn;

	/**
	 * 消費者種別名
	 */
	@SubapplicationScope
	public String consumerKbnName;

	/**
	 * 表示グラフ種類
	 */
	@SubapplicationScope
	public String graphMode;

	/**
	 * 表示グラフの商品グループ又は消費者種別のインデックス
	 */
	@SubapplicationScope
	public Integer graphIndex;

	/**
	 * グラフボタンフラグ
	 */
	@PageScope
	public boolean graphButtonFlg;

	/**
	 * グラフ表示フラグ
	 */
	@PageScope
	public boolean graphViewFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma022_hmma02226";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02226Logic hmma02226Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		this.graphMode = "";
		this.graphButtonFlg = false;
		this.graphViewFlg = false;

		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		//店舗グループセット
		this.initTenpoGroup(false);

		//商品グループ別購買層分析表作成
		this.createTable();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		//グラフ表示フラグ設定
		if(this.graphButtonFlg){
			this.graphButtonFlg = false;
			this.graphViewFlg = true;
		}else{
			this.graphViewFlg = false;
		}

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}

	/**
	 * 商品グループ別購買層分析表作成
	 * @return
	 */
	public void createTable() throws Exception{

		//デフォルトソート消費者種別（表示順）の昇順
		this.sortType02226 = this.hmma02226Logic.SORT_GGCA_DISP_ORDER_ASC;

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//商品グループ取得（表の項目名部分で使用と商品グループ別購買層分析表に設定時のエラーチェックに使用）
		this.ggItems = this.hmma02226Logic.selectGoodsGroup(this.hansokuUserDto.getCompanyCd(), officeCd);

		//商品グループ別（商品別）購買層分析表取得
		this.ggcaItems = this.hmma02226Logic.selectGoodsGroupConsumerAnalyze(this.hansokuUserDto.getCompanyCd(), officeCd, this.analyzeSta, this.analyzeEnd, this.ggItems);

		//商品グループ別（商品別）購買層分析表合計行取得
		GoodsGroupConsumerAnalyzeDto totalGgcaDto = this.hmma02226Logic.selectTotalGoodsGroupConsumerAnalyze(this.hansokuUserDto.getCompanyCd(), officeCd, this.analyzeSta, this.analyzeEnd, this.ggItems);

		//商品グループ別（商品別）購買層分析表合計行設定
		this.totalGgcaTotal = totalGgcaDto.getGgcaTotal();
		this.totalGgcaAmountTotal = totalGgcaDto.getGgcaAmountTotal();	// 2018/7/24 追加
		this.totalGgcaGoodsGroupTotalItems = totalGgcaDto.getGgcaGoodsGroupTotalItems();

		return;
	}

	/**
	 * 分析ボタン
	 * @return
	 */
	public Class doCreate() throws Exception{

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		this.createTable();

		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		return null;

	}

	/**
	 * 店舗選択時
	 * @return
	 */
	public Class doSelectTenpoGroup() throws Exception{

		Timestamp backUpAnalyzeSta = this.analyzeSta;
		Timestamp backUpAnalyzeEnd = this.analyzeEnd;

		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		this.createTable();

		this.analyzeSta = backUpAnalyzeSta;
		this.analyzeEnd = backUpAnalyzeEnd;

		return null;
	}

	/**
	 * グラフボタン（全体）
	 * @return
	 */
	public Class doGraphAll(){

		this.graphMode = Hmma02226GraphPage.GRAPH_MODE_ALL;
		this.graphButtonFlg = true;
		return null;
	}

	/**
	 * グラフボタン（商品グループ）
	 * @return
	 */
	public Class doGraphGoodsGroup(){

		this.graphIndex = this.ggIndex;
		this.graphMode = Hmma02226GraphPage.GRAPH_MODE_GOODS_GROUP;
		this.graphButtonFlg = true;
		return null;
	}

	/**
	 * グラフボタン（商品グループ合計）
	 * @return
	 */
	public Class doGraphGoodsGroupTotal(){

		this.graphMode = Hmma02226GraphPage.GRAPH_MODE_GOODS_GROUP_TOTAL;
		this.graphButtonFlg = true;
		return null;
	}

	/**
	 * グラフボタン（消費者種別）
	 * @return
	 */
	public Class doGraphConsumer(){

		this.graphIndex = this.ggcaIndex;
		this.graphMode = Hmma02226GraphPage.GRAPH_MODE_CONSUMER;
		this.graphButtonFlg = true;
		return null;
	}

	/**
	 * グラフボタン（消費者種別合計）
	 * @return
	 */
	public Class doGraphConsumerTotal(){

		this.graphMode = Hmma02226GraphPage.GRAPH_MODE_CONSUMER_TOTAL;
		this.graphButtonFlg = true;
		return null;
	}

	/**
	 * 消費者種別（表示順）ソートボタン処理
	 * @return
	 */
	public Class doGgcaDispOrderSort() throws Exception {

		this.sortType02226 = true == this.hmma02226Logic.SORT_GGCA_DISP_ORDER_ASC.equals( this.sortType02226 ) ? this.hmma02226Logic.SORT_GGCA_DISP_ORDER_DESC : this.hmma02226Logic.SORT_GGCA_DISP_ORDER_ASC;

		this.ggcaItems = this.hmma02226Logic.ggcaSort(this.ggcaItems,this.sortType02226);
		return null;
	}

	/**
	 * 売上金額合計ソートボタン処理
	 * @return
	 */
	public Class doGgcaTotalSort() throws Exception {

		this.sortType02226 = true == this.hmma02226Logic.SORT_GGCA_TOTAL_ASC.equals( this.sortType02226 ) ? this.hmma02226Logic.SORT_GGCA_TOTAL_DESC : this.hmma02226Logic.SORT_GGCA_TOTAL_ASC;

		this.ggcaItems = this.hmma02226Logic.ggcaSort(this.ggcaItems,this.sortType02226);

		return null;
	}

	// 2018/7/24 追加
	/**
	 * 売上数量合計ソートボタン処理
	 * @return
	 */
	public Class doGgcaAmountTotalSort() throws Exception {

		this.sortType02226 = true == this.hmma02226Logic.SORT_GGCA_AMOUNT_TOTAL_ASC.equals( this.sortType02226 ) ? this.hmma02226Logic.SORT_GGCA_AMOUNT_TOTAL_DESC : this.hmma02226Logic.SORT_GGCA_AMOUNT_TOTAL_ASC;

		this.ggcaItems = this.hmma02226Logic.ggcaSort(this.ggcaItems,this.sortType02226);

		return null;
	}

	/**
	 * 商品グループ別売上ソートボタン処理
	 * @return
	 */
	public Class doGgcaGoodsGroupTotalSort() throws Exception {

		String flg = this.hmma02226Logic.SORT_GGCA_GOODS_GROUP_TOTAL_ASC + "_" + this.ggIndex;

		this.sortType02226 = true == flg.equals( this.sortType02226 ) ? this.hmma02226Logic.SORT_GGCA_GOODS_GROUP_TOTAL_DESC+ "_" + this.ggIndex : flg;

		this.ggcaItems = this.hmma02226Logic.ggcaGoodsSort(this.ggcaItems,this.sortType02226,this.ggIndex);
		return null;
	}


	// 2018/7/18 追加
	/**
	 * 商品グループ別売上ソートボタン処理（売上数量）
	 * @return
	 */
	public Class doGgcaGoodsGroupAmountTotalSort() throws Exception {

		String flg = this.hmma02226Logic.SORT_GGCA_GOODS_GROUP_AMOUNT_TOTAL_ASC + "_" + this.ggIndex;

		this.sortType02226 = true == flg.equals( this.sortType02226 ) ? this.hmma02226Logic.SORT_GGCA_GOODS_GROUP_AMOUNT_TOTAL_DESC+ "_" + this.ggIndex : flg;

		this.ggcaItems = this.hmma02226Logic.ggcaGoodsSort(this.ggcaItems,this.sortType02226,this.ggIndex);
		return null;
	}



	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma02229999AuthFlg =
			this.hmmaCommonLogic.isUserServicePart(
					this.hansokuUserDto.getHaUserId(),this.hansokuUserDto.getCompanyCd(),HmConst.SERVICE_CD_MM,HmConst.FUNC_CD_MM_SAKUSEI);

	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/**
	 * 商品グループリンク処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="analyzeSta,analyzeEnd,schTenpoGroup,goodsGroup")
	public Class doHmma02227() throws Exception{

		this.goodsGroup = this.ggItems.get(this.ggIndex).getGoodsGroup();

		//分析せずページ遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02227Page.class;
	}

	/**
	 * 売上分析メニューに戻る
	 * @return
	 * @throws Exception
	 */
	public Class doHmma02200() throws Exception{

		//分析せず戻る場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02200Page.class;
	}

	/**
	 * メルマガを送るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="consumerKbn,consumerKbnName")
	public Class doHmma02229() {

		//選択された消費者種別を設定
		this.consumerKbn = this.ggcaItems.get(this.ggcaIndex).getGgcaConsumerKbn();
		this.consumerKbnName = this.ggcaItems.get(this.ggcaIndex).getGgcaConsumerKbnName();

		return Hmma02229Page.class;
	}

	/**
	 * レコメンド分析
	 * @author shimajiri;2010/07/26
	 * @return
	 */
	public Class doHmma02203(){

		//分析せず戻る場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02203Page.class;
	}
	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 商品グループ（虫眼鏡マーク）のonclick設定
	 * @return
	 */
	public String getgoodsGroupLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma02226Form:ggItems-1:" + this.ggIndex + ":doHmma02227');";
	}

	/**
	 * 消費者種別のonclick設定
	 * @return
	 */
	public String getconsumerKbnButtonOnclick(){
		return "linkSubmitNewWindow('hmma02226Form','includeChildBody:hmma02226Form:ggcaItems:" + this.ggcaIndex + ":doHmma02229');";
	}

	/**
	 * 商品グループソート用のonclick設定（従来と同様金額用）
	 * @return
	 */
	public String getggrowOnclick(){
		return "linkSubmit('includeChildBody:hmma02226Form:ggItems-2:" + this.ggIndex + ":doGgcaGoodsGroupTotalSort');";
	}

	// 2018/7/18 added
	/**
	 * 商品グループソート用のonclick設定（数量用）
	 * @return
	 */
	public String getggamountrowOnclick(){
		return "linkSubmit('includeChildBody:hmma02226Form:ggItems-2:" + this.ggIndex + ":doGgcaGoodsGroupAmountTotalSort');";
	}

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getggcaItemsRowStyleClass() {

		return ( this.ggcaIndex + 1) % 2 == 0 ? HmConst.CLASS_CELL_RIGHT
				: HmConst.CLASS_TABLE_ALT + HmConst.CLASS_CELL_RIGHT;
	}

	/**
	 * 消費者種別（表示順）ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getdoGgcaDispOrderSortAscDisabled(){
		if(this.hmma02226Logic.SORT_GGCA_DISP_ORDER_ASC.equals(this.sortType02226)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 消費者種別（表示順）ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getdoGgcaDispOrderSortDescDisabled(){
		if(this.hmma02226Logic.SORT_GGCA_DISP_ORDER_DESC.equals(this.sortType02226)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 売上合計ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getdoGgcaTotalSortAscDisabled(){
		if(this.hmma02226Logic.SORT_GGCA_TOTAL_ASC.equals(this.sortType02226)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 売上合計ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getdoGgcaTotalSortDescDisabled(){
		if(this.hmma02226Logic.SORT_GGCA_TOTAL_DESC.equals(this.sortType02226)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 売上合計ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getdoGgcaGoodsGroupTotalSortAscDisabled(){
		if( (this.hmma02226Logic.SORT_GGCA_GOODS_GROUP_TOTAL_ASC + "_" + this.ggIndex).equals(this.sortType02226)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 売上合計ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getdoGgcaGoodsGroupTotalSortDescDisabled(){
		if((this.hmma02226Logic.SORT_GGCA_GOODS_GROUP_TOTAL_DESC + "_" + this.ggIndex).equals(this.sortType02226)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 全体のグラフボタン表示設定
	 * @author shirokawa;2010/07/02
	 * @return
	 */
	public boolean getallGraphButtonDisp(){
		if(this.totalGgcaTotal != 0){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 商品グループのグラフボタン表示設定
	 * @author shirokawa;2010/07/02
	 * @return
	 */
	public boolean getgoodsGroupGraphButtonDisp(){
		// 2018/7/16 変更
		// if(this.totalGgcaGoodsGroupTotalItems.get(this.ggIndex) != 0){
		if(this.totalGgcaGoodsGroupTotalItems.get(this.ggIndex).getGgcaGoodsGroupTotal() != 0){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 商品グループ合計のグラフボタン表示設定
	 * @author shirokawa;2010/07/02
	 * @return
	 */
	public boolean getgoodsGroupTotalGraphButtonDisp(){
		if(this.totalGgcaTotal != 0){
			return true;
		}else{
			return false;
		}
	}

	// 2018/8/10 追加
	/**
	 * 消費者種別のメルマガボタン表示設定
	 * @return
	 */
	public boolean getconsumerKbnButtonDisp(){
		if(this.ggcaItems.get(this.ggcaIndex).getGgcaTotal() != 0){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 消費者種別のグラフボタン表示設定
	 * @author shirokawa;2010/07/02
	 * @return
	 */
	public boolean getconsumerGraphButtonDisp(){
		if(this.ggcaItems.get(this.ggcaIndex).getGgcaTotal() != 0){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 消費者種別合計のグラフボタン表示設定
	 * @author shirokawa;2010/07/02
	 * @return
	 */
	public boolean getconsumerTotalGraphButtonDisp(){
		if(this.totalGgcaTotal != 0){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * Onclickイベント
	 * @author shimajiri;2010/07/26
	 * @return
	 */
	public String getggGraphOnclick(){
		return "linkSubmit('includeChildBody:hmma02226Form:ggItems-1:" + this.ggIndex + ":doGraphGoodsGroup');";
	}

	/**
	 * 右側に線を入れる
	 * @author shimajiri;2010/07/26
	 * @return
	 */
	public String getggcaGoodsGroupTotalItemsRowStyleClass(){
//		if(this.ggcaGoodsGroupTotalItems.size()-1 == this.ggcaGoodsGroupTotalIndex){
//			return HmConst.CLASS_RIGHT_BORDER;
//		}else{
//			return HmConst.CLASS_RIGHT_BORDER;
//		}
		return HmConst.CLASS_RIGHT_BORDER;
	}

	/**
	 * 右側に線を入れる
	 * @author shimajiri;2010/07/26
	 * @return
	 */
	public String getttgggtRowStyleClass(){
		if(this.totalGgcaGoodsGroupTotalItems.size()-1 == this.totalGgcaGoodsGroupTotalIndex){
			//return HmConst.CLASS_RIGHT_BORDER; by hashimoto
			return "";
		}else{
			return "";
		}
	}


	/*-------デザイン対応-----------------------------------------------*/
	/**
	 * 詳細のタイトル（ツールチップ？）
	 * @author shimajiri;2010/07/30
	 * @return
	 */
	public String getgdsImgTitle(){
		return this.ggItems.get(this.ggIndex).getGoodsGroupName() + "の商品別購買層分析を見る";
	}

	/**
	 * 詳細のタイトル（ツールチップ？）
	 * @author shimajiri;2010/07/30
	 * @return
	 */
	public String getgdsImgAlt(){
		return this.ggItems.get(this.ggIndex).getGoodsGroupName() + "の商品別購買層分析を見る";
	}

	// 2018/7/25 削除(start)
	// 商品グループ、売上部分の記載を削除
	// 商品グループ部分のみコメント化
	/**
	 * 商品グループソート▲
	 * @author shimajiri;2010/07/29
	 * @return
	 */
//	public String getupperStyle(){
//		String res = "display;none;";
//		if(this.sortType02226 != null&&this.sortType02226.matches(".*"+this.ggIndex.toString() + ".*") && this.sortType02226.matches(".*ASC.*")){
//			res="";
//		}else{
//			res = "display:none;";
//		}
//		return res;
//	}

	/**
	 * 商品グループソート▼
	 * @author shimajiri;2010/07/29
	 * @return
	 */
//	public String getlowerStyle(){
//		String res = "display;none;";
//		if(this.sortType02226!= null&&this.sortType02226.matches(".*"+this.ggIndex.toString() + ".*") &&  this.sortType02226.matches(".*DESC.*")){
//			res="";
//		}else{
//			res = "display:none;";
//		}
//		return res;
//	}
	// 2018/7/25 削除(end)

	/**
	 * 客層ソート
	 * @author k.maetani;2018/07/25
	 * @return
	 */
	public String getKyakuStyleClass(){
		// 客層なので「DISP」と「ORDER」が合致した場合のみ
		// 該当文字列例：SORT_GGCA_DISP_ORDER_ASC （またはASCの部分がDESC）
		String res = "nowrap sort01";
		if(this.sortType02226 != null && this.sortType02226.matches(".*DISP.*")
				&& this.sortType02226.matches(".*ORDER.*") && this.sortType02226.matches(".*ASC.*")){
			res = "nowrap sort01 Upper";
		}else if(this.sortType02226 != null && this.sortType02226.matches(".*DISP.*")
				&& this.sortType02226.matches(".*ORDER.*") && this.sortType02226.matches(".*DESC.*")){
			res = "nowrap sort01 Lower";
		}else{
			res = "area_sort_quantity sort01";
		}
		return res;
	}

	/**
	 * 商品数量部ソート
	 * @author k.maetani;2018/07/25
	 * @return
	 */
	public String getGgamountrowStyleClass(){
		// 数量部なので「AMOUNT」が合致した場合のみ
		// 該当文字列例：SORT_GGCA_GOODS_GROUP_AMOUNT_TOTAL_ASC_n （またはASCの部分がDESC、nは数字）
		String res = "area_sort_quantity sort01";
		if(this.sortType02226 != null && this.sortType02226.matches(".*_"+this.ggIndex.toString() + "$") && this.sortType02226.matches(".*AMOUNT.*")
				&& this.sortType02226.matches(".*TOTAL.*") && this.sortType02226.matches(".*GOODS.*") && this.sortType02226.matches(".*ASC.*")){
			res = "area_sort_quantity sort01 Upper";
		}else if(this.sortType02226 != null && this.sortType02226.matches(".*_"+this.ggIndex.toString() + "$") && this.sortType02226.matches(".*AMOUNT.*")
				&& this.sortType02226.matches(".*TOTAL.*") && this.sortType02226.matches(".*GOODS.*") && this.sortType02226.matches(".*DESC.*")){
			res = "area_sort_quantity sort01 Lower";
		}else{
			res = "area_sort_quantity sort01";
		}
		return res;
	}

	/**
	 * 商品金額部ソート
	 * @author k.maetani;2018/07/25
	 * @return
	 */
	public String getGgrowStyleClass(){
		// 金額部なので「AMOUNT」が合致した場合は除外する。反対に数量部分では「AMOUNT」が合致した場合のみとする
		// 該当文字列例：SORT_GGCA_GOODS_GROUP_TOTAL_ASC_n （またはASCの部分がDESC、nは数字）
		String res = "area_sort_price sort01";
		if(this.sortType02226 != null && this.sortType02226.matches(".*_"+this.ggIndex.toString() + "$") && !this.sortType02226.matches(".*AMOUNT.*")
				&& this.sortType02226.matches(".*TOTAL.*") && this.sortType02226.matches(".*GOODS.*") && this.sortType02226.matches(".*ASC.*")){
			res = "area_sort_price sort01 Upper";
		}else if(this.sortType02226 != null && this.sortType02226.matches(".*_"+this.ggIndex.toString() + "$") && !this.sortType02226.matches(".*AMOUNT.*")
				&& this.sortType02226.matches(".*TOTAL.*") && this.sortType02226.matches(".*GOODS.*") && this.sortType02226.matches(".*DESC.*")){
			res = "area_sort_price sort01 Lower";
		}else{
			res = "area_sort_price sort01";
		}
		return res;
	}

	/**
	 * 売上合計欄の数量部ソート
	 * @author k.maetani;2018/07/25
	 * @return
	 */
	public String getSuryoStyleClass(){
		// 該当文字列例：SORT_GGCA_AMOUNT_TOTAL_ASC_n （またはASCの部分がDESC、nは数字）
		// 右端の合計欄なので「GOODS」は該当しない
		// 数量部なので「AMOUNT」が合致した場合のみ
		String res = "area_sort_quantity sort01";
		if(this.sortType02226 != null && !this.sortType02226.matches(".*GOODS.*") && this.sortType02226.matches(".*AMOUNT.*")
				&& this.sortType02226.matches(".*TOTAL.*") && this.sortType02226.matches(".*ASC.*")){
			res = "area_sort_quantity sort01 Upper";
		}else if(this.sortType02226 != null && this.sortType02226.matches(".*AMOUNT.*")
				&& this.sortType02226.matches(".*TOTAL.*") && !this.sortType02226.matches(".*GOODS.*") && this.sortType02226.matches(".*DESC.*")){
			res = "area_sort_quantity sort01 Lower";
		}else{
			res = "area_sort_quantity sort01";
		}
		return res;
	}

	/**
	 * 売上合計欄の金額部ソート
	 * @author k.maetani;2018/07/25
	 * @return
	 */
	public String getKingakuStyleClass(){
		// 該当文字列例：SORT_GGCA_TOTAL_ASC_n （またはASCの部分がDESC、nは数字）
		// 右端の合計欄なので「GOODS」は該当しない
		// 金額部なので「AMOUNT」が合致した場合は除外する。反対に数量部分では「AMOUNT」が合致した場合のみとする
		String res = "area_sort_price sort01";
		if(this.sortType02226 != null && !this.sortType02226.matches(".*GOODS.*") && !this.sortType02226.matches(".*AMOUNT.*")
				&& this.sortType02226.matches(".*TOTAL.*") && this.sortType02226.matches(".*ASC.*")){
			res = "area_sort_price sort01 Upper";
		}else if(this.sortType02226 != null && !this.sortType02226.matches(".*GOODS.*") && !this.sortType02226.matches(".*AMOUNT.*")
				&& this.sortType02226.matches(".*TOTAL.*") && this.sortType02226.matches(".*DESC.*")){
			res = "area_sort_price sort01 Lower";
		}else{
			res = "area_sort_price sort01";
		}
		return res;
	}

	/**
	 * 消費者別のグラフ表示
	 * @author shimajiri;2010/10/25
	 * @return
	 */
	public String getggcaGraphOnclick(){
		return "linkSubmit('includeChildBody:hmma02226Form:ggcaItems:" + this.ggcaIndex + ":doGraphConsumer');";
	}

}
