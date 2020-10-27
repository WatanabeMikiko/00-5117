package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.TabletSyncManagementDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * タブレット同期管理 Dao
 */
@S2Dao(bean = TabletSyncManagementDto.class)
public interface TabletSyncManagementDao {

	/**
	 * @return
	 */
	public List<TabletSyncManagementDto> selectAll();

	/**
	 * @return
	 */
	@Sql("SELECT * FROM tablet_sync_management WHERE tab_term_id = /*termId*/ ")
	@Arguments({ "termId" })
	public TabletSyncManagementDto selectById(Long termId);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(TabletSyncManagementDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(TabletSyncManagementDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(TabletSyncManagementDto dto);

	/**
	 * 引数に設定した端末削除
	 *
	 * @return
	 */
	@Sql("DELETE FROM tablet_sync_management WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ AND tab_term_id = /*termId*/ ")
	@Arguments({ "companyCd", "officeCd", "termId" })
	public int deleteById(Integer companyCd, Integer officeCd, Long termId);

	/**
	 * 引数に設定した以外の端末件数
	 *
	 * @return
	 */
	@Sql("SELECT count(tab_term_id) FROM tablet_sync_management WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ AND tab_term_id = /*termId*/ ")
	@Arguments({ "companyCd", "officeCd", "termId" })
	public int selectByCcount(Integer companyCd, Integer officeCd, Long termId);
}
