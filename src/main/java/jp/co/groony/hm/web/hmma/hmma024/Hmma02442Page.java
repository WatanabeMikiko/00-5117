/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;
import jp.co.groony.hm.dto.GoodsStocktakingDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 在庫管理（棚卸-棚卸の入力）
 * @author shirokawa
 *
 */
public class Hmma02442Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 棚卸日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/M/d H:mm")
	public Timestamp goodsStocktakingDate;

	/**
	 * 商品棚卸明細リスト
	 */
	@SubapplicationScope
	public List<GoodsStocktakingDetailsDto> goodsStocktakingDetailsItems;
	/**
	 * 商品棚卸明細インデックス
	 */
	@PageScope
	public Integer goodsStocktakingDetailsIndex;

	/**
	 * 商品コード
	 */
	@PageScope
	public String goodsCd;
	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;
	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;
	/**
	 * 前回在庫数
	 */
	@PageScope
	public Integer prevGoodsStockCnt;
	/**
	 * 今回仕入数
	 */
	@PageScope
	public Integer goodsInCnt;
	/**
	 * 今回販売数
	 */
	@PageScope
	public Integer goodsOutSalesCnt;
	/**
	 * 調整数
	 */
	@PageScope
	public Integer goodsOutDisposalCnt;
	/**
	 * 移動出庫数
	 */
	@PageScope
	public Integer goodsOutMoveCnt;
	/**
	 * 移動入庫数
	 */
	@PageScope
	public Integer goodsInMoveCnt;
	/**
	 * 棚卸時在庫数
	 */
	@PageScope
	@NumberConverter(pattern = "0")
	public Integer goodsStockCnt;
	/**
	 * 棚卸時在庫数入力フラグ（入力済：true、未入力：false）
	 */
	@PageScope
	public Boolean goodsStockCntInputFlg;
	/**
	 * 現在在庫数（計算値）
	 */
	@PageScope
	public Integer goodsStockCalcCnt;
	/**
	 * 削除された商品フラグ
	 */
	@PageScope
	public Boolean goodsDeleteFlg;
	/**
	 * 在庫差分
	 */
	@PageScope
	public Integer deltaGoodsStockCnt;
	/**
	 * 備考
	 */
	@PageScope
	public String goodsStockNote;
	/**
	 * 棚卸時在庫金額
	 */
	@PageScope
	@NumberConverter(pattern = "\\#,##0")
	public Integer goodsStockMoney;
	/**
	 * 棚卸時在庫原価
	 */
	@PageScope
	@NumberConverter(pattern = "\\#,##0")
	public Integer goodsStockCost;
	/**
	 * 商品売価
	 */
	@PageScope
	public Integer goodsPrice;
	/**
	 * 商品原価
	 */
	@PageScope
	public Integer goodsCost;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02442Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02442Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	private Boolean	updProtectFlag	;
	private Boolean	authRequestFlg	;
	private Boolean	authCancelFlg	;
	private Boolean	authReplyFlg	;
	private Boolean	socktakeOperationFlg ;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 商品棚卸
	 */
	@SubapplicationScope
	public GoodsStocktakingDto goodsStocktakingDto;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;
//	/**
//	 * 検索条件店舗グループコード　［詳細（会計）以外］
//	 */
//	@SubapplicationScope
//	public String schTenpoGroup;

	/**
	 * 選択中売上区分タブ
	 */
	@PageScope
	public String selectSalesKbnTab;
	/**
	 * 再描画時の表示メッセージID
	 */
	@SubapplicationScope
	public String infoMessageId ;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page02442;

	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg02442;

	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum02442;

	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg02442;

	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg02442;

/*----------------------------------------------*/
/*PDF印刷										*/
/*----------------------------------------------*/

	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";
	/**
	 * チャートtempフォルダー(PDF印刷)
	 */
	@PageScope
	public String tmpFolder = "";

