/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MemberRankDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 会員ランクマスタ
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=MemberRankDto.class)
public interface MemberRankDao {


	/**
	 * @param companyCd
	 * @param memberRankCd
	 * @return
	 */
	@Sql(
		"select * from member_rank where company_cd = /*companyCd*/ and member_rank_cd = /*memberRankCd*/"
			)
	@Arguments({ "companyCd", "memberRankCd" })
	public MemberRankDto selectByKey(Integer companyCd, Integer memberRankCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select * from member_rank where company_cd = /*companyCd*/ order by member_rank_number desc"
			)
	@Arguments({ "companyCd" })
	public List<MemberRankDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param memberRankDto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("memberRankCd")
	public int insert(MemberRankDto memberRankDto);

	/**
	 * @param memberRankDto
	 * @return
	 */
	public int update(MemberRankDto memberRankDto);

	/**
	 * @param memberRankDto
	 * @return
	 */
	public int delete(MemberRankDto memberRankDto);

}
