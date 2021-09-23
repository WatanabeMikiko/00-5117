/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;

/**
 * 営業所・店舗DAO
 * @author h.ikemoto
 */
@S2Dao(bean=OfficeDto.class)
public interface OfficeDao {

	/**
	 * @return
	 */
	public List<OfficeDto> selectAll();

	/**
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"select  office_cd,of_name from office "
			)
	public List<OfficeDto> readAllNames();
	@Arguments("office_cd")
	public OfficeDto selectById(Integer officeCd);

	/**
	 *
	 * @return
	 */
	@Sql("select * from office  where company_cd = /*companyCd*/")
	@Arguments({ "companyCd"})
	public List<OfficeDto> readOfficeByCompanyCode(Integer companyCd);

	/**
	 * 会社コードリストをキーにオフィスDTOを取得する
	 * @return
	 */
	@Sql("select * from office  where company_cd IN /*companyCd*/('000','001')")
	@Arguments({ "companyCd"})
	public List<OfficeDto> selectByCompanyCdList(List<Integer> companyCd);

	/**
	 * 会社コード・オフィスコードをキーにオフィスDTOを取得する。
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return オフィスDTO
	 */
	@Sql(
			"select * from office " +
			"where " +
			"company_cd = /*companyCd*/ and office_cd = /*officeCd*/"
			)
	@Arguments({ "companyCd", "officeCd" })
	public OfficeDto selectByCompanyCdOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 会社コード・オフィスコードをキーにオフィスDTOを取得する。
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return オフィスDTO
	 */
	@Sql(
			"select *, " +
			"GET_ADDRESS(OF_ADD_CD, OF_ADDRESS1, OF_ADDRESS2, OF_ADDRESS3) AS OF_ADDRESS " +
			"from office " +
			"where " +
			"company_cd = /*companyCd*/ and office_cd = /*officeCd*/"
			)
	@Arguments({ "companyCd", "officeCd" })
	public OfficeDto selectByCompanyCdOfficeCd2(Integer companyCd, Integer officeCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"*, " +
			"COALESCE(OF_S_NAME, OF_NAME) AS OF_NAME_DISP " +
			"FROM OFFICE " +
			"WHERE " +
			"COMPANY_CD = /*companyCd*/ ORDER BY OF_SORT_NO, OFFICE_CD"
			)
	@Arguments("company_cd")
	public List<OfficeDto> selectByCoCd(Integer companyCd);

	/**
	 * 顧客所属店舗マッピングで紐付けている店舗の所属店舗フラグをtrueにして取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT o.* " +
				",COALESCE(of_s_name, of_name) AS ofNameDisp " +
				",CASE WHEN kom.kokyaku_cd IS NOT NULL THEN true ELSE false END AS komFlg " +
			"FROM office o " +

			"LEFT JOIN kokyaku_office_mapping kom " +
			"ON o.company_cd = kom.company_cd " +
			"AND o.office_cd = kom.office_cd " +
			"AND kom.kokyaku_cd = /*kokyakuCd*/ " +

