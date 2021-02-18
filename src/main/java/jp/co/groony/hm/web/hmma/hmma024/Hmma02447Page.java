/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OrderListDetailsDto;
import jp.co.groony.hm.dto.OrderListDto;
import jp.co.groony.hm.dto.OrderListInputTempDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 注文リスト作成
 * @author shirokawa
 *
 */
public class Hmma02447Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 注文リスト一覧
	 */
	@SubapplicationScope
	public List<OrderListInputTempDto> orderListInputTempItems;

	/**
	 * 注文リストインデックス
	 */
	@SubapplicationScope
	public Integer orderListInputTempIndex;

	/**
	 * 商品一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;

	/**
	 * 商品コード
	 */
	@PageScope
	public String goodsCd;

	/**
	 * 商品ID
	 */
	@PageScope
	public String goodsId;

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
	 * 在庫数
	 */
	@PageScope
	public Integer goodsStockCnt;

	/**
	 * 注文数
	 */
	@PageScope
	public Integer orderCnt;

	/**
	 * 注文数入力フラグ（入力済：true、未入力：false）
	 */
	@PageScope
	public boolean orderCntInputFlg;

	/**
	 * 仕入先名
	 */
	@PageScope
	public String supplierName;

	/**
	 * 仕入先名フリガナ
	 */
	@PageScope
	public String supplierNameKana;

	/**
	 * 仕入先電話番号
	 */
	@PageScope
	public String supplierTel;

	/**
	 * 仕入先FAX番号
	 */
	@PageScope
	public String supplierFax;

	/**
	 * 仕入先メールアドレス
	 */
	@PageScope
	public String supplierMailAddress;

	/**
	 * 仕入先住所
	 */
	@PageScope
	public String supplierAddress;

	/**
	 * 仕入先リスト
	 */
	@SubapplicationScope
	public List<FormListDto> supplierCdItems;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02447Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02447Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 注文商品原価
	 */
	@PageScope
	public Double orderGoodsCost;

	private Boolean	authRequestFlg		= true ;
	private Boolean	authCancelFlg		= false ;
	private Boolean	orderOperationFlg	= true ;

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

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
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
	public Integer page02447;

	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg02447;

	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum02447;

	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg02447;

	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg02447;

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
/*注文承認										*/
/*----------------------------------------------*/
	/**
	 * 承認ユーザＩＤ
	 */
	@PageScope
	public String authUserId ;

	/**
	 * 承認対象オーダー番号
	 */
	@SubapplicationScope
	public Integer orderListNo ;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02447Logic hmma02447Logic;

	/**
	 * 画面制御（承認スキップ時に承認確認処理を呼び出すため）
	 */
	public transient Hmma02448Logic hmma02448Logic;

	/**
	 * 画面ロジック
	 */
	public transient Hmma02440Logic hmma02440Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02447";

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmma02447Page.class);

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

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();
		//オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		//注文リスト入力用の一時データを作成する
		this.hmma02447Logic.insertInputList(sessionId, this.getHansokuUserDto(), officeCd, this.invokerObject02447, this.orderListInputTempSaveDataLoadFlag);

		//仕入先リストの所得
		this.supplierCdItems = this.hmma02447Logic.getSupplierList(this.getHansokuUserDto().getCompanyCd());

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
			if(null == this.pageLimit02447Items){
				this.pageLimit02447Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}

			//セッションID取得
			String sessionId = this.request.getRequestedSessionId();
			//オフィスコード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			//商品入出庫入力用の一時データが存在しなかった場合、一時データを作成する
			if(!this.hmma02447Logic.isTempData(sessionId, this.getHansokuUserDto().getCompanyCd(), officeCd)){
				this.hmma02447Logic.insertInputList(sessionId, this.getHansokuUserDto(), officeCd, this.invokerObject02447, this.orderListInputTempSaveDataLoadFlag);
				this.serch(false);
			}
		}

		//承認依頼時、バリデーションエラーのポストバックでプロパティが0になっているため取得
		if(allDataCnt == 0 && dispCntFrom == 0 && dispCntTo == 0){
			//セッションID取得
			String sessionId = this.request.getRequestedSessionId();
			//会社コード取得
			Integer companyCd = this.getHansokuUserDto().getCompanyCd();
			//オフィスコード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

			// 全件数取得
			this.allDataCnt = this.hmma02447Logic.selectCntInputList(sessionId, companyCd, officeCd);
			this.setPageMoveInfo(false);
		}

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 保存
	 * @return
	 */
	public Class<?> doUpdate(){

		//変更されているデータを保存する
		this.saveData();

		return Hmma02446Page.class;
	}

	/**
	 * 注文データの保存
	 * @return
	 */
	private Integer saveData(){
		// 仮データを更新
		this.updateList() ;

		// 仮データを正式データとして保存
		Integer orderListNo = this.insertOrderList();

		return orderListNo ;
	}

	/**
	 * 仮データの更新
	 * @return
	 */
	private void updateList(){
		//変更されているデータを保存する
		this.hmma02447Logic.updateInputList(this.orderListInputTempItems, this.getHansokuUserDto().getHaUserId());
	}

	/**
	 * 仮データを正式データへ保存
	 * @return
	 */
	private Integer insertOrderList(){
		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();
		//オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//注文リスト入力一時保存データ読込している場合はデータ削除する
		if(this.orderListInputTempSaveDataLoadFlag) {
			//会社コード取得
			Integer companyCd = this.getHansokuUserDto().getCompanyCd();
			//ユーザID取得
			String haUserId = this.getHansokuUserDto().getHaUserId();

			this.hmma02447Logic.deleteInputListSaveData(companyCd, officeCd, haUserId);
			this.orderListInputTempSaveDataLoadFlag = false;
		}

		//商品入出庫入力用の一時データから商品入出庫データを作成する
		Map<String, Integer> data = this.hmma02447Logic.insertOrderList(sessionId,this.getHansokuUserDto(),officeCd);

		return data.get("orderListNo") ;
	}

	/**
	 * 注文リスト印刷
	 * @return
	 * @throws Exception
	 */
	public Class<?> doPdfPrint() throws Exception{

		this.pdfPrintFlg = false;

		//変更されているデータを保存する
		this.hmma02447Logic.updateInputList(this.orderListInputTempItems, this.getHansokuUserDto().getHaUserId());

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();
		//オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//注文リスト明細リストに変換して取得
		List<OrderListDetailsDto> oldList = this.hmma02447Logic.getOrderListDetailsList(sessionId, this.getHansokuUserDto(), officeCd, true);

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.GOODS_LIST_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//入力中の一時データを注文リスト明細リストの形に変換してPDFを作成する
		if(this.authBrowseCost){
			this.hmma02447Logic.createOrderListBrowseCostPdf( officeCd, oldList, this.tmpFolder);
		}else{
			this.hmma02447Logic.createOrderListPdf( officeCd, oldList, this.tmpFolder);
		}

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * 注文リスト入力用の一時データの注文数をリセットする
	 * @return
	 */
	public Class<?> doOrderCntReset(){

		//仕入先もクリアされるので、変更されているデータを保存する
		this.hmma02447Logic.updateInputList(this.orderListInputTempItems, this.getHansokuUserDto().getHaUserId());

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();
		//オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		//注文リスト入力用の一時データの注文数をリセットする
		this.hmma02447Logic.updateOrderCntReset(sessionId, this.getHansokuUserDto(), officeCd);

		this.serch(false);
		return null;
	}

	/**
	 * 商品追加
	 * @return
	 * @throws Exception
	 */
	public Class<?> doAddGoods() throws Exception{
		//変更されているデータを保存する
		this.hmma02447Logic.updateInputList(this.orderListInputTempItems, this.getHansokuUserDto().getHaUserId());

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
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		//変更されているデータを保存する
		this.hmma02447Logic.updateInputList(this.orderListInputTempItems, this.getHansokuUserDto().getHaUserId());

		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 * @return
	 */
	public Class<?> doSelectPageLimit() {

		//変更されているデータを保存する
		this.hmma02447Logic.updateInputList(this.orderListInputTempItems, this.getHansokuUserDto().getHaUserId());

		FormListDto formListDto =
			this.pageLimit02447Items.get( this.pageLimit02447Index );

		this.pageLimit02447 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 注文リスト一覧に戻る
	 * @return
	 */
	public Class<?> doHmma02446(){
		return Hmma02446Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {

		this.page = this.page02447 == null ? 0 : this.page02447;
		this.clkPrevFlg = this.clkPrevFlg02447 == null ? false : this.clkPrevFlg02447;
		this.clkNextFlg = this.clkNextFlg02447 == null ? false : this.clkNextFlg02447;
		this.clkLastFlg = this.clkLastFlg02447 == null ? false : this.clkLastFlg02447;
		this.lastPageNum = this.lastPageNum02447 == null ? 0 : this.lastPageNum02447;

		this.page02447 = null;
		this.clkPrevFlg02447 = null;
		this.clkNextFlg02447 = null;
		this.clkLastFlg02447 = null;
		this.lastPageNum02447 = null;

	}

	/**
	 * 注文リスト一覧取得
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();
		//会社コード取得
		Integer companyCd = this.getHansokuUserDto().getCompanyCd();
		//オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 全件数取得
		this.allDataCnt = this.hmma02447Logic.selectCntInputList(sessionId, companyCd, officeCd);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		this.orderListInputTempItems = this.hmma02447Logic.selectInputList(sessionId, companyCd, officeCd, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);
	}

	/**
	 * 不足数を求める
	 * @param gioitDto
	 * @return
	 */
	private Integer calculateGoodsStockShortCnt(OrderListInputTempDto olitDto){
		//null対策
		if(olitDto.getGoodsStockCnt() == null || olitDto.getGoodsProperStockCnt() == null)return 0;

		//適正在庫数-在庫数=不足数
		Integer shortCnt = olitDto.getGoodsProperStockCnt() - olitDto.getGoodsStockCnt();
		//マイナスの場合0
		if(shortCnt < 0)return 0;

		return shortCnt;
	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class<?> doDelete()throws Exception {

		//変更されているデータを保存する
		this.hmma02447Logic.updateInputList(this.orderListInputTempItems, this.getHansokuUserDto().getHaUserId());
		//データ削除
		int cnt = this.hmma02447Logic.deleteOrders(this.orderListInputTempItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
	}

	/**
	 * 途中保存ボタン
	 * @return
	 */
	public Class<?> doOrderListSave() {

		//セッションID取得
		String sessionId = this.request.getRequestedSessionId();
		//会社コード取得
		Integer companyCd = this.getHansokuUserDto().getCompanyCd();
		//オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		//ユーザID取得
		String haUserId = this.getHansokuUserDto().getHaUserId();

		//変更されているデータを保存する
		this.hmma02447Logic.updateInputList(this.orderListInputTempItems, this.getHansokuUserDto().getHaUserId());

		//注文リスト入力一時テーブルから注文リスト入力一時保存データテーブルに保存する
		this.hmma02447Logic.saveInputList(sessionId, companyCd, officeCd, haUserId);

		return Hmma02440Page.class;
	}

	/**
	 * 注文中止ボタン
	 * @return
	 */
	public Class<?> doCancelOrderList() {

		//注文リスト入力一時保存データ読込している場合はデータ削除する
		if(this.orderListInputTempSaveDataLoadFlag) {
			//会社コード取得
			Integer companyCd = this.getHansokuUserDto().getCompanyCd();
			//オフィスコード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			//ユーザID取得
			String haUserId = this.getHansokuUserDto().getHaUserId();

			this.hmma02447Logic.deleteInputListSaveData(companyCd, officeCd, haUserId);
			this.orderListInputTempSaveDataLoadFlag = false;
		}

		return Hmma02446Page.class;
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
	 * 不足数
	 * @return
	 */
	public String getGoodsStockShortCnt(){
		Integer shortCnt = 0 ;
		if (null != this.orderListInputTempItems && null != this.orderListInputTempIndex) {
			shortCnt = this.calculateGoodsStockShortCnt(this.orderListInputTempItems.get(this.orderListInputTempIndex));
		}

		if(shortCnt == 0)return "";
		else return shortCnt.toString();
	}
	/**
	 * 不足数
	 * 値をゲッターメソッドで返したいがhidden項目も必要になったため空セッターを用意
	 * @param shortCnt
	 */
	public void setGoodsStockShortCnt(String shortCnt){
	}

	/**
	 * 仕入先表示可否
	 * @return
	 */
	public boolean isSupplierDisp(){
		return this.orderListInputTempItems.get(this.orderListInputTempIndex).getSupplierCd() != null;
	}

	/**
	 * 承認依頼
	 * @return
	 * @throws Exception
	 */
	public Class<?> doAuthRequest() {
		if ( null != this.authUserId ) {
			//変更されているデータを保存する
			this.updateList() ;

			//会社コード取得
			Integer companyCd	= this.getHansokuUserDto().getCompanyCd() ;
			//オフィスコード取得
			Integer officeCd	= this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			//セッションID取得
			String sessionId = this.request.getRequestedSessionId();
			//仕入先および注文数が指定されているか確認
			boolean ret = this.hmma02447Logic.checkOrderInfo(sessionId, companyCd, officeCd) ;

			if ( true == ret ) {

				//１商品の注文金額が1億円を超えた場合にエラーメッセージを表示する。
				if (this.hmma02447Logic.checkOrderMillion(sessionId, companyCd, officeCd)) {
					//仕入先リストの再所得（選択肢が消えてしまうため）
					this.supplierCdItems = this.hmma02447Logic.getSupplierList(this.getHansokuUserDto().getCompanyCd());

					// 仕入先・注文数が指定されていないの場合
					FacesMessageUtil.addErrorMessage("Eapp1313");

					return null ;
				}

				// 仮データを正式データとして保存
				this.orderListNo = this.insertOrderList();
				this.orderListDto = null;

				if ( false == this.authUserId.equals(HmConst.SKIP_AUTH_USER_ID ) ) {
					// 承認モードの設定
					this.hmma02447Logic.setAuthMode(companyCd, officeCd, this.orderListNo, this.getHansokuUserDto().getHaUserId(), this.authUserId, this.schTenpoGroup) ;
					clog.info("通常承認手続時の承認依頼処理[companyCd="+companyCd+", officeCd="+officeCd+", orderListNo="+this.orderListNo+", haUserId="+this.getHansokuUserDto().getHaUserId()+", authUserId="+this.authUserId+", schTenpoGroup="+this.schTenpoGroup+"]");

					// 再描画後のメッセージＩＤの設定
					this.infoMessageId = "Iapp1244" ;
				} else  {
					// 承認モードの設定
					this.hmma02447Logic.setAuthMode(companyCd, officeCd, this.orderListNo, this.getHansokuUserDto().getHaUserId(), this.authUserId, this.schTenpoGroup) ;
					clog.info("承認スキップ時の承認依頼処理[companyCd="+companyCd+", officeCd="+officeCd+", orderListNo="+this.orderListNo+", haUserId="+this.getHansokuUserDto().getHaUserId()+", authUserId="+this.authUserId+", schTenpoGroup="+this.schTenpoGroup+"]");

					// 承認確認処理を継続し実施する
					// 承認ユーザ設定
					this.hmma02448Logic.confAuthMode(companyCd, officeCd, this.orderListNo, this.authUserId) ;
					clog.info("承認スキップ時の承認確認処理[companyCd="+companyCd+", officeCd="+officeCd+", orderListNo="+this.orderListNo+", haUserId="+this.getHansokuUserDto().getHaUserId()+"]");

					// 入庫データ設定
					List<OrderListDetailsDto> orderListDetailsItems = this.hmma02448Logic.selectOrderListDetails(companyCd, officeCd, this.orderListNo, true, 0, 0);
					clog.info("承認スキップ時の入庫データ選択[companyCd="+companyCd+", officeCd="+officeCd+", orderListNo="+this.orderListNo+"]");
					this.hmma02448Logic.setGooodsInManagementList(orderListDetailsItems, HmConst.POS_SERVER_TERM_ID, this.getHansokuUserDto().getHaUserId()) ;
					clog.info("承認スキップ時の入庫データ設定[orderListDetailsItems.size="+orderListDetailsItems.size()+", haUserId="+this.getHansokuUserDto().getHaUserId()+"]");

					// 再描画後のメッセージＩＤの設定
					this.infoMessageId = "Iapp1247" ;
				}

				return Hmma02448Page.class;
			} else {
				//仕入先リストの再所得（選択肢が消えてしまうため）
				this.supplierCdItems = this.hmma02447Logic.getSupplierList(this.getHansokuUserDto().getCompanyCd());

				// 原価・仕入先・注文数が指定されていないの場合
				FacesMessageUtil.addErrorMessage("Eapp1293");

				return null ;
			}
		} else {
			//変更されているデータを保存する
			this.updateList() ;
			//仕入先リストの再所得（選択肢が消えてしまうため）
			this.supplierCdItems = this.hmma02447Logic.getSupplierList(this.getHansokuUserDto().getCompanyCd());

			return Hmma02447Page.class;
		}
	}

	/**
	 * 承認取消
	 * @return
	 * @throws Exception
	 */
	public Class<?> doAuthCancel() {
		//会社コード取得
		Integer companyCd = this.getHansokuUserDto().getCompanyCd() ;

		//オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 承認モードの解除
		this.hmma02447Logic.unsetAuthMode(companyCd, officeCd, this.orderListNo, this.getHansokuUserDto().getHaUserId()) ;

		// 再描画後のメッセージＩＤの設定
		this.infoMessageId = "Iapp1246" ;

		return Hmma02447Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02447 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02447;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02447;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02447 = pageLimit;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getOrderListInputTempRowStyleClass() {
		return (this.orderListInputTempIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 商品名のマスのクラス指定
	 * @return
	 */
	public String getGoodsNameTdStyleClass(){
		if(HmConst.GOODS_SALES_KBN_SELL.equals(this.orderListInputTempItems.get(this.orderListInputTempIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.orderListInputTempItems.get(this.orderListInputTempIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtUses";
		}
		return "";
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_SELL.equals(this.orderListInputTempItems.get(this.orderListInputTempIndex).getGoodsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.orderListInputTempItems.get(this.orderListInputTempIndex).getGoodsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}

	/**
	 * 商品グループのアイコンのクラス指定
	 * @return
	 */
	public String getGoodsGroupSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_SELL.equals(this.orderListInputTempItems.get(this.orderListInputTempIndex).getGoodsSalesKbn())){
			return "icoItemGroup";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.orderListInputTempItems.get(this.orderListInputTempIndex).getGoodsSalesKbn())){
			return "icoItemGroupUses";
		}
		return "";
	}

	/**
	 * 仕入先リンクのオンクリック
	 * @return
	 */
	public String getSupplierLinkOnclick(){
		if(this.orderListInputTempItems.get(this.orderListInputTempIndex).getSupplierCd() == null)return "";
		return "supplierDialog(" + this.orderListInputTempIndex.toString() + ");";
	}

	/**
	 * 在庫数と不足数のグラフの緑部分のstyle
	 * @return
	 */
	public String getStockGraphGreenStyle(){
		OrderListInputTempDto olitDto = this.orderListInputTempItems.get(this.orderListInputTempIndex);

		if(olitDto.getGoodsStockCnt() <= 0){
			if(olitDto.getGoodsStockCnt() >= olitDto.getGoodsProperStockCnt())return "width:125px;";
			else return "width:0px;";
		}

		Float stockCnt = olitDto.getGoodsStockCnt().floatValue();
		Float shortCnt = calculateGoodsStockShortCnt(olitDto).floatValue();

		Integer width = Float.valueOf((stockCnt / (stockCnt + shortCnt)) * Float.valueOf(125)).intValue();

		return "width:" + width.toString() + "px;";
	}

	/**
	 * 在庫数と不足数のグラフの緑部分と赤部分の境界線のstyle
	 * @return
	 */
	public String getStockGraphBarStyle(){
		OrderListInputTempDto olitDto = this.orderListInputTempItems.get(this.orderListInputTempIndex);

		if(olitDto.getGoodsStockCnt() <= 0)return "display:none;";

		Float stockCnt = olitDto.getGoodsStockCnt().floatValue();
		Float shortCnt = calculateGoodsStockShortCnt(olitDto).floatValue();

		Integer width = Float.valueOf((stockCnt / (stockCnt + shortCnt)) * Float.valueOf(125)).intValue();

		if(width == 0 || width == 125)return "display:none;";

		return "left:" + width.toString() + "px;";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02447','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02447','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02447Form:pageLimit02447Items:" + this.pageLimit02447Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02447Items.get( this.pageLimit02447Index );

		if( null == this.pageLimit02447 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02447 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 注文作業ボタンのの有効無効化
	 * @return
	 */
	public boolean isOrderOperationFlg(){
		return this.orderOperationFlg ;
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
	 * 仕入先コードの取得
	 * Integer→Stringに変換
	 *
	 * @return
	 */
	public String getsupplierCd() {

		if (this.orderListInputTempItems != null && this.orderListInputTempIndex != null && this.orderListInputTempItems.get(this.orderListInputTempIndex) != null) {

    		if (this.orderListInputTempItems.get(this.orderListInputTempIndex).getSupplierCd() != null) {
    			return this.orderListInputTempItems.get(this.orderListInputTempIndex).getSupplierCd().toString();
    		} else {
    			return null;
    		}
		} else {
			return null;
		}
	}

	/**
	 * 仕入先コードの設定
	 * String→Integrに変換
	 *
	 * @param supplierCd
	 */
	public void setsupplierCd(String supplierCd) {

		if (this.orderListInputTempItems != null && this.orderListInputTempIndex != null && this.orderListInputTempItems.get(this.orderListInputTempIndex) != null) {

    		if (supplierCd != null) {
    			this.orderListInputTempItems.get(this.orderListInputTempIndex).setSupplierCd(new Integer(supplierCd));
    		} else {
    			this.orderListInputTempItems.get(this.orderListInputTempIndex).setSupplierCd(null);
    		}
		}
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}
}
