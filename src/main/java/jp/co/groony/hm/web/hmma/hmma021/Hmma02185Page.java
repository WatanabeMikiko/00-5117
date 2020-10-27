/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.HmHaUserGroupLogic;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 日別担当別売上実績詳細表(シザーズ)
 *
 * @author h.yamada
 */
public class Hmma02185Page extends Hmma21ComScissorsPage {
	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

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

	/**
	 * 対応可能人数0のスタッフは非表示
	 */
	@SubapplicationScope
	public Boolean capacity0NonDisplayFlg;

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 基準日曜日
	 */
	@PageScope
	public String kijyunWeekDsp;

	/**
	 * 時間帯
	 */
	@PageScope
	@TimestampConverter(pattern = "H")
	public Timestamp srtTimely;

	/**
	 * 担当別売上実績集計表リスト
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
	 * 販促ユーザグループ名
	 */
	@SubapplicationScope
	public String schHaUserGrpName;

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
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;
	/**
	 * 選択可能最小日
	 */
	@PageScope
	public Date selMinDate;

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

	/**
	 * 担当別売上実績テーブル表示フラグ
	 */
	@PageScope
	public boolean salesResultsTantouTableDispFlg;

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02185;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02185;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02185;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02185;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02185;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum02185;

	/**
	 * １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02185;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02185Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02185Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02185";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02185Logic hmma02185Logic;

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

		// 店舗登録なしの時対応
		if (!this.isTenpo()) {
			throw new SRuntimeException("Wapp0015");
		}

		// 対応可能人数0のスタッフは非表示
		if (this.capacity0NonDisplayFlg == null) {
			this.capacity0NonDisplayFlg = true;
		}

		// 店舗グループセット
		this.initTenpoGroup(false);

		// 日付が設定されていない場合設定
		if (this.kijyunDate == null) {
			this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), -1);
		}

		// 曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		// 販促ユーザグループリストを取得
		this.schHaUserGrpCdItems = this.hmHaUserGroupLogic.getHaUserGrpList(this.hansokuUserDto.getCompanyCd());
		// 無所属の販促ユーザーグループを追加
		this.schHaUserGrpCdItems
				.add(new FormListDto(HmConst.TANGROUP_MUSYOZOKU_LABEL, HmConst.TANGROUP_MUSYOZOKU_VALUE));
		// 過去の販促ユーザーグループを追加
		this.schHaUserGrpCdItems.add(new FormListDto(HmConst.TANGROUP_OB_LABEL, HmConst.TANGROUP_OB_VALUE));

		// 販促ユーザー名カットサイズセット
		this.cutHaUserNameSize = this.hmCommonLogic.getIntegerParam(null, null, "hmma02183.huName.cutsize");

		// 店舗数・営業店舗数設定
		this.setTenpoCnt();

		// カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma02185Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// １ページのデータ件数リストの設定
		if (null == this.pageLimit02185Items)
			this.pageLimit02185Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// カレンダー日付選択時処理
		if (true == this.calendarSelected) {
			this.doSelectOpenDate();

		// 表示件数リスト選択時処理
		} else if (true == this.listSelected) {
			this.doCreate();

		} else {

			// 売上実績集計表作成
			this.createHikaku(false);
		}

		this.calendarSelected = false;
		this.listSelected = false;

		return null;
	}

	/**
	 * 売上実績集計表作成
	 */
	public void createHikaku(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02185Logic.selectDailyHikakuCnt(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), GrDate.dateToTimestamp(this.kijyunDate), this.schHaUserGrpCd,
				this.capacity0NonDisplayFlg);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品グループを取得する
		this.goodsGroupItems = this.hmma02185Logic.selectGoodsGroupList(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup));

		// 売上実績集計表取得
		this.srthItems = this.hmma02185Logic.selectDailyHikaku(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), GrDate.dateToTimestamp(this.kijyunDate), this.cutHaUserNameSize,
				this.schHaUserGrpCd, this.capacity0NonDisplayFlg, this.getHansokuUserDto().getHaUserId(),
				this.dispCntFrom, this.dispCntTo, this.dispZeinuki);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02185 == null ? 0 : this.page02185;
		this.clkPrevFlg = this.clkPrevFlg02185 == null ? false : this.clkPrevFlg02185;
		this.clkNextFlg = this.clkNextFlg02185 == null ? false : this.clkNextFlg02185;
		this.clkLastFlg = this.clkLastFlg02185 == null ? false : this.clkLastFlg02185;
		this.lastPageNum = this.lastPageNum02185 == null ? 0 : this.lastPageNum02185;

		this.page02185 = null;
		this.clkPrevFlg02185 = null;
		this.clkNextFlg02185 = null;
		this.clkLastFlg02185 = null;
		this.lastPageNum02185 = null;
	}

	/**
	 * CSVエクスポート
	 *
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		// 全件取得
		List<SalesResultsTantouHikakuScissorsDto> exList = this.hmma02185Logic.selectDailyHikaku(
				this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup),
				GrDate.dateToTimestamp(this.kijyunDate), this.cutHaUserNameSize, this.schHaUserGrpCd,
				this.capacity0NonDisplayFlg, this.getHansokuUserDto().getHaUserId(), null, null, this.dispZeinuki);

		this.exportTantouSalesCSVScissors(this.tmpFolder, exList, this.goodsGroupItems);
	}

	/**
	 * 店舗数・営業店舗数設定
	 */
	private void setTenpoCnt() {
		this.tenpoCnt = this.hmma02185Logic.selectTenpoCnt(Integer.valueOf(this.schTenpoGroup));
		this.openTenpoCnt = this.tenpoCnt
				- this.hmma02185Logic.selectHolidayTenpoCnt(this.hansokuUserDto.getCompanyCd(),
						Integer.valueOf(this.schTenpoGroup), GrDate.dateToTimestamp(this.kijyunDate));
		return;
	}

	/**
	 * 日付選択（カレンダー変更時）
	 *
	 * @return
	 */
	private void doSelectOpenDate() {

		// 曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		// 曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		// 年、月設定（月間売上実績に戻った時用）
		this.year = Integer.valueOf(GrDate.dateToStr(this.kijyunDate, "yyyy"));
		this.month = Integer.valueOf(GrDate.dateToStr(this.kijyunDate, "MM"));

		// 売上実績集計表作成
		this.createHikaku(true);

		// 店舗数・営業店舗数設定
		this.setTenpoCnt();

	}

	/**
	 * 表作成（店舗変更時）
	 *
	 * @return
	 */
	private void doCreate() {

		// 選択店舗グループ名取得
		this.setTenpoGroupName();

		// 売上実績集計表作成
		this.createHikaku(true);

		// 店舗数・営業店舗数設定
		this.setTenpoCnt();

	}

	/**
	 * フラグにより対応可能人数0のスタッフは非表示
	 *
	 * @return
	 */
	public Class<?> doCapacity0NonDisplay() {

		// 売上実績集計表作成
		this.createHikaku(true);

		// 店舗数・営業店舗数設定
		this.setTenpoCnt();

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
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum02185 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum02185;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02185;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02185 = pageLimit;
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
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma02185Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage021('02185','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage021('02185','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage021('02185','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage021('02185','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('02185','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('02185','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 *
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma02185Form:pageLimit02185Items:" + this.pageLimit02185Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit02185Items.get(this.pageLimit02185Index);

		this.pageLimit02185 = formListDto.getValue();

		// 再検索
		this.createHikaku(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 *
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit02185Items.get(this.pageLimit02185Index);

		if (null == this.pageLimit02185) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit02185) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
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
