/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.io.IOException;
import java.sql.Timestamp;

import javax.mail.MessagingException;

import jp.co.groony.hm.dto.DailyReportDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 日報ガジェット
 * @author ootsubo
 *
 */
public class Hmma05809Page extends Hmma058Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05809Logic hmma05809Logic;
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	/**
	 * 日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Timestamp drDate;
	
	/**
	 * 報告事項
	 */
	@PageScope
	public String drText;
	
	/**
	 * フィードバック
	 */
	@PageScope
	public String drResponse;
	
/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	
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
		
		// 上司確認がされている最新の日報情報を取得
		DailyReportDto dailyReportDto =
			this.hmma05809Logic.getLatestBossConfirmed( this );
		if( null != dailyReportDto ) {
			this.drDate = dailyReportDto.getDrDate();
			this.drText = dailyReportDto.getDrText();
			this.drResponse = dailyReportDto.getDrResponse();
		}
		
	}
	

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
