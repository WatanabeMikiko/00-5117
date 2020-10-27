/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RoleItemMappingDto;
import jp.co.groony.hm.web.layout.UserServiceExpDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 画面項目-権限マッピングTBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=RoleItemMappingDto.class)
public interface RoleItemMappingDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全権検索
	 * @return
	 */
	public List<RoleItemMappingDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param serviceCd
	 * @param funcCd
	 * @param pageId
	 * @param itemId
	 * @return
	 */
	@Arguments( { "service_cd", "func_cd", "page_id", "item_id" })
	public RoleItemMappingDto selectById(String serviceCd, String funcCd, String pageId, String itemId);
	
	/**
	 * ページIDによるメニュー画像ファイル名取得
	 * @param pageId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"srv.srv_menu_img " +
			"FROM " +
				"role_item_mapping rim " +
				"JOIN service srv on rim.service_cd = srv.service_cd " +
			"WHERE " +
				"rim.page_id = /*pageId*/ "
			)
	@Arguments( { "pageId" })
	public String selectSrvMenuImgByPageId( String pageId );
	
	/**
	 * ページIDによるメニュー画像ファイル名取得
	 * @param pageId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"srv.service_cd, " +
				"srv.srv_page_id, " +
				"us.us_disp_order, " +
				"srv.srv_menu_img " +
			"FROM " +
				"role_item_mapping rim " +
				"JOIN service srv on rim.service_cd = srv.service_cd " +
				"JOIN user_service us on rim.service_cd = us.service_cd and us.company_cd = /*companyCd*/ and us.ha_user_id = /*haUserId*/ " +
			"WHERE " +
				"rim.page_id = /*pageId*/ " +
			"OFFSET 0 LIMIT 1 "
			)
	@Arguments( { "pageId", "companyCd", "haUserId" })
	public UserServiceExpDto selectSrvMenuInfoByPageId( String pageId, Integer companyCd, String haUserId );

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(RoleItemMappingDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(RoleItemMappingDto dto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(RoleItemMappingDto dto);

}
