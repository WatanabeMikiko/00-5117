package jp.co.groony.hm.web.hmma.hmma029;

import java.util.List;

import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto;
import jp.co.groony.hm.logic.SalesReportTotalUpLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;


/**
 * 会計情報ウィンドウ ロジック
 * @author shirokawa
 */
public class Hmma02907Logic extends HmmaLogic {

	/**
	 * 会計詳細ロジック
	 */
	public SalesReportTotalUpLogic salesReportTotalUpLogic;

	/**
	 * 購入サービスTBL DAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * レシート番号から取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	public List<SalesReportTotalUpDataDto> selectSalesReportTotalUpBySalesNo(Integer companyCd, Integer officeCd, String termId, Integer salesNo){

		return this.salesReportTotalUpLogic.selectSalesReportTotalUpBySalesNo(companyCd, officeCd, termId, salesNo);
	}

	/**
	 * ECサイトの契約有無
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 */
	public boolean isEcSiteAble(Integer companyCd, String serviceCd) {
		KounyuServiceDto kounyuServiceDto = this.kounyuServiceDao.selectById(companyCd, serviceCd);
		if (kounyuServiceDto != null) {
			return true;
		} else {
			return false;
		}
	}

}
