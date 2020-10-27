/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqueteExpDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * アンケートテーブル拡張DAO
 * @author T.Anzawa
 *
 */
@S2Dao(bean=EnqueteExpDto.class)
public interface EnqueteExpDao {

	/**
	 * 主キーによる検索
	 * @param enqNo
	 * @return
	 */
	@SqlFile
	@Arguments({"companyCd", "enqNo"})
	public EnqueteExpDto selectById(Integer companyCd, Integer enqNo);

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(enq_no) " +
			"FROM " +
				"enquete " +
			"WHERE " +
				"enq_delflg = false " +
				"AND company_cd = /*enqExpSKey.schCompanyCd*/ " +
				"/*IF enqExpSKey.schEnqName!=null*/AND enq_name LIKE '%' || /*enqExpSKey.schEnqName*/'a' || '%'/*END*/ " +
				"/*IF enqExpSKey.schEnqOpenDtFrom!=null*/AND DATE_TRUNC('day', enq_open_datetime) >= /*enqExpSKey.schEnqOpenDtFrom*/'2008-01-01'/*END*/ " +
				"/*IF enqExpSKey.schEnqOpenDtTo!=null*/AND DATE_TRUNC('day', enq_open_datetime) <= /*enqExpSKey.schEnqOpenDtTo*/'2008-12-01'/*END*/ " +
				"/*IF enqExpSKey.schEnqCloseDtFrom!=null*/AND DATE_TRUNC('day', enq_close_datetime) >= /*enqExpSKey.schEnqCloseDtFrom*/'2008-01-01'/*END*/ " +
				"/*IF enqExpSKey.schEnqCloseDtTo!=null*/AND DATE_TRUNC('day', enq_close_datetime) <= /*enqExpSKey.schEnqCloseDtTo*/'2008-12-01'/*END*/ "
			)
	@Arguments( {"enqExpSKey"})
	public int selCntBySchKey(EnqExpSKey enqExpSKey);

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"GET_ITEM_NAME('0130000004'/* HmConst.HCD_ENQ_TOTALING_STS*/, enq.enq_totaling_status) AS enqTotalingStatusName, " +
				"CASE " +
					"WHEN senq.senq_send_status IS NULL " +
						"THEN GET_ITEM_NAME('0130000003'/* HmConst.HCD_SENQ_SEND_STS*/, '0') " +
					"ELSE " +
						"GET_ITEM_NAME('0130000003'/* HmConst.HCD_SENQ_SEND_STS*/, senq.senq_send_status) " +
				"END AS senqSendStatusName, " +
				"CASE " +
					"WHEN CURRENT_TIMESTAMP < enq.enq_open_datetime " +
						"THEN '1'/* HmConst.ENQ_OPEN_STS_BEFORE*/ " +
					"WHEN ((enq.enq_open_datetime <= CURRENT_TIMESTAMP) AND (CURRENT_TIMESTAMP <= enq_close_datetime)) " +
						"THEN '2'/* HmConst.ENQ_OPEN_STS_IN*/ " +
					"WHEN enq_close_datetime < CURRENT_TIMESTAMP " +
						"THEN '3'/* HmConst.ENQ_OPEN_STS_END*/ " +
					"ELSE NULL " +
				"END AS enqOpenSts, " +
				"CASE " +
					"WHEN CURRENT_TIMESTAMP < enq.enq_open_datetime " +
						"THEN GET_ITEM_NAME('0130000001'/* HmConst.HCD_ENQ_OPEN_STS*/, '1'/* HmConst.ENQ_OPEN_STS_BEFORE*/) " +
					"WHEN ((enq.enq_open_datetime <= CURRENT_TIMESTAMP) AND (CURRENT_TIMESTAMP <= enq_close_datetime)) " +
						"THEN GET_ITEM_NAME('0130000001'/* HmConst.HCD_ENQ_OPEN_STS*/, '2'/* HmConst.ENQ_OPEN_STS_IN*/) " +
					"WHEN enq_close_datetime < CURRENT_TIMESTAMP " +
						"THEN GET_ITEM_NAME('0130000001'/* HmConst.HCD_ENQ_OPEN_STS*/, '3'/* HmConst.ENQ_OPEN_STS_END*/) " +
					"ELSE NULL " +
				"END AS enqOpenStsName, " +
				"enq.enq_close_datetime as enqCloseDate, " +
				"to_char(enq.enq_close_datetime, 'hh24') as enqCloseTimeHour, " +
				"to_char(enq.enq_close_datetime, 'mi') as enqCloseTimeMin " +
			"FROM " +
				"enquete enq LEFT OUTER JOIN send_enquete senq ON enq.enq_no = senq.enq_no " +
			"WHERE " +
				"enq_delflg = false " +
				"AND enq.company_cd = /*enqExpSKey.schCompanyCd*/ " +
				"/*IF enqExpSKey.schEnqName!=null*/AND enq.enq_name LIKE '%' || /*enqExpSKey.schEnqName*/'a' || '%'/*END*/ " +
				"/*IF enqExpSKey.schEnqOpenDtFrom!=null*/AND DATE_TRUNC('day', enq.enq_open_datetime) >= /*enqExpSKey.schEnqOpenDtFrom*/'2008-01-01'/*END*/ " +
				"/*IF enqExpSKey.schEnqOpenDtTo!=null*/AND DATE_TRUNC('day', enq.enq_open_datetime) <= /*enqExpSKey.schEnqOpenDtTo*/'2008-12-01'/*END*/ " +
				"/*IF enqExpSKey.schEnqCloseDtFrom!=null*/AND DATE_TRUNC('day', enq.enq_close_datetime) >= /*enqExpSKey.schEnqCloseDtFrom*/'2008-01-01'/*END*/ " +
				"/*IF enqExpSKey.schEnqCloseDtTo!=null*/AND DATE_TRUNC('day', enq.enq_close_datetime) <= /*enqExpSKey.schEnqCloseDtTo*/'2008-12-01'/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ENQOPENDT_ASC*/ ORDER BY enq.enq_open_datetime ASC, enq.enq_name ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ENQOPENDT_DESC*/ ORDER BY enq.enq_open_datetime DESC, enq.enq_name ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ENQCLOSEDT_ASC*/ ORDER BY enq.enq_close_datetime ASC, enq.enq_name ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ENQCLOSEDT_DESC*/ ORDER BY enq.enq_close_datetime DESC, enq.enq_name ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ENQREGDT_ASC*/ ORDER BY enq.reg_date ASC, enq.reg_date ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ENQREGDT_DESC*/ ORDER BY enq.reg_date DESC, enq.reg_date ASC/*END*/ " +
				"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
		)
	@Arguments( { "enqExpSKey", "sortType", "dispCntFrom", "dispCnt" })
	public List<EnqueteExpDto> selPageBySchKey(EnqExpSKey enqExpSKey, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * アンケート情報を、
	 * アンケート通知メール送信TBLとの左外部結合で取得する。
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"CASE " +
					"WHEN CURRENT_TIMESTAMP < enq.enq_open_datetime " +
						"THEN '" + HmConst.ENQ_OPEN_STS_BEFORE + "' " +
					"WHEN ((enq.enq_open_datetime <= CURRENT_TIMESTAMP) AND (CURRENT_TIMESTAMP <= enq_close_datetime)) " +
						"THEN '" + HmConst.ENQ_OPEN_STS_IN + "' " +
					"WHEN enq_close_datetime < CURRENT_TIMESTAMP " +
						"THEN '" + HmConst.ENQ_OPEN_STS_END + "' " +
					"ELSE NULL " +
				"END AS enqOpenSts, " +
				"CASE " +
					"WHEN CURRENT_TIMESTAMP < enq.enq_open_datetime " +
						"THEN GET_ITEM_NAME('" + HmConst.HCD_ENQ_OPEN_STS + "', '" + HmConst.ENQ_OPEN_STS_BEFORE + "') " +
					"WHEN ((enq.enq_open_datetime <= CURRENT_TIMESTAMP) AND (CURRENT_TIMESTAMP <= enq_close_datetime)) " +
						"THEN GET_ITEM_NAME('" + HmConst.HCD_ENQ_OPEN_STS + "', '" + HmConst.ENQ_OPEN_STS_IN + "') " +
					"WHEN enq_close_datetime < CURRENT_TIMESTAMP " +
						"THEN GET_ITEM_NAME('" + HmConst.HCD_ENQ_OPEN_STS + "', '" + HmConst.ENQ_OPEN_STS_END + "') " +
					"ELSE NULL " +
				"END AS enqOpenStsName " +
			"FROM " +
				"enquete enq " +
				"LEFT OUTER JOIN send_enquete se on enq.enq_no = se.enq_no " +
			"WHERE " +
				"enq.company_cd = /*companyCd*/ " +
				"AND enq.enq_no = /*enqNo*/ "
			)
	@Arguments({"companyCd", "enqNo"})
	public EnqueteExpDto selectByIdJoinSenq(Integer companyCd, Integer enqNo);
}
