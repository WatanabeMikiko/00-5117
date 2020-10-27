/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.HmHaUserGroupLogic;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 月別担当別売上実績詳細表(シザーズ)
 *
 * @author h.yamada
 */
public class Hmma02186Page extends Hmma21ComScissorsPage {
	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/
	/**
	 * 年リスト（売上データ初年度～現年度まで）
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 年リスト 表示ラベル
	 */
	@PageScope
	public String label;

	/**
	 * 年リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	/**
	 * 対応可能人数0のスタッフは非表示
	 */
	@SubapplicationScope
	public Boolean capacity0NonDisplayFlg;

	/**
	 * 検索条件項目（販促ユーザーグループリスト）
	 */
	@PageScope
	public List<FormListDto> schHaUserGrpCdItems;

	/**
	 * 一覧絞込みキー（販促ユーザーグループ）
	 */
	@SubapplicationScope
	public String schHaUserGrpCd;

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 日付
	 */
	@PageScope
	@TimestampConverter(pattern = HmConst.FORMAT_YYYYMMDD)
	public Timestamp srtOpenDate;

	/**
	 * 曜日コード
	 */
	@PageScope
	public String srtWeekCd;

	/**
	 * 曜日テキスト
	 */
	@PageScope
	public String srtWeekText;

	/**
	 * 営業店舗数
	 */
	@PageScope
	public Integer srtOpenTenpoCnt;

	/**
	 * 店舗数
	 */
	@PageScope
	public Integer srtTenpoCnt;

	/**
	 * 担当別売上実績比較表リスト
	 */
	@PageScope
	public List<SalesResultsTantouHikakuScissorsDto> srthItems;

	/**
	 * 担当別売上実績比較表リストインデックス
	 */
	@PageScope
	public Integer srthIndex;

	/**
	 * 商品グループリスト
	 */
	@PageScope
	public List<GoodsGroupDto> goodsGroupItems;

	/**
	 * 商品グループリストインデックス
	 */
	@PageScope
	public Integer goodsGroupIndex;

	/**
	 * 商品グループ実績リスト
	 */
	@PageScope
	public List<SrthScissorsGoodsGroupDto> goodsGroupJissekiItems;

	/**
	 * 商品グループ実績リストインデックス
	 */
	@PageScope
	public Integer goodsGroupJissekiIndex;

	/**
	 * 担当コード
	 */
	@PageScope
	public String srthHaUserId;

	/**
	 * 担当名
	 */
	@PageScope
	public String srthHaUserName;

	/**
	 * 担当名
	 */
	@PageScope
	public String srthHaUserCutNameDsp;

	/**
	 * 販促ユーザグループ名
	 */
	@SubapplicationScope
	public String schHaUserGrpName;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;
	/**
	 * 営業店舗数
	 */
	@PageScope
	public Integer openTenpoCnt;

	/**
	 * 店舗数
	 */
	@PageScope
	public Integer tenpoCnt;

	/**
	 * 順位
	 */
	@PageScope
	public Integer rankingNo;

	/**
	 * 店舗グループNO
	 */
	@PageScope
	public Integer thTenpoGroupNo;

	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String thTenpoGroupName;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	@PageScope
	public String thTenpoGroupKbn;

