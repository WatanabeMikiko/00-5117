/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SendMgControlExpDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 配信メルマガ送信管理TBLの拡張DAO
 * @author T.Anzawa
 *
 */
@S2Dao(bean=SendMgControlExpDto.class)
public interface SendMgControlExpDao {


	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "smgNo", "schSmcMailAddress", "schKyaName", "schSmcSendStatus"})
	public int selCntBySchKey(Integer companyCd, Integer smgNo, String schSmcMailAddress, String schKyaName, String schSmcSendStatus);

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "smgNo", "schSmcMailAddress", "schKyaName", "schSmcSendStatus", "dispCntFrom", "dispCnt" })
	public List<SendMgControlExpDto> selPageBySchKey(Integer companyCd, Integer smgNo, String schSmcMailAddress, String schKyaName, String schSmcSendStatus, int dispCntFrom, int dispCnt);

	/**
	 * メルマガ送信対象の取得（待ちドメインの携帯ユーザのみ）
	 * @param companyCd
	 * @param smgNo
	 * @param carrDomain
	 * @param dispCntFrom
	 * @param dispCnt
	 */
	@SqlFile
	@Arguments( {"companyCd", "smgNo", "carrDomain", "dispCntFrom", "dispCnt"})
	public List<SendMgControlExpDto> selSendTargetWaitCareer(Integer companyCd, Integer smgNo, String carrDomain, Integer dispCntFrom, Integer dispCnt);

	/**
	 * メルマガ送信対象の取得（待ちドメインの携帯ユーザ以外）
	 * @param companyCd
	 * @param smgNo
	 * @param dispCntFrom
	 * @param dispCnt
	 */
	@SqlFile
	@Arguments( {"companyCd", "smgNo", "dispCntFrom", "dispCnt"})
	public List<SendMgControlExpDto> selSendTargetNoWaitCareer(Integer companyCd, Integer smgNo, Integer dispCntFrom, Integer dispCnt);

	/**
	 * メルマガ送信対象の件数取得（待ちドメインの携帯ユーザのみ）
	 * @param companyCd
	 * @param smgNo
	 * @param carrDomain
	 */
	@Sql("SELECT COUNT(1) " +
			"FROM (((SELECT * FROM send_mg_control WHERE smg_no = /*smgNo*/7 " +
				"and substr(smc_mail_address, strpos(smc_mail_address, '@')+1, 50) = /*carrDomain*/) smc " +
			"INNER JOIN kokyaku ko ON smc.kokyaku_cd = ko.kokyaku_cd) " +
			"INNER JOIN send_mail_magazine smg ON smc.smg_no = smg.smg_no) " +
			"INNER JOIN mail_magazine mg ON smg.mg_no = mg.mg_no " +
			"WHERE smc.company_cd = /*companyCd*/ and smc.smc_send_status != /* HmConst.SMC_SEND_STATUS_FIN*/'1' " +
			"AND smc.smc_send_proc = false "
			)
	@Arguments( {"companyCd", "smgNo", "carrDomain"})
	public Integer selSendTargetWaitCareerCount(Integer companyCd, Integer smgNo, String carrDomain);

	/**
	 * メルマガ送信対象の件数取得（待ちドメインの携帯ユーザ以外）
	 * @param companyCd
	 * @param smgNo
	 */
	@Sql("SELECT COUNT(1) " +
			"FROM (((SELECT * FROM send_mg_control WHERE smg_no = /*smgNo*/7 " +
				"and substr(smc_mail_address, strpos(smc_mail_address, '@')+1, 50) " +
				"not in (select item_cd from hanyou_mast where hanyou_cd = '0000000063')) smc " +
			"INNER JOIN kokyaku ko ON smc.kokyaku_cd = ko.kokyaku_cd) " +
			"INNER JOIN send_mail_magazine smg ON smc.smg_no = smg.smg_no) " +
			"INNER JOIN mail_magazine mg ON smg.mg_no = mg.mg_no " +
			"WHERE smc.company_cd = /*companyCd*/ and smc.smc_send_status != /* HmConst.SMC_SEND_STATUS_FIN*/'1'" +
			"AND smc.smc_send_proc = false "
			)
	@Arguments( {"companyCd", "smgNo"})
	public Integer selSendTargetNoWaitCareerCount(Integer companyCd, Integer smgNo);


	/**
	 * メルマガ送信履歴の取得
	 */
	@SqlFile
	@Arguments( {"companyCd", "cutSmgTitleSize","kokyakuCd","sortType","limit"})
	public List<SendMgControlExpDto> selSendRireki(Integer companyCd, int cutSmgTitleSize, Integer kokyakuCd, String sortType, int limit);

	/**
	 * メルマガ送信履歴件数の取得
	 */
	@Sql(
    	"SELECT count(1) " +
    	"FROM " +
    	"send_mg_control smc JOIN send_mail_magazine smm ON smc.smg_no = smm.smg_no " +
    	"WHERE " +
    	"smc.company_cd = /*companyCd*/ and smc.kokyaku_cd = /*kokyakuCd*/9000"
		)
	@Arguments( {"companyCd", "kokyakuCd"})
	public int selSendRirekiCnt(Integer companyCd, Integer kokyakuCd);

	/**
	 * 会社コード、メルマガNoで送信対象を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql("SELECT smc.*,GET_ITEM_NAME(/* HmConst.HCD_SMC_SEND_STS*/'0040000004', smc_send_status) AS smcSendStatusName, " +
			"ko.kya_mail_address AS kyaMailAddress, " +
			"ko.kya_name AS kyaName, " +
			"smg.mg_from_madd AS mgFromMadd, " +
			"smg.mg_from_name AS mgFromName " +
			" FROM " +
			" (((SELECT * FROM send_mg_control WHERE smg_no = /*smgNo*/) smc " +
			" INNER JOIN kokyaku ko ON smc.kokyaku_cd = ko.kokyaku_cd) " +
			" INNER JOIN send_mail_magazine smg ON smc.smg_no = smg.smg_no) " +
			" INNER JOIN mail_magazine mg ON smg.mg_no = mg.mg_no " +
			" WHERE " +
			" smc.company_cd = /*companyCd*/ " +
			" AND smc.smc_send_status != /* HmConst.SMC_SEND_STATUS_FIN*/'1'" +
			" AND smc.smc_send_proc = false" +
			" ORDER BY smc.smg_no,smc.kokyaku_cd" +
			" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
			)
	@Arguments( {"companyCd", "smgNo", "dispCntFrom", "dispCnt"})
	public List<SendMgControlExpDto> selSendTarget(Integer companyCd,Integer kokyakuCd,Integer dispCntFrom,Integer dispCnt);


	/**
	 * 会社コード、メルマガNoで送信対象の件数を取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql("SELECT count(smc.smg_no) " +
			" FROM " +
			" (((SELECT * FROM send_mg_control WHERE smg_no = /*smgNo*/) smc " +
			" INNER JOIN kokyaku ko ON smc.kokyaku_cd = ko.kokyaku_cd) " +
			" INNER JOIN send_mail_magazine smg ON smc.smg_no = smg.smg_no) " +
			" INNER JOIN mail_magazine mg ON smg.mg_no = mg.mg_no " +
			" WHERE " +
			" smc.company_cd = /*companyCd*/ " +
			" AND smc.smc_send_status != /* HmConst.SMC_SEND_STATUS_FIN*/'1'" +
			" AND smc.smc_send_proc = false"
			)
	@Arguments( {"companyCd", "smgNo"})
	public Integer selSendTargetCount(Integer companyCd,Integer kokyakuCd);


	/**
	 * 送信処理ステータス更新
	 * @param smgNo
	 * @param kokyakuCd
	 * @param companyCd
	 * @param sendProc
	 * @return
	 */
	@Sql("UPDATE send_mg_control SET smc_send_proc = /*sendProc*/" +
			" WHERE company_cd = /*companyCd*/" +
			" AND smg_no = /*smgNo*/" +
			"/*IF kokyakuCd!=null*/ AND kokyaku_cd = /*kokyakuCd*/ /*END*/"
			)
	@Arguments( {"smgNo", "kokyakuCd", "companyCd", "sendProc"})
	public int updateSmcSendProc(Integer smgNo, Integer kokyakuCd, Integer companyCd , boolean sendProc);
}
