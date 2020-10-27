/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ExcludeKounyuServiceDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ExcludeKounyuServiceDto.class)
public interface ExcludeKounyuServiceDao {

	/**
	 * @return
	 */
	public ExcludeKounyuServiceDto[] selectAll();

	/**
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 */
	@Arguments({ "company_cd", "service_cd" })
	public ExcludeKounyuServiceDto selectById(Integer companyCd,
			String serviceCd);

	/**
	 * @param excludeKounyuServiceDto
	 * @return
	 */
	public int insert(ExcludeKounyuServiceDto excludeKounyuServiceDto);

	/**
	 * @param excludeKounyuServiceDto
	 * @return
	 */
	public int update(ExcludeKounyuServiceDto excludeKounyuServiceDto);

	/**
	 * @param excludeKounyuServiceDto
	 * @return
	 */
	public int delete(ExcludeKounyuServiceDto excludeKounyuServiceDto);

	/**
	 * 除外サービスの登録
	 * @return
	 */
	@Sql(

        "insert into exclude_kounyu_service ( " +
        "company_cd, " +
        "service_cd, " +
        "reg_user, " +
        "reg_date, " +
        "upd_user, " +
        "upd_date) " +
        "select " +
        "company_cd, " +
        "service_cd, " +
        "'" + HmConst.BATCH_SYSTEM_USERID + "', " +
        "current_timestamp, " +
        "'" + HmConst.BATCH_SYSTEM_USERID + "', " +
        "current_timestamp " +
        "from " +
        "keiyaku_exclude_kounyu_service " +
        "where kh_cd = /*khCd*/"
	)
	@Arguments({"khCd"})
	public int insertByKhCd(Integer khCd);


	/**
	 * 除外サービスの削除
	 * @return
	 */
	@Sql(
		"delete from exclude_kounyu_service " +
        "where company_cd = /*companyCd*/"
	)
	@Arguments({"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);
}