/*----------------------------------------------*/
/*棚卸承認										*/
/*----------------------------------------------*/
	/**
	 * 承認ユーザＩＤ
	 */
	@PageScope
	public String authUserId ;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02442Logic hmma02442Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02442";

	/**
	 * 店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 売上区分タブ名「すべて」
	 */
	public static final String SALES_KBN_TAB_ALL = "salesKbnTabAll";

	/**
	 * 売上区分タブ名「店販」
	 */
	public static final String SALES_KBN_TAB_SELL = "salesKbnTabSell";

	/**
	 * 売上区分タブ名「業務」
	 */
	public static final String SALES_KBN_TAB_WORK = "salesKbnTabWork";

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

		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗グループNOが設定されていない場合はエラーにする
		if(this.schTenpoGroup == null) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//店舗グループ取得
		TenpoGroupDto tgDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
		//店舗グループが取得できなかった場合はエラーにする
		if(tgDto == null) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//店舗名取得
		this.selectTenpoGroupName = tgDto.getTenpoGroupName();

		//選択中売上区分タブが設定されていないとき、すべてを設定
		if(this.selectSalesKbnTab == null)this.selectSalesKbnTab = SALES_KBN_TAB_ALL;

		//棚卸が設定されていないとき取得する
//		if(this.goodsStocktakingDto == null || this.goodsStocktakingDto.getCompanyCd() == null){
			//選択中の単独店舗グループコードから店舗コード取得
			Integer officdCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			//最後の棚卸を取得
			this.goodsStocktakingDto = this.hmma02442Logic.getLastGoodsStocktaking(this.getHansokuUserDto().getCompanyCd(), officdCd);
			//最後が入力中でない場合エラーにする
			if(this.goodsStocktakingDto == null
					|| this.goodsStocktakingDto.getCompanyCd() == null
					|| this.goodsStocktakingDto.getGoodsStocktakingStatusKbn() == null
					|| !HmConst.GOODS_STOCKTAKING_STATUS_KBN_INPUT.equals(this.goodsStocktakingDto.getGoodsStocktakingStatusKbn())){
				throw new Exception(this.labelHelper.getLabelValue("E0000001"));
			}
