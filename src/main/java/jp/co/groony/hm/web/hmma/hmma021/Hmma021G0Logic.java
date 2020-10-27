/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.RepHmma021g0SummaryGroupDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;



/**
 * 日別店舗来店集計表 ロジック
 * @author m_nishiki
 *
 */
public class Hmma021G0Logic extends Hmma021Logic {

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

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 日別店舗売上集計表取得
	 * @author m.nishiki
	 *
	 * @param page
	 * @param huDto
	 * @param allFlg
	 * @return
	 */
	public List<TenpoRaitenDto> selectJisseki(final Hmma021G0Page page, final HansokuUserDto huDto, boolean allFlg){

		Timestamp jissekiDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(GrDate.dateToTimestamp(page.kijyunDate)), "HOUR");

		//日別店舗実績集計表取得(助成・生保・労災を除く)
		List<TenpoRaitenDto> tjItems = null;
		
		//ケイズ版
		if(page.isCustomizeKeiz()){
			int cnt = 0;
			if (allFlg) {
				tjItems = this.tenpoRaitenDao.selectTenpoRaiten(
						huDto.getCompanyCd(),
						Integer.valueOf(page.schTenpoGroup),
						jissekiDate,
						false,
						null,
						null,
						0,
						0);
			} else {
				tjItems = this.tenpoRaitenDao.selectTenpoRaiten(
						huDto.getCompanyCd(),
						Integer.valueOf(page.schTenpoGroup),
						jissekiDate,
						false,
						null,
						null,
						(page.dispCntFrom-1),
						(page.dispCntTo-page.dispCntFrom+1));
				cnt = (page.dispCntFrom-1);
			}


			// 助成・生保・労災グループリスト取得 (商品グループIDと商品グループ名のみ)
			List<GoodsGroupDto> goodsGroupList = selectTenpoGroupInSubsidyEtc(huDto);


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

				for(int i=0; i< goodsGroupList.size(); i++){
					GoodsGroupForKeizDto tmp = new  GoodsGroupForKeizDto();
					tmp.setHeadCount((long) 0);
					headCntList.add(tmp);
				}

				tmpDtoList = this.tenpoRaitenDao.selectTenpoRaitenSubsidyEtcCnt(
						huDto.getCompanyCd(),
						dto.getThOfficeCd(),
						jissekiDate,
						false,
						null,
						null);

				int icnt = 0;
				for(GoodsGroupDto gg : goodsGroupList){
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

				dto.setUriageStartDate(jissekiDate);
				dto.setUriageEndDate(jissekiDate);
				cnt++;
			}
		//柔整版
		}else{
			if (allFlg) {
				tjItems = this.tenpoRaitenDao.selectTenpoRaitenForJyusei(
						huDto.getCompanyCd(),
						Integer.valueOf(page.schTenpoGroup),
						jissekiDate,
						false,
						null,
						null,
						0,
						0);
			} else {
				tjItems = this.tenpoRaitenDao.selectTenpoRaitenForJyusei(
						huDto.getCompanyCd(),
						Integer.valueOf(page.schTenpoGroup),
						jissekiDate,
						false,
						null,
						null,
						(page.dispCntFrom-1),
						(page.dispCntTo-page.dispCntFrom+1));
			}
			
			for (TenpoRaitenDto dto : tjItems) {
				
				Integer groupCdBk = 0;
				Long sumHeadCnt = 0L;
				
				List<GoodsGroupForKeizDto> headCntList = new ArrayList<GoodsGroupForKeizDto>();
				
				for(RepHmma021g0SummaryGroupDto subGroup : (List<RepHmma021g0SummaryGroupDto>)page.groupHeaderDetailItems){
					
					if(!groupCdBk.equals(subGroup.getGroupCd())){
						sumHeadCnt = 0L;
						groupCdBk = subGroup.getGroupCd();
					}
					
					if(!GrStr.nullChanged(subGroup.getMedicalDetailKbn(), "0").equals("99")){
						// 合計列じゃない場合は、来店人数を取得する
						GoodsGroupForKeizDto subItems = 
							this.tenpoRaitenDao.selectTenpoRaitenSubItems(
									huDto.getCompanyCd(), 
									dto.getThOfficeCd(), 
									jissekiDate, 
									false, 
									null, 
									null, 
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
				
				dto.setUriageStartDate(jissekiDate);
				dto.setUriageEndDate(jissekiDate);
			}
		}
		
		return tjItems;
	}

	/***
	 * 助成・生保・労災商品グループリスト取得
	 * @author m.nishiki
	 *
	 * @param huDto
	 * @return List<GoodsGroupDto>
	 */
	public List<GoodsGroupDto> selectTenpoGroupInSubsidyEtc(HansokuUserDto huDto) {
		// 助成・生保・労災グループリスト取得 (商品グループIDと商品グループ名のみ)
		return this.tenpoRaitenDao.selectTenpoGroupInSubsidyEtc(huDto.getCompanyCd());
	}

	/***
	 * 店舗件数取得
	 * @author kakuta
	 *
	 * @param page
	 * @param huDto
	 * @return
	 */
	public int selectJissekiCnt(final Hmma021G0Page page, final HansokuUserDto huDto) {

		return this.tenpoRaitenDao.selectTenpoRaitenCnt(huDto.getCompanyCd(),Integer.valueOf(page.schTenpoGroup));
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
}
