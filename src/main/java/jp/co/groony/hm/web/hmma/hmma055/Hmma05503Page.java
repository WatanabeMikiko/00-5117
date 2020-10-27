/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メーリングリスト - メールログ一覧
 * @author shimajiri;2010/06/21
 *
 */
public class Hmma05503Page extends Hmma055Page{

	/*----------------------------------------------*/
	/* 画面遷移用									*/
	/*----------------------------------------------*/
	/**
	 * メーリングリスト名
	 * @author shimajiri;2010/06/21
	 */
	@SubapplicationScope
	public String mailListName;

	/**
	 * メール詳細ページID
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String pageNamePara;

	/**
	 * メール詳細次ページID
	 * @author shimajiri;2010/07/01
	 */
	@SubapplicationScope
	public String nextPageNamePara;

	/**
	 * メール詳細前ページID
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
	 * 件名リスト
	 * @author shimajiri;2010/07/15
	 */
	@SubapplicationScope
	public List<String> subjectList;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * メーリングリスト名
	 * @author shimajiri;2010/06/21
	 */
	@PageScope
	public String mlName;

	/**
	 * 年
	 * @author shimajiri;2010/06/21
	 */
	public String year;

	/**
	 * 年リスト
	 * @author shimajiri;2010/06/21
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 月
	 * @author shimajiri;2010/06/21
	 */
	public String month;

	/**
	 * 月リスト
	 * @author shimajiri;2010/06/21
	 */
	@PageScope
	public List<FormListDto> monthItems;

	/**
	 * メールログIndex
	 * @author shimajiri;2010/06/21
	 */
	public int mailIndex;

	/**
	 * メールログ一覧
	 * @author shimajiri;2010/06/21
	 */
	@PageScope
	public List<MailLogDto> mailItems;

	/**
	 * 日付
	 * @author shimajiri;2010/06/21
	 */
	public String date;

	/**
	 * 件名
	 * @author shimajiri;2010/06/21
	 */
	public String subject;

	/**
	 * 投稿者
	 * @author shimajiri;2010/06/21
	 */
	public String contributor;

	/**
	 * メールページ名
	 * @author shimajiri;2010/06/22
	 */
	public String pageName;

	/**
	 * 表示フラグ
	 * @author shimajiri;2010/06/23
	 */
	@PageScope
	public boolean mailLogDisp;
	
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
	
	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/06/21
	 */
	public Hmma05503Logic hmma05503Logic;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 * @author shimajiri;2010/06/21
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma055_hmma05503";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/06/21
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
//		 メールログ一覧取得
		String page = this.previousViewId;
		if(this.yearPara != null && this.monthPara != null){
			
			this.mailParaItems = 
				this.mailItems = 
					this.hmma05503Logic.getMailLogList(
							this.mailListName.toLowerCase(),
							this.yearPara + "/" + this.monthPara,
							this.searchContributor,
							this.searchSubject,page != null?page.split("/")[4]:"");
			this.subjectList = new ArrayList<String>();
			for(MailLogDto dto:this.mailItems){
				this.subjectList.add(dto.getSubject());
			}
		}else{
			
			this.searchContributor = null;
			this.searchSubject = null;
			this.mailParaItems = 
				this.mailItems = 
					this.hmma05503Logic.getMailLogList(
							this.mailListName.toLowerCase(),
							GrDate.getSysDateTimeStr("yyyy/MM"),
							this.searchContributor != null?this.searchContributor:"" ,
							this.searchSubject != null ? this.searchSubject:"",
							page != null?page.split("/")[4]:"" );
			this.subjectList = new ArrayList<String>();
			for(MailLogDto dto:this.mailItems){
				this.subjectList.add(dto.getSubject());
			}
		}
		
		// 年月の設定
		if(this.mailItems != null && this.mailItems.size() != 0){

			String farstDay = this.mailItems.get(0).getDate();
			// 年
			if(this.yearPara != null){
				this.year = this.yearPara;
			}else{
				this.year = farstDay != null?farstDay.split("/")[0]:GrDate.getSysDateTimeStr("yyyy");
			}
			// 月
			if(this.monthPara != null){
				this.month = this.monthPara;
			}else{
				this.month = farstDay != null?farstDay.split("/")[1]:GrDate.getSysDateTimeStr("MM");
			}
		}
		if(this.mailItems == null || this.mailItems.size() == 0){
			// 年
			this.year = GrDate.getSysDateTimeStr("yyyy");
			// 月
			this.month = GrDate.getSysDateTimeStr("MM");
		}
		// リスト取得
		this.yearItems = this.hmma05503Logic.getYear(this.year);
		this.monthItems = this.hmma05503Logic.getDay();
		
		this.mlName = this.mailListName;

		return null;
	}

	/**
	 * 描画前表示
	 * @author shimajiri;2010/06/21
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
//		//権限設定
//		this.setAuthority();
		// リスト表示フラグ
		if(this.mailItems != null && this.mailItems.size() > 0){
			this.mailLogDisp = true;
		}else{
			this.mailLogDisp = false;
		}
		
		return null;
	}

	/**
	 * メールログ一覧　検索
	 * @author shimajiri;2010/06/21
	 * @return
	 */
	public Class doShowMail(){

		String day = this.year+"/"+this.month;
		this.mailParaItems = this.mailItems = this.hmma05503Logic.getMailLogList(this.mailListName.toLowerCase(),day,this.searchContributor,this.searchSubject,this.previousViewId.split("/")[4]);
		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/
	/**
	 * メール内容表示
	 * @author shimajiri;2010/06/21
	 * @return
	 */
	public Class doHmma05504() {
		this.pageNamePara = this.mailItems.get(this.mailIndex).getPageName();
		try{
			this.nextPageNamePara = this.mailItems.get(this.mailIndex+1).getPageName();
		}catch(IndexOutOfBoundsException e){
			this.nextPageNamePara = null;
		}
		try{
			this.prevPageNamePara = this.mailItems.get(this.mailIndex-1).getPageName();
		}catch(IndexOutOfBoundsException e){
			this.prevPageNamePara = null;
		}
		try{
			String nextSub = this.mailItems.get(this.mailIndex+1).getSubject() != null ? this.mailItems.get(this.mailIndex+1).getSubject():this.subjectList.get(this.mailIndex+1); 
			this.nextSubjectPara = nextSub;
		}catch(Exception e){
			this.nextSubjectPara = null;
		}
		try{
			String prevSub = this.mailItems.get(this.mailIndex-1).getSubject() != null ? this.mailItems.get(this.mailIndex-1).getSubject():this.subjectList.get(this.mailIndex-1); 
			this.prevSubjectPara = prevSub;
		}catch(Exception e){
			this.prevSubjectPara = null;
		}
		
		this.yearPara = this.year;
		this.monthPara = this.month;
		
		return Hmma05504Page.class;
	}

	/**
	 * 戻る
	 * @author shimajiri;2010/06/21
	 * @return
	 */
	public Class doHmma05500() {
		this.yearPara = null;
		this.monthPara = null;
		return Hmma05500Page.class;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/*------onClickイベント---------*/
	/**
	 * メール内容を見る
	 * @author shimajiri;2010/06/21
	 * @return
	 */
	public String getTestlinkOnclick(){
		
		return "document.getElementById('includeChildBody:hmma05503Form:mailItems:" + this.mailIndex + ":doHmma05504').click();";
	}

	/**
	 * 行の色変え
	 * @author shimajiri;2010/06/22
	 * @return
	 */
	public String getmailrowStyleClass(){
		return ((this.mailIndex + 1) % 2) == 1 ?"even":"odd"; 
	}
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
