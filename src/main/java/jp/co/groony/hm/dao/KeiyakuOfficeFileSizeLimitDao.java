/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KeiyakuOfficeFileSizeLimitDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 店舗ファイル容量制限（契約報告）
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KeiyakuOfficeFileSizeLimitDto.class)
public interface KeiyakuOfficeFileSizeLimitDao {


	/**
	 * 店舗ごとのファイル容量制限サイズを取得
	 * 契約時に存在した店舗と契約後に追加された店舗をunion
	 *
	 * 契約後に削除された店舗も含む
	 *
	 * @param companyCd
	 * @param khCd
	 * @return
	 */
	@Sql(
        "select " +
        "kl.company_cd, " +
        "kl.office_cd, " +
        "o.of_name, " +
        "kl.size_limit, " +
        "kl.size_limit as pre_size_limit " +
        "from keiyaku_office_file_size_limit kl " +
        "inner join office_of_period o " +
        "on (kl.company_cd = o.company_cd and kl.office_cd = o.office_cd and " +
        "to_char(kl.upd_date, 'yyyymmdd') between to_char(o.op_start_date, 'yyyymmdd') and to_char(o.op_end_date, 'yyyymmdd')) " +
        "where kl.company_cd = /*companyCd*/ and kl.kh_cd = /*khCd*/ " +
        "union " +
        "select " +
        "o.company_cd, " +
        "o.office_cd, " +
        "o.of_name, " +
        HmConst.SIZE_LIMIT_DEFAULT_STR + " as size_limit, " +
        HmConst.SIZE_LIMIT_DEFAULT_STR + " as pre_size_limit " +
        "from office o " +
        "where " +
        "o.company_cd = /*companyCd*/ " +
        "and not exists " +
        "(select 1 from keiyaku_office_file_size_limit kl where kl.company_cd = /*companyCd*/ and kl.kh_cd = /*khCd*/ and o.company_cd = kl.company_cd and o.office_cd = kl.office_cd) " +
        "order by 2"
			)
	@Arguments( { "companyCd","khCd" } )
	public List<KeiyakuOfficeFileSizeLimitDto> selectByKhCd(Integer companyCd, Integer khCd);

	/**
	 * 店舗ごとのファイル容量制限サイズを取得
	 *
	 * 存在する店舗のみ
	 *
	 * @param companyCd
	 * @param khCd
	 * @return
	 */
	@Sql(
        "select " +
        "o.company_cd, " +
        "o.office_cd, " +
        "o.of_name, " +
        "case when kl.size_limit is not null then kl.size_limit else " + HmConst.SIZE_LIMIT_DEFAULT_STR + " end as size_limit, " +
        "case when kl.size_limit is not null then kl.size_limit else " + HmConst.SIZE_LIMIT_DEFAULT_STR + " end as pre_size_limit " +
        "from office o " +
        "left outer join keiyaku_office_file_size_limit kl " +
        "on (o.company_cd = kl.company_cd and o.office_cd = kl.office_cd and kl.kh_cd = /*khCd*/) " +
        "where o.company_cd = /*companyCd*/ " +
        "order by o.office_cd"
			)
	@Arguments( { "companyCd","khCd" } )
	public List<KeiyakuOfficeFileSizeLimitDto> selectExistsOfficeByKhCd(Integer companyCd, Integer khCd);

	/**
	 * @param keiyakuOfficeFileSizeLimitDto
	 * @return
	 */
	public int insert(
			KeiyakuOfficeFileSizeLimitDto keiyakuOfficeFileSizeLimitDto);

	/**
	 * @param keiyakuOfficeFileSizeLimitDto
	 * @return
	 */
	public int insertBatch(List<KeiyakuOfficeFileSizeLimitDto> keiyakuOfficeFileSizeLimitDtoList);

	/**
	 * @param keiyakuOfficeFileSizeLimitDto
	 * @return
	 */
	public int update(
			KeiyakuOfficeFileSizeLimitDto keiyakuOfficeFileSizeLimitDto);

	/**
	 * @param keiyakuOfficeFileSizeLimitDto
	 * @return
	 */
	public int delete(
			KeiyakuOfficeFileSizeLimitDto keiyakuOfficeFileSizeLimitDto);

	/**
	 * 契約報告コードで削除
	 *
	 * @param companyCd
	 * @param khCd
	 * @return
	 */
	@Sql(
        "delete from keiyaku_office_file_size_limit where company_cd = /*companyCd*/ and kh_cd = /*khCd*/"
			)
	@Arguments( { "companyCd","khCd" } )
	public int deleteByKhCd(Integer companyCd, Integer khCd);


}
