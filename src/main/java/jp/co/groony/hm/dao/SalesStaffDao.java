/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesStaffDto;

/**
 * スタッフ売上DAO
 * @author h.ikemoto
 *
 */
@S2Dao(bean=SalesStaffDto.class)
public interface SalesStaffDao {

	/**
	 * @return
	 */
	public SalesStaffDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesStaffNo
	 * @return
	 */

	@Sql(
			"select * from sales_staff where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and sales_staff_no = /*salesStaffNo*/ and regist_kbn = /*registKbn*/"
		)
	@Arguments({ "companyCd", "officeCd", "termId", "salesStaffNo", "registKbn" })
	public SalesStaffDto selectById(Integer companyCd, Integer officeCd,
			String termId, Integer salesStaffNo, String registKbn);

	/**
	 * @param salesStaffDto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("salesStaffNo")
	public int insert(SalesStaffDto salesStaffDto);

	/**
	 * @param salesStaffDto
	 * @return
	 */
	public int update(SalesStaffDto salesStaffDto);

	/**
	 * @param salesStaffDto
	 * @return
	 */
	public int delete(SalesStaffDto salesStaffDto);

	/**
	 * 売上分配のスタッフを取得（分配済み、未分配に関係なく売上に紐付くスタッフを取得）
	 * 売上の商品は売上明細、販売済みコースチケットから取得
	 * （売上に対して、どちらか一つだけ登録されている。販売済みコースチケットの値が存在すれば、販売済みコースチケットの値、それ以外は売上明細の値を使用）
	 */
	public static final String SELECT_DIVISION =


        //売上明細とスタッフ売上の紐付け（販売済みコースチケットにある場合は表示しない）
        "select " +
			//売上の項目
			"sal.company_cd, sal.office_cd, " +
			"sal.sales_no as sal_sales_no, sal.sal_open_date as sal_open_date, sal.sal_term_id, sal.sal_kya_name, " +

			//売上詳細の項目
			"sdl.sales_details_no as sad_sales_details_no, " +

			//販売済みコースチケットの項目
			"0 as sct_sales_course_tickets_no, " +

			"0 as sct_sales_round_no, " +

			//売上明細の商品ID
			"sdl.sad_goods_id as sad_goods_id, " +
			//売上明細の商品名
			"gop.gds_goods_name as sad_goods_name, " +
			//売上明細の施術時間
			"sdl.sad_working_mins as sad_working_mins, " +
			//売上明細の売上金額
			"sdl.sad_sale_proceeds + sdl.sad_use_charge as sad_sale_proceeds, " +
			//商品担当者名
			"sdl.sales_goods_tantou_name as sales_goods_tantou_name, " +
			//スタッフ売上スタッフ名
			"hup.ha_user_name as ha_user_name, " +
			//スタッフ売上スタッフ性別
			"hup.ha_user_sex as ha_user_sex, " +
			//スタッフ売上スタッフ職種
			"ur.user_role_name as user_role_name, " +
			//スタッフ売上スタッフID
			"stf.ha_user_id as ha_user_id, " +
			//スタッフ売上端末ID
			"stf.term_id as term_id, " +
			//スタッフ売上NO
			"stf.sales_staff_no as sales_staff_no, " +
			//スタッフ売上配分率
			"stf.allotment_rate as allotment_rate, " +
			//スタッフ売上施術時間
			"stf.working_mins as working_mins, " +
			//スタッフ売上売上金額
			"stf.sale_proceeds as sale_proceeds, " +
			//登録区分
			"stf.regist_kbn as regist_kbn, " +
			//販売済コースチケット店舗コード
			"stf.sct_office_cd as sct_office_cd, " +
			//販売済コースチケット端末ID
			"stf.sct_term_id as sct_term_id, " +
			//作業ポイント
			"coalesce(stf.work_point, 0.0) as work_point, " +
			//分配済みフラグ
			"case when stf.allotment_flg is null then false else stf.allotment_flg end as allotment_flg, " +
			//スタッフ並び順
			"udo.dsp_order as dsp_order, " +
			//予約開始時間
			"res.reservation_start_time as reservation_start_time, " +
			//予約終了時間
			"res.reservation_end_time as reservation_end_time " +

        "from sal_1day_temp sal " +

		"inner join sad_1day_temp sdl on " +
			"(sal.company_cd = sdl.company_cd and sal.office_cd = sdl.office_cd and " +
			"sal.sal_term_id = sdl.sad_term_id and sal.sales_no = sdl.sales_no) " +

		"left outer join reservation res on " +
			"(sal.company_cd = res.company_cd and sal.office_cd = res.sal_office_cd and " +
			"sal.sal_term_id = res.sal_term_id and sal.sales_no = res.sales_no) " +

		"left outer join goods_of_period gop on " +
			"(sdl.company_cd = gop.company_cd and sdl.sad_goods_id = gop.gds_goods_id and " +
			"to_char(gop.op_start_date, 'yyyymmdd') <= to_char(sdl.upd_date, 'yyyymmdd') and to_char(gop.op_end_date, 'yyyymmdd') > to_char(sdl.upd_date, 'yyyymmdd')) " +

		"inner join sas_1day_temp stf on " +
			"(sdl.company_cd = stf.company_cd and sdl.office_cd = stf.office_cd and " +
			"sdl.sad_term_id = stf.term_id and sdl.sales_no = stf.sales_no and sdl.sales_details_no = stf.sales_details_no) " +

		"left outer join hansoku_user_of_period hup on " +
			"(stf.company_cd = hup.company_cd and stf.ha_user_id = hup.ha_user_id and " +
			"to_char(hup.op_start_date, 'yyyymmdd') <= to_char(stf.upd_date, 'yyyymmdd') and to_char(hup.op_end_date, 'yyyymmdd') > to_char(stf.upd_date, 'yyyymmdd')) " +

		"left outer join user_role ur on " +
			"(ur.company_cd = hup.company_cd and ur.user_role_cd = hup.user_role_cd) " +

