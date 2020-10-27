/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.util.List;

import jp.co.groony.hm.dao.TodoInfoDao;
import jp.co.groony.hm.dto.TodoInfoDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;




/**
 * ToDoガジェット ロジック
 * @author ootsubo
 *
 */
public class Hmma05800Logic extends Hmma058Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * ToDo情報TBL DAO
	 */
	public TodoInfoDao todoInfoDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ToDoリスト取得
	 */
	public List<TodoInfoDto> getToDoInfoList( final Hmma05800Page page ) {
		
		return this.todoInfoDao.selectByTiDate(
				page.getHansokuUserDto().getCompanyCd(),
				page.getHansokuUserDto().getHaUserId(),
				GrDate.getSysDate() );
	}
	
	/**
	 * 処理区分更新処理
	 * @param tiList
	 * @return
	 */
	public int updateDisposeKbn( final List<TodoInfoDto> tiList, final boolean disposeKbn ) {
		
		// 更新件数
		int cnt = 0;
		
		for( TodoInfoDto todoInfoDto : tiList ) {
			
			if( true == todoInfoDto.isSelectedFlg() ) {
				
				todoInfoDto.setTiDisposeKbn( disposeKbn );
			
				try {
					cnt += this.todoInfoDao.update( todoInfoDto );
				} catch( Exception e ) {
					// 排他エラー
					throw new SRuntimeException( "Wapp0001" );
				}
			}
		}
		
		return cnt;	
	}
	
	/**
	 * 削除処理
	 * @param tiList
	 * @return
	 */
	public int deleteToDoInfo( final List<TodoInfoDto> tiList ) {
		
		// 更新件数
		int cnt = 0;
		
		for( TodoInfoDto todoInfoDto : tiList ) {
			
			if( true == todoInfoDto.isSelectedFlg() ) {
			
				try {
					cnt += this.todoInfoDao.delete( todoInfoDto );
				
				} catch( Exception e ) {
					// 排他エラー
					throw new SRuntimeException( "Wapp0001" );
				}
			}
		}
		
		return cnt;	
	}
}
