package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KoAtoneceTmpIndividualDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=KoAtoneceTmpIndividualDto.class)
public interface KoAtoneceTmpIndividualDao {

	public KoAtoneceTmpIndividualDto[] selectAll();

	@Arguments({ "kokyaku_cd", "session_id" })
	public KoAtoneceTmpIndividualDto selectById(int kokyakuCd, String sessionId);

	/**
	 * sessionIdによる取得
	 * @param sessionId
	 * @return
	 */
	@Sql("SELECT * FROM ko_atonece_tmp_individual WHERE session_id = /*sessionId*/")
	@Arguments({ "sessionId"})
	public List<KoAtoneceTmpIndividualDto> selectBySessionId(String sessionId);

	public static final String koSelectInsert_Column = "INSERT INTO ko_atonece_tmp_individual (" +
															"kokyaku_cd" +
															", reg_user" +
															", reg_date" +
															", upd_user" +
															", upd_date" +
															", session_id)";

	/**
	 * 顧客一括設定の顧客リストから処理対象テーブルのレコード生成
	 * @param skey
	 * @param sortType
	 * @param kokyakuCdList
	 * @param sessionId
	 * @param userId
	 * @return
	 */
	@Sql(koSelectInsert_Column +
			" SELECT " +
				" ko.kokyaku_cd " +
				",/*userId*/ " +
				",current_timestamp " +
				",/*userId*/ " +
				",current_timestamp " +
				",/*sessionId*/ " +

			KokyakuDao.SEL_PAGE_BY_SCH_KEY_FROM_WHERE +

			KokyakuDao.SEL_PAGE_BY_SCH_KEY_ORDER_BY
	)
	@Arguments( { "skey", "sortType", "kokyakuCdList", "sessionId", "userId" })
	public int insertKokyakuList(KokyakuSKey skey, String sortType, List<Integer> kokyakuCdList, String sessionId, String userId);


	public int insert(KoAtoneceTmpIndividualDto koAtoneceTmpIndividualDto);

	public int update(KoAtoneceTmpIndividualDto koAtoneceTmpIndividualDto);

	public int delete(KoAtoneceTmpIndividualDto koAtoneceTmpIndividualDto);


	/**
	 * sessionIdで削除
	 * @param sessionId
	 * @return
	 */
	@Sql("DELETE FROM ko_atonece_tmp_individual WHERE session_id = /*sessionId*/")
	@Arguments({ "sessionId" })
	public int deleteBySessionId(String sessionId);

	/**
	 * 5時間前のレコードを削除
	 * @return
	 */
	@Sql("delete from ko_atonece_tmp_individual where to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-5 hours', 'yyyymmddhh24miss')")
	public int delete5Hour();

	/**
	 * 検索結果にないレコードを削除
	 * @param sessionId
	 * @param skey
	 * @param kokyakuCdList
	 * @return
	 */
	@Sql("DELETE FROM ko_atonece_tmp_individual kati " +
		"WHERE kati.session_id = /*sessionId*/ " +
		"AND NOT EXISTS(" +
			"SELECT 1 " +

			KokyakuDao.SEL_PAGE_BY_SCH_KEY_FROM_WHERE +

		 	"AND ko.kokyaku_cd = kati.kokyaku_cd ); ")
	@Arguments({ "sessionId", "skey", "kokyakuCdList" })
	public int deleteUnmatchKokyakuCd(String sessionId, KokyakuSKey skey, List<Integer> kokyakuCdList);
}
