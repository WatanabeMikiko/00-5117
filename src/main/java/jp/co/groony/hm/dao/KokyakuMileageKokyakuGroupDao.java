package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.KokyakuMileageKokyakuGroupDto;

/**
 * 顧客マイレージ顧客グループDao
 * @author shirokawa
 */
@S2Dao(bean=KokyakuMileageKokyakuGroupDto.class)
public interface KokyakuMileageKokyakuGroupDao {

	/**
	 * 全件取得
	 * @return
	 */
	public KokyakuMileageKokyakuGroupDto[] selectAll();

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param kyaMileageNo
	 * @param kokyakuGroupCode
	 * @return
	 */
	@Arguments({ "company_cd", "kya_mileage_no", "kokyaku_group_code" })
	public KokyakuMileageKokyakuGroupDto selectById(Integer companyCd, Integer kyaMileageNo, Integer kokyakuGroupCode);

	/**
	 * 顧客マイレージNo.で取得
	 * @param companyCd
	 * @param kyaMileageNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"kmkg.*, " +
				"kkg.kokyaku_group_name " +
			"FROM " +
				"kokyaku_mileage_kokyaku_group kmkg " +
			"LEFT JOIN " +
				"kokyaku_kanri_group kkg " +
			"ON " +
				"kmkg.company_cd = kkg.company_cd " +
				"AND kmkg.kokyaku_group_code = kkg.kokyaku_group_code " +
			"WHERE " +
				"kmkg.company_cd  = /*companyCd*/ " +
				"AND kmkg.kya_mileage_no = /*kyaMileageNo*/ " +
			"ORDER BY " +
				"kkg.dsp_order ASC ")
	@Arguments({ "companyCd", "kyaMileageNo"})
	public List<KokyakuMileageKokyakuGroupDto> selectByKyaMileageNo(Integer companyCd, Integer kyaMileageNo);

	/**
	 * 顧客マイレージNo.と顧客コードから存在するかどうかを取得する
	 * @param companyCd
	 * @param kyaMileageNo
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"kokyaku_mileage_kokyaku_group kmkg " +
				"INNER JOIN " +
					"kokyaku_kanri_group kkg " +
				"ON " +
					"kmkg.company_cd = kkg.company_cd " +
					"AND kmkg.kokyaku_group_code = kkg.kokyaku_group_code " +
				"INNER JOIN " +
					"kokyaku_kanri_group_link kkgl " +
				"ON " +
					"kkg.kokyaku_group_code = kkgl.kokyaku_group_code " +
					"AND kkgl.kokyaku_cd = /*kokyakuCd*/ " +
				"WHERE " +
					"kmkg.company_cd = /*companyCd*/ " +
					"AND kmkg.kya_mileage_no = /*kyaMileageNo*/ " +
			") ")
	@Arguments({"companyCd", "kyaMileageNo", "kokyakuCd"})
	public boolean selectExistsKyaMileageNoKokyakuCd(Integer companyCd, Integer kyaMileageNo, Integer kokyakuCd);

	/**
	 * @param kokyakuMileageKokyakuGroupDto
	 * @return
	 */
	public int insert(KokyakuMileageKokyakuGroupDto kokyakuMileageKokyakuGroupDto);

	/**
	 * @param kokyakuMileageKokyakuGroupDto
	 * @return
	 */
	public int update(KokyakuMileageKokyakuGroupDto kokyakuMileageKokyakuGroupDto);

	/**
	 * @param kokyakuMileageKokyakuGroupDto
	 * @return
	 */
	public int delete(KokyakuMileageKokyakuGroupDto kokyakuMileageKokyakuGroupDto);

	/**
	 * 顧客マイレージNo.で削除
	 * @param companyCd
	 * @param kyaMileageNo
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"kokyaku_mileage_kokyaku_group " +
			"WHERE " +
				"company_cd  = /*companyCd*/ " +
				"AND kya_mileage_no = /*kyaMileageNo*/ ")
	@Arguments({ "companyCd", "kyaMileageNo"})
	public int deleteByKyaMileageNo(Integer companyCd, Integer kyaMileageNo);

}
