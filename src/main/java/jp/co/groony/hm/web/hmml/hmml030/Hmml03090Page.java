package jp.co.groony.hm.web.hmml.hmml030;

import java.util.HashMap;

import org.seasar.framework.convention.NamingConvention;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02000Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02003Page;

/**
 * LiveMembersアプリ ログイン
 * @author shirokawa
 */
public class Hmml03090Page extends HmmlPage{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * フリガナ
	 */
	@PageScope
	public String ofKname;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 遷移元パス (戻り先画面)
	 */
	@PageScope
	public String pagePath;
	/**
	 * 遷移元 Class (戻り先画面)
	 */
	@PageScope
	public Class<?> previousPageClass;
	/**
	 * 遷移先 Class (ログイン後の遷移先)
	 */
	@PageScope
	public Class<?> nextPageClass;

	/**
	 * ページバックアップデータ　こちらで遷移元から受け取る
	 */
	@PageScope
	public HashMap<String, Object> appPageBackupData;

	/**
	 * ページレストアデータ　こちらで遷移元へ渡す
	 */
	@RedirectScope
	public HashMap<String, Object> appPageRestoreData;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
//	public transient S2Container container;
	public transient NamingConvention namingConvention;

	/**
	 * 画面ロジック
	 */
	public transient Hmml03090Logic hmml03090Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		this.pagePath = namingConvention.fromPageClassToPath(Hmml03090Page.class);

		if(null != this.previousViewId) {
			// 遷移元画面 (戻り先画面) 取得
			if(true != this.pagePath.equals(this.previousViewId)) {
				String pageName =  namingConvention.fromPathToPageName(this.previousViewId);
				this.previousPageClass = (Class<?>)namingConvention.fromComponentNameToClass(pageName);
			} else {
				// 遷移元が存在しない場合はホームとする
				this.previousPageClass = Hmml02003Page.class;
			}
			// 次画面は遷移元
			this.nextPageClass = this.previousPageClass;
		} else {
			// 遷移元が無い場合はホームへ
			this.previousPageClass = Hmml02003Page.class;
			this.nextPageClass = Hmml02003Page.class;
		}

		this.ofName = null;
		this.ofKname = null;
		this.sCompanyCd = (Integer)this.session.getAttribute(SESSION_COMPANY_CD_NAME);
		this.sOfficeCd = (Integer)this.session.getAttribute(SESSION_OFFICE_CD_NAME);
		if(this.sCompanyCd != null && this.sOfficeCd != null){
			OfficeDto office = this.hmml03090Logic.getOfficeDto(this.sCompanyCd, this.sOfficeCd);
			if(office != null){
				this.ofName = office.getOfName();
				this.ofKname = office.getOfKname();
			}
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<?> prerender() {

		//マルチログイン対応後この画面は廃止
		if(this.isLmappMultiLogin()){
			return Hmml02000Page.class;
		}

		this.logoutStatus = (Boolean)this.session.getAttribute( HmConst.LOGOUT_STATUS );

		if(this.logoutStatus == null){
			this.logoutStatus = true;
		}

		//ログインされている場合は遷移先へ
		if(!this.logoutStatus){
			return this.nextPageClass;
		}

		return null;
	}

	/**
	 * アプリのログイン処理が閉じられた後の処理
	 * @return
	 */
	public Class<?> doCloseLogin() {

		this.logoutStatus = (Boolean)this.session.getAttribute( HmConst.LOGOUT_STATUS );

		if(this.logoutStatus == null){
			this.logoutStatus = true;
		}

		this.lmappSessionStatusRecovery();

		if(this.appPageBackupData != null) {
			this.appPageRestoreData = this.appPageBackupData;
		}

		if(this.logoutStatus){
			//ログインしていない場合は戻る
			return this.previousPageClass;
		}else{
			//ログインされている場合は遷移先へ
			return this.nextPageClass;
		}
	}

	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

}
