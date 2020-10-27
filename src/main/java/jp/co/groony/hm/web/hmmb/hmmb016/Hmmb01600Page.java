/**
 * 
 * @author shimajiri;2010/08/31
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.web.hmmb.hmmb000.Hmmb00000Page;

import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * ジョイントメール - モバイルTop
 * @author shimajiri;2010/08/31
 *
 */
public class Hmmb01600Page extends Hmmb016Page{


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * アカウントリスト
	 * @author shimajiri;2010/08/31
	 */
	public List<MailProAppDto> accountItems;

	/**
	 * アカウントIndex
	 * @author shimajiri;2010/08/31
	 */
	public int accountIndex;
	
	/**
	 * アカウント名
	 * @author shimajiri;2010/08/31
	 */
	public String mpaName;

	/**
	 * アカウントアドレス
	 * @author shimajiri;2010/08/31
	 */
	public String mpaMailAddress;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/08/31
	 */
	public transient Hmmb01601Logic hmmb01601Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/08/31
	 * @return
	 * @throws IOException 
	 */
	public Class initialize() throws IOException {
		
		this.createIco(this.request);
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/08/31
	 * @return
	 */
	public Class prerender() {
		this.accountItems = 
			this.hmMailProAppLogic.getMpaList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), null, null );
		return null;
	}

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

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/*-Link変更-------------------------------------*/
	/**
	 * アカウントメニュー
	 * @author shimajiri;2010/08/31
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01601Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01601.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.accountItems.get(this.accountIndex).getMpaNo();
		
	}
	
	/**
	 * メインメニュー
	 * @author shimajiri;2010/08/31
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb00001Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb000/hmmb00001.html"
		+ this.getUrlDefaultParamHmmb();

	}
	
	/**
	 * 簡単ログイン設定
	 * @author shimajiri
	 * @return
	 * @throws IOException
	 */
	public String getdoHmmb00002Href()throws IOException{
		
		// リンク先ページID
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb000/hmmb00002.html"
		+ this.getUrlDefaultParamHmmb();

	}

	/**
	 * HMMB用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMB_LAYOUT_HTML;
	}
}
