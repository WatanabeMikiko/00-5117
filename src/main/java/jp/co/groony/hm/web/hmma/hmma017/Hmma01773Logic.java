/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.dao.RezeptLinkCsvErrDao;
import jp.co.groony.hm.dto.RezeptLinkCsvErrDto;

/**
 * 他社レセコン
 * 未連携顧客をレセコンから取込 エラー一覧
 *
 * @author ikemoto
 *
 */
public class Hmma01773Logic extends Hmma017Logic {


	/**
	 * 他社レセコン連携 CSV連携エラー
	 */
	public RezeptLinkCsvErrDao rezeptLinkCsvErrDao;


	/**
	 * 担当営業全件数取得
	 * @return
	 */
	public int selectTaeDataCnt(final Hmma01773Page page) {

		return this.rezeptLinkCsvErrDao.selectCntByErrorFileNameKbn(page.param_companyCd, page.param_officeCd, page.param_errorFileName, 1);
	}

	/**
	 * 担当営業一覧取得
	 * @param
	 * @return
	 */
	public List<RezeptLinkCsvErrDto> selectTaePage(final Hmma01773Page page){

		return this.rezeptLinkCsvErrDao.selectByErrorFileNameKbn(page.param_companyCd, page.param_officeCd, page.param_errorFileName, 1,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

}
