/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma052;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.ScheduleCategoryDao;
import jp.co.groony.hm.dto.ScheduleCategoryDto;
import jp.co.groony.hm.web.hmma.hmma050.Hmma050Logic;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * @author shimajiri
 *
 */
public class Hmma05206Logic extends Hmma050Logic {
	/**
	 * スケジュールカテゴリーDao
	 */
	public ScheduleCategoryDao scheduleCategoryDao;
	/**
	 * 他人カテゴリー表示
	 * @param page
	 * @return
	 */
	public List<ScheduleCategoryDto> selectCategoryList(Hmma05206Page page){
		// 
		List<ScheduleCategoryDto> list = null;
		try{
			list = this.scheduleCategoryDao.selectOtherUserCategory(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
		}catch(NullPointerException e){
			list = new ArrayList<ScheduleCategoryDto>();
		}
		// 
		List<ScheduleCategoryDto> dtoList = null;
		try{
			dtoList = this.scheduleCategoryDao.selectOtherUser(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
		}catch(NullPointerException e){
			dtoList = new ArrayList<ScheduleCategoryDto>();
		}
		// 
		for(ScheduleCategoryDto schDto:list){
			// 
			for(ScheduleCategoryDto dto:dtoList){
				if(dto.getSchCategoryCd().equals(schDto.getSchCategoryCd())){
					schDto.setInsertFlg(true);
					schDto.setOriginFlg(true);
				}
			}
		}
		return list;
	}
	
	/**
	 * 他人カテゴリー更新（自分のカレンダーに表示・非表示）
	 */
	public void updateCategory(Hmma05206Page page){
		// 
		List<ScheduleCategoryDto> dtoList = 
			this.scheduleCategoryDao.selectOtherUser(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
		// 削除リスト
		List<BigDecimal> delList = new ArrayList<BigDecimal>();
		// 登録リスト
		List<ScheduleCategoryDto> insList = new ArrayList<ScheduleCategoryDto>();
		// 
		for(ScheduleCategoryDto dto:page.categoryItems){
			// 
			if(!dto.isInsertFlg()){
				//
				for(ScheduleCategoryDto cateDto:dtoList){
					//
					if(cateDto.getSchCategoryCd().equals(dto.getSchCategoryCd())){
						//delete
						delList.add(cateDto.getSchCategoryCd());
					}
				}
			}else{
				//insert
				// カテゴリーDto
				ScheduleCategoryDto schDto = this.scheduleCategoryDao.selectByOtherFlg(
						page.getHansokuUserDto().getCompanyCd(), dto.getHaUserId(), dto.getSchCategoryCd(),false);
				// 他人フラグ
				dto.setOtherUserFlg(true);
				// カテゴリーカラー
				dto.setSchCategoryColor(schDto.getSchCategoryColor());
				// カテゴリー名
				dto.setSchCategoryName(schDto.getSchCategoryName());
				// カテゴリー公開区分
				dto.setSchCategoryOpenKbn(schDto.getSchCategoryOpenKbn());
				// ユーザID
				dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
				// 会社コード
				dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				// 表示フラグ
				dto.setSchCategoryDispFlg(true);
				// カテゴリー区分
				dto.setSchCategoryKbn("2");
				// 登録ユーザ
				dto.setRegUser(page.getHansokuUserDto().getHaUserId());
				// 更新ユーザ
				dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				// 登録日付
				dto.setRegDate(GrDate.getSysTimestamp());
				// 更新日付
				dto.setTimestamp(GrDate.getSysTimestamp());
				// 
				if(!dto.isOriginFlg()){
					insList.add(dto);
				}
			}
		}
		// 他人カテゴリー削除(非表示)
		if(delList.size() != 0 ){
			for(BigDecimal num :delList){
				try{
					this.scheduleCategoryDao.deleteList(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), num);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");				
				}
			}
		}
		// 他人カテゴリー登録(表示)
		if(insList.size() != 0 ){
			try{
				this.scheduleCategoryDao.insertList(insList);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
	}
}
