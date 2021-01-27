/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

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

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 担当別売上集計表－日別 ページ
 * @author t.yasojima
 */
public class Hmma02183Page extends Hmma21ComScissorsPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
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
/* 画面表示項目									*/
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
	@TimestampConverter(pattern="H")
	public Timestamp srtTimely;

	/**
	 * 担当別売上実績集計表リスト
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
	 * 店販客数（社販込み）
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
	 * 解約料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long cancellationFee;

	/**
	 * スコア
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer score;

	/**
	 * 勤怠管理：出勤時間(時)
	 */
	@PageScope
	public String workStartTimeHourDisp;

	/**
	 * 勤怠管理：出勤時間(分)
	 */
	@PageScope
	public String workStartTimeMinuteDisp;

	/**
	 * 勤怠管理：退勤時間(時)
	 */
	@PageScope
	public String workEndTimeHourDisp;

	/**
	 * 勤怠管理：退勤時間(分)
	 */
	@PageScope
	public String workEndTimeMinuteDisp;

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

	/**
	 * 比率
	 */
	@PageScope
	public String goodsGroupKyakusuRateDsp;

/*----------------------------------------------*/
/* 画面保持項目									*/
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
/* 画面制御項目									*/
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
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02183;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02183;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02183;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02183;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02183;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum02183;

	/**
	 １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02183;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02183Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02183Index;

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
	private static final String PAGE_ID = "hmma_hmma021_hmma02183";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02183Logic hmma02183Logic;

	/**
	 * 販促ユーザグループに関する共通ロジック
	 */
	public transient HmHaUserGroupLogic hmHaUserGroupLogic;

	/**
	 * 施術時間測定タイマー機能の有無の保持
	 */
	@PageScope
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

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//対応可能人数0のスタッフは非表示
		if (this.capacity0NonDisplayFlg == null) {
			this.capacity0NonDisplayFlg = true;
		}

		//店舗グループセット
		this.initTenpoGroup(true);

		//日付が設定されていない場合設定
		if(this.kijyunDate == null){
			this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), -1);
		}

		//曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		//販促ユーザグループリストを取得
		this.schHaUserGrpCdItems = this.hmHaUserGroupLogic.getHaUserGrpList( this.hansokuUserDto.getCompanyCd() );
		//無所属の販促ユーザーグループを追加
		this.schHaUserGrpCdItems
			.add(new FormListDto(HmConst.TANGROUP_MUSYOZOKU_LABEL,HmConst.TANGROUP_MUSYOZOKU_VALUE));
		//過去の販促ユーザーグループを追加
		this.schHaUserGrpCdItems.add(new FormListDto(HmConst.TANGROUP_OB_LABEL,HmConst.TANGROUP_OB_VALUE));

		//販促ユーザー名カットサイズセット
		this.cutHaUserNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02183.huName.cutsize");

		//店舗数・営業店舗数設定
		this.setTenpoCnt();

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma02183Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class<?> prerender(){

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit02183Items)
			this.pageLimit02183Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//カレンダー日付選択時処理
		if( true == this.calendarSelected ) {
			this.doSelectOpenDate();

		//表示件数リスト選択時処理
		} else if( true == this.listSelected ){
			this.doCreate();

		} else {

			//売上実績集計表作成
			this.createHikaku(false);
		}

		this.calendarSelected = false;
		this.listSelected = false;

		return null;
	}

	/**
	 * 売上実績集計表作成
	 */
	public void createHikaku(final boolean initPageFlg){

		//this.realTimeSummaryFlg = this.hmma02183Logic.isRealTimeSummary(this.hansokuUserDto.getCompanyCd(), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"));

		//未集計データの有無を確認
		if (hmma02183Logic.isNoExecuteWebSalesDailySummary(this.hansokuUserDto.getCompanyCd())) {

    		// 売上計上日
    		Timestamp jissekiDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(this.kijyunDate), "HOUR");

    	    List<OfficeDto> officeDtoList = this.hmma02183Logic.getOfficeDtoList(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup));
    	    for (OfficeDto officeDto : officeDtoList) {
    	    	this.salesUnattended = this.hmma02183Logic.isSalesUnattended(this.hansokuUserDto.getCompanyCd(), officeDto.getOfficeCd(), GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), this.hansokuUserDto.getHaUserId());
    	    	if (this.salesUnattended) {
    	    		break;
    	    	}
    	    }
    	    officeDtoList = null;
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02183Logic.selectDailyHikakuCnt(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), GrDate.dateToTimestamp(this.kijyunDate), this.schHaUserGrpCd,
				this.capacity0NonDisplayFlg);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品グループを取得する
		this.goodsGroupItems = this.hmma02183Logic.selectGoodsGroupList(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup));

		//売上実績集計表取得
		this.srthItems = this.hmma02183Logic.selectDailyHikaku(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), GrDate.dateToTimestamp(this.kijyunDate), this.cutHaUserNameSize,
				this.schHaUserGrpCd, this.capacity0NonDisplayFlg, this.getHansokuUserDto().getHaUserId(),
				this.dispCntFrom, this.dispCntTo, this.dispZeinuki);

		if (this.srthItems != null) {
			// 使用割引券(商品)
			this.dtGoodsTitleItems = this.hmma02183Logic.salesResultsTantouHikakuDao.selectDiscountTicketList(this.hansokuUserDto.getCompanyCd(), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), HmConst.DISCOUNT_TICKET_SYU_BY_GOODS);
			// 使用割引券(合計)
			this.dtTotalTitleItems = this.hmma02183Logic.salesResultsTantouHikakuDao.selectDiscountTicketList(this.hansokuUserDto.getCompanyCd(), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL);
			// 割引券 商品割引名称リスト
			this.hmma02183Logic.getDiscountTicketList(this.hansokuUserDto.getCompanyCd(), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), this.srthItems, this.dtGoodsTitleItems, this.dtTotalTitleItems, this.hmma02183Logic.salesResultsTantouHikakuDao,this.dispZeinuki);
		}
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02183 == null ? 0 : this.page02183;
		this.clkPrevFlg = this.clkPrevFlg02183 == null ? false : this.clkPrevFlg02183;
		this.clkNextFlg = this.clkNextFlg02183 == null ? false : this.clkNextFlg02183;
		this.clkLastFlg = this.clkLastFlg02183 == null ? false : this.clkLastFlg02183;
		this.lastPageNum = this.lastPageNum02183 == null ? 0 : this.lastPageNum02183;

		this.page02183 = null;
		this.clkPrevFlg02183 = null;
		this.clkNextFlg02183 = null;
		this.clkLastFlg02183 = null;
		this.lastPageNum02183 = null;
	}

	/**
	 * CSVエクスポート
	 *
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		//全件取得
		List<SalesResultsTantouHikakuDto> exList = this.hmma02183Logic.selectDailyHikaku(
				this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup),
				GrDate.dateToTimestamp(this.kijyunDate), this.cutHaUserNameSize, this.schHaUserGrpCd,
				this.capacity0NonDisplayFlg, this.getHansokuUserDto().getHaUserId(), null, null, this.dispZeinuki);

		List<DiscountTicketDto> goodsTitleItems = null;
		List<DiscountTicketDto> totalTitleItems = null;
		if (exList != null) {
			// 使用割引券(商品)
			goodsTitleItems = this.hmma02183Logic.salesResultsTantouHikakuDao.selectDiscountTicketList(this.hansokuUserDto.getCompanyCd(), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), HmConst.DISCOUNT_TICKET_SYU_BY_GOODS);
			// 使用割引券(合計)
			totalTitleItems = this.hmma02183Logic.salesResultsTantouHikakuDao.selectDiscountTicketList(this.hansokuUserDto.getCompanyCd(), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL);
			// 割引券 商品割引名称リスト
			this.hmma02183Logic.getDiscountTicketList(this.hansokuUserDto.getCompanyCd(), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), exList, this.dtGoodsTitleItems, this.dtTotalTitleItems, this.hmma02183Logic.salesResultsTantouHikakuDao,this.dispZeinuki);
		}

		this.exportTantouSalesCSV(this.tmpFolder, exList, false, goodsTitleItems, totalTitleItems, this.goodsGroupItems);
	}

	/**
	 * 店舗数・営業店舗数設定
	 */
	public void setTenpoCnt(){
		this.tenpoCnt = this.hmma02183Logic.selectTenpoCnt(Integer.valueOf(this.schTenpoGroup));
		this.openTenpoCnt = this.tenpoCnt
				- this.hmma02183Logic.selectHolidayTenpoCnt(this.hansokuUserDto.getCompanyCd(),
						Integer.valueOf(this.schTenpoGroup), GrDate.dateToTimestamp(this.kijyunDate));
		return;
	}

	/**
	 * 日付選択（カレンダー変更時）
	 *
	 * @return
	 */
	private void doSelectOpenDate(){

		//曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		//曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		//年、月設定（月間売上実績に戻った時用）
		this.year = Integer.valueOf(GrDate.dateToStr(this.kijyunDate,"yyyy"));
		this.month = Integer.valueOf(GrDate.dateToStr(this.kijyunDate,"MM"));

		//売上実績集計表作成
		this.createHikaku(true);

		//店舗数・営業店舗数設定
		this.setTenpoCnt();

	}

	/**
	 * 表作成（店舗変更時）
	 *
	 * @return
	 */
	private void doCreate(){

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		//売上実績集計表作成
		this.createHikaku(true);

		//店舗数・営業店舗数設定
		this.setTenpoCnt();

	}

	/**
	 * フラグにより対応可能人数0のスタッフは非表示
	 *
	 * @return
	 */
	public Class<?> doCapacity0NonDisplay(){

		//売上実績集計表作成
		this.createHikaku(true);

		//店舗数・営業店舗数設定
		this.setTenpoCnt();

		return null;
	}

	/**
	 * 売上実績担当別－月別 画面遷移
	 *
	 * @return
	 */
	public Class<?> doHmma02182(){
		//売上実績担当別－月別 画面に遷移
		return Hmma02182Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02183 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02183;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02183;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02183 = pageLimit;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMN用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout(){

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
	 *
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP
				: HmConst.CLASS_ICO_GROUP;
	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma02183Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('02183','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage021('02183','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('02183','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage021('02183','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('02183','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('02183','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 *
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02183Form:pageLimit02183Items:" + this.pageLimit02183Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit02183Items.get(this.pageLimit02183Index);

		this.pageLimit02183 = formListDto.getValue();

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

		FormListDto formListDto = this.pageLimit02183Items.get(this.pageLimit02183Index);

		if (null == this.pageLimit02183) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit02183) == Integer.parseInt( formListDto.getValue() ) ) {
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


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		this.kijyunDate = GrDate.addDate(this.kijyunDate, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.kijyunDate = GrDate.addDate(this.kijyunDate, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

		if(this.selMinDate == null || GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMMDD)) <= 0){
			return false;
		}else{
			return true;
		}

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		if(GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD)) >= 0){
			return false;
		}else{
			return true;
		}

	}

	/**
	 * 施術時間測定タイマー機能の有無
	 * onであれば項目追加表示
	 * @return 表示切替
	 */
	public boolean isMeasureTimeMode() {
		if (null == this.measureTimeModeValue) {
			String mtmValue = this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, "measure.time.mode");
			this.measureTimeModeValue = mtmValue != null ? mtmValue : HmConst.PARAM_OFF;
		}
		 if(this.measureTimeModeValue != null &&  HmConst.PARAM_ON.equals(this.measureTimeModeValue)){
			 return true;
		 }else{
			 return false;
		 }
	}
}
