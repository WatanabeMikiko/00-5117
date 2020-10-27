/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.PriceCoefficientDao;
import jp.co.groony.hm.dao.PublicGoodsCdNumberingPartsDetailsDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PriceCoefficientDto;
import jp.co.groony.hm.dto.PublicGoodsCdNumberingPartsDetailsDto;
import jp.co.groony.util.GrDate;

/**
 * 商品グループメンテナンス ロジック
 *
 * @author T.Anzawa
 *
 */
public class Hmma02420Logic extends Hmma024Logic {

	/**
	 * シーケンスDAO
	 */
	public SequenceDao sequenceDao;
	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;
	/**
	 * 公開商品コード発番部品明細DAO
	 */
	public PublicGoodsCdNumberingPartsDetailsDao publicGoodsCdNumberingPartsDetailsDao;
	/**
	 * 単価係数DAO
	 */
	public PriceCoefficientDao priceCoefficientDao;
	/**
	 * 会社別汎用マスタDAO
	 */
	public CHanyouMastDao cHanyouMastDao;
	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 商品グループ インサート
	 *
	 * @author fukuie
	 */
	public int insGoodsGroupIns(final Hmma02420Page page) {

		GoodsGroupDto gdsGrpDto = new GoodsGroupDto();

		// データ設定
		gdsGrpDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		Integer itemCd = this.sequenceDao.getNextvalSyogItemcdSeq();
		gdsGrpDto.setTenpoGroupNo(Integer.parseInt(page.insTenpoGroup));
		gdsGrpDto.setGoodsGroup(itemCd.toString());
		gdsGrpDto.setGoodsGroupName(page.itemNameForIns);
		gdsGrpDto.setDspOrder(page.dspOrderForIns);
		gdsGrpDto.setSectionCd(page.sectionCdForIns);
		gdsGrpDto.setSalesGroupingCd(page.salesGroupingCdForIns); // 売上分類
		gdsGrpDto.setStaffMoneyRankingHeadCountFlg(page.staffMoneyRankingHeadCountFlgForIns); // スタッフ別入金ランキング
		gdsGrpDto.setLmBackgroundColor(page.lmBackgroundColorIns);
		gdsGrpDto.setLmFontColor(page.lmFontColorIns);

		// 2018/10/11 追加
		// 商品グループ内での商品複数選択不可フラグ（登録用）
		gdsGrpDto.setGoodsGroupDoubleNoFlg(page.goodsGroupDoubleNoFlgIns);

		gdsGrpDto.setSysInfo(page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(),
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		int cnt = this.goodsGroupDao.updateDspOrderAdd(gdsGrpDto.getCompanyCd(), gdsGrpDto.getDspOrder());
		cnt = this.goodsGroupDao.insert(gdsGrpDto);

		return cnt;
	}

	/**
	 * 商品グループ（会社単位）更新
	 *
	 * @author fukuie
	 */
	public int updGoodsGroup(final GoodsGroupDto gdsGrpDto, final HansokuUserDto huDto) {

		// データ設定
		gdsGrpDto.setSysInfo(null, null, huDto.getHaUserId(), gdsGrpDto.getTimestamp());

		GoodsGroupDto checkGdsGrpDto = this.goodsGroupDao.selectById(gdsGrpDto.getCompanyCd(),
				gdsGrpDto.getGoodsGroup());

		int updcnt;

		// 順序変更せずに更新を押した際、自分+１の順序がある場合に起こる値ずらし処理の不具合解消用
		if (!checkGdsGrpDto.getDspOrder().equals(gdsGrpDto.getDspOrder())) {
			updcnt = this.goodsGroupDao.updateDspOrderAdd(gdsGrpDto.getCompanyCd(), gdsGrpDto.getDspOrder());
		}

		updcnt = this.goodsGroupDao.update(gdsGrpDto);

		return updcnt;
	}

	/**
	 * 商品の店舗グループNo更新
	 *
	 * @param gdsGrpDto
	 *            商品グループDTO
	 * @param huDto
	 *            販促ユーザDTO
	 * @return 更新件数
	 * @author kakuta
	 */
	public int updGoodsByTenpoGroupNo(final GoodsGroupDto gdsGrpDto, final HansokuUserDto huDto) {

		List<GoodsDto> goodsList = this.goodsDao.selByGdsGoodsGroup(gdsGrpDto.getCompanyCd(),
				gdsGrpDto.getGoodsGroup());

		if (goodsList != null && goodsList.size() > 0
				&& goodsList.get(0).getTenpoGroupNo().equals(gdsGrpDto.getTenpoGroupNo())) {
			return 0;
		}

		List<GoodsDetailsDto> goodsDetailsList;
		List<Integer> officeCdList = new ArrayList<Integer>();
		for (GoodsDto goodsDto : goodsList) {
			goodsDto.setTenpoGroupNo(gdsGrpDto.getTenpoGroupNo());
			goodsDto.setUpdUser(huDto.getHaUserId());
			// 所属を変更した場合は一括フラグを店舗ごと(1)にする。
			if ((HmConst.GOODS_SALES_KBN_TECH.equals(goodsDto.getGdsSalesKbn())
					&& HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(goodsDto.getGdsTicketKbn()))
					|| HmConst.GOODS_SALES_KBN_SELL.equals(goodsDto.getGdsSalesKbn())) {
				// 通常技術と店販は一括フラグを店舗ごと(1)にする。
				goodsDto.setGdsGoodsPriceFlg(HmConst.REGISTER_UNIT); // 商品金額フラグ
			}
			goodsDto.setGdsSupplierFlg(HmConst.REGISTER_UNIT);		// 仕入先フラグ
			goodsDto.setGdsApproachFlg(HmConst.REGISTER_UNIT);		// アプローチフラグ
			goodsDto.setGdsServiceDispFlg(HmConst.REGISTER_UNIT);	// LiveMembersへの表示設定フラグ
			goodsDto.setTotalTimeFlg(HmConst.REGISTER_UNIT); 		// トータル時間算出フラグ
			goodsDto.setGoodsWorkLinkFlg(HmConst.REGISTER_UNIT);	// 業務商品紐付フラグ

			// 商品明細が無かった場合、作成する。
			goodsDetailsList = this.goodsDetailsDao.selectByTenpoGroupNo(gdsGrpDto.getTenpoGroupNo());
			for (GoodsDetailsDto goodsDetailsDto : goodsDetailsList) {
				officeCdList.add(goodsDetailsDto.getOfficeCd());
				goodsDetailsDto.setGddGoodsId(goodsDto.getGdsGoodsId());
				if (!goodsDetailsDao.isPKey(goodsDetailsDto.getCompanyCd(), goodsDetailsDto.getOfficeCd(),
						goodsDetailsDto.getGddGoodsId())) {
					goodsDetailsDto.setRegUser(huDto.getHaUserId());
					goodsDetailsDto.setRegDate(GrDate.getSysTimestamp());
					goodsDetailsDto.setUpdUser(huDto.getHaUserId());
					goodsDetailsDto.setTimestamp(GrDate.getSysTimestamp());
					goodsDetailsDao.insert(goodsDetailsDto);
				}
			}
			//所属店舗グループ以外のレコードを削除
			this.goodsDetailsDao.deleteByNotOfficeCdList(goodsDto.getCompanyCd(), officeCdList, goodsDto.getGdsGoodsId());
			officeCdList.clear();
		}

		int updcnt = this.goodsDao.updateList(goodsList);

		return updcnt;
	}

	/**
	 * 商品グループの削除
	 */
	public int delSyohinGroup(final GoodsGroupDto gdsGrpDto) {

		// 商品グループコードで商品マスタを検索
		int cnt = this.goodsDao.selCntByGgrp(gdsGrpDto.getCompanyCd(), gdsGrpDto.getGoodsGroup());
		if (0 != cnt) {
			// 商品マスタにある場合は削除不可
			throw new SRuntimeException("Wapp1901");
		}

		// 削除
		int delcnt = this.goodsGroupDao.delete(gdsGrpDto);

		// 公開商品コード発番部品明細を削除する
		List<PublicGoodsCdNumberingPartsDetailsDto> pgnpdList = this.publicGoodsCdNumberingPartsDetailsDao
				.selectByGoodsGroup(gdsGrpDto.getCompanyCd(), gdsGrpDto.getGoodsGroup());
		for (PublicGoodsCdNumberingPartsDetailsDto pgnpd : pgnpdList) {
			this.publicGoodsCdNumberingPartsDetailsDao.delete(pgnpd);
		}

		return delcnt;
	}

	/**
	 * 売上分類リストを取得する
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> selectListSalesGrouping(Integer companyCd) {
		List<FormListDto> lstFormDto = new ArrayList<FormListDto>();
		List<PriceCoefficientDto> lstPc = this.priceCoefficientDao.selectByCompanyCd(companyCd);

		FormListDto formDto = null;

		// 初期値格納
		formDto = new FormListDto("－", null);
		lstFormDto.add(formDto);

		// DB取得データ格納
		for (PriceCoefficientDto pc : lstPc) {
			formDto = new FormListDto(pc.getSalesGroupingName(), pc.getSalesGroupingCd());
			lstFormDto.add(formDto);
		}
		return lstFormDto;
	}
}
