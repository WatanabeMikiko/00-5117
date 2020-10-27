/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * アンケート設問TBL DTO
 * @author Administrator
 *
 */
@Bean(table="enq_question")
public class EnqQuestionDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = -4207027752530417109L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 *
	 */
	private Integer enqqNo;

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
	private String enqqText;

	/**
	 *
	 */
	private String enqqKbn;

	/**
	 *
	 */
	private Integer enqqDispOrder;

	/**
	 *
	 */
	private boolean enqqRequiredFlg;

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
/* 表示情報等									*/
/*----------------------------------------------*/
	/**
	 * 設問区分名称
	 */
	private String enqqKbnName;

	/**
	 * 回答リスト
	 */
	private List<ReplyAnswerDto> replyAnswerItems;

	/**
	 * 回答者への備考
	 */
	private String ranNote;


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
	 * @return enqqText
	 */
	@Column("enqq_text")
	public String getEnqqText() {
		return enqqText;
	}

	/**
	 * @param enqqText 設定する enqqText
	 */
	public void setEnqqText(String enqqText) {
		this.enqqText = enqqText;
	}

	/**
	 * @return enqqKbn
	 */
	@Column("enqq_kbn")
	public String getEnqqKbn() {
		return enqqKbn;
	}

	/**
	 * @param enqqKbn 設定する enqqKbn
	 */
	public void setEnqqKbn(String enqqKbn) {
		this.enqqKbn = enqqKbn;
	}

	/**
	 * @return enqqDispOrder
	 */
	@Column("enqq_disp_order")
	public Integer getEnqqDispOrder() {
		return enqqDispOrder;
	}

	/**
	 * @param enqqDispOrder 設定する enqqDispOrder
	 */
	public void setEnqqDispOrder(Integer enqqDispOrder) {
		this.enqqDispOrder = enqqDispOrder;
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

	public String getEnqqKbnName() {
		return enqqKbnName;
	}

	public void setEnqqKbnName(String enqqKbnName) {
		this.enqqKbnName = enqqKbnName;
	}

	public boolean isEnqqRequiredFlg() {
		return enqqRequiredFlg;
	}

	public void setEnqqRequiredFlg(boolean enqqRequiredFlg) {
		this.enqqRequiredFlg = enqqRequiredFlg;
	}

	/**
	 * @return replyAnswerItems
	 */
	public List<ReplyAnswerDto> getReplyAnswerItems() {
		return replyAnswerItems;
	}

	/**
	 * @param replyAnswerItems 設定する replyAnswerItems
	 */
	public void setReplyAnswerItems(List<ReplyAnswerDto> replyAnswerItems) {
		this.replyAnswerItems = replyAnswerItems;
	}

	public void setRanNote(String ranNote) {
		this.ranNote = ranNote;
	}

	public String getRanNote() {
		return ranNote;
	}

}
