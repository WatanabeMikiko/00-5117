/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryCommonInterface;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryDto;
import jp.co.groony.hm.dto.SalesChargeTicketsUsedHistoryDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 顧客詳細：チャージチケット一覧
 * @author t.kitagawa
 */
public class Hmma017D1Page extends Hmma017Page {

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
	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;
/*----------------------------------------------*/
/* チケット一覧									*/
/*----------------------------------------------*/
	/**
	 * 利用日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp latestSalesDate;

	/**
	 * チケット名
	 */
	@SubapplicationScope
	public String ticketName;

	/**
	 * 有効期限
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp limitDate;

	/**
	 * 利用可能金額
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,###")
	public Integer servicesRemainder;

	/**
	 * マイナス会計時にtrue
	 */
	@SubapplicationScope
	public boolean minusSalesflg;

	/**
	 * チャージチケット一覧
	 */
	@SubapplicationScope
	public List<SalesChargeTicketInfoDto> ticketItems;

	/**
	 * チャージチケット
	 */
	@SubapplicationScope
	public SalesChargeTicketInfoDto ticket;

	/**
	 * チャージチケット一覧のインデックス
	 */
	@SubapplicationScope
	public int ticketIndex;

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
	 * チャージチケット一覧画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma017D1BackPage;

	/**
	 * チャージチケット履歴画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma017D2BackPage;

	/**
	 * 年(基準年)
	 */
	@SubapplicationScope
	public Integer year;

	/**
	 * 月(基準月)
	 */
	@SubapplicationScope
	public Integer month;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum017D1;

