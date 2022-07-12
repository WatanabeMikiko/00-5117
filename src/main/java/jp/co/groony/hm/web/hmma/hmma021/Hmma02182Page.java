/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketGoodsDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketTotalDto;
import jp.co.groony.hm.logic.HmHaUserGroupLogic;
import jp.co.groony.util.GrDate;

/**
 * 担当別売上集計表－月別 ページ
 * @author t.yasojima
 */
public class Hmma02182Page extends Hmma21ComScissorsPage {
/*----------------------------------------------*/
/* 画面入力項目									*/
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
/* 画面表示項目									*/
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
	public List<SalesResultsTantouHikakuDto> srthItems;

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
/* 画面保持項目									*/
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
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thSalTotal;

	/**
	 * 客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thHeadCount;

	/**
	 * 総客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long thSalUnitPrice;

	/**
	 * 主担当者数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer mainTantouCount;

	/**
	 * 客単価
	 */
	@PageScope
	public String thSalTotalPerHeadCntDisp;

	/**
	 * 技術売上（チケット込み）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long gijutsuUriage;

	/**
	 * 技術客数（チケット込み）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long gijutsuKyakusu;

	/**
	 * 店販売上(社販込み）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanUriage;

	/**
	 * 店販客数（社内込み）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanKyakusu;

	/**
	 * 指名技術売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long shimeiGijutsuUriage;

	/**
	 * 指名技術客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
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
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long freeGijutsuUriage;

	/**
	 * フリー技術客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long freeGijutsuKyakusu;

	/**
	 * フリー技術単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long freeGijutsuTanka;

	/**
	 * チケット販売売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long ticketUriage;

	/**
	 * チケット販売客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long ticketKyakusu;

	/**
	 * 店販売上(社販抜き）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanSyahannukiUriage;

	/**
	 * 店販客数(社販抜き）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanSyahannukiKyakusu;

	/**
	 * 社販売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long syahanUriage;

	/**
	 * 社販購入者数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long syahanKonyusyasu;

	/**
	 * 客単価（技術単価）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public BigDecimal gijutsuTanka;

	/**
	 * 客単価（店販単価）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public BigDecimal tenpanTanka;

	/**
	 * 客単価（技術単価）
	 */
	@PageScope
	public String gijutsuTankaDisp;

	/**
	 * 客単価（店販単価）
	 */
	@PageScope
	public String tenpanTankaDisp;

	/**
	 * 指名料金売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long shimeiryoukinUriage;

	/**
	 * 入会金売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long nyukaikinUriage;

	/**
	 * 解約料売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long cancellationFee;

	/**
	 * 新規客再来数
	 */
	@PageScope
	public Integer visitFirst3MonthKyakusu;
	/**
	 * 2回目客再来数
	 */
	@PageScope
	public Integer visitSecond3MonthKyakusu;
	/**
	 * 3回目客再来数
	 */
	@PageScope
	public Integer visitThird3MonthKyakusu;
	/**
	 * 固定客再来数
	 */
	@PageScope
	public Integer visitFourth3MonthKyakusu;
	/**
	 * 総再来客数
	 */
	@PageScope
	public Integer visitTotal3MonthKyakusu;

	/**
	 *  新規客再来率
	 */
	@PageScope
	public String visitFirst3MonthDisp;
	/**
	 * 2回目客再来率
	 */
	@PageScope
	public String visitSecond3MonthDisp;
	/**
	 * 3回目客再来率
	 */
	@PageScope
	public String visitThird3MonthDisp;
	/**
	 * 固定客再来率
	 */
	@PageScope
	public String visitFourth3MonthDisp;
	/**
	 * 総再来率
	 */
	@PageScope
	public String visitTotal3MonthDisp;

	/**
	 * スコア
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer score;

	/**
	 * 勤怠管理：稼動時間(時)
	 */
	@PageScope
	public String workTimeHourDisp;

	/**
	 * 勤怠管理：稼動時間(分)
	 */
	@PageScope
	public String workTimeMinuteDisp;