			"WHERE o.company_cd = /*companyCd*/ " +
			"ORDER BY of_sort_no, office_cd"
			)
	@Arguments({"companyCd","kokyakuCd"})
	public List<OfficeDto> selectKomFlg(Integer companyCd, Integer kokyakuCd);

	/**
	 * 顧客所属店舗マッピングで紐付けている店舗を取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT o.* " +
			",COALESCE(of_s_name, of_name) AS ofNameDisp " +
			"FROM office o " +

			"INNER JOIN kokyaku_office_mapping kom " +
			"ON o.company_cd = kom.company_cd " +
			"AND o.office_cd = kom.office_cd " +
			"AND kom.kokyaku_cd = /*kokyakuCd*/ " +

			"WHERE o.company_cd = /*companyCd*/ " +
			"ORDER BY of_sort_no, office_cd"
			)
	@Arguments({"companyCd","kokyakuCd"})
	public List<OfficeDto> selectByKomKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("officeCd")
	public int insert(OfficeDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(OfficeDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(OfficeDto dto);

	/**
	 * 会社コードにより取得
	 * @return
	 */
	@Sql(
		"SELECT *, " +
		"GET_ADDRESS(OF_ADD_CD, OF_ADDRESS1, OF_ADDRESS2, OF_ADDRESS3) AS OF_ADDRESS, " +
		"SUBSTR(OF_NAME, 0, 21) AS OF_NAME_SUBSTR, " +
		"OF_S_NAME AS OF_NAME_SHORT, " +
		"SUBSTR(GET_ADDRESS(OF_ADD_CD, OF_ADDRESS1, OF_ADDRESS2, OF_ADDRESS3), 0, 21) AS OF_ADDRESS_SHORT, " +
		"OF_POST_NO1 AS OF_POST_NO, " +
		"OF_TEL1 AS OF_TEL, " +
		"OF_FAX1 AS OF_FAX, " +
		"COALESCE(OF_S_NAME, OF_NAME) AS OF_NAME_DISP " +
		"FROM OFFICE " +
		"WHERE " +
		"COMPANY_CD = /*companyCd*/ ORDER BY OF_SORT_NO, OFFICE_CD"
		)
	@Arguments( { "companyCd" })
	public List<OfficeDto> selectByCompanyCd(int companyCd);

	/**
	 * 会社コードにより取得
	 * （ECサイト以外）
	 * @return
	 */
	@Sql(
		"SELECT *, " +
		"GET_ADDRESS(OF_ADD_CD, OF_ADDRESS1, OF_ADDRESS2, OF_ADDRESS3) AS OF_ADDRESS, " +
		"SUBSTR(OF_NAME, 0, 21) AS OF_NAME_SUBSTR, " +
		"OF_S_NAME AS OF_NAME_SHORT, " +
		"SUBSTR(GET_ADDRESS(OF_ADD_CD, OF_ADDRESS1, OF_ADDRESS2, OF_ADDRESS3), 0, 21) AS OF_ADDRESS_SHORT, " +
		"OF_POST_NO1 AS OF_POST_NO, " +
		"OF_TEL1 AS OF_TEL, " +
		"OF_FAX1 AS OF_FAX, " +
		"COALESCE(OF_S_NAME, OF_NAME) AS OF_NAME_DISP " +
		"FROM OFFICE " +
		"WHERE " +
		"COMPANY_CD = /*companyCd*/ " +
		"and of_use_ec_site != true " +
		"ORDER BY OF_SORT_NO, OFFICE_CD"
		)
	@Arguments( { "companyCd" })
	public List<OfficeDto> selectByCompanyCdNoECSite(int companyCd);

	/**
	 * 会社コードにより取得
	 * （LiveMembers商品あり＋ECサイト以外）
	 * @return
	 */
	@Sql(
		"SELECT *, " +
		"GET_ADDRESS(OF_ADD_CD, OF_ADDRESS1, OF_ADDRESS2, OF_ADDRESS3) AS OF_ADDRESS, " +
		"SUBSTR(OF_NAME, 0, 21) AS OF_NAME_SUBSTR, " +
		"OF_S_NAME AS OF_NAME_SHORT, " +
		"SUBSTR(GET_ADDRESS(OF_ADD_CD, OF_ADDRESS1, OF_ADDRESS2, OF_ADDRESS3), 0, 21) AS OF_ADDRESS_SHORT, " +
		"OF_POST_NO1 AS OF_POST_NO, " +
		"OF_TEL1 AS OF_TEL, " +
		"OF_FAX1 AS OF_FAX, " +
		"COALESCE(OF_S_NAME, OF_NAME) AS OF_NAME_DISP " +
		"FROM OFFICE " +
		// LiveMembers商品ありに限定↓
		"LEFT JOIN ( " +
			"SELECT company_cd AS ccd, office_cd AS ocd, count(*) AS cnt FROM goods_details " +
			"WHERE gdd_livemembers_exclude_shop = true AND company_cd = /*companyCd*/ " +
			"GROUP BY company_cd, office_cd" +
		")t1 ON t1.ccd = OFFICE.company_cd AND t1.ocd = OFFICE.office_cd " +
		// LiveMembers商品ありに限定↑
		"WHERE " +
		"COMPANY_CD = /*companyCd*/ " +
		"and of_use_ec_site != true " +
		"AND t1.cnt IS NOT NULL AND t1.cnt > 0 " + // ←LiveMembers商品ありに限定
		"ORDER BY OF_SORT_NO, OFFICE_CD"
		)
	@Arguments( { "companyCd" })
	public List<OfficeDto> selectByCompanyCdPossibleLiveMembers(int companyCd);

	/**
	 * 会社コードにより取得
	 * （稼働中＋ECサイト以外）
	 * @return
	 */
	@Sql(
		"SELECT *, " +
		"GET_ADDRESS(OF_ADD_CD, OF_ADDRESS1, OF_ADDRESS2, OF_ADDRESS3) AS OF_ADDRESS, " +
		"SUBSTR(OF_NAME, 0, 21) AS OF_NAME_SUBSTR, " +
		"OF_S_NAME AS OF_NAME_SHORT, " +
		"SUBSTR(GET_ADDRESS(OF_ADD_CD, OF_ADDRESS1, OF_ADDRESS2, OF_ADDRESS3), 0, 21) AS OF_ADDRESS_SHORT, " +
		"OF_POST_NO1 AS OF_POST_NO, " +
		"OF_TEL1 AS OF_TEL, " +
		"OF_FAX1 AS OF_FAX, " +
		"COALESCE(OF_S_NAME, OF_NAME) AS OF_NAME_DISP " +
		"FROM OFFICE " +

		"inner join reservation_text_management rtm " +
		"on (rtm.company_cd = office.company_cd and rtm.office_cd = office.office_cd and rtm.kaiin_page_reservation_flag = true) " +

		// 稼働中に限定↓
		"LEFT JOIN ( " +
			"SELECT company_cd AS ccd, office_cd AS ocd FROM office_of_period " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND op_start_date <= current_timestamp AND op_end_date >= current_timestamp " +
		")t1 ON t1.ccd = OFFICE.company_cd AND t1.ocd = OFFICE.office_cd " +
		// 稼働中に限定↑
		"WHERE " +
		"OFFICE.COMPANY_CD = /*companyCd*/ " +
		"and of_use_ec_site != true " +
		"AND t1.ocd IS NOT NULL " + // ←稼働中に限定
		"ORDER BY OF_SORT_NO, OFFICE.OFFICE_CD"
		)
	@Arguments( { "companyCd" })
	public List<OfficeDto> selectByCompanyCdInOperation(int companyCd);

	/**
	 * 店舗グループマッピングと紐付け店舗グループNOにより取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"o.* " +
		"FROM " +
			"office o " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"o.office_cd = tgm.office_cd " +
		"WHERE " +
			"o.company_cd = /*companyCd*/ " +
		"AND " +
			"tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
		"ORDER BY " +
			"of_sort_no, office_cd"
		)
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public List<OfficeDto> selectByTenpoGroupNo(int companyCd, int tenpoGroupNo);

	/**
	 * 会社コードと店舗名で店舗コードの検索
	 * @param companyCd
	 * @param officeName
	 * @return
	 */
	@Sql(
			"SELECT office_cd FROM office WHERE company_cd = /*companyCd*/ AND of_name = /*officeName*/ "
			)
	@Arguments({"companyCd","officeName"})
	public Integer selectByOfName(Integer companyCd,String officeName);

	/**
	 * 会社コードで最新店舗コードの検索
	 * @param companyCd
	 * @param officeName
	 * @return
	 */
	@Sql(
			"SELECT CURRVAL('office_office_cd_seq') AS SEQ "
			)
	public Integer getCurrvalCoCdSeq();

	/**
	 * 店舗グループNoで取得
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"office.*, " +
				"COALESCE(office.of_s_name, office.of_name) AS of_name_disp " +
			"FROM " +
				"office,tenpo_group_mapping " +
			"WHERE " +
				"tenpo_group_mapping.office_cd = office.office_cd " +
				"AND tenpo_group_mapping.tenpo_group_no = /*tenpoGroupNo*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_ASC*/ORDER BY office.of_sort_no ASC, office.office_cd ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_DESC*/ORDER BY office.of_sort_no DESC, office.office_cd DESC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_ASC*/ORDER BY office.of_kname ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_DESC*/ORDER BY office.of_kname DESC/*END*/ " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
		)
	@Arguments( { "tenpoGroupNo", "sortType", "dispCntFrom", "dispCnt" } )
	public List<OfficeDto> selectOnCompany(Integer tenpoGroupNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 店舗グループNoで取得
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.*, " +
				"psm.psm_point_active, " +
				"psm.psm_point_target, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"o.company_cd = tgm.company_cd " +
			"AND " +
				"o.office_cd = tgm.office_cd " +
			"AND " +
				"tgm.company_cd = /*companyCd*/ " +
			"AND " +
				"tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"LEFT JOIN " +
				"pos_system_manage psm " +
			"ON " +
				"o.company_cd = psm.company_cd " +
			"AND " +
				"o.office_cd = psm.office_cd " +
			"AND " +
				"psm.company_cd = /*companyCd*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_ASC*/ORDER BY o.of_sort_no ASC, o.office_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_DESC*/ORDER BY o.of_sort_no DESC, o.office_cd DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_ASC*/ORDER BY o.of_kname ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_DESC*/ORDER BY o.of_kname DESC/*END*/ " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "sortType", "dispCntFrom", "dispCnt" } )
	public List<OfficeDto> selectByPointSetting(Integer companyCd, Integer tenpoGroupNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 店舗グループNoで取得
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.*, " +
				"psm.psm_raiten_douki, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"o.company_cd = tgm.company_cd " +
			"AND " +
				"o.office_cd = tgm.office_cd " +
			"AND " +
				"tgm.company_cd = /*companyCd*/ " +
			"AND " +
				"tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"LEFT JOIN " +
				"pos_system_manage psm " +
			"ON " +
				"o.company_cd = psm.company_cd " +
			"AND " +
				"o.office_cd = psm.office_cd " +
			"AND " +
				"psm.company_cd = /*companyCd*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_ASC*/ORDER BY o.of_sort_no ASC, o.office_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_DESC*/ORDER BY o.of_sort_no DESC, o.office_cd DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_ASC*/ORDER BY o.of_kname ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_DESC*/ORDER BY o.of_kname DESC/*END*/ " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "sortType", "dispCntFrom", "dispCnt" } )
	public List<OfficeDto> selectByDoukiSetting(Integer companyCd, Integer tenpoGroupNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 会社コードと店舗グループNoで店舗取得
	 * @author shimajiri;2010/10/22
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT tgm.office_cd ,of_name " +
			"FROM tenpo_group_mapping tgm " +
			"LEFT OUTER JOIN tenpo_group te1 " +
			"ON tgm.company_cd = te1.company_cd " +
			"AND tgm.tenpo_group_no = te1.tenpo_group_no " +
			"LEFT OUTER JOIN tenpo_group te2 " +
			"ON te1.oya_tenpo_group_no = te2.tenpo_group_no " +
			"LEFT OUTER JOIN office ofc " +
			"ON ofc.company_cd = te2.company_cd " +
			"AND ofc.office_cd = tgm.office_cd " +
			"WHERE te1.company_cd = /*companyCd*/ " +
			"AND te1.tenpo_group_no = /*tenpoGroupNo*/ " +
			"ORDER BY of_sort_no,office_cd "
	)
	@Arguments({"companyCd","tenpoGroupNo"})
	public List<OfficeDto> selectByComCdAndTgNo(Integer companyCd,Integer tenpoGroupNo);

	/**
	 * オフィスコードリスト２つから差分を取得
	 * （officeCdList1の中からofficeCdList2を引いた分取得）
	 * officeCdList1:旧リスト、officeCdList2:新リスト→削除リストが取得される
	 * officeCdList1:新リスト、officeCdList2:旧リスト→追加リストが取得される
	 * @param companyCd
	 * @param officeCdList1
	 * @param officeCdList2
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"office " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF officeCdList1 != null && officeCdList1.size() > 0*/ " +
					"AND office_cd IN /*officeCdList1*/(0) " +
				"--ELSE " +
					"AND false " +
				"/*END*/ " +
				"/*IF officeCdList2 != null && officeCdList2.size() > 0*/ " +
					"AND office_cd NOT IN /*officeCdList2*/(0) " +
				"/*END*/ "
		)
	@Arguments({"companyCd","officeCdList1","officeCdList2"})
	public List<OfficeDto> selectOfficeDiff(Integer companyCd,List<Integer> officeCdList1,List<Integer> officeCdList2);

	/**
	 * オフィスコードリストから取得
	 *
	 * @param companyCd
	 * @param officeCdList
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"office " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF officeCdList != null && officeCdList.size() > 0*/ " +
					"AND office_cd IN /*officeCdList*/(0) " +
				"--ELSE " +
					"AND false " +
				"/*END*/ " +
			"order by of_sort_no, office_cd"
		)
	@Arguments({"companyCd","officeCdList"})
	public List<OfficeDto> selectByOfficeCdList(Integer companyCd, List<Integer> officeCdList);

	/**
	 * ポス端末登録台数
	 * @author shimajiri;2010/12/03
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"o.office_cd," +
			"o.of_name," +
			"count(pt.pot_term_id) as ptCnt, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM pos_term pt " +
			"RIGHT OUTER JOIN office o " +
			"ON pt.office_cd = o.office_cd " +
			"AND pt.company_cd = o.company_cd " +
			"WHERE o.office_cd = /*officeCd*/ " +
			"GROUP BY o.office_cd ,o.of_name, of_name_disp"
	)
	@Arguments({"officeCd"})
	public OfficeDto selectPosTerm(Integer officeCd);

	/**
	 * タブレット端末登録台数
	 * @author y.tamura;2014/08/06
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"o.office_cd," +
			"o.of_name," +
			"count(tt.tab_term_id) as ptCnt, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM tablet_term tt " +
			"RIGHT OUTER JOIN office o " +
			"ON tt.office_cd = o.office_cd " +
			"AND tt.company_cd = o.company_cd " +
			"WHERE o.office_cd = /*officeCd*/ " +
			"GROUP BY o.office_cd ,o.of_name, of_name_disp"
	)
	@Arguments({"officeCd"})
	public OfficeDto selectTabletTerm(Integer officeCd);

	/**
	 * 棚卸前の入出庫が有るオフィス一覧を取得
	 * @return
	 */
	@Sql(	"SELECT " +
				"of.* " +
			"FROM " +
				"office of " +
			"INNER JOIN ( " +
				"SELECT " +
					"DISTINCT office_cd " +
				"FROM " +
					"goods_in_out " +
				"WHERE " +
					"goods_stocktaking_no IS NULL " +
			") gio " +
			"ON " +
				"of.office_cd = gio.office_cd ")
	public List<OfficeDto> selectGoodsStocktakingNull();

	/**
	 * 店舗グループNoで取得
	 * ステップメールの登録数も取得する
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"office.*, " +
				"stmg.stem_mail_reg_count " +
			"FROM " +
				"office " +
				"left outer join (select count(1) as stem_mail_reg_count, office_cd from step_send_mail_magazine " +
				"where stmg_delflg != true and company_cd = /*companyCd*/ and stmg_step_item_cd = /*stmgStepItemCd*/ group by office_cd) stmg " +
				"on (office.office_cd = stmg.office_cd) " +
				",tenpo_group_mapping " +
			"WHERE " +
				"tenpo_group_mapping.office_cd = office.office_cd " +
				"AND tenpo_group_mapping.tenpo_group_no = /*tenpoGroupNo*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_ASC*/ORDER BY office.of_sort_no ASC, office.office_cd ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_DESC*/ORDER BY office.of_sort_no DESC, office.office_cd DESC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_ASC*/ORDER BY office.of_kname ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_DESC*/ORDER BY office.of_kname DESC/*END*/ " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
		)
	@Arguments( { "tenpoGroupNo", "companyCd", "stmgStepItemCd", "sortType", "dispCntFrom", "dispCnt" } )
	public List<OfficeDto> selectStepMailCntByCompany(Integer tenpoGroupNo, Integer companyCd, Integer stmgStepItemCd, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 店舗グループNOから件数取得
	 *  selectByTenpoGroupNo2の件数用
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"count(o.office_cd) " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tgm.company_cd = /*companyCd*/ " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
				"AND o.office_cd = tgm.office_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ ")
	@Arguments({"companyCd", "tenpoGroupNo"})
	public Integer selectCountByTenpoGroupNo2(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 店舗グループNOから取得（ページ遷移対応版）
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(	"SELECT " +
				"o.*, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tgm.company_cd = /*companyCd*/ " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
				"AND o.office_cd = tgm.office_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_ASC*/ORDER BY o.of_sort_no ASC, o.office_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_DESC*/ORDER BY o.of_sort_no DESC, o.office_cd DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_ASC*/ORDER BY o.of_kname ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_DESC*/ORDER BY o.of_kname DESC/*END*/ " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 ")
	@Arguments({"companyCd", "tenpoGroupNo", "sortType", "dispCntFrom", "dispCnt"})
	public List<OfficeDto> selectByTenpoGroupNo2(Integer companyCd, Integer tenpoGroupNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * ユーザIDから所属店舗を取得する（複数とれるときは、1つ目を取得する）
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   * " +
			" FROM " +
			"   office o " +
			" INNER JOIN tenpo_group_mapping tgm ON " +
			"   o.company_cd = tgm.company_cd " +
			" AND o.office_cd = tgm.office_cd " +
			" INNER JOIN hansoku_user hu ON " +
			"  tgm.company_cd = hu.company_cd " +
			" AND tgm.tenpo_group_no = hu.tenpo_group_no " +
			" WHERE " +
			"    o.company_cd = /*companyCd*/ " +
			" AND hu.ha_user_id = /*haUserId*/")
	@Arguments({"companyCd", "haUserId"})
	public OfficeDto selectByUserId(Integer companyCd, String haUserId);

	/**
	 * 販促ユーザIDから所属店舗を取得する(複数)
	 * 販促ユーザIDが所属する店舗グループ内の全店舗を取得
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザID
	 * @return 店舗のリスト
	 */
	@Sql(
			" SELECT " +
			"   *, " +
			"	COALESCE(OF_S_NAME, OF_NAME) AS OF_NAME_DISP " +
			" FROM " +
			"   office o " +
			" INNER JOIN tenpo_group_mapping tgm ON " +
			"   o.company_cd = tgm.company_cd " +
			" AND o.office_cd = tgm.office_cd " +
			" INNER JOIN hansoku_user hu ON " +
			"  tgm.company_cd = hu.company_cd " +
			" AND tgm.tenpo_group_no = hu.tenpo_group_no " +
			" WHERE " +
			"    o.company_cd = /*companyCd*/ " +
			" AND hu.ha_user_id = /*haUserId*/ " +
			"order by o.of_sort_no, o.office_cd"
		)
	@Arguments({"companyCd", "haUserId"})
	public List<OfficeDto> selectByUserId2(Integer companyCd, String haUserId);

	/**
	 * 販促ユーザIDから所属店舗を取得する(複数)<br/>
	 * 販促ユーザIDの全所属店舗が属している店舗グループ内の全店舗を取得<br/>
	 * <b>ただし「全店」店舗グループは除外する</b><br/>
	 * 例）<br/>
	 * <table border="1">
	 *   <tr>
	 *     <td>販促ユーザＡの所属店舗グループ</td>
	 *     <td>店舗グループＡ</td>
	 *   </tr>
	 *   <tr>
	 *     <td>販促ユーザＢの所属店舗グループ</td>
	 *     <td>店舗グループＢ</td>
	 *   </tr>
	 *   <tr>
	 *     <td>販促ユーザＣの所属店舗グループ</td>
	 *     <td>店舗グループＸ</td>
	 *   </tr>
	 *   <tr>
	 *     <td>店舗グループＡ（店舗グループ区分：単独）</td>
	 *     <td>店舗Ａ</td>
	 *   </tr>
	 *   <tr>
	 *     <td>店舗グループＢ（店舗グループ区分：単独）</td>
	 *     <td>店舗Ｂ</td>
	 *   </tr>
	 *   <tr>
	 *     <td>店舗グループＸ（店舗グループ区分：null）</td>
	 *     <td>店舗Ａ・Ｂ・Ｃ</td>
	 *   </tr>
	 *   <tr>
	 *     <td>店舗グループＺ（店舗グループ区分：全店）</td>
	 *     <td>店舗Ａ・Ｂ・Ｃ・Ｄ・Ｅ</td>
	 *   </tr>
	 * </table>
	 * 店舗グループが上記のとおりに定義されているとき、販促ユーザＡ・Ｂ・Ｃがこのメソッドを実行すると全員店舗Ａ・Ｂ・Ｃが取得できる
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザID
	 * @return 店舗のリスト
	 */
	@Sql(
			  " SELECT DISTINCT"
		   +        " o.*"
		   +       ", COALESCE(o.of_s_name, of_name) AS of_name_disp"
		   +   " FROM office o"
		   +  " INNER JOIN tenpo_group_mapping m1"
		   +     " ON o.office_cd = m1.office_cd"
		   +    " AND o.company_cd = m1.company_cd"
		   +  " INNER JOIN tenpo_group tg"
		   +     " ON m1.tenpo_group_no = tg.tenpo_group_no"
		   +    " AND m1.company_cd = tg.company_cd"
		   +  " INNER JOIN tenpo_group_mapping m2"
		   +     " ON tg.tenpo_group_no = m2.tenpo_group_no"
		   +    " AND tg.company_cd = m2.company_cd"
		   +  " INNER JOIN tenpo_group_mapping m3"
		   +     " ON m2.office_cd = m3.office_cd"
		   +    " AND m2.company_cd = m3.company_cd"
		   +  " INNER JOIN hansoku_user hu"
		   +     " ON m3.tenpo_group_no = hu.tenpo_group_no"
		   +    " AND m3.company_cd = hu.company_cd"
		   +  " WHERE hu.company_cd = /*companyCd*/"
		   +    " AND hu.ha_user_id = /*haUserId*/"
		   +    " AND (tg.tenpo_group_kbn = '1' OR tg.tenpo_group_kbn IS NULL)"
		   +  " ORDER BY"
		   +        " o.of_sort_no"
		   +       ", o.office_cd"
		)
	@Arguments({"companyCd", "haUserId"})
	public List<OfficeDto> selectByUserId3(Integer companyCd, String haUserId);

	/**
	 * オフィスコードをキーに店舗を取得する（表示用店舗名を同時取得）
	 * @param officeCd
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   o.*, " +
			"   COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			" FROM " +
			"   office o " +
			" WHERE " +
			"    o.office_cd = /*officeCd*/ ")
	@Arguments({"officeCd"})
	public OfficeDto selectByofficeCd(Integer officeCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT office_cd, of_name " +
			"FROM OFFICE " +
			"WHERE " +
			"COMPANY_CD = /*companyCd*/ and office_cd = /*officeCd*/"
			)
	@Arguments({"companyCd", "officeCd"})
	public OfficeDto selectSimpleById(Integer companyCd, Integer officeCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT count(1) FROM office " +
			"WHERE company_cd = /*companyCd*/"
			)
	@Arguments({"companyCd"})
	public int selectCnt(Integer companyCd);

	/**
	 * 顧客のセルフ属性登録の対象店舗
	 * ※顧客の所属店舗が0又は2以上でユーザが単独店舗所属じゃないとき使用
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param kaiinNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"o.*, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tgm.company_cd = /*companyCd*/ " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
				"AND o.office_cd = tgm.office_cd " +
			"LEFT JOIN " +
				"reservation r " +
			"ON " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.kaiin_no = /*kaiinNo*/ " +
				"AND o.office_cd = r.office_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"COALESCE(r.upd_date, '1900-01-01 00:00:00.000') DESC, o.office_cd ASC " +
			"LIMIT 1 ")
	@Arguments({"companyCd", "tenpoGroupNo", "kaiinNo"})
	public OfficeDto selectSelfRegistrationOffice(Integer companyCd, Integer tenpoGroupNo, String kaiinNo);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"update office set lm_goods_disp_tax_kbn = /*lmGoodsDispTaxKbn*/, upd_user = /*userId*/, upd_date = current_timestamp " +
			"where " +
			"company_cd = /*companyCd*/ and office_cd = /*officeCd*/"
			)
	@Arguments({"companyCd", "officeCd", "lmGoodsDispTaxKbn", "userId"})
	public int updateLmGoodsDispTaxKbn(Integer companyCd, Integer officeCd, String lmGoodsDispTaxKbn, String userId);


	@Sql(
	" SELECT " +
	"     o1.* " +
	"     ,COALESCE(h1.item_name, '未設定') || 'エリア' AS area_name " +
	"     ,r1.syoukai_map_url " +
	"     ,rpc1.possible_count " +
	" FROM " +
	"     office o1 " +
	"     LEFT JOIN hanyou_mast h1 " +
	"     ON  o1.of_add_cd = h1.item_cd " +
	"     AND h1.hanyou_cd = '0000000153' " +
	"     LEFT JOIN reservation_text_management r1 " +
	"     ON  o1.company_cd = r1.company_cd " +
	"     AND o1.office_cd = r1.office_cd " +
	"     LEFT JOIN reservation_possible_count rpc1 " +
	"     ON  o1.company_cd = rpc1.company_cd " +
	"     AND o1.office_cd = rpc1.office_cd " +
	" WHERE " +
	"     o1.company_cd = /*companyCd*/ " +
	" /*IF null != officeCd*/ AND o1.office_cd = /*officeCd*/ /*END*/ " +
	" ORDER BY " +
	"     h1.dsp_order ASC NULLS LAST " +
	"     ,o1.of_sort_no ASC NULLS LAST " +
	"     ,o1.office_cd ASC " +
	" /*IF null != limit*/ LIMIT /*limit*/ /*END*/ " +
	" /*IF null != offset*/ OFFSET /*offset*/ /*END*/ "
	)
	@Arguments({"companyCd", "officeCd", "limit", "offset"})
	public List<OfficeDto> selectOfficeInAreaForSns(Integer companyCd, Integer officeCd, Integer limit, Integer offset);


	@Sql(
		" SELECT " +
		"     o1.* " +
		"     ,h1.item_name || 'エリア' AS area_name " +
		"     ,r1.syoukai_map_url " +
		"     ,rpc1.possible_count " +
		" FROM " +
		"     office o1 " +
		"     INNER JOIN kokyaku_office_mapping kom1 " +
		"     ON  o1.company_cd = kom1.company_cd " +
		"     AND o1.office_cd = kom1.office_cd " +
		"     INNER JOIN hanyou_mast h1 " +
//	"     ON  substr(o1.of_address1, 1, 3) = h1.item_cd " +
		"     ON  o1.of_add_cd = h1.item_cd " +
		"     LEFT JOIN reservation_text_management r1 " +
		"     ON  o1.company_cd = r1.company_cd " +
		"     AND o1.office_cd = r1.office_cd " +
		"     LEFT JOIN reservation_possible_count rpc1 " +
		"     ON  o1.company_cd = rpc1.company_cd " +
		"     AND o1.office_cd = rpc1.office_cd " +
		" WHERE " +
		"     o1.company_cd = /*companyCd*/ " +
		" AND kom1.company_cd = /*companyCd*/ " +
		" AND kom1.kokyaku_cd = /*memberId*/ " +
		" /*IF null != officeCd*/ AND o1.office_cd = /*officeCd*/ /*END*/ " +
//	" AND h1.hanyou_cd = '0000000053' " +
		" AND h1.hanyou_cd = '0000000153' " +
//	" AND h1.item_cd ~ '^(?!^[0-9]+$)' " +
//	" AND h1.item_name IN ('北海道', '東北', '関東', '中部', '近畿', '中国', '四国', '九州・沖縄') " +
		" ORDER BY " +
		"     h1.dsp_order ASC " +
		"     ,o1.office_cd ASC " +
		" /*IF null != limit*/ LIMIT /*limit*/ /*END*/ " +
		" /*IF null != offset*/ OFFSET /*offset*/ /*END*/ "
			)
	@Arguments({"companyCd", "officeCd", "limit", "offset", "memberId"})
	public List<OfficeDto> selectOfficeInAreaForReservation(Integer companyCd, Integer officeCd, Integer limit, Integer offset, Integer memberId);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"company_cd, office_cd, of_name " +
			"FROM OFFICE " +
			"WHERE " +
			"COMPANY_CD = /*companyCd*/ ORDER BY OF_SORT_NO, OFFICE_CD"
			)
	@Arguments("company_cd")
	public List<OfficeDto> selectSimpleByCompanyCd(Integer companyCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"company_cd, office_cd, of_name, " +
			"outside_rezept_csv_dir, outside_rezept_csv_pass " +
			"FROM OFFICE " +
			"WHERE " +
			"COMPANY_CD = /*companyCd*/ ORDER BY OF_SORT_NO, OFFICE_CD"
			)
	@Arguments("companyCd")
	public List<OfficeDto> selectSimpleOutsideRezeptByCompanyCd(Integer companyCd);


	/**
	 * 他社レセコン連携用の設定項目
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param outsideRezeptCsvDir
	 * @param outsideRezeptCsvPass
	 * @param userId
	 * @return
	 */
	@Sql(
			"update office set outside_rezept_csv_dir = /*outsideRezeptCsvDir*/, outside_rezept_csv_pass = /*outsideRezeptCsvPass*/, upd_user = /*userId*/, upd_date = current_timestamp " +
			"where " +
			"company_cd = /*companyCd*/ and office_cd = /*officeCd*/"
			)
	@Arguments({"companyCd", "officeCd", "outsideRezeptCsvDir", "outsideRezeptCsvPass", "userId"})
	public int updateOutsideRezept(Integer companyCd, Integer officeCd, String outsideRezeptCsvDir, String outsideRezeptCsvPass, String userId);

	/**
	 * 他社レセコン連携
	 * 顧客所属店舗のcsvフォルダ、zipパスワード
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
		"SELECT " +
		"office.company_cd, " +
		"office.office_cd, " +
		"office.outside_rezept_csv_dir, " +
		"office.outside_rezept_csv_pass " +
		"FROM kokyaku_office_mapping " +
		"inner join office on (office.company_cd = kokyaku_office_mapping.company_cd and office.office_cd = kokyaku_office_mapping.office_cd) " +
		"WHERE kokyaku_office_mapping.company_cd = /*companyCd*/ " +
		"AND kokyaku_office_mapping.kokyaku_cd = /*kokyakuCd*/ " +
		"order by office.office_cd"
		)
	@Arguments({ "companyCd", "kokyakuCd" })
	public List<OfficeDto> selectOutsideRezeptKeyByKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * 他社レセコン連携してる店舗リスト
	 *
	 * @return
	 */
	@Sql(
		"select " +
		"company.company_cd, company.co_sya_mei, " +
		"hanyou_mast.item_name as rezept_name, " +
		"office.office_cd, office.of_name, " +
		"office.outside_rezept_csv_dir " +
		"from office " +
		"inner join company on (outside_rezept_cd is not null and company.company_cd = office.company_cd) " +
		"inner join hanyou_mast on (hanyou_mast.hanyou_cd = '" + HmConst.HCD_OUTSIDE_REZEPT_CD + "' and item_cd = outside_rezept_cd) " +
		"/*IF companyCd != null*/where office.company_cd = /*companyCd*//*END*/ " +
		"order by office.company_cd, office.office_cd"
		)
	@Arguments({ "companyCd" })
	public List<OfficeDto> selectRezeptOffice(Integer companyCd);

	/**
	 * 店舗存在チェック
	 * @param 会社コード
	 * @param 店舗コード
	 * @return 有:true,無:false
	 */
	@Sql("SELECT count(1) > 0 from office where company_cd = /*companyCd*/ and office_cd = /*officeCd*/")
	@Arguments( { "companyCd", "officeCd" })
	public boolean isOfficeCd(Integer companyCd, Integer officeCd);

}
