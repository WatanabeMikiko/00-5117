/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.KokyakuGroupItemDao;
import jp.co.groony.hm.dao.KokyakuGroupItemLayoutDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupSKey;
import jp.co.groony.hm.dao.KokyakuMileageDao;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuMileageDto;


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

	/**
	 * 顧客マイレージテーブルDAO
	 */
	public KokyakuMileageDao kokyakuMileageDao;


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

		//顧客マイレージ側に削除対象の顧客グループが設定されていないかチェックする
		boolean mileageCheck = false;
		StringBuilder mileageMessage = new StringBuilder();
		boolean kokyakuGroupComma = false;

		for(KokyakuKanriGroupDto kkgDto : (List<KokyakuKanriGroupDto>) kokyakuKanriGroupItems){
			//削除対象か？
			if(true == kkgDto.isChekFlag()){
				//削除対象の場合は顧客グループコードから顧客マイレージを取得する
				List<KokyakuMileageDto> kokyakuMileageList = this.kokyakuMileageDao.selectByKokyakuGroupCode(kkgDto.getCompanyCd(), kkgDto.getKokyakuGroupCode());
				//削除対象の顧客グループが顧客マイレージに存在する場合はチェックフラグをtrueにしてメッセージを作成する。
				if(kokyakuMileageList != null && kokyakuMileageList.size() > 0) {
					mileageCheck = true;
					if(kokyakuGroupComma) mileageMessage.append("、");
					kokyakuGroupComma = true;
					mileageMessage.append(kkgDto.getKokyakuGroupName());
					mileageMessage.append("は");
					boolean kokyakuMileageComma = false;
					for(KokyakuMileageDto kokyakuMileage : kokyakuMileageList) {
						if(kokyakuMileageComma) mileageMessage.append("、");
						kokyakuMileageComma = true;
						mileageMessage.append(kokyakuMileage.getKyaMileageName());
					}
					mileageMessage.append("に登録されているため");
				}
			}
		}
		if(mileageCheck) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(mileageMessage.toString());
			throw new SRuntimeException("Wapp117i", olist.toArray());
		}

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
