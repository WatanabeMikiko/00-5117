/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn006;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PrintRegularType2Dto;
import jp.co.groony.hm.web.hmmn.HmmnPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 宛名シール一覧
 * @author ikemoto
 */
public class Hmmn00600Page extends HmmnPage{

	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	

	/**
	 * 宛名シール一覧のIndex
	 */
	public int sheeruIndex;
	/**
	 * 宛名シールリスト
	 */
	@PageScope
	public List<PrintRegularType2Dto> sheeruItems;	
	/**
	 * 宛名シール一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 宛名シール名
	 */
	@PageScope
	@Length(maximum = 50, target="doUpdate")
	public String prt2Name;
	/**
	 * 用紙上余白
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float ueYohaku;
	/**
	 * 用紙左余白
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float hidariYohaku;
	/**
	 * シール横幅
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float sheYoko;
	/**
	 * シール縦幅
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float sheTate;

	/**
	 * シール横間隔
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float horizonSP;
	/**
	 * シール上下間隔
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float verticalSP;
	/**
	 * ラベル枚数
	 */
	@PageScope
	@Required(target="doUpdate")
	public String labelCnt;
	
	/**
	 * ラベル枚数
	 */
	@PageScope
	public List<FormListDto> labelCntItems;
	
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
	public transient Hmmn00600Logic hmmn00600Logic;
		
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 */
	public Class initialize() {
		
		//ラベル枚数リストの設定
		if(null == this.labelCntItems) this.labelCntItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_LABEL_CNT);
		
		//宛名シールリスト取得
		this.sheeruItems = this.hmmn00600Logic.getSheeruLis();
		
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
		
		//職業リスト追加
		this.sheeruItems.add( new PrintRegularType2Dto() );
		
		return null;
		
	}
	
	
	/**
	 * データの削除
	 * @return
	 */
	public Class doDelete() {
		
		//職業の削除
		int cnt = this.hmmn00600Logic.deleteSheeru(sheeruItems);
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
		
		this.hmmn00600Logic.doUpdate(sheeruItems, this.tantouEigyouDto.getTaEigyoCd());
		//初期表示
		this.initialize();
		
		return null;
	}
	

    /**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSheerurowStyleClass() {
		return (sheeruIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}
	
	/**
     * ダイナミックプロパティdelflg 
     * @return
     */
    public boolean getDelflgDisabled() {
    	
    	if(this.delDispFlg){
    		 return false;
    	}else{
    		 return true;
    	}
    }
}
