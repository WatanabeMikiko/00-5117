/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.ProcessDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 工程DAO
 *
 * @author kakuta
 */
@S2Dao(bean=ProcessDto.class)
public interface ProcessDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public ProcessDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param processId
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "process_id" })
	public ProcessDto selectById(Integer companyCd, Integer officeCd,
			Integer processId);

//	/**
//	 * 店舗単位の工程一覧の取得
//	 *
//	 * @param companyCd
//	 * @param officeCd
//	 */
//	@Sql(
//		"SELECT " +
//			"company_cd, " +
//			"office_cd, " +
//			"process_id, " +
//			"process_name, " +
//			"process_name_kana, " +
//			"delete_flg, " +
//			"reg_user, " +
//			"reg_date, " +
//			"upd_user, " +
//			"upd_date " +
//		"FROM " +
//			"process " +
//		"WHERE " +
//			"company_cd = /*companyCd*/ " +
//			"AND office_cd = /*officeCd*/ " +
//		"ORDER BY process_id"
//	)
//	@Arguments({ "companyCd", "officeCd" })
//	public List<ProcessDto> getProcessList(Integer companyCd,Integer officeCd);

//	/**
//	 * 会社単位の工程一覧の取得
//	 *
//	 * @param companyCd
//	 */
//	@Sql(
//		"SELECT " +
//			"company_cd, " +
//			"office_cd, " +
//			"process_id, " +
//			"process_name, " +
//			"process_name_kana, " +
//			"delete_flg, " +
//			"reg_user, " +
//			"reg_date, " +
//			"upd_user, " +
//			"upd_date " +
//		"FROM " +
//			"process " +
//		"WHERE " +
//			"company_cd = /*companyCd*/ " +
//		"ORDER BY process_id"
//	)
//	@Arguments({ "companyCd" })
//	public List<ProcessDto> getProcessListByCompanyCd(Integer companyCd);

	/**
	 * 一覧検索件数
	 *
	 * @param companyCd
	 * @param schProcessName
	 * @param schProcessNameKashira
	 *
	 * @return
	 */
	@Sql(
			"select " +
				"count(1) " +
			"from process " +
			"where company_cd = /*companyCd*/ " +
			"and office_cd = /*officeCd*/ " +
			"and delete_flg = false " +
			"/*IF schProcessName != null*/and ((process_name LIKE '%' || /*schProcessName*/ || '%') OR (process_name_kana LIKE '%' || /*schProcessName*/ || '%'))/*END*/ " +
			"/*IF schProcessNameKashira != null*/and ((substr(process_name, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')) " +
			"OR (substr(process_name_kana, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')))/*END*/ "
		)
	@Arguments({ "companyCd", "officeCd","schProcessName", "schProcessNameKashira" })
	public int selCntBySchKey(Integer companyCd, Integer officeCd, String schProcessName, String[] schProcessNameKashira);

	/**
	 * 一覧検索
	 *
	 * @param companyCd
	 * @param schSeEquipmentName
	 * @param schSeEquipmentNameShort
	 * @param schSeEquipmentNameKashira
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 *
	 * @return
	 */
	@Sql(
			"select * " +
			"from process " +
			"where company_cd = /*companyCd*/ " +
			"and office_cd = /*officeCd*/ " +
			"and delete_flg = false " +
			"/*IF schProcessName != null*/and ((process_name LIKE '%' || /*schProcessName*/ || '%') OR (process_name_kana LIKE '%' || /*schProcessName*/ || '%'))/*END*/ " +
			"/*IF schProcessNameKashira != null*/and ((substr(process_name, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')) " +
			"OR (substr(process_name_kana, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')))/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PROCESS_ASC*/ORDER BY process_name_kana ASC, process_name ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PROCESS_DESC*/ORDER BY process_name_kana DESC, process_name DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
		)
	@Arguments({ "companyCd", "officeCd","schProcessName", "schProcessNameKashira", "sortType", "dispCntFrom", "dispCnt" })
	public List<ProcessDto> selPageBySchKey(Integer companyCd, Integer officeCd, String schProcessName, String[] schProcessNameKashira,
			String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 一覧検索件数
	 *
	 * @param companyCd
	 * @param schProcessName
	 * @param schProcessNameKashira
	 *
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1) " +
			"FROM ( " +
			"SELECT " +
				"p.process_id, p.process_name, p.process_name_kana, " +
				"SUM(COALESCE(pdcnt.cnt, 0)) AS item_num " +
			"FROM " +
				"process p " +
			"LEFT JOIN ( " +
				"SELECT " +
					"pd.office_cd, pd.process_id, COUNT(pd.company_cd) AS cnt " +
				"FROM " +
					"process_details pd " +
				"WHERE " +
					"pd.company_cd = /*companyCd*/ " +
				"GROUP BY " +
					"pd.process_id, pd.office_cd  " +
			") pdcnt " +
			"ON " +
				"p.office_cd = pdcnt.office_cd " +
				"AND p.process_id = pdcnt.process_id " +
			"WHERE " +
				"p.company_cd = /*companyCd*/ " +
				"AND NOT p.delete_flg " +
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM ( " +
						"SELECT " +
							"DISTINCT x.process_id " +
						"FROM ( " +
							"SELECT " +
								"office_cd, process_id " +
							"FROM ( " +
								"SELECT " +
									"office_cd " +
								"FROM " +
									"office " +
								"WHERE " +
									"company_cd = /*companyCd*/ " +
							") ox " +
							"CROSS JOIN ( " +
								"SELECT " +
									"DISTINCT process_id " +
								"FROM " +
									"process " +
								"WHERE " +
									"company_cd = /*companyCd*/ " +
									"AND NOT delete_flg " +
							") px " +
						") x " +
						"LEFT JOIN " +
							"process pn " +
						"ON " +
							"pn.company_cd = /*companyCd*/ " +
							"AND NOT pn.delete_flg " +
							"AND x.office_cd = pn.office_cd " +
							"AND x.process_id = pn.process_id " +
						"WHERE " +
							"pn.process_id IS NULL " +
					") n " +
					"WHERE " +
						"p.process_id = n.process_id " +
				") " +
				"/*IF schProcessName != null*/and ((p.process_name LIKE '%' || /*schProcessName*/ || '%') OR (p.process_name_kana LIKE '%' || /*schProcessName*/ || '%'))/*END*/ " +
				"/*IF schProcessNameKashira != null*/and ((substr(p.process_name, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')) " +
				"OR (substr(process_name_kana, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')))/*END*/ " +
			"GROUP BY " +
				"p.process_id,p.process_name,p.process_name_kana " +
			") p "
		)
	@Arguments({ "companyCd","schProcessName", "schProcessNameKashira" })
	public int selCntBySchKeyAll(Integer companyCd, String schProcessName, String[] schProcessNameKashira);

	/**
	 * 一覧検索件数
	 *
	 * @param companyCd
	 * @param schProcessName
	 * @param schProcessNameKashira
	 *
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1) " +
			"FROM ( " +
			"SELECT " +
				"p.process_id, p.process_name, p.process_name_kana, " +
				"SUM(COALESCE(prcnt.cnt, 0)) AS item_num " +
			"FROM " +
				"process p " +
			"LEFT JOIN ( " +
				"SELECT " +
					"pr.office_cd, pr.process_id, COUNT(pr.company_cd) AS cnt " +
				"FROM " +
					"process_round pr " +
				"WHERE " +
					"pr.company_cd = /*companyCd*/ " +
				"GROUP BY " +
					"pr.process_id, pr.office_cd  " +
			") prcnt " +
			"ON " +
				"p.office_cd = prcnt.office_cd " +
				"AND p.process_id = prcnt.process_id " +
			"WHERE " +
				"p.company_cd = /*companyCd*/ " +
				"AND NOT p.delete_flg " +
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM ( " +
						"SELECT " +
							"DISTINCT x.process_id " +
						"FROM ( " +
							"SELECT " +
								"office_cd, process_id " +
							"FROM ( " +
								"SELECT " +
									"office_cd " +
								"FROM " +
									"office " +
								"WHERE " +
									"company_cd = /*companyCd*/ " +
							") ox " +
							"CROSS JOIN ( " +
								"SELECT " +
									"DISTINCT process_id " +
								"FROM " +
									"process " +
								"WHERE " +
									"company_cd = /*companyCd*/ " +
									"AND NOT delete_flg " +
							") px " +
						") x " +
						"LEFT JOIN " +
							"process pn " +
						"ON " +
							"pn.company_cd = /*companyCd*/ " +
							"AND NOT pn.delete_flg " +
							"AND x.office_cd = pn.office_cd " +
							"AND x.process_id = pn.process_id " +
						"WHERE " +
							"pn.process_id IS NULL " +
					") n " +
					"WHERE " +
						"p.process_id = n.process_id " +
				") " +
				"/*IF schProcessName != null*/and ((p.process_name LIKE '%' || /*schProcessName*/ || '%') OR (p.process_name_kana LIKE '%' || /*schProcessName*/ || '%'))/*END*/ " +
				"/*IF schProcessNameKashira != null*/and ((substr(p.process_name, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')) " +
				"OR (substr(process_name_kana, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')))/*END*/ " +
			"GROUP BY " +
				"p.process_id,p.process_name,p.process_name_kana " +
			") p "
		)
	@Arguments({ "companyCd","schProcessName", "schProcessNameKashira" })
	public int selProcessRoundCntBySchKeyAll(Integer companyCd, String schProcessName, String[] schProcessNameKashira);

