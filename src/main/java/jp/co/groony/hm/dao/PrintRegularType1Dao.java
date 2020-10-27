/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PrintRegularType1Dto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=PrintRegularType1Dto.class)
public interface PrintRegularType1Dao {

	/**
	 * @return
	 */
	public List<PrintRegularType1Dto> selectAll();

	/**
	 * @param prt1No
	 * @return
	 */
	@Arguments("prt1_no")
	public PrintRegularType1Dto selectById(String prt1No);

	/**
	 * @param type1
	 * @return
	 */
	public int insert(PrintRegularType1Dto type1);

	/**
	 * @param type1
	 * @return
	 */
	public int update(PrintRegularType1Dto type1);

	/**
	 * @param type1
	 * @return
	 */
	public int delete(PrintRegularType1Dto type1);

}
