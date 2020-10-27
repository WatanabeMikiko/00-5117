/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.util.GrDate;


/**
 * 顧客インポート・エクスポート情報DTO
 * @author ootsubo
 *
 */
public class SalesDataIoDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * インポート処理ステータス名称
	 */
	private String salesImportStatusName;
	
	/**
	 * インポート処理結果ファイルの内容
	 */
	private String salesImportResult;
	
	/**
	 * エクスポート処理ステータス名称
	 */
	private String salesExportStatusName;
	
	/**
	 * エクスポート処理結果ファイルの内容
	 */
	private String salesExportResult;
	
	/**
	 * エクスポートファイルの有無
	 */
	private boolean salesExportExist;
	
	/**
	 * 顧客データエクスポートパーセント
	 */
	private Integer exPercent;
	
	/**
	 * 顧客データエクスポート日付
	 */
	private Timestamp exportDatetime;
	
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
	private String inportDatetimeStr;
	
	/**
	 * 顧客データエクスポート日付
	 */
	private String exportDatetimeStr;
	
	/**
	 * インポートファイル名
	 */
	private String importFile;
	
	/**
	 * コンストラクタ
	 *
	 */
	public SalesDataIoDto(){};
	
	
	/**
	 * コンストラクタ
	 * @param salesImportStatusName
	 * @param salesImportResult
	 * @param salesExportStatusName
	 * @param salesExportResult
	 * @param salesExportExist
	 * @param exPercent
	 * @param exportDatetime
	 */
	public SalesDataIoDto( String salesImportStatusName, String salesImportResult, String salesExportStatusName,
			String salesExportResult, boolean salesExportExist, Integer exPercent, Timestamp exportDatetime,
			Integer imPercent, Timestamp importDatetime, String importFile ) {
		this.salesImportStatusName = salesImportStatusName;
		this.salesImportResult = salesImportResult;
		this.salesExportStatusName = salesExportStatusName;
		this.salesExportResult = salesExportResult;
		this.salesExportExist = salesExportExist;
		this.exPercent = exPercent;
		this.exportDatetime = exportDatetime;
		this.imPercent = imPercent;
		this.importDatetime = importDatetime;
		this.inportDatetimeStr = GrDate.timestampToStr( this.importDatetime, "yyyy年MM月dd日 HH時mm分" );
		this.exportDatetimeStr = GrDate.timestampToStr( this.exportDatetime, "yyyy年MM月dd日 HH時mm分" );
		this.importFile = importFile;
	}

	/**
	 * @return salesExportExist
	 */
	public boolean isSalesExportExist() {
		return salesExportExist;
	}

//	/**
//	 * @param setKokyakuExportExist 設定する salesExportExist
//	 */
//	public void setKokyakuExportExist(boolean salesExportExist) {
//		this.salesExportExist = salesExportExist;
//	}

	/**
	 * @return kokyakuExportResult
	 */
	public String getSalesExportResult() {
		return salesExportResult;
	}

	/**
	 * @param salesExportResult 設定する salesExportResult
	 */
	public void setSalesExportResult(String salesExportResult) {
		this.salesExportResult = salesExportResult;
	}

	/**
	 * @return salesExportStatusName
	 */
	public String getSalesExportStatusName() {
		return salesExportStatusName;
	}

	/**
	 * @param salesExportStatusName 設定する salesExportStatusName
	 */
	public void setSalesExportStatusName(String salesExportStatusName) {
		this.salesExportStatusName = salesExportStatusName;
	}

	/**
	 * @return salesImportResult
	 */
	public String getSalesImportResult() {
		return salesImportResult;
	}

	/**
	 * @param salesImportResult 設定する salesImportResult
	 */
	public void setSalesImportResult(String salesImportResult) {
		this.salesImportResult = salesImportResult;
	}

	/**
	 * @return salesImportStatusName
	 */
	public String getSalesImportStatusName() {
		return salesImportStatusName;
	}

	/**
	 * @param salesImportStatusName 設定する salesImportStatusName
	 */
	public void setSalesImportStatusName(String salesImportStatusName) {
		this.salesImportStatusName = salesImportStatusName;
	}

	/**
	 * @return exPercent
	 */
	public Integer getExPercent() {
		return exPercent;
	}

	/**
	 * @param exPercent 設定する exPercent
	 */
	public void setExPercent(Integer exPercent) {
		this.exPercent = exPercent;
	}

	/**
	 * @return exportDatetime
	 */
	public Timestamp getExportDatetime() {
		return exportDatetime;
	}

	/**
	 * @param exportDatetime 設定する exportDatetime
	 */
	public void setExportDatetime(Timestamp exportDatetime) {
		this.exportDatetime = exportDatetime;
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
	 * @return exportDatetimeStr
	 */
	public String getExportDatetimeStr() {
		return exportDatetimeStr;
	}

	/**
	 * @param exportDatetimeStr 設定する exportDatetimeStr
	 */
	public void setExportDatetimeStr(String exportDatetimeStr) {
		this.exportDatetimeStr = exportDatetimeStr;
	}

	/**
	 * @return inportDatetimeStr
	 */
	public String getInportDatetimeStr() {
		return inportDatetimeStr;
	}

	/**
	 * @param inportDatetimeStr 設定する inportDatetimeStr
	 */
	public void setInportDatetimeStr(String inportDatetimeStr) {
		this.inportDatetimeStr = inportDatetimeStr;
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