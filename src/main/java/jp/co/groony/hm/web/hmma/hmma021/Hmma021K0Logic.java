/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

/**
 * 売上管理－店舗売上集計表－月別[モック用]ロジック
 * @author kakuta
 */
public class Hmma021K0Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗実績集計表Dao
	 */
	public TenpoJissekiDao tenpoJissekiDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 日別店舗実績集計表取得
	 * @author kakuta
	 *
	 * @param page
	 * @param huDto
	 * @param allFlg
	 * @param isZeinuki
	 * @return
	 */
	public List<TenpoJissekiDto> selectJisseki(final Hmma021K0Page page, final HansokuUserDto huDto, boolean allFlg, boolean isZeinuki){

		List<TenpoJissekiDto> tjItems;

		//月別売上実績取得 Hmma021K0PageにticketUsedがないためdispTicketUsedはfalse固定にする
		tjItems = this.tenpoJissekiDao.selectTenpoJisseki2Mok(
				huDto.getCompanyCd()
				, Integer.valueOf(page.schTenpoGroup)
				, GrDate.timestampToStr(page.analyzeSta, "yyyyMMdd"), GrDate.timestampToStr(page.analyzeEnd, "yyyyMMdd")
				, isZeinuki, false);

		for (TenpoJissekiDto dto : tjItems) {

			// 全体単価
			if (dto.getThSalTotal() > 0
					&& dto.getThHeadCount() > 0) {
				dto.setThSalTotalPerHeadCnt(
						new BigDecimal(dto.getThSalTotal()
								/ dto.getThHeadCount()));
			} else {

				dto.setThSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
			// 売上実績計上日
			dto.setUriageStartDate(page.analyzeSta);
			dto.setUriageEndDate(page.analyzeEnd);
		}
		return tjItems;
	}

	/***
	 * 店舗件数取得
	 * @author kakuta
	 *
	 * @param page
	 * @param huDto
	 * @return
	 */
	public int selectJissekiCnt(final Hmma021K0Page page, final HansokuUserDto huDto) {

		return this.tenpoJissekiDao.selectTenpoJissekiCnt(huDto.getCompanyCd(),Integer.valueOf(page.schTenpoGroup));
	}
}
