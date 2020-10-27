/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma025;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.PageMoveDto;

/**
 * LlitBox戻りページ項目維持DTO
 * @author matuda
 *
 */
public class PageBackUpDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5205341743171326284L;
	
	/**
	 * ページ番号リスト
	 */
	private List<PageMoveDto> pageItems;
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	private int page;
	/**
	 * ページ番号リスト項目（現在表示中のページかどうかのフラグ）
	 */
	private boolean nowPageFlg;
	/**
	 * 最終ページクリックフラグ
	 */
	private boolean clkLastFlg;
	/**
	 * 最終ページ番号
	 */
	private int lastPageNum;
	/**
	 * 前へクリックフラグ
	 */
	private boolean clkPrevFlg;
	/**
	 * 次へクリックフラグ
	 */
	private boolean clkNextFlg;
	/**
	 * 前へブロッククリックフラグ
	 */
	private boolean clkPrevBlockFlg;
	/**
	 * 次へブロッククリックフラグ
	 */
	private boolean clkNextBlockFlg;
	/**
	 * 前へ表示用フラグ
	 */
	private boolean dspPrevFlg;
	/**
	 * 次へ表示用フラグ
	 */
	private boolean dspNextFlg;
	/**
	 * 前ページブロックへ表示用フラグ
	 */
	private boolean dspPrevBlockFlg;
	/**
	 * 次ページブロックへ表示用フラグ
	 */
	private boolean dspNextBlockFlg;
	/**
	 * データ全件数
	 */
	private int allDataCnt;
	/**
	 * ページ内の表示開始データカウント
	 */
	private int dispCntFrom;
	/**
	 * ページ内の表示終了データ番カウント
	 */
	private int dispCntTo;
	/**
	 * 1ページブロックのページ数
	 */
	private int pageBlockLimit;
	public int getAllDataCnt() {
		return allDataCnt;
	}
	public void setAllDataCnt(int allDataCnt) {
		this.allDataCnt = allDataCnt;
	}
	public boolean isClkLastFlg() {
		return clkLastFlg;
	}
	public void setClkLastFlg(boolean clkLastFlg) {
		this.clkLastFlg = clkLastFlg;
	}
	public boolean isClkNextBlockFlg() {
		return clkNextBlockFlg;
	}
	public void setClkNextBlockFlg(boolean clkNextBlockFlg) {
		this.clkNextBlockFlg = clkNextBlockFlg;
	}
	public boolean isClkNextFlg() {
		return clkNextFlg;
	}
	public void setClkNextFlg(boolean clkNextFlg) {
		this.clkNextFlg = clkNextFlg;
	}
	public boolean isClkPrevBlockFlg() {
		return clkPrevBlockFlg;
	}
	public void setClkPrevBlockFlg(boolean clkPrevBlockFlg) {
		this.clkPrevBlockFlg = clkPrevBlockFlg;
	}
	public boolean isClkPrevFlg() {
		return clkPrevFlg;
	}
	public void setClkPrevFlg(boolean clkPrevFlg) {
		this.clkPrevFlg = clkPrevFlg;
	}
	public int getDispCntFrom() {
		return dispCntFrom;
	}
	public void setDispCntFrom(int dispCntFrom) {
		this.dispCntFrom = dispCntFrom;
	}
	public int getDispCntTo() {
		return dispCntTo;
	}
	public void setDispCntTo(int dispCntTo) {
		this.dispCntTo = dispCntTo;
	}
	public boolean isDspNextBlockFlg() {
		return dspNextBlockFlg;
	}
	public void setDspNextBlockFlg(boolean dspNextBlockFlg) {
		this.dspNextBlockFlg = dspNextBlockFlg;
	}
	public boolean isDspNextFlg() {
		return dspNextFlg;
	}
	public void setDspNextFlg(boolean dspNextFlg) {
		this.dspNextFlg = dspNextFlg;
	}
	public boolean isDspPrevBlockFlg() {
		return dspPrevBlockFlg;
	}
	public void setDspPrevBlockFlg(boolean dspPrevBlockFlg) {
		this.dspPrevBlockFlg = dspPrevBlockFlg;
	}
	public boolean isDspPrevFlg() {
		return dspPrevFlg;
	}
	public void setDspPrevFlg(boolean dspPrevFlg) {
		this.dspPrevFlg = dspPrevFlg;
	}
	public int getLastPageNum() {
		return lastPageNum;
	}
	public void setLastPageNum(int lastPageNum) {
		this.lastPageNum = lastPageNum;
	}
	public boolean isNowPageFlg() {
		return nowPageFlg;
	}
	public void setNowPageFlg(boolean nowPageFlg) {
		this.nowPageFlg = nowPageFlg;
	}
	public int getPage() {
		return page;
	}
	public void setPage(int page) {
		this.page = page;
	}
	public int getPageBlockLimit() {
		return pageBlockLimit;
	}
	public void setPageBlockLimit(int pageBlockLimit) {
		this.pageBlockLimit = pageBlockLimit;
	}
	public List<PageMoveDto> getPageItems() {
		return pageItems;
	}
	public void setPageItems(List<PageMoveDto> pageItems) {
		this.pageItems = pageItems;
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
