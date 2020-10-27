/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;

/**
 * シフトパターンテーブルDTO
 * @author ube
 *
 */
@Bean(table="shift_pattern")
public class ShiftPatternDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5980829336668079809L;

	/**
	 * シフトパターンコード
	 */
	private Integer shift_pattern_cd;

	/**
	 * 会社コード
	 */
	private Integer company_cd;

	/**
	 * シフトパターン名
	 */
	private String shift_pattern_nm;

	/**
	 * パターン色マップコード
	 */
	private Integer color_map_cd;

	/**
	 * 並び順
	 */
	private Integer disp_order;

	/**
	 * 出勤時刻
	 */
	private Timestamp work_start_time;

	/**
	 * 退勤時刻
	 */
	private Timestamp work_end_time;

	/**
	 * 予約不可開始時刻１
	 */
	private Timestamp impossible_first_start_time;

	/**
	 * 予約不可終了時刻１
	 */
	private Timestamp impossible_first_end_time;

	/**
	 * 予約不可開始時刻２
	 */
	private Timestamp impossible_second_start_time;

	/**
	 * 予約不可終了時刻２
	 */
	private Timestamp impossible_second_end_time;

	/**
	 * 休憩開始時間
	 */
	private Timestamp rest_start_time;

	/**
	 * 休憩終了時間
	 */
	private Timestamp rest_end_time;

	/**
	 * 折衝・その他開始時間
	 */
	private Timestamp other_start_time;

	/**
	 * 折衝・その他終了時間
	 */
	private Timestamp other_end_time;

	/**
	 * 削除フラグ
	 */
	private Boolean delete_flag;

	/**
	 * 登録ユーザ
	 */
	private String reg_user;

	/**
	 * 登録日付
	 */
	private Timestamp reg_date;

	/**
	 * 更新ユーザ
	 */
	private String upd_user;

	/**
	 * 更新日付
	 */
	private Timestamp upd_date;


	/*-------------------------------------------*/
	/*-画面表示用								-*/
	/*-------------------------------------------*/

	/**
	 * パターン色名
	 */
	private String shift_color_nm;

	/**
	 * 背景色カラーコード
	 */
	private String background_color_cd;

	/**
	 * 出勤開始時間
	 */
//	private String work_start_timeText;

	/**
	 * 退勤時間
	 */
//	private String work_end_timeText;

	/**
	 * 出勤時刻(時)
	 */
//	private Integer work_start_time_hour;

	/**
	 * 出勤時刻(分)
	 */
//	private Integer work_start_time_minute;

	/**
	 * 退勤時刻(時)
	 */
//	private Integer work_end_time_hour;

	/**
	 * 退勤時刻(分)
	 */
