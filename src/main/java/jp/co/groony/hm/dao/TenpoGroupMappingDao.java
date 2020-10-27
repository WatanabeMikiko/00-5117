/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.TenpoGroupMappingDto;

/**
 * 店舗グループマッピング
 * @author matsuda
 */
@S2Dao(bean=TenpoGroupMappingDto.class)
public interface TenpoGroupMappingDao {

	/**
	 * @return
	 */
	public List<TenpoGroupMappingDto> selectAll();

	/**
	 * @param tenpoGroupNo
	 * @param officeCd
	 * @return
	 */
	@Arguments( { "tenpo_group_no", "office_cd" })
	public TenpoGroupMappingDto selectById(int tenpoGroupNo, int officeCd);

	/**
	 * 店舗グループNOをキーに店舗グループマッピングを取得
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	@Arguments( { "tenpo_group_no" })
	public List<TenpoGroupMappingDto> selectByTenpoGroupNo(int tenpoGroupNo);

	/**
	 * 店舗ｸﾞﾙｰﾌﾟNOをｷｰに店舗ｸﾞﾙｰﾌﾟﾏｯﾋﾟﾝｸﾞを取得
	 *
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNO
	 * @return
	 */
	@Sql(
		"SELECT * " +
		"FROM tenpo_group_mapping tgm " +
		"WHERE tgm.company_cd = /*companyCd*/ " +
		"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ "
	)
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public List<TenpoGroupMappingDto> selectByCompanyCdTenpoGroupNo(int companyCd, int tenpoGroupNo);

	/**
	 * 店舗ｺｰﾄﾞをキーに店舗グループマッピングを取得
	 *
	 * @param officeCd
	 * @return
	 */
	@Arguments( { "office_cd" })
	public List<TenpoGroupMappingDto> selectByOfficeCd(int officeCd);

	/**
	 * オフィスコードをキーに店舗グループマッピングを取得
	 * @author shimajiri:2010/10/29
	 * @param officeCd
	 * @param tenpoGroupKbn
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT tg.tenpo_group_no " +
			"FROM tenpo_group_mapping tgm " +
			"LEFT OUTER JOIN tenpo_group tg " +
			"ON tg.company_cd = tgm.company_cd " +
			"AND tg.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE tgm.office_cd = /*officeCd*/ " +
			"AND tgm.company_cd = /*companyCd*/ " +
			"AND tg.tenpo_group_kbn = /*tenpoGroupKbn*/ "
	)
	@Arguments( { "officeCd" ,"tenpoGroupKbn" ,"companyCd" })
	public Integer selectByOfficeCdTenpoGKbn(int officeCd,String tenpoGroupKbn,Integer companyCd);

	/**
	 * 店舗グループNOをキーに店舗グループマッピングを取得（オフィス名付加）
	 *
	 * @param tenpoGroupNo
	 * @return
	 *
	 * @author kakuta
	 */
	@Sql(
			"SELECT " +
				"tgm.*, " +
				"o.of_name " +
			"FROM " +
				"tenpo_group_mapping tgm " +
			"INNER JOIN " +
				"office o " +
			"ON " +
				"tgm.office_cd = o.office_cd " +
			"WHERE " +
				"tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"ORDER BY of_sort_no, office_cd "
			)
	@Arguments( { "tenpoGroupNo" })
	public List<TenpoGroupMappingDto> selectByTenpoGroupNo2(int tenpoGroupNo);

	/**
	 * 店舗グループナンバーによる件数取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"tenpo_group_mapping " +
			"WHERE " +
			"tenpo_group_mapping.tenpo_group_no = /*tenpoGroupNo*/ "
			)
	@Arguments("tenpoGroupNo")
	public int selectCntByTenpoGroupNo(Integer tenpoGroupNo);

	/**
	 * 表示用所属店舗グループ
	 * @author shimajiri;2010/08/12
	 * @param tenpoGroupNo
	 * @param fromCnt
	 * @param toCnt
	 * @return
	 */
	@Sql(
			"SELECT tgm.* FROM tenpo_group_mapping tgm " +
			"LEFT JOIN office o ON o.office_cd = tgm.office_cd " +
			"WHERE tgm.tenpo_group_no= /*tenpoGroupNo*/ " +
			"ORDER BY o.of_sort_no, o.office_cd  " +
			"OFFSET /*fromCnt*/ LIMIT /*toCnt*/ "
	)
	@Arguments({"tenpoGroupNo","fromCnt","toCnt"})
	public List<TenpoGroupMappingDto> selectByTenpoGNoCnt(int tenpoGroupNo,int fromCnt,int toCnt);

