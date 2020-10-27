package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.SalesTrendTotalDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=SalesTrendTotalDto.class)
public interface SalesTrendTotalExpDao {


	public static final String SELECT_RANGE_SALES_TREND =
        "select " +
                "company_cd, " +
                "office_cd, " +
                "open_date as t_open_date, " +
                "CASE WHEN COALESCE(alls_sum_sal_head_count,0) != 0 THEN true ELSE false END AS sal_flg,  " +
                "coalesce(mens_sum_sal_head_count, 0) as mens_sum_sal_head_count, " +
                "coalesce(mens_sum_sal_total, 0) as mens_sum_sal_total, " +
                "coalesce(mens_sr_first_head_count, 0) as mens_sr_first_head_count, " +
                "coalesce(mens_sr_first_total, 0) as mens_sr_first_total, " +
                "coalesce(mens_sr_repeater_head_count, 0) as mens_sr_repeater_head_count, " +
                "coalesce(mens_sr_repeater_total, 0) as mens_sr_repeater_total, " +
                "coalesce(wemens_sum_sal_head_count, 0) as wemens_sum_sal_head_count, " +
                "coalesce(wemens_sum_sal_total, 0) as wemens_sum_sal_total, " +
                "coalesce(wemens_sr_first_head_count, 0) as wemens_sr_first_head_count, " +
                "coalesce(wemens_sr_first_total, 0) as wemens_sr_first_total, " +
                "coalesce(wemens_sr_repeater_head_count, 0) as wemens_sr_repeater_head_count, " +
                "coalesce(wemens_sr_repeater_total, 0) as wemens_sr_repeater_total, " +
                "coalesce(other_sum_sal_head_count, 0) as other_sum_sal_head_count, " +
                "coalesce(other_sum_sal_total, 0) as other_sum_sal_total, " +
                "coalesce(other_sr_first_head_count, 0) as other_sr_first_head_count, " +
                "coalesce(other_sr_first_total, 0) as other_sr_first_total, " +
                "coalesce(other_sr_repeater_head_count, 0) as other_sr_repeater_head_count, " +
                "coalesce(other_sr_repeater_total, 0) as other_sr_repeater_total, " +
                "coalesce(alls_sum_sal_head_count, 0) as alls_sum_sal_head_count, " +
                "coalesce(alls_sum_sal_total, 0) as alls_sum_sal_total, " +
                "coalesce(alls_sr_first_head_count, 0) as alls_sr_first_head_count, " +
                "coalesce(alls_sr_first_total, 0) as alls_sr_first_total, " +
                "coalesce(alls_sr_repeater_head_count, 0) as alls_sr_repeater_head_count, " +
                "coalesce(alls_sr_repeater_total, 0) as alls_sr_repeater_total, " +
                "case when coalesce(alls_head_cnt_per_seat_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(alls_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(coalesce(alls_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) end as alls_head_cnt_per_seat_cnt , " +
                "case when coalesce(alls_sal_total_per_head_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(alls_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(coalesce(alls_sal_total_per_head_cnt_den, 0) AS decimal), 1) end as alls_sal_total_per_head_cnt, " +
                "case when coalesce(alls_sad_amount_per_head_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(alls_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(coalesce(alls_sad_amount_per_head_cnt_den, 0) AS decimal), 1) end as alls_sad_amount_per_head_cnt, " +
                "case when coalesce(alls_sal_total_per_group_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(alls_sal_total_per_group_cnt_mol, 0) AS decimal) / CAST(coalesce(alls_sal_total_per_group_cnt_den, 0) AS decimal), 1) end as alls_sal_total_per_group_cnt, " +
                "case when coalesce(alls_sad_amount_per_group_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(alls_sad_amount_per_group_cnt_mol, 0) AS decimal) / CAST(coalesce(alls_sad_amount_per_group_cnt_den, 0) AS decimal), 1) end as alls_sad_amount_per_group_cnt, " +
                "case when coalesce(mens_head_cnt_per_seat_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(mens_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(coalesce(mens_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) end as mens_head_cnt_per_seat_cnt, " +
                "case when coalesce(mens_sal_total_per_head_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(mens_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(coalesce(mens_sal_total_per_head_cnt_den, 0) AS decimal), 1) end as mens_sal_total_per_head_cnt, " +
                "case when coalesce(mens_sad_amount_per_head_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(mens_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(coalesce(mens_sad_amount_per_head_cnt_den, 0) AS decimal), 1) end as mens_sad_amount_per_head_cnt, " +
                "case when coalesce(mens_sal_total_per_group_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(mens_sal_total_per_group_cnt_mol, 0) AS decimal) / CAST(coalesce(mens_sal_total_per_group_cnt_den, 0) AS decimal), 1) end as mens_sal_total_per_group_cnt, " +
                "case when coalesce(mens_sad_amount_per_group_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(mens_sad_amount_per_group_cnt_mol, 0) AS decimal) / CAST(coalesce(mens_sad_amount_per_group_cnt_den, 0) AS decimal), 1) end as mens_sad_amount_per_group_cnt, " +
                "case when coalesce(wemens_head_cnt_per_seat_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(wemens_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(coalesce(wemens_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) end as wemens_head_cnt_per_seat_cnt, " +
                "case when coalesce(wemens_sal_total_per_head_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(wemens_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(coalesce(wemens_sal_total_per_head_cnt_den, 0) AS decimal), 1) end as wemens_sal_total_per_head_cnt, " +
                "case when coalesce(wemens_sad_amount_per_head_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(wemens_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(coalesce(wemens_sad_amount_per_head_cnt_den, 0) AS decimal), 1) end as wemens_sad_amount_per_head_cnt, " +
                "case when coalesce(wemens_sal_total_per_group_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(wemens_sal_total_per_group_cnt_mol, 0) AS decimal) / CAST(coalesce(wemens_sal_total_per_group_cnt_den, 0) AS decimal), 1) end as wemens_sal_total_per_group_cnt, " +
                "case when coalesce(wemens_sad_amount_per_group_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(wemens_sad_amount_per_group_cnt_mol, 0) AS decimal) / CAST(coalesce(wemens_sad_amount_per_group_cnt_den, 0) AS decimal), 1) end as wemens_sad_amount_per_group_cnt, " +
                "case when coalesce(other_head_cnt_per_seat_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(other_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(coalesce(other_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) end as other_head_cnt_per_seat_cnt, " +
                "case when coalesce(other_sal_total_per_head_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(other_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(coalesce(other_sal_total_per_head_cnt_den, 0) AS decimal), 1) end as other_sal_total_per_head_cnt, " +
                "case when coalesce(other_sad_amount_per_head_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(other_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(coalesce(other_sad_amount_per_head_cnt_den, 0) AS decimal), 1) end as other_sad_amount_per_head_cnt, " +
                "case when coalesce(other_sal_total_per_group_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(other_sal_total_per_group_cnt_mol, 0) AS decimal) / CAST(coalesce(other_sal_total_per_group_cnt_den, 0) AS decimal), 1) end as other_sal_total_per_group_cnt, " +
                "case when coalesce(other_sad_amount_per_group_cnt_den, 0) = 0 then 0 else round(CAST(coalesce(other_sad_amount_per_group_cnt_mol, 0) AS decimal) / CAST(coalesce(other_sad_amount_per_group_cnt_den, 0) AS decimal), 1) end as other_sad_amount_per_group_cnt, " +
                "case when coalesce(alls_sr_first_unit_total_den, 0) = 0 then 0 else round(CAST(coalesce(alls_sr_first_unit_total_mol, 0) AS decimal) / CAST(coalesce(alls_sr_first_unit_total_den, 0) AS decimal), 1) end as alls_sr_first_unit_total, " +
                "case when coalesce(alls_sr_first_unit_amount_den, 0) = 0 then 0 else round(CAST(coalesce(alls_sr_first_unit_amount_mol, 0) AS decimal) / CAST(coalesce(alls_sr_first_unit_amount_den, 0) AS decimal), 1) end as alls_sr_first_unit_amount, " +
                "case when coalesce(alls_sr_repeater_unit_total_den, 0) = 0 then 0 else round(CAST(coalesce(alls_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(coalesce(alls_sr_repeater_unit_total_den, 0) AS decimal), 1) end as alls_sr_repeater_unit_total, " +
                "case when coalesce(alls_sr_repeater_unit_amount_den, 0) = 0 then 0 else round(CAST(coalesce(alls_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(coalesce(alls_sr_repeater_unit_amount_den, 0) AS decimal), 1) end as alls_sr_repeater_unit_amount, " +
                "case when coalesce(mens_sr_first_unit_total_den, 0) = 0 then 0 else round(CAST(coalesce(mens_sr_first_unit_total_mol, 0) AS decimal) / CAST(coalesce(mens_sr_first_unit_total_den, 0) AS decimal), 1) end as mens_sr_first_unit_total, " +
                "case when coalesce(mens_sr_first_unit_amount_den, 0) = 0 then 0 else round(CAST(coalesce(mens_sr_first_unit_amount_mol, 0) AS decimal) / CAST(coalesce(mens_sr_first_unit_amount_den, 0) AS decimal), 1) end as mens_sr_first_unit_amount, " +
                "case when coalesce(mens_sr_repeater_unit_total_den, 0) = 0 then 0 else round(CAST(coalesce(mens_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(coalesce(mens_sr_repeater_unit_total_den, 0) AS decimal), 1) end as mens_sr_repeater_unit_total, " +
                "case when coalesce(mens_sr_repeater_unit_amount_den, 0) = 0 then 0 else round(CAST(coalesce(mens_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(coalesce(mens_sr_repeater_unit_amount_den, 0) AS decimal), 1) end as mens_sr_repeater_unit_amount, " +
                "case when coalesce(wemens_sr_first_unit_total_den, 0) = 0 then 0 else round(CAST(coalesce(wemens_sr_first_unit_total_mol, 0) AS decimal) / CAST(coalesce(wemens_sr_first_unit_total_den, 0) AS decimal), 1) end as wemens_sr_first_unit_total, " +
                "case when coalesce(wemens_sr_first_unit_amount_den, 0) = 0 then 0 else round(CAST(coalesce(wemens_sr_first_unit_amount_mol, 0) AS decimal) / CAST(coalesce(wemens_sr_first_unit_amount_den, 0) AS decimal), 1) end as wemens_sr_first_unit_amount, " +
                "case when coalesce(wemens_sr_repeater_unit_total_den, 0) = 0 then 0 else round(CAST(coalesce(wemens_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(coalesce(wemens_sr_repeater_unit_total_den, 0) AS decimal), 1) end as wemens_sr_repeater_unit_total, " +
                "case when coalesce(wemens_sr_repeater_unit_amount_den, 0) = 0 then 0 else round(CAST(coalesce(wemens_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(coalesce(wemens_sr_repeater_unit_amount_den, 0) AS decimal), 1) end as wemens_sr_repeater_unit_amount, " +
                "case when coalesce(other_sr_first_unit_total_den, 0) = 0 then 0 else round(CAST(coalesce(other_sr_first_unit_total_mol, 0) AS decimal) / CAST(coalesce(other_sr_first_unit_total_den, 0) AS decimal), 1) end as other_sr_first_unit_total, " +
                "case when coalesce(other_sr_first_unit_amount_den, 0) = 0 then 0 else round(CAST(coalesce(other_sr_first_unit_amount_mol, 0) AS decimal) / CAST(coalesce(other_sr_first_unit_amount_den, 0) AS decimal), 1) end as other_sr_first_unit_amount, " +
                "case when coalesce(other_sr_repeater_unit_total_den, 0) = 0 then 0 else round(CAST(coalesce(other_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(coalesce(other_sr_repeater_unit_total_den, 0) AS decimal), 1) end as other_sr_repeater_unit_total, " +
                "case when coalesce(other_sr_repeater_unit_amount_den, 0) = 0 then 0 else round(CAST(coalesce(other_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(coalesce(other_sr_repeater_unit_amount_den, 0) AS decimal), 1) end as other_sr_repeater_unit_amount " +
        "from sales_trend_total " +
        "where company_cd = /*skey.schCompanyCd*/ " +
        "and office_cd = /*skey.schOfficeCd*/ " +
        "and open_date between /*skey.startOpenDate*/ and  /*skey.endOpenDate*/ ";

