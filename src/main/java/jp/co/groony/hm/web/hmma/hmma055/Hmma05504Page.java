/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メールログ詳細
 * @author shimajiri;2010/06/22
 *
 */
public class Hmma05504Page extends Hmma055Page{

	/*----------------------------------------------*/
	/* 画面遷移用									*/
	/*----------------------------------------------*/
	/**
	 * メーリングリスト名
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String mailListName;

	/**
	 * メールログページID
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String pageNamePara;

	/**
	 * メール詳細ページID
	 * @author shimajiri;2010/07/01
	 */
	@SubapplicationScope
	public String nextPageNamePara;

	/**
	 * メール詳細ページID
	 * @author shimajiri;2010/07/01
	 */
	@SubapplicationScope
	public String prevPageNamePara;
	
	/**
	 * メール詳細次ページ件名
	 * @author shimajiri;2010/07/01
	 */
	@SubapplicationScope
	public String nextSubjectPara;

	/**
	 * メール詳細前ページ件名
	 * @author shimajiri;2010/07/01
	 */
	@SubapplicationScope
	public String prevSubjectPara;

	/**
	 * 年
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String yearPara;

	/**
	 * 月
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String monthPara;
	
	/**
	 * メーリングリスト(画面遷移用)
	 * @author shimajiri;2010/07/02
	 */
	@SubapplicationScope
	public List<MailLogDto> mailParaItems;
	
	/**
	 * 検索用件名
	 * @author shimajiri;2010/07/06
	 */
	@SubapplicationScope
	public String searchSubject;
	
	/**
	 * 検索用投稿者
	 * @author shimajiri;2010/07/06
	 */
	@SubapplicationScope
	public String searchContributor;
	
	/**
	 * メール返信＆送信先
	 * @author shimajiri;2010/07/08
	 */
	@SubapplicationScope
	public String goToAddress;
	
	/**
	 * 新規ウィンドウパラメータ
	 * @author shimajiri;2010/07/09
	 */
	@SubapplicationScope
	public String newWinPara;
	
	/**
	 * 返信用パラメータ
	 * @author shimajiri;2010/07/10
	 */
	@SubapplicationScope
	public String inReplyTo;
	
	/**
	 * 返信元のMessageId(複数になっている時あり\nで区切られている)
	 * @author shimajiri;2010/07/11
	 */
	@SubapplicationScope
	public String ReferencesId;
	
	/**
	 * 件名リスト
	 * @author shimajiri;2010/07/15
	 */
	@SubapplicationScope
	public List<String> subjectList;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 投稿者
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String contributor;

	/**
	 * 投稿日付
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String postingDate;

	/**
	 * 件名
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String subjectDisp;

	/**
	 * 本文
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String body;

	/**
	 * 前の件名
	 * @author shimajiri;2010/07/02
	 */
	public String prevSubject;

	/**
	 * 前の件名
	 * @author shimajiri;2010/07/02
	 */
	public String nextSubject;
	
	/**
	 * メール送信画面で返信時の
	 * @author shimajiri;2010/07/09
	 */
	public String datePara;
	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/06/22
	 */
	public Hmma05504Logic hmma05504Logic;
	/*---------------------------------------*/
	/*-画像関係変数							-*/
	/*---------------------------------------*/
	/**
	 * 画像パス
	 * @author shimajiri;2010/05/28
	 */
	@PageScope
	public String tempData;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 * @author shimajiri;2010/06/22
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma055_hmma05504";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/06/22
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/06/22
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
//		//権限設定
//		this.setAuthority();
		String mail = this.hmma05504Logic.getMailDetails(this.mailListName,this.yearPara,this.monthPara,this.pageNamePara);
		this.contributor = this.hmma05504Logic.getMailContributor(mail);
		this.postingDate = this.hmma05504Logic.getMailPostingDate(mail);
		this.subjectDisp = this.hmma05504Logic.getMailSubject(mail);
		this.body = this.hmma05504Logic.getMailBody(mail).replace("&amp;gt;", ">");

		this.inReplyTo = this.hmma05504Logic.getInReplyTo(mail);
		
		this.goToAddress = this.hmma05504Logic.getMailReply(mail).replace("%40", "@");
		
		this.prevSubject = this.prevSubjectPara!=null?this.prevSubjectPara.replace("&nbsp;", ""):"";
		this.nextSubject = this.nextSubjectPara!= null?this.nextSubjectPara.replace("&nbsp;", ""):"";
		
		this.datePara = this.postingDate.substring(0,this.postingDate.indexOf("(") - 1).replace("年", "/").replace("月", "/").replace("日", "");
		this.datePara += " "+this.postingDate.substring(this.postingDate.indexOf(")")+1);
		
		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/
	/**
	 * ログ一覧に戻る
	 * @author shimajiri;2010/06/22
	 * @return
	 */
	public Class doHmma05503() {
		return Hmma05503Page.class;
	}

	/**
	 * MLTopに戻る
	 * @author shimajiri;2010/06/22
	 * @return
	 */
	public Class doHmma05500() {
		return Hmma05500Page.class;
	}
	
	/**
	 * 前のメールIDと件名
	 * @author shimajiri;2010/07/02
	 * @return
	 */
	public Class doPrevSubject(){
		MailLogDto dto = new MailLogDto();
		dto = this.hmma05504Logic.getPrevLog(this.mailParaItems, this.pageNamePara);
		
		this.nextPageNamePara = this.pageNamePara;
		this.nextSubjectPara = this.subjectDisp.substring(1).replace("&nbsp;", "");
		this.pageNamePara=this.prevPageNamePara;
		this.subjectDisp = this.prevSubjectPara.replace("&nbsp;", "");

		if(dto != null ){
			
			this.prevPageNamePara = dto.getPageName();
			this.prevSubjectPara = dto.getSubject().replace("&nbsp;", "");
		}else{
			this.prevPageNamePara = null;
			this.prevSubjectPara = null;
		}
		return null;
	}
	
	/**
	 * 次のメールIDと件名
	 * @author shimajiri;2010/07/02
	 * @return
	 */
	public Class doNextSubject(){
		MailLogDto dto = new MailLogDto();
		dto = this.hmma05504Logic.getNextLog(this.mailParaItems, this.pageNamePara);
		this.prevPageNamePara = this.pageNamePara;
		this.prevSubjectPara = this.subjectDisp.substring(1).replace("&nbsp;", "");
		this.pageNamePara=this.nextPageNamePara;
		this.subjectDisp = this.nextSubjectPara.replace("&nbsp;", "");
		if(dto != null){
			this.nextPageNamePara = dto.getPageName();
			this.nextSubjectPara = dto.getSubject().replace("&nbsp;", "");
		}else{
			this.nextPageNamePara = null;
			this.nextSubjectPara = null;
		}
		
		return null;
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @author shimajiri;2010/06/05
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
