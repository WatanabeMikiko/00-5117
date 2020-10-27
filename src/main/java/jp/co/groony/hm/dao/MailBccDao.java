/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MailBccDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * メール宛先(BCC)テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailBccDto.class)
public interface MailBccDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<MailBccDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param smdNo
	 * @param mbNo
	 * @return
	 */
	@Arguments( { "company_cd", "smd_no", "mb_no" })
	public MailBccDto selectById(Integer companyCd, Integer smdNo, Integer mbNo);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mbNo")
	@CheckSingleRowUpdate(false)
	public int insert(MailBccDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailBccDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailBccDto dto);

}