	/**
	 * 売上動向集計を会社、店舗、日付範囲で取得
	 * @return
	 */
	@Sql(
		"select " +
        "qst.company_cd, " +
        "qst.office_cd, " +
		"sc.sc_seat_count AS scSeatCount, " +
		"CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
		"CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg , " +
        "qst.sal_flg, " +
        "coalesce(qst.mens_sum_sal_head_count, 0) as mens_sum_sal_head_count, " +
        "coalesce(qst.mens_sum_sal_total, 0) as mens_sum_sal_total, " +
        "coalesce(qst.mens_sr_first_head_count, 0) as mens_sr_first_head_count, " +
        "coalesce(qst.mens_sr_first_total, 0) as mens_sr_first_total, " +
        "coalesce(qst.mens_sr_repeater_head_count, 0) as mens_sr_repeater_head_count, " +
        "coalesce(qst.mens_sr_repeater_total, 0) as mens_sr_repeater_total, " +
        "coalesce(qst.wemens_sum_sal_head_count, 0) as wemens_sum_sal_head_count, " +
        "coalesce(qst.wemens_sum_sal_total, 0) as wemens_sum_sal_total, " +
        "coalesce(qst.wemens_sr_first_head_count, 0) as wemens_sr_first_head_count, " +
        "coalesce(qst.wemens_sr_first_total, 0) as wemens_sr_first_total, " +
        "coalesce(qst.wemens_sr_repeater_head_count, 0) as wemens_sr_repeater_head_count, " +
        "coalesce(qst.wemens_sr_repeater_total, 0) as wemens_sr_repeater_total, " +
        "coalesce(qst.other_sum_sal_head_count, 0) as other_sum_sal_head_count, " +
        "coalesce(qst.other_sum_sal_total, 0) as other_sum_sal_total, " +
        "coalesce(qst.other_sr_first_head_count, 0) as other_sr_first_head_count, " +
        "coalesce(qst.other_sr_first_total, 0) as other_sr_first_total, " +
        "coalesce(qst.other_sr_repeater_head_count, 0) as other_sr_repeater_head_count, " +
        "coalesce(qst.other_sr_repeater_total, 0) as other_sr_repeater_total, " +
        "coalesce(qst.alls_sum_sal_head_count, 0) as alls_sum_sal_head_count, " +
        "coalesce(qst.alls_sum_sal_total, 0) as alls_sum_sal_total, " +
        "coalesce(qst.alls_sr_first_head_count, 0) as alls_sr_first_head_count, " +
        "coalesce(qst.alls_sr_first_total, 0) as alls_sr_first_total, " +
        "coalesce(qst.alls_sr_repeater_head_count, 0) as alls_sr_repeater_head_count, " +
        "coalesce(qst.alls_sr_repeater_total, 0) as alls_sr_repeater_total, " +
        "coalesce(qst.alls_head_cnt_per_seat_cnt, 0) as alls_head_cnt_per_seat_cnt, " +
        "coalesce(qst.alls_sal_total_per_head_cnt, 0) as alls_sal_total_per_head_cnt, " +
        "coalesce(qst.alls_sad_amount_per_head_cnt, 0) as alls_sad_amount_per_head_cnt, " +
        "coalesce(qst.alls_sal_total_per_group_cnt, 0) as alls_sal_total_per_group_cnt, " +
        "coalesce(qst.alls_sad_amount_per_group_cnt, 0) as alls_sad_amount_per_group_cnt, " +
        "coalesce(qst.mens_head_cnt_per_seat_cnt, 0) as mens_head_cnt_per_seat_cnt, " +
        "coalesce(qst.mens_sal_total_per_head_cnt, 0) as mens_sal_total_per_head_cnt, " +
        "coalesce(qst.mens_sad_amount_per_head_cnt, 0) as mens_sad_amount_per_head_cnt, " +
        "coalesce(qst.mens_sal_total_per_group_cnt, 0) as mens_sal_total_per_group_cnt, " +
        "coalesce(qst.mens_sad_amount_per_group_cnt, 0) as mens_sad_amount_per_group_cnt, " +
        "coalesce(qst.wemens_head_cnt_per_seat_cnt, 0) as wemens_head_cnt_per_seat_cnt, " +
        "coalesce(qst.wemens_sal_total_per_head_cnt, 0) as wemens_sal_total_per_head_cnt, " +
        "coalesce(qst.wemens_sad_amount_per_head_cnt, 0) as wemens_sad_amount_per_head_cnt, " +
        "coalesce(qst.wemens_sal_total_per_group_cnt, 0) as wemens_sal_total_per_group_cnt, " +
        "coalesce(qst.wemens_sad_amount_per_group_cnt, 0) as wemens_sad_amount_per_group_cnt, " +
        "coalesce(qst.other_head_cnt_per_seat_cnt, 0) as other_head_cnt_per_seat_cnt, " +
        "coalesce(qst.other_sal_total_per_head_cnt, 0) as other_sal_total_per_head_cnt, " +
        "coalesce(qst.other_sad_amount_per_head_cnt, 0) as other_sad_amount_per_head_cnt, " +
        "coalesce(qst.other_sal_total_per_group_cnt, 0) as other_sal_total_per_group_cnt, " +
        "coalesce(qst.other_sad_amount_per_group_cnt, 0) as other_sad_amount_per_group_cnt, " +
        "coalesce(qst.alls_sr_first_unit_total, 0) as alls_sr_first_unit_total, " +
        "coalesce(qst.alls_sr_first_unit_amount, 0) as alls_sr_first_unit_amount, " +
        "coalesce(qst.alls_sr_repeater_unit_total, 0) as alls_sr_repeater_unit_total, " +
        "coalesce(qst.alls_sr_repeater_unit_amount, 0) as alls_sr_repeater_unit_amount, " +
        "coalesce(qst.mens_sr_first_unit_total, 0) as mens_sr_first_unit_total, " +
        "coalesce(qst.mens_sr_first_unit_amount, 0) as mens_sr_first_unit_amount, " +
        "coalesce(qst.mens_sr_repeater_unit_total, 0) as mens_sr_repeater_unit_total, " +
        "coalesce(qst.mens_sr_repeater_unit_amount, 0) as mens_sr_repeater_unit_amount, " +
        "coalesce(qst.wemens_sr_first_unit_total, 0) as wemens_sr_first_unit_total, " +
        "coalesce(qst.wemens_sr_first_unit_amount, 0) as wemens_sr_first_unit_amount, " +
        "coalesce(qst.wemens_sr_repeater_unit_total, 0) as wemens_sr_repeater_unit_total, " +
        "coalesce(qst.wemens_sr_repeater_unit_amount, 0) as wemens_sr_repeater_unit_amount, " +
        "coalesce(qst.other_sr_first_unit_total, 0) as other_sr_first_unit_total, " +
        "coalesce(qst.other_sr_first_unit_amount, 0) as other_sr_first_unit_amount, " +
        "coalesce(qst.other_sr_repeater_unit_total, 0) as other_sr_repeater_unit_total, " +
        "coalesce(qst.other_sr_repeater_unit_amount, 0) as other_sr_repeater_unit_amount, " +
		"ods.open_date, " +
		"ods.weekCd, " +
		"ods.weekText " +
		"from " +
		"(" +SELECT_RANGE_SALES_TREND + ") as qst " +
		"right outer join (SELECT " +
		"EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd, " +
		"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, " +
		"to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) as open_date, " +
		"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
		"FROM days " +
		"WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/) as ods " +
		"on to_char(qst.t_open_date, 'yyyy-MM-dd') = ods.openDate " +
		"		LEFT JOIN seat_count sc " +
		"		ON ( " +
		"			SELECT sc1.sc_seat_count_cd " +
		"			FROM seat_count sc1 " +
		"			WHERE to_date(ods.openDate,'yyyy-MM-dd') >= sc1.sc_open_date " +
		"			AND sc1.company_cd = /*skey.schCompanyCd*/ " +
		"			AND sc1.office_cd = /*skey.schOfficeCd*/ " +
		"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
		"		LEFT JOIN ( " +
		"			SELECT * FROM holiday " +
		"			WHERE company_cd = /*skey.schCompanyCd*/ " +
		"			AND NOT cancel_flg " +
		"			AND office_cd = /*skey.schOfficeCd*/ ) AS hol " +
		"		ON ods.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
		"order by ods.open_date"
		)
	@Arguments( { "skey" ,"mensCustomerList","wemensCustomerList","otherCustomerList"})
	public List<SalesTrendTotalDto> selectBySkey(SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList);