	/**
	 * 勤怠管理：休憩時間(時)
	 */
	@PageScope
	public String restTimeHourDisp;

	/**
	 * 勤怠管理：休憩時間(分)
	 */
	@PageScope
	public String restTimeMinuteDisp;

	/**
	 * 勤怠管理：残業時間(時)
	 */
	@PageScope
	public String overtimeWorkHourDisp;

	/**
	 * 勤怠管理：残業時間(分)
	 */
	@PageScope
	public String overtimeWorkMinuteDisp;

	/**
	 * 勤怠管理：折衝・その他時間(時)
	 */
	@PageScope
	public String otherTimeHourDisp;

	/**
	 * 勤怠管理：折衝・その他時間(分)
	 */
	@PageScope
	public String otherTimeMinuteDisp;

	/**
	 * 店舗名表示用
	 */
	@PageScope
	public String tenpoGroupNameDisp;

	/**
	 * 技術売上(チケット抜き）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long gijutsuTicketnukiUriage;

	/**
	 * 技術客数(チケット抜き）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long gijutsuTicketnukiKyakusu;

	/**
	 * チケット利用額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long ticketUsed;

	/**
	 * 新規 売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long shinkiUriage;

	/**
	 * 再来 売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sairaiUriage;

	/**
	 * 固定 売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long koteiUriage;

	/**
	 * 再来+固定 売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sairaiKoteiUriage;

	/**
	 * 人時生産性
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.00;▲#,##0.00")
	public BigDecimal saleTotalParWorkTime;

	/**
	 * スタッフ稼働率
	 */
	@PageScope
	public String staffOccupancyRate;

	/**
	 * 画面表示用施術時間（時）
	 */
	@PageScope
	public String workingMinsHourDisp;

	/**
	 * 画面表示用施術時間（分）
	 */
	@PageScope
	public String workingMinsMinuteDisp;

	/**
	 * 施術回数
	 */
	@PageScope
	public String workingCountDisp;

	/**
	 * 画面表示用 平均施術時間（時）
	 */
	@PageScope
	public String averageWorkingMinsHourDisp;

	/**
	 * 画面表示用 平均施術時間（分）
	 */
	@PageScope
	public String averageWorkingMinsMinuteDisp;

	/*----------------------------------------------*/
	/* 割引券一覧用									*/
	/*----------------------------------------------*/

	/**
	 * 割引券割引(商品割引) 名称List
	 */
	@PageScope
	public List<DiscountTicketDto> dtGoodsTitleItems;

	/**
	 * 割引券割引(合計割引) 名称List
	 */
	@PageScope
	public List<DiscountTicketDto> dtTotalTitleItems;

	/**
	 * 割引券(商品割引)割引 List
	 */
	@PageScope
	public List<SalesReportDiscountTicketGoodsDto> discountTicketGoodsItems;
	/**
	 * 割引券(商品割引)割引
	 */
	@PageScope
	public SalesReportDiscountTicketGoodsDto discountTicketGoods;

	/**
	 * 割引券(合計割引)割引 List
	 */
	@PageScope
	public List<SalesReportDiscountTicketTotalDto> discountTicketTotalItems;
	/**
	 * 割引券(合計割引)割引
	 */
	@PageScope
	public SalesReportDiscountTicketTotalDto discountTicketTotal;

	/**
	 * 割引券割引名称
	 */
	@PageScope
	public String discountTicketTitle;

	/**
	 * 割引券 商品割引 件数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer	discountTicketGoodsSumCnt;

	/**
	 * 割引券 商品割引 割引金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long	discountTicketTotalSumPrice;

	/**
	 * 割引券 合計割引 件数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer	discountTicketTotalSumCnt;

	/**
	 * 割引券 合計割引 割引金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long	discountTicketGoodsSumPrice;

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

	/**
	 * 比率
	 */
	@PageScope
	public String goodsGroupKyakusuRateDsp;

/*----------------------------------------------*/
/* 画面制御項目									*/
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