		"left outer join ha_user_dsp_order udo on " +
			"(sdl.company_cd = udo.company_cd and sdl.office_cd = udo.office_cd and stf.ha_user_id = udo.ha_user_id) " +

		"where sal.company_cd = /*companyCd*/ " +
		"and sal.office_cd = /*officeCd*/ " +
		"and sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
		"and sal.sal_company_sales_flag = false " +
		"and (sal.ec_site_flg is null or sal.ec_site_flg = false) " +

		"union " +

		//販売済みコースチケットとスタッフ売上の紐付け
		"select DISTINCT " +
			//売上の項目
			"sal.company_cd, sal.office_cd, " +
			"sal.sales_no as sal_sales_no, sal.sal_open_date as sal_open_date, sal.sal_term_id, sal.sal_kya_name, " +

			//売上詳細の項目
			"0 as sad_sales_details_no, " +

			//販売済みコースチケットの項目
			"sct.sales_course_tickets_no as sct_sales_course_tickets_no, " +

			"sct.sales_round_no as sct_sales_round_no, " +

			//売上明細の商品ID
			"sct.goods_id as sad_goods_id, " +
			//売上明細の商品名
			"sales_course_tickets.goods_name || ' ' || sct.sales_round_no || '. ' || coalesce(sct.ctd_name, '') as sad_goods_name, " +
			//売上明細の施術時間
			"sct.working_mins as sad_working_mins, " +
			//売上明細の売上金額
			"sct.sale_proceeds as sad_sale_proceeds, " +
			//商品担当者名
			"sal.sal_ha_user_name as sales_goods_tantou_name, " +
			//スタッフ売上スタッフ名
			"chup.ha_user_name as ha_user_name, " +
			//スタッフ売上スタッフ性別
			"chup.ha_user_sex as ha_user_sex, " +
			//スタッフ売上スタッフ職種
			"cur.user_role_name as user_role_name, " +
			//スタッフ売上スタッフID
			"cstf.ha_user_id as ha_user_id, " +
			//スタッフ売上端末ID
			"cstf.term_id as term_id, " +
			//スタッフ売上NO
			"cstf.sales_staff_no as sales_staff_no, " +
			//スタッフ売上配分率
			"cstf.allotment_rate as allotment_rate, " +
			//スタッフ売上施術時間
			"cstf.working_mins as working_mins, " +
			//スタッフ売上売上金額
			"cstf.sale_proceeds as sale_proceeds, " +
			//登録区分
			"cstf.regist_kbn as regist_kbn, " +
			//販売済コースチケット店舗コード
			"cstf.sct_office_cd as sct_office_cd, " +
			//販売済コースチケット端末ID
			"cstf.sct_term_id as sct_term_id, " +
			//作業ポイント
			"coalesce(cstf.work_point, 0.0) as work_point, " +
			//分配済みフラグ
			"case when cstf.allotment_flg is null then false else cstf.allotment_flg end as allotment_flg, " +
			//スタッフ並び順
			"cudo.dsp_order as dsp_order, " +
			//予約開始時間
			"res.reservation_start_time as reservation_start_time, " +
			//予約終了時間
			"res.reservation_end_time as reservation_end_time " +

        // 会計情報
        "from " +
        "(select * from sal_1day_temp where sal_returned_resheet_no = 0) sal " +

        "inner join sas_1day_temp cstf on " +
	        "(sal.company_cd = cstf.company_cd and " +
	        "sal.office_cd = cstf.office_cd and " +
	        "sal.sal_term_id = cstf.term_id and " +
	        "sal.sales_no = cstf.sales_no and " +
	        "cstf.sales_course_tickets_no IS NOT NULL and " +
	        "cstf.sales_round_no IS NOT NULL) " +

		"inner join sales_course_tickets_details sct on " +
	       "(cstf.company_cd = sct.company_cd and " +
	       "cstf.sct_office_cd = sct.office_cd and " +
	       "cstf.sct_term_id = sct.term_id and " +
	       "cstf.sales_course_tickets_no = sct.sales_course_tickets_no and " +
	       "cstf.sales_round_no = sct.sales_round_no) " +

		"left outer join reservation res on " +
	       "(sal.company_cd = res.company_cd and " +
	       "sal.office_cd = res.sal_office_cd and " +
	       "sal.sal_term_id = res.sal_term_id and " +
	       "sal.sales_no = res.sales_no) " +

	    "inner join sales_course_tickets on " +
	       "(sales_course_tickets.company_cd = sct.company_cd and " +
	       "sales_course_tickets.office_cd = sct.office_cd and " +
	       "sales_course_tickets.term_id = sct.term_id and " +
	       "sales_course_tickets.sales_course_tickets_no = sct.sales_course_tickets_no) " +

	    "left outer join goods_of_period cgop on " +
	       "(sct.company_cd = cgop.company_cd and " +
	       "sct.goods_id = cgop.gds_goods_id and " +
	       "to_char(cgop.op_start_date, 'yyyymmdd') <= to_char(sct.upd_date, 'yyyymmdd') and " +
	       "to_char(cgop.op_end_date, 'yyyymmdd') > to_char(sct.upd_date, 'yyyymmdd')) " +

		"left outer join hansoku_user_of_period chup on " +
	       "(cstf.company_cd = chup.company_cd and " +
	       "cstf.ha_user_id = chup.ha_user_id and " +
	       "to_char(chup.op_start_date, 'yyyymmdd') <= to_char(cstf.upd_date, 'yyyymmdd') and " +
	       "to_char(chup.op_end_date, 'yyyymmdd') > to_char(cstf.upd_date, 'yyyymmdd')) " +

	    "left outer join user_role cur on " +
			"(cur.company_cd = chup.company_cd and " +
			"cur.user_role_cd = chup.user_role_cd) " +

