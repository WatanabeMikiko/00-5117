/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 入客数データ情報DAO
 * (時間帯別合計、最大)
 * @author shirokawa
 *
 */
@S2Dao(bean=SalesHeadCountDto.class)
public interface SalesHeadCountDao {
	
	/**
	 * 時間帯別最大・平均入客数取得
	 * @param 
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sal.timely,SUM(sal.headCount) AS head_cnt_sum,MAX(sal.headCount) AS head_cnt_max " +
			"FROM (" +
				"SELECT " +
					"sal_open_date,to_char(sal_sales_date,'hh24') AS timely,COALESCE(sum(sal_head_count),0) AS headCount " +
				"FROM " +
					"sales " +
				"WHERE " +
					"company_cd = /*companyCd*/ AND " +
					"office_cd = /*officeCd*/ AND " +
					"sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
					"sal_week_cd = /*weekCd*/ AND " +
					"sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
				"GROUP BY " +
					"sal_open_date,timely " +
			") sal " +
			"GROUP BY " +
				"sal.timely "
		)
	@Arguments( { "companyCd" , "officeCd" , "staTime" , "endTime" , "weekCd" })
	public List<SalesHeadCountDto> selectTimelyHeadCount(Integer companyCd,Integer officeCd,Timestamp staTime,Timestamp endTime,String weekCd);
	
	/**
	 * 曜日別最大・平均入客数取得（最大時間帯）
	 * @param 
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tsal.sal_week_cd AS week_cd,MAX(tsal.head_cnt_sum) AS head_cnt_sum,MAX(tsal.head_cnt_max) AS head_cnt_max " +
			"FROM (" +
				"SELECT " +
					"sal.sal_week_cd,sal.timely,SUM(sal.headCount) AS head_cnt_sum,MAX(sal.headCount) AS head_cnt_max " +
				"FROM (" +
					"SELECT " +
						"sal_week_cd,sal_open_date,to_char(sal_sales_date,'hh24') AS timely,COALESCE(sum(sal_head_count),0) AS headCount " +
					"FROM " +
						"sales " +
					"WHERE " +
						"company_cd = /*companyCd*/ AND " +
						"office_cd = /*officeCd*/ AND " +
						"sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
					"GROUP BY " +
						"sal_week_cd,sal_open_date,timely " +
				") sal " +
				"GROUP BY " +
					"sal.sal_week_cd,sal.timely " +
			") tsal " +
			"GROUP BY " +
				"tsal.sal_week_cd "
		)
	@Arguments( { "companyCd" , "officeCd" , "staTime" , "endTime" })
	public List<SalesHeadCountDto> selectWeekHeadCount(Integer companyCd,Integer officeCd,Timestamp staTime,Timestamp endTime);
	
	/**
	 * 参照期間内の曜日数取得
	 * @param sdate		[必須] 参照開始日　
	 * @param edate		[必須]　参照終了日
	 * @param weekCd	[必須]　日：1　月：2　火：3　水：4　木：5　金：6　土：7
	 * @return 曜日数
	 */
	@Sql(	"SELECT " +
				"WEEKCOUNT( /*sdate*/, /*edate*/, /*weekCd*/ )" )
	@Arguments( { "sdate", "edate", "weekCd" })
	public Integer selectWeekCount( Timestamp sdate, Timestamp edate, Integer weekCd );
	
}
