package jp.co.groony.hm.web.hmme.hmme001;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsTaxDao;
import jp.co.groony.hm.dao.SalesTaxKbnDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsTaxDto;
import jp.co.groony.hm.web.hmme.HmmeLogic;

/**
 *  ECサイト － トップ ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00101Logic extends HmmeLogic {

	/**
	 * 売上税区分 Dao
	 */
	public transient SalesTaxKbnDao salesTaxKbnDao;

	/**
	 * 商品個別消費税 Dao
	 */
	public transient GoodsTaxDao goodsTaxDao;

	/**
	 * 商品リストの取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 */
	public List<GoodsDto> getGoodsDtoList(final Hmme00101Page page) {

		// 返却用商品リスト
		List<GoodsDto> retGoodsDtoList = new ArrayList<GoodsDto>();
		List<GoodsDto> goodsDtoList = null;

		//プレビュー時
		if (page.previewLayoutFlg) {

			goodsDtoList = goodsDao.selectNoLoginGoodsListECPrice(page.eCompanyCd, page.eOfficeCd,
    				        page.selGoodsGroup, page.searchKeyWord,
    				        (page.dispCntFrom-1), (page.dispCntTo-page.dispCntFrom+1));
		}

		//一見様許可時
		if(page.ecpNotRegularCustomer && page.getEcKokyakuLoginDto().getKokyakuCd() == null) {
			goodsDtoList = goodsDao.selectNoLoginGoodsListECPrice(page.eCompanyCd, page.eOfficeCd,
    				        page.selGoodsGroup, page.searchKeyWord,
    				        (page.dispCntFrom-1), (page.dispCntTo-page.dispCntFrom+1));
		}
		if (page.getEcKokyakuLoginDto() == null) {
			return null;
		}

		if (goodsDtoList == null) {
    		goodsDtoList = goodsDao.selectGoodsListECPrice(page.eCompanyCd, page.eOfficeCd, page.getEcKokyakuLoginDto().getKokyakuCd(),
    				        page.selGoodsGroup, page.searchKeyWord,
    				        (page.dispCntFrom-1), (page.dispCntTo-page.dispCntFrom+1));
		}

		// 税区分にて商品金額を計算する
		for (GoodsDto goodsDto : goodsDtoList) {
			// 売上税区分Tから税区分を取得する
			String takKbn = salesTaxKbnDao.selectById(page.eCompanyCd, page.eOfficeCd, goodsDto.getGdsSalesKbn()).getTaxKbn();

			// 税区分が税抜の場合
			if (HmConst.TAX_KBN_ZEINUKI.equals(takKbn)) {
				Float goodsTax = 0.0f;
				GoodsTaxDto goodsTaxDto = goodsTaxDao.selectByCompanyCdGoodsId(page.eCompanyCd, goodsDto.getGdsGoodsId());
				if (goodsTaxDto == null) {
					// 商品個別の消費税が取得できなかった場合、システム日付で消費税マスタより消費税を取得
					goodsTax = consumptionTaxRateDao.selectCtrRateByCompanyCdDate(page.eCompanyCd, new Timestamp(System.currentTimeMillis()));
				}
				else {
					goodsTax = goodsTaxDto.getGoodsTaxRate();
				}

				// 定価の計算
				BigDecimal b = new BigDecimal(goodsDto.getGddGoodsPrice());
				b = b.multiply(new BigDecimal(100 + goodsTax));
				b = b.divide(new BigDecimal(100), BigDecimal.ROUND_DOWN);
				goodsDto.setGddGoodsPrice(b.intValue());

				// 販売価格の計算
				b = new BigDecimal(goodsDto.getKgaGoodsPrice());
				b = b.multiply(new BigDecimal(100 + goodsTax));
				b = b.divide(new BigDecimal(100), BigDecimal.ROUND_DOWN);
				goodsDto.setKgaGoodsPrice(b.intValue());
				retGoodsDtoList.add(goodsDto);
			} else {
				retGoodsDtoList.add(goodsDto);
			}
		}

		return retGoodsDtoList;
	}

	/**
	 * 商品リスト件数の取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 */
	public int getGoodsDtoListCount(final Hmme00101Page page) {

		//プレビュー時
		if (page.previewLayoutFlg) {

			return goodsDao.selectNoLoginGoodsECPriceCount(page.eCompanyCd, page.eOfficeCd,
				page.selGoodsGroup, page.searchKeyWord);
		}

		//一見様許可時
		if(page.ecpNotRegularCustomer && page.getEcKokyakuLoginDto().getKokyakuCd() == null) {
			return goodsDao.selectNoLoginGoodsECPriceCount(page.eCompanyCd, page.eOfficeCd,
					page.selGoodsGroup, page.searchKeyWord);
		}

		if (page.getEcKokyakuLoginDto() == null) {
			return 0;
		}

		return goodsDao.selectGoodsECPriceCount(page.eCompanyCd, page.eOfficeCd, page.getEcKokyakuLoginDto().getKokyakuCd(),
				page.selGoodsGroup, page.searchKeyWord);

	}

	/**
	 * 商品グループリストの取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 */
	public List<GoodsGroupDto> getGoodsGroupDtoList(Integer companyCd, Integer officeCd, Integer kokyakuCd) {

		return goodsGroupDao.selectECGoodsGroup(companyCd, officeCd, kokyakuCd);

	}

	/**
	 * 商品グループの取得
	 *
	 * @param companyCd
	 * @param goodsGroup
	 * @return
	 */
	public GoodsGroupDto getGoodsGroupDto(Integer companyCd, String goodsGroup) {

		return goodsGroupDao.selectById(companyCd, goodsGroup);
	}
}
