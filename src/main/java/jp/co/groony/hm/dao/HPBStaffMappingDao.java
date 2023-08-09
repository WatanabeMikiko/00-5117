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
 * HPBスタッフマッピングDAO
 * HPBサーバーのスタッフIDとPKSのスタッフIDを対応させるために使用します。
 * @author amit
 *
 */
@S2Dao(bean=HPBStaffMappingDto.class)
public interface HPBStaffMappingDao {

	/**
	 * @return
	 */
	public List<HPBStaffMappingDao> selectAll();

	
	
	@Sql("select hpb_staff_id from hpb_staff_mapping where company_cd = /*companyCd*/ and ha_user_id = /*haUserId*/;"
			)
	@Arguments({ "haUserId", "companyCd"})
	public String getHPBStaffId(String haUserId,Integer companyCd);
	
	/**
	 * update the reservation id
	 * @param hpbStaffId
	 * @param haUserId
	 * @param companyCd
	 * @return
	 */
	@Sql("INSERT INTO hpb_staff_mapping "
			+ "(hpb_staff_id, ha_user_id, company_cd) "
			+ "VALUES(/*hpbStaffId*/, /*haUserId*/, /*companyCd*/);"
			)
	
	@Arguments({ "hpbStaffId", "haUserId", "companyCd"})
	public int insertHPBStaffId(String hpbStaffId, String haUserId,Integer companyCd);
	
	

}
