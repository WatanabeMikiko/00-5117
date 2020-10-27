/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KounyuOfficeFileSizeLimitDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 店舗ファイル容量制限（購入）
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KounyuOfficeFileSizeLimitDto.class)
public interface KounyuOfficeFileSizeLimitDao {

	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"select * from kounyu_office_file_size_limit where company_cd = /*companyCd*/ and office_cd = /*officeCd*/"
		)
	@Arguments({ "companyCd","officeCd" })
	public KounyuOfficeFileSizeLimitDto selectByKey(Integer companyCd, Integer officeCd);

	/**
	 * 店舗グループマッピングと紐付け店舗グループNOにより取得
	 * @return
	 */
	@Sql(
		"SELECT " +
            "o.company_cd, " +
            "o.office_cd, " +
			"o.of_name, " +
			"case when kl.size_limit is not null then kl.size_limit else " + HmConst.SIZE_LIMIT_DEFAULT_STR + " end as size_limit, " +
			"case when kl.size_limit is not null then kl.size_limit else " + HmConst.SIZE_LIMIT_DEFAULT_STR + " end as pre_size_limit " +
		"FROM " +
			"office o " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"o.office_cd = tgm.office_cd " +
        "left outer join " +
        "kounyu_office_file_size_limit kl " +
        "on (o.company_cd = kl.company_cd and o.office_cd = kl.office_cd) " +
		"WHERE " +
			"o.company_cd = /*companyCd*/ " +
		"AND " +
			"tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
		"ORDER BY " +
			"of_sort_no, office_cd"
		)
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public List<KounyuOfficeFileSizeLimitDto> selectByTenpoGroupNo(int companyCd, int tenpoGroupNo);


	/**
	 * @param kounyuOfficeFileSizeLimitDto
	 * @return
	 */
	public int insert(KounyuOfficeFileSizeLimitDto kounyuOfficeFileSizeLimitDto);

	/**
	 * @param kounyuOfficeFileSizeLimitDto
	 * @return
	 */
	public int update(KounyuOfficeFileSizeLimitDto kounyuOfficeFileSizeLimitDto);

	/**
	 * @param kounyuOfficeFileSizeLimitDto
	 * @return
	 */
	public int delete(KounyuOfficeFileSizeLimitDto kounyuOfficeFileSizeLimitDto);

	/**
	 * 店舗ファイル容量制限の削除
	 * @return
	 */
	@Sql(
		"delete from kounyu_office_file_size_limit " +
        "where company_cd = /*companyCd*/"
	)
	@Arguments({"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * 店舗ファイル容量制限の登録
	 * @return
	 */
	@Sql(

        "insert into kounyu_office_file_size_limit ( " +
        "company_cd, " +
        "office_cd, " +
        "size_limit, " +
        "reg_user, " +
        "reg_date, " +
        "upd_user, " +
        "upd_date) " +
        "select " +
        "kl.company_cd, " +
        "kl.office_cd, " +
        "kl.size_limit, " +
        "'" + HmConst.BATCH_SYSTEM_USERID + "', " +
        "current_timestamp, " +
        "'" + HmConst.BATCH_SYSTEM_USERID + "', " +
        "current_timestamp " +
        "from " +
        "keiyaku_office_file_size_limit kl " +
        "inner join office o " +
        "on (kl.company_cd = o.company_cd and kl.office_cd = o.office_cd) " +
        "where kl.company_cd = /*companyCd*/ and kl.kh_cd = /*khCd*/"
	)
	@Arguments({"companyCd","khCd"})
	public int insertByKhCd(Integer companyCd, Integer khCd);

}
