/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dao/OrderFormDao.java,v 1.1 2010/06/17 08:21:51 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:51 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.OrderFormDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 注文テーブル
 *
 * @author kakuta
 */
@S2Dao(bean=OrderFormDto.class)
public interface OrderFormDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public OrderFormDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param orderNo
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "order_no" })
	public OrderFormDto selectById(Integer companyCd, Integer officeCd,
			Integer orderNo);


	/**
	 * テーブルNOをキーに注文情報を取得する。
	 *
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param tableNo
	 * @return OrderFormDto
	 */
	@Sql(
			"SELECT " +
				"of.*, " +
				"true as preOrderFlag " +
			"FROM " +
				"order_form of " +
			"WHERE " +
				"of.company_cd = /*companyCd*/ " +
			"AND " +
				"of.office_cd = /*officeCd*/ " +
			"AND " +
				"of.table_no = /*tableNo*/ " +
			"AND " +
				"(of.check_out_flag = false or of.check_out_flag is null) "
	)
	@Arguments( { "companyCd", "officeCd", "tableNo" })
	public OrderFormDto selectByTableNo(Integer companyCd, Integer officeCd, String tableNo);

	/**
	 * @author kakuta
	 *
	 * @param form
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("orderNo")
	public int insert(OrderFormDto form);

	/**
	 * @author kakuta
	 *
	 * @param form
	 * @return
	 */
	public int update(OrderFormDto form);

	/**
	 * @author kakuta
	 *
	 * @param form
	 * @return
	 */
	public int delete(OrderFormDto form);

	/**
	 * 注文番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('order_form_order_no_seq') AS SEQ")
	public Integer getCurrvalOrderNoSeq();

	/**
	 * 注文番号シーケンスネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('order_form_order_no_seq') AS SEQ")
	public Integer getNextvalOrderNoSeq();
}
