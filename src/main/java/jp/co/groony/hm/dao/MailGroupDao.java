/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MailGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * メール区分テーブルDAO
 * @author Administrator
 *
 */
@S2Dao(bean=MailGroupDto.class)
public interface MailGroupDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<MailGroupDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param meilGrpCd
	 * @return
	 */
	@Arguments("mail_grp_cd")
	public MailGroupDto selectById(Integer mailGrpCd);
	
	/**
	 * 会社コード検索
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"mail_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"dsp_order "
			)
	@Arguments("companyCd")
	public List<MailGroupDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mailGrpCd")
	public int insert(MailGroupDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailGroupDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailGroupDto dto);
	
	/**
	 * 会社コードによる件数検索
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"mail_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments({ "companyCd" })
	public int selectMailGrpCntByCompanyCd( Integer companyCd );
	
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
				"mail_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_GRP_DISPORDER_ASC*/ ORDER BY dsp_order ASC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_GRP_NAME_ASC*/ ORDER BY mail_grp_mai ASC, dsp_order ASC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_GRP_NAME_DESC*/ ORDER BY mail_grp_mai DESC, dsp_order ASC /*END*/" +
			"/*END*/ " +
			"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments( { "companyCd", "sortType", "dispCntFrom", "dispCnt" })
	public List<MailGroupDto> selectMailGrpByCompanyCd( Integer companyCd, String sortType, int dispCntFrom, int dispCnt );

	/**
	 * グループコードよる検索
	 * @param meilGrpCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"mail_group " +
			"WHERE " +
				"mail_grp_cd = /*mailGrpCd*/ "
			)
	@Arguments("mailGrpCd")
	public MailGroupDto selectByMailGrpCd(Integer mailGrpCd);
}
