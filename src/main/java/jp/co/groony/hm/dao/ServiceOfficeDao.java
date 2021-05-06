package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.ServiceOfficeDto;

/**
 * 販売促進アプリサービス店舗DAO
 */
@S2Dao(bean = ServiceOfficeDto.class)
public interface ServiceOfficeDao {

	/**
	 * サービスを契約している会社を取得
	 *
	 * @param serviceCd
	 * @param serviceCompanyCd
	 * @return
	 */
	@Sql(
			"select " +
			"    ofi.company_cd as serviceCompanyCd" +
			"    ,ofi.office_cd as officeCd" +
			"    ,svo.service_office_cd as serviceOfficeCd" +
			"    ,ofi.of_name as serviceOfficeName" +
			"    ,svo.used_flag as usedFlag" +
			"    ,svo.service_account as serviceAccount" +
			"    ,svo.simple_flag as simpleFlag" +
			"    ,svo.start_date as startDate" +
			"    ,svo.end_date as endDate" +
			" from office ofi " +
			"    inner join kounyu_service ksv on (ofi.company_cd = ksv.company_cd and ksv.service_cd = /*serviceCd*/) " +
			"    left join service_office svo on (ofi.company_cd = svo.service_company_cd and ofi.office_cd = svo.service_office_cd and svo.service_cd = /*serviceCd*/)" +
			"/*BEGIN*/ " +
			" WHERE " +
			"	/*IF companyCd!=null*/ofi.company_cd = /*companyCd*//*END*/ " +
			"/*END*/ " +
			"    order by ofi.company_cd, ofi.office_cd"
			)
	@Arguments({"serviceCd", "companyCd"})
	public List<ServiceOfficeDto> selectByService(String serviceCd, Integer serviceCompanyCd);

	/**
	 * 店舗のサービスを取得
	 *
	 * @param serviceCd
	 * @param serviceCompanyCd
	 * @param serviceOfficeCd
	 * @return
	 */
	@Sql(
			"SELECT * FROM service_office " +
			"WHERE service_cd = /*serviceCd*/ " +
			"AND service_company_cd = /*serviceCompanyCd*/ " +
			"AND service_office_cd =/*serviceOfficeCd*/ "
			)
	@Arguments({ "serviceCd", "serviceCompanyCd", "serviceOfficeCd"})
	public ServiceOfficeDto selectByOffice(String serviceCd, int serviceCompanyCd, int serviceOfficeCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(ServiceOfficeDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(ServiceOfficeDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(ServiceOfficeDto dto);

}
