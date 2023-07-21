package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.ReservationTextManagementDto;

@S2Dao(bean=ReservationTextManagementDto.class)
public interface ReservationTextManagementDao {

	public ReservationTextManagementDto[] selectAll();

	/**
	 * 会員ページ予約受付フラグがtrueの件数を取得する。
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"select count(1) from reservation_text_management " +
		"where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ " +
		"and kaiin_page_reservation_flag = true"
	)
	@Arguments({"companyCd", "officeCd"})
	public int selectCountByKaiinPageReservationFlag(Integer companyCd, Integer officeCd);



	/**
	 * 会員ページ予約受付フラグがtrueの件数を取得する。
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select count(1) from reservation_text_management " +
		"where company_cd = /*companyCd*/ " +
		"and kaiin_page_reservation_flag = true"
	)
	@Arguments({"companyCd"})
	public int selectCountByKaiinPageReservationFlagByCompanyCd(Integer companyCd);


	@Sql(
		"select * from reservation_text_management where company_cd = /*companyCd*/ and office_cd = /*officeCd*/"
	)
	@Arguments({"companyCd", "officeCd"})
	public ReservationTextManagementDto selectById(Integer companyCd, Integer officeCd);


	/**
	 * LiveMembersテキストの更新
	 *
	 * @param reservationTextManagementDto
	 * @return
	 */
	@Sql(
		"UPDATE " +
			"reservation_text_management " +
		"SET " +
			"reservation_calender_page_text = /*reservationTextManagementDto.reservationCalenderPageText*/ " +
            ", reservation_confirmation_page_text = /*reservationTextManagementDto.reservationConfirmationPageText*/ " +
            ", reservation_complete_page_text = /*reservationTextManagementDto.reservationCompletePageText*/ " +
            ", reservation_complete_mail_text_for_customer = /*reservationTextManagementDto.reservationCompleteMailTextForCustomer*/ " +
            ", reservation_complete_mail_text_for_staff = /*reservationTextManagementDto.reservationCompleteMailTextForStaff*/ " +
            ", upd_user = /*reservationTextManagementDto.updUser*/ " +
            ", upd_date = current_timestamp " +
		"WHERE " +
			"company_cd = /*reservationTextManagementDto.companyCd*/ " +
			"AND " +
			"office_cd = /*reservationTextManagementDto.officeCd*/ "
	)
	@Arguments( { "reservationTextManagementDto" } )
	public int updateLiveMembersText(ReservationTextManagementDto reservationTextManagementDto);

	/**
	 * LMトラッキングタグの更新
	 *
	 * @param reservationTextManagementDto
	 * @return
	 */
	@Sql(
		"UPDATE " +
			"reservation_text_management " +
		"SET " +
			"completion_head_tag = /*reservationTextManagementDto.completionHeadTag*/ " +
            ", trucking_head_tag = /*reservationTextManagementDto.truckingHeadTag*/ " +
            ", upd_user = /*reservationTextManagementDto.updUser*/ " +
            ", upd_date = current_timestamp " +
		"WHERE " +
			"company_cd = /*reservationTextManagementDto.companyCd*/ " +
			"AND " +
			"office_cd = /*reservationTextManagementDto.officeCd*/ "
	)
	@Arguments( { "reservationTextManagementDto" } )
	public int updateLiveMembersTruckingTag(ReservationTextManagementDto reservationTextManagementDto);




	/**
	 * 店舗ごとLiveMembersの設定を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"o.of_name, " +
				"o.lm_goods_disp_tax_kbn, " +
				"coalesce(rtm.display_service_time_flg, false) as display_service_time_flg, " +
				"coalesce(rtm.display_service_price_flg, false) as display_service_price_flg, " +
				"rtm.cancel_limit_time_hour, " +
				"rtm.mail_tenpo_name_kbn, " +
				"coalesce(rtm.kaiin_page_reservation_flag, false) as kaiin_page_reservation_flag, " +
				"coalesce(rtm.required_kokyaku_tel, false) as required_kokyaku_tel, " +
				"coalesce(rpc.possible_count, 0) as possible_count, " +
				"coalesce(psm.psm_reservation_impossible_on_time, 0) as psm_reservation_impossible_on_time, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp, " +
				"coalesce(rtm.new_reservation_form_flg, false) as new_reservation_form_flg, " +
				"coalesce(rtm.new_reservation_form_flg, false) as new_reservation_form_flg_col, " +
				"coalesce(rtm.top_login_flg, false) as top_login_flg, " +
				"coalesce(rtm.auto_staff_assign_flg, false) as auto_staff_assign_flg, " +
				"coalesce(rtm.display_history_price_flg, false) as display_history_price_flg " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"reservation_text_management rtm " +
			"ON " +
				"o.office_cd = rtm.office_cd " +
			"AND " +
				"o.company_cd = rtm.company_cd " +

			"left outer join reservation_possible_count rpc " +
			"on (rpc.company_cd = o.company_cd and rpc.office_cd = o.office_cd) " +

			"left outer join pos_system_manage psm " +
			"on (psm.company_cd = o.company_cd and psm.office_cd = o.office_cd) " +

			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY o.of_sort_no, o.office_cd " +
			"OFFSET /*fromCnt*/ LIMIT /*toCnt*/ ")
	@Arguments( { "companyCd", "tenpoGroupNo", "fromCnt", "toCnt"})
	public List<ReservationTextManagementDto> selectByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo,int fromCnt,int toCnt);

	/**
	 * LM 店舗情報を取得する。
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT  company_cd, " +
			"office_cd, " +
			"reg_user, " +
			"reg_date, " +
			"upd_user, " +
			"upd_date, " +
			"push_jizen_tuuchi_flg, " +
			"push_oshirase_update_flg, " +
			"push_baner_update_flg, " +
			"syoukai_main_img_url, " +
			"syoukai_sub_img_url_1, " +
			"syoukai_sub_img_url_2, " +
			"syoukai_sub_img_url_3, " +
			"syoukai_sub_img_url_4, " +
			"syoukai_sub_img_url_5, " +
			"syoukai_eye_catching_img_url, " +
			"syoukai_title, " +
			"syoukai_text, " +
			"syoukai_teikilyuubi_text, " +
			"syoukai_eigiyou_jikan_text, " +
			"syoukai_moyori_eki_text, " +
			"syoukai_map_url, syoukai_access_text, img_baner_img_url " +
		"FROM reservation_text_management " +
		"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ "

		)
	@Arguments({"companyCd", "officeCd"})
	public ReservationTextManagementDto selectTempoSyoukai(Integer companyCd, Integer officeCd);

	/**
	 * LM バナー情報を取得する。
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT " +
			"company_cd, " +
			"office_cd, " +
			"reg_user, " +
			"reg_date, " +
			"upd_user, " +
			"upd_date, " +
			"img_baner_link_url, " +
			"img_baner_img_url, " +
			"text_baner_text,  " +
			"baner_upd_date " +
		"FROM reservation_text_management " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ "
		)
	@Arguments({"companyCd", "officeCd"})
	public ReservationTextManagementDto selectTempoBaner(Integer companyCd, Integer officeCd);

	/**
	 * LM バナー情報を取得する。
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
		"SELECT " +
			"img_baner_link_url, " +
			"img_baner_img_url, " +
			"text_baner_text, " +
			"baner_upd_date, " +
			"o.*, " +
			"psm.psm_raiten_douki, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
		"FROM " +
			"reservation_text_management rtm " +
		"INNER JOIN " +
			"office o " +
			"ON " +
			"rtm.company_cd = o.company_cd " +
		"AND " +
			"rtm.office_cd = o.office_cd " +
		"AND " +
			"rtm.company_cd = /*companyCd*/ " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"o.company_cd = tgm.company_cd " +
		"AND " +
			"o.office_cd = tgm.office_cd " +
		"AND " +
			"tgm.company_cd = /*companyCd*/ " +
		"AND " +
			"tgm.tenpo_group_no =/*tenpoGroupNo*/ " +
		"LEFT JOIN " +
			"pos_system_manage psm " +
		"ON " +
			"o.company_cd = psm.company_cd " +
		"AND " +
			"o.office_cd = psm.office_cd " +
		"AND " +
			"psm.company_cd = /*companyCd*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_BANER_UPDATE_ASC*/ORDER BY COALESCE(baner_upd_date, rtm.reg_date) ASC, o.office_cd ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_BANER_UPDATE_DESC*/ORDER BY COALESCE(baner_upd_date, rtm.reg_date) DESC, o.office_cd DESC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_ASC*/ORDER BY o.of_sort_no ASC, o.office_cd ASC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_DESC*/ORDER BY o.of_sort_no DESC, o.office_cd DESC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_ASC*/ORDER BY o.of_kname ASC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_DESC*/ORDER BY o.of_kname DESC/*END*/ " +
		"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
		)
	@Arguments({"companyCd", "tenpoGroupNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<ReservationTextManagementDto> selectBanerList(Integer companyCd, Integer tenpoGroupNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * LM バナー情報を取得する。
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
		"SELECT " +
			"img_baner_link_url, " +
			"img_baner_img_url, " +
			"text_baner_text, " +
			"baner_upd_date, " +
			"o.*, " +
			"psm.psm_raiten_douki, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
		"FROM " +
			"reservation_text_management rtm " +
		"INNER JOIN " +
			"office o " +
			"ON " +
			"rtm.company_cd = o.company_cd " +
		"AND " +
			"rtm.office_cd = o.office_cd " +
		"AND " +
			"rtm.company_cd = /*companyCd*/ " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"o.company_cd = tgm.company_cd " +
		"AND " +
			"o.office_cd = tgm.office_cd " +
		"AND " +
			"tgm.company_cd = /*companyCd*/ " +
		"AND " +
			"tgm.tenpo_group_no =/*tenpoGroupNo*/ " +
		"LEFT JOIN " +
			"pos_system_manage psm " +
		"ON " +
			"o.company_cd = psm.company_cd " +
		"AND " +
			"o.office_cd = psm.office_cd " +
		"AND " +
			"psm.company_cd = /*companyCd*/ " +
		"ORDER BY o.of_sort_no, o.office_cd "
		)
	@Arguments({"companyCd", "tenpoGroupNo"})
	public List<ReservationTextManagementDto> selectOfficeBanerList(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * LiveMembersアプリ登録店舗一覧取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"rtm.*, " +
				"o.of_name " +
			"FROM " +
				"reservation_text_management rtm " +
			"INNER JOIN " +
				"office o " +
			"ON " +
				"rtm.company_cd = o.company_cd " +
				"AND rtm.office_cd = o.office_cd " +
			"INNER JOIN " +
				"kokyaku_lmapp_office klo " +
			"ON " +
				"klo.kokyaku_cd = /*kokyakuCd*/ " +
				"AND rtm.company_cd = klo.company_cd " +
				"AND rtm.office_cd = klo.office_cd " +
			"WHERE " +
				"rtm.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"klo.disp_order ASC, o.of_sort_no ASC, rtm.office_cd ASC ")
	@Arguments({"companyCd", "kokyakuCd"})
	public List<ReservationTextManagementDto> selectLmappOfficeList(Integer companyCd, Integer kokyakuCd);

	/**
	 * LiveMembersアプリ店舗情報取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"rtm.*, " +
				"o.of_name " +
			"FROM " +
				"reservation_text_management rtm " +
			"INNER JOIN " +
				"office o " +
			"ON " +
				"rtm.company_cd = o.company_cd " +
				"AND rtm.office_cd = o.office_cd " +
			"WHERE " +
				"rtm.company_cd = /*companyCd*/ " +
				"AND rtm.office_cd = /*officeCd*/ ")
	@Arguments({"companyCd", "officeCd"})
	public ReservationTextManagementDto selectLmappOffice(Integer companyCd, Integer officeCd);

	/**
	 * LM 店舗情報を更新する。
	 *
	 * @return
	 */
	@Sql(
		"UPDATE reservation_text_management " +
		   "SET upd_user = /*updUser*/, " +
			   "upd_date = CURRENT_TIMESTAMP, " +
		   	   "push_jizen_tuuchi_flg = /*pushJizenTuuchiFlg*/, " +
		       "push_oshirase_update_flg = /*pushOshiraseUpdateFlg*/, " +
		       "push_baner_update_flg = /*pushBanerUpdateFlg*/, " +
		       "syoukai_main_img_url = /*syoukaiMainImgUrl*/, " +
		       "syoukai_sub_img_url_1 = /*syoukaiSubImgUrl1*/, " +
		       "syoukai_sub_img_url_2 = /*syoukaiSubImgUrl2*/, " +
		       "syoukai_sub_img_url_3 = /*syoukaiSubImgUrl3*/, " +
		       "syoukai_sub_img_url_4 = /*syoukaiSubImgUrl4*/, " +
		       "syoukai_sub_img_url_5 = /*syoukaiSubImgUrl5*/, " +
		       "syoukai_eye_catching_img_url = /*syoukaiEyeCatchingImgUrl*/, " +
		       "syoukai_title = /*syoukaiTitle*/, " +
		       "syoukai_text = /*syoukaiText*/, " +
		       "syoukai_teikilyuubi_text = /*syoukaiTeikilyuubiText*/, " +
		       "syoukai_eigiyou_jikan_text = /*syoukaiEigiyouJikanText*/, " +
		       "syoukai_moyori_eki_text = /*syoukaiMoyoriEkiText*/, " +
		       "syoukai_map_url = /*syoukaiMapUrl*/, " +
		       "syoukai_access_text = /*syoukaiAccessText*/  " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ "
		)
	@Arguments({"updUser", "pushJizenTuuchiFlg", "pushOshiraseUpdateFlg", "pushBanerUpdateFlg", "syoukaiMainImgUrl"
		, "syoukaiSubImgUrl1", "syoukaiSubImgUrl2", "syoukaiSubImgUrl3", "syoukaiSubImgUrl4", "syoukaiSubImgUrl5"
		, "syoukaiEyeCatchingImgUrl", "syoukaiTitle", "syoukaiText", "syoukaiTeikilyuubiText", "syoukaiEigiyouJikanText"
		, "syoukaiMoyoriEkiText", "syoukaiMapUrl", "syoukaiAccessText", "companyCd", "officeCd"})
	public int updateTempoSyoukai(
			String updUser,
			boolean pushJizenTuuchiFlg,
			boolean pushOshiraseUpdateFlg,
			boolean pushBanerUpdateFlg,
			String syoukaiMainImgUrl,
			String syoukaiSubImgUrl1,
			String syoukaiSubImgUrl2,
			String syoukaiSubImgUrl3,
			String syoukaiSubImgUrl4,
			String syoukaiSubImgUrl5,
			String syoukaiEyeCatchingImgUrl,
			String syoukaiTitle,
			String syoukaiText,
			String syoukaiTeikilyuubiText,
			String syoukaiEigiyouJikanText,
			String syoukaiMoyoriEkiText,
			String syoukaiMapUrl,
			String syoukaiAccessText,
			Integer companyCd,
			Integer officeCd);

	/**
	 * LM バナー情報を更新する。
	 *
	 * @return
	 */
	@Sql(
		"UPDATE reservation_text_management " +

		   "SET upd_user = /*updUser*/, " +
			   "upd_date = CURRENT_TIMESTAMP, " +
		       "img_baner_link_url = /*imgBanerLinkUrl*/, " +
		       "img_baner_img_url = /*imgBanerImgUrl*/, " +
		       "text_baner_text = /*textBanerText*/, " +
		       "baner_upd_date =  CURRENT_TIMESTAMP " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ "
		)
	@Arguments({"updUser", "imgBanerLinkUrl", "imgBanerImgUrl", "textBanerText", "companyCd", "officeCd"})
	public int updateTempoBaner(
			String updUser,
			String imgBanerLinkUrl,
			String imgBanerImgUrl,
			String textBanerText,
			Integer companyCd,
			Integer officeCd);
	/**
	 *
	 * @param reservationTextManagementDto
	 * @return
	 */
	public int insert(ReservationTextManagementDto reservationTextManagementDto);

	/**
	 *
	 * @param reservationTextManagementDto
	 * @return
	 */
	public int update(ReservationTextManagementDto reservationTextManagementDto);

	/**
	 * バナーpush通知のダイナミックタスクID更新
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param pushDtaskId
	 * @return
	 */
	@Sql(
		"update reservation_text_management set baner_push_dtask_id = /*pushDtaskId*/ " +
        "where company_cd = /*companyCd*/ " +
        "and office_cd = /*officeCd*/ "
			)
	@Arguments({ "companyCd", "officeCd", "pushDtaskId" })
	public int updateBanerPushDtaskId(Integer companyCd, Integer officeCd, Integer pushDtaskId);

	/**
	 * 店舗ごとLiveMembersの設定を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"rtm.new_reservation_form_flg " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"reservation_text_management rtm " +
			"ON " +
				"o.office_cd = rtm.office_cd " +
			"AND " +
				"o.company_cd = rtm.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY o.of_sort_no, o.office_cd "
		)
	@Arguments( { "companyCd", "tenpoGroupNo"})
	public List<ReservationTextManagementDto> selectListByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 店舗ごとLiveMembersのデジタル診察券設定を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"o.of_name, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp, " +
				"COALESCE(rtm.patient_registration_card_enable, false) AS patient_registration_card_enable, " +
				"rtm.patient_registration_card_img_url " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"reservation_text_management rtm " +
			"ON " +
				"o.office_cd = rtm.office_cd " +
			"AND " +
				"o.company_cd = rtm.company_cd " +

			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY o.of_sort_no, o.office_cd " +
			"/*IF toCnt!=0*/OFFSET /*fromCnt*/ LIMIT /*toCnt*/ /*END*/ ")
	@Arguments( { "companyCd", "tenpoGroupNo", "fromCnt", "toCnt"})
	public List<ReservationTextManagementDto> selectPatientRegistrationCardByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo,int fromCnt,int toCnt);

}
