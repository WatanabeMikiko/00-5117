/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn005;

import java.util.List;

import jp.co.groony.hm.dao.GyousyaDao;
import jp.co.groony.hm.dao.GyousyaSKey;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dto.GyousyaDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

/**
 * 顧客一覧画面(アプリ購入会社)
 * @author matuda
 *
 */
public class Hmmn00500Logic extends HmmnLogic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	

	/**
	 * 業者DAO
	 */
	public GyousyaDao gyousyaDao;
	
	/**
	 * 購入アプリサービステーブルDAO
	 */
	public KounyuServiceDao kounyuServiceDao;
	
	/**
	 * 販売促進ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;
	
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 検索全件数
	 */
	public int cntBySkey( GyousyaSKey skey ){
		
		return this.gyousyaDao.selCntBySchKey(skey);
		
	}
	
	/**
	 * 顧客検索一覧取得処理
	 * @param
	 * @return
	 */
	public List<GyousyaDto> selectBySkey( GyousyaSKey skey, String sortType, int dispCntFrom, int dispCnt ) {
		
		return this.gyousyaDao.selPageBySchKey( skey, sortType, dispCntFrom, dispCnt);
	} 
	
//	
//	
//	/**
//	 * 業者名検索全件数取得
//	 * @return
//	 */
//	public int selectCntByGySyaMei( final Hmmn00500Page page ) {
//
//		return this.gyousyaDao.cntByGySyaMei(page.gySyaMeiCond);
//	}
//	
//	/**
//	 * 業者名検索一覧取得処理
//	 * @param
//	 * @return
//	 */
//	public List<GyousyaDto> selectByCoSyaMei( final Hmmn00500Page page ) {
//	
//		return this.gyousyaDao.selectByGySyaMei(
//				page.sortType00500,
//				page.gySyaMeiCond,
//				(page.dispCntFrom-1), 
//				(page.dispCntTo-page.dispCntFrom+1));
//	}
//	
//	/**
//	 * 複数条件検索一覧全件数取得
//	 * @param
//	 * @return
//	 */
//	public int selectCntByMultiple( final Hmmn00500Page page ) {
//	
//		
//		return this.gyousyaDao.selectCntByMultiple(
//				page.gyAddCdCond,
//				page.gyGyousyuCdCond
//				);
//	}
//	/**
//	 * 複数条件検索一覧取得処理
//	 * @param
//	 * @return
//	 */
//	public List<GyousyaDto> selectByMultiple( final Hmmn00500Page page ) {
//		
//		return this.gyousyaDao.selectByMultiple(
//				page.sortType00500,
//				page.gyAddCdCond,
//				page.gyGyousyuCdCond,
//				(page.dispCntFrom-1), 
//				(page.dispCntTo-page.dispCntFrom+1));
//	}
//	
//	
//	
//	/**
//	 * 頭文字検索一覧全件数取得
//	 * @param
//	 * @return
//	 */
//	public int selectCntByKashiraMoji( final String kashiraMoji ) {
//	
//		return this.gyousyaDao.selectCntByKashiraMoji( kashiraMoji );
//	}
//	/**
//	 * 頭文字検索一覧取得処理
//	 * @param
//	 * @return
//	 */
//	public List<GyousyaDto> selectByKashiraMoji( final Hmmn00500Page page, final String kashiraMoji ) {
//	
//		return this.gyousyaDao.selectByKashiraMoji( 
//				page.sortType00500,
//				kashiraMoji,
//				(page.dispCntFrom-1), 
//				(page.dispCntTo-page.dispCntFrom+1));
//	}
	
	/**
	 * 業者削除
	 * @param gyousyaItems
	 * @return
	 * @throws Exception
	 */
	public int deleteCompany(final List<GyousyaDto> gyousyaItems)
			throws Exception {

		int delCnt = 0;
		for (GyousyaDto gyDto : (List<GyousyaDto>) gyousyaItems) {
			//削除チェックありなら削除
			if (true == gyDto.isDelflg()) {

				//業者テーブルデータ削除
				try {
					//業者データ削除
					this.gyousyaDao.delete(gyDto);
					delCnt++;
				} catch (NotSingleRowUpdatedRuntimeException e) {
					//排他エラー
					delCnt = 9999; //排他
//					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		return delCnt;
	}

}
