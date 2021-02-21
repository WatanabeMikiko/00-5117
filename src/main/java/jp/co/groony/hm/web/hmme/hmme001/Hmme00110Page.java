package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CreditSettleActingInfoDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoVeritransDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoRobotPaymentDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDto;
import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;

/**
 * ECサイト － 注文完了画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00110Page extends HmmePage {

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * 戻って注文
	 */
	@PageScope
	public boolean invalidOrderFlg;

	/**
	 * 決済処理失敗
	 */
	@PageScope
	public boolean creditErrorFlg;

	/**
	 * 問い合わせメールアドレス（店舗）
	 */
	@PageScope
	public String coMailAddress;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/


	/**
	 * 購入者へのメール送信有無
	 */
	public boolean sendUserMailFlg;

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/**
	 * トランザクションコード（イプシロンからの戻り。cgiからGETで渡される）
	 */
	public String trans_code;
	/**
	 * ユーザID（イプシロンからの戻り。cgiからGETで渡される）
	 */
	public String user_id;
	/**
	 * 結果（イプシロンからの戻り。cgiからGETで渡される）
	 */
	public String result;
	/**
	 * 注文番号（イプシロンからの戻り。cgiからGETで渡される）
	 */
	public String order_number;

	/**
	 * ROBOTPAYMENT 決済結果
	 */
	@RedirectScope
	public String rstRobotPayment;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00110Logic hmme00110Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

    	//決済画面から戻った場合
    	if (!GrStr.isBlank(user_id)) {
    		String[] userInfo = user_id.split("/");
    		if (userInfo.length == 3) {
    			if (isInteger(userInfo[0])) {
    				eCompanyCd = new Integer(userInfo[0]);
    			}
    			if (isInteger(userInfo[1])) {
    				eOfficeCd = new Integer(userInfo[1]);
    			}
    			if (isInteger(userInfo[2])) {
        			initKokyakuLoginDto(hmme00110Logic.getKokyakuLoginDto(eCompanyCd, new Integer(userInfo[2])));
        			if (!GrStr.isBlank(order_number)) {
        				ecKokyakuLoginDto.setOrderNo(new BigDecimal(order_number));
        			}
    			}
    		}
    	}

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmme00110Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "注文完了│" + officeName;

    	//画像の取得
    	hmme00110Logic.setEcProperty(this);

    	BigDecimal orderNo;
    	if (!GrStr.isBlank(order_number)) {
    		orderNo = new BigDecimal(order_number);
    	} else {
    		orderNo = ecKokyakuLoginDto.getOrderNo();
    	}

    	//プレビュー時
    	if (previewLayoutFlg) {

    		//注文番号クリア
    		ecKokyakuLoginDto.setOrderNo(null);

    		//カゴをクリア
    		List<BuyGoodsDto> buyGoodsDtoList = getGoodsBasket();
            if (buyGoodsDtoList != null) {
        		buyGoodsDtoList.clear();
            }

            sendUserMailFlg = true;

        	//問い合わせメールアドレス
        	coMailAddress = hmme00110Logic.getToMailAddress(eOfficeCd);

        	return null;
    	}

    	//前画面で登録した非アクティブの仮売上を取得
        EcSalesTemporaryDto ecSalesTemporaryDto = hmme00110Logic.getNotActiveEcSalesTemporaryDto(eCompanyCd, eOfficeCd, orderNo);
		//登録後にカゴを空にして戻るボタンで戻って再び注文
        if (ecSalesTemporaryDto == null) {
    		invalidOrderFlg = true;
			creditErrorFlg = true;
        	return null;
        }

		invalidOrderFlg = false;

		//仮売上をアクティブにしてメール送信
        hmme00110Logic.doUpdateActive(eCompanyCd, eOfficeCd, ecKokyakuLoginDto);

        //決済代行会社情報が登録されている(イプシロン)
        CreditSettleActingInfoDto creditSettleActingInfoDto = hmme00110Logic.getCreditSettleActingInfoDto(eCompanyCd);
        if (creditSettleActingInfoDto != null && !GrStr.isBlank(creditSettleActingInfoDto.getCsaiSettleUrl())) {

    		//クレジット決済
    		if (HmConst.SETTLEMENT_CREDIT.equals(ecSalesTemporaryDto.getEcstMethodCd())) {

    			//決済処理失敗
    			if ("0".equals(result)) {
    				creditErrorFlg = true;
    				//仮売上の削除
    				hmme00110Logic.deleteEcSalesTemporary(ecSalesTemporaryDto);
    			} else {
    				creditErrorFlg = false;
        			//決済済みに更新
        			hmme00110Logic.updateEcstStatus(eCompanyCd, eOfficeCd, orderNo, HmConst.CREDIT_COMPLETE);
    			}
    		}
        }

        // 決済代行会社情報が登録されている(ベリトランス)
        CreditSettleActingInfoVeritransDto creditSettleActingInfoVeritransDto = hmme00110Logic.getCreditSettleActingInfoVeritransDto(eCompanyCd);
        if (null != creditSettleActingInfoVeritransDto && !GrStr.isBlank(creditSettleActingInfoVeritransDto.getCsaivSettleUrl())) {
    		//クレジット決済
    		if (HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(ecSalesTemporaryDto.getEcstMethodCd())) {

    			//ベリトランスの場合、決済結果==リダイレクト先 なのでここに来た場合決済成功とみなせる
				creditErrorFlg = false;
    			//決済済みに更新
    			hmme00110Logic.updateEcstStatus(eCompanyCd, eOfficeCd, orderNo, HmConst.CREDIT_COMPLETE);
    		}
        }

        // 決済代行会社情報が登録されている(ROBOTPAYMENT)
        CreditSettleActingInfoRobotPaymentDto creditSettleActingInfoRobotPaymentDto = hmme00110Logic.getCreditSettleActingInfoRobotPaymentDto(eCompanyCd);
        if (null != creditSettleActingInfoRobotPaymentDto && !GrStr.isBlank(creditSettleActingInfoRobotPaymentDto.getCsairpSettleUrl())) {
    		//クレジット決済
    		if (HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(ecSalesTemporaryDto.getEcstMethodCd())) {

    			//決済処理失敗
    			if ("2".equals(rstRobotPayment)) {
    				creditErrorFlg = true;
    				//仮売上の削除
    				hmme00110Logic.deleteEcSalesTemporary(ecSalesTemporaryDto);
    			} else {
    				creditErrorFlg = false;
        			//決済済みに更新
        			hmme00110Logic.updateEcstStatus(eCompanyCd, eOfficeCd, orderNo, HmConst.CREDIT_COMPLETE);
    			}
    		}
        }

        //エラー無し
        if (!creditErrorFlg) {
        	//在庫減らす
        	hmme00110Logic.initGoodsBasketDetail(eCompanyCd, eOfficeCd, getGoodsBasket());
        	List<BuyGoodsDto> buyGoodsDtoList = hmme00110Logic.getBuyGoodsDtoList();
        	hmme00110Logic.insertGoodsInOut(eCompanyCd, eOfficeCd, buyGoodsDtoList);
        	buyGoodsDtoList = null;
        }

		//注文番号クリア
		ecKokyakuLoginDto.setOrderNo(null);

		//カゴをクリア
		List<BuyGoodsDto> buyGoodsDtoList = getGoodsBasket();
        if (buyGoodsDtoList != null) {
    		buyGoodsDtoList.clear();
        }
		//購入商品をDBから削除
		hmme00110Logic.delGooodsFromSessionDBCartBySession(eCompanyCd, eOfficeCd, session.getId());

    	sendUserMailFlg = hmme00110Logic.isSendUsermail(eCompanyCd, ecSalesTemporaryDto.getEcstMethodCd());

    	//問い合わせメールアドレス
    	coMailAddress = hmme00110Logic.getToMailAddress(eOfficeCd);

    	//一見様情報をクリアする。
    	if(loginBtnDispOn) {
    		hmme00110Logic.clearNotRegularCustomerToEcKokyakuLogin(this);
    	}
		return null;
	}

	/**
	 * 数字チェック
	 *
	 * @param num
	 * @return
	 */
	private boolean isInteger(String num) {

		try {
			int n = new Integer(num);
			return true;
		} catch(Exception e) {
			return false;
		}
	}

	/**
	 * 描画前処理
	 * @return Class
	 */
	public Class<? extends HmmePage> prerender() {

    	//ログインユーザ名
    	if (ecKokyakuLoginDto.getKyaName() != null) {
        	loginUserName = ecKokyakuLoginDto.getKyaName();
    	} else {
        	loginUserName = ecKokyakuLoginDto.getKyaMailAddress();
    	}

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * この商品の問い合わせ
	 * @return
	 */
	public String getAboutGoodsMailToHref() {

		return "mailto:" + coMailAddress;
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		super.getLayout();

		if (this.isLayoutTemplate1()) {

			return null;

		} else if (this.isLayoutTemplate2()) {

			return HMME_LAYOUT_2_HTML;

		} else if (this.isLayoutTemplate3()) {

			return HMME_LAYOUT_3_HTML;

		} else {

			return null;
		}

	}

}

