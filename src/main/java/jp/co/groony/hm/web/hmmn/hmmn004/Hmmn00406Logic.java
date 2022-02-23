/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.util.List;

import jp.co.groony.hm.dao.ParamMastDao;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * パラメータマスタ(環境単位)一覧
 *
 * @author sano
 *
 */
public class Hmmn00406Logic extends HmmnLogic {

	/**
	 * パラメータマスタ(環境単位)DAO
	 */
	public ParamMastDao paramMastDao;

	/**
	 * パラメータマスタ(環境単位)一覧取得
	 *
	 * @return
	 */
	public List<ParamMastDto> selectParamMastList() {

		return this.paramMastDao.selectAll();
	}

	/**
	 * パラメータマスタ(環境単位)削除
	 *
	 * @param パラメータマスタ(環境単位)リスト
	 * @return 削除件数
	 */
	public int doDelete(final ParamMastDto pmDto) {

		int cnt = 0;

		// 更新
		try {
			cnt = this.paramMastDao.delete(pmDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0002");
		}

		return cnt;
	}

	/**
	 * パラメータマスタ(環境単位)変更
	 *
	 * @param パラメータマスタ(環境単位)
	 * @return 新規登録件数
	 */
	public int doUpdate(final ParamMastDto pmDto) {

		int cnt = 0;

		// 更新
		try {
			cnt = this.paramMastDao.update(pmDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * パラメータマスタ(環境単位)登録
	 *
	 * @param パラメータマスタ(環境単位)
	 * @return
	 */
	public int doInsert(final ParamMastDto pmDto) {

		int cnt = 0;

		// 挿入
		try {
			cnt = this.paramMastDao.insert(pmDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * パラメータマスタ(環境単位)登録件数取得
	 *
	 * @param 会社コード
	 * @param パラメータコード
	 * @return
	 */
	public int getParamMastCount(String paramCd) {
		return null == this.paramMastDao.selectById(paramCd) ? 0 : 1;
	}
}
