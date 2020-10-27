/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.OfficeRaitenDokiDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 店舗来店動機Dao
 * @author hyamada
 *
 */
@S2Dao(bean=OfficeRaitenDokiDto.class)
public interface OfficeRaitenDokiDao {

	/**
	 * すべて取得
	 * @return
	 */
	public OfficeRaitenDokiDto[] selectAll();

	/**
	 * primary key
	 * @param companyCd
	 * @param officeCd
	 * @param hanyouCd
	 * @param itemCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "hanyou_cd", "item_cd" })
	public OfficeRaitenDokiDto selectById(Integer companyCd, Integer officeCd, String hanyouCd, String itemCd);

	/**
	 * insert
	 * @param officeRaitenDokiDto
	 * @return
	 */
	public int insert(OfficeRaitenDokiDto officeRaitenDokiDto);

	/**
	 * update
	 * @param officeRaitenDokiDto
	 * @return
	 */
	public int update(OfficeRaitenDokiDto officeRaitenDokiDto);

	/**
	 * delete
	 * @param officeRaitenDokiDto
	 * @return
	 */
	public int delete(OfficeRaitenDokiDto officeRaitenDokiDto);

	/**
	 * 店舗で絞り込んだリストを表示する
	 * @param companyCd
	 * @param officeCd
	 * @param hanyouCd
	 * @return
	 */
	@Sql(" SELECT " +
			"    ord.company_cd " +
			"   ,ord.office_cd " +
			"   ,ord.hanyou_cd " +
			"   ,ord.item_cd " +
			"   ,chm.item_name AS raiten_doki_nm " +
			"   ,ord.dsp_order " +
			"   ,ord.dsp_flag " +
			"   ,CASE WHEN ord.dsp_flag THEN '1' ELSE '2' END dsp_kbn " +
			"   ,ord.introduction_flag " +
			"   ,ord.new_patient_disp_flag " +
			"   ,ord.car_insurance_new_disp_flag " +
			"   ,ord.insurance_route_disp_flag " +
			"   ,ord.car_insurance_route_disp_flag " +
			" FROM " +
			"  office_raiten_doki ord " +
			" INNER JOIN c_hanyou_mast chm ON " +
			"  ord.company_cd = chm.company_cd " +
			" AND ord.hanyou_cd = chm.hanyou_cd " +
			" AND ord.item_cd = chm.item_cd " +
			" AND chm.hanyou_cd = /*hanyou_cd*/ " +
			" WHERE " +
			"  ord.company_cd = /*company_cd*/ " +
			" AND ord.office_cd = /*office_cd*/ " +
			" ORDER BY  " +
			"  ord.dsp_order ASC ")
	@Arguments({ "company_cd", "office_cd", "hanyou_cd"})
	public List<OfficeRaitenDokiDto> selectListByOffice(Integer companyCd, Integer officeCd, String hanyouCd);

	/**
	 * 汎用コードで絞りこんだリストを取得する
	 * @param companyCd
	 * @param hanyouCd
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   chm.company_cd " +
			"  ,chm.hanyou_cd " +
			"  ,chm.item_cd " +
			"  ,chm.item_name AS raiten_doki_nm " +
			"  ,chm.dsp_order " +
			"  ,rdgm.raiten_doki_group_cd " +
			" FROM " +
			"  c_hanyou_mast chm " +
			" LEFT OUTER JOIN raiten_doki_group_mapping rdgm ON " +
			"  chm.company_cd = rdgm.company_cd " +
			" AND chm.hanyou_cd = rdgm.hanyou_cd " +
			" AND chm.item_cd = rdgm.item_cd " +
			" WHERE " +
			"  chm.company_cd = /*company_cd*/ " +
			" AND chm.hanyou_cd = /*hanyou_cd*/ " +
			" ORDER BY  " +
			"  dsp_order ASC ")
	@Arguments({ "company_cd", "hanyou_cd" })
	public List<OfficeRaitenDokiDto> selectByHanyouCd(Integer companyCd, String hanyouCd);
}
