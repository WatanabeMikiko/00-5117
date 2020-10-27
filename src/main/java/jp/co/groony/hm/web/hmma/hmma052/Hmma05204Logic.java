/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma052;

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
public class Hmma05204Logic extends Hmma050Logic {

	/**
	 * カテゴリーDao
	 */
	public ScheduleCategoryDao scheduleCategoryDao;
	/**
	 * カテゴリー登録
	 * @param page
	 */
	public void insertCategory(Hmma05204Page page){
		// カテゴリーカラーの選択エラー
		if(page.schCategoryColor.equals("#ffffff")){
			throw new SRuntimeException("Eapp1522");
		}
		if(page.schCategoryColor == null){
			throw new SRuntimeException("Wapp1521");
		}
		// カテゴリーDto
		ScheduleCategoryDto dto = new ScheduleCategoryDto();
		// ユーザ
		dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
		// 会社コード
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		// カテゴリー名
		dto.setSchCategoryName(page.scheduleCategoryName);
		// カテゴリーカラー
		dto.setSchCategoryColor(page.schCategoryColor);
		// カテゴリー公開区分
		dto.setSchCategoryOpenKbn(page.schCategoryOpenKbn);
		// 表示フラグ
		dto.setSchCategoryDispFlg(true);
		// カテゴリー区分
		dto.setSchCategoryKbn("1");
		// 登録ユーザ
		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
		// 更新ユーザ
		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		// 登録日付
		dto.setRegDate(GrDate.getSysTimestamp());
		// 更新日付
		dto.setTimestamp(GrDate.getSysTimestamp());
		// 他人フラグ
		dto.setOtherUserFlg(false);

		try{
			// スケジュール登録
			this.scheduleCategoryDao.insert(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}
}
