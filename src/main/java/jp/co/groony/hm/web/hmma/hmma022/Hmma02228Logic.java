/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.SalesDetailsDao;


/**
 * 再来店分析　失客顧客一覧
 * @author shirokawa
 *
 */
public class Hmma02228Logic extends Hmma022Logic {

	/**
	 * 再来店分析 顧客情報DAO
	 */
	public KokyakuExpRevisitAnalyzeDao kokyakuExpRevisitAnalyzeDao;

	/**
	 * 売上明細テーブルDAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 再来店分析 顧客情報取得
	 */
	public List<KokyakuExpRevisitAnalyzeDto> selectRevisitAnalyzeKokyaku(Integer companyCd,Integer officeCd,String haUserId,Timestamp visitMonth,List<String> notRevisitKaiinNoItems)throws Exception{
		return this.kokyakuExpRevisitAnalyzeDao.selectRevisitAnalyzeKokyaku(companyCd, officeCd, haUserId, visitMonth, notRevisitKaiinNoItems);
	}

}
