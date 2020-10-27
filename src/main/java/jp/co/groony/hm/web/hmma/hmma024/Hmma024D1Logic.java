/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;

/**
 * 領収書区分登録ロジッククラス
 * @author kakuta
 *
 */
public class Hmma024D1Logic extends Hmma024Logic {
	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;
//	/**
//	 * 領収書区分商品DAO
//	 */
//	public ReceiptGroupingGoodsDao receiptGroupingGoodsDao;
//	/**
//	 * 会社別汎用マスタDAO
//	 */
//	public CHanyouMastDao cHanyouMastDao;

//	/**
//	 * 領収書区分リストを取得する
//	 * @param companyCd
//	 * @return
//	 */
//	public List<FormListDto> selectListReceiptGrouping(Integer companyCd) {
//		List<FormListDto> lstFormDto = new ArrayList<FormListDto>();
//		List<CHanyouMastDto> lstChm = this.cHanyouMastDao.selectByHanyouCd(companyCd, HmConst.SALES_GROUPING_CD_RECEIPT_ITEM_TITLE);
//
//		FormListDto formDto = null;
//
//		// 初期値格納
//		formDto = new FormListDto("－", null);
//		lstFormDto.add(formDto);
//
//		// DB取得データ格納
//		for(CHanyouMastDto chm : lstChm) {
//			if( !(
//					// 「カードご利用分」, 「物販代」は除外
//					HmConst.RECEIPT_GROUPING_CD_OF_CARD_USE.equals(chm.getItemCd())
//					|| HmConst.RECEIPT_GROUPING_CD_OF_SALES_OF_GOODS.equals(chm.getItemCd())
//				)
//			){
//				formDto = new FormListDto(chm.getItemName(), chm.getItemCd());
//				lstFormDto.add(formDto);
//			}
//
//		}
//		return lstFormDto;
//	}

//	/**
//	 * 領収書区分をテーブルに登録
//	 * @author kakuta
//	 * 
//	 * @param gDto
//	 * @param huDto
//	 */
//	public void saveReceiptGroupingGoods(GoodsDto gDto, HansokuUserDto huDto) {
//
//		this.receiptGroupingGoodsDao.deleteByGoodsId(gDto.getCompanyCd(), gDto.getGdsGoodsId());
//		if (gDto.getReceiptGroupingCd() != null && !"－".equals(gDto.getReceiptGroupingCd())) {
//			ReceiptGroupingGoodsDto rggDto = new ReceiptGroupingGoodsDto();
//			rggDto = new ReceiptGroupingGoodsDto();
//			rggDto.setCompanyCd(gDto.getCompanyCd());
//			rggDto.setReceiptGroupingCd(gDto.getReceiptGroupingCd());
//			rggDto.setGoodsId(gDto.getGdsGoodsId());
//			rggDto.setRegUser(huDto.getHaUserId());
//			rggDto.setRegDate(GrDate.getSysTimestamp());
//			rggDto.setUpdUser(huDto.getHaUserId());
//			rggDto.setTimestamp(GrDate.getSysTimestamp());
//			this.receiptGroupingGoodsDao.insert(rggDto);
//			rggDto = null;
//		}
//	}

	/**
	 * 商品件数取得
	 * @author kakuta
	 * 
	 * @param page
	 * @param huDto
	 * @return
	 */
	public int selectGoodsCnt(Hmma024D1Page page, HansokuUserDto huDto) {
		return this.goodsDao.selectGoodsCount(huDto.getCompanyCd(), page.schGoodsName024D1, page.schGoodsGroup024D1);
	}

	/**
	 * 商品一覧取得
	 * @author kakuta
	 * 
	 * @param page
	 * @param huDto
	 * @return
	 */
	public List<GoodsDto> selectGoodsList(Hmma024D1Page page, HansokuUserDto huDto) {
		return this.goodsDao.selectGoodsReceiptGroupingCdList(
				huDto.getCompanyCd(), page.schGoodsName024D1, page.schGoodsGroup024D1,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 商品グループ一覧をフォームリストで取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> selectListGoodsGroup(Integer companyCd) {
		List<FormListDto> lstFormDto = new ArrayList<FormListDto>();
		List<GoodsGroupDto> lstGg = this.goodsGroupDao.selectByCoNo(companyCd);
		FormListDto formDto = null;

		// DB取得データ格納
		for(GoodsGroupDto gg : lstGg) {
			formDto = new FormListDto(gg.getGoodsGroupName(), gg.getGoodsGroup());
			lstFormDto.add(formDto);
		}
		return lstFormDto;
	}
}
