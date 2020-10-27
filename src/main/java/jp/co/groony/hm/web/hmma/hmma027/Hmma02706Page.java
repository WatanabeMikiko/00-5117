/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma027/Hmma02706Page.java,v 1.16 2010/09/06 08:40:40 anzawa Exp $
 * VERSION   : $Revision: 1.16 $
 * DATE      : $Date: 2010/09/06 08:40:40 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma027;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.SalesObjectivesMonthlyStaffDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 月別売上目標
 * @author fukuie
 *
 */
public class Hmma02706Page extends Hmma027Page {
	
	/**
	 * 年を遷移させるときに、選択中の年を格納する為の変数
	 */
	@PageScope
	public Integer nowYear;
	
	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;
	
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
	 * 売上目標リストインデックス
	 */
	@PageScope
	public Integer salesObjectivesMonthlyStaffIndex;
	
	/**
	 * 年月
	 */
	@PageScope
	public String openMonthDisp;
	
	/**
	 * 売上実績
	 */
	@SubapplicationScope
	@NumberConverter(pattern = "#,##0")
	public Integer objectivesTotal;
	
	/**
	 * 合計 売上実績
	 */
	@SubapplicationScope
	@NumberConverter(pattern = "#,##0")
	public Integer totalObjectivesTotal;
	
	/**
	 * 合計 売上実績(担当者別)
	 */
	@SubapplicationScope
	public  List<SalesObjectivesMonthlyStaffDto> totalObjectivesTotalHaUserItems;
	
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
	 * 前の年格納
	 */
	@PageScope
	public String prevPeriod;
	
	/**
	 * 編集ボタンを押してこのページまで来たかどうかを判断する為のフラグ
	 * 表示項目制御に使用
	 */
	@SubapplicationScope
	public boolean editFlg;
	
	/**
	 * 次の画面から戻るボタンで戻ってきた時に、目標値が消去されてしまうのを防ぐ為のフラグ
	 */
	@SubapplicationScope
	public boolean prevClickFlg;
	
	/**
	 * 値が変更された時にtrueになる。
	 * 更新処理を踏まないで遷移しようとした場合アラートを出す為のフラグ。
	 */
	@PageScope
	public boolean moveAlertFlg;
	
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
	 * 保存してページ遷移するフラグ
	 */
	@PageScope
	public boolean objSaveFlag;
	
	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;
	
	/**
	 * 販促ユーザー名
	 */
	@SubapplicationScope
	public List<HansokuUserDto> haUserItems;
	
	/**
	 * 売上目標
	 */
	@PageScope
	public List<SalesObjectivesMonthlyStaffDto> salesObjectivesMonthlyStaffItems;
	
	/**
	 * 販促ユーザー名
	 */
	@PageScope
	public String haUserName;
	
	/**
	 * 販促ユーザーインデックス
	 */
	@SubapplicationScope
	public Integer haUserIndex;

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02706Logic hmma02706Logic;
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 制御項目 									*/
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
		
		if(this.isScreenModeInput()) this.titleValue = "月別目標入力";
		if(this.isScreenModeView()) this.titleValue = "月別目標確認";
		if(this.isScreenModeEdit()) this.titleValue = "月b別目標編集";
		
		//年リストをフォーム用リストで作成
		this.periodItems = this.hmma02706Logic.getYearFormList(this.hansokuUserDto.getCompanyCd(),this, null);
		
		if( null == this.period ) {
			//選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			
			// 入力月の一番新しい年を取得
			this.period = 
				this.hmma02706Logic.selectPeriod(
						this.periodItems, 
						this.hmma02706Logic.selectMonthlyDate(this.hansokuUserDto.getCompanyCd(), officeCd));
		}
		
