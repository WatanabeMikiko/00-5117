/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 顧客詳細：コースチケット履歴
 * @author a.satou
 *
 */
public class Hmma01711Page extends Hmma017Page{

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01703";

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;

	/**
	 * レシート番号
	 */
	@PageScope
	public Integer salesNo;

	/**
	 * 売上明細の売上明細NO
	 */
	@PageScope
	public Integer salesDetailsNo;

	/**
	 * 有効期限
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd", target="doUpdate")
	public Timestamp limitDate;

	/**
	 * 購入時間
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp salSalesDate;

	/**
	 * 契約日(表示用)
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date salOpenDate;

	/**
	 * 契約日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date openDate;

	/**
	 * チケットID（表示用）
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
	public String ticketsNoRemarks;

	/**
	 * 商品ID
	 */
	@PageScope
	public String goodsId;

	/**
	 * チケット名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 合計施術時間
	 */
	@PageScope
	public Timestamp totalWorkingMins;

	/**
	 * 合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalAvailablePrice;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kaiinNo;

	/**
	 * 使用済
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer usedCnt;

	/**
	 * 残
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer restCnt;

	/**
	 * 端末ID
	 */
	@PageScope
	public String termId;

	/**
	 * 販売済コースチケット番号
	 */
	@PageScope
	public Integer salesCourseTicketsNo;

	/**
	 * 一覧項目（消費金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer usedAvailablePrice;

	/**
	 * 一覧項目（返金金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer returnPrice;

	/**
	 * 役務残金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer servicesRemainder;

	/**
	 * 実日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp actualDate;

/*----------------------------------------------*/
/* チケット履歴							*/
/*----------------------------------------------*/
	/**
	 * 利用店舗名
	 */
	@PageScope
	public String usedOfficeName;

	/**
	 * 表示用利用店舗名
	 */
	@PageScope
	public String usedOfficeNameDisp;

	/**
	 * 利用端末ID
	 */
	@PageScope
	public String usedTermId;

	/**
	 * 利用レシート番号
	 */
	@PageScope
	public Integer usedSalesNo;

	/**
	 * 施術名称
	 */
	@PageScope
	public String ctdName;

	/**
	 * 金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer saleProceeds;

	/**
	 * 利用済み区分
	 */
	@PageScope
	public String usedKbn;

	/**
	 * 利用日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp usedDate;

	/**
	 * 一覧項目（初回消化日）
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp firstDigestionDate;

	/**
	 * 解約・返品レシート番号
	 */
	@PageScope
	public String cancelSalesNo;

	/**
	 * 一覧項目（解約金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer cancelPrice;

	/**
	 * 一覧項目（解約料）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer cancelPriceSum;

	/**
	 * 切替済コースチケット名
	 */
	@PageScope
	public String changeGoodsName;

	/**
	 * 切替時購入金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer changeSaleProceeds;

	/**
	 * プラス売上切替区分（切替前：0、切替先：1）
	 */
	public String changeSalesKbn;

	/**
	 * マイナス売上切替区分（切替前：0、切替先：1）
	 */
	public String changeTickestKbn;

	/**
	 * 解約時時返品金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer returnSaPrice;

	/**
	 * マイナス会計時にtrue
	 */
	public boolean minusSalesflg;

	/**
	 * 一覧項目（マイナス会計金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer minusPrice;

	/**
	 * 回数番号
	 */
	@PageScope
	public Integer salesRoundNo;

	/**
	 * 販売時合計回数
	 */
	@PageScope
	public Integer totalRound;

	/**
	 * チケット状況区分
	 */
	@PageScope
	public Integer salesTicketsKbn;

	/**
	 * チケット履歴表示用区分
	 */
	@PageScope
	public Integer recKbn;

	/**
	 * コースチケット明細のIndex
	 */
	@PageScope
	public int ticketsIndex;

	/**
	 * コースチケット一覧
	 */
	@PageScope
	public List<SalesCourseTicketsDetailsDto> ticketsItems;

	/**
	 * コースチケット明細のIndex
	 */
	@PageScope
	public int salesDetailsDtoIndex;

	/**
	 * コースチケット一覧
	 */
	@PageScope
	public List<SalesCourseTicketsDetailsDto> salesDetailsDtoItems;
/*----------------------------------------------*/
/* 購入履歴										*/
/*----------------------------------------------*/

	/**
	 * オフィスコード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 合計金額
	 */
	@PageScope
	public String salSaleProceeds;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kyaKaiinNo;

	/**
	 * コースチケット履歴画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma01711BackPage;

	/**
	 * 年(基準年)
	 */
	@SubapplicationScope
	public Integer year;

	/**
	 * 月(基準月)
	 */
	@SubapplicationScope
	public Integer month;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum01711;

