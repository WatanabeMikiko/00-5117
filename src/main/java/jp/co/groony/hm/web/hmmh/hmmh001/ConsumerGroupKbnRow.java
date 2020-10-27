/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/ConsumerGroupKbnRow.java,v 1.1 2010/06/17 08:21:32 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:32 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.HanyouMastDto;

/**
 * 団体種別行
 * 
 * @author kakuta
 *
 */
public class ConsumerGroupKbnRow implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 9090809426164166913L;
	
	/**
	 * 団体種別列リスト
	 */
	public List<HanyouMastDto> consumerGroupKbnColItems;
		
} 