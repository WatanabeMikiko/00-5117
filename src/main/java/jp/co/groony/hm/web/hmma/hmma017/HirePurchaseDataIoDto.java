/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.util.GrDate;


/**
 * 売掛金インポート情報DTO
 * @author k.watabe
 *
 */
public class HirePurchaseDataIoDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5237495510681038742L;

	/**
	 * インポート処理ステータス名称
	 */
	private String hirePurchaseImportStatusName;

	/**
	 * インポート処理結果ファイルの内容
	 */
	private String hirePurchaseImportResult;

	/**
	 * 顧客データインスポートパーセント
	 */
	private Integer imPercent;

	/**
	 * 顧客データインスポート日付
	 */
	private Timestamp importDatetime;

	/**
	 * 顧客データインポート日付
	 */
	private String importDatetimeStr;

	/**
	 * インポートファイル名
	 */
	private String importFile;

	/**
	 * コンストラクタ
	 *
	 */
	public HirePurchaseDataIoDto(){};

	/**
	 * コンストラクタ
	 * @param hirePurchaseImportStatusName
	 * @param hirePurchaseImportResult
	 * @param imPercent
	 * @param importDatetime
	 * @param importFile
	 */
	public HirePurchaseDataIoDto(
			String hirePurchaseImportStatusName,
			String hirePurchaseImportResult,
			Integer imPercent,
			Timestamp importDatetime,
			String importFile ) {
		this.hirePurchaseImportStatusName = hirePurchaseImportStatusName;
		this.hirePurchaseImportResult = hirePurchaseImportResult;
		this.imPercent = imPercent;
		this.importDatetime = importDatetime;
		this.importDatetimeStr = GrDate.timestampToStr( this.importDatetime, "yyyy年MM月dd日 HH時mm分" );
		this.importFile = importFile;
	}

	/**
	 * @return hirePurchaseImportResult
	 */
	public String getHirePurchaseImportResult() {
		return hirePurchaseImportResult;
	}

	/**
	 * @param hirePurchaseImportResult 設定する hirePurchaseImportResult
	 */
	public void setHirePurchaseImportResult(String hirePurchaseImportResult) {
		this.hirePurchaseImportResult = hirePurchaseImportResult;
	}

	/**
	 * @return hirePurchaseImportStatusName
	 */
	public String getHirePurchaseImportStatusName() {
		return hirePurchaseImportStatusName;
	}

	/**
	 * @param hirePurchaseImportStatusName 設定する hirePurchaseImportStatusName
	 */
	public void setHirePurchaseImportStatusName(String hirePurchaseImportStatusName) {
		this.hirePurchaseImportStatusName = hirePurchaseImportStatusName;
	}

	/**
	 * @return imPercent
	 */
	public Integer getImPercent() {
		return imPercent;
	}

	/**
	 * @param imPercent 設定する imPercent
	 */
	public void setImPercent(Integer imPercent) {
		this.imPercent = imPercent;
	}

	/**
	 * @return importDatetime
	 */
	public Timestamp getImportDatetime() {
		return importDatetime;
	}

	/**
	 * @param importDatetime 設定する importDatetime
	 */
	public void setImportDatetime(Timestamp importDatetime) {
		this.importDatetime = importDatetime;
	}

	/**
	 * @return inportDatetimeStr
	 */
	public String getImportDatetimeStr() {
		return importDatetimeStr;
	}

	/**
	 * @param importDatetimeStr 設定する importDatetimeStr
	 */
	public void setImportDatetimeStr(String importDatetimeStr) {
		this.importDatetimeStr = importDatetimeStr;
	}

	/**
	 * @return importFile
	 */
	public String getImportFile() {
		return importFile;
	}

	/**
	 * @param importFile 設定する importFile
	 */
	public void setImportFile(String importFile) {
		this.importFile = importFile;
	}
}