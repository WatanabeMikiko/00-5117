/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 択一回答設問の回答項目TBL DTO
 * @author T.Anzawa
 *
 */
@Bean(table="enq_oneq_ansitem")
public class EnqOneqAnsitemDto implements Serializable{


	/**
	 *
	 */
	private static final long serialVersionUID = 8917110592859974801L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 *
	 */
	private Integer aitemNo;

	/**
	 *
	 */
	private Integer companyCd;

	/**
	 *
	 */
	private Integer enqNo;

	/**
	 *
	 */
	private Integer enqqNo;

	/**
	 *
	 */
	private String aitemText;

	/**
	 *
	 */
	private Integer aitemDispOrder;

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
	 * 選択チェックボックス用フラグ
	 */
	private boolean selFlg;
	/**
	 * ダミーのhidden値
	 */
	private int chkDumHide;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}

	/**
	 * クローン
	 */
	public EnqOneqAnsitemDto clone() {

		EnqOneqAnsitemDto enqoaDto = new EnqOneqAnsitemDto();

		enqoaDto.setAitemNo(this.aitemNo);
		enqoaDto.setCompanyCd(this.companyCd);
		enqoaDto.setEnqNo(this.enqNo);
		enqoaDto.setEnqqNo(this.enqqNo);
		enqoaDto.setAitemText(this.aitemText);
		enqoaDto.setAitemDispOrder(this.aitemDispOrder);
		enqoaDto.setRegUser(this.regUser);
		enqoaDto.setRegDate(this.regDate);
		enqoaDto.setUpdUser(this.updUser);
		enqoaDto.setTimestamp(this.timestamp);

		return enqoaDto;
	}


	/**
	 * @return aitemNo
	 */
	@Column("aitem_no")
	public Integer getAitemNo() {
		return aitemNo;
	}

	/**
	 * @param aitemNo 設定する aitemNo
	 */
	public void setAitemNo(Integer aitemNo) {
		this.aitemNo = aitemNo;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return enqNo
	 */
	@Column("enq_no")
	public Integer getEnqNo() {
		return enqNo;
	}

	/**
	 * @param enqNo 設定する enqNo
	 */
	public void setEnqNo(Integer enqNo) {
		this.enqNo = enqNo;
	}

	/**
	 * @return enqqNo
	 */
	@Column("enqq_no")
	public Integer getEnqqNo() {
		return enqqNo;
	}

	/**
	 * @param enqqNo 設定する enqqNo
	 */
	public void setEnqqNo(Integer enqqNo) {
		this.enqqNo = enqqNo;
	}

	/**
	 * @return aitemText
	 */
	@Column("aitem_text")
	public String getAitemText() {
		return aitemText;
	}

	/**
	 * @param aitemText 設定する aitemText
	 */
	public void setAitemText(String aitemText) {
		this.aitemText = aitemText;
	}

	/**
	 * @return aitemDispOrder
	 */
	@Column("aitem_disp_order")
	public Integer getAitemDispOrder() {
		return aitemDispOrder;
	}

	/**
	 * @param aitemDispOrder 設定する aitemDispOrder
	 */
	public void setAitemDispOrder(Integer aitemDispOrder) {
		this.aitemDispOrder = aitemDispOrder;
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
	 * @return selFlg
	 */
	public boolean isSelFlg() {
		return selFlg;
	}

	/**
	 * @param selFlg 設定する selFlg
	 */
	public void setSelFlg(boolean selFlg) {
		this.selFlg = selFlg;
	}

	/**
	 * @return chkDumHide
	 */
	public int getChkDumHide() {
		return chkDumHide;
	}

	/**
	 * @param chkDumHide 設定する chkDumHide
	 */
	public void setChkDumHide(int chkDumHide) {
		this.chkDumHide = chkDumHide;
	}

}
