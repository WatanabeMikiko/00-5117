/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MarketingCouponDao;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * レコメンド分析用クーポン ロジック
 * @author shirokawa
 *
 */
public class Hmma02613Logic extends Hmma026Logic {
	
	/**
	 * マーケティングクーポンマスタTBL DAO
	 */
	public MarketingCouponDao marketingCouponDao;

	/**
	 * 自動設定マーケティングクーポンマスタ取得
	 * @param
	 * @return
	 */
	public MarketingCouponDto selectMarketingCouponAuto(final Integer companyCd,Integer tenpoGroupNo){
	
		//会社コード、区分（自動設定）によりマーケティングクーポンを取得
		return this.marketingCouponDao.selectMcCouponAutoByCoTnpNo(companyCd,tenpoGroupNo);
	}
	
	/**
	 * マーケティングクーポンマスタ設定
	 */
	public int setMarketingCoupon(final Hmma02613Page page) throws Exception{
	
		MarketingCouponDto mcDto;
		int cnt;
		
		//元データが存在しない場合は追加、存在する場合は更新。
		if(page.mcDto == null){
			mcDto = new MarketingCouponDto();
			
			//データ設定
			mcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			mcDto.setMcCouponKbn(HmConst.MC_COUPON_KBN_AUTO);
			mcDto.setMcWariSyu(HmConst.MC_WARI_SYU_GOODS);//商品("1")を設定
			mcDto.setMcLimitFlg(page.mcLimitFlg);
			mcDto.setMcLimitDate(page.mcLimitDate);
			mcDto.setMcDiscountKbn(page.mcDiscountKbn);
			mcDto.setMcDiscountPercent(page.mcDiscountPercent);
			mcDto.setMcDiscountPrice(page.mcDiscountPrice);
			mcDto.setMcNote(page.mcNote);
			mcDto.setTenpoGroupNo(Integer.valueOf(page.schTenpoGroup));
			mcDto.setMcActive(page.mcActive);
			
			mcDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			mcDto.setRegDate(GrDate.getSysTimestamp());
			mcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			mcDto.setTimestamp(GrDate.getSysTimestamp());
			
			//追加
			cnt = this.marketingCouponDao.insert(mcDto);
			FacesMessageUtil.addInfoMessage("Iapp1263");
			
		}else{
			
			//元データ
			mcDto = page.mcDto;
			
			//データ設定
			mcDto.setMcLimitFlg(page.mcLimitFlg);
			mcDto.setMcLimitDate(page.mcLimitDate);
			mcDto.setMcDiscountKbn(page.mcDiscountKbn);
			mcDto.setMcDiscountPercent(page.mcDiscountPercent);
			mcDto.setMcDiscountPrice(page.mcDiscountPrice);
			mcDto.setMcNote(page.mcNote);
			mcDto.setMcActive(page.mcActive);
			
			mcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

			//更新
			try{
				cnt = this.marketingCouponDao.update(mcDto);
				FacesMessageUtil.addInfoMessage("Iapp1263");
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
		
		return cnt;

	}

}