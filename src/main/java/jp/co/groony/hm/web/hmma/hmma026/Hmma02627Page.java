/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NlTestReciverDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ニュースレター作成
 * テスト送信先一覧
 * 
 * @author ikemoto
 *
 */
public class Hmma02627Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 送信先メールアドレス
	 */
	@SubapplicationScope
	public String nltrMailAddress;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 送信先リスト
	 */
	@SubapplicationScope
	public List<NlTestReciverDto> nlTestReciverItems;
	

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	

	/**
	 * 送信元リストIndex（これは入力項目ではない）
	 */
	@PageScope
	public Integer nlTestReciverIndex;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma02627Logic hmma02627Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		nlTestReciverItems = hmma02627Logic.selectMailReciver(this.getHansokuUserDto().getCompanyCd());
    	
		return null;
	}

	/**
	 * 送信元の削除
	 * @return
	 */
	public Class doDelete() throws IOException {
		
		hmma02627Logic.deleteMailReciver(this);		
		nlTestReciverItems = hmma02627Logic.selectMailReciver(this.getHansokuUserDto().getCompanyCd());
		
		return null;
	}

	/**
	 * @return
	 * @throws IOException 
	 */
	public Class prerender() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * メルアドリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getnltrMailAddressLinkOnclick(){

		String ret = null;
		
		//顧客情報取得
		NlTestReciverDto reciverDto = this.nlTestReciverItems.get(this.nlTestReciverIndex);
		//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
		ret = "returnSender('" + reciverDto.getNltrMailAddress() + "')";
		
		return ret;
	}
	
	/**
	 * 選択ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getnltrMailAddressButtonOnclick(){

		return getnltrMailAddressLinkOnclick();
	}
	
	/**
	 * 削除ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getdoDeleteLinkOnclick(){
		return "nlDeleteConfirm('hmma02627Form:nlTestReciverItems:" + this.nlTestReciverIndex + ":doDelete');";
	}
	
	/**
	 *  リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getExpkorowStyleClass() {
		if (nlTestReciverItems != null) {
			return (this.nlTestReciverIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
		} else {
			return "";
		}
			
	}
	
}