	    "left outer join ha_user_dsp_order cudo on " +
	       "(sct.company_cd = cudo.company_cd and " +
	       "sct.office_cd = cudo.office_cd and cstf.ha_user_id = cudo.ha_user_id) " +

        "where " +
        "sal.company_cd = /*companyCd*/ " +
        "and sal.office_cd = /*officeCd*/ " +
        "and sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
        "and sal.sal_company_sales_flag = false " +

        "union " +

        //(返品)販売済みコースチケットとスタッフ売上の紐付け
        "select " +

          //売上の項目
          "sal.company_cd, sal.office_cd,  " +
          "sal.sales_no as sal_sales_no, sal.sal_open_date as sal_open_date, sal.sal_term_id, sal.sal_kya_name,  " +

          //売上詳細の項目
          "sales_course_tickets.sales_details_no as sad_sales_details_no,  " +

          //販売済みコースチケットの項目
          "sct.sales_course_tickets_no as sct_sales_course_tickets_no,  " +

          "sct.sales_round_no as sct_sales_round_no,  " +

          //売上明細の商品ID
          "sct.goods_id as sad_goods_id,  " +
          //売上明細の商品名
          "sales_course_tickets.goods_name || ' ' || sct.sales_round_no || '. ' || coalesce(sct.ctd_name, '') as sad_goods_name,  " +
          //売上明細の施術時間
          "sct.working_mins as sad_working_mins,  " +
          //売上明細の売上金額
          "(sct.sale_proceeds *-1) as sad_sale_proceeds,  " +
          //商品担当者名
          "null as sales_goods_tantou_name,  " +
          //スタッフ売上スタッフ名
          "chup.ha_user_name as ha_user_name,  " +
          //スタッフ売上スタッフ性別
          "chup.ha_user_sex as ha_user_sex,  " +
          //スタッフ売上スタッフ職種
          "cur.user_role_name as user_role_name,  " +
          //スタッフ売上スタッフID
          "cstf.ha_user_id as ha_user_id,  " +
          //スタッフ売上端末ID
          "cstf.term_id as term_id,  " +
          //スタッフ売上NO
          "cstf.sales_staff_no as sales_staff_no,  " +
          //スタッフ売上配分率
          "cstf.allotment_rate as allotment_rate,  " +
          //スタッフ売上施術時間
          "cstf.working_mins as working_mins,  " +
          //スタッフ売上売上金額
          "cstf.sale_proceeds as sale_proceeds,  " +
          //登録区分
          "cstf.regist_kbn as regist_kbn,  " +
          //販売済コースチケット店舗コード
          "cstf.sct_office_cd as sct_office_cd, " +
          //販売済コースチケット端末ID
          "cstf.sct_term_id as sct_term_id, " +
          //作業ポイント
          "0.0 as work_point,  " +
          //分配済みフラグ
          "case when cstf.allotment_flg is null then false else cstf.allotment_flg end as allotment_flg,  " +
          //スタッフ並び順
          "cudo.dsp_order as dsp_order,  " +
          //予約開始時間
          "res.reservation_start_time as reservation_start_time,  " +
          //予約終了時間
          "res.reservation_end_time as reservation_end_time " +
        "from " +
            // 返品した会計情報
            "(select * from sal_1day_temp where sal_returned_resheet_no <> 0) sal " +

        "inner join sas_1day_temp cstf on " +
            "(sal.company_cd = cstf.company_cd and " +
            "sal.office_cd = cstf.office_cd and " +
            "sal.sal_term_id = cstf.term_id and " +
            "sal.sales_no = cstf.sales_no and " +
            "cstf.sales_course_tickets_no IS NOT NULL and " +
            "cstf.sales_round_no IS NOT NULL) " +

        "inner join sales_course_tickets_details sct on " +
           "(cstf.company_cd = sct.company_cd and " +
           "cstf.sct_office_cd = sct.office_cd and " +
           "cstf.sct_term_id = sct.term_id and " +
           "cstf.sales_course_tickets_no = sct.sales_course_tickets_no and " +
           "cstf.sales_round_no = sct.sales_round_no) " +

        "left outer join reservation res on " +
           "(sal.company_cd = res.company_cd and sal.office_cd = res.sal_office_cd and " +
           "sal.sal_term_id = res.sal_term_id and sal.sales_no = res.sales_no) " +

        "inner join sales_course_tickets on " +
           "(sales_course_tickets.company_cd = sct.company_cd and sales_course_tickets.office_cd = sct.office_cd and " +
           "sales_course_tickets.term_id = sct.term_id and sales_course_tickets.sales_course_tickets_no = sct.sales_course_tickets_no) " +

        "left outer join goods_of_period cgop on " +
           "(sct.company_cd = cgop.company_cd and sct.goods_id = cgop.gds_goods_id and " +
           "to_char(cgop.op_start_date, 'yyyymmdd') <= to_char(sct.upd_date, 'yyyymmdd') and to_char(cgop.op_end_date, 'yyyymmdd') > to_char(sct.upd_date, 'yyyymmdd')) " +

        "left outer join hansoku_user_of_period chup on " +
           "(cstf.company_cd = chup.company_cd and cstf.ha_user_id = chup.ha_user_id and " +
           "to_char(chup.op_start_date, 'yyyymmdd') <= to_char(cstf.upd_date, 'yyyymmdd') and to_char(chup.op_end_date, 'yyyymmdd') > to_char(cstf.upd_date, 'yyyymmdd')) " +

        "left outer join user_role cur on (cur.company_cd = chup.company_cd and cur.user_role_cd = chup.user_role_cd) " +

        "left outer join ha_user_dsp_order cudo on " +
           "(sct.company_cd = cudo.company_cd and sct.office_cd = cudo.office_cd and cstf.ha_user_id = cudo.ha_user_id) " +

        "where sal.company_cd = /*companyCd*/ " +
        "and sal.office_cd = /*officeCd*/ " +
        "and sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
        "and sal.sal_company_sales_flag = false " +
        "and (sal.ec_site_flg is null or sal.ec_site_flg = false) ";




