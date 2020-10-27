/**
 * 
 */
package jp.co.groony.hm.web.layout;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.hm.dto.UserServiceDto;

/**
 * ユーザサービス拡張DTO
 * @author T.Anzawa
 *
 */
public class UserServiceExpDto extends UserServiceDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7835670658893723872L;

	/**
	 * サービスの遷移先画面ID
	 */
	private String srvPageId;
	
	/**
	 * 保持用Timestamp
	 */
	private Timestamp timestampSave;

	/**
	 * サイドメニュー画像ファイル名
	 */
	private String srvMenuImg;

	public String getSrvMenuImg() {
		return srvMenuImg;
	}

	public void setSrvMenuImg(String srvMenuImg) {
		this.srvMenuImg = srvMenuImg;
	}

	public String getSrvPageId() {
		return srvPageId;
	}

	public void setSrvPageId(String srvPageId) {
		this.srvPageId = srvPageId;
	}

	/**
	 * @return timestampSave
	 */
	public Timestamp getTimestampSave() {
		return timestampSave;
	}

	/**
	 * @param timestampSave 設定する timestampSave
	 */
	public void setTimestampSave(Timestamp timestampSave) {
		this.timestampSave = timestampSave;
	}

	
}
