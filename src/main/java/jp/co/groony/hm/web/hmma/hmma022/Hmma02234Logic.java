/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dao.AfterFollowMailTemplateDao;
import jp.co.groony.hm.dto.AfterFollowMailTemplateDto;
import jp.co.groony.util.GrStr;


/**
 * アフターフォロー分析
 * 本文作成方法の入力
 * 
 * @author kakuta
 */
public class Hmma02234Logic extends Hmma022Logic {

	/**
	 * アフターフォローメールテンプレートDAO
	 */
	public AfterFollowMailTemplateDao afterFollowMailTemplateDao;

	/**
	 * アフターフォローメールテンプレート件数取得
	 *
	 * @param companyCd		セッションID
	 * @param schAfmtName	テンプレート名
	 * @return
	 */
	public int getAfterFollowMailTemplateCount(Integer companyCd, String schAfmtName) {
		return this.afterFollowMailTemplateDao.selectByCompanyCdCount(companyCd, "%"+GrStr.trim(schAfmtName)+"%");
	}

	/**
	 * アフターフォローメールテンプレート一覧取得
	 *
	 * @param companyCd		セッションID
	 * @param schAfmtTitle	テンプレート名
	 * @param dispCntFrom	開始行
	 * @param dispCnt		取得件数
	 * @return
	 */
	public List<AfterFollowMailTemplateDto> getAfterFollowMailTemplateList(
			Integer companyCd, String schAfmtTitle, int dispCntFrom, int dispCnt) {
		return this.afterFollowMailTemplateDao.selectByCompanyCd(companyCd, "%"+GrStr.trim(schAfmtTitle)+"%", dispCntFrom, dispCnt);
	}
}
