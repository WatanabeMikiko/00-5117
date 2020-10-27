/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.BbsCategoryDto;
import jp.co.groony.hm.dto.BbsFavoriteThreadDto;
import jp.co.groony.hm.dto.BbsThreadDto;


/**
 * 掲示板Top - モバイル
 * @author shimajiri
 *
 */
public class Hmmb05600Logic extends Hmmb056Logic{
	/**
	 * カテゴリー取得
	 * @author shimajiri;2010/05/26
	 * @param companyCd
	 * @return
	 */
	public List<BbsCategoryDto> getCategoryList(Integer companyCd){
		List<BbsCategoryDto> list = new ArrayList<BbsCategoryDto>();
		list = this.bbsCategoryDao.selectAllByCompanyCd(companyCd);
		return list;
	}
	/**
	 * お気に入り掲示板取得
	 * @author shimajiri;2010/05/26
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public List<BbsFavoriteThreadDto> getFavoriteList(Integer companyCd,String haUserId){
		List<BbsFavoriteThreadDto> list = new ArrayList<BbsFavoriteThreadDto>();
		list = this.bbsFavoriteThreadDao.selectAllByComAndUserMob(companyCd, haUserId);
		return list;
	}
	/**
	 * 新規投稿3件取得
	 * @author shimajiri;2010/05/26
	 * @param companyCd
	 * @return
	 */
	public List<BbsThreadDto> getNewThreadList(Integer companyCd){
		List<BbsThreadDto> list = new ArrayList<BbsThreadDto>();
		list = this.bbsThreadDao.selectBYComMobNewBbs(companyCd);
		return list;
	}
}