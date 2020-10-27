/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MgIndividualDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author T.Anzawa
 *
 */
@S2Dao(bean=MgIndividualDto.class)
public interface MgIndividualDao {

	/**
	 * @return
	 */
	public List<MgIndividualDto> selectAll();

	/**
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(MgIndividualDto dto);

	/**
	 * バッチインサート
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insertBatch(List<MgIndividualDto> mgIndividualDtoList);

	/**
	 * @param dto
	 * @return
	 */
	public int update(MgIndividualDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(MgIndividualDto dto);

	/**
	 * メルマガ番号で削除
	 * @param mgNo
	 * @return
	 */
	@Sql("DELETE FROM mg_individual WHERE company_cd = /*companyCd*/ and mg_no = /*mgNo*/")
	@Arguments( { "companyCd", "mgNo"})
	public int deleteByMgNo(Integer companyCd, Integer mgNo);

	/**
	 * @param companyCd
	 * @param mgNo
	 * @param kokyakuCd
	 * @return
	 */
	@Sql("SELECT * FROM mg_individual WHERE company_cd=/*companyCd*/ and mg_no =/*mgNo*/ and kokyaku_cd=/*kokyakuCd*/")
	@Arguments( { "companyCd", "mgNo", "kokyakuCd" })
	public MgIndividualDto selectById(Integer companyCd, Integer mgNo, Integer kokyakuCd);

	/**
	 * 排他制御しません。
	 * @param dto
	 * @return
	 */
	@Sql("DELETE FROM mg_individual WHERE company_cd = /*companyCd*/ and mg_no = /*mgNo*/ AND kokyaku_cd = /*kokyakuCd*/")
	@Arguments( { "companyCd", "mgNo", "kokyakuCd" })
	public int deleteById(Integer companyCd, Integer mgNo, Integer kokyakuCd);

	/**
	 * テンポラリ配信リストから配信リストへ登録
	 * @param mgNo
	 * @param companyCd
	 * @param userId
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"insert into mg_individual (mg_no, kokyaku_cd, company_cd, reg_user, reg_date, upd_user, upd_date) " +
            "select /*mgNo*/, kokyaku_cd, /*companyCd*/, /*userId*/, current_timestamp, /*userId*/, current_timestamp " +
            "from mg_tmp_individual where session_id = /*sessionId*/ "
			)
	@Arguments( { "mgNo", "companyCd", "userId", "sessionId"})
	public void insertMgIndividualByTmp(int mgNo, int  companyCd, String userId, String sessionId);

	@Sql("INSERT INTO mg_individual(" +
			" mg_no" +
			",kokyaku_cd" +
			",company_cd" +
			",reg_user" +
			",reg_date" +
			",upd_user" +
			",upd_date)" +
			" SELECT " +
			" /*mgNo*/" +
			",kati.kokyaku_cd" +
			",/*companyCd*/" +
			",/*userId*/" +
			",current_timestamp" +
			",/*userId*/" +
			",current_timestamp" +
			" FROM ko_atonece_tmp_individual kati" +
			" LEFT JOIN kokyaku ko" +
			" ON kati.kokyaku_cd = ko.kokyaku_cd" +
			" WHERE ko.kya_mail_address is not null" +
			" AND NOT EXISTS(SELECT * FROM mg_individual WHERE mg_no = /*mgNo*/ AND kokyaku_cd = kati.kokyaku_cd)" +
			" AND kati.session_id = /*sessionId*/")
	@Arguments( { "sessionId", "companyCd", "mgNo" ,"userId" } )
	public int insertAtonece(String sessionId, Integer companyCd, Integer mgNo, String userId);

	/**
	 * 一括設定の削除
	 * @param sessionId
	 * @param companyCd
	 * @return
	 */
	@Sql("DELETE FROM mg_individual mgi" +
			" WHERE EXISTS(" +
				" SELECT * FROM ko_atonece_tmp_individual " +
				" WHERE mgi.kokyaku_cd = ko_atonece_tmp_individual.kokyaku_cd" +
				" AND ko_atonece_tmp_individual.session_id = /*sessionId*/)" +
				" AND mgi.company_cd = /*companyCd*/"
	)
	@Arguments( { "sessionId", "companyCd" })
	public int deleteByAtonece(String sessionId, Integer companyCd);

}
