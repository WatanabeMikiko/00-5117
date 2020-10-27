/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02406Logic.java,v 1.1 2010/03/10 10:07:55 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/03/10 10:07:55 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dto.ApproachGoodsDto;


/**
 * アプローチ商品設定（店舗ごと）　ロジック
 * @author ikemoto
 */
public class Hmma02471Logic extends Hmma024Logic {

	/**
	 * 店舗グループを条件に商品グループリストを取得
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<ApproachGoodsDto> getOfficeList(Integer tenpoGroupNo) {

		return approachGoodsDao.selectByTenpoGroupNo(tenpoGroupNo, null);
	}

}
