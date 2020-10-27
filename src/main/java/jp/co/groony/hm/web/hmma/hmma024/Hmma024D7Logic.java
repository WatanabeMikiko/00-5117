/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02410Logic.java,v 1.1 2010/03/10 10:07:56 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/03/10 10:07:56 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;

/**
 * 使用回数算出詳細画面　ロジック
 * @author a.satou
 */
public class Hmma024D7Logic extends Hmma024Logic {

	/**
	 * 業務商品TBL DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * 使用回数算出－表示設定されている商品を取得
	 * @param companyCd
	 * @return
	 */
	public List<GoodsWorkDetailsDto> selectByTenpoGroup(Integer companyCd, String gddGoodsId, Integer tenpoGroupNo) {
		return this.goodsWorkDetailsDao.selectByTenpoGroup(companyCd, gddGoodsId, tenpoGroupNo);
	}

	/**
	 * 使用回数算出－表示設定されている商品を取得
	 * @param companyCd
	 * @return
	 */
	public List<GoodsWorkDetailsDto> selectGoodsGoodsWorkNameList(Integer companyCd, Integer officeCd) {
		return this.goodsWorkDetailsDao.selectGoodsUsageCountKbn(companyCd, officeCd);
	}
}
