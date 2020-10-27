package jp.co.groony.hm.dao;

import java.sql.Time;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.SalesCompleteEmailAddressDto;

/**
 * 売上レポートメールアドレスDAO
 * @author shirokawa
 */
@S2Dao(bean=SalesCompleteEmailAddressDto.class)
public interface SalesCompleteEmailAddressDao {

	/**
	 * @return
	 */
	public SalesCompleteEmailAddressDto[] selectAll();

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param email
	 * @param mailSendTime
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"sales_complete_email_address " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND email = /*email*/ " +
				"AND mail_send_time = /*mailSendTime*/ ")
	@Arguments({ "companyCd", "email", "mailSendTime" })
	public SalesCompleteEmailAddressDto selectById(Integer companyCd, String email, Time mailSendTime);

	/**
	 * 会社コードで取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"sales_complete_email_address " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"email, mail_send_time ")
	@Arguments("companyCd")
	public List<SalesCompleteEmailAddressDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 会社コード、メール送信時刻を取得する（重複を取得しない）
	 * @return
	 */
	@Sql(	"SELECT " +
				"company_cd, mail_send_time " +
			"FROM " +
				"sales_complete_email_address " +
			"GROUP BY " +
				"company_cd, mail_send_time " +
			"ORDER BY " +
				"company_cd ASC, mail_send_time ASC ")
	public List<SalesCompleteEmailAddressDto> selectCompanyCdMailSendTime();

	/**
	 * 会社コード、メール送信時刻から取得
	 * @param companyCd
	 * @param mailSendTime
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"sales_complete_email_address " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND mail_send_time = /*mailSendTime*/ ")
	@Arguments({"companyCd", "mailSendTime"})
	public List<SalesCompleteEmailAddressDto> selectByCompanyCdMailSendTime(Integer companyCd, Time mailSendTime);

	/**
	 * @param salesCompleteEmailAddressDto
	 * @return
	 */
	public int insert(SalesCompleteEmailAddressDto salesCompleteEmailAddressDto);

	/**
	 * @param salesCompleteEmailAddressDto
	 * @return
	 */
	public int update(SalesCompleteEmailAddressDto salesCompleteEmailAddressDto);

	/**
	 * @param salesCompleteEmailAddressDto
	 * @return
	 */
	public int delete(SalesCompleteEmailAddressDto salesCompleteEmailAddressDto);

}
