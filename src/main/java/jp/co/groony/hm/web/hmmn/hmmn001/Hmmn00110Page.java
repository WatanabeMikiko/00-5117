/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.util.Date;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 担当者編集
 * @author matuda
 *
 */
public class Hmmn00110Page extends Hmmn001Page{
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 決裁者編集画面保持：決裁者登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Date coKetRegDate;
	/**
	 * 会社名
	 */
	@PageScope
	public String coSyaMei;
	/**
	 * 決裁者名
	 */
	@PageScope
	public String coKetName;
	/**
	 * メールアドレス
	 */
	@PageScope
	public String coKetMail;
	/**
	 * 決裁者電話番号(表示用)
	 */
	@PageScope
	public String coKetTel;
	/**
	 * 決裁者携帯番号(表示用)
	 */
	@PageScope
	public String coKetMTel;
	/**
	 * 決裁者年齢
	 */
	@PageScope
	public Integer coKetAge;
	/**
	 * 決裁者性別
	 */
	@PageScope
	public String coKetSex;
	/**
	 * 決裁者役職
	 */
	@PageScope
	public String coKetYaku;
	/**
	 * 備考(決裁者)
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String coKetBikou;	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * @return
	 */
	public Class initialize() {
		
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
		
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}
	
}
