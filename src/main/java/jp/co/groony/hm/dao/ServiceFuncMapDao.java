/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ServiceFuncMapDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * サービス権限テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=ServiceFuncMapDto.class)
public interface ServiceFuncMapDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<ServiceFuncMapDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param serviceCd
	 * @param funcCd
	 * @return
	 */
	@Arguments( { "service_cd", "func_cd" })
	public ServiceFuncMapDto selectById(String serviceCd, String funcCd);

	/**
	 * 会社コードによる検索
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"service.service_name as service_name, " +
				"service_func_map.* " +
			"FROM " +
				"service_func_map " +
				"JOIN service on service_func_map.service_cd = service.service_cd " +
				"JOIN kounyu_service on service_func_map.service_cd = kounyu_service.service_cd " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"and not exists (select 1 from exclude_kounyu_service eks where " +
				"eks.company_cd = kounyu_service.company_cd and eks.service_cd = kounyu_service.service_cd) " +
			"ORDER BY " +
				"cast(service_func_map.service_cd as integer ) asc, cast(service_func_map.func_cd as integer ) asc "
			)
	@Arguments( { "companyCd" })
	public List<ServiceFuncMapDto> selectByCompanyCd( Integer companyCd );

	/**
	 * サービスコードによる検索
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"service_func_map " +
			"WHERE " +
				"service_cd = /*serviceCd*/ " +
			"ORDER BY " +
				"cast(service_cd as int), cast(func_cd as int) "
			)
	@Arguments( { "companyCd" })
	public List<ServiceFuncMapDto> selectByServiceCd( String serviceCd );

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(ServiceFuncMapDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(ServiceFuncMapDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(ServiceFuncMapDto dto);

}
