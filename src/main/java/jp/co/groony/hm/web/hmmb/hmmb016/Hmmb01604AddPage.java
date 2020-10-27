/**
 * @author shimajiri;2010/09/10
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 宛先選択画面
 * @author shimajiri;2010/09/10
 *
 */
public class Hmmb01604AddPage extends Hmmb016Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 送信先
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public String mtToAddress;

	/**
	 * Cc
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public String mtCcAddress;

	/**
	 * 自分のアドレスをCcに追加フラグ
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public boolean selfSendFlg;

	/**
	 * Bcc
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public String mtBccAddress;
	
	/**
	 * アドレスIndex
	 * @author shimajiri;2010/09/10
	 */
	public int addressIndex;

	/**
	 * アドレスリスト
	 * @author shimajiri;2010/09/10
	 */
	@PageScope
	public List<KokyakuDto> addressItems;

	/**
	 * 顧客名
	 * @author shimajiri;2010/09/10
	 */
	public String kyaName;
	
	/**
	 * 顧客メールアドレス
	 */
	public String kyaMailAddress;
	
	/**
	 * 一覧チェックボックスフラグ
	 */
	public boolean selectFlg;
	
	/**
	 * 選択する宛先の種別
	 * TO・CC・BCCのいずれかを表す。
	 * ※Hmmb01604Pageとの間で受け渡す。
	 */
	@RedirectScope
	public String insAdd;
	
	/**
	 * 初期ページフラグ
	 * ※Hmmb01604Pageとの間で受け渡す。
	 */
	@RedirectScope
	public boolean initPageFlgHmmb01604Add;
	
	/**
	 * 件名
	 */
	@SubapplicationScope
	public String subject;
	
	/**
	 * 本文
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public String smdBodyText;
	
	/**
	 * 署名
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public String signatureText;

	/**
	 * 顧客名orアドレスの表示
	 * @author shimajiri;2011/01/31
	 */
	public String kyaAddName;
	/*----------------------------------------------*/
	/* 画面定数										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri:2010/09/10
	 */
	public transient Hmmb01604AddLogic hmmb01604AddLogic;
	
	/**
	 * アドレス初期表示限界
	 * @author shimajiri:2011/01/31
	 */
	public static final Integer ADDRESS_MAX_DISP = 10;
	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01604Add;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01604Add;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01604Add;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01604Add;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01604Add;
	/**
	 * ページ番号
	 * @author shimajiri;2010/09/06
	 */
	@SubapplicationScope
	public int pageNumHmmb01604Add;

	/**
	 * ページ番号表示限度数
	 * @author shimajiri;2010/09/06
	 */
	@SubapplicationScope
	public String pageLimHmmb01604Add;
	
	/*----------------------------------------------*/
	/* 検索用変数									*/
	/*----------------------------------------------*/
	/**
	 * 検索顧客名
	 */
	@PageScope
	public String kyaNameCond;
	
	/**
	 * 検索アドレス
	 */
	@PageScope
	public String kyaMailAddressCond;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/09/10
	 * @return
	 */
	public Class initialize() {

		doSearch();
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/09/10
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
			this.hmmb01604AddLogic.selectKokyakuCnt( this, this.hansokuUserDto.getCompanyCd() );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// メールデータ一覧の取得（ページ単位）
		this.addressItems = 
			this.hmmb01604AddLogic.selectKokyaku( this, this.hansokuUserDto.getCompanyCd() );
	}
	/**
	 * ページ遷移操作情報セット
	 * @author shimajiri;2010/09/10
	 */
	private void settingPageNumInfo() {

		this.page = this.page01604Add == null ? 0 : this.page01604Add;
		this.clkPrevFlg = this.clkPrevFlg01604Add == null ? false : this.clkPrevFlg01604Add;
		this.clkNextFlg = this.clkNextFlg01604Add == null ? false : this.clkNextFlg01604Add;
		this.clkLastFlg = this.clkLastFlg01604Add == null ? false : this.clkLastFlg01604Add;
		this.lastPageNum = this.lastPageNum01604Add == null ? 0 : this.lastPageNum01604Add;
		
		this.page01604Add = null;
		this.clkPrevFlg01604Add = null;
		this.clkNextFlg01604Add = null;
		this.clkLastFlg01604Add = null;
		this.lastPageNum01604Add = null;
	}
	
	/**
	 * 選択したアドレスを設定し、メール編集画面に遷移する。
	 * @return
	 */
	public Class doSelectTargetAddress() {
		
		if( null == this.addressItems ) {
			return Hmmb01604Page.class;
		}
		
		StringBuilder sb = new StringBuilder();
		
		for( KokyakuDto kokyakuDto : this.addressItems ) {
			
			if( true == kokyakuDto.isSelectFlg() ) {
				sb.append( kokyakuDto.getKyaMailAddress() + ";" );
			}
		}
		
		if( false == GrStr.isBlank( sb.toString() ) ) {
			
			if( true == ADDRESS_TO.equals(this.insAdd) ) {
				
				// To
				if( null == this.mtToAddress ) {
					this.mtToAddress = "";
				}
				if( false == GrStr.isBlank( this.mtToAddress ) && false == ";".equals( this.mtToAddress.substring( this.mtToAddress.length() - 1 ) ) ) {
					this.mtToAddress += ";";
				}
				this.mtToAddress = (GrStr.isBlank(this.mtToAddress) == false ? this.mtToAddress : "" ) + sb.toString();
				
			}else if( true == ADDRESS_CC.equals(this.insAdd) ) {
				
				// Cc
				if( null == this.mtCcAddress ) {
					this.mtCcAddress = "";
				}
				if( false == GrStr.isBlank( this.mtCcAddress ) && false == ";".equals( this.mtCcAddress.substring( this.mtCcAddress.length() - 1 ) ) ) {
					this.mtCcAddress += ";";
				}
				this.mtCcAddress = (GrStr.isBlank(this.mtCcAddress) == false ? this.mtCcAddress : "" ) + sb.toString();
				
			}else if( true == ADDRESS_BCC.equals(this.insAdd) ) {
				
				// Bcc
				if( null == this.mtBccAddress ) {
					this.mtBccAddress = "";
				}
				if( false == GrStr.isBlank( this.mtBccAddress ) && false == ";".equals( this.mtBccAddress.substring( this.mtBccAddress.length() - 1 ) ) ) {
					this.mtBccAddress += ";";
				}
				this.mtBccAddress = (GrStr.isBlank(this.mtBccAddress) == false ? this.mtBccAddress : "" ) + sb.toString();
			}
		}
		
		return Hmmb01604Page.class;
	}
	
	/**
	 * 顧客検索
	 * @return
	 */
	public Class doSearch(){
		
		this.searchKokyaku( true );
		
		if( ADDRESS_MAX_DISP < this.allDataCnt ) {
			Object[] args = { this.allDataCnt, this.addressItems.size() };
			FacesMessageUtil.addInfoMessage( "Iapp116a", args );
		}
		
		return null;
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	
	/*-Link変更-------------------------------------*/
	/**
	 * 前へ
	 * @author shimajiri;2010/09/10
	 * @return
	 * @throws IOException
	 */
	public String getprevHmma01604AddHref()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01604Add.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&initPageFlgHmmb01604Add=false" 
		+ "&clkPrevFlg01604Add=true"
		+ "&clkNextFlg01604Add=false"
		+ "&pageNumHmmb01604Add=" + this.pageNumHmmb01604Add
		+ "&insAdd=" + this.insAdd;

	}

	/**
	 * 次へ
	 * @author shimajiri;2010/09/10
	 * @return
	 * @throws IOException
	 */
	public String getnextHmma01604AddHref()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01604Add.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&initPageFlgHmmb01604Add=false"
		+ "&clkPrevFlg01604Add=false"
		+ "&clkNextFlg01604Add=true"
		+ "&pageNumHmmb01604Add=" + this.pageNumHmmb01604Add
		+ "&insAdd=" + this.insAdd;

	}

	/**
	 * ページ番号リンク
	 * @author shimajiri;2010/09/10
	 * @return
	 */
	public String getpageNumLinksHref()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01604Add.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&initPageFlgHmmb01604Add=false"
		+ "&page01604Add=" + this.pageItems.get(this.pageIndex).getPage()
		+ "&insAdd=" + this.insAdd;
	}

	/**
	 * 送信メール編集画面へのリンク
	 * @author shimajiri;2010/09/10
	 * @return
	 */
	public String getgoHmmb01604Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01604.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo;
		
	}
	
	/**
	 * メインメニュー
	 * @author shimajiri;2010/09/10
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
	 * [対象を追加]ボタン 表示・非表示
	 * @return
	 */
	public String getDispDoSelectTargetAddressStyle() {
		
		if( 0 >= this.allDataCnt ) {
			return "display:none;";
		} else {
			return "display:inline;";
		}
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	
	/**
	 * HMMB用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMB_LAYOUT_HTML;
	}
	
	/**
	 * 現ページ番号設定
	 * ※画面子クラスで実装する
	 */
	public void setPageNum(int pageNum){
		this.pageNumHmmb01604Add = pageNum;
	}
	/**
	 * 現ページ番号取得
	 * ※画面子クラスで実装する
	 */
	public int getPageNum(){
		//画面子クラスで実装
		return this.pageNumHmmb01604Add;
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
//		return this.pageLimHmmb01604Add;
		return "20";
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	public void setPageLimit(String pageLimit) {
		//画面子クラスで実装
		this.pageLimHmmb01604Add = pageLimit;
	}
}
