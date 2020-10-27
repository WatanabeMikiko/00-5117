/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02410Logic.java,v 1.1 2010/03/10 10:07:56 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/03/10 10:07:56 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma040;

import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.dao.EcSalesTemporaryDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDetailDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.EcSalesTemporaryDetailDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * 購入商品詳細　ロジック
 * @author ikemoto
 */
public class Hmma04001Logic extends HmmaLogic {

	/**
	 * 仮売上Dao
	 */
	public EcSalesTemporaryDao ecSalesTemporaryDao;

	/**
	 * 仮売上明細Dao
	 */
	public EcSalesTemporaryDetailDao ecSalesTemporaryDetailDao;

	/**
	 * 顧客Dao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 購入商品リストの取得
	 *
	 * @param companyCd
	 * @param ecstNo
	 * @return
	 */
	public List<EcSalesTemporaryDetailDto> getEcSalesTemporaryDetailDtoList(Integer companyCd, Integer officeCd, BigDecimal ecstNo) {

		return ecSalesTemporaryDetailDao.selectByEcstNo(companyCd, officeCd, ecstNo);
	}

	/**
	 * 仮売上の取得
	 *
	 * @param companyCd
	 * @param ecstNo
	 * @return
	 */
	public EcSalesTemporaryDto getEcSalesTemporaryDto(Integer companyCd, Integer officeCd, BigDecimal ecstNo) {

		return ecSalesTemporaryDao.selectById(companyCd, ecstNo, officeCd);

	}

}
