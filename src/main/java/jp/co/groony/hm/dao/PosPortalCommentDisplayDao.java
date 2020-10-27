/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PosPortalCommentDisplayDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * POSポータル表示コメントDAO
 * @author shirokawa
 */
@S2Dao(bean=PosPortalCommentDisplayDto.class)
public interface PosPortalCommentDisplayDao {

	/**
	 * @return
	 */
	public PosPortalCommentDisplayDto[] selectAll();

	/**
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param posPortalCommentGroup
	 * @param posPortalCommentCd
	 * @param ppcdNo
	 * @return
	 */
	@Arguments({ "company_cd", "tenpo_group_no", "pos_portal_comment_group",
			"pos_portal_comment_cd", "ppcd_no" })
	public PosPortalCommentDisplayDto selectById(Integer companyCd,
			Integer tenpoGroupNo, Integer posPortalCommentGroup,
			Integer posPortalCommentCd, Integer ppcdNo);
	
	/**
	 * 会社コード、店舗グループNOから検索
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"ppcd.*,ppc.pos_portal_comment_body,ppc.ppc_css_class " +
			"FROM " +
				"pos_portal_comment_display ppcd " +
			"INNER JOIN " +
				"pos_portal_comment ppc " +
			"ON " +
				"ppcd.pos_portal_comment_group = ppc.pos_portal_comment_group " +
				"AND ppcd.pos_portal_comment_cd = ppc.pos_portal_comment_cd " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND tenpo_group_no = /*tenpoGroupNo*/ "
			)
	@Arguments({ "companyCd", "tenpoGroupNo" })
	public List<PosPortalCommentDisplayDto> selectByCompanyCdTenpoGroupNo(Integer companyCd,Integer tenpoGroupNo);

	/**
	 * @param posPortalCommentDisplayDto
	 * @return
	 */
	public int insert(PosPortalCommentDisplayDto posPortalCommentDisplayDto);

	/**
	 * @param posPortalCommentDisplayDto
	 * @return
	 */
	public int update(PosPortalCommentDisplayDto posPortalCommentDisplayDto);

	/**
	 * @param posPortalCommentDisplayDto
	 * @return
	 */
	public int delete(PosPortalCommentDisplayDto posPortalCommentDisplayDto);
	
	/**
	 * コメントグループで削除
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param posPortalCommentGroup
	 * @return
	 */
	@Sql(	
			"DELETE FROM " +
				"pos_portal_comment_display " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND tenpo_group_no = /*tenpoGroupNo*/ " +
				"AND pos_portal_comment_group = /*posPortalCommentGroup*/ "
			)
	@Arguments({ "companyCd", "tenpoGroupNo", "posPortalCommentGroup" })
	public int deleteByCommentGroup(Integer companyCd, Integer tenpoGroupNo, Integer posPortalCommentGroup);

}
