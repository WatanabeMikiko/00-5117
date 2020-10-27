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

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsInManagementDetailsDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 在庫管理（商品入庫管理）
 * @author kubota
 *
 */
public class Hmma02449Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 一覧画面の検索キー（商品名）
	 */
	@PageScope
	public String schGoodsName02449;

	/**
	 * 商品入庫管理テーブルリスト
	 */
	@SubapplicationScope
	public List<GoodsInManagementDetailsDto> goodsInManagementItems;	// goodsInManagementDetailsItemsにするとisGoodsInManagementDetailsItemsZeroが正しく返却されなくなるため左記の変数名とする

	/**
	 * 商品一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;

	/**
	 * 商品入庫管理テーブルインデックス
	 */
	@PageScope
	public Integer goodsInManagementIndex;

	/**
	 * 日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/M/d HH:mm")
	public Timestamp regDate;

	/**
	 * 入庫種別
	 */
	@PageScope
	public String goodsInOpeName;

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
	 * 在庫数(現状)
	 */
	@PageScope
	public Integer goodsStockBeforeCnt;

	/**
	 * 入庫数(予定)
	 */
	@PageScope
	public Integer goodsInPlanCnt;

	/**
	 * 入庫数(実績)
	 */
	@PageScope
	public Integer goodsInResultCnt;

	/**
	 * 入庫数(累計)
	 */
	@PageScope
	public Integer goodsInResultSum;

	/**
	 * 欠品数(実績)
	 */
	@PageScope
	public Integer goodsStockoutCnt;

	/**
	 * 欠品数(累計)
	 */
	@PageScope
	public Integer goodsStockoutSum;

	/**
	 * 入庫残数
	 */
	@PageScope
	public Integer goodsInBackorderCnt;

	/**
	 * 在庫数(入庫後)
	 */
	@PageScope
	public Integer goodsStockAfterCnt;

	/**
	 * 承認対象選択有無
	 */
	@PageScope
	public Boolean goodsAuthTarget;

	/**
	 * 情報更新許可有無
	 */
	@SubapplicationScope
	public Boolean updProtect;

	@SubapplicationScope
	public Boolean	updProtectFlag	;
	@SubapplicationScope
	public Boolean	authRequestFlg	;
	@SubapplicationScope
	public Boolean	authCancelFlg	;
	@SubapplicationScope
	public Boolean	authReplyFlg	;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02449Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02449Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 権限店舗グループ区分
	 */
	@PageScope
	public String kengenTenpoGroupKbn;
	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;
	/**
	 * 選択店舗グループ区分
	 */
	@PageScope
	public String selectTenpoGroupKbn;
	/**
	 * 選択中商品区分タブ
	 */
	@SubapplicationScope
	public String selectSalesKbnTab02449;
	/**
	 * 再描画時の表示メッセージID
	 */
	@SubapplicationScope
	public String infoMessageId ;
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page02449;
	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg02449;
	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum02449;
	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg02449;

	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg02449;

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
/*入庫承認										*/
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
	public transient Hmma02449Logic hmma02449Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02449";
	/**
	 * 店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;
	/**
	 * 商品区分タブ名「すべて」
	 */
	public static final String SALES_KBN_TAB_ALL 	= "salesKbnTabAll";
	/**
	 * 商品区分タブ名「店販」
	 */
	public static final String SALES_KBN_TAB_SELL	= "salesKbnTabSell";
	/**
	 * 商品区分タブ名「業務」
	 */
	public static final String SALES_KBN_TAB_WORK	= "salesKbnTabWork";
	/**
	 * logger
	 */
