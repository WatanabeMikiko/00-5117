/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.NewReservationFormOfficeDto;
import jp.co.groony.hm.dto.OfficeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 新規予約フォーム 店舗
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=NewReservationFormOfficeDto.class)
public interface NewReservationFormOfficeDao {

	/**
	 * @param companyCd
	 * @param formNo
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"select * from new_reservation_form_office where company_cd = /*companyCd*/ and form_no = /*formNo*/ and office_cd = /*officeCd*/"
		 )
	@Arguments({ "companyCd", "formNo", "officeCd" })
	public NewReservationFormOfficeDto selectById(Integer companyCd, Integer formNo, Integer officeCd);

	/**
	 * @param companyCd
	 * @param formNo
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"select count(1) from new_reservation_form_office where company_cd = /*companyCd*/ and form_no = /*formNo*/ and office_cd = /*officeCd*/"
		 )
	@Arguments({ "companyCd", "formNo", "officeCd" })
	public int selectCntById(Integer companyCd, Integer formNo, Integer officeCd);


	/**
	 * フォーム番号で店舗コードのリスト
	 * 新規予約フォームが有効な店舗のみ
	 *
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	@Sql(
		"select nfo.office_cd from new_reservation_form_office nfo " +
		"inner join reservation_text_management rtm on (rtm.company_cd = nfo.company_cd and rtm.office_cd = nfo.office_cd) " +
		"where " +
		"nfo.company_cd = /*companyCd*/ and " +
		"nfo.form_no = /*formNo*/ and " +
		"rtm.new_reservation_form_flg = true and " +
		"rtm.kaiin_page_reservation_flag = true " +
		"order by nfo.office_cd "
		 )
	@Arguments({ "companyCd", "formNo" })
	public List<Integer> selectOfficeCdListByFormNo(Integer companyCd, Integer formNo);

	/**
	 * フォーム番号で店舗
	 * 新規予約フォームが有効な店舗のみ
	 *
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	@Sql(
		"select " +
		"ofc.company_cd as company_cd, " +
		"ofc.office_cd as office_cd, " +
		"ofc.of_name as of_name " +
		"from new_reservation_form_office nfo " +
		"inner join reservation_text_management rtm on (rtm.company_cd = nfo.company_cd and rtm.office_cd = nfo.office_cd) " +
		"inner join office ofc on (ofc.company_cd = nfo.company_cd and ofc.office_cd = nfo.office_cd) " +
		"where " +
		"nfo.company_cd = /*companyCd*/ and " +
		"nfo.form_no = /*formNo*/ and " +
		"rtm.new_reservation_form_flg = true and " +
		"rtm.kaiin_page_reservation_flag = true " +
		"order by ofc.of_sort_no, ofc.office_cd "
		 )
	@Arguments({ "companyCd", "formNo" })
	public List<OfficeDto> selectOfficeDtoListByFormNo(Integer companyCd, Integer formNo);


	/**
	 * フォーム番号、店舗グループ番号で件数
	 *
	 * @param companyCd
	 * @param formNo
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
		"select count(1) from new_reservation_form_office nfo " +
		"inner join tenpo_group_mapping tmap on (tmap.company_cd = nfo.company_cd and tmap.office_cd = nfo.office_cd) " +
		"where " +
		"nfo.company_cd = /*companyCd*/ and " +
		"nfo.form_no = /*formNo*/ and " +
		"tmap.tenpo_group_no = /*tenpoGroupNo*/"
		 )
	@Arguments({ "companyCd", "formNo", "tenpoGroupNo" })
	public int selectCntByFormNoTenpoGroupNo(Integer companyCd, Integer formNo, Integer tenpoGroupNo);

	/**
	 * @param companyCd
	 * @param formNo
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"delete from new_reservation_form_office where company_cd = /*companyCd*/ and form_no = /*formNo*/ and office_cd = /*officeCd*/"
		 )
	@Arguments({ "companyCd", "formNo", "officeCd" })
	public int deleteById(Integer companyCd, Integer formNo, Integer officeCd);

	/**
	 * @param newReservationFormOfficeDto
	 * @return
	 */
	public int insert(NewReservationFormOfficeDto newReservationFormOfficeDto);

	/**
	 * @param newReservationFormOfficeDto
	 * @return
	 */
	public int update(NewReservationFormOfficeDto newReservationFormOfficeDto);

	/**
	 * @param newReservationFormOfficeDto
	 * @return
	 */
	public int delete(NewReservationFormOfficeDto newReservationFormOfficeDto);

}
