/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MailProDivideDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ジョイントメール振分テーブルDAO
 * @author ootsubo
 * 
 */
@S2Dao(bean=MailProDivideDto.class)
public interface MailProDivideDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<MailProDivideDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @param mpdNo
	 * @return
	 */
	@Arguments( { "company_cd", "mpa_no", "mpd_no" })
	public MailProDivideDto selectById(int companyCd, int mpaNo, Integer mpdNo);
	
	/**
	 * 会社コード・ジョイントメールアプリ番号による検索
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"mail_pro_divide " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
			"ORDER BY " +
				"mpd_no "
			)
	@Arguments( { "companyCd", "mpaNo" })
	public List<MailProDivideDto> selectByCompanyCdMpaNo(Integer companyCd, Integer mpaNo);
	
	/**
	 * メール振分ルール番号シーケンスカレント取得
	 * @return
	 * @author ootsubo
	 */
	@Sql("SELECT CURRVAL('mail_pro_divide_mpd_no_seq') AS SEQ")
	public int getCurrvalMpdNoCdSeq();

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mpdNo")
	public int insert(MailProDivideDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailProDivideDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailProDivideDto dto);

	/**
	 * ジョイントメールフォルダによる件数検索
	 * @param companyCd
	 * @param mpsNo
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"mail_pro_divide " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ "
			)
	@Arguments({ "companyCd", "mpfNo" })
	public int selectCntByMps( Integer companyCd, Integer mpfNo );
}
