/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02410Logic.java,v 1.1 2010/03/10 10:07:56 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/03/10 10:07:56 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;

/**
 * トータル時間算出詳細　ロジック
 * @author a.satou
 */
public class Hmma024D8Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 商品明細DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 店舗とトータル時間算出区分を取得
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<GoodsDetailsDto> selectByTotalTimeKbn(Integer companyCd, Integer tenpoGroupNo, String goodsId) {

		return this.goodsDetailsDao.selectByTotalTimeKbn(companyCd, tenpoGroupNo, goodsId);
	}
}
