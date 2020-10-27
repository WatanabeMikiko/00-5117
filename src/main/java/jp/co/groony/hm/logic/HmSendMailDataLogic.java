/**
 *
 */
package jp.co.groony.hm.logic;

import jp.co.groony.hm.dao.SaveSendMailDao;
import jp.co.groony.hm.dao.SendMailDataDao;

/**
 * 送信メールデータに関する共通ロジック
 * @author ootsubo
 *
 */
public class HmSendMailDataLogic {

	/**
	 * 送信メールデータDAO
	 */
	public SendMailDataDao sendMailDataDao;
	
	/**
	 * 未送信メールデータDAO
	 */
	public SaveSendMailDao saveSendMailDao;

	/**
	 * 送信メール番号 会社別シーケンス作成
	 */
	public void createSmdNoSeq( final Integer companyCd ) {

		String query =
			"CREATE SEQUENCE send_mail_data_smd_no_" + companyCd + "_seq " +
				"INCREMENT 1 " +
				"MINVALUE 1 " +
				"MAXVALUE 9223372036854775807 " +
				"START 1 " +
				"CACHE 1; " +
			"ALTER TABLE send_mail_data_smd_no_" + companyCd + "_seq OWNER TO postgres; ";

		this.sendMailDataDao.createSmdNoSeq( query );
	}

	/**
	 * 送信メール番号 会社別シーケンス削除
	 */
	public void removeSmdNoSeq( final Integer companyCd ) {

		String query =
			"DROP SEQUENCE send_mail_data_smd_no_" + companyCd + "_seq; ";

		this.sendMailDataDao.removeSmdNoSeq( query );
	}
	
	/**
	 * 未送信メール番号 会社別シーケンス作成
	 */
	public void createSsmNoSeq( final Integer companyCd ) {

		String query =
			"CREATE SEQUENCE save_send_mail_ssm_no_" + companyCd + "_seq " +
				"INCREMENT 1 " +
				"MINVALUE 1 " +
				"MAXVALUE 9223372036854775807 " +
				"START 1 " +
				"CACHE 1; " +
			"ALTER TABLE save_send_mail_ssm_no_" + companyCd + "_seq OWNER TO postgres; ";

		this.saveSendMailDao.createSsmNoSeq( query );
	}

	/**
	 * 未送信メール番号 会社別シーケンス削除
	 */
	public void removeSsmNoSeq( final Integer companyCd ) {

		String query =
			"DROP SEQUENCE save_send_mail_ssm_no_" + companyCd + "_seq; ";

		this.saveSendMailDao.removeSsmNoSeq( query );
	}
}
