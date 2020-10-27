/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MaterialExpDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 原材料TBL　拡張DAO
 * @author T.Anzawa
 *
 */
@S2Dao(bean=MaterialExpDto.class)
public interface MaterialExpDao {

	/**
	 * 原材料リストの取得（原材料グループ、商品ID指定）
	 * @param 
	 * 	Integer companyCd 		: 会社コード（必須）
	 *  String materialGroup	: 原材料グループ（必須）
	 *  String goodsId			: 商品ID（必須）
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "materialGroup", "goodsId" })
	public List<MaterialExpDto> selectMaterialListForGoods(Integer companyCd, String materialGroup, String goodsId);
	
	/**
	 * 原材料リストの取得（原材料グループ指定）
	 * @param 
	 * 	Integer companyCd 		: 会社コード（必須）
	 *  String materialGroup	: 原材料グループ（必須）
	 * @return
	 */
	@Sql("SELECT * FROM material WHERE company_cd=/*companyCd*/1 AND mat_material_group=/*matMaterialGroup*/'10' ORDER BY mat_disp_order")
	@Arguments( { "companyCd", "matMaterialGroup" })
	public List<MaterialExpDto> selectMaterialList(Integer companyCd, String matMaterialGroup);
	
	
}
