/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SendEnqControlDto;
import jp.co.groony.hm.dto.SendEnqueteDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=SendEnqControlDto.class)
public interface SendEnqControlDao {

	/**
	 * @return
	 */
	public SendEnqControlDto[] selectAll();

	/**
	 * @param enqNo
	 * @param kokyakuCd
	 * @return
	 */
	@Sql("SELECT * FROM send_enq_control WHERE company_cd = /*companyCd*/ AND enq_no = /*enqNo*/ AND kokyaku_cd = /*kokyakuCd*/")
	@Arguments( { "companyCd", "enqNo", "kokyakuCd" })
	public SendEnqControlDto selectById(Integer companyCd, Integer enqNo, Integer kokyakuCd);

	/**
	 * 回答キーで検索
	 * @return
	 */
	@Sql("SELECT * FROM send_enq_control WHERE company_cd = /*companyCd*/ AND sec_rep_key = /*secRepKey*/")
	@Arguments( {"companyCd", "secRepKey"})
	public List<SendEnqControlDto> selectBySecRepkey(Integer companyCd, String secRepKey);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(SendEnqControlDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SendEnqControlDto dto);

	/**
	 * 送信ステータスと送信メールアドレスと送信日時の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_enq_control SET sec_message_id=/*secMessageId*/, sec_send_status=/*secSendStatus*/, sec_mail_address=/*secMailAddress*/, sec_send_datetime=CURRENT_TIMESTAMP, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ AND enq_no=/*enqNo*/ AND kokyaku_cd=/*kokyakuCd*/")
	@Arguments( {"companyCd", "enqNo", "kokyakuCd", "secSendStatus", "secMailAddress", "secMessageId", "updUser"})
	public int updateSecSendStatus(Integer companyCd, Integer enqNo, Integer kokyakuCd, String secSendStatus, String secMailAddress, String secMessageId, String updUser);

	/**
	 * MESSAGE-ID、メールアドレスによるステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_enq_control SET sec_send_status=/*secSendStatus*/, upd_user=/*updUser*/ WHERE sec_message_id=/*secMessageId*/ AND sec_mail_address=/*secMailAddress*/")
	@Arguments( {"secSendStatus", "secMailAddress", "secMessageId", "updUser"})
	public int updateSecSendStatusByMessageId(String secSendStatus, String secMailAddress, String secMessageId, String updUser);

