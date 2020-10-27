/**
 *
 */
package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.dto.ReplyAnswerDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * アンケート返答内容
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReplyAnswerDto.class)
public interface ReplyAnswerDao {

	/**
	 * @return
	 */
	public ReplyAnswerDto[] selectAll();

//	/**
//	 * 返答番号で取得
//	 */
////	@SqlFile
//	@Sql(
//			"SELECT " +
//				"ra.reply_no AS replyNo, " +
//				"ra.enqq_no AS enqqNo, " +
//				"ra.enq_no AS enqNo, " +
//				"ra.rep_oneq_aitem_no AS repOneqAitemNo, " +
//				"ra.rep_freeq_ans AS repFreeqAns, " +
//				"ra.reg_user AS regUser, " +
//				"ra.reg_date AS regDate, " +
//				"ra.upd_user AS updUser, " +
//				"ra.upd_date AS updDate, " +
//				"CASE " +
//					"WHEN ra.enqq_kbn IS NOT NULL THEN ra.enqq_kbn " +
//					"ELSE eqq.enqq_kbn " +
//				"END AS enqqKbn, " +
//				"eqq.enqq_text AS repEnqqText, " +
//				"eoa.aitem_text AS repAitemText " +
//			"FROM " +
//				"( " +
//					"(SELECT * FROM enq_question WHERE enq_no = /*enqNo*/) eqq " +
//					"LEFT OUTER JOIN (SELECT * FROM reply_answer WHERE reply_no = /*replyNo*/) ra ON ra.enqq_no = eqq.enqq_no " +
//				") " +
//				"LEFT OUTER JOIN enq_oneq_ansitem eoa ON ra.rep_oneq_aitem_no = eoa.aitem_no " +
//			"ORDER BY " +
//				"eqq.enqq_disp_order ASC "
//			)
//	@Arguments( {"enqNo", "replyNo"})
//	public List<ReplyAnswerDto> selectByReplyNo(Integer enqNo, Integer replyNo);
	/**
	 * 返答番号で取得
	 */
//	@SqlFile
	@Sql(
			"SELECT " +
				"ra.reply_no AS replyNo, " +
				"ra.enqq_no AS enqqNo, " +
				"ra.enq_no AS enqNo, " +
				"ra.rep_oneq_aitem_no AS repOneqAitemNo, " +
				"ra.rep_freeq_ans AS repFreeqAns, " +
				"ra.reg_user AS regUser, " +
				"ra.reg_date AS regDate, " +
				"ra.upd_user AS updUser, " +
				"ra.upd_date AS updDate, " +
				"CASE " +
					"WHEN ra.enqq_kbn IS NOT NULL THEN ra.enqq_kbn " +
					"ELSE eqq.enqq_kbn " +
				"END AS enqqKbn, " +
				"eqq.enqq_text AS repEnqqText, " +
				"eoa.aitem_text AS repAitemText " +
			"FROM " +
				"( " +
					"(SELECT * FROM enq_question WHERE company_cd = /*companyCd*/ AND enq_no = /*enqNo*/) eqq " +
					"JOIN (SELECT * FROM reply_answer WHERE enqq_no = /*enqqNo*/ AND reply_no = /*replyNo*/) ra ON ra.enqq_no = eqq.enqq_no " +
				") " +
				"LEFT OUTER JOIN enq_oneq_ansitem eoa ON ra.rep_oneq_aitem_no = eoa.aitem_no " +
			"ORDER BY " +
				"eqq.enqq_disp_order ASC "
			)
	@Arguments( {"companyCd", "enqNo", "enqqNo", "replyNo"})
	public List<ReplyAnswerDto> selectByReplyNo(Integer companyCd, Integer enqNo, Integer enqqNo, Integer replyNo);

	/**
	 * 設問番号でフリー回答一覧件数取得（ページ）
	 * @param
	 *  Integer enqqNo : 設問番号（必須）
	 * @return
	 */
	@Sql("SELECT count(1) FROM reply_answer WHERE company_cd = /*companyCd*/ AND enqq_kbn='2'/* HmConst.ENQQ_QKBN_FREE*/ AND enqq_no = /*enqqNo*/")
	@Arguments({"companyCd", "enqqNo"})
	public int selFreeAnsCntByEnqqNo(Integer companyCd, Integer enqqNo);

