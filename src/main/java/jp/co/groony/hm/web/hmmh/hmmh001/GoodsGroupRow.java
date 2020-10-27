/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/GoodsGroupRow.java,v 1.1 2010/06/17 08:21:32 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:32 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.GoodsGroupDto;

/**
 * 商品グループ行
 * 
 * @author kakuta
 *
 */
public class GoodsGroupRow implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5487437381473932599L;
	
	/**
	 * 商品グループDTOリスト
	 */
	public List<GoodsGroupDto> goodsGroupColItems;
		
} 