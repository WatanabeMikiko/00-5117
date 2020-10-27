/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.util.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 決裁者編集
 * @author matuda
 *
 */
public class Hmmn00105Page extends Hmmn001Page{
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 決裁者名
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Length(maximum=200, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String coKetName;
	/**
	 * 決裁者メールアドレス
	 */
	@SubapplicationScope
	@Email(target="doOnceInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doOnceInsert")
	public String coKetMail;
	/**
	 * 決裁者電話番号(市外局番)
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceInsert")
	public String coKetTel1;
//	/**
//	 * 決裁者電話番号(市内局番)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceInsert")
//	public String coKetTel2;
//	/**
//	 * 決裁者電話番号(加入者番号)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceInsert")
//	public String coKetTel3;
	/**
	 * 決裁者携帯電話番号(0から3桁)
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceInsert")
	public String coKetMTel1;
//	/**
//	 * 決裁者携帯電話番号(4から7桁)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doOnceInsert")
//	public String coKetMTel2;
//	/**
//	 * 決裁者携帯電話番号(8から11桁)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doOnceInsert")
//	public String coKetMTel3;
	/**
	 * 決裁者年齢
	 */
	@SubapplicationScope
	@NumberLength(integralMax=3, target="doOnceInsert")
	public Integer coKetAge;
	/**
	 * 決裁者性別コード
	 */
	@SubapplicationScope
	public String coKetSexCd;
	/**
	 * 決裁者役職
	 */
	@SubapplicationScope
	@Length(maximum=200, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0021",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String coKetYaku;
	/**
	 * 備考(決裁者)
	 */
	@SubapplicationScope
	@Length(maximum=2000, target="doOnceInsert")
	public String coKetBikou;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 会社名
	 */
	@PageScope
	public String coSyaMei;
	/**
	 * 性別リスト
	 */
	@PageScope
	public List coKetSexCdItems;
	/**
	 * 決裁者編集画面保持：決裁者登録日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Date coKetRegDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
//	/**
//	 * 決裁者担当初期フラグ
//	 */
//	@PageScope
//	public boolean firstFlg;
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
	public transient Hmmn00105Logic hmmn00105Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * @return
	 */
	public Class initialize() {
		
		//性別リストを取得
		this.coKetSexCdItems = 
			this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
//		//決裁者項目取得(初期化)
//		if(this.firstFlg)this.hmmn00105Logic.getKeTantou(this);
//		
//		this.firstFlg = false;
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
	 * データ登録ボタン
	 * @return
	 */
	public Class doOnceInsert() {
		
		if(this.upDateFlg){
			//利用者編集画面に遷移
			return Hmmn00103Page.class;
		}else{
			//新規利用者登録画面に遷移
			return Hmmn00101Page.class;
		}
	}
	
	/**
	 * 編集前ボタン
	 * @return
	 */
	public Class doFarst(){
		
		//決裁者項目取得(初期化)
		this.hmmn00105Logic.getKeTantou(this);
		
		return null;
		
	}
	
	/**
	 * 決裁者の削除
	 * @return
	 */
	public Class doOnceDelete() {
		
		//削除
		this.hmmn00105Logic.deletKeTantou(this);

		//利用者編集画面に遷移
		return Hmmn00103Page.class;
	}
	
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}
	
}
