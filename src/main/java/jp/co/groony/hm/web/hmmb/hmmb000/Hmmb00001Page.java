/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.TodoInfoDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.web.hmma.hmma016.MailDataDto;
import jp.co.groony.hm.web.hmmb.HmmbPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * メインメニュー(モバイル)
 * @author shimajiri
 * Date:2010/04/08
 */
public class Hmmb00001Page extends HmmbPage{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 表示メニューリスト
	 */
	@PageScope
	public List<UserServiceMenyuDto> menyuItems;

	/**
	 * 表示メニューIndex
	 */
	@PageScope
	public int menyuIndex;

	/**
	 * サービス名
	 */
	@PageScope
	public String serviceName;

	/**
	 * ToDoリスト
	 */
	@PageScope
	public List<TodoInfoDto> toDoItems;

	/**
	 * ToDoインデックス
	 */
	@PageScope
	public int toDoIndex;

	/**
	 * ToDo内容
	 */
	@PageScope
	public String tiTextLimitcut;
	/**
	 * 販促ユーザ名
	 */
	@PageScope
	public String haUserId;

	/**
	 * メール受信リスト
	 */
	@PageScope
	public List<MailDataDto> catchMailItems;

	/**
	 * メール受信Index
	 * @author shimajiri;2010/09/01
	 */
	public int catchMailIndex;
	
	/**
	 * 件名
	 * @author shimajiri;2010/09/07
	 */
	public String subject;
	
	/**
	 * 
	 * @author shimajiri;2010/09/07
	 */
	public String name;
	
	/**
	 * 
	 * @author shimajiri;2010/09/07
	 */
	public String mdDateStr;
	
	/**
	 * 
	 */
	public boolean todoDispFlg;

	/**
	 * 
	 */
	public boolean mailDispFlg;
	
	/**
	 * [ログアウト]ボタン押下を示すフラグ
	 */
	@SubapplicationScope
	public boolean logoutFlg;
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	@PageScope
	public Hmmb00001Logic hmmb00001Logic;
	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri
	 * @return
	 */
	public Class initialize() {
		this.sessionCompanyCd = this.hansokuUserDto.getCompanyCd();
		// todo取得
		this.toDoItems = this.hmmb00001Logic.getTodoList(this);

		if(this.toDoItems != null && this.toDoItems.size() > 0){
			this.todoDispFlg = true;
		}
		// メール表示
		this.catchMailItems = new ArrayList<MailDataDto>();
		// アカウントNOの取得方法は？
		this.catchMailItems = this.hmmb00001Logic.getNewMailList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
		// メールリストがあればフラグtrue
		if(this.catchMailItems != null && this.catchMailItems.size() > 0){
			this.mailDispFlg = true;
		}
//		// メニューリスト取得
//		this.menyuItems = 
//			this.hmmb00001Logic.userServiceMenyuDao.selectByUsgDispOrder(
//					this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getCompanyCd());
//		if(this.menyuItems != null){
//
//			// ページIdを「Hmma」から「Hmmb」に変更
//			// （PC用からモバイル用に変更）
//			for( UserServiceMenyuDto dto:this.menyuItems ){
//
//				dto.setSrvPageId( dto.getSrvPageId().replace("a", "b") ); 
//			}
//			// ジョイントメールをメニューTopに追加
//			UserServiceMenyuDto dto = new UserServiceMenyuDto();
//
//			dto.setCompanyCd( this.getHansokuUserDto().getCompanyCd() );
//			dto.setHaUserId( this.getHansokuUserDto().getHaUserId() );
//			dto.setServiceName( "ジョイントメール" );
//			dto.setSrvPageId( "hmmb/hmmb016/hmmb01600" );
//
//			this.menyuItems.add(0,dto);
//
//		}else{
//			this.menyuItems = new ArrayList<UserServiceMenyuDto>();
//		}
		
		// 2010/11/18 shimajiri 
		// グループウェア見直しのため
		// ジョイントメールのみにする
		this.menyuItems = new ArrayList<UserServiceMenyuDto>();
		// ジョイントメールをメニューTopに追加
		UserServiceMenyuDto dto = new UserServiceMenyuDto();

		dto.setCompanyCd( this.getHansokuUserDto().getCompanyCd() );
		dto.setHaUserId( this.getHansokuUserDto().getHaUserId() );
		dto.setServiceName( "ジョイントメール" );
		dto.setSrvPageId( "hmmb/hmmb016/hmmb01600" );

		this.menyuItems.add(0,dto);


		
		this.haUserId = this.getHansokuUserDto().getHaUserName();
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri
	 * @return
	 */
	public Class prerender() {
		return null;
	}
	/*----------------------------------------------*/
	/* 画面遷移										*/
	/*----------------------------------------------*/
	/**
	 * ログアウト
	 * @author shimajiri
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="sessionCompanyCd")
	public Class doHmmb00000(){
		
		
		this.sessionCompanyCd = this.hansokuUserDto.getCompanyCd();
		
		return Hmmb00000Page.class;
	}

	/**
	 * 簡単ログイン設定画面へ遷移
	 * @author shimajiri
	 * @return
	 */
	public Class doHmmb00002(){
		return Hmmb00002Page.class;
	}

//	/**
//	 * submitでページ遷移
//	 * @author shimajiri
//	 * @return
//	 * @throws IOException
//	 */
//	public Class doServiceName() throws IOException{
//
//		Class cls = null;
//
//		String siv = this.menyuItems.get(this.menyuIndex).getServiceCd();
//
//		if(siv.equals(HmConst.SERVICE_CD_TODO)){
//			cls = Hmmb05100Page.class;
//		}else if(siv.equals(HmConst.SERVICE_CD_PRO)){
//			cls = Hmmb01600Page.class;
//		}else if(siv.equals(HmConst.SERVICE_CD_SCHEDULE)){
//			cls = Hmmb05200Page.class;
//		}else if(siv.equals(HmConst.SERVICE_CD_ATTENDANCE)){
//			cls = Hmmb05300Page.class;
//		}else if(siv.equals(HmConst.SERVICE_CD_DAILY_REPORT)){
//			cls = Hmmb05400Page.class;
//		}else if(siv.equals(HmConst.SERVICE_CD_BBS)){
//			cls = Hmmb05600Page.class;
//
//		}
//
//
//		return cls;
//	}
//
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * リンク先設定(ページ遷移)
	 * 
	 * @author shimajiri
	 * @return
	 * @throws IOException
	 */
	public String getserviceLinkHref()throws IOException{
		
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + this.menyuItems.get(this.menyuIndex).getSrvPageId() 
		+ ".html"
		+ this.getUrlDefaultParamHmmb();
	}
	
	/**
	 * 新着受信メール内容
	 * @author shimajiri;2010/09/01
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01603Href()throws IOException{

		Integer mailNo = 0;
		Integer mpfNo = 0;
		Integer mpaNo = 0;
		
		MailDataDto dto = this.catchMailItems.get(this.catchMailIndex);
		
		mailNo = dto.getMdNo();
		mpfNo = dto.getMpfNo();
		mpaNo = dto.getMpaNo();
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01603.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&mailNo=" + mailNo
		+ "&mpfNo=" + mpfNo
		+ "&accountNo=" + mpaNo;
	
	}
	
	/**
	 * 簡単ログイン設定
	 * @author shimajiri
	 * @return
	 * @throws IOException
	 */
	public String getdoHmmb00002Href()throws IOException{
		
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmb/hmmb000/hmmb00002.html" 
		+ this.getUrlDefaultParamHmmb();
	}
}
