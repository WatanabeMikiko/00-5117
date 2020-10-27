/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.ReservationOshiraseCategoryMstDao;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryMstDto;
import jp.co.groony.util.GrDate;

/**
 * LiveMembers設定
 * カテゴリ新規追加
 *
 * @author ikemoto
 *
 */
public class Hmma090M11Logic extends Hmma090Logic {

	/**
	 * LiveMembers お知らせ カテゴリーマスタ DAO
	 */
	public ReservationOshiraseCategoryMstDao reservationOshiraseCategoryMstDao;

	/**
	 * カテゴリ一覧
	 *
	 * @param companyCd
	 * @return
	 */
	public List<ReservationOshiraseCategoryMstDto> getByCompanyCd(Integer companyCd) {

		return this.reservationOshiraseCategoryMstDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 保存
	 *
	 * @param categoryMstItems
	 * @param delCategoryMstItems
	 * @param haUserId
	 */
	public void save(List<ReservationOshiraseCategoryMstDto> categoryMstItems, List<ReservationOshiraseCategoryMstDto> delCategoryMstItems, String haUserId) {

		if (categoryMstItems != null) {
			Timestamp sysTimestamp = GrDate.getSysTimestamp();
			int order = 1;
			for (ReservationOshiraseCategoryMstDto dto : categoryMstItems) {

				//登録
				if (dto.getReservationOshiraseCategoryCd() == null) {
                	dto.setRocOrder(order);
                	dto.setRegUser(haUserId);
                	dto.setRegDate(sysTimestamp);
                	dto.setUpdUser(haUserId);
                	dto.setTimestamp(sysTimestamp);
                	this.reservationOshiraseCategoryMstDao.insert(dto);

				//更新
				} else {

                	this.reservationOshiraseCategoryMstDao.updateOrderById(dto.getCompanyCd(), dto.getReservationOshiraseCategoryCd(),
                			order, haUserId);

				}

				order++;
			}
		}

		//削除
		if (delCategoryMstItems != null) {

			for (ReservationOshiraseCategoryMstDto dto : delCategoryMstItems) {
				if (dto.getReservationOshiraseCategoryCd() != null) {
					this.reservationOshiraseCategoryMstDao.deleteById(dto.getCompanyCd(), dto.getReservationOshiraseCategoryCd());
				}
			}
		}
	}
}
