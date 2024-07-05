/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.HPBReservationDto;

/**
 * HPB予約Dao
 * @author amit
 *
 */
@S2Dao(bean=HPBReservationDto.class)
public interface HPBReservationDao {

	/**
	 * @return
	 */
	public List<HPBReservationDto> selectAll();

	/** 
	 * get new reservation list
	 * @param companyCd
	 * @param officeCd
	 * @param maximumRetry
	 * @return
	 */
	@Sql("select "
			+ " h.company_cd, h.office_cd, h.term_id, h.reservation_cd, "
			+ " r.kya_name, "
			+ " r.reservation_start_time, "
			+ " r.reservation_end_time, "
			+ "  Extract("
			   + " epoch "
			   + " FROM "
			     + " ("
			       + " reservation_end_time - reservation_start_time"
			     + " )"
			 + " )/ 60 AS reservation_minutes, "
			 + " ("
			   + " ("
			     + " select "
			       + " COALESCE("
			         + " string_agg("
			           + " g.gds_goods_name || 'x' || rd.reservation_goods_amount, "
			           + " ', '"
			         + " ), "
			         + " ''"
			       + " ) "
			     + " from "
			       + " reservation_details rd "
			       + " left join goods g on g.gds_goods_id = rd.goods_id "
			     + " where "
			       + " rd.reservation_cd = r.reservation_cd "
			       + " and rd.office_cd = r.office_cd "
			       + " and rd.term_id = r.term_id "
			       + " and rd.company_cd = r.company_cd "
			       + " and rd.delete_flag is false"
			   + " ) || ', ' || ("
			     + " select "
			       + " coalesce ("
			         + " string_agg("
			           + " s3.goods_name || ' ' || sd.sales_round_no || '. ' || sd.ctd_name, "
			           + " ', '"
			         + " ), "
			         + " ''"
			       + " ) "
			     + " from "
			       + " sales_course_tickets s3 "
			       + " inner join sales_course_tickets_details sd on s3.sales_course_tickets_no = sd.sales_course_tickets_no "
			       + " and s3.company_cd = sd.company_cd "
			       + " and s3.office_cd = sd.office_cd "
			       + " and s3.term_id = sd.term_id "
			     + " where "
			       + " sd.reservation_cd = r.reservation_cd "
			       + " and sd.company_cd = r.company_cd "
			       + " and sd.reserve_office_cd = r.office_cd "
			       + " and sd.reserve_term_id = r.term_id"
			   + " ) || ', ' || ("
			     + " select "
			       + " COALESCE("
			         + " string_agg("
			           + " s1.goods_name || ' ' || s2.round_no || '. ' || s2.smmfg_name, "
			           + " ', '"
			         + " ), "
			         + " ''"
			       + " ) "
			     + " from "
			       + " sales_monthly_membership_fee_goods s1 "
			       + " inner join sales_monthly_membership_fee_tickets s2 on s1.smmfg_no = s2.smmfg_no "
			       + " and s1.company_cd = s2.company_cd "
			       + " and s1.office_cd = s2.office_cd "
			       + " and s1.term_id = s2.term_id "
			     + " where "
			       + " s2.reservation_cd = r.reservation_cd "
			       + " and s2.company_cd = r.company_cd "
			       + " and s2.reserve_office_cd = r.office_cd "
			       + " and s2.reserve_term_id = r.term_id"
			   + " )"
			 + " ) as goods_names, "
			 + " r.reservation_date, "
			 + " COALESCE("
			   + " ("
			     + " SELECT "
			       + " json_agg("
			         + " row_to_json(t)"
			       + " ) as json_data "
			     + " FROM "
			       + " ("
			         + " select "
			           + " rs.reservation_start_time, "
			           + " rs.reservation_end_time, "
			           + " hm.hpb_staff_id, "
			           + " hu.ha_user_id, "
			           + " hu.ha_user_name, "
			           + " rs.nominate_flg, "
			           + " Extract("
			             + " epoch "
			             + " FROM "
			               + " ("
			                 + " rs.reservation_end_time - rs.reservation_start_time"
			               + " )"
			           + " )/ 60 AS reservation_minutes "
			         + " from "
			           + " reservation r2 "
			           + " inner join reservation_staff rs on rs.company_cd = r2.company_cd "
			           + " and r2.office_cd = rs.office_cd "
			           + " and r2.term_id = rs.term_id "
			           + " and r2.reservation_cd = rs.reservation_cd "
			           + " inner join hansoku_user hu on hu.ha_user_id = rs.ha_user_id "
			           + " and hu.company_cd = rs.company_cd "
			           + " left join hpb_staff_mapping hm "
			            + " on hm.ha_user_id = hu.ha_user_id "
			            + " and hm.company_cd = hu.company_cd "
			            + " and hm.office_cd = rs.office_cd "
			         + " where "
			           + " rs.reservation_cd = r.reservation_cd "
			           + " and rs.company_cd = r.company_cd "
					   + " and rs.office_cd = r.office_cd"
					   + " and rs.term_id = r.term_id"
					   + "/*IF storeType==@jp.co.groony.hm.HmConst@HPB_PINK*/"
					   + " and rs.ha_user_id = h.ha_user_id"
					   + "/*END*/ "
			           + " and rs.delete_flg is false"
			       + " ) t"
			   + " ), "
			   + " ("
			     + " SELECT "
			       + " json_agg("
			         + " row_to_json(t2)"
			       + " ) as json_data "
			     + " FROM "
			       + " ("
			         + " select "
			           + " r.reservation_start_time, "
			           + " r.reservation_end_time, "
			           + " hsm.hpb_staff_id, "
			           + " r.tantou_id as ha_user_id, "
			           + " hu2.ha_user_name, "
			           + " false as nominate_flag, "
			           + " Extract("
			             + " epoch "
			             + " FROM "
			               + " ("
			                 + " r.reservation_end_time - r.reservation_start_time"
			               + " )"
			           + " )/ 60 AS reservation_minutes"
			       + " ) t2"
			   + " )"
			 + " ) as reservation_staff_details "
			+ " from "
			 + " reservation r "
			 + " inner join hpb_reservation h on h.reservation_cd = r.reservation_cd "
			 + " and h.term_id = r.term_id "
			 + " and r.company_cd = h.company_cd "
			 + " and r.office_cd = h.office_cd "
			 + " left join hpb_staff_mapping hsm "
			  + " on hsm.ha_user_id = r.tantou_id "
			  + " and hsm.company_cd = r.company_cd "
			  + " and hsm.office_cd = r.office_cd "
			 + " left join hansoku_user hu2 on hu2.ha_user_id = r.tantou_id "
			 + " and hu2.company_cd = r.company_cd "
			 + " where "
			 + " h.hpb_sync_kbn = 1 and h.delete_flg is false "
			 + " and hpb_reservation_id is null "
			 + " and r.company_cd = /*companyCd*/"
			 + " AND r.office_cd = /*officeCd*/"
			 + " AND r.reservation_date >= date(current_timestamp) "
			 + " AND retry_cnt < /*maximumRetry*/ "
			 + "/*IF storeType==@jp.co.groony.hm.HmConst@HPB_PURPLE*/"
			 + " AND (select count(hpb_sync_kbn) as cnt from hpb_reservation where company_cd = h.company_cd and office_cd = h.office_cd and term_id = h.term_id and reservation_cd = h.reservation_cd and hpb_sync_kbn = 2) = 0"
			 + "/*END*/ "
			 +  "group by "
			   + " h.company_cd, "
			   + " h.office_cd, "
			   + " h.term_id, "
			   + " h.reservation_cd, "
			   + " r.kya_name, "
			   + " r.reservation_start_time, "
			   + " r.reservation_end_time, "
			   + " r.reservation_cd, "
			   + " r.office_cd, "
			   + " r.term_id, "
			   + " r.company_cd, "
			   + " hsm.hpb_staff_id, "
			   + " hu2.ha_user_name, "
			   + " h.ha_user_id"
			 + " LIMIT 25"
		 )
	@Arguments({ "companyCd", "officeCd", "maximumRetry", "storeType"})
	public List<HPBReservationDto> getUnsyncedReservationList(Integer companyCd, Integer officeCd, Integer maximumRetry, String storeType);

