/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import java.io.IOException;

import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 画像投稿メール送信 - モバイル
 * @author shimajiri;2010/05/28
 *
 */
public class Hmmb05604Page extends Hmmb056Page{

	/*---------------------------------------*/
	/*-メンバ変数							-*/
	/*---------------------------------------*/
	/**
	 * カテゴリーコード
	 * @author shimajiri;2010/05/28
	 */
	@SubapplicationScope
	public long bbsCategoryCd;

	/**
	 * 販促ユーザ名
	 * @author shimajiri;2010/05/28
	 */
	@PageScope
	public String haUserName;

	/**
	 * 販促ユーザID
	 * @author shimajiri;2010/05/28
	 */
	@SubapplicationScope
	public String haUserId;

	/**
	 * カテゴリー名
	 * @author shimajiri;2010/05/28
	 */
	@PageScope
	public String categoryName;

	/**
	 * 掲示板名
	 * @author shimajiri;2010/05/28
	 */
	public String bbsThreadName;
	/**
	 * 掲示板コード
	 * @author shimajiri;2010/05/28
	 */
	@SubapplicationScope
	public long bbsThreadCd;

	/**
	 * 書き込みコード
	 * @author shimajiri;2010/05/31
	 */
	@SubapplicationScope
	public long bbsWriteDataCd;
	/*---------------------------------------*/
	/*-定数									-*/
	/*---------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/05/26
	 */
	public Hmmb05604Logic hmmb05604Logic;
	/*---------------------------------------*/
	/*-メソッド								-*/
	/*---------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/05/28
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/05/28
	 * @return
	 */
	public Class prerender() {
		this.haUserName = this.getHansokuUserDto().getHaUserName();
		this.categoryName = this.hmmb05604Logic.bbsCategoryName(this.getHansokuUserDto().getCompanyCd(), this.bbsCategoryCd);
		this.bbsThreadName = this.hmmb05604Logic.bbsThreadName(this.getHansokuUserDto().getCompanyCd(), this.bbsCategoryCd, this.bbsThreadCd);
		return null;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/*-Link変更		------------------------------*/
	/**
	 * メインメニュー
	 * @author shimajiri:2010/05/26
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb00001Href()throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb000/hmmb00001.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&te-uniquekey=" + teUniquekey;
	}

	/**
	 * 投稿内容一覧表示
	 * @author shimajiri;2010/05/28
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb05602Href()throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb056/hmmb05602.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&te-uniquekey=" + teUniquekey;
		
	}
	
	
	/**
	 * メール送信画面起動
	 * @author shimajiri;2010/05/27
	 * @return
	 */
	public String getmailTransmissionHref(){
		String agent = this.request.getHeader("user-agent");
		long bbsWriteDataCd = 1;
		if(this.bbsWriteDataCd != 0){
			bbsWriteDataCd = this.bbsWriteDataCd;
		}
		// メーラー起動リンク
		String mailer = null;
		if( !agent.matches( ".*J-PHONE.*|.*SoftBank.*|.*Vodafone.*" )){
			mailer = 
				"mailto:hmBbsWrite@power-k.jp?" +
				"subject=" + 
				this.bbsThreadCd + "/" + 
				this.bbsCategoryCd + "/" + 
				this.getHansokuUserDto().getCompanyCd() + "/" + 
				bbsWriteDataCd + "/" +
				this.getHansokuUserDto().getHaUserId() +
				"&body=%28%92%8d%29%8c%8f%96%bc%81A%96%7b%95%b6%82%cd%95%cf%8dX%82%b5%82%c8%82%a2%82%c5%89%ba%82%b3%82%a2%81I%81I";
		}else{
			mailer = 
				"mailto:hmBbsWrite@power-k.jp?" +
				"subject=" + 
				this.bbsThreadCd + "/" + 
				this.bbsCategoryCd + "/" + 
				this.getHansokuUserDto().getCompanyCd() + "/" + 
				bbsWriteDataCd + "/" +
				this.getHansokuUserDto().getHaUserId() + 
				"&body=(%E6%B3%A8)%E4%BB%B6%E5%90%8D%E3%80%81%E6%9C%AC%E6%96%87%E3%81%AF%E5%A4%89%E6%9B%B4%E3%81%97%E3%81%AA%E3%81%84%E3%81%A7%E4%B8%8B%E3%81%95%E3%81%84%EF%BC%81%EF%BC%81";
		}
		return mailer;
	}
	
}
