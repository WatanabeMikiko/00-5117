/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsSKey;
import jp.co.groony.hm.dao.GoodsSectionDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;

/**
 * 税率一括設定
 * @author T.Obara
 *
 */
public class Hmma024B2Logic extends Hmma024Logic {

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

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
	 * 店舗グループマッピング DAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 商品部門DAO
	 */
	public GoodsSectionDao goodsSectionDao;

	/**
	 * 全件数取得
	 * @return
	 */
	public int selectGoodsCnt(final Hmma024B2Page page) {

		GoodsSKey skey = this.setGoodsSKey(page);

		return this.goodsDao.selCntBySchKey(skey);
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsDto> selectGoodsBySkey(final Hmma024B2Page page){

		GoodsSKey skey = this.setGoodsSKey(page);

		return this.goodsDao.selPageBySchKey(
				skey,
				page.sortType024B2,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 検索キーの設定
	 */
	private GoodsSKey setGoodsSKey(final Hmma024B2Page page){

		GoodsSKey skey = new GoodsSKey();

		// 会社コード
		skey.setSchCompanyCd(page.getHansokuUserDto().getCompanyCd());
		// 技術チェックボックス
		skey.setSchTechFlg(page.schTeq);
		// 店販チェックボックス
		skey.setSchSellFlg(page.schGoods);

		//自分を含めた親店舗一覧を取得する。
		List<TenpoGroupDto> parentList = this.tenpoGroupLogic.getUpTenpoGroupList(page.getHansokuUserDto().getTenpoGroupNo());

		//親店舗グループNOリスト
		List<Integer> parentTenpoGroupNoList = new ArrayList<Integer>();

		for(TenpoGroupDto tgDto:parentList){
			//自分を除いた親店舗情報を追加する。
			if(!tgDto.getTenpoGroupNo().equals(page.getHansokuUserDto().getTenpoGroupNo())){
				parentTenpoGroupNoList.add(tgDto.getTenpoGroupNo());
			}
		}

		skey.setParentTenpoGroup(parentTenpoGroupNoList);

		//自店舗の権限内にある店舗一覧を取得する。
		List<TenpoGroupDto> childList =
			this.tenpoGroupLogic.getTenpoGroup(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(), true, true, true);

		//子店舗グループNOリスト
		List<Integer> childTenpoGroupNoList = new ArrayList<Integer>();

		for(TenpoGroupDto tgDto:childList){
			childTenpoGroupNoList.add(tgDto.getTenpoGroupNo());
		}
		skey.setChildTenpoGroup(childTenpoGroupNoList);

		// 所属店舗グループ
		if (page.tenpoGroup != null) {
			skey.setSchTenpoGroupNo(tenpoGroupMappingDao.selectTenpoGroupNoByOfficeCd(page.getHansokuUserDto().getCompanyCd(), page.tenpoGroup));
		} else {
			skey.setSchTenpoGroupNo(new ArrayList<Integer>());
		}

		// 商品グループ
		if (null != page.schGoodsGroup) {
			skey.setSchGoodsGroup(page.schGoodsGroup);
		}

		// 商品名
		if (null != page.schGoodsName) {
			skey.setSchGoodsName(page.schGoodsName);
		}

		//部門コード
		skey.setSchSectionCd(page.schSectionCd);

		return skey;
	}

//	public boolean groupTenpoDispOn(final Integer companyCd) {
//		String[] customizeTenpogroupCompanyCdList;
//		try {
//			customizeTenpogroupCompanyCdList = this.hmProp.rPropStr(HmConst.HMMA_TENPOGROUP_COMPANY_PROPKEY).split(",");
//			for(String customizeTenpogroupCompanyCd : customizeTenpogroupCompanyCdList){
//				Integer cCompanyCd = Integer.parseInt(customizeTenpogroupCompanyCd);
//				if(companyCd.equals(cCompanyCd)){
//					//店舗グループ機能あり
//					return true;
//				}
//			}
//		} catch (IOException e) {
//			return false;
//		}
//		return false;
//	}
//
	public void updateTax(Hmma024B2Page page, List<GoodsDto> goodsDtoList) {

        for(GoodsDto gdDto : (List<GoodsDto>) goodsDtoList){
        	// チェックされているものを更新
        	if(gdDto.isDelflg()){
        		if ("消費税".equals(page.schTaxGroup)) {
        			goodsDao.updateGdsGoodsTaxCd(gdDto.getCompanyCd(), gdDto.getGdsGoodsId(), null);
        		}
        		else {
        			goodsDao.updateGdsGoodsTaxCd(gdDto.getCompanyCd(), gdDto.getGdsGoodsId(), Integer.parseInt(page.schTaxGroup));
        		}
        	}
        }
	}

	/**
	 * 部門リスト
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getListByExistGoodsGroup(Integer companyCd) {

		List<GoodsSectionDto> goodsSectionDtoList = this.goodsSectionDao.selectListByExistGoodsGroup(companyCd);
		List<FormListDto> formListDtoList = new ArrayList<FormListDto>();
		for (GoodsSectionDto goodsSectionDto : goodsSectionDtoList) {
			formListDtoList.add(new FormListDto(goodsSectionDto.getSectionName(), goodsSectionDto.getSectionCd().toString()));
		}

		return formListDtoList;
	}

}