//	/**
//	 * 一覧検索
//	 *
//	 * @param companyCd
//	 * @param schSeEquipmentName
//	 * @param schSeEquipmentNameShort
//	 * @param schSeEquipmentNameKashira
//	 * @param sortType
//	 * @param dispCntFrom
//	 * @param dispCnt
//	 *
//	 * @return
//	 */
//	@Sql(
//			"SELECT company_cd, process_id, process_name, process_name_kana, COUNT(1) AS p_cnt " +
//			"FROM process p " +
//			"WHERE company_cd = /*companyCd*/ " +
//			"AND EXISTS ( " +
//				"SELECT * " +
//				"FROM office o " +
//				"WHERE o.company_cd = /*companyCd*/ AND p.office_cd = o.office_cd ) " +
//			"GROUP BY company_cd, process_id, process_name, process_name_kana " +
//			"HAVING COUNT(1) = (SELECT COUNT(1) FROM office WHERE company_cd = /*companyCd*/) " +
//			"/*IF schProcessName != null*/and ((process_name LIKE '%' || /*schProcessName*/ || '%') OR (process_name_kana LIKE '%' || /*schProcessName*/ || '%'))/*END*/ " +
//			"/*IF schProcessNameKashira != null*/and ((substr(process_name, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')) " +
//			"OR (substr(process_name_kana, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')))/*END*/ " +
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PROCESS_ASC*/ORDER BY process_name_kana ASC, process_name ASC/*END*/ " +
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PROCESS_DESC*/ORDER BY process_name_kana DESC, process_name DESC/*END*/ " +
//			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
//		)
//	@Arguments({ "companyCd","schProcessName", "schProcessNameKashira", "sortType", "dispCntFrom", "dispCnt" })
//	public List<ProcessDto> selPageBySchKeyAll(Integer companyCd, String schProcessName, String[] schProcessNameKashira,
//			String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 工程ID シーケンスネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('process_process_id_no_seq') AS SEQ")
	public String getNextvalKyaKaiinNoSeq();

	/**
	 * 工程ID 最大値取得
	 * @return
	 */
	@Sql("SELECT MAX(process_id) " +
	"FROM process " +
	"WHERE " +
		"company_cd = /*companyCd*/ " +
	"GROUP BY company_cd " )
	@Arguments({ "companyCd" })
	public int getMaxPid(Integer companyCd);

