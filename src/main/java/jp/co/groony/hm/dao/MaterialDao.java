/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MaterialDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=MaterialDto.class)
public interface MaterialDao {

	/**
	 * @return
	 */
	public MaterialDto[] selectAll();

	/**
	 * @param companyCd
	 * @param matMaterialCd
	 * @return
	 */
	@Arguments( { "company_cd", "mat_material_cd" })
	public MaterialDto selectById(Integer companyCd, Integer matMaterialCd);

	/**
	 * 会社コードで取得
	 * @return
	 */
	@Sql("SELECT * FROM material WHERE company_cd = /*companyCd*/1 ORDER BY mat_disp_order")
	@Arguments( { "companyCd" })
	public List<MaterialDto> selectByCompanyCd(Integer companyCd);
	
	/**
	 * 原材料グループコードで件数取得
	 */
	@Sql("SELECT count(1) FROM material WHERE company_cd = /*companyCd*/1 AND mat_material_group = /*matMaterialGroup*/'1'")
	@Arguments( { "companyCd", "matMaterialGroup" })
	public int selCntByMgrp(Integer companyCd, String matMaterialGroup);
	
	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("matMaterialCd")
	public int insert(MaterialDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(MaterialDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(MaterialDto dto);

}
