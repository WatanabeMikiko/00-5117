/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma027/Hmma02702Logic.java,v 1.8 2010/09/01 10:03:53 anzawa Exp $
 * VERSION   : $Revision: 1.8 $
 * DATE      : $Date: 2010/09/01 10:03:53 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma027;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.SalesObjectivesDailyDao;
import jp.co.groony.hm.dao.SalesObjectivesGoodsGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.SalesObjectivesGoodsGroupDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 商品単位目標入力ロジック
 * @author fukuie
 *
 */
public class Hmma02702Logic extends Hmma027Logic {
	
	/*----------------------------------------------*/
	/* メンバ変数										*/
	/*----------------------------------------------*/
	
	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;
	
	/**
	 * 目標設定DAO
	 */
	public ObjectivesDao objectivesDao;
	
	/**
	 * 売上目標（商品グループ単位）DAO
	 */
	public SalesObjectivesGoodsGroupDao salesObjectivesGoodsGroupDao;
	
	/**
	 * 売上目標（日単位）DAO
	 */
	public SalesObjectivesDailyDao salesObjectivesDailyDao;
	
	/**
	 * 商品グループ別目標金額合計リスト
	 */
	private List<Integer> totalList; 
	
	/**
	 * 入力済み、続きからを選ばれた場合、入力月の一番新しいデータをセレクト
	 */
	public String selectGoodsGroupDate(Integer companyCd, Integer officeCd){
		return this.salesObjectivesGoodsGroupDao.selectToDate(companyCd, officeCd);
	}
	
	/**
	 * 商品グループ取得
	 */
	public List<GoodsGroupDto> selectGoodsGroup(Integer companyCd, Integer officeCd){
		Integer cutGoodsGroupNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02702.ggName.cutsize");
		return this.goodsGroupDao.selectByOfficeCd2(companyCd, officeCd, cutGoodsGroupNameSize);
	}
	
	/**
	 * 商品グループごとの合計値をリストで取得
	 */
	public List<SalesObjectivesGoodsGroupDto> selectMonthlyDayTotalSalesObjectives(Integer companyCd,Integer officeCd,Integer year,Integer month,List<GoodsGroupDto> ggItems) throws Exception{
		
		//集計月作成（1日）
		Timestamp date = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		
		//商品グループ別売上目標取得
		List<SalesObjectivesGoodsGroupDto> soggDto = this.salesObjectivesGoodsGroupDao.selectTotalSalesObjectivesMonth(companyCd, officeCd, date);

		return soggDto;
	}
	
	/**
	 * 月の目標合計取得
	 */
	public Integer selectMonthTotalSalesObjectives(Integer companyCd,Integer officeCd,Integer year,Integer month) throws Exception{
		
		//集計月作成（1日）
		Timestamp date = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		
		//月の売上目標取得
		Integer monthProceeds = this.objectivesDao.selectSalesObjectivesGoodsGroupTotal(companyCd, officeCd, date);

		return monthProceeds;
	}
	
	/**
	 * 商品ごとの目標と、その日の合計値を算出
	 */
	public List<ObjectivesDto> selectMonthlySalesObjectives(Integer companyCd,Integer officeCd,Integer year,Integer month,List<GoodsGroupDto> ggItems) throws Exception{
		
		//集計月作成（1日）
		Timestamp date = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		
		//月間売上実績取得
		List<ObjectivesDto> objItems = this.objectivesDao.selectSalesObjectivesGoods(companyCd, officeCd, date);
		
		//商品グループ別売上目標取得
		List<SalesObjectivesGoodsGroupDto> salObjItems = this.salesObjectivesGoodsGroupDao.selectSalesObjectivesMonth(companyCd, officeCd, date);
		
		int objItemsIndex = 0; 
		
		//商品グループ別売上インデックス
		int salObjItemsIndex = 0;

		//月間売上実績のリストに商品グループ別売上を設定
		for(ObjectivesDto objDto : objItems){
			List<SalesObjectivesGoodsGroupDto> SalesObjectivesGoodsGroupItems = new ArrayList<SalesObjectivesGoodsGroupDto>();
			for(GoodsGroupDto ggDto : ggItems){
				
				if(GrDate.timestampToStr(objDto.getOpenDate(),"yyyyMMdd").equals(
						GrDate.timestampToStr(salObjItems.get(salObjItemsIndex).getObjectivesDate(),"yyyyMMdd"))
						&& ggDto.getGoodsGroup().equals(salObjItems.get(salObjItemsIndex).getGoodsGroup()) ) {
					SalesObjectivesGoodsGroupItems.add(salObjItems.get(salObjItemsIndex));
					salObjItemsIndex++;
				}else{
					//エラー
					throw new SRuntimeException("Eapp0001");
				}
			}
			
			objDto.setSoggItems(SalesObjectivesGoodsGroupItems);
			objItemsIndex++;
		}
		
		return objItems;
	}
	
	
	
