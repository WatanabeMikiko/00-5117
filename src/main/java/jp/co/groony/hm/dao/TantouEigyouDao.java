/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.TantouEigyouDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 担当者テーブルDTO
 * @author ootsubo
 *
 */
@S2Dao(bean=TantouEigyouDto.class)
public interface TantouEigyouDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<TantouEigyouDto> selectAll();
	
	/**
	 * 検索項目
	 */
	public static final String SEL_COLUMN =
		"tae.*," +
		"/*hmDataUrl*/ || '" + HmConst.TANTOU_EIGYOU_FOLDER__NAME + "' || '/' || /*taEigyoCd*/  || '/' || '" + HmConst.IMAGE_FOLDER__NAME + "' || '/' || tae.ta_image AS imageUrl, " +
		"GET_ITEM_NAME('" + HmConst.HCD_TANTOU_ROLE_KBN + "', tae.ta_role) AS taRoleName, " + 
		"CASE WHEN tae.ta_image IS NULL THEN false ELSE true END AS imageFlg ," +
		"tae.ta_tel1 AS ta_tel," +
		"tae.ta_m_tel1 AS ta_m_tel, " +
		"tae.ta_post_no1 AS ta_post_no," +
		"GET_ADDRESS( tae.ta_add_cd, tae.ta_address1, tae.ta_address2, tae.ta_address3 ) AS ta_address ,	" +
		"CASE WHEN ( SELECT 1 FROM company co WHERE co.co_ta_eigyo_cd = tae.ta_eigyo_cd LIMIT 1 ) IS NULL THEN TRUE ELSE FALSE END AS delDispFlg ";
	
	
	/**
	 * 主キーによる検索
	 * @param TEigyoCd
	 * @return
	 */
	@Sql(
		"SELECT " + 
				SEL_COLUMN +
		"FROM " +
			"tantou_eigyou tae " +
		"WHERE " +
			"tae.ta_eigyo_cd = /*taEigyoCd*/ ")
	@Arguments({ "taEigyoCd", "hmDataUrl" })
	public TantouEigyouDto imageSelectById(String taEigyoCd, String hmDataUrl);
	
	/**
	 * ページデータ検索
	 * @return
	 */
	@Sql(
		"SELECT "+ 
				SEL_COLUMN +
		" FROM " +
			"tantou_eigyou tae " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_ASC */ ORDER BY tae.ta_name ASC, tae.ta_eigyo_cd ASC/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_DESC*/ ORDER BY tae.ta_name DESC, tae.ta_eigyo_cd DESC/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_ADDRESS_ASC*/ ORDER BY tae.ta_address ASC, tae.ta_eigyo_cd ASC/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_ADDRESS_DESC*/ ORDER BY tae.ta_address DESC, tae.ta_eigyo_cd DESC/*END*/" +
		" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
		)
	@Arguments( { "sortType", "dispCntFrom", "dispCnt" })
	public List<TantouEigyouDto> selPageByAll(String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 名前による検索
	 * @param TaName
	 * @return
	 */
	@Arguments("ta_name")
	public List<TantouEigyouDto> selectByName(String taName);
	
	/**
	 * ID/パスワードで取得
	 * @return
	 */
	@Arguments( { "ta_eigyo_cd", "ta_pass" })
	public TantouEigyouDto selectByIdPass(String taEigyoCd, String taPass);

	/**
	 * 主キーによる検索
	 * @param TEigyoCd
	 * @return
	 */
	@Arguments("ta_eigyo_cd")
	public TantouEigyouDto selectById(String taEigyoCd);
	
	/**
	 * 役割による検索
	 * @param TEigyoCd
	 * @return
	 */
	@SqlFile
	@Arguments("ta_role")
	public List<TantouEigyouDto> selectByRole(String TaRole);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(TantouEigyouDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(TantouEigyouDto dto);

	/**削除
	 * @param dto
	 * @return
	 */
	public int delete(TantouEigyouDto dto);
	
	/**
	 * 担当営業コードの更新
	 * @param dto
	 * @return
	 */
	@Sql(
			"UPDATE tantou_eigyou SET ta_eigyo_cd = /*taEigyoCd*/ WHERE ta_eigyo_cd = /*taEigyoCdOld*/ AND upd_date = /*timestamp*/ "
			)
	@Arguments({ "taEigyoCdOld", "taEigyoCd", "timestamp" })
	public int updateTaEigyoCd( String taEigyoCdOld, String taEigyoCd, Timestamp timestamp );
	

}