	/**
	 * 売上動向集計を会社、店舗、日付範囲で取得（最大値）
	 * 休日の場合、最大の対象にしない
	 * @return
	 */
	@Sql(
        "select " +
                "max(coalesce(mens_sum_sal_head_count, 0) ) as mens_sum_sal_head_count, " +
                "max(coalesce(mens_sum_sal_total, 0) ) as mens_sum_sal_total, " +
                "max(coalesce(mens_sr_first_head_count, 0) ) as mens_sr_first_head_count, " +
                "max(coalesce(mens_sr_first_total, 0) ) as mens_sr_first_total, " +
                "max(coalesce(mens_sr_repeater_head_count, 0) ) as mens_sr_repeater_head_count, " +
                "max(coalesce(mens_sr_repeater_total, 0) ) as mens_sr_repeater_total, " +
                "max(coalesce(wemens_sum_sal_head_count, 0) ) as wemens_sum_sal_head_count, " +
                "max(coalesce(wemens_sum_sal_total, 0) ) as wemens_sum_sal_total, " +
                "max(coalesce(wemens_sr_first_head_count, 0) ) as wemens_sr_first_head_count, " +
                "max(coalesce(wemens_sr_first_total, 0) ) as wemens_sr_first_total, " +
                "max(coalesce(wemens_sr_repeater_head_count, 0) ) as wemens_sr_repeater_head_count, " +
                "max(coalesce(wemens_sr_repeater_total, 0) ) as wemens_sr_repeater_total, " +
                "max(coalesce(other_sum_sal_head_count, 0) ) as other_sum_sal_head_count, " +
                "max(coalesce(other_sum_sal_total, 0) ) as other_sum_sal_total, " +
                "max(coalesce(other_sr_first_head_count, 0) ) as other_sr_first_head_count, " +
                "max(coalesce(other_sr_first_total, 0) ) as other_sr_first_total, " +
                "max(coalesce(other_sr_repeater_head_count, 0) ) as other_sr_repeater_head_count, " +
                "max(coalesce(other_sr_repeater_total, 0) ) as other_sr_repeater_total, " +
                "max(coalesce(alls_sum_sal_head_count, 0) ) as alls_sum_sal_head_count, " +
                "max(coalesce(alls_sum_sal_total, 0) ) as alls_sum_sal_total, " +
                "max(coalesce(alls_sr_first_head_count, 0) ) as alls_sr_first_head_count, " +
                "max(coalesce(alls_sr_first_total, 0) ) as alls_sr_first_total, " +
                "max(coalesce(alls_sr_repeater_head_count, 0) ) as alls_sr_repeater_head_count, " +
                "max(coalesce(alls_sr_repeater_total, 0) ) as alls_sr_repeater_total, " +
                "max(coalesce(alls_head_cnt_per_seat_cnt, 0) ) as alls_head_cnt_per_seat_cnt , " +
                "max(coalesce(alls_sal_total_per_head_cnt, 0) ) as alls_sal_total_per_head_cnt, " +
                "max(coalesce(alls_sad_amount_per_head_cnt, 0) ) as alls_sad_amount_per_head_cnt, " +
                "max(coalesce(alls_sal_total_per_group_cnt, 0) ) as alls_sal_total_per_group_cnt, " +
                "max(coalesce(alls_sad_amount_per_group_cnt, 0) ) as alls_sad_amount_per_group_cnt, " +
                "max(coalesce(mens_head_cnt_per_seat_cnt, 0) ) as mens_head_cnt_per_seat_cnt, " +
                "max(coalesce(mens_sal_total_per_head_cnt, 0) ) as mens_sal_total_per_head_cnt, " +
                "max(coalesce(mens_sad_amount_per_head_cnt, 0) ) as mens_sad_amount_per_head_cnt, " +
                "max(coalesce(mens_sal_total_per_group_cnt, 0) ) as mens_sal_total_per_group_cnt, " +
                "max(coalesce(mens_sad_amount_per_group_cnt, 0) ) as mens_sad_amount_per_group_cnt, " +
                "max(coalesce(wemens_head_cnt_per_seat_cnt, 0) ) as wemens_head_cnt_per_seat_cnt, " +
                "max(coalesce(wemens_sal_total_per_head_cnt, 0) ) as wemens_sal_total_per_head_cnt, " +
                "max(coalesce(wemens_sad_amount_per_head_cnt, 0) ) as wemens_sad_amount_per_head_cnt, " +
                "max(coalesce(wemens_sal_total_per_group_cnt, 0) ) as wemens_sal_total_per_group_cnt, " +
                "max(coalesce(wemens_sad_amount_per_group_cnt, 0) ) as wemens_sad_amount_per_group_cnt, " +
                "max(coalesce(other_head_cnt_per_seat_cnt, 0) ) as other_head_cnt_per_seat_cnt, " +
                "max(coalesce(other_sal_total_per_head_cnt, 0) ) as other_sal_total_per_head_cnt, " +
                "max(coalesce(other_sad_amount_per_head_cnt, 0) ) as other_sad_amount_per_head_cnt, " +
                "max(coalesce(other_sal_total_per_group_cnt, 0) ) as other_sal_total_per_group_cnt, " +
                "max(coalesce(other_sad_amount_per_group_cnt, 0) ) as other_sad_amount_per_group_cnt, " +
                "max(coalesce(alls_sr_first_unit_total, 0) ) as alls_sr_first_unit_total, " +
                "max(coalesce(alls_sr_first_unit_amount, 0) ) as alls_sr_first_unit_amount, " +
                "max(coalesce(alls_sr_repeater_unit_total, 0) ) as alls_sr_repeater_unit_total, " +
                "max(coalesce(alls_sr_repeater_unit_amount, 0) ) as alls_sr_repeater_unit_amount, " +
                "max(coalesce(mens_sr_first_unit_total, 0) ) as mens_sr_first_unit_total, " +
                "max(coalesce(mens_sr_first_unit_amount, 0) ) as mens_sr_first_unit_amount, " +
                "max(coalesce(mens_sr_repeater_unit_total, 0) ) as mens_sr_repeater_unit_total, " +
                "max(coalesce(mens_sr_repeater_unit_amount, 0) ) as mens_sr_repeater_unit_amount, " +
                "max(coalesce(wemens_sr_first_unit_total, 0) ) as wemens_sr_first_unit_total, " +
                "max(coalesce(wemens_sr_first_unit_amount, 0) ) as wemens_sr_first_unit_amount, " +
                "max(coalesce(wemens_sr_repeater_unit_total, 0) ) as wemens_sr_repeater_unit_total, " +
                "max(coalesce(wemens_sr_repeater_unit_amount, 0) ) as wemens_sr_repeater_unit_amount, " +
                "max(coalesce(other_sr_first_unit_total, 0) ) as other_sr_first_unit_total, " +
                "max(coalesce(other_sr_first_unit_amount, 0) ) as other_sr_first_unit_amount, " +
                "max(coalesce(other_sr_repeater_unit_total, 0) ) as other_sr_repeater_unit_total, " +
                "max(coalesce(other_sr_repeater_unit_amount, 0) ) as other_sr_repeater_unit_amount " +
        "from (select * from (" +
		SELECT_RANGE_SALES_TREND +
        ") as qst " +
		"right outer join (SELECT " +
		"to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) as open_date, " +
		"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate " +
		"FROM days " +
		"WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/) as ods " +
		"on qst.t_open_date = ods.open_date " +
		") as t1"
		)
	@Arguments( { "skey" ,"mensCustomerList","wemensCustomerList","otherCustomerList"})
	public SalesTrendTotalDto selectMaxBySkey(SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList);

