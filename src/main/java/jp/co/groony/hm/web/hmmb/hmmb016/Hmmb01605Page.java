/**
 * @author shimajiri;2010/11/18
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ジョイントメール - アドレス帳
 * @author shimajiri;2010/11/18
 * 
 * 10/12/13 ootsubo
 * 不要なページの様な気がする為、
 * 当ページへの遷移リンクをコメント化。
 * 万が一、要望があれば復活させる。
 *
 */
public class Hmmb01605Page extends Hmmb016Page {

	/*----------------------------------------------*/
	/* 検索用変数									*/
	/*----------------------------------------------*/
	/**
	 * 検索顧客名
	 * @author shimajiri;2010/11/19
	 */
	public String kyaNameCond;
	
	/**
	 * 検索アドレス
	 * @author shimajiri;2010/11/19
	 */
	public String kyaMailAddressCond;
	
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * アドレスIndex
	 * @author shimajiri;2010/11/18
	 */
	public int addressIndex;

	/**
	 * アドレスリスト
	 * @author shimajiri;2010/11/18
	 */
	public List<KokyakuDto> addressItems;

	/**
	 * 表示名称
	 * @author shimajiri;2010/11/18
	 */
	public String kyaName;

	/*----------------------------------------------*/
	/* 画面定数										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri:2010/11/18
	 */
	public transient Hmmb01605Logic hmmb01605Logic;
	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01605;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01605;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01605;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01605;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01605;
	/**
	 * ページ番号
	 * @author shimajiri;2010/09/06
	 */
	@SubapplicationScope
	public int pageNumHmmb01605;

	/**
	 * ページ番号表示限度数
	 * @author shimajiri;2010/09/06
	 */
	@SubapplicationScope
	public String pageLimHmmb01605;
	
	/**
	 * 初期ページフラグ
	 */
	public boolean initPageFlg;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/11/18
	 * @return
	 */
	public Class initialize() {
		this.searchKokyaku( this.initPageFlg );
		
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/11/18
	 * @return
	 */
	public Class prerender() {
		return null;
	}
	/**
	 * 顧客一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchKokyaku( final boolean initPageFlg ) {

		this.settingPageNumInfo();
		// 全件数取得
		this.allDataCnt = 
			this.hmmb01605Logic.selectKokyakuCnt( this, this.hansokuUserDto.getCompanyCd() );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// 顧客データ一覧の取得（ページ単位）
		this.addressItems = 
			this.hmmb01605Logic.selectKokyaku( this, this.hansokuUserDto.getCompanyCd() );
	}
	/**
	 * ページ遷移操作情報セット
	 * @author shimajiri;2010/11/18
	 */
	private void settingPageNumInfo() {

		this.page = this.page01605 == null ? 0 : this.page01605;
		this.clkPrevFlg = this.clkPrevFlg01605 == null ? false : this.clkPrevFlg01605;
		this.clkNextFlg = this.clkNextFlg01605 == null ? false : this.clkNextFlg01605;
		this.clkLastFlg = this.clkLastFlg01605 == null ? false : this.clkLastFlg01605;
		this.lastPageNum = this.lastPageNum01605 == null ? 0 : this.lastPageNum01605;
		
		this.page01605 = null;
		this.clkPrevFlg01605 = null;
		this.clkNextFlg01605 = null;
		this.clkLastFlg01605 = null;
		this.lastPageNum01605 = null;
	}
	
	/**
	 * 顧客検索
	 * @author shimajiri;2010/11/19
	 * @return
	 */
	public Class doSearch(){
		this.searchKokyaku( true );
		return null;
	}
	
	/**
	 * 現ページ番号設定
	 * ※画面子クラスで実装する
	 */
	public void setPageNum(int pageNum){
		this.pageNumHmmb01605 = pageNum;
	}
	/**
	 * 現ページ番号取得
	 * ※画面子クラスで実装する
	 */
	public int getPageNum(){
		//画面子クラスで実装
		return this.pageNumHmmb01605;
	}

	/**
	 * １ページブロックのページ数取得
	 * ※サブシステム子クラス or 画面子クラスで実装する
	 */
	protected int getPageBlockLimit(){
		//サブシステム子クラス or 画面子クラスで実装する
		return 5;
	}
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※サブシステム子クラス or 画面子クラスで実装する
	 */
	protected int getIniPageLimit(){
		//サブシステム子クラス or 画面子クラスで実装する
		return 10;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	public String getPageLimit() {
		//画面子クラスで実装
		return this.pageLimHmmb01605;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	public void setPageLimit(String pageLimit) {
		//画面子クラスで実装
		this.pageLimHmmb01605 = pageLimit;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	
	/*-Link変更-------------------------------------*/
	/**
	 * 前へ
	 * @author shimajiri;2010/11/18
	 * @return
	 * @throws IOException
	 */
	public String getprevHmma01605Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01605.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&initPageFlg=false" 
		+ "&clkPrevFlg01605=true"
		+ "&clkNextFlg01605=false"
		+ "&pageNumHmmb01605=" + this.pageNumHmmb01605;

	}

	/**
	 * 次へ
	 * @author shimajiri;2010/11/18
	 * @return
	 * @throws IOException
	 */
	public String getnextHmma01605Href()throws IOException{
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01605.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&initPageFlg=false"
		+ "&clkPrevFlg01605=false"
		+ "&clkNextFlg01605=true"
		+ "&pageNumHmmb01605=" + this.pageNumHmmb01605;

	}

	/**
	 * ページ番号
	 * @author shimajiri;2010/11/18
	 * @return
	 */
	public String getpageNumLinksHref()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01605.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&initPageFlg=false"
		+ "&page01605=" + this.pageItems.get(this.pageIndex).getPage();
	}
	
	/**
	 * アドレス選択
	 * @author shimajiri;2010/11/18
	 * @return
	 */
	public String getgoHmmb01605SelectHref()throws IOException{
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01604.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&ssmNo="
		+ "&mailNo="
		+ "&mailAddress=" + this.addressItems.get(this.addressIndex).getKyaMailAddress()
		+ "&insAdd=" + ADDRESS_TO;
		
	}

	/**
	 * アカウントＴｏｐ
	 * @author shimajiri;2010/11/18
	 * @return
	 */
	public String getgoHmmb01601Href()throws IOException{
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01601.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo;
		
	}
	
	/**
	 * メインメニュー
	 * @author shimajiri;2010/11/18
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb00001Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb000/hmmb00001.html"
		+ this.getUrlDefaultParamHmmb();

	}

	/**
	 * HMMB用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMB_LAYOUT_HTML;
	}
}
