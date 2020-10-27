/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KounyuServiceHistoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 購入サービス履歴テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=KounyuServiceHistoryDto.class)
public interface KounyuServiceHistoryDao {

	/**
	 * 全件取得
	 * @return
	 */
	public List<KounyuServiceHistoryDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param khCd
	 * @param serviceCd
	 * @return
	 */
	@Arguments({ "kh_cd", "service_cd" })
	public KounyuServiceHistoryDto selectById(Integer khCd, String serviceCd);
	
	/**
	 * 契約コードをキーに、契約アプリ情報を取得する。
	 * @param khCd
	 * @param serviceCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kounyu_service_history " +
			"WHERE " +
				"kh_cd = /*khCd*/ "
			)
	@Arguments( { "khCd" } )
	public List<KounyuServiceHistoryDto> selectSrvByKhCd(Integer khCd);
	
	/**
	 * 会社コードをキーに、その会社のひとつ前の契約アプリ情報を取得する。
	 * @param companyCd
	 * @param khCd
	 * @return
	 * @author ootsubo
	 */
	@SqlFile
	@Arguments( { "khCd", "companyCd" } )
	public List<KounyuServiceHistoryDto> selectOldKeiyakuOnCompany(Integer khCd, Integer companyCd);
	
	/**
	 * 主キーを条件に削除
	 * @param dto
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"DELETE FROM " +
				"kounyu_service_history " +
			"WHERE " +
			"/*IF khCd!=null*/kh_cd = /*khCd*//*END*/ " +
			"/*IF serviceCd!=null*/AND service_cd = /*serviceCd*//*END*/ "
			)
	@Arguments({ "khCd", "serviceCd" })
	public int deleteById(Integer khCd, String serviceCd);

	@Sql(
			"SELECT" +
				" kh_keiyaku_syubetu" +
			 " FROM" +
				" keiyaku_service ks" +
			" LEFT JOIN" +
				" kounyu_service_history ksh" +
			" ON" +
				" ks.kh_cd = ksh.kh_cd" +
			" AND" +
				" ks.service_cd = ksh.service_cd" +
			" AND " +
				" ks.company_cd = ksh.company_Cd" + 
			" LEFT JOIN" +
				" keiyaku_houkoku kh" +
			" ON" +
				" ksh.company_cd = kh.company_cd" +
			" AND" +
				" ksh.kh_cd = kh.kh_cd" +
			" WHERE" +
				" ks.company_Cd = /*companyCd*/" +
			" AND" +
				" ks.service_Cd = /*serviceCd*/" +
			" ORDER BY ks.kh_cd desc" +
			" limit 1"			
			)
	@Arguments({ "companyCd","serviceCd" })
	public String getKeiyakuSyubetu(Integer companyCd,String serviceCd);
	
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(KounyuServiceHistoryDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(KounyuServiceHistoryDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(KounyuServiceHistoryDto dto);

}
