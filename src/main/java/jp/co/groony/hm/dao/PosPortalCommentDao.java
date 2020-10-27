/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PosPortalCommentDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * POSポータルコメントDAO
 * @author shirokawa
 */
@S2Dao(bean=PosPortalCommentDto.class)
public interface PosPortalCommentDao {

	/**
	 * @return
	 */
	public PosPortalCommentDto[] selectAll();

	/**
	 * @param posPortalCommentGroup
	 * @param posPortalCommentCd
	 * @return
	 */
	@Arguments({ "pos_portal_comment_group", "pos_portal_comment_cd" })
	public PosPortalCommentDto selectById(Integer posPortalCommentGroup,
			Integer posPortalCommentCd);
	
	/**
	 * 
	 * @param posPortalCommentGroup
	 * @return
	 */
	@Arguments({ "pos_portal_comment_group" })
	public List<PosPortalCommentDto> selectByCommentGroup(Integer posPortalCommentGroup);

	/**
	 * @param posPortalCommentDto
	 * @return
	 */
	public int insert(PosPortalCommentDto posPortalCommentDto);

	/**
	 * @param posPortalCommentDto
	 * @return
	 */
	public int update(PosPortalCommentDto posPortalCommentDto);

	/**
	 * @param posPortalCommentDto
	 * @return
	 */
	public int delete(PosPortalCommentDto posPortalCommentDto);

}
