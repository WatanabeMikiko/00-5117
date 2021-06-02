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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OrderListDetailsDto;
import jp.co.groony.hm.dto.OrderListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 注文リスト一覧
 * @author shirokawa
 *
 */
public class Hmma02446Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 注文リスト一覧
	 */
	@PageScope
	public List<OrderListDto> orderListItems;

	/**
	 * 注文リストインデックス
	 */
	@PageScope
	public Integer orderListIndex;

	/**
	 * 注文リストNo
	 */
	@PageScope
	public Integer orderListNo;

	/**
	 * 作業者
	 */
	@PageScope
	public String tantouName;
	/**
	 * 棚卸承認日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/M/d HH:mm")
	public Timestamp authDate;
	/**
	 * 棚卸承認者
	 */
	@PageScope
	public String authUserName;
	/**
	 * 作成・承認依頼日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/M/d HH:mm")
	public Timestamp reqDate;

	/**
	 * 削除チェック
	 */
	@PageScope
	public boolean delflg;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02446Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02446Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 注文リスト
	 */
	@SubapplicationScope
	public OrderListDto orderListDto;
	/**
	 * 選択オーダー番号
	 */
	@PageScope
	public String selectOrderNo;
	/**
	 * 選択印刷形式
	 */
	@PageScope
	public String selectPrintType;
	/**
	 * 再描画時の表示メッセージID
	 */
	@SubapplicationScope
	public String infoMessageId ;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page02446;

	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg02446;

	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum02446;

	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg02446;

	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg02446;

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
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02446Logic hmma02446Logic;

	/**
	 * 注文リスト取得用
	 */
	public transient Hmma02448Logic hmma02448Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02446";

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

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

		//店舗グループNOが設定されていない場合はエラーにする
		if(this.schTenpoGroup == null) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//店舗グループ取得
		TenpoGroupDto tgDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
		//店舗グループが取得できなかった場合はエラーにする
		if(tgDto == null) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//店舗名取得
		this.selectTenpoGroupName = tgDto.getTenpoGroupName();

		this.serch(true);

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
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){
			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02446Items){
				this.pageLimit02446Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}
		}

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class<?> doDelete()throws Exception {

		//データ削除
		int cnt = this.hmma02446Logic.deleteOrderList(this.orderListItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
	}

	/**
	 * 注文リスト印刷
	 * @return
	 * @throws Exception
	 */
	public Class<?> doPrint() throws Exception{
		Integer orderNo = Integer.valueOf(this.selectOrderNo) ;
		if (this.selectPrintType.equals("csvList")) {
			this.printCsvList(orderNo) ;
		} else if (this.selectPrintType.equals("pdfList")) {
			this.printPdfList(orderNo) ;
		}

		return null;
	}

	/**
	 * 注文リスト印刷
	 * @param orderNo
	 * @return
	 * @throws Exception
	 */
	public void printCsvList(Integer orderNo) throws Exception{
		try {
			List<String[]> csv = new ArrayList<String[]>();

			List<Map<String, String>> columnInfoList = this.hmma02446Logic.getColumnInfo() ;
			String[] array = new String[columnInfoList.size()];

			//権限設定
			this.setAuthority();

			// ＣＳＶタイトルの設定（基本的にＤＢのコメント情報より取得）
			Map<String, Integer> columnList = new HashMap<String, Integer>() ;	// <カラム,出力順番>
			columnList.put("goods_name",				0) ;
			columnList.put("goods_sales_kbn",			1) ;
			columnList.put("goods_group_name",			2) ;
			columnList.put("goods_stock_cnt",			3) ;
			columnList.put("goods_proper_stock_cnt",	4) ;
			columnList.put("supplier_name",				5) ;
			columnList.put("order_cnt",					6) ;
			if(this.authBrowseCost){
				columnList.put("order_goods_cost",		7) ;
			}

			int cnt = 0 ;
			for (int i=0 ; i < columnInfoList.size() ; i++) {
				Map<String, String> columnInfo	= columnInfoList.get(i) ;
				String columnName		=columnInfo.get("columnname") ;
				String columnComment	=columnInfo.get("columncomment") ;
				if ( true == columnList.containsKey(columnName) ){
					cnt = columnList.get(columnName) ;
					StringTokenizer stringToken = new StringTokenizer(columnComment, "\n") ;
					String titleName = stringToken.nextToken() ;
					if(columnName.equals("order_goods_cost")){
						titleName = "原価";
					}
					array[cnt] = titleName ;
				}
			}
			csv.add(array) ;

			//
			// DBよりデータを取得します
			//
			Integer companyCd	= this.getHansokuUserDto().getCompanyCd();
			Integer officeCd	= this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			List<OrderListDetailsDto> orderListDetailsItems = this.hmma02448Logic.selectOrderListDetails(companyCd, officeCd, orderNo, true, 0, 0);
			for (int i = 0 ; i < orderListDetailsItems.size() ; i++) {
				OrderListDetailsDto data = orderListDetailsItems.get(i) ;
				array = new String[columnInfoList.size()];

				cnt = 0 ;
				array[cnt++] = data.getGoodsName() ;
				String salesKbn = "";
				if(HmConst.GOODS_SALES_KBN_SELL.equals(data.getGoodsSalesKbn()))salesKbn		= "店販";
				else if(HmConst.GOODS_SALES_KBN_WORK.equals(data.getGoodsSalesKbn()))salesKbn	= "業務";
				array[cnt++] = salesKbn ;
				array[cnt++] = data.getGoodsGroupName() ;
				array[cnt++] = String.valueOf(data.getGoodsStockCnt()) ;
				array[cnt++] = String.valueOf(data.getGoodsProperStockCnt()) ;
				array[cnt++] = String.valueOf(data.getSupplierName()) ;
				array[cnt++] = String.valueOf(data.getOrderCnt()) ;
				if(this.authBrowseCost){
					array[cnt++] = String.valueOf(data.getOrderGoodsCost()) ;
				}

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
			this.response.setHeader("content-disposition", "attachment; filename=\"" + "order_list_details_" + GrDate.getSysDateTimeStr("yyyyMMddHms") + ".csv" + "\"");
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

		this.pdfPrintFlg = true;
	}

	/**
	 * 注文リスト印刷
	 * @param orderNo
	 * @return
	 * @throws Exception
	 */
	public void printPdfList(Integer orderNo) throws Exception{
		this.pdfPrintFlg = false;
		//権限設定
		this.setAuthority();

		// 選択オーダー番号よりオーダーオブジェクトを決定する
		OrderListDto olDto = null;
		for(OrderListDto orderItem : this.orderListItems) {
			if ( orderNo.equals(orderItem.getOrderListNo()) ) {
				olDto = orderItem ;
				break ;
			}
		}

		if ( null != olDto ) {
			//List<OrderListDetailsDto> oldList = this.hmma02446Logic.selectOrderListDetails(olDto.getCompanyCd(), olDto.getOfficeCd(), olDto.getOrderListNo(), true);
			List<OrderListDetailsDto> oldList = this.hmma02448Logic.selectOrderListDetails(olDto.getCompanyCd(), olDto.getOfficeCd(), olDto.getOrderListNo(), true, 0, 0);

			//tmpフォルダの削除
			String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.GOODS_LIST_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
			GrFile.del(dir);

			//入力中の一時データを注文リスト明細リストの形に変換してPDFを作成する
			if(this.authBrowseCost){
				this.hmma02446Logic.createOrderListBrowseCostPdf( olDto.getOfficeCd(), oldList, this.tmpFolder);
			}else{
				this.hmma02446Logic.createOrderListPdf( olDto.getOfficeCd(), oldList, this.tmpFolder);
			}

			this.pdfPrintFlg = true;

			this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
		}
	}

	/**
	 * 注文リスト閲覧画面へ遷移
	 * @return
	 */
	public Class<?> doHmma02448(){
		this.orderListDto = this.orderListItems.get(this.orderListIndex);
		if(GrStr.isBlank(this.pageLimit02448))this.pageLimit02448 = Integer.valueOf(this.getIniPageLimit()).toString();
		return Hmma02448Page.class;
	}

	/**
	 * 注文リスト作成画面へ遷移
	 * @return
	 */
	public Class<?> doHmma02447(){
		if(GrStr.isBlank(this.pageLimit02447))this.pageLimit02447 = Integer.valueOf(this.getIniPageLimit()).toString();
		this.invokerObject02447 = "Hmma02446Page" ;
		return Hmma02447Page.class;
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
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02446Items.get( this.pageLimit02446Index );

		this.pageLimit02446 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02446 == null ? 0 : this.page02446;
		this.clkPrevFlg = this.clkPrevFlg02446 == null ? false : this.clkPrevFlg02446;
		this.clkNextFlg = this.clkNextFlg02446 == null ? false : this.clkNextFlg02446;
		this.clkLastFlg = this.clkLastFlg02446 == null ? false : this.clkLastFlg02446;
		this.lastPageNum = this.lastPageNum02446 == null ? 0 : this.lastPageNum02446;

		this.page02446 = null;
		this.clkPrevFlg02446 = null;
		this.clkNextFlg02446 = null;
		this.clkLastFlg02446 = null;
		this.lastPageNum02446 = null;

	}

	/**
	 * 注文リスト一覧取得
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		Integer companyCd = this.getHansokuUserDto().getCompanyCd();
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 全件数取得
		this.allDataCnt = this.hmma02446Logic.selectCntByOfficeCd(companyCd, officeCd);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		this.orderListItems = this.hmma02446Logic.selectByOfficeCd(companyCd, officeCd, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);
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
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02446 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02446;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02446;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02446 = pageLimit;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getOrderListRowStyleClass() {
		return (this.orderListIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 印刷オンクリック
	 * @return
	 */
	public String getDoPdfPrintLinkOnclick(){
		return 	"linkSubmit('includeChildBody:hmma02446Form:orderListItems:" + this.orderListIndex + ":doPdfPrint');";
	}

	/**
	 * 印刷オンクリック
	 * @return
	 */
	public String getDoPdfPrintOnclick(){
		return 	"openSelectPrintTypeDialog('" + this.orderListIndex + "');";
	}

	/**
	 * 閲覧オンクリック
	 * @return
	 */
	public String getDoHmma02448LinkOnclick(){
		return 	"linkSubmit('includeChildBody:hmma02446Form:orderListItems:" + this.orderListIndex + ":doHmma02448');";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02446','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02446','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02446Form:pageLimit02446Items:" + this.pageLimit02446Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02446Items.get( this.pageLimit02446Index );

		if( null == this.pageLimit02446 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02446 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 権限設定
	 */
	public void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}

}
