/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma021.hmma021G1;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.hmma.hmma021.GoodsGroupForKeizDto;
import jp.co.groony.hm.dao.RepHmma021g0SummaryGroupDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;



/**
 * 月別売上実績集計表 ロジック
 * @author m.nishiki
 *
 */
public class Hmma021G1Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗来店集計表Dao
	 */
	public TenpoRaitenDao tenpoRaitenDao;

	/**
	 * 店舗来店集計表Dao
	 */
	public RepHmma021g0SummaryGroupDao summaryGroupDao;

    /**
	 * システム共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 月別店舗来店実績取得
	 */
	public List<TenpoRaitenDto> selectJisseki(Integer companyCd, Integer schTenpoGroup, Integer year, Integer month, List<GoodsGroupDto> goodsGroupDtoItems, List<RepHmma021g0SummaryGroupDto> groupHeaderDetailItems)throws ParseException{

		//集計月作成（1日）
		Timestamp firstDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
	    cal.set(year,month-1,1);
		int last;
		if(this.isThisMonth(year,month)){
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));//昨日
		}else{
			last = cal.getActualMaximum(Calendar.DATE);//月末
		}
	    cal.set(year,month-1,last);
	    Timestamp lastDate = new Timestamp(cal.getTimeInMillis());

		//月別売上実績取得
		List<TenpoRaitenDto> tjItems = null;
		//ケイズ版
		if(this.isCustomizeKeiz(companyCd)){
    		int cnt = 0;
    		tjItems = this.tenpoRaitenDao.selectTenpoRaiten(
    				companyCd,
    				Integer.valueOf(schTenpoGroup),
    				null,
    				true,
    				firstDate,
    				lastDate,
    				0,
    				0);

    		for (TenpoRaitenDto dto : tjItems) {
    			// 順位
    			//dto.setRankingNo(cnt+1);

    			// 柔整保険 合計
    			dto.setJuseiGoukeiKyakusu(
    				dto.getJuseiSinkanKyakusu() + dto.getJuseiSaisinKyakusu() + dto.getJuseiSairaiKyakusu()
    			);

    			// 鍼灸院内 合計
    			dto.setSinkyuInnaiGoukeiKyakusu(
    				dto.getSinkyuInnaiSinkanKyakusu() + dto.getSinkyuInnaiSaisinKyakusu() + dto.getSinkyuInnaiSairaiKyakusu()
    			);

    			// 鍼灸訪問 合計
    			dto.setSinkyuHoumonGoukeiKyakusu(
    				dto.getSinkyuHoumonSinkanKyakusu() + dto.getSinkyuHoumonSaisinKyakusu() + dto.getSinkyuHoumonSairaiKyakusu()
    			);

    			// 交通事故 合計
    			dto.setJikoGoukeiKyakusu(
    				dto.getJikoSinkanKyakusu() + dto.getJikoSaisinKyakusu() + dto.getJikoSairaiKyakusu()
    			);

    			// 助成・生保・労災
    			List<GoodsGroupForKeizDto> headCntList = new ArrayList<GoodsGroupForKeizDto>();
    			List<GoodsGroupForKeizDto> tmpDtoList = new ArrayList<GoodsGroupForKeizDto>();

    			for(int i=0; i< goodsGroupDtoItems.size(); i++){
    				GoodsGroupForKeizDto tmp = new  GoodsGroupForKeizDto();
    				tmp.setHeadCount((long) 0);
    				headCntList.add(tmp);
    			}

    			tmpDtoList = this.tenpoRaitenDao.selectTenpoRaitenSubsidyEtcCnt(
    					companyCd,
    					dto.getThOfficeCd(),
    					null,
    					true,
    					firstDate,
    					lastDate
    					);

    			int icnt = 0;
    			for(GoodsGroupDto gg : goodsGroupDtoItems){
    				for(GoodsGroupForKeizDto td :tmpDtoList){
    					if(gg.getGoodsGroup().equals(td.getGoodsGroupNo())){
    						GoodsGroupForKeizDto tmpd = new GoodsGroupForKeizDto();
    						tmpd.setHeadCount(td.getHeadCount());
    						headCntList.set(icnt, tmpd);
    					}
    				}
    				icnt++;
    			}
    			dto.setSubsidyEtcItems(headCntList);


    			dto.setUriageStartDate(firstDate);
    			dto.setUriageEndDate(lastDate);
    			cnt++;
    		}
		} else {

			tjItems = this.tenpoRaitenDao.selectTenpoRaitenForJyusei(
					companyCd,
					Integer.valueOf(schTenpoGroup),
					null,
					true,
					firstDate,
					lastDate,
					0,
					0);

			for (TenpoRaitenDto dto : tjItems) {

				Integer groupCdBk = 0;
				Long sumHeadCnt = 0L;

				List<GoodsGroupForKeizDto> headCntList = new ArrayList<GoodsGroupForKeizDto>();

				for(RepHmma021g0SummaryGroupDto subGroup : (List<RepHmma021g0SummaryGroupDto>)groupHeaderDetailItems){

					if(!groupCdBk.equals(subGroup.getGroupCd())){
						sumHeadCnt = 0L;
						groupCdBk = subGroup.getGroupCd();
					}

					if(!GrStr.nullChanged(subGroup.getMedicalDetailKbn(), "0").equals("99")){
						// 合計列じゃない場合は、来店人数を取得する
						GoodsGroupForKeizDto subItems =
							this.tenpoRaitenDao.selectTenpoRaitenSubItems(
									companyCd,
									dto.getThOfficeCd(),
									null,
									true,
									firstDate,
									lastDate,
									subGroup.getGroupCd(),
									subGroup.getMedicalDetailKbn(),
									subGroup.getGoodsGroup());

						if(subItems == null){
							subItems = new GoodsGroupForKeizDto();
							subItems.setHeadCount(0L);
						}

						sumHeadCnt += subItems.getHeadCount();

						headCntList.add(subItems);
					}else{
						GoodsGroupForKeizDto subItems = new GoodsGroupForKeizDto();

						subItems.setHeadCount(sumHeadCnt);

						headCntList.add(subItems);
					}

				}

				dto.setSubsidyEtcItems(headCntList);

				dto.setUriageStartDate(firstDate);
				dto.setUriageEndDate(lastDate);
			}
		}

		return tjItems;
	}

	/***
	 * 店舗件数取得
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param schTenpoGroup
	 * @return
	 */
	public int selectJissekiCnt(Integer companyCd, String schTenpoGroup) {

		return this.tenpoRaitenDao.selectTenpoRaitenCnt(companyCd,Integer.valueOf(schTenpoGroup));
	}

	/***
	 * 助成・生保・労災商品グループリスト取得
	 * @author m.nishiki
	 *
	 * @param companyCd
	 * @return List<GoodsGroupDto>
	 */
	public List<GoodsGroupDto> selectTenpoGroupInSubsidyEtc(Integer companyCd) {
		// 助成・生保・労災グループリスト取得 (商品グループIDと商品グループ名のみ)
		return this.tenpoRaitenDao.selectTenpoGroupInSubsidyEtc(companyCd);
	}

	/**
	 * 今月か？
	 *  今月:true
	 *  今月以外:false
	 * @return
	 */
	protected boolean isThisMonth(Integer year, Integer month){
		if(year == null)return false;
		if(month == null)return false;
		//年(基準年)が今年で月(基準月)が今月の場合trueを返す それ以外falseを返す
		return GrDate.getNowYear() == year && GrDate.getNowMonth() == month;
	}

	/***
	 * 集計グループ名取得
	 * @author h.takahashi
	 *
	 * @param companyCd
	 * @return
	 */
	public List<RepHmma021g0SummaryGroupDto> selectGroupHeader(Integer companyCd) {

		return this.summaryGroupDao.selectGroupHeaderByCompanyCd(companyCd);
	}

	/***
	 * 集計グループ詳細名取得
	 * @author h.takahashi
	 *
	 * @param companyCd
	 * @return
	 */
	public List<RepHmma021g0SummaryGroupDto> selectGroupHeaderDetail(Integer companyCd) {

		return this.summaryGroupDao.selectGroupHeaderDetailByCompanyCd(companyCd);
	}

	/**
	 * 予約受付カスタマイズ(KEIZ)判定
	 * @return
	 */
	public boolean isCustomizeKeiz(Integer companyCd) {

		String hmmaCustomizeKEIZ =
			this.hmCommonLogic.getStrParam(companyCd, null, HmConst.POS_CUSTOMIZE_KEIZ);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmaCustomizeKEIZ)) {
			return true;
		}


//		String hmmlCustomizeKEIZ =
//			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMML_CUSTOMIZE_KEIZ);
//
//		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmlCustomizeKEIZ)) {
//			return true;
//		}
//		String hmmkCustomizeKEIZ =
//			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMK_CUSTOMIZE_KEIZ);
//
//		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmkCustomizeKEIZ)) {
//			return true;
//		}

		return false;
	}
}
