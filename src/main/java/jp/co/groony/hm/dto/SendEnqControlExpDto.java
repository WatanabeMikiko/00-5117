/**
 * 
 */
package jp.co.groony.hm.dto;




/**
 * 拡張DTO
 * @author T.Anzawa
 */
public class SendEnqControlExpDto extends SendEnqControlDto {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8746905382882455525L;
	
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
	 * 送信元メールアドレス
	 */
	private String senqFromMadd;
	/**
	 * 送信元表示名
	 */
	private String senqFromName;

	/**
	 * アンケート番号
	 */
	private Integer enqNo;

	/**
	 * 
	 * ランダム番号
	 */
	private String secRepKey;
	
	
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
	public String getSenqFromMadd() {
		return senqFromMadd;
	}
	public void setSenqFromMadd(String mgFromMadd) {
		this.senqFromMadd = mgFromMadd;
	}
	public String getSenqFromName() {
		return senqFromName;
	}
	public void setSenqFromName(String mgFromName) {
		this.senqFromName = mgFromName;
	}
	public String getKyaKbn() {
		return kyaKbn;
	}
	public void setKyaKbn(String kyaKbn) {
		this.kyaKbn = kyaKbn;
	}

	// 20100324 Hamada Add Start

	public Integer getEnqNo() {
		return enqNo;
	}

	
	
	
	/**
	 * 待ちドメイン対象フラグ
	 */
	private boolean waitDomainFlg;

	/**
	 * クローン
	 */
	public SendEnqControlExpDto clone() {
		
		SendEnqControlExpDto dto = new SendEnqControlExpDto();
		
    	dto.setEnqNo(this.getEnqNo());
    	dto.setKokyakuCd(this.getKokyakuCd());
    	dto.setCompanyCd(this.getCompanyCd());
    	dto.setSecSendStatus(this.getSecSendStatus());
    	dto.setSecMailAddress(this.getSecMailAddress());
    	dto.setSecSendDatetime(this.getSecSendDatetime());
    	dto.setRegUser(this.getRegUser());
    	dto.setRegDate(this.getRegDate());
    	dto.setUpdUser(this.getUpdUser());
    	dto.setTimestamp(this.getTimestamp());
    	dto.setSecSendStatusName(this.getSecSendStatusName());
    	dto.setKyaKbn(this.getKyaKbn());
    	dto.setKyaMailAddress(this.getKyaMailAddress());
    	dto.setKyaName(this.getKyaName());
    	dto.setSecSendDatetime(this.getSecSendDatetime());
    	dto.setWaitDomainFlg(this.isWaitDomainFlg());
    	dto.setSecRepKey(this.getSecRepKey());
    	dto.setSenqFromMadd(this.getSenqFromMadd());
    	dto.setSenqFromName(this.getSenqFromName());
    	
    	return dto;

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
	 * @return secRepKey
	 */
	public String getSecRepKey() {
		return secRepKey;
	}
	/**
	 * @param secRepKey 設定する secRepKey
	 */
	public void setSecRepKey(String secRepKey) {
		this.secRepKey = secRepKey;
	}
	/**
	 * @param enqNo 設定する enqNo
	 */
	public void setEnqNo(Integer enqNo) {
		this.enqNo = enqNo;
	}

	
	
	// 20100324 Hamada Add End
}
