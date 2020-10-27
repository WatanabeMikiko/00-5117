/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma090/Hmma09054Logic.java,v 1.2 2010/09/07 03:53:35 anzawa Exp $
 * VERSION   : $Revision: 1.2 $
 * DATE      : $Date: 2010/09/07 03:53:35 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MarketingCouponDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.MarketingCouponDto;

/**
 * 会員募集設定 ロジック
 * @author kakuta
 */
public class Hmma09054Logic extends Hmma090Logic {
	
	/**
	 * マーケティングクーポンマスタ Dao
	 */
	public MarketingCouponDao marketingCouponDao;
	
	/**
	 * POS管理 Dao
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * 新規会員登録用クーポンリスト取得
	 */
	public List<MarketingCouponDto> getCouponList(Integer companyCd) {
		
		List<MarketingCouponDto> list = 
			marketingCouponDao.selectByCompanyCdMcCouponKbn(companyCd, HmConst.MC_COUPON_KBN_KAIIN);
		
		MarketingCouponDto mcDto = new MarketingCouponDto();
		mcDto.setMcCouponMastNo(0);
		mcDto.setMcTitle("クーポンを発行しない");
		
		list.add(0, mcDto);
		
		return list;
	}

	/**
	 * 対象のクーポンが設定されているか判断
	 * @return true:設定されている、false：設定されていない
	 */
	public boolean chkUseMcCouponMastNo(Integer companyCd, Integer officeCd, Integer mcCouponMastNo) {
		
		if (0 < posSystemManageDao.selectCountByMcCouponMastNo(companyCd, officeCd, mcCouponMastNo))
			return true;
		
		return false;
	}

	/**
	 * マーケティングクーポンからクーポンマスタ番号のレコードを削除
	 * @param companyCd			会社コード
	 * @param mcCouponMastNo	クーポンマスタ番号
	 */
	public void delMarketingCoupon(MarketingCouponDto mcDto) {
		
		marketingCouponDao.delete(mcDto);
	}

//	/**
//	 * 発行するクーポンを取得
//	 * @param companyCd
//	 * @param officeCd
//	 * @param marketingCouponItems
//	 */
//	public Integer getPsmKaiinCouponMastNo(Integer companyCd, Integer officeCd) {
//		
//		PosSystemManageDto psmDto = this.posSystemManageDao.selectByCoOfId(companyCd, officeCd);
//		
//		return psmDto.getPsmKaiinCouponMastNo();
//	}
}
