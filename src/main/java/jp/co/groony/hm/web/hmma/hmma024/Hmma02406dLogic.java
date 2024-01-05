/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ProcessDao;
import jp.co.groony.hm.dto.ProcessDto;

/**
 * コースチケット商品管理-工程一覧
 *
 * @author shrinidhi
 *
 */
public class Hmma02406dLogic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 工程DAO
	 */
	public ProcessDao processDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 工程一覧件数の取得
	 *
	 * @param  page
	 */
	public int selectGoodsProcessCnt(final Hmma02406dPage page) {

		if (HmConst.REGISTER_ALL.equals(page.gdsCourseTicketPriceFlg)) {
				return this.processDao.selProcessRoundCntBySchKeyAll(
						page.getHansokuUserDto().getCompanyCd(),
						page.schProcessName,
						page.schProcessNameKashira);
		 } else {
				return this.processDao.selCntBySchKey(
						page.getHansokuUserDto().getCompanyCd(),
						page.pdOfficeCd,
						page.schProcessName,
						page.schProcessNameKashira);
		 }
	}

	/**
	 * 工程一覧の取得
	 *
	 * @param  page
	 */
	public List<GoodsProcessRowDto> selectGoodsProcess(final Hmma02406dPage page) {

		List<ProcessDto> dtos = null;
		if (HmConst.REGISTER_ALL.equals(page.gdsCourseTicketPriceFlg)) {
			dtos = this.processDao.selectAllTenpoProcessRound(
					page.getHansokuUserDto().getCompanyCd(),
					page.schProcessName,
					page.schProcessNameKashira,
					page.sortType02406d,
					(page.dispCntFrom-1),
					(page.dispCntTo-page.dispCntFrom+1));
		} else {
			dtos = this.processDao.selPageBySchKey(
					page.getHansokuUserDto().getCompanyCd(),
					page.pdOfficeCd,
					page.schProcessName,
					page.schProcessNameKashira,
					page.sortType02406d,
					(page.dispCntFrom-1),
					(page.dispCntTo-page.dispCntFrom+1));
		}
		List<GoodsProcessRowDto> rtn = new ArrayList<GoodsProcessRowDto>();
		for (ProcessDto dto : dtos) {
			GoodsProcessRowDto row = new GoodsProcessRowDto();
			row.setCompanyCd(dto.getCompanyCd());
			row.setOfficeCd(dto.getOfficeCd());
			row.setProcessId(dto.getProcessId());
			row.setProcessName(dto.getProcessName());
			row.setProcessNameKana(dto.getProcessNameKana());
			row.setDeleteFlg(dto.getDeleteFlg());
			row.setRegUser(dto.getRegUser());
			row.setRegDate(dto.getRegDate());
			row.setUpdUser(dto.getUpdUser());
			row.setTimestamp(dto.getTimestamp());
			row.setItemNum(dto.getItemNum());
			row.setSelFlg(false);
			rtn.add(row);
		}
		return rtn;
	}
}
