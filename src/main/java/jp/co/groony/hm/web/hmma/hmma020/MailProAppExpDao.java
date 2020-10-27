/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma020;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * ジョイントメールアプリ拡張DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailProAppExpDto.class)
public interface MailProAppExpDao {


	/**
	 * 会社コードで取得
	 * @return
	 * @author ootsubo
	 */
	@Query(
			"company_cd = /*companyCd*/ " +
			"AND " +
			"mpa_comp_del_flg = false " +
			"ORDER BY " +
				"mpa_no asc "
		)
	@Arguments( { "companyCd" })
	public List<MailProAppExpDto> selectByCompanyCd(Integer companyCd);
}
