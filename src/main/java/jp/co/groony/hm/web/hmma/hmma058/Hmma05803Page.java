/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.io.IOException;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 新着メール表示ガジェット
 * @author ootsubo
 *
 */
public class Hmma05803Page extends Hmma058Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05803Logic hmma05803Logic;
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	/**
	 * フォルダリスト
	 */
	@PageScope
	public List<MailProFolderDto> mpfItems;
	
	/**
	 * フォルダリスト インデックス
	 */
	public int mpfIndex;
	
	/**
	 * アプリ名
	 */
	public String mpaName;
	
	/**
	 * メールアドレス
	 */
	public String mpaMailAddress;
	
	/**
	 * フォルダ名
	 */
	public String mpfName;
	
	/**
	 * 受信メールリスト
	 */
	@PageScope
	public List<ReceiptMailDataDto> rmdItems;
	
	/**
	 * 受信メールリスト インデックス
	 */
	public int rmdIndex;
	
	/**
	 * 件名
	 */
	public String rmdSubject;
	
	/**
	 * 差出人名
	 */
	public String rmdFromName;
	
	/**
	 * 日時
	 */
	public String rmdReceptDateStr;
	
/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException, MessagingException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 画面に表示する情報を取得
		this.settingDispData();

		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 不要なメッセージを消去
		this.clearMessages();
		
		return null;
	}
	
	/**
	 * 画面に表示する情報を取得
	 *
	 */
	public void settingDispData() {
		
		this.mpfItems = 
			this.hmma05803Logic.getMpfList( 
					this.getHansokuUserDto().getCompanyCd(), 
					this.getHansokuUserDto().getHaUserId() );
	}
	

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
	/**
	 * 件名リンク設定
	 */
	public String getRmdSubjectLinkHref() {
		
		if( null == this.rmdItems || 0 == this.rmdItems.size() ) {
			return "";
		}
		
		ReceiptMailDataDto rmdDto = this.rmdItems.get( this.rmdIndex );
		
		StringBuilder sb = new StringBuilder();
		try {
			sb.append( this.hmProp.rPropStr("hmma.webapp.view.url") + "hmma/hmma016/hmma01602.html" );
		} catch( IOException e ) {
			sb.append( "../hmma016/hmma01602.html" );
		}
		sb.append( "?mdNo=" + rmdDto.getRmdNo() );
//		sb.append( "&mailDataAllCnt=" + this.mailDataAllCntAjaxParam );
//		sb.append( "&selMailDataIndex=" + this.mailDataIdxAjaxParam );
		sb.append( "&selMpaNo=" + rmdDto.getMpaNo() );
		sb.append( "&selMpfNo=" + rmdDto.getMpfNo() );
//		sb.append( "&selMpfRowIdx=" + this.selMpfRowIdxAjaxParam );
//		sb.append( "&selMpfColIdx=" + this.selMpfColIdxAjaxParam );
		sb.append( "&mailDataUpdDate=" + rmdDto.getTimestamp().toString() );
//		sb.append( "&dispHtmlMail=" + mailDetailDataJsonDto.isDispHtmlMail() );
//		sb.append( "&smdFlg=" + this.smdFlgAjaxParam );
//		sb.append( "&errorMsgNo=" );
//		sb.append( "&pageLimit01600=" + this.pageLimit01600AjaxParam );
//		sb.append( "&pageNum01600=" + this.pageNum01600AjaxParam );
		sb.append( "&nowDateTime=" + GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMddHHmmssSSS" ) );
		sb.append( "&directAccessFlg=true" );
		return sb.toString();
	}
	
	/**
	 * [もっと見る]リンク 
	 * @return
	 */
	public String getGoHmma01600Href() {
		
		if( null == this.mpfItems || 0 == this.mpfItems.size() ) {
			return "";
		}
		
		MailProFolderDto mpfdDto = this.mpfItems.get( this.mpfIndex );
		
		StringBuilder sb = new StringBuilder();
		try {
			sb.append( this.hmProp.rPropStr("hmma.webapp.view.url") + "hmma/hmma016/hmma01600.html" );
		} catch( IOException e ) {
			sb.append( "../hmma016/hmma01600.html" );
		}
		sb.append( "?selListMpaNo=" + mpfdDto.getMpaNo() );
		sb.append( "&selMpfNo=" + mpfdDto.getMpfNo() );
		sb.append( "&fromGadgetRedirectFlg=" + "true" );
		sb.append( "&prevNoSideMenuFlg=" + "true" );
		sb.append( "&nowDateTime=" + GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMddHHmmssSSS" ) );
		return sb.toString();
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return null;
	}
}
