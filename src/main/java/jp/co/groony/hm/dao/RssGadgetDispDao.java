/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RssGadgetDispDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ガジェット上で表示するRSS TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=RssGadgetDispDto.class)
public interface RssGadgetDispDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<RssGadgetDispDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param haUserId
	 * @param rgdCd
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id", "rgd_cd" })
	public RssGadgetDispDto selectById(Integer companyCd, String haUserId, Integer rgdCd);
	
	/**
	 * 販促ユーザIDで取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"rss_gadget_disp rgd " +
			"WHERE " +
				"rgd.company_cd = /*companyCd*/ " +
				"AND " +
				"rgd.ha_user_id = /*haUserId*/ " +
			"ORDER BY " +
				"rgd.rgd_cd asc "
			)
	@Arguments( { "companyCd", "haUserId" })
	public List<RssGadgetDispDto> selectByHaUserId( Integer companyCd, String haUserId );

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(RssGadgetDispDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(RssGadgetDispDto dto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(RssGadgetDispDto dto);
	
	/**
	 * ユーザIDを条件に削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"rss_gadget_disp rgd " +
			"WHERE " +
				"rgd.company_cd = /*companyCd*/ " +
				"AND " +
				"rgd.ha_user_id = /*haUserId*/ "
			)
	@Arguments( { "companyCd", "haUserId" })
	public int deleteByHaUserId( final Integer companyCd, final String haUserId );

}
