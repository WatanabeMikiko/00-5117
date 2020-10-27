package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.RepHmma021g0SummaryGroupDao;
import jp.co.groony.hm.dao.RepHmma021g0SummaryGroupMappingDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupDto;
import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupMappingDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 店舗来店集計表設定　ロジック
 * @author h.takahashi
 */
public class Hmma090L2Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 店舗来店集計表－集計グループDAO
	 */
	public RepHmma021g0SummaryGroupDao dao;
	
	/**
	 * 店舗来店集計表－集計グループマッピングDAO
	 */
	public RepHmma021g0SummaryGroupMappingDao mappingDao;
	
	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗来店集計表－集計グループ一覧の取得
	 */
	public List<RepHmma021g0SummaryGroupDto> getSummaryGroupItems(final Hmma090L2Page page) {

		List<RepHmma021g0SummaryGroupDto> rtnDto = dao.selectByCompanyCd(
				page.getHansokuUserDto().getCompanyCd());
		
		if(rtnDto != null){
			for(RepHmma021g0SummaryGroupDto dto: rtnDto){
				dto.setSummaryGroupMappingItems(
						mappingDao.selectByGroupCd(
								page.getHansokuUserDto().getCompanyCd(), 
								dto.getGroupCd()));
			}
		}
		
		return rtnDto;
	}

	/**
	 * 商品グループ一覧の取得
	 */
	public List<GoodsGroupDto> getGoodsGroupItems(final Hmma090L2Page page) {

		return goodsGroupDao.selectByCompanyCd(
				page.getHansokuUserDto().getCompanyCd());
	}

	/**
	 * 店舗来店集計表－集計グループの登録
	 */
	public int insSummaryGroup(final Hmma090L2Page page){

		RepHmma021g0SummaryGroupDto dto = new RepHmma021g0SummaryGroupDto();
		
		RepHmma021g0SummaryGroupDto maxGroupCdDto = dao.getMaxGroupCdByCompanyCd(page.getHansokuUserDto().getCompanyCd());
		
		// 登録
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		dto.setGroupCd(maxGroupCdDto.getGroupCd());
		dto.setGroupName(page.insGroupName);
		dto.setDetailKbn(page.insDetailKbn);
		dto.setDspOrder(page.insDspOrder);
		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
		dto.setRegDate(GrDate.getSysTimestamp());
		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		dto.setUpdDate(GrDate.getSysTimestamp());

		int cnt;

		try{
			cnt = dao.insert(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 店舗来店集計表－集計グループの更新
	 * @author fukuie
	 */
	public int updSummaryGroup(final RepHmma021g0SummaryGroupDto dto, final HansokuUserDto huDto){

		// 更新
		dto.setUpdUser(huDto.getHaUserId());
		dto.setUpdDate(GrDate.getSysTimestamp());

		int cnt;

		try{
			List<RepHmma021g0SummaryGroupMappingDto> mappingDtoList = dto.getSummaryGroupMappingItems();
			mappingDao.deleteList(mappingDtoList);
			
			for(RepHmma021g0SummaryGroupMappingDto mappingDto : mappingDtoList){
				if(mappingDto.getMappingFlg()){
					mappingDto.setRegUser(huDto.getHaUserId());
					mappingDto.setRegDate(GrDate.getSysTimestamp());
					mappingDto.setUpdUser(huDto.getHaUserId());
					mappingDto.setUpdDate(GrDate.getSysTimestamp());
					
					mappingDao.insert(mappingDto);
				}
			}
			
			cnt = dao.update(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 店舗来店集計表－集計グループの削除
	 */
	public int delSummaryGroup(final RepHmma021g0SummaryGroupDto dto){

		int cnt;

		try{
			mappingDao.deleteList(dto.getSummaryGroupMappingItems());
			
			cnt = dao.delete(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;

	}

}
