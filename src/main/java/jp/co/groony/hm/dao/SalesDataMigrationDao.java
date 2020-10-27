package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.SalesDataMigrationDto;

/**
 * 会計データ移行DAO
 * @author shirokawa
 */
@S2Dao(bean=SalesDataMigrationDto.class)
public interface SalesDataMigrationDao {

	/**
	 * @return
	 */
	public SalesDataMigrationDto[] selectAll();

	/**
	 * @param companyCd
	 * @param sdmCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"sales_data_migration " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND sdm_cd = /*sdmCd*/ ")
	@Arguments({ "companyCd", "sdmCd" })
	public SalesDataMigrationDto selectById(Integer companyCd, Integer sdmCd);

	/**
	 * @param salesDataMigrationDto
	 * @return
	 */
	@NoPersistentProperty("sdmCd")
	public int insert(SalesDataMigrationDto salesDataMigrationDto);

	/**
	 * @param salesDataMigrationDto
	 * @return
	 */
	public int update(SalesDataMigrationDto salesDataMigrationDto);

	/**
	 * @param salesDataMigrationDto
	 * @return
	 */
	public int delete(SalesDataMigrationDto salesDataMigrationDto);

	/**
	 * 会計データ移行コードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('sales_data_migration_sdm_cd_seq') AS SEQ")
	public int getCurrvalSdmCdSeq();

}