	/**
	 * 売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long thSalTotal;

	/**
	 * 客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long thHeadCount;

	/**
	 * 総客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long thSalUnitPrice;

	/**
	 * 技術売上（チケット込み）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long gijutsuUriage;

	/**
	 * 技術客数（チケット込み）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long gijutsuKyakusu;

	/**
	 * 店販売上(社販込み）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpanUriage;

	/**
	 * 店販客数（社販込み）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpanKyakusu;

	/**
	 * 指名技術売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long shimeiGijutsuUriage;

	/**
	 * 指名技術客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long shimeiGijutsuKyakusu;

	/**
	 * 指名技術単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long shimeiGijutsuTanka;

	/**
	 * フリー技術売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long freeGijutsuUriage;

	/**
	 * フリー技術客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long freeGijutsuKyakusu;

	/**
	 * フリー技術単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long freeGijutsuTanka;

	/**
	 * 客単価（技術単価）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long gijutsuTanka;

	/**
	 * 客単価（店販単価）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpanTanka;

	/**
	 * 男性客売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long manUriage;

	/**
	 * 男性客客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long manKyakusu;

	/**
	 * 男性客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long manTanka;

	/**
	 * 女性客売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long womanUriage;

	/**
	 * 女性客客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long womanKyakusu;

	/**
	 * 女性客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long womanTanka;

	/**
	 * 性別不明客売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long otherManUriage;

	/**
	 * 性別不明客客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long otherManKyakusu;

	/**
	 * 性別不明客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long otherManTanka;

	/**
	 * チャージチケット利用
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long chargeTicketsUsed;

	/**
	 * コースチケット利用
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long courseTicketsUsed;

	/**
	 * 新規客売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitFirstUriage;

	/**
	 * 新規客客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitFirstKyakusu;

	/**
	 * 新規客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitFirstTanka;

	/**
	 * 再来客売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitSecondUriage;

	/**
	 * 再来客客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitSecondKyakusu;

	/**
	 * 再来客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitSecondTanka;

	/**
	 * 固定客売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitKoteiUriage;

	/**
	 * 固定客客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitKoteiKyakusu;

	/**
	 * 固定客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitKoteiTanka;

	/**
	 * ごぶさた客売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitSilenceUriage;

	/**
	 * ごぶさた客客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitSilenceKyakusu;

	/**
	 * ごぶさた客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitSilenceTanka;

	/**
	 * 店舗名表示用
	 */
	@PageScope
	public String tenpoGroupNameDisp;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 商品グループ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long goodsGroupUriage;

	/**
	 * 商品グループ客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long goodsGroupKyakusu;

	/**
	 * 商品グループ単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long goodsGroupTanka;

	/**
	 * 商品グループチャージチケット利用
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long goodsGroupChargeTicketsUsed;

	/**
	 * 商品グループコースチケット利用
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long goodsGroupCourseTicketsUsed;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 担当者名カットサイズ
	 */
	@PageScope
	public Integer cutHaUserNameSize;

	/**
	 * 表示フラグ
	 */
	@PageScope
	public boolean dispFlg;

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02186;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02186;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02186;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02186;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02186;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum02186;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02186";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02186Logic hmma02186Logic;

	/**
	 * 販促ユーザグループに関する共通ロジック
	 */
	public transient HmHaUserGroupLogic hmHaUserGroupLogic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 対応可能人数0のスタッフは非表示
		if (this.capacity0NonDisplayFlg == null) {
			this.capacity0NonDisplayFlg = true;
		}

