/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.MemberRankDownHistoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 会員ランクダウン履歴
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=MemberRankDownHistoryDto.class)
public interface MemberRankDownHistoryDao {

	/**
	 * 会員ランクダウン履歴登録
	 *
	 * @param companyCd			会社コード
	 * @return
	 */
	@Sql(
		"insert into member_rank_down_history( " +
        "mrdh_down_timestamp, company_cd, kokyaku_cd, mrdh_before_member_rank_cd, " +
        "mrdh_before_member_rank_name, mrdh_before_member_rank_number, " +
        "mrdh_before_rank_limit_start_date, mrdh_before_rank_limit_end_date, " +
        "mrdh_after_member_rank_cd, mrdh_after_member_rank_name, mrdh_after_member_rank_number, " +
        "mrdh_after_rank_limit_start_date, mrdh_after_rank_limit_end_date, " +
        "reg_user, reg_date, upd_user, upd_date) " +

		KokyakuMemberRankDao.SELECT_RANK_LIMIT_OVER_KOKYAKU
	)
	@Arguments( { "companyCd" })
	public int insertRankDownHistory(Integer companyCd);

	/**
	 * 1年前の履歴削除
	 *
	 * @return
	 */
	@Sql(
		"delete from member_rank_down_history where to_char(mrdh_down_timestamp, 'yyyymmdd') <= to_char(current_timestamp + '-1 year', 'yyyymmdd')"
	)
	public int deleteHistory();
}