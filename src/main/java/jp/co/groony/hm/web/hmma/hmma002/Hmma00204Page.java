/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アプリケーションの解約
 * @author h.ikemoto
 *
 */
public class Hmma00204Page extends Hmma002Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 契約済アプリケーションインデックス
	 */
	@PageScope
	public int addRequestConSrvIndex;

	/**
	 * 契約済アプリケーションリスト
	 */
	@SubapplicationScope
	public List<RequestServiceDto> addRequestConSrvItems;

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

	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public boolean checked;

	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public Hmma00202Logic hmma00202Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 */
	public Class initialize() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//契約済アプリケーション
		if (this.addRequestConSrvItems == null) {
			this.addRequestConSrvItems = this.hmma00202Logic.getContractService(this.hansokuUserDto.getCompanyCd());
		}
		
		return null;
	}
	
	/**
	 * 契約済アプリケーションのカテゴリrowspan制御
	 * @return
	 */
	public boolean isConCategory() {
    	//最初の行なら<td>を表示する 
    	if (addRequestConSrvIndex == 0) {
    		return true;
    	}
    	//現在のカテゴリ名が直前の行と異なる場合は<td>を表示する    
    	return !serviceCatName.equals(addRequestConSrvItems.get(addRequestConSrvIndex - 1).serviceCatName);
	}
	
	/**
	 * 契約済アプリケーションのカテゴリrowspan値
	 * @return
	 */
	public int getConCategoryRowspan() {
		//現在のカテゴリ名と同じカテゴリ名が連続する行数を返す
		int rowspan = 1;
		for (int i = addRequestConSrvIndex + 1; i < addRequestConSrvItems.size(); ++i) {
			if (!serviceCatName.equals(addRequestConSrvItems.get(i).serviceCatName)) {
				break;
			}
			++rowspan;
		}
		return rowspan;
	}
	
	/**
	 * 確認画面へ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="addRequestConSrvItems")
	public Class doNext() throws Exception {
		
		//アプリケーションを選択していない場合はエラー
		hmma00202Logic.validateData(this.addRequestConSrvItems, "Eapp1023");
		
		//一覧画面に遷移
		return Hmma00205Page.class;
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
