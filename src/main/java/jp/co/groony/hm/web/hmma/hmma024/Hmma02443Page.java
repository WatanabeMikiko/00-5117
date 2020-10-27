/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsStocktakingDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 在庫管理（棚卸-過去の棚卸一覧）
 * @author shirokawa
 *
 */
public class Hmma02443Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 商品棚卸リスト
	 */
	@PageScope
	public List<GoodsStocktakingDto> goodsStocktakingItems;
	/**
	 * 商品棚卸インデックス
	 */
	@PageScope
	public Integer goodsStocktakingIndex;
	/**
	 * 商品一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 棚卸完了日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/M/d")
	public Timestamp goodsStocktakingDate;
	/**
	 * 棚卸作業者
	 */
	@PageScope
	public String goodsStocktakingTantouName;
	/**
	 * 棚卸承認日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/M/d")
	public Timestamp authDate;
	/**
	 * 棚卸承認者
	 */
	@PageScope
	public String authUserName;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02443Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02443Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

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
	public Integer page02443;

	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg02443;

	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum02443;

	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg02443;

	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg02443;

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
	public transient Hmma02443Logic hmma02443Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02443";

	/**
	 * 店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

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
		if(this.schTenpoGroup == null) throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//店舗グループ取得
		TenpoGroupDto tgDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
		//店舗グループが取得できなかった場合はエラーにする
		if(tgDto == null) throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//店舗名取得
		this.selectTenpoGroupName = tgDto.getTenpoGroupName();

		//検索
		this.serch(true);

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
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
		//権限設定
		this.setAuthority();

		if(this.isTenpo()){
			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02443Items){
				this.pageLimit02443Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}
		}

		return null;
	}

	/**
	 * 棚卸完了リスト印刷ボタン
	 * @return
	 */
	public Class<?> doPdfPrint() throws Exception{

		GoodsStocktakingDto gsDto = this.goodsStocktakingItems.get(this.goodsStocktakingIndex);

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.GOODS_LIST_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		this.pdfPrintFlg = true;
		
		// 原価閲覧権限
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);

		this.hmma02443Logic.createGoodsStocktakingListPdf(gsDto, this.tmpFolder, true, true, this.authBrowseCost);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;

	}

	/**
	 * 棚卸完了リスト出力ボタン
	 * @return
	 */
	public Class<?> doCsvPrint() throws Exception{

		GoodsStocktakingDto gsDto = this.goodsStocktakingItems.get(this.goodsStocktakingIndex);

		// 原価閲覧権限
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);

		this.hmma02443Logic.createExportFile(gsDto, this.tmpFolder, true, true, this.authBrowseCost);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder +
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
			} else {
//					System.out.println("user cancelled....");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		//検索
		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02443Items.get( this.pageLimit02443Index );

		this.pageLimit02443 = formListDto.getValue();

		//再検索
		this.serch(true);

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
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02443 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02443;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02443;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02443 = pageLimit;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		// 原価閲覧権限
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}

	/**
	 * 棚卸リスト取得
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg){

		//会社コード取得
		Integer companyCd = this.getHansokuUserDto().getCompanyCd();
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02443Logic.selectCntList(companyCd, officeCd);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//棚卸の取得（ページ単位）
		this.goodsStocktakingItems = this.hmma02443Logic.selectList(companyCd, officeCd, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {
		this.page = this.page02443 == null ? 0 : this.page02443;
		this.clkPrevFlg = this.clkPrevFlg02443 == null ? false : this.clkPrevFlg02443;
		this.clkNextFlg = this.clkNextFlg02443 == null ? false : this.clkNextFlg02443;
//		this.clkPrevBlockFlg = this.clkPrevBlockFlg02443 == null ? false : this.clkPrevBlockFlg02443;
//		this.clkNextBlockFlg = this.clkNextBlockFlg02443 == null ? false : this.clkNextBlockFlg02443;
		this.clkLastFlg = this.clkLastFlg02443 == null ? false : this.clkLastFlg02443;
		this.lastPageNum = this.lastPageNum02443 == null ? 0 : this.lastPageNum02443;

		this.page02443 = null;
		this.clkPrevFlg02443 = null;
		this.clkNextFlg02443 = null;
//		this.clkPrevBlockFlg02443 = null;
//		this.clkNextBlockFlg02443 = null;
		this.clkLastFlg02443 = null;
		this.lastPageNum02443 = null;
	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class<?> doDelete()throws Exception {

		//データ削除
		int cnt = this.hmma02443Logic.deleteGoods(this.goodsStocktakingItems);

		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.serch(true);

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


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsStocktakingRowStyleClass() {
		return (this.goodsStocktakingIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 棚卸完了リスト出力ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoCsvPrintLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02443Form:goodsStocktakingItems:" + this.goodsStocktakingIndex + ":doCsvPrint');submitcount--;";

	}

	/**
	 * 棚卸完了リスト印刷ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoPdfPrintLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02443Form:goodsStocktakingItems:" + this.goodsStocktakingIndex + ":doPdfPrint');";

	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02443','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02443','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02443','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02443','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02443Form:pageLimit02443Items:" + this.pageLimit02443Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02443Items.get( this.pageLimit02443Index );

		if( null == this.pageLimit02443 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02443 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

}
