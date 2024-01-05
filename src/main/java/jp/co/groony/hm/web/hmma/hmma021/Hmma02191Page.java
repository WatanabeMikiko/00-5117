/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketProcessChargeDto;
import jp.co.groony.hm.dto.SalesGoodsProcessChargeDto;
import jp.co.groony.hm.dto.SalesStaffDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 売上分配
 * @author ikemoto
 */
public class Hmma02191Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 画面表示									*/
	/*----------------------------------------------*/
	/**
	 * Product Type : Goods
	 */
	public static final Integer PRODUCT_TYPE_GOODS = 1;
	/**
	 * Product Type : Course Ticket
	 */
	public static final Integer PRODUCT_TYPE_COURSE_TICKET = 2;

	/**
	 * 担当者（検索条件）
	 */
	@SubapplicationScope
	public String schHaUserId;

	/**
	 * 担当者リスト
	 */
	@PageScope
	public List<FormListDto> schHaUserIdItems;

	/**
	 * 売上日付（検索条件）
	 */
	@SubapplicationScope
	@Required(target="doSearch")
	public Timestamp schOpenDate;

	/**
	 * 分配済みフラグ（検索条件）
	 */
	@SubapplicationScope
	public Boolean schAllotmentFlg;

	/**
	 * 店舗コード（検索条件）
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 売上スタッフリスト
	 */
	@SubapplicationScope
	public List<SalesStaffDto> salesStaffDtoItems;

	/**
	 * 売上スタッフインデックス
	 */
	@SubapplicationScope
	public int salesStaffDtoIndex;

	/**
	 * 売上の売上営業日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp salOpenDate;

	/**
	 * 売上の予約開始時間
	 */
	@PageScope
	@DateTimeConverter(pattern = "HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 予売上の約終了時間
	 */
	@PageScope
	@DateTimeConverter(pattern = "HH:mm")
	public Timestamp reservationEndTime;

	/**
	 * 売上の顧客名
	 */
	@PageScope
	public String salKyaName;

	/**
	 * 売上明細の商品名
	 */
	@PageScope
	public String sadGoodsName;

	/**
	 * 売上明細の施術時間
	 */
	@PageScope
	public Timestamp sadWorkingMins;

	/**
	 * 売上明細の売上金額
	 */
	@PageScope
	public Integer sadSaleProceeds;

	/**
	 * スタッフ売上スタッフ名
	 */
	@PageScope
	public String haUserName;

	/**
	 * スタッフ売上スタッフ職種
	 */
	@PageScope
	public String userRoleName;

	/**
	 * スタッフ売上施術時間
	 */
	@PageScope
	public Timestamp workingMins;

	/**
	 * 入力基準
	 */
	@SubapplicationScope
	public String inputStandard;

	/**
	 * 画面からのテキスト入力値（hidden）
	 * 担当変更ボタン押下のタイミングで入力値を保持するためtextからhiddenに保持する
	 */
	@PageScope
	public Integer inputValHidden;

	/**
	 * 画面からのテキスト入力で算出された配分金額（hidden）
	 * 担当変更ボタン押下のタイミングで入力値を保持するためtextからhiddenに保持する
	 */
	@PageScope
	public Integer proceedsHidden;

	/**
	 * 画面からのテキスト入力値（hidden）
	 * 担当変更ボタン押下のタイミングで入力値を保持するためtextからhiddenに保持する
	 */
	@PageScope
	public Float inputWorkPointValHidden;


	/**
	 * 商品担当者
	 */
	@PageScope
	public String salesGoodsTantouName;

	/**
	 * 工程詳細リスト
	 * 売上ごとに先頭の商品で取得するようにした
	 */
	@PageScope
	public List<ProcessDetailsDto> processDetailsDtoItems;
	@PageScope
	public int processDetailsDtoIndex;

	/**
	 * 工程名称
	 */
	@PageScope
	public String processName;

	/**
	 * 商品工程担当者リスト
	 * 売上ごとに先頭の商品で取得するようにした
	 */
	@PageScope
	public List<SalesGoodsProcessChargeDto> salesGoodsProcessChargeDtoItems;
	@PageScope
	public int salesGoodsProcessChargeDtoIndex;

	/**
	 * 商品工程担当者リスト
	 * 売上ごとに先頭の商品で取得するようにした
	 */
	@PageScope
	public List<SalesCourseTicketProcessChargeDto> salesCourseTicketProcessChargeDtoItems;
	@PageScope
	public int salesCourseTicketProcessChargeDtoIndex;

	/**
	 * 金額分配率
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer goodsProcessSadSaleProceeds;

	/**
	 * 分配率区分
	 */
	@PageScope
	public Integer rpcMasterMoneyDivisionKbn;

	/**
	 * スコア
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0")
	public Float rpcWorkPoint;
	/**
	 * 工程担当者
	 */
	@PageScope
	public String goodsProcesshaUserName;
	/**
	 * 分配余り付与フラグ
	 */
	@PageScope
	public Boolean rpcPowerFlg;
	/*----------------------------------------------*/
	/* 制御									*/
	/*----------------------------------------------*/

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 売上のレシート番号（テーブルの結合判断用）
	 */
	@PageScope
	public Integer salSalesNo;

	/**
	 * 売上明細の売上明細NO（テーブルの結合判断用）
	 */
	@PageScope
	public Integer sadSalesDetailsNo;

	/**
	 * 販売済みコースチケット明細の販売チケット番号（テーブルの結合判断用）
	 */
	@PageScope
	public Integer sctSalesCourseTicketsNo;

	/**
	 * 販売済みコースチケット明細の回目（テーブルの結合判断用）
	 */
	@PageScope
	public Integer sctSalesRoundNo;

	/**
	 * スタッフ売上No
	 */
	public Integer salesStaffNo;

	/**
	 * 保存した売上No（保存した後、ページ遷移した後も未分配リストに出力させるために保持。カンマ区切りで複数）
	 * 未分配、分配済みに関係なく、担当変更のsubmitでajaxで変更された内容をsalesStaffDtoItemsに反映する判断にも使う
	 */
	@SubapplicationScope
	public String savedSalesNos;

	/**
	 * 担当変更のitemsのインデックス
	 */
	@SubapplicationScope
	public Integer selectedSalesStaffDtoIndex;

	/**
	 * リスト件数
	 * 担当者変更に遷移して、この画面に戻ったときに再検索させないが
	 * ページ遷移用のリンクを表示させるために保持
	 */
	@SubapplicationScope
	public Integer hmma02192PageAllDataCnt;

	/**
	 * 編集ボタンの権限フラグ
	 */
	@PageScope
	public boolean doUpdateFlg;

	/**
	 * submit後のスクロール位置（担当者変更で編集前の売上位置に移動させる。）
	 */
	@SubapplicationScope
	public Integer scrollX;

	/**
	 * submit後のスクロール位置（担当者変更で編集前の売上位置に移動させる。）
	 */
	@SubapplicationScope
	public Integer scrollY;


	/*----------------------------------------------*/
	/*ページ遷移									*/
	/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit02191Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02191Index;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02191;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02191;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02191;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02191;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02191;

	/**
	 * 一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02191;
	/**
	 * １ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02191;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02191";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 保存ボタンで送られる分配データ
	 */
	public String ajaxSalesStaffStr;

	/**
	 * 保存ボタンで送られる入力基準
	 */
	public String ajaxInputStandard;

	/**
	 * 保存ボタンで送られる店舗コード
	 */
	public Integer ajaxOfficeCd;

	/**
	 * 保存ボタンで送られる端末ID
	 */
	public String ajaxTermId;

	/**
	 * 保存ボタンで送られる売上No
	 */
	public Integer ajaxSalesNo;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 編集中の売上No
	 */
	@SubapplicationScope
	public Integer editSalesNo;

	/**
	 * 取消した売上No
	 */
	@PageScope
	public Integer cancelSalesNo;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 選択ユーザ一覧
	 */
	@SubapplicationScope
	public List<SalesStaffDto> selectedSalesStaffDtoItems;
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02191Logic hmma02191Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02191Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//入力基準の初期値
		if (inputStandard == null) {
			inputStandard = "0";
		}

		//分配済みフラグの初期値
		if (schAllotmentFlg == null) {
			//未分配
			schAllotmentFlg = false;
		}

		//店舗グループセット
		this.initTenpoGroup(false);
		//担当者リストの取得
		officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		schHaUserIdItems = hmma02191Logic.getHansokuUserList(this.hansokuUserDto.getCompanyCd(), officeCd);

		//売上営業日
		if (this.schOpenDate == null) {
			this.schOpenDate = GrDate.getSysTimestamp();
		}

		//編集中に売上が登録されるとリストがずれるので再検索しない
		if (editSalesNo == null) {
    		this.search(false);
		} else {

    		// ページ遷移操作情報セット
    		this.settingPageNumInfo();
    		//１ページのデータ件数リスト（プルダウン）の設定
    		this.pageLimit02191Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
    		if (hmma02192PageAllDataCnt != null) {
    			this.allDataCnt = hmma02192PageAllDataCnt;
    		}
    		//ページ遷移情報を設定
    		this.setPageMoveInfo(false);

		}

		//担当者変更をリストに反映
		hmma02191Logic.setUserValue(this);

		//選択担当者のクリア
		selectedSalesStaffDtoItems = new ArrayList<SalesStaffDto>();

		//予約変更履歴カスタマイズ判定
		this.reservationChangeLogFlg = this.hmCommonLogic.isCustomizeReservationChangeLog(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//店舗の変更
		if( true == this.listSelected ){
			//担当者リストの取得
			officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			schHaUserIdItems = hmma02191Logic.getHansokuUserList(this.hansokuUserDto.getCompanyCd(), officeCd);

    		//編集中売上NOをクリア
    		editSalesNo = null;

    		//未分配で保存した売上Noをクリア
            savedSalesNos = "";

			//未分配
			schAllotmentFlg = false;

			//売上の再検索
			this.doSearch();
		}
		this.listSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		salSalesNo = 0;

		//権限設定
		this.setAuthority();

		return null;

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		//編集中売上NOをクリア
		editSalesNo = null;

		return Hmma02191Page.class;
	}

	/**
	 * 入力基準の変更
	 * @return
	 */
	public Class<?> doChangeInputStandard() {

		//編集中売上NOをクリア
		editSalesNo = null;

		//金額で入力した後時間に変更した場合に配分時間が入っていないので再検索
		search(false);
		return null;
	}

	/**
	 * 未分配リストの表示
	 * @return
	 */
	public Class<?> doNoDivisionList() {

		//編集中売上NOをクリア
		editSalesNo = null;

		//未分配で保存した売上Noをクリア
        savedSalesNos = "";

		schAllotmentFlg = false;
		search(true);
		return null;
	}

	/**
	 * 分配済みリストの表示
	 * @return
	 */
	public Class<?> doDivisionList() {

		//編集中売上NOをクリア
		editSalesNo = null;

		//未分配で保存した売上Noをクリア
        savedSalesNos = "";

		schAllotmentFlg = true;
		search(true);
		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02191 == null ? 0 : this.page02191;
		this.clkPrevFlg = this.clkPrevFlg02191 == null ? false : this.clkPrevFlg02191;
		this.clkNextFlg = this.clkNextFlg02191 == null ? false : this.clkNextFlg02191;
		this.clkLastFlg = this.clkLastFlg02191 == null ? false : this.clkLastFlg02191;
		this.lastPageNum = this.lastPageNum02191 == null ? 0 : this.lastPageNum02191;

		this.page02191 = null;
		this.clkPrevFlg02191 = null;
		this.clkNextFlg02191 = null;
		this.clkLastFlg02191 = null;
		this.lastPageNum02191 = null;
	}

	/**
	 * 検索ボタン処理
	 */
	public Class<?> doSearch() {

		//編集中売上NOをクリア
		editSalesNo = null;

		//未分配で保存した売上Noをクリア
        savedSalesNos = "";

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

        search(true);

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 */
	private void search(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02191Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//分配済み売上リスト
   		List<Integer> savedSalesNoList = null;
		if (schAllotmentFlg == false) {
    		if (!GrStr.isBlank(savedSalesNos)) {
    			savedSalesNoList = new ArrayList<Integer>();
    			String savedSalesArray[] = savedSalesNos.split(",");
    			for (int i = 0; i < savedSalesArray.length; i++) {
    				savedSalesNoList.add(new Integer(savedSalesArray[i]));
    			}
    		}
		}

		try {
			// 一日分のデータを生成
			this.hmma02191Logic.create1DayTempData(this.hansokuUserDto.getCompanyCd(), officeCd, schOpenDate);

			//全件数取得
			this.allDataCnt = this.hmma02191Logic.getSalesStaffDtoCount(this.hansokuUserDto.getCompanyCd(), officeCd, schHaUserId, schOpenDate, schAllotmentFlg, savedSalesNoList);
			   //件数保持
			hmma02192PageAllDataCnt = this.allDataCnt;

			//ページ遷移情報を設定
			this.setPageMoveInfo(initPageFlg);

			salesStaffDtoItems = hmma02191Logic.getSalesStaffDtoList(this.hansokuUserDto.getCompanyCd(), officeCd, schHaUserId, schOpenDate, schAllotmentFlg, savedSalesNoList, dispCntFrom, dispCntTo);

		} finally {
			// 一日分のデータを削除
			this.hmma02191Logic.delete1DayTempData();
		}
	}

	/**
	 * 担当変更
	 * @return
	 */
	public Class<?> doChangeHaUser() {

		//分配済み売上リスト
		List<Integer> savedSalesNoList = null;
		if (!GrStr.isBlank(savedSalesNos)) {
			savedSalesNoList = new ArrayList<Integer>();
			String savedSalesArray[] = savedSalesNos.split(",");
			for (int i = 0; i < savedSalesArray.length; i++) {
				savedSalesNoList.add(new Integer(savedSalesArray[i]));
			}
		}
		//ajaxで保存した売上内容はsalesStaffDtoItemsに反映されていないので、ここで反映
		if (savedSalesNoList != null) {
    		for (SalesStaffDto salesStaffDto : salesStaffDtoItems) {
        		for (Integer savedSalesNo : savedSalesNoList) {
        			//入力値が無い場合はやらない（ページ遷移でsubmitしてsalesStaffDtoItemsに値が入っている場合）
        			if (salesStaffDto.getSalSalesNo().equals(savedSalesNo) && salesStaffDto.getInputValHidden() != null) {

                        //入力基準が時間で合計施術時間がある
                        if ("0".equals(inputStandard) && salesStaffDto.getSadWorkingMins() != null) {

                            //スタッフ売上施術時間
                            //newSalesStaffDto.setWorkingMins(salesStaffDtoItems.get(i).getWorkingMins());
                        	if (salesStaffDto.getInputValHidden() != null) {
                        		salesStaffDto.setWorkingMins(GrDate.minuteToTimestamp(salesStaffDto.getInputValHidden()));
                        	} else {
                        		salesStaffDto.setWorkingMins(GrDate.minuteToTimestamp(0));
                        	}
                            //スタッフ売上売上金額
                            //newSalesStaffDto.setSaleProceeds(salesStaffDtoItems.get(i).getSaleProceeds());
                            salesStaffDto.setSaleProceeds(salesStaffDto.getProceedsHidden());

                        //入力基準が金額
                        } else {

                            //スタッフ売上売上金額
                            //newSalesStaffDto.setSaleProceeds(salesStaffDtoItems.get(i).getSaleProceeds());
                            salesStaffDto.setSaleProceeds(salesStaffDto.getInputValHidden());

                        }

        				salesStaffDto.setAllotmentFlg(true);
        			}

        			//スコア
        			if (salesStaffDto.getSalSalesNo().equals(savedSalesNo) && salesStaffDto.getInputWorkPointValHidden() != null) {
        				salesStaffDto.setWorkPoint(salesStaffDto.getInputWorkPointValHidden());
        			}
        		}
    		}
		}

		return Hmma02192Page.class;
	}

	/**
	 * 取消し
	 * @return
	 */
	public Class<?> doCancel() {

		//編集中の売上Noをクリア
        editSalesNo = null;
        //取消した売上Noを保持
        cancelSalesNo = salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo();

        //担当者を削除して取消した場合に担当者を復活させる必要があるので再検索
   		this.search(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		//編集中売上NOをクリア
		editSalesNo = null;

		FormListDto formListDto =
			this.pageLimit02191Items.get( this.pageLimit02191Index );

		this.pageLimit02191 = formListDto.getValue();

		//再検索
		this.search(true);

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02191Form:pageLimit02191Items:" + this.pageLimit02191Index + ":doSelectPageLimit');";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('02191','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('02191','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02191Items.get( this.pageLimit02191Index );

		if( null == this.pageLimit02191 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02191 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02191 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02191;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02191;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02191 = pageLimit;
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
	 * 売上ごとのテーブル結合
	 * @return
	 */
	public boolean isSalSales() {
		//最初の行なら<td>を表示する
		if (salesStaffDtoIndex == 0) {
			return true;
		}
		//現在のカテゴリ名が直前の行と異なる場合は<td>を表示する
		return !salSalesNo.equals(salesStaffDtoItems.get(salesStaffDtoIndex - 1).getSalSalesNo());
	}

	/**
	 * 売上ごとのテーブル結合サイズ
	 * @return
	 */
	public int getSalSalesRowspan() {
		//現在のカテゴリ名と同じカテゴリ名が連続する行数を返す
		int rowspan = 1;
		for (int i = salesStaffDtoIndex + 1; i < salesStaffDtoItems.size(); ++i) {
			if (!salSalesNo.equals(salesStaffDtoItems.get(i).getSalSalesNo())) {
				break;
			}
			++rowspan;
		}
		return rowspan;
	}

	/**
	 * 売上ごとのテーブル結合（編集ボタン用）
	 * @return
	 */
	public boolean isSalSalesUpdate() {
		return isSalSales();
	}

	/**
	 * 売上ごとのテーブル結合サイズ（編集ボタン用）
	 * @return
	 */
	public int getSalSalesUpdateRowspan() {
		return getSalSalesRowspan();
	}

	/**
	 * 売上明細ごとのテーブル結合
	 * @return
	 */
	public boolean isSalSalesDetails() {
		//最初の行なら<td>を表示する
		if (salesStaffDtoIndex == 0) {
			return true;
		}

		if (salSalesNo == null) {
			salSalesNo = 0;
		}
		if (sadSalesDetailsNo == null) {
			sadSalesDetailsNo = 0;
		}
		if (sctSalesCourseTicketsNo == null) {
			sctSalesCourseTicketsNo = 0;
		}
		if (sctSalesRoundNo == null) {
			sctSalesRoundNo = 0;
		}

		//現在のカテゴリ名が直前の行と異なる場合は<td>を表示する
		return !(salSalesNo.equals(salesStaffDtoItems.get(salesStaffDtoIndex - 1).getSalSalesNo()) &&
				sadSalesDetailsNo.equals(salesStaffDtoItems.get(salesStaffDtoIndex - 1).getSadSalesDetailsNo()) &&
				sctSalesCourseTicketsNo.equals(salesStaffDtoItems.get(salesStaffDtoIndex - 1).getSctSalesCourseTicketsNo()) &&
				sctSalesRoundNo.equals(salesStaffDtoItems.get(salesStaffDtoIndex - 1).getSctSalesRoundNo())
				);
	}

	/**
	 * 売上明細ごとのテーブル結合サイズ
	 * @return
	 */
	public int getSalSalesDetailsRowspan() {

		if (salSalesNo == null) {
			salSalesNo = 0;
		}
		if (sadSalesDetailsNo == null) {
			sadSalesDetailsNo = 0;
		}
		if (sctSalesCourseTicketsNo == null) {
			sctSalesCourseTicketsNo = 0;
		}
		if (sctSalesRoundNo == null) {
			sctSalesRoundNo = 0;
		}

		//現在のカテゴリ名と同じカテゴリ名が連続する行数を返す
		int rowspan = 1;
		for (int i = salesStaffDtoIndex + 1; i < salesStaffDtoItems.size(); ++i) {
			if (!(salSalesNo.equals(salesStaffDtoItems.get(i).getSalSalesNo()) &&
					sadSalesDetailsNo.equals(salesStaffDtoItems.get(i).getSadSalesDetailsNo()) &&
					sctSalesCourseTicketsNo.equals(salesStaffDtoItems.get(i).getSctSalesCourseTicketsNo()) &&
					sctSalesRoundNo.equals(salesStaffDtoItems.get(i).getSctSalesRoundNo()))
					) {
				break;
			}
			++rowspan;
		}
		return rowspan;
	}

	/**
	 * 担当変更ボタンのクリック
	 * @return
	 */
	public String getdoChangeHaUserLinkOnClick() {
		return "tempSaveInputVal('" + salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo() + "', " + salesStaffDtoIndex + ");" +
			"linkSubmit('includeChildBody:hmma02191Form:salesStaffDtoItems:" + salesStaffDtoIndex + ":doChangeHaUser')";
	}

	/**
	 * 編集ボタンのクリック
	 * @return
	 */
	public String getdoUpdateLinkOnClick() {
		return "enableInput('" + salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo() + "', " + salesStaffDtoIndex + ")";
	}

	/**
	 * 保存ボタンのクリック
	 * @return
	 */
	public String getdoSaveLinkOnClick() {
		return "saveInput(" + officeCd + ", '" + salesStaffDtoItems.get(salesStaffDtoIndex).getTermId() + "', '" +
				salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo() + "', " + salesStaffDtoIndex + ")";
	}

	/**
	 * 取消ボタンのクリック
	 * @return
	 */
	public String getdoCancelLinkOnClick() {
		//担当者を削除して取消しボタンを押したときjavascriptで担当者を復活させるのが大変なのでsubmitにした
		//return "disenableInput('" + salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo() + "', " + salesStaffDtoIndex + ")";
		return "saveScrollPoint();linkSubmit('includeChildBody:hmma02191Form:salesStaffDtoItems:" + salesStaffDtoIndex + ":doCancel')";
	}

	/**
	 * 配分（時間or金額）の項目名（入力用）
	 * @return
	 */
	public String getinputRateName() {

		return "inputRate:" + salesStaffTagName();
	}

	/**
	 * 配分金額の項目名（入力用）
	 * @return
	 */
	public String getsaleProceedsName() {

		return "saleProceeds:" + salesStaffTagName();
	}

	/**
	 * 作業ポイントの項目名（入力用）
	 * @return
	 */
	public String getworkPointName() {

		return "workPoint:" + salesStaffTagName();
	}

	/**
	 * スタッフ一行の表示項目名
	 * @return
	 */
	public String getstaffRowName() {

		return "staffRow:" + salesStaffTagName();
	}

	/**
	 * スタッフ売上を一意にするタグ名
	 * @return
	 */
	private String salesStaffTagName() {

		//売上No
		//売上明細NO
		String sadSalesDetailsNo = "";
		//販売チケット番号
		String sctSalesCourseTicketsNo = "";
		//回目
		String sctSalesRoundNo = "";
		//ユーザID
		String haUserId = "";
		//会社コード
		//店舗コード
		//端末ID
		//合計施術時間
		String sadWorkingMins = "";
		//合計金額
		String sadSaleProceeds = "";
		//売上金額
		String saleProceeds = "";
		//施術時間
		String workingMins = "";
		//スタッフ売上No
		String salesStaffNo = "";
		//登録区分
		String registKbn = "";
		//作業ポイント
		String workPoint = "";
		//販売済コースチケット店舗コード
		String sctOfficeCd = "";
		//販売済コースチケット端末ID
		String sctTermId = "";

		if (salesStaffDtoItems.get(salesStaffDtoIndex).getSadSalesDetailsNo() != null) {
			sadSalesDetailsNo = salesStaffDtoItems.get(salesStaffDtoIndex).getSadSalesDetailsNo().toString();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getSctSalesCourseTicketsNo() != null) {
			sctSalesCourseTicketsNo = salesStaffDtoItems.get(salesStaffDtoIndex).getSctSalesCourseTicketsNo().toString();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getSctSalesRoundNo() != null) {
			sctSalesRoundNo = salesStaffDtoItems.get(salesStaffDtoIndex).getSctSalesRoundNo().toString();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getHaUserId() != null) {
			haUserId = salesStaffDtoItems.get(salesStaffDtoIndex).getHaUserId();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getSadWorkingMins() != null) {
			sadWorkingMins = new Integer(GrDate.TimestampToMinute(salesStaffDtoItems.get(salesStaffDtoIndex).getSadWorkingMins())).toString();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getSadSaleProceeds() != null) {
			sadSaleProceeds = salesStaffDtoItems.get(salesStaffDtoIndex).getSadSaleProceeds().toString();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getSaleProceeds() != null) {
			saleProceeds = salesStaffDtoItems.get(salesStaffDtoIndex).getSaleProceeds().toString();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getWorkingMins() != null) {
			workingMins = new Integer(GrDate.TimestampToMinute(salesStaffDtoItems.get(salesStaffDtoIndex).getWorkingMins())).toString();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getSalesStaffNo() != null) {
			salesStaffNo = salesStaffDtoItems.get(salesStaffDtoIndex).getSalesStaffNo().toString();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getRegistKbn() != null) {
			registKbn = salesStaffDtoItems.get(salesStaffDtoIndex).getRegistKbn();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getWorkPoint() != null) {
			workPoint = salesStaffDtoItems.get(salesStaffDtoIndex).getWorkPoint().toString();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getSctOfficeCd() != null) {
			sctOfficeCd = salesStaffDtoItems.get(salesStaffDtoIndex).getSctOfficeCd().toString();
		}
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getSctTermId() != null) {
			sctTermId = salesStaffDtoItems.get(salesStaffDtoIndex).getSctTermId().toString();
		}

		return salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo() + ":" +
			sadSalesDetailsNo + ":" +
			sctSalesCourseTicketsNo + ":" +
			sctSalesRoundNo + ":" +
			haUserId + ":" +
			salesStaffDtoItems.get(salesStaffDtoIndex).getCompanyCd() + ":" +
			salesStaffDtoItems.get(salesStaffDtoIndex).getOfficeCd() + ":" +
			salesStaffDtoItems.get(salesStaffDtoIndex).getSalTermId() + ":" +
			sadWorkingMins + ":" +
			sadSaleProceeds + ":" +
			saleProceeds + ":" +
			workingMins + ":" +
			salesStaffNo + ":" +
			registKbn + ":" +
			workPoint + ":" +
			sctOfficeCd + ":" +
			sctTermId;
	}

	/**
	 * 分配比率（閲覧用）のタグ名
	 * @return
	 */
	public String getinputDisableName() {
		return "inputDisable:" + salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo();
	}

	/**
	 * 分配比率（入力用）のタグ名
	 * @return
	 */
	public String getinputAbleName() {
		return "inputAble:" + salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo();
	}

	/**
	 * 担当変更ボタンのタグ名
	 * @return
	 */
	public String getdoChangeHaUserLinkName() {
		return "doChangeHaUserLink:" + salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo();
	}

	/**
	 * 編集ボタンのタグ名
	 * @return
	 */
	public String getdoUpdateLinkName() {
		return "doUpdateLink:" + salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo();
	}

	/**
	 * 保存ボタンのタグ名
	 * @return
	 */
	public String getdoSaveLinkName() {
		return "doSaveLink:" + salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo();
	}

	/**
	 * 取消ボタンのタグ名
	 * @return
	 */
	public String getdoCancelLinkName() {
		return "doCancelLink:" + salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo();
	}

	/**
	 * 売上1行のタグ名
	 * @return
	 */
	public String getsalesRowName() {
		return "salesRow:" + salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo();
	}

	/**
	 * 分配スタッフの有無
	 * @return
	 */
	public boolean isExistStaff() {

		if (salesStaffDtoItems.get(salesStaffDtoIndex).getHaUserId() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品の施術時間表示有無
	 * @return
	 */
	public boolean isNullsadWorkingMinsDsp() {
		if (salesStaffDtoItems.get(salesStaffDtoIndex).getSadWorkingMins() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品の施術時間表示
	 * @return
	 */
	public int getsadWorkingMinsDsp() {

		return GrDate.TimestampToMinute(salesStaffDtoItems.get(salesStaffDtoIndex).getSadWorkingMins());
	}

	/**
	 * 入力基準が時間
	 * 但し、施術時間が無い場合はfalseで返す
	 */
	public boolean isInputStandardByTime() {

		if (isNullsadWorkingMinsDsp()) {
			return false;
		}

		if ("0".equals(inputStandard)) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * スタッフ売上施術時間表示
	 * @return
	 */
	public int getworkingMinsDsp() {

		return GrDate.TimestampToMinute(salesStaffDtoItems.get(salesStaffDtoIndex).getWorkingMins());
	}

	/**
	 * 売上金額（表示用）
	 * @return
	 */
	public Integer getsaleProceedsDsp() {
		return salesStaffDtoItems.get(salesStaffDtoIndex).getSaleProceeds();
	}

	/**
	 * 作業ポイント（表示用）
	 * @return
	 */
	public Float getworkPointDsp() {
		return salesStaffDtoItems.get(salesStaffDtoIndex).getWorkPoint();
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 売上ごとのスタイル
	 * 最初の売上、売上の変わり目、最後の売上
	 *
	 * 未分配一覧で保存した売上に色をつける
	 * @return
	 */
	public String getsalesRowStyleClass() {

		String styleStr = "";


		//最初の売上
		if (salesStaffDtoIndex == 0) {

			styleStr = "billFrame billFrameFirst";

		//売上の変わり目
		} else if (!salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo().equals(salesStaffDtoItems.get(salesStaffDtoIndex-1).getSalSalesNo())) {

			styleStr = "billFrame";
		}

		boolean itemsAllotmentFlg = false;
		if (salesStaffDtoItems.get(salesStaffDtoIndex).isAllotmentFlg() != null) {
			itemsAllotmentFlg = salesStaffDtoItems.get(salesStaffDtoIndex).isAllotmentFlg();
		}

		//編集中
		if (editSalesNo != null && editSalesNo.equals(salesStaffDtoItems.get(salesStaffDtoIndex).getSalSalesNo())) {

			styleStr += " billEdit";

		//未分配一覧で分配済み
    	} else if (!schAllotmentFlg && itemsAllotmentFlg) {

			styleStr += " billFinish";

		}

		return styleStr;
	}

	/**
	 * 未分配リストのタグイメージ
	 * @return
	 */
	public String getdoNoDivisionListLnkStyleClass() {

		if (schAllotmentFlg) {

			return "";
		} else {

			return "stay";
		}
	}

	/**
	 * 分配済みリストのタグイメージ
	 * @return
	 */
	public String getdoDivisionListLnkStyleClass() {

		if (schAllotmentFlg) {
			return "stay";
		} else {

			return "";
		}
	}

	/**
	 * 売上データの有無
	 * @return
	 */
	public boolean isExistsSales() {

		if (salesStaffDtoItems != null && salesStaffDtoItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 予約時間の有無
	 *
	 * @return
	 */
	public boolean isExistsReservationTime() {

		if (salesStaffDtoItems.get(salesStaffDtoIndex).getReservationStartTime() != null && salesStaffDtoItems.get(salesStaffDtoIndex).getReservationEndTime() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * スタッフアイコン
	 * @return
	 */
	public String getstaffSexStyleClass() {

		if (HmConst.SEX_MAN.equals(salesStaffDtoItems.get(salesStaffDtoIndex).getHaUserSex())) {
			return "icoMan28 col1";

		} else if (HmConst.SEX_WOMAN.equals(salesStaffDtoItems.get(salesStaffDtoIndex).getHaUserSex())) {
			return "icoWoman28 col1";
		} else {
			return "icoOther28 col1";
		}

	}

	/**
	 * 保存
	 * @return 保存したスタッフ売上Noのリスト
	 */
	public String ajaxSaveInput(){

		if (GrStr.isBlank(ajaxSalesStaffStr)) {
			return null;
		}

		List<SalesStaffDto> salesStaffDtoList = hmma02191Logic.strToSalesStaffDtoList(ajaxInputStandard, ajaxSalesStaffStr);

		return JSON.encode(hmma02191Logic.saveSalesStaff(this.hansokuUserDto.getCompanyCd(), ajaxOfficeCd, ajaxTermId, ajaxSalesNo, salesStaffDtoList, this.hansokuUserDto.getHaUserId()));

	}

	/**
	 * 権限設定
	 */
	public void setAuthority(){

		//編集ボタン権限
		this.doUpdateFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doUpdate");
	}

	/**
	 * 商品工程担当の分配金額有無
	 * @return
	 */
	public boolean isExistsSalesProceeds() {

		if (processDetailsDtoItems.get(processDetailsDtoIndex).getSalesGoodsProcessChargeDtoItems().get(salesGoodsProcessChargeDtoIndex).getGoodsProcessSadSaleProceeds() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品工程担当のスコア有無
	 * @return
	 */
	public boolean isExistsWorkPoint() {

		if (processDetailsDtoItems.get(processDetailsDtoIndex).getSalesGoodsProcessChargeDtoItems().get(salesGoodsProcessChargeDtoIndex).getRpcWorkPoint() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品工程担当の分配金額有無
	 * @return
	 */
	public boolean isExistsCourseTicketSalesProceeds() {

		if (processDetailsDtoItems.get(processDetailsDtoIndex).getSalesCourseTicketProcessChargeDtoItems().get(salesCourseTicketProcessChargeDtoIndex).getGoodsProcessSadSaleProceeds() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品工程担当のスコア有無
	 * @return
	 */
	public boolean isExistsCourseTicketWorkPoint() {

		if (processDetailsDtoItems.get(processDetailsDtoIndex).getSalesCourseTicketProcessChargeDtoItems().get(salesCourseTicketProcessChargeDtoIndex).getRpcWorkPoint() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Product Type Goods
	 * 
	 * @return
	 */
	public boolean isProductTypeGoods() {

		if (processDetailsDtoItems.get(processDetailsDtoIndex).getProductType() == PRODUCT_TYPE_GOODS) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Product Type Course Ticket
	 * 
	 * @return
	 */
	public boolean isProductTypeCourseTicket() {

		if (processDetailsDtoItems.get(processDetailsDtoIndex).getProductType() == PRODUCT_TYPE_COURSE_TICKET) {
			return true;
		} else {
			return false;
		}
	}

}
