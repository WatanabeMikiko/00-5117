/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;


/**
 * 予約変更履歴
 * @author ikemoto
 *
 */
public class UpdHistoryDto implements Serializable {


	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2998869547411091945L;

	public static final String GOODS_PRE = "goods_pre";
	public static final String PRICE_PRE = "price_pre";
	public static final String AMOUNT_PRE = "amount_pre";
	public static final String OPE = "ope";
	public static final String GOODS = "goods";
	public static final String PRICE = "price";
	public static final String AMOUNT = "amount";


	/**
	 * 操作区分 （1:新規、2：更新、3：削除）
	 */
	private Integer operationKbn;

	/**
	 * 内容
	 */
	private String updText;

	/**
	 * 更新日時
	 */
	private Timestamp updDate;

	/**
	 * 更新ユーザ名
	 */
	private String updUserName;

	/**
	 * 更新ユーザ性別
	 */
	private String updUserGen;

	/**
	 * 予約番号
	 */
	private Long reservationCd;

	/**
	 * 操作端末
	 */
	private String operationTermId;

	/**
	 * 予約日時
	 */
	private Timestamp reservationDate;
	private Timestamp reservationStartTime;
	private Timestamp reservationEndTime;

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 施術担当者
	 */
	private String tantouName;
	/* #2825 予約変更履歴のデフォルト表示化 ryu_noguchi add start */
	/**
	 * 施術担当者 変更前
	 */
	private String tantouNamePre;
	/* #2825 予約変更履歴のデフォルト表示化 ryu_noguchi add end   */

	/**
	 * 担当者の変更有無
	 */
	private boolean change_tantou_flg;

	/**
	 * 予約サービス
	 * goods
	 * price
	 * amount
	 */
	private List<HashMap<String, String>> serviceMapItems;

	/**
	 * 予約コースチケット
	 * goods
	 * ope
	 */
	private List<HashMap<String, String>> courceMapItems;


	/**
	 * 変更予約日時 変更前
	 */
	private Timestamp reservationDatePre;
	private Timestamp reservationStartTimePre;
	private Timestamp reservationEndTimePre;

	/**
	 * 追加 予約サービス
	 * goods
	 * price
	 * amount
	 */
	private List<HashMap<String, String>> addServiceMapItems;

	/**
	 * 削除 予約サービス
	 * goods
	 * price
	 * amount
	 */
	private List<HashMap<String, String>> delServiceMapItems;

	/**
	 * 変更 予約サービス
	 * goods_pre
	 * price_pre
	 * amount_pre
	 * goods
	 * price
	 * amount
	 */
	private List<HashMap<String, String>> updServiceMapItems;

	/**
	 * 追加 予約コースチケット
	 * goods
	 * ope
	 */
	private List<HashMap<String, String>> addCourceMapItems;

	/**
	 * 削除 予約コースチケット
	 * goods
	 * ope
	 */
	private List<HashMap<String, String>> delCourceMapItems;

	/**
	 * @return operationKbn
	 */
	public Integer getOperationKbn() {
		return operationKbn;
	}

	/**
	 * @param operationKbn セットする operationKbn
	 */
	public void setOperationKbn(Integer operationKbn) {
		this.operationKbn = operationKbn;
	}

	/**
	 * @return updText
	 */
	public String getUpdText() {
		return updText;
	}

	/**
	 * @param updText セットする updText
	 */
	public void setUpdText(String updText) {
		this.updText = updText;
	}


	public Timestamp getUpdDate() {
		return updDate;
	}

	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return updUserName
	 */
	public String getUpdUserName() {
		return updUserName;
	}

	/**
	 * @param updUserName セットする updUserName
	 */
	public void setUpdUserName(String updUserName) {
		this.updUserName = updUserName;
	}

	public String getUpdUserGen() {
		return updUserGen;
	}

	public void setUpdUserGen(String updUserGen) {
		this.updUserGen = updUserGen;
	}

