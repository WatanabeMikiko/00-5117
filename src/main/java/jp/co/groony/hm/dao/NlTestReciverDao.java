package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.NlTestReciverDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;

@S2Dao(bean=NlTestReciverDto.class)
public interface NlTestReciverDao {

	public NlTestReciverDto[] selectAll();

	/**
	 * 
	 * @param companyCd
	 * @param nltrMailAddress
	 * @return
	 */
	@Arguments( { "company_cd", "nltr_mail_address" })
	public NlTestReciverDto selectById(int companyCd, String nltrMailAddress);

	/**
	 * 会社コードで検索
	 * @param companyCd
	 * @return
	 */
	@Query( "company_cd = /*companyCd*/ ORDER BY REG_DATE" )
	@Arguments( { "companyCd" })
	public List<NlTestReciverDto> selectByCompanyCd(Integer companyCd);	
	
	public int insert(NlTestReciverDto dto);

	public int update(NlTestReciverDto dto);

	public int delete(NlTestReciverDto dto);

}
