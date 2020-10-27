/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MailToDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * メール宛先(TO)テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailToDto.class)
public interface MailToDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<MailToDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param smdNo
	 * @param mtNo
	 * @return
	 */
	@Arguments( { "company_cd", "smd_no", "mt_no" })
	public MailToDto selectById(Integer companyCd, Integer smdNo, Integer mtNo);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mtNo")
	@CheckSingleRowUpdate(false)
	public int insert(MailToDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailToDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailToDto dto);

}
