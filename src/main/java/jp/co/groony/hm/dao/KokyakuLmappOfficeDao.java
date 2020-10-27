package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.KokyakuLmappOfficeDto;

/**
 * 顧客LiveMembersアプリ登録店舗Dao
 * @author shirokawa
 */
@S2Dao(bean=KokyakuLmappOfficeDto.class)
public interface KokyakuLmappOfficeDao {

	/**
	 * @return
	 */
	public KokyakuLmappOfficeDto[] selectAll();

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"kokyaku_lmapp_office " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ " +
				"AND office_cd = /*officeCd*/ ")
	@Arguments({ "companyCd", "kokyakuCd", "officeCd" })
	public KokyakuLmappOfficeDto selectById(Integer companyCd, Integer kokyakuCd, Integer officeCd);

	/**
	 * disp_orderの最大値を取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"max(disp_order) " +
			"FROM " +
				"kokyaku_lmapp_office " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments({"companyCd", "kokyakuCd"})
	public int selectMaxDispOrder(Integer companyCd, Integer kokyakuCd);

	/**
	 * 顧客コードで取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"klo.*, " +
				"o.of_name " +
			"FROM " +
				"kokyaku_lmapp_office klo " +
			"INNER JOIN " +
				"office o " +
			"ON " +
				"klo.company_cd = o.company_cd " +
				"AND klo.office_cd = o.office_cd " +
			"WHERE " +
				"klo.company_cd = /*companyCd*/ " +
				"AND klo.kokyaku_cd = /*kokyakuCd*/ " +
			"ORDER BY " +
				"klo.disp_order ASC, o.of_sort_no ASC, klo.office_cd ASC ")
	@Arguments({"companyCd", "kokyakuCd"})
	public List<KokyakuLmappOfficeDto> selectByKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * @param kokyakuLmappOfficeDto
	 * @return
	 */
	public int insert(KokyakuLmappOfficeDto kokyakuLmappOfficeDto);

	/**
	 * @param kokyakuLmappOfficeDto
	 * @return
	 */
	public int update(KokyakuLmappOfficeDto kokyakuLmappOfficeDto);

	/**
	 * @param kokyakuLmappOfficeDto
	 * @return
	 */
	public int delete(KokyakuLmappOfficeDto kokyakuLmappOfficeDto);

	/**
	 * 主キーで削除
	 * @param companyCd
	 * @param kokyakuCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"kokyaku_lmapp_office " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ " +
				"AND office_cd = /*officeCd*/ ")
	@Arguments({ "companyCd", "kokyakuCd", "officeCd" })
	public int deleteById(Integer companyCd, Integer kokyakuCd, Integer officeCd);

	/**
	 * 会社、店舗で顧客を取得
	 * @param companyCd
	 * @param officeCd
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
		"select klo.*, kl.fcm_token  from kokyaku_lmapp_office klo " +
		"inner join kokyaku_lmapp kl on (kl.company_cd = klo.company_cd and kl.kokyaku_cd = klo.kokyaku_cd and kl.fcm_token is not null) " +
		"where klo.company_cd = /*companyCd*/ and klo.office_cd = /*officeCd*/ order by disp_order, kokyaku_cd " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
		)
	@Arguments({"companyCd", "officeCd", "dispCntFrom", "dispCnt"})
	public List<KokyakuLmappOfficeDto> selectTokenByOfficeCd(Integer companyCd, Integer officeCd, int dispCntFrom, int dispCnt);


	/**
	 * push結果更新
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param pushResults
	 * @param pushDate
	 * @return
	 */
	@Sql(
        "update kokyaku_lmapp_office set baner_push_last_results = /*pushResults*/, baner_push_last_date = /*pushDate*/ " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and office_cd = /*officeCd*/ " +
        "and kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments({ "companyCd", "officeCd", "kokyakuCd", "pushResults", "pushDate" })
	public int updateBanerPushResults(Integer companyCd, Integer officeCd, Integer kokyakuCd, String pushResults, Timestamp pushDate);



}
