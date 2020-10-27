/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KounyuServiceDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 購入アプリサービステーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=KounyuServiceDto.class)
public interface KounyuServiceDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<KounyuServiceDto> selectAll();

	/**
	 * 除外サービスを条件に含めた主キーによる検索
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
            "select " +
            "* " +
            "from " +
            "kounyu_service ks " +
            "where " +
            "company_cd = /*companyCd*/ " +
            "and service_cd = /*serviceCd*/ " +
            "and not exists (select 1 from exclude_kounyu_service eks " +
            "where " +
            "ks.company_cd = eks.company_cd " +
            "and ks.service_cd = eks.service_cd)"
			)
	@Arguments( { "companyCd", "serviceCd" } )
	public KounyuServiceDto selectNotExcludeById(Integer companyCd, String serviceCd);

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kounyu_service " +
			"WHERE " +
				"/*IF companyCd!=null*/company_cd = /*companyCd*//*END*/ " +
				"/*IF serviceCd!=null*/AND service_cd = /*serviceCd*//*END*/ "
			)
	@Arguments( { "companyCd", "serviceCd" } )
	public KounyuServiceDto selectById(Integer companyCd, String serviceCd);

	/**
	 * 会社コードによる検索
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"(SELECT service_name FROM service WHERE service_cd = kounyu_service.service_cd ) as serviceName " +
			"FROM " +
				"kounyu_service " +
			"/*IF companyCd!=null*/" +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"/*END*/ " +
			"ORDER BY " +
				"cast(service_cd as int) asc "
			)
	@Arguments( { "companyCd" } )
	public List<KounyuServiceDto> selectByComCd(Integer companyCd);

	/**
	 * 会社コードによる検索
	 * @param companyCd
	 * @return kse.*,se.service_name,se.service_price
	 * @author matuda
	 */
	@SqlFile
	@Arguments( { "companyCd" })
	public List<KounyuServiceDto> selectByCompanyCd( Integer companyCd );


	/**
	 * 会社コードによるサービスコード検索
	 * @param companyCd
	 * @return service_cd[]
	 * @author matuda
	 */
	@Sql(
			"SELECT " +
				"service_cd " +
			"FROM "+
				"kounyu_service "+
			"WHERE "+
				"company_cd = /*companyCd*/ "
			)
	@Arguments( { "companyCd" })
	public int[] getServiceCdByCompanyCd( Integer companyCd );

	/**
	 * サービスコードによる会社コード検索
	 * @param companyCd
	 * @return Integer[]
	 * @author matuda
	 */
	@Sql(
			"SELECT " +
				"company_cd " +
			"FROM "+
				"kounyu_service "+
			"WHERE "+
				"service_cd = /*serviceCd*/ " +
			"ORDER BY " +
				"company_cd ASC "
			)
	@Arguments( { "serviceCd" })
	public Integer[] selectCompanyCdByServiceCd( String serviceCd  );

	/**
	 * 会社コードのみを取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"company_cd " +
			"FROM " +
				"kounyu_service " +
			"GROUP BY " +
				"company_cd " +
			"ORDER BY " +
				"company_cd ASC "
			)
	public List<Integer> selectAllCompanyCd();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kounyu_service " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND service_cd='11' "
			)
	@Arguments( { "companyCd" })
	public KounyuServiceDto selectByGetPosId( Integer companyCd );


	/**
	 * グループウェアを購入しているかどうか
	 * @param companyCd
	 * @param srvGrpCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"kounyu_service " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"srv_grp_cd = /*srvGrpCd*/ "
			)
	@Arguments( { "companyCd","srvGrpCd" })
	public int selectCntByGetGroupWare( Integer companyCd, String srvGrpCd );

	/**
	 * POSを購入しているかどうか
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"kounyu_service " +
			"WHERE " +
				"srv_grp_cd = '2' " +
			"AND " +
				"company_cd = /*companyCd*/ " +
			"AND ( " +
				"service_cd = '11' " +
			"OR " +
				"service_cd = '27' " +
				") " +
			"GROUP BY " +
				"company_cd "
			)
	@Arguments( {"companyCd"})
	public int selectCntByGetPos(Integer companyCd);
	
	/**
	 * アプリを購入しているかどうか
	 * @param companyCd
	 * @param serviceCatCd
	 * @return 0以上は購入している
	 */
	@Sql(
			"SELECT COUNT(1) " +
			  "FROM kounyu_service ks " +
		"INNER JOIN service_mapping sm " +
				"ON ks.service_cd = sm.service_cd " +
			   "AND ks.company_cd = /*companyCd*/ " +
			   "AND sm.service_cat_cd = /*serviceCatCd*/ " +
			 "GROUP BY sm.service_cat_cd "
			)
	@Arguments( {"companyCd", "serviceCatCd"})
	public int selectCntByServiceCatCd(Integer companyCd, String serviceCatCd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(KounyuServiceDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(KounyuServiceDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(KounyuServiceDto dto);

	/**
	 * 会社コードとサービスコードを条件に削除
	 * @param dto
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"DELETE FROM " +
				"kounyu_service " +
			"WHERE " +
			"/*IF companyCd!=null*/company_cd = /*companyCd*//*END*/ " +
			"/*IF serviceCd!=null*/AND service_cd = /*serviceCd*//*END*/ "
			)
	@Arguments( { "companyCd", "serviceCd" })
	public int deleteById(Integer companyCd, String serviceCd);
}
