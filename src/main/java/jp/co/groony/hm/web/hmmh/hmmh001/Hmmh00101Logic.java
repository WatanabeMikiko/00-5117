/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/Hmmh00101Logic.java,v 1.1 2010/06/17 08:21:31 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:31 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HansokuUserDto;


/**
 * 担当者選択
 * @author kakuta
 *
 */
public class Hmmh00101Logic extends Hmmh001Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	
	/**
	 * 販促ユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 店舗の販促ユーザ件数を取得
	 */
	public Integer selectTantouCount(final Hmmh00101Page page) {
		
		return this.hansokuUserDao.selectCountByOfficeCd( 
				page.getSessionCompanyCd(), 
				page.getSessionOfficeCd());
	}
	
	/**
	 * 店舗の販促ユーザ情報を取得
	 */
	public List<HansokuUserDto> selectTantou(final Hmmh00101Page page) {
		
		return this.hansokuUserDao.selectByOfficeCd( 
				page.getSessionCompanyCd(), 
				page.getSessionOfficeCd(), 
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 担当者リストに販促ユーザ情報を設定
	 */
	public List<TantouRow> setTantouRowItems(List<HansokuUserDto> hansokuUserList) {
		
		List<TantouRow> rows = new ArrayList<TantouRow>();
		
		for (HansokuUserDto huDto : hansokuUserList) {
			
			if (rows.size() == 0 
					|| rows.get(rows.size()-1).tantouColItems.size() == 3) {
				
				TantouRow row = new TantouRow();
				row.tantouColItems = new ArrayList<HansokuUserDto>();
				rows.add(row);				
			}
			
			rows.get(rows.size()-1).tantouColItems.add(huDto);
		}
		
		return rows;
	}
	
}