	/**
	 * get modified reservation list
	 * @param companyCd
	 * @param officeCd
	 * @param maximumRetry
	 * @return
	 */
	@Sql("select "
			 + " h.company_cd, h.office_cd, h.term_id, h.reservation_cd, hpb_reservation_id,"
			 + " r.kya_name, "
			 + " r.reservation_start_time, "
			 + " r.reservation_end_time, "
			 + " Extract("
			   + " epoch "
			   + " FROM "
			     + " ("
			       + " reservation_end_time - reservation_start_time"
			     + " )"
			 + " )/ 60 AS reservation_minutes, "
			 + " ("
			   + " ("
			     + " select "
			       + " COALESCE("
			         + " string_agg("
			           + " g.gds_goods_name || 'x' || rd.reservation_goods_amount, "
			           + " ', '"
			         + " ), "
			         + " ''"
			       + " ) "
			     + " from "
			       + " reservation_details rd "
			       + " left join goods g on g.gds_goods_id = rd.goods_id "
			     + " where "
			       + " rd.reservation_cd = r.reservation_cd "
			       + " and rd.office_cd = r.office_cd "
			       + " and rd.term_id = r.term_id "
			       + " and rd.company_cd = r.company_cd "
			       + " and rd.delete_flag is false"
			   + " ) || ', ' || ("
			     + " select "
			       + " coalesce ("
			         + " string_agg("
			           + " s3.goods_name || ' ' || sd.sales_round_no || '. ' || sd.ctd_name, "
			           + " ', '"
			         + " ), "
			         + " ''"
			       + " ) "
			     + " from "
			       + " sales_course_tickets s3 "
			       + " inner join sales_course_tickets_details sd on s3.sales_course_tickets_no = sd.sales_course_tickets_no "
			       + " and s3.company_cd = sd.company_cd "
			       + " and s3.office_cd = sd.office_cd "
			       + " and s3.term_id = sd.term_id "
			     + " where "
			       + " sd.reservation_cd = r.reservation_cd "
			       + " and sd.company_cd = r.company_cd "
			       + " and sd.reserve_office_cd = r.office_cd "
			       + " and sd.reserve_term_id = r.term_id"
			   + " ) || ', ' || ("
			     + " select "
			       + " COALESCE("
			         + " string_agg("
			           + " s1.goods_name || ' ' || s2.round_no || '. ' || s2.smmfg_name, "
			           + " ', '"
			         + " ), "
			         + " ''"
			       + " ) "
			     + " from "
			       + " sales_monthly_membership_fee_goods s1 "
			       + " inner join sales_monthly_membership_fee_tickets s2 on s1.smmfg_no = s2.smmfg_no "
			       + " and s1.company_cd = s2.company_cd "
			       + " and s1.office_cd = s2.office_cd "
			       + " and s1.term_id = s2.term_id "
			     + " where "
			       + " s2.reservation_cd = r.reservation_cd "
			       + " and s2.company_cd = r.company_cd "
			       + " and s2.reserve_office_cd = r.office_cd "
			       + " and s2.reserve_term_id = r.term_id"
			   + " )"
			 + " ) as goods_names, "
			 + " r.reservation_date, "
			 + " ("
			   + " ("
			     + " SELECT "
			       + " json_agg("
			         + " row_to_json(t)"
			       + " ) as json_data "
			     + " FROM "
			       + " ("
			         + " select "
			           + " rs.reservation_start_time, "
			           + " rs.reservation_end_time, "
			           + " hm.hpb_staff_id, "
			           + " hu.ha_user_id, "
			           + " hu.ha_user_name, "
			           + " rs.nominate_flg, "
			           + " Extract("
			             + " epoch "
			             + " FROM "
			               + " ("
			                 + " rs.reservation_end_time - rs.reservation_start_time"
			               + " )"
			           + " )/ 60 AS reservation_minutes "
			         + " from "
			           + " reservation r2 "
			           + " inner join reservation_staff rs on rs.company_cd = r2.company_cd "
			           + " and r2.office_cd = rs.office_cd "
			           + " and r2.term_id = rs.term_id "
			           + " and r2.reservation_cd = rs.reservation_cd "
			           + " inner join hansoku_user hu on hu.ha_user_id = rs.ha_user_id "
			           + " and hu.company_cd = rs.company_cd "
			           + " left join hpb_staff_mapping hm "
			            + " on hm.ha_user_id = hu.ha_user_id "
			            + " and hm.company_cd = hu.company_cd "
			            + " and hm.office_cd = rs.office_cd "
			         + " where "
			           + " rs.reservation_cd = r.reservation_cd "
			           + " and rs.company_cd = r.company_cd "
					   + " and rs.office_cd = r.office_cd"
					   + " and rs.term_id = r.term_id"
			           + " and rs.delete_flg is false"
			       + " ) t"
			   + " )"
			 + " ) as reservation_staff_details "
			 + " from "
			 + " reservation r "
			 + " inner join hpb_reservation h on h.reservation_cd = r.reservation_cd "
			 + " and h.term_id = r.term_id "
			 + " and r.company_cd = h.company_cd "
			 + " and r.office_cd = h.office_cd "
			 + " where "
			 + " h.hpb_sync_kbn = 2 and h.delete_flg is false "
			 + " and hpb_reservation_id is not null "
			 + " and r.delete_flag != true "
			 + " and r.company_cd = /*companyCd*/"
			 + " AND r.office_cd = /*officeCd*/"
			 + " AND r.reservation_date >= date(current_timestamp) "
			 + " AND retry_cnt < /*maximumRetry*/ "
			 + " LIMIT 25"
			)
	@Arguments({ "companyCd", "officeCd", "maximumRetry" })
	public List<HPBReservationDto> getModifiedReservations(Integer companyCd, Integer officeCd, Integer maximumRetry);
	
	
	/**
	 * get modified reservation list
	 * @param companyCd
	 * @param officeCd
	 * @param maximumRetry
	 * @return
	 */
	@Sql("select "
			 + " h.company_cd, h.office_cd, h.term_id, h.reservation_cd, hpb_reservation_id,"
			 + " r.kya_name, "
			 + " r.reservation_start_time, "
			 + " r.reservation_end_time, "
			 + " Extract("
			   + " epoch "
			   + " FROM "
			     + " ("
			       + " reservation_end_time - reservation_start_time"
			     + " )"
			 + " )/ 60 AS reservation_minutes, "
			 + " ("
			   + " ("
			     + " select "
			       + " COALESCE("
			         + " string_agg("
			           + " g.gds_goods_name || 'x' || rd.reservation_goods_amount, "
			           + " ', '"
			         + " ), "
			         + " ''"
			       + " ) "
			     + " from "
			       + " reservation_details rd "
			       + " left join goods g on g.gds_goods_id = rd.goods_id "
			     + " where "
			       + " rd.reservation_cd = r.reservation_cd "
			       + " and rd.office_cd = r.office_cd "
			       + " and rd.term_id = r.term_id "
			       + " and rd.company_cd = r.company_cd "
			       + " and rd.delete_flag is false"
			   + " ) || ', ' || ("
			     + " select "
			       + " coalesce ("
			         + " string_agg("
			           + " s3.goods_name || ' ' || sd.sales_round_no || '. ' || sd.ctd_name, "
			           + " ', '"
			         + " ), "
			         + " ''"
			       + " ) "
			     + " from "
			       + " sales_course_tickets s3 "
			       + " inner join sales_course_tickets_details sd on s3.sales_course_tickets_no = sd.sales_course_tickets_no "
			       + " and s3.company_cd = sd.company_cd "
			       + " and s3.office_cd = sd.office_cd "
			       + " and s3.term_id = sd.term_id "
			     + " where "
			       + " sd.reservation_cd = r.reservation_cd "
			       + " and sd.company_cd = r.company_cd "
			       + " and sd.reserve_office_cd = r.office_cd "
			       + " and sd.reserve_term_id = r.term_id"
			   + " ) || ', ' || ("
			     + " select "
			       + " COALESCE("
			         + " string_agg("
			           + " s1.goods_name || ' ' || s2.round_no || '. ' || s2.smmfg_name, "
			           + " ', '"
			         + " ), "
			         + " ''"
			       + " ) "
			     + " from "
			       + " sales_monthly_membership_fee_goods s1 "
			       + " inner join sales_monthly_membership_fee_tickets s2 on s1.smmfg_no = s2.smmfg_no "
			       + " and s1.company_cd = s2.company_cd "
			       + " and s1.office_cd = s2.office_cd "
			       + " and s1.term_id = s2.term_id "
			     + " where "
			       + " s2.reservation_cd = r.reservation_cd "
			       + " and s2.company_cd = r.company_cd "
			       + " and s2.reserve_office_cd = r.office_cd "
			       + " and s2.reserve_term_id = r.term_id"
			   + " )"
			 + " ) as goods_names, "
			 + " r.reservation_date, "
			 + " COALESCE("
	 			+ " ("
	 				+ " SELECT "
	 					+ " json_agg("
	 						+ " row_to_json(t)"
 						+ " ) as json_data "
					+ " FROM "
					+ " ("
						+ " select "
 							+ " rs.reservation_start_time, "
	 						+ " rs.reservation_end_time, "
	 						+ " hm.hpb_staff_id, "
	 						+ " hu.ha_user_id, "
	 						+ " hu.ha_user_name, "
	 						+ " rs.nominate_flg, "
	 						+ " Extract("
		 						+ " epoch "
		 						+ " FROM "
	 						+ " ("
	 							+ " rs.reservation_end_time - rs.reservation_start_time"
	 						+ " )"
	 						+ " )/ 60 AS reservation_minutes "
	 						+ " from reservation_staff rs "
	 						+ " inner join hansoku_user hu on hu.ha_user_id = rs.ha_user_id "
	 						+ " and hu.company_cd = rs.company_cd "
	 						+ " left join hpb_staff_mapping hm "
	 						+ " on hm.ha_user_id = hu.ha_user_id "
	 						+ " and hm.company_cd = hu.company_cd "
	 						+ " and hm.office_cd = rs.office_cd "
	 						+ " where "
	 						+ " rs.reservation_cd = r.reservation_cd "
	 						+ " and rs.company_cd = r.company_cd "
	 						+ " and rs.office_cd = r.office_cd"
	 						+ " and rs.term_id = r.term_id"
	 						+ " and rs.ha_user_id = h.ha_user_id"
	 						+ " and rs.delete_flg is false"
	 						+ " ) t"
 						+ " ), "
 						+ " ("
	 						+ " SELECT "
		 						+ " json_agg("
			 						+ " row_to_json(t2)"
		 						+ " ) as json_data "
		 						+ " FROM "
		 						+ " ("
			 						+ " select "
			 						+ " r.reservation_start_time, "
			 						+ " r.reservation_end_time, "
			 						+ " hsm.hpb_staff_id, "
			 						+ " r.tantou_id as ha_user_id, "
			 						+ " hu2.ha_user_name, "
			 						+ " false as nominate_flag, "
			 						+ " Extract("
			 						+ " epoch "
			 						+ " FROM "
			 						+ " ("
			 							+ " r.reservation_end_time - r.reservation_start_time"
			 						+ "  )"
		 						+ " )/ 60 AS reservation_minutes"
	 					+ " ) t2"
	 				+ " )"
			 + " ) as reservation_staff_details "
			 + " from "
			 + " reservation r "
			 + " inner join hpb_reservation h on h.reservation_cd = r.reservation_cd "
			 + " and h.term_id = r.term_id "
			 + " and r.company_cd = h.company_cd "
			 + " and r.office_cd = h.office_cd "
			 + " left join hpb_staff_mapping hsm "
			 + " on hsm.ha_user_id = r.tantou_id "
			 + " and hsm.company_cd = r.company_cd "
			 + " and hsm.office_cd = r.office_cd 	"
			 + " left join hansoku_user hu2 on hu2.ha_user_id = r.tantou_id "
			 + " and hu2.company_cd = r.company_cd "
			 + " where "
			 + " h.hpb_sync_kbn = 2 AND h.delete_flg is false"
			 + " and hpb_reservation_id is not null "
			 + " and r.delete_flag != true "
			 + " and r.company_cd = /*companyCd*/"
			 + " AND r.office_cd = /*officeCd*/"
			 + " AND r.reservation_date >= date(current_timestamp) "
			 + " AND retry_cnt < /*maximumRetry*/ "
			 + " group by h.company_cd, h.office_cd, h.term_id, h.reservation_cd, r.kya_name, r.reservation_start_time, r.reservation_end_time,"
			 + " r.reservation_cd, r.office_cd, r.term_id, r.company_cd, hpb_reservation_id, h.ha_user_id, hsm.hpb_staff_id, hu2.ha_user_name "
			 + " LIMIT 25"
			)
	@Arguments({ "companyCd", "officeCd", "maximumRetry" })
	public List<HPBReservationDto> getModifiedReservationsPink(Integer companyCd, Integer officeCd, Integer maximumRetry);
	
