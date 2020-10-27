/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.StepMailGoodsRankDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.dto.TenpoGroupDto;

/**
 * 特定商品優先順設定
 *
 * @author ikemoto
 *
 */
public class Hmma00567Logic extends Hmma005Logic {

	/**
	 * 店舗グループTBL DAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * ステップメール特定商品の優先順位テーブルDAO
	 */
	public StepMailGoodsRankDao stepMailGoodsRankDao;

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 店舗に紐付く特定商品の優先順を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param goodsId
	 * @return
	 */
	public List<StepMailGoodsRankDto> getStepMailGoodsRankDtoList(final Integer companyCd, final Integer officeCd, final Integer stmgNo, final String goodsId) {

		List<StepMailGoodsRankDto> stepMailGoodsRankDtoList = this.stepMailGoodsRankDao.selectNotExistsStmgNoByOfficeCd(companyCd, officeCd, stmgNo);

		//今回の追加商品
		GoodsDto goodsDto = goodsDao.selectByGoodsId(companyCd, goodsId);
		if (stepMailGoodsRankDtoList != null && goodsDto != null) {

			StepMailGoodsRankDto stepMailGoodsRankDto = new StepMailGoodsRankDto();
        	stepMailGoodsRankDto.setCompanyCd(companyCd);
        	stepMailGoodsRankDto.setOfficeCd(officeCd);
        	stepMailGoodsRankDto.setStgrRankNo(11);
        	stepMailGoodsRankDto.setStgrGoodsId(goodsId);
        	stepMailGoodsRankDto.setGdsGoodsName(goodsDto.getGdsGoodsName());
        	stepMailGoodsRankDtoList.add(stepMailGoodsRankDto);
            goodsDto = null;
		}

		return stepMailGoodsRankDtoList;
	}

	/**
	 * 特定商品優先順の更新
	 *
	 */
	public void updateGoodsRank(final Hmma00567Page page) {

    	this.stepMailGoodsRankDao.deleteByOfficeCd(page.getHansokuUserDto().getCompanyCd(), page.stmgOfficeCd);
    	this.stepMailGoodsRankDao.insertBatch(page.stepMailGoodsRankItems);
	}

	/**
	 * 店舗グループの取得
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	public TenpoGroupDto selectTenpoGroupById(Integer tenpoGroupNo) {

		return tenpoGroupDao.selectById(tenpoGroupNo);
	}

}
