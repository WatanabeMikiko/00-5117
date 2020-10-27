/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.CourseTicketsDetailsDto;

/**
 * コースチケット明細DAO
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=CourseTicketsDetailsDto.class)
public interface CourseTicketsDetailsDao {

	/**
	 * @return
	 */
	public CourseTicketsDetailsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param goodsId
	 * @param roundNo
	 * @return
	 */
	@Sql(
		"select * from course_tickets_details where company_cd = /*companyCd*/ and goods_id = /*goodsId*/ and round_no = /*roundNo*/"
			)
	@Arguments({ "companyCd", "goodsId", "roundNo" })
	public CourseTicketsDetailsDto selectById(Integer companyCd,
			String goodsId, Integer roundNo);

	/**
	 * @param courseTicketsDetailsDto
	 * @return
	 */
	public int insert(CourseTicketsDetailsDto courseTicketsDetailsDto);

	/**
	 * @param courseTicketsDetailsDto
	 * @return
	 */
	public int update(CourseTicketsDetailsDto courseTicketsDetailsDto);

	/**
	 * @param courseTicketsDetailsDto
	 * @return
	 */
	public int delete(CourseTicketsDetailsDto courseTicketsDetailsDto);


	/**
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
		"select * from course_tickets_details where company_cd = /*companyCd*/ and goods_id = /*goodsId*/ order by round_no"
			)
	@Arguments({ "companyCd", "goodsId" })
	public List<CourseTicketsDetailsDto> selectByGoodsId(Integer companyCd, String goodsId);

	/**
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
		"select * from course_tickets_details where company_cd = /*companyCd*/ and goods_id = /*goodsId*/ order by round_no limit 1"
			)
	@Arguments({ "companyCd", "goodsId" })
	public CourseTicketsDetailsDto selectByGoodsIdMinNo(Integer companyCd, String goodsId);

	/**
	 * 引数の回数以降のレコードをすべて削除
	 * @param companyCd
	 * @param goodsId
	 * @param roundNo
	 * @return
	 */
	@Sql(
		"delete from course_tickets_details where company_cd = /*companyCd*/ and goods_id = /*goodsId*/ and round_no >= /*roundNo*/"
			)
	@Arguments({ "companyCd", "goodsId", "roundNo" })
	public int deleteByAfterRoundNo(Integer companyCd, String goodsId, Integer roundNo);

	/**
	 * 新利用金額で更新
	 * @param companyCd
	 * @param supplierCd
	 * @return
	 */
	@Sql(	"UPDATE " +
				"course_tickets_details ctd " +
			"SET " +
				"available_price = ctapn.available_price_new, " +
				"upd_user = /*haUserId*/, " +
				"upd_date = current_timestamp, " +
				"sync_kbn = 'X' " +
			"FROM ( " +
				"SELECT ctd.company_cd, ctd.goods_id, ctd.round_no, " +
					"ctd.available_price, ctapn.available_price_new, ctapn.round_no AS ctapn_round_no " +
				"FROM course_tickets_details ctd " +

				"INNER JOIN course_tickets_available_price_new ctapn " +
				"ON ctd.company_cd = ctapn.company_cd " +
				"AND ctd.goods_id = ctapn.goods_id " +
				"AND ctd.round_no = ctapn.round_no " +

				"WHERE ctd.company_cd = /*companyCd*/ " +
				"ORDER BY ctd.company_cd, ctd.goods_id, ctd.round_no " +
			") ctapn " +
			"WHERE ctd.company_cd = ctapn.company_cd " +
			"AND ctd.goods_id = ctapn.goods_id " +
			"AND ctd.round_no = ctapn.round_no "
		)
				@Arguments({ "companyCd", "haUserId" })
	public int updateAvailablePriceNew(Integer companyCd, String haUserId);

}
