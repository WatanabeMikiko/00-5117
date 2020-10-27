/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * セッション買い物カゴ
 *
 * @author h.ikemoto
 *
 */
@Bean(table="ec_session_cart_goods_amount")
public class EcSessionCartGoodsAmountDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -5659310479181249774L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private String ecgaGoodsId;
	/**
	 *
	 */
	private String ecgaSessionId;
	/**
	 *
	 */
	private Integer ecgaAmount;
	/**
	 *
	 */
	private Timestamp regDate;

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
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return ecgaGoodsId
	 */
	@Column("ecga_goods_id")
	public String getEcgaGoodsId() {
		return ecgaGoodsId;
	}

	/**
	 * @param ecgaGoodsId セットする ecgaGoodsId
	 */
	public void setEcgaGoodsId(String ecgaGoodsId) {
		this.ecgaGoodsId = ecgaGoodsId;
	}

	/**
	 * @return ecgaSessionId
	 */
	@Column("ecga_session_id")
	public String getEcgaSessionId() {
		return ecgaSessionId;
	}

	/**
	 * @param ecgaSessionId セットする ecgaSessionId
	 */
	public void setEcgaSessionId(String ecgaSessionId) {
		this.ecgaSessionId = ecgaSessionId;
	}

	/**
	 * @return ecgaAmount
	 */
	@Column("ecga_amount")
	public Integer getEcgaAmount() {
		return ecgaAmount;
	}

	/**
	 * @param ecgaAmount セットする ecgaAmount
	 */
	public void setEcgaAmount(Integer ecgaAmount) {
		this.ecgaAmount = ecgaAmount;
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

}
