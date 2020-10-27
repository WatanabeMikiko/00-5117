/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.dto.HaUserGroupDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * ユーザグループ一覧
 * @author ootsubo
 *
 */
public class Hmma00106Logic extends Hmma001Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ユーザグループ全件数取得
	 * @return
	 */
	public int selectHaUserGrpAllCnt(final Integer companyCd) {

		return this.haUserGroupDao.selectCntByCompanyCd(companyCd);
	}
	
	/**
	 * ユーザグループ一覧取得
	 * @param
	 * @return
	 */
	public List<HaUserGroupDto> selectHaUserGrp(final Hmma00106Page page) {
	
		return this.haUserGroupDao.selectOnCompany(
				page.getHansokuUserDto().getCompanyCd(),
				page.sortType00106,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
	
	/**
	 * グループ削除
	 * @param
	 * @return 削除件数
	 */
	public int doDelete( final HaUserGroupDto haUserGrpDto ) throws IOException {
		
		int cnt = 0;
		try {
			cnt = this.haUserGroupDao.delete( haUserGrpDto );
			
			this.hansokuUserDao.updateGrpCd( haUserGrpDto.getCompanyCd(), haUserGrpDto.getHaUserGrpCd() );
		} catch( NotSingleRowUpdatedRuntimeException e ) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
		return cnt;
	}
}