	/**
	 * 設問番号でフリー回答一覧取得（ページ）
	 * @param
	 *  Integer enqqNo : 設問番号（必須）
	 * @return
	 */
	@Sql("SELECT * FROM reply_answer WHERE company_cd = /*companyCd*/ AND enqq_kbn='2'/* HmConst.ENQQ_QKBN_FREE*/ AND enqq_no = /*enqqNo*/ ORDER BY reg_date ASC OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/")
	@Arguments( {"companyCd", "enqqNo", "dispCntFrom", "dispCnt"} )
	public List<ReplyAnswerDto> selFreeAnsPageByEnqqNo(Integer companyCd, Integer enqqNo, int dispCntFrom, int dispCnt);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(ReplyAnswerDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(ReplyAnswerDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(ReplyAnswerDto dto);

	/**
	 * 回答数の取得
	 * @return
	 */
	@Sql(
        "SELECT " +
        "COUNT(1) " +
        "FROM " +
        "REPLY_ANSWER " +
        "WHERE " +
        "company_cd = /*companyCd*/ AND ENQQ_NO = /*enqqNo*/ "
		)
	@Arguments( { "companyCd", "enqqNo" })
	public BigDecimal selectCount(Integer companyCd, Integer enqqNo);

	/**
	 * 設問に対する総回答数取得（都道府県）
	 */
	@SqlFile
	@Arguments( { "companyCd", "enqqNo", "addCd" })
	public BigDecimal selTotalCntByAddCd(Integer companyCd, Integer enqqNo, String addCd);

	/**
	 * 設問に対する総回答数取得（性別）
	 */
	@SqlFile
	@Arguments( { "companyCd", "enqqNo", "sexCd" })
	public BigDecimal selTotalCntBySexCd(Integer companyCd, Integer enqqNo, String sexCd);

	/**
	 * 設問に対する総回答数取得（年代）
	 */
	@SqlFile
	@Arguments( { "companyCd", "enqqNo", "geneKbn" })
	public BigDecimal selTotalCntByGeneKbn(Integer companyCd, Integer enqqNo, String geneKbn);

	/**
	 * 設問に対する総回答数取得（職業）
	 */
	@SqlFile
	@Arguments( { "companyCd", "enqqNo", "jobCd" })
	public BigDecimal selTotalCntByJobCd(Integer companyCd, Integer enqqNo, String jobCd);

	/**
	 * 設問に対する総回答数取得（収入）
	 */
	@SqlFile
	@Arguments( { "companyCd", "enqqNo", "incomeCd" })
	public BigDecimal selTotalCntByIncomeCd(Integer companyCd, Integer enqqNo, String incomeCd);

	/**
	 * 設問に対する総回答数取得（家族構成）
	 */
	@SqlFile
	@Arguments( { "companyCd", "enqqNo", "familyCd" })
	public BigDecimal selTotalCntByFamilyCd(Integer companyCd, Integer enqqNo, String familyCd);

	/**
	 * 回答項目の回答数取得
	 * @return
	 */
	@Sql(
    "SELECT " +
    "count(1) " +
    "FROM " +
    "reply_answer " +
    "WHERE " +
    "company_cd = /*companyCd*/ and rep_oneq_aitem_no = /*aitemNo*/ "
	)
	@Arguments( { "companyCd", "aitemNo" })
	public BigDecimal selTotalCntForAitem(Integer companyCd, Integer aitemNo);


	/**
	 * 回答項目の回答数取得（都道府県）
	 */
	@SqlFile
	@Arguments( { "companyCd", "aitemNo", "addCd" })
	public BigDecimal selCntByAddCd(Integer companyCd, Integer aitemNo, String addCd);

	/**
	 * 回答項目の回答数取得（性別）
	 */
	@SqlFile
	@Arguments( { "companyCd", "aitemNo", "sexCd" })
	public BigDecimal selCntBySexCd(Integer companyCd, Integer aitemNo, String sexCd);

	/**
	 * 回答項目の回答数取得（年代）
	 */
	@SqlFile
	@Arguments( { "companyCd", "aitemNo", "geneKbn" })
	public BigDecimal selCntByGeneKbn(Integer companyCd, Integer aitemNo, String geneKbn);

	/**
	 * 回答項目の回答数取得（職業）
	 */
	@SqlFile
	@Arguments( { "companyCd", "aitemNo", "jobCd" })
	public BigDecimal selCntByJobCd(Integer companyCd, Integer aitemNo, String jobCd);

	/**
	 * 回答項目の回答数取得（収入）
	 */
	@SqlFile
	@Arguments( { "companyCd", "aitemNo", "incomeCd" })
	public BigDecimal selCntByIncomeCd(Integer companyCd, Integer aitemNo, String incomeCd);

	/**
	 * 回答項目の回答数取得（家族構成）
	 */
	@SqlFile
	@Arguments( { "companyCd", "aitemNo", "familyCd" })
	public BigDecimal selCntByFamilyCd(Integer companyCd, Integer aitemNo, String familyCd);

	// debug用に作っただけ↓ ootsubo
//	/**
//	 * 登録順で全件取得
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"* " +
//			"FROM " +
//				"reply_answer " +
//			"ORDER BY " +
//				"reg_date asc "
//			)
//	public List<ReplyAnswerDto> selectAllOrderByRegDate();

	/**
	 * 回答毎のMAXの回答項目番号を取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"max(reply_answer_no) " +
			"FROM " +
				"reply_answer " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"reply_no = /*replyNo*/ " +
				"AND " +
				"enqq_no = /*enqqNo*/ " +
			"group by " +
				"company_cd, reply_no, enqq_no "
			)
	@Arguments( { "companyCd", "replyNo", "enqqNo" })
	public int selectMaxReplyAnswerNoOnReplyNo( Integer companyCd, Integer replyNo, Integer enqqNo );
}
