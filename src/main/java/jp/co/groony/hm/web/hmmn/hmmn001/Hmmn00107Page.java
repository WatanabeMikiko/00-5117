/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 購入履歴(アプリ購入会社)
 * @author matuda
 *
 */
public class Hmmn00107Page extends Hmmn001Page {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	

	/**
	 * 表示月
	 */
	@PageScope
	public String dispMonth;
	/**
	 * 合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0") 
	public Integer goukeiPrice;
	/**
	 * 購入販売促進アプリサービス合計金額割引後
	 */
	@PageScope
	@NumberConverter(pattern="#,##0") 
	public Integer goukeiPriceOff;
	/**
	 * 基本アプリサービス割引金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0") 
	public Integer priceOff;
	/**
	 * 購入カテゴリーのIndex
	 */
	@PageScope
	public int kounyuCatIndex;
	/**
	 * 購入カテゴリーリスト
	 */
	@PageScope
	public List<MonthlyKounyuCatDto> kounyuCatItems;
	/**
	 * 購入カテゴリーリスト(項目名)
	 */
	@PageScope
	public String koumoku;
	/**
	 * 購入カテゴリーリスト(契約中のアプリケーション)
	 */
	@PageScope
	public String keiyakutyu;
	/**
	 * 購入カテゴリーリスト(当月追加)
	 */
	@PageScope
	public String tuika;
	/**
	 * 購入カテゴリーリスト(当月解約)
	 */
	@PageScope
	public String kaiyaku;
	/**
	 * 購入カテゴリーリスト(契約中課金フラグ)
	 */
	@PageScope
	public boolean keiyakutyuPrFlg;
	/**
	 * 購入カテゴリーリスト(追加課金フラグ)
	 */
	@PageScope
	public boolean tuikaPrFlg;
	/**
	 * 購入カテゴリーリスト(追加オプションマイナスフラグ)
	 */
	@PageScope
	public boolean tuikaPrDwnFlg;
	/**
	 * 購入カテゴリーリスト(解約課金フラグ)
	 */
	@PageScope
	public boolean kaiyakuPrFlg;
	

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * 会社コード(一覧からのパラメーター)
	 */
	@PageScope
	public Integer companyCd;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * 更新フラグ(戻る画面判断)
	 */
	@PageScope
	public boolean upDateFlg;
	/**
	 * 割引フラグ
	 */
	@PageScope
	public boolean waribikiFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00107Logic hmmn00107Logic;
			
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * @return
	 */
	public Class initialize() throws Exception {

		//画面入力パラメータチェック
		if( null == this.dispMonth ||  null == this.companyCd ) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
		this.kounyuCatItems = this.hmmn00107Logic.getKounyuCatLis(this);

		//割引金額取得
		this.priceOff = this.hmCommonLogic.getIntegerParam(null, null, "servic.price.off");
		if( 0 < this.priceOff && this.hmmn00107Logic.waribikiFlg(this) ){
			// 現在、割引は行っていない
//			//追加でアプリ購入時
//			this.goukeiPriceOff = this.goukeiPrice - this.priceOff;
//			//合計金額より割引が大き場合は0をセット
//			if( 0 > this.goukeiPriceOff )this.goukeiPriceOff = 0;
			this.waribikiFlg = true;
			
		}else{
			//追加でアプリ追加されていない場合
			this.waribikiFlg = false;
		}
		
		this.dispMonth = dispMonth.substring(0,4) + "年" + dispMonth.substring(5,7) + "月";
		
		return null;
	}

	/**
	 * 描画前処理
	 */
	public Class prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();
		  
		return null;
	}
	
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_001)
	public Class doHmmn00102() {
		
		//一覧画面に遷移
		return Hmmn00102Page.class;
	}
	
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}

}
