/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dao.RaitenDokiGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.RaitenDokiGroupDto;
import jp.co.groony.util.GrDate;

/**
 * 来店動機別反響分析ロジック
 * @author hyamada
 *
 */
public class Hmma02253Logic extends Hmma022Logic {

	/**
	 * 来店動機グループDao
	 */
	public RaitenDokiGroupDao raitenDokiGroupDao;

	/**
	 * POS管理（会社単位）DAO
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 商品Dao
	 */
	public GoodsDao goodsDao;

	/**
	 * 来店動機別反響分析Dao
	 */
	public RaitenDokiHankyoBunsekiDao raitenDokiHankyoBunsekiDao;

	/**
	 * リストを取得する
	 * @param page
	 * @return
	 */
	public List<RaitenDokiHankyoBunsekiDto> selectList(Hmma02253Page page) {

		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		Integer tenpoGroup = Integer.valueOf( page.schTenpoGroup );
		String strAnalyzeSta = GrDate.timestampToStr( page.analyzeSta, "yyyy-MM-dd" );
		String strAnalyzeEnd = GrDate.timestampToStr( page.analyzeEnd, "yyyy-MM-dd" );

		PosSystemManageCompanyDto psmcDto = this.posSystemManageCompanyDao.selectById(companyCd);

		List<RaitenDokiHankyoBunsekiDto> lstData =
			raitenDokiHankyoBunsekiDao.selectList(
					companyCd, tenpoGroup, strAnalyzeSta, strAnalyzeEnd
					, page.raitenDokiGroupCd, page.dispZeinuki, psmcDto.isKokyakuOfficeSearchFlag());

		for(RaitenDokiHankyoBunsekiDto dto : lstData) {
			// 予約率
			dto.setReservationPer(divide(dto.getReservationCount(), dto.getHankyoCount()) * 100);
			// 実来店率
			dto.setRaitenPer(divide(dto.getRaitenCount(), dto.getHankyoCount()) * 100);
			// 初回客単価
			dto.setFirstTotalTanka(divide(dto.getFirstTotalSales(), dto.getRaitenCount()).longValue());
			// 契約単価
			dto.setKeiyakuTanka(divide(dto.getFirstKeiyakuTotalSales(), dto.getKeiyakuCount()).longValue());
			// 契約率
			dto.setKeiyakuPer(divide(dto.getKeiyakuCount(), dto.getRaitenCount()) * 100);
		}

		return lstData;
	}

	/**
	 * 除算
	 * @param left
	 * @param right
	 * @return
	 */
	private Float divide(Long left, Long right) {
		if(null == right) return 0f;
		if(0 == right) return 0f;

		BigDecimal bdLeft = new BigDecimal(left);
		BigDecimal bdRight = new BigDecimal(right);
		return bdLeft.divide(bdRight, 2, BigDecimal.ROUND_DOWN).floatValue();
	}

	/**
	 * 来店動機グループを取得する
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> selectRaitenDokiGroup(Integer companyCd) {
		List<RaitenDokiGroupDto> lstGroupDto = raitenDokiGroupDao.selectByCompanyCd(companyCd);
		List<FormListDto> lstForm = new ArrayList<FormListDto>();
		FormListDto item = null;
		for(RaitenDokiGroupDto dto : lstGroupDto) {
			item = new FormListDto(dto.getRaitenDokiGroupNm(), String.valueOf(dto.getRaitenDokiGroupCd()));
			lstForm.add(item);
		}
		return lstForm;
	}

	/**
	 * チケットが存在するかチェックする
	 * @param companyCd
	 * @return
	 */
	public boolean isTicket(Integer companyCd) {
		Integer nCnt = goodsDao.selectCntByTicket(companyCd);
		if(nCnt > 0) return true;
		return false;
	}
}
