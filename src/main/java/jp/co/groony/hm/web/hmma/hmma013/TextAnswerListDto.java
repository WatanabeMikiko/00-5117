/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.Serializable;

import jp.co.groony.hm.dto.ReplyAnswerDto;

/**
 * フリー回答の一覧
 * @author ikemoto
 *
 */
public class TextAnswerListDto extends ReplyAnswerDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5279540803360981866L;

	/**
	 * 年齢
	 */
	private String repAge;

	/**
	 * 性別
	 */
	private String repSex;

	/**
	 * 職種
	 */
	private String repJob;

	/**
	 * 都道府県
	 */
	private String repAddCd;

	/**
	 * 年収
	 */
	private String repNensyu;

	/**
	 * 家族構成
	 */
	private String repFamily;

	/**
	 * @return repAddCd
	 */
	public String getRepAddCd() {
		return repAddCd;
	}

	/**
	 * @param repAddCd 設定する repAddCd
	 */
	public void setRepAddCd(String repAddCd) {
		this.repAddCd = repAddCd;
	}

	/**
	 * @return repAge
	 */
	public String getRepAge() {
		return repAge;
	}

	/**
	 * @param repAge 設定する repAge
	 */
	public void setRepAge(String repAge) {
		this.repAge = repAge;
	}

	/**
	 * @return repFamily
	 */
	public String getRepFamily() {
		return repFamily;
	}

	/**
	 * @param repFamily 設定する repFamily
	 */
	public void setRepFamily(String repFamily) {
		this.repFamily = repFamily;
	}

	/**
	 * @return repJob
	 */
	public String getRepJob() {
		return repJob;
	}

	/**
	 * @param repJob 設定する repJob
	 */
	public void setRepJob(String repJob) {
		this.repJob = repJob;
	}

	/**
	 * @return repNensyu
	 */
	public String getRepNensyu() {
		return repNensyu;
	}

	/**
	 * @param repNensyu 設定する repNensyu
	 */
	public void setRepNensyu(String repNensyu) {
		this.repNensyu = repNensyu;
	}

	/**
	 * @return repSex
	 */
	public String getRepSex() {
		return repSex;
	}

	/**
	 * @param repSex 設定する repSex
	 */
	public void setRepSex(String repSex) {
		this.repSex = repSex;
	}

}