	/**
	 * MESSAGE-IDから参照
	 * @param secMailAddress
	 * @param secMessageId
	 * @return
	 */
	@Sql("SELECT * from send_enq_control where sec_message_id=/*secMessageId*/ AND sec_mail_address=/*secMailAddress*/")
	@Arguments( { "secMailAddress", "secMessageId" })
	public SendEnqControlDto selectByMessageId(String secMailAddress, String secMessageId);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SendEnqControlDto dto);


	public static final String enqSelectInsert_Column = "INSERT INTO send_enq_control(" +
            " enq_no" +
            ", kokyaku_cd " +
            ", company_cd " +
            ", sec_send_status " +
            ", reg_user " +
            ", reg_date " +
            ", upd_user " +
            ", upd_date " +
            ", sec_rep_key )";

	/**
	 * アンケート通知メール配信対象顧客を生成
	 * @param pEnqNo
	 * @param senqDto
	 * @param kokyakuCdList
	 * @return
	 */
	@Sql(enqSelectInsert_Column+
			" SELECT " +
			" /*enqNo*/" +
			",ko1.kokyaku_cd" +
			",ko1.company_cd" +
			",'"+HmConst.SEC_SEND_STATUS_YET+"'" +
			",'"+HmConst.BATCH_SYSTEM_USERID+"'" +
			",current_timestamp" +
			",'"+HmConst.BATCH_SYSTEM_USERID+"'" +
			",current_timestamp" +
			",/*enqNo*/ || ko1.kya_mail_address" +
			" FROM" +
	" kokyaku ko1" +
	" LEFT OUTER JOIN (SELECT * FROM send_enq_control WHERE enq_no = /*senqDto.enqNo*/89) sec ON ko1.kokyaku_cd = sec.kokyaku_cd" +
	" /*IF senqDto.senqTargetKyaKanriGrp != null*/" +
	" JOIN (SELECT kokyaku_cd FROM kokyaku_kanri_group_link	WHERE kokyaku_group_code = /*senqDto.senqTargetKyaKanriGrp*/) kyagrp ON ko1.kokyaku_cd = kyagrp.kokyaku_cd" +
	" /*END*/" +
	" WHERE"+
	" ko1.company_cd = /*senqDto.companyCd*/1" +
	" AND ko1.enq_flg IS TRUE" +
	" AND ko1.kya_mail_address IS NOT NULL"+
	" AND sec.kokyaku_cd IS NULL"+
	" /*IF senqDto.senqTargetKokbn!=null*/AND ko1.kya_kbn = /*senqDto.senqTargetKokbn*/'1'/*END*/"+
	" /*IF senqDto.senqTargetTadd!=null*/AND ko1.mak_kbn = /*senqDto.senqTargetTadd*/'1'/*END*/" +
	" /*IF senqDto.senqTargetSex!=null*/AND ko1.kya_sex = /*senqDto.senqTargetSex*/'1'/*END*/"+
	" /*IF senqDto.senqTargetArea!=null*/AND ko1.kya_add_cd = /*senqDto.senqTargetArea*/'1'/*END*/" +
	" /*IF senqDto.senqTargetJob!=null*/AND ko1.kya_syokugyo_cd = /*senqDto.senqTargetJob*/'1'/*END*/" +
	" /*IF senqDto.senqTargetGene!=null*/AND ko1.kya_nendai = /*senqDto.senqTargetGene*/'1'/*END*/" +
	" /*IF kokyakuCdList != null*/ AND ko1.kokyaku_cd IN /*kokyakuCdList*/(1)/*END*/" +
	" EXCEPT" +
		" SELECT ko2.* FROM" +
		" (SELECT * FROM senq_exception WHERE enq_no = /*senqDto.enqNo*/89) see INNER JOIN kokyaku ko2 ON see.kokyaku_cd = ko2.kokyaku_cd"
			)
	@Arguments( { "enqNo", "senqDto", "kokyakuCdList" })
	public int insertSenqKokyaku(Integer enqNo, SendEnqueteDto senqDto, List<Integer> kokyakuCdList);


	/**
	 * アンケート通知メール配信対象顧客を生成
	 * @param companyCd
	 * @param enqNo
	 * @param maddNullExceptFlg
	 * @param schEnqFlg
	 * @param addDspSize
	 * @param secRegExpFlg
	 * @param sortType
	 * @return
	 */
	@Sql(enqSelectInsert_Column+
			" SELECT" +
			" /*enqNo*/" +
			",ko.kokyaku_cd" +
			",ko.company_cd" +
			",'"+HmConst.SEC_SEND_STATUS_YET+"'" +
			",'"+HmConst.BATCH_SYSTEM_USERID+"'" +
			",current_timestamp" +
			",'"+HmConst.BATCH_SYSTEM_USERID+"'" +
			",current_timestamp" +
			",/*enqNo*/ || ko.kya_mail_address" +
			" FROM" +
			" (send_enq_kokyaku sek INNER JOIN kokyaku ko ON sek.kokyaku_cd = ko.kokyaku_cd)" +
			" LEFT OUTER JOIN (SELECT * FROM send_enq_control WHERE enq_no = /*enqNo*/89) sec ON sek.enq_no = sec.enq_no AND sek.kokyaku_cd = sec.kokyaku_cd" +
			" WHERE" +
			" /*IF companyCd!=null*/sek.company_cd = /*companyCd*/ and sek.enq_no = /*enqNo*/89/*END*/" +
			" /*IF maddNullExceptFlg==true*/AND (ko.kya_mail_address IS NOT NULL)/*END*/" +
			" /*IF schEnqFlg=='true' */AND (ko.enq_flg IS TRUE)/*END*/" +
			" /*IF schEnqFlg=='false' */AND (ko.enq_flg IS FALSE)/*END*/" +
			" /*IF secRegExpFlg==true */AND (sec.kokyaku_cd IS NULL)/*END*/" +
			" /*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_ASC*/ORDER BY ko.kya_mail_address ASC, ko.reg_date ASC/*END*/" +
			" /*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_DESC*/ORDER BY ko.kya_mail_address DESC, ko.reg_date ASC/*END*/")
	@Arguments( { "companyCd", "enqNo", "maddNullExceptFlg", "schEnqFlg", "addDspSize", "secRegExpFlg", "sortType" })
	public int insertSenqIndividualKokyaku( Integer companyCd, Integer enqNo, boolean maddNullExceptFlg, String schEnqFlg, Integer addDspSize, boolean secRegExpFlg, String sortType);


	/**
	 * アンケート通知メール配信対象件数を取得
	 * @param companyCd
	 * @param enqNo
	 * @return
	 */
	@Sql("SELECT" +
			" COUNT(enq_no)" +
			" FROM send_enq_control" +
			" WHERE company_cd = /*companyCd*/" +
			" AND enq_no  = /*enqNo*/"+
			" AND sec_send_status = '"+HmConst.SEC_SEND_STATUS_YET+"'"
			)
	@Arguments( { "companyCd", "enqNo" })
	public int selectSendTargetCount(Integer companyCd, Integer enqNo);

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
	public void updateEnqSendProc(Integer enqNo, Integer kokyakuCd, Integer companyCd, boolean sendProc);

}
