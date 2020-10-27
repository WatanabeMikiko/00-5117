/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02410Logic.java,v 1.1 2010/03/10 10:07:56 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/03/10 10:07:56 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuGroupGoodsAmountDto;

/**
 * 商品価格詳細　ロジック
 * @author kakuta
 */
public class Hmma02424Logic extends Hmma024Logic {

	/**
	 * 顧客グループごと商品金額
	 * @param companyCd
	 * @return
	 */
	public List<KokyakuGroupGoodsAmountDto> selectByKgaGoodsId(Integer companyCd, String kgaGoodsId) {

		return kokyakuGroupGoodsAmountDao.selectByKgaGoodsId(companyCd, kgaGoodsId);
	}

}
