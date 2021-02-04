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
import jp.co.groony.hm.dto.ShiftPatternDto;

/**
 * シフトパターンテーブルDAO
 * @author ube
 *
 */
@S2Dao(bean=ShiftPatternDto.class)
public interface ShiftPatternDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<ShiftPatternDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param shift_pattern_cd
	 * @return
	 */
	@Arguments( { "shift_pattern_cd" })
	public ShiftPatternDto selectById(Integer shift_pattern_cd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(ShiftPatternDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(ShiftPatternDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(ShiftPatternDto dto);

	/**
	 * シフトパターンコードのシーケンスを取得する
	 * @return shift_pattern_cd
	 */
	@Sql( "SELECT NEXTVAL('shift_pattern_shift_pattern_cd_seq') AS seq")
	public Integer getNextvalShiftPatternCdSeq();


	/**
	 * 会社コードで該当するレコード数を検索
	 * @author ube
	 * @param companyCd			会社コード
	 * @return
	 */
	@Sql(
			"SELECT COUNT(*) " +
			" FROM shift_pattern sp " +
			" WHERE sp.company_cd = /*companyCd*/ " +
			" AND sp.delete_flag = false "
	)
	@Arguments( { "companyCd" })
	public int selectCntByCompanyCd(Integer companyCd);

	/**
	 * 会社コードで該当するレコードを検索
	 * @author ube
	 * @param companyCd			会社コード
	 * @return
	 */
	@Sql(
			"SELECT sp.* " +
			" FROM shift_pattern sp " +
			" WHERE sp.company_cd = /*companyCd*/ " +
			" AND sp.delete_flag = false " +
			" ORDER BY sp.disp_order ASC "
	)
	@Arguments( { "companyCd" })
	public List<ShiftPatternDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 会社コード・シフトパターンコードで該当するレコードを検索
	 * @param companyCd		会社コード
	 * @param shiftPatternCd	シフトパターンコード
	 * @return
	 */
	@Sql(
			"SELECT sp.* " +
			" FROM shift_pattern sp " +
			" WHERE sp.company_cd = /*companyCd*/ " +
			" AND sp.shift_pattern_cd = /*shiftPatternCd*/ " +
			" AND sp.delete_flag = false "
	)
	@Arguments( { "companyCd", "shiftPatternCd" })
	public ShiftPatternDto selectByCompanyCdShiftPatternCd(Integer companyCd, Integer shiftPatternCd);

	/**
	 * 会社コードで該当するレコードを取得 シフトパターン色の名前も入れておく
	 * @author ube
	 * @param companyCd			会社コード
	 * @return
	 */
	@Sql(
			"SELECT sp.*, scm.shift_color_nm, scm.background_color_cd " +
			" FROM shift_pattern sp " +
			" LEFT JOIN shift_color_map scm " +
			" ON sp.color_map_cd = scm.shift_color_map_cd " +
			" WHERE sp.company_cd = /*companyCd*/ " +
			" AND sp.delete_flag = false " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_ASC*/ ORDER BY sp.disp_order ASC, sp.shift_pattern_cd/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_DESC*/ ORDER BY sp.disp_order DESC, sp.shift_pattern_cd/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "companyCd", "sortType", "dispCntFrom", "dispCnt" })
	public List<ShiftPatternDto> selectListByCompanyCd(Integer companyCd, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * シフトパターンのレコード数を検索
	 * @author ube
	 * @param shift_pattern_cd		シフトパターンコード
	 * @return
	 */
	@Sql(
			"SELECT COUNT(*) " +
			" FROM shift_pattern sp " +
			" WHERE sp. = /*shift_pattern_cd*/ "
	)
	@Arguments( { "shift_pattern_cd" })
	public int selectCntById(Integer shift_pattern_cd);


	/**
	 * シフトパターン名で該当するレコードを検索
	 * @author ube
	 * @param companyCd			会社コード
	 * @param shiftPatternNm			会社コード
	 * @return
	 */
	@Sql(
			"SELECT sp.* " +
			" FROM shift_pattern sp " +
			" WHERE sp.company_cd = /*companyCd*/ " +
			" AND sp.shift_pattern_nm = /*shiftPatternNm*/ " +
			" AND sp.delete_flag = false "
	)
	@Arguments( { "companyCd","shiftPatternNm" })
	public ShiftPatternDto selectByShiftPatternName(Integer companyCd, String shiftPatternNm);

	/**
	 * 該当月で使用されているシフトパターンを検索
	 * @author shinki
	 * @param companyCd			会社コード
	 * @param officeCd			店舗コード
	 * @param targetYM			対象年月
	 * @return
	 */
	@Sql(
			"SELECT distinct sp.* " +
			" FROM shift_pattern sp " +
			"      ,ha_user_holiday_time hu " +
			" WHERE hu.company_cd = /*companyCd*/ " +
			"   AND hu.huh_office_cd = /*officeCd*/ " +
			"   AND tochar(hu.huh_day, '" + HmConst.FORMAT_YYYYMM + "') = /*targetYM*/" +
			"   AND hu.shift_pattern_cd = sp.shift_pattern_cd " +
			"   AND sp.delete_flag = false " +
			" ORDER BY sp.disp_order ASC "
	)
	@Arguments( { "companyCd", "officeCd", "targetYM" })
	public List<ShiftPatternDto> selectByUseShift(Integer companyCd, Integer officeCd, String targetYM);

}
