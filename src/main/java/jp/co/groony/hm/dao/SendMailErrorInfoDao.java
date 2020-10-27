/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.SendMailErrorInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 配信メールエラー情報DAO
 * @author kakuta
 *
 */
@S2Dao(bean=SendMailErrorInfoDto.class)
public interface SendMailErrorInfoDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public SendMailErrorInfoDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param smeiNo
	 * @return
	 */
	@Arguments("smei_no")
	public SendMailErrorInfoDto selectById(Integer smeiNo);

	/**
	 * @author kakuta
	 * 
	 * @param sendMailErrorInfoDto
	 * @return
	 */
	@NoPersistentProperty("smeiNo")
	public int insert(SendMailErrorInfoDto sendMailErrorInfoDto);

	/**
	 * @author kakuta
	 * 
	 * @param sendMailErrorInfoDto
	 * @return
	 */
	public int update(SendMailErrorInfoDto sendMailErrorInfoDto);

	/**
	 * @author kakuta
	 * 
	 * @param sendMailErrorInfoDto
	 * @return
	 */
	public int delete(SendMailErrorInfoDto sendMailErrorInfoDto);

}