	/**
	 * データ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01711;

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
	public Integer page01711;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01711;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01711;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01711;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01711;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit01711Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01711Index;

	@SubapplicationScope
	public boolean posUsed;

	//ビューティーラッシュ add 2020/12/21 start
	/**
	 * Main staff incharge
	 */
	@PageScope
	public String staffIncharge;
	//ビューティーラッシュ add 2020/12/21 end
	//ビューティーラッシュ add 2021/02/08 start
	//to check customer is beauty rashi or not
	@PageScope
	public boolean visible;
	//ビューティーラッシュ add 2021/02/08 end
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01711Logic hmma01711Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class doHmma01700() {

		//一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * 変更画面遷移
	 * @return
	 */
	public Class doHmma01705() {

		//変更画面に遷移
		return Hmma01705Page.class;
	}

	/**
	 * @return
	 */
	public Class initialize() throws IOException,Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		//ビューティーラッシュ add 2021/02/08 start
       // to check customer is beauty rashi or not
		this.visible=this.isCustomerBeautyRashi();
		//ビューティーラッシュ add 2021/02/08 end

		//画面入力パラメータチェック
		if(null == this.kokyakuCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//１ページのデータ件数リストの設定
		this.pageLimit01711Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		if( null == this.year )
			this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		// 初期月取得(現月)
		if( null == this.month )
			this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));

		this.selectLimitedDate( false );

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 顧客グループ項目
	 * @return
	 */
	public Class doHmma01792() {
		return Hmma01793Page.class;
	}

	/**
	 * 表示／非表示処理
	 */
	public Class doSelectLimitedDate() {

		// データ検索
		this.selectLimitedDate( true );

		return null;
	}

