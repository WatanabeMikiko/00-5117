/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.SendMailMagazineDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 配信メールマガジンTBL DAO
 * @author T.anzawa
 *
 */
@S2Dao(bean=SendMailMagazineDto.class)
public interface SendMailMagazineDao {

	/**
	 * @return
	 */
	public List<SendMailMagazineDto> selectAll();

	/**
	 * PKEY検索
	 * @param
	 *   mgtNo(必須)
	 *   hmDataUrl(任意)
	 * @return
	 */
	@SqlFile
	@Arguments({ "companyCd", "smgNo", "hmDataUrl" })
	public SendMailMagazineDto selectById(Integer companyCd, Integer smgNo, String hmDataUrl);

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "mgNo", "schSmgTitle", "schSmgSendStatus", "schSmgSendDatetimeFrom", "schSmgSendDatetimeTo", "isLimitedDisplayKokyaku1", "haUserId"})
	public int selCntBySchKey(Integer companyCd, Integer mgNo, String schSmgTitle, String schSmgSendStatus, Timestamp schSmgSendDatetimeFrom, Timestamp schSmgSendDatetimeTo, boolean isLimitedDisplayKokyaku1, String haUserId);

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "mgNo", "schSmgTitle", "schSmgSendStatus", "schSmgSendDatetimeFrom", "schSmgSendDatetimeTo", "isLimitedDisplayKokyaku1", "haUserId", "sortType", "dispCntFrom", "dispCnt" })
	public List<SendMailMagazineDto> selPageBySchKey(Integer companyCd, Integer mgNo, String schSmgTitle, String schSmgSendStatus, Timestamp schSmgSendDatetimeFrom, Timestamp schSmgSendDatetimeTo, boolean isLimitedDisplayKokyaku1, String haUserId, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 配信メルマガタイトルによるデータ件数取得
	 * @return
	 */
	@Sql("SELECT count(smg_no) FROM send_mail_magazine WHERE company_cd = /*companyCd*/ AND smg_title = /*chkSmgTitle*/")
	@Arguments({"companyCd", "chkSmgTitle"})
	public int selCntBySmgTitle(Integer companyCd, String chkSmgTitle);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("smgNo")
	public int insert(SendMailMagazineDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SendMailMagazineDto dto);

	/**
	 * 配信メルマガ-削除フラグの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_mail_magazine SET smg_delflg=/*smgDelFlg*/, upd_user=/*updUser*/ WHERE company_cd=/*companyCd*/ AND smg_no=/*smgNo*/")
	@Arguments( {"companyCd", "smgNo", "smgDelFlg", "updUser"})
	public int updateSmgDelFlg(Integer companyCd, Integer smgNo, boolean smgDelFlg, String updUser);

	/**
	 * 配信メルマガ-ダイナミックタスクIDの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_mail_magazine SET smg_dtask_id=/*smgDTaskId*/, upd_user=/*updUser*/ WHERE company_cd=/*companyCd*/ AND smg_no=/*smgNo*/")
	@Arguments( {"companyCd", "smgNo", "smgDTaskId", "updUser"})
	public int updateSmgDTaskId(Integer companyCd, Integer smgNo, Integer smgDTaskId, String updUser);

	/**
	 * 配信メルマガ-配信ステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_mail_magazine SET smg_send_status=/*smgSendStatus*/ WHERE company_cd=/*companyCd*/ AND smg_no=/*smgNo*/")
	@Arguments( {"companyCd", "smgNo", "smgSendStatus"})
	public int updateSmgSendStatus(Integer companyCd, Integer smgNo, String smgSendStatus);

	/**
	 * 配信メルマガ-配信予定数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_mail_magazine SET smg_send_allcnt=/*smgSendAllCnt*/ WHERE company_cd=/*companyCd*/ AND smg_no=/*smgNo*/")
	@Arguments( {"companyCd", "smgNo", "smgSendAllCnt", "updUser"})
	public int updateSmgSendAllCnt(Integer companyCd, Integer smgNo, int smgSendAllCnt);

	/**
	 * 配信メルマガ-送信済み件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_mail_magazine SET smg_send_cnt=/*smgSendCnt*/ WHERE company_cd=/*companyCd*/ and smg_no=/*smgNo*/")
	@Arguments( {"companyCd", "smgNo", "smgSendCnt", "updUser"})
	public int updateSmgSendCnt(Integer companyCd, Integer smgNo, int smgSendCnt);

	/**
	 * 配信メルマガ-配信日時の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_mail_magazine SET smg_send_datetime=/*smgSendDatetime*/ WHERE company_cd=/*companyCd*/ and smg_no=/*smgNo*/")
	@Arguments( {"companyCd", "smgNo", "smgSendDatetime", "updUser"})
	public int updateSmgSendDatetime(Integer companyCd, Integer smgNo, Timestamp smgSendDatetime);

	/**
	 * 配信メルマガ-送信エラー件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_mail_magazine SET smg_send_errcnt=/*smgSendErrCnt*/ WHERE company_cd=/*companyCd*/ and smg_no=/*smgNo*/")
	@Arguments( {"companyCd", "smgNo", "smgSendErrCnt"})
	public int updateSmgSendErrCnt(Integer companyCd, Integer smgNo, int smgSendErrCnt);

	/**
	 * 配信メルマガ-送信エラー件数の更新（インクリメント）
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_mail_magazine SET smg_send_errcnt=smg_send_errcnt+1 WHERE company_cd=/*companyCd*/ and smg_no=/*smgNo*/")
	@Arguments( {"companyCd", "smgNo"})
	public int updateInclimentSmgSendErrCnt(Integer companyCd, Integer smgNo);

	/**
	 * メルマガ本文、フッターの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_mail_magazine SET smg_text=/*smgText*/, smg_footer=/*smgFooter*/ WHERE company_cd=/*companyCd*/ and smg_no=/*smgNo*/")
	@Arguments( {"companyCd", "smgNo", "smgText", "smgFooter"})
	public int updateTextAndFooter(Integer companyCd, Integer smgNo, String smgText, String smgFooter);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SendMailMagazineDto dto);

	/**
	 * ”配信中”または”エラー再配信中”または”配信済み（エラーあり）”の配信メルマガ件数を取得
	 * ※削除フラグが立っている配信メルマガデータは対象になりません。
	 * @param
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "mgNo" })
	public int selCntInDeliver(Integer companyCd, Integer mgNo);

	/**
	 * 指定時間以内に”配信予定”の配信メルマガ件数を取得
	 * ※削除フラグが立っている配信メルマガデータは対象になりません。
	 * @param
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "mgNo", "warntime" })
	public int selCntExpectedDeliver(Integer companyCd, Integer mgNo, String warntime);

	/**
	 * 削除対象の配信メルマガ一覧を取得
	 *
	 * 会社コードを条件に含まないのでバッチ処理以外は使わない
	 * @param
	 * @return
	 */
	@SqlFile
	@Arguments( { "maintainPeriod" })
	public List<SendMailMagazineDto> selectByDelTarget(String maintainPeriod);

	/**
	 * 配信メルマガコードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('send_mail_magazine_smg_no_seq') AS SEQ")
	public Integer getCurrvalSmgNoSeq();

}