	/**
	 * データ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit017D1;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page017D1;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg017D1;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum017D1;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg017D1;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg017D1;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit017D1Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit017D1Index;

	@SubapplicationScope
	public boolean posUsed;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma017D1Logic hmma017D1Logic;

/*----------------------------------------------*/
/* 画面遷移用変数								*/
/*----------------------------------------------*/
	@SubapplicationScope
	public Integer selectedSalesChargeTicketsNo;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {return Hmma017D1Page.class;}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack() {return Hmma01703Page.class;}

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
		this.pageLimit017D1Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// 初期月取得(現月)
		if (this.year  == null) this.year  = Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		if (this.month == null) this.month = Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));

		this.selectDate(false);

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
	 * 表示／非表示処理
	 */
	public Class<?> doSelectDate() throws ParseException {
		// データ検索
		this.selectDate(true);

		return null;
	}

	/**
	 * 直近の履歴情報を取得するためのソートパターン
	 */
	private static final Comparator<SalesChargeTicketsHistoryCommonInterface> SORT_PATTERN = new Comparator<SalesChargeTicketsHistoryCommonInterface>(){
		public int compare(SalesChargeTicketsHistoryCommonInterface a, SalesChargeTicketsHistoryCommonInterface b) {
			if (a.getRegDate().equals(b.getRegDate())) return -1 * a.getSalesNo().compareTo(b.getSalesNo());
			return -1 * a.getRegDate().compareTo(b.getRegDate());
		}
	};

	/**
	 * 画面に表示する情報を検索する
	 * @return
	 */
	private Class<?> selectDate(boolean initPageFlg) throws ParseException {
		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 件数を取得
		// checkbox1:残役務0回、返品・解約済みチケットは表示しない
		// checkbox2:有効期限切れのチケットは表示しない
		this.allDataCnt = this.hmma017D1Logic.getChargeTicketsCount(getHansokuUserDto().getCompanyCd(), kyaKaiinNo, this.checkbox1, this.checkbox2);

		// ページ遷移情報を設定  ※この処理は allDataCnt にデータ件数を設定後に実施しないと dispCntFrom dispCntTo が正しく設定されないので注意
		this.setPageMoveInfo(initPageFlg);

		List<SalesChargeTicketInfoDto> ticketInfoList = new ArrayList<SalesChargeTicketInfoDto>();
		if (this.allDataCnt > 0) {
			// チャージチケットの基本情報を取得
			// checkbox1:残役務0回、返品・解約済みチケットは表示しない
			// checkbox2:有効期限切れのチケットは表示しない
			List<SalesChargeTicketsDto> tickets = this.hmma017D1Logic.getChargeTickets(getHansokuUserDto().getCompanyCd(), kyaKaiinNo, this.checkbox1, this.checkbox2, this.dispCntFrom - 1, this.dispCntTo - this.dispCntFrom + 1);

			// 取得したチャージチケット基本情報に紐づく履歴情報を取得する
			for (SalesChargeTicketsDto currentTicket : tickets) {
				// チャージチケットの基本情報を画面表示用に編集
				SalesChargeTicketInfoDto ticketInfo = this.createTicketInfo(currentTicket);

				// 直近のチャージチケット利用履歴を取得する
				TreeSet<SalesChargeTicketsHistoryCommonInterface> histories = new TreeSet<SalesChargeTicketsHistoryCommonInterface>(SORT_PATTERN);
				SalesChargeTicketsHistoryDto history = this.hmma017D1Logic.getLatestHistory(ticketInfo.getCompanyCd(), ticketInfo.getOfficeCd(), ticketInfo.getTermId(), ticketInfo.getKaiinNo(), ticketInfo.getSalesChargeTicketsNo());
				SalesChargeTicketsUsedHistoryDto usedHistory = this.hmma017D1Logic.getLatestUsedHistory(ticketInfo.getCompanyCd(), ticketInfo.getOfficeCd(), ticketInfo.getTermId(), ticketInfo.getKaiinNo(), ticketInfo.getSalesChargeTicketsNo());
				if (history     != null) histories.add(history);
				if (usedHistory != null) histories.add(usedHistory);
				if (histories.size() > 0) {
					// 直近の履歴情報と売上情報を取得し、チャージチケットの基本情報に設定する
					SalesChargeTicketsHistoryCommonInterface latestHistory = histories.first();
					SalesDto sales = this.hmma017D1Logic.getSalesInfo(latestHistory.getCompanyCd(), latestHistory.getOfficeCd(), latestHistory.getTermId(), latestHistory.getSalesNo());
					ticketInfo.setLatestInfo(latestHistory, sales);
				}

				// 画面表示用に編集したチャージチケットの基本情報をチャージチケットの一覧に追加する
				ticketInfoList.add(ticketInfo);
			}
		}

		this.ticketItems = ticketInfoList;

		return null;
	}

	/**
	 * 画面表示用のチャージチケット基本情報を作成する
	 * @param dto 販売済みチャージチケットのレコード情報
	 * @return 画面表示用のチャージチケット基本情報
	 */
	private SalesChargeTicketInfoDto createTicketInfo(SalesChargeTicketsDto dto) {
		// 画面表示用のチャージチケット基本情報を作成する
		SalesChargeTicketInfoDto result = new SalesChargeTicketInfoDto(dto.getCompanyCd(), dto.getOfficeCd(), dto.getTermId(), dto.getKaiinNo(), dto.getSalesChargeTicketsNo(), dto.getRegUser(), dto.getRegDate());

		// チャージチケットＩＤを設定
		result.setTicketsNoRemarks(dto.getTicketsNoRemarks());

		// チャージチケット名を設定
		result.setTicketName(dto.getGoodsName());

		// 有効期限を設定
		result.setLimitDate(dto.getLimitDate());

		// 利用可能金額累計を設定
		result.setTotalAvailablePrice(dto.getTotalAvailablePrice());

		// 利用済み金額累計を設定
		result.setTotalUsedPrice(dto.getTotalUsedPrice());

		// チケット残額（利用可能金額累計 - 利用済み金額累計）を設定
		result.setServicesRemainder(dto.getTotalAvailablePrice() - dto.getTotalUsedPrice());

		// チャージ回数を設定
		result.setChargeCount(this.hmma017D1Logic.getChargeCount(dto.getCompanyCd(), dto.getKaiinNo(), dto.getSalesChargeTicketsNo()));

		// 切替チャージチケット名を設定
		result.setChangeGoodsName(dto.getChangeGoodsName());

		// チケット状況区分を設定
		result.setSalesCancelTicketsKbn(dto.getSalesCancelTicketsKbn());

		// 切替区分を設定
		result.setChangeSalesKbn(dto.getChangeSalesKbn());

		return result;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {
		this.page        = this.page017D1        == null ? 0     : this.page017D1;
		this.clkPrevFlg  = this.clkPrevFlg017D1  == null ? false : this.clkPrevFlg017D1;
		this.clkNextFlg  = this.clkNextFlg017D1  == null ? false : this.clkNextFlg017D1;
		this.clkLastFlg  = this.clkLastFlg017D1  == null ? false : this.clkLastFlg017D1;
		this.lastPageNum = this.lastPageNum017D1 == null ? 0     : this.lastPageNum017D1;

		this.page017D1        = null;
		this.clkPrevFlg017D1  = null;
		this.clkNextFlg017D1  = null;
		this.clkLastFlg017D1  = null;
		this.lastPageNum017D1 = null;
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
	public String getChargeTicketsRowStyleClass() {return (this.ticketIndex % 2 == 1) ? HmConst.CLASS_TABLE_ALT : null;}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/

	/**
	 * 商品詳細画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017 + ",selectedSalesChargeTicketsNo,kyaName,kokyakuCd,kyaKaiinNo,pageNum017D1,pageLimit017D1,checkbox1,checkbox2")
	public Class<?> doHmma017D2() {
		//パラメータの設定
		selectedSalesChargeTicketsNo = getCurrentTicketInfo().getSalesChargeTicketsNo();
		this.hmma017D2BackPage = Hmma017D1Page.class;
		return Hmma017D2Page.class;
	}

	/**
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma017D2LinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma017D1Form:ticketItems:" + this.ticketIndex + ":doHmma017D2');";
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {this.pageNum017D1 = pageNum;}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {return this.pageNum017D1;}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {return this.pageLimit017D1;}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {this.pageLimit017D1 = pageLimit;}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getPageNumLinksTopOnclick() {
		if (this.pageItems == null || this.pageItems.size() == 0) return "movePage017('017D1','doMoveSelfPage',0,false,false,false,0)";

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage017('017D1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getPageNumLinksBottomOnclick() {
		if (this.pageItems == null || this.pageItems.size() == 0) return "movePage017('017D1','doMoveSelfPage',0,false,false,false,0)";

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage017('017D1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getLastPageLinksTopOnclick() {return "movePage017('017D1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getLastPageLinksBottomOnclick() {return "movePage017('017D1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {return "linkSubmit('includeChildBody:hmma017D1Form:pageLimit017D1Items:" + this.pageLimit017D1Index + ":doSelectPageLimit');";}

	/**
	 * 表示件数選択時処理
	 */
	public Class<?> doSelectPageLimit() throws IOException, ParseException {
		FormListDto formListDto = this.pageLimit017D1Items.get(this.pageLimit017D1Index);

		this.pageLimit017D1 = formListDto.getValue();

		//再検索
		this.selectDate(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		FormListDto formListDto = this.pageLimit017D1Items.get(this.pageLimit017D1Index);

		if (this.pageLimit017D1 == null) {
			return "";
		}

		if (Integer.parseInt( this.pageLimit017D1 ) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 顧客名の有無
	 * @return
	 */
	public boolean isExistsKyaName() {return !(GrStr.isBlank(kyaName));}

	/**
	 * 購入の有無
	 * @return
	 */
	public boolean isSales() {return getCurrentTicketInfo().isSales();}

	/**
	 * 追加チャージの有無
	 * @return
	 */
	public boolean isCharge() {return getCurrentTicketInfo().isCharge();}

	/**
	 * 解約の有無
	 * @return
	 */
	public boolean isCancel() {return getCurrentTicketInfo().isCancel();}

	/**
	 * 返品の有無
	 * @return
	 */
	public boolean isReturnTicket() {return getCurrentTicketInfo().isReturnTicket();}

	/**
	 * チャージ利用の有無
	 * @return
	 */
	public boolean isUse() {return getCurrentTicketInfo().isUse();}

	/**
	 * チャージ返金の有無
	 * @return
	 */
	public boolean isReturnService() {return getCurrentTicketInfo().isReturnService();}

	/**
	 * マイナス会計の有無
	 * @return
	 */
	public boolean isMinusSales() {return getCurrentTicketInfo().isMinusSales();}

	/**
	 * 切替の有無
	 * @return
	 */
	public boolean isChange() {return getCurrentTicketInfo().isChange();}

	/**
	 * 販売済みの有無
	 * @return
	 */
	public boolean isSold() {return getCurrentTicketInfo().isSold();}

	/**
	 * インポートの有無
	 * @return
	 */
	public boolean isImport() {return getCurrentTicketInfo().isImport();}

	/**
	 * 現在表示を行うチャージチケットの基本情報を取得する
	 * @return チャージチケットの基本情報
	 */
	private SalesChargeTicketInfoDto getCurrentTicketInfo() {return this.ticketItems.get(this.ticketIndex);}
}
