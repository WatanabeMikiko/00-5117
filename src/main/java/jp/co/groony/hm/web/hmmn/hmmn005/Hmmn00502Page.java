/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn005;


import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GyousyaDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 業者詳細
 * @author matuda
 *
 */
public class Hmmn00502Page extends Hmmn005Page {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 業者名
	 */
	@SubapplicationScope
	public String gySyaMei;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	public String gyFurigana;
	/**
	 * 頭文字
	 */
	@SubapplicationScope
	public String gyKashira;
	/**
	 * 郵便番号
	 */
	@PageScope
	public String gyPostNo;
	/**
	 * 住所
	 */
	@PageScope
	public String gyAddress;
	/**
	 * 業種名
	 */
	 @PageScope
	public String gyGyousyuName;
	/**
	 * 電話番号
	 */
	 @PageScope
	public String gyTel;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	public String gyMailAddress;
	/**
	 * ホームページアドレス
	 */
	@SubapplicationScope
	public String gyHpUrl;
	/**
	 * 登録日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp regDate;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * 業種コード
	 */
	@SubapplicationScope
	public String gyGyousyuCd;
	/**
	 * 業者コード(一覧からのパラメーター)
	 */
	@SubapplicationScope
	public String gyousyaCd;
	/**
	 * 郵便番号1(編集画面用)
	 */
	@SubapplicationScope
	public String gyPostNo1;
	/**
	 * 郵便番号2(編集画面用)
	 */
	@SubapplicationScope
	public String gyPostNo2;
	/**
	 * 都道府県コード
	 */
	@SubapplicationScope
	public String gyAddCd;
	/**
	 * 住所1(編集画面用)
	 */
	@SubapplicationScope
	public String gyAddress1;
	/**
	 * 住所2(編集画面用)
	 */
	@SubapplicationScope
	public String gyAddress2;
	/**
	 * 住所3(編集画面用)
	 */
	@SubapplicationScope
	public String gyAddress3;
	/**
	 * 電話番号1(編集画面用)
	 */
	@SubapplicationScope
	public String gyTel1;
	/**
	 * 電話番号2(編集画面用)
	 */
	@SubapplicationScope
	public String gyTel2;
	/**
	 * 電話番号3(編集画面用)
	 */
	@SubapplicationScope
	public String gyTel3;
	/**
	 * 登録ユーザ
	 */
	@SubapplicationScope
	public String regUser;
	/**
	 * 更新ユーザ
	 */
	@SubapplicationScope
	public String updUser;
	/**
	 * 更新日付
	 */
	@SubapplicationScope
	public Timestamp updDate;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * ホームページリンクフラグ
	 */
	@PageScope
	public boolean goGyHpUrlFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00502Logic hmmn00502Logic;
			
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * @return
	 */
	public Class initialize()throws Exception {

		//画面入力パラメータチェック
		if(null == this.gyousyaCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
		GyousyaDto gyDto = this.hmmn00502Logic.gyousyaSelectById( this.gyousyaCd );
		//テーブルDTOからページ情報を設定する
		this.hmmn00502Logic.setPageInfo(this,gyDto);
		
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
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_005)
	public Class doHmmn00500() {
		
		//一覧画面に遷移
		return Hmmn00500Page.class;
	}

	/**
	 * 変更画面遷移
	 * @return
	 */
	public Class doHmmn00503() {

		//変更画面に遷移
		return Hmmn00503Page.class;
	}
		
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}
	
	/**
	 * ＨＰアドレスリンクgoGyHpUrl
	 * get + 先頭大文字にしてId名　＋Href
	 */
	  public String getGoGyHpUrlHref() {
	    return this.gyHpUrl;
	  }

}
