/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MailSenderDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 共通メール送信元
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=MailSenderDto.class)
public interface MailSenderDao {

	/**
	 * @return
	 */
	public MailSenderDto[] selectAll();

	/**
	 * @param companyCd
	 * @param msId
	 * @return
	 */
	@Arguments({ "company_cd", "ms_id" })
	public MailSenderDto selectById(Integer companyCd, Integer msId);

	/**
	 * メールアドレスと名前で検索
	 * @param companyCd
	 * @param msId
	 * @return
	 */
	@Query( "company_cd = /*companyCd*/ AND ms_mail_address = /*msMailAddress*/ AND ms_sender_name = /*msSenderName*/" )
	@Arguments( { "companyCd", "msMailAddress", "msSenderName"})
	public List<MailSenderDto> selectByAddressAndName(Integer companyCd, String msMailAddress, String msSenderName);

	/**
	 * 会社コードで検索
	 * @param companyCd
	 * @param mgmsId
	 * @return
	 */
	@Query( "company_cd = /*companyCd*/ ORDER BY REG_DATE" )
	@Arguments( { "companyCd" })
	public List<MailSenderDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param mailSenderDto
	 * @return
	 */
	@NoPersistentProperty("msId")
	public int insert(MailSenderDto mailSenderDto);

	/**
	 * @param mailSenderDto
	 * @return
	 */
	public int update(MailSenderDto mailSenderDto);

	/**
	 * @param mailSenderDto
	 * @return
	 */
	public int delete(MailSenderDto mailSenderDto);

}
