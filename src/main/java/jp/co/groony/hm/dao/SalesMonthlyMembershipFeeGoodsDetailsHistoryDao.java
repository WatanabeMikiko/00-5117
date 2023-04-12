package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDetailsHistoryDto;

@S2Dao(bean=SalesMonthlyMembershipFeeGoodsDetailsHistoryDto.class)
public interface SalesMonthlyMembershipFeeGoodsDetailsHistoryDao {
	
    /**
	 * 一覧検索件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @return
	 */
	@Sql(
			"select count(1) from sales_monthly_membership_fee_goods_details_history where company_cd = /*companyCd*/ " 
			+ "AND office_cd = /*officeCd*/ AND term_id = /*termId*/  AND smmfg_no = /*smmfgNo*/"
		)
    @Arguments({ "companyCd","officeCd", "termId", "smmfgNo" })
	public int selCntDetailsBySmmfgNo(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo);
	/**
	 * IDシーケンスネクスト取得
	 *
	 * @return
	 */
	@Sql("SELECT NEXTVAL('smmfg_no_seq') AS SEQ")
	public int getNextvalGoodsIdSeq();
	
    /**
	 * Inserts into SalesMonthlyMembershipFeeGoodsDetailsHistoryDto with instance values, according
	 * to the column mappings
	 *
	 * @param SalesMonthlyMembershipFeeGoodsDetailsHistoryDto
	 * @return 1- Success
	 */
public int insert(SalesMonthlyMembershipFeeGoodsDetailsHistoryDto salesMonthlyMembershipFeeGoodsDetailsHistoryDto);
	/**
	 * 一覧検索
	 *
	 * @param companyCd
	 * @param goodsId
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 *
	 * @return
	 */
	@Sql(
			"select smmfgdh.*, us.ha_user_name as upd_user_name " +
			"from sales_monthly_membership_fee_goods_details_history smmfgdh " +
			"LEFT JOIN  hansoku_user us ON smmfgdh.company_cd = us.company_cd and smmfgdh.upd_user = us.ha_user_id " +
			"where smmfgdh.company_cd = /*companyCd*/  AND smmfgdh.office_cd = /*officeCd*/ AND smmfgdh.term_id = /*termId*/ AND smmfgdh.smmfg_no = /*smmfgNo*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_ASC*/ORDER BY smmfgdh.upd_date ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_DESC*/ORDER BY smmfgdh.upd_date DESC/*END*/ " +
			", smmfgdh.round_no " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
		)
	@Arguments({ "companyCd", "officeCd", "termId", "smmfgNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<SalesMonthlyMembershipFeeGoodsDetailsHistoryDto> selPageBySmmfgNo(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, String sortType, int dispCntFrom, int dispCnt);

}
