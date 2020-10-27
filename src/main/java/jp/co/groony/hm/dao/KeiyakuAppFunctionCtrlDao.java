/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KeiyakuAppFunctionCtrlDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KeiyakuAppFunctionCtrlDto.class)
public interface KeiyakuAppFunctionCtrlDao {

	/**
	 * @return
	 */
	public KeiyakuAppFunctionCtrlDto[] selectAll();

	/**
	 * @param khCd
	 * @param companyCd
	 * @param appFunctionCd
	 * @return
	 */
	@Arguments({ "kh_cd", "company_cd", "app_function_cd" })
	public KeiyakuAppFunctionCtrlDto selectById(Integer khCd,
			Integer companyCd, String appFunctionCd);

	/**
	 * @param keiyakuAppFunctionCtrlDto
	 * @return
	 */
	public int insert(KeiyakuAppFunctionCtrlDto keiyakuAppFunctionCtrlDto);

	/**
	 * @param keiyakuAppFunctionCtrlDto
	 * @return
	 */
	public int update(KeiyakuAppFunctionCtrlDto keiyakuAppFunctionCtrlDto);

	/**
	 * @param keiyakuAppFunctionCtrlDto
	 * @return
	 */
	public int delete(KeiyakuAppFunctionCtrlDto keiyakuAppFunctionCtrlDto);

	/**
	 * 有効機能の削除
	 * @return
	 */
	@Sql(
		"delete from keiyaku_app_function_ctrl " +
        "where kh_cd = /*khCd*/"
	)
	@Arguments({"khCd"})
	public int deleteByKhCd(Integer khCd);

	/**
	 * 有効機能の取得
	 * @return
	 */
	@Sql(
        "select * from keiyaku_app_function_ctrl " +
        "where kh_cd = /*khCd*/ " +
        "order by app_function_cd"
	)
	@Arguments({"khCd"})
	public List<KeiyakuAppFunctionCtrlDto> selectByKhCd(Integer khCd);

}
