package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.NewsLetterSenderDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;

@S2Dao(bean=NewsLetterSenderDto.class)
public interface NewsLetterSenderDao {

	public NewsLetterSenderDto[] selectAll();

	/**
	 * @param companyCd
	 * @param mgmsId
	 * @return
	 */
	@Arguments( { "company_cd", "nls_id" })
	public NewsLetterSenderDto selectById(Integer companyCd, Integer nlsId);

	/**
	 * メールアドレスと名前で検索
	 * @param companyCd
	 * @param mgmsId
	 * @return
	 */
	@Query( "company_cd = /*companyCd*/ AND nls_mail_address = /*nlsMailAddress*/ AND nls_sender_name = /*nlsSenderName*/" )
	@Arguments( { "companyCd", "nlsMailAddress", "nlsSenderName"})
	public List<NewsLetterSenderDto> selectByAddressAndName(Integer companyCd, String nlsMailAddress, String nlsSenderName);

	/**
	 * 会社コードで検索
	 * @param companyCd
	 * @param mgmsId
	 * @return
	 */
	@Query( "company_cd = /*companyCd*/ ORDER BY REG_DATE" )
	@Arguments( { "companyCd" })
	public List<NewsLetterSenderDto> selectByCompanyCd(Integer companyCd);

	@Arguments( { "company_cd", "nls_id" })
	public NewsLetterSenderDto selectById(int companyCd, Integer nlsId);

	@NoPersistentProperty("nlsId")
	public int insert(NewsLetterSenderDto dto);

	public int update(NewsLetterSenderDto dto);

	public int delete(NewsLetterSenderDto dto);

}
