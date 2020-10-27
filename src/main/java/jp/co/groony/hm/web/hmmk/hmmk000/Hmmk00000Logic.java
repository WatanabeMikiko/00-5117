/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk000;

import jp.co.groony.hm.dao.KaiinMailRegisterDao;
import jp.co.groony.hm.dao.PointAddAddDao;
import jp.co.groony.hm.dto.KaiinMailRegisterDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;



/**
 * モバイル－会員情報入力　ロジック
 * @author fukuie
 *
 */
public class Hmmk00000Logic extends HmmkLogic {

	/**
	 * ポイント付与DAO
	 */
	public PointAddAddDao pointAddAddDao;

	/**
	 * 会員メール登録Dao
	 */
	public KaiinMailRegisterDao kaiinMailRegisterDao;

	/**
	 * 会員メール登録追加
	 * @param kmrDto
	 * @return
	 */
	public int insertKaiinMailRegister(KaiinMailRegisterDto kmrDto){
		return this.kaiinMailRegisterDao.insert(kmrDto);
	}

	/**
	 * 会員メール登録番号取得
	 * @return
	 */
	public Integer getCurrvalKaiinMailRegisterNo(){
		return this.kaiinMailRegisterDao.getCurrvalKaiinMailRegisterNoSeq();
	}

	/**
	 * 代替売上番号により、ポイント付与登録件数取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	public int getPointAddCnt(Integer companyCd, Integer officeCd, String termId, Integer salesNo) {
		return pointAddAddDao.selectCntBySubSalesNo(companyCd, officeCd, termId, salesNo);
	}
}
