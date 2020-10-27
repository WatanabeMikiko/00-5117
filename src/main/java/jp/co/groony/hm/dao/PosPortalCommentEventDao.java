/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PosPortalCommentEventDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * POSポータルコメントイベントDAO
 * @author shirokawa
 */
@S2Dao(bean=PosPortalCommentEventDto.class)
public interface PosPortalCommentEventDao {

	/**
	 * @return
	 */
	public PosPortalCommentEventDto[] selectAll();

	/**
	 * @param ppceMonth
	 * @param ppceName
	 * @return
	 */
	@Arguments({ "ppce_month", "ppce_name" })
	public PosPortalCommentEventDto selectById(Integer ppceMonth,
			String ppceName);
	
	/**
	 * 月指定で取得
	 * @param ppceMonth
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"pos_portal_comment_event " +
			"WHERE " +
				"ppce_month = /*ppceMonth*/ ")
	@Arguments({ "ppceMonth" })
	public List<PosPortalCommentEventDto> selectByMonth(Integer ppceMonth);
	
	/**
	 * @param posPortalCommentEventDto
	 * @return
	 */
	public int insert(PosPortalCommentEventDto posPortalCommentEventDto);

	/**
	 * @param posPortalCommentEventDto
	 * @return
	 */
	public int update(PosPortalCommentEventDto posPortalCommentEventDto);

	/**
	 * @param posPortalCommentEventDto
	 * @return
	 */
	public int delete(PosPortalCommentEventDto posPortalCommentEventDto);

}