	/**
	 * 売上動向集計を会社、店舗、日付範囲で取得（平均値）
	 * 休日の場合、平均の対象にしない
	 * @return
	 */
	@Sql(
        "select " +
                "avg(coalesce(mens_sum_sal_head_count, 0) ) as mens_sum_sal_head_count, " +
                "avg(coalesce(mens_sum_sal_total, 0) ) as mens_sum_sal_total, " +
                "avg(coalesce(mens_sr_first_head_count, 0) ) as mens_sr_first_head_count, " +
                "avg(coalesce(mens_sr_first_total, 0) ) as mens_sr_first_total, " +
                "avg(coalesce(mens_sr_repeater_head_count, 0) ) as mens_sr_repeater_head_count, " +
                "avg(coalesce(mens_sr_repeater_total, 0) ) as mens_sr_repeater_total, " +
                "avg(coalesce(wemens_sum_sal_head_count, 0) ) as wemens_sum_sal_head_count, " +
                "avg(coalesce(wemens_sum_sal_total, 0) ) as wemens_sum_sal_total, " +
                "avg(coalesce(wemens_sr_first_head_count, 0) ) as wemens_sr_first_head_count, " +
                "avg(coalesce(wemens_sr_first_total, 0) ) as wemens_sr_first_total, " +
                "avg(coalesce(wemens_sr_repeater_head_count, 0) ) as wemens_sr_repeater_head_count, " +
                "avg(coalesce(wemens_sr_repeater_total, 0) ) as wemens_sr_repeater_total, " +
                "avg(coalesce(other_sum_sal_head_count, 0) ) as other_sum_sal_head_count, " +
                "avg(coalesce(other_sum_sal_total, 0) ) as other_sum_sal_total, " +
                "avg(coalesce(other_sr_first_head_count, 0) ) as other_sr_first_head_count, " +
                "avg(coalesce(other_sr_first_total, 0) ) as other_sr_first_total, " +
                "avg(coalesce(other_sr_repeater_head_count, 0) ) as other_sr_repeater_head_count, " +
                "avg(coalesce(other_sr_repeater_total, 0) ) as other_sr_repeater_total, " +
                "avg(coalesce(alls_sum_sal_head_count, 0) ) as alls_sum_sal_head_count, " +
                "avg(coalesce(alls_sum_sal_total, 0) ) as alls_sum_sal_total, " +
                "avg(coalesce(alls_sr_first_head_count, 0) ) as alls_sr_first_head_count, " +
                "avg(coalesce(alls_sr_first_total, 0) ) as alls_sr_first_total, " +
                "avg(coalesce(alls_sr_repeater_head_count, 0) ) as alls_sr_repeater_head_count, " +
                "avg(coalesce(alls_sr_repeater_total, 0) ) as alls_sr_repeater_total, " +
                "avg(coalesce(alls_head_cnt_per_seat_cnt, 0) ) as alls_head_cnt_per_seat_cnt , " +
                "avg(coalesce(alls_sal_total_per_head_cnt, 0) ) as alls_sal_total_per_head_cnt, " +
                "avg(coalesce(alls_sad_amount_per_head_cnt, 0) ) as alls_sad_amount_per_head_cnt, " +
                "avg(coalesce(alls_sal_total_per_group_cnt, 0) ) as alls_sal_total_per_group_cnt, " +
                "avg(coalesce(alls_sad_amount_per_group_cnt, 0) ) as alls_sad_amount_per_group_cnt, " +
                "avg(coalesce(mens_head_cnt_per_seat_cnt, 0) ) as mens_head_cnt_per_seat_cnt, " +
                "avg(coalesce(mens_sal_total_per_head_cnt, 0) ) as mens_sal_total_per_head_cnt, " +
                "avg(coalesce(mens_sad_amount_per_head_cnt, 0) ) as mens_sad_amount_per_head_cnt, " +
                "avg(coalesce(mens_sal_total_per_group_cnt, 0) ) as mens_sal_total_per_group_cnt, " +
                "avg(coalesce(mens_sad_amount_per_group_cnt, 0) ) as mens_sad_amount_per_group_cnt, " +
                "avg(coalesce(wemens_head_cnt_per_seat_cnt, 0) ) as wemens_head_cnt_per_seat_cnt, " +
                "avg(coalesce(wemens_sal_total_per_head_cnt, 0) ) as wemens_sal_total_per_head_cnt, " +
                "avg(coalesce(wemens_sad_amount_per_head_cnt, 0) ) as wemens_sad_amount_per_head_cnt, " +
                "avg(coalesce(wemens_sal_total_per_group_cnt, 0) ) as wemens_sal_total_per_group_cnt, " +
                "avg(coalesce(wemens_sad_amount_per_group_cnt, 0) ) as wemens_sad_amount_per_group_cnt, " +
                "avg(coalesce(other_head_cnt_per_seat_cnt, 0) ) as other_head_cnt_per_seat_cnt, " +
                "avg(coalesce(other_sal_total_per_head_cnt, 0) ) as other_sal_total_per_head_cnt, " +
                "avg(coalesce(other_sad_amount_per_head_cnt, 0) ) as other_sad_amount_per_head_cnt, " +
                "avg(coalesce(other_sal_total_per_group_cnt, 0) ) as other_sal_total_per_group_cnt, " +
                "avg(coalesce(other_sad_amount_per_group_cnt, 0) ) as other_sad_amount_per_group_cnt, " +
                "avg(coalesce(alls_sr_first_unit_total, 0) ) as alls_sr_first_unit_total, " +
                "avg(coalesce(alls_sr_first_unit_amount, 0) ) as alls_sr_first_unit_amount, " +
                "avg(coalesce(alls_sr_repeater_unit_total, 0) ) as alls_sr_repeater_unit_total, " +
                "avg(coalesce(alls_sr_repeater_unit_amount, 0) ) as alls_sr_repeater_unit_amount, " +
                "avg(coalesce(mens_sr_first_unit_total, 0) ) as mens_sr_first_unit_total, " +
                "avg(coalesce(mens_sr_first_unit_amount, 0) ) as mens_sr_first_unit_amount, " +
                "avg(coalesce(mens_sr_repeater_unit_total, 0) ) as mens_sr_repeater_unit_total, " +
                "avg(coalesce(mens_sr_repeater_unit_amount, 0) ) as mens_sr_repeater_unit_amount, " +
                "avg(coalesce(wemens_sr_first_unit_total, 0) ) as wemens_sr_first_unit_total, " +
                "avg(coalesce(wemens_sr_first_unit_amount, 0) ) as wemens_sr_first_unit_amount, " +
                "avg(coalesce(wemens_sr_repeater_unit_total, 0) ) as wemens_sr_repeater_unit_total, " +
                "avg(coalesce(wemens_sr_repeater_unit_amount, 0) ) as wemens_sr_repeater_unit_amount, " +
                "avg(coalesce(other_sr_first_unit_total, 0) ) as other_sr_first_unit_total, " +
                "avg(coalesce(other_sr_first_unit_amount, 0) ) as other_sr_first_unit_amount, " +
                "avg(coalesce(other_sr_repeater_unit_total, 0) ) as other_sr_repeater_unit_total, " +
                "avg(coalesce(other_sr_repeater_unit_amount, 0) ) as other_sr_repeater_unit_amount " +
        "from (select * from (" +
		SELECT_RANGE_SALES_TREND +
        ") as qst " +
		"right outer join (SELECT " +
		"to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) as open_date, " +
		"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate " +
		"FROM days " +
		"WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/) as ods " +
		"on qst.t_open_date = ods.open_date " +
		") as t1"
		)
	@Arguments( { "skey" ,"mensCustomerList","wemensCustomerList","otherCustomerList"})
	public SalesTrendTotalDto selectAvgBySkey(SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList);