//	private static Logger clog = Logger.getLogger(Hmma02449Page.class);

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" + GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" + this.getHansokuUserDto().getCompanyCd() + "_" + this.getHansokuUserDto().getHaUserId() + "_" + GrStr.getRandomStr();
		}

		//店舗グループセット
		this.initTenpoGroup(false);

		//選択中商品区分タブが設定されていないとき、すべてを設定
		if(this.selectSalesKbnTab02449 == null) {
			this.selectSalesKbnTab02449 = SALES_KBN_TAB_ALL;
		}

		if(GrStr.isBlank(this.sortType02440)){
			//デフォルトソートは商品名の昇順
			this.sortType02440 = HmConst.SORT_GOODSNAME_ASC;
		}

		// 商品追加から復帰した場合に入庫管理テーブルへ商品を追加する
		if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma0244B.html") ){
			//セッションID取得
			String sessionId = this.request.getRequestedSessionId();
			//オフィスコード取得
//			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			//入庫管理テーブルへ商品を追加する
			this.hmma02449Logic.addGoodsInManagementDetailsFromGoodsSelectTemp(sessionId, HmConst.POS_SERVER_TERM_ID, this.getHansokuUserDto());
		}

		// 入庫完了商品（入庫残数ゼロ）の管理リストからの削除
		Integer companyCd	= this.getHansokuUserDto().getCompanyCd() ;
		Integer officeCd	= this.getOfficeCd();	//オフィスコード取得
		this.hmma02449Logic.deleteGoodsInBackorderCntZeroItems(companyCd, officeCd);

		//検索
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
		//レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){
			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02449Items){
				this.pageLimit02449Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}
		}

		return null;
	}

	/**
	 * 店舗グループ選択
	 * @return
	 */
	public Class<?> doSelectTenpoGroup(){

		//店舗グループセット
		this.initTenpoGroup(true);	// 全店を対象に含めるためfalseをtrueに変更する(2014.3.17 kubota)

		//商品区分タブにすべてを設定
		this.selectSalesKbnTab02449 = SALES_KBN_TAB_ALL;

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 商品区分タブ選択
	 * @return
	 */
	public Class<?> doSelectSalesKbnTab(){
		//変更されているデータを保存する
		this.hmma02449Logic.updateInputList(this.goodsInManagementItems, this.getHansokuUserDto().getHaUserId());

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		//変更されているデータを保存する
		this.hmma02449Logic.updateInputList(this.goodsInManagementItems, this.getHansokuUserDto().getHaUserId());

		//検索
		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		//レコード更新許可フラグが可(false)の場合
		if (!this.updProtectFlag) {
			// 入庫承認選択を全クリアーする
			for(GoodsInManagementDetailsDto gioitDto : this.goodsInManagementItems){
				gioitDto.setGoodsAuthTarget(false) ;
			}
			//変更されているデータを保存する
			this.hmma02449Logic.updateInputList(this.goodsInManagementItems, this.getHansokuUserDto().getHaUserId());
		}

		FormListDto formListDto = this.pageLimit02449Items.get( this.pageLimit02449Index );
		this.pageLimit02449 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate(){
		//変更されているデータを保存する
//		this.hmma02449Logic.updateInputList(this.goodsInManagementItems, this.getHansokuUserDto().getHaUserId());

		return Hmma02442Page.class;
	}

	/**
	 * 在庫管理表（ＰＤＦ形式）の印刷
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

		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();

		List<GoodsInManagementDetailsDto> goodsInManagementDetailsAllItems =
				this.hmma02449Logic.getItemsGoodsManagement(
						sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd,
						this.selectSalesKbnTab02449, this.getHansokuUserDto().getHaUserId(),
						this.schGoodsName02449, 0, this.allDataCnt, null);

		//入力中の一時データを注文リスト明細リストの形に変換してPDFを作成する
		this.hmma02449Logic.createGoodsInManagementTablePdf( officeCd, goodsInManagementDetailsAllItems, this.tmpFolder);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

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

			List<Map<String, String>> columnInfoList = this.hmma02449Logic.getColumnInfo() ;
			String[] array = new String[columnInfoList.size()];

			// ＣＳＶタイトルの設定（基本的にＤＢのコメント情報より取得）
			Map<String, Integer> columnList = new HashMap<String, Integer>() ;	// <カラム,出力順番>
			columnList.put("goods_id",					0) ;
			columnList.put("goods_name",				1) ;
			columnList.put("goods_sales_kbn",			2) ;
			array[3]	= "在庫数(実在)" ;
			columnList.put("goods_order_cnt",			4) ;
			columnList.put("goods_in_cnt",				5) ;
			columnList.put("goods_stockout_cnt",		6) ;
			array[7]	= "在庫数(入庫後)" ;
			array[8]	= "承認有無" ;

			int cnt = 0 ;
			for (int i=0 ; i < columnInfoList.size() ; i++) {
				Map<String, String> columnInfo	= columnInfoList.get(i) ;
				String columnName		=columnInfo.get("columnname") ;
				String columnComment	=columnInfo.get("columncomment") ;
				if ( true == columnList.containsKey(columnName) ){
					cnt = columnList.get(columnName) ;
					StringTokenizer stringToken = new StringTokenizer(columnComment, "\n") ;
					String titleName = stringToken.nextToken() ;
					array[cnt] = titleName ;
				}
			}
			csv.add(array) ;

			//
			// DBよりデータを取得します
			//
			//オフィスコード取得
			Integer officeCd = this.getOfficeCd();
			//セッションID取得
			String sessionId = this.request.getRequestedSessionId();
			//全データ取得
			List<GoodsInManagementDetailsDto> goodsInManagementDetailsAllItems =
					this.hmma02449Logic.getItemsGoodsManagement(
							sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd,
							this.selectSalesKbnTab02449, this.getHansokuUserDto().getHaUserId(),
							this.schGoodsName02449, 0, this.allDataCnt, null);
			for (int i = 0 ; i < goodsInManagementDetailsAllItems.size() ; i++) {
				GoodsInManagementDetailsDto data = goodsInManagementDetailsAllItems.get(i) ;
				array = new String[columnInfoList.size()];

				cnt = 0 ;
				array[cnt++] = data.getGoodsId() ;															// 0
				array[cnt++] = data.getGoodsName() ;														// 1
				String salesKbn = "";
				if(HmConst.GOODS_SALES_KBN_SELL.equals(data.getGoodsSalesKbn()))salesKbn		= "店販";
				else if(HmConst.GOODS_SALES_KBN_WORK.equals(data.getGoodsSalesKbn()))salesKbn	= "業務";
				array[cnt++] = salesKbn ;																	// 2
				array[cnt++] = String.valueOf(data.getGoodsStockBeforeCnt()) ;								// 3
				array[cnt++] = String.valueOf(data.getGoodsInPlanCnt()) ;									// 4
				array[cnt++] = String.valueOf(data.getGoodsInResultCnt()) ; 								// 5
				array[cnt++] = String.valueOf(data.getGoodsStockoutCnt()) ;									// 6
				array[cnt++] = String.valueOf(data.getGoodsStockAfterCnt()) ;								// 7
				if ( null != data.getAuthUser()) {
					array[cnt++] = "○" ;																	// 8
				} else {
					array[cnt++] = "×" ;																	// 8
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
			this.response.setHeader("content-disposition", "attachment; filename=\"" + "goods_in_management_table_" + GrDate.getSysDateTimeStr("yyyyMMddHms") + ".csv" + "\"");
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
	 * 商品追加
	 * @return
	 * @throws Exception
	 */
	public Class<?> doAddGoods() throws Exception{
		return Hmma0244BPage.class;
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
	 * 棚卸画面遷移
	 * @return
	 */
	public Class<?> doHmma02442(){
		if(GrStr.isBlank(this.pageLimit02442))this.pageLimit02442 = Integer.valueOf(this.getIniPageLimit()).toString();
		return Hmma02442Page.class;
	}

	/**
	 * 過去の棚卸一覧画面遷移
	 * @return
	 */
	public Class<?> doHmma02443(){
		if(GrStr.isBlank(this.pageLimit02443))this.pageLimit02443 = Integer.valueOf(this.getIniPageLimit()).toString();
		return Hmma02443Page.class;
	}

	/**
	 * 適正在庫設定画面遷移
	 * @return
	 */
	public Class<?> doHmma02445(){
		if(GrStr.isBlank(this.pageLimit02445))this.pageLimit02445 = Integer.valueOf(this.getIniPageLimit()).toString();
		return Hmma02445Page.class;
	}

	/**
	 * 注文リスト一覧画面遷移
	 * @return
	 */
	public Class<?> doHmma02446(){
		if(GrStr.isBlank(this.pageLimit02446))this.pageLimit02446 = Integer.valueOf(this.getIniPageLimit()).toString();
		return Hmma02446Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02449 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02449;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02449;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02449 = pageLimit;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchNormal() {
		//変更されているデータを保存する
		this.hmma02449Logic.updateInputList(this.goodsInManagementItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.serch(true);
		return null;
	}

	/**
	 * 商品入出庫入力一時テーブルリスト取得
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg){

		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();

		this.updProtectFlag = false ;
		String reqUserId	= "" ;
		String authUserId	= "" ;
		GoodsInManagementDetailsDto gimdDto =
				this.hmma02449Logic.getItemsGoodsManagementOne(this.getHansokuUserDto().getCompanyCd(), officeCd);
		if ( gimdDto != null && true == gimdDto.getUpdProtect() ) {
			this.updProtectFlag = true ;
			reqUserId	= gimdDto.getReqUser() ;	// 前提条件：他の管理商品も同じ依頼者である事
			authUserId	= gimdDto.getAuthUser() ;	// 前提条件：他の管理商品も同じ承認者である事
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		if (this.updProtectFlag) {
			// 承認モード
			this.allDataCnt =
					this.hmma02449Logic.getCntGoodsManagement(
							this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab02449, this.schGoodsName02449, "TRUE");
		} else {
			// 作業モード
			this.allDataCnt =
					this.hmma02449Logic.getCntGoodsManagement(
							this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab02449, this.schGoodsName02449, null);
		}

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();

		// 商品一覧の取得（ページ単位）
		if (this.updProtectFlag) {
			// 承認モード
			this.goodsInManagementItems =
					this.hmma02449Logic.getItemsGoodsManagement(
							sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd,
							this.selectSalesKbnTab02449, this.schGoodsName02449, this.getHansokuUserDto().getHaUserId(),
							this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1, "TRUE");
		} else {
			// 作業モード
			this.goodsInManagementItems =
					this.hmma02449Logic.getItemsGoodsManagement(
							sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd,
							this.selectSalesKbnTab02449, this.schGoodsName02449, this.getHansokuUserDto().getHaUserId(),
							this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1, null);
		}

		if (this.updProtectFlag) {
			// 承認モード
			String nowUserId	= this.getHansokuUserDto().getHaUserId() ;
			if ( nowUserId.equals(authUserId) && nowUserId.equals(reqUserId) ) {
				// 現ユーザが承認者兼依頼者
				this.authRequestFlg				= false ;
				this.authCancelFlg				= true ;
				this.authReplyFlg				= true ;
			} else if ( nowUserId.equals(authUserId) ) {
				// 現ユーザが承認者
				this.authRequestFlg				= false ;
				this.authCancelFlg				= false ;
				this.authReplyFlg				= true ;
			} else if ( null == reqUserId || nowUserId.equals(reqUserId) ) {
				// 現ユーザが依頼者
				this.authRequestFlg				= false ;
				this.authCancelFlg				= true ;
				this.authReplyFlg				= false ;
			} else {
				// 現ユーザが承認者・依頼者以外
				this.authRequestFlg				= false ;
				this.authCancelFlg				= false ;
				this.authReplyFlg				= false ;
			}
		} else {
			// 作業モード
			this.authRequestFlg				= true ;
			this.authCancelFlg				= false ;
			this.authReplyFlg				= false ;
		}
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {
		this.page = this.page02449 == null ? 0 : this.page02449;
		this.clkPrevFlg = this.clkPrevFlg02449 == null ? false : this.clkPrevFlg02449;
		this.clkNextFlg = this.clkNextFlg02449 == null ? false : this.clkNextFlg02449;
		this.clkLastFlg = this.clkLastFlg02449 == null ? false : this.clkLastFlg02449;
		this.lastPageNum = this.lastPageNum02449 == null ? 0 : this.lastPageNum02449;

		this.page02449 = null;
		this.clkPrevFlg02449 = null;
		this.clkNextFlg02449 = null;
		this.clkLastFlg02449 = null;
		this.lastPageNum02449 = null;
	}

	/**
	 * 店舗グループ初期処理
	 * groupFlg:true=グループ単位　false=単独店舗単位
	 */
	private void initTenpoGroup(boolean groupFlg){

		//店舗グループリスト取得
		List<TenpoGroupDto> tenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,										//所属権限グループ表示
					groupFlg, 										//権限内店舗グループ表示
					true);										//権限内単独店舗表示

		//リストが存在しなかった場合NULLを設定してリターン
		if(tenpoGroupItems.size() == 0){
			this.schTenpoGroup = null;
			this.selectTenpoGroupName = null;
			this.kengenTenpoGroupKbn = null;
			return;
		}

		//権限店舗グループ区分セット
		this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();

		//初期店舗グループセット
		TenpoGroupDto selTenpoGroupDto = null;
		if( GrStr.isBlank(this.schTenpoGroup)  ){
			//選択店舗グループがNULLの場合、リストの先頭を設定
			selTenpoGroupDto = tenpoGroupItems.get(0);
		}else{
			//選択店舗グループが設定済みの場合、リスト内に選択店舗グループがあるか検索
			for(TenpoGroupDto tenpoGroupDto : tenpoGroupItems){
				if(this.schTenpoGroup.equals(tenpoGroupDto.getTenpoGroupNo().toString())){
					//リスト内に選択店舗グループがある場合、その店舗を設定
					selTenpoGroupDto = tenpoGroupDto;
					break;
				}
			}
			//リスト内に選択店舗グループがない場合、その店舗グループは選択できないため、リストの先頭を設定
			if(selTenpoGroupDto == null)selTenpoGroupDto = tenpoGroupItems.get(0);
		}

		//選択店舗グループNO設定
		this.schTenpoGroup = selTenpoGroupDto.getTenpoGroupNo().toString();

		//選択店舗グループ名設定
		this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();

		//選択店舗グループ区分設定
		this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();

	}

	/**
	 * オフィスコード取得
	 * @return
	 */
	private Integer getOfficeCd(){
		//選択中の単独店舗グループコードから店舗コード取得
		return this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean isTenpoGroup(){
		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 商品区分タブ「すべて」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabAllFlg(){
		if(this.selectSalesKbnTab02449.equals(SALES_KBN_TAB_ALL)) return true;
		else return false;
	}

	/**
	 * 商品区分タブ「店販」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabSellFlg(){
		if(this.selectSalesKbnTab02449.equals(SALES_KBN_TAB_SELL)) return true;
		else return false;
	}

	/**
	 * 商品区分タブ「業務」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabWorkFlg(){
		if(this.selectSalesKbnTab02449.equals(SALES_KBN_TAB_WORK)) return true;
		else return false;
	}

	/**
	 * 対象商品0件の場合true、それ以外false
	 * @return
	 */
	public boolean isGoodsInManagementItemsZero(){
		if(this.goodsInManagementItems == null || this.goodsInManagementItems.size() == 0)return true;
		return false;
	}

	/**
	 * 承認依頼
	 * @return
	 * @throws Exception
	 */
	public Class<?> doAuthRequest() {
		if (null != this.authUserId) {
			// 指定値が入庫残数を超えていないか確認する
			boolean overCntFlg	= false ;
			boolean nonAuth		= true ;

			boolean goodsInResultCntNull = false;
			boolean goodsStockoutCntNull = false;

			for(GoodsInManagementDetailsDto goodsInManagementItem : this.goodsInManagementItems){
				boolean goodsAuthTarget		= goodsInManagementItem.getGoodsAuthTarget() ;
				if ( true == goodsAuthTarget ) {
					nonAuth = false ;
					Integer goodsInBackorderCnt	= goodsInManagementItem.getGoodsInBackorderCnt() ;
					if ( null != goodsInBackorderCnt && false == goodsInBackorderCnt.equals(0) ) {

						//入庫数(実績)未入力
						if (goodsInManagementItem.getGoodsInResultCnt() == null) {
							goodsInResultCntNull = true;
							break;
						}
						//欠品数(実績)未入力
						if (goodsInManagementItem.getGoodsStockoutCnt() == null) {
							goodsStockoutCntNull = true;
							break;
						}

						int goodsInputTotalCnt = goodsInManagementItem.getGoodsInResultCnt() + goodsInManagementItem.getGoodsStockoutCnt() ;
						if ( goodsInManagementItem.getGoodsInBackorderCnt() < goodsInputTotalCnt ) {
							overCntFlg = true ;
							break ;
						}
					}
				}
			}

			//入庫数(実績)未入力、欠品数(実績)未入力
			if (goodsInResultCntNull || goodsStockoutCntNull) {
				FacesMessageUtil.addErrorMessage("Wapp1318");
				return null;
			}

			if (true == nonAuth) {
				// 承認対象がない場合
				FacesMessageUtil.addErrorMessage("Eapp1299");

				return null ;
			} else if (false == overCntFlg) {
				// 指定値が入庫残数を超えていない場合
				//入庫管理テーブルをユーザー指定値で更新する
				this.hmma02449Logic.updateInputList(this.goodsInManagementItems, this.getHansokuUserDto().getHaUserId());

				//オフィスコード取得
				Integer officeCd = this.getOfficeCd();

				// 承認ユーザ設定
				this.hmma02449Logic.setAuthMode(this.getHansokuUserDto().getCompanyCd(), officeCd, this.getHansokuUserDto().getHaUserId(), this.authUserId, this.schTenpoGroup) ;

				// 再描画後のメッセージＩＤの設定
				this.infoMessageId = "Iapp1244" ;

				return Hmma02449Page.class;
			} else {
				// 指定値が入庫残数を超えている場合
				FacesMessageUtil.addErrorMessage("Eapp1294");

				return null ;
			}
		} else {
			return Hmma02449Page.class;
		}
	}

	/**
	 * 承認取消
	 * @return
	 * @throws Exception
	 */
	public Class<?> doAuthCancel() {
		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();

		// 承認ユーザ設定
		this.hmma02449Logic.unsetAuthMode(this.getHansokuUserDto().getCompanyCd(), officeCd, this.getHansokuUserDto().getHaUserId()) ;

		// 再描画後のメッセージＩＤの設定
		this.infoMessageId = "Iapp1246" ;

		return Hmma02449Page.class;
	}

	/**
	 * 承認確認
	 * @return
	 * @throws Exception
	 */
	public Class<?> doAuthReply() {
		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();

		// 承認ユーザ設定
		this.hmma02449Logic.confAuthMode(this.getHansokuUserDto().getCompanyCd(), officeCd, this.getHansokuUserDto().getHaUserId()) ;

		// 再描画後のメッセージＩＤの設定
		this.infoMessageId = "Iapp1250" ;

		return Hmma02449Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsInOutInputTempRowStyleClass() {
		return (this.goodsInManagementIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 印刷オンクリック
	 * @return
	 */
	public String getDoPdfPrintLinkOnclick(){
		return 	"linkSubmit('includeChildBody:hmma02449Form:orderListItems:" + 0 + ":doPdfPrint');";
	}

	/**
	 * 商品インポートボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02404Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02404")){
			return true;
		}
		return false;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02449','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02449','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02449','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02449','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02449Form:pageLimit02449Items:" + this.pageLimit02449Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02449Items.get( this.pageLimit02449Index );

		if( null == this.pageLimit02449 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02449 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 商品区分タブ「すべて」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabAllStyleClass(){
		if(this.selectSalesKbnTab02449.equals(SALES_KBN_TAB_ALL)) return "stay";
		else return "";
	}

	/**
	 * 商品区分タブ「店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabSellStyleClass(){
		if(this.selectSalesKbnTab02449.equals(SALES_KBN_TAB_SELL)) return "stay";
		else return "";
	}

	/**
	 * 商品区分タブ「業務」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabWorkStyleClass(){
		if(this.selectSalesKbnTab02449.equals(SALES_KBN_TAB_WORK)) return "stay";
		else return "";
	}

	/**
	 * 商品名のマスのクラス指定
	 * @return
	 */
	public String getGoodsNameTdStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsInManagementItems.get(this.goodsInManagementIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsInManagementItems.get(this.goodsInManagementIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsInManagementItems.get(this.goodsInManagementIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtUses";
		}
		return "";
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsInManagementItems.get(this.goodsInManagementIndex).getGoodsSalesKbn())){
			return "itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsInManagementItems.get(this.goodsInManagementIndex).getGoodsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsInManagementItems.get(this.goodsInManagementIndex).getGoodsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}

	/**
	 * 商品IDソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortAscStyle(){
		return true == HmConst.SORT_GOODSID_ASC.equals( this.sortType02440 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品IDソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsIdSortDescStyle(){
		return true == HmConst.SORT_GOODSID_DESC.equals( this.sortType02440 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){
		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02440 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){
		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02440 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class<?> doDelete()throws Exception {
		if (true != this.authReplyFlg) {
			//データ削除
			int cnt = this.hmma02449Logic.deleteGoods(this.goodsInManagementItems);

			List<Object> olist = new ArrayList<Object>();
			olist.add(cnt);
			FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

			//再検索 ※削除ボタン押下時は常に1ページ目を表示。
			this.serch(true);
		} else {
			FacesMessageUtil.addInfoMessage("Iapp0015");
		}

		return null;
	}

	/**
	 * 「承認依頼」ボタンのの有効無効化
	 * @return
	 */
	public boolean isAuthRequestFlg(){
		if (null != this.authRequestFlg) {
			return this.authRequestFlg ;
		} else {
			return false ;
		}
	}

	/**
	 * 「承認取消」ボタンのの有効無効化
	 * @return
	 */
	public boolean isAuthCancelFlg(){
		if (null != this.authCancelFlg) {
			return this.authCancelFlg ;
		} else {
			return false ;
		}
	}

	/**
	 * 「承認確認」ボタンのの有効無効化
	 * @return
	 */
	public boolean isAuthReplyFlg(){
		if (null != this.authReplyFlg) {
			return this.authReplyFlg ;
		} else {
			return false ;
		}
	}

	/**
	 * 「すべて承認」ボタンの有効無効化
	 * @return
	 */
	public String getauthAllItemStyleClass(){
		if ( true == updProtectFlag ) {
			return "btn_s btn_check_7c_s fleft disable" ;
		} else {
			return "btn_s btn_check_7c_s fleft" ;
		}
	}

	/**
	 *  商品名ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameTpTitle() {
		return this.goodsInManagementItems.get(this.goodsInManagementIndex).getGoodsName();
	}
}
