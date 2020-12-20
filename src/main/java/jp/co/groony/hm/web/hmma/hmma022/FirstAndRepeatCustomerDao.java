package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;

/**
 * 新規・リピート分析Dao
 * @author y.matsuura
 *
 */
@S2Dao(bean=FirstAndRepeatCustomerDto.class)
public interface FirstAndRepeatCustomerDao {

	@Sql(
			"SELECT DISTINCT " +
					"tenpo.company_cd," +
					"hu.ha_user_id AS tantou_id," +
					"hu.ha_user_name AS tantou_name " +
				"FROM ( " +
					"SELECT DISTINCT " +
						"tg1.company_cd AS company_cd, " +
						"tg1.tenpo_group_no AS tenpo_group_no, " +
						"tg1.tenpo_group_kbn AS tenpo_group_kbn, " +
						"tgm1.office_cd AS office_cd, " +
						"tg1.tenpo_group_name AS tenpo_group_name " +
					"FROM tenpo_group tg1 " +

					"INNER JOIN tenpo_group_mapping tgm1 " +
					"ON tgm1.company_cd=/*companyCd*/ " +
					"AND tg1.company_cd=tgm1.company_cd " +
					"AND tg1.tenpo_group_no=tgm1.tenpo_group_no " +
					"/*IF tenpoGroupNo!= 0 */" +
					"AND (tgm1.tenpo_group_no = /*tenpoGroupNo*/ " +
						"OR tgm1.tenpo_group_no = ( " +
						"SELECT tenpo_group_no " +
						"FROM tenpo_group " +
						"WHERE company_cd=/*companyCd*/ " +
						"AND tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ALL + "'))" +
					"/*END*/ " +
				") tenpo " +
				"join hansoku_user hu " +
				"ON " +
				"tenpo.company_cd = hu.company_cd " +
				"AND tenpo.tenpo_group_no = hu.tenpo_group_no " +
				"WHERE " +
					"hu.reservation_capacity >= 1 "
			)
	@Arguments({ "companyCd", "tenpoGroupNo"})
	public List<FirstAndRepeatCustomerDto> selectHansokuUser(Integer companyCd, Integer tenpoGroupNo);


}