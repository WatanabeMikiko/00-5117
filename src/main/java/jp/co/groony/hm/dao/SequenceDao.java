/**
 *
 */
package jp.co.groony.hm.dao;


import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * シーケンスDAO
 * @author T.Anzawa
 *
 */
public interface SequenceDao {


	/**
	 * 商品グループitemcdシーケンス ネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('syohin_group_itemcd_seq') AS SEQ")
	public Integer getNextvalSyogItemcdSeq();

	/**
	 * 来店動機itemcdシーケンス ネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('raiten_douki_itemcd_seq') AS SEQ")
	public Integer getNextvalRaidouItemcdSeq();

	/**
	 * 原材料グループitemcdシーケンス ネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('material_group_itemcd_seq') AS SEQ")
	public Integer getNextvalMaterialgItemcdSeq();

	/**
	 * 職種番号シーケンス ネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('customer_per_job_cpj_job_no_seq') AS SEQ")
	public Integer getNextvalCustomerPerJobCpjJobNoSeq();

	/**
	 *
	 */
	@Sql("SELECT NEXTVAL('seat_count_sc_seat_count_cd_seq') AS SEQ")
	public Integer getNextvalSeatCountScSeatCountCdSeq();

	/**
	 *
	 */
	@Sql("SELECT NEXTVAL('sales_sal_group_no_seq') AS SEQ")
	public Integer getNextvalSalesSalGroupNoSeq();

	
	/**
	 * シーケンスの最終値取得（INSERTせず現在値取得したい時とかに使う）
	 * @return
	 */
	@Sql("SELECT last_value FROM /*$sequenceName*/ ")
	@Arguments({ "sequenceName" })
	public Integer getLastValue(String sequenceName);
	
	/**
	 * シーケンスの次の値取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL(/*sequenceName*/) ")
	@Arguments({ "sequenceName" })
	public Integer getNextval(String sequenceName);
	
	/**
	 * シーケンスの現在の値取得
	 * @return
	 */
	@Sql("SELECT CURRVAL(/*sequenceName*/) ")
	@Arguments({ "sequenceName" })
	public Integer getCurrval(String sequenceName);
	
	/**
	 * シーケンスの値設定
	 * @return
	 */
	@Sql("SELECT SETVAL(/*sequenceName*/, /*value*/) ")
	@Arguments({ "sequenceName", "value" })
	public Integer setVal(String sequenceName, Integer value);
	
	/**
	 * シーケンス作成
	 * @return
	 */
	@Sql(	"CREATE SEQUENCE /*$sequenceName*/ " +
				"INCREMENT 1 " +
				"MINVALUE 0 " +
				"MAXVALUE 9223372036854775807 " +
				"START 1 " +
				"CACHE 1; ")
	@Arguments({ "sequenceName" })
	public Integer createSequence(String sequenceName);
	
}
