package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.KokyakuLmappPushResultsDto;

/**
 * 顧客LiveMembersアプリプッシュ通知処理結果DAO
 * @author shirokawa
 */
@S2Dao(bean=KokyakuLmappPushResultsDto.class)
public interface KokyakuLmappPushResultsDao {

	/**
	 * @return
	 */
	public KokyakuLmappPushResultsDto[] selectAll();

	/**
	 * @param kokyakuLmappPushResultsNo
	 * @return
	 */
	@Arguments("kokyaku_lmapp_push_results_no")
	public KokyakuLmappPushResultsDto selectById(Long kokyakuLmappPushResultsNo);

	/**
	 * @param kokyakuLmappPushResultsDto
	 * @return
	 */
	@NoPersistentProperty("kokyakuLmappPushResultsNo")
	public int insert(KokyakuLmappPushResultsDto kokyakuLmappPushResultsDto);

	/**
	 * @param kokyakuLmappPushResultsDto
	 * @return
	 */
	public int update(KokyakuLmappPushResultsDto kokyakuLmappPushResultsDto);

	/**
	 * @param kokyakuLmappPushResultsDto
	 * @return
	 */
	public int delete(KokyakuLmappPushResultsDto kokyakuLmappPushResultsDto);

	/**
	 * 90日前のレコードを削除
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"kokyaku_lmapp_push_results " +
			"WHERE " +
				"push_date < current_timestamp + '-90 days'")
	public int delete90Day();

}
