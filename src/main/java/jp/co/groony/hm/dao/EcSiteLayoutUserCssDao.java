package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.EcSiteLayoutUserCssDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=EcSiteLayoutUserCssDto.class)
public interface EcSiteLayoutUserCssDao {

	/**
	 * @param ecSiteLayoutUserCssDto
	 * @return
	 */
	public int insert(EcSiteLayoutUserCssDto ecSiteLayoutUserCssDto);

	/**
	 * @param ecSiteLayoutUserCssDto
	 * @return
	 */
	public int update(EcSiteLayoutUserCssDto ecSiteLayoutUserCssDto);

	/**
	 * @param ecSiteLayoutUserCssDto
	 * @return
	 */
	public int delete(EcSiteLayoutUserCssDto ecSiteLayoutUserCssDto);

	/**
	 * ユーザ登録cssファイル名の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"select layout_css_file from ec_site_layout_user_css where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and layout_no = /*layoutNo*/"
		)
	@Arguments( { "companyCd", "officeCd", "layoutNo" })
	public String selectLayoutCssFile(Integer companyCd, Integer officeCd, Integer layoutNo);

	/**
	 * 店舗コードで削除
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"delete from ec_site_layout_user_css where company_cd = /*companyCd*/ and office_cd = /*officeCd*/"
		)
	@Arguments( { "companyCd", "officeCd" })
	public int deleteByOfficeCd(Integer companyCd, Integer officeCd);
}
