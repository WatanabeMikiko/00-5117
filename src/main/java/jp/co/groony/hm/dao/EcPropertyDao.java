/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.EcPropertyDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 *
 * ECサイト用属性データ
 *
 * @author h.ikemoto
 *
 *
 */
@S2Dao(bean=EcPropertyDto.class)
public interface EcPropertyDao {

	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
        "select * from ec_property where company_cd = /*companyCd*/ and office_cd = /*officeCd*/"
		)
	@Arguments({ "companyCd", "officeCd" })
	public EcPropertyDto selectById(Integer companyCd, Integer officeCd);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
        "select count(1) from ec_property where company_cd = /*companyCd*/ and office_cd = /*officeCd*/"
		)
	@Arguments({ "companyCd", "officeCd" })
	public int selectCntById(Integer companyCd, Integer officeCd);

	/**
	 * @param ecPropertyDto
	 * @return
	 */
	public int insert(EcPropertyDto ecPropertyDto);

	/**
	 * @param ecPropertyDto
	 * @return
	 */
	public int update(EcPropertyDto ecPropertyDto);

	/**
	 * 画像ファイル名の更新
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"update ec_property set " +
		"ecp_logo_file = /*ecpLogoFile*/, " +
		"ecp_mainimg_file = /*ecpMainimgFile*/, " +
		"ecp_noimage_file = /*ecpNoimageFile*/, " +
		"ecp_noimage_s_file = /*ecpNoimageSFile*/ " +
        "where company_cd = /*companyCd*/ and office_cd = /*officeCd*/"
		)
	@Arguments({ "companyCd", "officeCd", "ecpLogoFile", "ecpMainimgFile", "ecpNoimageFile", "ecpNoimageSFile" })
	public void updateImage(Integer companyCd, Integer officeCd, String ecpLogoFile, String ecpMainimgFile, String ecpNoimageFile, String ecpNoimageSFile);

	/**
	 * @param ecPropertyDto
	 * @return
	 */
	public int delete(EcPropertyDto ecPropertyDto);

}
