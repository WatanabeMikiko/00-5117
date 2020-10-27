/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

//import org.seasar.dao.annotation.tiger.Column;
//import org.seasar.teeda.extension.annotation.convert.NumberConverter;
//import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * クレジットカード消込テーブル
 *
 * @author t.minamikawa
 *
 */
public class CrListByDayDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -287985537006639165L;

	/*----------------------------------------------*/
	/* 処理日一覧表示項目							*/
	/*----------------------------------------------*/
	/**
	 * 消込日付
	 */
	private Timestamp listDate;
	/**
	 * 支払い合計
	 */
	private Integer listPaidAmount;
	/**
	 * 入金合計
	 */
	private Integer listDepositAmount;
	/**
	 * 残高合計
	 */
	private Integer listZandakaAmount;


	/**
	 * @param listDate セットする listDate
	 */
	public void setListDate(Timestamp listDate) {
		this.listDate = listDate;
	}

	/**
	 * @return listDate
	 */
	public Timestamp getListDate() {
		return listDate;
	}

	/**
	 * @param listPaidAmount セットする listPaidAmount
	 */
	public void setListPaidAmount(Integer listPaidAmount) {
		this.listPaidAmount = listPaidAmount;
	}

	/**
	 * @return listPaidAmount
	 */
	public Integer getListPaidAmount() {
		return listPaidAmount;
	}

	/**
	 * @param listDepositAmount セットする listDepositAmount
	 */
	public void setListDepositAmount(Integer listDepositAmount) {
		this.listDepositAmount = listDepositAmount;
	}

	/**
	 * @return listDepositAmount
	 */
	public Integer getListDepositAmount() {
		return listDepositAmount;
	}

	/**
	 * @param listZandakaAmount セットする listZandakaAmount
	 */
	public void setListZandakaAmount(Integer listZandakaAmount) {
		this.listZandakaAmount = listZandakaAmount;
	}

	/**
	 * @return listZandakaAmount
	 */
	public Integer getListZandakaAmount() {
		return listZandakaAmount;
	}

}
