/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn005;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 業者編集
 * @author matuda
 *
 */
public class Hmmn00503Page extends Hmmn005Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 業者名
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	@Length(maximum=200, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0024",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String gySyaMei;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	@Length(maximum=200, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　]*$", target="doOnceUpdate")
	public String gyFurigana;
	/**
	 * 頭文字
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	@Length(maximum=2, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0018",pattern = "^[ぁ-ん]*$", target="doOnceUpdate")
	public String gyKashira;
	/**
	 * 郵便番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceUpdate")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceUpdate")
	public String gyPostNo1;
//	/**
//	 * 郵便番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceUpdate")
//	@RegularExpression(messageId="Eapp0020",pattern = "[0-9]+" , target="doOnceUpdate")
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
	@Length(maximum=50, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String gyAddress1;
	/**
	 * 住所2(区番地建物)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String gyAddress2;
	/**
	 * 住所3(予備)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String gyAddress3;
	/**
	 * 業者用業種コード
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	public String gyGyousyuCd;
	/**
	 * 電話番号(市外局番)
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceUpdate")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceUpdate")
	public String gyTel1;
//	/**
//	 * 電話番号(市内局番)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceUpdate")
//	public String gyTel2;
//	/**
//	 * 電話番号(加入者番号)
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceUpdate")
//	public String gyTel3;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	@Email(target="doOnceUpdate", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doOnceUpdate")
	public String gyMailAddress;
	/**
	 * ホームページURL
	 */
	@SubapplicationScope
	@RegularExpression( messageId="Eapp0023",pattern ="https?:\\/\\/[-_.!~*'()a-zA-Z0-9;/?:@&=+$,%#]+", target="doOnceUpdate")
	@Length(maximum=100, target="doOnceUpdate")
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
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp regDate;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 業者コード
	 */
	@SubapplicationScope
	public String gyousyaCd;
	/**
	 * 登録ユーザ
	 */
	@PageScope
	public String regUser;
	/**
	 * 更新ユーザ
	 */
	@PageScope
	public String updUser;
	/**
	 * 更新日付
	 */
	@PageScope
	public Timestamp updDate;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 業者名更新前）
	 */
	@PageScope
	public String gySyaMeiOld;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00503Logic hmmn00503Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception{

		//画面入力パラメータチェック
		if(null == this.gyousyaCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//都道府県リストを取得
		this.gyAddCdItems =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//業者用業種リストの取得
		this.gyGyousyuCdItems =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_GY_GYOUSYU_CD);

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
	 * @return
	 */
	public Class prerender() {
		//業者名（更新前）を設定
		this.gySyaMeiOld = this.gySyaMei;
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
	 * 業者更新トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_005 + ",gyousyaCd")
	public Class doOnceUpdate()
	throws SRuntimeException, IOException {

		//更新
		this.hmmn00503Logic.doUpdate(this);

		//一覧画面に遷移
		return Hmmn00502Page.class;
	}

	/**
	 * 業者の削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_005)
	public Class doOnceDelete()
	throws Exception{

		//削除
		this.hmmn00503Logic.deleteById(this);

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
