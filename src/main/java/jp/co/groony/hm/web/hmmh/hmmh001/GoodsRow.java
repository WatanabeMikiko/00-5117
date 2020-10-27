/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/GoodsRow.java,v 1.1 2010/06/17 08:21:31 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:31 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.GoodsDetailsDto;

/**
 * 商品行
 * 
 * @author kakuta
 *
 */
public class GoodsRow implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5768510304335248878L;
	
	/**
	 * 商品DTOリスト
	 */
	public List<GoodsDetailsDto> goodsColItems;
		
} 