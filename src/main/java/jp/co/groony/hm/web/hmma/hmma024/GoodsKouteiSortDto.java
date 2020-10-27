/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.dto.ProcessDetailsDto;

/**
 * 商品工程設定DTO
 * @author t.yasojima
 *
 */
public class GoodsKouteiSortDto extends ProcessDetailsDto {


	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6570928400243000806L;
	/**
	 * 工程名称
	 */
	private String processName;
	/**
	 * 金額
	 */
	private Integer money;
	/**
	 * 分配率
	 */
	private Integer division;
	/**
	 * 作業ポイント
	 */
	private Integer workPoint;
	/**
	 * 金額分配率区分（1:円、2:%）
	 */
	private Integer moneyDivisionKbn;

	/**
	 * 金額フラグ（true:円、false:%）
	 */
	private Boolean moneyFlg;

	/**
	 * コンストラクタ
	 */
	public GoodsKouteiSortDto() {
		super();
	}
	/**
	 * コンストラクタ
	 * @param parentDto
	 */
	public GoodsKouteiSortDto(ProcessDetailsDto parentDto) {
		this.setCompanyCd(parentDto.getCompanyCd());
		this.setOfficeCd(parentDto.getOfficeCd());
		this.setPrcGoodsId(parentDto.getPrcGoodsId());
		this.setProcessId(parentDto.getProcessId());
		this.setDispOrder(parentDto.getDispOrder());
		this.setMoneyDivision(parentDto.getMoneyDivision());
		this.setWorkPoint(parentDto.getWorkPoint());
		this.setDeleteFlg(parentDto.isDeleteFlg());
		this.setRegUser(parentDto.getRegUser());
		this.setRegDate(parentDto.getRegDate());
		this.setUpdUser(parentDto.getUpdUser());
		this.setTimestamp(parentDto.getTimestamp());
		this.setMoneyDivisionKbn(parentDto.getMoneyDivisionKbn());
		this.setProcessName(parentDto.getProcessName());
	}

	/**
	 * @return processName
	 */
	public String getProcessName() {
		return processName;
	}

	/**
	 * @param processName セットする processName
	 */
	public void setProcessName(String processName) {
		this.processName = processName;
	}

	/**
	 * @return money
	 */
	public Integer getMoney() {
		return money;
	}

	/**
	 * @param money セットする money
	 */
	public void setMoney(Integer money) {
		this.money = money;
	}

	/**
	 * @return division
	 */
	public Integer getDivision() {
		return division;
	}

	/**
	 * @param division セットする division
	 */
	public void setDivision(Integer division) {
		this.division = division;
	}

	/**
	 * @return workPoint
	 */
	public Integer getWorkPoint() {
		return workPoint;
	}

	/**
	 * @param workPoint セットする workPoint
	 */
	public void setWorkPoint(Integer workPoint) {
		this.workPoint = workPoint;
	}

	/**
	 * @return moneyDivisionKbn
	 */
	public Integer getMoneyDivisionKbn() {
		return moneyDivisionKbn;
	}

	/**
	 * @param moneyDivisionKbn セットする moneyDivisionKbn
	 */
	public void setMoneyDivisionKbn(Integer moneyDivisionKbn) {
		this.moneyDivisionKbn = moneyDivisionKbn;
	}

	/**
	 * @return moneyFlg
	 */
	public Boolean getMoneyFlg() {
		return moneyFlg;
	}

	/**
	 * @param moneyFlg セットする moneyFlg
	 */
	public void setMoneyFlg(Boolean moneyFlg) {
		this.moneyFlg = moneyFlg;
	}

}
