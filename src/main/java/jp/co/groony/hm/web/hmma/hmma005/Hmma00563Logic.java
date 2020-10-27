/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.util.List;

import jp.co.groony.hm.dao.StepMailGoodsRankDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.dto.TenpoGroupDto;

/**
 * 特定商品優先順設定
 *
 * @author ikemoto
 *
 */
public class Hmma00563Logic extends Hmma005Logic {

	/**
	 * 店舗グループTBL DAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * ステップメール特定商品の優先順位テーブルDAO
	 */
	public StepMailGoodsRankDao stepMailGoodsRankDao;

	/**
	 * 店舗に紐付く特定商品の優先順を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<StepMailGoodsRankDto> getStepMailGoodsRankDtoList(final Integer companyCd, final Integer officeCd) {

		return this.stepMailGoodsRankDao.selectByOfficeCd(companyCd, officeCd);

	}

	/**
	 * 特定商品優先順の更新
	 *
	 */
	public void updateGoodsRank(final Hmma00563Page page) {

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
