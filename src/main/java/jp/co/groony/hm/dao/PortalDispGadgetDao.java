/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.PortalDispGadgetDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * マイポータル表示ガジェットTBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=PortalDispGadgetDto.class)
public interface PortalDispGadgetDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/	
	/**
	 * 全件検索
	 * @return
	 */
	public List<PortalDispGadgetDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param haUserId
	 * @param gadgetCd
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id", "gadget_cd" })
	public PortalDispGadgetDto selectById(Integer companyCd, String haUserId, String gadgetCd);
	
	/**
	 * 表示列番号を条件に検索
	 * @param companyCd
	 * @param haUserId
	 * @param pdgDispColumn
	 * @return
	 */
	@Sql(
			"SELECT " +
				"pdg.*, " +
				"gad.gadget_name as gadgetName, " +
				"gad.gadget_src as gadgetSrc, " +
				"gad.gadget_link_path as gadgetLinkPath," +
				"gad.gadget_width as gadgetWidth, " +
				"gad.gadget_height as gadgetHeight " +
			"FROM " +
				"portal_disp_gadget pdg " +
				"JOIN gadget gad ON pdg.gadget_cd = gad.gadget_cd " +
			"WHERE " +
				"pdg.company_cd = /*companyCd*/ " +
				"and " +
				"pdg.ha_user_id = /*haUserId*/ " +
				"and " +
				"pdg.pdg_disp_column = /*pdgDispColumn*/ " +
			"ORDER BY " +
				"pdg_disp_column, " +
				"pdg_disp_order "
			)
	@Arguments( { "companyCd", "haUserId", "pdgDispColumn" })
	public List<PortalDispGadgetDto> selectByDispColumn( Integer companyCd, String haUserId, Integer pdgDispColumn );

	
/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(PortalDispGadgetDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(PortalDispGadgetDto dto);
	
	/**
	 * 表示位置更新
	 * @param pdgDispColumn
	 * @param pdgDispOrder
	 * @param timestamp
	 * @param companyCd
	 * @param haUserId
	 * @param gadgetCd
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"portal_disp_gadget " +
			"SET " +
				"pdg_disp_column = /*pdgDispColumn*/, " +
				"pdg_disp_order = /*pdgDispOrder*/, " +
				"upd_user = /*haUserId*/, " +
				"upd_date = /*timestamp*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"gadget_cd = /*gadgetCd*/ "
			)
	@Arguments( { "pdgDispColumn", "pdgDispOrder", "timestamp","companyCd", "haUserId", "gadgetCd" })
	public int updateDispInfo( 
			Integer pdgDispColumn, Integer pdgDispOrder, Timestamp timestamp, Integer companyCd, String haUserId, String gadgetCd );
	
	/**
	 * 表示順序更新
	 * （ガジェットを追加した際、1列目の1行目に表示する為、
	 * 　既存の1列目のガジェットの並び順を一つずつ後ろに更新する。）
	 * @param pdgDispColumn
	 * @param pdgDispOrder
	 * @param timestamp
	 * @param companyCd
	 * @param haUserId
	 * @param gadgetCd
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"portal_disp_gadget " +
			"SET " +
				"pdg_disp_order = pdg_disp_order + 1, " +
				"upd_user = /*haUserId*/, " +
				"upd_date = /*timestamp*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"pdg_disp_column = /*pdgDispColumn*/ "
			)
	@Arguments( { "pdgDispColumn", "timestamp","companyCd", "haUserId" })
	public int updateDispOrder( 
			Integer pdgDispColumn, Timestamp timestamp, Integer companyCd, String haUserId );

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(PortalDispGadgetDto dto);
	
	/**
	 * ガジェットコードによる削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"portal_disp_gadget pdg " +
			"WHERE " +
				"pdg.company_cd = /*companyCd*/ " +
				"AND " +
				"pdg.ha_user_id = /*haUserId*/ " +
				"AND " +
				"pdg.gadget_cd = /*gadgetCd*/ "
			)
	@Arguments( { "companyCd", "haUserId", "gadgetCd" })
	public int deleteByGadgetCd( Integer companyCd, String haUserId, String gadgetCd );

}
