/**
 *
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.HaUserGroupDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserGroupDto;

/**
 * 販促ユーザグループに関する共通ロジック
 * @author ootsubo
 *
 */
public class HmHaUserGroupLogic {
	/**
	 * 販促ユーザグループDAO
	 */
	public HaUserGroupDao haUserGroupDao;

	/**
	 * 店舗グループ用Dao
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 販促ユーザーDAO（担当）
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 販促ユーザグループ一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getHaUserGrpList( final Integer companyCd ) {

		List<HaUserGroupDto> haUserGroupList = this.haUserGroupDao.selectByCompanyCd( companyCd );

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		for( HaUserGroupDto haUserGrpDto : (List<HaUserGroupDto>) haUserGroupList ) {
			final FormListDto fldto = new FormListDto(haUserGrpDto.getHaUserGrpName(), haUserGrpDto.getHaUserGrpCd().toString() );
			formList.add(fldto);
		}

	    return formList;
	}
}
