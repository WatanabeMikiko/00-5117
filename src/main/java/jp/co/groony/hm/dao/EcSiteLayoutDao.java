/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.EcSiteLayoutDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ECサイトデザインレイアウト
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=EcSiteLayoutDto.class)
public interface EcSiteLayoutDao {

	/**
	 * @param ecSiteLayoutDto
	 * @return
	 */
	public int insert(EcSiteLayoutDto ecSiteLayoutDto);

	/**
	 * @param ecSiteLayoutDto
	 * @return
	 */
	public int update(EcSiteLayoutDto ecSiteLayoutDto);

	/**
	 * @param ecSiteLayoutDto
	 * @return
	 */
	public int delete(EcSiteLayoutDto ecSiteLayoutDto);

	/**
	 * 一覧取得（店舗で登録したcssファイルがあれば取得）
	 * @return
	 */
	@Sql(
		"select " +
        "l.layout_no, " +
        "l.layout_title, " +
        "l.layout_thumbnail_file, " +
        "l.layout_css_file as layout_css_file_org, " +
        "lcss.layout_css_file as layout_css_file_tenpo " +
        "from " +
        "ec_site_layout l " +
        "left outer join ec_site_layout_user_css lcss on (l.layout_no = lcss.layout_no and lcss.company_cd = /*companyCd*/ and lcss.office_cd = /*officeCd*/) " +
        "order by l.layout_no"
		)
	@Arguments( { "companyCd", "officeCd" })
	public List<EcSiteLayoutDto> selectByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 一覧取得
	 * @return
	 */
	@Sql(
		"select " +
        "l.layout_no, " +
        "l.layout_title, " +
        "l.layout_thumbnail_file, " +
        "l.layout_css_file as layout_css_file_org " +
        "from " +
        "ec_site_layout l " +
        "order by l.layout_no"
		)
	public List<EcSiteLayoutDto> selectAll();

}
