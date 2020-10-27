/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MailProDivideConditionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ジョイントメール振り分け条件テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailProDivideConditionDto.class)
public interface MailProDivideConditionDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<MailProDivideConditionDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @param mpdNo
	 * @param mpdCondNo
	 * @return
	 */
	@Arguments( { "company_cd", "mpa_no", "mpd_no", "mpd_cond_no" })
	public MailProDivideConditionDto selectById(Integer companyCd,
			Integer mpaNo, Integer mpdNo, Integer mpdCondNo);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mpdCondNo")
	public int insert(MailProDivideConditionDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailProDivideConditionDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailProDivideConditionDto dto);
	
	/**
	 * 振分ルール単位による検索
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"mail_pro_divide_condition " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpd_no = /*mpdNo*/ " +
			"ORDER BY " +
				"mpa_no, mpd_no, mpd_cond_no "
			)
	@Arguments( { "companyCd", "mpaNo", "mpdNo" })
	public List<MailProDivideConditionDto> selectOnMpd( Integer companyCd, Integer mpaNo, Integer mpdNo );

}
