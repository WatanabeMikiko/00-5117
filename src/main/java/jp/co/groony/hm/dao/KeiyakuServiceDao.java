/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KeiyakuServiceDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 契約アプリサービステーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=KeiyakuServiceDto.class)
public interface KeiyakuServiceDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<KeiyakuServiceDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param khCd
	 * @param serviceCd
	 * @return
	 * @author ootsubo
	 */
	@Arguments( { "kh_cd", "service_cd" } )
	public KeiyakuServiceDto selectById(Integer khCd, String serviceCd);
	
	/**
	 * 会社コード・契約コード・契約区分による検索
	 * @param companyCd
	 * @param khCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"(SELECT service_name FROM service WHERE service_cd = keiyaku_service.service_cd ) as serviceName, " +
				"(SELECT co_sya_mei FROM company WHERE company_cd = keiyaku_service.company_cd ) as coSyaMei " +
			"FROM " +
				"keiyaku_service " +
			"/*BEGIN*/ " +
			"WHERE " +
			"/*IF companyCd!=null*/company_cd = /*companyCd*//*END*/ " +
			"/*IF khCd!=null*/AND kh_cd = /*khCd*//*END*/ " +
			"/*IF ksKbn!=null*/AND ks_kbn = /*ksKbn*//*END*/ " +
			"/*END*/ " +
			"ORDER BY " +
				"cast(service_cd as int) asc "
	)
	@Arguments( { "companyCd", "khCd", "ksKbn" } )
	public List<KeiyakuServiceDto> selectByMultiple(Integer companyCd, Integer khCd, String ksKbn);
	
	/**
	 * 解約対象データ検索
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"ks.*, " +
				"(SELECT service_name FROM service WHERE service_cd = ks.service_cd ) as serviceName, " +
				"(SELECT co_sya_mei FROM company WHERE company_cd = ks.company_cd ) as coSyaMei " +
			"FROM " +
				"keiyaku_service ks " +
			"WHERE " +
				"ks.kh_cd = /*khCd*/ " +
				"AND " +
				"ks.ks_kbn = '"+HmConst.KEIYAKU_SERVICE_KBN_DEL+"' "
	)
	@Arguments( { "khCd" } )
	public List<KeiyakuServiceDto> selectDelTarget(Integer khCd);
	
	/**
	 * 会社コード・契約コード・サービスコード・契約区分による検索
	 * 指定した契約以降にそのサービスの追加情報があるかどうかを判断する
	 * @param companyCd
	 * @param khCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"keiyaku_service " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"kh_cd > /*khCd*/ " +
				"AND " +
				"service_cd = /*serviceCd*/ " +
				"AND " +
				"ks_kbn = '"+HmConst.KEIYAKU_SERVICE_KBN_ADD+"' "
	)
	@Arguments( { "companyCd", "khCd", "serviceCd" } )
	public int selectAddService(Integer companyCd, Integer khCd, String serviceCd);
	
	/**
	 * 会社コードをキーに、その会社のそのサービスの最新のの契約情報を取得する。
	 * @param companyCd
	 * @param khCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"keiyaku_service " +
			"WHERE " +
				"kh_cd = ( " +
					"SELECT  " +
						"max(kh_cd) " + 
					"FROM  " +
						"keiyaku_service " + 
					"WHERE  " +
						"company_cd = /*companyCd*/ " +
						"AND " +
						"service_cd = /*serviceCd*/ " +
					"GROUP BY  " +
						"company_cd, service_cd " +
					") " +
				"AND " +
				"service_cd = /*serviceCd*/ " 
			)
	@Arguments( {"companyCd", "serviceCd"} )
	public KeiyakuServiceDto selectLatestKeiyakuOnCompanyService(Integer companyCd, String serviceCd);
	
/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(KeiyakuServiceDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(KeiyakuServiceDto dto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(KeiyakuServiceDto dto);
	
	/**
	 * 主キーを条件に削除
	 * @param dto
	 * @return
	 * @author ootsubo
	 */
	@SqlFile
	@Arguments( { "khCd" } )
	public int deleteById(Integer khCd);

}
