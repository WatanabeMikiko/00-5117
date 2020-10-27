/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * サービス権限情報DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=ServiceFuncInfoDto.class)
public interface ServiceFuncInfoDao {

	/**
	 * 会社コードによる検索
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			" SELECT " +
			"    s.service_cd " +
			"  , s.service_name " +
			"  , pm.param_value AS explain " +
			" FROM " +
			"  service s " +
			" LEFT OUTER JOIN param_mast pm ON " +
			"  pm.param_cd = 'hmma00105.service.notes.' || s.service_cd  " +
			" WHERE " +
			"  EXISTS ( " +
			"   SELECT " +
			"    'X' " +
			"   FROM " +
			"    kounyu_service ks " +
			"   WHERE " +
			"    s.service_cd = ks.service_cd " +
			"   AND NOT EXISTS ( " +
			"     SELECT " +
			"      'X' " +
			"     FROM " +
			"      exclude_kounyu_service eks " +
			"     WHERE " +
			"      ks.company_cd = eks.company_cd " +
			"     AND ks.service_cd = eks.service_cd " +
			"    ) " +
			"   AND company_cd = /*companyCd*/ " +
			"  ) " +
			" ORDER BY " +
			"   cast(s.service_cd as int) asc "
			)
	@Arguments( { "companyCd" } )
	public List<ServiceFuncInfoDto> selectByComapnyCd(Integer companyCd);
}
