/**
 * @author shimajiri;2010/12/16
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.NewsLetterPeriodDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * ニュースレター配信期間 Dao
 * @author shimajiri
 *
 */
@S2Dao(bean=NewsLetterPeriodDto.class)
public interface NewsLetterPeriodDao {

	/**
	 * @author shimajiri;2010/12/16
	 * @return
	 */
	public NewsLetterPeriodDto[] selectAll();

	/**
	 * @author shimajiri;2010/12/16
	 * @param tenpoGroupNo
	 * @return
	 */
	@Arguments("tenpo_group_no")
	public NewsLetterPeriodDto selectById(int tenpoGroupNo);

	/**
	 * @author shimajiri;2010/12/16
	 * @param newsLetterPeriodDto
	 * @return
	 */
	public int insert(NewsLetterPeriodDto newsLetterPeriodDto);

	/**
	 * @author shimajiri;2010/12/16
	 * @param newsLetterPeriodDto
	 * @return
	 */
	public int update(NewsLetterPeriodDto newsLetterPeriodDto);

	/**
	 * @author shimajiri;2010/12/16
	 * @param newsLetterPeriodDto
	 * @return
	 */
	public int delete(NewsLetterPeriodDto newsLetterPeriodDto);

}
