package jp.co.groony.hm.web.hmma.hmma090;

import java.io.Serializable;

/**
 * アップロードファイル
 *
 * @author h.ikemoto
 *
 */
public class UpLoadFileDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -751835455592923386L;

	/**
	 * ファイルURL
	 */
	private String fileUrl;

	/**
	 * ファイルサイズ
	 */
	private String fileSize;

	/**
	 * @return fileUrl
	 */
	public String getFileUrl() {
		return fileUrl;
	}

	/**
	 * @param fileUrl セットする fileUrl
	 */
	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}

	/**
	 * @return fileSize
	 */
	public String getFileSize() {
		return fileSize;
	}

	/**
	 * @param fileSize セットする fileSize
	 */
	public void setFileSize(String fileSize) {
		this.fileSize = fileSize;
	}



}
