/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.util.List;

import jp.co.groony.hm.dao.CouponTargetConsumerDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.MarketingCouponDao;
import jp.co.groony.hm.dto.CouponTargetConsumerDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.util.GrDate;

/**
 * 手動設定用クーポン ロジック
 * @author shirokawa
 *
 */
public class Hmma02614Logic extends Hmma026Logic {
	
	/**
	 * マーケティングクーポンマスタTBL DAO
	 */
	public MarketingCouponDao marketingCouponDao;
	
	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;
	
	/**
	 * 手動設定クーポン対象者消費者種別TBL DAO
	 */
	public CouponTargetConsumerDao couponTargetConsumerDao;

	/**
	 * マーケティングクーポンマスタ取得
	 * @param
	 * @return
	 */
	public List<MarketingCouponDto> selectMarketingCoupon(final Integer companyCd, final String mcCouponKbn,final Integer tenpoGroupNo){
	
		//会社コード、区分によりマーケティングクーポンを取得
		return this.marketingCouponDao.selectByCompanyCdMcCouponKbntnpGrpNo(companyCd, mcCouponKbn, tenpoGroupNo);
	}
	
	
	/**
	 * 手動設定クーポン対象者消費者種別設定
	 */
	public int setCouponTargetConsumer(HansokuUserDto huDto, Integer mcCouponMastNo, String ctcConsumerKbn, boolean ctcConsumerKbnCheckbox){
		
		int cnt = 0;
		
		CouponTargetConsumerDto ctcDto;
		
		ctcDto = this.couponTargetConsumerDao.selectById(huDto.getCompanyCd(), mcCouponMastNo, ctcConsumerKbn);
		if(ctcConsumerKbnCheckbox){
			//手動設定クーポン対象者消費者種別が無かったら追加
			if(ctcDto == null){
				ctcDto = new CouponTargetConsumerDto();
				//データ設定
				ctcDto.setCompanyCd(huDto.getCompanyCd());
				ctcDto.setMcCouponMastNo(mcCouponMastNo);
				ctcDto.setCtcConsumerKbn(ctcConsumerKbn);
				
				ctcDto.setRegUser(huDto.getHaUserId());
				ctcDto.setRegDate(GrDate.getSysTimestamp());
				ctcDto.setUpdUser(huDto.getHaUserId());
				ctcDto.setTimestamp(GrDate.getSysTimestamp());
				
				//追加
				cnt = this.couponTargetConsumerDao.insert(ctcDto);
			}
		}else{
			//手動設定クーポン対象者消費者種別が有ったら削除
			if(ctcDto != null){
				cnt = this.couponTargetConsumerDao.delete(ctcDto);
			}
		}
		
		return cnt;
		
	}
	
	/**
	 * 商品取得
	 * @param
	 * @return
	 */
	public GoodsDto selectGoods(final Integer companyCd, final String goodsId){
	
		//会社コード、区分によりマーケティングクーポンを取得
		return this.goodsDao.selectById2(companyCd, goodsId);
	}
	
	/**
	 * 手動設定クーポン対象者消費者種別取得
	 */
	public List<CouponTargetConsumerDto> selectCouponTargetConsumer(Integer companyCd, Integer mcCouponMastNo){
		
		return this.couponTargetConsumerDao.selectByCompanyCdMcCouponMastNo(companyCd, mcCouponMastNo);
		
	}
	
	/**
	 * マーケティングクーポンマスタ削除
	 */
	public int delMarketingCoupon(final MarketingCouponDto mcDto){
		
		int cnt = this.marketingCouponDao.delete(mcDto);
		
		return cnt;

	}


}