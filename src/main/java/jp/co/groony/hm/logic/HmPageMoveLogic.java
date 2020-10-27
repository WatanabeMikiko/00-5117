/**
 * 
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmPage;
import jp.co.groony.hm.dto.PageMoveDto;


/**
 * ページ遷移ロジック
 * ※本ロジックはSeasarコンポーネントとしての利用を想定していません。
 * @author T.Anzawa
 *
 */
public class HmPageMoveLogic {

	/**
	 * 1ページの表示件数
	 */
	private int pageLimit;
	/**
	 * 1ページブロックの表示ページ数
	 */
	private int pageBlockLimit;
	/**
	 * ページ番号リスト
	 */
	private List<PageMoveDto> pageList;
	/**
	 * 最終ページ番号
	 */
	private int lastPageNum;
	/**
	 * 前へ表示フラグ
	 */
	private boolean dspPrevFlg;
	/**
	 * 次へ表示フラグ
	 */
	private boolean dspNextFlg;
	/**
	 * 前ページブロックへ表示フラグ
	 */
	private boolean dspPrevBlockFlg;
	/**
	 * 次ページブロックへ表示フラグ
	 */
	private boolean dspNextBlockFlg;
	/**
	 * 現在の表示の開始位置
	 */
	private int dispCntFrom;
	/**
	 * 現在の表示の終了位置
	 */
	private int dispCntTo;

	/**
	 * デフォルトコンストラクタ
	 * @param pageLimit
	 * @param pageBlockLimit
	 */
	public HmPageMoveLogic() {
		super();
	}

	/**
	 * コンストラクタ
	 * @param pageLimit
	 * @param pageBlockLimit
	 */
	public HmPageMoveLogic(final int pageLimit, final int pageBlockLimit) {
		super();
		this.pageLimit = pageLimit;
		this.pageBlockLimit = pageBlockLimit;
		this.lastPageNum = 0;
		this.dispCntFrom = 0;
		this.dispCntTo = 0;
		
	}

