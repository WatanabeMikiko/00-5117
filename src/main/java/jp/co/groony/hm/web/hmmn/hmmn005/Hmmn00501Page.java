/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn005;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 業者登録
 * @author matuda
 *
 */
public class Hmmn00501Page extends Hmmn005Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 業者名
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Length(maximum=200, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0024",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String gySyaMei;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Length(maximum=200, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　]*$", target="doOnceInsert")
	public String gyFurigana;
	/**
	 * 頭文字
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	@Length(maximum=2, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0018",pattern = "^[ぁ-ん]*$", target="doOnceInsert")
	public String gyKashira;
	/**
	 * 郵便番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceInsert")
	public String gyPostNo1;
//	/**
//	 * 郵便番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0020",pattern = "[0-9]+" , target="doOnceInsert")
//	public String gyPostNo2;
	/**
	 * 都道府県コード
	 */
	@SubapplicationScope
	public String gyAddCd;
	/**
	 * 住所1(市町村)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String gyAddress1;
	/**
	 * 住所2(区番地建物)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String gyAddress2;
	/**
	 * 住所3(予備)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String gyAddress3;
	/**
	 * 業種
	 */
	@SubapplicationScope
	@Required(target="doOnceInsert")
	public String gyGyousyuCd;
	/**
	 * 電話番号(市外局番)
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceInsert")
	public String gyTel1;
//	/**
//	 * 電話番号(市内局番)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceInsert")
//	public String gyTel2;
//	/**
//	 * 電話番号(加入者番号)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceInsert")
//	public String gyTel3;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	@Email(target="doOnceInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doOnceInsert")
	public String gyMailAddress;
	/**
	 * ホームページURL
	 */
	@SubapplicationScope
	@RegularExpression( messageId="Eapp0023",pattern ="https?:\\/\\/[-_.!~*'()a-zA-Z0-9;/?:@&=+$,%#]+", target="doOnceInsert")
	@Length(maximum=100, target="doOnceInsert")
	public String gyHpUrl;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 業種リスト
	 */
	@PageScope
	public List gyGyousyuCdItems;
	/**
	 * 都道府県リスト
	 */
	@PageScope
	public List gyAddCdItems;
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
	public transient Hmmn00501Logic hmmn00501Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() {

		//都道府県リストを取得
		this.gyAddCdItems =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//業者用業種リストの取得
		this.gyGyousyuCdItems =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_GY_GYOUSYU_CD);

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
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.gyPostNo1);
		if (address != null) {
    		//都道府県
			this.gyAddCd = this.hmCommonLogic.getAreaCode(address[0]);
    		//市・区
    		this.gyAddress1 = address[1] + address[2];
		} else {
			this.gyAddCd = null;
    		this.gyAddress1 = null;
    		if (!GrStr.isBlank(this.gyPostNo1)) {
    			throw new SRuntimeException("Eapp0047");
    		}
		}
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
	 * 業者登録トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doOnceInsert() {

		//登録
		this.hmmn00501Logic.doInsert(this);

		//一覧画面に遷移
		return Hmmn00500Page.class;
	}


	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}

}
