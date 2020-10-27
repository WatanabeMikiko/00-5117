/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma012;


import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GyousyaDto;
import jp.co.groony.util.GrStr;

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
public class Hmma01203Page extends Hmma012Page {
	
	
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
//	/**
//	 * 存在チェック用の変更前業者名
//	 */
//	@SubapplicationScope
//	public String gySyaMeiOld;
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
	public transient Hmma01202Logic hmma01202Logic;
			
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
			
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma012_hmma01203";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * @return
	 */
	public Class initialize()throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//画面入力パラメータチェック
		if(null == this.gyousyaCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
		GyousyaDto gyDto = this.hmma01202Logic.gyousyaSelectById( this.gyousyaCd );
		//テーブルDTOからページ情報を設定する
		if( gyDto != null ){
    		this.gySyaMei = gyDto.getGySyaMei();						//業者名
    //		this.gySyaMeiOld = gyDto.getGySyaMei();						//業者名変更前
    		this.gyFurigana = gyDto.getGyFurigana();					//フリガナ
    		this.gyKashira = gyDto.getGyKashira();						//頭文字
    		this.gyGyousyuCd = gyDto.getGyGyousyuCd();					//業者用業種コード
    		this.gyPostNo = gyDto.getGyPostNo();						//郵便番号
    		this.gyPostNo1 = gyDto.getGyPostNo1();						//郵便番号1(編集画面用)
    		this.gyPostNo2 = gyDto.getGyPostNo2();						//郵便番号2(編集画面用)
    		this.gyAddress = gyDto.getGyAddress();						//住所
    		this.gyAddCd = gyDto.getGyAddCd();							//都道府県コード
    		this.gyAddress1 = gyDto.getGyAddress1();					//住所1(編集画面用)
    		this.gyAddress2 = gyDto.getGyAddress2();					//住所2(編集画面用)
    		this.gyAddress3 = gyDto.getGyAddress3();					//住所3(編集画面用)
    		this.gyTel1 = gyDto.getGyTel1();							//電話番号1(編集画面用)
    		this.gyTel2 = gyDto.getGyTel2();							//電話番号2(編集画面用)
    		this.gyTel3 = gyDto.getGyTel3();							//電話番号3(編集画面用)
    		this.gyGyousyuName = gyDto.getGyGyousyuName(); 				//業者用業種名
    		this.gyGyousyuCd = gyDto.getGyGyousyuCd();					//業者用業種コード
    		this.gyTel = gyDto.getGyTel();								//電話番号
    		this.gyMailAddress = gyDto.getGyMailAddress(); 				//メールアドレス
    		this.gyHpUrl = gyDto.getGyHpUrl();							//ホームページアドレス
    		if( !GrStr.isBlank(gyDto.getGyHpUrl()) )this.goGyHpUrlFlg = true; //ホームページリンクフラグ
    		this.regUser = gyDto.getRegUser();
    		this.regDate = gyDto.getRegDate();
    		this.updUser = gyDto.getUpdUser();
    		this.updDate = gyDto.getTimestamp();	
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
		this.setAuthority(PAGE_ID);
		
		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_012)
	public Class doHmma01202() {
		
		//一覧画面に遷移
		return Hmma01202Page.class;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
	/**
	 * ＨＰアドレスリンクgoGyHpUrl
	 * get + 先頭大文字にしてId名　＋Href
	 */
	  public String getGoGyHpUrlHref() {
	    return this.gyHpUrl;
	  }

}