//	private Integer work_end_time_minute;


	/*-------------------------------------------*/
	/*-メソッド									-*/
	/*-------------------------------------------*/

	/**
	 * @return shift_pattern_cd
	 */
	public Integer getShift_pattern_cd() {
		return shift_pattern_cd;
	}

	/**
	 * @param shift_pattern_cd セットする shift_pattern_cd
	 */
	public void setShift_pattern_cd(Integer shift_pattern_cd) {
		this.shift_pattern_cd = shift_pattern_cd;
	}

	/**
	 * @return company_cd
	 */
	public Integer getCompany_cd() {
		return company_cd;
	}

	/**
	 * @param company_cd セットする company_cd
	 */
	public void setCompany_cd(Integer company_cd) {
		this.company_cd = company_cd;
	}

	/**
	 * @return shift_pattern_nm
	 */
	public String getShift_pattern_nm() {
		return shift_pattern_nm;
	}

	/**
	 * @param shift_pattern_nm セットする shift_pattern_nm
	 */
	public void setShift_pattern_nm(String shift_pattern_nm) {
		this.shift_pattern_nm = shift_pattern_nm;
	}

	/**
	 * @return color_map_cd
	 */
	public Integer getColor_map_cd() {
		return color_map_cd;
	}

	/**
	 * @param color_map_cd セットする color_map_cd
	 */
	public void setColor_map_cd(Integer color_map_cd) {
		this.color_map_cd = color_map_cd;
	}

	/**
	 * @return disp_order
	 */
	public Integer getDisp_order() {
		return disp_order;
	}

	/**
	 * @param disp_order セットする disp_order
	 */
	public void setDisp_order(Integer disp_order) {
		this.disp_order = disp_order;
	}

	/**
	 * @return work_start_time
	 */
	public Timestamp getWork_start_time() {
		return work_start_time;
	}

	/**
	 * @param work_start_time セットする work_start_time
	 */
	public void setWork_start_time(Timestamp work_start_time) {
		this.work_start_time = work_start_time;
	}

	/**
	 * @return work_end_time
	 */
	public Timestamp getWork_end_time() {
		return work_end_time;
	}

	/**
	 * @param work_end_time セットする work_end_time
	 */
	public void setWork_end_time(Timestamp work_end_time) {
		this.work_end_time = work_end_time;
	}

	/**
	 * @return impossible_first_start_time
	 */
	public Timestamp getImpossible_first_start_time() {
		return impossible_first_start_time;
	}

	/**
	 * @param impossible_first_start_time セットする impossible_first_start_time
	 */
	public void setImpossible_first_start_time(Timestamp impossible_first_start_time) {
		this.impossible_first_start_time = impossible_first_start_time;
	}

	/**
	 * @return impossible_first_end_time
	 */
	public Timestamp getImpossible_first_end_time() {
		return impossible_first_end_time;
	}

	/**
	 * @param impossible_first_end_time セットする impossible_first_end_time
	 */
	public void setImpossible_first_end_time(Timestamp impossible_first_end_time) {
		this.impossible_first_end_time = impossible_first_end_time;
	}

	/**
	 * @return impossible_second_start_time
	 */
	public Timestamp getImpossible_second_start_time() {
		return impossible_second_start_time;
	}

	/**
	 * @param impossible_second_start_time セットする impossible_second_start_time
	 */
	public void setImpossible_second_start_time(Timestamp impossible_second_start_time) {
		this.impossible_second_start_time = impossible_second_start_time;
	}

	/**
	 * @return impossible_second_end_time
	 */
	public Timestamp getImpossible_second_end_time() {
		return impossible_second_end_time;
	}

	/**
	 * @param impossible_second_end_time セットする impossible_second_end_time
	 */
	public void setImpossible_second_end_time(Timestamp impossible_second_end_time) {
		this.impossible_second_end_time = impossible_second_end_time;
	}

	/**
	 * @return reg_user
	 */
	public String getReg_user() {
		return reg_user;
	}

	/**
	 * @param reg_user セットする reg_user
	 */
	public void setReg_user(String reg_user) {
		this.reg_user = reg_user;
	}

	/**
	 * @return reg_date
	 */
	public Timestamp getReg_date() {
		return reg_date;
	}

	/**
	 * @param reg_date セットする reg_date
	 */
	public void setReg_date(Timestamp reg_date) {
		this.reg_date = reg_date;
	}

	/**
	 * @return upd_user
	 */
	public String getUpd_user() {
		return upd_user;
	}

	/**
	 * @param upd_user セットする upd_user
	 */
	public void setUpd_user(String upd_user) {
		this.upd_user = upd_user;
	}

	/**
	 * @return upd_date
	 */
	public Timestamp getUpd_date() {
		return upd_date;
	}

	/**
	 * @param upd_date セットする upd_date
	 */
	public void setUpd_date(Timestamp upd_date) {
		this.upd_date = upd_date;
	}

	/*-------------------------------------------*/
	/*-画面表示用								-*/
	/*-------------------------------------------*/

	/**
	 * 出勤開始時刻
	 */
	public String getWork_start_timeText() {
		return this.work_start_time != null ? this.work_start_time.toString() : null;
	}

	/**
	 * @param work_start_time_hour セットする work_start_time_hour
	 */
//	public void setWork_start_time_hour(Integer work_start_time_hour) {
//		this.work_start_time_hour = work_start_time_hour;
//	}

	/**
	 * @return work_start_time_hour
	 */
//	public Integer getWork_start_time_hour() {
//		return work_start_time_hour;
//	}

	/**
	 * @param shift_color_nm セットする shift_color_nm
	 */
	public void setShift_color_nm(String shift_color_nm) {
		this.shift_color_nm = shift_color_nm;
	}

	/**
	 * @return shift_color_nm
	 */
	public String getShift_color_nm() {
		return shift_color_nm;
	}

	/**
	 * @return background_color_cd
	 */
	public String getBackground_color_cd() {
		return background_color_cd;
	}

	/**
	 * @param background_color_cd セットする background_color_cd
	 */
	public void setBackground_color_cd(String background_color_cd) {
		this.background_color_cd = background_color_cd;
	}

	/**
	 * @return rest_start_time
	 */
	public Timestamp getRest_start_time() {
		return rest_start_time;
	}

	/**
	 * @param rest_start_time セットする rest_start_time
	 */
	public void setRest_start_time(Timestamp rest_start_time) {
		this.rest_start_time = rest_start_time;
	}

	/**
	 * @return rest_end_time
	 */
	public Timestamp getRest_end_time() {
		return rest_end_time;
	}

	/**
	 * @param rest_end_time セットする rest_end_time
	 */
	public void setRest_end_time(Timestamp rest_end_time) {
		this.rest_end_time = rest_end_time;
	}

	/**
	 * @return other_start_time
	 */
	public Timestamp getOther_start_time() {
		return other_start_time;
	}

	/**
	 * @param other_start_time セットする other_start_time
	 */
	public void setOther_start_time(Timestamp other_start_time) {
		this.other_start_time = other_start_time;
	}

	/**
	 * @return other_end_time
	 */
	public Timestamp getOther_end_time() {
		return other_end_time;
	}

	/**
	 * @param other_end_time セットする other_end_time
	 */
	public void setOther_end_time(Timestamp other_end_time) {
		this.other_end_time = other_end_time;
	}

	/**
	 * @return delete_flag
	 */
	public Boolean getDelete_flag() {
		return delete_flag;
	}

	/**
	 * @param delete_flag セットする delete_flag
	 */
	public void setDelete_flag(Boolean delete_flag) {
		this.delete_flag = delete_flag;
	}


}
