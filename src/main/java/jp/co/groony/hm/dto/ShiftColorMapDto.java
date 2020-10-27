/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;

/**
 * シフトパターン色マップテーブルDTO
 * @author ube
 *
 */
@Bean(table="shift_color_map")
public class ShiftColorMapDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2594298416720216386L;


	/**
	 * シフト色マップコード
	 */
	private Integer shift_color_map_cd;

	/**
	 * シフト色名
	 */
	private String shift_color_nm;

	/**
	 * 背景色カラーコード
	 */
	private String background_color_cd;

	/**
	 * 文字色カラーコード
	 */
	private String color_cd;

	/**
	 * 並び順
	 */
	private Integer disp_order;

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

	public String codeValue;

	public String shiftColorStyle;

	/*-------------------------------------------*/
	/*-メソッド									-*/
	/*-------------------------------------------*/

	/**
	 * @return shift_color_map_cd
	 */	public Integer getShift_color_map_cd() {
		return shift_color_map_cd;
	}

	/**
	 * @param shift_color_map_cd セットする shift_color_map_cd
	 */
	public void setShift_color_map_cd(Integer shift_color_map_cd) {
		this.shift_color_map_cd = shift_color_map_cd;
	}

	/**
	 * @return shift_color_nm
	 */
	public String getShift_color_nm() {
		return shift_color_nm;
	}

	/**
	 * @param shift_color_nm セットする shift_color_nm
	 */
	public void setShift_color_nm(String shift_color_nm) {
		this.shift_color_nm = shift_color_nm;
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
	 * @return color_cd
	 */
	public String getColor_cd() {
		return color_cd;
	}

	/**
	 * @param color_cd セットする color_cd
	 */
	public void setColor_cd(String color_cd) {
		this.color_cd = color_cd;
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

	/**
	 * @return codeValue
	 */
	public String getCodeValue() {
		return codeValue;
	}

	/**
	 * @param codeValue セットする codeValue
	 */
	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}

	/**
	 * @return shiftColorStyle
	 */
	public String getShiftColorStyle() {
		return shiftColorStyle;
	}

	/**
	 * @param shiftColorStyle セットする shiftColorStyle
	 */
	public void setShiftColorStyle(String shiftColorStyle) {
		this.shiftColorStyle = shiftColorStyle;
	}



	/*-------------------------------------------*/
	/*-画面表示用								-*/
	/*-------------------------------------------*/


}
