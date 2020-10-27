/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.Serializable;


/**
 * メール基本情報DTO
 * @author ootsubo
 *
 */
public class MailStdDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1921145174345428924L;

/*----------------------------------------------*/
/* 受信・送信共通項目							*/
/*----------------------------------------------*/
	/**
	 * メール番号
	 */
	private Integer mdNo;

	
	/**
	 * 受信・送信データ判断フラグ
	 * (false：受信  true：送信)
	 */
	private boolean smdFlg;


	/**
	 * @return mdNo
	 */
	public Integer getMdNo() {
		return mdNo;
	}


	/**
	 * @param mdNo 設定する mdNo
	 */
	public void setMdNo(Integer mdNo) {
		this.mdNo = mdNo;
	}


	/**
	 * @return smdFlg
	 */
	public boolean isSmdFlg() {
		return smdFlg;
	}


	/**
	 * @param smdFlg 設定する smdFlg
	 */
	public void setSmdFlg(boolean smdFlg) {
		this.smdFlg = smdFlg;
	}
}
