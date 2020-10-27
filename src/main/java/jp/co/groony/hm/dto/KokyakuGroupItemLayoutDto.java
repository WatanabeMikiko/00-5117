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
 * @author h.ikemoto
 *
 */
@Bean(table="kokyaku_group_item_layout")
public class KokyakuGroupItemLayoutDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4519489096635415630L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer kokyakuGroupCode;
	/**
	 *
	 */
	private Integer rowNo;
	/**
	 *
	 */
	private Timestamp regDate;

	/**
	 * 入力項目のDTOリスト
	 */
	private List<KokyakuGroupItemDto> kokyakuGroupItemDtoItems;

	/**
	 * コンストラクタ
	 */
	public KokyakuGroupItemLayoutDto() {
		super();
	}

	/**
	 * コンストラクタ
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @param lowNo
	 * @param kokyakuGroupItemDtoItems
	 */
	public KokyakuGroupItemLayoutDto(Integer companyCd, Integer kokyakuGroupCode, Integer rowNo, List<KokyakuGroupItemDto> kokyakuGroupItemDtoItems) {
		super();
		this.companyCd = companyCd;
		this.kokyakuGroupCode = kokyakuGroupCode;
		this.rowNo = rowNo;
		this.kokyakuGroupItemDtoItems = kokyakuGroupItemDtoItems;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return kokyakuGroupCode
	 */
	@Column("kokyaku_group_code")
	public Integer getKokyakuGroupCode() {
		return kokyakuGroupCode;
	}

	/**
	 * @param kokyakuGroupCode セットする kokyakuGroupCode
	 */
	public void setKokyakuGroupCode(Integer kokyakuGroupCode) {
		this.kokyakuGroupCode = kokyakuGroupCode;
	}

	/**
	 * @return rowNo
	 */
	@Column("row_no")
	public Integer getRowNo() {
		return rowNo;
	}

	/**
	 * @param rowNo セットする rowNo
	 */
	public void setRowNo(Integer rowNo) {
		this.rowNo = rowNo;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return kokyakuGroupItemDtoItems
	 */
	public List<KokyakuGroupItemDto> getKokyakuGroupItemDtoItems() {
		return kokyakuGroupItemDtoItems;
	}

	/**
	 * @param kokyakuGroupItemDtoItems セットする kokyakuGroupItemDtoItems
	 */
	public void setKokyakuGroupItemDtoItems(
			List<KokyakuGroupItemDto> kokyakuGroupItemDtoItems) {
		this.kokyakuGroupItemDtoItems = kokyakuGroupItemDtoItems;
	}

}
