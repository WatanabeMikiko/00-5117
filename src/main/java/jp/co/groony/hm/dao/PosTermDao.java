/**
 * @author shimajiri;2010/12/03
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.PosTermDto;

/**
 * POS端末Dao
 * @author shimajiri
 *
 */
@S2Dao(bean=PosTermDto.class)
public interface PosTermDao {

	/**
	 * 全件取得
	 * @author shimajiri;2010/12/03
	 * @return
	 */
	public PosTermDto[] selectAll();

	/**
	 * 主キー検索
	 * @author shimajiri;2010/12/03
	 * @param companyCd
	 * @param officeCd
	 * @param potTermId
	 * @return
	 */
	@Sql("SELECT * FROM pos_term \r\n" + 
			"WHERE company_cd = /*companyCd*/ \r\n" + 
			"AND office_cd = /*officeCd*/ \r\n" + 
			"AND pot_term_id = /*potTermId*/ "
		)
	@Arguments({ "companyCd", "officeCd", "potTermId" })
	public PosTermDto selectById(Integer companyCd, Integer officeCd,String potTermId);
	
	/**
	 * 最終同期日取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"MAX(sync_date) " +
			"FROM " +
				"pos_term " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ "
		)
	@Arguments({ "companyCd", "officeCd" })
	public Timestamp selectPosSyncDate(Integer companyCd, Integer officeCd);
	
	/**
	 * 店舗グループの最終同期日取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"MIN(pt.sync_date) " +
			"FROM ( " +
				"SELECT " +
					"office_cd,COALESCE(MAX(sync_date),to_timestamp('1','yyyy')) AS sync_date " +
				"FROM " +
					"pos_term " +
				"WHERE " +
					"pos_term.company_cd = /*companyCd*/ " +
				"GROUP BY " +
					"office_cd " +
			") pt " +
			"WHERE " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"WHERE " +
						"tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND pt.office_cd = tgm.office_cd " +
				") "
		)
	@Arguments({ "companyCd", "tenpoGroupNo" })
	public Timestamp selectPosSyncDateTenpoGroup(Integer companyCd, Integer tenpoGroupNo);
	
	/**
	 * 登録
	 * @author shimajiri;2010/12/03
	 * @param posTermDto
	 * @return
	 */
	public int insert(PosTermDto posTermDto);

	/**
	 * 更新
	 * @author shimajiri;2010/12/03
	 * @param posTermDto
	 * @return
	 */
	public int update(PosTermDto posTermDto);

	/**
	 * 更新（まとめて）
	 * @author shimajiri;2010/12/03
	 * @param posTermDto
	 * @return
	 */
	public int updateList(List<PosTermDto> posTermDtoList);

	/**
	 * 端末ID更新
	 * @author shimajiri;2010/12/13
	 * @param companyCd
	 * @param officeCd
	 * @param oldTermId
	 * @param newTermId
	 * @param update
	 * @return
	 */
	@Sql(
			"UPDATE pos_term " +
			"SET " +
			"upd_date = /*update*/ ," +
			"pot_term_id = /*newTermId*/ ," +
			"upd_user = /*haUserId*/ ," +
			"term_name = /*termName*/ ," +
			"sync_flag = /*syncFlg*/ ," +
			"pot_model_kbn = /*potModelKbn*/ " +
			", cancel_receivable_apply_flag = /*cancelReceivableApplyFlag*/ " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND pot_term_id = /*oldTermId*/  "
	)
	@Arguments({"companyCd","officeCd","oldTermId","newTermId","update","haUserId","termName","syncFlg","potModelKbn","cancelReceivableApplyFlag"})
	public int updateTermId(Integer companyCd,Integer officeCd,String oldTermId,String newTermId,Timestamp update,
			String haUserId,String termName,boolean syncFlg,String potModelKbn, boolean cancelReceivableApplyFlag);	
	
	/**
	 * 削除
	 * @author shimajiri;2010/12/03
	 * @param posTermDto
	 * @return
	 */
	public int delete(PosTermDto posTermDto);

	/**
	 * 会社の端末台数
	 * @author shimajiri;2010/12/03
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT count(1) FROM pos_term pt " +
			"WHERE company_cd = /*companyCd*/ " 
	)
	@Arguments({"companyCd"})
	public Integer selectByCompanyCd(Integer companyCd);

	/**
	 * 店舗グループの端末台数
	 * @author shimajiri;2010/12/03
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT count(1) FROM pos_term pt " +
			"LEFT OUTER JOIN tenpo_group_mapping o " +
			"ON pt.office_cd = o.office_cd " +
			"AND pt.company_cd = o.company_cd " +
			"WHERE tenpo_group_no = /*tenpoGroupNo*/ " 
	)
	@Arguments({"tenpoGroupNo"})
	public Integer selectByTgNo(Integer tenpoGroupNo);

	/**
	 * 店舗ごとの端末リスト取得
	 * @author shimajiri;2010/12/07
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT *, pot_term_id AS potTermIdPara FROM pos_term " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"ORDER BY pot_term_id ASC "
	)
	@Arguments({"companyCd","officeCd"})
	public List<PosTermDto> selectOfficeTermList(Integer companyCd ,Integer officeCd);

	/**
	 * 店舗ごとの端末リスト取得
	 * @author shimajiri;2010/12/07
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT pot_term_id FROM pos_term " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"ORDER BY CAST(pot_term_id AS integer) DESC LIMIT 1 " 
	)
	@Arguments({"companyCd","officeCd"})
	public String selectMaxTermId(Integer companyCd ,Integer officeCd);
	
	/**
	 * 端末名検索
	 * @author shimajiri;2010/12/07
	 * @return
	 */
	@Sql(
			"SELECT count(1) " +
			"FROM pos_term " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND term_name = /*termName*/ "
	)
	@Arguments({ "companyCd", "officeCd", "termName" })
	public Integer selectUnycName(Integer companyCd, Integer officeCd,String potTermName);
	
	@Sql(
			"UPDATE " +
				"pos_term " +
			"SET " +
				"sync_date = CURRENT_TIMESTAMP, " +
				"upd_date = CURRENT_TIMESTAMP, " +
				"upd_user = /*updUser*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"office_cd = /*officeCd*/ " +
				"AND " +
				"pot_term_id = /*termId*/  "
	)
	@Arguments( { "companyCd", "officeCd", "termId", "updUser" } )
	public int updateSyncDate( Integer companyCd, Integer officeCd, String termId, String updUser );
	
	/**
	 * 店舗のPOS端末の機種区分を取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"DISTINCT(pot_model_kbn) " +
			"FROM " +
				"pos_term " +
			"WHERE  " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ ")
	@Arguments({"companyCd", "officeCd"})
	public List<String> selectPotModelKbn(Integer companyCd, Integer officeCd);

	/**
	 * 会社コード・店舗コード・機種区分をキーに件数を取得
	 * @param companyCd
	 * @param officeCd
	 * @param potModelKbn
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"pos_term " +
			"WHERE  " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND pot_model_kbn = /*potModelKbn*/ ")
	@Arguments({"companyCd", "officeCd", "potModelKbn"})
	public int selectPotModelKbnCount(Integer companyCd, Integer officeCd, String potModelKbn);

	/**
	 * 端末数取得
	 * @return
	 */
	@Sql(
			"SELECT count(1) " +
			"FROM pos_term " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND pot_term_id = /*potTermId*/ "
	)
	@Arguments({ "companyCd", "officeCd", "potTermId" })
	public int selectCount(Integer companyCd, Integer officeCd, String potTermId);

	/**
	 * 端末数取得
	 * @return
	 */
	@Sql(
			"SELECT pt.*, c.co_sya_mei, o.of_name, " +
			"       psdm.table_name, psdm.sync_key_date_start, psdm.sync_key_date_end, " +
			"       psdm.sync_data_count, psdm.upd_date AS psdm_upd_date " +
			"FROM company c " +
			"INNER JOIN office o " +
			"ON o.company_cd = c.company_cd " +
			"INNER JOIN pos_term pt " +
			"ON pt.company_cd = o.company_cd " +
			"AND pt.office_cd = o.office_cd " +
			"LEFT JOIN pos_sync_down_management psdm " +
			"ON psdm.company_cd = pt.company_cd " +
			"AND psdm.office_cd = pt.office_cd " +
			"AND psdm.term_id = pt.pot_term_id " +
			"ORDER BY c.company_cd, o.office_cd, CAST(pt.pot_term_id as integer) "
	)
	public List<PosTermDto> selectPosSyncDownManagement();

	static String selectSql =
			"SELECT pt.*, c.co_sya_mei, o.of_name " +
			"FROM company c " +

			"INNER JOIN office o " +
			"ON o.company_cd = c.company_cd " +

			"INNER JOIN pos_term pt " +
			"ON pt.company_cd = o.company_cd " +
			"AND pt.office_cd = o.office_cd ";

	static String orderBySql =
			"ORDER BY c.company_cd, o.office_cd, CAST(pt.pot_term_id AS integer) ";

	/**
	 * 引数のバージョンコードじゃない端末を取得
	 * @return
	 */
	@Sql(
			selectSql +

			"WHERE " +
				"CASE WHEN pt.term_version IS NOT NULL AND NOT position('/' in pt.term_version) = 0 " +
					"THEN CAST(substring(pt.term_version from 0 for position('/' in pt.term_version)) AS integer) " +
					"ELSE 0 " +
				"END != /*versionCd*/14523 " +
			"AND term_version_check_flag = true " +
			"AND pos_app_kbn = /*posAppKbn*/ " +

			orderBySql
	)
	@Arguments({ "versionCd", "posAppKbn" })
	public List<PosTermDto> selectNotTermVersion(Integer versionCd, String posAppKbn);

	/**
	 * 引数のOSバージョンじゃない端末を取得
	 * @return
	 */
	@Sql(
			selectSql +

			"WHERE COALESCE(term_os_version, '') != /*osVersion*/'2.1.3' " +
			"AND os_version_check_flag = true " +
			"AND pos_app_kbn = /*posAppKbn*/ " +

			orderBySql
	)
	@Arguments({ "osVersion", "posAppKbn" })
	public List<PosTermDto> selectNotOSVersion(String osVersion, String posAppKbn);

	/**
	 * 同期日が引数の日数より前の端末を取得
	 * @return
	 */
	@Sql(
			selectSql +

			"WHERE COALESCE(pt.sync_date, '2000/01/01') < current_date - /*beforeDays*/ " +
			"AND sync_date_check_flag = true " +

			orderBySql
	)
	@Arguments({ "beforeDays" })
	public List<PosTermDto> selectSyncDateBefore(Integer beforeDays);
}
