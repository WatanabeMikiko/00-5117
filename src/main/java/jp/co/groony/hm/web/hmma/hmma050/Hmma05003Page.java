/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma050;

import java.io.IOException;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RssGadgetDispDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * RSS表示ガジェット設定
 * @author ootsubo
 *
 */
public class Hmma05003Page extends Hmma050Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05003Logic hmma05003Logic;
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	/**
	 * RSSリスト
	 */
	@PageScope
	public List<RssGadgetDispDto> rgdItems;
	
	/**
	 * RSSリスト インデックス
	 */
	public int rgdIndex;
	
	/**
	 * RSS名
	 */
	@Length(maximum=100, target="doSettings")
	public String rgdName;

	/**
	 * リンク先RSSのURL
	 */
	@Required( target="doSettings" )
	@RegularExpression( messageId="Eapp0023",pattern =HmConst.PATTERN_URL, target="doSettings")
	@Length(maximum=100, target="doSettings")
	public String rgdUrl;
	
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
		
		this.rgdItems = 
			this.hmma05003Logic.getRgdList( 
					this.getHansokuUserDto().getCompanyCd(), 
					this.getHansokuUserDto().getHaUserId() );
	}
	
	/**
	 * 設定ボタン押下時の処理
	 * @return
	 */
	public Class doSettings() {
		
		this.hmma05003Logic.updateRgdDisp( 
				this.getHansokuUserDto().getCompanyCd(), 
				this.getHansokuUserDto().getHaUserId(), 
				this.rgdItems );
		
		this.closeFlg = true;
		
		return null;
	}
	
	/**
	 * 追加ボタン押下時の処理
	 * @return
	 */
	public Class doAddRssList() {
		
		this.rgdItems.add( 0, new RssGadgetDispDto() );
		
		return null;
	}
	
	/**
	 * 削除ボタン押下時の処理
	 * @return
	 */
	public Class doDelList() {
		
		this.rgdItems.remove( this.rgdIndex );
		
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
