/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/TantouRow.java,v 1.1 2010/06/17 08:21:30 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:30 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.HansokuUserDto;

/**
 * 担当者行
 * 
 * @author kakuta
 *
 */
public class TantouRow implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6250493327470733713L;
	
	/**
	 * 販売促進ユーザDTOリスト
	 */
	public List<HansokuUserDto> tantouColItems;
		
} 