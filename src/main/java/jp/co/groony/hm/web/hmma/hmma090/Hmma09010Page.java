/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.web.hmma.HmmaPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 職業のメンテナンス
 * @author matuda
 *
 */
public class Hmma09010Page extends HmmaPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 順序（追加用）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer dspOrderForIns;
	/**
	 * 職業名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=25, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = HmConst.PATTERN_HANKAKU_KANA_OUT, target="doInsert")
	@PageScope
	public String itemNameForIns;
	
	/**
	 * 職業リストインデックス
	 */
	@PageScope
	public int syokugyoIndex;
	/**
	 * 職業リスト
	 */
	@PageScope
	public List<CHanyouMastDto> syokugyoItems;
	/**
	 * 職業リスト項目（職業ID）
	 */
	@PageScope
	public String itemCd;
	/**
	 * 職業リスト項目（職業名）
	 */
	@Required(target="doUpdate")
	@Length(maximum=25, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = HmConst.PATTERN_HANKAKU_KANA_OUT, target="doUpdate")
	@PageScope
	public String itemName;
	/**
	 * 職業リスト項目（順序）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma09010Logic hmma09010Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09010";
	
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
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//汎用マスタの取得
		this.syokugyoItems = this.hmma09010Logic.selCHanyouMastByHcd(this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_JOB_CD);
		
		return null;
	}

	/**
	 * 追加
	 */
	public Class doInsert(){
	
		//登録（汎用マスタ）
		this.hmma09010Logic.insCHanyouMast(this);
		
		//入力領域のクリア
		this.dspOrderForIns = null;
		this.itemNameForIns = null;
		
		return null;
	}
	
	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		//更新
		this.hmma09010Logic.updCHanyouMast(this.syokugyoItems.get(this.syokugyoIndex), this.getHansokuUserDto());
		
		return null;
	}
	
	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {

		//削除
		this.hmma09010Logic.delCHanyouMast(this.syokugyoItems.get(this.syokugyoIndex));
		
		return null;
	}
	
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma09000() {

		//マスタメンテTOP画面に遷移
		return Hmma09000Page.class;
	}
	
	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSyokygyorowStyleClass() {
		return (this.syokugyoIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
}
