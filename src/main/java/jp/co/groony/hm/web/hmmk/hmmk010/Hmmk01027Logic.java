/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import jp.co.groony.hm.dto.KokyakuLoginDto;

/**
 * ご予約 サービスの選択 ロジッククラス
 *
 * @author kakuta
 *
 */
public class Hmmk01027Logic extends Hmmk010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

//	/**
//	 * 商品 Dao
//	 */
//	public transient GoodsDao goodsDao;
//
//	/**
//	 * 商品明細 Dao
//	 */
//	public transient GoodsDetailsDao goodsDetailsDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

//	/**
//	 * 商品グループリストを取得する
//	 * @param companyCd 会社コード
//	 * @param officeCd  オフィスコード
//	 * @return 商品グループリスト
//	 */
//	private List<GoodsGroupDto> getGoodsGroupList(Integer companyCd, Integer officeCd) {
//		return this.goodsGroupDao.selectByOfficeCdServiceDisp(companyCd, officeCd);
//	}
//
//	/**
//	 * 商品明細を取得する
//	 * @param companyCd 会社コード
//	 * @param goodsGroup  商品グループコード
//	 * @return 商品リスト
//	 */
//	private GoodsDetailsDto getGoodsDetailsDto(Integer companyCd, String goodsId, Integer officeCd) {
//		return this.goodsDetailsDao.selectById(companyCd, goodsId, officeCd);
//	}

	/**
	 * 入力項目の確認
	 *
	 * @param page hmmk01027Pageクラス
	 * @param kokyakuLoginDto 顧客ログインDTO
	 * @return true:OK false:NG
	 */
	public boolean validate(Hmmk01027Page page, KokyakuLoginDto kokyakuLoginDto) {

//		int cnt = 0;
//		// 商品選択チェック
//		for (RsvGoodsGroupDto rsvGoodsGroupDto : page.rsvCourseTicketItems) {
//			List<RsvGoodsDto> rsvGoodsDtoItems = rsvGoodsGroupDto.getRsvGoodsDtoItems();
//			for(RsvGoodsDto rsvGoodsDto : rsvGoodsDtoItems) {
//				if (null != rsvGoodsDto.getGoodsCheck() && rsvGoodsDto.getGoodsCheck().booleanValue()) {
//					cnt++;
////					break;
//				}
//			}
//		}
//
////		if (page.isCustomizeHotyoga()) {
////			if (cnt == 0) {
////				throw new SRuntimeException("Eapp4107");
////			}
////			if (cnt != 1) {
////				throw new SRuntimeException("Eapp4108");
////			}
////		}
//
//		if (cnt == 0) {
//			return false;
//		}

		return true;
	}

	/***
	 * 店舗件数取得
	 * @param companyCd 会社コード
	 * @return 件数
	 */
	public int getOfficeCnt(Integer companyCd) {

		return this.officeDao.selectCnt(companyCd);
	}
}
