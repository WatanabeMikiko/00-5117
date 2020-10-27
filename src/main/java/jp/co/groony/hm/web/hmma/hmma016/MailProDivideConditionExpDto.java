/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProDivideConditionDto;

/**
 * ジョイントメール振分条件入力項目DTO
 * @author ootsubo
 *
 */
public class MailProDivideConditionExpDto extends MailProDivideConditionDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 113196593800746517L;

	/**
	 * 振分条件リスト
	 */
	private List<FormListDto> mpdItemItems;
	
	/**
	 * メールグループリスト
	 */
	private List<FormListDto> mailGrpCdItems;
	
	/**
	 * 振分条件[メールグループ]が
	 * 選択されていることを示すフラグ
	 */
	private boolean condMakFlg;
	
	private int idx;
	
	/**
	 * コンストラクタ
	 *
	 */
	public MailProDivideConditionExpDto() {};
	
	/**
	 * コンストラクタ
	 * @param newFlg
	 */
	public MailProDivideConditionExpDto	( boolean newFlg ) {
		
		this.setNewFlg( newFlg );
	}
	
	/**
	 * コンストラクタ
	 * @param mpdItemItems
	 * @param mpdItem
	 * @param makKbn
	 * @param makKbnItems
	 */
	public MailProDivideConditionExpDto
	( List<FormListDto> mpdItemItems, String mpdItem, String mpdText, List<FormListDto> mailGrpCdItems, Integer mailGrpCd, boolean newFlg ) {
		
		this.mpdItemItems = mpdItemItems;
		this.setMpdItem( mpdItem );
		this.setMpdText( mpdText );
		this.mailGrpCdItems = mailGrpCdItems;
		this.setMailGrpCd( mailGrpCd );
		this.setNewFlg( newFlg );
	}

	/**
	 * @return makKbnItems
	 */
	public List<FormListDto> getMailGrpCdItems() {
		return mailGrpCdItems;
	}

	/**
	 * @param makKbnItems 設定する makKbnItems
	 */
	public void setMailGrpCdItems(List<FormListDto> mailGrpCdItems) {
		this.mailGrpCdItems = mailGrpCdItems;
	}

	/**
	 * @return mpdItemItems
	 */
	public List<FormListDto> getMpdItemItems() {
		return mpdItemItems;
	}

	/**
	 * @param mpdItemItems 設定する mpdItemItems
	 */
	public void setMpdItemItems(List<FormListDto> mpdItemItems) {
		this.mpdItemItems = mpdItemItems;
	}

	/**
	 * @return condMakFlg
	 */
	public boolean isCondMakFlg() {
		return condMakFlg;
	}

	/**
	 * @param condMakFlg 設定する condMakFlg
	 */
	public void setCondMakFlg(boolean condMakFlg) {
		this.condMakFlg = condMakFlg;
	}

	/**
	 * @return idx
	 */
	public int getIdx() {
		return idx;
	}

	/**
	 * @param idx 設定する idx
	 */
	public void setIdx(int idx) {
		this.idx = idx;
	}

}
