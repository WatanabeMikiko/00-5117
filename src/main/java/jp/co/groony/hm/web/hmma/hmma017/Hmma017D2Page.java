/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryCommonInterface;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryDto;
import jp.co.groony.hm.dto.SalesChargeTicketsUsedHistoryDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 顧客詳細：チャージチケット履歴
 * @author t.kitagawa
 */
public class Hmma017D2Page extends Hmma017Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面利用権限確認用の画面ID：顧客個人詳細画面が表示できれば本画面も利用可能とする
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01703";

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;

	/**
	 * チケット名
	 */
	@PageScope
	public String ticketName;

	/**
	 * チケットＩＤ
	 */
	@PageScope
	@Length(maximum=100)
	public String ticketsNoRemarks;

	/**
	 * 有効期限
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp limitDate;

	/**
	 * チャージ回数
	 */
	@PageScope
	public Integer chargeCount;

	/**
	 * 購入金額累計
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalPurchasePrice;

	/**
	 * 利用可能金額累計
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalAvailablePrice;

	/**
	 * 現在の利用可能金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer latestAvailablePrice;

	/**
	 * チケット状況区分
	 */
	@PageScope
	public Integer salesCancelTicketsKbn;

	/**
	 * 切替チャージチケット番号
	 */
	@PageScope
	public Integer changeChargeTicketsNo;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 端末ＩＤ
	 */
	@PageScope
	public String termId;

	/**
	 * レシート番号
	 */
	@PageScope
	public Integer salesNo;

	/**
	 * 実日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp salSalesDate;

	/**
	 * 営業日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date openDate;

	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/**
	 * 担当者性別
	 */
	@PageScope
	public String sexType;

	/**
	 * 担当者名
	 */
	@PageScope
	public String staffName;

	/**
	 * 利用額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer usedPrice;

	/**
	 * 購入金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer purchasePrice;

	/**
	 * 利用可能額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer chargedPrice;

	/**
	 * 利用可能額累積
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer availablePrice;


	/**
	 * 会員番号
	 */
	@PageScope
	public String kaiinNo;

/*----------------------------------------------*/
/* チケット履歴									*/
/*----------------------------------------------*/

	/**
	 * 切替済チャージチケット名
	 */
	@PageScope
	public String changeGoodsName;

	/**
	 * 切替区分（切替前：0、切替先：1）
	 */
	@PageScope
	public String changeSalesKbn;

	/**
	 * マイナス会計時にtrue
	 */
	@PageScope
	public boolean minusSalesflg;

	/**
	 * チケット状況区分
	 */
	@PageScope
	public Integer salesTicketsKbn;

	/**
	 * チャージチケット履歴一覧
	 */
	@SubapplicationScope
	public List<SalesChargeTicketHistoryDto> historyItems;

	/**
	 * チャージチケット履歴
	 */
	@SubapplicationScope
	public SalesChargeTicketHistoryDto history;

	/**
	 * チャージチケット履歴一覧のインデックス
	 */
	@SubapplicationScope
	public int historyIndex;

	/**
	 * チャージチケット履歴（全件）
	 */
	@SubapplicationScope
	public List<SalesChargeTicketHistoryDto> allHistories;

	/**
	 * 現在適用されているチャージチケット履歴のソートパターン
	 */
	@SubapplicationScope
	public Comparator<SalesChargeTicketHistoryDto> currentSortPattern;

/*----------------------------------------------*/
/* 購入履歴										*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kyaKaiinNo;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum017D2;

	/**
	 * データ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit017D2;

	/**
	 * ページ番号（前画面）
	 */
	@SubapplicationScope
	public int pageNum017D1;

	/**
	 * データ表示件数（前画面）
	 */
	@SubapplicationScope
	@Required
	public String pageLimit017D1;

