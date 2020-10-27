/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.NewReservationFormDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 新規予約フォーム
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=NewReservationFormDto.class)
public interface NewReservationFormDao {

	/**
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	@Sql(
		"select * from new_reservation_form where company_cd = /*companyCd*/ and form_no = /*formNo*/"
		 )
	@Arguments({ "companyCd", "formNo" })
	public NewReservationFormDto selectById(Integer companyCd, Integer formNo);

	/**
	 * 一覧検索条件
	 */
	public static final String SELECT_LIST_WHERE =
		"where " +
		"company_cd = /*companyCd*/ " +
		"/*IF formTitle != null*/and form_title like '%' || /*formTitle*/ || '%'/*END*/ ";

	/**
	 * 一覧件数
	 *
	 * @param companyCd
	 * @param formTitle
	 * @return
	 */
	@Sql(
		"select count(1) from new_reservation_form " +
		SELECT_LIST_WHERE
		 )
	@Arguments({ "companyCd", "formTitle" })
	public int selectListCnt(Integer companyCd, String formTitle);

	/**
	 * 一覧検索
	 *
	 * @param companyCd
	 * @param formTitle
	 * @return
	 */
	@Sql(
		"select * from new_reservation_form " +
		SELECT_LIST_WHERE +
		"order by form_no " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
		 )
	@Arguments({ "companyCd", "formTitle", "dispCntFrom", "dispCnt"})
	public List<NewReservationFormDto> selectList(Integer companyCd, String formTitle, int dispCntFrom, int dispCnt);

	/**
	 * @param newReservationFormDto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("formNo")
	public int insert(NewReservationFormDto newReservationFormDto);

	/**
	 * 顧客コードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('new_reservation_form_form_no_seq') AS SEQ")
	public Integer getCurrvalFormNoSeq();

	/**
	 * @param newReservationFormDto
	 * @return
	 */
	public int update(NewReservationFormDto newReservationFormDto);

	/**
	 * @param newReservationFormDto
	 * @return
	 */
	public int delete(NewReservationFormDto newReservationFormDto);

	/**
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	@Sql(
		"delete from new_reservation_form where company_cd = /*companyCd*/ and form_no = /*formNo*/"
		 )
	@Arguments({ "companyCd", "formNo" })
	public int deleteById(Integer companyCd, Integer formNo);
}