//	/**
//	 * 店舗グループ、店舗コードで店舗取得
//	 * @author shimajiri;2010/10/25
//	 * @param companyCd
//	 * @param tenpoGroupNo
//	 * @param officeCd
//	 * @return
//	 */
//	@Sql(
//			"SELECT te.* ,ofc.office_cd ,ofc.of_name " +
//			"FROM tenpo_group te " +
//			"LEFT OUTER JOIN tenpo_group_mapping tgm " +
//			"ON te.company_cd = tgm.company_cd " +
//			"AND te.tenpo_group_no = tgm.tenpo_group_no " +
//			"Left outer join office ofc " +
//			"ON ofc.company_cd = tgm.company_cd " +
//			"AND ofc.office_cd = tgm.office_cd " +
//			"WHERE te.company_cd = /*companyCd*/ " +
//			"AND oya_tenpo_group_no = /*tenpoGroupNo*/ " +
//			"AND ofc.office_cd = /*officeCd*/ "
//	)
//	@Arguments({"companyCd","tenpoGroupNo","officeCd"})
//	public List<TenpoGroupMappingDto> selectByTeGNoOfCd(Integer companyCd,Integer tenpoGroupNo,Integer officeCd);

	/**
	 * 店舗グループNOとオフィスコードリストから店舗グループマッピングを取得
	 * @param tenpoGroupNo
	 * @param officeCdList
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"tenpo_group_mapping " +
			"WHERE " +
				"tenpo_group_no = /*tenpoGroupNo*/ " +
				"/*IF officeCdList != null && officeCdList.size() > 0*/ " +
					"AND office_cd IN /*officeCdList*/(0) " +
				"--ELSE " +
					"AND false " +
				"/*END*/ "
		)
	@Arguments({"tenpoGroupNo","officeCdList"})
	public List<TenpoGroupMappingDto> selectByTenpoGroupNoOfficeCdList(Integer tenpoGroupNo, List<Integer> officeCdList);

	/**
	 * 店舗グループNOから一番小さいオフィスコードを取得
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"office_cd " +
			"FROM " +
				"tenpo_group_mapping " +
			"WHERE " +
				"tenpo_group_no = /*tenpoGroupNo*/ " +
			"ORDER BY " +
				"office_cd ASC " +
			"LIMIT 1"
			)
	@Arguments({"tenpoGroupNo"})
	public Integer selectOfficeCdByTenpoGroupNo(Integer tenpoGroupNo);

	/**
	 * 店舗コードに紐づく、店舗グループを取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT tenpo_group_no " +
			"FROM tenpo_group_mapping tgm " +
			"WHERE tgm.company_cd = /*companyCd*/ " +
			"AND tgm.office_cd = /*officeCd*/ "
			)
	@Arguments({"companyCd", "officeCd"})
	public List<Integer> selectTenpoGroupNoByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 店舗グループに紐づく、店舗を取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT office_cd " +
			"FROM tenpo_group_mapping " +
			"WHERE company_cd	= /*companyCd*/ " +
				"AND tenpo_group_no	= /*tenpoGroupNo*/ " +
			"ORDER BY office_cd ASC " +
			"LIMIT 1"
	)
	@Arguments({"companyCd", "tenpoGroupNo"})
	public Integer getOfficeCdByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * ユーザが所属している店舗を取得する
	 * @param companyCd
	 * @param userId
	 * @return
	 */
	@Sql(	"SELECT " +
				"tgm.office_cd AS office_cd " +
			"FROM " +
				"hansoku_user hu " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"hu.company_cd = tgm.company_cd " +
				"AND hu.tenpo_group_no=tgm.tenpo_group_no " +
			"WHERE hu.company_cd = /*companyCd*/ " +
			"AND hu.ha_user_id = /*userId*/ " +
			"LIMIT 1"
	)
	@Arguments({"companyCd", "userId"})
	public TenpoGroupMappingDto selectOfficeCdByUserId(Integer companyCd, String userId);

	/**
	 * ユーザが店舗に所属しているか？
	 * @param companyCd
	 * @param officeCd
	 * @param userId
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) > 0 " +
			"FROM " +
				"tenpo_group_mapping tgm " +
			"INNER JOIN " +
				"hansoku_user hu " +
			"ON " +
				"hu.company_cd = /*companyCd*/ " +
				"AND hu.ha_user_id = /*userId*/ " +
				"AND hu.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
				"tgm.company_cd = /*companyCd*/ " +
				"AND tgm.office_cd = /*officeCd*/ ")
	@Arguments({"companyCd", "officeCd", "userId"})
	public boolean isOfficeByUserId(Integer companyCd, Integer officeCd, String userId);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(TenpoGroupMappingDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(TenpoGroupMappingDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(TenpoGroupMappingDto dto);

	/**
	 * 指定店舗にユーザが所属しているか判定する
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @return
	 */
	@Sql(" SELECT " +
			"  COUNT(tgm.tenpo_group_no) " +
			" FROM " +
			"  tenpo_group_mapping tgm  " +
			" INNER JOIN tenpo_group tg ON " +
			"  tgm.tenpo_group_no = tg.tenpo_group_no " +
			" INNER JOIN hansoku_user hu ON " +
			"  tgm.company_cd = tgm.company_cd " +
			"  AND tgm.tenpo_group_no = hu.tenpo_group_no " +
			" WHERE " +
			"  hu.company_cd = /*companyCd*/ " +
			"  AND hu.ha_user_id = /*haUserId*/ " +
			"  AND tgm.office_cd = /*officeCd*/")
	@Arguments({"companyCd", "officeCd", "haUserId"})
	public int existByHaUserIdOfficeCd(Integer companyCd, Integer officeCd, String haUserId);

	/**
	 * 店舗グループのサービスマッピングを取得
	 *
	 * @param serviceCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
		"select count(tgm.tenpo_group_no) from tenpo_group_mapping tgm  " +
				"inner join " +
				"    (select service_company_cd, service_office_cd, simple_flag from service_office " +
				"        where service_cd = /*serviceCd*/ and used_flag = true) as svo " +
				"    on (tgm.company_cd = svo.service_company_cd and tgm.office_cd = svo.service_office_cd) " +
				"where tgm.tenpo_group_no= /*tenpoGroupNo*/")
	@Arguments({"serviceCd", "tenpoGroupNo"})
	public int countServiceMapping(String serviceCd, Integer tenpoGroupNo);

	@Sql(
		"select tgm.*, ofi.of_name, svo.simple_flag, svo.service_account from tenpo_group_mapping tgm  " +
				"inner join " +
				"    (select service_company_cd, service_office_cd, simple_flag, service_account from service_office " +
				"        where service_cd = /*serviceCd*/ and used_flag = true) as svo " +
				"    on (tgm.company_cd = svo.service_company_cd and tgm.office_cd = svo.service_office_cd) " +
				"inner join " +
				"    (select company_cd, office_cd, of_name from office) as ofi " +
				"    on (tgm.company_cd = ofi.company_cd and tgm.office_cd = ofi.office_cd) " +
				"where tgm.tenpo_group_no= /*tenpoGroupNo*/ " +
				"order by svo.service_company_cd, svo.service_office_cd " +
				"/*IF fromCnt != null*/ " +
				"     offset /*fromCnt*/ limit /*toCnt*/ " +
				"/*END*/ "
	)
	@Arguments({"serviceCd", "tenpoGroupNo","fromCnt","toCnt"})
	public List<TenpoGroupMappingDto> selectByServiceMapping(String serviceCd, Integer tenpoGroupNo,Integer fromCnt,Integer toCnt);

	@Sql(
		"select tgm.*, ofi.of_name, svo.simple_flag, svo.service_account from tenpo_group_mapping tgm  " +
				"inner join " +
				"    (select service_company_cd, service_office_cd, simple_flag, service_account from service_office " +
				"        where service_cd = /*serviceCd*/ and used_flag = true and simple_flag = false) as svo " +
				"    on (tgm.company_cd = svo.service_company_cd and tgm.office_cd = svo.service_office_cd) " +
				"inner join " +
				"    (select company_cd, office_cd, of_name from office) as ofi " +
				"    on (tgm.company_cd = ofi.company_cd and tgm.office_cd = ofi.office_cd) " +
				"where tgm.tenpo_group_no= /*tenpoGroupNo*/ " +
				"order by svo.service_company_cd, svo.service_office_cd "
	)
	@Arguments({"serviceCd", "tenpoGroupNo"})
	public List<TenpoGroupMappingDto> selectByServiceSimple(String serviceCd, Integer tenpoGroupNo);

	/**
	 * 店舗グループに含まれる店舗の数
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
        "select count(1) from tenpo_group_mapping " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and tenpo_group_no = /*tenpoGroupNo*/"
	)
	@Arguments({"companyCd", "tenpoGroupNo"})
	public int selectTenpoCount(Integer companyCd, Integer tenpoGroupNo);

	@Sql("SELECT tgm.* FROM hansoku_user hu INNER JOIN tenpo_group_mapping tgm	on "
			+ "hu.tenpo_group_no = tgm.tenpo_group_no WHERE tgm.company_cd=/*companyCd*/ AND  hu.ha_user_id=/*haUserId*/")
	@Arguments({"companyCd","haUserId"})
	public TenpoGroupMappingDto getMappingForUserOffice(Integer companyCd,String haUserId);
}
