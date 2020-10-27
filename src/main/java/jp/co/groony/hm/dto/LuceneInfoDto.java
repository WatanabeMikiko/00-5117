/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * Luceneに関する情報格納DTO
 * @author ootsubo
 *
 */
public class LuceneInfoDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3471811387129240360L;

	/**
	 * Luceneデータ格納ルートディレクトリ
	 */
	private String rootPath;
	
	/**
	 * Lucene検索対象ファイル格納ディレクトリ
	 */
	private String docPath;
	
	/**
	 * Luceneインデックスファイル格納ディレクトリ
	 */
	private String indexPath;
	
	/**
	 * Lucene検索対象ファイル名
	 */
	private String fileName;
	
	/**
	 * 宛先情報
	 */
	private String toInfo;
	
	/**
	 * 差出人情報
	 */
	private String fromInfo;
	
	/**
	 * 件名
	 */
	private String subjcet;
	
	/**
	 * 本文
	 */
	private String body;
	
	/**
	 * 日時
	 */
	private String date;
	
	/**
	 * 添付有無
	 */
	private String append;
	
	/**
	 * コンストラクタ
	 *
	 */
	public LuceneInfoDto() {
		
	}
	
	/**
	 * コンストラクタ
	 *
	 */
	public LuceneInfoDto
	( final String rootPath, final String docPath, final String indexPath, final String fileName ) {
		
		this.rootPath = rootPath;
		this.docPath = docPath;
		this.indexPath = indexPath;
		this.fileName = fileName;
	}
	
	/**
	 * コンストラクタ
	 *
	 */
	public LuceneInfoDto
	( final String fileName,
			final String toInfo, final String fromInfo, final String subjcet, final String body, 
			final String date, final String append ) {
		
		this.fileName = fileName;
		this.toInfo = toInfo;
		this.fromInfo = fromInfo;
		this.subjcet = subjcet;
		this.body = body;
		this.date = date;
		this.append = append;
	}

	/**
	 * @return rootPath
	 */
	public String getRootPath() {
		return rootPath;
	}

	/**
	 * @param rootPath 設定する rootPath
	 */
	public void setRootPath(String rootPath) {
		this.rootPath = rootPath;
	}

	/**
	 * @return docPath
	 */
	public String getDocPath() {
		return docPath;
	}

	/**
	 * @param docPath 設定する docPath
	 */
	public void setDocPath(String docPath) {
		this.docPath = docPath;
	}

	/**
	 * @return fileName
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName 設定する fileName
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return indexPath
	 */
	public String getIndexPath() {
		return indexPath;
	}

	/**
	 * @param indexPath 設定する indexPath
	 */
	public void setIndexPath(String indexPath) {
		this.indexPath = indexPath;
	}

	/**
	 * @return append
	 */
	public String getAppend() {
		return append;
	}

	/**
	 * @param append 設定する append
	 */
	public void setAppend(String append) {
		this.append = append;
	}

	/**
	 * @return body
	 */
	public String getBody() {
		return body;
	}

	/**
	 * @param body 設定する body
	 */
	public void setBody(String body) {
		this.body = body;
	}

	/**
	 * @return date
	 */
	public String getDate() {
		return date;
	}

	/**
	 * @param date 設定する date
	 */
	public void setDate(String date) {
		this.date = date;
	}

	/**
	 * @return fromInfo
	 */
	public String getFromInfo() {
		return fromInfo;
	}

	/**
	 * @param fromInfo 設定する fromInfo
	 */
	public void setFromInfo(String fromInfo) {
		this.fromInfo = fromInfo;
	}

	/**
	 * @return subjcet
	 */
	public String getSubjcet() {
		return subjcet;
	}

	/**
	 * @param subjcet 設定する subjcet
	 */
	public void setSubjcet(String subjcet) {
		this.subjcet = subjcet;
	}

	/**
	 * @return toInfo
	 */
	public String getToInfo() {
		return toInfo;
	}

	/**
	 * @param toInfo 設定する toInfo
	 */
	public void setToInfo(String toInfo) {
		this.toInfo = toInfo;
	}

}
