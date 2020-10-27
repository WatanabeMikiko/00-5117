/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.HirePurchaseImportDto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * インポート売掛金DAO
 * @author k.watabe
 *
 */
@S2Dao(bean=HirePurchaseImportDto.class)
public interface HirePurchaseImportDao {

	/**
	 * @return
	 */
	public HirePurchaseImportDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param hirePurchaseImportNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "hire_purchase_import_no" })
	public HirePurchaseImportDto selectById(Integer companyCd, Integer officeCd, Integer hirePurchaseImportNo);

	/**
	 * 売掛インポートNOシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('hire_purchase_import_hire_purchase_import_no_seq') AS SEQ")
	public Integer getCurrvalGoodsIdSeq();

	/**
	 * @param hirePurchaseImportDto
	 * @return
	 */
	public int insert(HirePurchaseImportDto hirePurchaseImportDto);

	/**
	 * 登録（インポート用）
	 * @param hirePurchaseImportDto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("hirePurchaseImportNo")
	public int insertNoProperty(HirePurchaseImportDto hirePurchaseImportDto);

	/**
	 * @param hirePurchaseImportDto
	 * @return
	 */
	public int update(HirePurchaseImportDto hirePurchaseImportDto);

	/**
	 * @param hirePurchaseImportDto
	 * @return
	 */
	public int delete(HirePurchaseImportDto hirePurchaseImportDto);

	/**
	 * 対象の売掛が同期が必要か判定
	 * @param companyCd
	 * @param officeCd
	 * @param hirePurchaseImportNo
	 * @param syncKeyDate1
	 * @param syncKeyDate2
	 * @return true：同期が必要あり、false:同期必要なし
	 */
	@Sql(
		"SELECT EXISTS ( \r\n" + 
		"	SELECT 1 \r\n" + 
		"	FROM hire_purchase_import \r\n" + 
		"	WHERE company_cd = /*companyCd*/ \r\n" + 
		"	AND office_cd = /*officeCd*/ \r\n" + 
		"	AND hire_purchase_import_no = /*hirePurchaseImportNo*/ \r\n" + 
		"	AND sync_key_date > /*hpiSyncKeyDate*/ \r\n" + 
		")\r\n" + 
		"OR EXISTS ( \r\n" + 
		"	SELECT 1 \r\n" + 
		"	FROM hire_purchase_import_details \r\n" + 
		"	WHERE company_cd = /*companyCd*/ \r\n" + 
		"	AND office_cd = /*officeCd*/ \r\n" + 
		"	AND hire_purchase_import_no = /*hirePurchaseImportNo*/ \r\n" + 
		"	AND sync_key_date > /*hpidSyncKeyDate*/ \r\n" + 
		") "
		)
	@Arguments({"companyCd", "officeCd", "hirePurchaseImportNo", "hpiSyncKeyDate", "hpidSyncKeyDate"})
	public boolean isExistsBySyncKeyDate(Integer companyCd, Integer officeCd, Integer hirePurchaseImportNo,
			Timestamp hpiSyncKeyDate, Timestamp hpidSyncKeyDate);
}