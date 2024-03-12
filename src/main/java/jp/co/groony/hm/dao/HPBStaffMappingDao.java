/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.HPBStaffMappingDto;

/**
 * HPBスタッフマッピングDAO HPBサーバーのスタッフIDとPKSのスタッフIDを対応させるために使用します。
 * 
 * @author amit
 *
 */
@S2Dao(bean = HPBStaffMappingDto.class)
public interface HPBStaffMappingDao {

	/**
	 * @return
	 */
	public List<HPBStaffMappingDto> selectAll();

	@Sql("select hpb_staff_id from hpb_staff_mapping where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ha_user_id = /*haUserId*/;")
	@Arguments({ "haUserId", "companyCd", "officeCd" })
	public String getHPBStaffId(String haUserId, Integer companyCd, Integer officeCd);

	/**
	 * @param hPBStaffMappingDto
	 * @return
	 */
	public int insert(HPBStaffMappingDto hPBStaffMappingDto);
}
