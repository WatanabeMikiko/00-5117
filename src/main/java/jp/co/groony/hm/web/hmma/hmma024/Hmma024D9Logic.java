/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02410Logic.java,v 1.1 2010/03/10 10:07:56 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/03/10 10:07:56 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dto.ApproachGoodsDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;

/**
 * 業務商品紐付詳細　ロジック
 * @author a.satou
 */
public class Hmma024D9Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 店舗グループを条件に商品グループリストを取得
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<GoodsWorkLinkDto> getOfficeList(Integer tenpoGroupNo) {

		return goodsWorkLinkDao.selectWorkLinkByTenpoGroupNo(tenpoGroupNo, null);
	}

	/**
	 * 対象商品のアプローチ商品を取得
	 *
	 * @param tenpoGroupNo
	 * @param sellGoodsId
	 * @return
	 */
	public List<GoodsWorkLinkDto> getGoodsWorkLinkDtoList(Integer tenpoGroupNo, String goodsId) {

		List<GoodsWorkLinkDto> goodsWorkLinkDtoList = goodsWorkLinkDao.selectWorkLinkByTenpoGroupNo(tenpoGroupNo, goodsId);

		for (GoodsWorkLinkDto goodsWorkLinkDto : goodsWorkLinkDtoList) {

			goodsWorkLinkDto.setGoodsWorkDtoItems(
					goodsWorkLinkDao.selectByOfficeCdAndGoodsId(goodsWorkLinkDto.getCompanyCd(), goodsWorkLinkDto.getOfficeCd(), goodsId));

		}

		return goodsWorkLinkDtoList;
	}

}
