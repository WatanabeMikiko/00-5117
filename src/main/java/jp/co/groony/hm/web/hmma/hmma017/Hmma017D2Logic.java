/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dao.SalesChargeTicketsHistoryDao;
import jp.co.groony.hm.dao.SalesChargeTicketsUsedHistoryDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryDto;
import jp.co.groony.hm.dto.SalesChargeTicketsUsedHistoryDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.TenpoGroupDto;


/**
 * チャージチケット履歴画面用ロジッククラス
 * @author t.kitagawa
 */
public class Hmma017D2Logic extends Hmma017Logic {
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
	 * 店舗グループ DAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 店舗グループマッピング DAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 指定されたチャージチケットの履歴件数を取得する
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済みチャージチケット番号
	 * @return チャージチケット履歴の件数
	 */
	public int getHistoryCount(Integer companyCd, String kaiinNo, Integer salesChargeTicketsNo) {
		int result = 0;
		result += this.salesChargeTicketsHistoryDao.countHistory(companyCd, kaiinNo, salesChargeTicketsNo, true);
		result += this.salesChargeTicketsUsedHistoryDao.countUsedHistory(companyCd, kaiinNo, salesChargeTicketsNo);
		return result;
	}

	/**
	 * 販売済みチャージチケットの基本情報を取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済チャージチケット番号
	 * @return 販売済みチャージチケットの基本情報
	 */
	public SalesChargeTicketsDto getChargeTicket(Integer companyCd, String kaiinNo, Integer salesChargeTicketNo) {
		return this.salesChargeTicketsDao.selectTicket(companyCd, kaiinNo, salesChargeTicketNo);
	}

	/**
	 * 販売済みチャージチケットの購入・チャージ履歴を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param termId 端末ＩＤ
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
	 * @param officeCd 店舗コード
	 * @param termId 端末ＩＤ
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
	 * 店舗名を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return 店舗情報（店舗コード・店舗名のみ）
	 */
	public OfficeDto getOfficeInfo(Integer companyCd, Integer officeCd) {
		return this.officeDao.selectSimpleById(companyCd, officeCd);
	}

	/**
	 * 店舗グループDTOのソート条件
	 */
	private static final Comparator<TenpoGroupDto> SORT_TENPO_GROUP_INFO = new Comparator<TenpoGroupDto>() {
		public int compare(TenpoGroupDto o1, TenpoGroupDto o2) {
			if (o1.getTenpoGroupKbn() == null && o2.getTenpoGroupKbn() != null) return -1;
			if (o1.getTenpoGroupKbn() != null && o2.getTenpoGroupKbn() == null) return 1;
			if (o1.getTenpoGroupKbn() == null && o2.getTenpoGroupKbn() == null) return o1.getTenpoGroupNo().compareTo(o2.getTenpoGroupNo()); // 店舗グループNoでのソートは昇順
			if (o1.getTenpoGroupKbn().equals(o2.getTenpoGroupKbn())) return o1.getTenpoGroupNo().compareTo(o2.getTenpoGroupNo()); // 店舗グループNoでのソートは昇順
			return -1 * o1.getTenpoGroupKbn().compareTo(o2.getTenpoGroupKbn()); // 店舗グループ区分でのソートは降順
		}
	};

	/**
	 * 引数に指定された会社コード・店舗コードが所属する店舗グループ情報を取得する
	 * 取得する店舗グループ情報は、店舗グループ区分＝１（単独）を優先し、
	 * 店舗グループ区分＝１の店舗グループ情報が見つからない場合のみ店舗グループ区分＝０（全店）の店舗グループ情報を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return 店舗グループ情報
	 */
	public TenpoGroupDto getTenpoGroupInfo(Integer companyCd, Integer officeCd) {
		// 店舗グループマッピングテーブルから店舗グループNoの一覧を取得する
		List<Integer> tenpoGroupNoList = this.tenpoGroupMappingDao.selectTenpoGroupNoByOfficeCd(companyCd, officeCd);
		if (tenpoGroupNoList == null || tenpoGroupNoList.size() == 0) return null;

		// 店舗グループマッピングテーブルから取得した店舗グループNoの一覧を基に、店舗グループテーブルから店舗グループ情報を取得する
		TreeSet<TenpoGroupDto> tenpoGroupSet = new TreeSet<TenpoGroupDto>(SORT_TENPO_GROUP_INFO);
		for (Integer tenpoGroupNo : tenpoGroupNoList) {
			TenpoGroupDto tenpoGroup = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);
			if (tenpoGroup != null) tenpoGroupSet.add(tenpoGroup);
		}

		// ソートルールに従い、優先順位の一番高い店舗グループ情報を返却する
		return (tenpoGroupSet.size() > 0) ? tenpoGroupSet.first() : null;
	}
}
