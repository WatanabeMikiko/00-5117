/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ServiceCategoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * サービスカテゴリーテーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=ServiceCategoryDto.class)
public interface ServiceCategoryDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<ServiceCategoryDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param serviceCatCd
	 * @return
	 */
	@Arguments("service_cat_cd")
	public ServiceCategoryDto selectById(String serviceCatCd);
	
	/**
	 * 区分による検索
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"service_category " +
			"WHERE " +
				"service_kbn = /*serviceKbn*/ " +
			"ORDER BY " +
				"cast(service_cat_cd as integer ) asc "
	)
	@Arguments("serviceKbn")
	public List<ServiceCategoryDto> selectByServiceKbn( String serviceKbn );
	
	/**
	 * 会社コード・契約コード・契約区分による検索
	 * @param companyCd
	 * @param khCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"service_category " +
				"JOIN " +
					"( " +
						"SELECT " +
							"service_mapping.service_cat_cd " +
						"FROM " +
							"service_mapping " +
							"join keiyaku_service on service_mapping.service_cd = keiyaku_service.service_cd " +
						"WHERE " +
							"keiyaku_service.kh_cd = /*khCd*/ " +
							"/*IF ksKbn!=null*/AND keiyaku_service.ks_kbn = /*ksKbn*//*END*/ " +
						"GROUP BY " +
							"service_mapping.service_cat_cd " +
					") keiyaku_category " +
				"ON service_category.service_cat_cd = keiyaku_category.service_cat_cd " +
			"ORDER BY " +
				"cast(keiyaku_category.service_cat_cd as int) asc "
	)
	@Arguments( { "khCd", "ksKbn" } )
	public List<ServiceCategoryDto> selectKeiyakuCategory(Integer khCd, String ksKbn);

	/**
	 * 締め日により購入サービス料金表示
	 * @param companyCd
	 * @param sime
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "sime" })
	public List<ServiceCategoryDto> getKounyuService( Integer companyCd, String sime);
	
	
	/**
	 * 締め日により購入サービス料金表示
	 * @param companyCd
	 * @param sime
	 * @return
	 */
	@Sql(
			"SELECT" +
			" min(kos.service_cd) AS service_cd" +
			",sc.service_cat_cd" +
			",sc.service_kbn" +
			",sc.service_cat_name" +
			",sc.service_price" +
			",min(kos.kos_syori_date) AS kos_syori_date" +
			",CASE WHEN (" +
				"	SELECT" +
				" kc1.syori_ymd" +
				" FROM (" +
					" SELECT" + 
						" ks.kh_cd" +
						",ks.company_cd" +
						",kh.kh_syori_date" +
						",sc.service_cat_cd" +
						",sc.service_cat_name" +
						",sc.service_price" +
						",ks.ks_kbn" +
						",ks.upd_date" +
						",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd" +
						",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym" +
					" FROM" + 
					" keiyaku_service ks" +
					" LEFT JOIN keiyaku_houkoku kh" +
					" ON ks.kh_cd = kh.kh_cd" +
					" LEFT JOIN service_mapping sm" +
					" ON ks.service_cd = sm.service_cd" +
					" LEFT JOIN service_category sc" +
					" ON sm.service_cat_cd = sc.service_cat_cd" +
					" WHERE" + 
					" ks.company_cd = kh.company_cd" +
					" AND ks.kh_cd = kh.kh_cd" +
					" GROUP BY" +
					" ks.kh_cd" +
					",ks.company_cd" +
					",kh.kh_syori_date" +
					",sc.service_cat_cd" +
					",sc.service_cat_name" +
					",sc.service_price" +
					",ks.ks_kbn" +
					",ks.upd_date" +
				") AS kc1" +

				" WHERE" +
				" kc1.company_cd = /*companyCd*/35/*END*/" +
				" AND kc1.service_cat_cd = sm.service_cat_cd" +
				" AND kc1.ks_kbn = '1'" +
				" ORDER BY kc1.kh_syori_date DESC LIMIT 1) < /*sime*/'2008-09-15'/*END*/ THEN TRUE ELSE FALSE END AS price_flg" +	
		" FROM" +
			" kounyu_service kos" + 
			" JOIN service_mapping sm ON kos.service_cd = sm.service_cd" +
			" JOIN service_category sc ON sm.service_cat_cd = sc.service_cat_cd" +
			
		" WHERE" +
			" kos.company_cd = /*companyCd*/35/*END*/" +
		" GROUP BY" + 
			"  sc.service_cat_cd" +
			" ,sc.service_kbn" +
			" ,sc.service_cat_name" +
			" ,sc.service_price" +
			" ,sm.service_cat_cd" +
		" ORDER BY kos_syori_date,sc.service_cat_cd DESC"
		)
	@Arguments( { "companyCd", "sime" })
	public List<ServiceCategoryDto> getKounyuService2( Integer companyCd, String sime);
	
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(ServiceCategoryDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(ServiceCategoryDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(ServiceCategoryDto dto);

}