	/**
	 * 売上動向集計を会社、店舗、日付範囲で取得（合計値）
	 * 休日の場合、合計の対象にしない
	 * @return
	 */
	@Sql(
        "select " +
                "sum(coalesce(mens_sum_sal_head_count, 0) ) as mens_sum_sal_head_count, " +
                "sum(coalesce(mens_sum_sal_total, 0) ) as mens_sum_sal_total, " +
                "sum(coalesce(mens_sr_first_head_count, 0) ) as mens_sr_first_head_count, " +
                "sum(coalesce(mens_sr_first_total, 0) ) as mens_sr_first_total, " +
                "sum(coalesce(mens_sr_repeater_head_count, 0) ) as mens_sr_repeater_head_count, " +
                "sum(coalesce(mens_sr_repeater_total, 0) ) as mens_sr_repeater_total, " +
                "sum(coalesce(wemens_sum_sal_head_count, 0) ) as wemens_sum_sal_head_count, " +
                "sum(coalesce(wemens_sum_sal_total, 0) ) as wemens_sum_sal_total, " +
                "sum(coalesce(wemens_sr_first_head_count, 0) ) as wemens_sr_first_head_count, " +
                "sum(coalesce(wemens_sr_first_total, 0) ) as wemens_sr_first_total, " +
                "sum(coalesce(wemens_sr_repeater_head_count, 0) ) as wemens_sr_repeater_head_count, " +
                "sum(coalesce(wemens_sr_repeater_total, 0) ) as wemens_sr_repeater_total, " +
                "sum(coalesce(other_sum_sal_head_count, 0) ) as other_sum_sal_head_count, " +
                "sum(coalesce(other_sum_sal_total, 0) ) as other_sum_sal_total, " +
                "sum(coalesce(other_sr_first_head_count, 0) ) as other_sr_first_head_count, " +
                "sum(coalesce(other_sr_first_total, 0) ) as other_sr_first_total, " +
                "sum(coalesce(other_sr_repeater_head_count, 0) ) as other_sr_repeater_head_count, " +
                "sum(coalesce(other_sr_repeater_total, 0) ) as other_sr_repeater_total, " +
                "sum(coalesce(alls_sum_sal_head_count, 0) ) as alls_sum_sal_head_count, " +
                "sum(coalesce(alls_sum_sal_total, 0) ) as alls_sum_sal_total, " +
                "sum(coalesce(alls_sr_first_head_count, 0) ) as alls_sr_first_head_count, " +
                "sum(coalesce(alls_sr_first_total, 0) ) as alls_sr_first_total, " +
                "sum(coalesce(alls_sr_repeater_head_count, 0) ) as alls_sr_repeater_head_count, " +
                "sum(coalesce(alls_sr_repeater_total, 0) ) as alls_sr_repeater_total, " +
                "sum(coalesce(alls_head_cnt_per_seat_cnt, 0) ) as alls_head_cnt_per_seat_cnt , " +
                "sum(coalesce(alls_sal_total_per_head_cnt, 0) ) as alls_sal_total_per_head_cnt, " +
                "sum(coalesce(alls_sad_amount_per_head_cnt, 0) ) as alls_sad_amount_per_head_cnt, " +
                "sum(coalesce(alls_sal_total_per_group_cnt, 0) ) as alls_sal_total_per_group_cnt, " +
                "sum(coalesce(alls_sad_amount_per_group_cnt, 0) ) as alls_sad_amount_per_group_cnt, " +
                "sum(coalesce(mens_head_cnt_per_seat_cnt, 0) ) as mens_head_cnt_per_seat_cnt, " +
                "sum(coalesce(mens_sal_total_per_head_cnt, 0) ) as mens_sal_total_per_head_cnt, " +
                "sum(coalesce(mens_sad_amount_per_head_cnt, 0) ) as mens_sad_amount_per_head_cnt, " +
                "sum(coalesce(mens_sal_total_per_group_cnt, 0) ) as mens_sal_total_per_group_cnt, " +
                "sum(coalesce(mens_sad_amount_per_group_cnt, 0) ) as mens_sad_amount_per_group_cnt, " +
                "sum(coalesce(wemens_head_cnt_per_seat_cnt, 0) ) as wemens_head_cnt_per_seat_cnt, " +
                "sum(coalesce(wemens_sal_total_per_head_cnt, 0) ) as wemens_sal_total_per_head_cnt, " +
                "sum(coalesce(wemens_sad_amount_per_head_cnt, 0) ) as wemens_sad_amount_per_head_cnt, " +
                "sum(coalesce(wemens_sal_total_per_group_cnt, 0) ) as wemens_sal_total_per_group_cnt, " +
                "sum(coalesce(wemens_sad_amount_per_group_cnt, 0) ) as wemens_sad_amount_per_group_cnt, " +
                "sum(coalesce(other_head_cnt_per_seat_cnt, 0) ) as other_head_cnt_per_seat_cnt, " +
                "sum(coalesce(other_sal_total_per_head_cnt, 0) ) as other_sal_total_per_head_cnt, " +
                "sum(coalesce(other_sad_amount_per_head_cnt, 0) ) as other_sad_amount_per_head_cnt, " +
                "sum(coalesce(other_sal_total_per_group_cnt, 0) ) as other_sal_total_per_group_cnt, " +
                "sum(coalesce(other_sad_amount_per_group_cnt, 0) ) as other_sad_amount_per_group_cnt, " +
                "sum(coalesce(alls_sr_first_unit_total, 0) ) as alls_sr_first_unit_total, " +
                "sum(coalesce(alls_sr_first_unit_amount, 0) ) as alls_sr_first_unit_amount, " +
                "sum(coalesce(alls_sr_repeater_unit_total, 0) ) as alls_sr_repeater_unit_total, " +
                "sum(coalesce(alls_sr_repeater_unit_amount, 0) ) as alls_sr_repeater_unit_amount, " +
                "sum(coalesce(mens_sr_first_unit_total, 0) ) as mens_sr_first_unit_total, " +
                "sum(coalesce(mens_sr_first_unit_amount, 0) ) as mens_sr_first_unit_amount, " +
                "sum(coalesce(mens_sr_repeater_unit_total, 0) ) as mens_sr_repeater_unit_total, " +
                "sum(coalesce(mens_sr_repeater_unit_amount, 0) ) as mens_sr_repeater_unit_amount, " +
                "sum(coalesce(wemens_sr_first_unit_total, 0) ) as wemens_sr_first_unit_total, " +
                "sum(coalesce(wemens_sr_first_unit_amount, 0) ) as wemens_sr_first_unit_amount, " +
                "sum(coalesce(wemens_sr_repeater_unit_total, 0) ) as wemens_sr_repeater_unit_total, " +
                "sum(coalesce(wemens_sr_repeater_unit_amount, 0) ) as wemens_sr_repeater_unit_amount, " +
                "sum(coalesce(other_sr_first_unit_total, 0) ) as other_sr_first_unit_total, " +
                "sum(coalesce(other_sr_first_unit_amount, 0) ) as other_sr_first_unit_amount, " +
                "sum(coalesce(other_sr_repeater_unit_total, 0) ) as other_sr_repeater_unit_total, " +
                "sum(coalesce(other_sr_repeater_unit_amount, 0) ) as other_sr_repeater_unit_amount " +
        "from (select * from (" +
		SELECT_RANGE_SALES_TREND +
        ") as qst " +
		"right outer join (SELECT " +
		"to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) as open_date, " +
		"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate " +
		"FROM days " +
		"WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/) as ods " +
		"on qst.t_open_date = ods.open_date " +
		") as t1"
		)
	@Arguments( { "skey" ,"mensCustomerList","wemensCustomerList","otherCustomerList"})
	public SalesTrendTotalDto selectSumBySkey(SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList);


