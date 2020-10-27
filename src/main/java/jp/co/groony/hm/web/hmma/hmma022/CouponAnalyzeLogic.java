/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.PCouponTicketDao;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.CouponListDto;
import jp.co.groony.hm.dto.PCouponTicketDto;
import jp.co.groony.util.GrDate;


/**
 * 営業分析 クーポン分析共通ロジック
 * @author ootsubo
 *
 */
public class CouponAnalyzeLogic extends Hmma022Logic {

	/**
	 * クーポン一覧取得 DAO
	 */
	public CouponListDao couponListDao;

	/**
	 * 発行クーポン券 DAO
	 */
	public PCouponTicketDao pCouponTicketDao;

	/**
	 * 汎用マスタTBL DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 年代種別マスタ DAO
	 */
	public ConsumerKbnDao consumerKbnDao;
	/**
	 * 消費者種別取得
	 */
	public List<ConsumerKbnDto> selectConsumerKbn(Integer companyCd){

		/* Change start n.shinki 年代マスタの設定 */
//		List<HanyouMastDto> hanList = this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_CONSUMER_KBN);
//
//		//消費者種別未登録項目生成
//		HanyouMastDto haDto = new HanyouMastDto();

		List<ConsumerKbnDto> hanList = this.consumerKbnDao.selectListByCompanyCd(companyCd);

		//消費者種別未登録項目生成
		ConsumerKbnDto haDto = new ConsumerKbnDto();

		/* Change end n.shinki 年代マスタの設定 */

		haDto.setItemName(this.hmCommonLogic.getStrParam( null, null, "hmma022.null.consumerKbn"));

		//生成した消費者種別未登録項目をセット
		hanList.add(haDto);

		return hanList;

	}

	/**
	 * 発行クーポン取得
	 */
	public PCouponTicketDto selectPCouponTicket(final Integer companyCd, final CouponListDto clDto){

		return this.pCouponTicketDao.selectByCouponList(companyCd, clDto);

	}

	/**
	 * クーポン取得（クーポン番号（companyCd-officeCd-termId-pctPrintCouponNo）から取得）
	 */
	public CouponListDto selectCoupon(final String couponNo){

		String[] couponNoSplit = couponNo.split("-");

		return this.couponListDao.selectById(Integer.valueOf(couponNoSplit[0]), Integer.valueOf(couponNoSplit[1]), couponNoSplit[2], Integer.valueOf(couponNoSplit[3]));

	}

	/**
	 * クーポン一覧取得
	 * @param
	 * @return
	 */
	public List<CouponListDto> selectCouponList(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final Integer tenpoGroupNo){

		this.validata(staTime, endTime);

		//会社コードにより発行クーポン一覧を取得
		List<CouponListDto> clList = this.couponListDao.selectByCompanyCdStaTimeEndTime(companyCd, staTime, endTime, tenpoGroupNo);


		//表示用の値を設定
		int cnt = 1;
		for(CouponListDto clDto : (List<CouponListDto>) clList){

			//タイトルの設定
			if(clDto.getPctCouponKbn().equals(HmConst.MC_COUPON_KBN_MANUAL)){
				clDto.setPctTitleDisp(cnt + "." + clDto.getPctTitle());
			}else{
				clDto.setPctTitleDisp(cnt + ".自動クーポン");
			}

			//割引種別（会計 or 商品名）の設定
			if(clDto.getPctWariSyu().equals(HmConst.MC_WARI_SYU_GOODS)){
				clDto.setPctWariSyuGoodsDisp(clDto.getGdsGoodsName());
			}else{
				clDto.setPctWariSyuGoodsDisp("会計");
			}

			//割引区分（～円引 or ～％引）の設定
			if(clDto.getPctDiscountKbn().equals(HmConst.MC_DISCOUNT_KBN_YEN)){
				clDto.setPctDiscountDisp(clDto.getPctDiscountPrice() + "円引");
			}else{
				clDto.setPctDiscountDisp(clDto.getPctDiscountPercent() + "％引");
			}
			cnt++;
		}

		return clList;

	}

	/**
	 * クーポン比較
	 * @param clvDto
	 * @param clDto
	 * @return
	 */
	public boolean compareCoupon(CouponListDto clDto1,CouponListDto clDto2){

		if(this.compareInteger(clDto1.getPctCouponMastNo(),clDto2.getPctCouponMastNo()) &&
				this.compareString(clDto1.getPctCouponKbn(),clDto2.getPctCouponKbn()) &&
				clDto1.isPctLimitFlg() == clDto2.isPctLimitFlg() &&
				this.compareTimestamp(clDto1.getPctLimitDate(),clDto2.getPctLimitDate()) &&
				this.compareString(clDto1.getPctTitle(),clDto2.getPctTitle()) &&
				this.compareString(clDto1.getPctWariSyu(),clDto2.getPctWariSyu()) &&
				this.compareString(clDto1.getGdsGoodsName(),clDto2.getGdsGoodsName()) &&
				this.compareString(clDto1.getPctDiscountKbn(),clDto2.getPctDiscountKbn()) &&
				this.compareInteger(clDto1.getPctDiscountPrice(),clDto2.getPctDiscountPrice()) &&
				this.compareInteger(clDto1.getPctDiscountPercent(),clDto2.getPctDiscountPercent()) &&
				this.compareString(clDto1.getPctNote(), clDto2.getPctNote()) )
			{
				return true;
			}else{
				return false;
			}
	}

	/**
	 * 文字列比較
	 */
	public boolean compareString (String val1, String val2){

		try{
			if(val1.equals(val2)){
				return true;
			}else{
				return false;
			}
		}catch(NullPointerException e){
			//NULL同士の場合、同じ値とする
			if(val1 == null && val2 == null){
				return true;
			}else{
				return false;
			}
		}
	}

	/**
	 * 数値比較
	 */
	public boolean compareInteger (Integer val1, Integer val2){

		try{
			if(val1.equals(val2)){
				return true;
			}else{
				return false;
			}
		}catch(NullPointerException e){
			//NULL同士の場合、同じ値とする
			if(val1 == null && val2 == null){
				return true;
			}else{
				return false;
			}
		}
	}

	/**
	 * タイムスタンプ比較
	 */
	public boolean compareTimestamp (Timestamp val1, Timestamp val2){

		try{
			if(GrDate.timestampToStr(val1, "yyyyMMdd").equals(GrDate.timestampToStr(val2, "yyyyMMdd"))){
				return true;
			}else{
				return false;
			}
		}catch(NullPointerException e){
			//NULL同士の場合、同じ値とする
			if(val1 == null && val2 == null){
				return true;
			}else{
				return false;
			}
		}
	}


}
