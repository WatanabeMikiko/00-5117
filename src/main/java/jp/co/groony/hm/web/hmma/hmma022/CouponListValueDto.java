
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;

import jp.co.groony.hm.dto.CouponListDto;

/**
 * @author shirokawa
 * 発行クーポン一覧　区分別値 DTO
 */
public class CouponListValueDto extends CouponListDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8971942971642813566L;

	/**
	 * 区分
	 */
	private String clvKbn;
	
	/**
	 * 区分名
	 */
	private String clvKbnName;
	
	/**
	 * 値1
	 */
	private Integer clvValue1;

	/**
	 * 値2
	 */
	private Integer clvValue2;
	
	public String getClvKbn() {
		return clvKbn;
	}

	public void setClvKbn(String clvKbn) {
		this.clvKbn = clvKbn;
	}

	public Integer getClvValue1() {
		return clvValue1;
	}

	public void setClvValue1(Integer clvValue1) {
		this.clvValue1 = clvValue1;
	}

	public Integer getClvValue2() {
		return clvValue2;
	}

	public void setClvValue2(Integer clvValue2) {
		this.clvValue2 = clvValue2;
	}

	public String getClvKbnName() {
		return clvKbnName;
	}

	public void setClvKbnName(String clvKbnName) {
		this.clvKbnName = clvKbnName;
	}

}
