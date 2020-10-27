/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsGroupWorkDao;
import jp.co.groony.hm.dao.GoodsSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsGroupWorkDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;


/**
 * 商品一覧
 * @author shirokawa
 *
 */
public class Hmma0244CLogic extends HmmaLogic {


	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;
	/**
	 * 業務商品グループDAO
	 */
	public GoodsGroupWorkDao goodsGroupWorkDao;

	/**
	 * 全件数取得
	 * @return
	 */
	public int selectGoodsCnt(final Hmma0244CPage page) {

		GoodsSKey skey = this.setGoodsSKey(page);

		return this.goodsDao.selCntBySchKey(skey);
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsDto> selectGoodsBySkey(final Hmma0244CPage page){

		GoodsSKey skey = this.setGoodsSKey(page);

		return this.goodsDao.selPageBySchKey(
				skey,
				page.sortType0244C,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 商品グループ一覧取得
	 * @param
	 * @return
	 */
	public List<FormListDto> selectGoodsGroup(final Hmma0244CPage page){


		GoodsSKey skey = this.setGoodsSKey(page);

		List<GoodsGroupDto> goodsGroupDtoList = new ArrayList<GoodsGroupDto>();
		List<GoodsGroupWorkDto> gdsGrpWorkList = new ArrayList<GoodsGroupWorkDto>();
		if( skey.getParentTenpoGroup().size() > 0 ) {
			 goodsGroupDtoList = this.goodsGroupDao.selectByTenpoGroupList(page.getHansokuUserDto().getCompanyCd(), skey.getParentTenpoGroup());
			 gdsGrpWorkList = this.goodsGroupWorkDao.selectByFamCoTenpoNo(
						page.getHansokuUserDto().getCompanyCd(),
						skey.getChildTenpoGroup(),
						skey.getParentTenpoGroup());
		} else {
			 goodsGroupDtoList = this.goodsGroupDao.selectByCoNo(page.getHansokuUserDto().getCompanyCd());
			 gdsGrpWorkList = this.goodsGroupWorkDao.selectByCompanyCd(page.getHansokuUserDto().getCompanyCd());

		}

		List<FormListDto> schGoodsGroupItems = new ArrayList<FormListDto>();
		for (GoodsGroupDto ggDto : goodsGroupDtoList) {
			schGoodsGroupItems.add(new FormListDto(ggDto.getGoodsGroupName(), ggDto.getGoodsGroup()));
		}
		for(GoodsGroupWorkDto ggwDto : gdsGrpWorkList){
			schGoodsGroupItems.add(new FormListDto(ggwDto.getGoodsGroupWorkName(), ggwDto.getGoodsGroupWork()));
		}

		return schGoodsGroupItems;
	}


	/**
	 * 検索キーの設定
	 */
	private GoodsSKey setGoodsSKey(final Hmma0244CPage page){

		GoodsSKey skey = new GoodsSKey();
		skey.setSchCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//通常検索キー
		skey.setSchGoodsId(page.schGoodsId);		//商品ID
		skey.setSchGoodsName(page.schGoodsName);	//商品名
		//五十音検索キー
		skey.setSchKashira(page.schKashira);
		//絞込みキー
		skey.setSchGoodsGroup(page.schGoodsGroup);	//商品グループ
		skey.setSchMaterialGroup(page.schMaterialGroup);	//原材料コード

		//店舗グループ
//		List<Integer> schTenpoGroupNoList = new ArrayList<Integer>();
//		schTenpoGroupNoList.add(Integer.valueOf(page.schTenpoGroup));
//		skey.setSchTenpoGroupNoList(schTenpoGroupNoList);

		//選択された店舗グループから親の店舗グループ一覧を取得（商品表示用）
		List<TenpoGroupDto> tgList = new ArrayList<TenpoGroupDto>();
		if( page.schTenpoGroup != null ) {
			tgList = page.tenpoGroupLogic.getUpTenpoGroupList(Integer.valueOf(page.schTenpoGroup));
		}

		//取得した店舗グループ一覧から店舗グループNOを取り出しリストにする
		List<Integer> schTenpoGroupNoList = new ArrayList<Integer>();
		for(TenpoGroupDto tgDto:tgList){
			schTenpoGroupNoList.add(tgDto.getTenpoGroupNo());
		}
		skey.setParentTenpoGroup(schTenpoGroupNoList);

		//自店舗の権限内にある店舗一覧を取得する。
		List<TenpoGroupDto> tgcList =
				page.tenpoGroupLogic.getTenpoGroup(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(), true, true, true);

		List<Integer> childTenpoGroupList = new ArrayList<Integer>();
		for(TenpoGroupDto tgDto:tgcList){
			childTenpoGroupList.add(tgDto.getTenpoGroupNo());
		}
		skey.setChildTenpoGroup(childTenpoGroupList);

		skey.setSchTechFlg(false);
		skey.setSchSellFlg(true);
		skey.setSchWorkFlg(true);

		return skey;
	}

}