	/**
	 * 前月分の目標値をコピーして、今月の目標値を上書きしてリスト再取得
	 */
	public List<ObjectivesDto> selectPrevMonthlySalesObjectives(Integer companyCd,Integer officeCd,Integer year,Integer month,Integer prevYear,Integer prevMonth,List<GoodsGroupDto> ggItems,Hmma02702Page page) throws Exception{
		
		//集計月作成（1日）
		Timestamp date = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		
		//集計月作成（1日）
		Timestamp prevDate = GrDate.dateToTimestamp(GrDate.strToDate3(prevYear+ "/" + prevMonth + "/1" , "yyyy/MM/dd"));

		
		//月間売上実績取得
		List<ObjectivesDto> objItems = this.objectivesDao.selectSalesObjectivesGoods(companyCd, officeCd, date);
		
		//商品グループ別売上目標取得
		List<SalesObjectivesGoodsGroupDto> salObjItems = this.salesObjectivesGoodsGroupDao.selectSalesObjectivesMonth(companyCd, officeCd, date);
		
		//商品グループ別売上目標取得
		List<SalesObjectivesGoodsGroupDto> salPrevObjItems = this.salesObjectivesGoodsGroupDao.selectSalesObjectivesMonth(companyCd, officeCd, prevDate);
		
		//日付カウント　前月と当月の比較に使用
		int dayLimit = 0;
		
		//商品グループ数カウント
		int ggIndex;
		
		this.totalList = new ArrayList<Integer>();
		
		//商品グループ別売上インデックス
		int salObjItemsIndex = 0;
		
		//コピー時に、日別の合計が入ってこない事への対応
		Integer dailyTotal;
		
		boolean notNullFlg;
		
		for(int i=0;i<ggItems.size();i++){
			this.totalList.add(null);
		}
		
		//月間売上実績のリストに商品グループ別売上を設定
		for(ObjectivesDto objDto : objItems){
			
			ggIndex = 0;
			
			//当月の日数より前月の日数の方が多い時、途中で抜ける
			if(objItems.size() < dayLimit){
				break;
			}else{
				//当月の日数より前月の日数の方が少ない時、elseに飛び、残りの日数を空白で埋める。
				if(salPrevObjItems.size() > salObjItemsIndex  ){
					if(!objDto.isHolidayFlg()){
					
						dailyTotal = null;
						notNullFlg = false;
						List<SalesObjectivesGoodsGroupDto> SalesObjectivesGoodsGroupItems = new ArrayList<SalesObjectivesGoodsGroupDto>();
						for(GoodsGroupDto ggDto : ggItems){
							
							if(GrDate.timestampToStr(objDto.getOpenDate(),"dd").equals(GrDate.timestampToStr(salPrevObjItems.get(salObjItemsIndex).getObjectivesDate(),"dd"))
									&& ggDto.getGoodsGroup().equals(salPrevObjItems.get(salObjItemsIndex).getGoodsGroup()) ) {
								
								salObjItems.get(salObjItemsIndex).setObjectivesProceeds(salPrevObjItems.get(salObjItemsIndex).getObjectivesProceeds());
								
								if(salPrevObjItems.get(salObjItemsIndex).getObjectivesProceeds()!=null){
									salObjItems.get(salObjItemsIndex).setUpdateFlg(true);
								}
								
								SalesObjectivesGoodsGroupItems.add(salObjItems.get(salObjItemsIndex));
								
								//値が入っており、かつ、フラグが立っていれば加算
								if(salPrevObjItems.get(salObjItemsIndex).getObjectivesProceeds()!=null && notNullFlg == true){
									dailyTotal += salPrevObjItems.get(salObjItemsIndex).getObjectivesProceeds();
								}
								
									if(this.totalList.get(ggIndex)==null){
										this.totalList.set(ggIndex, salPrevObjItems.get(salObjItemsIndex).getObjectivesProceeds());
									}else if(salPrevObjItems.get(salObjItemsIndex).getObjectivesProceeds()!=null){
										this.totalList.set(ggIndex, this.totalList.get(ggIndex)+salPrevObjItems.get(salObjItemsIndex).getObjectivesProceeds());
									}
								
								//値が入っており、かつ、フラグが立っていなかったら、代入
								if(salPrevObjItems.get(salObjItemsIndex).getObjectivesProceeds()!=null && notNullFlg == false){
									dailyTotal = salPrevObjItems.get(salObjItemsIndex).getObjectivesProceeds();
									notNullFlg = true;
								}
								
								salObjItemsIndex++;
								ggIndex++;
								
							}else{
								//エラー
								throw new SRuntimeException("Eapp0001");
							}
						}
						objDto.setObjectivesTotal(null);
						
						//フラグが立っていれば、セットする。
						if(notNullFlg == true){
							objDto.setObjectivesTotal(dailyTotal);
						}
						
						objDto.setSoggItems(SalesObjectivesGoodsGroupItems);
						dayLimit++;
					}else{
						salObjItemsIndex += ggItems.size();
						dayLimit++;
					}
				}else{
					List<SalesObjectivesGoodsGroupDto> ExtraItems = new ArrayList<SalesObjectivesGoodsGroupDto>();
					for(GoodsGroupDto ggExtDto : ggItems){
						
						SalesObjectivesGoodsGroupDto extDto = new SalesObjectivesGoodsGroupDto();
						extDto.setObjectivesDate(objDto.getOpenDate());
						extDto.setGoodsGroup(ggExtDto.getGoodsGroup());
						ExtraItems.add(new SalesObjectivesGoodsGroupDto());
					}
					
					this.setTotalList(this.totalList);
					objDto.setSoggItems(ExtraItems);
				}
			}
		}
		
		return objItems;
	}
	
