/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReceiptMailDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 契約報告登録・更新 通知メール受信設定Dao
 * @author matuda
 *
 */
@S2Dao(bean=ReceiptMailDto.class)
public interface ReceiptMailDao {

	/**
	 * @return
	 */
	public List<ReceiptMailDto> selectAll();

	
	/**
	 * 担当営業コードによるメール受信アプリ名称検索
	 * @return
	 */
	@Sql(
		"SELECT " + 
			"GET_ITEM_NAME('" + HmConst.HCD_TANTOU_EIGYOU_MAIL_KBN + "',rm.rec_mail_app) AS recMailAppName " +
		"FROM " +
			"receipt_mail rm " +
		"WHERE " +
			"rm.ta_eigyo_cd = /*taEigyoCd*/ ")
	@Arguments({ "taEigyoCd"})
	public List<String> recMailAppNameByTaEigyoCd(String taEigyoCd);
	
	
	/**
	 * 担当営業コードによるメール受信アプリ検索
	 * @return
	 */
	@Sql(
		"SELECT " + 
			"rm.rec_mail_app " +
		"FROM " +
			"receipt_mail rm " +
		"WHERE " +
			"rm.ta_eigyo_cd = /*taEigyoCd*/ ")
	@Arguments({ "taEigyoCd"})
	public int[] recMailAppByTaEigyoCd(String taEigyoCd);
	
	/**
	 * @param taEigyoCd
	 * @param recMailApp
	 * @return
	 */
	@Arguments( { "ta_eigyo_cd", "rec_mail_app" })
	public ReceiptMailDto selectById(String taEigyoCd, String recMailApp);

	
	/**登録
	 * @param dto
	 * @return
	 */
	public int insert(ReceiptMailDto dto);

	/**更新
	 * @param dto
	 * @return
	 */
	public int update(ReceiptMailDto dto);

	/**削除
	 * @param dto
	 * @return
	 */
	public int delete(ReceiptMailDto dto);
	
	/**
	 * 担当営業コードを条件に削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"receipt_mail " +
			"WHERE " +
			"ta_eigyo_cd = /*taEigyoCd*/ "
			)
	@Arguments("taEigyoCd")
	public int deleteById( String taEigyoCd );
	
	/**
	 * メール受信区分による対象メールアドレスの検索
	 * @param recMailApp
	 * @return
	 * @author ootsubo
	 */
	@SqlFile
	@Arguments( { "rec_mail_app" })
	public List<String> selectByRecMailApp( String recMailApp );
}
