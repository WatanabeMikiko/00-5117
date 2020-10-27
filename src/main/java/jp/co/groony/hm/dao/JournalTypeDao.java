/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.JournalTypeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.hanzawa
 *
 */
@S2Dao(bean=JournalTypeDto.class)
public interface JournalTypeDao {

	/**
	 * @return
	 */
	public JournalTypeDto[] selectAll();

	/**
	 * @param companyCd
	 * @param journalTypeCd
	 * @return
	 */
	@Arguments({ "company_cd", "journal_type_cd" })
	public JournalTypeDto selectById(Integer companyCd, String journalTypeCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select * from journal_type where company_cd = /*companyCd*/ order by disp_order"
			)
	@Arguments({ "companyCd" })
	public List<JournalTypeDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param journalTypeDto
	 * @return
	 */
	public int insert(JournalTypeDto journalTypeDto);

	/**
	 * @param journalTypeDto
	 * @return
	 */
	public int update(JournalTypeDto journalTypeDto);

	/**
	 * @param journalTypeDto
	 * @return
	 */
	public int delete(JournalTypeDto journalTypeDto);

	/**
	 * シーケンスネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('journal_type_journal_type_cd_seq') AS SEQ")
	public String getNextvalJournalTypeCdSeq();

}
