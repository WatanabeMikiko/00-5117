/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AppFunctionCtrlDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=AppFunctionCtrlDto.class)
public interface AppFunctionCtrlDao {

	/**
	 * @return
	 */
	public AppFunctionCtrlDto[] selectAll();

	/**
	 * @param companyCd
	 * @param appFunctionCd
	 * @return
	 */
	@Arguments({ "company_cd", "app_function_cd" })
	public AppFunctionCtrlDto selectById(Integer companyCd, String appFunctionCd);

	/**
	 * @param appFunctionCtrlDto
	 * @return
	 */
	public int insert(AppFunctionCtrlDto appFunctionCtrlDto);

	/**
	 * @param appFunctionCtrlDto
	 * @return
	 */
	public int update(AppFunctionCtrlDto appFunctionCtrlDto);

	/**
	 * @param appFunctionCtrlDto
	 * @return
	 */
	public int delete(AppFunctionCtrlDto appFunctionCtrlDto);

	/**
	 * 有効機能の取得
	 * @return
	 */
	@Sql(
        "select * from app_function_ctrl " +
        "where company_cd = /*companyCd*/ " +
        "order by app_function_cd"
	)
	@Arguments({"companyCd"})
	public List<AppFunctionCtrlDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 有効機能の削除
	 * @return
	 */
	@Sql(
		"delete from app_function_ctrl " +
        "where company_cd = /*companyCd*/"
	)
	@Arguments({"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * 有効機能の登録
	 * @return
	 */
	@Sql(

        "insert into app_function_ctrl ( " +
        "company_cd, " +
        "app_function_cd, " +
        "reg_user, " +
        "reg_date, " +
        "upd_user, " +
        "upd_date) " +
        "select " +
        "company_cd, " +
        "app_function_cd, " +
        "'" + HmConst.BATCH_SYSTEM_USERID + "', " +
        "current_timestamp, " +
        "'" + HmConst.BATCH_SYSTEM_USERID + "', " +
        "current_timestamp " +
        "from " +
        "keiyaku_app_function_ctrl " +
        "where kh_cd = /*khCd*/"
	)
	@Arguments({"khCd"})
	public int insertByKhCd(Integer khCd);

}
