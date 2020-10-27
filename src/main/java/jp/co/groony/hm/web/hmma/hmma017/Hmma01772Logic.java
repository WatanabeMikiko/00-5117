/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.dao.RezeptImportKokyakuCsvDao;
import jp.co.groony.hm.dto.RezeptImportKokyakuCsvDto;

/**
 * 他社レセコン
 * 未連携顧客をレセコンから取込 詳細
 *
 * @author ikemoto
 *
 */
public class Hmma01772Logic extends Hmma017Logic {

	/**
	 * CSVファイル取り込みDAO
	 */
	public RezeptImportKokyakuCsvDao rezeptImportKokyakuCsvDao;


	/**
	 * csv処理状況一覧の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param dtaskId
	 * @return
	 */
	public List<RezeptImportKokyakuCsvDto> getRezeptImportKokyakuCsvDtoList(Integer companyCd, Integer officeCd, Integer dtaskId) {
		return this.rezeptImportKokyakuCsvDao.selectByDtaskId(companyCd, officeCd, dtaskId);
	}
}