	/**
	 * get canceled reservation list PURPLE/Murasaki
	 * @param companyCd
	 * @param officeCd
	 * @param maximumRetry
	 * @return
	 */
	@Sql("SELECT "
			 + " h.hpb_reservation_id, "
			 + " h.hpb_reservation_up_date, "
			 + " rcl.reservation_date,"
			 + " h.company_cd, "
			 + " h.office_cd, "
			 + " h.term_id, "
			 + " h.reservation_cd "
			 + "/*IF storeType==@jp.co.groony.hm.HmConst@HPB_PINK*/"
			 + ", h.ha_user_id "
			 + "/*END*/ "
			 + " FROM "
			 + " hpb_reservation h "
			 + " JOIN reservation_change_log rcl ON rcl.company_cd = h.company_cd "
			 + " AND rcl.office_cd = h.office_cd "
			 + " AND rcl.term_id = h.term_id "
			 + " AND rcl.reservation_cd = h.reservation_cd "
			 + " WHERE "
			 + " h.delete_flg is true "
			 + " AND h.hpb_sync_kbn = 2 "
			 + " AND h.hpb_reservation_id IS NOT NULL "
			 + " AND h.company_cd = /*companyCd*/"
			 + " AND h.office_cd = /*officeCd*/"
			 + " AND h.retry_cnt < /*maximumRetry*/"
			 + " AND rcl.reservation_date >= date(current_timestamp) "
			 + "/*IF storeType==@jp.co.groony.hm.HmConst@HPB_PURPLE*/"
			 + " AND (select count(id) as cnt from hpb_reservation "
			 + " where company_cd = h.company_cd and office_cd = h.office_cd and term_id = h.term_id and reservation_cd = h.reservation_cd and delete_flg = false and hpb_sync_kbn = 2 ) = 0"
			 + "/*END*/ "
			 + " AND rcl.reservation_change_log_no = ("
			   + " SELECT "
			     + " MAX(rcl2.reservation_change_log_no) "
			   + " FROM "
			     + " reservation_change_log rcl2 "
			   + " WHERE "
			     + " rcl2.reservation_cd = h.reservation_cd "
			     + " AND rcl2.company_cd = h.company_cd "
			     + " AND rcl2.office_cd = h.office_cd "
			     + " AND rcl2.term_id = h.term_id )"
			 + " group by h.company_cd, h.office_cd, h.term_id, h.reservation_cd, h.hpb_reservation_id, h.hpb_reservation_up_date,rcl.reservation_date "
			 + "/*IF storeType==@jp.co.groony.hm.HmConst@HPB_PINK*/"
			 + ", h.ha_user_id "
			 + "/*END*/ "
			 + " LIMIT 25"
			)
	@Arguments({ "companyCd", "officeCd", "maximumRetry", "storeType" })
	public List<HPBReservationDto> getCancelledReservationList(Integer companyCd, Integer officeCd, Integer maximumRetry, String storeType);

