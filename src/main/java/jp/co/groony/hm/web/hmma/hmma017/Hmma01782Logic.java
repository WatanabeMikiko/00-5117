/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 顧客グループ修正
 * @author kakuta
 *
 */
public class Hmma01782Logic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ										*/
/*----------------------------------------------*/
	/**
	 * 顧客管理グループテーブルDAO
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;

	/**
	 * 顧客管理グループ情報取得
	 * @param mailGrpCd
	 * @return
	 */
	public KokyakuKanriGroupDto getKokyakuKanriGroupInfo( final Integer kokyakuGroupCode ) {

		return this.kokyakuKanriGroupDao.selectById( kokyakuGroupCode );
	}

	/**
	 * DB更新処理
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int updateKokyakuKanriGroup( final KokyakuKanriGroupDto kokyakuKanriGroupDto) {

		int cnt = 0;
		try {
			cnt = this.kokyakuKanriGroupDao.update( kokyakuKanriGroupDto );
		} catch ( NotSingleRowUpdatedRuntimeException e ) {
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * ECサイトから登録された顧客の所属グループフラグを全てfalseに更新
	 * @param  companyCd
	 */
	public void allFalseEcNewKokyakuAttacheFlg(Integer companyCd) {

		this.kokyakuKanriGroupDao.updateAllFalseEcNewKokyakuAttacheFlg(companyCd);
	}
}
