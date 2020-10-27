/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MailCcDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * メール宛先(CC)テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailCcDto.class)
public interface MailCcDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<MailCcDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param smdNo
	 * @param mcNo
	 * @return
	 */
	@Arguments( { "company_cd", "smd_no", "mc_no" })
	public MailCcDto selectById(Integer companyCd, Integer smdNo, Integer mcNo);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mcNo")
	@CheckSingleRowUpdate(false)
	public int insert(MailCcDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailCcDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailCcDto dto);

}