	/**
	 * update the reservation id
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationId	 
	 * @return
	 */
	@Sql("update "
			+ "	hpb_reservation "
			+ "set "
			+ "	hpb_reservation_id = /*reservationId*/, "
			+ "	hpb_sync_kbn = 0, "
			+ "	hpb_sync_date = now(), "
			+ "	hpb_reservation_up_date = /*hpbReservationUpDate*/ "
			+ "where "
			+ "	company_cd = /*companyCd*/ "
			+ "	and office_cd = /*officeCd*/ "
			+ "	and term_id = /*termId*/ "
			+ "	and reservation_cd = /*reservationCd*/"
			+ "/*IF storeType==@jp.co.groony.hm.HmConst@HPB_PINK*/"
			+ " and (ha_user_id IS NULL OR ha_user_id = /*haUserId*/)"
			+ "/*END*/ "
			+ "/*IF delFlag == true*/"
			+ "	and delete_flg is true"
			+ "/*END*/ "
			+ ";")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd", "haUserId", "reservationId","hpbReservationUpDate", "storeType", "delFlag"})
	public int updateHpbReservationDetails(Integer companyCd, Integer officeCd, Integer termId, Integer reservationCd,
			String haUserId, String reservationId, Timestamp hpbReservationUpDate, String storeType, boolean delFlag);

