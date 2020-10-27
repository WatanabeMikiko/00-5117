/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma040;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.EcCustomerMailBodyDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDetailDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesGroupDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.EcCustomerMailBodyDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDetailDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * ECサイトポータルロジック
 * @author ikemoto
 *
 */
public class Hmma04003Logic extends HmmaLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 消費税率
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * ECサイトでの仮売上DAO
	 */
	public EcSalesTemporaryDao ecSalesTemporaryDao;

	/**
	 * ECサイトでの仮売上明細DAO
	 */
	public EcSalesTemporaryDetailDao ecSalesTemporaryDetailDao;

	/**
	 * 売上DAO
	 */
	public SalesDao salesDao;

	/**
	 * 売上グループDAO
	 */
	public SalesGroupDao salesGroupDao;

	/**
	 * 売上明細DAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * ECサイト購入者宛て手続き完了メール
	 */
	public EcCustomerMailBodyDao ecCustomerMailBodyDao;

	/**
	 * オフィス Dao
	 */
	public transient OfficeDao officeDao;

	/**
	 * シーケンス Dao
	 */
	public transient SequenceDao sequenceDao;

	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 仮売上一覧の件数取得
	 */
	public int getEcSalesTemporaryDtoCount(Hmma04003Page page) {

		return ecSalesTemporaryDao.selCountBySchKey(page.getHansokuUserDto().getCompanyCd(),
			page.schEcstSalesDateFrom, page.schEcstSalesDateTo, null/*page.schEcstStatus*/, null/*page.schEcstKyaName*/, null/*page.schEcstNo*/, page.schOfficeCd, null/*page.schGoodsId*/);
	}
	/**
	 * 仮売上一覧の取得
	 */
	public List<EcSalesTemporaryDto> getEcSalesTemporaryDtoList(Hmma04003Page page) {

		int cntFrom = (page.dispCntTo-page.dispCntFrom+1);

		return ecSalesTemporaryDao.selPageBySchKey(page.getHansokuUserDto().getCompanyCd(),
			page.schEcstSalesDateFrom, page.schEcstSalesDateTo, null/*page.schEcstStatus*/, null/*page.schEcstKyaName*/, null/*page.schEcstNo*/, page.schOfficeCd, null/*page.schGoodsId*/,
				page.sortType04000,
				page.dispCntFrom-1,
				cntFrom);
	}

	/**
	 * 仮売上の削除
	 */
	public void deleteEcSalesTemporary(Hmma04003Page page) {

		for (EcSalesTemporaryDto ecSalesTemporaryDto : page.ecSalesTemporaryDtoItems) {

			if (ecSalesTemporaryDto.isDelflg()) {
				ecSalesTemporaryDao.delete(ecSalesTemporaryDto);
			}
		}
	}

	/**
	 * 消費税率の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public Float getCtrRate(Integer companyCd) {

		return consumptionTaxRateDao.selectCtrRate(companyCd);
	}

	/**
	 * 状態の更新
	 *
	 * @param companyCd
	 * @param ecstNo
	 * @param ecstMethodCd
	 * @param ecstStatus
	 * @throws ParseException
	 */
	public boolean updEcstStatus(Integer companyCd, Integer officeCd, BigDecimal ecstNo, String ecstStatus, String userId) throws ParseException{

		EcSalesTemporaryDto ecSalesTemporaryDto = ecSalesTemporaryDao.selectById(companyCd, ecstNo, officeCd);

		//既に配送完了している場合はなにもしない
		if (ecSalesTemporaryDto != null) {
			if (HmConst.DELIVERY_COMPLETE.equals(ecSalesTemporaryDto.getEcstStatus())) {
				return false;
			}
		} else {
			return false;
		}

		//状態の更新
		ecSalesTemporaryDao.updateEcstStatusByKey(companyCd, officeCd, ecstNo, ecstStatus);

		//配送完了ならば売上データの作成
		SalesDto salesDto = new SalesDto();
		if (HmConst.DELIVERY_COMPLETE.equals(ecstStatus)) {
			////////売上/////////
            salesDto.setCompanyCd(ecSalesTemporaryDto.getCompanyCd());
            salesDto.setOfficeCd(ecSalesTemporaryDto.getOfficeCd());
            salesDto.setSalSalesDate(ecSalesTemporaryDto.getEcstSalesDate());
            salesDto.setSalOpenDate(GrDate.timestampToDate(ecSalesTemporaryDto.getEcstSalesDate()));
            salesDto.setSalWeekCd(GrDate.getDayOfWeekNumber(ecSalesTemporaryDto.getEcstSalesDate()));
            //一意の数字であれば何でもいいので仮売上番号を入れる
            salesDto.setSalGroupNo(sequenceDao.getNextvalSalesSalGroupNoSeq());
            salesDto.setSalConsumerKbn(ecSalesTemporaryDto.getEcstConsumerKbn());
            salesDto.setSalKyaName(ecSalesTemporaryDto.getEcstKyaNameSei() + "　" + ecSalesTemporaryDto.getEcstKyaNameMei());
            salesDto.setSalKaiinNo(ecSalesTemporaryDto.getEcstKaiinNo());
            salesDto.setSalHeadCount(1);
            salesDto.setSalSaleFlg(false);
            salesDto.setSalTermId("0");
            salesDto.setSalNominateFlg(false);
            salesDto.setSalKyaTantouCd(ecSalesTemporaryDto.getEcstKyaTantouCd());
            salesDto.setSalKyaTantouName(ecSalesTemporaryDto.getEcstKyaTantouName());
            salesDto.setSalConsumptionTaxRate(getCtrRate(ecSalesTemporaryDto.getCompanyCd()));
            salesDto.setSalGoodsSubtotal(ecSalesTemporaryDto.getEcstSubtotal());
            salesDto.setSalSubtotal(ecSalesTemporaryDto.getEcstSubtotal());
            salesDto.setSalGoodsDiscountSubtotal(ecSalesTemporaryDto.getEcstSubtotal());
            salesDto.setSalUsePoint(0);
            //送料、決済手数料込
            salesDto.setSalTotal(ecSalesTemporaryDto.getEcstTotal());
            salesDto.setSalReturnedFlg("0");
            salesDto.setSalReturnedOfficeCd(0);
            salesDto.setSalReturnedTermId("0");
            salesDto.setSalReturnedResheetNo(0);
            salesDto.setRegUser(userId);
            salesDto.setRegDate(GrDate.getSysTimestamp());
            salesDto.setUpdUser(userId);
            salesDto.setTimestamp(GrDate.getSysTimestamp());
            salesDto.setEcSiteFlg(true);

            salesDto.setSalHaUserId(userId);

            salesDto.setSalDepositCash(0);
            salesDto.setSalDepositCredit(0);
            salesDto.setSalDepositTicket(0);
            salesDto.setSalChange(0);
            salesDto.setSalAccrualPoint(0);
            salesDto.setSalTotalPoint(0);

            salesDto.setSalKokyakuCd(ecSalesTemporaryDto.getEcstKokyakuCd());
            salesDto.setSalKyaNameSei(ecSalesTemporaryDto.getEcstKyaNameSei());
            salesDto.setSalKyaNameMei(ecSalesTemporaryDto.getEcstKyaNameMei());
            salesDto.setSalKyaFurigana(ecSalesTemporaryDto.getEcstKyaFurigana());
            salesDto.setSalKyaMailAddress(ecSalesTemporaryDto.getEcstKyaMailAddress());
            salesDto.setSalKyaTel1(ecSalesTemporaryDto.getEcstKyaTel1());
            salesDto.setSalKyaMTel1(ecSalesTemporaryDto.getEcstKyaMTel1());
            salesDto.setSalKyaAddCd(ecSalesTemporaryDto.getEcstKyaAddCd());
            salesDto.setSalKyaPostNo1(ecSalesTemporaryDto.getEcstKyaPostNo1());
            salesDto.setSalKyaAddress1(ecSalesTemporaryDto.getEcstKyaAddress1());
            salesDto.setSalKyaAddress2(ecSalesTemporaryDto.getEcstKyaAddress2());
            salesDto.setSalKyaAddress3(ecSalesTemporaryDto.getEcstKyaAddress3());
            salesDto.setSalSettlementFee(ecSalesTemporaryDto.getEcstFee());
            salesDto.setSalPostage(ecSalesTemporaryDto.getEcstPostage());
            salesDto.setSalMethodCd(ecSalesTemporaryDto.getEcstMethodCd());
            salesDto.setSalMethodName(ecSalesTemporaryDto.getEcstMethodName());
            salesDto.setSalPostageCd(ecSalesTemporaryDto.getEcstPostageCd());
            salesDto.setSalDeliveryCompanyName(ecSalesTemporaryDto.getCspDeliveryCompanyName());
            salesDto.setSalEcOrderNo(ecSalesTemporaryDto.getEcstNo());
            salesDto.setSalEcstFeeKbn(ecSalesTemporaryDto.getEcstFeeKbn());
            salesDto.setSalEcstPostageKbn(ecSalesTemporaryDto.getEcstPostageKbn());
            salesDto.setSalGdPostageFreeFlg(ecSalesTemporaryDto.isEcstGdPostageFreeFlg());

            salesDao.insert(salesDto);

            //売上番号
            Integer salesNo = salesDao.getCurrvalSalesNoSeq();

			////////売上グループ/////////
            List<EcSalesTemporaryDetailDto> ecSalesTemporaryDetailDtoSumList =
            	ecSalesTemporaryDetailDao.selectByEcstNoGroupByGoodsGroup(ecSalesTemporaryDto.getCompanyCd(), ecSalesTemporaryDto.getOfficeCd(), ecSalesTemporaryDto.getEcstNo());
            for (EcSalesTemporaryDetailDto ecSalesTemporaryDetailDto : ecSalesTemporaryDetailDtoSumList) {

            	SalesGroupDto salesGroupDto = new SalesGroupDto();

                salesGroupDto.setCompanyCd(ecSalesTemporaryDetailDto.getCompanyCd());
                salesGroupDto.setOfficeCd(ecSalesTemporaryDetailDto.getOfficeCd());
                salesGroupDto.setTermId("0");
                salesGroupDto.setSalesNo(salesNo);
                salesGroupDto.setGoodsGroup(ecSalesTemporaryDetailDto.getEcstdGoodsGroup());
                salesGroupDto.setSagGoodsGroupName(ecSalesTemporaryDetailDto.getEcstdGoodsGroupName());
                salesGroupDto.setSagGoodsGroupSubtotal(ecSalesTemporaryDetailDto.getEcstdGoodsTotal());
                salesGroupDto.setSagGoodsGroupTotal(ecSalesTemporaryDetailDto.getEcstdGoodsTotal());
                salesGroupDto.setSagGoodsGroupTotalDiscounted(ecSalesTemporaryDetailDto.getEcstdGoodsTotal());
                salesGroupDto.setSagAmount(ecSalesTemporaryDetailDto.getEcstdAmount());
                salesGroupDto.setRegUser(userId);
                salesGroupDto.setRegDate(GrDate.getSysTimestamp());
                salesGroupDto.setUpdUser(userId);
                salesGroupDto.setTimestamp(GrDate.getSysTimestamp());

                salesGroupDao.insert(salesGroupDto);

			}

			////////売上明細/////////
            List<EcSalesTemporaryDetailDto> ecSalesTemporaryDetailDtoList =
            	ecSalesTemporaryDetailDao.selectByEcstNo(ecSalesTemporaryDto.getCompanyCd(), ecSalesTemporaryDto.getOfficeCd(), ecSalesTemporaryDto.getEcstNo());
            for (EcSalesTemporaryDetailDto ecSalesTemporaryDetailDto : ecSalesTemporaryDetailDtoList) {

            	SalesDetailsDto salesDetailsDto = new SalesDetailsDto();

                salesDetailsDto.setCompanyCd(ecSalesTemporaryDetailDto.getCompanyCd());
                salesDetailsDto.setOfficeCd(ecSalesTemporaryDetailDto.getOfficeCd());
                salesDetailsDto.setSadTermId("0");
                salesDetailsDto.setSalesNo(salesNo);
                salesDetailsDto.setSadGoodsGroup(ecSalesTemporaryDetailDto.getEcstdGoodsGroup());
                salesDetailsDto.setSadGoodsId(ecSalesTemporaryDetailDto.getEcstdGoodsId());
                salesDetailsDto.setSadOpenDate(GrDate.timestampToDate(ecSalesTemporaryDto.getEcstSalesDate()));
                salesDetailsDto.setSadGoodsName(ecSalesTemporaryDetailDto.getEcstdGoodsName());
                salesDetailsDto.setSadAmount(ecSalesTemporaryDetailDto.getEcstdAmount());
                salesDetailsDto.setSadGoodsPrice(ecSalesTemporaryDetailDto.getEcstdGoodsPrice());
                //送料、決済手数料は抜き
                salesDetailsDto.setSadGoodsTotal(ecSalesTemporaryDetailDto.getEcstdGoodsTotal());
                salesDetailsDto.setRegUser(userId);
                salesDetailsDto.setRegDate(GrDate.getSysTimestamp());
                salesDetailsDto.setUpdUser(userId);
                salesDetailsDto.setTimestamp(GrDate.getSysTimestamp());
                salesDetailsDto.setSadPointKbn("0");

                salesDetailsDao.insert(salesDetailsDto);
			}

            //購入者へのメール送信
            sendMailToUser(companyCd, ecSalesTemporaryDto, ecSalesTemporaryDetailDtoList);

		}

		return true;
	}

	/**
	 * 購入者へのメール送信
	 *
	 * @param companyCd
	 * @param salesDto
	 * @param ecSalesTemporaryDetailDtoList
	 */
	private void sendMailToUser(Integer companyCd, EcSalesTemporaryDto ecSalesTemporaryDto, List<EcSalesTemporaryDetailDto> ecSalesTemporaryDetailDtoList) {

		//決済方法によりメール内容を取得
		EcCustomerMailBodyDto ecCustomerMailBodyDto = ecCustomerMailBodyDao.selectByEcmMethodCd(companyCd, HmConst.ECM_METHOD_CD_DELIVERY_COMPLETE);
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
			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_NAME,
					ecSalesTemporaryDto.getEcstKyaNameSei() + " " + ecSalesTemporaryDto.getEcstKyaNameMei());
		}

		//購入者住所の置換
		if (body.indexOf(HmConst.EC_MAIL_BODY_LABEL_ADDRESS) != -1) {
			String address = "";
			//郵便番号
			if (!GrStr.isBlank(ecSalesTemporaryDto.getEcstKyaPostNo1())) {
				address += "〒" + ecSalesTemporaryDto.getEcstKyaPostNo1();
			}
			//都道府県
    		address += " " + getAddName(ecSalesTemporaryDto.getEcstKyaAddCd());
			//住所
			if (!GrStr.isBlank(ecSalesTemporaryDto.getEcstKyaAddress1())) {
				address += " " + ecSalesTemporaryDto.getEcstKyaAddress1();
			}
			if (!GrStr.isBlank(ecSalesTemporaryDto.getEcstKyaAddress2())) {
				address += " " + ecSalesTemporaryDto.getEcstKyaAddress2();
			}
			if (!GrStr.isBlank(ecSalesTemporaryDto.getEcstKyaAddress3())) {
				address += " " + ecSalesTemporaryDto.getEcstKyaAddress3();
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

			if (!GrStr.isBlank(ecSalesTemporaryDto.getEcstKyaTel1())) {
    			tel += ecSalesTemporaryDto.getEcstKyaTel1();
			}
			if (!GrStr.isBlank(ecSalesTemporaryDto.getEcstKyaMTel1())) {
				if (!GrStr.isBlank(tel)) {
					tel += " ";
				}
    			tel += ecSalesTemporaryDto.getEcstKyaMTel1();
			}

			if (!GrStr.isBlank(tel)) {
    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_TEL, tel);
			} else {
    			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_TEL, "");
			}
		}


		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(companyCd, ecSalesTemporaryDto.getOfficeCd());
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

   			body = body.replace( HmConst.EC_MAIL_BODY_LABEL_ORDER, getOrderList(ecSalesTemporaryDto, ecSalesTemporaryDetailDtoList));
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
		sendToList.add(ecSalesTemporaryDto.getEcstKyaMailAddress());

		// 送信情報設定
		this.hmMailSender.setSendMailInfo(subject, body, sendToList, fromMadd, fromName, null, null, null);
		// 送信
		this.hmMailSender.sendSimpleMail();

	}

	/**
	 * 注文内容の文字列を返す
	 *
	 * @param salesDto
	 * @param ecSalesTemporaryDetailDtoList
	 * @return
	 */
	private String getOrderList(EcSalesTemporaryDto ecSalesTemporaryDto, List<EcSalesTemporaryDetailDto> ecSalesTemporaryDetailDtoList) {

		String ret = "";
        ret += "------------------------------------------------------------------\r\n";
        ret += "■ご注文内容\r\n";
        ret += "------------------------------------------------------------------\r\n";
        ret += "◆ ご注文番号 " + ecSalesTemporaryDto.getEcstNo() + "\r\n";
        ret += "◆ ご注文日時 " + GrDate.timestampToStr(ecSalesTemporaryDto.getEcstSalesDate(), "yyyy-MM-dd H:mm") + "\r\n";
        ret += "◆ お支払金額 ￥" + String.format("%1$,3d", ecSalesTemporaryDto.getEcstTotal()) + "（税込）\r\n";
        ret += "------------------------------------------------------------------\r\n";

        for (EcSalesTemporaryDetailDto ecSalesTemporaryDetailDto : ecSalesTemporaryDetailDtoList) {
            ret += ecSalesTemporaryDetailDto.getEcstdGoodsName() + "\r\n";
            ret += "価格 ￥" + String.format("%1$,3d", ecSalesTemporaryDetailDto.getEcstdGoodsPrice()) + "\r\n";
            ret += "数量  " + ecSalesTemporaryDetailDto.getEcstdAmount() + "\r\n";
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
	 * 都道府県名の取得
	 *
	 * @param kyaAddCd
	 * @return
	 */
	public String getAddName(String kyaAddCd) {

		if (GrStr.isBlank(kyaAddCd)) {
			return "";
		}
		HanyouMastDto hanyouMastDto = hanyouMastDao.selectById(HmConst.HCD_AREA_CD, kyaAddCd);

		return hanyouMastDto.getItemName();
	}

	/**
	 * 会社に紐付く店舗をすべて取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getSchOfficeList(Integer companyCd) {

		List<OfficeDto> OfficeDtoList = officeDao.selectByCompanyCd(companyCd);

		if (OfficeDtoList == null) {
			return null;
		}
		List<FormListDto> list = new ArrayList<FormListDto>();
		for (OfficeDto officeDto : OfficeDtoList) {
			list.add(new FormListDto(officeDto.getOfName(), officeDto.getOfficeCd().toString()));
		}

		return list;
	}

}
