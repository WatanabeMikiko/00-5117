package jp.co.groony.hm.dto;

import java.io.Serializable;

//import java.io.Serializable;

/**
 * ページ遷移用DTO
 * @author T.Anzawa
 *
 */
public class PageMoveDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8124427177321678056L;

	/**
	 * ページ番号
	 */
	private int page;

	/**
	 * 現在表示中のページかどうかのフラグ
	 */
	private boolean nowPageFlg;

	/**
	 * コンストラクタ
	 * @param page
	 * @param nowPageFlg
	 */
	public PageMoveDto(int page, boolean nowPageFlg) {
		super();
		this.page = page;
		this.nowPageFlg = nowPageFlg;
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public boolean isNowPageFlg() {
		return nowPageFlg;
	}

	public void setNowPageFlg(boolean nowPageFlg) {
		this.nowPageFlg = nowPageFlg;
	}


}
