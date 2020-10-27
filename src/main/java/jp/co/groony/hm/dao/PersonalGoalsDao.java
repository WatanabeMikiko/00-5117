package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PersonalGoalsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 個人目標DAO
 * @author k.sekihara
 *
 */
@S2Dao(bean=PersonalGoalsDto.class)
public interface PersonalGoalsDao {

	/**
	 * 全件検索
	 * @return
	 */
	public PersonalGoalsDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param haUserId
	 * @param goalId
	 * @return
	 */
	@Arguments({ "company_cd", "ha_user_id", "goal_id" })
	public PersonalGoalsDto selectById(Integer companyCd, String haUserId, Integer goalId);
	
	/**
	 * 夢リスト取得(シーケンスの昇順)<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param userid	ユーザーID
	 * @param dreamId	夢ID
	 * @return
	 *
	 */
	@Sql(
		"SELECT * FROM personal_goals WHERE company_cd = /*companyCd*/ AND ha_user_id = /*userId*/ /*IF dreamId != null*/AND goal_id = /*dreamId*//*END*/ " +
		"ORDER BY goal_id ASC " +
		"/*IF limit != null*/LIMIT /*limit*//*END*/ " +
		"/*IF offset != null*/OFFSET /*offset*//*END*/ " 
		)
	@Arguments({ "companyCd", "userId", "dreamId","limit","offset"})
	public List<PersonalGoalsDto> selectByCompanyCdUserId(Integer companyCd, String userId, Integer dreamId, Integer limit, Integer offset);
	
	/**
	 * 目標IDシーケンスを取得する
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('personal_goals_goal_id_seq') AS seq")
	public Integer getNextvalGoalIdSeq();

	/**
	 * 目標IDシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('personal_goals_goal_id_seq') AS SEQ")
	public Integer getCurrvalGoalIdSeq();

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(PersonalGoalsDto personalGoals);
	
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(PersonalGoalsDto personalGoals);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(PersonalGoalsDto personalGoals);

}
