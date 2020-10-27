/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 新規会員クーポン表示画面
 */
package jp.co.groony.hm.web.hmml.hmml007;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.MarketingCouponDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PCouponTicketDao;
import jp.co.groony.hm.dao.PCouponTicketHistoryDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PCouponTicketDto;
import jp.co.groony.hm.web.hmml.HmmlLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － 新規会員クーポン表示画面ロジック
 *
 * @author abe
 *
 */
public class Hmml00700Logic extends HmmlLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * マーケティングクーポンマスタDAO
	 */
	public MarketingCouponDao marketingCouponDao;

	/**
	 * 発行クーポン券DAO
	 */
	public PCouponTicketDao pCouponTicketDao;

	/**
	 * 発行クーポン券利用履歴DAO
	 */
	public PCouponTicketHistoryDao pCouponTicketHistoryDao;

	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 会社DAO
	 */
	public CompanyDao companyDao;

	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * ページにクーポンを設定
	 *
	 * @param page	Hmml00700Pageクラス
	 */
	public void setCoupon(Hmml00700Page page) {

		CompanyDto companyDto = this.companyDao.selectById(page.sCompanyCd);

		page.coKaiinSyaMei = companyDto.getCoKaiinSyaMei();				//会員向け会社名

		PCouponTicketDto pctDto =
			this.pCouponTicketDao.selectByPctCouponKey(
					page.sCompanyCd, page.sOfficeCd, page.termId, page.pctPrintCouponNo, page.pctCouponKey);

		if (pctDto == null) {
			page.errCouponFlag = true;
			return;
		}

		MarketingCouponDto mcDto =
			this.marketingCouponDao.selectById(page.sCompanyCd, pctDto.getPctCouponMastNo());

		page.pctTitle = pctDto.getPctTitle();							//発行時タイトル
		page.pctWariSyu = pctDto.getPctWariSyu();						//発行時割引種別

		page.gdsName = null;											//商品名
		if (HmConst.MC_WARI_SYU_GOODS.equals(page.pctWariSyu)) {
			if (pctDto.getGoodsId() != null) {
				GoodsDto gDto = this.goodsDao.selectById(page.sCompanyCd, pctDto.getGoodsId());
				page.gdsName = gDto.getGdsGoodsName();
			}
		}

		page.pctDiscountKbn = pctDto.getPctDiscountKbn();				//発行時割引区分
		page.pctDiscountPrice =
			HmConst.MC_DISCOUNT_KBN_YEN.equals(page.pctDiscountKbn)
			? pctDto.getPctDiscountPrice() : null;						//発行時割引円
		page.pctDiscountPercent =
			HmConst.MC_DISCOUNT_KBN_PERCENT.equals(page.pctDiscountKbn)
			? pctDto.getPctDiscountPercent() : null;					//発行時割引％引き
		page.mcTextHtml = mcDto.getMcTextHtml();						//クーポン内容（新規会員用）
		page.pctLimitFlg = pctDto.isPctLimitFlg();						//発行時適応期限有無
		page.pctLimitDate = page.pctLimitFlg
		? pctDto.getPctLimitDate() : null;							//発行時適応期限

		if(true == page.pctLimitFlg) {
			page.pctLimitDateYy = GrDate.timestampToStr(page.pctLimitDate, "yyyy");
			page.pctLimitDateMm = GrDate.timestampToStr(page.pctLimitDate, "MMM");
			page.pctLimitDateDd = GrDate.timestampToStr(page.pctLimitDate, "d");
			page.pctLimitDateWeek = "（" + GrDate.getDayOfWeek(page.pctLimitDate) + "）";
		} else {
			page.pctLimitDateYy = null;
			page.pctLimitDateMm = null;
			page.pctLimitDateDd = null;
			page.pctLimitDateWeek = null;
		}

		// 使用済み判定
		String pctUseKbn = pCouponTicketHistoryDao.selectPctUseKbn(
			pctDto.getCompanyCd(), pctDto.getOfficeCd(), pctDto.getTermId(), pctDto.getPctPrintCouponNo());
		page.usedCouponFlag = HmConst.PCT_USE_KBN_USED.equals(pctUseKbn) ? true : false;

		// 店舗名 電話番号 住所
		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(page.sCompanyCd, page.sOfficeCd);
		page.coOfficeMei = officeDto.getOfName();
		page.coOfficeTelNo = GrStr.nullChanged(officeDto.getOfTel1(), "");
		page.coOfficeAddress =  GrStr.nullChanged(page.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), "") +
										GrStr.nullChanged(officeDto.getOfAddress1(), "") +
										GrStr.nullChanged(officeDto.getOfAddress2(), "") +
										GrStr.nullChanged(officeDto.getOfAddress3(), "");
	}

	/**
	 * ページにクーポンを設定
	 *
	 * @param page	Hmml00700Pageクラス
	 */
	public void setPreviewCoupon(Hmml00700Page page) {

		page.sCompanyCd = page.redirectCompanyCd;
		page.sOfficeCd = 999999;
		page.termId = "999999";
		page.pctPrintCouponNo = 99999999;
		CompanyDto companyDto = this.companyDao.selectById(page.sCompanyCd);

		page.coOfficeMei = "XXXXX";						//店舗名
		page.coOfficeTelNo = "999-999-9999";			//電話番号
		page.coOfficeAddress = "XXXXXXXXXXXXXXXXX";		//住所

		page.coKaiinSyaMei = companyDto.getCoKaiinSyaMei();				//会員向け会社名
		page.pctTitle = page.redirectPctTitle;							//発行時タイトル
		page.pctWariSyu = page.redirectPctWariSyu;						//発行時割引種別
		page.gdsName = page.redirectGdsName;							//商品名
		page.pctDiscountKbn = page.redirectPctDiscountKbn;				//発行時割引区分
		page.pctDiscountPrice = page.redirectPctDiscountPrice;			//発行時割引円
		page.pctDiscountPercent = page.redirectPctDiscountPercent; 		//発行時割引％引き
		page.pctLimitFlg = page.redirectPctLimitFlg;					//発行時適応期限有無
		page.pctLimitDate = page.redirectPctLimitDate;					//発行時適応期限
		page.mcTextHtml = page.redirectMcTextHtml;						//クーポン内容（新規会員用）

		page.errCouponFlag = false;
		page.usedCouponFlag = false;
	}

}
