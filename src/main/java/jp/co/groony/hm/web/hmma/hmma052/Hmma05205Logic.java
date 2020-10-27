/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma052;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.ScheduleCategoryDao;
import jp.co.groony.hm.dao.ScheduleDao;
import jp.co.groony.hm.dto.ScheduleCategoryDto;
import jp.co.groony.hm.web.hmma.hmma050.Hmma050Logic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * @author shimajiri
 *
 */
public class Hmma05205Logic extends Hmma050Logic {

	/**
	 * カテゴリーDao
	 */
	public ScheduleCategoryDao scheduleCategoryDao;
	/**
	 * スケジュールDao
	 */
	public ScheduleDao scheduleDao;

	/**
	 * カテゴリー更新
	 * @param page
	 */
	public void updateCategory(Hmma05205Page page){
		// カテゴリーカラーの選択エラー
		if(page.schCategoryColor.equals("#ffffff")){
			throw new SRuntimeException("Eapp1522");
		}
		// カテゴリー取得
		ScheduleCategoryDto dto = new ScheduleCategoryDto();
		dto = this.scheduleCategoryDao.selectByOtherFlg(
				page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), page.scheduleCategoryCd,false);
		// カテゴリーカラー
		dto.setSchCategoryColor(page.schCategoryColor);
		// 公開区分
		dto.setSchCategoryOpenKbn(page.schCategoryOpenKbn);
		// カテゴリー名
		dto.setSchCategoryName(page.scheduleCategoryName);
		// 更新
		try{
			this.scheduleCategoryDao.update(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		this.schCategoryUpList(page);
	}
	/**
	 * カテゴリー削除
	 * @param page
	 */
	public void deleteCategory(Hmma05205Page page){
		// カテゴリー取得
		ScheduleCategoryDto dto = new ScheduleCategoryDto();
		try{
			dto = this.scheduleCategoryDao.selectByOtherFlg(
					page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), page.scheduleCategoryCd,false);
		}catch(NullPointerException e){
			dto.setSchCategoryCd(page.scheduleCategoryCd);
		}
		// カテゴリー削除
		try {
			this.scheduleCategoryDao.delete(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		// 他人に公開しているカテゴリー削除(他人フラグ:true )
		try{
			this.scheduleCategoryDao.deleteOthers(page.getHansokuUserDto().getCompanyCd(),page.getHansokuUserDto().getHaUserId(),page.scheduleCategoryCd);
		}catch(NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		// 削除したカテゴリーに属するスケジュールを削除
		try{
			this.scheduleDao.deleteCategory(page.getHansokuUserDto().getCompanyCd()	, page.getHansokuUserDto().getHaUserId(), page.scheduleCategoryCd);
		}catch(NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

	}
	/**
	 * カテゴリー取得
	 * @param page
	 * @return
	 */
	public ScheduleCategoryDto selectScheduleCategoryDto(Hmma05205Page page){
		ScheduleCategoryDto dto = null;
		try{
			dto = this.scheduleCategoryDao.selectByOtherFlg(
					page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), page.scheduleCategoryCd,false);
		}catch(NullPointerException e){
			dto = null;
		}
		return dto;
	}

	/**
	 * 他人のところにある自分のカテゴリーを更新
	 * @author shimajiri;2010/10/01
	 * @param page
	 */
	public void schCategoryUpList(Hmma05205Page page){
		// カテゴリーリスト取得
		List<ScheduleCategoryDto> list = new ArrayList<ScheduleCategoryDto>();
		list = this.scheduleCategoryDao.selectByOtherFlgList(
				page.getHansokuUserDto().getCompanyCd(), page.scheduleCategoryCd,true);
		// リスト分繰り返し
		for(ScheduleCategoryDto dto:list){
			// カテゴリーカラー
			dto.setSchCategoryColor(page.schCategoryColor);
			// 公開区分
			dto.setSchCategoryOpenKbn(page.schCategoryOpenKbn);
			// カテゴリー名
			dto.setSchCategoryName(page.scheduleCategoryName);
			// 更新
			try{
				this.scheduleCategoryDao.update(dto);
			}catch(NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
	}

}
