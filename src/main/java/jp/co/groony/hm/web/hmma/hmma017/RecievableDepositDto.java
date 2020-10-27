/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.sql.Date;

import jp.co.groony.hm.dto.HirePurchaseDto;

/**
 * 売掛入金DTO
 * @author hyamada
 *
 */
public class RecievableDepositDto extends HirePurchaseDto {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7448868222400800364L;

	/**
	 * 今回入金額
	 */
	private Integer deposit;

	/**
	 * 入金種別
	 */
	private String depositKind;

	/**
	 * 処理日
	 */
	private Date processDate;

	/**
	 * チェックフラグ
	 */
	public boolean chkTarget;

	/**
	 * @return deposit
	 */
	public Integer getDeposit() {
		return deposit;
	}

	/**
	 * @param deposit セットする deposit
	 */
	public void setDeposit(Integer deposit) {
		this.deposit = deposit;
	}

	/**
	 * @return depositKind
	 */
	public String getDepositKind() {
		return depositKind;
	}

	/**
	 * @param depositKind セットする depositKind
	 */
	public void setDepositKind(String depositKind) {
		this.depositKind = depositKind;
	}

	/**
	 * @return processDate
	 */
	public Date getProcessDate() {
		return processDate;
	}

	/**
	 * @param processDate セットする processDate
	 */
	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	/**
	 * @return chkTarget
	 */
	public boolean isChkTarget() {
		return chkTarget;
	}

	/**
	 * @param chkTarget セットする chkTarget
	 */
	public void setChkTarget(boolean chkTarget) {
		this.chkTarget = chkTarget;
	}
}
