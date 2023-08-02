package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;

/**
 * 顧客LiveMembersアプリ登録情報DAO
 * @author shirokawa
 */
@S2Dao(bean=KokyakuLmappRegistrationDto.class)
public interface KokyakuLmappRegistrationDao {

	/**
	 * @return
	 */
	public KokyakuLmappRegistrationDto[] selectAll();

	/**
	 * 主キーで検索
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param appPassword
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"kokyaku_lmapp_registration " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ " +
				"AND app_password = /*appPassword*/ ")
	@Arguments({ "companyCd", "officeCd", "kokyakuCd", "appPassword" })
	public KokyakuLmappRegistrationDto selectById(Integer companyCd, Integer officeCd, Integer kokyakuCd, String appPassword);

	/**
	 * 主キーで検索(削除フラグがtrueになっているものは除く)
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param appPassword
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"kokyaku_lmapp_registration " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ " +
				"AND app_password = /*appPassword*/ " +
				"AND NOT delete_flag " )
	@Arguments({ "companyCd", "officeCd", "kokyakuCd", "appPassword" })
	public KokyakuLmappRegistrationDto selectByIdExcludeDeleteFlag(Integer companyCd, Integer officeCd, Integer kokyakuCd, String appPassword);

	/**
	 * 顧客コードで検索
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"klr.*, " +
				"o.of_name " +
			"FROM " +
				"kokyaku_lmapp_registration klr " +
			"LEFT JOIN " +
				"office o " +
			"ON " +
				"klr.company_cd = o.company_cd " +
				"AND klr.office_cd = o.office_cd " +
			"WHERE " +
				"klr.company_cd = /*companyCd*/ " +
				"AND klr.kokyaku_cd = /*kokyakuCd*/ " +
				"AND NOT klr.delete_flag " )
	@Arguments({"companyCd", "kokyakuCd"})
	public List<KokyakuLmappRegistrationDto> selectByKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * アプリ状態区分:利用中を店舗コードと顧客コードで検索
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"kokyaku_lmapp_registration " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ " +
				"AND NOT delete_flag " +
				"AND app_status_kbn = '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "' ")
	@Arguments({"companyCd", "officeCd", "kokyakuCd"})
	public List<KokyakuLmappRegistrationDto> selectUseByOfficeCdKokyakuCd(Integer companyCd, Integer officeCd, Integer kokyakuCd);

	/**
	 * アプリ状態区分:利用中を店舗コードで取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"kokyaku_lmapp_registration klr " +
			"WHERE " +
				"klr.company_cd = /*companyCd*/ " +
				"AND klr.office_cd = /*officeCd*/ " +
				"AND NOT klr.delete_flag " +
				"AND klr.app_status_kbn = '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "' " +
				"AND EXISTS(" + 
					"SELECT " + 
						"1 " +
					"FROM " + 
						"kokyaku k " +
					"WHERE " + 
					"klr.company_cd = k.company_cd " +
					"AND klr.kokyaku_cd = k.kokyaku_cd " + 
					"AND k.lmapp_push_flg" +
				") " +
			"ORDER BY company_cd, office_cd, kokyaku_cd, app_password " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({"companyCd", "officeCd", "dispCntFrom", "dispCnt"})
	public List<KokyakuLmappRegistrationDto> selectUseByOfficeCd(Integer companyCd, Integer officeCd, int dispCntFrom, int dispCnt);

	/**
	 * アプリ状態区分:利用中を店舗コードとお知らせIDで取得
	 * @param companyCd
	 * @param officeCd
	 * @param reservationOshiraseId
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(	"SELECT " +
				"klr.* " +
			"FROM " +
				"kokyaku_lmapp_registration klr " +
			"INNER JOIN " +
				"reservation_oshirase_kokyaku rok " +
			"ON " +
				"klr.company_cd = rok.company_cd " +
				"AND klr.kokyaku_cd = rok.kokyaku_cd " +
				"AND rok.reservation_oshirase_id = /*reservationOshiraseId*/ " +
			"WHERE " +
				"klr.company_cd = /*companyCd*/ " +
				"AND klr.office_cd = /*officeCd*/ " +
				"AND NOT klr.delete_flag " +
				"AND klr.app_status_kbn = '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "' " +
				"AND EXISTS(" + 
					"SELECT " + 
						"1 " +
					"FROM " + 
						"kokyaku k " +
					"WHERE " + 
					"klr.company_cd = k.company_cd " +
					"AND klr.kokyaku_cd = k.kokyaku_cd " + 
					"AND k.lmapp_push_flg" +
				") " +
			"ORDER BY klr.company_cd, klr.office_cd, klr.kokyaku_cd, klr.app_password " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({"companyCd", "officeCd", "reservationOshiraseId", "dispCntFrom", "dispCnt"})
	public List<KokyakuLmappRegistrationDto> selectUseByOfficeCdOshiraseId(Integer companyCd, Integer officeCd, Integer reservationOshiraseId, int dispCntFrom, int dispCnt);

	/**
	 * ステップメール番号,配信日時で検索
	 * @param companyCd
	 * @param stmgNo
	 * @param stmgSendDatetime
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(	"SELECT " +
				"klr.* " +
			"FROM " +
				"kokyaku_lmapp_registration klr " +
			"INNER JOIN " +
				"step_oshirase_delivery sod " +
			"ON " +
				"sod.company_cd = /*companyCd*/ " +
				"AND sod.stmg_no = /*stmgNo*/ " +
				"AND sod.stmg_send_datetime = /*stmgSendDatetime*/ " +
				"AND klr.company_cd = sod.company_cd " +
				"AND klr.kokyaku_cd = sod.kokyaku_cd " +
			"INNER JOIN " +
				"step_send_mail_magazine ssmm " +
			"ON " +
				"sod.stmg_no = ssmm.stmg_no " +
				"AND klr.company_cd = ssmm.company_cd " +
				"AND klr.office_cd = ssmm.office_cd " +
			"WHERE " +
			"klr.company_cd = /*companyCd*/ " +
			"AND EXISTS(" + 
				"SELECT " + 
					"1 " +
				"FROM " + 
					"kokyaku k " +
				"WHERE " + 
				"klr.company_cd = k.company_cd " +
				"AND klr.kokyaku_cd = k.kokyaku_cd " + 
				"AND k.lmapp_push_flg" +
			") " +
			"ORDER BY " +
				"sod.company_cd, sod.stmg_no, sod.stmg_send_datetime, sod.kokyaku_cd, ssmm.office_cd, klr.app_password " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ")
	@Arguments({"companyCd", "stmgNo", "stmgSendDatetime", "dispCntFrom", "dispCnt"})
	public List<KokyakuLmappRegistrationDto> selectSteposhiraseByStmgNoStmgSendDatetime(Integer companyCd, Integer stmgNo, Timestamp stmgSendDatetime, int dispCntFrom, int dispCnt);

	/**
	 * 該当顧客にアプリ状態区分が利用中のデータが存在するか？
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"kokyaku_lmapp_registration klr " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND office_cd = /*officeCd*/ " +
						"AND kokyaku_cd = /*kokyakuCd*/ " +
						"AND NOT delete_flag " +
						"AND app_status_kbn = '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "' " +
				") ")
	@Arguments({"companyCd", "officeCd", "kokyakuCd"})
	public boolean selectCheckKokyaku(Integer companyCd, Integer officeCd, Integer kokyakuCd);

	/**
	 * 顧客コードからアプリ状態区分が利用中又は要認証のデータが存在するか？
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"kokyaku_lmapp_registration " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND kokyaku_cd = /*kokyakuCd*/ " +
						"AND app_status_kbn IN ('" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "', '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_AUTH + "') " +
						"AND NOT delete_flag " +
				") ")
	@Arguments({"companyCd", "kokyakuCd"})
	public boolean selectExistsAppStatusKbnUseAuthByKokyaku(Integer companyCd, Integer kokyakuCd);

	/**
	 * @param kokyakuLmappRegistrationDto
	 * @return
	 */
	public int insert(KokyakuLmappRegistrationDto kokyakuLmappRegistrationDto);

	/**
	 * @param kokyakuLmappRegistrationDto
	 * @return
	 */
	public int update(KokyakuLmappRegistrationDto kokyakuLmappRegistrationDto);

	/**
	 * 最終利用情報を更新する
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param appPassword
	 * @param userId
	 * @param lastUseDate
	 * @param fcmToken
	 * @return
	 */
	@Sql(	" UPDATE " +
				" kokyaku_lmapp_registration " +
			" SET " +
				" upd_user = /*userId*/ " +
				" ,upd_date = current_timestamp " +
				" ,last_use_date = /*lastUseDate*/ " +
				" /*IF fcmToken!=null*/ ,fcm_token = /*fcmToken*/ /*END*/ " +
			" WHERE " +
				" company_cd = /*companyCd*/ " +
				" AND office_cd = /*officeCd*/ " +
				" AND kokyaku_cd = /*kokyakuCd*/ " +
				" AND app_password = /*appPassword*/ ")
	@Arguments({"companyCd", "officeCd", "kokyakuCd", "appPassword", "userId", "lastUseDate", "fcmToken"})
	public int updateLastUse(Integer companyCd, Integer officeCd, Integer kokyakuCd, String appPassword, String userId, Timestamp lastUseDate, String fcmToken );


	/**
	 * アプリ状態区分を更新する
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param appPassword
	 * @param appStatusKbn
	 * @param userId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"kokyaku_lmapp_registration " +
			"SET " +
				"app_status_kbn = /*appStatusKbn*/, " +
				"upd_user = /*userId*/, " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ " +
				"AND app_password = /*appPassword*/ ")
	@Arguments({"companyCd", "officeCd", "kokyakuCd", "appPassword", "appStatusKbn", "userId"})
	public int updateAppStatusKbn(Integer companyCd, Integer officeCd, Integer kokyakuCd, String appPassword, String appStatusKbn, String userId);

	/**
	 * 削除フラグをtrueに更新する
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param appPassword
	 * @param userId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"kokyaku_lmapp_registration " +
			"SET " +
				"delete_flag = true, " +
				"upd_user = /*userId*/, " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ " +
				"AND app_password = /*appPassword*/ ")
	@Arguments({"companyCd", "officeCd", "kokyakuCd", "appPassword", "userId"})
	public int updateLogicalDelete(Integer companyCd, Integer officeCd, Integer kokyakuCd, String appPassword, String userId);

	/**
	 * 顧客コードからアプリ状態区分が利用中又は要認証のデータを制限中に更新する
	 * @param companyCd
	 * @param kokyakuCd
	 * @param userId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"kokyaku_lmapp_registration " +
			"SET " +
				"app_status_kbn = '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_RESTRICT + "', " +
				"upd_user = /*userId*/, " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ " +
				"AND app_status_kbn IN ('" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "', '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_AUTH + "') " +
				"AND NOT delete_flag ")
	@Arguments({"companyCd", "kokyakuCd", "userId"})
	public int updateAppStatusKbnRestrictByKokyakuCd(Integer companyCd, Integer kokyakuCd, String userId);

	/**
	 * @param kokyakuLmappRegistrationDto
	 * @return
	 */
	public int delete(KokyakuLmappRegistrationDto kokyakuLmappRegistrationDto);

	/**
	 * 顧客コードで登録情報と店舗一覧の件数取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"count(1) " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"kokyaku_lmapp_registration klr " +
			"ON " +
				"klr.company_cd = o.company_cd " +
				"AND klr.office_cd = o.office_cd " +
				"AND klr.kokyaku_cd = /*kokyakuCd*/ " +
				"AND NOT klr.delete_flag " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ ")
	@Arguments({"companyCd", "kokyakuCd"})
	public int selectCntRegistKokyakuAndTenpo(Integer companyCd, Integer kokyakuCd);

	/**
	 * 顧客コードで登録情報と店舗一覧取得。
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"klr.company_cd, o.office_cd, /*kokyakuCd*/ AS kokyaku_cd, klr.app_password, klr.app_status_kbn,  " +
				"klr.app_model_info, klr.fcm_token, klr.sign_up_date, klr.last_use_date, klr.delete_flag,  " +
				"klr.reg_user, klr.reg_date, klr.upd_user, klr.upd_date, " +
				"o.of_name, " +
				"coalesce(hm.item_name, klr.app_model_info) AS app_model_info_disp " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"kokyaku_lmapp_registration klr " +
			"ON " +
				"klr.company_cd = o.company_cd " +
				"AND klr.office_cd = o.office_cd " +
				"AND klr.kokyaku_cd = /*kokyakuCd*/ " +
				"AND NOT klr.delete_flag " +
			"LEFT JOIN " +
				"hanyou_mast hm " +
			"ON " +
				"hm.hanyou_cd = '" + HmConst.HCD_IOS_DEVICE_NAME + "' " +
				"AND klr.app_model_info = hm.item_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
	        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LMAPP_STATUS_ASC*/ORDER BY app_status_kbn ASC NULLS LAST, office_cd ASC/*END*/ " +
	        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LMAPP_STATUS_DESC*/ORDER BY app_status_kbn DESC NULLS LAST, office_cd ASC/*END*/ " +
	        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_ASC*/ORDER BY of_name ASC, office_cd ASC/*END*/ " +
	        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_DESC*/ORDER BY of_name DESC, office_cd ASC/*END*/ " +
	        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LMAPP_REG_DATE_ASC*/ORDER BY sign_up_date ASC NULLS LAST, office_cd ASC/*END*/ " +
	        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LMAPP_REG_DATE_DESC*/ORDER BY sign_up_date DESC NULLS LAST, office_cd ASC/*END*/ " +
	        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LMAPP_USE_DATE_ASC*/ORDER BY last_use_date ASC NULLS LAST, office_cd ASC/*END*/ " +
	        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LMAPP_USE_DATE_DESC*/ORDER BY last_use_date DESC NULLS LAST, office_cd ASC/*END*/ " +

			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
		)
	@Arguments({"companyCd", "kokyakuCd", "dispCntFrom", "dispCnt", "sortType"})
	public List<KokyakuLmappRegistrationDto> registKokyakuAndTenpo(Integer companyCd, Integer kokyakuCd, int dispCntFrom, int dispCnt, String sortType);

}