/*----------------------------------------------*/
/* 画面遷移用変数								*/
/*----------------------------------------------*/
	@SubapplicationScope
	public Integer selectedSalesChargeTicketsNo;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page017D2;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg017D2;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum017D2;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg017D2;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg017D2;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit017D2Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit017D2Index;

	@SubapplicationScope
	public boolean posUsed;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma017D2Logic hmma017D2Logic;

	/**
	 * 履歴情報を実日で昇順ソートする Comparator
	 */
	private static final Comparator<SalesChargeTicketHistoryDto> ASC_SALES_DATE = new Comparator<SalesChargeTicketHistoryDto>() {
		public int compare(SalesChargeTicketHistoryDto a1, SalesChargeTicketHistoryDto a2) {
			if (a1.getSalSalesDate().equals(a2.getSalSalesDate())) {
				if (a1.getSalesNo().equals(a2.getSalesNo())) return a1.getRegDate().compareTo(a2.getRegDate());// 実日もレシート番号も一致する履歴が複数件存在する場合は、最終手段として登録日付でソートを行う
				else return a1.getSalesNo().compareTo(a2.getSalesNo());
			}
			return a1.getSalSalesDate().compareTo(a2.getSalSalesDate());
		}
	};


	/**
	 * 履歴情報を実日で降順ソートする Comparator
	 */
	private static final Comparator<SalesChargeTicketHistoryDto> DESC_SALES_DATE = new Comparator<SalesChargeTicketHistoryDto>() {
		public int compare(SalesChargeTicketHistoryDto a1, SalesChargeTicketHistoryDto a2) {
			if (a1.getSalSalesDate().equals(a2.getSalSalesDate())) {
				if (a1.getSalesNo().equals(a2.getSalesNo())) return -1 * a1.getRegDate().compareTo(a2.getRegDate());// 実日もレシート番号も一致する履歴が複数件存在する場合は、最終手段として登録日付でソートを行う
				else return -1 * a1.getSalesNo().compareTo(a2.getSalesNo());
			}
			return -1 * a1.getSalSalesDate().compareTo(a2.getSalSalesDate());
		}
	};


	/**
	 * 履歴情報を営業日で昇順ソートする Comparator
	 */
	private static final Comparator<SalesChargeTicketHistoryDto> ASC_OPEN_DATE = new Comparator<SalesChargeTicketHistoryDto>() {
		public int compare(SalesChargeTicketHistoryDto a1, SalesChargeTicketHistoryDto a2) {
			if (a1.getOpenDate().equals(a2.getOpenDate())) {
				if (a1.getSalesNo().equals(a2.getSalesNo())) return a1.getRegDate().compareTo(a2.getRegDate());// 営業日もレシート番号も一致する履歴が複数件存在する場合は、最終手段として登録日付でソートを行う
				else return a1.getSalesNo().compareTo(a2.getSalesNo());
			}
			return a1.getOpenDate().compareTo(a2.getOpenDate());
		}
	};


	/**
	 * 履歴情報を営業日で降順ソートする Comparator
	 */
	private static final Comparator<SalesChargeTicketHistoryDto> DESC_OPEN_DATE = new Comparator<SalesChargeTicketHistoryDto>() {
		public int compare(SalesChargeTicketHistoryDto a1, SalesChargeTicketHistoryDto a2) {
			if (a1.getOpenDate().equals(a2.getOpenDate())) {
				if (a1.getSalesNo().equals(a2.getSalesNo())) return -1 * a1.getRegDate().compareTo(a2.getRegDate());// 営業日もレシート番号も一致する履歴が複数件存在する場合は、最終手段として登録日付でソートを行う
				else return -1 * a1.getSalesNo().compareTo(a2.getSalesNo());
			}
			return -1 * a1.getOpenDate().compareTo(a2.getOpenDate());
		}
	};


	/** 実日でのソート順切替時の関連付けMap */
	private static final Map<Comparator<SalesChargeTicketHistoryDto>, Comparator<SalesChargeTicketHistoryDto>> SORT_SALES_DATE_MAP = new HashMap<Comparator<SalesChargeTicketHistoryDto>, Comparator<SalesChargeTicketHistoryDto>>();

	/** 営業日でのソート順切替時の関連付けMap */
	private static final Map<Comparator<SalesChargeTicketHistoryDto>, Comparator<SalesChargeTicketHistoryDto>> SORT_OPEN_DATE_MAP = new HashMap<Comparator<SalesChargeTicketHistoryDto>, Comparator<SalesChargeTicketHistoryDto>>();


	static {
		SORT_SALES_DATE_MAP.put(ASC_SALES_DATE , DESC_SALES_DATE); // 現：実日での昇順ソート   -> 次：実日での降順ソート
		SORT_SALES_DATE_MAP.put(DESC_SALES_DATE, ASC_SALES_DATE);  // 現：実日での降順ソート   -> 次：実日での昇順ソート
		SORT_SALES_DATE_MAP.put(ASC_OPEN_DATE  , DESC_SALES_DATE); // 現：営業日での昇順ソート -> 次：実日での降順ソート
		SORT_SALES_DATE_MAP.put(DESC_OPEN_DATE , DESC_SALES_DATE); // 現：営業日での降順ソート -> 次：実日での降順ソート

		SORT_OPEN_DATE_MAP.put(ASC_OPEN_DATE  , DESC_OPEN_DATE); // 現：営業日での昇順ソート -> 次：営業日での降順ソート
		SORT_OPEN_DATE_MAP.put(DESC_OPEN_DATE , ASC_OPEN_DATE);  // 現：営業日での降順ソート -> 次：営業日での昇順ソート
		SORT_OPEN_DATE_MAP.put(ASC_SALES_DATE , DESC_OPEN_DATE); // 現：実日での昇順ソート   -> 次：営業日での降順ソート
		SORT_OPEN_DATE_MAP.put(DESC_SALES_DATE, DESC_OPEN_DATE); // 現：実日での降順ソート   -> 次：営業日での降順ソート
	}

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {return Hmma017D2Page.class;}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017 + ",kyaName,kokyakuCd,kyaKaiinNo,pageNum017D1,pageLimit017D1,checkbox1,checkbox2")
	public Class<?> doBack() {return Hmma017D1Page.class;}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01700() {return Hmma01700Page.class;}

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if (!this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) throw new Exception(this.labelHelper.getLabelValue("E0000002"));

		//画面入力パラメータチェック
		if (this.kokyakuCd == null) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//１ページのデータ件数リストの設定
		this.pageLimit017D2Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// チャージチケットの情報を取得
		this.selectDate(false, DESC_SALES_DATE);

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 顧客グループ項目
	 * @return
	 */
	public Class<?> doHmma01792() {return Hmma01793Page.class;}

	/**
	 * 検索処理：検索しなおしの場合は実日の降順でソートする
	 */
	public Class<?> doSelectDate() throws ParseException {
		// データ検索
		this.selectDate(true, DESC_SALES_DATE);

		return null;
	}

	/**
	 * 店舗コードと店舗情報を関連付けるマップ
	 * 履歴情報に設定する店舗名を取得するにあたり、ＤＢアクセス頻度軽減のための一時キャッシュとして使用する
	 * （履歴の件数が増大しても、１顧客がチャージチケットを利用する店舗そのものがそれほど増加しないと思われるため：最大でも自宅付近の店舗＋職場付近の店舗＋１～２箇所程度しかないと思われる）
	 */
	private final Map<Integer, OfficeDto> officeMap = new HashMap<Integer, OfficeDto>();

	/**
	 * 店舗コードと店舗グループ情報を関連付けるマップ
	 * 会計詳細画面に遷移するために必要となる店舗グループ情報を取得するに当たり、ＤＢアクセス頻度軽減のための一時キャッシュとして使用する
	 * （履歴の件数が増大しても、１顧客がチャージチケットを利用する店舗そのものがそれほど増加しないと思われるため：最大でも自宅付近の店舗＋職場付近の店舗＋１～２箇所程度しかないと思われる）
	 */
	private final Map<Integer, TenpoGroupDto> tenpoGroupMap = new HashMap<Integer, TenpoGroupDto>();

	/**
	 * 販促ユーザーＩＤと販促ユーザー情報を関連付けるマップ
	 * 履歴情報に設定する担当者名を取得するにあたり、ＤＢアクセス頻度軽減のための一時キャッシュとして使用する
	 * （店舗情報よりは多彩なデータとなるが、それでも履歴の件数に比較して販促ユーザーの増加は相当穏やかになると思われるため）
	 */
	private final Map<String, HansokuUserDto> userMap = new HashMap<String, HansokuUserDto>();

	/**
	 * 画面に表示する情報を検索する
	 * @return
	 */
	private Class<?> selectDate(boolean initPageFlg, Comparator<SalesChargeTicketHistoryDto> sortPattern) throws ParseException {
		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// チャージチケットの基本情報を取得する
		SalesChargeTicketsDto ticket = this.hmma017D2Logic.getChargeTicket(getHansokuUserDto().getCompanyCd(), this.kyaKaiinNo, this.selectedSalesChargeTicketsNo);
		this.setTicketInfo(ticket);

		// チケット履歴の取得元が複数存在するため、履歴情報のソートには TreeSet を使用する
		TreeSet<SalesChargeTicketHistoryDto> histories = new TreeSet<SalesChargeTicketHistoryDto>();

		// 画面表示用の情報を取得する前準備として、一時保存用キャッシュをクリア
		this.officeMap.clear();
		this.tenpoGroupMap.clear();
		this.userMap.clear();

		// チャージチケットの購入・チャージ履歴を取得
		List<SalesChargeTicketsHistoryDto> chargeHistories = this.hmma017D2Logic.getChargeTicketHistories(ticket.getCompanyCd(), ticket.getOfficeCd(), ticket.getTermId(), ticket.getKaiinNo(), ticket.getSalesChargeTicketsNo(), 0, 0);
		histories.addAll(createHistories(chargeHistories));

		// チャージチケットの利用履歴を取得
		List<SalesChargeTicketsUsedHistoryDto> useHistories = this.hmma017D2Logic.getChargeTicketUsedHistories(ticket.getCompanyCd(), ticket.getOfficeCd(), ticket.getTermId(), ticket.getKaiinNo(), ticket.getSalesChargeTicketsNo(), 0, 0);
		histories.addAll(createUsedHistories(useHistories));

		// 画面表示用の情報を取得後の後始末として、一時保存用キャッシュをクリア
		this.officeMap.clear();
		this.tenpoGroupMap.clear();
		this.userMap.clear();

		// 利用可能金額累積を算出する
		// SalesChargeTicketHistoryDto#compareTo() により TreeSet 内では登録日付の降順でソートされているため、逆順でループを回す
		int currentAvailablePrice = 0;
		for (SalesChargeTicketHistoryDto history : histories.descendingSet()) {
			// 利用可能額増額分を加算する
			if (history.getChargedPrice() != null) currentAvailablePrice += history.getChargedPrice();
			// 利用金額分を減算する
			if (history.getUsedPrice()    != null) currentAvailablePrice -= history.getUsedPrice();

			// 履歴情報に利用可能額累積を設定
			history.setAvailablePrice(currentAvailablePrice);
		}

		// 履歴情報全件を退避
		this.allHistories = new ArrayList<SalesChargeTicketHistoryDto>(histories);
		// 画面に表示すべきソート順に従い、履歴情報を並び替える
		this.changeSortPattern(initPageFlg, sortPattern);

		return null;
	}

	/**
	 * 画面表示用のチャージチケット基本情報を設定する
	 * @param dto 販売済みチャージチケットのレコード情報
	 */
	private void setTicketInfo(SalesChargeTicketsDto dto) {
		// チャージチケット名
		this.ticketName = dto.getGoodsName();
		// チャージチケットＩＤ
		this.ticketsNoRemarks = dto.getTicketsNoRemarks();
		// 有効期限
		this.limitDate = dto.getLimitDate();
		// チャージ回数
		this.chargeCount = this.hmma017D2Logic.getChargeCount(dto.getCompanyCd(), dto.getKaiinNo(), dto.getSalesChargeTicketsNo());
		// 購入金額累計
		this.totalPurchasePrice = dto.getTotalPurchasePrice();
		// 利用可能金額累計
		this.totalAvailablePrice = dto.getTotalAvailablePrice();
		// 現在の利用可能金額
		this.latestAvailablePrice = dto.getTotalAvailablePrice() - dto.getTotalUsedPrice();

		// 切替チャージチケット名（切替区分0：切替後名称、切替区分1：切替前名称）
		this.changeGoodsName = dto.getChangeGoodsName();
		// チケット状況区分（購入：null,解約：1,返品：2,切替：3）
		this.salesCancelTicketsKbn = dto.getSalesCancelTicketsKbn();
		// 切替区分（切替前：0、切替先：1）
		this.changeSalesKbn = dto.getChangeSalesKbn();
		// 切替チャージチケット番号
		this.changeChargeTicketsNo = dto.getChangeChargeTicketsNo();

		return;
	}

	/**
	 * 画面に表示する履歴一覧のソート順を変更する
	 * @param initPageFlg true の場合、１ページ目を表示する
	 * @param nextSortPattern 履歴一覧のソートパターン
	 */
	private void changeSortPattern(boolean initPageFlg, Comparator<SalesChargeTicketHistoryDto> nextSortPattern) {
		// 履歴の件数を取得
		this.allDataCnt = this.allHistories.size();

		// ページ遷移情報を設定  ※この処理は allDataCnt にデータ件数を設定後に実施しないと dispCntFrom dispCntTo が正しく設定されないので注意
		this.setPageMoveInfo(initPageFlg);

		if (this.allHistories.size() > 0) {
			// 過去データにおいて履歴情報が１件も存在しないケースがあるため、履歴情報が１件以上存在する場合のみソート順変更を行う

			// ソート順を変更した履歴のリストを作成する
			// 一旦 TreeSet に履歴情報全件を設定することで履歴情報の並び替えを行い、要素に対して index によるアクセスを行うため List 化する
			TreeSet<SalesChargeTicketHistoryDto> histories = new TreeSet<SalesChargeTicketHistoryDto>(nextSortPattern);
			histories.addAll(this.allHistories);
			List<SalesChargeTicketHistoryDto> historyList = new ArrayList<SalesChargeTicketHistoryDto>(histories);

			// 画面表示用にピックアップする履歴一覧を新規作成する
			List<SalesChargeTicketHistoryDto> newHistoryItems = new ArrayList<SalesChargeTicketHistoryDto>();

			// チャージチケットの全履歴情報から、画面表示を行う履歴情報のみピックアップする
			for (int i = this.dispCntFrom - 1; i < this.dispCntTo; ++i) newHistoryItems.add(historyList.get(i));

			// 現在適用中のソートパターンと画面表示用の履歴情報一覧を設定する
			this.currentSortPattern = nextSortPattern;
			this.historyItems = newHistoryItems;
		}

		return;
	}

	/**
	 * 画面表示用の履歴情報を作成する
	 * @param historyDto チャージチケットの履歴情報DTO
	 * @return 画面表示用の履歴情報
	 */
	private SalesChargeTicketHistoryDto createTicketHistory(SalesChargeTicketsHistoryCommonInterface history) throws ParseException {
		// 売上情報を取得する
		SalesDto sales = this.hmma017D2Logic.getSalesInfo(history.getCompanyCd(), history.getOfficeCd(), history.getTermId(), history.getSalesNo());

		SalesChargeTicketHistoryDto newHistory = null;
		String haUserId = null;
		if (sales != null) {
			// 売上が存在する場合

			// 画面表示用の履歴情報を初期化する（レシート番号を設定）
			newHistory = new SalesChargeTicketHistoryDto(history.getCompanyCd(), history.getOfficeCd(), history.getTermId(), history.getSalesNo(), history.getRegDate());

			// 実日・営業日を設定する
			newHistory.setSalSalesDate(sales.getSalSalesDate());
			newHistory.setOpenDate(sales.getSalOpenDate());

			// 担当者コードとして売上情報の担当者コードを取得する
			haUserId = sales.getSalHaUserId();

			// チケット状況区分を設定する
			newHistory.setSalesTicketsKbn(sales.getSalesTicketsKbn());

			// マイナス会計フラグを設定する
			newHistory.setMinusSalesFlg(sales.getMinusSalesFlg());

		} else {
			// 売上が存在しない場合 <購入済み or インポート>

			// 画面表示用の履歴情報を初期化する（レシート番号には０を設定）
			// 購入済み・インポートの履歴情報に設定されているレシート番号は売上が登録されていないため無意味な情報となるので、レシート番号アンカー表示の判断基準とするべく０として扱う
			// （購入済み・インポートの処理では、ＰＫ違反を回避するためだけにレシート番号の採番を行っている）
			newHistory = new SalesChargeTicketHistoryDto(history.getCompanyCd(), history.getOfficeCd(), history.getTermId(), 0, history.getRegDate());

			// 実日・営業日を設定する
			newHistory.setSalSalesDate(history.getRegDate());
			newHistory.setOpenDate(GrDate.timestampToDate(history.getRegDate()));

			// 担当者コードとして履歴情報の登録ユーザを取得する
			haUserId = history.getRegUser();

			// チケット状況区分を設定する
			newHistory.setSalesTicketsKbn("bSysUser".equals(history.getRegUser()) ? 5 : 4);

			// マイナス会計フラグを設定する
			newHistory.setMinusSalesFlg(false);
		}

		// 店舗コードから店舗名を取得し、履歴情報に設定する
		OfficeDto officeInfo = this.getOfficeInfo(history.getCompanyCd(), history.getOfficeCd());
		String officeName = null;
		if (officeInfo != null) {
			officeName = officeInfo.getOfName();
			newHistory.setOfficeName(officeName);

			// 店舗コードから店舗グループを取得し、履歴情報に設定する
			// 会計詳細画面への画面遷移時に引継ぎ情報として使用する
			TenpoGroupDto tenpoGroupInfo = this.getTenpoGroupInfo(history.getCompanyCd(), history.getOfficeCd());
			if (tenpoGroupInfo != null) {
				newHistory.setTenpoGroupKbn(tenpoGroupInfo.getTenpoGroupKbn());
				newHistory.setTenpoGroupNo(tenpoGroupInfo.getTenpoGroupNo());
			}
		}

		// 担当者コードから担当者名と担当者性別を取得し、履歴情報に設定する
		HansokuUserDto userInfo = this.getHansokuUserInfo(newHistory.getCompanyCd(), haUserId);
		if (userInfo != null) {
			newHistory.setStaffName(userInfo.getHaUserName());
			newHistory.setSexType(userInfo.getHaUserSex());
		}

		return newHistory;
	}

	/**
	 * 販売済みチャージチケット履歴から画面表示用のチャージチケット履歴情報を作成する
	 * @param histories 販売済みチャージチケット履歴の配列
	 * @return 画面表示用のチャージチケット履歴情報の一覧
	 * @throws ParseException
	 */
	private List<SalesChargeTicketHistoryDto> createHistories(List<SalesChargeTicketsHistoryDto> histories) throws ParseException {
		List<SalesChargeTicketHistoryDto> result = new ArrayList<SalesChargeTicketHistoryDto>();
		if (histories == null || histories.size() == 0) return result;

		for (SalesChargeTicketsHistoryDto history : histories) {
			// 画面表示用の履歴情報を作成する
			SalesChargeTicketHistoryDto newHistory = createTicketHistory(history);

			// 購入金額を設定する
			newHistory.setPurchasePrice(history.getPurchasePrice());
			// 利用可能金額を設定する
			newHistory.setChargedPrice(history.getAvailablePrice());

			result.add(newHistory);
		}

		// 初回購入フラグを設定する
		// 前画面にて最新の履歴を取得するため、検索時のソート順は登録日付の降順としている
		// 本画面の履歴検索でも同じメソッドを使用しているため、初回購入のデータはリストの最終要素となる
		// ただし、ここで初回購入フラグを true に設定しても、チケット状況区分が 3(=切替), 4(=購入済み), 5(=インポート) の場合、或いはマイナス会計フラグが true の場合は「購入」とは表示されない
		result.get(result.size() - 1).setFirstSalesFlg(true);

		return result;
	}

	/**
	 * 販売済みチャージチケット利用履歴から画面表示用のチャージチケット履歴情報を作成する
	 * @param histories 販売済みチャージチケット利用履歴の配列
	 * @return 画面表示用のチャージチケット履歴情報の一覧
	 * @throws ParseException
	 */
	private List<SalesChargeTicketHistoryDto> createUsedHistories(List<SalesChargeTicketsUsedHistoryDto> histories) throws ParseException {
		List<SalesChargeTicketHistoryDto> result = new ArrayList<SalesChargeTicketHistoryDto>();
		if (histories == null || histories.size() == 0) return result;

		for (SalesChargeTicketsUsedHistoryDto history : histories) {
			// 画面表示用の履歴情報を作成する
			SalesChargeTicketHistoryDto newHistory = createTicketHistory(history);

			// チケット解約の場合、チケット利用による商品購入ではなくチケット利用額の強制減額として扱う
			if (newHistory.getSalesTicketsKbn() != null && newHistory.getSalesTicketsKbn() == 1) newHistory.setChargedPrice(-1 * history.getUsedPrice());
			// チケット切替の場合、チケット利用による商品購入ではなくチケット利用額の強制減額として扱う
			else if (newHistory.getSalesTicketsKbn() != null && newHistory.getSalesTicketsKbn() == 3) newHistory.setChargedPrice(-1 * history.getUsedPrice());
			// 上記以外の場合、利用額を設定する
			else newHistory.setUsedPrice(history.getUsedPrice());

			result.add(newHistory);
		}

		return result;
	}

	/**
	 * 店舗情報を取得する
	 * ＤＢアクセス頻度軽減のため、一時キャッシュを使用
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return 店舗情報
	 */
	private OfficeDto getOfficeInfo(Integer companyCd, Integer officeCd) {
		// チャージチケットの使用店舗情報を取得
		// キャッシュ済みの店舗情報はキャッシュから取得
		OfficeDto officeInfo = null;
		if (this.officeMap.containsKey(officeCd)) officeInfo = this.officeMap.get(officeCd);
		else {
			officeInfo = this.hmma017D2Logic.getOfficeInfo(companyCd, officeCd);
			this.officeMap.put(officeCd, officeInfo);
		}
		return officeInfo;
	}

	/**
	 * 店舗グループ情報を取得する
	 * ＤＢアクセス頻度軽減のため、一時キャッシュを使用
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return 店舗グループ情報
	 */
	private TenpoGroupDto getTenpoGroupInfo(Integer companyCd, Integer officeCd) {
		// 会計詳細画面への遷移に必要な店舗グループ情報を取得
		// キャッシュ済みの店舗グループ情報はキャッシュから取得
		TenpoGroupDto tenpoGroupInfo = null;
		if (this.tenpoGroupMap.containsKey(officeCd)) tenpoGroupInfo = this.tenpoGroupMap.get(officeCd);
		else {
			tenpoGroupInfo = this.hmma017D2Logic.getTenpoGroupInfo(companyCd, officeCd);
			this.tenpoGroupMap.put(officeCd, tenpoGroupInfo);
		}
		return tenpoGroupInfo;
	}

	/**
	 * 販促ユーザー情報を取得する
	 * ＤＢアクセス頻度軽減のため、一時キャッシュを使用
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザーＩＤ
	 * @return 販促ユーザー情報
	 */
	private HansokuUserDto getHansokuUserInfo(Integer companyCd, String haUserId) {
		HansokuUserDto haUserInfo = null;
		if (this.userMap.containsKey(haUserId)) haUserInfo = this.userMap.get(haUserId);
		else {
			haUserInfo = this.hmma017D2Logic.getHansokuUser(companyCd, haUserId);
			this.userMap.put(haUserId, haUserInfo);
		}
		return haUserInfo;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {
		this.page        = this.page017D2        == null ? 0     : this.page017D2;
		this.clkPrevFlg  = this.clkPrevFlg017D2  == null ? false : this.clkPrevFlg017D2;
		this.clkNextFlg  = this.clkNextFlg017D2  == null ? false : this.clkNextFlg017D2;
		this.clkLastFlg  = this.clkLastFlg017D2  == null ? false : this.clkLastFlg017D2;
		this.lastPageNum = this.lastPageNum017D2 == null ? 0     : this.lastPageNum017D2;

		this.page017D2        = null;
		this.clkPrevFlg017D2  = null;
		this.clkNextFlg017D2  = null;
		this.clkLastFlg017D2  = null;
		this.lastPageNum017D2 = null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {return HmConst.HMMA_LAYOUT_HTML;}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(購入履歴)
	 * @return cssのクラス名
	 */
	public String getChargeTicketsRirekirowStyleClass() {return (this.historyIndex % 2 == 1) ? HmConst.CLASS_TABLE_ALT : null;}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {this.pageNum017D2 = pageNum;}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {return this.pageNum017D2;}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {return this.pageLimit017D2;}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {this.pageLimit017D2 = pageLimit;}

	/**
	 * １ページのデータ表示件数（初期値）取得
	 */
	protected int getIniPageLimit() {return 100;}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getPageNumLinksTopOnclick() {
		if (this.pageItems == null || this.pageItems.size() == 0) return "movePage017('017D2','doMoveSelfPage',0,false,false,false,0)";

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage017('017D2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getPageNumLinksBottomOnclick() {
		if (this.pageItems == null || this.pageItems.size() == 0) return "movePage017('017D2','doMoveSelfPage',0,false,false,false,0)";

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage017('017D2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getLastPageLinksTopOnclick() {return "movePage017('017D2','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getLastPageLinksBottomOnclick() {return "movePage017('017D2','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {return "linkSubmit('includeChildBody:hmma017D2Form:pageLimit017D2Items:" + this.pageLimit017D2Index + ":doSelectPageLimit');";}

	/**
	 * 表示件数選択時処理
	 */
	public Class<?> doSelectPageLimit() throws IOException, ParseException {
		FormListDto formListDto = this.pageLimit017D2Items.get(this.pageLimit017D2Index);

		this.pageLimit017D2 = formListDto.getValue();

		// ソートパターン変更により画面に表示する履歴一覧の再作成を行う（ただし、ＤＢアクセスは行わない）
		this.changeSortPattern(true, this.currentSortPattern);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		FormListDto formListDto = this.pageLimit017D2Items.get(this.pageLimit017D2Index);

		if (this.pageLimit017D2 == null) {
			return "";
		}

		if (Integer.parseInt( this.pageLimit017D2 ) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 実日ソートボタン押下時の処理
	 * 検索済みの履歴情報をソートしなおして画面表示する
	 * 表示ページは１ページ目となる
	 * @return
	 */
	public Class<?> doSalesDateSort() {
		changeSortPattern(true, SORT_SALES_DATE_MAP.get(this.currentSortPattern));
		return null;
	}

	/**
	 * 実日昇順ソートマークの表示有無
	 * @return
	 */
	public String getSalesDateSortAscStyle()  {return ASC_SALES_DATE.equals(this.currentSortPattern)  ? "display:inline;" : "display:none;";}

	/**
	 * 実日降順ソートマークの表示有無
	 * @return
	 */
	public String getSalesDateSortDescStyle() {return DESC_SALES_DATE.equals(this.currentSortPattern) ? "display:inline;" : "display:none;";}

	/**
	 * 営業日ソートボタン押下時の処理
	 * 検索済みの履歴情報をソートしなおして画面表示する
	 * 表示ページは１ページ目となる
	 * @return
	 */
	public Class<?> doOpenDateSort() {
		changeSortPattern(true, SORT_OPEN_DATE_MAP.get(this.currentSortPattern));
		return null;
	}

	/**
	 * 営業日昇順ソートマークの表示有無
	 * @return
	 */
	public String getOpenDateSortAscStyle()  {return ASC_OPEN_DATE.equals(this.currentSortPattern)  ? "display:inline;" : "display:none;";}

	/**
	 * 営業日降順ソートマークの表示有無
	 * @return
	 */
	public String getOpenDateSortDescStyle() {return DESC_OPEN_DATE.equals(this.currentSortPattern) ? "display:inline;" : "display:none;";}

	/**
	 * 顧客名の有無
	 *
	 * @return
	 */
	public boolean isExistsKyaName() {return !GrStr.isBlank(kyaName);}

	/**
	 * 有効期限の有無
	 * @return
	 */
	public boolean isExistsLimitDate() {return (this.limitDate != null);}

	/**
	 * チケットIDの有無
	 * @return
	 */
	public boolean isExistsTicketsNoRemarks() {return !GrStr.isBlank(this.ticketsNoRemarks);}

	/**
	 * 購入店の有無
	 * @return
	 */
	public boolean isExistsOfficeName() {return !GrStr.isBlank(getCurrentHistory().getOfficeName());}

	/**
	 * 担当者の有無
	 * @return
	 */
	public boolean isExistsStaffName() {return !GrStr.isBlank(getCurrentHistory().getStaffName());}

	/**
	 * 担当者性別：男性
	 * @return
	 */
	public boolean isMale() {return "1".equals(getCurrentHistory().getSexType());}

	/**
	 * 担当者性別：女性
	 * @return
	 */
	public boolean isFemale() {return "2".equals(getCurrentHistory().getSexType());}

	/**
	 * 購入の有無
	 * @return マイナス会計でなく、チケット状況区分が０(=購入)かつ利用可能額が設定されており初回購入の場合は true
	 */
	public boolean isSales() {return (!isMinusSales() && getCurrentHistory().getSalesTicketsKbn() == 0 && isExistsChargedPrice() && getCurrentHistory().isFirstSalesFlg());}

	/**
	 * 追加チャージの有無
	 * @return マイナス会計でなく、チケット状況区分が０(=購入)かつ利用可能額が設定されており初回購入以外の場合は true
	 */
	public boolean isCharge() {return (!isMinusSales() && getCurrentHistory().getSalesTicketsKbn() == 0 && isExistsChargedPrice() && !getCurrentHistory().isFirstSalesFlg());}

	/**
	 * 解約の有無
	 * @return
	 */
	public boolean isCancel() {return (getCurrentHistory().getSalesTicketsKbn() == 1);}

	/**
	 * チャージ返金の有無
	 * @return チケット状況区分が２(=返品)かつ利用額が設定されている場合は true
	 */
	public boolean isReturnService() {return (getCurrentHistory().getSalesTicketsKbn() == 2 && isExistsUsedPrice());}

	/**
	 * 返品の有無
	 * @return チケット状況区分が２(=返品)かつ利用可能金額が設定されている場合は true
	 */
	public boolean isReturnTicket() {return (getCurrentHistory().getSalesTicketsKbn() == 2 && isExistsChargedPrice());}

	/**
	 * チャージ利用の有無
	 * @return マイナス会計でなく、チケット状況区分が０(=購入)かつ利用額が設定されている場合は true
	 */
	public boolean isUse() {return (!isMinusSales() && getCurrentHistory().getSalesTicketsKbn() == 0 && isExistsUsedPrice());}

	/**
	 * マイナス会計の有無
	 * @return
	 */
	public boolean isMinusSales() {return getCurrentHistory().isMinusSalesFlg();}

	/**
	 * 切替の有無
	 * @return
	 */
	public boolean isChange() {return (getCurrentHistory().getSalesTicketsKbn() == 3);}

	/**
	 * 切替後チケット名の表示(チケット名用)
	 * @return
	 */
	public boolean isChangeTicketAfterName() {return (new Integer(3).equals(this.salesCancelTicketsKbn) && "1".equals(this.changeSalesKbn) && !GrStr.isBlank(this.changeGoodsName));}

	/**
	 * 切替前チケット名の表示(チケット名用)
	 * @return
	 */
	public boolean isChangeTicketBeforeName() {return (new Integer(3).equals(this.salesCancelTicketsKbn) && "0".equals(this.changeSalesKbn) && !GrStr.isBlank(this.changeGoodsName));}

	/**
	 * 切替チャージチケット番号の有無
	 * @return
	 */
	public boolean isExistsChangeTicketNo() {return (this.changeChargeTicketsNo != null);}

	/**
	 * 販売済みの有無
	 * @return
	 */
	public boolean isSold() {return (getCurrentHistory().getSalesTicketsKbn() == 4);}

	/**
	 * インポートの有無
	 * @return
	 */
	public boolean isImport() {return (getCurrentHistory().getSalesTicketsKbn() == 5);}

	/**
	 * レシート番号の有無
	 * @return
	 */
	public boolean isExistsSalesNo() {return (getCurrentHistory().getSalesNo() != null && getCurrentHistory().getSalesNo() != 0);}

	/**
	 * レシート番号リンククリック時の実行スクリプトを取得
	 * @return
	 */
	public String getSalesNoLinkHref() {
		StringBuilder url = new StringBuilder();
		url.append("../hmma021/hmma021C9.html?newwindow=true");
		url.append("&selectTenpoGroupKbn=" + getCurrentHistory().getTenpoGroupKbn());                   // 店舗グループ区分
		url.append("&schTenpoGroup=" + getCurrentHistory().getTenpoGroupNo());                          // 店舗グループ番号
		url.append("&targetSalesNo=" + getCurrentHistory().getSalesNo());                               // レシート番号
		url.append("&analyzeSta=" + GrDate.dateToStr(getCurrentHistory().getOpenDate(), "yyyy/MM/dd")); // 出力期間開始
		url.append("&analyzeEnd=" + GrDate.dateToStr(getCurrentHistory().getOpenDate(), "yyyy/MM/dd")); // 出力期間終了
		url.append("&showAccountReceivable=" + HmConst.DSP_KBN_ON);                                     // 売掛入金表示切替フラグ

		return url.toString();
	}

	/**
	 * チケット切替相手（切替前⇔切替後）の情報に画面表示を切り替える
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017 + ",selectedSalesChargeTicketsNo,kyaName,kokyakuCd,kyaKaiinNo,pageNum017D1,pageLimit017D1,checkbox1,checkbox2")
	public Class<?> doChangeTicket() {
		this.selectedSalesChargeTicketsNo = this.changeChargeTicketsNo;
		return Hmma017D2Page.class;
	}

	/**
	 * 利用額の有無
	 * @return
	 */
	public boolean isExistsUsedPrice() {return (getCurrentHistory().getUsedPrice() != null);}

	/**
	 * 購入金額の有無
	 * @return
	 */
	public boolean isExistsPurchasePrice() {return (getCurrentHistory().getPurchasePrice() != null);}

	/**
	 * 利用可能金額の有無
	 * @return
	 */
	public boolean isExistsChargedPrice() {return (getCurrentHistory().getChargedPrice() != null);}

	/**
	 * 現在表示を行うチャージチケットの履歴情報を取得する
	 * @return チャージチケットの履歴情報
	 */
	private SalesChargeTicketHistoryDto getCurrentHistory() {return this.historyItems.get(this.historyIndex);}
}
