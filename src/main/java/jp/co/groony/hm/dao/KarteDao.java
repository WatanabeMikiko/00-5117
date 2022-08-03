package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.KarteDto;

/**
 * カルテ情報 DAO
 * @author shirokawa
 */
@S2Dao(bean=KarteDto.class)
public interface KarteDao {

	/**
	 * @return
	 */
	public KarteDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "reservation_cd" })
	public KarteDto selectById(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * カルテ情報取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"r.company_cd, " +
				"r.office_cd, " +
				"r.term_id, " +
				"r.reservation_cd, " +
				"COALESCE(k.image_server_save_flag, true) AS image_server_save_flag, " +
				"k.image_path1, " +
				"k.image_path2, " +
				"k.image_path3, " +
				"k.image_path4, " +
				"k.image_path05, " +
				"k.image_path06, k.image_path07, k.image_path08, k.image_path09, k.image_path10, " +
				"k.image_path11, k.image_path12, k.image_path13, k.image_path14, k.image_path15, " +
				"k.image_path16, k.image_path17, k.image_path18, k.image_path19, k.image_path20, " +
				"k.image_path21, k.image_path22, k.image_path23, k.image_path24, k.image_path25, " +
				"k.image_path26, k.image_path27, k.image_path28, k.image_path29, k.image_path30, " +
				"k.image_path31, k.image_path32, k.image_path33, k.image_path34, k.image_path35, " +
				"k.image_path36, k.image_path37, k.image_path38, k.image_path39, k.image_path40, " +
				"k.image_path41, k.image_path42, k.image_path43, k.image_path44, k.image_path45, " +
				"k.image_path46, k.image_path47, k.image_path48, k.image_path49, k.image_path50, " +
				"k.image1_live_members_disp_flag, " +
				"k.image2_live_members_disp_flag, " +
				"k.image3_live_members_disp_flag, " +
				"k.image4_live_members_disp_flag, " +
				"k.image05_live_members_disp_flag, " +
				"k.image06_live_members_disp_flag, k.image07_live_members_disp_flag, k.image08_live_members_disp_flag, k.image09_live_members_disp_flag, k.image10_live_members_disp_flag, " +
				"k.image11_live_members_disp_flag, k.image12_live_members_disp_flag, k.image13_live_members_disp_flag, k.image14_live_members_disp_flag, k.image15_live_members_disp_flag, " +
				"k.image16_live_members_disp_flag, k.image17_live_members_disp_flag, k.image18_live_members_disp_flag, k.image19_live_members_disp_flag, k.image20_live_members_disp_flag, " +
				"k.image21_live_members_disp_flag, k.image22_live_members_disp_flag, k.image23_live_members_disp_flag, k.image24_live_members_disp_flag, k.image25_live_members_disp_flag, " +
				"k.image26_live_members_disp_flag, k.image27_live_members_disp_flag, k.image28_live_members_disp_flag, k.image29_live_members_disp_flag, k.image30_live_members_disp_flag, " +
				"k.image31_live_members_disp_flag, k.image32_live_members_disp_flag, k.image33_live_members_disp_flag, k.image34_live_members_disp_flag, k.image35_live_members_disp_flag, " +
				"k.image36_live_members_disp_flag, k.image37_live_members_disp_flag, k.image38_live_members_disp_flag, k.image39_live_members_disp_flag, k.image40_live_members_disp_flag, " +
				"k.image41_live_members_disp_flag, k.image42_live_members_disp_flag, k.image43_live_members_disp_flag, k.image44_live_members_disp_flag, k.image45_live_members_disp_flag, " +
				"k.image46_live_members_disp_flag, k.image47_live_members_disp_flag, k.image48_live_members_disp_flag, k.image49_live_members_disp_flag, k.image50_live_members_disp_flag, " +
				"k.video_path01, k.video_path02, k.video_path03, k.video_path04, k.video_path05, " +
				"k.video_path06, k.video_path07, k.video_path08, k.video_path09, k.video_path10, " +
				"k.video_path11, k.video_path12, k.video_path13, k.video_path14, k.video_path15, " +
				"k.video_path16, k.video_path17, k.video_path18, k.video_path19, k.video_path20, " +
				"k.video_path21, k.video_path22, k.video_path23, k.video_path24, k.video_path25, " +
				"k.video_path26, k.video_path27, k.video_path28, k.video_path29, k.video_path30, " +
				"k.video_path31, k.video_path32, k.video_path33, k.video_path34, k.video_path35, " +
				"k.video_path36, k.video_path37, k.video_path38, k.video_path39, k.video_path40, " +
				"k.video_path41, k.video_path42, k.video_path43, k.video_path44, k.video_path45, " +
				"k.video_path46, k.video_path47, k.video_path48, k.video_path49, k.video_path50, " +
				"k.memo_text, " +
				"k.reg_user, " +
				"k.reg_date, " +
				"k.upd_user, " +
				"k.upd_date, " +
				"r.reservation_date, " +
				"COALESCE(ko.kya_sex, r.kya_sex) AS kya_sex, " +
				"o.of_name, " +
				"r.kaiin_no " +
			"FROM " +
				"reservation r " +
			"LEFT JOIN " +
				"kokyaku ko " +
			"ON " +
				"r.company_cd = ko.company_cd " +
				"AND r.kaiin_no = ko.kya_kaiin_no " +
			"LEFT JOIN " +
				"office o " +
			"ON " +
				"o.company_cd = /*companyCd*/ " +
				"AND r.company_cd = o.company_cd " +
				"AND r.office_cd = o.office_cd  " +
			"LEFT JOIN " +
				"karte k " +
			"ON " +
				"r.company_cd =  k.company_cd " +
				"AND r.office_cd =  k.office_cd " +
				"AND r.term_id =  k.term_id " +
				"AND r.reservation_cd =  k.reservation_cd " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.term_id = /*termId*/ " +
				"AND r.reservation_cd = /*reservationCd*/ " +
				"AND NOT r.delete_flag ")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd" })
	public KarteDto selectKarte(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * 売上NOからカルテ情報取得
	 * @param companyCd
	 * @param salOfficeCd
	 * @param salTermId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"r.company_cd, " +
				"r.office_cd, " +
				"r.term_id, " +
				"r.reservation_cd, " +
				"COALESCE(k.image_server_save_flag, true) AS image_server_save_flag, " +
				"k.image_path1, " +
				"k.image_path2, " +
				"k.image_path3, " +
				"k.image_path4, " +
				"k.image_path05, " +
				"k.image_path06, k.image_path07, k.image_path08, k.image_path09, k.image_path10, " +
				"k.image_path11, k.image_path12, k.image_path13, k.image_path14, k.image_path15, " +
				"k.image_path16, k.image_path17, k.image_path18, k.image_path19, k.image_path20, " +
				"k.image_path21, k.image_path22, k.image_path23, k.image_path24, k.image_path25, " +
				"k.image_path26, k.image_path27, k.image_path28, k.image_path29, k.image_path30, " +
				"k.image_path31, k.image_path32, k.image_path33, k.image_path34, k.image_path35, " +
				"k.image_path36, k.image_path37, k.image_path38, k.image_path39, k.image_path40, " +
				"k.image_path41, k.image_path42, k.image_path43, k.image_path44, k.image_path45, " +
				"k.image_path46, k.image_path47, k.image_path48, k.image_path49, k.image_path50, " +
				"k.image1_live_members_disp_flag, " +
				"k.image2_live_members_disp_flag, " +
				"k.image3_live_members_disp_flag, " +
				"k.image4_live_members_disp_flag, " +
				"k.image05_live_members_disp_flag, " +
				"k.image06_live_members_disp_flag, k.image07_live_members_disp_flag, k.image08_live_members_disp_flag, k.image09_live_members_disp_flag, k.image10_live_members_disp_flag, " +
				"k.image11_live_members_disp_flag, k.image12_live_members_disp_flag, k.image13_live_members_disp_flag, k.image14_live_members_disp_flag, k.image15_live_members_disp_flag, " +
				"k.image16_live_members_disp_flag, k.image17_live_members_disp_flag, k.image18_live_members_disp_flag, k.image19_live_members_disp_flag, k.image20_live_members_disp_flag, " +
				"k.image21_live_members_disp_flag, k.image22_live_members_disp_flag, k.image23_live_members_disp_flag, k.image24_live_members_disp_flag, k.image25_live_members_disp_flag, " +
				"k.image26_live_members_disp_flag, k.image27_live_members_disp_flag, k.image28_live_members_disp_flag, k.image29_live_members_disp_flag, k.image30_live_members_disp_flag, " +
				"k.image31_live_members_disp_flag, k.image32_live_members_disp_flag, k.image33_live_members_disp_flag, k.image34_live_members_disp_flag, k.image35_live_members_disp_flag, " +
				"k.image36_live_members_disp_flag, k.image37_live_members_disp_flag, k.image38_live_members_disp_flag, k.image39_live_members_disp_flag, k.image40_live_members_disp_flag, " +
				"k.image41_live_members_disp_flag, k.image42_live_members_disp_flag, k.image43_live_members_disp_flag, k.image44_live_members_disp_flag, k.image45_live_members_disp_flag, " +
				"k.image46_live_members_disp_flag, k.image47_live_members_disp_flag, k.image48_live_members_disp_flag, k.image49_live_members_disp_flag, k.image50_live_members_disp_flag, " +
				"k.video_path01, k.video_path02, k.video_path03, k.video_path04, k.video_path05, " +
				"k.video_path06, k.video_path07, k.video_path08, k.video_path09, k.video_path10, " +
				"k.video_path11, k.video_path12, k.video_path13, k.video_path14, k.video_path15, " +
				"k.video_path16, k.video_path17, k.video_path18, k.video_path19, k.video_path20, " +
				"k.video_path21, k.video_path22, k.video_path23, k.video_path24, k.video_path25, " +
				"k.video_path26, k.video_path27, k.video_path28, k.video_path29, k.video_path30, " +
				"k.video_path31, k.video_path32, k.video_path33, k.video_path34, k.video_path35, " +
				"k.video_path36, k.video_path37, k.video_path38, k.video_path39, k.video_path40, " +
				"k.video_path41, k.video_path42, k.video_path43, k.video_path44, k.video_path45, " +
				"k.video_path46, k.video_path47, k.video_path48, k.video_path49, k.video_path50, " +
				"k.memo_text, " +
				"k.reg_user, " +
				"k.reg_date, " +
				"k.upd_user, " +
				"k.upd_date, " +
				"r.reservation_date, " +
				"COALESCE(ko.kya_sex, r.kya_sex) AS kya_sex " +
			"FROM " +
				"reservation r " +
			"LEFT JOIN " +
				"kokyaku ko " +
			"ON " +
				"r.company_cd = ko.company_cd " +
				"AND r.kaiin_no = ko.kya_kaiin_no " +
			"LEFT JOIN " +
				"karte k " +
			"ON " +
				"r.company_cd =  k.company_cd " +
				"AND r.office_cd =  k.office_cd " +
				"AND r.term_id =  k.term_id " +
				"AND r.reservation_cd =  k.reservation_cd " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.sal_office_cd = /*salOfficeCd*/ " +
				"AND r.sal_term_id = /*salTermId*/ " +
				"AND r.sales_no = /*salesNo*/ " +
				"AND NOT r.delete_flag ")
	@Arguments({ "companyCd", "salOfficeCd", "salTermId", "salesNo" })
	public KarteDto selectKarteBySalesNo(Integer companyCd, Integer salOfficeCd, String salTermId, Integer salesNo);

	/**
	 * 電子カルテ画像一覧件数取得
	 * @param companyCd
	 * @param schOfficeCd
	 * @param kaiinNo
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"count(*) " +
			"FROM " +
				"reservation r " +
			"INNER JOIN " +
				"karte k " +
			"ON " +
				"r.company_cd =  k.company_cd " +
				"AND r.office_cd =  k.office_cd " +
				"AND r.term_id =  k.term_id " +
				"AND r.reservation_cd =  k.reservation_cd " +
				"AND (k.image_path1 IS NOT NULL OR k.image_path2 IS NOT NULL OR k.image_path3 IS NOT NULL OR k.image_path4 IS NOT NULL OR k.image_path05 IS NOT NULL) " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND NOT r.delete_flag " +
				"AND r.kaiin_no = /*kaiinNo*/ " +
				"/*IF schOfficeCd!=null*/AND r.office_cd = /*schOfficeCd*//*END*/ " +
				"/*IF startDate!=null&&endDate!=null*/AND date_trunc('day', r.reservation_date) BETWEEN date_trunc('day', cast(/*startDate*/ AS date)) AND date_trunc('day', cast(/*endDate*/ AS date))/*END*/ ")
	@Arguments({ "companyCd", "schOfficeCd", "kaiinNo", "startDate", "endDate" })
	public Integer selectCountKarteImageList(Integer companyCd, Integer schOfficeCd, String kaiinNo, Timestamp startDate, Timestamp endDate);

	/**
	 * 電子カルテ画像一覧取得
	 * @param companyCd
	 * @param schOfficeCd
	 * @param kaiinNo
	 * @param startDate
	 * @param endDate
	 * @param offset
	 * @param limit
	 * @return
	 */
	@Sql(	"SELECT " +
				"row_number() OVER(ORDER BY r.reservation_start_time DESC, r.reservation_end_time DESC, r.company_cd, r.office_cd, r.term_id, r.reservation_cd) AS disp_order, " +
				"r.company_cd, " +
				"r.office_cd, " +
				"r.term_id, " +
				"r.reservation_cd, " +
				"COALESCE(k.image_server_save_flag, true) AS image_server_save_flag, " +
				"k.image_path1, " +
				"k.image_path2, " +
				"k.image_path3, " +
				"k.image_path4, " +
				"k.image_path05, " +
				"k.image_path06, k.image_path07, k.image_path08, k.image_path09, k.image_path10, " +
				"k.image_path11, k.image_path12, k.image_path13, k.image_path14, k.image_path15, " +
				"k.image_path16, k.image_path17, k.image_path18, k.image_path19, k.image_path20, " +
				"k.image_path21, k.image_path22, k.image_path23, k.image_path24, k.image_path25, " +
				"k.image_path26, k.image_path27, k.image_path28, k.image_path29, k.image_path30, " +
				"k.image_path31, k.image_path32, k.image_path33, k.image_path34, k.image_path35, " +
				"k.image_path36, k.image_path37, k.image_path38, k.image_path39, k.image_path40, " +
				"k.image_path41, k.image_path42, k.image_path43, k.image_path44, k.image_path45, " +
				"k.image_path46, k.image_path47, k.image_path48, k.image_path49, k.image_path50, " +
				"k.reg_user, " +
				"k.reg_date, " +
				"k.upd_user, " +
				"k.upd_date, " +
				"r.reservation_date, " +
				"o.of_name " +
			"FROM " +
				"reservation r " +
			"LEFT JOIN " +
				"office o " +
			"ON " +
				"o.company_cd = /*companyCd*/ " +
				"AND r.company_cd = o.company_cd " +
				"AND r.office_cd = o.office_cd  " +
			"INNER JOIN " +
				"karte k " +
			"ON " +
				"r.company_cd =  k.company_cd " +
				"AND r.office_cd =  k.office_cd " +
				"AND r.term_id =  k.term_id " +
				"AND r.reservation_cd =  k.reservation_cd " +
				"AND (k.image_path1 IS NOT NULL OR k.image_path2 IS NOT NULL OR k.image_path3 IS NOT NULL OR k.image_path4 IS NOT NULL OR k.image_path05 IS NOT NULL) " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND NOT r.delete_flag " +
				"AND r.kaiin_no = /*kaiinNo*/ " +
				"/*IF schOfficeCd!=null*/AND r.office_cd = /*schOfficeCd*//*END*/ " +
				"/*IF startDate!=null&&endDate!=null*/AND date_trunc('day', r.reservation_date) BETWEEN date_trunc('day', cast(/*startDate*/ AS date)) AND date_trunc('day', cast(/*endDate*/ AS date))/*END*/ " +
			"ORDER BY " +
				"r.reservation_start_time DESC, r.reservation_end_time DESC, r.company_cd, r.office_cd, r.term_id, r.reservation_cd " +
			"OFFSET /*offset*/ " +
			"LIMIT /*limit*/ ")
	@Arguments({ "companyCd", "schOfficeCd", "kaiinNo", "startDate", "endDate", "offset", "limit" })
	public List<KarteDto> selectKarteImageList(Integer companyCd, Integer schOfficeCd, String kaiinNo, Timestamp startDate, Timestamp endDate, Integer offset, Integer limit);

	/**
	 * 電子カルテが存在するか？（過去に保存しているか検知する）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return 存在する:true 存在しない:false
	 */
	@Sql(	"SELECT " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"karte " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND office_cd = /*officeCd*/ " +
						"AND term_id = /*termId*/ " +
						"AND reservation_cd = /*reservationCd*/ " +
				") ")
	@Arguments({"companyCd", "officeCd", "termId", "reservationCd"})
	public boolean selectExistsKarte(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * 顧客の予約日が一番最後の電子カルテデータを取得する
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"k.* " +
			"FROM " +
				"reservation r " +
			"INNER JOIN " +
				"karte k " +
			"ON " +
				"r.company_cd =  k.company_cd " +
				"AND r.office_cd = k.office_cd " +
				"AND r.term_id =  k.term_id " +
				"AND r.reservation_cd =  k.reservation_cd " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.kaiin_no = /*kaiinNo*/ " +
				"AND r.delete_flag = false " +
			"ORDER BY " +
				"r.reservation_date DESC, k.upd_date DESC " +
			"LIMIT 1 ")
	@Arguments({"companyCd", "officeCd", "kaiinNo"})
	public KarteDto selectLastKarteByKaiinNo(Integer companyCd, Integer officeCd, String kaiinNo);

	/**
	 * 顧客の予約日が一番最後の電子カルテデータを取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"k.* " +
			"FROM " +
				"reservation r " +
			"INNER JOIN " +
				"karte k " +
			"ON " +
				"r.company_cd =  k.company_cd " +
				"AND r.office_cd = k.office_cd " +
				"AND r.term_id =  k.term_id " +
				"AND r.reservation_cd =  k.reservation_cd " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND NOT (r.term_id = /*termId*/ AND r.reservation_cd = /*reservationCd*/) " +
				"AND r.kaiin_no = /*kaiinNo*/ " +
				"AND r.delete_flag = false " +
			"ORDER BY " +
				"r.reservation_date DESC, k.upd_date DESC " +
			"LIMIT 1 ")
	@Arguments({"companyCd", "officeCd", "termId", "reservationCd", "kaiinNo"})
	public KarteDto selectLastKarteByKaiinNo2(Integer companyCd, Integer officeCd, String termId, Long reservationCd, String kaiinNo);

	/**
	 * @param karteDto
	 * @return
	 */
	public int insert(KarteDto karteDto);

	/**
	 * @param karteDto
	 * @return
	 */
	public int update(KarteDto karteDto);

	/**
	 * @param karteDto
	 * @return
	 */
	public int delete(KarteDto karteDto);

}