		// 年リスト取得
		this.yearItems = this.hmma02186Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		// 初期年取得(現年)
		if (null == this.year)
			this.year = Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		// 初期月取得(現月)
		if (null == this.month)
			this.month = Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));

		// 店舗グループセット
		this.initTenpoGroup(false);

		// 販促ユーザグループリストを取得
		this.schHaUserGrpCdItems = this.hmHaUserGroupLogic.getHaUserGrpList(this.hansokuUserDto.getCompanyCd());
		// 無所属の販促ユーザーグループを追加
		this.schHaUserGrpCdItems
				.add(new FormListDto(HmConst.TANGROUP_MUSYOZOKU_LABEL, HmConst.TANGROUP_MUSYOZOKU_VALUE));
		// 過去の販促ユーザーグループを追加
		this.schHaUserGrpCdItems.add(new FormListDto(HmConst.TANGROUP_OB_LABEL, HmConst.TANGROUP_OB_VALUE));

		// 販促ユーザー名カットサイズセット（比較表区分名）
		this.cutHaUserNameSize = this.hmCommonLogic.getIntegerParam(null, null, "hmma02182.huName.cutsize");

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class<?> prerender() throws ParseException {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// カレンダー日付選択時処理
		if (true == this.monthlySelected) {
			this.doCreate();

		// 表示件数リスト選択時処理
		} else if (true == this.listSelected) {
			this.doCreate();

		} else {
			// 比較表作成
			this.createHikaku(false);
		}

		this.monthlySelected = false;
		this.listSelected = false;

		// カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 比較表作成
	 *
	 * @throws ParseException
	 * @throws NumberFormatException
	 */
	public void createHikaku(final boolean initPageFlg) throws NumberFormatException, ParseException {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02186Logic.selectMonthlyHikakuCnt(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), this.year, this.month, this.schHaUserGrpCd,
				this.capacity0NonDisplayFlg);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品グループを取得する
		this.goodsGroupItems = this.hmma02186Logic.selectGoodsGroupList(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup));

		// 売上集計表取得
		this.srthItems = this.hmma02186Logic.selectMonthlyHikaku(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), this.year, this.month, this.cutHaUserNameSize, this.schHaUserGrpCd,
				this.capacity0NonDisplayFlg, this.getHansokuUserDto().getHaUserId(), new Integer(this.dispCntFrom),
				new Integer(this.dispCntTo), this.dispZeinuki);
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02186 == null ? 0 : this.page02186;
		this.clkPrevFlg = this.clkPrevFlg02186 == null ? false : this.clkPrevFlg02186;
		this.clkNextFlg = this.clkNextFlg02186 == null ? false : this.clkNextFlg02186;
		this.clkLastFlg = this.clkLastFlg02186 == null ? false : this.clkLastFlg02186;
		this.lastPageNum = this.lastPageNum02186 == null ? 0 : this.lastPageNum02186;

		this.page02186 = null;
		this.clkPrevFlg02186 = null;
		this.clkNextFlg02186 = null;
		this.clkLastFlg02186 = null;
		this.lastPageNum02186 = null;
	}

	/**
	 * CSVエクスポート
	 *
	 * @throws IOException
	 */
	public void doExport() throws IOException, ParseException {

		this.exportTantouSalesCSVScissors(this.tmpFolder, this.srthItems, this.goodsGroupItems);
	}

	/**
	 * 表作成ボタン（非表示、年・月・店舗変更時押される）
	 *
	 * @return
	 */
	public Class<?> doCreate() throws ParseException {

		// 選択店舗グループ名取得
		this.setTenpoGroupName();

		// 売上実績表作成
		this.createHikaku(true);

		return null;

	}

	/**
	 * フラグにより対応可能人数0のスタッフは非表示
	 *
	 * @return
	 */
	public Class<?> doCapacity0NonDisplay() throws ParseException {

		// 売上実績表作成
		this.createHikaku(true);

		return null;
	}

	/**
	 * 売上実績担当別－月別 画面遷移
	 *
	 * @return
	 */
	public Class<?> doHmma02186() {
		// 売上実績担当別－月別 画面に遷移
		return Hmma02186Page.class;
	}

	/**
	 * カレンダーの初期表示位置
	 *
	 * @return
	 */
	private void setCalendarDispIndex() {
		if (this.yearItems.size() <= 5) {
			this.calendarDispIndex = 0;
			return;
		}
		for (int index = 0; index < this.yearItems.size(); index++) {
			if (Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)) {
				Integer retIndex = index - 2;
				if (retIndex < 0) {
					this.calendarDispIndex = 0;
					return;
				} else if (retIndex > this.yearItems.size() - 5) {
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				} else {
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum02186 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum02186;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		// return this.pageLimit02186;
		// 10件固定
		return "10";
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		// this.pageLimit02186 = pageLimit;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * HMMN用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getsrthRowStyleClass() {

		String ret = "";

		// 偶数行
		if ((this.srthIndex + 1) % 2 == 0)
			ret += HmConst.CLASS_TABLE_ALT;

		return ret;

	}

	/**
	 * 店舗切り替えボタン表示可否
	 *
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup() {

		if (!HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn)) {
			// 表示
			return true;
		} else {
			// 非表示
			return false;
		}

	}

	/**
	 * 店舗グループアイコン設定
	 *
	 * @return
	 */
	public String gettenpoGroupIconStyleClass() {
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP
				: HmConst.CLASS_ICO_GROUP;
	}

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if (this.year.equals(Integer.valueOf(this.label)))
			return "titleNow";
		else
			return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02186Form'," + this.label + ",12)";
	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma02186Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage021('02186','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage021('02186','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage021('02186','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage021('02186','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('02186','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('02186','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * エクスポートの表示文字列
	 */
	public String getExportDisp() {

		if (this.srthItems == null || this.srthItems.size() <= 0) {
			return "";
		}

		if (this.srthItems.size() == 1) {
			return this.srthItems.get(0).getRankingNo() + "位を";
		}

		return this.srthItems.get(0).getRankingNo() + "位-"
				+ this.srthItems.get(this.srthItems.size() - 1).getRankingNo() + "位を";

	}

	/**
	 * タブ列結合数
	 *
	 * @return
	 */
	public String getChangeTabColspan() {
		if (getTenpoGroup())
			return "5";
		return "4";
	}
}
