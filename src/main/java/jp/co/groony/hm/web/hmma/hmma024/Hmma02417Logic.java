/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 業務商品の編集　ロジック
 * @author shirokawa
 *
 */
public class Hmma02417Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 業務商品TBL DAO
	 */
	public GoodsWorkDao goodsWorkDao;

	/**
	 * 業務商品明細TBL DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * 画面ロジック
	 */
	public transient Hmma02400Logic hmma02400Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 商品編集
	 * @param  ページクラス
	 */
	public int updGoodsWork(final Hmma02417Page page){

		int cnt = 0;
		//商品TBL更新
		final GoodsWorkDto goodsWorkDto4Upd = this.setGoodsWorkDto(page);
		try{
			cnt = this.goodsWorkDao.update(goodsWorkDto4Upd);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;

	}

	/**
	 * 画面情報を業務商品テーブルDTOに設定
	 * @param  ページクラス
	 * @return DTO
	 */
	private GoodsWorkDto setGoodsWorkDto(final Hmma02417Page page){

		GoodsWorkDto goodsWorkDto = new GoodsWorkDto();

		//会社コード
		goodsWorkDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//商品ID
		goodsWorkDto.setGwGoodsWorkId(page.goodsWorkDto4Upd.getGwGoodsWorkId());
		//店舗グループ
		goodsWorkDto.setTenpoGroupNo(page.tenpoGroupWork);
		//商品グループ
		goodsWorkDto.setGwGoodsGroupWork(page.goodsGroupWork);
		//商品名
		goodsWorkDto.setGwGoodsWorkName(page.goodsWorkName);
		//フリガナ
		if(!GrStr.isBlank(page.goodsWorkNameKana)){
			goodsWorkDto.setGwGoodsWorkNameKana(page.goodsWorkNameKana);
			goodsWorkDto.setGwGoodsWorkKashira(page.goodsWorkNameKana.substring(0,1));
		}
		//売上区分
		goodsWorkDto.setGwSalesKbn(HmConst.GOODS_SALES_KBN_WORK);
		//仕入先
		goodsWorkDto.setGwSupplierFlg(page.gwSupplierFlg);
		//公開商品コード
		goodsWorkDto.setGwPublicGoodsCd(page.gwPublicGoodsCd);
		//メーカー品番
		goodsWorkDto.setGwManufacturerPartNumber(page.gwManufacturerPartNumber);

		goodsWorkDto.setSysInfo(
				page.goodsWorkDto4Upd.getRegUser(), page.goodsWorkDto4Upd.getRegDate(), page.getHansokuUserDto().getHaUserId(), page.goodsWorkDto4Upd.getTimestamp());

		//商品原価
		goodsWorkDto.setGwGoodsCostFlg(page.gwGoodsCostFlg);

		return goodsWorkDto;
	}

	/**
	 * 業務商品明細編集
	 * @param  ページクラス
	 * @return 更新件数
	 */
	public int[] updGoodsWorkDetails(Hmma02417Page page) {

		int cnt = 0;

		// 編集対象商品に同一商品が定義されている場合に対向商品の同一商品をクリアーする
		if ( null != page.sameGoodsSellSelected && null != page.oldSameGoodsSellId && false == page.sameGoodsSellSelected.equals(page.oldSameGoodsSellId) ) {
			// 同一商品が変更されている場合
			this.hmma02400Logic.clearSameGoodsWorkInfo(page.getHansokuUserDto().getCompanyCd(), page.goodsWorkId) ;
		}

		// 対象店舗が減る場合もあるので先にdelete文を発行
		this.goodsWorkDetailsDao.deleteBeforInsert(page.getHansokuUserDto().getCompanyCd(),page.goodsWorkId);
		if (page.goodsWorkDetailsItems == null) {
			setNewTenpoItems(page);
		}

		// 自商品の明細情報を登録する
		boolean unsetSameGoodsWorkIdFlg = false ;
		for (GoodsWorkDetailsDto gwdDto : page.goodsWorkDetailsItems) {

			gwdDto.setGwdGoodsWorkId(page.goodsWorkDto4Upd.getGwGoodsWorkId());
			gwdDto.setSysInfo(
					page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(),
					page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
			GoodsWorkDetailsDto goodsWorkDetails = this.setGoodsWorkDetailsDto(page, gwdDto) ;
			cnt += this.goodsWorkDetailsDao.insert(goodsWorkDetails);

			if (HmConst.TENPO_GROUP_NAME_ALL.equals(page.tenpoGroupNameHid)) {
				if (page.removedGoodsWorkDetailsItems != null && page.removedGoodsWorkDetailsItems.size() > 0) {
					for (GoodsWorkDetailsDto rgwdDto : page.removedGoodsWorkDetailsItems) {
						GoodsWorkDetailsDto removedGoodsWorkDetails = this.setGoodsWorkDetailsDto(page, rgwdDto);
						// 全店商品登録時商品非表示店舗フラグ設定
						removedGoodsWorkDetails.setGwdGoodsExcludeShop(true);
						if ( true == unsetSameGoodsWorkIdFlg ) {
							removedGoodsWorkDetails.setGwdSameGoodsSellId(null) ;
						}
						cnt += this.goodsWorkDetailsDao.insert(removedGoodsWorkDetails);
					}
				}
			}

			if ( null != page.sameGoodsSellSelected && false == page.sameGoodsSellSelected.equals(page.oldSameGoodsSellId) ) {
				if ( null != goodsWorkDetails.getGwdSameGoodsSellId() ) {
					GoodsDetailsDto goodsDetails = this.goodsDetailsDao.selectById(goodsWorkDetails.getCompanyCd(), goodsWorkDetails.getGwdSameGoodsSellId(), goodsWorkDetails.getOfficeCd()) ;
					if ( null != goodsDetails && null != goodsDetails.getGddSameGoodsWorkId() && true != goodsDetails.getGddSameGoodsWorkId().equals("0") && goodsWorkDetails.getGwdSameGoodsSellId() != goodsDetails.getGddSameGoodsWorkId()) {
						unsetSameGoodsWorkIdFlg = true ;
					}
				}
			}
		}

		// 対向商品の同一商品情報を設定する
		if ( false == unsetSameGoodsWorkIdFlg ) {
			for (GoodsWorkDetailsDto gwdDto : page.goodsWorkDetailsItems) {
				GoodsWorkDetailsDto goodsWorkDetails = this.setGoodsWorkDetailsDto(page, gwdDto) ;
				if ( null != goodsWorkDetails.getGwdSameGoodsSellId() ) {
					GoodsDetailsDto goodsDetails = this.goodsDetailsDao.selectById(goodsWorkDetails.getCompanyCd(), goodsWorkDetails.getGwdSameGoodsSellId(), goodsWorkDetails.getOfficeCd()) ;
					if ( null != goodsDetails && (null == goodsDetails.getGddSameGoodsWorkId() || true == goodsDetails.getGddSameGoodsWorkId().equals("0")) ) {
						this.goodsDetailsDao.updateSameGoodsWorkId(goodsWorkDetails.getCompanyCd(), goodsWorkDetails.getGwdSameGoodsSellId(), goodsWorkDetails.getOfficeCd(), goodsWorkDetails.getGwdGoodsWorkId()) ;
					}
				}
			}
		}

		//使用回数算出 一括設定
		if(page.setFlg) {
			if (page.goodsWorkDetailsDtoItems != null) {
				for (GoodsWorkDetailsDto gwdDto : page.goodsWorkDetailsDtoItems) {
					GoodsWorkDetailsDto goodsWorkDetails = this.setGoodsWorkDetailsDto(page, gwdDto) ;

					cnt += this.goodsWorkDetailsDao.updateGoodsWorkUsageCountDspOrder(goodsWorkDetails.getCompanyCd(), goodsWorkDetails.getGwdGoodsWorkId(),
							goodsWorkDetails.getGoodsWorkUsageCountKbn(), goodsWorkDetails.getGoodsWorkUsageCountDspOrder());
				}
			}
		} else {
			if (page.goodsWorkDetailsDtoItems != null) {
				for (GoodsWorkDetailsDto gwdDto : page.goodsWorkDetailsDtoItems) {
					GoodsWorkDetailsDto goodsWorkDetails = this.setGoodsWorkDetailsDto(page, gwdDto) ;

					cnt += this.goodsWorkDetailsDao.updateGoodsWorkUsageCountKbnAndDspOrder(goodsWorkDetails.getCompanyCd(),
							goodsWorkDetails.getOfficeCd(), goodsWorkDetails.getGwdGoodsWorkId(), goodsWorkDetails.getGoodsWorkUsageCountKbn(), goodsWorkDetails.getGoodsWorkUsageCountDspOrder());
				}
			}
		}
		int ret[] = new int[2];
		ret[0] = cnt;
		if ( false == unsetSameGoodsWorkIdFlg ) {
			ret[1] = 0 ;
		} else {
			ret[1] = 1 ;
		}

		return ret;
	}

	/**
	 * 画面情報を業務商品明細テーブルDTOに設定
	 * @param  ページクラス
	 * @return 業務商品明細DTO
	 */
	private GoodsWorkDetailsDto setGoodsWorkDetailsDto(Hmma02417Page page, GoodsWorkDetailsDto gwdDto) {

		//仕入先
		if(HmConst.REGISTER_ALL.equals(page.gwSupplierFlg)){
			gwdDto.setGwdSupplierCd(page.gwdSupplierCd);
		}

		//商品原価
		if(HmConst.REGISTER_ALL.equals(page.gwGoodsCostFlg)){
			gwdDto.setGwdGoodsCost(page.gwdGoodsCost);
		}

		//同一商品
		if("0" != page.sameGoodsSellSelected){
			gwdDto.setGwdSameGoodsSellId(page.sameGoodsSellSelected);
		}

		gwdDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

		return gwdDto;
	}

	/**
	 * 店舗変更時にItemsを再セットする
	 * @param page
	 */
	public void setNewTenpoItems(Hmma02417Page page) {
		page.goodsWorkDetailsItems =
			goodsWorkDetailsDao.selectByTenpoGroupNo(Integer.valueOf(page.tenpoGroup));
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsDto> selectGoodsSellList(final Integer companyCd, final Integer tenpoGroup){
		return this.goodsDao.selectGoodsSellList(companyCd, HmConst.GOODS_SALES_KBN_SELL, tenpoGroup);
	}

}
