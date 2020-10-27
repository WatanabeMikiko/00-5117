/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.util.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 担当者編集
 * @author matuda
 *
 */
public class Hmmn00104Page extends Hmmn001Page{
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * ユーザー名
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Length(maximum=200, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String haUserName;
	/**
	 * ユーザーＩＤ
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0005",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doOnceInsert")
	public String haUserId;
	/**
	 * パスワード
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0006",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doOnceInsert")
	public String haPass;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Email(target="doOnceInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doOnceInsert")
	public String haUserMail;
	/**
	 * 担当者電話番号(市外局番)
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceInsert")
	public String coTanTel1;
//	/**
//	 * 担当者電話番号(市内局番)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceInsert")
//	public String coTanTel2;
//	/**
//	 * 担当者電話番号(加入者番号)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceInsert")
//	public String coTanTel3;
	/**
	 * 担当者携帯電話番号(0から3桁)
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceInsert")
	public String coTanMTel1;
//	/**
//	 * 担当者携帯電話番号(4から7桁)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doOnceInsert")
//	public String coTanMTel2;
//	/**
//	 * 担当者携帯電話番号(8から11桁)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doOnceInsert")
//	public String coTanMTel3;
	/**
	 * 担当者年齢
	 */
	@SubapplicationScope
	@NumberLength(integralMax=3, target="doOnceInsert")
	@NumberConverter( pattern="#,##0", target="doOnceInsert" )
	public Integer coTanAge;
	/**
	 * 担当者性別コード
	 */
	@SubapplicationScope
	public String coTanSexCd;
	/**
	 * 担当者役職
	 */
	@SubapplicationScope
	@Length(maximum=200, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0021",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String coTanYaku;
	/**
	 * 備考(担当者)
	 */
	@SubapplicationScope
	@Length(maximum=2000, target="doOnceInsert")
	public String haUserBikou;
	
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
	public List coTanSexCdItems;
	/**
	 * 担当編集画面保持：担当者登録日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Date coTanRegDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;
	/**
	 * 担当者電話番号(表示用)
	 */
	@SubapplicationScope
	public String coTanTel;
	/**
	 * 担当者携帯番号(表示用)
	 */
	@SubapplicationScope
	public String coTanMTel;
	/**
	 * 存在チェック用ユーザーＩＤ(変更前)
	 */
	@PageScope
	public String haUserIdOld;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
//	/**
//	 * 担当初期フラグ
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
	public transient Hmmn00104Logic hmmn00104Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * @return
	 */
	public Class initialize() {
		
		//性別リストを取得
		this.coTanSexCdItems = 
			this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		
		this.tantouEigyouDto.setCompanyCd(this.companyCd);
		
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
		
		//担当データチェック(更新の場合のみ)
		if( this.upDateFlg )this.hmmn00104Logic.validateData(this);
		//担当者電話番号表示用取得
		//this.coTanTel = this.hmmn00104Logic.getDispTel( this.coTanTel1,this.coTanTel2, this.coTanTel3);
		this.coTanTel = this.coTanTel1;
		//担当者携帯番号表示用取得
		this.coTanMTel = this.coTanMTel1;
		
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
		
		//担当者項目取得(初期化)
		this.hmmn00104Logic.getTantou(this);
		
		return Hmmn00104Page.class;
		
	}
	
	/**
	 * 担当の削除
	 * @return
	 */
	public Class doOnceDelete() {
		
		//削除
		this.hmmn00104Logic.deletTantou(this);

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
