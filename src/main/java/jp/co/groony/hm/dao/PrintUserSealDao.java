/**
 * @author shimajiri;2011/02/07
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.PrintUserSealDto;

/**
 * @author shimajiri
 *
 */
@S2Dao(bean=PrintUserSealDto.class)
public interface PrintUserSealDao {

	/**
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public PrintUserSealDto[] selectAll();

	/**
	 * @author shimajiri;2011/02/07
	 * @param pusNo
	 * @param companyCd
	 * @return
	 */
	@Arguments({ "pus_no", "company_cd" })
	public PrintUserSealDto selectById(Integer pusNo, int companyCd);

	/**
	 * シーケンスを取得する
	 * @param hanyouCd
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('print_user_seal_pus_no_seq') AS seq ")
	public Integer getNextvalPusNoSeq();

	/**
	 *
	 * @author shimajiri;2011/02/08
	 * @param companyCd
	 * @return
	 */
	@Sql("SELECT * FROM print_user_seal WHERE company_cd = /*companyCd*/ ")
	@Arguments({"companyCd"})
	public List<PrintUserSealDto> selectByCompany(Integer companyCd);

	/**
	 * 同じ名前があるか？
	 * @param companyCd
	 * @param pusName
	 * @return
	 */
	@Sql(	"SELECT " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"print_user_seal " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND pus_name = /*pusName*/ " +
				") ")
	@Arguments({"companyCd", "pusName"})
	public boolean isExistsName(Integer companyCd, String pusName);

	/**
	 * @author shimajiri;2011/02/07
	 * @param printUserSealDto
	 * @return
	 */
	public int insert(PrintUserSealDto printUserSealDto);

	/**
	 * @author shimajiri;2011/02/07
	 * @param printUserSealDto
	 * @return
	 */
	public int update(PrintUserSealDto printUserSealDto);

	/**
	 * @author shimajiri;2011/02/07
	 * @param printUserSealDto
	 * @return
	 */
	public int delete(PrintUserSealDto printUserSealDto);

}
