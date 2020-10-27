/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.AccountingYearDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 開始期DAO
 * @author shimajiri;2010/08/03
 *
 */
@S2Dao(bean=AccountingYearDto.class)
public interface AccountingYearDao {

	/**
	 * 全件検索
	 * @author shimajiri;2010/08/03
	 * @return
	 */
	public List<AccountingYearDto> selectAll();

	/**
	 * 主キー検索
	 * @author shimajiri;2010/08/03
	 * @param companyCd
	 * @return
	 */
	@Arguments("company_cd")
	public AccountingYearDto selectById(int companyCd);

	/**
	 * 登録
	 * @author shimajiri;2010/08/03
	 * @param dto
	 * @return
	 */
	public int insert(AccountingYearDto dto);

	/**
	 * 更新
	 * @author shimajiri;2010/08/03
	 * @param dto
	 * @return
	 */
	public int update(AccountingYearDto dto);

	/**
	 * 削除
	 * @author shimajiri;2010/08/03
	 * @param dto
	 * @return
	 */
	public int delete(AccountingYearDto dto);

}
