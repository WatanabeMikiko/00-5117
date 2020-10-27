/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * フリー回答の一覧
 * @author h.ikemoto
 *
 */
@S2Dao(bean=TextAnswerListDto.class)
public interface TextAnswerListDao {

	/**
	 * 利用会社によるページデータ検索
	 * @return
	 */
	@Sql(
        "SELECT " + 
        "GET_ITEM_NAME('" + HmConst.HCD_SEX_CD + "', EN.REP_SEX) AS REP_SEX, " + 
        "GET_ITEM_NAME('" + HmConst.HCD_JOB_CD + "', EN.REP_JOB) AS REP_JOB, " + 
        "GET_ITEM_NAME('" + HmConst.HCD_AREA_CD + "', EN.REP_ADD_CD) AS REP_ADD_CD, " + 
        "GET_ITEM_NAME('" + HmConst.HCD_INCOME_KBN + "', EN.REP_NENSYU) AS REP_NENSYU, " + 
        "GET_ITEM_NAME('" + HmConst.HCD_FAMILY_STRUCT + "', EN.REP_FAMILY) AS REP_FAMILY, " + 
        "GET_ITEM_NAME('" + HmConst.HCD_GENERATION_KBN + "', EN.REP_AGE) AS REP_AGE, " + 
        "AN.* " + 
        "FROM " +  
        "REPLY_ENQUETE EN, " + 
        "REPLY_ANSWER AN " + 
        "WHERE " + 
        "EN.REPLY_NO = AN.REPLY_NO " + 
        "AND EN.COMPANY_CD = /*companyCd*/ " + 
        "AND AN.ENQQ_NO = /*enqqNo*/ " + 
        "ORDER BY EN.REPLY_NO " 
		)
	@Arguments( { "companyCd", "enqqNo" })
	public List<TextAnswerListDto> select(Integer companyCd, Integer enqqNo);

}
