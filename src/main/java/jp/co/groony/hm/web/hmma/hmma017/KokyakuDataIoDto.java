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
public class KokyakuDataIoDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4862996170480355191L;

	/**
	 * インポート処理ステータス名称
	 */
	private String kokyakuImportStatusName;
	
	/**
	 * インポート処理結果ファイルの内容
	 */
	private String kokyakuImportResult;
	
	/**
	 * エクスポート処理ステータス名称
	 */
	private String kokyakuExportStatusName;
	
	/**
	 * エクスポート処理結果ファイルの内容
	 */
	private String kokyakuExportResult;
	
	/**
	 * エクスポートファイルの有無
	 */
	private boolean kokyakuExportExist;
	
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
	public KokyakuDataIoDto(){};
	
	/**
	 * コンストラクタ
	 * @param kokyakuImportStatusName
	 * @param kokyakuImportResult
	 * @param kokyakuExportStatusName
	 * @param kokyakuExportResult
	 * @param kokyakuExportExist
	 * @param exPercent
	 * @param exportDatetime
	 */
	public KokyakuDataIoDto( String kokyakuImportStatusName, String kokyakuImportResult, String kokyakuExportStatusName,
			String kokyakuExportResult, boolean kokyakuExportExist, Integer exPercent, Timestamp exportDatetime,
			Integer imPercent, Timestamp importDatetime, String importFile ) {
		this.kokyakuImportStatusName = kokyakuImportStatusName;
		this.kokyakuImportResult = kokyakuImportResult;
		this.kokyakuExportStatusName = kokyakuExportStatusName;
		this.kokyakuExportResult = kokyakuExportResult;
		this.kokyakuExportExist = kokyakuExportExist;
		this.exPercent = exPercent;
		this.exportDatetime = exportDatetime;
		this.imPercent = imPercent;
		this.importDatetime = importDatetime;
		this.inportDatetimeStr = GrDate.timestampToStr( this.importDatetime, "yyyy/MM/dd HH:mm" );	//previous date string format used was yyyy年MM月dd日 HH時mm分. changed to yyyy/MM/dd HH:mm
		this.exportDatetimeStr = GrDate.timestampToStr( this.exportDatetime, "yyyy/MM/dd HH:mm" ); 	//previous date string format used was yyyy年MM月dd日 HH時mm分. changed to yyyy/MM/dd HH:mm
		this.importFile = importFile;
	}
	
	/**
	 * For ISA and KFBD export strings
	 * @param kokyakuExportStatusName
	 * @param kokyakuExportResult
	 * @param kokyakuExportExist
	 * @param exPercent
	 * @param exportDatetime
	 */
	public KokyakuDataIoDto(  String kokyakuExportStatusName,String kokyakuExportResult,boolean kokyakuExportExist, Integer exPercent, Timestamp exportDatetime
			 ) {		
		this.kokyakuExportStatusName = kokyakuExportStatusName;
		this.kokyakuExportResult = kokyakuExportResult;
		this.kokyakuExportExist = kokyakuExportExist;
		this.exPercent = exPercent;
		this.exportDatetime = exportDatetime;
		this.exportDatetimeStr = GrDate.timestampToStr( this.exportDatetime, "yyyy/MM/dd HH:mm" );		
	}

	/**
	 * @return kokyakuExportExist
	 */
	public boolean isKokyakuExportExist() {
		return kokyakuExportExist;
	}

	/**
	 * @param kokyakuExportExist 設定する kokyakuExportExist
	 */
	public void setKokyakuExportExist(boolean kokyakuExportExist) {
		this.kokyakuExportExist = kokyakuExportExist;
	}

	/**
	 * @return kokyakuExportResult
	 */
	public String getKokyakuExportResult() {
		return kokyakuExportResult;
	}

	/**
	 * @param kokyakuExportResult 設定する kokyakuExportResult
	 */
	public void setKokyakuExportResult(String kokyakuExportResult) {
		this.kokyakuExportResult = kokyakuExportResult;
	}

	/**
	 * @return kokyakuExportStatusName
	 */
	public String getKokyakuExportStatusName() {
		return kokyakuExportStatusName;
	}

	/**
	 * @param kokyakuExportStatusName 設定する kokyakuExportStatusName
	 */
	public void setKokyakuExportStatusName(String kokyakuExportStatusName) {
		this.kokyakuExportStatusName = kokyakuExportStatusName;
	}

	/**
	 * @return kokyakuImportResult
	 */
	public String getKokyakuImportResult() {
		return kokyakuImportResult;
	}

	/**
	 * @param kokyakuImportResult 設定する kokyakuImportResult
	 */
	public void setKokyakuImportResult(String kokyakuImportResult) {
		this.kokyakuImportResult = kokyakuImportResult;
	}

	/**
	 * @return kokyakuImportStatusName
	 */
	public String getKokyakuImportStatusName() {
		return kokyakuImportStatusName;
	}

	/**
	 * @param kokyakuImportStatusName 設定する kokyakuImportStatusName
	 */
	public void setKokyakuImportStatusName(String kokyakuImportStatusName) {
		this.kokyakuImportStatusName = kokyakuImportStatusName;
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