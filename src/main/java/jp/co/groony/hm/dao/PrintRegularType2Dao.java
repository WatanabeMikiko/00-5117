/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PrintRegularType2Dto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=PrintRegularType2Dto.class)
public interface PrintRegularType2Dao {

	/**
	 * @return
	 */
	public List<PrintRegularType2Dto> selectAll();

	/**
	 * @param prt1No
	 * @param prt2No
	 * @return
	 */
	@Arguments( { "prt1_no", "prt2_no" })
	public PrintRegularType2Dto selectById(String prt1No, String prt2No);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(PrintRegularType2Dto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(PrintRegularType2Dto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(PrintRegularType2Dto dto);

	/**
	 * 用紙番号1で取得。
	 * @return
	 */
	@Query(
			"PRT1_NO = /*prt1No*/ ORDER BY TO_NUMBER(PRT2_NO, '9999999999') "
		)
	@Arguments( { "prt1No" })
	public List<PrintRegularType2Dto> selectByPrt1No(String prt1No);
	
	
	/**
	 * コードシーケンスを取得する
	 * @param hanyouCd
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('print_regular_type2_no_seq') AS seq")
	public Integer getNextvalNoSeq();
	
}
