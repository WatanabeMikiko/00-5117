/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuMileageDto;

/**
 * 顧客マイレージテーブルDAO
 * @author kyoya
 *
 */
@S2Dao(bean=KokyakuMileageDto.class)
public interface KokyakuMileageDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<KokyakuMileageDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param mileagePriority
	 * @return
	 */
	@Arguments( { "kya_mileage_no" })
	public KokyakuMileageDto selectById(Integer kyaMileageNo);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(KokyakuMileageDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(KokyakuMileageDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(KokyakuMileageDto dto);

	/**
	 * 顧客マイレージNoシーケンスを取得する
	 * @return gyousya_cd
	 */
	@Sql( "SELECT NEXTVAL('kokyaku_mileage_kya_mileage_no_seq') AS seq")
	public Integer getNextvalKyaMileageNoSeq();

	/**
	 * 会社コードと店舗グループNoと優先度で該当するレコード数を検索
	 * @author kyoya
	 * @param companyCd			会社コード
	 * @param haUserId			販促ユーザID
	 * @param sortType			ソート条件
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1) " +
			" FROM kokyaku_mileage km " +
			" WHERE km.company_cd = /*companyCd*/ " +
			" AND km.tenpo_group_no = /*tenpoGroupNo*/ " +
			" AND km.mileage_priority = /*mileagePriority*/ " +
			"/*IF exceptedKyaMileageNo != null*/AND km.kya_mileage_no != /*exceptedKyaMileageNo*//*END*/ "
	)
	@Arguments( { "companyCd", "tenpoGroupNo", "mileagePriority", "exceptedKyaMileageNo" })
	public int selCntBySchKey(Integer companyCd, Integer tenpoGroupNo, Integer mileagePriority, Integer exceptedKyaMileageNo);

	/**
	 * 会社コードと店舗グループNoと優先度で該当するレコード数を検索
	 * @author kyoya
	 * @param companyCd			会社コード
	 * @param haUserId			販促ユーザID
	 * @param sortType			ソート条件
	 * @return
	 */
	@Sql(
			"SELECT COUNT(*) " +
			" FROM kokyaku_mileage km " +
			" WHERE km.company_cd = /*companyCd*/ "
	)
	@Arguments( { "companyCd" })
	public int selectCntByCompanyCd(Integer companyCd);

	/**
	 * 会社コードと店舗グループNoと優先度で該当するレコード数を検索
	 * @author kyoya
	 * @param companyCd			会社コード
	 * @param haUserId			販促ユーザID
	 * @param sortType			ソート条件
	 * @return
	 */
	@Sql(
			"SELECT km.*, " +
			" COALESCE(o.of_s_name, tg.tenpo_group_name, (SELECT tg2.tenpo_group_name FROM tenpo_group tg2 WHERE tg2.tenpo_group_no = km.tenpo_group_no)) AS tenpo_group_name, " +
			" (SELECT tenpo_group_kbn FROM tenpo_group tg2 WHERE tg2.tenpo_group_no = km.tenpo_group_no) AS tenpo_group_kbn " +
			" FROM kokyaku_mileage km " +
			" LEFT JOIN tenpo_group tg " +
			" ON tg.tenpo_group_no = km.tenpo_group_no " +
			" AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
			" LEFT JOIN tenpo_group_mapping tgm " +
			" ON tgm.tenpo_group_no = tg.tenpo_group_no " +
			" LEFT JOIN office o " +
			" ON o.office_cd = tgm.office_cd" +
			" WHERE km.company_cd = /*companyCd*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_ASC*/ ORDER BY tg.tenpo_group_kbn ASC NULLS FIRST, o.of_sort_no ASC, o.office_cd ASC, km.mileage_priority ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_DESC*/ ORDER BY tg.tenpo_group_kbn DESC NULLS LAST, o.of_sort_no DESC, o.office_cd DESC, km.mileage_priority ASC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "companyCd", "sortType", "dispCntFrom", "dispCnt" })
	public List<KokyakuMileageDto> selectListByCompanyCd(Integer companyCd, String sortType, int dispCntFrom, int dispCnt);

	/**
	  * 会社コードと店舗グループNoと顧客コードと優先度で該当するレコード数を検索
	  * @author kyoya
	  * @param companyCd   会社コード
	  * @param haUserId   販促ユーザID
	  * @param sortType   ソート条件
	  * @return
	  */
	 @Sql(
	   "SELECT km.*, " +
	   " COALESCE(o.of_s_name, tg.tenpo_group_name, (SELECT tg2.tenpo_group_name FROM tenpo_group tg2 WHERE tg2.tenpo_group_no = km.tenpo_group_no)) AS tenpo_group_name, " +
	   " (SELECT tenpo_group_kbn FROM tenpo_group tg2 WHERE tg2.tenpo_group_no = km.tenpo_group_no) AS tenpo_group_kbn " +
	   " FROM kokyaku_mileage km " +
	   " LEFT JOIN tenpo_group tg " +
	   " ON tg.tenpo_group_no = km.tenpo_group_no " +
	   " AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
	   " LEFT JOIN tenpo_group_mapping tgm " +
	   " ON tgm.tenpo_group_no = tg.tenpo_group_no " +
	   " LEFT JOIN office o " +
	   " ON o.office_cd = tgm.office_cd" +
	   " LEFT JOIN kokyaku_mileage_mapping kmm " +
	   " ON kmm.kya_mileage_no = km.kya_mileage_no" +
	   " WHERE km.company_cd = /*companyCd*/ " +
	   " AND kmm.kokyaku_cd = /*kokyakuCd*/ " +
	   "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_ASC*/ ORDER BY tg.tenpo_group_kbn ASC NULLS FIRST, o.of_sort_no ASC, o.office_cd ASC, km.mileage_priority ASC/*END*/ " +
	   "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_DESC*/ ORDER BY tg.tenpo_group_kbn DESC NULLS LAST, o.of_sort_no DESC, o.office_cd DESC, km.mileage_priority ASC/*END*/ " +
	   "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	 )
	 @Arguments( { "companyCd", "kokyakuCd", "sortType", "dispCntFrom", "dispCnt" })
	 public List<KokyakuMileageDto> selectListByKokyakuCd(Integer companyCd, Integer kokyakuCd, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 顧客マイレージ№に該当するレコード数を検索
	 * @author tamura
	 * @param kyaMileageNo		顧客マイレージ№
	 * @return
	 */
	@Sql(
			"SELECT COUNT(*) " +
			" FROM kokyaku_mileage km " +
			" WHERE km.kya_mileage_no = /*kyaMileageNo*/ "
	)
	@Arguments( { "kyaMileageNo" })
	public int selectCntById(Integer kyaMileageNo);

	/**
	 * 顧客マイレージ№で該当するレコードを検索
	 * @author tamura
	 * @param kyaMileageNo		顧客マイレージ№
	 * @param sortType			ソート条件
	 * @param dispCntFrom		オフセット
	 * @param dispCnt			リミット
	 * @return
	 */
	@Sql(
			"SELECT km.*, COALESCE(o.of_s_name, tg.tenpo_group_name, (SELECT tg2.tenpo_group_name FROM tenpo_group tg2 WHERE tg2.tenpo_group_no = km.tenpo_group_no)) AS tenpo_group_name, tg.tenpo_group_kbn " +
			" FROM kokyaku_mileage km " +
			" LEFT JOIN tenpo_group tg " +
			" ON tg.tenpo_group_no = km.tenpo_group_no " +
			" AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
			" LEFT JOIN tenpo_group_mapping tgm " +
			" ON tgm.tenpo_group_no = tg.tenpo_group_no " +
			" LEFT JOIN office o " +
			" ON o.office_cd = tgm.office_cd" +
			" WHERE km.kya_mileage_no = /*kyaMileageNo*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_ASC*/ ORDER BY tg.tenpo_group_kbn ASC NULLS FIRST, o.of_sort_no ASC, o.office_cd ASC, km.mileage_priority ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_DESC*/ ORDER BY tg.tenpo_group_kbn DESC NULLS LAST, o.of_sort_no DESC, o.office_cd DESC, km.mileage_priority ASC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "kyaMileageNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<KokyakuMileageDto> selectListById(Integer kyaMileageNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 顧客マイレージ情報取得
	 * @param kokyakuCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT  " +
		        "km.kya_mileage_name " +
	        "FROM " +
	            "kokyaku_mileage_mapping km_ma " +
	            "INNER JOIN kokyaku_mileage km " +
	            "   ON km.kya_mileage_no = km_ma.kya_mileage_no " +
	            "   AND km.company_cd = km_ma.company_cd " +
	            "INNER JOIN tenpo_group_mapping tgm " +
	            "   ON tgm.company_cd=km.company_cd " +
	            "   AND tgm.tenpo_group_no = km.tenpo_group_no " +
	            "   AND tgm.office_cd = /*officeCd*/ " +
	        "WHERE " +
	            "km_ma.kokyaku_cd = /*kokyakuCd*/ " +
	        "GROUP BY " +
	            "km.kya_mileage_name " +
	        "LIMIT 1 ")
	@Arguments({"kokyakuCd","officeCd"})
	public String selectKokyaMileageName(Integer kokyakuCd,Integer officeCd);

	/**
	 * 顧客グループコードで取得
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @return
	 */
	@Sql(	"SELECT " +
				"km.* " +
			"FROM " +
				"kokyaku_mileage km " +
			"LEFT JOIN " +
				"tenpo_group tg " +
			"ON " +
				"km.company_cd = tg.company_cd " +
				"AND km.tenpo_group_no = tg.tenpo_group_no " +
				"AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
			"LEFT JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tg.company_cd = tgm.company_cd " +
				"AND tg.tenpo_group_no = tgm.tenpo_group_no " +
			"LEFT JOIN " +
				"office o " +
			"ON " +
				"tgm.company_cd = o.company_cd " +
				"AND tgm.office_cd = o.office_cd " +

			"WHERE " +
				"km.company_cd = /*companyCd*/ " +
			"AND EXISTS(" +
				"SELECT " +
					"* " +
				"FROM " +
					"kokyaku_mileage_kokyaku_group kmkg " +
				"WHERE " +
					"km.company_cd = kmkg.company_cd " +
					"AND km.kya_mileage_no = kmkg.kya_mileage_no " +
					"AND kmkg.kokyaku_group_code = /*kokyakuGroupCode*/ " +
			") " +
			"ORDER BY " +
				"tg.tenpo_group_kbn ASC NULLS FIRST, o.of_sort_no ASC, o.office_cd ASC, km.mileage_priority ASC ")
	@Arguments({"companyCd", "kokyakuGroupCode"})
	public List<KokyakuMileageDto> selectByKokyakuGroupCode(Integer companyCd, Integer kokyakuGroupCode);
}