	/**
	 * 上記SELECT_DIVISIONに検索条件を追加
	 */
	public static final String SELECT_DIVISION_CONDITION =
        "(" + SELECT_DIVISION + ") as staff " +
        "where " +
        "( " +
        //未分配
        "/*IF allotmentFlg == false*/" +
        "(staff.allotment_flg = false) " +
        "/*END*/" +
        //分配済み
        "/*IF allotmentFlg == true*/" +
        "(staff.allotment_flg = true) " +
        "/*END*/" +

        "/*IF savedSalesNoList != null*/or staff.sal_sales_no in /*savedSalesNoList*/(1)/*END*/" +
        ") " +


        //ページ遷移用（未分配）
        "/*IF allotmentFlg == false*/" +
        "and (staff.sal_sales_no, staff.sal_term_id) in ( " +
        "select sales_no, sal_term_id from sal_1day_temp sal " +
        "where " +
        //売上明細、販売済みコースチケット明細のどちらかがある売上が対象
        "(exists (select 1 from sad_1day_temp sad where sal.company_cd = sad.company_cd and sal.office_cd = sad.office_cd and sal.sal_term_id = sad.sad_term_id and sal.sales_no = sad.sales_no ) " +
        "or " +
        //販売済みコースチケット（利用済み）がある売上が
//      "exists (select 1 from sales_course_tickets_details sctd where sal.company_cd = sctd.company_cd and sal.office_cd = sctd.used_office_cd and sal.sal_term_id = sctd.used_term_id and sal.sales_no = sctd.used_sales_no and used_kbn = '1')) " +
        "exists (select 1 from sas_1day_temp cstf inner join sales_course_tickets_details sct on (sal.company_cd = sct.company_cd and cstf.sales_course_tickets_no = sct.sales_course_tickets_no and cstf.sales_round_no = sct.sales_round_no and cstf.goods_id = sct.goods_id) where sal.company_cd = cstf.company_cd and sal.office_cd = cstf.office_cd and sal.sal_term_id = cstf.term_id and sal.sales_no = cstf.sales_no and cstf.sales_course_tickets_no IS NOT NULL and cstf.sales_round_no IS NOT NULL)) " +
        //分配済み（savedSalesNoList以外）が存在しない売上
        "and (not exists " +
        "(select 1 from sas_1day_temp ssf " +
        "where sal.company_cd = ssf.company_cd " +
        "and sal.office_cd = ssf.office_cd " +
        "and sal.sal_term_id = ssf.term_id " +
        "and sal.sales_no = ssf.sales_no " +
        "and ssf.allotment_flg = true) /*IF savedSalesNoList != null*/or sal.sales_no in /*savedSalesNoList*/(1)/*END*/) " +
        "and sal.company_cd = /*companyCd*/ " +
        "and sal.office_cd = /*officeCd*/ " +
        "and sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
        "and sal.sal_company_sales_flag = false " +	//社販省く

        //検索条件（担当者）
        "/*IF haUserId != null*/" +
        "and exists (select 1 from sas_1day_temp ssf where " +
        "sal.company_cd = ssf.company_cd " +
        "and sal.office_cd = ssf.office_cd " +
        "and sal.sal_term_id = ssf.term_id " +
        "and sal.sales_no = ssf.sales_no " +
        "and ssf.ha_user_id = /*haUserId*/) " +
        "/*END*/" +

        //検索条件（売上営業日）
        "/*IF openDate != null*/and sal.sal_open_date = /*openDate*/::DATE /*END*/" +

        "/*IF dispCntFrom != null*/" +
        "order by sal.sal_open_date desc, sal.sales_no desc " +
		"offset /*dispCntFrom*/0 limit /*dispCnt*/10 " +
		"/*END*/" +
        ") " +
        "/*END*/" +
        //ページ遷移用（未分配）ここまで

        //ページ遷移用（分配済み）
        "/*IF allotmentFlg == true*/" +
        "and (staff.sal_sales_no, staff.sal_term_id) in ( " +
        "select sales_no, sal_term_id from sal_1day_temp sal " +
        "where " +
        //売上明細、販売済みコースチケット明細のどちらかがある売上が対象
        "(exists (select 1 from sad_1day_temp sad where sal.company_cd = sad.company_cd and sal.office_cd = sad.office_cd and sal.sal_term_id = sad.sad_term_id and sal.sales_no = sad.sales_no ) " +
        "or " +
//        "exists (select 1 from sales_course_tickets_details sctd where sal.company_cd = sctd.company_cd and sal.office_cd = sctd.used_office_cd and sal.sal_term_id = sctd.used_term_id and sal.sales_no = sctd.used_sales_no and used_kbn = '1')) " +
        "exists (select 1 from sas_1day_temp cstf inner join sales_course_tickets_details sct on (sal.company_cd = sct.company_cd and cstf.sales_course_tickets_no = sct.sales_course_tickets_no and cstf.sales_round_no = sct.sales_round_no and cstf.goods_id = sct.goods_id) where sal.company_cd = cstf.company_cd and sal.office_cd = cstf.office_cd and sal.sal_term_id = cstf.term_id and sal.sales_no = cstf.sales_no and cstf.sales_course_tickets_no IS NOT NULL and cstf.sales_round_no IS NOT NULL)) " +
        //分配済みが存在する売上
        "and exists " +
        "(select 1 from sas_1day_temp ssf " +
        "where sal.company_cd = ssf.company_cd " +
        "and sal.office_cd = ssf.office_cd " +
        "and sal.sal_term_id = ssf.term_id " +
        "and sal.sales_no = ssf.sales_no " +
        "and ssf.allotment_flg = true) " +
        "and sal.company_cd = /*companyCd*/ " +
        "and sal.office_cd = /*officeCd*/ " +
        "and sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
        "and sal.sal_company_sales_flag = false " +	//社販省く