	/**
	 * 残回数0回、返品解約済み／有効期限切れのみ／全て表示非表示
	 * @return
	 */
	private Class selectLimitedDate(  boolean initPageFlg ){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//件数取得
		this.allDataCnt =
			hmma01711Logic.getUsedHistoryCount(getHansokuUserDto().getCompanyCd(),kyaKaiinNo, this.checkbox2, this.checkbox1);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//残役務0回以外のチケット履歴レコードを取得
		List<SalesCourseTicketsDetailsDto> sctdList =
			hmma01711Logic.getUsedCancelLimitedDateSalesCourseTickets(getHansokuUserDto().getCompanyCd(),kyaKaiinNo, this.checkbox2, this.checkbox1,
					this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

		//残役務0回以外のチケット履歴明細レコードを取得
		this.salesDetailsDtoItems = new ArrayList<SalesCourseTicketsDetailsDto>();
		List<SalesCourseTicketsDetailsDto> sctdList2 = null;
		for (SalesCourseTicketsDetailsDto sctdDto : sctdList) {
			sctdList2 = this.hmma01711Logic.getselectHistory(getHansokuUserDto().getCompanyCd(), sctdDto.getOfficeCd(), sctdDto.getTermId(),
					sctdDto.getSalesCourseTicketsNo());
			sctdDto.setChangeGoodsName(sctdList2.get(0).getChangeGoodsName());		//切替元商品名
			sctdDto.setGoodsName(sctdList2.get(0).getGoodsName());					//商品名
			sctdDto.setTicketsNoRemarks(sctdList2.get(0).getTicketsNoRemarks());	//チケットID
			sctdDto.setRestCnt(sctdList2.get(0).getRestCnt());						//残役務(残り回数)
			sctdDto.setTotalRound(sctdList2.get(0).getTotalRound());				//残役務(全回数）
			sctdDto.setLimitDate(sctdList2.get(0).getLimitDate());					//有効期限
			sctdDto.setServicesRemainder(sctdList2.get(0).getServicesRemainder());	//残役務(金額)
			sctdDto.setTicketsItems(sctdList2);
			this.salesDetailsDtoItems.add(sctdDto);
		}
		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01711Page.class;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	@SuppressWarnings("rawtypes")
	public Class doBack() {

		return Hmma01703Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01711 == null ? 0 : this.page01711;
		this.clkPrevFlg = this.clkPrevFlg01711 == null ? false : this.clkPrevFlg01711;
		this.clkNextFlg = this.clkNextFlg01711 == null ? false : this.clkNextFlg01711;
		this.clkLastFlg = this.clkLastFlg01711 == null ? false : this.clkLastFlg01711;
		this.lastPageNum = this.lastPageNum01711 == null ? 0 : this.lastPageNum01711;

		this.page01711 = null;
		this.clkPrevFlg01711 = null;
		this.clkNextFlg01711 = null;
		this.clkLastFlg01711 = null;
		this.lastPageNum01711 = null;
	}

	/**
	 * 権限設定
	 */
	public void setAuthority(){

		super.setAuthority();

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(購入履歴)
	 * @return　cssのクラス名
	 */
	public String getCourseTicketsRirekirowStyleClass() {
		return (this.ticketsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum01711 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum01711;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit01711;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01711 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01711','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01711','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01711','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01711','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage017('01711','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage017('01711','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01711Form:pageLimit01711Items:" + this.pageLimit01711Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01711Items.get( this.pageLimit01711Index );

		this.pageLimit01711 = formListDto.getValue();

		//再検索
		this.selectLimitedDate( true );

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01711Items.get( this.pageLimit01711Index );

		if( null == this.pageLimit01711 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01711 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 顧客名の有無
	 *
	 * @return
	 */
	public boolean isExistsKyaName() {

		if (GrStr.isBlank(kyaName)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 施術時間の表示
	 *
	 * @return
	 */
	public int gettotalWorkingMinsDsp() {

		return GrDate.TimestampToMinute(totalWorkingMins);
	}

	/**
	 * 有効期限の有無
	 * @return
	 */
	public boolean isExistsLimitDate() {

		if (this.salesDetailsDtoItems.get(salesDetailsDtoIndex).getLimitDate() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 購入店の有無
	 * @return
	 */
	public boolean isExistsOfName() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if (salesCourseTicketsDetailsDto.getOfName() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * チケットIDの有無
	 * @return
	 */
	public boolean isExistsTicketsNoRemarks() {

		if (this.salesDetailsDtoItems.get(salesDetailsDtoIndex).getTicketsNoRemarks() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 施術名称の有無
	 * @return
	 */
	public boolean isExistsCtdName() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if (salesCourseTicketsDetailsDto.getCtdName() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 利用日の有無
	 * @return
	 */
	public boolean isExistsUsedDate() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if (salesCourseTicketsDetailsDto.getUsedDate() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 購入の有無
	 * @return
	 */
	public boolean isSalSales() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if(salesCourseTicketsDetailsDto.getSalesTicketsKbn() == null){
			if(salesCourseTicketsDetailsDto.getTermId().equals("0")) {
				salesCourseTicketsDetailsDto.setSalesTicketsKbn(4);
			}
			else {
				salesCourseTicketsDetailsDto.setSalesTicketsKbn(0);
			}
		}
		if(salesCourseTicketsDetailsDto.getMinusSalesFlg() != true ){
			if(salesCourseTicketsDetailsDto.getSalesTicketsKbn() == 0) {
				if(salesCourseTicketsDetailsDto.getUsedKbn() == null){
					return true;
				}
				return false;
			}
			return false;
		}
		return false;
	}

	/**
	 * 解約の有無
	 * @return
	 */
	public boolean isSalSalesCancel() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if(salesCourseTicketsDetailsDto.getSalesTicketsKbn() == 1) {
			return true;
		}
		return false;
	}

	/**
	 * 消化の有無
	 * @return
	 */
	public boolean isFirstDigestion() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if(salesCourseTicketsDetailsDto.getMinusSalesFlg() != true) {
			if( "1".equals(salesCourseTicketsDetailsDto.getUsedKbn())){
				if(isSalSales() != true){
						return true;
					} else {
					return false;
				}
			}
			return false;
		}
		return false;

	}

	/**
	 * 返品の有無
	 * @return
	 */
	public boolean isSalSalesReturn() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if(salesCourseTicketsDetailsDto.getSalesTicketsKbn() == 2) {
			return true;
		}
		return false;
	}

	/**
	 * マイナス会計の有無
	 * @return
	 */
	public boolean isMinusSales() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if(salesCourseTicketsDetailsDto.getMinusSalesFlg() == true) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 切替の有無
	 * @return
	 */
	public boolean isSalSalesChange() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if(salesCourseTicketsDetailsDto.getSalesTicketsKbn() == 3) {
			if(isFirstDigestion() != true){
				return true;
			}
			return false;
		}
		return false;
	}

	/**
	 * 切替前チケット名の表示
	 * @return
	 */
	public boolean isChangeTicketsBeforeName() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if( "0".equals(salesCourseTicketsDetailsDto.getChangeTicketsKbn())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 切替後チケット名の表示(チケット名用)
	 * @return
	 */
	public boolean isChangeTicketsAfterName() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if( "1".equals(salesCourseTicketsDetailsDto.getChangeSalesKbn())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 切替後チケット名の表示(データ用)
	 * @return
	 */
	public boolean isAfterName() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if( "1".equals(salesCourseTicketsDetailsDto.getChangeSalesKbn())) {
			if(isFirstDigestion() != true){
				return true;
			}
			return false;
		} else {
			return false;
		}
	}

	/**
	 * 販売済みの有無
	 * @return
	 */
	public boolean isTicketsAdd() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if(salesCourseTicketsDetailsDto.getSalesTicketsKbn() == 4) {
				if(salesCourseTicketsDetailsDto.getUsedKbn() == null){
					if(isMinusSales() != true ){
					return true;
					}
					return false;
				}
				return false;
			}
			return false;
	}

	/**
	 * インポートの有無
	 * @return
	 */
	public boolean isTicketsImport() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.salesDetailsDtoItems.get( this.salesDetailsDtoIndex ).getTicketsItems().get( this.ticketsIndex );
		if(salesCourseTicketsDetailsDto.getSalesTicketsKbn() == 5) {
			if(salesCourseTicketsDetailsDto.getUsedKbn() == null){
				return true;
			}
			return false;
		}
		return false;
	}
}
