package jp.co.groony.hm.dao;

import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.StepSendMailMagazineDto;

/**
 * ステップメール
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=StepSendMailMagazineDto.class)
public interface StepSendMailMagazineDao {


	/**
	 * PKEY検索
	 *
	 * @param companyCd
	 * @param stmgNo
	 * @return
	 */
	@Sql(
        "SELECT " +
        "stmg.*, " +
        "GET_ITEM_NAME('0000000011'/* HmConst.HCD_SEND_STATUS*/, stmg_send_status) AS stmgSendStatusName " +
        "FROM " +
        "step_send_mail_magazine stmg " +
        "WHERE " +
        "stmg.company_cd = /*companyCd*/ AND stmg.stmg_no = /*stmgNo*/3"

	)
	@Arguments({ "companyCd", "stmgNo" })
	public StepSendMailMagazineDto selectById(Integer companyCd, Integer stmgNo);

	/**
	 *
	 * @param stepSendMailMagazineDto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("stmgNo")
	public int insert(StepSendMailMagazineDto stepSendMailMagazineDto);

	/**
	 *
	 * @param stepSendMailMagazineDto
	 * @return
	 */
	public int update(StepSendMailMagazineDto stepSendMailMagazineDto);

	/**
	 *
	 * @param stepSendMailMagazineDto
	 * @return
	 */
	public int delete(StepSendMailMagazineDto stepSendMailMagazineDto);

	/**
	 * メルマガ本文、フッターの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE step_send_mail_magazine SET stmg_text=/*smgText*/, stmg_footer=/*smgFooter*/ WHERE company_cd=/*companyCd*/ and stmg_no=/*smgNo*/")
	@Arguments( {"companyCd", "smgNo", "smgText", "smgFooter"})
	public int updateTextAndFooter(Integer companyCd, Integer smgNo, String smgText, String smgFooter);

	/**
	 * ステップメールコードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('step_send_mail_magazine_stmg_no_seq') AS SEQ")
	public Integer getCurrvalStmgNoSeq();

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@Sql(
        "SELECT " +
        "	count(m.stmg_no) " +
        "FROM " +
        "	step_send_mail_magazine m " +
        "/*BEGIN*/ " +
        "/*IF isLimitedDisplayKokyaku1*/" +
        "	INNER JOIN ( SELECT DISTINCT " +
        "	                    u2.company_cd " +
        "	                  , u2.ha_user_id " +
        "	               FROM hansoku_user u1 " +
        "	              INNER JOIN tenpo_group_mapping m1 " +
        "	                 ON m1.company_cd = u1.company_cd " +
        "	                AND m1.tenpo_group_no = u1.tenpo_group_no " +
        "	              INNER JOIN tenpo_group_mapping m2 " +
        "	                 ON m2.company_cd = m1.company_cd " +
        "	                AND m2.office_cd = m1.office_cd " +
        "	              INNER JOIN hansoku_user u2 " +
        "	                 ON u2.company_cd = m2.company_cd " +
        "	                AND u2.tenpo_group_no = m2.tenpo_group_no " +
        "	              INNER JOIN tenpo_group tg " +
        "	                 ON tg.company_cd = u2.company_cd " +
        "	                AND tg.tenpo_group_no = u2.tenpo_group_no " +
        "	              WHERE u1.company_cd = /*companyCd*/ " +
        "	                AND u1.ha_user_id = /*haUserId*/ " +
        "	                AND (tg.tenpo_group_kbn IS NULL OR tg.tenpo_group_kbn = '1') " +
        "	           ) u " +
        "	   ON m.company_cd = u.company_cd " +
        "	  AND m.upd_user = u.ha_user_id " +
        "/*END*/" +
        "WHERE " +
        "m.stmg_delflg != true and " +
        "/*IF companyCd!=null*/m.company_cd = /*companyCd*/1/*END*/ " +
        "/*IF schSmgTitle!=null*/AND m.stmg_title LIKE '%' || /*schSmgTitle*/'a' || '%'/*END*/ " +
        "/*IF schSmgSendStatus!=null*/AND m.stmg_send_status = /*schSmgSendStatus*/'1'/*END*/ " +
        "/*IF schStmgOfficeCd!=null*/AND m.office_cd = /*schStmgOfficeCd*/1/*END*/ " +
        "/*IF permitOfficeCdList!=null*/AND m.office_cd in /*permitOfficeCdList*/(1)/*END*/ " +
        "/*END*/"
	)
	@Arguments( {"companyCd", "schSmgTitle", "schSmgSendStatus", "schStmgOfficeCd", "permitOfficeCdList", "isLimitedDisplayKokyaku1", "haUserId"})
	public int selCntBySchKey(Integer companyCd, String schSmgTitle, String schSmgSendStatus, Integer schStmgOfficeCd, List<Integer> permitOfficeCdList, boolean isLimitedDisplayKokyaku1, String haUserId);

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@Sql(
        "SELECT " +
        "	stmg.*, " +
        "	us.ha_user_name as upd_user_name, " +
        "	COALESCE(office.of_s_name,  office.of_name) AS of_name, " +
        "	goods.gds_goods_name as gds_goods_name, " +
        "	GET_ITEM_NAME('0000000011'/* HmConst.HCD_SEND_STATUS*/, stmg_send_status) AS stmgSendStatusName, " +
        "	CASE " +
        "		WHEN stmg_send_datetime IS NULL THEN TO_TIMESTAMP('19700101','YYYYMMDD') " +
        "		ELSE stmg_send_datetime " +
        "	END AS stmg_send_date_forsort " +
        "FROM " +
        "	step_send_mail_magazine stmg " +
        "	left outer join hansoku_user us " +
        "	on (stmg.company_cd = us.company_cd and stmg.upd_user = us.ha_user_id) " +
        "	left outer join office " +
        "	on (stmg.company_cd = office.company_cd and stmg.office_cd = office.office_cd) " +
        "	left outer join goods " +
        "	on (stmg.company_cd = goods.company_cd and stmg.stmg_goods_id = goods.gds_goods_id) " +
        "/*BEGIN*/ " +
        "/*IF isLimitedDisplayKokyaku1*/" +
        "	INNER JOIN ( SELECT DISTINCT " +
        "	                    u2.company_cd " +
        "	                  , u2.ha_user_id " +
        "	               FROM hansoku_user u1 " +
        "	              INNER JOIN tenpo_group_mapping m1 " +
        "	                 ON m1.company_cd = u1.company_cd " +
        "	                AND m1.tenpo_group_no = u1.tenpo_group_no " +
        "	              INNER JOIN tenpo_group_mapping m2 " +
        "	                 ON m2.company_cd = m1.company_cd " +
        "	                AND m2.office_cd = m1.office_cd " +
        "	              INNER JOIN hansoku_user u2 " +
        "	                 ON u2.company_cd = m2.company_cd " +
        "	                AND u2.tenpo_group_no = m2.tenpo_group_no " +
        "	              INNER JOIN tenpo_group tg " +
        "	                 ON tg.company_cd = u2.company_cd " +
        "	                AND tg.tenpo_group_no = u2.tenpo_group_no " +
        "	              WHERE u1.company_cd = /*companyCd*/ " +
        "	                AND u1.ha_user_id = /*haUserId*/ " +
        "	                AND (tg.tenpo_group_kbn IS NULL OR tg.tenpo_group_kbn = '1') " +
        "	           ) u " +
        "	   ON stmg.company_cd = u.company_cd " +
        "	  AND stmg.upd_user = u.ha_user_id " +
        "/*END*/" +
        "WHERE " +
        "stmg.stmg_delflg != true and " +
        "/*IF companyCd!=null*/stmg.company_cd = /*companyCd*/1/*END*/ " +
        "/*IF schSmgTitle!=null*/AND stmg_title LIKE '%' || /*schSmgTitle*/'a' || '%'/*END*/ " +
        "/*IF schSmgSendStatus!=null*/AND stmg_send_status = /*schSmgSendStatus*/'1'/*END*/ " +
        "/*IF schStmgOfficeCd!=null*/AND stmg.office_cd = /*schStmgOfficeCd*/1/*END*/ " +
        "/*IF permitOfficeCdList!=null*/AND stmg.office_cd in /*permitOfficeCdList*/(1)/*END*/ " +
        "/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_SENDDATE_ASC*/ ORDER BY stmg_send_date_forsort ASC, stmg.reg_date desc/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_SENDDATE_DESC*/ ORDER BY stmg_send_date_forsort DESC, stmg.reg_date desc/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_TITLE_ASC*/ ORDER BY stmg_title ASC, stmg.reg_date desc/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_TITLE_DESC*/ ORDER BY stmg_title DESC, stmg.reg_date desc/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_ITEM_CD_ASC*/ ORDER BY stmg_step_item_cd ASC, goods.gds_goods_name ASC, stmg.reg_date desc/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_ITEM_CD_DESC*/ ORDER BY stmg_step_item_cd DESC, goods.gds_goods_name ASC, stmg.reg_date desc/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_ASC*/ ORDER BY office.of_sort_no ASC, office.office_cd ASC, stmg.reg_date desc/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_DESC*/ ORDER BY office.of_sort_no DESC, office.office_cd DESC, stmg.reg_date desc/*END*/ " +
        "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "companyCd", "schSmgTitle", "schSmgSendStatus", "schStmgOfficeCd", "permitOfficeCdList", "isLimitedDisplayKokyaku1", "haUserId", "sortType", "dispCntFrom", "dispCnt" })
	public List<StepSendMailMagazineDto> selPageBySchKey(Integer companyCd, String schSmgTitle, String schSmgSendStatus, Integer schStmgOfficeCd, List<Integer> permitOfficeCdList, boolean isLimitedDisplayKokyaku1, String haUserId, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 店舗に紐付くステップメール項目ごとの件数を取得
	 * @return
	 */
	@Sql(
        "select count(1), stmg_step_item_cd from step_send_mail_magazine where stmg_delflg != true and company_cd = /*companyCd*/ and office_cd = /*officeCd*/ " +
        "group by stmg_step_item_cd"
	)
	@Arguments( { "companyCd", "officeCd" })
	public List<Map> selectStepItemCntByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 配信メルマガ-削除フラグの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE step_send_mail_magazine SET stmg_delflg=/*stmgDelFlg*/, upd_user=/*updUser*/ WHERE company_cd=/*companyCd*/ AND stmg_no=/*stmgNo*/")
	@Arguments( {"companyCd", "stmgNo", "stmgDelFlg", "updUser"})
	public int updateStmgDelFlg(Integer companyCd, Integer stmgNo, boolean stmgDelFlg, String updUser);

	/**
	 * 削除対象のステップメール一覧を取得
	 *
	 * 会社コードを条件に含まないのでバッチ処理以外は使わない
	 * @param
	 * @return
	 */
	@Sql(
        "SELECT * " +
        "FROM step_send_mail_magazine " +
        "WHERE " +
        "stmg_delflg IS TRUE "
	)
	public List<StepSendMailMagazineDto> selectByDelTarget();

	/**
	 * 誕生月ステップメールを取得
	 *
	 * @param
	 * @return
	 */
	@Sql(
        "select * from step_send_mail_magazine where stmg_step_item_cd = /*stmgStepItemCd*/ and stmg_delflg != true and stmg_send_status != '7' order by company_cd, office_cd"
	)
	@Arguments( {"stmgStepItemCd"})
	public List<StepSendMailMagazineDto> selectByStepItemCd(Integer stmgStepItemCd);

	/**
	 * 配信メルマガ-配信ステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE step_send_mail_magazine SET stmg_send_status=/*stmgSendStatus*/ WHERE company_cd=/*companyCd*/ AND stmg_no=/*stmgNo*/")
	@Arguments( {"companyCd", "stmgNo", "stmgSendStatus"})
	public int updateStmgSendStatus(Integer companyCd, Integer stmgNo, String stmgSendStatus);

	/**
	 * 配信メルマガ-送信エラー件数の更新（インクリメント）
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE step_send_mail_magazine SET stmg_send_errcnt=stmg_send_errcnt+1 WHERE company_cd=/*companyCd*/ and stmg_no=/*stmgNo*/")
	@Arguments( {"companyCd", "stmgNo"})
	public int updateInclimentSmgSendErrCnt(Integer companyCd, Integer stmgNo);

	/**
	 * お知らせ更新
	 * @param companyCd
	 * @param stmgNo
	 * @param stmgOshiraseTitle
	 * @param stmgOshiraseText
	 * @param stmgOshiraseToukouOfficeCd
	 * @param stmgOshiraseToukouOfficeName
	 * @param stmgOshiraseToukouUserId
	 * @param stmgOshiraseToukouUserName
	 * @param stmgOshiraseEyeCatchingImgUrl
	 * @return
	 */
	@Sql(	"UPDATE " +
				"step_send_mail_magazine " +
			"SET " +
				"stmg_oshirase_flag = /*stmgOshiraseFlag*/, " +
				"stmg_oshirase_title = /*stmgOshiraseTitle*/ , " +
				"stmg_oshirase_text = /*stmgOshiraseText*/ , " +
				"stmg_oshirase_toukou_office_cd = /*stmgOshiraseToukouOfficeCd*/ , " +
				"stmg_oshirase_toukou_office_name = /*stmgOshiraseToukouOfficeName*/ , " +
				"stmg_oshirase_toukou_user_id = /*stmgOshiraseToukouUserId*/ , " +
				"stmg_oshirase_toukou_user_name = /*stmgOshiraseToukouUserName*/ , " +
				"stmg_oshirase_eye_catching_img_url = /*stmgOshiraseEyeCatchingImgUrl*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND stmg_no = /*stmgNo*/")
	@Arguments({"companyCd", "stmgNo", "stmgOshiraseFlag", "stmgOshiraseTitle", "stmgOshiraseText", "stmgOshiraseToukouOfficeCd", "stmgOshiraseToukouOfficeName", "stmgOshiraseToukouUserId", "stmgOshiraseToukouUserName", "stmgOshiraseEyeCatchingImgUrl"})
	public int updateOshirase(Integer companyCd, Integer stmgNo,
			boolean stmgOshiraseFlag, String stmgOshiraseTitle, String stmgOshiraseText,
			Integer stmgOshiraseToukouOfficeCd, String stmgOshiraseToukouOfficeName,
			String stmgOshiraseToukouUserId, String stmgOshiraseToukouUserName, String stmgOshiraseEyeCatchingImgUrl);

}
