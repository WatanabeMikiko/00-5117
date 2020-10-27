/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アプリケーションの解約確認
 * @author h.ikemoto
 *
 */
public class Hmma00205Page extends Hmma002Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 追加するアプリケーションインデックス
	 */
	@PageScope
	public int addRequestSrvIndex;

	/**
	 * 追加するアプリケーションリスト
	 */
	@PageScope
	public List<RequestServiceDto> addRequestSrvItems;

	/**
	 * カテゴリ名
	 */
	@PageScope
	public String serviceCatName;

	/**
	 * サービス名
	 */
	@PageScope
	public String serviceName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 契約アプリケーションリスト
	 */
	@SubapplicationScope
	public List<RequestServiceDto> addRequestConSrvItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * 送信完了フラグ
	 */
	@PageScope
	public boolean sendFlg;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public Hmma00203Logic hmma00203Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 */
	public Class initialize() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//追加アプリケーション
		this.addRequestSrvItems = hmma00203Logic.getRequestService(this.addRequestConSrvItems);
			
		//画面で送信完了を判断するためのフラグ
		this.sendFlg = false;
		
		return null;
	}
	
	/**
	 * 追加アプリケーションのカテゴリrowspan制御
	 * @return
	 */
	public boolean isCategory() {
    	//最初の行なら<td>を表示する 
    	if (addRequestSrvIndex == 0) {
    		return true;
    	}
    	//現在のカテゴリ名が直前の行と異なる場合は<td>を表示する    
    	return !serviceCatName.equals(addRequestSrvItems.get(addRequestSrvIndex - 1).serviceCatName);
	}
	
	/**
	 * 追加アプリケーションのカテゴリrowspan値
	 * @return
	 */
	public int getCategoryRowspan() {
		//現在のカテゴリ名と同じカテゴリ名が連続する行数を返す
		int rowspan = 1;
		for (int i = addRequestSrvIndex + 1; i < addRequestSrvItems.size(); ++i) {
			if (!serviceCatName.equals(addRequestSrvItems.get(i).serviceCatName)) {
				break;
			}
			++rowspan;
		}
		return rowspan;
	}
	
	/**
	 * 送信する
	 * @return
	 */
	public Class doSend() throws IOException {
		
		//メールの送信
		this.hmma00203Logic.mailSend(this.addRequestSrvItems, this.getHansokuUserDto(),
				"hmma00205", HmConst.MAIL_PRO_CANCEL_REQUIRE_APP_NO);
		
		FacesMessageUtil.addInfoMessage("Iapp1024");
		
		//画面で送信完了を判断するためのフラグ
		this.sendFlg = true;
		
		return null;
	}
	
	/**
	 * 前画面へ戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="addRequestConSrvItems")
	public Class doHmma00204() {
		//前画面に遷移
		return Hmma00204Page.class;
	}
	
	
	/**
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
        //レイアウト情報設定
        this.setInfoForLayout();
		
		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
}