	/**
	 *  [対応可能人数0のスタッフは非表示]からの呼び出し
	 */
	@PageScope
	public boolean callDoCapacity0NonDisplayFlg;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02182;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02182;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02182;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02182;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02182;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum02182;

	/**
	 １ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit02182;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02182Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02182Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02182";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02182Logic hmma02182Logic;

	/**
	 * 販促ユーザグループに関する共通ロジック
	 */
	public transient HmHaUserGroupLogic hmHaUserGroupLogic;

	/**
	 * 施術時間測定タイマー機能の有無の保持
	 */
	private String measureTimeModeValue = null;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//対応可能人数0のスタッフは非表示
		if (this.capacity0NonDisplayFlg == null) {
			this.capacity0NonDisplayFlg = true;
		}

		//年リスト取得
		this.yearItems = this.hmma02182Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));
		//現在日付が1日のとき前月にする
		Timestamp firstdate = GrDate.dateToTimestamp(GrDate.strToDate3(this.year+ "/" + this.month + "/1" , "yyyy/MM/dd"));
		if(GrDate.timestampToStr(firstdate, "yyyyMMdd").equals(GrDate.getSysDateTimeStr("yyyyMMdd"))){
			this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(firstdate, -1), "yyyy"));
			this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(firstdate, -1), "MM"));
		}

		//店舗グループセット
		this.initTenpoGroup(true);

		//販促ユーザグループリストを取得
		this.schHaUserGrpCdItems = this.hmHaUserGroupLogic.getHaUserGrpList( this.hansokuUserDto.getCompanyCd() );
		//無所属の販促ユーザーグループを追加
		this.schHaUserGrpCdItems.add(new FormListDto(HmConst.TANGROUP_MUSYOZOKU_LABEL,HmConst.TANGROUP_MUSYOZOKU_VALUE));
		//過去の販促ユーザーグループを追加
		this.schHaUserGrpCdItems.add(new FormListDto(HmConst.TANGROUP_OB_LABEL,HmConst.TANGROUP_OB_VALUE));

		//販促ユーザー名カットサイズセット（比較表区分名）
		this.cutHaUserNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02182.huName.cutsize");

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws InterruptedException
	 * @throws NumberFormatException
	 */
	public Class<?> prerender()throws ParseException, NumberFormatException, InterruptedException{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit02182Items)
			this.pageLimit02182Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			this.create();

		//表示件数リスト選択時処理
		} else if( true == this.listSelected ){
			this.create();

		//[対応可能人数0のスタッフは非表示]からの呼び出し
		} else if (this.callDoCapacity0NonDisplayFlg) {
			this.createHikaku(true);
			this.callDoCapacity0NonDisplayFlg = false;

		} else {
			this.createHikaku(false);
		}

		this.monthlySelected = false;
		this.listSelected = false;

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 比較表作成
	 * @throws ParseException
	 * @throws NumberFormatException
	 * @throws InterruptedException
	 */
	public void createHikaku(final boolean initPageFlg) throws NumberFormatException, ParseException, InterruptedException{

		//this.realTimeSummaryFlg = this.hmma02182Logic.isRealTimeSummary(this.hansokuUserDto.getCompanyCd(), GrDate.timestampToStr(GrDate.dateToTimestamp(GrDate.strToDate3(this.year+ "/" + this.month + "/1" , "yyyy/MM/dd")), "yyyyMMdd"));

		//未集計データの有無を確認
		if (hmma02182Logic.isNoExecuteWebSalesDailySummary(this.hansokuUserDto.getCompanyCd())) {

    		Timestamp startDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
    		Calendar cal = Calendar.getInstance();
    	    cal.set(year,month-1,1);
    		int last;
    		if(hmma02182Logic.isThisMonth(year,month)){
    			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));//昨日
    		}else{
    			last = cal.getActualMaximum(Calendar.DATE);//月末
    		}
    	    cal.set(year,month-1,last);
    	    Timestamp endDate = new Timestamp(cal.getTimeInMillis());

    	    startDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
    	    endDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");

    	    List<OfficeDto> officeDtoList = this.hmma02182Logic.getOfficeDtoList(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup));
    	    for (OfficeDto officeDto : officeDtoList) {
    	    	this.salesUnattended = this.hmma02182Logic.isSalesUnattended(this.hansokuUserDto.getCompanyCd(), officeDto.getOfficeCd(), GrDate.timestampToStr(startDate, "yyyyMMdd"), GrDate.timestampToStr(endDate, "yyyyMMdd"), this.hansokuUserDto.getHaUserId());
    	    	if (this.salesUnattended) {
    	    		break;
    	    	}
    	    }
    	    officeDtoList = null;
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02182Logic.selectMonthlyHikakuCnt(
				this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup),
				this.year,
				this.month,
				this.schHaUserGrpCd,
				this.capacity0NonDisplayFlg);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品グループを取得する
		this.goodsGroupItems = this.hmma02182Logic.selectGoodsGroupList(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup));

		// 売上集計表取得
		this.srthItems = this.hmma02182Logic.selectMonthlyHikaku(
				this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup),
				this.year,
				this.month,
				this.cutHaUserNameSize,
				this.schHaUserGrpCd,
				this.capacity0NonDisplayFlg,
				this.getHansokuUserDto().getHaUserId(),
				this.dispCntFrom,
				this.dispCntTo
				, this.dispZeinuki
				, this.isCustomizeImagine());

		if (this.srthItems != null) {
    		Timestamp startDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
    		Calendar cal = Calendar.getInstance();
    	    cal.set(year,month-1,1);
    		int last;
    		if(hmma02182Logic.isThisMonth(year,month)){
    			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));//昨日
    		}else{
    			last = cal.getActualMaximum(Calendar.DATE);//月末
    		}
    	    cal.set(year,month-1,last);
    	    Timestamp endDate = new Timestamp(cal.getTimeInMillis());

    	    startDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
    	    endDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");

			// 使用割引券(商品)
			this.dtGoodsTitleItems = this.hmma02182Logic.salesResultsTantouHikakuDao.selectDiscountTicketList(this.hansokuUserDto.getCompanyCd(), GrDate.timestampToStr(startDate, "yyyyMMdd"), GrDate.timestampToStr(endDate, "yyyyMMdd"), HmConst.DISCOUNT_TICKET_SYU_BY_GOODS);
			// 使用割引券(合計)
			this.dtTotalTitleItems = this.hmma02182Logic.salesResultsTantouHikakuDao.selectDiscountTicketList(this.hansokuUserDto.getCompanyCd(), GrDate.timestampToStr(startDate, "yyyyMMdd"), GrDate.timestampToStr(endDate, "yyyyMMdd"), HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL);
			// 割引券 商品割引名称リスト
			this.hmma02182Logic.getDiscountTicketList(this.hansokuUserDto.getCompanyCd(), GrDate.timestampToStr(startDate, "yyyyMMdd"), GrDate.timestampToStr(endDate, "yyyyMMdd"), this.srthItems, this.dtGoodsTitleItems, this.dtTotalTitleItems, this.hmma02182Logic.salesResultsTantouHikakuDao,this.dispZeinuki);
		}
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02182 == null ? 0 : this.page02182;
		this.clkPrevFlg = this.clkPrevFlg02182 == null ? false : this.clkPrevFlg02182;
		this.clkNextFlg = this.clkNextFlg02182 == null ? false : this.clkNextFlg02182;
		this.clkLastFlg = this.clkLastFlg02182 == null ? false : this.clkLastFlg02182;
		this.lastPageNum = this.lastPageNum02182 == null ? 0 : this.lastPageNum02182;

		this.page02182 = null;
		this.clkPrevFlg02182 = null;
		this.clkNextFlg02182 = null;
		this.clkLastFlg02182 = null;
		this.lastPageNum02182 = null;
	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 */
	public void doExport() throws IOException {
		this.exportTantouSalesCSV(
				this.tmpFolder,
				this.srthItems,
				true,
				this.dtGoodsTitleItems,
				this.dtTotalTitleItems,
				this.goodsGroupItems);
	}


	/**
	 * 表作成ボタン（非表示、年・月・店舗変更時押される）
	 * @return
	 * @throws InterruptedException
	 * @throws NumberFormatException
	 */
	private Class<?> create()throws ParseException, NumberFormatException, InterruptedException{

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		//売上実績表作成
		this.createHikaku(true);

		return null;

	}

	/**
	 * フラグにより対応可能人数0のスタッフは非表示
	 *
	 * @return
	 */
	public Class<?> doCapacity0NonDisplay() throws ParseException {

		//売上実績表作成
		//this.createHikaku(true);
		this.callDoCapacity0NonDisplayFlg = true;

		return null;
	}

