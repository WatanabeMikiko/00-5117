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
public class Hmmn00109Page extends Hmmn001Page{
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	

	/**
	 * 担当編集画面保持：担当者登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Date coTanRegDate;
	/**
	 * 会社名
	 */
	@PageScope
	public String coSyaMei;
	/**
	 * ユーザー名
	 */
	@PageScope
	public String haUserName;
	/**
	 * ユーザーＩＤ
	 */
	@PageScope
	public String haUserId;
	/**
	 * パスワード
	 */
	@PageScope
	public String haPass;
	/**
	 * メールアドレス
	 */
	@PageScope
	public String haUserMail;
	/**
	 * 担当者電話番号(表示用)
	 */
	@PageScope
	public String coTanTel;
	/**
	 * 担当者携帯番号(表示用)
	 */
	@PageScope
	public String coTanMTel;
	/**
	 * 担当者年齢
	 */
	@PageScope
	public Integer coTanAge;
	/**
	 * 担当者性別コード
	 */
	@PageScope
	public String coTanSex;
	/**
	 * 担当者役職
	 */
	@PageScope
	public String coTanYaku;
	/**
	 * 備考(担当者)
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String haUserBikou;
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
