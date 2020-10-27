/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MpfGadgetDispDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ガジェット上で表示するメールフォルダTBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MpfGadgetDispDto.class)
public interface MpfGadgetDispDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/	
	/**
	 * 全件検索
	 * @return
	 */
	public List<MpfGadgetDispDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param haUserId
	 * @param mpaNo
	 * @param mpfNo
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id", "mpa_no", "mpf_no" })
	public MpfGadgetDispDto selectById(Integer companyCd, String haUserId, Integer mpaNo, Integer mpfNo);

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(MpfGadgetDispDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MpfGadgetDispDto dto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MpfGadgetDispDto dto);
	
	/**
	 * ユーザIDを条件に削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"mpf_gadget_disp mgd " +
			"WHERE " +
				"mgd.company_cd = /*companyCd*/ " +
				"AND " +
				"mgd.ha_user_id = /*haUserId*/ "
			)
	@Arguments( { "companyCd", "haUserId" })
	public int deleteByHaUserId( final Integer companyCd, final String haUserId );

}
