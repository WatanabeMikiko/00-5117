/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma027/Hmma02702Page.java,v 1.15 2010/09/06 08:40:40 anzawa Exp $
 * VERSION   : $Revision: 1.15 $
 * DATE      : $Date: 2010/09/06 08:40:40 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma027;

import java.io.IOException;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.SalesObjectivesGoodsGroupDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 商品グループ単位目標入力
 * @author fukuie
 *
 */
public class Hmma02702Page extends Hmma027Page {
	
	/**
	 * 年を遷移させるときに、選択中の年を格納する為の変数
	 */
	@PageScope
	public Integer nowYear;
	
	/**
	 * 月を遷移させるときに、選択中の月を格納する為の変数
	 */
	@PageScope
	public Integer nowMonth;
	
	/**
	 * 商品グループリスト
	 */
	@SubapplicationScope
	public List<GoodsGroupDto> syohinGItems;
	
	/**
	 * 商品グループインデックス
	 */
	@SubapplicationScope
	public Integer syohinGIndex;
	
	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;
	
	/**
	 * 商品グループ名（文字数制限）
	 */
	@PageScope
	public String goodsGroupCutName;
	
	/**
	 * 売上実績リスト
	 */
	@SubapplicationScope
	public List<ObjectivesDto> objItems;
	
	/**
	 * 売上実績リストインデックス
	 */
	@PageScope
	public Integer objIndex;
	
	/**
	 * 日付
	 */
	@PageScope
	public String openDateDisp;
	
	/**
	 * 曜日コード
	 */
	@PageScope
	public String weekCd;
	
	/**
	 * 休日フラグ
	 */
	@PageScope
	public boolean holidayFlg;
	
	/**
	 * 売上実績
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer objectivesTotal;
	
	/**
	 * 合計 売上実績
	 */
	@SubapplicationScope
	@NumberConverter(pattern = "#,##0")
	public Integer totalObjectivesTotal;
	
	/**
	 * 月別売上目標
	 */
	@SubapplicationScope
	@NumberConverter(pattern = "#,##0")
	public Integer objectivesProceedsMonthly;
	
	/**
	 * 日別売上目標
	 */
	@SubapplicationScope
	@NumberConverter(pattern = "#,##0")
	public Integer objectivesProceedsDaily;
	
	/**
	 * 休業日項目名
	 */
	@PageScope
	public String holidayColumnName;
	
	/**
	 * 商品の目標格納DTO
	 */
	@SubapplicationScope
	public List<SalesObjectivesGoodsGroupDto> soggItems;
	
	/**
	 * 商品の目標格納Index
	 */
	@PageScope
	public Integer soggIndex;
	
	/**
	 * 目標値入力項目
	 */
	@SubapplicationScope
	@NumberConverter(pattern = "#,##0")
	public Integer objectivesProceeds;
	
	/**
	 * 商品グループ単位の合計値
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer totalObjectivesProceeds;
	
	/**
	 * 商品グループ数分の合計値格納リストIndex
	 */
	@PageScope
	public Integer totalIndex;
	
	/**
	 * 商品グループ数分の合計値格納リスト(表示のみ)
	 */
	@SubapplicationScope
	public List<SalesObjectivesGoodsGroupDto> totalItems;
	
	/**
	 * 現在のページで値が変更されたらフラグを立て、挿入・更新処理を起こす為のフラグ
	 */
	@PageScope
	public boolean updateFlg;
	
	/**
	 * 前の月格納
	 */
	@PageScope
	public Integer prevMonth;
	
	/**
	 * 前の年格納
	 */
	@PageScope
	public Integer prevYear;
	
	/**
	 * 目標単位判別フラグ
	 */
	@SubapplicationScope
	public Integer objectivesFlg;
	
	/**
	 * YYYY-MM 格納変数
	 */
	@PageScope
	public String yearMonth;
	
	/**
	 * 分割した年を一時格納する為の変数
	 */
	@PageScope
	public Integer yearObj;
	
	/**
	 * 分割した月を一時格納する為の変数
	 */
	@PageScope
	public Integer monthObj;
	
	/**
	 * 値が変更された時にtrueになる。
	 * 更新処理を踏まないで遷移しようとした場合アラートを出す為のフラグ。
	 */
	@PageScope
	public boolean moveAlertFlg;
	
