/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.KaiinMailRegisterDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shirokawa
 *
 */
@S2Dao(bean=KaiinMailRegisterDto.class)
public interface KaiinMailRegisterDao {

	/**
	 * @return
	 */
	public KaiinMailRegisterDto[] selectAll();

	/**
	 * @param kaiinMailRegisterNo
	 * @return
	 */
	@Arguments("kaiin_mail_register_no")
	public KaiinMailRegisterDto selectById(Integer kaiinMailRegisterNo);

	/**
	 * 顧客シーケンスネクスト取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('kaiin_mail_register_kaiin_mail_register_no_seq') AS SEQ")
	public Integer getCurrvalKaiinMailRegisterNoSeq();

	/**
	 * @param kaiinMailRegisterDto
	 * @return
	 */
	@NoPersistentProperty("kaiinMailRegisterNo")
	public int insert(KaiinMailRegisterDto kaiinMailRegisterDto);

	/**
	 * @param kaiinMailRegisterDto
	 * @return
	 */
	public int update(KaiinMailRegisterDto kaiinMailRegisterDto);

	/**
	 * @param kaiinMailRegisterDto
	 * @return
	 */
	public int delete(KaiinMailRegisterDto kaiinMailRegisterDto);

}
