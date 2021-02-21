package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CreditSettleActingInfoDao;
import jp.co.groony.hm.dao.CreditSettleActingInfoVeritransDao;
import jp.co.groony.hm.dao.CreditSettleActingInfoRobotPaymentDao;
import jp.co.groony.hm.dao.EcCustomerMailBodyDao;
import jp.co.groony.hm.dao.EcPurchaseCompleteMailAddressDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDetailDao;
import jp.co.groony.hm.dao.GoodsInOutDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoVeritransDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoRobotPaymentDto;
import jp.co.groony.hm.dto.EcCustomerMailBodyDto;
import jp.co.groony.hm.dto.EcKokyakuLoginDto;
import jp.co.groony.hm.dto.EcPurchaseCompleteMailAddressDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDetailDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDto;
import jp.co.groony.hm.dto.GoodsInOutDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmme.HmmeLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 *  ECサイト － 注文完了画面 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00110Logic extends HmmeLogic {

	/**
	 * ECサイト購入者宛て手続き完了メール
	 */
	public EcCustomerMailBodyDao ecCustomerMailBodyDao;

	/**
	 * ECサイトでの仮売上Dao
	 */
	public EcSalesTemporaryDao ecSalesTemporaryDao;

	/**
	 * ECサイトでの仮売上明細Dao
	 */
	public EcSalesTemporaryDetailDao ecSalesTemporaryDetailDao;

	/**
	 * 購入手続き完了を通知する店舗管理者のメールアドレス
	 */
	public EcPurchaseCompleteMailAddressDao ecPurchaseCompleteMailAddressDao;

	/**
	 * クレジット決済画面への遷移情報(イプシロン)
	 */
	public CreditSettleActingInfoDao creditSettleActingInfoDao;

	/**
	 * クレジット決済画面への遷移情報(ベリトランス)
	 */
	public CreditSettleActingInfoVeritransDao creditSettleActingInfoVeritransDao;

	/**
	 * クレジット決済画面への遷移情報(ROBOTPAYMENT)
	 */
	public CreditSettleActingInfoRobotPaymentDao creditSettleActingInfoRobotPaymentDao;

	/**
	 * 商品入出庫
	 */
	public GoodsInOutDao goodsInOutDao;

	/**
	 * 決済代行会社情報(イプシロン)
	 */
	public CreditSettleActingInfoDto getCreditSettleActingInfoDto(Integer companyCd) {
		return creditSettleActingInfoDao.selectById(companyCd);
	}

	/**
	 * 決済代行会社情報(ベリトランス)
	 */
	public CreditSettleActingInfoVeritransDto getCreditSettleActingInfoVeritransDto(Integer companyCd) {
		return creditSettleActingInfoVeritransDao.selectById(companyCd);
	}

	/**
	 * 決済代行会社情報(ROBOTPAYMENT)
	 */
	public CreditSettleActingInfoRobotPaymentDto getCreditSettleActingInfoRobotPaymentDto(Integer companyCd) {
		return creditSettleActingInfoRobotPaymentDao.selectById(companyCd);
	}

	/**
	 * 購入者へのメール送信有無
	 *
	 * @param companyCd
	 * @param csfMethodCd
	 * @return
	 */
	public boolean isSendUsermail(Integer companyCd, String csfMethodCd) {

		//決済方法によりメール内容を取得
		EcCustomerMailBodyDto ecCustomerMailBodyDto = ecCustomerMailBodyDao.selectByEcmMethodCd(companyCd, csfMethodCd);
		//送信しない設定ならば終了
		if (ecCustomerMailBodyDto == null || !ecCustomerMailBodyDto.isEcmSendFlg()) {
			return false;
		}

		return true;
	}

	/**
	 * 問い合わせメールアドレス
	 *
	 * @param companyCd
	 * @return
	 */
	public String getToMailAddress(Integer officeCd) {

		OfficeDto officeDto = officeDao.selectById(officeCd);

		if (officeDto != null) {
			return officeDto.getOfMail();
		} else {
			return "";
		}
	}


	/**
	 * 仮売上をアクティブに変更
	 *
	 * @param page
	 * @param orderNo
	 */
    public void doUpdateActive(Integer companyCd, Integer officeCd, EcKokyakuLoginDto ecKokyakuLoginDto) throws IOException {

    	ecSalesTemporaryDao.updateEcstActiveFlgByKey(companyCd, officeCd, ecKokyakuLoginDto.getOrderNo(), true);

    	//メール送信
    	EcSalesTemporaryDto ecSalesTemporaryDto = ecSalesTemporaryDao.selectById(companyCd, ecKokyakuLoginDto.getOrderNo(), officeCd);

        List<EcSalesTemporaryDetailDto> ecSalesTemporaryDetailDtoList = ecSalesTemporaryDetailDao.selectByEcstNo(companyCd, officeCd, ecKokyakuLoginDto.getOrderNo());

        //メール送信失敗時、アクティブ更新はロールバックしない（既にイプシロン側には決済データが登録されているため）
        try {
        	sendMailToUser(ecSalesTemporaryDto, ecSalesTemporaryDetailDtoList, ecKokyakuLoginDto);
        	sendMailToManager(ecSalesTemporaryDto, ecSalesTemporaryDetailDtoList, ecKokyakuLoginDto);
        } catch (Exception e) {
		}

    	ecSalesTemporaryDto = null;
    	ecSalesTemporaryDetailDtoList = null;
    }


	/**
	 * 購入者へのメール送信
	 *
	 * @param ecstNo
	 * @param ecSalesTemporaryDto
	 * @param page
	 */
	private void sendMailToUser(EcSalesTemporaryDto ecSalesTemporaryDto, List<EcSalesTemporaryDetailDto> ecSalesTemporaryDetailDtoList, EcKokyakuLoginDto ecKokyakuLoginDto) {

		//決済方法によりメール内容を取得
		EcCustomerMailBodyDto ecCustomerMailBodyDto = ecCustomerMailBodyDao.selectByEcmMethodCd(ecSalesTemporaryDto.getCompanyCd(), ecSalesTemporaryDto.getEcstMethodCd());
		//送信しない設定ならば終了
		if (ecCustomerMailBodyDto == null || !ecCustomerMailBodyDto.isEcmSendFlg()) {
			return;
		}

		// 件名
		String subject = ecCustomerMailBodyDto.getEcmTitle();
		// 本文
		String body = ecCustomerMailBodyDto.getEcmBodyText();

		//購入者名の置換
		if (body.indexOf(HmConst.EC_MAIL_BODY_LABEL_NAME) != -1) {
            //個人
    		if (HmConst.KYA_KBN_KOJIN.equals(ecKokyakuLoginDto.getKyaKbn())) {
    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_NAME,
    					ecKokyakuLoginDto.getKyaNameSei() + " " + ecKokyakuLoginDto.getKyaNameMei());
    		//企業
    		} else {
    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_NAME,
    					ecKokyakuLoginDto.getKyaName());
    		}
		}

		//購入者住所の置換
		if (body.indexOf(HmConst.EC_MAIL_BODY_LABEL_ADDRESS) != -1) {
			String address = "";
			//郵便番号
			if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaPostNo1())) {
				address += "〒" + ecKokyakuLoginDto.getKyaPostNo1();
			}
			//都道府県
    		address += " " + getAddName(ecKokyakuLoginDto.getKyaAddCd());
			//住所
			if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaAddress1())) {
				address += " " + ecKokyakuLoginDto.getKyaAddress1();
			}
			if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaAddress2())) {
				address += " " + ecKokyakuLoginDto.getKyaAddress2();
			}
			if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaAddress3())) {
				address += " " + ecKokyakuLoginDto.getKyaAddress3();
			}

			if (!GrStr.isBlank(address)) {
    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_ADDRESS, address);
			} else {
    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_ADDRESS, "");
			}
		}

		//購入者電話番号の置換
		if (body.indexOf(HmConst.EC_MAIL_BODY_LABEL_TEL) != -1) {
			String tel = "";

			if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaTel1())) {
    			tel += ecKokyakuLoginDto.getKyaTel1();
			}
			if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaMTel1())) {
				if (!GrStr.isBlank(tel)) {
					tel += " ";
				}
    			tel += ecKokyakuLoginDto.getKyaMTel1();
			}

			if (!GrStr.isBlank(tel)) {
    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_TEL, tel);
			} else {
    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_TEL, "");
			}
		}

		OfficeDto officeDto = officeDao.selectById(ecSalesTemporaryDto.getOfficeCd());
		//連絡先メールアドレスの置換
		if (body.indexOf(HmConst.EC_MAIL_BODY_LABEL_CONTACT) != -1) {
    		if (officeDto != null) {
    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_CONTACT, officeDto.getOfMail() );
    		} else {

    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_CONTACT, "");
    		}
		}

		//店舗名の置換
		if (body.indexOf(HmConst.EC_MAIL_BODY_LABEL_SHOP) != -1) {
			if (officeDto != null) {
    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_SHOP, officeDto.getOfName());
			} else {
    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_SHOP, "");
			}
		}

		//注文内容の置換
		if (body.indexOf(HmConst.EC_MAIL_BODY_LABEL_ORDER) != -1) {

   			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_ORDER, getOrderList(ecKokyakuLoginDto.getOrderNo(), ecSalesTemporaryDto, ecSalesTemporaryDetailDtoList));
		}

		// 本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		// 送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");

		// 送信者表示名
		String fromName;
		if (officeDto != null) {
			fromName = officeDto.getOfName();
		} else {
			fromName = "";
		}

		// 送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(ecKokyakuLoginDto.getKyaMailAddress());

		// 送信情報設定
		this.hmMailSender.setSendMailInfo(subject, body, sendToList, fromMadd, fromName, null, null, null);

		// 送信
        this.sendMail();

	}

	/**
	 * 管理者へのメール送信
	 *
	 * @param ecstNo
	 * @param ecSalesTemporaryDto
	 * @param page
	 */
	private void sendMailToManager(EcSalesTemporaryDto ecSalesTemporaryDto, List<EcSalesTemporaryDetailDto> ecSalesTemporaryDetailDtoList, EcKokyakuLoginDto ecKokyakuLoginDto) throws IOException {

		List<EcPurchaseCompleteMailAddressDto> ecPurchaseCompleteMailAddressDtoList = ecPurchaseCompleteMailAddressDao.selectByCompanyCd(ecSalesTemporaryDto.getCompanyCd());
		if (ecPurchaseCompleteMailAddressDtoList == null || ecPurchaseCompleteMailAddressDtoList.size() == 0) {
			return;
		}

		// 件名
		String subject = hmCommonLogic.getStrParam(null, null, "ec.order.admin.subject");
		// 本文
		String body = hmCommonLogic.getStrParam(null, null, "ec.order.admin.body");

		//店舗名の置換
		OfficeDto officeDto = officeDao.selectById(ecSalesTemporaryDto.getOfficeCd());
		body = body.replace( HmConst.EC_MAIL_BODY_LABEL_OFFICE_NAME, officeDto.getOfName());

		//購入者名の置換
        //個人
		if (HmConst.KYA_KBN_KOJIN.equals(ecKokyakuLoginDto.getKyaKbn())) {
    		body = body.replace( HmConst.EC_MAIL_BODY_LABEL_NAME,
    				ecKokyakuLoginDto.getKyaNameSei() + " " + ecKokyakuLoginDto.getKyaNameMei());
    	//企業
		} else {
    		body = body.replace( HmConst.EC_MAIL_BODY_LABEL_NAME,
    				ecKokyakuLoginDto.getKyaName());
		}

		//購入者住所の置換
		String address = "";
		//郵便番号
		if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaPostNo1())) {
			address += "〒" + ecKokyakuLoginDto.getKyaPostNo1();
		}
		//都道府県
		address += " " + getAddName(ecKokyakuLoginDto.getKyaAddCd());
		//住所
		if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaAddress1())) {
			address += " " + ecKokyakuLoginDto.getKyaAddress1();
		}
		if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaAddress2())) {
			address += " " + ecKokyakuLoginDto.getKyaAddress2();
		}
		if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaAddress3())) {
			address += " " + ecKokyakuLoginDto.getKyaAddress3();
		}
		if (!GrStr.isBlank(address)) {
			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_ADDRESS, address);
		} else {
			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_ADDRESS, "");
		}

		//購入者電話番号の置換
		String tel = "";
		if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaTel1())) {
			tel += ecKokyakuLoginDto.getKyaTel1();
		}
		if (!GrStr.isBlank(ecKokyakuLoginDto.getKyaMTel1())) {
			if (!GrStr.isBlank(tel)) {
				tel += " ";
			}
			tel += ecKokyakuLoginDto.getKyaMTel1();
		}
		if (!GrStr.isBlank(tel)) {
			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_TEL, tel);
		} else {
			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_TEL, "");
		}

		//注文内容の置換
		body = body.replace( HmConst.EC_MAIL_BODY_LABEL_ORDER, getOrderList(ecKokyakuLoginDto.getOrderNo(), ecSalesTemporaryDto, ecSalesTemporaryDetailDtoList));

		//パワーナレッジURLの置換
   		CompanyDto companyDto = hmCommonLogic.companyDao.selectById(ecSalesTemporaryDto.getCompanyCd());
   		if (companyDto != null && !GrStr.isBlank(companyDto.getCoLoginUrl())) {
    		HmProp hmProp = new HmProp();
			String pkUrl = hmProp.rPropStr("hm.login.root") + companyDto.getCoLoginUrl();
			body = body.replace("{pk_url}", pkUrl);
   		}

		// 本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		// 送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");

		// 送信者表示名
		String fromName = hmCommonLogic.getStrParam(null, null, "ec.order.admin.sender");;

		// 送信先
		List<String> sendToList = new ArrayList<String>();

		for (EcPurchaseCompleteMailAddressDto ecPurchaseCompleteMailAddressDto : ecPurchaseCompleteMailAddressDtoList) {
			sendToList.add(ecPurchaseCompleteMailAddressDto.getEpcmMailAddress());
		}

		// 送信情報設定
		this.hmMailSender.setSendMailInfo(subject, body, sendToList, fromMadd, fromName, null, null, null);
		// 送信
        this.sendMail();

	}

	/**
	 * 注文内容の文字列を返す
	 *
	 * @param ecstNo
	 * @param ecSalesTemporaryDto
	 * @param page
	 * @return
	 */
	private String getOrderList(BigDecimal ecstNo, EcSalesTemporaryDto ecSalesTemporaryDto, List<EcSalesTemporaryDetailDto> ecSalesTemporaryDetailDtoList) {

		String ret = "";
        ret += "------------------------------------------------------------------\r\n";
        ret += "■ご注文内容\r\n";
        ret += "------------------------------------------------------------------\r\n";
        ret += "◆ ご注文番号 " + ecstNo + "\r\n";
        ret += "◆ ご注文日時 " + GrDate.timestampToStr(ecSalesTemporaryDto.getEcstSalesDate(), "yyyy-MM-dd H:mm") + "\r\n";
        ret += "◆ お支払金額 ￥" + String.format("%1$,3d", ecSalesTemporaryDto.getEcstTotal()) + "（税込）\r\n";
        ret += "------------------------------------------------------------------\r\n";

        //仮売上明細
        for (EcSalesTemporaryDetailDto ecSalesTemporaryDetailDto : ecSalesTemporaryDetailDtoList) {
            ret += ecSalesTemporaryDetailDto.getEcstdGoodsName() + "\r\n";
            ret += "価格 ￥" + String.format("%1$,3d", ecSalesTemporaryDetailDto.getEcstdGoodsPrice()) + "\r\n";
            ret += "数量  " + ecSalesTemporaryDetailDto.getEcstdAmount() + "\r\n";
			ret += ecSalesTemporaryDetailDto.getEcstdNotes() + "\r\n";
            ret += "------------------------------------------------------------------\r\n";
		}

        //決済手数料無料
        if (HmConst.FREE_FEE.equals(ecSalesTemporaryDto.getEcstFeeKbn())) {
        	ret += "手数料 無料\r\n";
        } else {
        	ret += "手数料 ￥" + String.format("%1$,3d", ecSalesTemporaryDto.getEcstFee()) + "\r\n";
        }

        //送料無料
        if (HmConst.FREE_POSTAGE.equals(ecSalesTemporaryDto.getEcstPostageKbn()) || ecSalesTemporaryDto.isEcstGdPostageFreeFlg()) {
        	ret += "送料 無料\r\n";
        //送料別途連絡
        } else if (HmConst.CONTACT_POSTAGE.equals(ecSalesTemporaryDto.getEcstPostageKbn())) {
        	ret += "送料 別途連絡\r\n";
        } else {
        	ret += "送料 ￥" + String.format("%1$,3d", ecSalesTemporaryDto.getEcstPostage()) + "\r\n";
        }

        ret += "------------------------------------------------------------------\r\n";
        ret += "\r\n";
        ret += "------------------------------------------------------------------\r\n";
        ret += "■発送方法\r\n";
        ret += "------------------------------------------------------------------\r\n";
        ret += ecSalesTemporaryDto.getCspDeliveryCompanyName() + "\r\n";
        ret += "\r\n";
        ret += "------------------------------------------------------------------\r\n";
        ret += "■支払方法\r\n";
        ret += "------------------------------------------------------------------\r\n";
        ret += ecSalesTemporaryDto.getEcstMethodName() + "\r\n";

        //備考
        if (!GrStr.isBlank(ecSalesTemporaryDto.getEcstNotes())) {

        	ret += "\r\n";
        	ret += "------------------------------------------------------------------\r\n";
            ret += "■備考\r\n";
            ret += "------------------------------------------------------------------\r\n";
            ret += ecSalesTemporaryDto.getEcstNotes() + "\r\n";
        }

        return ret;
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

	/**
	 * 決済状況の更新
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param ecstNo
	 * @param ecstStatus
	 */
	public void updateEcstStatus(Integer companyCd, Integer officeCd, BigDecimal ecstNo, String ecstStatus) {

		ecSalesTemporaryDao.updateEcstStatusByKey(companyCd, officeCd, ecstNo, ecstStatus);
	}

	/**
	 * 顧客情報の取得
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuLoginDto getKokyakuLoginDto(Integer companyCd, Integer kokyakuCd) {

		return kokyakuLoginDao.selectByCoKyaNo( companyCd, kokyakuCd );
	}

	/**
	 * 商品入出庫の登録
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param buyGoodsDtoList
	 */
	public void insertGoodsInOut(Integer companyCd, Integer officeCd, List<BuyGoodsDto> buyGoodsDtoList) {
		class NewBuyGoodsDtoComparator implements Comparator<BuyGoodsDto>{

			@Override
			public int compare(BuyGoodsDto o1, BuyGoodsDto o2) {
				return o1.getGdsGoodsId().compareTo(o2.getGdsGoodsId());
			}

		}
		List<GoodsInOutDto> goodsInOutDtoList = new ArrayList<GoodsInOutDto>();
		GoodsInOutDto goodsInOutDto = null;

        //商品IDでソート
        Collections.sort(buyGoodsDtoList, new NewBuyGoodsDtoComparator());
        BuyGoodsDto preBuyGoodsDto = null;
        Integer amount = 0;
        Timestamp sysTimestamp = GrDate.getSysTimestamp();


		for (BuyGoodsDto buyGoodsDto : buyGoodsDtoList) {

        	//同じ商品は１レコードにまとめて登録
        	if (preBuyGoodsDto != null && preBuyGoodsDto.getGdsGoodsId().compareTo(buyGoodsDto.getGdsGoodsId()) != 0) {

    			//在庫チェック対象商品
    			if (preBuyGoodsDto.isStockFlg()) {
        			goodsInOutDto = new GoodsInOutDto();
            		goodsInOutDto.setCompanyCd(companyCd);
            		goodsInOutDto.setOfficeCd(officeCd);
            		goodsInOutDto.setTermId("0");
            		goodsInOutDto.setGoodsInOutKbn("2");//会計時自動
            		goodsInOutDto.setGoodsId(preBuyGoodsDto.getGdsGoodsId());
            		goodsInOutDto.setGoodsSalesKbn(HmConst.GOODS_SALES_KBN_SELL);//店販
            		goodsInOutDto.setGoodsName(preBuyGoodsDto.getGdsGoodsName());
            		goodsInOutDto.setGoodsInOutDate(sysTimestamp);
            		goodsInOutDto.setGoodsInCnt(0);//入庫数は0固定
            		goodsInOutDto.setGoodsOutCnt(amount);
        			goodsInOutDto.setGoodsGroup(preBuyGoodsDto.getGdsGoodsGroup());
        			goodsInOutDto.setGoodsGroupName(preBuyGoodsDto.getGdsGoodsGroupName());
        			goodsInOutDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
        			goodsInOutDto.setRegDate(sysTimestamp);
        			goodsInOutDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
        			goodsInOutDto.setTimestamp(sysTimestamp);
    				goodsInOutDtoList.add(goodsInOutDto);
    			}
                amount = 0;
        	}
        	preBuyGoodsDto = null;
        	preBuyGoodsDto = buyGoodsDto;
        	//数量
        	amount += buyGoodsDto.getAmount();
		}

        if (preBuyGoodsDto != null) {
			//在庫チェック対象商品
			if (preBuyGoodsDto.isStockFlg()) {
    			goodsInOutDto = new GoodsInOutDto();
        		goodsInOutDto.setCompanyCd(companyCd);
        		goodsInOutDto.setOfficeCd(officeCd);
        		goodsInOutDto.setTermId("0");
        		goodsInOutDto.setGoodsInOutKbn("2");//会計時自動
        		goodsInOutDto.setGoodsId(preBuyGoodsDto.getGdsGoodsId());
        		goodsInOutDto.setGoodsSalesKbn(HmConst.GOODS_SALES_KBN_SELL);//店販
        		goodsInOutDto.setGoodsName(preBuyGoodsDto.getGdsGoodsName());
        		goodsInOutDto.setGoodsInOutDate(GrDate.getSysTimestamp());
        		goodsInOutDto.setGoodsInCnt(0);//入庫数は0固定
        		goodsInOutDto.setGoodsOutCnt(amount);
    			goodsInOutDto.setGoodsGroup(preBuyGoodsDto.getGdsGoodsGroup());
    			goodsInOutDto.setGoodsGroupName(preBuyGoodsDto.getGdsGoodsGroupName());
    			goodsInOutDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
    			goodsInOutDto.setRegDate(sysTimestamp);
    			goodsInOutDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
    			goodsInOutDto.setTimestamp(sysTimestamp);
    			goodsInOutDtoList.add(goodsInOutDto);
			}
        }

        if (goodsInOutDtoList.size() > 0) {
    		goodsInOutDao.insertBatch(goodsInOutDtoList);
        }
		goodsInOutDtoList = null;

	}
	/**
	 * 一見様顧客情報を初期化する。
	 * @param page
	 */
	public void clearNotRegularCustomerToEcKokyakuLogin(Hmme00110Page page) {
		//顧客名（姓)
		page.getEcKokyakuLoginDto().setKyaNameSei(null);
		//顧客名(名)
		page.getEcKokyakuLoginDto().setKyaNameMei(null);
		//社名
		page.getEcKokyakuLoginDto().setKyaName(null);
		//顧客名フリガナ
		page.getEcKokyakuLoginDto().setKyaFurigana(null);
		//顧客メールアドレス
		page.getEcKokyakuLoginDto().setKyaMailAddress(null);
		//顧客電話番号
		page.getEcKokyakuLoginDto().setKyaTel1(null);
		//顧客携帯番号
		page.getEcKokyakuLoginDto().setKyaMTel1(null);
		//顧客郵便番号
		page.getEcKokyakuLoginDto().setKyaPostNo1(null);
		//顧客住所１
		page.getEcKokyakuLoginDto().setKyaAddress1(null);
		//顧客住所２
		page.getEcKokyakuLoginDto().setKyaAddress2(null);
		//顧客住所３
		page.getEcKokyakuLoginDto().setKyaAddress3(null);
	}
}