	/**
	 * ページ計算
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	public int calPageNum(final HmPage hmPage, final boolean initPageFlg){
		
		int pageNum;

		if(true == initPageFlg){
			//初期ページ設定指示のある場合は1ページ目を表示
			pageNum = 1;
		}else if(0 != hmPage.page){
			//ページ番号クリック
			pageNum = hmPage.page;
		}else if(true == hmPage.clkPrevFlg){
			//前へクリック
			pageNum = hmPage.getPageNum() - 1;
		}else if(true == hmPage.clkNextFlg){
			//次へクリック
			pageNum = hmPage.getPageNum() + 1;
		}else if(true == hmPage.clkNextBlockFlg){
			//次へブロッククリック
			int pageBlockNum = hmPage.getPageNum() / this.pageBlockLimit;
			if( hmPage.getPageNum() % this.pageBlockLimit > 0 ) pageBlockNum ++;
			int page = ( pageBlockNum * this.pageBlockLimit ) + 1;	// 次ページブロックの最初のページを設定
			pageNum = page;
		}else if(true == hmPage.clkPrevBlockFlg){
			//前へブロッククリック
			int pageBlockNum = hmPage.getPageNum() / this.pageBlockLimit;
			if( hmPage.getPageNum() % this.pageBlockLimit > 0 ) pageBlockNum ++;
			int page = ( pageBlockNum -1 ) * this.pageBlockLimit;	// 前ページブロックの最後のページを設定
			pageNum = page;
		}else if(true == hmPage.clkLastFlg){
			//最終ページ番号をクリック
			pageNum = hmPage.lastPageNum;
		}else if(0 != hmPage.getPageNum()){
			//自画面サブミット時や他画面から戻った場合（現ページ番号が保持されている）
			pageNum = hmPage.getPageNum();
		}else{
			//その他の場合はとりあえず1ページ目を
			pageNum = 1;
		}
		
		return pageNum;
	}
	
	/**
	 * ページ遷移情報の作成
	 * @param 表示するページ番号
	 * @param 全データ件数
	 */
	public void makePageMoveInfo(final int pageNum, final int allDataCnt ){
		
		// 全ページ数計算
		this.lastPageNum = allDataCnt / this.pageLimit;
		if( allDataCnt % this.pageLimit > 0 ){
			this.lastPageNum ++;
		}
		
		// ページブロック番号を計算
		int pageBlockNum = pageNum / this.pageBlockLimit;
		if( pageNum % this.pageBlockLimit > 0 ) pageBlockNum ++;
		
		// ページブロックの開始ページ番号（前ブロックまでの総ページ数+1）
		int staPage = ((pageBlockNum-1) * this.pageBlockLimit) + 1;
		// ページブロックの終了ページ番号
		int endPage;
		if( (pageBlockNum * this.pageBlockLimit) < this.lastPageNum ){
			endPage = pageBlockNum * this.pageBlockLimit;
		}else{
			endPage = this.lastPageNum;
		}
		// 2ページ以上あれば⇒ページ番号リストの設定
		this.pageList = new ArrayList<PageMoveDto>();
		if(1 < this.lastPageNum){
			for( int i=staPage; i<=endPage; i++ ){
				// ページ番号セット
				boolean nowPageFlg = false;
				if(i == pageNum){
					nowPageFlg = true;
				}
				this.pageList.add(new PageMoveDto(i, nowPageFlg));
			}
		}
		// 表示終了位置 = 選択ページ * 表示件数
		int end = (pageNum * this.pageLimit);
		int tmpPage = pageNum;
		//表示終了位置がデータ件数を超えている場合はページ番号を１つ戻す
		if ((end - this.pageLimit) > allDataCnt) {
			tmpPage--;
			end = (tmpPage * this.pageLimit);
		}
		// 表示開始位置 = 終了位置 - 表示件数 + 1
		this.dispCntFrom = end - this.pageLimit + 1;
		if( allDataCnt == 0 ){
			this.dispCntFrom = 0;
		}
		this.dispCntTo = this.dispCntFrom + this.pageLimit -1;
		if( this.dispCntTo > allDataCnt ){
			this.dispCntTo = allDataCnt;
		}    	
		
		// 「前へ」フラグ  選択ページ > 1
		if( tmpPage > 1 ){
			this.dspPrevFlg = true;
		}else{
			this.dspPrevFlg = false;
		}
		
		// 「次へ」フラグ  全ページ数 == 選択ページ 
		if( this.lastPageNum > tmpPage ){
			this.dspNextFlg = true;
		}else{
			this.dspNextFlg = false;
		}
		
		// 前ページブロック表示フラグの設定
		if( pageNum > this.pageBlockLimit ){
			// 選択ページが１ページブロックのページ数より大きければ表示
			this.dspPrevBlockFlg = true;
		}else{
			this.dspPrevBlockFlg = false;
		}
		
		// 次ページブロック表示フラグの設定
		if( (pageBlockNum * this.pageBlockLimit) < this.lastPageNum ){
			this.dspNextBlockFlg = true;
		}else{
			this.dspNextBlockFlg = false;
		}
		
	}

	public List<PageMoveDto> getPageList() {
		return pageList;
	}
	public boolean isDspPrevFlg() {
		return dspPrevFlg;
	}
	public boolean isDspNextFlg() {
		return dspNextFlg;
	}
	public int getPageLimit() {
		return pageLimit;
	}
	public int getPageBlockLimit() {
		return pageBlockLimit;
	}
	public boolean isDspPrevBlockFlg() {
		return dspPrevBlockFlg;
	}
	public boolean isDspNextBlockFlg() {
		return dspNextBlockFlg;
	}
	public int getDispCntFrom() {
		//2010/07/19 ikemoto postgresql8.4からoffsetが-1がエラーになる。
		//pageクラスでdispCntFrom-1で使用しているので0ならば1を返す
		if (dispCntFrom <= 0) {
			return 1;
		} else {
			return dispCntFrom;
		}
	}

	public int getDispCntTo() {
		//2010/07/19 ikemoto postgresql8.4からoffsetが-1がエラーになる。
		//pageクラスでdispCntTo-1で使用しているので0ならば1を返す
		if (dispCntTo <= 0) {
			return 1;
		} else {
			return dispCntTo;
		}
	}

	public int getLastPageNum() {
		return lastPageNum;
	}
	
}
