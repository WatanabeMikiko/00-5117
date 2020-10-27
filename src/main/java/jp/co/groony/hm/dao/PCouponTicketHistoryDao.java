/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dao/PCouponTicketHistoryDao.java,v 1.1 2010/09/02 05:47:52 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/09/02 05:47:52 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.PCouponTicketHistoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 発行クーポン券利用履歴DAO
 * 
 * @author kakuta
 */
@S2Dao(bean=PCouponTicketHistoryDto.class)
public interface PCouponTicketHistoryDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public PCouponTicketHistoryDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param pctPrintCouponNo
	 * @param pctPrintCouponHistoryNo
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "term_id", "pct_print_coupon_no",
			"pct_print_coupon_history_no" })
	public PCouponTicketHistoryDto selectById(Integer companyCd,
			Integer officeCd, String termId, Integer pctPrintCouponNo,
			Integer pctPrintCouponHistoryNo);

	/**
	 * 利用区分を取得
	 * 
	 * @param companyCd			会社コード
	 * @param officeCd			オフィスコード
	 * @param termId			端末ID
	 * @param pctPrintCouponNo	発行クーポン番号
	 * @return 利用区分
	 */
	@Sql(
			"SELECT " +
				"pcth1.pct_use_kbn " +
			"FROM " +
				"p_coupon_ticket_history pcth1 INNER JOIN " +
	             "( SELECT company_cd, " +
	                      "office_cd, " +
	                      "term_id, " +
	                      "pct_print_coupon_no, " +
	                      "MAX(pct_print_coupon_history_no) as pct_print_coupon_history_no " +
	               "FROM p_coupon_ticket_history " +
	              "WHERE company_cd = /*companyCd*/ " +
	                "AND office_cd = /*officeCd*/ " +
	                "AND term_id = /*termId*/ " +
	                "AND pct_print_coupon_no =  /*pctPrintCouponNo*/ " +
	           "GROUP BY company_cd, office_cd, term_id, pct_print_coupon_no ) pcth2 " +
	                 "ON pcth1.company_cd = pcth2.company_cd " +
	                "AND pcth1.office_cd = pcth2.office_cd " +
	                "AND pcth1.term_id = pcth2.term_id " +
	                "AND pcth1.pct_print_coupon_no = pcth2.pct_print_coupon_no " +
	                "AND pcth1.pct_print_coupon_history_no = pcth2.pct_print_coupon_history_no" )
	@Arguments( { "companyCd", "officeCd", "termId", "pctPrintCouponNo" })
	public String selectPctUseKbn(
			Integer companyCd, Integer officeCd, String termId, Integer pctPrintCouponNo);	
	
	/**
	 * @author kakuta
	 * 
	 * @param dto
	 * @return
	 */
	public int insert(PCouponTicketHistoryDto dto);

	/**
	 * @author kakuta
	 * 
	 * @param dto
	 * @return
	 */
	public int update(PCouponTicketHistoryDto dto);

	/**
	 * @author kakuta
	 * 
	 * @param dto
	 * @return
	 */
	public int delete(PCouponTicketHistoryDto dto);

}
