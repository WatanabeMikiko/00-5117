/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * サービスの追加・変更画面
 * @author matuda
 *
 */
public class Hmmn00108Page extends Hmmn001Page{
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	

	/**
	 * サービスカテゴリー名
	 */
	@PageScope
	public String serviceCatName;
	/**
	 * 契約報告日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy-MM-dd")
	public Timestamp keiyakuRegDate;

	/**
	 * 処理日付(サービス開始日)
	 */
	@PageScope
	public String khSyoriDate;
	/**
	 * 金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0") 
	public Integer servicePrice;
	/**
	 * 担当者名
	 */
	@PageScope
	public String taEigyoName;
	
	/**
	 * 契約種別
	 */
	@SubapplicationScope
	public String khKeiyakuSyubetu;	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * 会社コード（更新前）
	 */
	@PageScope
	public Integer companyCd;
	
	/**
	 * 購入サービスカテゴリーコード
	 */
	@PageScope
	public String serviceCatCd;

	/**
	 * 購入販売促進アプリサービス(サービス区分)
	 */
	@PageScope
	public String serviceKbn;
	
	/**
	 * 価格表示フラグ
	 */
	 @PageScope
	 public boolean priceFlg;
	 
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * 更新フラグ(戻る画面判断)
	 */
	@PageScope
	public boolean upDateFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00108Logic hmmn00108Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * @return
	 */
	public Class initialize()throws Exception {

		//画面入力パラメータチェック
		if(null == this.companyCd || null == this.serviceCatCd || null == this.serviceKbn ) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//商品情報セット
		this.hmmn00108Logic.getServiceCat(this);
		//料金表示設定
		if( null != this.servicePrice )this.priceFlg = true;
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		
		  //ヘッダのログイン者名表示
		  this.getHmmnHeaderPage().setTaName(this.tantouEigyouDto.getTaName());
		
		return null;
	}
	

	
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}


	
}
