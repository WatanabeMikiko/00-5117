package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.TabletTermDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * タブレット端末Dao
 * @author y.tamura
 *
 */
@S2Dao(bean = TabletTermDto.class)
public interface TabletTermDao {

	/**
	 * 全件取得
	 * @return
	 */
	public TabletTermDto[] selectAll();

	/**
	 * ユニークキー検索
	 *
	 * @param tabTermId
	 * @return
	 */
	@Arguments({ "tab_term_id" })
	public TabletTermDto selectByUniqueId(Long tabTermId);

	/**
	 * 最終同期日取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
					"MAX(sync_date) " +
					"FROM " +
					"tablet_term " +
					"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ "
			)
	@Arguments({ "companyCd", "officeCd" })
	public Timestamp selectPosSyncDate(Integer companyCd, Integer officeCd);

	/**
	 * 店舗グループの最終同期日取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
					"MIN(pt.sync_date) " +
					"FROM ( " +
					"SELECT " +
					"office_cd,COALESCE(MAX(sync_date),to_timestamp('1','yyyy')) AS sync_date " +
					"FROM " +
					"tablet_term " +
					"WHERE " +
					"tablet_term.company_cd = /*companyCd*/ " +
					"GROUP BY " +
					"office_cd " +
					") pt " +
					"WHERE " +
					"EXISTS( " +
					"SELECT " +
					"* " +
					"FROM " +
					"tenpo_group_mapping tgm " +
					"WHERE " +
					"tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND pt.office_cd = tgm.office_cd " +
					") "
			)
	@Arguments({ "companyCd", "tenpoGroupNo" })
	public Timestamp selectPosSyncDateTenpoGroup(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 登録
	 * @param TabletTermDto
	 * @return
	 */
	@NoPersistentProperty("tabTermId")
	public int insert(TabletTermDto tabletTermDto);

	/**
	 * 更新
	 * @param TabletTermDto
	 * @return
	 */
	public int update(TabletTermDto tabletTermDto);

	/**
	 * 更新（まとめて）
	 * @param TabletTermDto
	 * @return
	 */
	public int updateList(List<TabletTermDto> tabletTermDtoList);

	/**
	 * 端末ID更新
	 * @author shimajiri;2010/12/13
	 * @param companyCd
	 * @param officeCd
	 * @param oldTermId
	 * @param newTermId
	 * @param update
	 * @return
	 */
	@Sql(
			"UPDATE tablet_term " +
					"SET " +
					"upd_date = /*update*/ ," +
					"model_name = /*modelName*/ ," +
					"upd_user = /*haUserId*/ ," +
					"term_name = /*termName*/ ," +
					"sync_flag = /*syncFlg*/ " +
					"WHERE tab_term_id = /*tabTermId*/ "
			)
	@Arguments({ "tabTermId", "modelName", "haUserId", "termName", "update", "syncFlg" })
	public int updateTermId(String tabTermId, String modelName, String haUserId, String termName, Timestamp update, boolean syncFlg);

	/**
	 * 削除
	 * @param TabletTermDto
	 * @return
	 */
	public int delete(TabletTermDto tabletTermDto);

	/**
	 * 会社の端末台数
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT count(1) FROM tablet_term tt " +
					"WHERE company_cd = /*companyCd*/ "
			)
	@Arguments({ "companyCd" })
	public Integer selectByCompanyCd(Integer companyCd);

	/**
	 * 店舗グループの端末台数
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT count(1) FROM tablet_term tt " +
					"LEFT OUTER JOIN tenpo_group_mapping o " +
					"ON tt.office_cd = o.office_cd " +
					"AND tt.company_cd = o.company_cd " +
					"WHERE tenpo_group_no = /*tenpoGroupNo*/ "
			)
	@Arguments({ "tenpoGroupNo" })
	public Integer selectByTgNo(Integer tenpoGroupNo);

	/**
	 * 店舗ごとの端末リスト取得
	 * @author shimajiri;2010/12/07
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT *, model_name AS tabSerialIdPara FROM tablet_term " +
					"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"ORDER BY tab_term_id ASC "
			)
	@Arguments({ "companyCd", "officeCd" })
	public List<TabletTermDto> selectOfficeTermList(Integer companyCd, Integer officeCd);

	/**
	 * 端末名検索
	 * @author shimajiri;2010/12/07
	 * @return
	 */
	@Sql(
			"SELECT count(1) " +
					"FROM tablet_term " +
					"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_name = /*termName*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termName" })
	public Integer selectUnycName(Integer companyCd, Integer officeCd, String potTermName);

}
