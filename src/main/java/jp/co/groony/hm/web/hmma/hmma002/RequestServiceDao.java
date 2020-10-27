/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;


import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author ikemoto
 *
 */
@S2Dao(bean=RequestServiceDto.class)
public interface RequestServiceDao {


	/**
	 * 契約済アプリケーションの取得
	 * （顧客管理以外）
	 * @return
	 */
	@Sql(
        "SELECT " +
        "SC.SERVICE_CAT_CD, " +
        "SC.SERVICE_CAT_NAME, " +
        "S.SERVICE_CD, " +
        "S.SERVICE_NAME " +
        "FROM " +
        "KOUNYU_SERVICE KS, " +
        "SERVICE S, " +
        "SERVICE_CATEGORY SC, " +
        "SERVICE_MAPPING SM " +
        "WHERE " +
        "KS.COMPANY_CD = /*companyCd*/ " +
		"and not exists (select 1 from exclude_kounyu_service eks where " +
		"eks.company_cd = ks.company_cd and eks.service_cd = ks.service_cd) " +
        "AND KS.SERVICE_CD = SM.SERVICE_CD " +
        "AND KS.SERVICE_CD = S.SERVICE_CD " +
        "AND SM.SERVICE_CAT_CD = SC.SERVICE_CAT_CD " +
        "AND SC.SERVICE_KBN = '1' " +
        "AND S.SERVICE_CD != '6' " +
        "ORDER BY SC.SERVICE_CAT_CD, S.SERVICE_CD"
		)
	@Arguments( { "companyCd" })
	public List<RequestServiceDto> selectContract(Integer companyCd);

	/**
	 * 未契約アプリケーションの取得
	 * @return
	 */
	@Sql(
        "SELECT " +
        "SC.SERVICE_CAT_CD, " +
        "SC.SERVICE_CAT_NAME, " +
        "S.SERVICE_CD, " +
        "S.SERVICE_NAME " +
        "FROM " +
        "SERVICE S, " +
        "SERVICE_CATEGORY SC, " +
        "(SELECT " +
        "* " +
        "FROM " +
        "SERVICE_MAPPING " +
        "WHERE " +
        "SERVICE_CD NOT IN ( " +
        "SELECT " +
        "SERVICE_CD " +
        "FROM " +
        "KOUNYU_SERVICE " +
        "WHERE " +
        "COMPANY_CD = /*companyCd*/)) SM " +
        "WHERE " +
        "SM.SERVICE_CAT_CD = SC.SERVICE_CAT_CD " +
		"and not exists (select 1 from exclude_kounyu_service eks where " +
		"eks.company_cd = /*companyCd*/ and eks.service_cd = s.service_cd) " +
        "AND SM.SERVICE_CD = S.SERVICE_CD " +
        "ORDER BY SC.SERVICE_CAT_CD, S.SERVICE_CD"
		)
	@Arguments( { "companyCd" })
	public List<RequestServiceDto> selectNotContract(Integer companyCd);
}
