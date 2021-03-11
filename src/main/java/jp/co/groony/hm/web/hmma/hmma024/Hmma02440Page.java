/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsInOutInputTempDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsInOutInputTempDto;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;
import jp.co.groony.hm.dto.GoodsStocktakingDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 在庫管理（入出庫）
 * @author shirokawa
 *
 */
public class Hmma02440Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 一覧画面の検索キー（商品名）
	 */
	@PageScope
	public String schGoodsName02440;

	/**
	 * 一覧画面の表示期間（開始）
	 */
	@SubapplicationScope
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doSerchGoodsList")
	public Timestamp searchFromDate;

	/**
	 * 一覧画面の表示期間（終了）
	 */
	@SubapplicationScope
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doSerchGoodsList")
	public Timestamp searchToDate;

	/**
	 * 一覧画面の検索キー（仕入先コードリスト）
	 */
	@PageScope
	public List<FormListDto> schSupplierCdItems;
	/**
	 * 一覧画面の検索キー（仕入先コード）
	 */
	@PageScope
	public Integer schSupplierCd;

	/**
	 * 商品入出庫入力一時テーブルリスト
	 */
	@PageScope
	public List<GoodsInOutInputTempDto> goodsInOutInputTempItems;

	/**
	 * 商品入出庫入力一時テーブルインデックス
	 */
	@PageScope
	public Integer goodsInOutInputTempIndex;

	/**
	 * (4)商品コード
	 */
	@PageScope
	public String goodsCd;

	/**
	 * 商品ID
	 */
	@PageScope
	public String goodsId;

	/**
	 * (6)商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 繰越数
	 */
	@PageScope
	public Integer gsdGoodsStockCnt;

	/**
	 * (10)入庫総数
	 */
	@PageScope
	public Integer goodsInCnt;

	/**
	 * (16)販売数
	 */
	@PageScope
	public Integer goodsOutSalesCnt;

	/**
	 * (17)調整出庫数（現状値または変更後の値）
	 */
	@PageScope
	public Integer goodsOutDisposalCnt;

	/**
	 * (17)調整出庫数（変更前の値）
	 */
	@PageScope
	public Integer goodsOutDisposalCntOld;

	/**
	 * (13+14)移動入庫総数（＝店舗間移動入庫数＋商品区分移動入庫数）
	 */
	@PageScope
	public Integer goodsInMoveCnt;

	/**
	 * (13)店舗間移動入庫数（現状値または変更後の値）
	 */
	@PageScope
	public Integer goodsInMoveOffice;

	/**
	 * (14)商品区分移動入庫数（現状値または変更後の値）
	 */
	@PageScope
	public Integer goodsInMoveSales;

	public Integer nowGoodsOutCnt;

	/**
	 * (18+19)移動出庫総数（＝店舗間移動出庫数＋商品区分移動出庫数）
	 */
	@PageScope
	public Integer goodsOutMoveCnt;

	/**
	 * (18)店舗間移動出庫数（現状値または変更後の値）
	 */
	@PageScope
	public Integer goodsOutMoveOffice;

	public Integer todayGoodsOutCnt;

	/**
	 * (19)商品区分移動出庫数（現状値または変更後の値）
	 */
	@PageScope
	public Integer goodsOutMoveSales;

	/**
	 * (24)在庫数(理論)
	 */
	@PageScope
	public Integer goodsStockCnt;

	/**
	 * (25)在庫数(適正)
	 */
	@PageScope
	public Integer goodsProperStockCnt;

	/**
	 * 在庫金額
	 */
	@NumberConverter(pattern="#,##0")
	@PageScope
	public Integer goodsStockMoney;

	/**
	 * 在庫原価
	 */
	@NumberConverter(pattern="#,##0")
	@PageScope
	public Integer goodsStockCost;

	/**
	 * 売上区分
	 */
	@PageScope
	public String goodsSalesKbn;

	/**
	 * 注文リスト追加選択有無
	 */
	@PageScope
	public Boolean goodsOrderTarget;

	/**
	 * 仕入先名
	 */
	@PageScope
	public String supplierName;

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * (月次棚卸用)出力年月日
	 */
	public String targetYMD = null;

	/**
	 * (月次棚卸用)通し番号 開始
	 */
	public Integer startNo = 0;
	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * 商品出庫フラグ
	 */
	public boolean moveGoodsFlag;

	/**
	 * (26)商品グループコード
	 */
	@PageScope
	public String goodsGroup;

	/**
	 * (27)商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 一覧画面の検索　商品グループ名
	 */
	@PageScope
	public String schGoodsGroupName;

	/**
	 * 検索用　商品グループ名
	 */
	@PageScope
	public List<FormListDto> schGoodsGroupNameItems;

	/**
	 * 検索用　商品グループ名
	 */
	@PageScope
	public Integer schGoodsGroupNameIndexs;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02440Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02440Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 前回の棚卸が存在するか
	 */
	@PageScope
	public boolean goodsStocktakingFlg;

	/**
	 * 前回棚卸日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/M/d")
	public Timestamp goodsStocktakingDate;

	/**
	 * 前回棚卸担当名（販促ユーザー名）
	 */
	@PageScope
	public String goodsStocktakingTantouName;

	/**
	 * 在庫金額(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer goodsStockMoneyTotal;

	/**
	 * 在庫原価(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer goodsStockCostTotal;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 再描画時の表示メッセージID
	 */
	@SubapplicationScope
	public String infoMessageId ;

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
//	/**
//	 * 検索条件店舗グループコード　［詳細（会計）以外］
//	 */
//	@SubapplicationScope
//	public String schTenpoGroup;

	/**
	 * 選択中売上区分タブ
	 */
	@SubapplicationScope
	public String selectSalesKbnTab02440;

	/**
	 * 権限-在庫の入出庫
	 */
	@PageScope
	public boolean authGoodsInOut;
	/**
	 * 権限-棚卸
	 */
	@PageScope
	public boolean authGoodsInv;
	/**
	 * コメントボックス表示
	 */
	@PageScope
	public boolean visibleCommentBox;
	/**
	 * 入出庫操作の禁止フラグ（期間検索時に利用、true:禁止 false:許可）
	 */
	@PageScope
	public boolean protectGoodsInOut ;

	/**
	 * 商品入出庫入力一時テーブルリスト
	 */
	@PageScope
	public transient GoodsInOutInputTempDao goodsInOutInputTempDao ;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

	/**
	 * 一括出庫用選択商品リスト
	 */
	@SubapplicationScope
	public List<GoodsInOutInputTempDto> selectedGdsInOutInputItems;

	/**
	 * 一括出庫の途中保存データ読み込み判別フラグ
	 * （true:途中保存を読み込んだ false;途中保存を読み込んでない）
	 */
	@SubapplicationScope
	public boolean hasGoodsOutListLoaded;
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page02440;

	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg02440;

	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum02440;

	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg02440;

	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg02440;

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
	/*商品移動										*/
	/*----------------------------------------------*/
	@PageScope
	public String movingDirection ;	// 移動報告
	@PageScope
	public String moveGoodsCode ;	// 商品コード
	@PageScope
	public String moveGoodsKbn ;	// 商品区分
	@PageScope
	public String movePlaceFlg ;	// 移動場所種別（商品区分間/店舗間）
	@PageScope
	public String moveFromPlace ;	// 移動元商品識別情報
	@PageScope
	public String moveToPlace ;		// 移動先商品識別情報

	public Integer moveGoodsCnt ;	// 移動数

	@PageScope
	public String moveGoodsTime ;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02440Logic hmma02440Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02440";

	/**
	 * 店舗グループ共通ロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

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

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmma02440Page.class);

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

		//仕入先リストの所得
		this.schSupplierCdItems =
			this.hmma02440Logic.getSupplierList(this.getHansokuUserDto().getCompanyCd());

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

		//店舗グループセット
		this.initTenpoGroup(true);

		//商品入出庫入力用の一時データを作成する
		this.hmma02440Logic.insertInputList(this.request.getRequestedSessionId(), this.getHansokuUserDto(), this.getOfficeCd(), null, null);

		//選択中売上区分タブが設定されていないとき、すべてを設定
		if(this.selectSalesKbnTab02440 == null)this.selectSalesKbnTab02440 = SALES_KBN_TAB_ALL;

		if(GrStr.isBlank(this.sortType02440)){
			//デフォルトソートは商品名の昇順
			this.sortType02440 = HmConst.SORT_GOODSNAME_ASC;
		}

		//前回の棚卸を設定
		this.setLastGoodsStocktaking();

		String viewId = GrFile.getFnameFromUrl(this.previousViewId) ;
		if ( true != viewId.toLowerCase().startsWith("hmma02440") ) {
			// 注文リスト追加対象選択の取消し
			this.goodsInOutInputTempDao.updateResetGoodsOrderTarget(this.request.getRequestedSessionId(), this.getHansokuUserDto().getCompanyCd(), this.getOfficeCd()) ;
		}

		if ( null != this.infoMessageId ) {
			FacesMessageUtil.addInfoMessage(this.infoMessageId);
			this.infoMessageId = null ;
		}

		//注文リスト入力一時保存データ読込フラグ初期化
		this.orderListInputTempSaveDataLoadFlag = false;

		//検索
		this.serch(true);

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

		//権限設定
		this.setAuthority();

		// コメントボックス表示
		this.visibleCommentBox = false;
		if(this.authGoodsInOut || this.authGoodsInv) {
			this.visibleCommentBox = true;
		}

		//店舗グループセット
		this.initTenpoGroup(true);

		if(this.isTenpo()){
			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02440Items){
				this.pageLimit02440Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}
			//オフィスコード取得
			Integer officeCd = this.getOfficeCd();
			//セッションID取得
			String sessionId = this.request.getRequestedSessionId();
			//商品入出庫入力用の一時データが存在しなかった場合、一時データを作成する
			if(!this.hmma02440Logic.isTempData(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd)){
				this.hmma02440Logic.insertInputList(sessionId, this.getHansokuUserDto(), officeCd, null, null);
				this.serch(false);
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

		//前回の棚卸を設定
		this.setLastGoodsStocktaking();

		//商品入出庫入力用の一時データを作成する
		Integer officeCd = this.getOfficeCd() ;
		if (null != officeCd) {
			this.hmma02440Logic.insertInputList(this.request.getRequestedSessionId(), this.getHansokuUserDto(), officeCd, null, null);
		} else {
			clog.error( "[hmma02440Page]" + "店舗グループの選択に対応した店舗が見つかりませんでした" );
		}

		//売上区分タブにすべてを設定
		this.selectSalesKbnTab02440 = SALES_KBN_TAB_ALL;

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 売上区分タブ選択
	 * @return
	 */
	public Class<?> doSelectSalesKbnTab(){
		//変更されているデータを保存する
		this.hmma02440Logic.updateInputList(this.goodsInOutInputTempItems, this.getHansokuUserDto().getHaUserId());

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
		this.hmma02440Logic.updateInputList(this.goodsInOutInputTempItems, this.getHansokuUserDto().getHaUserId());

		//検索
		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {
/*		// 注文リスト選択を全クリアーする
		for(GoodsInOutInputTempDto gioitDto : this.goodsInOutInputTempItems){
			gioitDto.setGoodsOrderTarget(false) ;
		}*/

		//変更されているデータを保存する
		this.hmma02440Logic.updateInputList(this.goodsInOutInputTempItems, this.getHansokuUserDto().getHaUserId());

		FormListDto formListDto =
			this.pageLimit02440Items.get( this.pageLimit02440Index );

		this.pageLimit02440 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 画面データの保存
	 * @return
	 */
	private boolean saveData() {

		//変更されているデータを保存する
		this.hmma02440Logic.updateInputList(this.goodsInOutInputTempItems, this.getHansokuUserDto().getHaUserId());

		//変更されているデータを保存する
		return this.insertGoodsInOut(this.goodsInOutInputTempItems) ;
	}
	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate(){
		// 指定値が入庫残数を超えていないか確認する
//		boolean overCntFlg = false ;
//		for(GoodsInOutInputTempDto goodsInOutInputTempItem : this.goodsInOutInputTempItems){
//			// 在庫数
//			int goodsStockCnt		= goodsInOutInputTempItem.getGoodsStockCnt() ;
//			// 出庫数
//			int goodsOutMoveCnt		= goodsInOutInputTempItem.getGoodsOutMoveCnt() ;		// 出庫数（商品移動, 業務商品消費）
//			int goodsOutDisposalCnt	= goodsInOutInputTempItem.getGoodsOutDisposalCnt() ;	// 調整数
//			// 入庫数
//			int goodsInMoveCnt		= goodsInOutInputTempItem.getGoodsInMoveCnt() ;			// 入庫数（商品移動）
//			// 在庫数を超える出庫がないか確認
//			int goodsCnt = (goodsStockCnt + goodsInMoveCnt) -(goodsOutMoveCnt + goodsOutDisposalCnt) ;
//			if ( goodsCnt < 0 ) {
//				overCntFlg = true ;
//				break ;
//			}
//		}
//
//		if (false == overCntFlg) {

			//変更されているデータを保存する
			boolean stat = saveData();
			if (stat) {
				return Hmma02440Page.class;
			} else {
				return null;
			}
//		} else {
//			// 指定出庫数が在庫数（含む入庫数）を超えている場合
//			FacesMessageUtil.addErrorMessage("Eapp1295");
//
//			return null ;
//		}
	}

	/**
	 * 入出庫情報の追加
	 * @return
	 */
	public boolean insertGoodsInOut(List<GoodsInOutInputTempDto> goodsInOutInputTempItems) {
		// 商品入出庫データ作成対象を抽出する
		Integer cnt = 0;	// addGoodsListの添え字用
		Map<Integer,Map<String, String>> addGoodsList =new HashMap<Integer,Map<String, String>>();
		boolean goodsOutDisposalCntNull = false;
		for(GoodsInOutInputTempDto gioitDto : goodsInOutInputTempItems){
			// 登録時の商品情報を用意する
			Map<String, String> addGoods = new HashMap<String, String>();
			String goodsId			= gioitDto.getGoodsId() ;
			String goodsSalesKbn	= gioitDto.getGoodsSalesKbn() ;
			String goodsName		= gioitDto.getGoodsName() ;
			addGoods.put("goodsId",			goodsId);
			addGoods.put("goodsSalesKbn",	goodsSalesKbn);
			addGoods.put("goodsName",		goodsName);
			addGoods.put("goodsGroup",		gioitDto.getGoodsGroup());
			addGoods.put("goodsGroupName",	gioitDto.getGoodsGroupName());

			if(gioitDto.isGoodsOutDisposalEdit()) {

				//調整数未入力
				if (gioitDto.getGoodsOutDisposalCnt() == null) {
					goodsOutDisposalCntNull = true;
					break;
				}
				// 調整出庫に対する出庫データを登録する
				int newGoodsOutCnt	= gioitDto.getGoodsOutDisposalCnt();
				int oldGoodsOutCnt	= gioitDto.getGoodsOutDisposalCntOld();
				int goodsOutCnt		= newGoodsOutCnt - oldGoodsOutCnt;
				if (0 < goodsOutCnt) {
					addGoods.put("goodsInOutOpe",	Integer.toString(HmConst.GOODS_IN_OUT_OPERATION_OUT_DISPOSAL));
					addGoods.put("goodsOutCnt",		Integer.toString(goodsOutCnt));
					addGoodsList.put(cnt, addGoods) ;
					cnt++ ;
				} else {
					Integer companyCd	= this.getHansokuUserDto().getCompanyCd();
					clog.error( "[hmma02440Page]" + "会社：" + companyCd + "　商品[goodsId:"+goodsId+",goodsSalesKbn:"+goodsSalesKbn+",goodsName:"+goodsName+"]に対する商品入出庫データの調整商品出庫数がマイナス[入力前の値:"+oldGoodsOutCnt+",入力後の値:"+newGoodsOutCnt+"]となっている" );
				}
			}
			addGoods = null ;
		}

		//調整数未入力
		if (goodsOutDisposalCntNull) {
			FacesMessageUtil.addErrorMessage("Wapp1319");
			return false;
		}

		//商品入出庫入力用の一時データから商品入出庫データを作成する
		this.hmma02440Logic.insertGoodsInOut(this.getHansokuUserDto().getCompanyCd(), this.getOfficeCd(), this.getHansokuUserDto().getHaUserId(), addGoodsList);

		return true ;
	}

	/**
	 * 商品移動処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> doMoveGoods() {
		//商品移動数チェック
		if ( null == this.moveGoodsCnt ) {
			return null;
		}
		if ( this.moveGoodsCnt <= 0 ) {
			return null;
		}

		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();

		if ( this.movePlaceFlg.equals(HmConst.GOODS_MOVE_TYPE_SALES) ) {
			// 商品区分間商品移動
			if ( this.moveFromPlace.equals(HmConst.GOODS_SALES_KBN_SELL) ) {
				// 店販から業務へ移動の場合
				int ret = this.hmma02440Logic.moveGoodsSell2Work(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.moveGoodsCode, this.moveGoodsCnt, this.movingDirection, this.getHansokuUserDto().getHaUserId());
				if (1 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1287");
				} else if (2 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1287");
				} else if (3 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1288");
				} else if (4 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1288");
				} else if (5 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1298");
				} else if (0 == ret) {
					//商品入出庫入力用の一時データを作成する
					this.hmma02440Logic.insertInputList(sessionId, this.getHansokuUserDto(), officeCd, null, null);
					this.serch(false);
					FacesMessageUtil.addInfoMessage("Iapp1242");
				}
			} else if ( this.moveFromPlace.equals(HmConst.GOODS_SALES_KBN_WORK) ) {
				// 業務から店販へ移動の場合
				int ret = this.hmma02440Logic.moveGoodsWork2Sell(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.moveGoodsCode, this.moveGoodsCnt, this.movingDirection, this.getHansokuUserDto().getHaUserId());
				if (1 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1287");
				} else if (2 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1287");
				} else if (3 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1288");
				} else if (4 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1288");
				} else if (5 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1298");
				} else if (0 == ret) {
					this.hmma02440Logic.insertInputList(sessionId, this.getHansokuUserDto(), officeCd, null, null);
					this.serch(false);
					FacesMessageUtil.addInfoMessage("Iapp1242");
				}
			}
		} else if ( this.movePlaceFlg.equals(HmConst.GOODS_MOVE_TYPE_SHOP) ) {
			// 店舗間商品移動
			if ( this.movingDirection.equals("out") ) {
				// 自店舗から他店舗へ移動の場合
				int ret = this.hmma02440Logic.moveGoodsSelf2Other(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.moveGoodsKbn, this.moveGoodsCode, this.moveGoodsCnt, this.moveFromPlace, this.moveToPlace, this.getHansokuUserDto().getHaUserId());
				if (1 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp0001");
				} else if (2 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp0001");
				} else if (3 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1288");
				} else if (4 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1288");
				} else if (5 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1289");
				} else if (0 == ret) {
					this.hmma02440Logic.insertInputList(sessionId, this.getHansokuUserDto(), officeCd, null, null);
					this.serch(false);
					FacesMessageUtil.addInfoMessage("Iapp1242");
				}
			} else if ( this.movingDirection.equals("in") ) {
				// 他店舗から自店舗へ移動の場合
				FacesMessageUtil.addErrorMessage("Eapp1290");
			}
		} else if ( this.movePlaceFlg.equals(HmConst.GOODS_MOVE_TYPE_USE) ) {
			// 業務商品消費
			if ( this.movingDirection.equals("out") ) {
				// 消費（出庫）の場合
				int ret = this.hmma02440Logic.useGoodsWork(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.moveGoodsCode, this.moveGoodsCnt, this.getHansokuUserDto().getHaUserId());
				if (2 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp0001");
				} else if (3 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1291");
				} else if (4 == ret) {
					FacesMessageUtil.addErrorMessage("Eapp1291");
				} else if (0 == ret) {
					this.hmma02440Logic.insertInputList(sessionId, this.getHansokuUserDto(), officeCd, null, null);
					this.serch(false);
					FacesMessageUtil.addInfoMessage("Iapp1243");
				}
			} else if ( this.movingDirection.equals("in") ) {
				// 入庫の場合
				FacesMessageUtil.addErrorMessage("Eapp0001");
			}
		} else {
		}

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

			//店舗ｺｰﾄﾞ取得
			Integer officeCd = this.getOfficeCd();

//			List<Map<String, String>> columnInfoList = this.hmma02440Logic.getColumnInfo() ;
//			String[] array = new String[columnInfoList.size()];
			String[] array = new String[14 + (officeCd != 0 ? 1 : 0)];

			// 原価閲覧権限
			this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);

//			// ＣＳＶタイトルの設定（基本的にＤＢのコメント情報より取得）
//			Map<String, Integer> columnList = new HashMap<String, Integer>() ;	// <カラム,出力順番>
//			columnList.put("goods_id",					0) ;
//			columnList.put("goods_name",				1) ;
//			columnList.put("goods_sales_kbn",			2) ;
//			columnList.put("goods_in_cnt",				3) ;
//			columnList.put("goods_in_order_cnt",		4) ;
//			columnList.put("goods_out_disposal_cnt",	5) ;
//			array[6]	= "移動出庫数" ;
//			array[7]	= "移動入庫数" ;
//			array[8]	= "在庫数(理論)" ;
//			columnList.put("goods_proper_stock_cnt",	9) ;
//			array[9]	= "在庫数(理論)" ;
//			array[10]	= "不足数" ;
//			array[11]	= "在庫金額" ;
//			if(this.authBrowseCost){
//				array[12]	= "在庫原価" ;
//			}
//
//			int cnt = 0 ;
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
//			csv.add(array) ;

			int cnt = 0 ;
			array[cnt++] = "商品コード";			//0
			array[cnt++] = "商品名";				//1
			array[cnt++] = "商品区分";				//2
			if(officeCd != 0) {
				array[cnt++] = "仕入先";
			}
			array[cnt++] = "繰越数";				//3
			array[cnt++] = "入庫数";				//4
			array[cnt++] = "店販販売・業務消費数";	//5
			array[cnt++] = "調整数";				//6
			array[cnt++] = "移動出庫数";			//7
			array[cnt++] = "移動入庫数";			//8
			array[cnt++] = "在庫数(理論)";			//9
			array[cnt++] = "不足数";				//10
			array[cnt++] = "適正在庫数";			//11
			array[cnt++] = "在庫金額";				//12
			if(this.authBrowseCost){
				array[cnt++] = "在庫原価";			//13
			}

			csv.add(array) ;

			//
			// DBよりデータを取得します
			//

			//ｾｯｼｮﾝID取得
			String sessionId = this.request.getRequestedSessionId();
			//全ﾃﾞｰﾀ取得

			List<GoodsInOutInputTempDto> goodsInOutInputTempAllItems = this.hmma02440Logic.selectInputList(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab02440, this.schGoodsName02440, this.goodsGroupName,this.schSupplierCd, this.sortType02440, 0, this.allDataCnt, null);
			for (int i = 0 ; i < goodsInOutInputTempAllItems.size() ; i++) {
				GoodsInOutInputTempDto data = goodsInOutInputTempAllItems.get(i) ;
//				array = new String[columnInfoList.size()];
				array = new String[14 + (officeCd != 0 ? 1 : 0)];

				cnt = 0 ;
				array[cnt++] = data.getPublicGoodsCd() ;													//商品ｺｰﾄﾞ
				array[cnt++] = data.getGoodsName() ;														//商品名
				String salesKbn = "";
				if(HmConst.GOODS_SALES_KBN_SELL.equals(data.getGoodsSalesKbn()))salesKbn		= "店販";
				else if(HmConst.GOODS_SALES_KBN_WORK.equals(data.getGoodsSalesKbn()))salesKbn	= "業務";
				array[cnt++] = salesKbn ;																	//商品区分
				if(officeCd != 0) {
					array[cnt++] = data.getSupplierName() ;
				}
				array[cnt++] = String.valueOf(data.getGsdGoodsStockCnt()) ;									//繰越数
				array[cnt++] = String.valueOf(data.getGoodsInCnt()) ;										//入庫数
				array[cnt++] = String.valueOf(data.getGoodsOutSalesCnt()) ;									//店販販売・業務消費数
				array[cnt++] = String.valueOf(data.getGoodsOutDisposalCnt()) ;								//調整数
				array[cnt++] = String.valueOf(data.getGoodsOutMoveCnt()) ;									//移動出庫数
				array[cnt++] = String.valueOf(data.getGoodsInMoveCnt()) ;									//移動入庫数
				array[cnt++] = String.valueOf(data.getGoodsStockCnt()) ;									//在庫数(理論)
				//適正在庫数-在庫数=不足数
				Integer shortCnt = data.getGoodsProperStockCnt() - data.getGoodsStockCnt();
				//マイナスの場合0
				if (shortCnt < 0) shortCnt = 0;
				array[cnt++] = String.valueOf(shortCnt) ;													//不足数
				array[cnt++] = String.valueOf(data.getGoodsProperStockCnt()) ;								//適正在庫数
				if(HmConst.GOODS_SALES_KBN_WORK.equals(data.getGoodsSalesKbn())){							//在庫金額
					array[cnt++] = "-" ;
				}else{
					array[cnt++] = String.valueOf(data.getGoodsStockMoney()) ;
				}
				if(this.authBrowseCost){																	//在庫原価
					array[cnt++] = String.valueOf(data.getGoodsStockCost()) ;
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

		this.serch(false);

		return null;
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

		List<GoodsInOutInputTempDto> goodsInOutInputTempAllItems = this.hmma02440Logic.selectInputList(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab02440, this.schGoodsName, this.goodsGroupName, this.schSupplierCd, this.sortType02440, 0, this.allDataCnt, null);

		// 原価閲覧権限
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);

		//入力中の一時データを注文リスト明細リストの形に変換してPDFを作成する
		this.hmma02440Logic.createGoodsInOutTablePdf( officeCd, goodsInOutInputTempAllItems, this.tmpFolder, this.authBrowseCost);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		this.serch(false);

		return null;
	}

	/**
	 * 注文リストの作成
	 * @return
	 * @throws Exception
	 */
	public Class<?> doCreateOrderList() throws Exception{
		if(GrStr.isBlank(this.pageLimit02447))this.pageLimit02447 = Integer.valueOf(this.getIniPageLimit()).toString();
		this.invokerObject02447 = "Hmma02440Page" ;

		boolean stat = saveData();
		if (stat) {
			this.orderListInputTempSaveDataLoadFlag = false;
			return Hmma02447Page.class;
		} else {
			return null;
		}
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
	 * 入庫管理画面遷移
	 * @return
	 */
	public Class<?> doHmma02449(){
		return Hmma02449Page.class;
	}

	/**
	 * 入出庫変更履歴管理画面遷移
	 * @return
	 */
	public Class<?> doHmma0244A(){
		return Hmma0244APage.class;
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
		this.pageNum02440 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02440;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02440;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02440 = pageLimit;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchGoodsList() {
		if ( null == this.searchFromDate && null == this.searchToDate ) {
			this.serchNormal() ;
		} else {
			this.serchDistance() ;
		}

		return null;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public int serchNormal() {
		//変更されているデータを保存する
		this.hmma02440Logic.updateInputList(this.goodsInOutInputTempItems, this.getHansokuUserDto().getHaUserId());

		if ( true == this.protectGoodsInOut ) {
			// 期間絞込み在庫管理情報一時テーブルのため再作成
			this.hmma02440Logic.insertInputList(this.request.getRequestedSessionId(), this.getHansokuUserDto(), this.getOfficeCd(), null, null);
		}

		//データ検索
		this.serch(true);

		this.protectGoodsInOut = false ;

		return 0 ;
	}

	/**
	 * 期間指定表示ボタン処理
	 */
	public int serchDistance() {
		// 指定期間の開始日
		String fromDate = null ;
		if (null != this.searchFromDate) {
			if (this.goodsStocktakingDate != null && this.searchFromDate.compareTo(this.goodsStocktakingDate) < 0) {
				// 直前の棚卸日より前の日が指定された場合
				FacesMessageUtil.addErrorMessage("Eapp1300");
				return 0 ;
			}

			fromDate = new SimpleDateFormat("yyyy/MM/dd").format(this.searchFromDate) ;
		} else if (this.goodsStocktakingDate != null)  {
			this.searchFromDate = this.goodsStocktakingDate ;
			fromDate = new SimpleDateFormat("yyyy/MM/dd").format(this.searchFromDate) ;
		}

		// 指定期間の開終了日
		String toDate = null ;
		if (null != this.searchToDate) {
			if (this.goodsStocktakingDate != null && this.searchToDate.compareTo(this.goodsStocktakingDate) < 0) {
				// 直前の棚卸日より前の日が指定された場合
				FacesMessageUtil.addErrorMessage("Eapp1297");
				return 0 ;
			}
			toDate	= new SimpleDateFormat("yyyy/MM/dd").format(this.searchToDate) ;
		}

		if (this.searchFromDate != null && this.searchToDate != null) {
			if(this.searchFromDate.compareTo(this.searchToDate) > 0) {
				FacesMessageUtil.addErrorMessage("Wapp124b");
				return 0 ;
			}
		}

		//変更されているデータを保存する
		this.hmma02440Logic.updateInputList(this.goodsInOutInputTempItems, this.getHansokuUserDto().getHaUserId());

		//在庫管理情報一時テーブルの再作成
		this.hmma02440Logic.insertInputList(this.request.getRequestedSessionId(), this.getHansokuUserDto(), this.getOfficeCd(), fromDate, toDate);

		//データ検索
		this.serch(true);

		this.protectGoodsInOut = true ;

		return 0 ;
	}

	/**
	 * 商品IDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsIdSort() {
		//変更されているデータを保存する
		this.hmma02440Logic.updateInputList(this.goodsInOutInputTempItems, this.getHansokuUserDto().getHaUserId());
		// データ検索
		this.sortType02440 = true == HmConst.SORT_GOODSID_ASC.equals( this.sortType02440 ) ? HmConst.SORT_GOODSID_DESC : HmConst.SORT_GOODSID_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 仕入先名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doSupplierNameSort() {
		//変更されているデータを保存する
		this.hmma02440Logic.updateInputList(this.goodsInOutInputTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType02440 = HmConst.SORT_SUPPLIERNAME_ASC.equals(this.sortType02440) ? HmConst.SORT_SUPPLIERNAME_DESC : HmConst.SORT_SUPPLIERNAME_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 商品名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsNameSort() {
		//変更されているデータを保存する
		this.hmma02440Logic.updateInputList(this.goodsInOutInputTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType02440 = HmConst.SORT_GOODSNAME_ASC.equals(this.sortType02440) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 不足数ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsStockShortCntSort() {
		//変更されているデータを保存する
		this.hmma02440Logic.updateInputList(this.goodsInOutInputTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType02440 = HmConst.SORT_GOODS_STOCK_SHORT_CNT_ASC.equals(this.sortType02440) ? HmConst.SORT_GOODS_STOCK_SHORT_CNT_DESC : HmConst.SORT_GOODS_STOCK_SHORT_CNT_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 前回の棚卸の日時と担当者名設定
	 */
	private void setLastGoodsStocktaking(){
		//前回の棚卸を取得
		GoodsStocktakingDto gsDto = this.hmma02440Logic.getLastGoodsStocktakingEnd(this.getHansokuUserDto().getCompanyCd(), this.getOfficeCd());
		//前回の棚卸が存在するか　null以外の時true、nullの時false
		this.goodsStocktakingFlg = gsDto != null;
		//前回の棚卸がある場合、前回棚卸日時と前回棚卸担当名を設定
		if(this.goodsStocktakingFlg){
			//前回棚卸日時
			this.goodsStocktakingDate = gsDto.getGoodsStocktakingDate();
			//前回棚卸担当名（販促ユーザー名）
			this.goodsStocktakingTantouName = gsDto.getGoodsStocktakingTantouName();
		}
	}

	/**
	 * 商品入出庫入力一時テーブルリスト取得
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg){

		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();

		if(officeCd == null || officeCd == 0) {
			if(HmConst.SORT_SUPPLIERNAME_ASC.equals(this.sortType02440) || HmConst.SORT_SUPPLIERNAME_DESC.equals(this.sortType02440)) {
				this.sortType02440 = HmConst.SORT_GOODSNAME_ASC;
			}
			this.schSupplierCd = null;
		}

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02440Logic.selectCntInputList(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab02440, this.schGoodsName02440,this.schGoodsGroupName, this.schSupplierCd);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品グループ名の取得
		this.schGoodsGroupNameItems = new ArrayList<FormListDto>();
		List<Map<String, String>> columnInfoList = this.hmma02440Logic.selectGroupName(this.request.getRequestedSessionId(), this.getHansokuUserDto().getCompanyCd(), this.getOfficeCd());
		for (int i = 0 ; i < columnInfoList.size() ; i++) {
			Map<String, String> columnInfo	= columnInfoList.get(i) ;
			String columnName	= columnInfo.get("groupname");
			String columnComment	= columnInfo.get("groupname");
			if( columnName == null || columnComment == null ) continue;
			this.schGoodsGroupNameItems.add(new FormListDto(columnComment, columnName));
		}

		// 商品一覧の取得（ページ単位）
		this.goodsInOutInputTempItems = this.hmma02440Logic.selectInputList(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd, this.selectSalesKbnTab02440, this.schGoodsName02440, this.schGoodsGroupName,this.schSupplierCd, this.sortType02440, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1, null);
		for( int n = 0; n < this.goodsInOutInputTempItems.size(); n++ ) {
			if( this.goodsInOutInputTempItems.get(n) == null ) continue;
			if( this.goodsInOutInputTempItems.get(n).isMoveGoodsFlag() != this.goodsInOutInputTempItems.get(n).getSaveMoveGoodsFlag() ) {
				this.goodsInOutInputTempItems.get(n).setMoveGoodsFlag(this.goodsInOutInputTempItems.get(n).getSaveMoveGoodsFlag());
			}
		}

		// 在庫金額計、在庫原価計のクリア
		this.goodsStockMoneyTotal = 0;
		this.goodsStockCostTotal = 0;

		for(int i = 0; i < this.goodsInOutInputTempItems.size(); i++){
			this.goodsStockMoneyTotal += this.goodsInOutInputTempItems.get(i).getGoodsStockMoney();
			this.goodsStockCostTotal += this.goodsInOutInputTempItems.get(i).getGoodsStockCost();
		}
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {
		this.page = this.page02440 == null ? 0 : this.page02440;
		this.clkPrevFlg = this.clkPrevFlg02440 == null ? false : this.clkPrevFlg02440;
		this.clkNextFlg = this.clkNextFlg02440 == null ? false : this.clkNextFlg02440;
//		this.clkPrevBlockFlg = this.clkPrevBlockFlg02440 == null ? false : this.clkPrevBlockFlg02440;
//		this.clkNextBlockFlg = this.clkNextBlockFlg02440 == null ? false : this.clkNextBlockFlg02440;
		this.clkLastFlg = this.clkLastFlg02440 == null ? false : this.clkLastFlg02440;
		this.lastPageNum = this.lastPageNum02440 == null ? 0 : this.lastPageNum02440;

		this.page02440 = null;
		this.clkPrevFlg02440 = null;
		this.clkNextFlg02440 = null;
//		this.clkPrevBlockFlg02440 = null;
//		this.clkNextBlockFlg02440 = null;
		this.clkLastFlg02440 = null;
		this.lastPageNum02440 = null;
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

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		// 在庫の入出庫
		this.authGoodsInOut	= this.hmmaCommonLogic.isUserServicePart(this.getHansokuUserDto().getHaUserId(),this.getHansokuUserDto().getCompanyCd(),HmConst.SERVICE_CD_STOCK,HmConst.FUNC_CD_GOODS_ZAIKO_INOUT);
		// 棚卸
		this.authGoodsInv	= this.hmmaCommonLogic.isUserServicePart(this.getHansokuUserDto().getHaUserId(),this.getHansokuUserDto().getCompanyCd(),HmConst.SERVICE_CD_STOCK,HmConst.FUNC_CD_GOODS_INV);
		// 原価閲覧権限
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}

	/**
	 * 不足数を求める
	 * @param gioitDto
	 * @return
	 */
	private Integer calculateGoodsStockShortCnt(GoodsInOutInputTempDto gioitDto){
		//null対策
		if(gioitDto.getGoodsStockCnt() == null || gioitDto.getGoodsProperStockCnt() == null)return 0;

		//適正在庫数-在庫数=不足数
		Integer shortCnt = gioitDto.getGoodsProperStockCnt() - gioitDto.getGoodsStockCnt();
		//マイナスの場合0
		if(shortCnt < 0)return 0;

		return shortCnt;
	}

	/**
	 * 注文再開ボタン
	 */
	public Class<?> doLoadOrderListInputTempSaveData() {

		this.invokerObject02447 = "Hmma02440Page" ;

		this.saveData();

		this.orderListInputTempSaveDataLoadFlag = true;

		return Hmma02447Page.class;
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
	 * 最後の棚卸が入力中か
	 * @return
	 */
	public boolean isLastGoodsStocktakingInput(){
		GoodsStocktakingDto gsDto = this.hmma02440Logic.getLastGoodsStocktaking(this.getHansokuUserDto().getCompanyCd(), this.getOfficeCd());
		if(gsDto != null && gsDto.getGoodsStocktakingStatusKbn() != null && HmConst.GOODS_STOCKTAKING_STATUS_KBN_INPUT.equals(gsDto.getGoodsStocktakingStatusKbn()))return true;
		return false;
	}

	/**
	 * 対象商品0件の場合true、それ以外false
	 * @return
	 */
	public boolean isGoodsInOutInputTempItemsZero(){
		if(this.goodsInOutInputTempItems == null || this.goodsInOutInputTempItems.size() == 0)return true;
		return false;
	}

	/**
	 * 売上区分タブ「すべて」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabAllFlg(){
		if(this.selectSalesKbnTab02440.equals(SALES_KBN_TAB_ALL)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「店販」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabSellFlg(){
		if(this.selectSalesKbnTab02440.equals(SALES_KBN_TAB_SELL)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「業務」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabWorkFlg(){
		if(this.selectSalesKbnTab02440.equals(SALES_KBN_TAB_WORK)) return true;
		else return false;
	}

	/**
	 * 不足数
	 * @return
	 */
	public String getGoodsStockShortCnt(){
		Integer shortCnt = 0 ;
		if (null != this.goodsInOutInputTempIndex) {
			shortCnt = calculateGoodsStockShortCnt(this.goodsInOutInputTempItems.get(this.goodsInOutInputTempIndex));
		}

		if(shortCnt == 0)return "0";
		else return shortCnt.toString();
	}

	/**
	 * 全店の場合true、左記以外はfalse
	 * @return
	 */
	public boolean isAllTenpo(){
		if( this.getOfficeCd() == 0 ){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 全店以外の場合true、左記以外はfalse
	 * @return
	 */
	public boolean isNotAllTenpo(){
		if( this.getOfficeCd() != 0 ){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 注文リスト入力一時保存データが存在するか？
	 * @return
	 */
	public boolean isOrderListInputTempSaveData() {

		//会社コード取得
		Integer companyCd = this.getHansokuUserDto().getCompanyCd();
		//オフィスコード取得
		Integer officeCd = this.getOfficeCd();
		//ユーザID取得
		String haUserId = this.getHansokuUserDto().getHaUserId();

		return this.hmma02440Logic.isOrderListInputTempSaveData(companyCd, officeCd, haUserId);
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsInOutInputTempRowStyleClass() {
		return (this.goodsInOutInputTempIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 印刷オンクリック
	 * @return
	 */
	public String getDoPdfPrintLinkOnclick(){
		return 	"linkSubmit('includeChildBody:hmma02440Form:orderListItems:" + 0 + ":doPdfPrint');";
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
			return "movePage024('02440','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02440','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02440','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02440','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02440Form:pageLimit02440Items:" + this.pageLimit02440Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02440Items.get( this.pageLimit02440Index );

		if( null == this.pageLimit02440 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02440 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		if(this.selectSalesKbnTab02440.equals(SALES_KBN_TAB_ALL)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabSellStyleClass(){
		if(this.selectSalesKbnTab02440.equals(SALES_KBN_TAB_SELL)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「業務」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabWorkStyleClass(){
		if(this.selectSalesKbnTab02440.equals(SALES_KBN_TAB_WORK)) return "stay";
		else return "";
	}

	/**
	 * 商品名のマスのクラス指定
	 * @return
	 */
	public String getGoodsNameTdStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsInOutInputTempItems.get(this.goodsInOutInputTempIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsInOutInputTempItems.get(this.goodsInOutInputTempIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsInOutInputTempItems.get(this.goodsInOutInputTempIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtUses";
		}
		return "";
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsInOutInputTempItems.get(this.goodsInOutInputTempIndex).getGoodsSalesKbn())){
			return "itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsInOutInputTempItems.get(this.goodsInOutInputTempIndex).getGoodsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsInOutInputTempItems.get(this.goodsInOutInputTempIndex).getGoodsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}

	/**
	 * 明細行が業務商品か否か
	 * @return
	 */
	public boolean isGoodsWork(){
		if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsInOutInputTempItems.get(this.goodsInOutInputTempIndex).getGoodsSalesKbn())){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 在庫数と不足数のグラフの緑部分のstyle
	 * @return
	 */
	public String getStockGraphGreenStyle(){
		GoodsInOutInputTempDto gioitDto = this.goodsInOutInputTempItems.get(this.goodsInOutInputTempIndex);

		if(gioitDto.getGoodsStockCnt() <= 0){
			if(gioitDto.getGoodsStockCnt() >= gioitDto.getGoodsProperStockCnt())return "width:125px;";
			else return "width:0px;";
		}

		Float stockCnt = gioitDto.getGoodsStockCnt().floatValue();
		Float shortCnt = calculateGoodsStockShortCnt(gioitDto).floatValue();

		Integer width = Float.valueOf((stockCnt / (stockCnt + shortCnt)) * Float.valueOf(125)).intValue();

		return "width:" + width.toString() + "px;";
	}

	/**
	 * 在庫数と不足数のグラフの緑部分と赤部分の境界線のstyle
	 * @return
	 */
	public String getStockGraphBarStyle(){
		GoodsInOutInputTempDto gioitDto = this.goodsInOutInputTempItems.get(this.goodsInOutInputTempIndex);

		if(gioitDto.getGoodsStockCnt() <= 0)return "display:none;";

		Float stockCnt = gioitDto.getGoodsStockCnt().floatValue();
		Float shortCnt = calculateGoodsStockShortCnt(gioitDto).floatValue();

		Integer width = Float.valueOf((stockCnt / (stockCnt + shortCnt)) * Float.valueOf(125)).intValue();

		if(width == 0 || width == 125)return "display:none;";

		return "left:" + width.toString() + "px;";
	}

	/**
	 * 商品IDソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoGoodsIdSortLinkStyleClass(){
		if(HmConst.SORT_GOODSID_ASC.equals( this.sortType02440)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_GOODSID_DESC.equals( this.sortType02440)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 商品名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoGoodsNameSortLinkStyleClass(){
		if(HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02440)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02440)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 仕入先名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoSupplierNameSortLinkStyleClass(){
		if(HmConst.SORT_SUPPLIERNAME_ASC.equals( this.sortType02440)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SUPPLIERNAME_DESC.equals( this.sortType02440)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 不足数ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoGoodsStockShortCntSortLinkStyleClass(){
		if(HmConst.SORT_GOODS_STOCK_SHORT_CNT_ASC.equals( this.sortType02440)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER + "nowrap";
		}else if(HmConst.SORT_GOODS_STOCK_SHORT_CNT_DESC.equals( this.sortType02440)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER + "nowrap";
		}else{
			return HmConst.CLASS_SORT_SORT01 + "nowrap";
		}
	}

	/**
	 * 在庫管理コメントのclassダイナミックプロパティ
	 * @return
	 */
	public String getGoodsInvCommentStyleClass() {
		if(this.authGoodsInOut && this.authGoodsInv) {
			return "article";
		} else {
			return "article noBorder";
		}
	}

	/**
	 * 出庫ボタンオンクリックイベント
	 * @return
	 */
	public String getMoveGoodsOutOnclick() {
		return "openMoveGoodsDialog('" + this.goodsInOutInputTempIndex + "', 'out');";
	}
	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 日次明細CSVエクスポート
	 * @author n.shinki
	 *
	 * @throws IOException
	 */
	public Class<?> doExport() throws IOException {

		List<GoodsStocktakingDetailsDto> exList = this.hmma02440Logic.selectMonthlyStoktakingCSVInfo(
				this.hansokuUserDto.getCompanyCd(),
				targetYMD);

		this.exportTantouSalesCSV(
				this.tmpFolder,
				exList);
		return null;
	}
	/**
	 * CSVエクスポート
	 * @author n.shinki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	protected void exportTantouSalesCSV(String tmpFolder, List<GoodsStocktakingDetailsDto> srthItems) throws IOException {

		if (srthItems == null || srthItems.size() <= 0) {
			return;
		}

		this.createTantouSalesExportFile(tmpFolder, srthItems);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成（月次棚卸）
	 * @author n.shinki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @throws IOException
	 */
	private void createTantouSalesExportFile(String tmpFolder,  List<GoodsStocktakingDetailsDto> srthItems) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("会計明細日付");
		ttmpLine.add("通し番号");
		ttmpLine.add("区分");
		ttmpLine.add("店舗番号");
		ttmpLine.add("店舗名");
		ttmpLine.add("商品コード");
		ttmpLine.add("商品名");
		ttmpLine.add("棚卸数");
		ttmpLine.add("数量単位");
		ttmpLine.add("単価");
		ttmpLine.add("預り金残高");
		ttmpLine.add("税種別");
		ttmpLine.add("消費税率");
		ttmpLine.add("消費税額");
		ttmpLine.add("");
		ttmpLine.add("");
		ttmpLine.add("");
		ttmpLine.add("");
		ttmpLine.add("");
		ttmpLine.add("");

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;
		Integer seqNo = this.startNo;

		for( GoodsStocktakingDetailsDto dto : srthItems ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行
			//会計明細日付
			tmpLine.add(String.valueOf(this.targetYMD.replaceAll("/","")));
			//通し番号
			tmpLine.add(String.valueOf(String.format("%1$06d",seqNo)));
			seqNo ++;

			//区分
			tmpLine.add(String.valueOf(dto.getKbn()));
			//店舗番号
			if(dto.getOfficeCd() == null) {
				tmpLine.add("");
			} else {
				tmpLine.add(String.valueOf(dto.getOfficeCd()));
			}
			//店舗名
			tmpLine.add(String.valueOf(GrStr.rightPad(dto.getOfficeName(), 32)));
			//商品コード
			if (dto.getKbn().equals(HmConst.KBN_DEPOSIT)) {
				tmpLine.add(String.valueOf(GrStr.conStr(25, " ")));
			} else {
				if(dto.getGoodsCd() == null) {
					tmpLine.add("");
				} else {
					tmpLine.add(String.valueOf(dto.getGoodsCd()));
				}
			}
			//商品名
			tmpLine.add(String.valueOf(GrStr.rightPad(dto.getGoodsName(), 36)));
			//棚卸数
			tmpLine.add(String.valueOf(dto.getGoodsStockCnt()));
			//数量単位
			tmpLine.add(String.valueOf(GrStr.conStr(4, " ")));
			//単価
			tmpLine.add(String.valueOf("0"));
			//預り金残高
			tmpLine.add(String.valueOf("0"));
			//税種別
			tmpLine.add(String.valueOf(dto.getTaxKbn()));
			//消費税率
			tmpLine.add(String.valueOf(dto.getTaxRate()));
			//消費税額
			//消費税 = 預り金残高  * 税率 / (100 + 税率)
			tmpLine.add(String.valueOf(GrNumeric.roundDown(0d * dto.getTaxRate() / (100d + dto.getTaxRate()))));

			//ダミー欄１
			tmpLine.add(String.valueOf(GrStr.conStr(11, " ")));
			//ダミー欄２
			tmpLine.add(String.valueOf(GrStr.conStr(5, " ")));
			//ダミー欄３
			tmpLine.add(String.valueOf(GrStr.conStr(12, " ")));
			//ダミー欄４
			tmpLine.add(String.valueOf(GrStr.conStr(12, " ")));
			//ダミー欄５
			tmpLine.add(String.valueOf(GrStr.conStr(5, " ")));
			//ダミー欄６
			tmpLine.add(String.valueOf(GrStr.conStr(36, " ")));

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}
//	/**
//	 * 日本ビューティ協会か
//	 * @return
//	 */
//	public boolean isJapanBeauty() {
//
//		try {
//			if( this.hmProp.rPropStr(HmConst.JAPAN_BEAUTY_COMPANYCD).equals(this.hansokuUserDto.getCompanyCd().toString()) ) {
//				return true;
//			}
//		} catch (IOException e) {
//			return false;
//		}
//		return false;
//	}
//	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 *  商品名ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameTpTitle() {
		return this.goodsInOutInputTempItems.get(this.goodsInOutInputTempIndex).getGoodsName();
	}

	/**
	 * 入庫一覧出力(CSV形式)
	 * @return
	 * @throws Exception
	 */
	public Class<?> doInCsvOut() throws Exception{
		try {
			List<String[]> csv = new ArrayList<String[]>();
			int cnt = 0 ;
			String[] array = new String[12];

			array[cnt++] = "日付";
			array[cnt++] = "事象";
			array[cnt++] = "商品コード";
			array[cnt++] = "商品名";
			array[cnt++] = "区分\n店販：1\n業務：2";
			array[cnt++] = "店舗名";
			array[cnt++] = "発注数";
			array[cnt++] = "単価";
			array[cnt++] = "発注額";
			array[cnt++] = "税種別\n税別：0\n税込：1";
			array[cnt++] = "消費税率";
			array[cnt++] = "消費税額";
			csv.add(array) ;

			List<Map<String, String>> inCsvList = this.hmma02440Logic.getInCsv(this.hansokuUserDto.getCompanyCd(), this.schTenpoGroup) ;
			for (Map<String, String> lineMap: inCsvList) {

				cnt = 0 ;
				array = new String[12];

				array[cnt++] = lineMap.get("goodsInDate");	//日付
				array[cnt++] = lineMap.get("goodsInOpe");	//事象
				array[cnt++] = lineMap.get("publicGoodsCd");	//商品ｺｰﾄﾞ
				array[cnt++] = lineMap.get("goodsName");	//商品名
				array[cnt++] = lineMap.get("kbn");	//区分(店販:1,業務:2)
				array[cnt++] = lineMap.get("ofName");	//店舗名
				array[cnt++] = lineMap.get("goodsInPlanCnt");	//発注数
				array[cnt++] = lineMap.get("goodsCost");	//単価
				array[cnt++] = lineMap.get("orderValue");	//発注額
				array[cnt++] = lineMap.get("taxKbn");	//税種別(税別:0,税込:1)
				array[cnt++] = lineMap.get("taxRate");	//消費税率
				array[cnt++] = lineMap.get("tax");	//消費税額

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
			this.response.setHeader("content-disposition", "attachment; filename=\"" + "goods_in_" + GrDate.getSysDateTimeStr("yyyyMMddHms") + ".csv" + "\"");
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

		this.serch(false);

		return null;
	}
	/**
	 * 一括出庫画面遷移
	 * @return
	 */
	public Class<?> doMultiMoveGoods() throws SRuntimeException {

		this.selectedGdsInOutInputItems = this.hmma02440Logic.selectedMoveOutGoods(this.goodsInOutInputTempItems);
		if (true == this.selectedGdsInOutInputItems.isEmpty()) {
			throw new SRuntimeException( "Wapp0027" );
		}
		//途中保存データ読み込みでない
		hasGoodsOutListLoaded = false;

		return Hmma0244DPage.class;
	}

	/**
	 * 全店舗所属ユーザであれば一括出庫を表示
	 * @return
	 */
	public boolean isAllTenpoSyozokuUser(){
		if((HmConst.TENPO_GROUP_KBN_ALL.equals(kengenTenpoGroupKbn))){
			return true;
		} else {
			return false;
		}
	}
	/**
	 * 商品グループ名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsGroupNameSort() {
		//変更されているデータを保存する
		this.hmma02440Logic.updateInputList(this.goodsInOutInputTempItems, this.getHansokuUserDto().getHaUserId());
		//データ検索
		this.sortType02440 = HmConst.SORT_GOODS_GROUP_NAME_ASC.equals(this.sortType02440) ? HmConst.SORT_GOODS_GROUP_NAME_DESC : HmConst.SORT_GOODS_GROUP_NAME_ASC;
		this.serch(true);
		return null;
	}

	/**
	 * 一括出庫画面遷移（保存データ読み込み）
	 * @return
	 */
	public Class<?> doMultiMoveGoodsLoad() throws SRuntimeException {

		Integer officeCd = this.getOfficeCd();
		this.selectedGdsInOutInputItems = this.hmma02440Logic.loadMoveOutGoods(this.request.getRequestedSessionId(), this.getHansokuUserDto().getCompanyCd(),officeCd);
		if (true == this.selectedGdsInOutInputItems.isEmpty()) {
			throw new SRuntimeException( "Wapp0028" );
		}
		//途中保存データを読み込み
		hasGoodsOutListLoaded = true;

		return Hmma0244DPage.class;
	}


}
