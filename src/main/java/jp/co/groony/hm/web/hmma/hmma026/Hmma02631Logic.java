/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dao.CouponTargetConsumerDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.MarketingCouponDao;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.CouponTargetConsumerDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 手動設定用クーポン ロジック
 * @author shirokawa
 *
 */
public class Hmma02631Logic extends Hmma026Logic {

	/**
	 * マーケティングクーポンマスタTBL DAO
	 */
	public MarketingCouponDao marketingCouponDao;

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品詳細TBL DAO
	 * @author shimajiri;2010/10/21
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 手動設定クーポン対象者消費者種別TBL DAO
	 */
	public CouponTargetConsumerDao couponTargetConsumerDao;

	/**
	 * マーケティングクーポンマスタ設定
	 */
	public int setMarketingCoupon(final Hmma02631Page page){

		int cnt;
		/*
		 * @author shimajiri:2010/10/21
		 */
		if( page.mcWariSyu.equals( "1" ) ){
			List<GoodsDetailsDto> list = new ArrayList<GoodsDetailsDto>();
			list = this.goodsDetailsDao.selectByComCdGoodsId(page.mcGoodsId, page.getHansokuUserDto().getCompanyCd());
			for(GoodsDetailsDto dto:list){
				if(true == dto.isGddPriceInputFlg()){
					throw new SRuntimeException("Eapp1261");
				}
			}
		}

		//マーケティングクーポンマスタ設定
		MarketingCouponDto mcDto;

		//元データ
		mcDto = page.mcDto;

		//データ設定
		mcDto.setMcLimitFlg(page.mcLimitFlg);
		mcDto.setMcLimitDate(page.mcLimitDate);
		mcDto.setMcWariSyu(page.mcWariSyu);
		mcDto.setMcGoodsId(page.mcGoodsId);
		mcDto.setMcTitle(page.mcTitle);
		mcDto.setMcDiscountKbn(page.mcDiscountKbn);
		mcDto.setMcDiscountPercent(page.mcDiscountPercent);
		mcDto.setMcDiscountPrice(page.mcDiscountPrice);
		mcDto.setMcNote(page.mcNote);
		mcDto.setMcActive(page.mcActive);

		mcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

		//更新
		try{
			cnt = this.marketingCouponDao.update(mcDto);

		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		//手動設定クーポン対象者消費者種別設定
		for(ConsumerKbnDto dtoConsumerKbn : page.consumerKbnItems) {
			boolean isCheck = dtoConsumerKbn.isChkConsumerKbn();
			this.setCouponTargetConsumer(
					page.getHansokuUserDto(), mcDto.getMcCouponMastNo(),
					dtoConsumerKbn.getConsumerKbnCd(), isCheck);
		}

		FacesMessageUtil.addInfoMessage("Iapp1263");
		return cnt;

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

}