//	/**
//	 * 売上実績担当別－月別 画面遷移
//	 * @return
//	 */
//	public Class<?> doHmma02182(){
//		//売上実績担当別－月別 画面に遷移
//		return Hmma02182Page.class;
//	}

	/**
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if(this.yearItems.size() <= 5){
			this.calendarDispIndex = 0;
			return;
		}
		for(int index = 0 ; index < this.yearItems.size() ; index++){
			if(Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)){
				Integer retIndex = index -2;
				if(retIndex < 0){
					this.calendarDispIndex = 0;
					return;
				}else if(retIndex > this.yearItems.size() - 5){
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				}else{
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
	public void setPageNum(int pageNum){
		this.pageNum02182 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02182;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02182;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02182 = pageLimit;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

//	/**
//	 * 担当者名タイトル設定
//	 * @return
//	 */
//	public String getsrthHaUserCutNameDspPTitle(){
//		return this.srthHaUserName;
//	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getsrthRowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.srthIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;

	}

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 店舗グループアイコン設定
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP;
	}

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if(this.year.equals(Integer.valueOf(this.label))) return "titleNow";
		else return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02182Form'," + this.label + ",12)";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma02182Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('02182','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('02182','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('02182','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('02182','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('02182','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('02182','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02182Form:pageLimit02182Items:" + this.pageLimit02182Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException, ParseException {

		FormListDto formListDto =
			this.pageLimit02182Items.get( this.pageLimit02182Index );

		this.pageLimit02182 = formListDto.getValue();

		//再検索
//		this.createHikaku(true);
		this.callDoCapacity0NonDisplayFlg = true;

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02182Items.get( this.pageLimit02182Index );

		if( null == this.pageLimit02182 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02182 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * エクスポートの表示文字列
	 */
	public String getExportDisp(){

		if(this.srthItems == null || this.srthItems.size() <= 0){
			return "";
		}

		if(this.srthItems.size() == 1){
			return this.srthItems.get(0).getRankingNo() + "位を";
		}

		return this.srthItems.get(0).getRankingNo() + "位-" + this.srthItems.get(this.srthItems.size() - 1).getRankingNo() + "位を";

	}

	/**
	 * タブ列結合数
	 * @return
	 */
	public String getChangeTabColspan() {
		if(getTenpoGroup()) return "5";
		return "4";
	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month - 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month + 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

//		Date workDate = GrDate.changeDate(this.year, this.month, 1);
//		if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0){
//			return false;
//		}else{
//			return true;
//		}

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		//対象日が1日の場合、前月表示になるため月に+ 1した日付
		Date nextDate = GrDate.changeDate(this.year, this.month + 1, 1);

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		//基準年月が今月か？
		if (this.isThisMonth()) {

			if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM)
					.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0) {
				return false;
			//現在日付が1日の場合次へボタン不可
			} else if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		} else {
			//現在日付が1日の場合次へボタン不可
			if(GrDate.dateToStr(nextDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		}

	}

	/**
	 * 施術時間測定タイマー機能の有無
	 * onであれば項目追加表示
	 * @return 表示切替
	 */
	public boolean isMeasureTimeMode() {
		if (null == measureTimeModeValue) {
			measureTimeModeValue = this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, "measure.time.mode");
		}
		 if(measureTimeModeValue != null &&  HmConst.PARAM_ON.equals(measureTimeModeValue)){
			 return true;
		 }else{
			 return false;
		 }
	}
}
