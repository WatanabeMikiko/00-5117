/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqTestReciverDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メルマガ作成
 * テスト送信先一覧
 * 
 * @author ikemoto
 *
 */
public class Hmma013125Page extends Hmma013Page {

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
	public String enqtrMailAddress;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 送信先リスト
	 */
	@SubapplicationScope
	public List<EnqTestReciverDto> enqTestReciverItems;
	

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	

	/**
	 * 送信元リストIndex（これは入力項目ではない）
	 */
	@PageScope
	public Integer enqTestReciverIndex;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma013125Logic hmma013125Logic;
	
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
		
		enqTestReciverItems = hmma013125Logic.selectMailReciver(this.getHansokuUserDto().getCompanyCd());
    	
		return null;
	}

	/**
	 * 送信元の削除
	 * @return
	 */
	public Class doDelete() throws IOException {
		
		hmma013125Logic.deleteMailReciver(this);		
		enqTestReciverItems = hmma013125Logic.selectMailReciver(this.getHansokuUserDto().getCompanyCd());
		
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
	public String getenqtrMailAddressLinkOnclick(){

		String ret = null;
		
		//顧客情報取得
		EnqTestReciverDto reciverDto = this.enqTestReciverItems.get(this.enqTestReciverIndex);
		//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
		ret = "returnSender('" + reciverDto.getEnqtrMailAddress() + "')";
		
		return ret;
	}
	
	/**
	 * 選択ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getenqtrMailAddressButtonOnclick(){

		return getenqtrMailAddressLinkOnclick();
	}
	
	/**
	 * 削除ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getdoDeleteLinkOnclick(){
		return "senqDeleteConfirm('hmma013125Form:enqTestReciverItems:" + this.enqTestReciverIndex + ":doDelete');";
	}
	
	/**
	 *  リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getExpkorowStyleClass() {
		return (this.enqTestReciverIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
}
