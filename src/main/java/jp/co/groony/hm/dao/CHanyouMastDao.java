/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CHanyouMastDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=CHanyouMastDto.class)
public interface CHanyouMastDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<CHanyouMastDto> selectAll();

	/**
	 * PKEY検索
	 * @return
	 */
	@Sql(
		"SELECT * \n" + 
		"FROM c_hanyou_mast \n" + 
		"WHERE company_cd = /*companyCd*/ \n" + 
		"AND hanyou_cd = /*hanyouCd*/ \n" + 
		"AND item_cd = /*itemCd*/ \n"
	)
	@Arguments( { "companyCd", "hanyouCd", "itemCd" })
	public CHanyouMastDto selectById(Integer companyCd, String hanyouCd, String itemCd);

	/**
	 * 汎用コード検索
	 * @return
	 */
	@Query("ORDER BY cast( dsp_order as int ) ")
	@Arguments( { "company_cd", "hanyou_cd" })
	public List<CHanyouMastDto> selectByHanyouCd(Integer companyCd, String hanyouCd);

	/**
	 * 汎用コード最大値検索
	 * @author shimajiri;2010/07/08
	 * @param companyCd
	 * @param hanyouCd
	 * @return
	 */
	@Sql(
			"SELECT max(dsp_order) " +
			"FROM c_hanyou_mast " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND hanyou_cd = /*hanyouCd*/ "
	)
	@Arguments( { "companyCd", "hanyouCd" })
	public Integer selectMaxDispOrder(Integer companyCd, String hanyouCd);

	/**
	 * 店舗で表示指定されている来店動機のみ取得する
	 */
	@Sql(" SELECT " +
			"  * " +
			" FROM " +
			"  c_hanyou_mast chm " +
			" INNER JOIN office_raiten_doki ord ON " +
			"  chm.company_cd = ord.company_cd " +
			" AND chm.hanyou_cd = ord.hanyou_cd " +
			" AND chm.item_cd = ord.item_cd " +
			" AND ord.dsp_flag = true " +
			" AND ord.office_cd = /*office_cd*/ " +
			" WHERE  " +
			"  chm.company_cd = /*company_cd*/ " +
			" AND chm.hanyou_cd = /*hanyou_cd*/" +
			" ORDER BY " +
			"  ord.dsp_order ASC ")
	@Arguments( { "company_cd", "office_cd", "hanyou_cd" })
	public List<CHanyouMastDto> selectRaitenDokiListByOfficeCd(Integer companyCd, Integer officeCd, String hanyouCd);

/*----------------------------------------------*/
/* select(item_cd採番)							*/
/*----------------------------------------------*/
	/**
	 * 行動区分アイテムコードシーケンスを取得する
	 * @param hanyouCd
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('c_hanyou_mast_action_kbn_item_cd_seq') AS seq ")
	public Integer getNextvalActionKbnItemCdSeq();

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * @param dto
	 * @return
	 */
	public int insert(CHanyouMastDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * @param dto
	 * @return
	 */
	public int update(CHanyouMastDto dto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * @param dto
	 * @return
	 */
	public int delete(CHanyouMastDto dto);

}