		//初期年取得(現年)
		if( null == this.period ) 
			this.period = this.hmma02706Logic.selectPeriod(
					this.periodItems, GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMM"));
		
		for (FormListDto flDto : this.periodItems) {
			if (this.period.equals(flDto.getValue())) this.periodLabel = flDto.getLabel();
		}
		
		//店舗グループセット
		this.initTenpoGroup(false);
				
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
	
	/**
	 * 表作成ボタン（非表示、年・月・店舗変更時押される）
	 * @return
	 */
	public Class doCreate() throws Exception{
		
		if (this.objSaveFlag) {
			//登録
			this.hmma02706Logic.insSalesObjectivesMonthly(this);
			if(isCustomizeRinx()){
				this.hmma02706Logic.insSalesObjectivesMonthlyHaUser(this);
			}			
		}
		
		//売上目標作成
		this.createSalesProceeds();
		
		return null;
	}
	
	/**
	 * 売上目標作成
	 */
	public void createSalesProceeds() throws Exception{
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		//店舗に所属する販促ユーザ取得
		this.haUserItems
		= this.hansokuUserDao.selectByOfficeCdHoliday2(this.hansokuUserDto.getCompanyCd(),officeCd);
		
					
		//日付ごとの売上目標取得
		this.objItems = this.hmma02706Logic.selectYearSalesObjectives(this.hansokuUserDto.getCompanyCd(), officeCd, this.period);
		
		//当年目標合計取得	
		this.totalObjectivesTotal = this.hmma02706Logic.selectMonthTotalSalesObjectives(this.hansokuUserDto.getCompanyCd(), officeCd, this.period);

		if(isCustomizeRinx()){
			//担当者別の日付ごとの売上目標取得
			getSalesObjectivesMonthlyStaff(officeCd);
			
			//当年目標合計取得(担当者別)
			getTotalObjectivesTotalHaUser(officeCd,this.period);
		}		
		this.moveAlertFlg = false;
	}
	
	/**
	 * 前年分コピー
	 * @return
	 * @throws Exception
	 */
	public void createPrevSalesProceeds() throws Exception{
		
		this.prevPeriod = null;
		
		for (int i=1; i<this.periodItems.size(); i++) {
			FormListDto flDto = this.periodItems.get(i);
			if (this.period.equals(flDto.getValue())) {
				this.prevPeriod = this.periodItems.get(i-1).getValue();
				break;
			}
		}
		
		if (this.prevPeriod == null) {
			throw new SRuntimeException("Wapp1271");
		}
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		
		
		//商品グループごとの売上目標取得
		this.objItems = 
			this.hmma02706Logic.selectPrevYearSalesObjectives(
					this.hansokuUserDto.getCompanyCd(), officeCd, this.period, this.prevPeriod);
					
		this.totalObjectivesTotal = 
			this.hmma02706Logic.selectMonthTotalSalesObjectives(
					this.hansokuUserDto.getCompanyCd(), officeCd, this.prevPeriod);
	
		if(isCustomizeRinx()){
			//担当者別の日付ごとの売上目標取得
			getSalesObjectivesMonthlyStaffPreYear(officeCd);
					
			//目標合計取得(担当者別)
			getTotalObjectivesTotalHaUser(officeCd,this.prevPeriod);			
		}
		
		if (this.totalObjectivesTotal != null) this.moveAlertFlg = true;
		
	}
	
	/**
	 * 前年分コピーボタン押下時
	 * @return
	 * @throws Exception
	 */
	public Class doPrevYearCopy() throws Exception{
		
		this.createPrevSalesProceeds();
		
		return null;
	}
		
	/**
	 * 日別売上目標を入力ボタン
	 * @throws Exception 
	 */
	public Class doHmma02704() throws Exception {
		
		if (this.objSaveFlag) {
			//登録
			this.hmma02706Logic.insSalesObjectivesMonthly(this);
		}
		
		ObjectivesDto odto = this.objItems.get(this.objIndex);
		
		Calendar calOpenDate = Calendar.getInstance();
		
		calOpenDate.setTime(odto.getOpenDate());
		
		//年
		this.year = calOpenDate.get(Calendar.YEAR);
		//月
		this.month = calOpenDate.get(Calendar.MONTH) + 1;
		
		return Hmma02704Page.class;
	}	
	
	/**
	 * 目標管理トップへ遷移
	 * @return
	 * @throws Exception
	 */
	@TakeOver(type = TakeOverType.EXCLUDE, properties = "period")
	public Class doHmma02700() throws Exception {
		
		if (this.objSaveFlag) {
			//登録
			this.hmma02706Logic.insSalesObjectivesMonthly(this);
			
			if(isCustomizeRinx()){
				this.hmma02706Logic.insSalesObjectivesMonthlyHaUser(this);
			}		
		}
		
		return Hmma02700Page.class;
	}
	
	/**
	 * 保存ボタン押下時
	 * @return
	 * @throws Exception 
	 * @throws Exception
	 */
	public Class doSaveObj() throws Exception {

		//登録
		this.hmma02706Logic.insSalesObjectivesMonthly(this);		

		if(isCustomizeRinx()){
			this.hmma02706Logic.insSalesObjectivesMonthlyHaUser(this);
			
			//合計値を取り直す。
			
			//選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			
			//当年目標合計取得	
			this.totalObjectivesTotal = this.hmma02706Logic.selectMonthTotalSalesObjectives(this.hansokuUserDto.getCompanyCd(), officeCd, this.period);
			
			//目標合計取得(担当者別)
			getTotalObjectivesTotalHaUser(officeCd,this.period);
		}	
		
		return null;
	}
	
	/**
	 * 編集ボタン押下時
	 * @return
	 * @throws Exception
	 */
	public Class doObjEdit() {

		this.screenMode = HmConst.SALES_OBJECTIVES_EDIT_MODE;
		
		return null;
	}
	
	/**
	 * 確認ボタン押下時
	 * @return
	 * @throws Exception 
	 * @throws Exception
	 */
	public Class doObjView() throws Exception {

		this.screenMode = HmConst.SALES_OBJECTIVES_VIEW_MODE;
		
		if (this.objSaveFlag) {
			//登録
			this.hmma02706Logic.insSalesObjectivesMonthly(this);			
			if(isCustomizeRinx()){
				this.hmma02706Logic.insSalesObjectivesMonthlyHaUser(this);
			}			
		}
		
		return Hmma02706Page.class;
	}
	
	/**
	 * 保存して翌年を入力ボタンを押下時
	 * @return
	 * @throws Exception
	 */
	public Class doNextYear() throws Exception{

		if (this.moveAlertFlg) {
			//登録
			this.hmma02706Logic.insSalesObjectivesMonthly(this);
			if(isCustomizeRinx()){
				this.hmma02706Logic.insSalesObjectivesMonthlyHaUser(this);
			}			
		}
				
		String[] v = period.split("-");
		Date ending = GrDate.strToDate3(v[1] + "01", "yyyyMMdd");
		
		ending = GrDate.addMonth(ending,1);
		
		//年リストをフォーム用リストで作成
		this.periodItems = this.hmma02706Logic.getYearFormList(this.hansokuUserDto.getCompanyCd(),this, GrDate.dateToTimestamp(ending));

		for (int i=0; i<this.periodItems.size()-1; i++) {
			FormListDto flDto = this.periodItems.get(i);
			if (this.period.equals(flDto.getValue())) {
				this.period = this.periodItems.get(i+1).getValue();
				break;
			}
		}
		
		//売上目標作成
		this.createSalesProceeds();
		
		return null;
	}
	
	/**
	 * 日付ごとの担当者別売上目標取得
	 * @param officeCd
	 * @throws Exception 
	 */
	private void getSalesObjectivesMonthlyStaff(Integer officeCd) throws Exception{
		int i = 1;
		for (ObjectivesDto objectivesDto : this.objItems) {
			//日付取得
			Timestamp objectivesDate = objectivesDto.getOpenDate();
					
			//売上目標取得(担当者別)
			List<SalesObjectivesMonthlyStaffDto> salesObjectivesMonthlyStaffList = this.hmma02706Logic.selectYearSalesObjectivesHaUser
					(this.hansokuUserDto.getCompanyCd(), officeCd, objectivesDate);
			List<SalesObjectivesMonthlyStaffDto> salesObjectivesMonthlyStaffDtoList = new ArrayList<SalesObjectivesMonthlyStaffDto>();
					
			if(salesObjectivesMonthlyStaffList == null){
				//データが取れなかったときは新規でデータをつめる
				for (HansokuUserDto hansokuUserDto : this.haUserItems){					
					SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto = new SalesObjectivesMonthlyStaffDto();
					salesObjectivesMonthlyStaffDto.setCompanyCd(this.hansokuUserDto.getCompanyCd());
					salesObjectivesMonthlyStaffDto.setOfficeCd(officeCd);
					salesObjectivesMonthlyStaffDto.setHaUserId(hansokuUserDto.getHaUserId());
					salesObjectivesMonthlyStaffDto.setObjectivesDate(objectivesDate);
					salesObjectivesMonthlyStaffDtoList.add(salesObjectivesMonthlyStaffDto);
				}
			} else {
				for (HansokuUserDto hansokuUserDto : this.haUserItems){
					boolean haUserFlg = false; 
					for(SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto : salesObjectivesMonthlyStaffList){
						//データが取れた場合はそのデータをつめる
						if(hansokuUserDto.getHaUserId().equals(salesObjectivesMonthlyStaffDto.getHaUserId())){
							salesObjectivesMonthlyStaffDtoList.add(salesObjectivesMonthlyStaffDto);
							haUserFlg = true;
						}
					}
					if(!haUserFlg){
						//データが無かった場合は新規でデータをつめる
						SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto = new SalesObjectivesMonthlyStaffDto();
						salesObjectivesMonthlyStaffDto.setCompanyCd(this.hansokuUserDto.getCompanyCd());
						salesObjectivesMonthlyStaffDto.setOfficeCd(officeCd);
						salesObjectivesMonthlyStaffDto.setHaUserId(hansokuUserDto.getHaUserId());
						salesObjectivesMonthlyStaffDto.setObjectivesDate(objectivesDate);
						salesObjectivesMonthlyStaffDtoList.add(salesObjectivesMonthlyStaffDto);
					}					
				}				
			}
			objectivesDto.setSalesObjectivesMonthlyStaffItems(salesObjectivesMonthlyStaffDtoList);
		}
		
	}
	
	/**
	 * 日付ごとの担当者別売上目標取得(前年)
	 * @param officeCd
	 * @throws Exception 
	 */
	private void getSalesObjectivesMonthlyStaffPreYear(Integer officeCd) throws Exception{
		int i = 1;
		for (ObjectivesDto objectivesDto : this.objItems) {
			//日付取得
			Timestamp objectivesDate = objectivesDto.getOpenDate();
			Date objectivesDateDate = new Date(objectivesDate.getTime());
			Calendar objectivesDateCalendar = Calendar.getInstance();
			objectivesDateCalendar.setTime(objectivesDateDate);
			objectivesDateCalendar.add(Calendar.YEAR, -1);
			objectivesDateDate = objectivesDateCalendar.getTime();
			Timestamp objectivesDatePreYaer = new Timestamp(objectivesDateDate.getTime());
		   				
			//売上前年目標取得(担当者別)
			List<SalesObjectivesMonthlyStaffDto > salesObjectivesMonthlyStaffPreYear = this.hmma02706Logic.selectYearSalesObjectivesHaUser
					(this.hansokuUserDto.getCompanyCd(), officeCd, objectivesDatePreYaer);
					
			//売上目標取得(担当者別)
			List<SalesObjectivesMonthlyStaffDto> salesObjectivesMonthlyStaffList = this.hmma02706Logic.selectYearSalesObjectivesHaUser
					(this.hansokuUserDto.getCompanyCd(), officeCd, objectivesDate);
			
			List<SalesObjectivesMonthlyStaffDto> salesObjectivesMonthlyStaffDtoList = new ArrayList<SalesObjectivesMonthlyStaffDto>();
					
			if(salesObjectivesMonthlyStaffPreYear == null){
				for (HansokuUserDto hansokuUserDto : this.haUserItems){	
					//前年度データが取れなかったときは新規でデータをつめる
					
					SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto = new SalesObjectivesMonthlyStaffDto();
					salesObjectivesMonthlyStaffDto.setCompanyCd(this.hansokuUserDto.getCompanyCd());
					salesObjectivesMonthlyStaffDto.setOfficeCd(officeCd);
					salesObjectivesMonthlyStaffDto.setHaUserId(hansokuUserDto.getHaUserId());
					salesObjectivesMonthlyStaffDto.setObjectivesDate(objectivesDate);
					salesObjectivesMonthlyStaffDtoList.add(salesObjectivesMonthlyStaffDto);
				}
			} else {
				for (HansokuUserDto hansokuUserDto : this.haUserItems){
					boolean  objectivesProceedsGettingFlg = false; 
					for(SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto : salesObjectivesMonthlyStaffList){
						if(hansokuUserDto.getHaUserId().equals(salesObjectivesMonthlyStaffDto.getHaUserId())){
							boolean objectivesProceedsGettingPreYearFlg = false;
							for(SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffPreYearDto : salesObjectivesMonthlyStaffPreYear){
								//当年のデータがあり、前年度データもあった場合は目標金額に前年度金額をつめる
								if(salesObjectivesMonthlyStaffDto.getHaUserId().equals(salesObjectivesMonthlyStaffPreYearDto.getHaUserId())){
									salesObjectivesMonthlyStaffDto.setObjectivesProceeds(salesObjectivesMonthlyStaffPreYearDto.getObjectivesProceeds());
									salesObjectivesMonthlyStaffDtoList.add(salesObjectivesMonthlyStaffDto);
									objectivesProceedsGettingPreYearFlg = true;
								}								
							}
							if(!objectivesProceedsGettingPreYearFlg){
								//当年のデータがあり、前年度データがない場合は目標金額にnullをつめる
								
								salesObjectivesMonthlyStaffDto.setObjectivesProceeds(null);
								salesObjectivesMonthlyStaffDtoList.add(salesObjectivesMonthlyStaffDto);
							}
							objectivesProceedsGettingFlg = true;
						}						
					}
					if(!objectivesProceedsGettingFlg){
					//当年のデータがない場合は、新規でデータをつめる
						SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto = new SalesObjectivesMonthlyStaffDto();
						salesObjectivesMonthlyStaffDto.setCompanyCd(this.hansokuUserDto.getCompanyCd());
						salesObjectivesMonthlyStaffDto.setOfficeCd(officeCd);
						for(SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffPreYearDto : salesObjectivesMonthlyStaffPreYear){
							if(salesObjectivesMonthlyStaffPreYearDto.getHaUserId().equals(hansokuUserDto.getHaUserId())){
								//当年のデータがなく、前年度のデータがある場合は前年度目標金額をつめる
								salesObjectivesMonthlyStaffDto.setObjectivesProceeds(salesObjectivesMonthlyStaffPreYearDto.getObjectivesProceeds());
							}
						}
						salesObjectivesMonthlyStaffDto.setHaUserId(hansokuUserDto.getHaUserId());
						salesObjectivesMonthlyStaffDto.setObjectivesDate(objectivesDate);
						salesObjectivesMonthlyStaffDtoList.add(salesObjectivesMonthlyStaffDto);
					}					
				}				
			}
			objectivesDto.setSalesObjectivesMonthlyStaffItems(salesObjectivesMonthlyStaffDtoList);
		}
		
	}
	
	/**
	 * 当年目標合計取得(担当者別)
	 * @throws Exception 
	 */
	private void getTotalObjectivesTotalHaUser(Integer officeCd, String periodStr) throws Exception{
		this.totalObjectivesTotalHaUserItems = new ArrayList<SalesObjectivesMonthlyStaffDto>();
		for (HansokuUserDto hansokuUserDto : this.haUserItems){
			Integer total = this.hmma02706Logic.selectMonthTotalSalesObjectivesHaUser(this.hansokuUserDto.getCompanyCd(), officeCd, hansokuUserDto.getHaUserId(), periodStr);
			SalesObjectivesMonthlyStaffDto salesObjectivesMonthlyStaffDto = new SalesObjectivesMonthlyStaffDto();
			salesObjectivesMonthlyStaffDto.setObjectivesProceeds(total);
			this.totalObjectivesTotalHaUserItems.add(salesObjectivesMonthlyStaffDto);	
		}		
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
	/**
	 * onchange設定
	 * @return
	 */
	public String getobjectivesTotalOnchange(){
		return "totalSum('" + this.objItems.size() + "','" + this.objIndex + "');";
	}
	
	/**
	 * onchange設定
	 * @return
	 */
	public String getobjectivesProceedsOnchange(){
		return "totalSumHaUser('" + this.objItems.size() + "','" + this.salesObjectivesMonthlyStaffIndex + "');";
	}
	
	/**
	 * onchange設定
	 * @return
	 */
	public String getPeriodOnchange(){
		return "linkSubmitSaveAlert('doCreate');";
	}	
	
	/**
	 * 売上目標のstyle設定
	 * @return
	 */
	public String getObjectivesTotalStyle(){
		return this.isScreenModeView() ?  "display:none" : null;
	}
	
	/**
	 * 売上目標のstyle設定
	 * @return
	 */
	public String getObjectivesProceedsStyle(){
		return this.isScreenModeView() ?  "display:none" : null;
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getsrRowStyleClass() {
		
		String ret = "";
		
		//奇数行
		if((objIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;
				
		return ret;
	}

	/**
	 * 売上目標金額 nullチェック
	 * @return
	 */
	public boolean isNullObjectivesTotal() {
		
		return this.objectivesTotal == null ? true : false;
	}
	
	/**
	 * 売上目標金額(担当者) nullチェック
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

	
	/**
	 * 日別売上目標を入力のオンクリックイベント
	 * @return
	 */
	public String getdoHmma02704LinkOnclick() {
		
		return 	"linkSubmitSaveAlert('includeChildBody:hmma02706Form:objItems:" + this.objIndex + ":doHmma02704');";
		
	}
}
