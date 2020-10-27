/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dao.GoodsWorkLinkDao;
import jp.co.groony.hm.dto.ApproachGoodsDto;
import jp.co.groony.hm.dto.GoodsGroupWorkDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;
import jp.co.groony.hm.dto.TenpoGroupDto;

/**
 * 業務商品紐付ロジッククラス
 *
 */
public class Hmma024D5Logic extends Hmma024Logic {

	/**
	 * 業務商品DAO
	 */
	public GoodsWorkDao goodsWorkDao;

	/**
	 * 業務商品グループDAO
	 */
	public GoodsGroupWorkDao goodsGroupWorkDao;

	/**
	 * 業務商品紐付DAO
	 */
	public GoodsWorkLinkDao goodsWorkLinkDao;

	/**
	 * 業務商品紐付DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 店舗グループを条件に商品グループリストを取得
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param tenpoGroupDtoList
	 *            対象店舗グループ
	 * @return
	 */
	public List<GoodsGroupWorkDto> getGoodsGroupDtoListByTenpoGroupNo(Hmma024D5Page page, Integer tenpoGroupNo,
			List<TenpoGroupDto> tenpoGroupDtoList) {

		if (tenpoGroupNo == null) {
			return null;
		}
		TenpoGroupDto srcTenpoGroupDto = page.tenpoGroupLogic.getTenpoGroupDto(tenpoGroupNo);
		// 単独店舗ならば店舗コードにより商品グループリストを返す
		if (HmConst.TENPO_GROUP_KBN_ONE.equals(srcTenpoGroupDto.getTenpoGroupKbn())) {
			Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(tenpoGroupNo);
			return getGoodsGroupDtoListByOfficeCd(page.getHansokuUserDto().getCompanyCd(), officeCd);
		}

		// 店舗グループ番号リスト
		ArrayList<Integer> tenpoGroupNolist = new ArrayList<Integer>();
		for (TenpoGroupDto tenpoGroupDto : tenpoGroupDtoList) {
			tenpoGroupNolist.add(tenpoGroupDto.getTenpoGroupNo());
		}

		return goodsGroupWorkDao.selectByTenpoGroupList(page.getHansokuUserDto().getCompanyCd(), tenpoGroupNolist);
	}

	/**
	 * 店舗コードを条件に商品グループリストを取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<GoodsGroupWorkDto> getGoodsGroupDtoListByOfficeCd(Integer companyCd, Integer officeCd) {

		return goodsGroupWorkDao.selectExistsGoodsByOfficeCd(companyCd, officeCd);
	}

//	/**
//	 * 商品一覧取得
//	 *
//	 * @param
//	 * @return
//	 */
//	public List<GoodsWorkDto> selectGoodsBySkey(final Hmma024D5Page page, String schGoodsGroup) {
//
//		List<Integer> tgNoList = this.getTenpoGroupNoList(page);
//
//		return this.goodsWorkDao.selectByTgNoList(page.getHansokuUserDto().getCompanyCd(), schGoodsGroup, tgNoList);
//	}
//
//	/**
//	 * 検索キーの設定
//	 */
//	private List<Integer> getTenpoGroupNoList(final Hmma024D5Page page) {
//
//		Integer tgNo = page.tenpoGroup;
//		Integer officeCd = page.officeCd024D5;
//
//		// 一括
//		if (HmConst.REGISTER_ALL.equals(page.goodsWorkLinkFlg)) {
//			// 単独店舗ならば店舗コードによる検索
//			TenpoGroupDto srcTenpoGroupDto = page.tenpoGroupLogic.getTenpoGroupDto(tgNo);
//			if (HmConst.TENPO_GROUP_KBN_ONE.equals(srcTenpoGroupDto.getTenpoGroupKbn())) {
//				officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(tgNo);
//				tgNo = null;
//			}
//			// 店舗ごと
//		} else {
//			tgNo = null;
//		}
//
//		// 選択された店舗グループから親の店舗グループ一覧を取得（商品表示用）
//		List<TenpoGroupDto> tgList = null;
//		// 店舗グループが指定された場合（一括設定）
//		List<Integer> tgNoList = new ArrayList<Integer>();
//		if (tgNo != null) {
//			// 対象店舗グループリスト
//			tgList = page.tenpoGroupLogic.getFollowers(page.getHansokuUserDto().getCompanyCd(), tgNo);
//			for (TenpoGroupDto tgDto : tgList) {
//				tgNoList.add(tgDto.getTenpoGroupNo());
//			}
//		// 店舗コードが指定された場合（店舗ごと設定）
//		} else if (officeCd != null) {
//			tgList = page.tenpoGroupLogic.tenpoGroupDao.selectByOfficeCd(officeCd);
//			// 取得した店舗グループ一覧から店舗グループNOを取り出しリストにする
//			for (TenpoGroupDto tgDto : tgList) {
//				tgNoList.add(tgDto.getTenpoGroupNo());
//			}
//		}
//
//		return tgNoList;
//	}

	/**
	 * 店舗グループを条件に商品グループリストを取得
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<GoodsWorkDetailsDto> getOfficeList(Integer tenpoGroupNo) {

		return goodsWorkDetailsDao.selectByTenpoGroupNo(tenpoGroupNo);
	}
}
