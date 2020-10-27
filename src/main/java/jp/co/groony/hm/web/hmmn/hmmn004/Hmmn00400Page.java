/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.web.hmmn.HmmnPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;

/**
 * 業種一覧
 * @author matuda
 */
public class Hmmn00400Page extends HmmnPage{

	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	

	/**
	 * 業種一覧のIndex
	 */
	public int gyousyuIndex;
	/**
	 * 業種リスト
	 */
	@PageScope
	public List<HanyouMastDto> gyousyuItems;	
	/**
	 * 業種一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 業種名
	 */
	@PageScope
	@Length(maximum = 60, target="doUpdate")
	public String itemName;
	/**
	 * 表示順
	 */
	@PageScope
	@NumberLength(integralMax=9, target="doUpdate")
	public Integer dspOrder;
	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 削除チェック表示
	 */
	@PageScope
	public boolean delDispFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00400Logic hmmn00400Logic;
		
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 */
	public Class initialize() {
	
		//業種リスト取得
		this.gyousyuItems = this.hmmn00400Logic.getGyousyuLis();
		
		return null;
	}
	
	/**
	 * @return
	 */
	public Class prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();
		  
		return null;
	}
	
	public Class doAdd() {
		
		//業種リスト追加
		this.gyousyuItems.add( new HanyouMastDto() );
		
		return null;
		
	}
	
	
	/**
	 * データの削除
	 * @return
	 */
	public Class doDelete() {
		
		//業種の削除
		int cnt = this.hmmn00400Logic.deleteGyousyu(gyousyuItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		
		return null;
	}

	/**
	 * データの更新
	 * @return
	 */
	public Class doUpdate() {
		
		this.hmmn00400Logic.doUpdate(gyousyuItems, this.tantouEigyouDto.getTaEigyoCd());
		//初期表示
		this.initialize();
		
		return null;
	}
	

    /**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGyousyurowStyleClass() {
		return (gyousyuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}

//	/**
//     * ダイナミックプロパティdelflg 
//     * @return
//     */
//    public boolean getDelflgDisabled() {
//    	
//    	if(this.delDispFlg){
//    		 return false;
//    	}else{
//    		 return true;
//    	}
//    }
}
