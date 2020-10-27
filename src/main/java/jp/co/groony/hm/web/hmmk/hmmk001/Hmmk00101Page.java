/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk001;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.hm.web.hmmk.hmmk010.Hmmk01005Page;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * モバイル－会員メニュー　ページ
 * 
 * 
 * @author fukuie
 *
 */
public class Hmmk00101Page extends HmmkPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
	
/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 予約リストインデックス
	 */
	@PageScope
	public int reservationIndex;
	/**
	 * 予約リスト
	 */
	@SubapplicationScope
	public List<ReservationDto> reservationItems;
	/**
	 * 開始時間
	 */
	@PageScope
	public Timestamp reservationStartTime;
	/**
	 * 開始時間（表示用）
	 */
	@PageScope
	public String reservationStartDateDisp;
	/**
	 * 開始時間（表示用）
	 */
	@PageScope
	public String reservationStartTimeDisp;
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	
	/**
	 * セッションID
	 */
	@PageScope
	public String sessionid;
	
//	/**
//	 * ポイントシステム利用フラグ
//	 */
//	@PageScope
//	public boolean pointActiveFlg;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 予約詳細フラグ
	 */
	public boolean rdFlag = false;

/*----------------------------------------------*/
/* リダイレクト項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 予約DTO
	 */
	@RedirectScope
	public ReservationDto reservationDto;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00101;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00101;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00101;

	/**
	 * 一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00101;

	/**
	 * 一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00101;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00101Logic hmmk00101Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		this.pageLimit00101 = this.hmCommonLogic.getStrParam( null, null, "hmmk00101.page.limit" );
		
		this.allDataCnt = this.hmmk00101Logic.getReservationListAllCnt(this.kokyakuLoginDto);
		
		this.getReservationList(false);
		
		this.pointActiveFlg = this.hmmk00101Logic.getPointActiveFlg(this.kokyakuLoginDto.getCompanyCd());
		
		if(rdFlag) return this.doHmmk01005();
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		
		this.addUrlParam();
		
		return null;
	}

	/**
	 * 予約一覧取得
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void getReservationList(final boolean initPageFlg){
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		
		this.reservationItems = this.hmmk00101Logic.getReservationList(this.kokyakuLoginDto, this);
		
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00101 == null ? 0 : this.page00101;
		this.clkPrevFlg = this.clkPrevFlg00101 == null ? false : this.clkPrevFlg00101;
		this.clkNextFlg = this.clkNextFlg00101 == null ? false : this.clkNextFlg00101;
		
		this.page00101 = null;
		this.clkPrevFlg00101 = null;
		this.clkNextFlg00101 = null;
	}
	
	/**
	 * 次ページリンク先設定(ページ遷移)
	 * 
	 * @author fukuie
	 * @return
	 * @throws IOException
	 */
	public String getnextLinkHref()throws IOException{
		int nextPage = this.getPageNum() + 1;
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk001/hmmk00101.html" + this.getUrlParam() + "&page00101=" + nextPage;
	}
	
	/**
	 * 前ページリンク先設定(ページ遷移)
	 * 
	 * @author fukuie
	 * @return
	 * @throws IOException
	 */
	public String getprevLinkHref()throws IOException{
		int prevPage = this.getPageNum() - 1;
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk001/hmmk00101.html" + this.getUrlParam() + "&page00101=" + prevPage;
	}

	/**
	 * 予約詳細画面遷移
	 * @return
	 */
	public Class doHmmk01005() {
		
		this.reservationDto = this.reservationItems.get(this.reservationIndex);
		
		return Hmmk01005Page.class;
		
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum00101 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum00101;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		
		return this.pageLimit00101;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00101 = pageLimit;
	}

	/**
	 * 客の名前
	 * @return
	 */
	public String getKyaName(){
		return this.kokyakuLoginDto.getKyaName();
	}
	
	/**
	 * ポイント
	 * @return
	 */
	public String getKyaPoint(){
		if(this.kokyakuLoginDto.getKyaPoint() != null){
			return this.kokyakuLoginDto.getKyaPoint().toString();
		}else{
			return "0";
		}
		
	}
	
	/**
	 * 前回からの経過日数
	 * @return
	 */
	public String getElapsedDays(){
		if(this.kokyakuLoginDto.getKyaLastPurchaseDate() == null){
			return "-";
		}else{
			return Integer.valueOf( GrDate.getBetweenDaysTS(this.kokyakuLoginDto.getKyaLastPurchaseDate(), GrDate.getSysTimestamp()) ).toString();
		}
	}
	
	/**
	 * 前へ次へ表示用フラグ
	 * @return
	 */
	public boolean isdspPrevNextFlg(){
		if(this.dspPrevFlg || this.dspNextFlg){
			return true;
		}else{
			return false;
		}
		
	}
	
	/**
	 * 予約あり
	 * @return
	 */
	public boolean isReservation(){
		return (this.reservationItems != null && this.reservationItems.size() > 0 ) ? true : false;
	}
	
	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMK_LAYOUT_HTML;
	}

    
}
