package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.AfterFollowMailTestReciverDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;

@S2Dao(bean=AfterFollowMailTestReciverDto.class)
public interface AfterFollowMailTestReciverDao {

	/**
	 * アフターフォローメールテスト送信先DAO
	 * @author kakuta
	 * 
	 * @return
	 */
	public AfterFollowMailTestReciverDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param afmtrMailAddress
	 * @return
	 */
	@Arguments({ "company_cd", "afmtr_mail_address" })
	public AfterFollowMailTestReciverDto selectById(Integer companyCd,
			String afmtrMailAddress);

	/**
	 * 会社コードで検索
	 * @param companyCd
	 * @return
	 */
	@Query( "company_cd = /*companyCd*/ ORDER BY REG_DATE" )
	@Arguments( { "companyCd" })
	public List<AfterFollowMailTestReciverDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailTestReciverDto
	 * @return
	 */
	public int insert(
			AfterFollowMailTestReciverDto afterFollowMailTestReciverDto);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailTestReciverDto
	 * @return
	 */
	public int update(
			AfterFollowMailTestReciverDto afterFollowMailTestReciverDto);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailTestReciverDto
	 * @return
	 */
	public int delete(
			AfterFollowMailTestReciverDto afterFollowMailTestReciverDto);

}
