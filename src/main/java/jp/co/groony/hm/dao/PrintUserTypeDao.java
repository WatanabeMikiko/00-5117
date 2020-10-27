/**
 *
 */
package jp.co.groony.hm.dao;


import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PrintUserTypeDto;

/**
 * @author ikemoto
 *
 */
@S2Dao(bean=PrintUserTypeDto.class)
public interface PrintUserTypeDao {

	/**
	 * 検索項目
	 */
	public static final String SEL_COLUMN =
        "COMPANY_CD, " +
        "PUT_NO, " +
        "PUT_NAME, " +
        "PUT_PRINT_DEST, " +
        "PUT_TEXT_DEST, " +
        "PUT_ADD_WAKU, " +
        "PUT_POST_SP, " +
        "PUT_ATESAKI, " +
        "PUT_SASHI, " +
        "PUT_KOU_Y, " +
        "PUT_KOU_X, " +
        "PUT_ADD_NO_Y, " +
        "PUT_ADD_NO_X, " +
        "PUT_ATESAKI_Y, " +
        "PUT_ATESAKI_X, " +
        "PUT_SASHI_Y, " +
        "PUT_SASHI_X, " +
        "PUT_FONT, " +
        "REG_USER, " +
        "REG_DATE, " +
        "UPD_USER, " +
        "UPD_DATE, " +
        "PUT_ATESAKI_ADD_Y, " +
        "PUT_ATESAKI_ADD_X, " +
        "PUT_SASHI_ADD_Y, " +
        "PUT_SASHI_ADD_X, " +
		"PUT_FORM_Y, " +
		"PUT_FORM_X, " +
		"CASE " +
		"WHEN PUT_PRINT_DEST THEN " +
			"GET_ITEM_NAME('" + HmConst.HCD_PRINT_DEST_KBN + "', '1') " +
		"ELSE " +
			"GET_ITEM_NAME('" + HmConst.HCD_PRINT_DEST_KBN + "', '2') " +
		"END AS putPrintDestStr, " +
		"CASE " +
		"WHEN PUT_TEXT_DEST THEN " +
			"GET_ITEM_NAME('" + HmConst.HCD_PRINT_DEST_KBN + "', '1') " +
		"ELSE " +
			"GET_ITEM_NAME('" + HmConst.HCD_PRINT_DEST_KBN + "', '2') " +
		"END AS putTextDestStr, " +
// 20100331 Hamada Add Start
/*
		"CASE " +
		"WHEN PUT_ADD_WAKU THEN " +
			"GET_ITEM_NAME('" + HmConst.HCD_UMU_KBN + "', '1') " +
		"ELSE " +
			"GET_ITEM_NAME('" + HmConst.HCD_UMU_KBN + "', '2') " +
		"END AS putAddWakuStr, " +
*/
		"CASE " +
		"WHEN PUT_ADD_WAKU = '0' THEN '有り' " +
		"WHEN PUT_ADD_WAKU = '1' THEN '〒有り' " +
		"ELSE '無し' " +
		"END AS putAddWakuStr, " +
// 20100331 Hamada Add End
		"CASE " +
		"WHEN PUT_POST_SP THEN " +
			"GET_ITEM_NAME('" + HmConst.HCD_STAMP_SP_KBN + "', '1') " +
		"ELSE " +
			"GET_ITEM_NAME('" + HmConst.HCD_STAMP_SP_KBN + "', '2') " +
		"END AS putPostSpStr, " +
		"CASE " +
		"WHEN PUT_ATESAKI THEN " +
			"GET_ITEM_NAME('" + HmConst.HCD_UMU_KBN + "', '1') " +
		"ELSE " +
			"GET_ITEM_NAME('" + HmConst.HCD_UMU_KBN + "', '2') " +
		"END AS putAtesakiStr, " +
		"CASE " +
		"WHEN PUT_SASHI THEN " +
			"GET_ITEM_NAME('" + HmConst.HCD_UMU_KBN + "', '1') " +
		"ELSE " +
			"GET_ITEM_NAME('" + HmConst.HCD_UMU_KBN + "', '2') " +
		"END AS putSashiStr ";


	/**
	 * 利用会社ごとのデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd"})
	public int selCntByCo(Integer companyCd);

	/**
	 * 利用会社によるページデータ検索
	 * @return
	 */
	@Sql(
		"SELECT " +
			SEL_COLUMN +
		" FROM " +
			"print_user_type " +
		" WHERE " +
			"company_cd = /*companyCd*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PUT_NAME_ASC*/ ORDER BY put_name ASC, put_no/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PUT_NAME_DESC*/ ORDER BY put_name DESC, put_no/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PUT_SIZE_ASC*/ ORDER BY put_form_x ASC, put_form_y ASC, put_name, put_no/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PUT_SIZE_DESC*/ ORDER BY put_form_x DESC, put_form_y DESC, put_name, put_no/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PRINT_DEST_ASC*/ ORDER BY put_print_dest ASC, put_name, put_no/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PRINT_DEST_DESC*/ ORDER BY put_print_dest DESC, put_name, put_no/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TEXT_DEST_ASC*/ ORDER BY put_text_dest ASC, put_name, put_no/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TEXT_DEST_DESC*/ ORDER BY put_text_dest DESC, put_name, put_no/*END*/" +
		" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
		)
	@Arguments( { "companyCd", "sortType", "dispCntFrom", "dispCnt" })
	public List<PrintUserTypeDto> selPageByCo(Integer companyCd, String sortType, int dispCntFrom, int dispCnt);


	/**
	 * @return
	 */
	public List<PrintUserTypeDto> selectAll();

	/**
	 * @return
	 */
	@Sql(
		"SELECT *" +
		" FROM " +
			"PRINT_USER_TYPE " +
		" WHERE " +
			"COMPANY_CD = /*companyCd*/ AND PUT_NO = /*putNo*/"
		)
	@Arguments( { "putNo", "companyCd" })
	public PrintUserTypeDto select(Integer putNo, Integer companyCd);

	/**
	 * @param companyCd
	 * @param putNo
	 * @return
	 */
	@Arguments( { "company_cd", "put_no" })
	public PrintUserTypeDto selectById(Integer companyCd, Integer putNo);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("putNo")
	public int insert(PrintUserTypeDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(PrintUserTypeDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(PrintUserTypeDto dto);

	/**
	 * 会社コードにより取得
	 * @return
	 */
	@Query(
			"COMPANY_CD = /*companyCd*/ ORDER BY PUT_NO"
		)
	@Arguments( { "companyCd" })
	public List<PrintUserTypeDto> selectByCompanyCd(int companyCd);

	/**
	 * 会社コードと種類区分から取得
	 * @param companyCd
	 * @param putTypeKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"print_user_type " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND put_type_kbn = /*putTypeKbn*/ " +
			"ORDER BY " +
				"put_no ")
	@Arguments( { "companyCd", "putTypeKbn" })
	public List<PrintUserTypeDto> selectByCompanyCdPutTypeKbn(int companyCd, String putTypeKbn);

	/**
	 * 用紙番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('print_user_type_put_no_seq') AS SEQ")
	public int getCurrvalPutNoSeq();

	/**
	 * 同じ名前があるか？
	 * @param companyCd
	 * @param putName
	 * @return
	 */
	@Sql(	"SELECT " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"print_user_type " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND put_name = /*putName*/ " +
				") ")
	@Arguments({"companyCd", "putName"})
	public boolean isExistsName(Integer companyCd, String putName);
}
