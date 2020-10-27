/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/Hmmh00105Logic.java,v 1.1 2010/06/17 08:21:32 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:32 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import jp.co.groony.hm.dto.OrderFormDto;
import jp.co.groony.hm.web.hmmh.logic.OrderFormLogic;

/**
 * 注文情報確認
 * @author kakuta
 *
 */
public class Hmmh00105Logic extends Hmmh001Logic {
/*----------------------------------------------*/
/* メンバ変数										*/
/*----------------------------------------------*/	
	
	/**
	 * 注文共通ロジック
	 */
	public OrderFormLogic orderFormLogic;
	
/*----------------------------------------------*/
/* メソッド											*/
/*----------------------------------------------*/	
	
	/**
	 * 注文情報を登録する。
	 * @return
	 */
	public void registerOrderForm(OrderFormDto orderFormDto) {
		
		orderFormLogic.register(orderFormDto);
		
	}
	
}
