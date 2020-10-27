/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/Hmmh00103Logic.java,v 1.1 2010/06/17 08:21:30 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:30 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;


/**
 * 注文情報入力
 * @author kakuta
 *
 */
public class Hmmh00103Logic extends Hmmh001Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	
	/**
	 * 商品グループテーブルDAO
	 */
	public GoodsGroupDao goodsGroupDao;
	
	/**
	 * 商品テーブルDAO
	 */
	public GoodsDao goodsDao;
	
	/**
	 * 商品詳細テーブルDAO
	 */
	public GoodsDetailsDao goodsDetailsDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 商品グループの件数を取得
	 */
	public Integer selectGoodsGroupCount(final Hmmh00103Page page) {
		
		return this.goodsGroupDao.selectCountByOfficeCd3(
				page.getSessionCompanyCd(), 
				page.getSessionOfficeCd());
	}
	
	/**
	 * 商品グループを取得
	 */
	public List<GoodsGroupDto> selectGoodsGroup(final Hmmh00103Page page) {
		
		return this.goodsGroupDao.selectByOfficeCd3(
				page.getSessionCompanyCd(), 
				page.getSessionOfficeCd(),
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 商品グループリストに商品グループを設定
	 */
	public List<GoodsGroupRow> setGoodsGroupRowItems(List<GoodsGroupDto> goodsGroupList) {
		
		List<GoodsGroupRow> rows = new ArrayList<GoodsGroupRow>();
		
		for (GoodsGroupDto ggDto : goodsGroupList) {
			
			if (rows.size() == 0 
					|| rows.get(rows.size()-1).goodsGroupColItems.size() == 3) {
				
				GoodsGroupRow row = new GoodsGroupRow();
				row.goodsGroupColItems= new ArrayList<GoodsGroupDto>();
				rows.add(row);				
			}
			
			rows.get(rows.size()-1).goodsGroupColItems.add(ggDto);
		}
		
		return rows;
	}
	
	/**
	 * 商品を取得
	 */
	public Integer selectGoodsCount(final Hmmh00103Page page, String schGoodsGroup) {
		
		return this.goodsDao.selectCountByGoodsGroup(
				page.getSessionCompanyCd(), 
				page.getSessionOfficeCd(),
				schGoodsGroup);
	}
	
	/**
	 * 商品を取得
	 */
	public List<GoodsDetailsDto> selectGoods(final Hmmh00103Page page, String schGoodsGroup) {
		
		return this.goodsDetailsDao.selectByGoodsGroup(
				page.getSessionCompanyCd(), 
				page.getSessionOfficeCd(),
				schGoodsGroup,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 商品リストに商品を設定
	 */
	public List<GoodsRow> setGoodsRowItems(List<GoodsDetailsDto> goodsList) {
		
		List<GoodsRow> rows = new ArrayList<GoodsRow>();
		
		for (GoodsDetailsDto ggDto : goodsList) {
			
			if (rows.size() == 0 
					|| rows.get(rows.size()-1).goodsColItems.size() == 3) {
				
				GoodsRow row = new GoodsRow();
				row.goodsColItems= new ArrayList<GoodsDetailsDto>();
				rows.add(row);				
			}
			
			rows.get(rows.size()-1).goodsColItems.add(ggDto);
		}
		
		return rows;
	}
}
