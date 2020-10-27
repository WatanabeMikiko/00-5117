/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsSKey;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrStr;

/**
 * アプローチ商品の選択
 * @author ikemoto
 *
 */
public class Hmma02481Logic extends Hmma024Logic {

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品グループTBL DAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 店舗グループを条件に商品グループリストを取得
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param tenpoGroupDtoList 対象店舗グループ
	 * @return
	 */
	public List<GoodsGroupDto> getGoodsGroupDtoListByTenpoGroupNo(Hmma02481Page page, Integer tenpoGroupNo, List<TenpoGroupDto> tenpoGroupDtoList) {

		if (tenpoGroupNo == null) {
			return null;
		}
		TenpoGroupDto srcTenpoGroupDto = page.tenpoGroupLogic.getTenpoGroupDto(tenpoGroupNo);
		//単独店舗ならば店舗コードにより商品グループリストを返す
		if (HmConst.TENPO_GROUP_KBN_ONE.equals(srcTenpoGroupDto.getTenpoGroupKbn()) ){
			Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(tenpoGroupNo);
			return getGoodsGroupDtoListByOfficeCd(page.getHansokuUserDto().getCompanyCd(), officeCd);
		}

		//店舗グループ番号リスト
		ArrayList<Integer> tenpoGroupNolist = new ArrayList<Integer>();
		for (TenpoGroupDto tenpoGroupDto : tenpoGroupDtoList) {
			tenpoGroupNolist.add(tenpoGroupDto.getTenpoGroupNo());
		}

		return goodsGroupDao.selectByTenpoGroupList(page.getHansokuUserDto().getCompanyCd(), tenpoGroupNolist);
	}

	/**
	 * 店舗コードを条件に商品グループリストを取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<GoodsGroupDto> getGoodsGroupDtoListByOfficeCd(Integer companyCd, Integer officeCd) {

		return goodsGroupDao.selectExistsGoodsByOfficeCd(companyCd, officeCd);
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsDto> selectGoodsBySkey(final Hmma02481Page page, String schGoodsGroup){

		GoodsSKey skey = this.setGoodsSKey(page, schGoodsGroup);

		return this.goodsDao.selPageBySchKey(
				skey,
				HmConst.SORT_GOODSNAME_ASC,
				0,
				999999);
	}

	/**
	 * 検索キーの設定
	 */
	private GoodsSKey setGoodsSKey(final Hmma02481Page page, String schGoodsGroup){

		GoodsSKey skey = new GoodsSKey();
		skey.setSchCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//絞込みキー
		skey.setSchGoodsGroup(schGoodsGroup);	//商品グループ

		//アプローチ商品を登録する商品は検索対象から除外
		if (!GrStr.isBlank(page.goodsId)) {
			skey.setExcludeGoodsId(page.goodsId);
		}

		Integer tenpoGroupNo02481 = page.tenpoGroup;
		Integer officeCd = page.officeCd02471;

		//一括
		if (HmConst.REGISTER_ALL.equals(page.gdsApproachFlg)) {
    		//単独店舗ならば店舗コードによる検索
    		TenpoGroupDto srcTenpoGroupDto = page.tenpoGroupLogic.getTenpoGroupDto(tenpoGroupNo02481);
    		if (HmConst.TENPO_GROUP_KBN_ONE.equals(srcTenpoGroupDto.getTenpoGroupKbn()) ){
    			officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(tenpoGroupNo02481);
    			tenpoGroupNo02481 = null;
    		}
    	//店舗ごと
		} else {
			tenpoGroupNo02481 = null;
		}

		//選択された店舗グループから親の店舗グループ一覧を取得（商品表示用）
		List<TenpoGroupDto> tgList = null;
		//店舗グループが指定された場合（一括設定）
		if (tenpoGroupNo02481 != null) {

    		//対象店舗グループリスト
    		List<Integer> tenpoGroupNoList = new ArrayList<Integer>();
    		List<TenpoGroupDto> tenpoGroupDtoList = page.tenpoGroupLogic.getFollowers(page.getHansokuUserDto().getCompanyCd(), tenpoGroupNo02481);
    		for(TenpoGroupDto tgDto:tenpoGroupDtoList){
				tenpoGroupNoList.add(tgDto.getTenpoGroupNo());
    		}
    		skey.setParentTenpoGroup(tenpoGroupNoList);

		//店舗コードが指定された場合（店舗ごと設定）
		} else if (officeCd != null) {
    		tgList = page.tenpoGroupLogic.tenpoGroupDao.selectByOfficeCd(officeCd);

    		//取得した店舗グループ一覧から店舗グループNOを取り出しリストにする
    		List<Integer> schTenpoGroupNoList = new ArrayList<Integer>();
    		for(TenpoGroupDto tgDto:tgList){
    			schTenpoGroupNoList.add(tgDto.getTenpoGroupNo());
    		}
    		skey.setParentTenpoGroup(schTenpoGroupNoList);
    		//skey.setSchTenpoGroupNoList(schTenpoGroupNoList);
		}

		skey.setSchTechFlg(true);
		skey.setSchSellFlg(true);
		skey.setSchWorkFlg(false);

		return skey;
	}

}
