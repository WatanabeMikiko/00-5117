package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ContractIssueGoodsSellDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 契約書発行データ（店販商品）DAO
 * @author shirokawa
 */
@S2Dao(bean=ContractIssueGoodsSellDto.class)
public interface ContractIssueGoodsSellDao {

	/**
	 * @return
	 */
	public ContractIssueGoodsSellDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param contractIssueGoodsSellNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "reservation_cd",
			"contract_issue_goods_sell_no" })
	public ContractIssueGoodsSellDto selectById(Integer companyCd,
			Integer officeCd, String termId, Long reservationCd,
			Integer contractIssueGoodsSellNo);

	/**
	 * 予約番号から取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"contract_issue_goods_sell " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND reservation_cd = /*reservationCd*/ " +
			"ORDER BY " +
				"contract_issue_goods_sell_no ASC ")
	@Arguments({"companyCd", "officeCd", "termId", "reservationCd"})
	public List<ContractIssueGoodsSellDto> selectByReservationCd(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * @param contractIssueGoodsSellDto
	 * @return
	 */
	public int insert(ContractIssueGoodsSellDto contractIssueGoodsSellDto);

	/**
	 * @param contractIssueGoodsSellDto
	 * @return
	 */
	public int update(ContractIssueGoodsSellDto contractIssueGoodsSellDto);

	/**
	 * @param contractIssueGoodsSellDto
	 * @return
	 */
	public int delete(ContractIssueGoodsSellDto contractIssueGoodsSellDto);

}
