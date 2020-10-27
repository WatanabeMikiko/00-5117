package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.RankUpPatientRegistrationCardGoodsDto;

@S2Dao(bean=RankUpPatientRegistrationCardGoodsDto.class)
public interface RankUpPatientRegistrationCardGoodsDao {

	/**
	 * selectAll
	 * @return
	 */
	public RankUpPatientRegistrationCardGoodsDto[] selectAll();

	/**
	 * selectById
	 * @param companyCd
	 * @param ruprcNo
	 * @param goodsId
	 * @return
	 */
	@Arguments({ "company_cd", "ruprc_no", "goods_id" })
	public RankUpPatientRegistrationCardGoodsDto selectById(Integer companyCd, Integer ruprcNo, String goodsId);

	/**
	 * insert
	 * @param rankUpPatientRegistrationCardGoodsDto
	 * @return
	 */
	public int insert(RankUpPatientRegistrationCardGoodsDto rankUpPatientRegistrationCardGoodsDto);

	/**
	 * update
	 * @param rankUpPatientRegistrationCardGoodsDto
	 * @return
	 */
	public int update(RankUpPatientRegistrationCardGoodsDto rankUpPatientRegistrationCardGoodsDto);

	/**
	 * delete
	 * @param rankUpPatientRegistrationCardGoodsDto
	 * @return
	 */
	public int delete(RankUpPatientRegistrationCardGoodsDto rankUpPatientRegistrationCardGoodsDto);

	/**
	 * selectGoodsListByRuprcNo
	 * @param companyCd
	 * @param ruprcNo
	 * @return
	 */
	@Sql(	"SELECT " +
			"g.* " +
		"FROM " +
			"rank_up_patient_registration_card_goods rupg " +
		"INNER JOIN " +
			"goods g " +
		"ON " +
			"g.company_cd = /*companyCd*/ " +
			"AND g.gds_goods_id = rupg.goods_id " +
		"WHERE " +
			"rupg.company_cd = /*companyCd*/ " +
			"AND rupg.ruprc_no = /*ruprcNo*/ ")
	@Arguments({ "companyCd", "ruprcNo" })
	public List<GoodsDto> selectGoodsListByRuprcNo(Integer companyCd, Integer ruprcNo);

	/**
	 * deleteGoodsByRuprcNo
	 * @param companyCd
	 * @param ruprcNo
	 * @return
	 */
	@Sql("DELETE FROM rank_up_patient_registration_card_goods WHERE company_cd = /*companyCd*/ AND ruprc_no=/*ruprcNo*/")
	@Arguments({ "companyCd", "ruprcNo" })
	public int deleteGoodsByRuprcNo(Integer companyCd, Integer ruprcNo);

}
