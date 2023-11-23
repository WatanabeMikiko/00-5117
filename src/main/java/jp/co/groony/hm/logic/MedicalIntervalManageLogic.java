package jp.co.groony.hm.logic;

import java.sql.Date;
import java.text.ParseException;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

import jp.co.groony.hm.dao.MedicalIntervalManageDao;
import jp.co.groony.hm.dto.MedicalIntervalManageDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.util.GrDate;

/**
 * 施術間隔管理Logic
 * @author t.kitagawa
 */
public class MedicalIntervalManageLogic {

	/**
	 * 施術間隔管理DAO
	 */
	public MedicalIntervalManageDao medicalIntervalManageDao;

	/**
	 * 最低施術間隔（日数）のチェックを行う（複数商品の一括チェック）
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param goodsIdList 商品IDの一覧
	 * @param ticketList 販売済みコースチケット明細の一覧
	 * @param monthlyticketList 販売月間チケット詳細一覧
	 * @param requestDate 予約日
	 * @return 最低施術間隔（日数）が経過している場合は null, 最低施術間隔（日数）が経過していない場合は次回施術可能日(yyyyMMdd)
	 */
	public String checkMedicalInterval(Integer companyCd, String kaiinNo, List<String> goodsIdList, List<SalesCourseTicketsDetailsDto> ticketList,List<SalesMonthlyMembershipFeeTicketsDto> monthlyticketList, String requestDate) throws ParseException {
		SortedSet<String> limitOverDateSet = new TreeSet<String>();

		// 単独商品の最低施術間隔を確認する
		if (goodsIdList != null) {
			for (String goodsId : goodsIdList) {
				String limitOverDate = checkMedicalInterval(companyCd, kaiinNo, goodsId, requestDate);
				if (limitOverDate != null) limitOverDateSet.add(limitOverDate);
			}
		}

		// コースチケット利用の最低施術間隔を確認する
		if (ticketList  != null) {
			for (SalesCourseTicketsDetailsDto detail : ticketList) {
				// コースチケットの基本情報を取得（他人のコースチケット使用するケースがあり、コースチケットの所有者を特定するため）
				String limitOverDate = checkMedicalInterval(companyCd, kaiinNo, detail.getGoodsId(), requestDate);
				if (limitOverDate != null) limitOverDateSet.add(limitOverDate);
			}
		}
		// マンスリーチケットの最短施術間隔をチェック
		if (monthlyticketList  != null) {
			for (SalesMonthlyMembershipFeeTicketsDto detail : monthlyticketList) {
				// コースチケットの基本情報を取得（他人のコースチケット使用するケースがあり、コースチケットの所有者を特定するため）
				String limitOverDate = checkMedicalInterval(companyCd, kaiinNo, detail.getGoodsId(), requestDate);
				if (limitOverDate != null) limitOverDateSet.add(limitOverDate);
			}
		}

		return (limitOverDateSet.size() > 0) ? limitOverDateSet.last() : null;
	}

	/**
	 * 対象の施術を行うために最低施術間隔（日数）が経過しているかを確認する（１商品単位）
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param goodsId 商品ID
	 * @param ticketOwnerKaiinNo コースチケット所有者の会員番号（他の顧客のコースチケットを利用するケースを想定）
	 * @param salesCourseTicketsNo コースチケット番号
	 * @param roundNo 回目
	 * @param requestDate 予約日
	 * @return 最低施術間隔（日数）が経過している場合は null, 最低施術間隔（日数）が経過していない場合は次回施術可能日(yyyyMMdd)
	 */
	public String checkMedicalInterval(Integer companyCd, String kaiinNo, String goodsId, String requestDate) throws ParseException {

		// 予約日が過去の場合は最低施術間隔のチェックはスキップされます。
		if (null == requestDate || GrDate.strToDate3(requestDate, "yyyyMMdd").before(GrDate.getOnlyDate())) {
			return null;
		}

		// 施術間隔管理テーブルに施術の履歴が存在しない場合は、最低施術間隔（日数）が経過しているものとみなして null を返却する
		MedicalIntervalManageDto dto = medicalIntervalManageDao.selectById(companyCd, kaiinNo, goodsId);
		if (dto == null) return null;

		// 予約日を日付型に変換し、施術間隔管理に登録されている予約可能日と比較する。施術間隔管理に登録されている予約可能日より予約日が大きい場合は null を返却する
		Date limitDate = GrDate.strToDate3(requestDate, "yyyyMMdd");
		return (limitDate.compareTo(dto.getReservatebleDate()) >= 0) ? null : GrDate.dateToStr(dto.getReservatebleDate(), "yyyyMMdd");
	}
}