	public static final String SELECT_SUMSALHEADCOUNT_FOR_GRAPH =
		"FROM " +
		 "(select * from sales_trend_total " +
		 "WHERE " +
		 	"company_cd = /*skey.schCompanyCd*/ " +
		 	"/*IF skey.schOfficeCd != null*/ AND office_cd = /*skey.schOfficeCd*/ /*END*/ ) as qst " +
		"right outer join " +
		"(SELECT " +
		"to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) as open_date, " +
		"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, " +
		"EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd, " +
		"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
		"FROM days " +
		"WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/) as ods " +
		"on qst.open_date = ods.open_date ";

	/**
	 * 参照期間内日別入客数一覧取得(Hmma02210Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(sumSalHeadCount, 0 ) as sumSalHeadCount "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ qst.mens_sum_sal_head_count AS sumSalHeadCount, CASE WHEN COALESCE(qst.mens_sum_sal_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sum_sal_head_count AS sumSalHeadCount, CASE WHEN COALESCE(qst.wemens_sum_sal_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == 9*/ qst.other_sum_sal_head_count AS sumSalHeadCount, CASE WHEN COALESCE(qst.other_sum_sal_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == null*/ qst.alls_sum_sal_head_count AS sumSalHeadCount, CASE WHEN COALESCE(qst.alls_sum_sal_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "

		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSumSalHeadCount( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別入客数日別平均取得(Hmma02210Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(

			"select " +
			"avg( COALESCE(sumSalHeadCount, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ qst.mens_sum_sal_head_count AS sumSalHeadCount /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sum_sal_head_count AS sumSalHeadCount /*END*/ "+
			"/*IF customer == 9*/ qst.other_sum_sal_head_count AS sumSalHeadCount /*END*/ "+
			"/*IF customer == null*/ qst.alls_sum_sal_head_count AS sumSalHeadCount /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
		)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectAvgSumSalHeadCount( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別売上高一覧取得(Hmma02211Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(sumSalTotal, 0 ) as sumSalTotal "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ qst.mens_sum_sal_total AS sumSalTotal, CASE WHEN COALESCE(qst.mens_sum_sal_total, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sum_sal_total AS sumSalTotal, CASE WHEN COALESCE(qst.wemens_sum_sal_total, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == 9*/ qst.other_sum_sal_total AS sumSalTotal, CASE WHEN COALESCE(qst.other_sum_sal_total, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == null*/ qst.alls_sum_sal_total AS sumSalTotal, CASE WHEN COALESCE(qst.alls_sum_sal_total, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "
		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSumSalTotal( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別売上高日別平均取得(Hmma02211Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(sumSalTotal, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ qst.mens_sum_sal_total AS sumSalTotal /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sum_sal_total AS sumSalTotal /*END*/ "+
			"/*IF customer == 9*/ qst.other_sum_sal_total AS sumSalTotal /*END*/ "+
			"/*IF customer == null*/ qst.alls_sum_sal_total AS sumSalTotal /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
		)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectAvgSumSalTotal( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別一人当たり単価一覧取得(Hmma02207Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(salTotalPerHeadCnt, 0 ) as salTotalPerHeadCnt "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sal_total_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sal_total_per_head_cnt_den, 0) AS decimal), 1) END AS salTotalPerHeadCnt, CASE WHEN COALESCE(qst.mens_sal_total_per_head_cnt_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sal_total_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sal_total_per_head_cnt_den, 0) AS decimal), 1) END AS salTotalPerHeadCnt, CASE WHEN COALESCE(qst.wemens_sal_total_per_head_cnt_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sal_total_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sal_total_per_head_cnt_den, 0) AS decimal), 1) END AS salTotalPerHeadCnt, CASE WHEN COALESCE(qst.other_sal_total_per_head_cnt_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sal_total_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sal_total_per_head_cnt_den, 0) AS decimal), 1) END AS salTotalPerHeadCnt, CASE WHEN COALESCE(qst.alls_sal_total_per_head_cnt_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "
		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSalTotalPerHeadCnt( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別一人当たり単価日別平均取得(Hmma02207Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(salTotalPerHeadCnt, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sal_total_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sal_total_per_head_cnt_den, 0) AS decimal), 1) END AS salTotalPerHeadCnt /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sal_total_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sal_total_per_head_cnt_den, 0) AS decimal), 1) END AS salTotalPerHeadCnt /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sal_total_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sal_total_per_head_cnt_den, 0) AS decimal), 1) END AS salTotalPerHeadCnt /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sal_total_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sal_total_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sal_total_per_head_cnt_den, 0) AS decimal), 1) END AS salTotalPerHeadCnt /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
		)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectAvgSalTotalPerHeadCnt( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別一人当たり注文商品数一覧取得(Hmma02208Graph)
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(sadAmountPerHeadCnt, 0 ) as sadAmountPerHeadCnt "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sad_amount_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sad_amount_per_head_cnt_den, 0) AS decimal), 1) END AS sadAmountPerHeadCnt, CASE WHEN COALESCE(qst.mens_sad_amount_per_head_cnt_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sad_amount_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sad_amount_per_head_cnt_den, 0) AS decimal), 1) END AS sadAmountPerHeadCnt, CASE WHEN COALESCE(qst.wemens_sad_amount_per_head_cnt_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sad_amount_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sad_amount_per_head_cnt_den, 0) AS decimal), 1) END AS sadAmountPerHeadCnt, CASE WHEN COALESCE(qst.other_sad_amount_per_head_cnt_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sad_amount_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sad_amount_per_head_cnt_den, 0) AS decimal), 1) END AS sadAmountPerHeadCnt, CASE WHEN COALESCE(qst.alls_sad_amount_per_head_cnt_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "
		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSadAmountPerHeadCnt( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別一人当たり注文商品数一覧取得(Hmma02208Graph)
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(sadAmountPerHeadCnt, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sad_amount_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sad_amount_per_head_cnt_den, 0) AS decimal), 1) END AS sadAmountPerHeadCnt /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sad_amount_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sad_amount_per_head_cnt_den, 0) AS decimal), 1) END AS sadAmountPerHeadCnt /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sad_amount_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sad_amount_per_head_cnt_den, 0) AS decimal), 1) END AS sadAmountPerHeadCnt /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sad_amount_per_head_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sad_amount_per_head_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sad_amount_per_head_cnt_den, 0) AS decimal), 1) END AS sadAmountPerHeadCnt /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
		)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectAvgSadAmountPerHeadCnt( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別 来店客数 座席数 客席回転数 一覧取得(Hmma02209Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"seatFlg, " +
			"COALESCE(headCntPerSeatCnt, 0 ) as headCntPerSeatCnt "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg, " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_head_cnt_per_seat_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) END AS headCntPerSeatCnt, CASE WHEN COALESCE(qst.mens_head_cnt_per_seat_cnt_mol, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_head_cnt_per_seat_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) END AS headCntPerSeatCnt, CASE WHEN COALESCE(qst.wemens_head_cnt_per_seat_cnt_mol, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_head_cnt_per_seat_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.other_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) END AS headCntPerSeatCnt, CASE WHEN COALESCE(qst.other_head_cnt_per_seat_cnt_mol, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_head_cnt_per_seat_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) END AS headCntPerSeatCnt, CASE WHEN COALESCE(qst.alls_head_cnt_per_seat_cnt_mol, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
			"LEFT JOIN " +
				"seat_count sc " +
			"ON " +
				"(SELECT " +
					"sc1.sc_open_date " +
				 "FROM " +
			 		"seat_count sc1 " +
			 	 "WHERE " +
			 	 	"to_date(ods.openDate,'yyyy-MM-dd') >= sc1.sc_open_date AND " +
			 	 	"sc1.company_cd = /*skey.schCompanyCd*/ " +
			 	 	"/*IF skey.schOfficeCd != null*/ AND sc1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
			 	 "ORDER BY " +
			 	 	"sc1.sc_open_date DESC " +
			 	 "LIMIT 1) = sc.sc_open_date " +
    		") as t1 " +
			"ORDER BY openDate ASC "
		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectHeadCntPerSeatCnt( SalesSKey skey,String[] condition,String customer);


	/**
	 * 参照期間内日別 客席回転数 平均値取得(Hmma02209Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(headCntPerSeatCnt, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_head_cnt_per_seat_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) END AS headCntPerSeatCnt /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_head_cnt_per_seat_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) END AS headCntPerSeatCnt /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_head_cnt_per_seat_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.other_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) END AS headCntPerSeatCnt /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_head_cnt_per_seat_cnt_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_head_cnt_per_seat_cnt_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_head_cnt_per_seat_cnt_den, 0) AS decimal), 1) END AS headCntPerSeatCnt /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
			)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectAvgHeadCntPerSeatCnt( SalesSKey skey,String[] condition,String customer);


	/**
	 * 新規顧客客数
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(srFirstHeadCount, 0 ) as srFirstHeadCount "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ qst.mens_sr_first_head_count AS srFirstHeadCount, CASE WHEN COALESCE(qst.mens_sr_first_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sr_first_head_count AS srFirstHeadCount, CASE WHEN COALESCE(qst.wemens_sr_first_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == 9*/ qst.other_sr_first_head_count AS srFirstHeadCount, CASE WHEN COALESCE(qst.other_sr_first_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == null*/ qst.alls_sr_first_head_count AS srFirstHeadCount, CASE WHEN COALESCE(qst.alls_sr_first_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "

	)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSrFirstHeadCount(SalesSKey skey,String[] condition,String customer);

	/**
	 * 新規顧客客数平均
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(srFirstHeadCount, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ qst.mens_sr_first_head_count AS srFirstHeadCount /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sr_first_head_count AS srFirstHeadCount /*END*/ "+
			"/*IF customer == 9*/ qst.other_sr_first_head_count AS srFirstHeadCount /*END*/ "+
			"/*IF customer == null*/ qst.alls_sr_first_head_count AS srFirstHeadCount /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
	)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectSrFirstHeadCountAvg(SalesSKey skey,String[] condition,String customer);

	/**
	 * 新規顧客売上
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(srSalFirstTotal, 0 ) as srSalFirstTotal "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ qst.mens_sr_first_total AS srSalFirstTotal, CASE WHEN COALESCE(qst.mens_sr_first_total, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sr_first_total AS srSalFirstTotal, CASE WHEN COALESCE(qst.wemens_sr_first_total, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == 9*/ qst.other_sr_first_total AS srSalFirstTotal, CASE WHEN COALESCE(qst.other_sr_first_total, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == null*/ qst.alls_sr_first_total AS srSalFirstTotal, CASE WHEN COALESCE(qst.alls_sr_first_total, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "
	)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSrSalFirstTotal(SalesSKey skey,String[] condition,String customer);

	/**
	 * 新規顧客売上平均
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(srSalFirstTotal, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ qst.mens_sr_first_total AS srSalFirstTotal /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sr_first_total AS srSalFirstTotal /*END*/ "+
			"/*IF customer == 9*/ qst.other_sr_first_total AS srSalFirstTotal /*END*/ "+
			"/*IF customer == null*/ qst.alls_sr_first_total AS srSalFirstTotal /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
	)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectSrSalFirstTotalAvg(SalesSKey skey,String[] condition,String customer);

	/**
	 * 新規顧客単価
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(srFirstUnitTotal, 0 ) as srFirstUnitTotal "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sr_first_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sr_first_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sr_first_unit_total_den, 0) AS decimal), 1) END AS srFirstUnitTotal, CASE WHEN COALESCE(qst.mens_sr_first_unit_total_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sr_first_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sr_first_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sr_first_unit_total_den, 0) AS decimal), 1) END AS srFirstUnitTotal, CASE WHEN COALESCE(qst.wemens_sr_first_unit_total_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sr_first_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sr_first_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sr_first_unit_total_den, 0) AS decimal), 1) END AS srFirstUnitTotal, CASE WHEN COALESCE(qst.other_sr_first_unit_total_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sr_first_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sr_first_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sr_first_unit_total_den, 0) AS decimal), 1) END AS srFirstUnitTotal, CASE WHEN COALESCE(qst.alls_sr_first_unit_total_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "
	)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSrFirstUnitTotal(SalesSKey skey,String[] condition,String customer);



	/**
	 * 新規顧客単価平均
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(srFirstUnitTotal, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sr_first_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sr_first_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sr_first_unit_total_den, 0) AS decimal), 1) END AS srFirstUnitTotal /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sr_first_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sr_first_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sr_first_unit_total_den, 0) AS decimal), 1) END AS srFirstUnitTotal /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sr_first_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sr_first_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sr_first_unit_total_den, 0) AS decimal), 1) END AS srFirstUnitTotal /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sr_first_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sr_first_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sr_first_unit_total_den, 0) AS decimal), 1) END AS srFirstUnitTotal /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
	)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectSrFirstUnitTotalAvg(SalesSKey skey,String[] condition,String customer);

	/**
	 * 新規顧客一人当たり注文数
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(srFirstAmount, 0 ) as srFirstAmount "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sr_first_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sr_first_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sr_first_unit_amount_den, 0) AS decimal), 1) END AS srFirstAmount, CASE WHEN COALESCE(qst.mens_sr_first_unit_amount_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sr_first_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sr_first_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sr_first_unit_amount_den, 0) AS decimal), 1) END AS srFirstAmount, CASE WHEN COALESCE(qst.wemens_sr_first_unit_amount_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sr_first_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sr_first_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sr_first_unit_amount_den, 0) AS decimal), 1) END AS srFirstAmount, CASE WHEN COALESCE(qst.other_sr_first_unit_amount_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sr_first_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sr_first_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sr_first_unit_amount_den, 0) AS decimal), 1) END AS srFirstAmount, CASE WHEN COALESCE(qst.alls_sr_first_unit_amount_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "
		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSrFirstAmount( SalesSKey skey,String[] condition,String customer);

	/**
	 * 新規顧客一人当たり注文数平均
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(srFirstAmount, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sr_first_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sr_first_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sr_first_unit_amount_den, 0) AS decimal), 1) END AS srFirstAmount /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sr_first_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sr_first_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sr_first_unit_amount_den, 0) AS decimal), 1) END AS srFirstAmount /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sr_first_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sr_first_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sr_first_unit_amount_den, 0) AS decimal), 1) END AS srFirstAmount /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sr_first_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sr_first_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sr_first_unit_amount_den, 0) AS decimal), 1) END AS srFirstAmount /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
		)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectSrFirstAmountAvg( SalesSKey skey,String[] condition,String customer);


	/**
	 * リピート顧客客数
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(srRepeaterHeadCount, 0 ) as srRepeaterHeadCount "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ qst.mens_sr_repeater_head_count AS srRepeaterHeadCount, CASE WHEN COALESCE(qst.mens_sr_repeater_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sr_repeater_head_count AS srRepeaterHeadCount, CASE WHEN COALESCE(qst.wemens_sr_repeater_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == 9*/ qst.other_sr_repeater_head_count AS srRepeaterHeadCount, CASE WHEN COALESCE(qst.other_sr_repeater_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == null*/ qst.alls_sr_repeater_head_count AS srRepeaterHeadCount, CASE WHEN COALESCE(qst.alls_sr_repeater_head_count, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "

	)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSrRepeaterHeadCount(SalesSKey skey,String[] condition,String customer);

	/**
	 * リピート顧客客数平均
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(srRepeaterHeadCount, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ qst.mens_sr_repeater_head_count AS srRepeaterHeadCount /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sr_repeater_head_count AS srRepeaterHeadCount /*END*/ "+
			"/*IF customer == 9*/ qst.other_sr_repeater_head_count AS srRepeaterHeadCount /*END*/ "+
			"/*IF customer == null*/ qst.alls_sr_repeater_head_count AS srRepeaterHeadCount /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
	)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectSrRepeaterHeadCountAvg(SalesSKey skey,String[] condition,String customer);

	/**
	 * リピート顧客売上
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(srSalRepeaterTotal, 0 ) as srSalRepeaterTotal "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ qst.mens_sr_repeater_total AS srSalRepeaterTotal, CASE WHEN COALESCE(qst.mens_sr_repeater_total, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sr_repeater_total AS srSalRepeaterTotal, CASE WHEN COALESCE(qst.wemens_sr_repeater_total, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == 9*/ qst.other_sr_repeater_total AS srSalRepeaterTotal, CASE WHEN COALESCE(qst.other_sr_repeater_total, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			"/*IF customer == null*/ qst.alls_sr_repeater_total AS srSalRepeaterTotal, CASE WHEN COALESCE(qst.alls_sr_repeater_total, 0 ) != 0 THEN true ELSE false END AS salFlg  /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "
	)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSrSalRepeaterTotal(SalesSKey skey,String[] condition,String customer);

	/**
	 * リピート顧客売上平均
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(srSalRepeaterTotal, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ qst.mens_sr_repeater_total AS srSalRepeaterTotal /*END*/ "+
			"/*IF customer == 2*/ qst.wemens_sr_repeater_total AS srSalRepeaterTotal /*END*/ "+
			"/*IF customer == 9*/ qst.other_sr_repeater_total AS srSalRepeaterTotal /*END*/ "+
			"/*IF customer == null*/ qst.alls_sr_repeater_total AS srSalRepeaterTotal /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
	)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectSrSalRepeaterTotalAvg(SalesSKey skey,String[] condition,String customer);

	/**
	 * リピート顧客単価
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(srRepeaterUnitTotal, 0 ) as srRepeaterUnitTotal "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sr_repeater_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sr_repeater_unit_total_den, 0) AS decimal), 1) END AS srRepeaterUnitTotal, CASE WHEN COALESCE(qst.mens_sr_repeater_unit_total_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sr_repeater_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sr_repeater_unit_total_den, 0) AS decimal), 1) END AS srRepeaterUnitTotal, CASE WHEN COALESCE(qst.wemens_sr_repeater_unit_total_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sr_repeater_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sr_repeater_unit_total_den, 0) AS decimal), 1) END AS srRepeaterUnitTotal, CASE WHEN COALESCE(qst.other_sr_repeater_unit_total_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sr_repeater_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sr_repeater_unit_total_den, 0) AS decimal), 1) END AS srRepeaterUnitTotal, CASE WHEN COALESCE(qst.alls_sr_repeater_unit_total_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "
	)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSrRepeaterUnitTotal(SalesSKey skey,String[] condition,String customer);



	/**
	 * リピート顧客単価平均
	 * @author shimajiri;2011/01/10
	 * @param skey
	 * @param costomerKbn
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(srRepeaterUnitTotal, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sr_repeater_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sr_repeater_unit_total_den, 0) AS decimal), 1) END AS srRepeaterUnitTotal /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sr_repeater_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sr_repeater_unit_total_den, 0) AS decimal), 1) END AS srRepeaterUnitTotal /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sr_repeater_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sr_repeater_unit_total_den, 0) AS decimal), 1) END AS srRepeaterUnitTotal /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sr_repeater_unit_total_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sr_repeater_unit_total_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sr_repeater_unit_total_den, 0) AS decimal), 1) END AS srRepeaterUnitTotal /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
	)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectSrRepeaterUnitTotalAvg(SalesSKey skey,String[] condition,String customer);

	/**
	 * リピート顧客一人当たり注文数
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"weekCd, " +
			"openDate, " +
			"weekText, " +
			"salFlg, " +
			"COALESCE(srRepeaterAmount, 0 ) as srRepeaterAmount "+
			"from ( " +
			"select " +
			"ods.weekCd AS weekCd, " +
			"ods.openDate AS openDate, " +
			"ods.weekText AS weekText, " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sr_repeater_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sr_repeater_unit_amount_den, 0) AS decimal), 1) END AS srRepeaterAmount, CASE WHEN COALESCE(qst.mens_sr_repeater_unit_amount_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sr_repeater_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sr_repeater_unit_amount_den, 0) AS decimal), 1) END AS srRepeaterAmount, CASE WHEN COALESCE(qst.wemens_sr_repeater_unit_amount_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sr_repeater_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sr_repeater_unit_amount_den, 0) AS decimal), 1) END AS srRepeaterAmount, CASE WHEN COALESCE(qst.other_sr_repeater_unit_amount_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sr_repeater_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sr_repeater_unit_amount_den, 0) AS decimal), 1) END AS srRepeaterAmount, CASE WHEN COALESCE(qst.alls_sr_repeater_unit_amount_den, 0 ) != 0 THEN true ELSE false END AS salFlg /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 " +
			"ORDER BY openDate ASC "
		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesTrendTotalDto> selectSrRepeaterAmount( SalesSKey skey,String[] condition,String customer);

	/**
	 * リピート顧客一人当たり注文数平均
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"select " +
			"avg( COALESCE(srRepeaterAmount, 0 ) )"+
			"from ( " +
			"select " +
			"/*IF customer == 1*/ CASE WHEN COALESCE(qst.mens_sr_repeater_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.mens_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.mens_sr_repeater_unit_amount_den, 0) AS decimal), 1) END AS srRepeaterAmount /*END*/ "+
			"/*IF customer == 2*/ CASE WHEN COALESCE(qst.wemens_sr_repeater_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.wemens_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.wemens_sr_repeater_unit_amount_den, 0) AS decimal), 1) END AS srRepeaterAmount /*END*/ "+
			"/*IF customer == 9*/ CASE WHEN COALESCE(qst.other_sr_repeater_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.other_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.other_sr_repeater_unit_amount_den, 0) AS decimal), 1) END AS srRepeaterAmount /*END*/ "+
			"/*IF customer == null*/ CASE WHEN COALESCE(qst.alls_sr_repeater_unit_amount_den, 0 ) = 0 THEN 0 ELSE round(CAST(COALESCE(qst.alls_sr_repeater_unit_amount_mol, 0) AS decimal) / CAST(COALESCE(qst.alls_sr_repeater_unit_amount_den, 0) AS decimal), 1) END AS srRepeaterAmount /*END*/ "+
			SELECT_SUMSALHEADCOUNT_FOR_GRAPH +
    		") as t1 "
		)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectSrRepeaterAmountAvg( SalesSKey skey,String[] condition,String customer);

}
