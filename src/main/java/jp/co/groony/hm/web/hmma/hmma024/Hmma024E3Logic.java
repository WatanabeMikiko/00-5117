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
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;


/**
 * チケット商品検索
 * @author a.satou
 *
 */
public class Hmma024E3Logic extends HmmaLogic {


	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品グループTBL DAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 全件数取得
	 * @return
	 */
	public int selectGoodsCnt(final Hmma024E3Page page) {


		if (page.schGdsTicketKbn024E3 == null) {
			return 0;
		}

		GoodsSKey skey = this.setGoodsSKey(page);

		return this.goodsDao.selCntBySchKey(skey);
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsDto> selectGoodsBySkey(final Hmma024E3Page page){

		if (page.schGdsTicketKbn024E3 == null) {
			return null;
		}

		GoodsSKey skey = this.setGoodsSKey(page);

		return this.goodsDao.selPageBySchKey(
				skey,
				page.sortType024E3,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 検索キーの設定
	 */
	private GoodsSKey setGoodsSKey(final Hmma024E3Page page){

		GoodsSKey skey = new GoodsSKey();
		skey.setSchCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//通常検索キー
		skey.setSchGoodsId(page.schGoodsId024E3);		//商品ID
		skey.setSchGoodsName(page.schGoodsName024E3);	//商品名
		//五十音検索キー
		skey.setSchKashira(page.schKashira024E3);
		//絞込みキー
		skey.setSchGoodsGroup(page.schGoodsGroup024E3);	//商品グループ

		//チケット区分
		skey.setSchTicketKbn(page.schGdsTicketKbn024E3);
		//コースチケットの場合、会計時入力チケットを除外
		if(skey.getSchTicketKbn().equals(HmConst.GDS_TICKET_KBN_COURSE_TICKET)) {
			skey.setExcludeFlexibleTicket(true);
		}

		skey.setSchTechFlg(true);
		skey.setSchSellFlg(false);
		skey.setSchWorkFlg(false);

		return skey;
	}

	/**
	 * チケットが登録されている商品グループリストを取得
	 *
	 * @param companyCd
	 * @param gdsTicketKbn
	 * @return
	 */
	public List<FormListDto> getTicketsGoodsGroupDtoList(Integer companyCd, String gdsTicketKbn) {

		if (gdsTicketKbn == null) {
			return null;
		}

		ArrayList<FormListDto> list = new ArrayList<FormListDto>();
		List<GoodsGroupDto> goodsGroupDtoList = goodsGroupDao.selectTicketsGoodsGroupList(companyCd, gdsTicketKbn);
		for (GoodsGroupDto goodsGroupDto : goodsGroupDtoList) {
			list.add(new FormListDto(goodsGroupDto.getGoodsGroupName(), goodsGroupDto.getGoodsGroup()));
		}
		return list;
	}

}
