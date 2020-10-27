/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ServiceDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * アプリサービステーブルDTO
 * @author ootsubo
 *
 */
@S2Dao(bean=ServiceDto.class)
public interface ServiceDao {

	/**
	 * 全件検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"service " +
			"ORDER BY " +
				"cast(service_cd as int) asc "
	)
	public List<ServiceDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param serviceCd
	 * @return
	 */
	@Arguments("service_cd")
	public ServiceDto selectById(String serviceCd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(ServiceDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(ServiceDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(ServiceDto dto);

	/**
	 * 最初に表示するアプリのリスト
	 * @param companyCd
	 * @param HUserId
	 * @return
	 * @author ikemoto
	 */
	@Sql(
        "SELECT " +
        "S.SERVICE_CD AS SERVICE_CD, " +
        "S.SERVICE_NAME AS SERVICE_NAME, " +
        "S.SRV_PAGE_ID AS SRV_PAGE_ID " +
        "FROM " +
        "SERVICE S, " +
        "USER_SERVICE US " +
        "WHERE " +
        "S.SERVICE_CD = US.SERVICE_CD " +
		"and not exists (select 1 from exclude_kounyu_service eks where " +
		"eks.company_cd = us.company_cd and eks.service_cd = us.service_cd) " +
        "AND US.COMPANY_CD = /*companyCd*/ " +
        "AND US.HA_USER_ID = /*HUserId*/ " +
        "ORDER BY TO_NUMBER(S.SERVICE_CD, '9999999999')"
			)
	@Arguments( { "HUserId", "companyCd" })
	public List<ServiceDto> selectInitService(String HUserId, Integer companyCd);

	/**
	 * 除外サービスのリスト
	 * 2012/02/10現在、POSのみ
	 */
	@Sql(
        "select * " +
        "from service " +
        "where srv_grp_cd = '2' and service_cd not in ('11', '16' , '30', '29') " +
        "order by service_cd"
		)
	public List<ServiceDto> selectExcludeService();
}
