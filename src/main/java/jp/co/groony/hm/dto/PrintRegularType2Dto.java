/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="print_regular_type2")
public class PrintRegularType2Dto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1316443344121812354L;

	/**
	 * 
	 */
	private String prt1No;

	/**
	 * 
	 */
	private String prt2No;

	/**
	 * 
	 */
	private String prt2Name;

	/**
	 * 用紙上余白
	 */
	private float ueYohaku;
	
	/**
	 * 用紙左余白
	 */
	private float hidariYohaku;
	
	/**
	 * シール横幅
	 */
	private float sheYoko;
	
	/**
	 * シール縦幅
	 */
	private float sheTate;
	
	/**
	 * シール横間隔
	 */
	private float horizonSP;
	/**
	 * シール上下間隔
	 */
	private float verticalSP;
	
	/**
	 * ラベル枚数
	 */
	private String labelCnt;
	
	/**
	 * 
	 */
	private String regUser;

	/**
	 * 
	 */
	private Timestamp regDate;

	/**
	 * 
	 */
	private String updUser;

	/**
	 * 
	 */
	private Timestamp timestamp;

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/	
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;
	
	/**
	 * 削除項目表示フラグ
	 */
	private boolean delDispFlg = true;
	
	/**
	 * @return prt1No
	 */
	@Column("prt1_no")
	public String getPrt1No() {
		return prt1No;
	}

	/**
	 * @param prt1No 設定する prt1No
	 */
	public void setPrt1No(String prt1No) {
		this.prt1No = prt1No;
	}

	/**
	 * @return prt2No
	 */
	@Column("prt2_no")
	public String getPrt2No() {
		return prt2No;
	}

	/**
	 * @param prt2No 設定する prt2No
	 */
	public void setPrt2No(String prt2No) {
		this.prt2No = prt2No;
	}

	/**
	 * @return prt2Name
	 */
	@Column("prt2_name")
	public String getPrt2Name() {
		return prt2Name;
	}

	/**
	 * @param prt2Name 設定する prt2Name
	 */
	public void setPrt2Name(String prt2Name) {
		this.prt2Name = prt2Name;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return delDispFlg
	 */
	public boolean isDelDispFlg() {
		return delDispFlg;
	}

	/**
	 * @param delDispFlg 設定する delDispFlg
	 */
	public void setDelDispFlg(boolean delDispFlg) {
		this.delDispFlg = delDispFlg;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg 設定する delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return labelCnt
	 */
	@Column("label_cnt")
	public String getLabelCnt() {
		return labelCnt;
	}

	/**
	 * @param labelCnt 設定する labelCnt
	 */
	public void setLabelCnt(String labelCnt) {
		this.labelCnt = labelCnt;
	}

	/**
	 * @return hidariYohaku
	 */
	public float getHidariYohaku() {
		return hidariYohaku;
	}

	/**
	 * @param hidariYohaku 設定する hidariYohaku
	 */
	public void setHidariYohaku(float hidariYohaku) {
		this.hidariYohaku = hidariYohaku;
	}

	/**
	 * @return horizonSP
	 */
	public float getHorizonSP() {
		return horizonSP;
	}

	/**
	 * @param horizonSP 設定する horizonSP
	 */
	public void setHorizonSP(float horizonSP) {
		this.horizonSP = horizonSP;
	}

	/**
	 * @return sheTate
	 */
	public float getSheTate() {
		return sheTate;
	}

	/**
	 * @param sheTate 設定する sheTate
	 */
	public void setSheTate(float sheTate) {
		this.sheTate = sheTate;
	}

	/**
	 * @return sheYoko
	 */
	public float getSheYoko() {
		return sheYoko;
	}

	/**
	 * @param sheYoko 設定する sheYoko
	 */
	public void setSheYoko(float sheYoko) {
		this.sheYoko = sheYoko;
	}

	/**
	 * @return ueYohaku
	 */
	public float getUeYohaku() {
		return ueYohaku;
	}

	/**
	 * @param ueYohaku 設定する ueYohaku
	 */
	public void setUeYohaku(float ueYohaku) {
		this.ueYohaku = ueYohaku;
	}

	/**
	 * @return verticalSP
	 */
	public float getVerticalSP() {
		return verticalSP;
	}

	/**
	 * @param verticalSP 設定する verticalSP
	 */
	public void setVerticalSP(float verticalSP) {
		this.verticalSP = verticalSP;
	}

}
