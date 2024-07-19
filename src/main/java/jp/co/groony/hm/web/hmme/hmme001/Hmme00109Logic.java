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
import java.util.Map;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.EntityUtils;
import org.jdom.JDOMException;
import org.seasar.framework.exception.SRuntimeException;
import org.xml.sax.SAXException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CreditSettleActingInfoDao;
import jp.co.groony.hm.dao.CreditSettleActingInfoVeritransDao;
import jp.co.groony.hm.dao.CreditSettleActingInfoRobotPaymentDao;
import jp.co.groony.hm.dao.CreditSettleFeeDao;
import jp.co.groony.hm.dao.CreditSettleFeeRangeDao;
import jp.co.groony.hm.dao.CreditSettlePostageAreaDao;
import jp.co.groony.hm.dao.CreditSettlePostageDao;
import jp.co.groony.hm.dao.CreditSettlePostageRangeAreaDao;
import jp.co.groony.hm.dao.CreditSettlePostageRangeDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDetailDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupLinkDao;
import jp.co.groony.hm.dto.CreditSettleActingInfoDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoVeritransDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoRobotPaymentDto;
import jp.co.groony.hm.dto.CreditSettleFeeDto;
import jp.co.groony.hm.dto.CreditSettlePostageDto;
import jp.co.groony.hm.dto.CreditSettlePostageRangeDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDetailDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.logic.PublicKaiinNoLogic;
import jp.co.groony.hm.logic.PublicKaiinNoLogic.PublicKaiinNoLogicException;
import jp.co.groony.hm.web.hmme.HmmeLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 *  ECサイト － 決済前確認画面 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00109Logic extends HmmeLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 顧客Dao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客グループ共通DAO
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;

	/**
	 * 顧客グループ共通DAO
	 */
	public KokyakuKanriGroupLinkDao kokyakuKanriGroupLinkDao;

	/**
	 * 販促ユーザDao
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * クレジット送料Dao
	 */
	public CreditSettlePostageDao creditSettlePostageDao;

	/**
	 * クレジット決済手数料Dao
	 */
	public CreditSettleFeeDao creditSettleFeeDao;

	/**
	 * クレジット：都道府県別の送料Dao
	 */
	public CreditSettlePostageAreaDao creditSettlePostageAreaDao;

	/**
	 * クレジット：商品金額別の送料Dao
	 */
	public CreditSettlePostageRangeDao creditSettlePostageRangeDao;

	/**
	 * クレジット決済手数料範囲指定Dao
	 */
	public CreditSettleFeeRangeDao creditSettleFeeRangeDao;

	/**
	 * ECサイトでの仮売上Dao
	 */
	public EcSalesTemporaryDao ecSalesTemporaryDao;

	/**
	 * ECサイトでの仮売上明細Dao
	 */
	public EcSalesTemporaryDetailDao ecSalesTemporaryDetailDao;

	/**
	 * クレジット決済画面への遷移情報
	 */
	public CreditSettleActingInfoDao creditSettleActingInfoDao;

	/**
	 * 商品金額別の都道府県別送料Dao
	 */
	public CreditSettlePostageRangeAreaDao creditSettlePostageRangeAreaDao;

	/**
	 * 公開会員番号ロジック
	 */
	public transient PublicKaiinNoLogic publicKaiinNoLogic;

	/**
	 * クレジット決済画面への遷移情報(ベリトランス)
	 */
	public CreditSettleActingInfoVeritransDao creditSettleActingInfoVeritransDao;

	/**
	 * クレジット決済画面への遷移情報(ROBOTPAYMENT)
	 */
	public CreditSettleActingInfoRobotPaymentDao creditSettleActingInfoRobotPaymentDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 決済代行会社情報
	 */
	public CreditSettleActingInfoDto getCreditSettleActingInfoDto(Integer companyCd) {
		return creditSettleActingInfoDao.selectById(companyCd);
	}

	/**
	 * 決済代行会社情報（ベリトランス）
	 */
	public CreditSettleActingInfoVeritransDto getCreditSettleActingInfoVeritransDto(Integer companyCd) {
		return creditSettleActingInfoVeritransDao.selectById(companyCd);
	}

	/**
	 * 決済代行会社情報（ROBOTPAYMENT）
	 */
	public CreditSettleActingInfoRobotPaymentDto getCreditSettleActingInfoRobotPaymentDto(Integer companyCd) {
		return creditSettleActingInfoRobotPaymentDao.selectById(companyCd);
	}

	/**
	 * 送料の取得
	 *
	 * @param companyCd
	 * @param cspPostageCd
	 * @return
	 */
	public CreditSettlePostageDto getCreditSettlePostageDto(Integer companyCd, Integer cspPostageCd) {

		return creditSettlePostageDao.selectById(companyCd, cspPostageCd);
	}

	/**
	 * クレジット決済手数料の取得
	 *
	 * @param csfMethodCd
	 * @return
	 */
	public CreditSettleFeeDto getCreditSettleFeeDto(Integer companyCd, String csfMethodCd) {

		return creditSettleFeeDao.selectByCompanyCdMethod(companyCd, csfMethodCd);
	}

	/**
	 * 都道府県別送料
	 *
	 * @param companyCd
	 * @param cspaPostageCd
	 * @param cspaAddCd
	 * @return
	 */
	public Integer getPostageByAddress(Integer companyCd, Integer cspaPostageCd, String cspaAddCd) {

		return creditSettlePostageAreaDao.selectCspaPostageByAddCd(companyCd, cspaPostageCd, cspaAddCd);
	}

	/**
	 * 商品合計金額別送料
	 *
	 * @param companyCd
	 * @param cspaPostageCd
	 * @param subtotal
	 * @return
	 */
	public Integer getPostageBySubtotal(Integer companyCd, Integer cspaPostageCd, Integer subtotal, String cspraAddCd) {

		CreditSettlePostageRangeDto creditSettlePostageRangeDto = creditSettlePostageRangeDao.selectCsprPostageBySubtotal(companyCd, cspaPostageCd, subtotal);

		//一律
		if ("0".equals(creditSettlePostageRangeDto.getCsprPostageKbn())) {
			return creditSettlePostageRangeDto.getCsprPostage();
		} else {

			return creditSettlePostageRangeAreaDao.selectPostageById(companyCd, cspaPostageCd, creditSettlePostageRangeDto.getCsprFromMoney(), cspraAddCd);

		}
	}

	/**
	 * 範囲指定決済手数料
	 *
	 * @param companyCd
	 * @param cspaPostageCd
	 * @param addCd
	 * @return
	 */
	public Integer getFeeByAmount(Integer companyCd, String csfrMethodCd, Integer amount) {

		return creditSettleFeeRangeDao.selectCsfrFeeByAmount(companyCd, csfrMethodCd, amount);
	}

	/**
	 * 仮売上の登録
	 *
	 * @param page
	 */
	public void doInsert(Hmme00109Page page, BigDecimal orderNo) throws IOException {

		//仮売上
		EcSalesTemporaryDto ecSalesTemporaryDto = new EcSalesTemporaryDto();

        ecSalesTemporaryDto.setCompanyCd(page.eCompanyCd);
        ecSalesTemporaryDto.setOfficeCd(page.eOfficeCd);

        //注文番号
        ecSalesTemporaryDto.setEcstNo(orderNo);

        //売上日付
        ecSalesTemporaryDto.setEcstSalesDate(GrDate.getSysTimestamp());
        //消費者区分
        ecSalesTemporaryDto.setEcstConsumerKbn(kokyakuDao.getConsumerKbn(page.getEcKokyakuLoginDto().getKyaNendai(), page.getEcKokyakuLoginDto().getKyaSex()));
        //顧客コード
        ecSalesTemporaryDto.setEcstKokyakuCd(page.getEcKokyakuLoginDto().getKokyakuCd());

        //個人
		if (HmConst.KYA_KBN_KOJIN.equals(page.getEcKokyakuLoginDto().getKyaKbn())) {
            //顧客名（性）
            ecSalesTemporaryDto.setEcstKyaNameSei(page.getEcKokyakuLoginDto().getKyaNameSei());
            //顧客名（名）
            ecSalesTemporaryDto.setEcstKyaNameMei(page.getEcKokyakuLoginDto().getKyaNameMei());

        //企業
		} else {
            //社名
            ecSalesTemporaryDto.setEcstKyaNameSei(page.getEcKokyakuLoginDto().getKyaName());
            //顧客名（名）
            ecSalesTemporaryDto.setEcstKyaNameMei("");
		}
        //顧客名フリガナ
        ecSalesTemporaryDto.setEcstKyaFurigana(page.getEcKokyakuLoginDto().getKyaFurigana());
        //顧客会員番号
        ecSalesTemporaryDto.setEcstKaiinNo(page.getEcKokyakuLoginDto().getKyaKaiinNo());
        //顧客メールアドレス
        ecSalesTemporaryDto.setEcstKyaMailAddress(page.getEcKokyakuLoginDto().getKyaMailAddress());
        //顧客電話番号
        ecSalesTemporaryDto.setEcstKyaTel1(page.getEcKokyakuLoginDto().getKyaTel1());
        //顧客携帯電話番号
        ecSalesTemporaryDto.setEcstKyaMTel1(page.getEcKokyakuLoginDto().getKyaMTel1());
        //顧客都道府県コード
        ecSalesTemporaryDto.setEcstKyaAddCd(page.getEcKokyakuLoginDto().getKyaAddCd());
        //顧客郵便番号
        ecSalesTemporaryDto.setEcstKyaPostNo1(page.getEcKokyakuLoginDto().getKyaPostNo1());
        //顧客住所１
        ecSalesTemporaryDto.setEcstKyaAddress1(page.getEcKokyakuLoginDto().getKyaAddress1());
        //顧客住所２
        ecSalesTemporaryDto.setEcstKyaAddress2(page.getEcKokyakuLoginDto().getKyaAddress2());
        //顧客住所３
        ecSalesTemporaryDto.setEcstKyaAddress3(page.getEcKokyakuLoginDto().getKyaAddress3());
        //顧客担当者コード
        ecSalesTemporaryDto.setEcstKyaTantouCd(page.getEcKokyakuLoginDto().getKyaTantouCd());
        //顧客担当者名
        if (!GrStr.isBlank(page.getEcKokyakuLoginDto().getKyaTantouCd())) {
        	HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(page.eCompanyCd, page.getEcKokyakuLoginDto().getKyaTantouCd());
        	if (hansokuUserDto != null) {
        		ecSalesTemporaryDto.setEcstKyaTantouName(hansokuUserDto.getHaUserName());
        	}
        }
        //商品合計金額
        ecSalesTemporaryDto.setEcstSubtotal(page.subtotal);
        //決済総額
        ecSalesTemporaryDto.setEcstTotal(page.total);
        //決済手数料
        if (page.csfFee != null) {
        	ecSalesTemporaryDto.setEcstFee(page.csfFee);
        } else {
        	ecSalesTemporaryDto.setEcstFee(0);
        }
        //送料
        if (page.cspPostage != null) {
        	ecSalesTemporaryDto.setEcstPostage(page.cspPostage);
        } else {
        	ecSalesTemporaryDto.setEcstPostage(0);
        }
        //決済方法コード
        ecSalesTemporaryDto.setEcstMethodCd(page.creditSettleFeeDto.getCsfMethodCd());
        //決済方法名
        ecSalesTemporaryDto.setEcstMethodName(page.creditSettleFeeDto.getCsfMethodName());
        //配送会社コード
        ecSalesTemporaryDto.setEcstPostageCd(page.creditSettlePostageDto.getCspPostageCd());
        //配送会社名
        ecSalesTemporaryDto.setCspDeliveryCompanyName(page.creditSettlePostageDto.getCspDeliveryCompanyName());
        //状態
        //クレジットカードの場合
        if (HmConst.SETTLEMENT_CREDIT.equals(page.creditSettleFeeDto.getCsfMethodCd())
        		|| HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(page.creditSettleFeeDto.getCsfMethodCd())
        		|| HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(page.creditSettleFeeDto.getCsfMethodCd())) {
        	//未決済
        	ecSalesTemporaryDto.setEcstStatus(HmConst.NOT_CREDIT_COMPLETE);

        //クレジットカード以外の場合
        } else {
        	//未入金
        	ecSalesTemporaryDto.setEcstStatus(HmConst.NOT_MONEY_RECEIVED);
        }

        //決済手数料区分
        ecSalesTemporaryDto.setEcstFeeKbn(page.creditSettleFeeDto.getCsfFeeKbn());
        //送料区分
        ecSalesTemporaryDto.setEcstPostageKbn(page.creditSettlePostageDto.getCspPostageKbn());
        //全ての商品が送料無料ならばtrue
        ecSalesTemporaryDto.setEcstGdPostageFreeFlg(page.ecstGdPostageFreeFlg);

        //非アクティブ
        ecSalesTemporaryDto.setEcstActiveFlg(false);

        //備考
        ecSalesTemporaryDto.setEcstNotes(page.ecstNotes);

        // 消費税の計算 /////////////////////////////
        ecSalesTemporaryDto.setEcstConsumptionTax(calculateConsumptionTax(page));

        ecSalesTemporaryDao.insert(ecSalesTemporaryDto);

        // 商品IDでソートも不要
//        //商品IDでソート
//        final class NowBuyGoodsDtoComparator implements Comparator<BuyGoodsDto>{
//			@Override
//			public int compare(BuyGoodsDto arg0, BuyGoodsDto arg1) {
//				return arg0.getGdsGoodsId().compareTo(arg1.getGdsGoodsId());
//			}
//
//        }
//        Collections.sort(page.buyGoodsDtoItems, new NowBuyGoodsDtoComparator());

        //仮売上明細
        int seq = 0;
        for (BuyGoodsDto buyGoodsDto : page.buyGoodsDtoItems) {

        	EcSalesTemporaryDetailDto ecSalesTemporaryDetailDto = new EcSalesTemporaryDetailDto();
			ecSalesTemporaryDetailDto.setCompanyCd(page.eCompanyCd);
			ecSalesTemporaryDetailDto.setOfficeCd(page.eOfficeCd);
			// 仮売上コード
			ecSalesTemporaryDetailDto.setEcstNo(orderNo);
			// 仮売上コード明細番号
			ecSalesTemporaryDetailDto.setEcstNoSeq(BigDecimal.valueOf(++seq));
			// 商品ID
			ecSalesTemporaryDetailDto.setEcstdGoodsId(buyGoodsDto.getGdsGoodsId());
			// 商品名
			ecSalesTemporaryDetailDto.setEcstdGoodsName(buyGoodsDto.getGdsGoodsName());
			// 商品グループ
			ecSalesTemporaryDetailDto.setEcstdGoodsGroup(buyGoodsDto.getGdsGoodsGroup());
			// 商品グループ名
			ecSalesTemporaryDetailDto.setEcstdGoodsGroupName(buyGoodsDto.getGdsGoodsGroupName());
			// 数量
			ecSalesTemporaryDetailDto.setEcstdAmount(buyGoodsDto.getAmount());
			// 商品単価
			ecSalesTemporaryDetailDto.setEcstdGoodsPrice(buyGoodsDto.getKgaGoodsPrice());
			// 合計金額
			ecSalesTemporaryDetailDto.setEcstdGoodsTotal(buyGoodsDto.getAmount() * buyGoodsDto.getKgaGoodsPrice());
			// 送料無料
			ecSalesTemporaryDetailDto.setEcstdPostageFreeFlg(buyGoodsDto.isKgaPostageFreeFlg());
			// 備考
			ecSalesTemporaryDetailDto.setEcstdNotes(buyGoodsDto.getNotes());
			// 公開商品コード
			ecSalesTemporaryDetailDto.setEcstdPublicGoodsCd(buyGoodsDto.getGdsPublicGoodsCd());
			// 消費税率
			ecSalesTemporaryDetailDto.setEcstdConsumptionTaxRate(buyGoodsDto.getConsumptionTaxRate());
			// 消費税対象額
			ecSalesTemporaryDetailDto.setEcstdConsumptionTaxPrice(buyGoodsDto.getConsumptionTaxPrice());
			// 消費税額
			ecSalesTemporaryDetailDto.setEcstdConsumptionTax(buyGoodsDto.getConsumptionTax());
			// 税区分
			ecSalesTemporaryDetailDto.setEcstdConsumptionTaxKbn(buyGoodsDto.getConsumptionTaxKbn());

			ecSalesTemporaryDetailDao.insert(ecSalesTemporaryDetailDto);
		}
	}

	/**
	 * イプシロンに問い合わせて、決済画面のURLを取得
	 * TLS1.2対応
	 * java8のサーバ経由でイプシロンへ問い合わせる
	 *
	 * @throws IOException
	 * @throws ParserConfigurationException
	 * @throws SAXException
	 * @throws JDOMException
	 * @throws KeyStoreException
	 * @throws NoSuchAlgorithmException
	 * @throws UnrecoverableKeyException
	 * @throws KeyManagementException
	 */
	public ResultEpsilonDto goJava8EpsilonServer(Hmme00109Page page, BigDecimal orderNo) throws IOException, ParserConfigurationException, SAXException, JDOMException, KeyManagementException, UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException {

        DefaultHttpClient httpclient = null;
        HttpPost post = null;
        HttpEntity entity = null;

        String resultStr = "";

        CreditSettleActingInfoDto creditSettleActingInfoDto = creditSettleActingInfoDao.selectById(page.eCompanyCd);

        try {

        	httpclient = new DefaultHttpClient();

			HttpParams httpParams = httpclient.getParams();
			//接続確立のタイムアウトを設定（単位：ms）
			HttpConnectionParams.setConnectionTimeout(httpParams, 500*1000);
			//接続後のタイムアウトを設定（単位：ms）
			HttpConnectionParams.setSoTimeout(httpParams, 500*1000);

			//java8のサーバ
			ParamMastDto paramMastDto = this.hmCommonLogic.getParam("ec.epsilon.pk.url");
			post = new HttpPost(paramMastDto.getParamValue());

	    	ArrayList<NameValuePair> params = new ArrayList<NameValuePair>();

	    	//イプシロンURL
            params.add(new BasicNameValuePair("csai_settle_url", creditSettleActingInfoDto.getCsaiSettleUrl()));
            //イプシロン契約コード
            params.add(new BasicNameValuePair("contract_code", creditSettleActingInfoDto.getCsaiContractCode()));

            //会社コード/店舗コード/顧客コード（決済画面から戻った時にセッションが切れ、これらの情報が取れなくなるので、ここに入れて決済画面の戻りで受け取る）
            params.add(new BasicNameValuePair("user_id", page.eCompanyCd + "/" + page.eOfficeCd + "/" + page.getEcKokyakuLoginDto().getKokyakuCd()));

            String userName = "";
    		if (HmConst.KYA_KBN_KOJIN.equals(page.getEcKokyakuLoginDto().getKyaKbn())) {
    			userName = page.getEcKokyakuLoginDto().getKyaNameSei() + " " + page.getEcKokyakuLoginDto().getKyaNameMei();
    		//企業
    		} else {
    			userName = page.getEcKokyakuLoginDto().getKyaName();
    		}
    		if (userName.length() > 32) {
    			params.add(new BasicNameValuePair("user_name", userName.substring(0, 32)));
    		} else {
    			params.add(new BasicNameValuePair("user_name", userName));
    		}

            params.add(new BasicNameValuePair("user_mail_add", page.getEcKokyakuLoginDto().getKyaMailAddress()));

            String itemCode = "";
            String itemName = "";
            for (BuyGoodsDto buyGoodsDto : page.buyGoodsDtoItems) {
				itemCode += buyGoodsDto.getGdsGoodsId() + "/";
				itemName += buyGoodsDto.getGdsGoodsName() + "/";
			}
            itemCode = itemCode.substring(0, itemCode.lastIndexOf("/"));
            itemName = itemName.substring(0, itemName.lastIndexOf("/"));

            if (itemCode.length() > 64) {
            	params.add(new BasicNameValuePair("item_code", itemCode.substring(0, 64)));
            } else {
            	params.add(new BasicNameValuePair("item_code", itemCode));
            }
            if (itemName.length() > 32) {
            	params.add(new BasicNameValuePair("item_name", itemName.substring(0, 32)));
            } else {
            	params.add(new BasicNameValuePair("item_name", itemName));
            }
            params.add(new BasicNameValuePair("order_number", orderNo.toString()));
            params.add(new BasicNameValuePair("st_code", "10000-0000-00000-00000-00000-00000-00000"));

            params.add(new BasicNameValuePair("mission_code", "1"));
            params.add(new BasicNameValuePair("item_price", page.total.toString()));
            params.add(new BasicNameValuePair("process_code", "1"));
            params.add(new BasicNameValuePair("xml", "1"));

            // 3Dセキュア
            if (true == creditSettleActingInfoDto.getCsaiUse3dsecure()) {
            	String tds_flag = creditSettleActingInfoDto.getCsai3dsecureVersion();
            	if (null != tds_flag && false == tds_flag.isEmpty()) {
            		params.add(new BasicNameValuePair("tds_flag", tds_flag));
            	}
            }
            // CGIバージョン
            params.add(new BasicNameValuePair("version", "1"));

	    	post.setEntity(new UrlEncodedFormEntity(params, "EUC-JP"));

	    	HttpResponse response = null;
	    	try {
	    		response = httpclient.execute(post);
	    	} catch (Exception e) {
	    		//java8サーバ接続エラー
    			List<Object> olist = new ArrayList<Object>();
    			olist.add("PK");
    			throw new SRuntimeException("Eapp6023", olist.toArray());
			}

            if(response.getStatusLine().getStatusCode() != 200 ){
    			List<Object> olist = new ArrayList<Object>();
    			olist.add("PK");
    			throw new SRuntimeException("Eapp6022", olist.toArray());
            }

            entity = response.getEntity();
            if (entity != null) {

            	resultStr = EntityUtils.toString(entity);

                EntityUtils.consume(entity);
                post.abort();
            }

        }finally {
            httpclient.getConnectionManager().shutdown();
        }

        //結果の戻り無し
        if (GrStr.isBlank(resultStr)) {
			throw new SRuntimeException("Eapp6045");
        }

		//java8サーバからの戻り
		HashMap<String, Object> map = JSON.decode( resultStr );
		if (map == null) {
			throw new SRuntimeException("Eapp6045");
		}

		if (map.get("local-err-goEpsilon") != null) {

			String localErrGoEpsilon = (String)map.get("local-err-goEpsilon");

			if ("1".equals(localErrGoEpsilon)) {

				//代行会社への接続エラー
    			List<Object> olist = new ArrayList<Object>();
    			olist.add("epsilon");
    			throw new SRuntimeException("Eapp6023", olist.toArray());

			} else if ("2".equals(localErrGoEpsilon)) {
				//status != 200
    			List<Object> olist = new ArrayList<Object>();
    			olist.add("epsilon");
    			throw new SRuntimeException("Eapp6022", olist.toArray());
			}
		}

		//java8サーバでエラー有り
		if (map.get("local-err-prerender") != null) {

			//処理中にException発生
			String localErrPrerender = (String)map.get("local-err-prerender");
			page.logger.error(localErrPrerender);

			List<Object> olist = new ArrayList<Object>();
			olist.add("PK-prerender");
			throw new SRuntimeException("Eapp6023", olist.toArray());
		}

        //イプシロンからの戻り
        ResultEpsilonDto resultEpsilonDto = new ResultEpsilonDto();
		if (map.get("result") != null) {
			resultEpsilonDto.setResult((String)map.get("result"));
		}
		if (map.get("err_code") != null) {
			resultEpsilonDto.setErrCode((String)map.get("err_code"));
		}
		if (map.get("err_detail") != null) {
			resultEpsilonDto.setErrDetail((String)map.get("err_detail"));
		}
		if (map.get("memo1") != null) {
			resultEpsilonDto.setMemo1((String)map.get("memo1"));
		}
		if (map.get("memo2") != null) {
			resultEpsilonDto.setMemo2((String)map.get("memo2"));
		}
		if (map.get("redirect") != null) {
			resultEpsilonDto.setRedirect((String)map.get("redirect"));
		}

        //イプシロンからの戻りがエラー
        if (GrStr.isBlank(resultEpsilonDto.getResult()) || "0".equals(resultEpsilonDto.getResult())) {

			List<Object> olist = new ArrayList<Object>();
			olist.add("err_code=" + resultEpsilonDto.getErrCode() + ":err_detail=" + resultEpsilonDto.getErrDetail());
			throw new SRuntimeException("Eapp6020", olist.toArray());
        }

        return resultEpsilonDto;
	}

	/**
	 * ベリトランスからpayment_keyを取得する
	 * @throws IOException
	 * @return ベリトランスのpayment key取得戻り値Dto
	 */
	public ResultVeritransDto goJava8VeritransServer(Hmme00109Page page, BigDecimal orderNo) throws IOException {

        DefaultHttpClient httpclient = null;
        HttpPost post = null;
        HttpEntity entity = null;

        String resultStr = "";

        CreditSettleActingInfoVeritransDto creditSettleActingInfoVeritransDto = creditSettleActingInfoVeritransDao.selectById(page.eCompanyCd);
		ResultVeritransDto resultVeritransDto = new ResultVeritransDto();

        try {

	    	httpclient = new DefaultHttpClient();

			HttpParams httpParams = httpclient.getParams();
			//接続確立のタイムアウトを設定（単位：ms）
			HttpConnectionParams.setConnectionTimeout(httpParams, 500*1000);
			//接続後のタイムアウトを設定（単位：ms）
			HttpConnectionParams.setSoTimeout(httpParams, 500*1000);

			// java8サーバ
			ParamMastDto paramMastDto = this.hmCommonLogic.getParam("ec.veritrans.pk.url");
			post = new HttpPost(paramMastDto.getParamValue());
			post.setHeader("Content-Type", "application/json; charset=UTF-8");

			HashMap<String, String> params = new HashMap<String, String>();

	    	// ベリトランスURL
	        params.put("csaiv_settle_url", this.hmCommonLogic.getStrParam(page.eCompanyCd, null, HmConst.COL_SETTLE_URL_VERITRANS));
	        // ベリトランスPOP_SERVER_KEY
	        params.put("pop_server_key", creditSettleActingInfoVeritransDto.getCsaivPopServerKey());
	        // POP_CLIENT_KEYはpayment_key取得後に使うのでここでは渡さない

	        // ダミーフラグ（hmmnから設定可能にするためc_param_mastに持つ）
	        String dummyFlag = this.hmCommonLogic.getStrParam(page.eCompanyCd, null, HmConst.POWEREC_VERITRANS_DUMMY_PAYMENT_ONLY);
	        if (null != dummyFlag && HmConst.PARAM_ON.equals(dummyFlag)) { // 2024-02-19 他パラメータに合わせ”on”で有効になるよう仕様変更
	        	params.put("dummy", "true");
	        } else {
	        	params.put("dummy", "false");
	        }

	        // 取引ID ("会社コード-店舗コード-顧客コード-yymmddhhmissSSSddd") 取引毎に一意とする
	        // （決済画面から戻った時にセッションが切れ、これらの情報が取れなくなるので、ここに入れて決済画面の戻りで受け取る）
	        String kokyakuCd;
	        if (null == page.getEcKokyakuLoginDto().getKokyakuCd()) {
	        	kokyakuCd = "guestcustomer";
	        }
	        else {
	        	kokyakuCd = page.getEcKokyakuLoginDto().getKokyakuCd().toString();
	        }
	        params.put("order_id",
	        		page.eCompanyCd.toString() + "-" +
	        		page.eOfficeCd.toString() + "-" +
	        		kokyakuCd + "-" +
	        		orderNo.toString());

	        // 消費者様名
	        String userName = "";
			if (HmConst.KYA_KBN_KOJIN.equals(page.getEcKokyakuLoginDto().getKyaKbn())) {
				// 個人
				userName = page.getEcKokyakuLoginDto().getKyaNameSei() + " " + page.getEcKokyakuLoginDto().getKyaNameMei();
			} else {
				// 企業
				userName = page.getEcKokyakuLoginDto().getKyaName();
			}
			if (userName.length() > 256) {
				params.put("customer_name", userName.substring(0, 256));
			} else {
				params.put("customer_name", userName);
			}

			// 消費者様メールアドレス
			String emailAddress = page.getEcKokyakuLoginDto().getKyaMailAddress();
			if (emailAddress.length() > 256) {
				params.put("customer_email_address", emailAddress.substring(0, 256));
			} else {
				params.put("customer_email_address", emailAddress);
			}

	        // 商品情報
			// ベリトランスは、総額と、単価ｘ個数＋送料を比較している（不一致だとエラーが返る）
			// 手数料がかかる場合品目の一つとして入れておかなければならない
	        List<BuyGoodsDto> buyGoodsDtoForRequest = new ArrayList<BuyGoodsDto>();
	        buyGoodsDtoForRequest.addAll(page.buyGoodsDtoItems);
	        if (false == page.isNullCsfFee() && false == page.csfFeeFreeFlg && page.csfFee > 0) {
	        	// 手数料が発生する場合、手数料を1品目として商品一覧に追加する
	        	BuyGoodsDto csfFee = new BuyGoodsDto();
	        	csfFee.setGdsGoodsId("csfFee");
	        	csfFee.setGdsGoodsName("手数料");
	        	csfFee.setKgaGoodsPrice(page.csfFee);
	        	csfFee.setAmount(1);
	        	buyGoodsDtoForRequest.add(csfFee);
	        }
	        StringBuilder items = new StringBuilder();
	        items.append("[ ");
	        String comma = "";	// 1要素目は付加しない
	        for (BuyGoodsDto buyGoodsDto : buyGoodsDtoForRequest) {
	        	// items: [ {id: , name: , price: , quantity: }, ... ] のJSONイメージを作成する
	        	String item =
	        			"{ \"id\": \"" + buyGoodsDto.getGdsGoodsId() + "\"" +
	        			", \"name\": \"" + buyGoodsDto.getGdsGoodsName() + "\"" +
	        			", \"price\": \"" + buyGoodsDto.getKgaGoodsPrice().toString() + "\"" +
	        			", \"quantity\": \"" + buyGoodsDto.getAmount().toString() + "\" }";
	        	items.append(comma + item);
	        	comma = ", ";	// 2要素目からコンマを付加する
			}
	        items.append(" ]");
	    	params.put("items", items.toString());

	        // 利用可能な決済方法
	        params.put("enabled_payment_types", "[\"" + "card" + "\"]");

	        // 送料を含む合計金額
	        params.put("gross_amount", page.total.toString());

	        // 送料
	        if (false == page.cspPostageFreeFlg && null != page.cspPostage) {
	        	params.put("shipping_amount", page.cspPostage.toString());
	        } else {
	        	params.put("shipping_amount", "0");
	        }

	        // 3Dセキュア
	        String csaivUse3dsecure = creditSettleActingInfoVeritransDto.getCsaivUse3dsecure().toString(); // non null
	        String csaiv3dsecureVersion = creditSettleActingInfoVeritransDto.getCsaiv3dsecureVersion();
	        StringBuilder card = new StringBuilder();
	        card.append("{ ");
	        card.append("\"mpi\": \"" + csaivUse3dsecure + "\"");
	        if (null != csaiv3dsecureVersion) {
	        	card.append(", \"3ds_version\": \"" + csaiv3dsecureVersion + "\"");
	        }

	        // 2024-08-12から本適用される必須パラメータ(メールアドレス、電話番号、携帯電話番号いずれか1つ)
	        // ※2024-06-26からリクエストに設定可能、最低1つ存在することはHmma00106.doHmme00109()でチェック済み
	        if (!GrStr.isBlank(page.kyaMailAddress)) {
	        	String trimmedEmailAddress = page.kyaMailAddress.substring(0, Math.min(page.kyaMailAddress.length(), 254));
	        	card.append(", \"cardholderEmail\": \"" + trimmedEmailAddress + "\"");
	        }
        	if (!GrStr.isBlank(page.kyaTel1)) {
        		String trimmedKyaTel1 = page.kyaTel1.replaceAll("\\D", "");		// 数字のみに絞る
        		trimmedKyaTel1 = trimmedKyaTel1.substring(0, Math.min(trimmedKyaTel1.length(), 15)); 	// 15文字以内
	        	card.append(", \"cardholderHomePhoneNumber\": \"" + trimmedKyaTel1 + "\"");
	        }
        	if (!GrStr.isBlank(page.kyaMTel1)) {
        		String trimmedKyaMTel1 = page.kyaMTel1.replaceAll("\\D", "");	// 数字のみに絞る
        		trimmedKyaMTel1 = trimmedKyaMTel1.substring(0, Math.min(trimmedKyaMTel1.length(), 15));	// 15文字以内
	        	card.append(", \"cardholderMobilePhoneNumber\": \"" + trimmedKyaMTel1 + "\"");
	        }
        	// 職場電話番号 cardholderWorkPhoneNumber は対応するデータが画面にないため設定しない

	        card.append(" }");
	        params.put("card", card.toString());

	        String strRequestJson = JSON.encode(params);
	        post.setEntity(new StringEntity(strRequestJson, ContentType.APPLICATION_JSON));

	    	HttpResponse response = null;
	    	try {
	    		response = httpclient.execute(post);
	    	} catch (Exception e) {
	    		//java8サーバ接続エラー
				List<Object> olist = new ArrayList<Object>();
				olist.add("PK");
				throw new SRuntimeException("Eapp6023", olist.toArray());
			}

	        if(response.getStatusLine().getStatusCode() != 200 ){
				List<Object> olist = new ArrayList<Object>();
				olist.add("PK");
				throw new SRuntimeException("Eapp6022", olist.toArray());
	        }

	        entity = response.getEntity();
	        if (entity != null) {

	        	resultStr = EntityUtils.toString(entity);

	            EntityUtils.consume(entity);
	            post.abort();
	        }

	    } finally {
	        httpclient.getConnectionManager().shutdown();
	    }

	    //結果の戻り無し
	    if (GrStr.isBlank(resultStr)) {
			throw new SRuntimeException("Eapp6045");
	    }

		//java8サーバからの戻り
		HashMap<String, Object> map = JSON.decode( resultStr );
		if (map == null) {
			throw new SRuntimeException("Eapp6045");
		}

		if (map.get("local-err-goVeritrans") != null) {

			String localErrGoVeritrans = (String)map.get("local-err-goVeritrans");

			if ("1".equals(localErrGoVeritrans)) {

				//代行会社への接続エラー
				List<Object> olist = new ArrayList<Object>();
				olist.add("veritrans");
				throw new SRuntimeException("Eapp6023", olist.toArray());

			} else if ("2".equals(localErrGoVeritrans)) {
				//status != 200
				List<Object> olist = new ArrayList<Object>();
				String errmsg = map.get("result_code") + ":" + map.get("message") + ":";
				olist.add(errmsg);
				throw new SRuntimeException("Eapp6022", olist.toArray());
			}
		}

		//java8サーバでエラー有り
		if (map.get("local-err-prerender") != null) {

			//処理中にException発生
			String localErrPrerender = (String)map.get("local-err-prerender");
			Hmme00109Page.logger.error(localErrPrerender);

			List<Object> olist = new ArrayList<Object>();
			olist.add("PK-prerender");
			throw new SRuntimeException("Eapp6023", olist.toArray());
		}

	    //ベリトランスからの戻り
		if (map.get("payment_key") != null) {
			resultVeritransDto.setPaymentKey((String)map.get("payment_key"));
		}
		if (map.get("result_code") != null) {
			resultVeritransDto.setResultCode((String)map.get("result_code"));
		}
		if (map.get("status") != null) {
			resultVeritransDto.setStatus((String)map.get("status"));
		}
		if (map.get("message") != null) {
			resultVeritransDto.setMessage((String)map.get("message"));
		}
		if (map.get("payment_key_expiry_time") != null) {
			resultVeritransDto.setPaymentKeyExpiryTime((String)map.get("payment_key_expiry_time"));
		}
		if (map.get("http_response_code") != null) {
			resultVeritransDto.setHttpResponceCode(Integer.valueOf((String)map.get("http_response_code")));
		}

	    //ベリトランスからの戻りがエラー
	    if (GrStr.isBlank(resultVeritransDto.getStatus()) || "failure".equals(resultVeritransDto.getStatus())) {

			List<Object> olist = new ArrayList<Object>();
			olist.add("result_code=" + resultVeritransDto.getResultCode() + ":message=" + resultVeritransDto.getMessage());
			throw new SRuntimeException("Eapp6046", olist.toArray());
	    }

		return resultVeritransDto;
	}


	/**
	 * RobotPaymentで決済を行う
	 * @throws IOException
	 * @return ROBOTPAYMENTのpayment key取得戻り値Dto
	 */

	public ResultRobotPaymentDto goJava8RobotpaymentServer(Hmme00109Page page, BigDecimal orderNo) throws IOException,KeyManagementException,NoSuchAlgorithmException {

        DefaultHttpClient httpclient = null;
        HttpPost post = null;
        HttpEntity entity = null;

        String resultStr = "";

        CreditSettleActingInfoRobotPaymentDto creditSettleActingInfoRobotPaymentDto = creditSettleActingInfoRobotPaymentDao.selectById(page.eCompanyCd);
		ResultRobotPaymentDto resultRobotPaymentDto = new ResultRobotPaymentDto();

        try {

	    	httpclient = new DefaultHttpClient();

			// java8サーバ
			ParamMastDto paramMastDto = this.hmCommonLogic.getParam("ec.robotpayment.pk.url");
			post = new HttpPost(paramMastDto.getParamValue());
			post.setHeader("Content-Type", "application/json; charset=UTF-8");

			HashMap<String, String> params = new HashMap<String, String>();

			params.put("robot_settle_url",creditSettleActingInfoRobotPaymentDto.getCsairpSettleUrl());
			// 契約
			params.put("aid", creditSettleActingInfoRobotPaymentDto.getCsairpContractCode());
			// ジョブタイプ
			params.put("jb", "CAPTURE");

			// 結果取得タイプ
			params.put("rt", "1");

			// 店舗オーダー番号
			params.put("cod", orderNo.toString());

			// トークン情報
			params.put("tkn", page.tkn);

	        //顧客電話番号
			if( page.getEcKokyakuLoginDto().getKyaTel1() != null ) {
				params.put("pn", page.getEcKokyakuLoginDto().getKyaTel1().replaceAll("[^0-9]", ""));
			}
			//顧客e-mail
			if( page.getEcKokyakuLoginDto().getKyaMailAddress() != null ) {
				params.put("em", page.getEcKokyakuLoginDto().getKyaMailAddress());
			}

			HashMap<String, Integer> amTxSf = this.getAmTxSf(page);
			params.put("am", amTxSf.get("am").toString());
			params.put("tx", amTxSf.get("tx").toString());
			params.put("sf", amTxSf.get("sf").toString());

	        String strRequestJson = JSON.encode(params);
	        post.setEntity(new StringEntity(strRequestJson, ContentType.APPLICATION_JSON));
	    	HttpResponse response = null;
	    	try {
	    		response = httpclient.execute(post);
	    	} catch (Exception e) {
	    		//java8サーバ接続エラー
				List<Object> olist = new ArrayList<Object>();
				olist.add("PK");
				throw new SRuntimeException("Eapp6023", olist.toArray());
			}

	        if(response.getStatusLine().getStatusCode() != 200 ){
				List<Object> olist = new ArrayList<Object>();
				olist.add("PK");
				throw new SRuntimeException("Eapp6022", olist.toArray());
	        }

	        entity = response.getEntity();
	        if (entity != null) {

	        	resultStr = EntityUtils.toString(entity);

	            EntityUtils.consume(entity);
	            post.abort();
	        }

	    } finally {
	        httpclient.getConnectionManager().shutdown();
	    }

	    //結果の戻り無し
	    if (GrStr.isBlank(resultStr)) {
			throw new SRuntimeException("Eapp6045");
	    }

		//java8サーバからの戻り
		HashMap<String, Object> map = JSON.decode( resultStr );
		if (map == null) {
			throw new SRuntimeException("Eapp6045");
		}

		if (map.get("local-err-goRobotPayment") != null) {

			String localErrGoRobotPayment = (String)map.get("local-err-goRobotPayment");

			if ("1".equals(localErrGoRobotPayment)) {

				//代行会社への接続エラー
				List<Object> olist = new ArrayList<Object>();
				olist.add("robotpayment");
				throw new SRuntimeException("Eapp6023", olist.toArray());

			} else if ("2".equals(localErrGoRobotPayment)) {
				//status != 200
				List<Object> olist = new ArrayList<Object>();
				olist.add("robotpayment");
				throw new SRuntimeException("Eapp6022", olist.toArray());
			}
		}

		//java8サーバでエラー有り
		if (map.get("local-err-prerender") != null) {

			//処理中にException発生
			String localErrPrerender = (String)map.get("local-err-prerender");
			Hmme00109Page.logger.error(localErrPrerender);

			List<Object> olist = new ArrayList<Object>();
			olist.add("PK-prerender");
			throw new SRuntimeException("Eapp6023", olist.toArray());
		}

	    //ROBOTPAYMENTからの戻り
		if (map.get("gid") != null) {
			resultRobotPaymentDto.setPaymentNumber((String)map.get("gid"));
		}
		if (map.get("rst") != null) {
			resultRobotPaymentDto.setResultCode((String)map.get("rst"));
		}
		if (map.get("ap") != null) {
			resultRobotPaymentDto.setApprovalNumber((String)map.get("ap"));
		}
		if (map.get("ec") != null) {
			resultRobotPaymentDto.setErrorCode((String)map.get("ec"));
		}
		if (map.get("god") != null) {
			resultRobotPaymentDto.setOrderCode((String)map.get("god"));
		}
		if (map.get("cod") != null) {
			resultRobotPaymentDto.setOrderNumber((String)map.get("cod"));
		}
		if (map.get("am") != null) {
			resultRobotPaymentDto.setSettlementAamount((String)map.get("am"));
		}
		if (map.get("tx") != null) {
			resultRobotPaymentDto.setTaxAmount((String)map.get("tx"));
		}
		if (map.get("sf") != null) {
			resultRobotPaymentDto.setShipping((String)map.get("sf"));
		}
		if (map.get("ta") != null) {
			resultRobotPaymentDto.setTotalFee((String)map.get("ta"));
		}
		if (map.get("id") != null) {
			resultRobotPaymentDto.setIssueID((String)map.get("id"));
		}
		if (map.get("ps") != null) {
			resultRobotPaymentDto.setIssuePassword((String)map.get("ps"));
		}
		if (map.get("etc") != null) {
			resultRobotPaymentDto.setEtc((String)map.get("etc"));
		}

	    //ROBOTPAYMENTからの戻りがエラー
	    if (GrStr.isBlank(resultRobotPaymentDto.getResultCode()) || "2".equals(resultRobotPaymentDto.getResultCode())) {

			List<Object> olist = new ArrayList<Object>();
			olist.add("result_code=" + resultRobotPaymentDto.getResultCode() + ":message=" + resultRobotPaymentDto.getErrorCode());
			throw new SRuntimeException("Eapp6046", olist.toArray());
	    }

		return resultRobotPaymentDto;
	}

	/**
	 * ROBOTPAYMENT決済時の合計金額・消費税額・送料を算出しMapで返す
	 * @param page
	 * @return
	 */
	public HashMap<String, Integer> getAmTxSf(Hmme00109Page page) {

	    HashMap<String, Integer> params = new HashMap<String, Integer>();

	    Integer total = 0;
	    Integer tax = 0;
	    for (BuyGoodsDto buyGoodsDto : page.buyGoodsDtoItems) {
	        total += buyGoodsDto.getKgaGoodsPrice() * buyGoodsDto.getAmount();
	        if (HmConst.TAX_KBN_ZEINUKI.equals(buyGoodsDto.getConsumptionTaxKbn())) {
	        	// PowerECでは、店舗の消費税設定が税込か税抜かにかかわらず税込価格として処理している
	        	// (税抜の場合、Hmme00101Logic.getGoodsDtoList()で税込価格に直して画面上に表示している)
	        	// 画面レイアウト上も常に税込表示となるよう作られており、事実上PowerECの商品価格は税込固定である
	        	// そのため、ROBOTPAYMENTではパラメータとして消費税額(tx)が存在するが、これは常に0を入れる作りとする(taxには何も加算しない)
	        }
	    }
	    if (false == page.isNullCsfFee() && false == page.csfFeeFreeFlg && page.csfFee > 0) {
	        // 手数料が発生する場合、手数料を総額に加算する
	        total += page.csfFee;
	    }

	    // 商品金額
	    params.put("am", total);
	    // 税金
	    params.put("tx", tax);
	    // 送料
	    if (false == page.cspPostageFreeFlg && null != page.cspPostage) {
	        params.put("sf", page.cspPostage);
	    } else {
	        params.put("sf", 0);
	    }

	    return params;
	}


	/**
	 * イプシロンに問い合わせて、決済画面のURLを取得
	 *
	 * @throws IOException
	 * @throws ParserConfigurationException
	 * @throws SAXException
	 * @throws JDOMException
	 */
	/*
	public ResultEpsilonDto goEpsilon(Hmme00109Page page, BigDecimal orderNo) throws IOException, ParserConfigurationException, SAXException, JDOMException {

        DefaultHttpClient httpclient = null;
        HttpPost post = null;
        HttpEntity entity = null;

        String resultXML = "";

        CreditSettleActingInfoDto creditSettleActingInfoDto = creditSettleActingInfoDao.selectById(page.eCompanyCd);

        try {
        	httpclient = new DefaultHttpClient();

			HttpParams httpParams = httpclient.getParams();
			//接続確立のタイムアウトを設定（単位：ms）
			HttpConnectionParams.setConnectionTimeout(httpParams, 500*1000);
			//接続後のタイムアウトを設定（単位：ms）
			HttpConnectionParams.setSoTimeout(httpParams, 500*1000);

			post = new HttpPost(creditSettleActingInfoDto.getCsaiSettleUrl());

	    	ArrayList<NameValuePair> params = new ArrayList<NameValuePair>();
            params.add(new BasicNameValuePair("contract_code", creditSettleActingInfoDto.getCsaiContractCode()));

            //会社コード/店舗コード/顧客コード（決済画面から戻った時にセッションが切れ、これらの情報が取れなくなるので、ここに入れて決済画面の戻りで受け取る）
            params.add(new BasicNameValuePair("user_id", page.eCompanyCd + "/" + page.eOfficeCd + "/" + page.getEcKokyakuLoginDto().getKokyakuCd()));

            String userName = "";
    		if (HmConst.KYA_KBN_KOJIN.equals(page.getEcKokyakuLoginDto().getKyaKbn())) {
    			userName = page.getEcKokyakuLoginDto().getKyaNameSei() + " " + page.getEcKokyakuLoginDto().getKyaNameMei();
    		//企業
    		} else {
    			userName = page.getEcKokyakuLoginDto().getKyaName();
    		}
    		if (userName.length() > 32) {
    			params.add(new BasicNameValuePair("user_name", userName.substring(0, 32)));
    		} else {
    			params.add(new BasicNameValuePair("user_name", userName));
    		}

            params.add(new BasicNameValuePair("user_mail_add", page.getEcKokyakuLoginDto().getKyaMailAddress()));

            String itemCode = "";
            String itemName = "";
            for (BuyGoodsDto buyGoodsDto : page.buyGoodsDtoItems) {
				itemCode += buyGoodsDto.getGdsGoodsId() + "/";
				itemName += buyGoodsDto.getGdsGoodsName() + "/";
			}
            itemCode = itemCode.substring(0, itemCode.lastIndexOf("/"));
            itemName = itemName.substring(0, itemName.lastIndexOf("/"));

            if (itemCode.length() > 64) {
            	params.add(new BasicNameValuePair("item_code", itemCode.substring(0, 64)));
            } else {
            	params.add(new BasicNameValuePair("item_code", itemCode));
            }
            if (itemName.length() > 32) {
            	params.add(new BasicNameValuePair("item_name", itemName.substring(0, 32)));
            } else {
            	params.add(new BasicNameValuePair("item_name", itemName));
            }
            params.add(new BasicNameValuePair("order_number", orderNo.toString()));
            params.add(new BasicNameValuePair("st_code", "10000-0000-00000"));

            params.add(new BasicNameValuePair("mission_code", "1"));
            params.add(new BasicNameValuePair("item_price", page.total.toString()));
            params.add(new BasicNameValuePair("process_code", "1"));
            params.add(new BasicNameValuePair("xml", "1"));

	    	post.setEntity(new UrlEncodedFormEntity(params, "EUC-JP"));

	    	HttpResponse response = null;
	    	try {
	    		response = httpclient.execute(post);
	    	} catch (Exception e) {
	    		//代行会社への接続エラー
	    		throw new SRuntimeException("Eapp6023");
			}

            if(response.getStatusLine().getStatusCode() != 200 ){
            	throw new SRuntimeException("Eapp6022");
            }

            entity = response.getEntity();
            if (entity != null) {

            	resultXML = EntityUtils.toString(entity);

                EntityUtils.consume(entity);
                post.abort();
            }

        }finally {
            httpclient.getConnectionManager().shutdown();
        }

        //イプシロンからの戻り解析
        //エンコードx-sjis-cp932だとSAXBuilderでエラーになるので置換
        resultXML = resultXML.replace("x-sjis-cp932", "EUC-JP");

        Document doc = new SAXBuilder().build(new ByteArrayInputStream(resultXML.getBytes()));
        Element root = doc.getRootElement();
        Iterator itr  = root.getChildren().iterator();

        ResultEpsilonDto resultEpsilonDto = new ResultEpsilonDto();
        while (itr.hasNext()) {
        	Element e = (Element) itr.next();
        	List<Attribute> elist = e.getAttributes();
        	for (Attribute attribute : elist) {

        		if ("result".equals(attribute.getName())) {
        			resultEpsilonDto.setResult(attribute.getValue());
        		} else if ("err_code".equals(attribute.getName())) {
        			resultEpsilonDto.setErrCode(attribute.getValue());
        		} else if ("err_detail".equals(attribute.getName())) {
        			resultEpsilonDto.setErrDetail(GrURLDecoder.decode(attribute.getValue(), "sjis"));
        		} else if ("memo1".equals(attribute.getName())) {
        			resultEpsilonDto.setMemo1(GrURLDecoder.decode(attribute.getValue(), "sjis"));
        		} else if ("memo2".equals(attribute.getName())) {
        			resultEpsilonDto.setMemo2(GrURLDecoder.decode(attribute.getValue(), "sjis"));
        		} else if ("redirect".equals(attribute.getName())) {
        			resultEpsilonDto.setRedirect(GrURLDecoder.decode(attribute.getValue(), "sjis"));
        		}
        	}
        }

        //イプシロンからの戻りがエラー
        if (GrStr.isBlank(resultEpsilonDto.getResult()) || "0".equals(resultEpsilonDto.getResult())) {

			List<Object> olist = new ArrayList<Object>();
			olist.add("err_code=" + resultEpsilonDto.getErrCode() + ":err_detail=" + resultEpsilonDto.getErrDetail());
			throw new SRuntimeException("Eapp6020", olist.toArray());
        }

        return resultEpsilonDto;
	}
	*/

	/**
	 * 非アクティブの仮売上を削除
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param orderNo
	 */
	public void deleteNotActive(Integer companyCd, Integer officeCd, BigDecimal orderNo) {
		ecSalesTemporaryDao.deleteNotActiveByKey(companyCd, officeCd, orderNo);
	}
	/**
	 * 一見様顧客情報を既存のECサイト顧客情報に設定する。
	 * @param page
	 */
	public void notRegularCustomerToEcKokyakuLogin(Hmme00109Page page) {
		//顧客名（姓)
		page.getEcKokyakuLoginDto().setKyaNameSei(page.kyaNameSeiXXX);
		//顧客名(名)
		page.getEcKokyakuLoginDto().setKyaNameMei(page.kyaNameMeiXXX);
		//社名
		page.getEcKokyakuLoginDto().setKyaName(page.kyaNameXXX);
		//顧客名フリガナ
		page.getEcKokyakuLoginDto().setKyaFurigana(page.kyaFuriganaXXX);
		//顧客メールアドレス
		page.getEcKokyakuLoginDto().setKyaMailAddress(page.kyaMailAddressXXX);
		//顧客電話番号
		page.getEcKokyakuLoginDto().setKyaTel1(page.kyaTel1XXX);
		//顧客携帯番号
		page.getEcKokyakuLoginDto().setKyaMTel1(page.kyaMTel1XXX);
		//顧客郵便番号
		page.getEcKokyakuLoginDto().setKyaPostNo1(page.kyaPostNo1XXX);
		//顧客都道府県
		page.getEcKokyakuLoginDto().setKyaAddCd(page.kyaAddCd);
		//顧客住所１
		page.getEcKokyakuLoginDto().setKyaAddress1(page.kyaAddress1XXX);
		//顧客住所２
		page.getEcKokyakuLoginDto().setKyaAddress2(page.kyaAddress2XXX);
		//顧客住所３
		page.getEcKokyakuLoginDto().setKyaAddress3(page.kyaAddress3XXX);
	}
	/**
	 * 一見様入力項目必須チェック
	 * @param page
	 */
	public void checkGuestInputItem(Hmme00109Page page){
		//メールアドレス重複チェック
		if(chkKyaMailAddress(page.eCompanyCd, page.kyaMailAddress) ){
			List<Object> olist = new ArrayList<Object>();
			olist.add(page.kyaMailAddress);
			throw new SRuntimeException("Eapp1172", olist.toArray());
		}

	}
	/**
	 * ユーザ登録と完了のお知らせメール送信
	 *
	 * @param page
	 * @throws PublicKaiinNoLogicException
	 */
	public KokyakuDto registKokyakuData(Hmme00109Page page) throws IOException, PublicKaiinNoLogicException {

		// 会員番号を作成
		String kaiinNo = page.eOfficeCd + "-0-" +  this.kokyakuDao.getNextvalKyaKaiinNoSeq();

		//顧客テーブルに追加
		KokyakuDto kokyakuDto = new KokyakuDto();
		kokyakuDto.setCompanyCd(page.eCompanyCd);						// 会社コード
		kokyakuDto.setKyaKaiinNo(kaiinNo);								// 会員番号
		kokyakuDto.setKyaNameSei(page.kyaNameSei);
		kokyakuDto.setKyaNameMei(page.kyaNameMei);
		kokyakuDto.setKyaName(page.kyaNameSei + " " + page.kyaNameMei);	// 顧客名
		kokyakuDto.setKyaTel1(page.kyaTel1XXX);							// 顧客（電話番号）
		kokyakuDto.setKyaMTel1(page.kyaMTel1XXX);						// 顧客（携帯番号）
		kokyakuDto.setKyaPostNo1(page.kyaPostNo1XXX);					// 顧客（郵便番号）
		kokyakuDto.setKyaAddCd(page.kyaAddCd);							// 顧客（都道府県）
		kokyakuDto.setKyaAddress1(page.kyaAddress1);					// 顧客（住所１）
		kokyakuDto.setKyaAddress2(page.kyaAddress2);					// 顧客（住所２）
		kokyakuDto.setKyaAddress3(page.kyaAddress3);					// 顧客（住所３）
		kokyakuDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);					// 顧客区分
		kokyakuDto.setKyaFurigana(page.kyaFurigana);					// フリガナ
		kokyakuDto.setKyaMailAddress(page.kyaMailAddress);				// メールアドレス
