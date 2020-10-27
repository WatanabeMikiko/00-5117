/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmk/hmmk007/Hmmk00700Logic.java,v 1.1 2010/09/02 05:47:53 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/09/02 05:47:53 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmk.hmmk007;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.MarketingCouponDao;
import jp.co.groony.hm.dao.PCouponTicketDao;
import jp.co.groony.hm.dao.PCouponTicketHistoryDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.hm.dto.PCouponTicketDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;

/**
 * 新規会員クーポン表示　ロジック
 * 
 * @author kakuta
 */
public class Hmmk00700Logic extends HmmkLogic {
		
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
	 * ページにクーポンを設定
	 * 
	 * @param page	Hmmk00700Pageクラス
	 */
	public void setCoupon(Hmmk00700Page page) {
	
		CompanyDto companyDto = this.companyDao.selectById(page.companyCd);
		
		page.coKaiinSyaMei = companyDto.getCoKaiinSyaMei();				//会員向け会社名
		
		page.coLogoImage = companyDto.getCoLogoImage();					//会社ロゴ
		
		PCouponTicketDto pctDto = 
			this.pCouponTicketDao.selectByPctCouponKey(
					page.companyCd, page.officeCd, page.termId, page.pctPrintCouponNo, page.pctCouponKey);
		
		if (pctDto == null) {
			page.errCouponFlag = true;
			return;
		}
		
		MarketingCouponDto mcDto = 
			this.marketingCouponDao.selectById(page.companyCd, pctDto.getPctCouponMastNo());
		
		page.pctTitle = pctDto.getPctTitle();							//発行時タイトル
		page.pctWariSyu = pctDto.getPctWariSyu();						//発行時割引種別
		
		page.gdsName = null;											//商品名
		if (HmConst.MC_WARI_SYU_GOODS.equals(page.pctWariSyu)) {
			if (pctDto.getGoodsId() != null) {
				GoodsDto gDto = this.goodsDao.selectById(page.companyCd, pctDto.getGoodsId());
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
		page.pctLimitFlg = pctDto.isPctLimitFlg();						//発行時適応期限有無
		page.pctLimitDate = page.pctLimitFlg 
			? pctDto.getPctLimitDate() : null;							//発行時適応期限
		page.mcTextHtml = mcDto.getMcTextHtml();						//クーポン内容（新規会員用）
		
		// 使用済み判定
		String pctUseKbn = pCouponTicketHistoryDao.selectPctUseKbn(
			pctDto.getCompanyCd(), pctDto.getOfficeCd(), pctDto.getTermId(), pctDto.getPctPrintCouponNo());
		page.usedCouponFlag = HmConst.PCT_USE_KBN_USED.equals(pctUseKbn) ? true : false;
		
	}

	/**
	 * ページにクーポンを設定
	 * 
	 * @param page	Hmmk00700Pageクラス
	 */
	public void setPreviewCoupon(Hmmk00700Page page) {
	
		page.companyCd = page.redirectCompanyCd;
		page.officeCd = 999999;
		page.termId = "999999";
		page.pctPrintCouponNo = 99999999;
		CompanyDto companyDto = this.companyDao.selectById(page.companyCd);
		
		page.coKaiinSyaMei = companyDto.getCoKaiinSyaMei();				//会員向け会社名
		page.coLogoImage = companyDto.getCoLogoImage();					//会社ロゴ
		page.pctTitle = page.redirectPctTitle;							//発行時タイトル
		page.pctWariSyu = page.redirectPctWariSyu;						//発行時割引種別
		page.gdsName = page.redirectGdsName;							//商品名
		page.pctDiscountKbn = page.redirectPctDiscountKbn;				//発行時割引区分
		page.pctDiscountPrice = page.redirectPctDiscountPrice;			//発行時割引円
		page.pctDiscountPercent = page.redirectPctDiscountPercent; 		//発行時割引％引き
		page.pctLimitFlg = page.redirectPctLimitFlg;					//発行時適応期限有無
		page.pctLimitDate = page.redirectPctLimitDate; 					//発行時適応期限
		page.mcTextHtml = page.redirectMcTextHtml;						//クーポン内容（新規会員用）
		
		page.errCouponFlag = false;
		page.usedCouponFlag = false;
	}
}
