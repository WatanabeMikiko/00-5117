/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.SendMailHistoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * メール送信履歴DAO
 * 
 * @author kakuta
 *
 */
@S2Dao(bean=SendMailHistoryDto.class)
public interface SendMailHistoryDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public SendMailHistoryDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param smhNo
	 * @return
	 */
	@Arguments("smh_no")
	public SendMailHistoryDto selectById(Integer smhNo);

	/**
	 * @author kakuta
	 * 
	 * @param sendMailHistoryDto
	 * @return
	 */
	@NoPersistentProperty("smhNo")
	public int insert(SendMailHistoryDto sendMailHistoryDto);

	/**
	 * @author kakuta
	 * 
	 * @param sendMailHistoryDto
	 * @return
	 */
	public int update(SendMailHistoryDto sendMailHistoryDto);

	/**
	 * @author kakuta
	 * 
	 * @param sendMailHistoryDto
	 * @return
	 */
	public int delete(SendMailHistoryDto sendMailHistoryDto);

}
