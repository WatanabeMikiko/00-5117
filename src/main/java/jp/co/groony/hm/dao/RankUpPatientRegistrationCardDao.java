package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RankUpPatientRegistrationCardDto;

/**
 * ランクアップ診察券DAO
 * @author shirokawa
 */
@S2Dao(bean=RankUpPatientRegistrationCardDto.class)
public interface RankUpPatientRegistrationCardDao {

	/**
	 * @return
	 */
	public RankUpPatientRegistrationCardDto[] selectAll();

	/**
	 * @param companyCd
	 * @param ruprcNo
	 * @return
	 */
	@Arguments({ "company_cd", "ruprc_no" })
	public RankUpPatientRegistrationCardDto selectById(Integer companyCd, Integer ruprcNo);

	/**
	 * 会員番号から対象となるランクアップ診察券を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"DISTINCT ruprc.* " +
			"FROM " +
				"rank_up_patient_registration_card ruprc " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tgm.company_cd = /*companyCd*/ " +
				"AND tgm.office_cd = /*officeCd*/ " +
				"AND ruprc.company_cd = tgm.company_cd " +
				"AND ruprc.tenpo_group_no = tgm.tenpo_group_no " +
			"INNER JOIN " +
				"rank_up_patient_registration_card_goods ruprcg " +
			"ON " +
				"ruprcg.company_cd = /*companyCd*/ " +
				"AND ruprc.company_cd = ruprcg.company_cd " +
				"AND ruprc.ruprc_no = ruprcg.ruprc_no " +
			"INNER JOIN ( " +
				"SELECT " +
					"course.goods_id " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
					"AND course.kaiin_no = /*kaiinNo*/ " +
					"AND NOT course.delete_flag " +
					"AND ( " +
						"course.limit_date IS NULL " +
						"OR date_trunc('day', course.limit_date) >= date_trunc('day', current_timestamp) " +
					") " +
					"AND EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets_details course_d " +
						"WHERE " +
							"course_d.company_cd = /*companyCd*/ " +
							"AND course.company_cd = course_d.company_cd " +
							"AND course.office_cd = course_d.office_cd " +
							"AND course.term_id = course_d.term_id " +
							"AND course.sales_course_tickets_no = course_d.sales_course_tickets_no " +
							"AND course_d.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +
					") " +
				"UNION " +
				"SELECT " +
					"charge.goods_id " +
				"FROM " +
					"sales_charge_tickets charge " +
				"WHERE " +
					"charge.company_cd = /*companyCd*/ " +
					"AND charge.kaiin_no = /*kaiinNo*/ " +
					"AND NOT charge.delete_flag " +
					"AND (charge.total_available_price - charge.total_used_price) > 0 " +
					"AND ( " +
						"charge.limit_date IS NULL " +
						"OR date_trunc('day', charge.limit_date) >= date_trunc('day', current_timestamp) " +
					") " +
			") tickets " +
			"ON " +
				"ruprcg.goods_id = tickets.goods_id " +
			"WHERE " +
				"ruprc.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"ruprc.ruprc_priority ASC, ruprc.ruprc_no ASC " +
			"LIMIT 1 ")
	@Arguments({"companyCd", "officeCd", "kaiinNo"})
	public RankUpPatientRegistrationCardDto selectRankUpPatientRegistrationCardByKaiinNo(Integer companyCd, Integer officeCd, String kaiinNo);

	/**
	 * @param rankUpPatientRegistrationCardDto
	 * @return
	 */
	public int insert(RankUpPatientRegistrationCardDto rankUpPatientRegistrationCardDto);

	/**
	 * @param rankUpPatientRegistrationCardDto
	 * @return
	 */
	public int update(RankUpPatientRegistrationCardDto rankUpPatientRegistrationCardDto);

	/**
	 * @param rankUpPatientRegistrationCardDto
	 * @return
	 */
	public int delete(RankUpPatientRegistrationCardDto rankUpPatientRegistrationCardDto);

	/**
	 * getRankupPatientRegistrationCardByTenpo
	 * @param companyCd
	 * @return
	 */
	@Sql("SELECT rupr.*, (CASE WHEN rupr.ruprc_img_url IS NULL THEN false ELSE true END) AS ruprcImgDisp,rupr.ruprc_priority AS priorityBackup," +
			"COALESCE" +
			"(" +
				"(" +
					"SELECT " +
						"of.of_s_name AS of_short_name " +
					"FROM " +
						" tenpo_group_mapping tgm1 " +
						" INNER JOIN office of " +
							"ON tgm1.office_cd = of.office_cd " +
						" INNER JOIN tenpo_group tg1 " +
							"ON tgm1.tenpo_group_no = tg1.tenpo_group_no " +
					"WHERE " +
						" tgm1.tenpo_group_no = tg.tenpo_group_no " +
						" AND tg1.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
				")" +
				",tg.tenpo_group_name) as tenpo_group_name_disp, " +
			"CASE WHEN rupr.tenpo_group_no IS NULL THEN false ELSE true END AS exist_flag " +
			"FROM rank_up_patient_registration_card rupr " +
			"LEFT JOIN " +
			"tenpo_group tg " +
		"ON " +
			"rupr.company_cd = /*companyCd*/ " +
			"AND rupr.tenpo_group_no = tg.tenpo_group_no " +

			"WHERE rupr.company_cd = /*companyCd*/ "
			+ " AND rupr.tenpo_group_no IN /*tenpoList*/(1)  ORDER BY rupr.ruprc_priority ASC ")
	@Arguments({"companyCd","tenpoList"})
	public List<RankUpPatientRegistrationCardDto> getRankupPatientRegistrationCardByTenpo(Integer companyCd,List<Integer> tenpoList);

	/**
	 * getRuprcNextSeq
	 * @return
	 */
	@Sql("SELECT NEXTVAL('rank_up_patient_registration_card_ruprc_no_seq') AS SEQ")
	public int getRuprcNextSeq();

	/**
	 * Update and add priority oder
	 * @param companyCd
	 * @param priorityOrder
	 * @return
	 */
	@Sql(
			 "UPDATE " +
			 "  rank_up_patient_registration_card " +
			 "SET  " +
			 "  ruprc_priority = ruprc_priority + 1  " +
			 "WHERE  " +
			 "  company_cd = /*companyCd*/ AND " +
			 "  ruprc_priority BETWEEN /*priorityOrder*/ AND  " +
			 "  COALESCE(" +
			 "  (SELECT  " +
			 "     rupr1.ruprc_priority -1  " +
			 "   FROM ( " +
			 "     SELECT  " +
			 "       DISTINCT ruprc_priority " +
			 "     FROM  " +
			 "       rank_up_patient_registration_card  " +
			 "     WHERE " +
			 "       company_cd = /*companyCd*/ " +
			 "   )rupr1 " +
			 "   LEFT JOIN ( " +
			 "     SELECT  " +
			 "       DISTINCT ruprc_priority + 1 AS add_ruprc_priority " +
			 "     FROM  " +
			 "       rank_up_patient_registration_card " +
			 "     WHERE " +
			 "       company_cd = /*companyCd*/ " +
			 "   )rupr2 " +
			 "   ON  " +
			 "     rupr1.ruprc_priority = rupr2.add_ruprc_priority " +
			 "   WHERE  " +
			 "     rupr2.add_ruprc_priority IS NULL AND  " +
			 "     rupr1.ruprc_priority > /*priorityOrder*/ " +
			 "   ORDER BY  " +
			 "     rupr1.ruprc_priority " +
			 "   LIMIT 1 " +
			 "  ), (SELECT MAX(ruprc_priority) FROM rank_up_patient_registration_card WHERE company_cd = /*companyCd*/), /*priorityOrder*/)"
		)
	@Arguments( { "companyCd", "priorityOrder"})
	public int updatePriorityOrderAndAdd(Integer companyCd, Integer priorityOrder);

}
