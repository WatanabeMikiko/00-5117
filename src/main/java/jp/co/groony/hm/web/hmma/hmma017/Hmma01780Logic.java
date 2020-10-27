/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.KokyakuGroupItemDao;
import jp.co.groony.hm.dao.KokyakuGroupItemLayoutDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupSKey;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * 顧客グループ一覧
 * @author kakuta
 *
 */
public class Hmma01780Logic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ										*/
/*----------------------------------------------*/
	/**
	 * 顧客管理グループテーブルDAO
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;

	/**
	 * 顧客グループ項目レイアウトDAO
	 */
	public KokyakuGroupItemLayoutDao kokyakuGroupItemLayoutDao;

	/**
	 * 顧客グループ項目DAO
	 */
	public KokyakuGroupItemDao kokyakuGroupItemDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 顧客グループ全件数取得
	 * @return
	 */
	public int selectKokyakuGroupCnt( final Integer companyCd ) {

		return this.kokyakuKanriGroupDao.selectKokyakuKanriGroupCntByCompanyCd( companyCd );
	}

	/**
	 * 顧客グループ一覧取得
	 * @param
	 * @return
	 */
	public List<KokyakuKanriGroupDto> selectKokyakuKanriGroup( final Hmma01780Page page, final Integer companyCd ) {

		int cntFrom = (page.dispCntTo-page.dispCntFrom+1);

		return this.kokyakuKanriGroupDao.selectKokyakuKanriGroupByCompanyCd(
				companyCd,
				page.sortType01780,
				page.dispCntFrom-1,
				cntFrom);
	}

	/**
	 * 顧客グループ削除
	 * @param
	 * @return 削除件数
	 */
//	public int doDelete( final KokyakuKanriGroupDto kokyakuKanriGroupDto ) {
	public int doDelete(final List<KokyakuKanriGroupDto> kokyakuKanriGroupItems) {
		//int cnt = 0;
		int delCnt = 0;

        for(KokyakuKanriGroupDto kkgDto : (List<KokyakuKanriGroupDto>) kokyakuKanriGroupItems){
        	//削除チェックありなら削除
        	if(true == kkgDto.isChekFlag()){
        		try{
        			//DB削除
        			this.kokyakuKanriGroupDao.delete(kkgDto);
        			delCnt++;
        		}catch (NotSingleRowUpdatedRuntimeException e){
	    			//排他エラー
	    			delCnt = 0;	//初期化
	    			List<Object> olist = new ArrayList<Object>();
	    			olist.add(kkgDto.getKokyakuGroupName() + "[kkgCode=" + kkgDto.getKokyakuGroupCode() + "]");
	    			throw new SRuntimeException("Wapp0007", olist.toArray());
        		}
        	}
        }


/*
		try {
			// 顧客グループ削除
			cnt = this.kokyakuKanriGroupDao.delete( kokyakuKanriGroupDto );
		} catch ( NotSingleRowUpdatedRuntimeException e ) {
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
*/
		return delCnt;
	}

	/**
	 * 検索全件数
	 */
	public int cntBySkey( KokyakuKanriGroupSKey skey ){

		return this.kokyakuKanriGroupDao.selCntBySchKey(skey);

	}

	/**
	 * 顧客グループコードによる件数検索
	 */
	public int cntByKokyakuGroupCode( Integer KokyakuGroupCode ){

		return this.kokyakuKanriGroupDao.selectCntByKokyakuGroupCode(KokyakuGroupCode);

	}

	/**
	 * 検索一覧取得処理
	 * @param
	 * @return
	 */
	public List<KokyakuKanriGroupDto> selectBySkey(
			final Hmma01780Page page,
			final KokyakuKanriGroupSKey skey) {

		int cntFrom = (page.dispCntTo-page.dispCntFrom+1);

		return this.kokyakuKanriGroupDao.selPageBySchKey( skey,
				page.sortType01780,
				page.dispCntFrom-1,
				cntFrom);
	}
}
