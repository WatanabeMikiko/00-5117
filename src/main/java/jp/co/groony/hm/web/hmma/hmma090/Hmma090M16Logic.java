package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.RankUpPatientRegistrationCardGoodsDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.UserGrpServicePartDto;
import jp.co.groony.hm.dto.UserServicePartDto;

public class Hmma090M16Logic extends Hmma090Logic {

	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * RankUpPatientRegistrationCardGoodsDao
	 */
	public RankUpPatientRegistrationCardGoodsDao rankUpPatientRegistrationCardGoodsDao;

	/**
	 * LiveMembers 設定権限
	 *
	 * @param page
	 * @param companyCd
	 * @param haUserId
	 * @param haUserGrpCd
	 * @return
	 */
	public void setLMServiceFunc(Hmma090Page page, Integer companyCd, String haUserId, Integer haUserGrpCd) {

    	//LM設定の権限
    	//ユーザグループ
    	if (haUserGrpCd != null) {

    		List<UserGrpServicePartDto> userGrpServicePartDtoList = userGrpServicePartDao.selectByGrpServiceCd(companyCd, haUserGrpCd, "29");
    		if (userGrpServicePartDtoList != null) {

        		for (UserGrpServicePartDto userGrpServicePartDto : userGrpServicePartDtoList) {

        			//権限(基本設定 閲覧)
        			if ("1".equals(userGrpServicePartDto.getFuncCd())) {
        				page.kihonBtnFlg = true;

        			//権限(店舗情報設定 閲覧)
        			} else if ("3".equals(userGrpServicePartDto.getFuncCd())) {
        				page.tenpoBtnFlg = true;

        			//権限(会員募集設定 閲覧)
        			} else if ("5".equals(userGrpServicePartDto.getFuncCd())) {
        				page.kaiinBtnFlg = true;

        			//権限(座席数設定 閲覧)
        			} else if ("7".equals(userGrpServicePartDto.getFuncCd())) {
        				page.zasekiBtnFlg = true;

        			//権限(お知らせ管理 閲覧)
        			} else if ("9".equals(userGrpServicePartDto.getFuncCd())) {
        				page.oshiraseBtnFlg = true;

        			//権限(バナー設定 閲覧)
        			} else if ("11".equals(userGrpServicePartDto.getFuncCd())) {
        				page.banerBtnFlg = true;

        			//権限(テキスト設定 閲覧)
        			} else if ("13".equals(userGrpServicePartDto.getFuncCd())) {
        				page.textBtnFlg = true;

        			//権限(予約メール事前通知日数初期値 閲覧)
        			} else if ("15".equals(userGrpServicePartDto.getFuncCd())) {
        				page.jizenMailBtnFlg = true;

        			//権限(会員ランク 閲覧)
        			} else if ("17".equals(userGrpServicePartDto.getFuncCd())) {
        				page.memberRankBtnFlg = true;

        			//権限(トラッキングタグ 閲覧)
        			} else if ("19".equals(userGrpServicePartDto.getFuncCd())) {
        				page.trackingBtnFlg = true;

        			//権限(新規予約フォーム 閲覧)
        			} else if ("21".equals(userGrpServicePartDto.getFuncCd())) {
        				page.newReservationFormBtnFlg = true;
        			}
        		}
    		}

    	//ユーザ権限
    	} else {

        	List<UserServicePartDto> userServicePartDtoList = userServicePartDao.selectByService( haUserId, companyCd, "29");
        	if (userServicePartDtoList != null) {
        		for (UserServicePartDto userServicePartDto : userServicePartDtoList) {

        			//権限(基本設定 閲覧)
        			if ("1".equals(userServicePartDto.getFuncCd())) {
        				page.kihonBtnFlg = true;

        			//権限(店舗情報設定 閲覧)
        			} else if ("3".equals(userServicePartDto.getFuncCd())) {
        				page.tenpoBtnFlg = true;

        			//権限(会員募集設定 閲覧)
        			} else if ("5".equals(userServicePartDto.getFuncCd())) {
        				page.kaiinBtnFlg = true;

        			//権限(座席数設定 閲覧)
        			} else if ("7".equals(userServicePartDto.getFuncCd())) {
        				page.zasekiBtnFlg = true;

        			//権限(お知らせ管理 閲覧)
        			} else if ("9".equals(userServicePartDto.getFuncCd())) {
        				page.oshiraseBtnFlg = true;

        			//権限(バナー設定 閲覧)
        			} else if ("11".equals(userServicePartDto.getFuncCd())) {
        				page.banerBtnFlg = true;

        			//権限(テキスト設定 閲覧)
        			} else if ("13".equals(userServicePartDto.getFuncCd())) {
        				page.textBtnFlg = true;

        			//権限(予約メール事前通知日数初期値 閲覧)
        			} else if ("15".equals(userServicePartDto.getFuncCd())) {
        				page.jizenMailBtnFlg = true;

        			//権限(会員ランク 閲覧)
        			} else if ("17".equals(userServicePartDto.getFuncCd())) {
        				page.memberRankBtnFlg = true;

        			//権限(トラッキングタグ 閲覧)
        			} else if ("19".equals(userServicePartDto.getFuncCd())) {
        				page.trackingBtnFlg = true;

        			//権限(新規予約フォーム 閲覧)
        			} else if ("21".equals(userServicePartDto.getFuncCd())) {
        				page.newReservationFormBtnFlg = true;
        			}
        		}
        	}
    	}

	}

	/**
	 * 商品グループ取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<GoodsGroupDto> getGoodsGroupList(Integer companyCd, Integer tenpoGroupNo){
		return this.goodsGroupDao.selectCourseAndChargeTicketsByTenpoGroupNoSalesKbn(companyCd, tenpoGroupNo, HmConst.GOODS_SALES_KBN_TECH);
	}

	/**
	 * 商品取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param goodsGroup
	 * @param selectedGoodsList
	 * @return
	 */
	public List<GoodsDto> getGoodsList(Integer companyCd, Integer tenpoGroupNo, String goodsGroup, List<GoodsDto> selectedGoodsList){

		List<GoodsDto> goodsList = this.goodsDao.selectByTenpoGroupNoGoodsGroupSalesKbn(companyCd, tenpoGroupNo, goodsGroup, HmConst.GOODS_SALES_KBN_TECH);

		//選択済み商品を探して選択済みにする
		for(GoodsDto goods : goodsList){
			//削除フラグを選択済みフラグとして代用する
			goods.setDelflg(false);
			//選択済みの商品があればdelflgをtrueにする
			for(GoodsDto selectedGoods : selectedGoodsList){
				if(goods.getGdsGoodsId().equals(selectedGoods.getGdsGoodsId())){
					goods.setDelflg(true);
					break;
				}
			}
		}

		return goodsList;
	}

	/**
	 * Select goods for tenpo group
	 * @param companyCd
	 * @param ruprcNo
	 * @return
	 */
	public List<GoodsDto> getSelectedGoodsByRuprc(Integer companyCd,Integer ruprcNo){
		return rankUpPatientRegistrationCardGoodsDao.selectGoodsListByRuprcNo(companyCd, ruprcNo);
	}

}
