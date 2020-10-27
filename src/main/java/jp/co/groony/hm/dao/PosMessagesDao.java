/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PosMessagesDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * POSメッセージTBL DAO
 * @author matsuda
 *
 */
@S2Dao(bean=PosMessagesDto.class)
public interface PosMessagesDao {

	/**
	 * @return
	 */
	public List<PosMessagesDto> selectAll();

	/**
	 * @param posMessageCd
	 * @return
	 */
	@Arguments("pos_message_cd")
	public PosMessagesDto selectById(String posMessageCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(PosMessagesDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(PosMessagesDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(PosMessagesDto dto);

}