	/**
	 * updating error message
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationId	 
	 * @param errorMessage	 
	 * @return
	 */
	@Sql("UPDATE hpb_reservation SET error_message = /*errorMessage*/, retry_cnt = retry_cnt + 1, hpb_error_date = now() " +
			"WHERE retry_cnt < /*maximumRetry*/ AND "
			+ "/*IF reservationId != null*/" 
			+ " hpb_reservation_id = /*reservationId*/ " 
			+ "-- ELSE " 
			+ " company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ AND term_id = /*termId*/ AND reservation_cd = /*reservationCd*/ "
			+ "/*IF haUserId !=null*/ and  ha_user_id = /*haUserId*//*END*/ "
			+ "/*END*/"
			)
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd", "reservationId", "haUserId", "errorMessage", "maximumRetry"})
	public int updateHpbReservationErrorMessage(Integer companyCd, Integer officeCd, Integer termId,
			Integer reservationCd, String reservationId, String haUserId, String errorMessage, Integer maximumRetry);

	/** Calculate Total Data count 
	 * @Auther Lalit */
	
	@Sql(  "select count(1)" 
	        + " from hpb_reservation hpb " +
			"left outer join office ofc on (hpb.office_cd = ofc.office_cd) " +
			"left outer join reservation on (hpb.company_cd = reservation.company_cd and hpb.office_cd = reservation.office_cd and hpb.term_id = reservation.term_id and hpb.reservation_cd = reservation.reservation_cd)" +
			"left outer join hansoku_user on (hpb.company_cd = hansoku_user.company_cd and reservation.tantou_id=hansoku_user.ha_user_id)" +
			"left outer join kokyaku k on (reservation.kaiin_no = k.kya_kaiin_no) " +
			"where hpb.error_message is not null and hpb.error_message != '' " +
			"and hpb.company_cd = /*companyCd*/" +
			"/*IF errorDeleteFlg!=null*/ and  hpb.error_delete_flg = /*errorDeleteFlg*/  /*END*/"
			+ "/*IF hideLinkedDataFlg==true*/ and  hpb.hpb_sync_kbn != 0 /*END*/"
			+ "/*IF officeCd !=null*/and  hpb.office_cd = /*officeCd*//*END*/ "
			+ "/*IF schOfName !=null*/and  ofc.of_name = /*schOfName*//*END*/ "
			+ "/*IF termId !=null*/and  hpb.term_id = /*termId*//*END*/ "
			+ "/*IF reservationCd !=null*/and  hpb.reservation_cd = /*reservationCd*//*END*/ "
			+ "/*IF schHpbSyncDateFrom != null*/ AND hpb.hpb_sync_date  >= /*schHpbSyncDateFrom*//*END*/ "
			+ "/*IF schHpbSyncDateTo != null*/ AND hpb.hpb_sync_date  <= /*schHpbSyncDateTo*//*END*/ "
			+ "/*IF schHpbErrorDateFrom != null*/ AND date(hpb.hpb_error_date) >= /*schHpbErrorDateFrom*//*END*/ "
			+ "/*IF schHpbErrorDateTo != null*/ AND date(hpb.hpb_error_date) <= /*schHpbErrorDateTo*//*END*/ "
			+ "/*IF schErrormessage != null*/ AND hpb.error_message  = /*schErrormessage*//*END*/ "
			+ "/*IF schRetryCnt != null*/ AND hpb.retry_cnt  = /*schRetryCnt*//*END*/ "
			+ "/*IF schReservationDateFrom != null*/ AND reservation.reservation_date  >= /*schReservationDateFrom*//*END*/ "
			+ "/*IF schReservationDateTo != null*/ AND reservation.reservation_date  <= /*schReservationDateTo*//*END*/ "
			+ "/*IF schReservationStartTime != null*/ AND reservation.reservation_start_time  >= /*schReservationStartTime*//*END*/ "
			+ "/*IF schReservationEndTime != null*/ AND reservation.reservation_end_time  <= /*schReservationEndTime*//*END*/ "
			+ "/*IF schHaUserName != null*/ AND hansoku_user.ha_user_name LIKE '%' || /*schHaUserName*/ || '%' /*END*/ "
			+ "/*IF schKyaName != null*/ AND k.kya_name  LIKE '%' || /*schKyaName*/ || '%'/*END*/ "
			+ "/*IF schKyaPublicKaiinNo != null*/ AND k.kya_public_kaiin_no  = /*schKyaPublicKaiinNo*//*END*/ "
			)
	      @Arguments( { "companyCd","officeCd","schOfName","termId","reservationCd","schHpbSyncDateFrom", "schHpbSyncDateTo", "schErrormessage","schRetryCnt", "schReservationDateFrom", "schReservationDateTo", "schReservationStartTime", "schReservationEndTime","schHpbErrorDateFrom","schHpbErrorDateTo","schHaUserName","schKyaName", "schKyaPublicKaiinNo", "errorDeleteFlg", "hideLinkedDataFlg"})
		  public int selCountBySchKey(Integer companyCd,Integer officeCd,String schOfName,Integer termId,Integer reservationCd,
				Timestamp schHpbSyncDateFrom, Timestamp schHpbSyncDateTo, String schErrormessage,Integer schRetryCnt,Timestamp schReservationDateFrom, Timestamp schReservationDateTo, Timestamp schReservationStartTime, Timestamp schReservationEndTime, Timestamp schHpbErrorDateFrom, Timestamp schHpbErrorDateTo, String schHaUserName,String schKyaName,String schKyaPublicKaiinNo,
				 Boolean errorDeleteFlg, boolean hideLinkedDataFlg);

