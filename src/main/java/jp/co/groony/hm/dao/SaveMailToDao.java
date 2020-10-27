/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SaveMailToDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 未送信メール宛先(TO)テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=SaveMailToDto.class)
public interface SaveMailToDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<SaveMailToDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @param ssmNo
	 * @param smtNo
	 * @return
	 */
	@Arguments( { "company_cd", "mpa_no", "ssm_no", "smt_no" })
	public SaveMailToDto selectById(Integer companyCd, Integer mpaNo,
			Integer ssmNo, Integer smtNo);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(SaveMailToDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(SaveMailToDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(SaveMailToDto dto);
	
	/**
	 * 会社・アプリ・未送信番号単位のMAXの未送信メール番号を取得
	 * @param companyCd
	 * @param mpaNo
	 * @param ssmNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"max(smt_no) " +
			"FROM " +
				"save_mail_to " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"ssm_no = /*ssmNo*/ "
			)
	@Arguments( { "companyCd", "mpaNo", "ssmNo" })
	public int selectMaxNo( Integer companyCd, Integer mpaNo, Integer ssmNo );
}
