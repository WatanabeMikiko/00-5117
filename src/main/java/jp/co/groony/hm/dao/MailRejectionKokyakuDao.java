/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MailRejectionKokyakuDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=MailRejectionKokyakuDto.class)
public interface MailRejectionKokyakuDao {

	/**
	 * @return
	 */
	public MailRejectionKokyakuDto[] selectAll();

	/**
	 * @param companyCd
	 * @param mgNo
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM mail_rejection_kokyaku " +
			"WHERE company_cd = /*companyCd*/ and mg_no = /*mgNo*/ and kokyaku_cd = /*kokyakuCd*/ "
	)
	@Arguments( { "companyCd", "mgNo", "kokyakuCd" })
	public MailRejectionKokyakuDto selectById(int companyCd, int mgNo, int kokyakuCd);

	/**
	 * メルマガ解除した顧客件数
	 * @param companyCd
	 * @param mgNo
	 * @return
	 */
	@Sql(
            "select " +
            "count(1) " +
            "from " +
            "mail_rejection_kokyaku del " +
            "where " +
            "del.company_cd = /*companyCd*/ " +
            "and del.mg_no = /*mgNo*/ " +
            "and not exists (select 1 from mg_reader_byform reg " +
            "where reg.company_cd = del.company_cd " +
            "and reg.mg_no = del.mg_no " +
            "and reg.kokyaku_cd = del.kokyaku_cd)"
	)
	@Arguments( { "companyCd", "mgNo" })
	public int selectRejectionKokyakuCnt(int companyCd, int mgNo);

	/**
	 * メルマガ解除した顧客
	 * @param companyCd
	 * @param mgNo
	 * @return
	 */
	@Sql(
            "select " +
            "del.*, del.reg_date as mgRegDate, ko.kya_name as kya_name, ko.kya_mail_address as kya_mail_address, ko.kya_kbn, " +
        	"ko.kya_m_tel1 AS kyaMTelDsp, " +
        	"GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) AS kyaAddressDsp " +
            "from " +
            "mail_rejection_kokyaku del, kokyaku ko " +
            "where " +
            "del.company_cd = /*companyCd*/ " +
            "and del.mg_no = /*mgNo*/ " +
            "and del.company_cd = ko.company_cd " +
            "and del.kokyaku_cd = ko.kokyaku_cd " +
            "and not exists (select 1 from mg_reader_byform reg " +
            "where reg.company_cd = del.company_cd " +
            "and reg.mg_no = del.mg_no " +
            "and reg.kokyaku_cd = del.kokyaku_cd) " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MG_REQ_DATE_ASC*/ORDER BY del.reg_date ASC, del.kokyaku_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MG_REQ_DATE_DESC*/ORDER BY del.reg_date DESC, del.kokyaku_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_ASC*/ORDER BY kya_mail_address ASC, del.kokyaku_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_DESC*/ORDER BY kya_mail_address DESC, del.kokyaku_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY kya_name ASC, del.kokyaku_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY kya_name DESC, del.kokyaku_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_ASC*/ORDER BY kyaAddressDsp ASC, del.kokyaku_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_DESC*/ORDER BY kyaAddressDsp DESC, del.kokyaku_cd ASC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "companyCd", "mgNo", "sortType", "dispCntFrom", "dispCnt"})
	public List<MailRejectionKokyakuDto> selectRejectionKokyaku(int companyCd, int mgNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(MailRejectionKokyakuDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(MailRejectionKokyakuDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(MailRejectionKokyakuDto dto);

	/**
	 * 配信先リストに含まれている顧客を解除リストから削除する
	 * @param companyCd
	 * @param mgNo
	 * @return
	 */
	@Sql(
		"delete from mail_rejection_kokyaku mrk where mrk.company_cd = /*companyCd*/ and mrk.mg_no = /*mgNo*/ " +
		"and exists (select 1 from mg_individual mi where mi.company_cd = mrk.company_cd and mi.mg_no = mrk.mg_no and mi.kokyaku_cd = mrk.kokyaku_cd)"
	)
	@Arguments( { "companyCd", "mgNo"})
	public int deleteByMgIndividual(int companyCd, int mgNo);

}
