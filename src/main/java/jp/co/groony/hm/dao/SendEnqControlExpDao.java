/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SendEnqControlExpDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * アンケート通知メール送信管理TBL 拡張DAO
 * @author T.Anzawa
 *
 */
@S2Dao(bean=SendEnqControlExpDto.class)
public interface SendEnqControlExpDao {

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "enqNo", "schSecMailAddress", "schKyaName", "schSecSendStatus"})
	public int selCntBySchKey(Integer companyCd, Integer enqNo, String schSecMailAddress, String schKyaName, String schSecSendStatus);

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "enqNo", "schSecMailAddress", "schKyaName", "schSecSendStatus", "dispCntFrom", "dispCnt" })
	public List<SendEnqControlExpDto> selPageBySchKey(Integer companyCd, Integer enqNo, String schSecMailAddress, String schKyaName, String schSecSendStatus, int dispCntFrom, int dispCnt);

	/**
	 * アンケート送信対象の取得（待ちドメインの携帯ユーザのみ）
	 * @param companyCd
	 * @param enqNo
	 * @param carrDomain
	 * @param dispCntFrom
	 * @param dispCnt
	 */
	@Sql("SELECT " +
			"sec.*, " +
			"GET_ITEM_NAME('0130000007'/* HmConst.HCD_SEC_SEND_STS*/, sec.sec_send_status) AS secSendStatusName, " +
			"ko.kya_mail_address AS kyaMailAddress, " +
			"ko.kya_name AS kyaName, " +
			"senq.senq_from_madd AS senqFromMadd, " +
			"senq.senq_from_name AS senqFromName " +
		"FROM " +
			"(SELECT * FROM send_enq_control WHERE enq_no = /*enqNo*/7) sec " +
			"INNER JOIN (" +
				"SELECT * FROM kokyaku " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND substr(kya_mail_address, strpos(kya_mail_address, '@')+1, 50) = /*carrDomain*/ " +
				") ko ON sec.kokyaku_cd = ko.kokyaku_cd " +
			"INNER JOIN send_enquete senq ON sec.enq_no = senq.enq_no " +
		"WHERE " +
			"sec.company_cd = /*companyCd*/ AND sec.sec_send_status != /* HmConst.SEC_SEND_STATUS_FIN*/'1' " +
		"AND " +
			"sec.sec_send_proc = false " +
		"ORDER BY sec.enq_no, sec.kokyaku_cd " +
		"OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
		)
	@Arguments( {"companyCd", "enqNo", "carrDomain", "dispCntFrom", "dispCnt"})
	public List<SendEnqControlExpDto> selSendTargetWaitCareer(Integer companyCd, Integer enqNo, String carrDomain, Integer dispCntFrom, Integer dispCnt);

	/**
	 * アンケート送信対象の取得（待ちドメインの携帯ユーザ以外）
	 * @param companyCd
	 * @param enqNo
	 * @param dispCntFrom
	 * @param dispCnt
	 */
	@Sql("SELECT " +
			"sec.*, " +
			"GET_ITEM_NAME('0130000007'/* HmConst.HCD_SEC_SEND_STS*/, sec.sec_send_status) AS secSendStatusName, " +
			"ko.kya_mail_address AS kyaMailAddress, " +
			"ko.kya_name AS kyaName, " +
			"senq.senq_from_madd AS senqFromMadd, " +
			"senq.senq_from_name AS senqFromName " +
		"FROM " +
			"(SELECT * FROM send_enq_control WHERE enq_no = /*enqNo*/7) sec " +
			"INNER JOIN (" +
				"SELECT * FROM kokyaku " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND substr(kya_mail_address, strpos(kya_mail_address, '@')+1, 50) " +
					"NOT IN (SELECT item_cd FROM hanyou_mast WHERE hanyou_cd = '0000000063') " +
				") ko ON sec.kokyaku_cd = ko.kokyaku_cd " +
			"INNER JOIN send_enquete senq ON sec.enq_no = senq.enq_no " +
		"WHERE " +
			"sec.company_cd = /*companyCd*/ AND sec.sec_send_status != /* HmConst.SEC_SEND_STATUS_FIN*/'1' " +
		"AND " +
			"sec.sec_send_proc = false " +
		"ORDER BY sec.enq_no, sec.kokyaku_cd " +
		"OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
		)
	@Arguments( {"companyCd", "enqNo", "dispCntFrom", "dispCnt"})
	public List<SendEnqControlExpDto> selSendTargetNoWaitCareer(Integer companyCd, Integer enqNo, Integer dispCntFrom, Integer dispCnt);
	
	/**
	 * アンケート送信対象の件数取得（待ちドメインの携帯ユーザのみ）
	 * @param companyCd
	 * @param enqNo
	 * @param carrDomain
	 */
	@Sql("SELECT " +
			"COUNT(1) " +
		"FROM " +
			"(SELECT * FROM send_enq_control WHERE enq_no = /*enqNo*/7) sec " +
			"INNER JOIN (" +
				"SELECT * FROM kokyaku " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND substr(kya_mail_address, strpos(kya_mail_address, '@')+1, 50) = /*carrDomain*/ " +
				") ko ON sec.kokyaku_cd = ko.kokyaku_cd " +
			"INNER JOIN send_enquete senq ON sec.enq_no = senq.enq_no " +
		"WHERE " +
			"sec.company_cd = /*companyCd*/ AND sec.sec_send_status != /* HmConst.SEC_SEND_STATUS_FIN*/'1' " +
		"AND " +
			"sec.sec_send_proc = false "
		) 
	@Arguments( {"companyCd", "enqNo", "carrDomain"})
	public Integer selSendTargetWaitCareerCount(Integer companyCd, Integer enqNo, String carrDomain);

	/**
	 * アンケート送信対象の件数取得（待ちドメインの携帯ユーザ以外）
	 * @param companyCd
	 * @param enqNo
	 */
	@Sql("SELECT " +
			"COUNT(1) " +
		"FROM " +
			"(SELECT * FROM send_enq_control WHERE enq_no = /*enqNo*/7) sec " +
			"INNER JOIN (" +
				"SELECT * FROM kokyaku " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND substr(kya_mail_address, strpos(kya_mail_address, '@')+1, 50) " +
					"NOT IN (SELECT item_cd FROM hanyou_mast WHERE hanyou_cd = '0000000063') " +
				") ko ON sec.kokyaku_cd = ko.kokyaku_cd " +
			"INNER JOIN send_enquete senq ON sec.enq_no = senq.enq_no " +
		"WHERE " +
			"sec.company_cd = /*companyCd*/ AND sec.sec_send_status != /* HmConst.SEC_SEND_STATUS_FIN*/'1' " +
		"AND " +
			"sec.sec_send_proc = false "
		) 
	@Arguments( {"companyCd", "enqNo"})
	public Integer selSendTargetNoWaitCareerCount(Integer companyCd, Integer enqNo);

