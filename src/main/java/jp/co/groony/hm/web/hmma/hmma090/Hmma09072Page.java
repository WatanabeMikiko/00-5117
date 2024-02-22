/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CreditSettleFeeRangeDto;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 決済手数料新規追加
 * @author ikemoto
 *
 */
public class Hmma09072Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 決済方法
	 */
	@PageScope
	public List<FormListDto> csfMethodCdItems;
	@PageScope
	public int csfMethodCdIndex;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 決済方法
	 */
	@PageScope
	@Required(target="doInsert")
	public String csfMethodCd;

	/**
	 * 決済手数料区分
	 */
	@PageScope
	@Required(target="doInsert")
	public Integer csfFeeKbn;

	/**
	 * 決済手数料一律料金
	 */
	@PageScope
	@NumberLength(integralMax=6, target="doInsert")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csfUniformlyFee;

	/**
	 * 手数料計算方法
	 */
	@PageScope
	@Required(target="doInsert")
	public Integer csfCalculationKbn;

	/**
	 * 決済手数料範囲指定
	 */
	@PageScope
	public List<CreditSettleFeeRangeDto> creditSettleFeeRangeItems;
	@PageScope
	public int creditSettleFeeRangeIndex;

	/**
	 * 範囲指定終了金額（未満）最初の1行
	 */
	@PageScope
	@NumberLength(integralMax=8, target="doInsert")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csfrToMoneyFirst;

	/**
	 * 範囲指定決済手数料最初の1行
	 */
	@PageScope
	@NumberLength(integralMax=6, target="doInsert")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csfrFeeFirst;

	/**
	 * 範囲指定終了金額（未満）
	 */
	@PageScope
	@NumberLength(integralMax=8, target="doInsert")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csfrToMoney;

	/**
	 * 範囲指定決済手数料
	 */
	@PageScope
	@NumberLength(integralMax=6, target="doInsert")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csfrFee;

	/**
	 * 範囲指定上記金額以上
	 */
	@PageScope
	@NumberLength(integralMax=6, target="doInsert")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer feeRangeOverMoney;

	/**
	 * 備考表示有り
	 */
	@PageScope
	@Required(target="doInsert")
	public boolean csfExceptionFlg;

	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=1000, target="doInsert")
	public String csfExceptionText;

	/**
	 * イプシロン 決済画面URL
	 */
	@PageScope
	@RegularExpression( messageId="Eapp6002",pattern = HmConst.PATTERN_URL, target="doInsert")
	@Length(maximum=500, target="doInsert")
	public String csaiSettleUrl;

	/**
	 * イプシロン 契約コード
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	public String csaiContractCode;

	/**
	 * イプシロン 3Dセキュア利用契約有無
	 */
	@PageScope
	public Boolean csaiUse3dsecure;
	/**
	 * イプシロン 3Dセキュアバージョン
	 */
	@PageScope
	public String csai3dsecureVersion;
	/**
	 * イプシロン 3Dセキュアバージョンリスト
	 */
	@PageScope
	public List<FormListDto> csai3dsecureVersionItems;

	/**
	 * ベリトランス社から指定されたPOP SERVER KEY
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	public String csaivPopServerKey;
	/**
	 * ベリトランス社から指定されたPOP CLIENT KEY
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	public String csaivPopClientKey;
	/**
	 * ベリトランス 3Dセキュア利用契約有無
	 */
	@PageScope
	public Boolean csaivUse3dsecure;
	/**
	 * ベリトランス 3Dセキュアバージョン
	 */
	@PageScope
	public String csaiv3dsecureVersion;
	/**
	 * ベリトランス 3Dセキュアバージョンリスト
	 */
	@PageScope
	public List<FormListDto> csaiv3dsecureVersionItems;

	/**
	 * (ROBOTPAYMENT)決済URL
	 */
	@PageScope
	@RegularExpression( messageId="Eapp6002",pattern = HmConst.PATTERN_URL, target="doInsert")
	@Length(maximum=500, target="doInsert")
	public String csairpSettleUrl;

	/**
	 * (ROBOTPAYMENT)店舗ID
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	public String csairpContractCode;

	/**
	 * (ROBOTPAYMENT)決済金額上限
	 */
	@PageScope
	public Integer csairpUpperLimitTotalAmount;

	/**
	 * (ROBOTPAYMENT)決済金額上限
	 */
	@PageScope
	public Integer csairpLowerLimitTotalAmount;

	/**
	 * (ROBOTPAYMENT)3Dセキュア利用
	 */
	@PageScope
	public Boolean csairpUse3dsecure;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09072Logic hmma09072Logic;
	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma09033";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		//未登録決済方法の取得
		csfMethodCdItems = hmma09072Logic.getSettleFeeList(getHansokuUserDto().getCompanyCd());

		//決済手数料範囲指定
		if (creditSettleFeeRangeItems == null || creditSettleFeeRangeItems.size() == 0) {
    		//初期値として3行表示する
    		creditSettleFeeRangeItems = new ArrayList<CreditSettleFeeRangeDto>();
    		for (int i = 0; i < 2; i++) {
    			creditSettleFeeRangeItems.add(new CreditSettleFeeRangeDto());
    		}
		}
		//決済手数料区分の初期値
		csfFeeKbn = 1;
    	//手数料計算方法の初期値
    	csfCalculationKbn = 1;

        //備考表示有りの初期値
        csfExceptionFlg = false;
        //備考の初期値
        csfExceptionText = null;

        // ROBOTPAYMENT 決済金額上限デフォルト値
        csairpUpperLimitTotalAmount = 100000;
        csairpLowerLimitTotalAmount = 1000;

        // ベリトランス 3Dセキュアバージョンリスト
        this.csaiv3dsecureVersionItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_3DSECURE_VERSION_VERITRANS);

        // イプシロン 3Dセキュアバージョンリスト
        this.csai3dsecureVersionItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_3DSECURE_VERSION_EPSILON);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 範囲指定の一行削除
	 */
	public Class doDelRow() {

		if (creditSettleFeeRangeItems == null) {
			return null;
		}
		creditSettleFeeRangeItems.remove(creditSettleFeeRangeIndex);

		return null;
	}

	/**
	 * 範囲指定の一行追加
	 * @return
	 */
	public Class doAddRow() {

		creditSettleFeeRangeItems.add(new CreditSettleFeeRangeDto());
		return null;
	}

	/**
	 * 登録
	 * @return
	 */
	public Class doInsert() {

		hmma09072Logic.doInsert(this);

		return Hmma09071Page.class;
	}
	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/

	/**
	 * 行を追加するオンクリックイベント
	 * @return
	 */
	public String getdoDelRowLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09072Form:creditSettleFeeRangeItems:" + creditSettleFeeRangeIndex + ":doDelRow');";
	}

	/**
	 * 行追加可能か否か
	 * @return
	 */
	public boolean isRowAddAble() {

		if (creditSettleFeeRangeItems != null) {
			if (creditSettleFeeRangeItems.size() >= 49) {
				return false;
			}
		}

		return true;
	}

	/**
	 * ベリトランス PAYMENT KEY取得URLを返す
	 * @return PAYMENT KEY取得URL
	 */
	public String getCsaivSettleUrl() {
	    String ret = this.hmCommonLogic.getStrParam(getHansokuUserDto().getCompanyCd(), null, HmConst.COL_SETTLE_URL_VERITRANS);
	    return ret;
	}

	/**
	 * ベリトランス Pop.js URLを返す
	 * @return Pop.js URL
	 */
	public String getCsaivPopjsUrl() {
	    String ret = this.hmCommonLogic.getStrParam(getHansokuUserDto().getCompanyCd(), null, HmConst.COL_POPJS_URL_VERITRANS);
	    return ret;
	}


}
