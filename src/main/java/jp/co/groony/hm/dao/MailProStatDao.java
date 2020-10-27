/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MailProStatDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ジョイントメール状況テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailProStatDto.class)
public interface MailProStatDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<MailProStatDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @param mpsNo
	 * @return
	 */
	@Arguments( { "company_cd", "mpa_no", "mps_no" })
	public MailProStatDto selectById(Integer companyCd, Integer mpaNo, Integer mpsNo);
	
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
				"mail_pro_stat " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"/*IF mpsName != null*/AND mps_name != /*mpsName*//*END*/ " +
			"ORDER BY " +
				"mps_disp_order ASC, mps_no ASC "
			)
	@Arguments( { "companyCd", "mpaNo", "mpsName" })
	public List<MailProStatDto> selectByCompanyCdMpaNo( Integer companyCd, Integer mpaNo, String mpsName );

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mpsNo")
	public int insert(MailProStatDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailProStatDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailProStatDto dto);
	
	/**
	 * 状況名による状況番号の取得
	 * @param companyCd
	 * @param mpaNo
	 * @param mpsName
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"mps_no " +
			"FROM " +
				"mail_pro_stat " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mps_name = /*mpsName*/ "
			)
	@Arguments( { "companyCd", "mpaNo", "mpsName" })
	public Integer selectByMpsName( Integer companyCd, Integer mpaNo, String mpsName );

}
