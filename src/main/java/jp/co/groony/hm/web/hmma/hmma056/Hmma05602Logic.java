/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma056;

import java.util.List;

import jp.co.groony.hm.dao.BbsCategoryDao;
import jp.co.groony.hm.dao.BbsFavoriteThreadDao;
import jp.co.groony.hm.dao.BbsThreadDao;
import jp.co.groony.hm.dao.BbsWriteDataDao;
import jp.co.groony.hm.dto.BbsCategoryDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;



/**
 * 掲示板管理画面ロジック
 * @author hamada
 *
 */
public class Hmma05602Logic extends Hmma056Logic {
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 掲示板カテゴリーTBL DAO
	 */
	public BbsCategoryDao bbsCategoryDao;
	
	/**
	 * 掲示板スレッドTBL DAO
	 */
	public BbsThreadDao bbsThreadDao;
	
	/**
	 * 掲示板お気に入りTBL DAO
	 */
	public BbsFavoriteThreadDao bbsFavoriteThreadDao;
	
	/**
	 * 掲示板レスTBL DAO
	 */
	public BbsWriteDataDao bbsWriteDataDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * カテゴリ情報取得
	 */
	public List<BbsCategoryDto> getCategoryList(Integer companyCd) {

		return this.bbsCategoryDao.selectAllByCompanyCd( companyCd );
		
	} 
	

	
	/**
	 * カテゴリ新規登録
	 * @param  ページクラス
	 */
	public void insertCategoryInfo(final Hmma05602Page page) throws SRuntimeException{
		
		//画面情報をテーブルDTOにセット
		final BbsCategoryDto dto = setInfoCategoryDto(page,0);
		
		//登録
		this.bbsCategoryDao.insert(dto);
		
	}

	/**
	 * 会社コードごとの最大カテゴリ番号取得
	 * @param companyCd
	 * @return
	 */
	private Integer getSelectMaxNo(Integer companyCd) {
		Integer intVar=0;
		//会社コードによる最大カテゴリ番号取得
		intVar = this.bbsCategoryDao.selectMaxNo(companyCd);
		if (intVar == null) {
			intVar = 1;
		} else {
			intVar++;
		}
		return intVar;
	}
	
	
	/**
	 * 画面情報をカテゴリテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private BbsCategoryDto setInfoCategoryDto(final Hmma05602Page page, Integer intMode){
		BbsCategoryDto bbsCategoryDto = new BbsCategoryDto();
		if (intMode == 0) {
			//登録
			bbsCategoryDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			bbsCategoryDto.setBbsCategoryCd(getSelectMaxNo(page.getHansokuUserDto().getCompanyCd()));
			bbsCategoryDto.setBbsCategoryName(page.newCategoryTitle);
			bbsCategoryDto.setRegUser( page.getHansokuUserDto().getHaUserId() );	
			bbsCategoryDto.setRegDate( GrDate.getSysTimestamp() );					
			bbsCategoryDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );	
			bbsCategoryDto.setTimestamp( GrDate.getSysTimestamp() );						
		} else if (intMode == 1) {
			//更新
			bbsCategoryDto = this.bbsCategoryDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.selectedBbsCategoryCd );
			bbsCategoryDto.setBbsCategoryName(page.selectedBbsCategoryName);
		} else if (intMode == 2) {
			//削除 カテゴリテーブル
			bbsCategoryDto = this.bbsCategoryDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.selectedBbsCategoryCd);
		}
		
		return bbsCategoryDto;
	}

	
	/**
	 * カテゴリ更新
	 * @param page
	 * @throws SRuntimeException
	 */
	public void updateCategoryInfo(final Hmma05602Page page) throws SRuntimeException{	
		//画面情報をテーブルDTOにセット
		final BbsCategoryDto dto = setInfoCategoryDto(page,1);
		
		//更新
		this.bbsCategoryDao.update(dto);		
	}
	
	/**
	 * スレッドテーブル削除
	 * @param page
	 * @return
	 */
	private void DeleteInfoThreadDto(final Hmma05602Page page) {
		//削除 スレッドテーブル
		this.bbsThreadDao.deleteAllByCoAndCateogry(page.getHansokuUserDto().getCompanyCd(), page.selectedBbsCategoryCd);
	}
	
	/**
	 * お気に入りテーブル削除
	 * @param page
	 * @return
	 */
	private void DeleteInfoFavoriteThreadDto(final Hmma05602Page page) {
		//削除 スレッドテーブル
		this.bbsFavoriteThreadDao.deleteAllByCoAndCateogry(page.getHansokuUserDto().getCompanyCd(), page.selectedBbsCategoryCd);
	}
	
	/**
	 * レステーブル削除
	 * @param page
	 * @return
	 */
	private void DeleteInfoWriteDataDto(final Hmma05602Page page) {
		//削除 スレッドテーブル
		this.bbsWriteDataDao.deleteAllByCoAndCateogry(page.getHansokuUserDto().getCompanyCd(), page.selectedBbsCategoryCd);
	}	
	
	
	/**
	 * カテゴリ削除
	 * @param page
	 * @throws SRuntimeException
	 */
	public void deleteCategoryInfo(final Hmma05602Page page) throws SRuntimeException{	
		//画面情報をテーブルDTOにセット
		final BbsCategoryDto dto = setInfoCategoryDto(page,2);
		
		//削除 カテゴリテーブル
		this.bbsCategoryDao.delete(dto);		

		//削除 スレッドテーブル
		this.DeleteInfoThreadDto(page);	
		
		//削除 お気に入りテーブル
		this.DeleteInfoFavoriteThreadDto(page);
		
		//削除 レステーブル
		this.DeleteInfoWriteDataDto(page);
	}
	
	
	
	
	
}
