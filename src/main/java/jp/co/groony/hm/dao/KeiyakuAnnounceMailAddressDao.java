/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KeiyakuAnnounceMailAddressDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 契約情報通知メール送信先TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=KeiyakuAnnounceMailAddressDto.class)
public interface KeiyakuAnnounceMailAddressDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<KeiyakuAnnounceMailAddressDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param kamaMailAddress
	 * @return
	 */
	@Arguments({ "company_cd", "kama_mail_address" })
	public KeiyakuAnnounceMailAddressDto selectById( Integer companyCd, String kamaMailAddress );
	
	/**
	 * 会社コードによる検索
	 * @param companyCd
	 * @param kamaMailAddress
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"keiyaku_announce_mail_address " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"reg_date asc "
			)
	@Arguments({ "companyCd" })
	public List<KeiyakuAnnounceMailAddressDto> selectByCompanyCd( Integer companyCd );

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param keiyakuAnnounceMailAddressDto
	 * @return
	 */
	public int insert( KeiyakuAnnounceMailAddressDto keiyakuAnnounceMailAddressDto );

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param keiyakuAnnounceMailAddressDto
	 * @return
	 */
	public int update( KeiyakuAnnounceMailAddressDto keiyakuAnnounceMailAddressDto );

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param keiyakuAnnounceMailAddressDto
	 * @return
	 */
	public int delete( KeiyakuAnnounceMailAddressDto keiyakuAnnounceMailAddressDto );
	
	/**
	 * 会社コードによる削除
	 * @param keiyakuAnnounceMailAddressDto
	 * @return
	 */
	@Sql(
		"DELETE FROM " +
			"keiyaku_announce_mail_address " +
		"WHERE " +
			"company_cd = /*companyCd*/ "	
	)
	@Arguments({ "companyCd" })
	public int deleteByCompanyCd( Integer companyCd );

}