	/**
	 * 保存してページ遷移するフラグ
	 */
	@PageScope
	public boolean objSaveFlag;
	
	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02702Logic hmma02702Logic;
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	

	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException, MessagingException {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		if(this.isScreenModeInput()) this.titleValue = "商品グループ別目標入力";
		if(this.isScreenModeView()) this.titleValue = "商品グループ別目標確認";
		if(this.isScreenModeEdit()) this.titleValue = "商品グループ別目標編集";
		
		if( null == this.yearItems )
			this.yearItems = this.hmma02702Logic.getYearFormList(this.hansokuUserDto.getCompanyCd(),this);
		
		if( null == this.monthItems )
			this.monthItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
		
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "MM"));

		//店舗グループセット
		this.initTenpoGroup(false);
		
		//休業日表示項目取得
		this.holidayColumnName = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");

		//売上目標作成
		this.createSalesProceeds();
		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
	
		return null;
	}
	
	//YYYY-MM → YYYY MM に分割
	public void yearMonthSplit(){
		String[] para = this.yearMonth.split("-");
		this.yearObj = Integer.parseInt(para[0]);
		this.monthObj = Integer.parseInt(para[1]);
	}
	
	/**
	 * 売上目標作成
	 */
	public void createSalesProceeds() throws Exception{
		
		this.nowYear = this.year;
		this.nowMonth = this.month;
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		//商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
		this.syohinGItems 
		= this.hmma02702Logic.selectGoodsGroup(this.hansokuUserDto.getCompanyCd(), officeCd);
			
		//商品グループごとの売上目標取得
		this.objItems = this.hmma02702Logic.selectMonthlySalesObjectives(this.hansokuUserDto.getCompanyCd(), officeCd, this.year, this.month, this.syohinGItems);
		
		//商品グループの合計行取得
		this.totalItems = this.hmma02702Logic.selectMonthlyDayTotalSalesObjectives(this.hansokuUserDto.getCompanyCd(), officeCd, this.year, this.month, this.syohinGItems);
		
		this.totalObjectivesTotal = this.hmma02702Logic.selectMonthTotalSalesObjectives(this.hansokuUserDto.getCompanyCd(), officeCd, this.year,this.month);
		
		//日別売上目標の合計金額
		this.objectivesProceedsMonthly = this.hmma02702Logic.sumObjectivesProceedsMonthly(this.hansokuUserDto.getCompanyCd(), officeCd, this.year,this.month);
	}
	
	/**
	 * 前月分コピー押下時
	 */
	public void createPrevSalesProceeds() throws Exception{
		
		if(this.month == 1){
			this.prevYear = this.year -1;
			this.prevMonth = 12;
		}else{
			this.prevYear = this.year;
			this.prevMonth = this.month-1;
		}
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		//商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
		this.syohinGItems 
		= this.hmma02702Logic.selectGoodsGroup(this.hansokuUserDto.getCompanyCd(), officeCd);
			
		//商品グループごとの売上目標取得
		this.objItems = this.hmma02702Logic.selectPrevMonthlySalesObjectives(this.hansokuUserDto.getCompanyCd(), officeCd,this.year,this.month, this.prevYear, this.prevMonth, this.syohinGItems,this);
		
		
		for(int i=0;i<this.totalItems.size();i++){
			this.totalItems.get(i).setTotalObjectivesProceeds(this.hmma02702Logic.getTotalList().get(i));
		}
				
		this.objTotal();			
	}
	
	/**
	 * 合計値格納
	 *
	 */
	public void objTotal(){
		
		int subTotal = 0;
		
		for(int i=0;i<this.objItems.size();i++){
			if(objItems.get(i).getObjectivesTotal()!=null){
				subTotal += objItems.get(i).getObjectivesTotal();
			}
		}
		
		this.totalObjectivesTotal = subTotal;
	}
	
	/**
	 * 表作成ボタン（非表示、年・月・店舗変更時押される）
	 * @return
	 */
	public Class doCreate() throws Exception{
		
		//売上目標作成
		this.createSalesProceeds();
		
		return null;
		
	}
	
	/**
	 * 前月分コピーボタン押下時
	 * @return
	 * @throws Exception
	 */
	public Class doPrevMonthCopy() throws Exception{
		
		this.createPrevSalesProceeds();
		
		return null;
	}
	/**
	 * 編集ボタン押下時
	 * @return
	 * @throws Exception
	 */
	public Class doObjEdit() {

		this.screenMode = HmConst.SALES_OBJECTIVES_EDIT_MODE;
		
		return Hmma02702Page.class;
	}
	
	/**
	 * 確認ボタン押下時
	 * @return
	 * @throws Exception
	 */
	public Class doObjView() {

		this.screenMode = HmConst.SALES_OBJECTIVES_VIEW_MODE;
		
		if (this.objSaveFlag) {
			//登録
			this.hmma02702Logic.insSalesObjectivesGoodsGroup(this);
		}
		
		return Hmma02702Page.class;
	}
	
	/**
	 * 翌月入力ボタンを押下時
	 * @return
	 * @throws Exception
	 */
	public Class doNextMonth() throws Exception{
		
		//登録
		this.hmma02702Logic.insSalesObjectivesGoodsGroup(this);
		
		if(this.month == 12){
			this.year = this.year +1;
			this.month = 1;
		}else{
			this.month = this.month +1;
		}
		
		this.nowYear = this.year;
		this.nowMonth = this.month;
		
		//売上目標作成
		this.createSalesProceeds();
		
		return null;
	}
	
	/**
	 * 保存ボタン押下時
	 */
	public Class doSaveObj() throws Exception{
		
		//登録
		this.hmma02702Logic.insSalesObjectivesGoodsGroup(this);
		
		return null;
	}
	
	/**
	 * 日単位目標入力へ遷移
	 * @return
	 * @throws Exception
	 */
	public Class doHmma0704() {
		
		//入力した場合、保存する。
		if (this.objSaveFlag) {
			//登録
			this.hmma02702Logic.insSalesObjectivesGoodsGroup(this);
		}
		
		return Hmma02704Page.class;
	}
	
	/**
	 * 月別売上目標を入力ボタン
	 */
	public Class doHmma02706(){
		
		//入力した場合、保存する。
		if (this.objSaveFlag) {
			//登録
			this.hmma02702Logic.insSalesObjectivesGoodsGroup(this);
		}
		
		return Hmma02706Page.class;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
	/**
	 * onchange設定
	 * @return
	 */
	public String getobjectivesProceedsOnchange(){
		return "rowColumnSum('" + this.objIndex + "','"+this.soggItems.size()+"','" + this.soggIndex + "','" + this.objItems.size() + "');";
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getsrRowStyleClass() {
		
		//休業日
		if( this.holidayFlg )return HmConst.CLASS_TABLE_HOLIDAY;
		
		//土曜日
		if( HmConst.WEEK_SATURDAY.equals(this.weekCd) )return HmConst.CLASS_TABLE_SAT;
		
		//日曜日
		if( HmConst.WEEK_SUNDAY.equals(this.weekCd) )return HmConst.CLASS_TABLE_SUN;
		
		//奇数行
		if((this.objIndex) % 2 == 0) return HmConst.CLASS_TABLE_ALT;
		
		return null;
	}
	
	/**
	 * 休業日行のColspan数設定
	 * @return
	 */
	public String getholidayColumnColspan(){
		return Integer.toString(this.syohinGItems.size());
	}
	
	/**
	 * 商品グループ別売上のColspan数設定
	 * @return
	 */
	public String getgoodsGroupSalesColumnColspan(){
		return Integer.toString(this.syohinGItems.size());
	}
	
	/**
	 * 表示日付のカラー設定
	 * @return
	 */
	public String getopenDateFontStyleClass() {
		
		//休業日
		if( this.holidayFlg )return HmConst.CLASS_HOLIDAY;
		
		//土曜日
		if( this.weekCd.endsWith(HmConst.WEEK_SATURDAY) )return HmConst.CLASS_SATURDAY;
		
		//日曜日
		if( this.weekCd.endsWith(HmConst.WEEK_SUNDAY) )return HmConst.CLASS_SUNDAY;
		
		//営業日
		return HmConst.CLASS_WEEKDAY;
	}
	
	/**
	 * 売上目標のstyle設定
	 * @return
	 */
	public String getObjectivesProceedsStyle(){
		return this.isScreenModeView() ?  "display:none;" : null;
	}
	
	/**
	 * 当月目標合計の円のstyle設定
	 * @return
	 */
	public String getTotalObjectivesProceedsYenStyle(){
		SalesObjectivesGoodsGroupDto soggDto = this.totalItems.get(this.totalIndex);
		return soggDto.getTotalObjectivesProceeds() == null ? "display:none;" : null;
	}
	
	/**
	 * 日別目標の円のstyle設定
	 * @return
	 */
	public String getObjectivesProceedsDailyYenStyle(){
		ObjectivesDto oDto = this.objItems.get(this.objIndex);
		return oDto.getObjectivesProceedsDaily() == null ? "display:none;" : null;
	}

	/**
	 * 日別目標合計の円のstyle設定
	 * @return
	 */
	public String getObjectivesProceedsMonthlyYenStyle(){
		return this.objectivesProceedsMonthly == null ? "display:none;" : null;
	}
	
	/**
	 * 商品グループ単位売上目標の日の合計の円のstyle設定
	 * @return
	 */
	public String getObjectivesTotalYenStyle(){
		ObjectivesDto oDto = this.objItems.get(this.objIndex);
		return oDto.getObjectivesTotal() == null ? "display:none;" : null;
	}

	/**
	 * 商品グループ単位売上目標の月の合計の円のstyle設定
	 * @return
	 */
	public String getTotalObjectivesTotalYenStyle(){
		return this.totalObjectivesTotal == null ? "display:none;" : null;
	}
	
	/**
	 * 商品グループ名ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getGoodsGroupNameTpTitle() {
		return this.syohinGItems.get(this.syohinGIndex).getGoodsGroupName();
	}

	/**
	 * 売上目標金額 nullチェック
	 * @return
	 */
	public boolean isNullObjectivesProceeds() {
		
		return this.objectivesProceeds == null ? true : false;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
}
