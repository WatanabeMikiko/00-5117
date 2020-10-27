/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;


import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021Logic;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * 初診率・継続率分析表 ロジック
 * @author nishiki
 *
 */
public class Hmma022J1Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	public PersistencyRateDao persistencyRateDao;
	public CHanyouMastDao cHanyouMastDao;

	
	private static final String[] labelList = {
		"初診率 1-2",
		"継続率 2-3",
		"継続率 3-4",
		"継続率 4-5",
		"継続率 5-6",
		"継続率 6-7",
		"継続率 7-8",
		"継続率 8-9",
		"継続率 9-10",
		"完治率"
	};

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 初診率・継続率取得
	 */
	public List<PersistencyRateDto> selectJisseki(final Hmma022J1Page page, final HansokuUserDto huDto, boolean allFlg)throws ParseException{

		//集計月作成（1日）
		Timestamp firstDate = GrDate.dateToTimestamp(GrDate.strToDate3(page.year+ "/" + page.month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
	    cal.set(page.year,page.month-1,1);
	    int last = cal.getActualMaximum(Calendar.DATE);
	    cal.set(page.year,page.month-1,last);
	    Timestamp lastDate = new Timestamp(cal.getTimeInMillis());
		Timestamp tmpLastDate = lastDate;
		
		tmpLastDate = GrDate.rdownTimestamp(tmpLastDate, "HOUR");
	    
//	    // 集計月が当月の場合
//	    Timestamp currentDate = new Timestamp(System.currentTimeMillis());
//	    if(currentDate.getTime() < lastDate.getTime()){
//	    	tmpLastDate = currentDate;
//	    }
	    
	    // 店舗テンポラリ作成
	    this.persistencyRateDao.createTenpoTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup));
		this.persistencyRateDao.createTenpoTempPkey();
	    
	    // 予約テンポラリ作成
		this.persistencyRateDao.createReservationTemp(huDto.getCompanyCd(), firstDate, GrDate.addDate(tmpLastDate, page.includeDays + 1)); //戻り日数を含む
		this.persistencyRateDao.createReservationTempPkey();

	    // 計算過程テンポラリ作成
		this.persistencyRateDao.createCalculationProcess(huDto.getCompanyCd());

		List<PersistencyRateDto> prItems = new ArrayList<PersistencyRateDto>();

	    // 診療詳細区分・再来店数毎にデータ取得
		Long resultArray[] = new Long[33]; //11×3個
		//格納情報：
		// [新患]  0: 対象(初診) 、1～ 9: 戻り(継続)、10:戻り(完治) 
		// [再診] 11: 対象(初診)、12～20: 戻り(継続)、21:戻り(完治) 
		// [再来] 22: 対象(初診)、23～31: 戻り(継続)、32:戻り(完治) 

		//resultArray = this.persistencyRateDao.selectAnalysisAll(tmpLastDate); //LONG配列だと受け取れない
		Timestamp tmpNextMonthFirstDate = GrDate.addDate(tmpLastDate, 1);
		String result = this.persistencyRateDao.selectAnalysisAll(tmpNextMonthFirstDate); //仕方ないのでStringで受け取る
		if (result != null) {
			String[] resultStringArray = result.split(",");
			int j = 0;
			for (String analysis : resultStringArray) {
				resultArray[j] = Long.parseLong(analysis);
				j++;
			}
		} else {
			for(int j=0 ; j < resultArray.length; j++) {
				resultArray[j] = 0L;
			}
		}

		for(int i=0 ; i < 10; i++){
			PersistencyRateDto prdto = new PersistencyRateDto();
			
			// ラベル
			prdto.setLabel(labelList[i]);

			//	初診率 1-2,
			//	継続率 2-3,
			//	～
			//	継続率 9-10,
			if (i < 9 ) {
				// 対象(初診率 1-2)
				if(i==0){
					prdto.setSinkanTaisho(resultArray[0]);
					prdto.setSaisinTaisho(resultArray[11]);
					prdto.setSairaiTaisho(resultArray[22]);

					// 戻り
					prdto.setSinkanModori(resultArray[1]);
					prdto.setSaisinModori(resultArray[12]);
					prdto.setSairaiModori(resultArray[23]);

				// 対象(初診率 2-3 以降)
				}else{
					prdto.setSinkanTaisho(prItems.get(i-1).getSinkanModori());
					prdto.setSaisinTaisho(prItems.get(i-1).getSaisinModori());
					prdto.setSairaiTaisho(prItems.get(i-1).getSairaiModori());

					// 戻り
					prdto.setSinkanModori(resultArray[ 1+i]);
					prdto.setSaisinModori(resultArray[12+i]);
					prdto.setSairaiModori(resultArray[23+i]);
				}
			} else { //完治
				//完治の対象は対象(初診)と同じ
				prdto.setSinkanTaisho(resultArray[ 0]);
				prdto.setSaisinTaisho(resultArray[11]);
				prdto.setSairaiTaisho(resultArray[22]);

				// 戻り
				prdto.setSinkanModori(resultArray[10]);
				prdto.setSaisinModori(resultArray[21]);
				prdto.setSairaiModori(resultArray[32]);
			}	

			prItems.add(prdto);
		}

		// テンポラリテーブル削除
		this.persistencyRateDao.deleteTenpoTemp();
		this.persistencyRateDao.deleteReservationTemp();
		this.persistencyRateDao.deleteCalculationProcess();


		for(PersistencyRateDto prdto : prItems){
			
			/************
			*	新患	*
			*************/
			// 比率
			if (prdto.getSinkanModori() > 0
					&& prdto.getSinkanTaisho() > 0) {
				prdto.setSinkanHiritu(
						new BigDecimal(prdto.getSinkanModori() * 100F
								/ prdto.getSinkanTaisho()));
			} else {
				prdto.setSinkanHiritu(BigDecimal.ZERO);
			}
			// 全体
			if (prdto.getSinkanModori() > 0
					&& prItems.get(0).getSinkanTaisho() > 0) {
				prdto.setSinkanZentai(
						new BigDecimal(prdto.getSinkanModori() * 100F
								/ prItems.get(0).getSinkanTaisho()));
			} else {
				prdto.setSinkanZentai(BigDecimal.ZERO);
			}
			
			/************
			*	再診	*
			*************/
			// 比率
			if (prdto.getSaisinModori() > 0
					&& prdto.getSaisinTaisho() > 0) {
				prdto.setSaisinHiritu(
						new BigDecimal(prdto.getSaisinModori() * 100F
								/ prdto.getSaisinTaisho()));
			} else {
				prdto.setSaisinHiritu(BigDecimal.ZERO);
			}
			// 全体
			if (prdto.getSaisinModori() > 0
					&& prItems.get(0).getSaisinTaisho() > 0) {
				prdto.setSaisinZentai(
						new BigDecimal(prdto.getSaisinModori() * 100F
								/ prItems.get(0).getSaisinTaisho()));
			} else {
				prdto.setSaisinZentai(BigDecimal.ZERO);
			}
			
			/************
			*	再来	*
			*************/
			// 比率
			if (prdto.getSairaiModori() > 0
					&& prdto.getSairaiTaisho() > 0) {
				prdto.setSairaiHiritu(
						new BigDecimal(prdto.getSairaiModori() * 100F
								/ prdto.getSairaiTaisho()));
			} else {
				prdto.setSairaiHiritu(BigDecimal.ZERO);
			}
			// 全体
			if (prdto.getSairaiModori() > 0
					&& prItems.get(0).getSairaiTaisho() > 0) {
				prdto.setSairaiZentai(
						new BigDecimal(prdto.getSairaiModori() * 100F
								/ prItems.get(0).getSairaiTaisho()));
			} else {
				prdto.setSairaiZentai(BigDecimal.ZERO);
			}
		}
		return prItems;
	}

	/**
	 * 汎用マスタ（会社単位）insert
	 */
	public void insCHanyouMast(final Hmma022J1Page page){
		
		CHanyouMastDto chmDto = new CHanyouMastDto();
		
		//データ設定
		chmDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		chmDto.setHanyouCd(HmConst.CHCD_KEIZ_ANALYSIS_ITEM);
		chmDto.setItemCd(HmConst.CHM_ITEM_CD_INCLUDE_DAYS);
		chmDto.setItemName("「戻り」に含む日数");
		chmDto.setDspOrder(page.includeDays);
		chmDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
		this.cHanyouMastDao.insert(chmDto);
		return ;
	}
	
	/**
	 * 汎用マスタ（会社単位）update
	 */
	public void updCHanyouMast(final Hmma022J1Page page){

		CHanyouMastDto chmDto =
			this.cHanyouMastDao.selectById(page.getHansokuUserDto().getCompanyCd(), HmConst.CHCD_KEIZ_ANALYSIS_ITEM, HmConst.CHM_ITEM_CD_INCLUDE_DAYS);
		// 表示順序が違うと更新
		if(page.includeDays != chmDto.getDspOrder()){
			chmDto.setDspOrder(page.includeDays);
			chmDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			try{
				// 更新
				this.cHanyouMastDao.update(chmDto);
			}catch(NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}

		chmDto.setDspOrder(page.includeDays);
	
		this.cHanyouMastDao.update(chmDto);
		
		return ;
	}

	/***
	 * 店舗件数取得
	 * @author kakuta
	 * 
	 * @param page
	 * @param huDto
	 * @return
	 */
	public int selectTenpoCnt(final Hmma022J1Page page, final HansokuUserDto huDto) {
		return this.persistencyRateDao.selectTenpoSuikeiCnt(huDto.getCompanyCd(),Integer.valueOf(page.schTenpoGroup));
	}
	

	/**
	 * nullをゼロに変換する
	 * @param obj
	 * @return
	 */
	public static Long n2z(Object obj) {
		if(null == obj) return 0L;
		try {
			return new Long(obj.toString());
		} catch (Exception e) {
			return 0L;
		}
	}

	/**
	 * 戻るに含む日数を取得する
	 * @param page
	 * @return
	 */
	public Integer getIncludeDays(final Hmma022J1Page page, final HansokuUserDto huDto){
			CHanyouMastDto chmDto = this.cHanyouMastDao.selectById(huDto.getCompanyCd(), HmConst.CHCD_KEIZ_ANALYSIS_ITEM, HmConst.CHM_ITEM_CD_INCLUDE_DAYS);
			return (null == chmDto ? null : chmDto.getDspOrder());
	}
}
