/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;


/**
 * 店舗単位でレコードを削除DTO
 */
public class DeleteCompanyOfficeRecDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2545679307130976354L;

	public static String tableName_PROCEDURE_PARAMETER = "in";
	public static String companyCd_PROCEDURE_PARAMETER = "in";
	public static String officeCd_PROCEDURE_PARAMETER = "in";

    /**
     * テーブル名
     */
    private String tableName;

    /**
     * 会社コード
     */
    private Integer companyCd;

    /**
     * 店舗コード
     */
    private Integer officeCd;

	/**
	 * @return tableName
	 */
	public String getTableName() {
		return tableName;
	}

	/**
	 * @param tableName セットする tableName
	 */
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

    /**
     * @return companyCd
     */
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
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

}