	/**
	 * 
	 * @param page
	 * @return
	 */
	public int insSalesObjectivesDailyIns(final Hmma02702Page page){
		
		int cnt = 0;
		
		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));
		String tantouName = page.getHansokuUserDto().getHaUserId();
		
		try{
			cnt += this.salesObjectivesDailyDao.deleteDaily(page.getHansokuUserDto().getCompanyCd(), officeCd, page.objItems.get(0).getOpenDate());
			
			cnt += this.salesObjectivesDailyDao.insertDaily(page.getHansokuUserDto().getCompanyCd(), officeCd, page.objItems.get(0).getOpenDate(), tantouName);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		
		return cnt;
	}
	
	/**
	 * 
	 * @param page
	 * @return
	 */
	public int insSalesObjectivesMonthlyIns(final Hmma02702Page page){
		
		int cnt = 0;
		
		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));
		String tantouName = page.getHansokuUserDto().getHaUserId();
		
		try{
			cnt = this.salesObjectivesMonthlyDao.deleteMonthly(page.getHansokuUserDto().getCompanyCd(), officeCd, page.objItems.get(0).getOpenDate());
			
			cnt = this.salesObjectivesMonthlyDao.insertMonthly(page.getHansokuUserDto().getCompanyCd(), officeCd, page.objItems.get(0).getOpenDate(), tantouName);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
		return cnt;
	}

	/**
	 * @return totalList
	 */
	public List<Integer> getTotalList() {
		return totalList;
	}

	/**
	 * @param totalList 設定する totalList
	 */
	public void setTotalList(List<Integer> totalList) {
		this.totalList = totalList;
	}
	
	/**
	 * 年リストをフォーム用リストで作成
	 * @author fukuie
	 * @param companyCd ：会社コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getYearFormList(final Integer companyCd,final Hmma02702Page page) throws ParseException {
		
		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));
		
		if( null == companyCd ){
			return null;
		}
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		//初回売上目標データ取得
		Timestamp firstDate = this.salesObjectivesGoodsGroupDao.selByFast(companyCd,officeCd);
		
		//最新日付売上目標データ取得
		Timestamp lastDate = this.salesObjectivesGoodsGroupDao.selByLast(companyCd,officeCd);
		
		//初回売上目標データの1日を取得
		int firstYear;
		Integer lastYear=null;
		if( null == firstDate ){
			//目標がない場合現在のデータ
			firstYear = Integer.parseInt(GrDate.getSysDateTimeStr("yyyy"));
			
		}else{
			firstYear = Integer.parseInt(GrDate.timestampToStr( firstDate, "yyyy"));
			
			lastYear = Integer.parseInt(GrDate.timestampToStr( lastDate, "yyyy"));
		}
		//現月の1日を取得
		int thisYear = Integer.parseInt(GrDate.getSysDateTimeStr("yyyy"));		
	
		for( int year = firstYear ; year <= thisYear ; year ++ ){
			//初回～現年までの年リスト取得
    		FormListDto fldto = new FormListDto(Integer.toString(year), Integer.toString(year));
    		formList.add(fldto);
    		    		
	     }
		if(lastYear != null){
			if(thisYear==lastYear){
	    		FormListDto fldto = new FormListDto(Integer.toString(thisYear+1), Integer.toString(thisYear+1));
	    		formList.add(fldto);
			}else if(lastYear>thisYear){
				for(int y=thisYear;y<=lastYear;y++){
		    		FormListDto fldto = new FormListDto(Integer.toString(y+1), Integer.toString(y+1));
		    		formList.add(fldto);
				}
			}
			
		}
			
		return formList;
	}
	
	/**
	 * 商品グループ　インサート
	 * @author fukuie
	 */
	public int insSalesObjectivesGoodsGroup(final Hmma02702Page page){

		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));

		int cnt = 0;
		for(ObjectivesDto objDto :page.objItems){
			for(SalesObjectivesGoodsGroupDto soggDto:objDto.getSoggItems()){
					//会社コードが入っているにも関わらず、値がnullの場合、削除
				if(soggDto.getCompanyCd() != null && soggDto.getObjectivesProceeds() == null){
					try{
						cnt += this.salesObjectivesGoodsGroupDao.deleteGoods(
								page.getHansokuUserDto().getCompanyCd(),
								officeCd,soggDto.getGoodsGroup(),
								soggDto.getObjectivesDate());
					}catch(NotSingleRowUpdatedRuntimeException e){
						// 排他エラー
						throw new SRuntimeException("Wapp0001");
					}
				}else if(soggDto.isUpdateFlg() && soggDto.getObjectivesProceeds() != null){
					if(soggDto.getCompanyCd() == null){
						
						soggDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());	//会社コード
						soggDto.setOfficeCd(officeCd);									//オフィスコード
						soggDto.setRegUser(page.getHansokuUserDto().getHaUserId());		//登録ユーザ
						soggDto.setRegDate(GrDate.getSysTimestamp());					//登録日付
						soggDto.setUpdUser(page.getHansokuUserDto().getHaUserId());		//更新ユーザ
						soggDto.setTimestamp(GrDate.getSysTimestamp());					//更新日付
						try{
							cnt += this.salesObjectivesGoodsGroupDao.insert(soggDto);
						}catch(NotSingleRowUpdatedRuntimeException e){
							// 排他エラー
							throw new SRuntimeException("Wapp0001");
						}
					}else{
						soggDto.setUpdUser(page.getHansokuUserDto().getHaUserId());		//更新ユーザ
						try{
							cnt += this.salesObjectivesGoodsGroupDao.update(soggDto);
						}catch(NotSingleRowUpdatedRuntimeException e){
							// 排他エラー
							throw new SRuntimeException("Wapp0001");
						}
					}
				}
			}
		}

		return cnt;
	}
	
	/**
	 * 日別売上目標の合計金額を取得する。
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param year		年
	 * @param month		月
	 * @return 日別売上目標の合計金額
	 */
	public Integer sumObjectivesProceedsMonthly(Integer companyCd, Integer officeCd, Integer year, Integer month) throws ParseException {
		
		//集計月作成（1日）
		Timestamp date = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		
		//月の売上目標取得
		Integer monthProceeds = this.objectivesDao.selectSalesObjectivesMonth(companyCd, officeCd, date);

		return monthProceeds;	
	}

}
