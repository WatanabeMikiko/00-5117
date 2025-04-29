/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;


/**
 * 会社単位でレコードを削除DTO
 */
public class DeleteCompanyRecDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4834451316904781135L;

	public static String tableName_PROCEDURE_PARAMETER = "in";
	public static String companyCd_PROCEDURE_PARAMETER = "in";

    /**
     * テーブル名
     */
    private String tableName;

    /**
     * 会社コード
     */
    private Integer companyCd;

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
}
