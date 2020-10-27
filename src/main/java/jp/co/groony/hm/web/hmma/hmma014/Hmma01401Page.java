/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma014;

import java.io.IOException;

import javax.faces.context.FacesContext;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;

/**
 * ユーザ要望確認
 * @author kakuta
 *
 */
public class Hmma01401Page extends Hmma014Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class<?> windowRetPage;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 *
	 */
	public transient FacesContext facesContext;

	/**
	 * 画面ロジック
	 */
	public transient Hmma01401Logic hmma01401Logic;

	/**
	 * 汎用マスタテーブルDAO
	 */
	public transient HanyouMastDao hanyouMastDao;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma014_hmma01401";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma01401Page.class;

		// 添付ファイルダウンロード
		if( true == this.attachProcFlg ) {
			this.attachProc();
			this.attachProcFlg = false;
			return null;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * メール送信
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="successMsgFlg")
	public Class<?> doSmgSend() throws IOException{

		this.mgFromMadd = hmCommonLogic.getStrParam(null, null, "webmaster.address");

		if(this.mgFromMadd == null) {
			//エラーメッセージ
			throw new SRuntimeException("Eapp1141");
		}


		this.mgFromName = this.hansokuUserDto.getHaUserName();

		if(this.mgFromName == null) {
			//エラーメッセージ
			throw new SRuntimeException("Eapp1142");
		}

		this.mgSendMadd = this.hmma01401Logic.hmCommonLogic.getStrParam(null, null, "hmma01401.mail.address");

		if(this.mgSendMadd == null) {
			//エラーメッセージ
			throw new SRuntimeException("Eapp1143");
		}

		this.smgTitle = this.hansokuUserDto.getCoSyaMei() +  " " +this.hansokuUserDto.getHaUserName() + "様からのご要望【" + this.smgAppNameLabel + "】" + this.smgCategoryLabel;

		this.smgText = this.smgText + HmConst.NEW_LINE + HmConst.NEW_LINE + "ご連絡先メールアドレス：" + this.conMadd;

		//送信
		this.hmma01401Logic.sendMail(this);

		//正常送信完了
		successMsgFlg=true;

		return Hmma01400Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma01401.html?attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}

	/**
	 * ユーザー要望作成画面遷移
	 * @return
	 */
	public Class<?> doBack() {

		return Hmma01400Page.class;
	}
}
