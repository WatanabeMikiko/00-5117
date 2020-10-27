/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MgReaderByformDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * @author T.Anzawa
 *
 */
@S2Dao(bean=MgReaderByformDto.class)
public interface MgReaderByformDao {

	/**
	 * @return
	 */
	public List<MgReaderByformDto> selectAll();

	/**
	 * @param companyCd
	 * @param mgNo
	 * @param kokyakuCd
	 * @return
	 */
	@Sql("SELECT * FROM mg_reader_byform WHERE company_cd=/*companyCd*/ and mg_no =/*mgNo*/ and kokyaku_cd=/*kokyakuCd*/")
	@Arguments( { "companyCd", "mgNo", "kokyakuCd" })
	public MgReaderByformDto selectById(Integer companyCd, Integer mgNo, Integer kokyakuCd);

	/**
	 * メルアドで登録件数取得
	 * @param
	 * @return
	 * 0		: 登録なし
	 * 0以上(1)	: 登録あり ※論理的には1メルマガにつき同一メールアドレスが登録されていることはない。
	 */
	@SqlFile
	@Arguments({ "companyCd", "mgNo", "maddress" })
	public int selCntByMadd(Integer companyCd, Integer mgNo, String maddress);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(MgReaderByformDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(MgReaderByformDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(MgReaderByformDto dto);

	/**
	 * 排他制御しません。
	 * @param dto
	 * @return
	 */
	@Sql("DELETE FROM mg_reader_byform WHERE company_cd = /*companyCd*/ and mg_no = /*mgNo*/ AND kokyaku_cd = /*kokyakuCd*/")
	@Arguments( { "companyCd", "mgNo", "kokyakuCd" })
	public int deleteById(Integer companyCd, Integer mgNo, Integer kokyakuCd);

	/**
	 * 排他制御しません。
	 * @param dto
	 * @return
	 */
	@Sql("DELETE FROM mg_reader_byform WHERE company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/")
	@Arguments( { "companyCd", "kokyakuCd" })
	public int deleteByKokyakuCd( Integer companyCd, Integer kokyakuCd);

	/**
	 * クーポンシリアルNoの削除
	 * @param mgNo
	 * @param kokyakuCd
	 * @return
	 */
	@Sql("UPDATE mg_reader_byform SET mgrb_coupon_serial_no = null WHERE company_cd = /*companyCd*/ and mg_no = /*mgNo*/ AND kokyaku_cd = /*kokyakuCd*/")
	@Arguments( { "companyCd", "mgNo", "kokyakuCd" })
	public int updateCrearCouponSerialNo(Integer companyCd, Integer mgNo, Integer kokyakuCd);

}
