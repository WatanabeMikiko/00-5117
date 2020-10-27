/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GadgetDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ガジェットマスタTBL　DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=GadgetDto.class)
public interface GadgetDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<GadgetDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param gadgetCd
	 * @return
	 */
	@Arguments("gadget_cd")
	public GadgetDto selectById(String gadgetCd);
	
	/**
	 * ユーザごとの表示ガジェット情報を取得
	 * (追加済みのガジェット情報も取得する場合)
	 * @param companyCd
	 * @param haUserId
	 * @param notInGadgetList
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gad.*, " +
				"case " +
					"when 0 < ( select count(1) from portal_disp_gadget pdg where gad.gadget_cd = pdg.gadget_cd and pdg.company_cd = /*companyCd*/ and pdg.ha_user_id = /*haUserId*/ ) " +
					"then true " +
					"else false " +
					"end as add_flg " +
			"FROM " +
				"gadget gad " +
			"WHERE " +
				"gad.gadget_cd not in /*notInGadgetList*/('1') " +
			"ORDER BY " +
				"service_cd, gadget_cd "
			)
	@Arguments( { "companyCd", "haUserId", "notInGadgetList" })
	public List<GadgetDto> selectByHaUserId( Integer companyCd, String haUserId, List<String> notInGadgetList );
//	/**
//	 * ユーザごとの表示ガジェット情報を取得
//	 * (追加済みのガジェット情報については取得しない場合)
//	 * @param companyCd
//	 * @param haUserId
//	 * @param notInGadgetList
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"gad.* " +
//			"FROM " +
//				"gadget gad " +
//			"WHERE " +
//				"0 = ( select count(1) from portal_disp_gadget pdg where gad.gadget_cd = pdg.gadget_cd and pdg.company_cd = /*companyCd*/ and pdg.ha_user_id = /*haUserId*/ ) " +
//				"AND " +
//				"gad.gadget_cd not in /*notInGadgetList*/('1') "
//			)
//	@Arguments( { "companyCd", "haUserId", "notInGadgetList" })
//	public List<GadgetDto> selectByHaUserId( Integer companyCd, String haUserId, List<String> notInGadgetList );

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(GadgetDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(GadgetDto dto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(GadgetDto dto);

}
