/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.util.List;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.SalesDailySummaryTaskDto;
import jp.co.groony.hm.logic.SalesDailySummaryLogic;
import jp.co.groony.hm.web.hmmn.HmmnLogic;

/**
 * 日別売上集計バッチ制御一覧ロジック
 * @author kakuta
 *
 */
public class Hmmn00405Logic extends HmmnLogic {

	/**
	 * 販促アプリの購入会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 売上集計(パーティショニング)作成ロジック
	 */
	public SalesDailySummaryLogic salesDailySummaryLogic;

	/**
	 * 日別売上集計バッチ制御一覧取得。100件まで。
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象営業日
	 * @param 処理ステータス
	 * @return 日別売上集計バッチ制御一覧
	 */
	public List<SalesDailySummaryTaskDto> getList(Integer companyCd, Integer officeCd, String openDate, String procStat) {
		return this.salesDailySummaryLogic.getList(companyCd, officeCd, openDate, procStat);
	}

	/**
	 * 日別売上集計バッチ制御登録
	 * 未処理がない場合に登録する。
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象営業日
	 * @param 担当者コード
	 * @return 登録件数
	 */
	public int insert(Integer companyCd, Integer officeCd, String openDate, String TaEigyoCd) {
		return this.salesDailySummaryLogic.insertSalesDailySummaryTask(companyCd, officeCd, openDate, openDate, TaEigyoCd, true);
	}

	/**
	 * 会社存在チェック
	 * @param 会社コード
	 * @return 有:true,無:false
	 */
	public boolean isCompanyCd(Integer companyCd) {
		return this.companyDao.isCompanyCd(companyCd);
	}

	/**
	 * 店舗存在チェック
	 * @param 会社コード
	 * @param 店舗コード
	 * @return 有:true,無:false
	 */
	public boolean isOfficeCd(Integer companyCd, Integer officeCd) {
		return this.officeDao.isOfficeCd(companyCd, officeCd);
	}

}
