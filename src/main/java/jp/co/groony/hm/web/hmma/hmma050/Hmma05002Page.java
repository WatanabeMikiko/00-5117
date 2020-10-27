/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma050;

import java.io.IOException;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 新着メール表示ガジェット設定
 * @author ootsubo
 *
 */
public class Hmma05002Page extends Hmma050Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05002Logic hmma05002Logic;
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	/**
	 * アプリリスト
	 */
	@PageScope
	public List<MailProAppDto> mpaItems;
	
	/**
	 * アプリリスト インデックス
	 */
	public int mpaIndex;
	
	/**
	 * アプリ名
	 */
	public String mpaName;
	
	/**
	 * メールアドレス
	 */
	public String mpaMailAddress;
	
	/**
	 * フォルダリスト(行)
	 */
	public List<MailProFolderRowDto> mpfRowItems;
	
	/**
	 * フォルダリスト(行) インデックス
	 */
	public int mpfRowIndex;
	
	/**
	 * フォルダリスト(列)
	 */
	public List<MailProFolderDto> mpfColItems;
	
	/**
	 * フォルダリスト(列) インデックス
	 */
	public int mpfColIndex;
	
	/**
	 * 選択フラグ
	 */
	public boolean selectFlg;
	
	/**
	 * フォルダ名
	 */
	public String mpfName;
	
	/**
	 * ガジェットに表示する際の表示順序
	 */
	public Integer pdgDispOrder;
	
/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/
	/**
	 * ウィンドウクローズフラグ
	 */
	@PageScope
	public boolean closeFlg;
	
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
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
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
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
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
		
		this.mpaItems = 
			this.hmma05002Logic.getMpfList( 
					this.getHansokuUserDto().getCompanyCd(), 
					this.getHansokuUserDto().getHaUserId() );
	}
	
	/**
	 * 設定ボタン押下時の処理
	 * @return
	 */
	public Class doSettings() {
		
		this.hmma05002Logic.updateMpfGadgetDisp( 
				this.getHansokuUserDto().getCompanyCd(), 
				this.getHansokuUserDto().getHaUserId(), 
				this.mpaItems );
		
		this.closeFlg = true;
		
		return null;
	}
	
/*----------------------------------------------*/
/* ajax処理										*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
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