	/** To Fatch Data  
	 * @Auther Lalit */
	
	@Sql(  "select " +
	        "hpb.*," +
			"concat_ws('-', hpb.company_cd, hpb.office_cd, hpb.term_id, hpb.reservation_cd, COALESCE(hpb.ha_user_id,'未設定')) as cooperation_id, " +
	        "ofc.of_name, " +
	        "reservation.reservation_date, " +
	        "reservation.reservation_start_time, " +
			"reservation.reservation_end_time, " +  
	        "hansoku_user.ha_user_name, " +
	        "hansoku_user.ha_user_id, " +
	        "k.kya_name, " +
			"k.kya_public_kaiin_no  " 
	        + " from hpb_reservation hpb " +
			"left join office ofc on (hpb.office_cd = ofc.office_cd) " +
			"left join reservation on (hpb.company_cd = reservation.company_cd and hpb.office_cd = reservation.office_cd and hpb.term_id = reservation.term_id and hpb.reservation_cd = reservation.reservation_cd)" +
			"left join hansoku_user on (hpb.company_cd = hansoku_user.company_cd and hpb.ha_user_id=hansoku_user.ha_user_id)" +
			"left join kokyaku k on (reservation.kaiin_no = k.kya_kaiin_no) " +
			"where hpb.error_message is not null  and hpb.error_message != '' " +
			"and hpb.company_cd = /*companyCd*/" +
			"/*IF errorDeleteFlg!=null*/ and  hpb.error_delete_flg = /*errorDeleteFlg*/  /*END*/"
			+ "/*IF hideLinkedDataFlg==true*/ and  hpb.hpb_sync_kbn != 0 /*END*/"
			+ "/*IF officeCd !=null*/ and  hpb.office_cd = /*officeCd*//*END*/ "
			+ "/*IF schOfName !=null*/and  ofc.of_name = /*schOfName*//*END*/ "
			+ "/*IF termId !=null*/and  hpb.term_id = /*termId*//*END*/ "
			+ "/*IF reservationCd !=null*/and  hpb.reservation_cd = /*reservationCd*//*END*/ "
			+ "/*IF schHpbSyncDateFrom != null*/ AND hpb.hpb_sync_date  >= /*schHpbSyncDateFrom*//*END*/ "
			+ "/*IF schHpbSyncDateTo != null*/ AND hpb.hpb_sync_date  <= /*schHpbSyncDateTo*//*END*/ "
			+ "/*IF schHpbErrorDateFrom != null*/ AND date(hpb.hpb_error_date)  >= /*schHpbErrorDateFrom*//*END*/ "
			+ "/*IF schHpbErrorDateTo != null*/ AND date(hpb.hpb_error_date)  <= /*schHpbErrorDateTo*//*END*/ "
			+ "/*IF schErrormessage != null*/ AND hpb.error_message  = /*schErrormessage*//*END*/ "
			+ "/*IF schRetryCnt != null*/ AND hpb.retry_cnt  = /*schRetryCnt*//*END*/ "
			+ "/*IF schReservationDateFrom != null*/ AND reservation.reservation_date  >= /*schReservationDateFrom*//*END*/ "
			+ "/*IF schReservationDateTo != null*/ AND reservation.reservation_date  <= /*schReservationDateTo*//*END*/ "
			+ "/*IF schReservationStartTime != null*/ AND reservation.reservation_start_time  >= /*schReservationStartTime*//*END*/ "
			+ "/*IF schReservationEndTime != null*/ AND reservation.reservation_end_time  <= /*schReservationEndTime*//*END*/ "
			+ "/*IF schHaUserName != null*/ AND hansoku_user.ha_user_name LIKE '%' || /*schHaUserName*/ || '%' /*END*/ "
			+ "/*IF schKyaName != null*/ AND k.kya_name  LIKE '%' || /*schKyaName*/ || '%'/*END*/ "
			+ "/*IF schKyaPublicKaiinNo != null*/ AND k.kya_public_kaiin_no  = /*schKyaPublicKaiinNo*//*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HPB_ERROR_DATE_ASC*/ ORDER BY hpb.hpb_error_date ASC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HPB_ERROR_DATE_DESC*/ ORDER BY hpb.hpb_error_date DESC/*END*/ "
			+ "/*IF sortType==null*/ ORDER BY hpb.hpb_error_date DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_NAME_ASC*/ORDER BY of_name ASC/*END*/ " 
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_NAME_DESC*/ORDER BY of_name DESC/*END*/ " 
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_COOPERATION_ID_ASC*/ORDER BY cooperation_id ASC/*END*/ " 
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_COOPERATION_ID_DESC*/ORDER BY cooperation_id DESC/*END*/ " 
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HPB_SYNC_DATE_ASC*/ORDER BY hpb_sync_date ASC/*END*/ " 
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HPB_SYNC_DATE_DESC*/ORDER BY hpb_sync_date DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESERVATION_DATE_ASC*/ORDER BY reservation_date ASC/*END*/ " 
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESERVATION_DATE_DESC*/ORDER BY reservation_date DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USER_NAME_ASC*/ORDER BY ha_user_name ASC/*END*/ " 
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USER_NAME_DESC*/ORDER BY ha_user_name DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_NAME_ASC*/ORDER BY kya_name ASC/*END*/ " 
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_NAME_DESC*/ORDER BY kya_name DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PUBLIC_KOIIN_NO_ASC*/ORDER BY kya_public_kaiin_no ASC/*END*/ " 
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PUBLIC_KOIIN_NO_DESC*/ORDER BY kya_public_kaiin_no DESC/*END*/ " 
			+ "/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	      @Arguments( { "companyCd","officeCd","schOfName","termId","reservationCd","schHpbSyncDateFrom", "schHpbSyncDateTo", "schErrormessage","schRetryCnt", "schReservationDateFrom", "schReservationDateTo", "schReservationStartTime", "schReservationEndTime", "schHpbErrorDateFrom", "schHpbErrorDateTo","schHaUserName","schKyaName", "schKyaPublicKaiinNo", "errorDeleteFlg", "hideLinkedDataFlg", "sortType", "dispCntFrom", "dispCnt" })
		  public List<HPBReservationDto> selPageBySchKey(Integer companyCd,Integer officeCd,String schOfName,Integer termId,Integer reservationCd,
					Timestamp schHpbSyncDateFrom, Timestamp schHpbSyncDateTo, String schErrormessage,Integer schRetryCnt ,Timestamp schReservationDateFrom, Timestamp schReservationDateTo, Timestamp schReservationStartTime, Timestamp schReservationEndTime, Timestamp schHpbErrorDateFrom, Timestamp schHpbErrorDateTo, String schHaUserName,String schKyaName,String schKyaPublicKaiinNo,
					Boolean errorDeleteFlg, boolean hideLinkedDataFlg, String sortType, int dispCntFrom, int dispCnt );

	/**
	 * @param reservationHPBDto
	 * @return
	 */
	public int update(HPBReservationDto Dto);

	/**
	 * リトライ回数の更新
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 *  @param hpbReservationId
	 * @return
	 */
	@Sql("update hpb_reservation h set retry_cnt = 0, error_delete_flg = /*errorDeleteFlg*/ "
			+ " where "
			+ " company_cd = /*companyCd*/"
			+ " and office_cd = /*officeCd*/"
			+ " and term_id = /*termId*/"
			+ " and reservation_cd = /*reservationCd*/"
			+ "/*IF hpbReservationId !=null*/ and  hpb_reservation_id = /*hpbReservationId*/ /*END*/ "
			)
	@Arguments( { "companyCd","officeCd","termId","reservationCd", "hpbReservationId", "errorDeleteFlg"} )
	public int updateRetryCntAndErrorFlg(Integer companyCd,Integer officeCd, String termId, Long reservationCd,String hpbReservationId, Boolean errorDeleteFlg);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql("SELECT " +
					"* " +
				"FROM " +
					"hpb_reservation  " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =  /*termId*/ " +
					"AND reservation_cd = /*reservationCd*/")
	@Arguments({ "companyCd", "officeCd" , "termId" , "reservationCd" })
	public HPBReservationDto selectByReservationCd(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * 商品グループから取得
	 * @param companyCd
	 * @param date
	 * @return
	 */
	@Sql("SELECT hpb_reservation_id FROM hpb_reservation h " +
			"inner join reservation r on h.reservation_cd = r.reservation_cd and h.term_id = r.term_id and r.company_cd = h.company_cd and r.office_cd = h.office_cd "
				+ "WHERE h.hpb_reservation_id != '' "
				+ "AND r.company_cd =  /*companyCd*/ "
				+ "AND r.office_cd =  /*officeCd*/ "
				+ "AND TO_CHAR(r.reservation_date, 'yyyymmdd') = /*date*/"
				+ " group by hpb_reservation_id ")
	@Arguments({ "companyCd", "officeCd", "date" })
	public List<String> getAlreadySyncedReservationIds(Integer companyCd, Integer officeCd, String date);

	/**
	 * 商品グループから取得
	 * @param companyCd
	 * @param date
	 * @return
	 */
	@Sql("INSERT INTO public.hpb_reservation "
			+ " (company_cd, office_cd, term_id, reservation_cd, hpb_reservation_id,ha_user_id, hpb_reservation_up_date, error_message, retry_cnt, reg_date, reg_user, upd_date, upd_user, delete_flg, hpb_sync_date, hpb_sync_kbn) "
			+ " select r.company_cd, r.office_cd, r.term_id, r.reservation_cd, null, rs.ha_user_id, null, '', 0, now(), '', now(), '', false, null, 1  "
			+ " from reservation r "
			+ " left join reservation_staff rs on rs.company_cd = r.company_cd and rs.office_cd =r.office_cd and rs.term_id = rs.term_id and rs.reservation_cd = r.reservation_cd "
			+ " where r.delete_flag is false and date(reservation_date) >= current_date and r.t_reservation_cd is null and r.tentative_data_kbn is null and r.company_cd = /*companyCd*/ and r.office_cd = /*officeCd*/ "
			+ " and r.company_cd in (select company_cd from c_param_mast where param_cd = 'hpb_sync_enanble_flag' and param_value = 'on')"
			+ " ON CONFLICT (company_cd, office_cd, term_id, reservation_cd, ha_user_id) DO NOTHING; ")
	@Arguments({ "companyCd", "officeCd" })
	public int insertFutureReservationsToSync(Integer companyCd, String officeCd);
}