//		kokyakuDto.setMakKbn(page.makKbn);								// メールアドレス区分(PC)
		kokyakuDto.setMgFlg(true);										// メルマガ購読フラグ
		kokyakuDto.setEnqFlg(true);										// アンケート対象フラグ
		kokyakuDto.setKyaPoint(0);										// ポイント
		kokyakuDto.setKyaPass(page.kyaPassXXX);							// パスワード
		kokyakuDto.setKyaKaiinFirstLoginFlg(true);						// 会員ページ初回ログインフラグ
		kokyakuDto.setRegUser(HmConst.WEB_SYSTEM_USERID);				// 登録ユーザ
		kokyakuDto.setRegDate(GrDate.getSysTimestamp());				// 登録日付
		kokyakuDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);				// 更新ユーザ
		kokyakuDto.setTimestamp(GrDate.getSysTimestamp());				// 更新日付
		kokyakuDto.setKyaPublicKaiinNo(this.publicKaiinNoLogic.getNewPublicKaiinNo(page.eCompanyCd, page.eOfficeCd, HmConst.WEB_SYSTEM_USERID));

		this.kokyakuDao.insert(kokyakuDto);

		// 追加したデータを検索し、顧客コード(kokyaku_cd) 取得
		kokyakuDto = null;
		kokyakuDto = this.kokyakuDao.selectByCoKyaNo(page.eCompanyCd, kaiinNo);

		//会員登録時にデフォルトで所属する顧客管理グループの登録
		KokyakuKanriGroupDto kokyakuKanriGroupDto = kokyakuKanriGroupDao.selectEcNewKokyakuAttacheGroup(page.eCompanyCd);
		if (kokyakuKanriGroupDto != null) {

			KokyakuKanriGroupLinkDto kkglDto = new KokyakuKanriGroupLinkDto();
			//顧客グループコード
			kkglDto.setKokyakuGroupCode( kokyakuKanriGroupDto.getKokyakuGroupCode() );
			//顧客コード
			kkglDto.setKokyakuCd( kokyakuDto.getKokyakuCd() );
			//登録ユーザ
			kkglDto.setRegUser( HmConst.WEB_SYSTEM_USERID );
			//登録日付
			kkglDto.setRegDate( GrDate.getSysTimestamp() );
			//更新ユーザ
			kkglDto.setUpdUser( HmConst.WEB_SYSTEM_USERID );
			//更新日付
			kkglDto.setTimestamp( GrDate.getSysTimestamp() );

			//顧客管理グループリンク登録
			this.kokyakuKanriGroupLinkDao.insert(kkglDto);
			kkglDto = null;

		}

        //メール送信失敗時、DB更新はロールバックしない
        try {
        	sendMailToUser(page);
        } catch (Exception e) {
		}

        return kokyakuDto;
	}
	/**
	 * メール存在チェック
	 * @return
	 */
	private boolean chkKyaMailAddress(final Integer companyCd, final String chkKyaMailAddress ){

		//メールアドレスで検索
		int ret = this.kokyakuDao.selectByKyaMailAddress(companyCd, chkKyaMailAddress ).size();

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}
	/**
	 * 完了のお知らせメール送信
	 *
	 * @param page
	 * @throws IOException
	 *
	 */
	private void sendMailToUser(Hmme00109Page page) throws IOException {

		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(page.eCompanyCd, page.eOfficeCd);

		String ecSiteUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "eclogin/" + page.eCompanyCd + "/" + page.eOfficeCd + "/";

		// 会員登録メール送信
		String toMailAdd = page.kyaMailAddress;
		String fromMailAdddd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");	// 送信者アドレス
		String fromName = "";				// 送信者表示名

		if (officeDto != null) {
			fromName = GrStr.nullChanged(officeDto.getOfName(), "");
		}

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmme00117.mail.subject");

		// 本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmme00117.mail.body");

		if (officeDto != null) {
			body = body.replace(HmConst.EC_MAIL_BODY_LABEL_CONTACT, GrStr.nullChanged(officeDto.getOfMail(), ""));
			body = body.replace(HmConst.EC_MAIL_BODY_LABEL_OFFICE_NAME, GrStr.nullChanged(officeDto.getOfName(), ""));
		}

		body = body.replace( HmConst.EC_MAIL_BODY_LABEL_NAME, page.kyaNameSei + " " + page.kyaNameMei);

		body = body.replace("{ecloginUrl}", GrStr.nullChanged(ecSiteUrl, ""));
		// メール送信
		this.hmMailSender.setSmtpSvrInfo();
		List<String> toMailAddList = new ArrayList<String>();
		toMailAddList.add(toMailAdd);
		this.hmMailSender.setSendMailInfo(subject, body, toMailAddList, fromMailAdddd, fromName, null, null, null);
		this.sendMail();

	}

	/**
	 * 消費税を計算する
	 * @return
	 */
	private Integer calculateConsumptionTax(Hmme00109Page page) {
		Integer comsumptionTax = 0;

		// Mapを生成　同じ消費税率のDTOをまとめる
		Map<Double, List<BuyGoodsDto>>  mapBuyGoods = new HashMap<Double, List<BuyGoodsDto>>();

		List<BuyGoodsDto> lstMapGoodsDto = null;
		for (BuyGoodsDto buyGoodsDto : page.buyGoodsDtoItems) {
			// Mapに消費税が登録済かチェック
			if(mapBuyGoods.containsKey(buyGoodsDto.getConsumptionTaxRate())) {
				lstMapGoodsDto = mapBuyGoods.get(buyGoodsDto.getConsumptionTaxRate());
			} else {
				lstMapGoodsDto = new ArrayList<BuyGoodsDto>();
			}
			lstMapGoodsDto.add(buyGoodsDto);
			// Mapに格納
			mapBuyGoods.put(buyGoodsDto.getConsumptionTaxRate(), lstMapGoodsDto);
		}

		// レシート単位の消費税
		BigDecimal bdSalesConTax = new BigDecimal(0);

		for(Map.Entry<Double, List<BuyGoodsDto>> e : mapBuyGoods.entrySet()) {
			Double taxRitsu = e.getKey();
			List<BuyGoodsDto> lstMapVal = e.getValue();

			// 集計値から消費税を算出する
			BigDecimal bdProceeds = new BigDecimal(0);
			for(BuyGoodsDto buyGoodsDto : lstMapVal) {
				// 商品金額
				BigDecimal goodsSaleProceeds = new BigDecimal(buyGoodsDto.getAmount() * buyGoodsDto.getKgaGoodsPrice());
				bdProceeds = bdProceeds.add(goodsSaleProceeds);
			}
			BigDecimal bdTax = new BigDecimal(0);
			if(0 != taxRitsu) {	// 税率が0でないとき
				bdTax = bdProceeds.multiply(new BigDecimal(taxRitsu));
				bdTax = bdTax.divide(new BigDecimal(100 + taxRitsu), BigDecimal.ROUND_DOWN);
			}

			// レシート単位の消費税に加算
			bdSalesConTax = bdSalesConTax.add(bdTax);

			// 商品毎の消費税を算出する
			BigDecimal bdSumGoodsTax = new BigDecimal(0);	// 商品消費税合計値
			for(BuyGoodsDto buyGoodsDto : lstMapVal) {
				BigDecimal bdGoodsTax = new BigDecimal(0);
				BigDecimal goodsSaleProceeds = new BigDecimal(buyGoodsDto.getAmount() * buyGoodsDto.getKgaGoodsPrice());
				if(!BigDecimal.ZERO.equals(goodsSaleProceeds) && 0 != taxRitsu) { // ゼロ除算よけ
					bdGoodsTax = goodsSaleProceeds.multiply(new BigDecimal(taxRitsu));
					bdGoodsTax = bdGoodsTax.divide(new BigDecimal(100 + taxRitsu), BigDecimal.ROUND_DOWN);
				}

				// 消費税額
				buyGoodsDto.setConsumptionTax(bdGoodsTax.intValue());

				// 商品合計を算出する
				bdSumGoodsTax = bdSumGoodsTax.add(bdGoodsTax);
			}

			// 誤差を算出
			Integer diff = (bdTax.subtract(bdSumGoodsTax)).intValue();
			int pos = 0;
			while(0 != diff) {
				int fugo = 1;
				if(diff < 0) fugo = -1;

				if(lstMapVal.size() <= pos) pos = 0;
				// 1づつ加算
				BuyGoodsDto buyGoodsDto = lstMapVal.get(pos);
				buyGoodsDto.setConsumptionTax(buyGoodsDto.getConsumptionTax() + (1 * fugo));

				pos++;
				if(fugo < 0) {
					diff++;
				} else {
					diff--;
				}
			}

			// 税対象額を設定する
			for(BuyGoodsDto buyGoodsDto : lstMapVal) {
				Integer goodsProceeds = buyGoodsDto.getAmount() * buyGoodsDto.getKgaGoodsPrice();
				buyGoodsDto.setConsumptionTaxPrice(goodsProceeds - buyGoodsDto.getConsumptionTax());
			}
		}

		comsumptionTax = bdSalesConTax.intValue();

		return comsumptionTax;
	}

	/**
	 * 仮売上の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param ecstNo
	 * @return
	 */
	public EcSalesTemporaryDto getNotActiveEcSalesTemporaryDto(Integer companyCd, Integer officeCd, BigDecimal ecstNo) {

    	return ecSalesTemporaryDao.selectNotActiveById(companyCd, ecstNo, officeCd);
	}

	/**
	 * 仮売上の削除
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param ecstNo
	 * @return
	 */
	public void deleteEcSalesTemporary(EcSalesTemporaryDto ecSalesTemporaryDto) {

    	ecSalesTemporaryDao.delete(ecSalesTemporaryDto);
	}

}
