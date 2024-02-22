package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;
import java.math.BigDecimal;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.xml.parsers.ParserConfigurationException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CreditSettleActingInfoDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoVeritransDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoRobotPaymentDto;
import jp.co.groony.hm.dto.CreditSettleFeeDto;
import jp.co.groony.hm.dto.CreditSettlePostageDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.logic.PublicKaiinNoLogic.PublicKaiinNoLogicException;
import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.jdom.JDOMException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.xml.sax.SAXException;

/**
 * ECサイト － 決済前確認画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00109Page extends HmmePage {

	/**
	 * logger
	 */
	public static Logger logger = Logger.getLogger(Hmme00109Page.class);

	/**
	 * 商品オプション
	 */
	public List<BuyGoodsOptionDto> noteItems;
	public String title;
	public String element;

	/**
	 * 一見様許可時ゲスト購入時の為の変数
	 */
	@RedirectScope
	public String kyaMailAddressXXX;
	@RedirectScope
	public String kyaPassXXX;
	@RedirectScope
	public String kyaNameSeiXXX;
	@RedirectScope
	public String kyaNameMeiXXX;
	@RedirectScope
	public String kyaNameXXX;
	@RedirectScope
	public String kyaFuriganaXXX;
	@RedirectScope
	public String kyaTel1XXX;
	@RedirectScope
	public String kyaMTel1XXX;
	@RedirectScope
	public String kyaPostNo1XXX;
	@RedirectScope
	public String kyaAddCd;
	public List<FormListDto> kyaAddCdItems;
	@RedirectScope
	public String kyaAddress1XXX;
	@RedirectScope
	public String kyaAddress2XXX;
	@RedirectScope
	public String kyaAddress3XXX;
	@RedirectScope
	public boolean option;


	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * 商品リスト
	 */
	@PageScope
	public List<BuyGoodsDto> buyGoodsDtoItems;
	@PageScope
	public int buyGoodsDtoIndex;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 顧客グループ金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer kgaGoodsPrice;

	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;

	/**
	 * 数量
	 */
	@PageScope
	public Integer amount;

	/**
	 * 小計
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer subtotal;


	/**
	 * 顧客メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;

	/**
	 * 顧客　姓
	 */
	@PageScope
	public String kyaNameSei;

	/**
	 * 顧客　名
	 */
	@PageScope
	public String kyaNameMei;

	/**
	 * 社名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 顧客フリガナ
	 */
	@PageScope
	public String kyaFurigana;

	/**
	 * 電話番号1
	 */
	@PageScope
	public String kyaTel1;

	/**
	 * 携帯電話番号
	 */
	@PageScope
	public String kyaMTel1;

	/**
	 * 都道府県
	 */
	@PageScope
	public String kyaAddName;

	/**
	 * 住所1
	 */
	@PageScope
	public String kyaAddress1;

	/**
	 * 住所2
	 */
	@PageScope
	public String kyaAddress2;

	/**
	 * 住所3
	 */
	@PageScope
	public String kyaAddress3;

	/**
	 * 郵便番号1
	 */
	@PageScope
	public String kyaPostNo1;

	/**
	 * 配送会社名
	 */
	@PageScope
	public String cspDeliveryCompanyName;

	/**
	 * 一部地域の送料説明有り：true
	 */
	@PageScope
	public boolean cspExceptionFlg;

	/**
	 * 一部地域の説明文
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String cspExceptionText;

	/**
	 * 支払い方法備考有り：true
	 */
	@PageScope
	public boolean csfExceptionFlg;

	/**
	 * 支払い方法備考
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String csfExceptionText;

	/**
	 * 送料
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer cspPostage;

	/**
	 * 送料無料
	 */
	@PageScope
	public boolean cspPostageFreeFlg;

	/**
	 * 送料別途連絡
	 */
	@PageScope
	public boolean cspPostageContactFlg;

	/**
	 * 決済方法名
	 */
	@PageScope
	public String csfMethodName;

	/**
	 * 決済手数料
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer csfFee;

	/**
	 * 決済手数料無料
	 */
	@PageScope
	public boolean csfFeeFreeFlg;

	/**
	 * 合計
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer total;

	/**
	 * 全ての商品が送料無料ならばtrue
	 */
	@PageScope
	public boolean ecstGdPostageFreeFlg;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * 送料DTO
	 */
	@PageScope
	public CreditSettlePostageDto creditSettlePostageDto;

	/**
	 * 決済手数料DTO
	 */
	@PageScope
	public CreditSettleFeeDto creditSettleFeeDto;

	/**
	 * 備考
	 */
	@SubapplicationScope
	public String ecstNotes;

	/**
	 * 備考（表示用）
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecstNotesEscape;

	/**
	 * 決済処理中画面へのpayment_key
	 */
	@SubapplicationScope
	public String paymentKey;

	/**
	 * ベリトランス pop.js読み込みタグ文字列
	 */
	@SubapplicationScope
	public String veritransScriptTag;

	/**
	 * ROBOTPAYMENT トークン情報
	 */
	@PageScope
	public String tkn;

	/**
	 * ROBOTPAYMENT 契約ID情報
	 */
	@PageScope
	public String aid;

	/**
	 * ROBOTPAYMENT 3Dセキュア利用
	 */
	@PageScope
	public Boolean csairpUse3dsecure;

	/**
	 * ROBOTPAYMENT 3Dセキュア利用時用合計金額
	 */
	@PageScope
	public Integer am;

	/**
	 * ROBOTPAYMENT 3Dセキュア利用時用消費税額
	 */
	@PageScope
	public Integer tx;

	/**
	 * ROBOTPAYMENT 3Dセキュア利用時用送料金額
	 */
	@PageScope
	public Integer sf;

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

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
	public transient Hmme00109Logic hmme00109Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmme00109Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "確認│" + officeName;

    	//画像の取得
    	hmme00109Logic.setEcProperty(this);

    	//商品情報、小計を設定
    	hmme00109Logic.initGoodsBasketDetail(eCompanyCd, eOfficeCd, getGoodsBasket());
    	buyGoodsDtoItems = hmme00109Logic.getBuyGoodsDtoList();
        subtotal = hmme00109Logic.getSubtotal();

		//一見様の場合には、配送先情報を上書きした情報で既存処理を実施する。
		if(loginBtnDispOn) {
			hmme00109Logic.notRegularCustomerToEcKokyakuLogin(this);
		}

    	//顧客メールアドレス
    	kyaMailAddress = ecKokyakuLoginDto.getKyaMailAddress();
    	//顧客　姓
    	kyaNameSei = ecKokyakuLoginDto.getKyaNameSei();
    	//顧客　名
    	kyaNameMei = ecKokyakuLoginDto.getKyaNameMei();
    	//社名
    	kyaName = ecKokyakuLoginDto.getKyaName();
    	//顧客フリガナ
    	kyaFurigana = ecKokyakuLoginDto.getKyaFurigana();
    	//電話番号1
    	kyaTel1 = ecKokyakuLoginDto.getKyaTel1();
    	//携帯電話番号
    	kyaMTel1 = ecKokyakuLoginDto.getKyaMTel1();
    	//都道府県
    	kyaAddName = hmme00109Logic.getAddName(ecKokyakuLoginDto.getKyaAddCd());
    	//住所1
    	kyaAddress1 = ecKokyakuLoginDto.getKyaAddress1();
    	//住所2
    	kyaAddress2 = ecKokyakuLoginDto.getKyaAddress2();
    	//住所3
    	kyaAddress3 = ecKokyakuLoginDto.getKyaAddress3();
    	//郵便番号1
    	kyaPostNo1 = ecKokyakuLoginDto.getKyaPostNo1();
    	//送料
    	creditSettlePostageDto = hmme00109Logic.getCreditSettlePostageDto(eCompanyCd, selCspPostageCd);
    	if (creditSettlePostageDto != null) {
        	//配送会社名
            cspDeliveryCompanyName = creditSettlePostageDto.getCspDeliveryCompanyName();
        	//一部地域の説明文
        	cspExceptionFlg = creditSettlePostageDto.isCspExceptionFlg();
        	if (cspExceptionFlg) {
            	cspExceptionText = creditSettlePostageDto.getCspExceptionText();
        	} else {
        		cspExceptionText = null;
        	}

            //送料
            cspPostage = null;
           	cspPostageFreeFlg = false;
           	cspPostageContactFlg = false;
            //送料無料
            if (HmConst.FREE_POSTAGE.equals(creditSettlePostageDto.getCspPostageKbn())) {

            	cspPostageFreeFlg = true;
            //全国一律
            } else if (HmConst.UNIFORMLY_POSTAGE.equals(creditSettlePostageDto.getCspPostageKbn())) {

            	cspPostage = creditSettlePostageDto.getCspUniformlyPostage();
            //都道府県別
            } else if (HmConst.BYADDRESS_POSTAGE.equals(creditSettlePostageDto.getCspPostageKbn())) {

            	cspPostage = hmme00109Logic.getPostageByAddress(eCompanyCd, selCspPostageCd, ecKokyakuLoginDto.getKyaAddCd());
            //商品合計金額別
            } else if (HmConst.BYGOODSPRICE_POSTAGE.equals(creditSettlePostageDto.getCspPostageKbn())) {

            	cspPostage = hmme00109Logic.getPostageBySubtotal(eCompanyCd, selCspPostageCd, subtotal, ecKokyakuLoginDto.getKyaAddCd());
            //別途連絡
            } else if (HmConst.CONTACT_POSTAGE.equals(creditSettlePostageDto.getCspPostageKbn())) {

            	cspPostageContactFlg = true;
            }

            //送料無料の商品のみ
            int pfreeGdsCnt = 0;
            for (BuyGoodsDto buyGoodsDto : buyGoodsDtoItems) {
            	if (buyGoodsDto.isKgaPostageFreeFlg()) {
            		pfreeGdsCnt++;
            	}
			}
            if (buyGoodsDtoItems.size() == pfreeGdsCnt) {
            	cspPostage = null;
            	cspPostageFreeFlg = true;
            	cspPostageContactFlg = false;
            	ecstGdPostageFreeFlg = true;
            } else {
            	ecstGdPostageFreeFlg = false;
            }

    	}
    	//決済手数料
        creditSettleFeeDto = hmme00109Logic.getCreditSettleFeeDto(eCompanyCd, selCsfMethodCd);
        if (creditSettleFeeDto != null) {
            //決済方法名
            csfMethodName = creditSettleFeeDto.getCsfMethodName();

        	//備考
        	csfExceptionFlg = creditSettleFeeDto.isCsfExceptionFlg();
        	if (csfExceptionFlg) {
            	csfExceptionText = creditSettleFeeDto.getCsfExceptionText();
        	} else {
        		csfExceptionText = null;
        	}

            //手数料
            csfFee = null;
            csfFeeFreeFlg = false;
            //無料
            if (HmConst.FREE_FEE.equals(creditSettleFeeDto.getCsfFeeKbn())) {

            	csfFeeFreeFlg = true;
            //一律
            } else if (HmConst.UNIFORMLY_FEE.equals(creditSettleFeeDto.getCsfFeeKbn())) {

            	csfFee = creditSettleFeeDto.getCsfUniformlyFee();
            //範囲指定
            } else if (HmConst.RANGE_FEE.equals(creditSettleFeeDto.getCsfFeeKbn())) {

            	Integer amount = 0;
            	//手数料計算方法
            	//商品代金合計
            	if (HmConst.BY_SUB_TOTAL.equals(creditSettleFeeDto.getCsfCalculationKbn())) {

            		amount = subtotal;
            	//決済総額
            	} else if (HmConst.BY_AMOUNT.equals(creditSettleFeeDto.getCsfCalculationKbn())) {

            		amount = subtotal;
            		if (cspPostage != null) {
            			amount += cspPostage;
            		}
            	}
            	csfFee = hmme00109Logic.getFeeByAmount(eCompanyCd, creditSettleFeeDto.getCsfMethodCd(), amount);
            }
        }

        //合計
        total = subtotal;
        if (cspPostage != null) {
        	total += cspPostage;
        }
        if (csfFee != null) {
        	total += csfFee;
        }

    	//前回、非アクティブで登録した仮売上が残っていれば削除（決済代行から戻るボタンで戻ると前回の仮売上が残る）
    	if (ecKokyakuLoginDto.getOrderNo() != null) {
    		hmme00109Logic.deleteNotActive(eCompanyCd, eOfficeCd, ecKokyakuLoginDto.getOrderNo());
    	}

    	//備考を表示用に保存
    	ecstNotesEscape = ecstNotes;

    	// ベリトランスの支払方法設定があるとき、scriptタグ文字列を作成する
    	CreditSettleActingInfoVeritransDto csaivDto = hmme00109Logic.getCreditSettleActingInfoVeritransDto(eCompanyCd);
    	if (csaivDto != null) {
	    	veritransScriptTag = this.buildPopjsScriptTagVeritrans(csaivDto);
	    	if (GrStr.isBlank(veritransScriptTag)) {
	    	    // ベリトランスの支払方法設定がありながらタグ文字列が生成できない＝DB等環境設定不備あるいはバグがあるとみなす
	    	    throw new SRuntimeException("Eapp6050");
	    	}
    	}

    	// ROBOTPAYMENT 契約ID取得
    	CreditSettleActingInfoRobotPaymentDto csairDto = hmme00109Logic.getCreditSettleActingInfoRobotPaymentDto(eCompanyCd);
    	if (null != csairDto) {
    		aid = csairDto.getCsairpContractCode();
    	}
    	else {
    		aid = "none";
    	}

    	// ROBOTPAYMENT 3Dセキュア利用情報
    	if (null != csairDto) {
    		csairpUse3dsecure = csairDto.getCsairpUse3dsecure();
    	    HashMap<String, Integer> amTxSf = hmme00109Logic.getAmTxSf(this);
    	    this.am = amTxSf.get("am");
    	    this.tx = amTxSf.get("tx");
    	    this.sf = amTxSf.get("sf");
    	}

		return null;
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
	 * 前に戻るボタン処理
	 * @return
	 */
	public Class<?> doHmme00106() {

		return Hmme00106Page.class;
	}

	/**
	 * 注文を確定ボタン処理
	 * @return
	 * @throws SAXException
	 * @throws ParserConfigurationException
	 * @throws JDOMException
	 * @throws PublicKaiinNoLogicException
	 * @throws KeyStoreException
	 * @throws NoSuchAlgorithmException
	 * @throws UnrecoverableKeyException
	 * @throws KeyManagementException
	 */
	public Class<?> doDecision() throws IOException, SRuntimeException, ParserConfigurationException, SAXException, JDOMException, PublicKaiinNoLogicException, KeyManagementException, UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException {

		if(loginBtnDispOn) {
			hmme00109Logic.checkGuestInputItem(this);
		}

		//登録後にカゴを空にして戻るボタンで戻って再び注文
   		List<BuyGoodsDto> buyGoodsDtoList = getGoodsBasket();
		if (buyGoodsDtoList == null || buyGoodsDtoList.size() == 0) {
    		return Hmme00105Page.class;
		}

   		//注文番号（日時＋3ケタ乱数）
   		double i = Math.floor(Math.random() * (999 - 0 + 1)) + 0 ;
   		String d = GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + String.format("%1$03d", (int)i);

   		BigDecimal orderNo = new BigDecimal(d);

		//プレビュー時
		if (this.previewLayoutFlg) {

            //注文番号を保持
            ecKokyakuLoginDto.setOrderNo(orderNo);

            return Hmme00110Page.class;
		}

        if(option) {
        	KokyakuDto kokyakuDto = hmme00109Logic.registKokyakuData(this);
        	if (kokyakuDto != null) {
                //顧客コード
                this.getEcKokyakuLoginDto().setKokyakuCd(kokyakuDto.getKokyakuCd());
                //顧客会員番号
                this.getEcKokyakuLoginDto().setKyaKaiinNo(kokyakuDto.getKyaKaiinNo());
                kokyakuDto = null;
        	}
        }

		//仮売上登録（決済代行を挟むので、ここでは非アクティブで登録。完了画面でアクティブにする）
        hmme00109Logic.doInsert(this, orderNo);

        //注文番号を保持
        ecKokyakuLoginDto.setOrderNo(orderNo);

        //決済代行会社情報（ベリトランス）が登録されている
        CreditSettleActingInfoVeritransDto creditSettleActingInfoVeritransDto = hmme00109Logic.getCreditSettleActingInfoVeritransDto(eCompanyCd);
        if (null != creditSettleActingInfoVeritransDto) {
      	  	// クレジット（ベリトランス）決済
    		if (HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(creditSettleFeeDto.getCsfMethodCd())) {
    			// 価格の上限
    			if (total >= 99999999) {
    				throw new SRuntimeException("Eapp6047");
    			}

    			if (GrStr.isBlank(veritransScriptTag)) {
    				// initialize()で作成したscriptタグ文字列がなくなっている場合ベリトランス決済はできない
    				throw new SRuntimeException("Eapp6050");
    			}
    			ResultVeritransDto resultVeritransDto = hmme00109Logic.goJava8VeritransServer(this, orderNo);
    			if (null != resultVeritransDto && "success".equals(resultVeritransDto.getStatus())) {
    				paymentKey = resultVeritransDto.getPaymentKey();
        			return Hmme00119Page.class;
    			}
    			else {
    				return Hmme00109Page.class;
    			}
    			// goJava8VeritransServer() コール後はこのブロック内でreturnし、下には行かない（二重決済防止）
    		}
        }

        //決済代行会社情報（ROBOTPAYMENT）が登録されている
        CreditSettleActingInfoRobotPaymentDto creditSettleActingInfoRobotPaymentDto = hmme00109Logic.getCreditSettleActingInfoRobotPaymentDto(eCompanyCd);
        if (null != creditSettleActingInfoRobotPaymentDto && !GrStr.isBlank(creditSettleActingInfoRobotPaymentDto.getCsairpSettleUrl())) {
      	  	// クレジット（ROBOTPAYMENT）決済
    		if (HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(creditSettleFeeDto.getCsfMethodCd())) {
    			// 価格の上限
    			if (total > creditSettleActingInfoRobotPaymentDto.getUpperLimitTotalAmount()) {
    				List<Object> olist = new ArrayList<Object>();
    				olist.add(creditSettleActingInfoRobotPaymentDto.getUpperLimitTotalAmount().toString());
    				throw new SRuntimeException("Eapp6048", olist.toArray());
    			}
    			// 価格の下限
    			if (total < creditSettleActingInfoRobotPaymentDto.getLowerLimitTotalAmount()) {
    				List<Object> olist = new ArrayList<Object>();
    				olist.add(creditSettleActingInfoRobotPaymentDto.getLowerLimitTotalAmount().toString());
    				throw new SRuntimeException("Eapp6021", olist.toArray());
    			}

    			ResultRobotPaymentDto resultRobotPaymentDto = hmme00109Logic.goJava8RobotpaymentServer(this, orderNo);
    			if (null != resultRobotPaymentDto && "1".equals(resultRobotPaymentDto.getResultCode())) {
    				rstRobotPayment = resultRobotPaymentDto.getResultCode();
    				return Hmme00110Page.class;
    			}
    			else {
    				rstRobotPayment = resultRobotPaymentDto.getResultCode();
    				return null;
    			}
    			// goJava8RobotpaymentServer() コール後はこのブロック内でreturnし、下には行かない（二重決済防止）
    		}
        }

        //決済代行会社情報が登録されている
        CreditSettleActingInfoDto creditSettleActingInfoDto = hmme00109Logic.getCreditSettleActingInfoDto(eCompanyCd);
        if (creditSettleActingInfoDto != null && !GrStr.isBlank(creditSettleActingInfoDto.getCsaiSettleUrl())) {
    		//クレジット決済
    		if (HmConst.SETTLEMENT_CREDIT.equals(creditSettleFeeDto.getCsfMethodCd())) {

    			//価格の上限
    			if (total >= 500000) {
    				throw new SRuntimeException("Eapp6021");
    			}

    			ResultEpsilonDto resultEpsilonDto = hmme00109Logic.goJava8EpsilonServer(this, orderNo);
    			//カード決済画面へ遷移
    			if (!GrStr.isBlank(resultEpsilonDto.getRedirect())) {
        			response.sendRedirect(resultEpsilonDto.getRedirect());
        			this.facesContext.responseComplete();
        			return null;
    			}
    		}
        }

		return Hmme00110Page.class;
	}

	/**
	 * 決済手段がベリトランスのクレジット払いか
	 * @return ベリトランスのクレジット払いならtrue
	 */
	public Boolean isCsfMethodTypeVeritrans() {
		return HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(creditSettleFeeDto.getCsfMethodCd());
	}

	/**
	 * 決済手段がROBOTPAYMENTのクレジット払いか
	 * @return ROBOTPAYMENTのクレジット払いならtrue
	 */
	public Boolean isCsfMethodTypeRobotpayment() {
		return HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(creditSettleFeeDto.getCsfMethodCd());
	}

	/**
	 * 決済手段がEpsilonのクレジット払いあるいはカード以外の支払いか
	 * @return Epsilonのクレジット払いあるいはカード以外の支払いならtrue
	 */
	public Boolean isCsfMethodTypeEpsilonOrNotCreditCard() {
		return !isCsfMethodTypeVeritrans() && !isCsfMethodTypeRobotpayment()  ;
	}

	/**
	 * 商品サムネイル画像
	 * @return
	 */
	public String getthumbnailImageSrc() throws IOException {

		if (buyGoodsDtoItems != null) {
			return getGoodsThumbnailImageSrc(this, buyGoodsDtoItems.get(buyGoodsDtoIndex).getThumbnailImageUrl());
		}

		return null;
	}

	/**
	 * 単価×数量
	 * @return
	 */
	@NumberConverter(pattern="#,###")
	public Integer getAmountPrice() {

		if (buyGoodsDtoItems != null) {

			return buyGoodsDtoItems.get(buyGoodsDtoIndex).getAmount() * buyGoodsDtoItems.get(buyGoodsDtoIndex).getKgaGoodsPrice();
		} else {
			return null;
		}
	}

	/**
	 * 送料有無
	 * @return
	 */
	public boolean isNullCspPostage() {
		if (cspPostage == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 決済手数料有無
	 * @return
	 */
	public boolean isNullCsfFee() {
		if (csfFee == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ユーザが個人か否か
	 * @return
	 */
	public boolean isPersonal() {

		if (HmConst.KYA_KBN_KOJIN.equals(ecKokyakuLoginDto.getKyaKbn())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 備考の有無
	 * @return
	 */
	public boolean isNullEcstNotes() {
		if (GrStr.isBlank(ecstNotes)) {
			return true;
		} else {
			return false;
		}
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
	/**
	 * html側で一行表示する際の内側ループでオプションタイトル＆内容のリストを返す
	 * @return noteItems
	 */
	public List<BuyGoodsOptionDto> getNoteItems() {
		return buyGoodsDtoItems.get(buyGoodsDtoIndex).getNoteList();
	}

	/**
	 * ベリトランス 決済処理起動用scriptタグ文字列を作成する
	 * @param csaivDto
	 * @return scriptタグ文字列
	 */
	private String buildPopjsScriptTagVeritrans(CreditSettleActingInfoVeritransDto csaivDto) {
		if (null == csaivDto) {
			return null;
		}
		String tagTemplateStr = this.hmCommonLogic.getStrParam(csaivDto.getCompanyCd(), null, HmConst.COL_SCRIPTTAG_POPJS_VERITRANS);
		if (GrStr.isBlank(tagTemplateStr)) {
			return null;
		}
		String popjsUrl = this.hmCommonLogic.getStrParam(csaivDto.getCompanyCd(), null, HmConst.COL_POPJS_URL_VERITRANS);
		if (GrStr.isBlank(popjsUrl)) {
			return null;
		}
		if (GrStr.isBlank(csaivDto.getCsaivPopClientKey())) {
			return null;
		}
		String tagImage = tagTemplateStr.replace(HmConst.REPLACE_TGT_POPJS_URL, popjsUrl)
										.replace(HmConst.REPLACE_TGT_POP_CLIENT_KEY, csaivDto.getCsaivPopClientKey());
		return tagImage;
	}

}

