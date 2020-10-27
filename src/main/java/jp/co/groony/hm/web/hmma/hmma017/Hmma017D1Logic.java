/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dao.SalesChargeTicketsHistoryDao;
import jp.co.groony.hm.dao.SalesChargeTicketsUsedHistoryDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryDto;
import jp.co.groony.hm.dto.SalesChargeTicketsUsedHistoryDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDto;


/**
 * チャージチケット一覧画面用ロジッククラス
 * @author t.kitagawa
 */
public class Hmma017D1Logic extends Hmma017Logic {
	/**
	 * チャージチケット DAO
	 */
	public SalesChargeTicketsDao salesChargeTicketsDao;

	/**
	 * チャージチケット履歴 DAO
	 */
	public SalesChargeTicketsHistoryDao salesChargeTicketsHistoryDao;

	/**
	 * チャージチケット利用履歴 DAO
	 */
	public SalesChargeTicketsUsedHistoryDao salesChargeTicketsUsedHistoryDao;

	/**
	 * 販売済みチャージチケットの件数（枚数）を取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param isDropCancel true の場合、残金0・返品・解約済みチケットを除外する
	 * @param isDropLimitOver true の場合、有効期限切れのチケットを除外する
	 * @return 販売済みチャージチケットの件数（枚数）
	 */
	public int getChargeTicketsCount(Integer companyCd, String kaiinNo, boolean isDropCancel, boolean isDropLimitOver) {
		return this.salesChargeTicketsDao.countTickets(companyCd, kaiinNo, isDropCancel, isDropLimitOver);
	}

	/**
	 * 販売済みチャージチケットの基本情報を取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param isDropCancel true の場合、残金0・返品・解約済みチケットを除外する
	 * @param isDropLimitOver true の場合、有効期限切れのチケットを除外する
	 * @param startOffset データ取得開始位置　0の場合は先頭から取得
	 * @param rowCount 最大データ取得件数　0の場合は全件取得
	 * @return 販売済みチャージチケットの基本情報
	 */
	public List<SalesChargeTicketsDto> getChargeTickets(Integer companyCd, String kaiinNo, boolean isDropCancel, boolean isDropLimitOver, Integer startOffset, Integer rowCount) {
		return this.salesChargeTicketsDao.selectTickets(companyCd, kaiinNo, isDropCancel, isDropLimitOver, startOffset, rowCount);
	}

	/**
	 * 販売済みチャージチケットの購入・チャージ履歴を取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済チャージチケット番号
	 * @param startOffset データ取得開始位置　0の場合は先頭から取得
	 * @param rowCount 最大データ取得件数　0の場合は全件取得
	 * @return 販売済みチャージチケットの購入・チャージ履歴情報
	 */
	public List<SalesChargeTicketsHistoryDto> getChargeTicketHistories(Integer companyCd, Integer officeCd, String termId, String kaiinNo, Integer salesChargeTicketsNo, Integer startOffset, Integer rowCount) {
		return this.salesChargeTicketsHistoryDao.selectHistories(companyCd, officeCd, termId, kaiinNo, salesChargeTicketsNo, startOffset, rowCount);
	}

	/**
	 * 販売済みチャージチケットの利用履歴を取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済チャージチケット番号
	 * @param startOffset データ取得開始位置　0の場合は先頭から取得
	 * @param rowCount 最大データ取得件数　0の場合は全件取得
	 * @return 販売済みチャージチケットの利用履歴情報
	 */
	public List<SalesChargeTicketsUsedHistoryDto> getChargeTicketUsedHistories(Integer companyCd, Integer officeCd, String termId, String kaiinNo, Integer salesChargeTicketsNo, Integer startOffset, Integer rowCount) {
		return this.salesChargeTicketsUsedHistoryDao.selectUsedHistories(companyCd, officeCd, termId, kaiinNo, salesChargeTicketsNo, startOffset, rowCount);
	}

	/**
	 * チャージチケットの直近の履歴情報を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param termId 端末ＩＤ
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済みチャージチケット番号
	 * @return チャージチケット履歴情報
	 */
	public SalesChargeTicketsHistoryDto getLatestHistory(Integer companyCd, Integer officeCd, String termId, String kaiinNo, Integer salesChargeTicketsNo) {
		List<SalesChargeTicketsHistoryDto> histories = this.salesChargeTicketsHistoryDao.selectHistories(companyCd, officeCd, termId, kaiinNo, salesChargeTicketsNo, 0, 1);
		return (histories != null && histories.size() > 0) ? histories.get(0) : null;
	}

	/**
	 * チャージチケットの直近の利用履歴情報を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param termId 端末ＩＤ
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済みチャージチケット番号
	 * @return チャージチケット利用履歴情報
	 */
	public SalesChargeTicketsUsedHistoryDto getLatestUsedHistory(Integer companyCd, Integer officeCd, String termId, String kaiinNo, Integer salesChargeTicketsNo) {
		List<SalesChargeTicketsUsedHistoryDto> histories = this.salesChargeTicketsUsedHistoryDao.selectUsedHistories(companyCd, officeCd, termId, kaiinNo, salesChargeTicketsNo, 0, 1);
		return (histories != null && histories.size() > 0) ? histories.get(0) : null;
	}

	/**
	 * チャージチケットへのチャージ回数を取得する
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済チャージチケット番号
	 * @return チャージチケットへのチャージ回数
	 */
	public Integer getChargeCount(Integer companyCd, String kaiinNo, Integer salesChargeTicketsNo) {
		return this.salesChargeTicketsHistoryDao.countHistory(companyCd, kaiinNo, salesChargeTicketsNo, false);
	}

	/**
	 * 売上情報を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param termId 端末ＩＤ
	 * @param salesNo レシート番号
	 * @return 売上情報
	 */
	public SalesDto getSalesInfo(Integer companyCd, Integer officeCd, String termId, Integer salesNo) {
		return this.salesDao.selectById(companyCd, officeCd, termId, salesNo);
	}

	/**
	 * 売上明細情報を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param termId 端末ＩＤ
	 * @param salesNo レシート番号
	 * @return 売上明細情報の一覧
	 */
	public List<SalesDetailsDto> getSalesDetails(Integer companyCd, Integer officeCd, String termId, Integer salesNo) {
		return this.salesDetailsDao.selectBySalesNo(companyCd, officeCd, termId, salesNo);
	}

	/**
	 * 店舗名を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return 店舗情報（店舗コード・店舗名のみ）
	 */
	public OfficeDto getOfficeInfo(Integer companyCd, Integer officeCd) {
		return this.officeDao.selectSimpleById(companyCd, officeCd);
	}
}
