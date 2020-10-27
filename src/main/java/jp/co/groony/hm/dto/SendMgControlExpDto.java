/**
 * 
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;



/**
 * 配信メルマガ送信管理TBLの拡張DTO
 * @author T.Anzawa
 */
public class SendMgControlExpDto extends SendMgControlDto {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1560280339070422485L;
	
	/**
	 * 顧客区分
	 */
	private String kyaKbn;
	/**
	 * 顧客メールアドレス
	 */
	private String kyaMailAddress;
	/**
	 * 顧客名
	 */
	private String kyaName;
	/**
	 * パスワード
	 */
	private String kyaPass;
	/**
	 * 送信元メールアドレス
	 */
	private String mgFromMadd;
	/**
	 * 送信元表示名
	 */
	private String mgFromName;
	
	//↓↓↓↓↓配信履歴↓↓↓↓↓
	/**
	 * メルマガ番号(メルマガ詳細ウインドウリンクで使用)
	 */
	private Integer mgNo;
	/**
	 * 配信日付
	 */
	private Timestamp smgSendDatetime;
	/**
	 * 配信メルマガタイトル(Subject)
	 */
	private String smgTitle;
	/**
	 * 文字カット配信メルマガタイトル
	 */
	private String smgCutTitleDsp;
	//↑↑↑↑↑配信履歴↑↑↑↑↑	
	
	/**
	 * 待ちドメイン対象フラグ
	 */
	private boolean waitDomainFlg;
	
	/**
	 * クローン
	 */
	public SendMgControlExpDto clone() {
		
		SendMgControlExpDto dto = new SendMgControlExpDto();
		
    	dto.setSmgNo(this.getSmgNo());
    	dto.setKokyakuCd(this.getKokyakuCd());
    	dto.setCompanyCd(this.getCompanyCd());
    	dto.setSmcSendStatus(this.getSmcSendStatus());
    	dto.setSmcMailAddress(this.getSmcMailAddress());
    	dto.setSmcSendDatetime(this.getSmcSendDatetime());
    	dto.setRegUser(this.getRegUser());
    	dto.setRegDate(this.getRegDate());
    	dto.setUpdUser(this.getUpdUser());
    	dto.setTimestamp(this.getTimestamp());
    	dto.setSmcSendStatusName(this.getSmcSendStatusName());
    	dto.setSmcDelflg(this.isSmcDelflg());
    	dto.setKyaKbn(this.getKyaKbn());
    	dto.setKyaMailAddress(this.getKyaMailAddress());
    	dto.setKyaName(this.getKyaName());
    	dto.setKyaPass(this.getKyaPass());
    	dto.setMgFromMadd(this.getMgFromMadd());
    	dto.setMgFromName(this.getMgFromName());
    	dto.setMgNo(this.getMgNo());
    	dto.setSmgSendDatetime(this.getSmgSendDatetime());
    	dto.setSmgTitle(this.getSmgTitle());
    	dto.setSmgCutTitleDsp(this.getSmgCutTitleDsp());
    	dto.setWaitDomainFlg(this.isWaitDomainFlg());
    	
    	return dto;

	}
	
	public String getKyaMailAddress() {
		return kyaMailAddress;
	}
	public void setKyaMailAddress(String kyaMailAddress) {
		this.kyaMailAddress = kyaMailAddress;
	}
	public String getKyaName() {
		return kyaName;
	}
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}
	public String getMgFromMadd() {
		return mgFromMadd;
	}
	public void setMgFromMadd(String mgFromMadd) {
		this.mgFromMadd = mgFromMadd;
	}
	public String getMgFromName() {
		return mgFromName;
	}
	public void setMgFromName(String mgFromName) {
		this.mgFromName = mgFromName;
	}
	public Timestamp getSmgSendDatetime() {
		return smgSendDatetime;
	}
	public void setSmgSendDatetime(Timestamp smgSendDatetime) {
		this.smgSendDatetime = smgSendDatetime;
	}
	public String getSmgTitle() {
		return smgTitle;
	}
	public void setSmgTitle(String smgTitle) {
		this.smgTitle = smgTitle;
	}
	public Integer getMgNo() {
		return mgNo;
	}
	public void setMgNo(Integer mgNo) {
		this.mgNo = mgNo;
	}
	public String getSmgCutTitleDsp() {
		return smgCutTitleDsp;
	}
	public void setSmgCutTitleDsp(String smgCutTitleDsp) {
		this.smgCutTitleDsp = smgCutTitleDsp;
	}
	public String getKyaKbn() {
		return kyaKbn;
	}
	public void setKyaKbn(String kyaKbn) {
		this.kyaKbn = kyaKbn;
	}

	/**
	 * @return waitDomainFlg
	 */
	public boolean isWaitDomainFlg() {
		return waitDomainFlg;
	}

	/**
	 * @param waitDomainFlg 設定する waitDomainFlg
	 */
	public void setWaitDomainFlg(boolean waitDomainFlg) {
		this.waitDomainFlg = waitDomainFlg;
	}

	/**
	 * @param kyaPass セットする kyaPass
	 */
	public void setKyaPass(String kyaPass) {
		this.kyaPass = kyaPass;
	}

	/**
	 * @return kyaPass
	 */
	public String getKyaPass() {
		return kyaPass;
	}
}
