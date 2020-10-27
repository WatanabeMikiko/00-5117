package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ExtendedProfileDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
* 拡張プロフィールdao
* @author sekihara
*/
@S2Dao(bean = ExtendedProfileDto.class)
public interface ExtendedProfileDao {

	/**
	 * 全件検索
	 * @return
	 */
	public ExtendedProfileDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @return
	 */
	@Arguments({ "company_cd", "ha_user_id", "extended_id" })
	public ExtendedProfileDto selectById(Integer companyCd, String haUserId, String extendedId);

	/**
	 * 拡張プロフィール取得(表示順999を除く)<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param userid	ユーザーID
	 * @return
	 *
	 */
	@Sql(
		"SELECT EX.* FROM (SELECT * FROM extended_profile WHERE company_cd = /*companyCd*/ AND ha_user_id = /*userId*/) AS EX "+
				"INNER JOIN (SELECT * FROM c_hanyou_mast WHERE company_cd = /*companyCd*/ AND hanyou_cd = /*hanyouCd*/ AND  dsp_order != /*dspOrder*/) AS CHA "+
				"ON EX.extended_id = CHA.item_cd ORDER BY dsp_order "
		)
	@Arguments({ "companyCd", "userId", "hanyouCd", "dspOrder" })
	public List<ExtendedProfileDto> selectByCompanyCdUserId(Integer companyCd, String userId, String hanyouCd,
			Integer dspOrder);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(ExtendedProfileDto extendedProfileDto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(ExtendedProfileDto extendedProfileDto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(ExtendedProfileDto extendedProfileDto);

}
