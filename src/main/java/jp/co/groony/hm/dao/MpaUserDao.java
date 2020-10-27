/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MpaUserDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * メールアプリ参照権限TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MpaUserDto.class)
public interface MpaUserDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<MpaUserDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @param haUserId
	 * @return
	 */
	@Arguments( { "company_cd", "mpa_no", "ha_user_id" })
	public MpaUserDto selectById(Integer companyCd, Integer mpaNo, String haUserId);
	
	/**
	 * 会社コードによる検索
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"mpa_user " +
			"WHERE " + 
				"company_cd = /*companyCd*/ "
		)
	@Arguments( { "companyCd" } )
	public List<MpaUserDto> selectByCompanyCd(Integer companyCd);
	
	/**
	 * 最大表示順序を取得
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"max(disp_order) " +
			"FROM " +
				"mpa_user " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
			"GROUP BY " +
				"company_cd, ha_user_id "
		)
	@Arguments( { "companyCd", "haUserId" } )
	public int selectMaxDispOrder( Integer companyCd, String haUserId );
	
	/**
	 * 販促ユーザのアカウントリスト取得
	 * @author shimajiri;2010/09/07
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM mpa_user " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ha_user_id = /*haUserId*/ " +
			"ORDER BY disp_order "
		)
	@Arguments( { "companyCd", "haUserId" } )
	public List<MpaUserDto> selectByCoCdAndHuId(Integer companyCd,String haUserId);
/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(MpaUserDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MpaUserDto dto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MpaUserDto dto);
	
	/**
	 * メールアプリコードによる削除
	 * @param dto
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"DELETE FROM " +
				"mpa_user " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/" 
			)
	@Arguments( {"companyCd", "mpaNo"})
	public int deleteByMpaNo(Integer companyCd, Integer mpaNo);

}
