/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ServiceMappingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * サービスマッピングテーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=ServiceMappingDto.class)
public interface ServiceMappingDao {

	/**
	 * 全件検索
	 * @return
	 */
	public ServiceMappingDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param serviceCatCd
	 * @param serviceCd
	 * @return
	 */
	@Arguments( { "service_cat_cd", "service_cd" })
	public ServiceMappingDto selectById(String serviceCatCd, String serviceCd);
	
	/**
	 * サービスカテゴリコードによる検索
	 * @param serviceCatCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"service_mapping " +
			"WHERE " +
				"service_cat_cd = /*serviceCatCd*/ " +
			"ORDER BY " +
				"cast(service_cat_cd as integer ) asc, cast(service_cd as integer ) asc "
	)
	@Arguments( { "serviceCatCd" })
	public List<ServiceMappingDto> selectByServiceCatCd(String serviceCatCd);
	
	/**
	 * サービスコードによる検索でサービスカテゴリコードを取得
	 * @param serviceCatCd
	 * @return
	 * @author ootsubo 
	 */
	@Sql(
			"SELECT " +
				"service_cat_cd " +
			"FROM " +
				"service_mapping " +
			"WHERE " +
				"service_cd = /*serviceCd*/ " +
			"GROUP BY " +
				"service_cat_cd " +
			"ORDER BY " +
				"cast(service_cat_cd as integer ) asc "
	)
	@Arguments( { "serviceCd" })
	public String selectCategoryByServiceCd(String serviceCd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(ServiceMappingDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(ServiceMappingDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(ServiceMappingDto dto);

}
