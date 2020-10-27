/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DmSenderDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * DM差出人テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=DmSenderDto.class)
public interface DmSenderDao {

	/**
	 * 全件検索
	 * @return
	 */
	public DmSenderDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param dmsNo
	 * @return
	 */
	@Sql(
			"SELECT" +
			"*, " +
			"GET_ITEM_NAME('" + HmConst.HCD_AREA_CD + "', DMS_ADD_CD) AS DMS_ADD_NAME, " +
			"DMS_POST_NO1 AS DMS_POST_NO, " +
			"DMS_TEL1 AS DMS_TEL " +
			" FROM " +
				"DM_SENDER " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ " +
				"AND DMS_NO = /*dmsNo*/ " 
			)
	@Arguments( { "companyCd", "dmsNo" })
	public DmSenderDto selectById(int companyCd, Integer dmsNo);
	
	/**
	 * 会社コードによる削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"dm_sender " +
			"WHERE " +
				"company_cd = /*companyCd*/ " 
			)
	@Arguments( {"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * 登録
	 * @param sender
	 * @return
	 */
	@NoPersistentProperty("dmsNo")
	public int insert(DmSenderDto sender);

	/**
	 * 更新
	 * @param sender
	 * @return
	 */
	public int update(DmSenderDto sender);

	/**
	 * 削除
	 * @param sender
	 * @return
	 */
	public int delete(DmSenderDto sender);

	/**
	 * 会社コードで取得。
	 * @return
	 */
	@Query(
			"COMPANY_CD = /*companyCd*/ ORDER BY DMS_NO "
		)
	@Arguments( { "companyCd" })
	public List<DmSenderDto> selectByCompanyCd(Integer companyCd);
	
	/**
	 * 検索条件によりヒット件数を取得
	 * 
	 * @param companyCd
	 * @param schDmsName
	 * @param schDmsBusyo
	 * @param schDmsBuka
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "schDmsCoName", "schDmsName", "schDmsBusyo", "schDmsBuka" })
	public int selSearchCnt(Integer companyCd, String schDmsCoName, String schDmsName, String schDmsBusyo, String schDmsBuka);
	
	
	/**
	 * 一覧条件によるページデータ検索
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "schDmsCoName", "schDmsName", "schDmsBusyo", "schDmsBuka", "sortType", "dispCntFrom", "dispCnt" })
	public List<DmSenderDto> selPageBySchKey(
				Integer companyCd, String schDmsCoName, String schDmsName, String schDmsBusyo, String schDmsBuka,
				String sortType, int dispCntFrom, int dispCnt);
	
}
