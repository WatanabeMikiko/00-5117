/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma051;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;





/**
 * 行動区分設定 ロジック
 * @author ootsubo
 *
 */
public class Hmma05102Logic extends Hmma051Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 会社別汎用マスタDAO
	 */
	public CHanyouMastDao chanyouMastDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 行動区分リスト取得
	 */
	public List<CHanyouMastDto> getActionKbnList( final Integer companyCd, final String chanyouCd ) {

		return this.chanyouMastDao.selectByHanyouCd( companyCd, chanyouCd );
	}

	/**
	 * 行動区分設定
	 * @param page
	 * @return
	 */
	public int updateActionKbn( final Hmma05102Page page ) {

		int cnt = 0;

		try {

			for( CHanyouMastDto chanyouMastDto : page.actionKbnItems ) {

				if( null == chanyouMastDto.getCompanyCd() ) {

					// 次のアイテムコード取得
					int nextItemCd = this.chanyouMastDao.getNextvalActionKbnItemCdSeq();

					// 新規登録
					chanyouMastDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
					chanyouMastDto.setHanyouCd( HmConst.CHCD_ACTION_KBN );
					chanyouMastDto.setItemCd( String.valueOf( nextItemCd ) );
					chanyouMastDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
					chanyouMastDto.setRegDate( GrDate.getSysTimestamp() );
					chanyouMastDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
					chanyouMastDto.setTimestamp( GrDate.getSysTimestamp() );

					this.chanyouMastDao.insert( chanyouMastDto );

					cnt++;

				} else {

					// 更新
					chanyouMastDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );

					cnt += this.chanyouMastDao.update( chanyouMastDto );
				}
			}

		} catch( NotSingleRowUpdatedRuntimeException e ) {

			throw new SRuntimeException( "Wapp0001" );
		}

		return cnt;
	}

	/**
	 * 行動区分削除
	 * @param page
	 * @return
	 */
	public int deleteActionKbn( final Hmma05102Page page ) {

		try {

			if( null != page.actionKbnItems.get( page.actionKbnIndex ) ) {

				CHanyouMastDto chanyouMastDto =
					page.actionKbnItems.get( page.actionKbnIndex );

				// DBからレコード削除
				if( null != chanyouMastDto.getCompanyCd() ) {
					this.chanyouMastDao.delete( chanyouMastDto );
				}
				// リスト上から削除
				page.actionKbnItems.remove( page.actionKbnIndex );
			}

		} catch( NotSingleRowUpdatedRuntimeException e ) {

			throw new SRuntimeException( "Wapp0002" );
		}

		return 1;
	}
}
