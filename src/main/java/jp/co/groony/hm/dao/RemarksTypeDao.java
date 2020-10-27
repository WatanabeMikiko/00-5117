/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RemarksTypeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.hanzawa
 *
 */
@S2Dao(bean=RemarksTypeDto.class)
public interface RemarksTypeDao {

	/**
	 * @return
	 */
	public RemarksTypeDto[] selectAll();

	/**
	 * @param companyCd
	 * @param remarksTypeCd
	 * @return
	 */
	@Arguments({ "company_cd", "remarks_type_cd" })
	public RemarksTypeDto selectById(Integer companyCd, String remarksTypeCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select * from remarks_type where company_cd = /*companyCd*/ order by disp_order"
			)
	@Arguments({ "companyCd" })
	public List<RemarksTypeDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param remarksTypeDto
	 * @return
	 */
	public int insert(RemarksTypeDto remarksTypeDto);

	/**
	 * @param remarksTypeDto
	 * @return
	 */
	public int update(RemarksTypeDto remarksTypeDto);

	/**
	 * @param remarksTypeDto
	 * @return
	 */
	public int delete(RemarksTypeDto remarksTypeDto);

	/**
	 * シーケンスネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('remarks_type_remarks_type_cd_seq') AS SEQ")
	public String getNextvalRemarksTypeCdSeq();

}
