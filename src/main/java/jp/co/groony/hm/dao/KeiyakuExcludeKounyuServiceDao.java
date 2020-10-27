/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KeiyakuExcludeKounyuServiceDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KeiyakuExcludeKounyuServiceDto.class)
public interface KeiyakuExcludeKounyuServiceDao {

	/**
	 * @return
	 */
	public KeiyakuExcludeKounyuServiceDto[] selectAll();

	/**
	 * @param khCd
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 */
	@Arguments({ "kh_cd", "company_cd", "service_cd" })
	public KeiyakuExcludeKounyuServiceDto selectById(Integer khCd,
			Integer companyCd, String serviceCd);

	/**
	 * @param keiyakuExcludeKounyuServiceDto
	 * @return
	 */
	public int insert(
			KeiyakuExcludeKounyuServiceDto keiyakuExcludeKounyuServiceDto);

	/**
	 * @param keiyakuExcludeKounyuServiceDto
	 * @return
	 */
	public int update(
			KeiyakuExcludeKounyuServiceDto keiyakuExcludeKounyuServiceDto);

	/**
	 * @param keiyakuExcludeKounyuServiceDto
	 * @return
	 */
	public int delete(
			KeiyakuExcludeKounyuServiceDto keiyakuExcludeKounyuServiceDto);

	/**
	 * 除外サービスの削除
	 * @return
	 */
	@Sql(
		"delete from keiyaku_exclude_kounyu_service " +
        "where kh_cd = /*khCd*/"
	)
	@Arguments({"khCd"})
	public int deleteByKhCd(Integer khCd);

	/**
	 * 除外サービスの取得
	 * @return
	 */
	@Sql(
        "select * from keiyaku_exclude_kounyu_service " +
        "where kh_cd = /*khCd*/ " +
        "order by service_cd"
	)
	@Arguments({"khCd"})
	public List<KeiyakuExcludeKounyuServiceDto> selectByKhCd(Integer khCd);

}
