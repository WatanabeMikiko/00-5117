/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;


/**
 * 会社ごとのパーティションテーブル作成の引数
 *
 * @author ikemoto
 */
public class CreatePartTablesDto implements Serializable {

    /**
	 *
	 */
	private static final long serialVersionUID = -3556877701355941188L;

	public static String companyCd_PROCEDURE_PARAMETER = "in";

    /**
     * 会社コード
     */
    private Integer companyCd;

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