//	/**
//	 * アンケート通知メール送信対象の取得
//	 */
//	@Sql("SELECT" +
//			" sec.*," +
//			" GET_ITEM_NAME('0130000007'/* HmConst.HCD_SEC_SEND_STS*/, sec.sec_send_status) AS secSendStatusName," +
//			" ko.kya_mail_address AS kyaMailAddress," +
//			" ko.kya_name AS kyaName," +
//			" senq.senq_from_madd AS senqFromMadd," +
//			" senq.senq_from_name AS senqFromName" +
//			" FROM" +
//			" ((SELECT * FROM send_enq_control WHERE enq_no = /*enqNo*/7) sec INNER JOIN kokyaku ko ON sec.kokyaku_cd = ko.kokyaku_cd)" +
//			" INNER JOIN send_enquete senq ON sec.enq_no = senq.enq_no" +
//			" WHERE" +
//			" sec.company_cd = /*companyCd*/ AND sec.sec_send_status != /* HmConst.SEC_SEND_STATUS_FIN*/'1'" +
//			" AND " +
//			" sec.sec_send_proc = false" +
//			" ORDER BY sec.enq_no, sec.kokyaku_cd"+
//			" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
//			)
//	@Arguments( {"companyCd", "enqNo", "dispCntFrom", "dispCnt" })
//	public List<SendEnqControlExpDto> selSendTarget(Integer companyCd, Integer enqNo, Integer dispCntFrom, Integer dispCnt);

//	/**
//	 * 送信対象の件数取得
//	 * @param companyCd
//	 * @param enqNo
//	 * @return
//	 */
//	@Sql("SELECT" +
//			" COUNT(sec.enq_no)" +
//			" FROM" +
//			" ((SELECT * FROM send_enq_control WHERE enq_no = /*enqNo*/7) sec INNER JOIN kokyaku ko ON sec.kokyaku_cd = ko.kokyaku_cd)" +
//			" INNER JOIN send_enquete senq ON sec.enq_no = senq.enq_no" +
//			" WHERE" +
//			" sec.company_cd = /*companyCd*/ AND sec.sec_send_status != /* HmConst.SEC_SEND_STATUS_FIN*/'1'" +
//			" AND " +
//			" sec.sec_send_proc = false"
//	)
//	@Arguments( {"companyCd", "enqNo"})
//	public int selSendTargetCount(Integer companyCd, Integer enqNo );

	/**
	 * 送信処理ステータス更新
	 * @param enqNo
	 * @param kokyakuCd
	 * @param companyCd
	 * @param sendProc
	 * @return
	 */
	@Sql("UPDATE send_enq_control SET sec_send_proc = /*sendProc*/" +
			" WHERE company_cd = /*companyCd*/" +
			" AND enq_no = /*enqNo*/" +
			"/*IF kokyakuCd!=null*/ AND kokyaku_cd = /*kokyakuCd*/ /*END*/"
			)
	@Arguments( {"enqNo", "kokyakuCd", "companyCd", "sendProc"})
	public int updateSecSendProc(Integer enqNo, Integer kokyakuCd, Integer companyCd , boolean sendProc);

}
