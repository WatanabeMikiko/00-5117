/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.MailProDispSettingsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * ジョイントメールでの画面表示設定TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailProDispSettingsDto.class)
public interface MailProDispSettingsDao {

	/**
	 * 全件検索
	 * @return
	 */
	public MailProDispSettingsDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id" })
	public MailProDispSettingsDto selectById(Integer companyCd, String haUserId);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(MailProDispSettingsDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailProDispSettingsDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailProDispSettingsDto dto);

}
