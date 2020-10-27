/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.util.List;

import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * パラメータマスタ(会社単位)一覧
 * 
 * @author kakuta
 *
 */
public class Hmmn00402Logic extends HmmnLogic {

	/**
	 * パラメータマスタ(会社単位)DAO
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * パラメータマスタ(会社単位)一覧取得
	 * 
	 * @return
	 */
	public List<CParamMastDto> selectCpmList(Integer companyCd) {

		return this.cParamMastDao.selectByCompanyCd(companyCd);
	}

	/**
	 * パラメータマスタ(会社単位)件数取得
	 * 
	 * @return
	 */
	public int selectCpmCount(Integer companyCd) {

		return this.cParamMastDao.selectCountByCompanyCd(companyCd);
	}

	/**
	 * パラメータマスタ(会社単位)削除
	 * 
	 * @param パラメータマスタ(会社単位)リスト
	 * @return 削除件数
	 */
	public int deleteCpmList(final List<CParamMastDto> cpmItems) {

		int cnt = 0;
		// 引数のチェック
		if (null == cpmItems)
			return cnt;
		// ＤＢ処理
		for (CParamMastDto cpmDto : (List<CParamMastDto>) cpmItems) {
			// DB登録済の削除チェック処理(itemCdでDB登録済み判断)(項目入力のみ判断)
			if (true == cpmDto.isDelflg() && cpmDto.getCompanyCd() != null && !GrStr.isBlank(cpmDto.getParamCd())) {
				try {
					this.cParamMastDao.delete(cpmDto);
					cnt++;
				} catch (NotSingleRowUpdatedRuntimeException e) {
					// 排他エラー
					cnt = 0; // 初期化
					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		return cnt;
	}

	/**
	 * パラメータマスタ(会社単位)変更
	 * 
	 * @param パラメータマスタ(会社単位)
	 * @return 新規登録件数
	 */
	public int doUpdate(final CParamMastDto cpmDto) {

		int cnt = 0;

		// 更新
		try {
			cnt = this.cParamMastDao.update(cpmDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * パラメータマスタ(会社単位)登録
	 * 
	 * @param パラメータマスタ(会社単位)
	 * @return
	 */
	public int doInsert(final CParamMastDto cpmDto) {

		int cnt = 0;

		// 挿入
		try {
			cnt = this.cParamMastDao.insert(cpmDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * パラメータマスタ(会社単位)登録件数取得
	 * 
	 * @param 会社コード
	 * @param パラメータコード
	 * @return
	 */
	public int getCParamMastCount(Integer companyCd, String paramCd) {
		return this.cParamMastDao.selectCount(companyCd, paramCd);
	}
}
