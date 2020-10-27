/**
 *
 */
package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.KokyakuVisitInfoDto;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KokyakuVisitInfoDto.class)
public interface KokyakuVisitInfoDao {

	/**
	 * @return
	 */
	public KokyakuVisitInfoDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param kviKaiinNo
	 * @return
	 */
	@Sql(
        "select * from kokyaku_visit_info where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and kvi_kaiin_no = /*kviKaiinNo*/"
			)
	@Arguments({ "companyCd", "officeCd", "kviKaiinNo" })
	public KokyakuVisitInfoDto selectById(Integer companyCd, Integer officeCd, String kviKaiinNo);

	/**
	 * @param kokyakuVisitInfoDto
	 * @return
	 */
	public int insert(KokyakuVisitInfoDto kokyakuVisitInfoDto);

	/**
	 * 会員番号で再集計
	 *  ※あらかじめ会員番号のデータを削除しておくこと
	 * @param companyCd
	 * @param kaiinNo
	 * @param userId
	 * @return
	 */
	@Sql(	"INSERT INTO " +
				"kokyaku_visit_info( " +
					"company_cd, office_cd, kvi_visit_count, kvi_kaiin_no, " +
					"reg_user, reg_date, upd_user, upd_date " +
				") " +
			"SELECT " +
				"s.company_cd, s.office_cd, SUM(s.sal_head_count), s.sal_kaiin_no, " +
				"/*userId*/, current_timestamp, /*userId*/, current_timestamp " +
			"FROM " +
				"sales s " +
			"WHERE " +
				"s.company_cd = /*companyCd*/ " +
				"AND s.sal_kaiin_no = /*kaiinNo*/ " +
			"GROUP BY " +
				"s.company_cd, s.office_cd, s.sal_kaiin_no ")
	@Arguments({"companyCd", "kaiinNo", "userId"})
	public int insertRecountByKaiinNo(Integer companyCd, String kaiinNo, String userId);

	/**
	 * @param kokyakuVisitInfoDto
	 * @return
	 */
	public int update(KokyakuVisitInfoDto kokyakuVisitInfoDto);

	/**
	 * @param kokyakuVisitInfoDto
	 * @return
	 */
	public int delete(KokyakuVisitInfoDto kokyakuVisitInfoDto);

	/**
	 * 会員番号から削除（全店舗）
	 * @param companyCd
	 * @param kviKaiinNo
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"kokyaku_visit_info " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kvi_kaiin_no = /*kviKaiinNo*/ ")
	@Arguments({"companyCd", "kviKaiinNo"})
	public int deleteByKaiinNo(Integer companyCd, String kviKaiinNo);

	/**
	 * オフィス来店回数のインクリメント
	 * @param companyCd
	 * @param officeCd
	 * @param kviKaiinNo
	 * @return
	 */
	@Sql(
		"update kokyaku_visit_info set kvi_visit_count = kvi_visit_count + 1, upd_user = /*userId*/, upd_date = current_timestamp " +
		"where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and kvi_kaiin_no =/*kviKaiinNo*/"
			)
	@Arguments( {"companyCd", "officeCd", "kviKaiinNo", "userId"})
	public int updateIncrementKokyakuVisitCount(Integer companyCd, Integer officeCd, String kviKaiinNo, String userId);

}