	public Long getReservationCd() {
		return reservationCd;
	}

	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
	}

	public String getOperationTermId() {
		return operationTermId;
	}

	public void setOperationTermId(String operationTermId) {
		this.operationTermId = operationTermId;
	}

	public Timestamp getReservationDate() {
		return reservationDate;
	}

	public void setReservationDate(Timestamp reservationDate) {
		this.reservationDate = reservationDate;
	}

	public Timestamp getReservationStartTime() {
		return reservationStartTime;
	}

	public void setReservationStartTime(Timestamp reservationStartTime) {
		this.reservationStartTime = reservationStartTime;
	}

	public Timestamp getReservationEndTime() {
		return reservationEndTime;
	}

	public void setReservationEndTime(Timestamp reservationEndTime) {
		this.reservationEndTime = reservationEndTime;
	}

	public String getKyaName() {
		return kyaName;
	}

	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	public String getTantouName() {
		return tantouName;
	}

	public void setTantouName(String tantouName) {
		this.tantouName = tantouName;
	}
	/* #2825 予約変更履歴のデフォルト表示化 ryu_noguchi add start */
	public String getTantouNamePre() {
		return tantouNamePre;
	}

	public void setTantouNamePre(String tantouNamePre) {
		this.tantouNamePre = tantouNamePre;
	}
	/* #2825 予約変更履歴のデフォルト表示化 ryu_noguchi add end   */


	public Timestamp getReservationDatePre() {
		return reservationDatePre;
	}

	public void setReservationDatePre(Timestamp reservationDatePre) {
		this.reservationDatePre = reservationDatePre;
	}

	public Timestamp getReservationStartTimePre() {
		return reservationStartTimePre;
	}

	public void setReservationStartTimePre(Timestamp reservationStartTimePre) {
		this.reservationStartTimePre = reservationStartTimePre;
	}

	public Timestamp getReservationEndTimePre() {
		return reservationEndTimePre;
	}

	public void setReservationEndTimePre(Timestamp reservationEndTimePre) {
		this.reservationEndTimePre = reservationEndTimePre;
	}

	public List<HashMap<String, String>> getServiceMapItems() {
		return serviceMapItems;
	}

	public void setServiceMapItems(List<HashMap<String, String>> serviceMapItems) {
		this.serviceMapItems = serviceMapItems;
	}

	public List<HashMap<String, String>> getCourceMapItems() {
		return courceMapItems;
	}

	public void setCourceMapItems(List<HashMap<String, String>> courceMapItems) {
		this.courceMapItems = courceMapItems;
	}

	public List<HashMap<String, String>> getUpdServiceMapItems() {
		return updServiceMapItems;
	}

	public void setUpdServiceMapItems(
			List<HashMap<String, String>> updServiceMapItems) {
		this.updServiceMapItems = updServiceMapItems;
	}

	public List<HashMap<String, String>> getAddServiceMapItems() {
		return addServiceMapItems;
	}

	public void setAddServiceMapItems(
			List<HashMap<String, String>> addServiceMapItems) {
		this.addServiceMapItems = addServiceMapItems;
	}

	public List<HashMap<String, String>> getDelServiceMapItems() {
		return delServiceMapItems;
	}

	public void setDelServiceMapItems(
			List<HashMap<String, String>> delServiceMapItems) {
		this.delServiceMapItems = delServiceMapItems;
	}

	public List<HashMap<String, String>> getAddCourceMapItems() {
		return addCourceMapItems;
	}

	public void setAddCourceMapItems(List<HashMap<String, String>> addCourceMapItems) {
		this.addCourceMapItems = addCourceMapItems;
	}

	public List<HashMap<String, String>> getDelCourceMapItems() {
		return delCourceMapItems;
	}

	public void setDelCourceMapItems(List<HashMap<String, String>> delCourceMapItems) {
		this.delCourceMapItems = delCourceMapItems;
	}

	public boolean isChange_tantou_flg() {
		return change_tantou_flg;
	}

	public void setChange_tantou_flg(boolean change_tantou_flg) {
		this.change_tantou_flg = change_tantou_flg;
	}




}
