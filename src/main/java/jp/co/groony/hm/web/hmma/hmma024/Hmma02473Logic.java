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

/**
 * アプローチ商品詳細　ロジック
 * @author ikemoto
 */
public class Hmma02473Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 対象商品のアプローチ商品を取得
	 *
	 * @param tenpoGroupNo
	 * @param sellGoodsId
	 * @return
	 */
	public List<ApproachGoodsDto> getApproachGoodsDtoList(Integer tenpoGroupNo, String sellGoodsId) {

		List<ApproachGoodsDto> approachGoodsDtoList = approachGoodsDao.selectByTenpoGroupNo(tenpoGroupNo, sellGoodsId);

		for (ApproachGoodsDto approachGoodsDto : approachGoodsDtoList) {

			approachGoodsDto.setOfficeApproachGoodsItems(
					approachGoodsDao.selectByOfficeCdAndSellGoodsId(approachGoodsDto.getCompanyCd(), approachGoodsDto.getOfficeCd(), sellGoodsId));

		}

		return approachGoodsDtoList;
	}
}