        //検索条件（担当者）
        "/*IF haUserId != null*/" +
        "and exists (select 1 from sas_1day_temp ssf where " +
        "sal.company_cd = ssf.company_cd " +
        "and sal.office_cd = ssf.office_cd " +
        "and sal.sal_term_id = ssf.term_id " +
        "and sal.sales_no = ssf.sales_no " +
        "and ssf.ha_user_id = /*haUserId*/) " +
        "/*END*/" +

        //検索条件（売上営業日）
        "/*IF openDate != null*/and sal.sal_open_date = /*openDate*/::DATE /*END*/" +

        "/*IF dispCntFrom != null*/" +
        "order by sal.sal_open_date desc, sal.sales_no desc " +
		"offset /*dispCntFrom*/0 limit /*dispCnt*/10 " +
		"/*END*/" +
        ") " +
        "/*END*/";
        //ページ遷移用（分配済み）ここまで

	/**
	 * 分配リストの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param openDate yyyy/mm/dd形式
	 * @param allotmentFlg 分配済みフラグ
	 * @param savedSalesNoList 未分配時、分配済みでも出力する売上No
	 * @return
	 */
	@Sql(
		"select staff.* from " + SELECT_DIVISION_CONDITION +

        "order by sal_sales_no desc, sal_open_date desc, sad_sales_details_no, sct_sales_course_tickets_no, sct_sales_round_no, dsp_order, ha_user_id "

		)
	@Arguments({ "companyCd", "officeCd", "haUserId", "openDate", "allotmentFlg", "savedSalesNoList", "dispCntFrom","dispCnt" })
	public List<SalesStaffDto> selectDivision(Integer companyCd, Integer officeCd, String haUserId, Timestamp openDate, boolean allotmentFlg, List<Integer> savedSalesNoList, int dispCntFrom, int dispCnt) ;


	/**
	 * 分配リストの件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param openDate yyyy/mm/dd形式
	 * @param allotmentFlg 分配済みフラグ
	 * @param savedSalesNoList 未分配時、分配済みでも出力する売上No
	 * @return
	 */
	@Sql(

		"select count(1) from (" +
		"select count(1) from " + SELECT_DIVISION_CONDITION +

        "group by staff.sal_sales_no) as t1 "

		)
	@Arguments({ "companyCd", "officeCd", "haUserId", "openDate", "allotmentFlg", "savedSalesNoList" })
	public int selectDivisionCount(Integer companyCd, Integer officeCd, String haUserId, Timestamp openDate, boolean allotmentFlg, List<Integer> savedSalesNoList) ;