//		}

		//棚卸開始日時設定
		this.goodsStocktakingDate = this.goodsStocktakingDto.getGoodsStocktakingDate();

		//棚卸前のデータが同期処理で入ってきている場合の対策
		this.hmma02442Logic.updateSync(this.goodsStocktakingDto, this.getHansokuUserDto().getHaUserId());

		//検索
		this.serch(true, true);

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

		if ( null != this.infoMessageId ) {
			FacesMessageUtil.addInfoMessage(this.infoMessageId);
			this.infoMessageId = null ;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		if(this.isTenpo()){
			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02442Items){
				this.pageLimit02442Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
				for (FormListDto item :this.pageLimit02442Items) {
					String val = item.getValue() ;
					if ( this.allDataCnt <= Integer.parseInt(val) ) {
						this.setPageLimit(val) ;
						break ;
					}
				}
				this.doMoveSelfPage();
			}
		}

		//棚卸が入力中でない場合エラーにする（完了や中止後に戻ってきた場合の対策）
		if(this.goodsStocktakingDto == null
				|| this.goodsStocktakingDto.getCompanyCd() == null
				|| this.goodsStocktakingDto.getGoodsStocktakingStatusKbn() == null
				|| !HmConst.GOODS_STOCKTAKING_STATUS_KBN_INPUT.equals(this.goodsStocktakingDto.getGoodsStocktakingStatusKbn())){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		return null;
	}

	/**
	 * 棚卸完了ボタン
	 * @return
	 */
	public Class<?> doComplete(){

		//変更されているデータを保存する
		this.hmma02442Logic.updateList(this.goodsStocktakingDetailsItems, this.getHansokuUserDto().getHaUserId());

		//棚卸を完了する
		this.hmma02442Logic.completeGoodsStocktaking(this.getHansokuUserDto(), this.goodsStocktakingDto);

		return Hmma02444Page.class;
	}

	/**
	 * 棚卸保存ボタン
	 * @return
	 */
	public Class<?> doSuspension(){

		//変更されているデータを保存する
		this.hmma02442Logic.updateList(this.goodsStocktakingDetailsItems, this.getHansokuUserDto().getHaUserId());

		return Hmma02440Page.class;
	}

	/**
	 * 棚卸中止ボタン
	 * @return
	 */
	public Class<?> doCancel(){

		//変更されているデータを保存する
		this.hmma02442Logic.updateList(this.goodsStocktakingDetailsItems, this.getHansokuUserDto().getHaUserId());

		this.hmma02442Logic.cancelGoodsStocktaking(this.getHansokuUserDto(), this.goodsStocktakingDto);

		return Hmma02440Page.class;
	}

	/**
	 * 売上区分タブ選択
	 * @return
	 */
	public Class<?> doSelectSalesKbnTab(){
		//変更されているデータを保存する
		this.hmma02442Logic.updateList(this.goodsStocktakingDetailsItems, this.getHansokuUserDto().getHaUserId());

		//再検索
		this.serch(true, false);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		//変更されているデータを保存する
		this.hmma02442Logic.updateList(this.goodsStocktakingDetailsItems, this.getHansokuUserDto().getHaUserId());

		//検索
		this.serch(false, false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {
		this.hmma02442Logic.updateList(this.goodsStocktakingDetailsItems, this.getHansokuUserDto().getHaUserId());

		FormListDto formListDto =
			this.pageLimit02442Items.get( this.pageLimit02442Index );

		this.pageLimit02442 = formListDto.getValue();

		//再検索
		this.serch(true, false);

		return null;
	}

	/**
	 * 在庫管理表（ＣＳＶ形式）の印刷
	 * @return
	 * @throws Exception
	 */
	public Class<?> doCsvPrint() throws Exception{
		try {
			List<String[]> csv = new ArrayList<String[]>();

//			List<Map<String, String>> columnInfoList = this.hmma02442Logic.getColumnInfo() ;
//
//			// ＣＳＶタイトルの設定（基本的にＤＢのコメント情報より取得）
//			Map<String, Integer> columnList = new HashMap<String, Integer>() ;	// <カラム,出力順番>
//			columnList.put("goods_sales_kbn",			0) ;
//			columnList.put("goods_name",				1) ;
//			columnList.put("goods_group_name",			2) ;
//			columnList.put("goods_stock_calc_cnt",		3) ;
//			columnList.put("goods_stock_cnt",			4) ;
//
//			int cnt = 0 ;
//			String[] array = new String[columnList.size()];
//			for (int i=0 ; i < columnInfoList.size() ; i++) {
//				Map<String, String> columnInfo	= columnInfoList.get(i) ;
//				String columnName		=columnInfo.get("columnname") ;
//				String columnComment	=columnInfo.get("columncomment") ;
//				if ( true == columnList.containsKey(columnName) ){
//					cnt = columnList.get(columnName) ;
//					StringTokenizer stringToken = new StringTokenizer(columnComment, "\n") ;
//					String titleName = stringToken.nextToken() ;
//					array[cnt] = titleName ;
//				}
//			}

			// 原価閲覧権限
			this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);

			int cnt = 0 ;
			String[] array = new String[11];
			array[cnt++] = "商品区分";
			array[cnt++] = "商品コード";
			array[cnt++] = "商品名";
			array[cnt++] = "商品グループ";
			array[cnt++] = "システム在庫数";
			array[cnt++] = "システム在庫金額";
			if(this.authBrowseCost){
				array[cnt++] = "システム在庫原価";
			}
			array[cnt++] = "在庫数";
			array[cnt++] = "在庫金額";
			if(this.authBrowseCost){
				array[cnt++] = "在庫原価";
			}
			array[cnt++] = "備考";
			csv.add(array) ;

			//
			// DBよりデータを取得します
			//
			Integer officdCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			GoodsStocktakingDto goodsStocktakingItem = this.hmma02442Logic.getLastGoodsStocktaking(this.getHansokuUserDto().getCompanyCd(), officdCd);
			//全データ取得
			List<GoodsStocktakingDetailsDto> goodsStocktakingDetailsAllItems = this.hmma02442Logic.selectList(goodsStocktakingItem, this.selectSalesKbnTab, 0, 0);
			for (int i = 0 ; i < goodsStocktakingDetailsAllItems.size() ; i++) {
				GoodsStocktakingDetailsDto data = goodsStocktakingDetailsAllItems.get(i) ;
//				array = new String[columnList.size()];
				array = new String[11];

				cnt = 0 ;
				String salesKbn = "";
				if(HmConst.GOODS_SALES_KBN_SELL.equals(data.getGoodsSalesKbn()))salesKbn		= "店販";
				else if(HmConst.GOODS_SALES_KBN_WORK.equals(data.getGoodsSalesKbn()))salesKbn	= "業務";
				array[cnt++] = salesKbn ;
				array[cnt++] = data.getGdsPublicGoodsCd() ;
				array[cnt++] = data.getGoodsName() ;
				array[cnt++] = data.getGoodsGroupName() ;
				array[cnt++] = String.valueOf(data.getGoodsStockCalcCnt()) ;
				if(HmConst.GOODS_SALES_KBN_WORK.equals(data.getGoodsSalesKbn())){
					array[cnt++] = "-" ;
				}else{
					array[cnt++] = String.valueOf(data.getGoodsStockMoney()) ;
				}
				if(this.authBrowseCost){
					array[cnt++] = String.valueOf(data.getGoodsStockCost()) ;
				}
				array[cnt++] = String.valueOf(data.getGoodsStockCnt()) ;

				Integer goodsStockMoney = data.getGoodsStockCnt() * data.getGoodsPrice();
				Integer goodsStockCost = data.getGoodsStockCnt() * data.getGoodsCost();

				if(HmConst.GOODS_SALES_KBN_WORK.equals(data.getGoodsSalesKbn())){
					array[cnt++] = "-" ;
				}else{
					array[cnt++] = String.valueOf(goodsStockMoney) ;
				}
				if(this.authBrowseCost){
					array[cnt++] = String.valueOf(goodsStockCost) ;
				}
				array[cnt++] = data.getGoodsStockNote();

				csv.add(array) ;
			}

			//
			// CSVファイルをダウンロードします
			//
			OutputStream out		= response.getOutputStream();
			Writer writer			= new OutputStreamWriter(out,"Shift_JIS");
			CSVWriter csvWriter		= new CSVWriter(writer);

			// HTTPヘッダ設定
			this.response.setContentType( "binary/octet-stream" );
			this.response.setHeader("content-disposition", "attachment; filename=\"" + "goods_stock_table_" + GrDate.getSysDateTimeStr("yyyyMMddHms") + ".csv" + "\"");
			// CSVデータ出力
			csvWriter.writeAll(csv);
			facesContext.responseComplete();

			// クローズ
			csvWriter.close();
			writer.close();
			out.close();
		} catch (FileNotFoundException e) {
			// Fileオブジェクト生成時の例外捕捉
			e.printStackTrace();
		} catch (IOException e) {
			// BufferedWriterオブジェクトのクローズ時の例外捕捉
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * 棚卸リスト印刷
	 * @return
	 * @throws Exception
	 */
	public Class<?> doPdfPrint() throws Exception{

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.GOODS_LIST_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		this.pdfPrintFlg = true;

		Integer officdCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		GoodsStocktakingDto goodsStocktakingItem = this.hmma02442Logic.getLastGoodsStocktaking(this.getHansokuUserDto().getCompanyCd(), officdCd);

		// 原価閲覧権限
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);

		this.hmma02442Logic.createGoodsStocktakingListPdf(goodsStocktakingItem, this.tmpFolder, false, true, this.authBrowseCost);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		this.initialize();

		return null;
	}

	/**
	 * 商品一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02400() {

		return Hmma02400Page.class;
	}

	/**
	 * 棚卸画面遷移
	 * @return
	 */
	public Class<?> doHmma02441(){
		return Hmma02441Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02442 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02442;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02442;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02442 = pageLimit;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		// 原価閲覧権限
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}

	/**
	 * 商品入出庫入力一時テーブルリスト取得
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg, final boolean firstCallFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02442Logic.selectCntList(this.goodsStocktakingDto, this.selectSalesKbnTab);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//棚卸明細の取得（ページ単位）
		if (firstCallFlg) {
			this.dispCntTo = this.allDataCnt ;
		}
		this.goodsStocktakingDetailsItems = this.hmma02442Logic.selectList(this.goodsStocktakingDto, this.selectSalesKbnTab, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

		String reqUserId	= "" ;
		String authUserId	= "" ;
		this.updProtectFlag = false ;
		for(GoodsStocktakingDetailsDto goodsStocktakingDetailsItem : this.goodsStocktakingDetailsItems) {
			if ( true == goodsStocktakingDetailsItem.getUpdProtect() ) {
				this.updProtectFlag = true ;
				reqUserId	= goodsStocktakingDetailsItem.getReqUser() ;	// 前提条件：他の管理商品も同じ依頼者である事
				authUserId	= goodsStocktakingDetailsItem.getAuthUser() ;	// 前提条件：他の管理商品も同じ承認者である事
				break ;
			}
		}

		if (this.updProtectFlag) {
			// 承認モード
			String nowUserId	= this.getHansokuUserDto().getHaUserId() ;
			if ( nowUserId.equals(authUserId) ) {
				// 現ユーザが承認者の場合
				this.authRequestFlg			= false ;
				this.authCancelFlg			= false ;
				this.authReplyFlg			= true ;
				this.socktakeOperationFlg	= true ;
			} else if ( nowUserId.equals(reqUserId) ) {
				// 現ユーザが依頼者の場合
				this.authRequestFlg			= false ;
				this.authCancelFlg			= true ;
				this.authReplyFlg			= false ;
				this.socktakeOperationFlg	= false ;
			} else if ( null == authUserId ) {
				// 承認ユーザが未指定の場合
				this.authRequestFlg			= false ;
				this.authCancelFlg			= false ;
				this.authReplyFlg			= false ;
				this.socktakeOperationFlg	= true ;
			} else {
				// 現ユーザが承認者・依頼者以外の場合
				this.authRequestFlg			= false ;
				this.authCancelFlg			= false ;
				this.authReplyFlg			= false ;
				this.socktakeOperationFlg	= false ;
			}
		} else {
			// 作業モード
			this.authRequestFlg			= true ;
			this.authCancelFlg			= false ;
			this.authReplyFlg			= false ;
			this.socktakeOperationFlg	= true ;
		}
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {
		this.page = this.page02442 == null ? 0 : this.page02442;
		this.clkPrevFlg = this.clkPrevFlg02442 == null ? false : this.clkPrevFlg02442;
		this.clkNextFlg = this.clkNextFlg02442 == null ? false : this.clkNextFlg02442;
//		this.clkPrevBlockFlg = this.clkPrevBlockFlg02442 == null ? false : this.clkPrevBlockFlg02442;
//		this.clkNextBlockFlg = this.clkNextBlockFlg02442 == null ? false : this.clkNextBlockFlg02442;
		this.clkLastFlg = this.clkLastFlg02442 == null ? false : this.clkLastFlg02442;
		this.lastPageNum = this.lastPageNum02442 == null ? 0 : this.lastPageNum02442;

		this.page02442 = null;
		this.clkPrevFlg02442 = null;
		this.clkNextFlg02442 = null;
//		this.clkPrevBlockFlg02442 = null;
//		this.clkNextBlockFlg02442 = null;
		this.clkLastFlg02442 = null;
		this.lastPageNum02442 = null;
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
	 * 対象商品0件の場合true、それ以外false
	 * @return
	 */
	public boolean isGoodsStocktakingDetailsItemsZero(){
		if(this.goodsStocktakingDetailsItems == null || this.goodsStocktakingDetailsItems.size() == 0)return true;
		return false;
	}

	/**
	 * 売上区分タブ「すべて」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabAllFlg(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_ALL)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「店販」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabSellFlg(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_SELL)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「業務」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabWorkFlg(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_WORK)) return true;
		else return false;
	}

	/**
	 * 承認依頼
	 * @return
	 * @throws Exception
	 */
	public Class<?> doAuthRequest() {
		if (null != this.authUserId) {
			//変更されているデータを保存する
			this.hmma02442Logic.updateList(this.goodsStocktakingDetailsItems, this.getHansokuUserDto().getHaUserId());

			boolean ret = this.hmma02442Logic.checkStockNote(this.goodsStocktakingDto, Hmma02440Page.SALES_KBN_TAB_ALL) ;

			if ( true == ret ) {
				// 承認の設定
				this.hmma02442Logic.setAuthMode(this.goodsStocktakingDto.getCompanyCd(), this.goodsStocktakingDto.getOfficeCd(), this.goodsStocktakingDto.getGoodsStocktakingNo(), this.getHansokuUserDto().getHaUserId(), this.authUserId, this.schTenpoGroup) ;

				// 棚卸リスト情報が更新されているため再取得する
				this.goodsStocktakingDto = this.hmma02442Logic.getLastGoodsStocktaking(this.goodsStocktakingDto.getCompanyCd(), this.goodsStocktakingDto.getOfficeCd());

				// 再描画後のメッセージＩＤの設定
				this.infoMessageId = "Iapp1244" ;

				return Hmma02442Page.class;
			} else {
				// 在庫数変更時に備考欄に変更理由が記載されていないの場合
				FacesMessageUtil.addErrorMessage("Eapp1292");

				return null ;
			}
		} else {
			return Hmma02442Page.class;
		}
	}

	/**
	 * 承認取消
	 * @return
	 * @throws Exception
	 */
	public Class<?> doAuthCancel() {
		// 承認の取消
		this.hmma02442Logic.unsetAuthMode(this.goodsStocktakingDto.getCompanyCd(), this.goodsStocktakingDto.getOfficeCd(), this.goodsStocktakingDto.getGoodsStocktakingNo(), this.getHansokuUserDto().getHaUserId()) ;

		// 棚卸リスト情報が更新されているため再取得する
		this.goodsStocktakingDto = this.hmma02442Logic.getLastGoodsStocktaking(this.goodsStocktakingDto.getCompanyCd(), this.goodsStocktakingDto.getOfficeCd());

		// 再描画後のメッセージＩＤの設定
		this.infoMessageId = "Iapp1246" ;

		return Hmma02442Page.class;
	}

	/**
	 * 承認確認
	 * @return
	 * @throws Exception
	 */
	public Class<?> doAuthReply() {
		// 承認の確認
		this.hmma02442Logic.confAuthMode(this.goodsStocktakingDto.getCompanyCd(), this.goodsStocktakingDto.getOfficeCd(), this.goodsStocktakingDto.getGoodsStocktakingNo(), this.getHansokuUserDto().getHaUserId()) ;

		// 棚卸リスト情報が更新されているため再取得する
		this.goodsStocktakingDto = this.hmma02442Logic.getLastGoodsStocktaking(this.goodsStocktakingDto.getCompanyCd(), this.goodsStocktakingDto.getOfficeCd());

		// 再描画後のメッセージＩＤの設定
		this.infoMessageId = "Iapp1249" ;

		return this.doComplete();
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsStocktakingDetailsRowStyleClass() {
		return (this.goodsStocktakingDetailsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02442','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02442','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02442','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02442','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02442Form:pageLimit02442Items:" + this.pageLimit02442Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02442Items.get( this.pageLimit02442Index );

		if( null == this.pageLimit02442 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02442 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 売上区分タブ「すべて」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabAllStyleClass(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_ALL)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabSellStyleClass(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_SELL)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「業務」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabWorkStyleClass(){
		if(this.selectSalesKbnTab.equals(SALES_KBN_TAB_WORK)) return "stay";
		else return "";
	}

	/**
	 * 商品名のマスのクラス指定
	 * @return
	 */
	public String getGoodsNameTdStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsStocktakingDetailsItems.get(this.goodsStocktakingDetailsIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsStocktakingDetailsItems.get(this.goodsStocktakingDetailsIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsStocktakingDetailsItems.get(this.goodsStocktakingDetailsIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtUses";
		}
		return "";
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsStocktakingDetailsItems.get(this.goodsStocktakingDetailsIndex).getGoodsSalesKbn())){
			return "itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsStocktakingDetailsItems.get(this.goodsStocktakingDetailsIndex).getGoodsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsStocktakingDetailsItems.get(this.goodsStocktakingDetailsIndex).getGoodsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}

	/**
	 * 棚卸し明細が業務商品か否か
	 * @return
	 */
	public boolean isGoodsWork(){
		if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsStocktakingDetailsItems.get(this.goodsStocktakingDetailsIndex).getGoodsSalesKbn())){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 棚卸作業ボタンのの有効無効化
	 * @return
	 */
	public boolean isStocktakeOperationFlg(){
		return this.socktakeOperationFlg ;
	}

	/**
	 * 「承認依頼」ボタンのの有効無効化
	 * @return
	 */
	public boolean isAuthRequestFlg(){
		return this.authRequestFlg ;
	}

	/**
	 * 「承認取消」ボタンのの有効無効化
	 * @return
	 */
	public boolean isAuthCancelFlg(){
		return this.authCancelFlg ;
	}

	/**
	 * 「承認確認」ボタンのの有効無効化
	 * @return
	 */
	public boolean isAuthReplyFlg(){
		return this.authReplyFlg ;
	}

	/**
	 * 在庫管理コメントのclassダイナミックプロパティ
	 * @return
	 */
	public String getNoteFlg() {
		return "article noBorder";
	}

	/**
	 * 棚卸し明細が業務商品か否か
	 * @return
	 */
	public boolean isDeltaGoodsStockCntDisp(){
		return true;
	}
}