//	/**
//	 * 一括時表示対象 取得
//	 * @return
//	 */
//	@Sql(
//		"select " +
//			"process.company_cd, " +
//			"process.process_id, " +
//			"process.process_name, " +
//			"process.process_name_kana " +
//		"from process " +
//			"inner join " +
//			"(select proc.process_id from " +
//			"(select count(1) as proc_cnt, process_id from process " +
//		"where company_cd = /*companyCd*/ group by process_id) proc " +
//			"inner join (select count(1) as offc_cnt from office where company_cd = /*companyCd*/) offc " +
//			"on (proc.proc_cnt = offc.offc_cnt)) zenten_proc " +
//			"on (process.process_id = zenten_proc.process_id) " +
//			"where process.company_cd = /*companyCd*/ " +
//		"group by process.company_cd, process.process_id, process.process_name, process.process_name_kana "
//	)
//	@Arguments({ "companyCd" })
//	public int selAllDspList(Integer companyCd);
//	//TODO 2/17 ITEM update,delete

	/**
	 *
	 * @param
	 * @return
	 */
	@Sql(
		"UPDATE process SET " +
			"upd_date = /*updDate*/, " +
			"upd_user = /*userId*/, " +
			"delete_flg = false, " +
			"process_name = /*processName*/, " +
			"process_name_kana = /*processNameKana*/ " +
		"WHERE " +
			"process_id = /*processId*/ " +
			"AND company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ "
//			"AND upd_date = /*updDate*/ "
		)
	@Arguments({ "companyCd", "officeCd", "processId", "updDate", "userId", "processName", "processNameKana" })
	public int updateAllOffice(
			Integer companyCd,
			Integer officeCd,
			Integer processId,
			Timestamp updDate,
			String userId,
			String processName,
			String processNameKana
		);

	/**
	 * 一括List取得
	 *
	 * @return
	 */
	@Sql(
		"SELECT " +
			"company_cd, " +
			"process_id, " +
			"process_name, " +
			"process_name_kana, " +
			"COUNT(1) AS p_cnt " +
		"FROM process " +
		"WHERE company_cd = /*companyCd*/ " +
		"GROUP BY company_cd, process_id, process_name, process_name_kana " +
		"HAVING COUNT(1) >= (SELECT COUNT(1) FROM office WHERE company_cd = /*companyCd*/) "

	)
	@Arguments({ "companyCd" })
	public List<ProcessDto> selectEnclosedProcessList(Integer companyCd );

	/**
	 * オフィスコードで取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"p.*, " +
				"/*IF singleOfficeFlg*/false AS all_tenpo_process_flg, /*END*/" +
				"/*IF !singleOfficeFlg*/(n.process_id IS null) AS all_tenpo_process_flg, /*END*/" +
				"COALESCE(pdcnt.cnt, 0) AS item_num " +
			"FROM " +
				"process p " +
			"LEFT JOIN ( " +
				"SELECT " +
					"DISTINCT x.process_id " +
				"FROM ( " +
					"SELECT " +
						"office_cd, process_id " +
					"FROM ( " +
						"SELECT " +
							"office_cd " +
						"FROM " +
							"office " +
						"WHERE " +
							"company_cd = /*companyCd*/ " +
					") ox " +
					"CROSS JOIN ( " +
						"SELECT " +
							"DISTINCT process_id " +
						"FROM " +
							"process " +
						"WHERE " +
							"company_cd = /*companyCd*/ " +
							"AND NOT delete_flg " +
					") px " +
				") x " +
				"LEFT JOIN " +
					"process pn " +
				"ON " +
					"pn.company_cd = /*companyCd*/ " +
					"AND NOT pn.delete_flg " +
					"AND x.office_cd = pn.office_cd " +
					"AND x.process_id = pn.process_id " +
				"WHERE " +
					"pn.process_id IS NULL " +
			") n " +
			"ON " +
				"p.process_id = n.process_id " +
			"LEFT JOIN ( " +
				"SELECT " +
					"pd.process_id ,COUNT(pd.company_cd) AS cnt " +
				"FROM " +
					"process_details pd " +
				"WHERE " +
					"pd.company_cd = /*companyCd*/ " +
					"AND pd.office_cd = /*officeCd*/ " +
				"GROUP BY " +
					"pd.process_id " +
			") pdcnt " +
			"ON " +
				"p.process_id = pdcnt.process_id " +
			"WHERE " +
				"p.company_cd = /*companyCd*/ " +
				"AND p.office_cd = /*officeCd*/ " +
				"AND NOT p.delete_flg " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PROCESS_ASC*/ORDER BY p.process_name_kana ASC, p.process_name ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PROCESS_DESC*/ORDER BY p.process_name_kana DESC, p.process_name DESC/*END*/ ")
	@Arguments({"companyCd", "officeCd", "sortType", "singleOfficeFlg"})
	public List<ProcessDto> selectByOfficeCd(Integer companyCd, Integer officeCd, String sortType, boolean singleOfficeFlg);

	/**
	 * 一括設定の工程を取得
	 *  DTOに工程ID、工程名称、工程名称カナ、商品関連数しか入っていないのでそのままINSERT、UPDATE、DELETEしないで
	 * @param companyCd
	 * @param sortType
	 * @return
	 */
	@Sql(	"SELECT " +
				"p.process_id, p.process_name, p.process_name_kana, " +
				"SUM(COALESCE(pdcnt.cnt, 0)) AS item_num " +
			"FROM " +
				"process p " +
			"LEFT JOIN ( " +
				"SELECT " +
					"pd.office_cd, pd.process_id, COUNT(pd.company_cd) AS cnt " +
				"FROM " +
					"process_details pd " +
				"WHERE " +
					"pd.company_cd = /*companyCd*/ " +
				"GROUP BY " +
					"pd.process_id, pd.office_cd  " +
			") pdcnt " +
			"ON " +
				"p.office_cd = pdcnt.office_cd " +
				"AND p.process_id = pdcnt.process_id " +
			"WHERE " +
				"p.company_cd = /*companyCd*/ " +
				"AND NOT p.delete_flg " +
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM ( " +
						"SELECT " +
							"DISTINCT x.process_id " +
						"FROM ( " +
							"SELECT " +
								"office_cd, process_id " +
							"FROM ( " +
								"SELECT " +
									"office_cd " +
								"FROM " +
									"office " +
								"WHERE " +
									"company_cd = /*companyCd*/ " +
							") ox " +
							"CROSS JOIN ( " +
								"SELECT " +
									"DISTINCT process_id " +
								"FROM " +
									"process " +
								"WHERE " +
									"company_cd = /*companyCd*/ " +
									"AND NOT delete_flg " +
							") px " +
						") x " +
						"LEFT JOIN " +
							"process pn " +
						"ON " +
							"pn.company_cd = /*companyCd*/ " +
							"AND NOT pn.delete_flg " +
							"AND x.office_cd = pn.office_cd " +
							"AND x.process_id = pn.process_id " +
						"WHERE " +
							"pn.process_id IS NULL " +
					") n " +
					"WHERE " +
						"p.process_id = n.process_id " +
				") " +
				"/*IF schProcessName != null*/and ((p.process_name LIKE '%' || /*schProcessName*/ || '%') OR (p.process_name_kana LIKE '%' || /*schProcessName*/ || '%'))/*END*/ " +
				"/*IF schProcessNameKashira != null*/and ((substr(p.process_name, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')) " +
				"OR (substr(process_name_kana, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')))/*END*/ " +
			"GROUP BY " +
				"p.process_id,p.process_name,p.process_name_kana " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PROCESS_ASC*/ORDER BY p.process_name_kana ASC, p.process_name ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PROCESS_DESC*/ORDER BY p.process_name_kana DESC, p.process_name DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/" )
	@Arguments({ "companyCd","schProcessName", "schProcessNameKashira", "sortType", "dispCntFrom", "dispCnt" })
	public List<ProcessDto> selectAllTenpoProcess(Integer companyCd, String schProcessName, String[] schProcessNameKashira,
			String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 一括設定の工程を取得
	 *  DTOに工程ID、工程名称、工程名称カナ、商品関連数しか入っていないのでそのままINSERT、UPDATE、DELETEしないで
	 * @param companyCd
	 * @param sortType
	 * @return
	 */
	@Sql(	"SELECT " +
				"p.process_id, p.process_name, p.process_name_kana, " +
				"SUM(COALESCE(prcnt.cnt, 0)) AS item_num " +
			"FROM " +
				"process p " +
			"LEFT JOIN ( " +
				"SELECT " +
					"pr.office_cd, pr.process_id, COUNT(pr.company_cd) AS cnt " +
				"FROM " +
					"process_round pr " +
				"WHERE " +
					"pr.company_cd = /*companyCd*/ " +
				"GROUP BY " +
					"pr.process_id, pr.office_cd  " +
			") prcnt " +
			"ON " +
				"p.office_cd = prcnt.office_cd " +
				"AND p.process_id = prcnt.process_id " +
			"WHERE " +
				"p.company_cd = /*companyCd*/ " +
				"AND NOT p.delete_flg " +
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM ( " +
						"SELECT " +
							"DISTINCT x.process_id " +
						"FROM ( " +
							"SELECT " +
								"office_cd, process_id " +
							"FROM ( " +
								"SELECT " +
									"office_cd " +
								"FROM " +
									"office " +
								"WHERE " +
									"company_cd = /*companyCd*/ " +
							") ox " +
							"CROSS JOIN ( " +
								"SELECT " +
									"DISTINCT process_id " +
								"FROM " +
									"process " +
								"WHERE " +
									"company_cd = /*companyCd*/ " +
									"AND NOT delete_flg " +
							") px " +
						") x " +
						"LEFT JOIN " +
							"process pn " +
						"ON " +
							"pn.company_cd = /*companyCd*/ " +
							"AND NOT pn.delete_flg " +
							"AND x.office_cd = pn.office_cd " +
							"AND x.process_id = pn.process_id " +
						"WHERE " +
							"pn.process_id IS NULL " +
					") n " +
					"WHERE " +
						"p.process_id = n.process_id " +
				") " +
				"/*IF schProcessName != null*/and ((p.process_name LIKE '%' || /*schProcessName*/ || '%') OR (p.process_name_kana LIKE '%' || /*schProcessName*/ || '%'))/*END*/ " +
				"/*IF schProcessNameKashira != null*/and ((substr(p.process_name, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')) " +
				"OR (substr(process_name_kana, 0,2) IN /*schProcessNameKashira*/('aaa','bbb')))/*END*/ " +
			"GROUP BY " +
				"p.process_id,p.process_name,p.process_name_kana " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PROCESS_ASC*/ORDER BY p.process_name_kana ASC, p.process_name ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PROCESS_DESC*/ORDER BY p.process_name_kana DESC, p.process_name DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/" )
	@Arguments({ "companyCd","schProcessName", "schProcessNameKashira", "sortType", "dispCntFrom", "dispCnt" })
	public List<ProcessDto> selectAllTenpoProcessRound(Integer companyCd, String schProcessName, String[] schProcessNameKashira,
			String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 一括設定の工程の工程ID一覧を取得（店舗追加時の処理用）
	 * @param companyCd
	 * @param insOfficeCd 追加した店舗のオフィスコード
	 * @return
	 */
	@Sql(	"SELECT " +
				"DISTINCT p.process_id " +
			"FROM " +
				"process p " +
			"WHERE " +
				"p.company_cd = /*companyCd*/ " +
				"AND NOT p.delete_flg " +
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM ( " +
						"SELECT " +
							"DISTINCT x.process_id " +
						"FROM ( " +
							"SELECT " +
								"office_cd, process_id " +
							"FROM ( " +
								"SELECT " +
									"office_cd " +
								"FROM " +
									"office " +
								"WHERE " +
									"company_cd = /*companyCd*/ " +
									"AND NOT office_cd = /*insOfficeCd*/ " +
							") ox " +
							"CROSS JOIN ( " +
								"SELECT " +
									"DISTINCT process_id " +
								"FROM " +
									"process " +
								"WHERE " +
									"company_cd = /*companyCd*/ " +
									"AND NOT delete_flg " +
							") px " +
						") x " +
						"LEFT JOIN " +
							"process pn " +
						"ON " +
							"pn.company_cd = /*companyCd*/ " +
							"AND NOT pn.delete_flg " +
							"AND x.office_cd = pn.office_cd " +
							"AND x.process_id = pn.process_id " +
						"WHERE " +
							"pn.process_id IS NULL " +
					") n " +
					"WHERE " +
						"p.process_id = n.process_id " +
				") ")
	@Arguments({"companyCd", "insOfficeCd"})
	public List<Integer> selectAllTenpoProcessIdList(Integer companyCd, Integer insOfficeCd);

	/**
	 * 工程IDから取得（オフィスコードが一番小さいデータ1件）
	 * @param companyCd
	 * @param processId
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"process " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND process_id = /*processId*/ " +
				"AND NOT delete_flg " +
			"ORDER BY " +
				"office_cd ASC " +
			"LIMIT 1 ")
	@Arguments({"companyCd", "processId"})
	public ProcessDto selectByProcessIdMinOfficeCd(Integer companyCd, Integer processId);

	/**
	 * @author kakuta
	 *
	 * @param processDto
	 * @return
	 */
//	@NoPersistentProperty("processId")
	public int insert(ProcessDto processDto);

	/**
	 * リストでインサート
	 * @param processList
	 * @return
	 */
	public int insertList(List<ProcessDto> processList);

	/**
	 * @author kakuta
	 *
	 * @param processDto
	 * @return
	 */
	public int update(ProcessDto processDto);

	/**
	 * 工程IDで一括アップデート
	 * @param companyCd
	 * @param processId
	 * @param processName
	 * @param processNameKana
	 * @param haUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"process " +
			"SET " +
				"process_name = /*processName*/, " +
				"process_name_kana = /*processNameKana*/, " +
				"upd_user = /*haUserId*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND process_id = /*processId*/ " +
				"AND NOT delete_flg ")
	@Arguments({"companyCd", "processId", "processName", "processNameKana", "haUserId"})
	public int updateAllTenpo(Integer companyCd, Integer processId, String processName, String processNameKana, String haUserId);

	/**
	 * 工程IDで削除フラグ一括アップデート
	 * @param companyCd
	 * @param processId
	 * @param processName
	 * @param processNameKana
	 * @param haUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"process " +
			"SET " +
				"delete_flg = true, " +
				"upd_user = /*haUserId*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND process_id = /*processId*/ " +
				"AND NOT delete_flg ")
	@Arguments({"companyCd", "processId", "haUserId"})
	public int updateDelFlgAllTenpo(Integer companyCd, Integer processId, String haUserId);

	/**
	 * @author kakuta
	 *
	 * @param processDto
	 * @return
	 */
	public int delete(ProcessDto processDto);

}
