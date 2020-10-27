package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.ContractIssueDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 契約書発行データDAO
 * @author shirokawa
 */
@S2Dao(bean=ContractIssueDto.class)
public interface ContractIssueDao {

	/**
	 * @return
	 */
	public List<ContractIssueDto> selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "reservation_cd" })
	public ContractIssueDto selectById(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * 契約書発行データ一覧取得
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDateStart
	 * @param reservationDateEnd
	 * @param schTantouCd
	 * @param schKokyakuFlag
	 * @param schKyaName
	 * @param schKyaPublicKaiinNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"count(1) " +
			"FROM " +
				"contract_issue ci " +
			"LEFT JOIN " +
				"kokyaku kya " +
			"ON " +
				"kya.company_cd = /*companyCd*/ " +
				"AND ci.company_cd = kya.company_cd " +
				"AND ci.kaiin_no = kya.kya_kaiin_no " +
				"/*IF schKyaName!=null*/AND ((replace(replace(" +
				"translate(lower(kya.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz')" +
				", '　', ''), ' ', '') LIKE '%' || /*schKyaName*/'顧客' || '%')" +
				"or (replace(replace(lower(kya.kya_furigana), '　', ''), ' ', '') LIKE '%' || /*schKyaName*/'aaa' || '%'))/*END*/ " +
				"/*IF schKyaPublicKaiinNo != null */AND (kya.kya_public_kaiin_no LIKE /*schKyaPublicKaiinNo*/'1' || '%')/*END*/ " +
			"WHERE " +
				"ci.company_cd = /*companyCd*/ " +
				"AND ci.office_cd = /*officeCd*/ " +
				"AND date_trunc('day',ci.reservation_date) BETWEEN /*reservationDateStart*/ AND /*reservationDateEnd*/ " +
				"/*IF schTantouCd != null*/AND ci.tantou_id = /*schTantouCd*//*END*/ " +
				"/*IF schKyaName != null || schKyaPublicKaiinNo != null*/AND kya.company_cd IS NOT NULL/*END*/ ")
	@Arguments({ "companyCd", "officeCd", "reservationDateStart", "reservationDateEnd", "schTantouCd", "schKyaName", "schKyaPublicKaiinNo" })
	public int selectCntContractIssue(Integer companyCd, Integer officeCd, 
			Timestamp reservationDateStart, Timestamp reservationDateEnd, String schTantouCd, 
			String schKyaName, String schKyaPublicKaiinNo);

	/**
	 * 契約書発行データ一覧取得
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDateStart
	 * @param reservationDateEnd
	 * @param schTantouCd
	 * @param schKokyakuFlag
	 * @param schKyaName
	 * @param schKyaPublicKaiinNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"ci.*, " +
				"kya.kokyaku_cd, " +
				"kya.kya_public_kaiin_no, " +
				"COALESCE(kya.kya_name, ci.receive_kya_name) AS kya_name, " +
				"COALESCE(hu.ha_user_name, ci.receive_tantou_name) AS tantou_name  " +
			"FROM " +
				"contract_issue ci " +
			"LEFT JOIN " +
				"kokyaku kya " +
			"ON " +
				"kya.company_cd = /*companyCd*/ " +
				"AND ci.company_cd = kya.company_cd " +
				"AND ci.kaiin_no = kya.kya_kaiin_no " +
				"/*IF schKyaName!=null*/AND ((replace(replace(" +
				"translate(lower(kya.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz')" +
				", '　', ''), ' ', '') LIKE '%' || /*schKyaName*/'顧客' || '%')" +
				"or (replace(replace(lower(kya.kya_furigana), '　', ''), ' ', '') LIKE '%' || /*schKyaName*/'aaa' || '%'))/*END*/ " +
				"/*IF schKyaPublicKaiinNo != null */AND (kya.kya_public_kaiin_no LIKE /*schKyaPublicKaiinNo*/'1' || '%')/*END*/ " +
			"LEFT JOIN " +
				"hansoku_user hu " +
			"ON " +
				"hu.company_cd = /*companyCd*/ " +
				"AND ci.company_cd = hu.company_cd " +
				"AND ci.tantou_id = hu.ha_user_id " +
			"WHERE " +
				"ci.company_cd = /*companyCd*/ " +
				"AND ci.office_cd = /*officeCd*/ " +
				"AND date_trunc('day',ci.reservation_date) BETWEEN /*reservationDateStart*/ AND /*reservationDateEnd*/ " +
				"/*IF schTantouCd != null*/AND ci.tantou_id = /*schTantouCd*//*END*/ " +
				"/*IF schKyaName != null || schKyaPublicKaiinNo != null*/AND kya.company_cd IS NOT NULL/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RECEIVE_DATE_ASC*/ORDER BY ci.receive_date ASC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RECEIVE_DATE_DESC*/ORDER BY ci.receive_date DESC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESERVATION_START_TIME_ASC*/ORDER BY ci.reservation_start_time ASC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESERVATION_START_TIME_DESC*/ORDER BY ci.reservation_start_time DESC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_ASC*/ORDER BY hu.ha_user_name ASC, ci.receive_tantou_name DESC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_DESC*/ORDER BY hu.ha_user_name DESC, ci.receive_tantou_name DESC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_KAIIN_NO_ASC*/ORDER BY kya.kya_public_kaiin_no ASC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_KAIIN_NO_DESC*/ORDER BY kya.kya_public_kaiin_no DESC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY kya.kya_furigana ASC, kya.kya_name ASC, ci.receive_kya_name ASC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY kya.kya_furigana DESC, kya.kya_name DESC, ci.receive_kya_name DESC /*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "companyCd", "officeCd", "reservationDateStart", "reservationDateEnd", "schTantouCd", "schKyaName", "schKyaPublicKaiinNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<ContractIssueDto> selectContractIssueList(Integer companyCd, Integer officeCd,
			Timestamp reservationDateStart, Timestamp reservationDateEnd, String schTantouCd,
			String schKyaName, String schKyaPublicKaiinNo,
			String sortType, int dispCntFrom, int dispCnt);


	/**
	 * @param contractIssueDto
	 * @return
	 */
	public int insert(ContractIssueDto contractIssueDto);

	/**
	 * @param contractIssueDto
	 * @return
	 */
	public int update(ContractIssueDto contractIssueDto);

	/**
	 * @param contractIssueDto
	 * @return
	 */
	public int delete(ContractIssueDto contractIssueDto);

	/**
	 * 主キー削除
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"contract_issue " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND reservation_cd = /*reservationCd*/ ")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd" })
	public int deleteById(Integer companyCd, Integer officeCd, String termId, Long reservationCd);


}
