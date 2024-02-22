/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CreditSettleActingInfoDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoVeritransDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoRobotPaymentDto;
import jp.co.groony.hm.dto.CreditSettleFeeDto;
import jp.co.groony.hm.dto.CreditSettleFeeRangeDto;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 決済手数料編集
 * @author ikemoto
 *
 */
public class Hmma09073Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 決済方法名
	 */
	@PageScope
	public String csfMethodName;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 一覧から渡される決済方法コード
	 */
	@SubapplicationScope
	public String paramCsfMethodCd;

	/**
	 * 決済方法
	 */
	@PageScope
	@Required(target="doUpdate")
	public String csfMethodCd;

	/**
	 * 決済手数料区分
	 */
	@PageScope
	@Required(target="doUpdate")
	public Integer csfFeeKbn;

	/**
	 * 決済手数料一律料金
	 */
	@PageScope
	@NumberLength(integralMax=6, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csfUniformlyFee;

	/**
	 * 手数料計算方法
	 */
	@PageScope
	@Required(target="doUpdate")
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
	@NumberLength(integralMax=8, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csfrToMoneyFirst;

	/**
	 * 範囲指定決済手数料最初の1行
	 */
	@PageScope
	@NumberLength(integralMax=6, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csfrFeeFirst;

	/**
	 * 範囲指定終了金額（未満）
	 */
	@PageScope
	@NumberLength(integralMax=8, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csfrToMoney;

	/**
	 * 範囲指定決済手数料
	 */
	@PageScope
	@NumberLength(integralMax=6, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csfrFee;

	/**
	 * 範囲指定上記金額以上
	 */
	@PageScope
	@NumberLength(integralMax=6, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer feeRangeOverMoney;

	/**
	 * 備考表示有り
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean csfExceptionFlg;

	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=1000, target="doUpdate")
	public String csfExceptionText;

	/**
	 * イプシロン 決済画面URL
	 */
	@PageScope
	@RegularExpression( messageId="Eapp6002",pattern = HmConst.PATTERN_URL, target="doUpdate")
	@Length(maximum=500, target="doUpdate")
	public String csaiSettleUrl;

	/**
	 * イプシロン 契約コード
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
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
	@Length(maximum=100, target="doUpdate")
	public String csaivPopServerKey;
	/**
	 * ベリトランス社から指定されたPOP CLIENT KEY
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
	public String csaivPopClientKey;
	/**
	 * ベリトランス 3Dセキュア利用契約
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
	@RegularExpression( messageId="Eapp6002",pattern = HmConst.PATTERN_URL, target="doUpdate")
	@Length(maximum=500, target="doUpdate")
	public String csairpSettleUrl;

	/**
	 * (ROBOTPAYMENT)店舗ID
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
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
	public transient Hmma09073Logic hmma09073Logic;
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

    	//編集対象の取得
    	CreditSettleFeeDto creditSettleFeeDto = hmma09073Logic.getCreditSettleFeeDto(getHansokuUserDto().getCompanyCd(), paramCsfMethodCd);

        //決済方法
        csfMethodCd = creditSettleFeeDto.getCsfMethodCd();
        csfMethodName = creditSettleFeeDto.getCsfMethodName();
        //決済手数料区分
        csfFeeKbn = creditSettleFeeDto.getCsfFeeKbn();
        //決済手数料一律料金
        csfUniformlyFee = creditSettleFeeDto.getCsfUniformlyFee();
        //手数料計算方法
        csfCalculationKbn = creditSettleFeeDto.getCsfCalculationKbn();
        //決済手数料範囲指定
        if (HmConst.RANGE_FEE.equals(csfFeeKbn)) {

        	List<CreditSettleFeeRangeDto> creditSettleFeeRangeDtoList = hmma09073Logic.getCreditSettleFeeRangeDtoList(getHansokuUserDto().getCompanyCd(), csfMethodCd);
        	if (creditSettleFeeRangeDtoList != null && creditSettleFeeRangeDtoList.size() > 0) {

                //範囲指定終了金額（未満）最初の1行
                csfrToMoneyFirst = creditSettleFeeRangeDtoList.get(0).getCsfrToMoney();
                //範囲指定決済手数料最初の1行
                csfrFeeFirst = creditSettleFeeRangeDtoList.get(0).getCsfrFee();
                if (creditSettleFeeRangeDtoList.size() > 2) {
                    creditSettleFeeRangeItems = new ArrayList<CreditSettleFeeRangeDto>();
                    for (int i = 1; i < creditSettleFeeRangeDtoList.size()-1; i++ ) {
                    	creditSettleFeeRangeItems.add(creditSettleFeeRangeDtoList.get(i));
                    }
                }
                //範囲指定上記金額以上
                feeRangeOverMoney = creditSettleFeeRangeDtoList.get(creditSettleFeeRangeDtoList.size()-1).getCsfrFee();
        	}
        } else {
            //範囲指定終了金額（未満）最初の1行
            csfrToMoneyFirst = null;
            //範囲指定決済手数料最初の1行
            csfrFeeFirst = null;
    		//初期値として3行表示する
    		creditSettleFeeRangeItems = new ArrayList<CreditSettleFeeRangeDto>();
    		for (int i = 0; i < 2; i++) {
    			creditSettleFeeRangeItems.add(new CreditSettleFeeRangeDto());
    		}
            //範囲指定上記金額以上
            feeRangeOverMoney = null;
        }

        //備考表示有り
        csfExceptionFlg = creditSettleFeeDto.isCsfExceptionFlg();
        //備考
        csfExceptionText = creditSettleFeeDto.getCsfExceptionText();

		CreditSettleActingInfoDto creditSettleActingInfoDto = hmma09073Logic.getCreditSettleActingInfoDto(this.getHansokuUserDto().getCompanyCd());
		if (creditSettleActingInfoDto != null) {

        	//決済画面URL
        	csaiSettleUrl = creditSettleActingInfoDto.getCsaiSettleUrl();
        	//契約コード
        	csaiContractCode = creditSettleActingInfoDto.getCsaiContractCode();
        	// 3Dセキュア利用
        	csaiUse3dsecure = creditSettleActingInfoDto.getCsaiUse3dsecure();
        	// 3Dセキュアバージョン
        	csai3dsecureVersion = creditSettleActingInfoDto.getCsai3dsecureVersion();
		}

		CreditSettleActingInfoVeritransDto creditSettleActingInfoVeritransDto = hmma09073Logic.getCreditSettleActingInfoVeritransDto(this.getHansokuUserDto().getCompanyCd());
		if (null != creditSettleActingInfoVeritransDto) {
			csaivPopServerKey = creditSettleActingInfoVeritransDto.getCsaivPopServerKey();
			csaivPopClientKey = creditSettleActingInfoVeritransDto.getCsaivPopClientKey();
			csaivUse3dsecure = creditSettleActingInfoVeritransDto.getCsaivUse3dsecure();
			csaiv3dsecureVersion = creditSettleActingInfoVeritransDto.getCsaiv3dsecureVersion();
		}

		CreditSettleActingInfoRobotPaymentDto creditSettleActingInfoRobotPaymentDto = hmma09073Logic.getCreditSettleActingInfoRobotPaymentDto(this.getHansokuUserDto().getCompanyCd());
		if (null != creditSettleActingInfoRobotPaymentDto) {
			csairpSettleUrl = creditSettleActingInfoRobotPaymentDto.getCsairpSettleUrl();
			csairpContractCode = creditSettleActingInfoRobotPaymentDto.getCsairpContractCode();
			csairpUpperLimitTotalAmount = creditSettleActingInfoRobotPaymentDto.getUpperLimitTotalAmount();
			csairpLowerLimitTotalAmount = creditSettleActingInfoRobotPaymentDto.getLowerLimitTotalAmount();
			csairpUse3dsecure = creditSettleActingInfoRobotPaymentDto.getCsairpUse3dsecure();
		}
		else {
			// ROBOTPAYMENTの決済金額上限／下限のデフォルト値を設定する
			// https://jpayment.zendesk.com/hc/ja/articles/360000174182-ER017-ER018-%E6%B1%BA%E6%B8%88%E4%B8%8B%E9%99%90-%E4%B8%8A%E9%99%90%E9%87%91%E9%A1%8D%E3%82%A8%E3%83%A9%E3%83%BC-
			csairpUpperLimitTotalAmount = 100000;
			csairpLowerLimitTotalAmount = 1000;
		}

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
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		hmma09073Logic.doUpdate(this);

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

		return 	"linkSubmit('includeChildBody:hmma09073Form:creditSettleFeeRangeItems:" + creditSettleFeeRangeIndex + ":doDelRow');";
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
	 * クレジットカード
	 * @return
	 */
	public boolean isCreditCard() {

		return HmConst.SETTLEMENT_CREDIT.equals(csfMethodCd);
	}

	/**
	 * クレジットカード（ベリトランス）
	 * @return
	 */
	public boolean isCreditCardVeritrans() {

		return HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(csfMethodCd);
	}

	/**
	 * クレジットカード（ROBOTPAYMENT）
	 * @return
	 */
	public boolean isCreditCardRobotPayment() {

		return HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(csfMethodCd);
	}

	/**
	 * ベリトランス PAYMENT KEY取得URLを返す
	 */
	public String getCsaivSettleUrl() {
	    String ret = this.hmCommonLogic.getStrParam(getHansokuUserDto().getCompanyCd(), null, HmConst.COL_SETTLE_URL_VERITRANS);
	    return ret;
	}

	/**
	 * ベリトランス Pop.js URLを返す
	 */
	public String getCsaivPopjsUrl() {
	    String ret = this.hmCommonLogic.getStrParam(getHansokuUserDto().getCompanyCd(), null, HmConst.COL_POPJS_URL_VERITRANS);
	    return ret;
	}

}