	/**
	 * 引数のスタッフ売上No以外のレコード削除
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param salesNo
	 * @param keySql
	 * @return
	 */
	@Sql(

		"delete from sales_staff where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ " +
		"and term_id = /*termId*/ and sales_no = /*salesNo*/ " +
		"and not (/*$keySql*/)"

		)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "keySql" })
	public int deleteByNotInSalesStaffNoList(Integer companyCd, Integer officeCd, String termId, Integer salesNo, String keySql) ;

	/**
	 * スタッフのスコア取得（日）
	 *
	 * @param companyCd
	 * @param userId
	 * @param date
	 * @return
	 */
	@Sql(
		"SELECT " +
			"SUM(ss.work_point) AS total " +
		"FROM sales_staff ss " +
		"LEFT JOIN sales s " +
			"ON s.company_cd = ss.company_cd " +
			"AND s.office_cd = ss.office_cd " +
			"AND s.sal_term_id = ss.term_id " +
			"AND s.sales_no = ss.sales_no " +
		"WHERE " +
			"ss.company_cd = /*companyCd*/ " +
			"and ss.ha_user_id = /*userId*/ " +
			"and to_char(s.sal_open_date,'yyyymmdd') = /*date*/ "
		)
	@Arguments({ "companyCd", "userId", "date" })
	public float getWorkPointTotalDaily(Integer companyCd, String userId, String date) ;

	/**
	 * スタッフのスコア取得（月）
	 *
	 * @param companyCd
	 * @param userId
	 * @param startTs
	 * @param endTs
	 * @return
	 */
	@Sql(
		"SELECT " +
			"SUM(ss.work_point) AS total " +
		"FROM sales_staff ss " +
		"LEFT JOIN sales s " +
			"ON s.company_cd = ss.company_cd " +
			"AND s.office_cd = ss.office_cd " +
			"AND s.sal_term_id = ss.term_id " +
			"AND s.sales_no = ss.sales_no " +
		"WHERE " +
			"ss.company_cd = /*companyCd*/ " +
			"and ss.office_cd = /*officeCd*/ " +
			"and ss.ha_user_id = /*userId*/ " +
			"and s.sal_open_date >= /*startTs*/ " +
			"and s.sal_open_date <= /*endTs*/ "
		)
	@Arguments({ "companyCd", "officeCd", "userId", "startTs", "endTs" })
	public float getWorkPointTotalMonthly(Integer companyCd, Integer officeCd, String userId, String startTs, String endTs) ;

	/**
	 * スタッフ売上Noシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('sales_staff_sales_staff_no_seq') AS SEQ")
	public Integer getCurrvalSalesStaffNoSeq();
	
	/**
	 * スタッフ売上Noシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('sales_staff_sales_staff_no_seq') AS SEQ")
	public Integer getNextvalSalesStaffNoSeq();

	/**
	 * 売上消費税移行対象データ取得
	 */
	@Sql(
		"select " +
		" a.company_cd, " +
		" a.office_cd, " +
		" a.term_id, " +
		" a.sales_staff_no, " +
		" a.regist_kbn, " +
		" a.sales_no, " +
		" a.sale_proceeds, " +
		" a.use_kbn " +
		"from sales_staff a " +
		"/*IF startOpenDate != null || endOpenDate != null*/" +
		"INNER JOIN sales s " +
		"ON a.company_cd = s.company_cd " +
		"AND a.office_cd = s.office_cd " +
		"AND a.term_id = s.sal_term_id " +
		"AND a.sales_no = s.sales_no " +
		"/*END*/" +
		"where not exists ( " +
		" select 1 from sales_staff_tax b " +
		" where a.company_cd = b.company_cd " +
		" and a.office_cd = b.office_cd " +
		" and a.term_id = b.term_id " +
		" and a.sales_staff_no = b.sales_staff_no " +
		" and a.regist_kbn = b.regist_kbn " +
		") " +
		" and a.company_cd = /*companyCd*/ " +
		"/*IF officeCd != null*/ AND a.office_cd = /*officeCd*/ /*END*/" +
		"/*IF startOpenDate != null*/ AND s.sal_open_date >= /*startOpenDate*/ /*END*/" +
		"/*IF endOpenDate != null*/ AND s.sal_open_date <= /*endOpenDate*/ /*END*/" +
		" order by a.company_cd, a.office_cd, a.term_id, a.sales_staff_no, a.regist_kbn "
	)
	@Arguments( { "companyCd", "officeCd", "startOpenDate", "endOpenDate" })
	public List<SalesStaffDto> selectListForSalesTaxMigration(Integer companyCd, Integer officeCd, Date startOpenDate, Date endOpenDate);

	/**
	 * 売上明細に紐づくスタッフ売上を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailNo
	 * @return
	 */
	@Sql(" SELECT " +
			"  * " +
			" FROM " +
			"  sales_staff " +
			" WHERE " +
			"  company_cd = /*companyCd*/ " +
			" AND office_cd = /*officeCd*/ " +
			" AND term_id = /*termId*/ " +
			" AND sales_no = /*salesNo*/ " +
			" AND sales_details_no = /*salesDetailNo*/ ")
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailNo" })
	public List<SalesStaffDto> selectListBySalesDetailNo(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailNo);

	/**
	 * スタッフ・顧客・商品別売上一覧を取得する
	 * @param companyCd		会社ｺｰﾄﾞ
	 * @param outputMonth	出力対象月
	 * @return
	 */
	@Sql(
		"SELECT " +
			"ss.company_cd " +
			",ss.office_cd " +
			",o.of_name AS ofName " +
			",ss.ha_user_id " +
			",hu.ha_user_name AS haUserName " +
			",to_char(s.sal_open_date, 'yyyy/mm/dd') AS salOpenDate " +
			",k.kya_public_kaiin_no AS kyaPublicKaiinNo" +
			",k.kya_name AS kyaName " +
			",ss.goods_id " +
			",g.gds_public_goods_cd AS gdsPublicGoodsCd " +
			",g.gds_goods_name AS gdsGoodsName" +
			",SUM(ss.sale_proceeds - ss.sale_proceeds_charge) :: text AS saleProceeds " +
			",SUM(ss.sale_proceeds_cash + ss.sale_proceeds_credit + ss.sale_proceeds_ticket) :: text AS saleProceedsPayment " +
			",SUM(ss.sale_proceeds_receivable) :: text AS saleProceedsReceivable " +
			",ss.allotment_rate :: text AS allotmentRate " +
		"FROM sales s " +

		"LEFT JOIN kokyaku k " +
		"ON s.company_cd = k.company_cd " +
		"AND s.sal_kaiin_no = k.kya_kaiin_no " +

		"INNER JOIN sales_staff ss " +
		"ON s.company_cd = ss.company_cd " +
		"AND s.office_cd = ss.office_cd " +
		"AND s.sal_term_id = ss.term_id " +
		"AND s.sales_no = ss.sales_no " +
		"AND ss.sales_details_no IS NOT NULL " +

		"INNER JOIN office o " +
		"ON s.company_cd = o.company_cd " +
		"AND s.office_cd = o.office_cd " +

		"LEFT JOIN hansoku_user hu " +
		"ON ss.company_cd = hu.company_cd " +
		"AND ss.ha_user_id = hu.ha_user_id " +

		"LEFT JOIN goods g " +
		"ON ss.company_cd = g.company_cd " +
		"AND ss.goods_id = g.gds_goods_id " +

		"WHERE s.company_cd = /*companyCd*/ " +
		"AND TO_CHAR(s.sal_open_date, 'YYYYMM') = /*outputMonth*/ " +
		"AND EXISTS ( " +
			"SELECT 1 " +
			"FROM tenpo_group_mapping tgm " +
			"WHERE tgm.company_cd = ss.company_cd " +
			"AND tgm.office_cd = ss.office_cd " +
			"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
		") " +

		"GROUP BY ss.company_cd, ss.office_cd, o.of_name, ss.ha_user_id, hu.ha_user_name, s.sal_open_date, k.kya_public_kaiin_no, k.kya_name, ss.goods_id, g.gds_public_goods_cd, g.gds_goods_name, ss.allotment_rate " +
		"ORDER BY ss.company_cd, ss.office_cd, ss.ha_user_id, ss.goods_id, s.sal_open_date "
	)
	@Arguments({ "companyCd", "tenpoGroupNo", "outputMonth" })
	public List<Map<String, String>> selectStaffKokyakuGoodsCsv(Integer companyCd, Integer tenpoGroupNo, String outputMonth);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ生成
	 *
	 * @return
	 */
	@Sql(
		"CREATE TEMPORARY TABLE data_archive_sales_staff AS " +
			"SELECT company_cd, office_cd, term_id, sales_staff_no " +
			"FROM sales_staff " +
			"JOIN data_archive_sales USING(company_cd, office_cd, term_id, sales_no) "
	)
	@Arguments({})
	public void createDataArchiveTemp();

	/**
	 * POS側データ削除（アーカイブ）自動化対象インデックス生成
	 *
	 * @return
	 */
	@Sql(
		"CREATE INDEX idx_data_archive_sales_staff ON data_archive_sales_staff(" +
			"company_cd, office_cd, term_id, sales_staff_no)"
	)
	@Arguments({})
	public void createDataArchiveIndex();

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_staff tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_sales tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.term_id = tb2.term_id " +
			"AND tb1.sales_no = tb2.sales_no " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();

	/**
	 * 期間売上テンポラリ作成 (sas_1day_temp) ... 1日分
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sas_1day_temp AS " +
			"SELECT " +
				"sas.* " +
			"FROM " +
				"sal_1day_temp sal, " +
				"sales_staff sas " +
			"WHERE " +
				"sas.company_cd = /*companyCd*/ " +
				"AND sas.office_cd = /*officeCd*/ " +
				"AND sas.company_cd = sal.company_cd " +
				"AND sas.office_cd = sal.office_cd " +
				"AND sas.term_id = sal.sal_term_id " +
				"AND sas.sales_no = sal.sales_no ")
	@Arguments({ "companyCd", "officeCd", "openDate" })
	public void create1DayTemp(Integer companyCd, Integer officeCd, Timestamp openDate);

	/**
	 * 期間売上テンポラリ削除 (sas_1day_temp) ... 1日分
	 *
	 */
	@Sql("DROP TABLE IF EXISTS sas_1day_temp ")
	public void delete1DayTemp();

	/**
	 * スタッフ毎の売上金額一覧を取得する
	 * @param companyCd		会社ｺｰﾄﾞ
	 * @param outputMonth	出力対象月
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     t3.of_name AS officename " +
		"     ,t0.ha_user_name AS hauserid " +
		"     ,COALESCE(t1.sale_proceeds, 0) AS proceeds " +
		" FROM " +
		"     ( " +
		"         SELECT " +
		"             DISTINCT tpm.office_cd " +
		"             ,huop1.* " +
		"         FROM " +
		"             hansoku_user_of_period huop1 " +
		"             INNER JOIN( " +
		"                     SELECT " +
		"                         company_cd " +
		"                         ,ha_user_id " +
		"                         ,MAX(op_start_date) AS op_start_date " +
		"                     FROM " +
		"                         hansoku_user_of_period " +
		"                     WHERE " +
		"                         ( " +
		"                             op_end_date >= /*fourMonthsAgoFirst*/ " +
		"                         AND op_end_date <= /*thisMonthEnd*/ " +
		"                         ) " +
		"                     OR  ( " +
		"                             op_start_date <= /*thisMonthEnd*/ " +
		"                         AND op_end_date > /*thisMonthEnd*/ " +
		"                         ) " +
		"                     GROUP BY " +
		"                         company_cd " +
		"                         ,ha_user_id " +
		"                 ) huop2 " +
		"             ON  huop1.company_cd = huop2.company_cd " +
		"             AND huop1.ha_user_id = huop2.ha_user_id " +
		"             AND huop1.op_start_date = huop2.op_start_date " +
		"             AND huop1.company_cd = /*companyCd*/ " +
		"             INNER JOIN tenpo_group_mapping tpm " +
		"             ON  tpm.company_cd = huop1.company_cd " +
		"             AND tpm.tenpo_group_no = huop1.tenpo_group_no " +
		"         ORDER BY " +
		"             huop1.company_cd " +
		"             ,huop1.ha_user_id " +
		"             ,huop1.op_start_date " +
		"     ) t0 " +
		"     LEFT JOIN( " +
		"             SELECT " +
		"                 sal.company_cd " +
		"                 ,sal.office_cd " +
		"                 ,ss.ha_user_id " +
		"                 ,COALESCE(SUM(ss.sale_proceeds), 0) AS sale_proceeds " +
		"             FROM " +
		"                 sales sal " +
		"                 INNER JOIN( " +
		"                         SELECT " +
		"                             sal1.sal_kaiin_no " +
		"                             ,MAX(sal1.sal_sales_date) prev_sales_date " +
		"                         FROM " +
		"                             sales sal1 " +
		"                             INNER JOIN( " +
		"                                     SELECT " +
		"                                         sal.sal_kaiin_no " +
		"                                         ,MAX(sal.sal_sales_date) AS latest_sales_date " +
		"                                         ,MAX(sal.sal_sales_date) + '-4 months' AS min_sales_date " +
		"                                         ,MAX(sal.sal_open_date) AS latest_open_date  " +
		"                                         ,MAX(sal.sal_open_date) + CAST('-4 months' AS INTERVAL) AS min_open_date  " +
		"                                     FROM " +
		"                                         sales sal " +
		"                                     WHERE " +
		"                                         to_char(sal.sal_open_date, 'yyyymm') = /*thisMonth*/ " +
		"                                     AND sal.sal_kaiin_no IS NOT NULL " +
		"                                     GROUP BY " +
		"                                         sal.sal_kaiin_no " +
		"                                 ) sal2 " +
		"                             ON  sal1.sal_kaiin_no = sal2.sal_kaiin_no " +
		"                             AND sal1.sal_sales_date < sal2.latest_sales_date " +
		"                             AND sal1.sal_sales_date >= sal2.min_sales_date " +
		"                             AND sal1.sal_open_date <= sal2.latest_open_date " +
		"                             AND sal1.sal_open_date >= sal2.min_open_date " +
		"                         WHERE " +
		"                             sal1.sal_returned_resheet_no = 0 " +
		"                         AND sal1.company_cd = /*companyCd*/ " +
		"                         AND NOT EXISTS( " +
		"                                 SELECT " +
		"                                     * " +
		"                                 FROM " +
		"                                     sales s2 " +
		"                                 WHERE " +
		"                                     sal1.company_cd = s2.company_cd " +
		"                                 AND sal1.office_cd = s2.sal_returned_office_cd " +
		"                                 AND sal1.sal_term_id = s2.sal_returned_term_id " +
		"                                 AND sal1.sales_no = s2.sal_returned_resheet_no " +
		"                                 AND sal1.sal_kaiin_no = s2.sal_kaiin_no " +
		"                                 AND s2.company_cd = /*companyCd*/ " +
		"                             ) " +
		"                         AND NOT EXISTS( " +
		"                                 SELECT " +
		"                                     * " +
		"                                 FROM " +
		"                                     sales s2 " +
		"                                 WHERE " +
		"                                     sal1.company_cd = s2.company_cd " +
		"                                 AND sal1.office_cd = s2.sal_returned_office_cd " +
		"                                 AND sal1.sal_term_id = s2.sal_returned_term_id " +
		"                                 AND sal1.sal_group_no = s2.sal_group_no " +
		"                                 AND sal1.sal_kaiin_no = s2.sal_kaiin_no " +
		"                                 AND sal1.sales_no != s2.sales_no " +
		"                                 AND s2.company_cd = /*companyCd*/ " +
		"                             ) " +
		"                         GROUP BY " +
		"                             sal1.sal_kaiin_no " +
		"                     ) sal_prev " +
		"                 ON  sal.sal_kaiin_no = sal_prev.sal_kaiin_no " +
		"                 AND sal.sal_sales_date = sal_prev.prev_sales_date " +
		"                 INNER JOIN sales_staff ss " +
		"                 ON  sal.company_cd = ss.company_cd " +
		"                 AND sal.office_cd = ss.office_cd " +
		"                 AND sal.sal_term_id = ss.term_id " +
		"                 AND sal.sales_no = ss.sales_no " +
		"             GROUP BY " +
		"                 sal.company_cd " +
		"                 ,sal.office_cd " +
		"                 ,ss.ha_user_id " +
		"         ) t1 " +
		"     ON  t0.company_cd = t1.company_cd " +
		"     AND t0.ha_user_id = t1.ha_user_id " +
		"     AND t0.office_cd = t1.office_cd " +
		"     LEFT JOIN office t3 " +
		"     ON  t0.company_cd = t3.company_cd " +
		"     AND t0.office_cd = t3.office_cd " +
		"     LEFT JOIN ha_user_dsp_order t4 " +
		"     ON  t1.company_cd = t4.company_cd " +
		"     AND t1.office_cd = t4.office_cd " +
		"     AND t1.ha_user_id = t4.ha_user_id " +
		" ORDER BY " +
		"     t0.company_cd " +
		"     ,t0.office_cd " +
		"     ,t4.dsp_order "
	)
	@Arguments({ "companyCd", "thisMonth", "thisMonthEnd", "fourMonthsAgoFirst" })
	public List<Map<String, String>> selectStaffSales(int companyCd, String thisMonth, String thisMonthEnd, String fourMonthsAgoFirst);

	/**
	 * コースチケット番号に紐づくスタッフ売上を削除する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesCourseTicketsNo
	 * @param salesRoundNo
	 * @return
	 */
	@Sql(" UPDATE " +
			"  sales_staff " +
			" SET " +
			"  delete_flg = true " +
			" WHERE " +
			" company_cd = /*companyCd*/ " +
			" AND office_cd = /*officeCd*/ " +
			" AND term_id = /*termId*/ " +
			" AND sales_no = /*salesNo*/ " +
			" AND sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
			" AND sales_round_no = /*salesRoundNo*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesCourseTicketsNo", "salesRoundNo" })
	public int updateDeleteFlgSalesCourseTicketsNo(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesCourseTicketsNo, Integer salesRoundNo);
	
	/**
	 * 月間チケット枚数連動のスタッフ売上を削除
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param smmfgNo
	 * @param smmfpNo
	 * @param smmftNo
	 * @param registKbn
	 * @return
	 */
	@Sql(" UPDATE " +
			"  sales_staff " +
			" SET " +
			"  delete_flg = true " +
			" WHERE " +
			" company_cd = /*companyCd*/ " +
			" AND smmft_office_cd = /*smmftOfficeCd*/ " +
			" AND smmft_term_id = /*smmftTermId*/ " +
			" AND sales_no = /*salesNo*/ " +
			" AND smmfg_no = /*smmfgNo*/ " +
			" AND smmfp_no = /*smmfpNo*/ " +
			" AND smmft_no = /*smmftNo*/ " +
			" AND smmft_regist_kbn = /*smmftRegistKbn*/ "
			)
	@Arguments({ "companyCd", "smmftOfficeCd", "smmftTermId", "salesNo", "smmfgNo", "smmfpNo", "smmftNo", "smmftRegistKbn" })
	public int updateDeleteFlgSmmfgNo(Integer companyCd, Integer smmftOfficeCd, String smmftTermId, Integer salesNo, Integer smmfgNo, Integer smmfpNo, Integer smmftNo, String smmftRegistKbn);
	
	/**
	 * 月額券を解約する際の販売員の集計。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @param registKbn
	 * @return
	 */
	@Sql( "SELECT " + 
			   		"COUNT(1) " +
			   "FROM " +
			   		"sales_staff " + 
			   	"WHERE company_cd = /*companyCd*/ " +
			   		"AND office_cd = /*OfficeCd*/ " +
			   		"AND term_id =/*termId*/ " +
			   		"AND sales_no =/*salesNo*/ " +
			   		"AND sales_details_no =/*salesDetailsNo*/ " +
			   		"AND regist_kbn =/*registKbn*/ "
			)
	@Arguments({ "companyCd", "OfficeCd", "termId", "salesNo", "salesDetailsNo", "registKbn"})
	public int countSalesStaffSmmfp(Integer companyCd, Integer OfficeCd, String termId, Integer salesNo, Integer salesDetailsNo, String registKbn);
	
	/**
	 * 月会費の解約時にのスタッフ売上を取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @param registKbn
	 * @return
	 */
	@Sql( "SELECT  " +
				"* FROM " +
					"sales_staff " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " +
					"AND sales_details_no =/*salesDetailsNo*/ "  +
					"AND regist_kbn =/*registKbn*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo", "registKbn"})
	public List<SalesStaffDto> selectSalesStaffSmmfp(Integer companyCd, Integer OfficeCd, String termId, Integer salesNo, Integer salesDetailsNo, String registKbn);
}
