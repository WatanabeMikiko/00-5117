/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/Hmmh00100Logic.java,v 1.1 2010/06/17 08:21:31 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:31 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import jp.co.groony.hm.dao.ConsumptionTaxRateDao;


/**
 * 注文入力
 * @author kakuta
 *
 */
public class Hmmh00100Logic extends Hmmh001Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	
	/**
	 * 消費税率テーブルDAO
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;	
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 税率を取得
	 */
	public Float getCtrRate() {
		
		return this.consumptionTaxRateDao.selectCtrRate(this.getSessionCompanyCd());
	}
}
