/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma030;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.hm.dto.PosPortalCommentDisplayDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.util.GrDate;
import net.arnx.jsonic.JSON;

import org.apache.commons.lang.ArrayUtils;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * POSポータル
 * @author shirokawa
 */
public class Hmma03000Page extends Hmma030Page {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 分析月
	 */
	@PageScope
	@Required
	@TimestampConverter(pattern="yyyy/M")
	public Timestamp analyzeMonth;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 最終同期日
	 */
	@PageScope
	public String posSyncDate;

	/**
	 * 表示コメント
	 */
	@PageScope
	public List<PosPortalCommentDisplayDto> ppcdItems;

	/**
	 * 月のグラフのデータ
	 */
	@PageScope
	public String salesGraphDataMonth;
	/**
	 * 年のグラフのデータ
	 */
	@PageScope
	public String salesGraphDataYear;
	/**
	 * グラフの選択した日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp selectGraphTimestamp;

	/**
	 * 商品グループ別グラフのデータ（全て）
	 */
	@PageScope
	public String goodsGroupSalesPieGraphDataAll;
	/**
	 * 商品グループ別グラフのデータ（男）
	 */
	@PageScope
	public String goodsGroupSalesPieGraphDataMan;
	/**
	 * 商品グループ別グラフのデータ（女）
	 */
	@PageScope
	public String goodsGroupSalesPieGraphDataWoman;

	/**
	 * 商品別グラフのデータ（全て）
	 */
	@PageScope
	public String goodsSalesPieGraphDataAll;
	/**
	 * 商品別グラフのデータ（男）
	 */
	@PageScope
	public String goodsSalesPieGraphDataMan;
	/**
	 * 商品別グラフのデータ（女）
	 */
	@PageScope
	public String goodsSalesPieGraphDataWoman;

	/**
	 * 今月 売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long thisMonthSalTotal;
	/**
	 * 今月 入客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer thisMonthSalHeadCount;
	/**
	 * 今月 客単価
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public BigDecimal thisMonthSalTotalPerHeadCnt;
	/**
	 * 今月 目標達成率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0")
	public BigDecimal thisMonthAchievement;

	/**
	 * 先月 売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long lastMonthSalTotal;
	/**
	 * 先月 入客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer lastMonthSalHeadCount;
	/**
	 * 先月 客単価
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public BigDecimal lastMonthSalTotalPerHeadCnt;
	/**
	 * 先月 目標達成率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0")
	public BigDecimal lastMonthAchievement;

	/**
	 * 昨日 売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long yesterdaySalTotal;
	/**
	 * 昨日 入客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer yesterdaySalHeadCount;

	/**
	 * ニュースレターリスト
	 */
	@PageScope
	public List<NewsLetterDto> newsletterItems;
	/**
	 * ニュースレターインデックス
	 */
	@PageScope
	public Integer newsletterIndex;
	/**
	 * タイトル
	 */
	@PageScope
	public String nlTitle;
	/**
	 * RFMグループコード
	 */
	@PageScope
	public Integer rfgCd;
	/**
	 * 配信日時-時
	 */
	@PageScope
	@NumberConverter(pattern="00")
	public String nlSendHour;
	/**
	 * 配信日時-分
	 */
	@PageScope
	@NumberConverter(pattern="00")
	public String nlSendMin;
	/**
	 * 配信日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp nlSendDate;

	/**
	 * 予約リスト
	 */
	@PageScope
	public List<ReservationDto> reservationItems;
	/**
	 * 開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationStartTime;
	/**
	 * 終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationEndTime;
	/**
	 * 担当者名
	 */
	@PageScope
	public String tantouName;
	/**
	 * 担当者性別
	 */
	@PageScope
	public String tantouSex;

	/**
	 * 店舗売上ランキング
	 */
	@PageScope
	public List<SalesRankingDto> tenpoRankingItems;
	/**
	 * 担当別売上ランキング
	 */
	@PageScope
	public List<SalesRankingDto> haUserRankingItems;
	/**
	 * 順位（今回）
	 */
	@PageScope
	public Integer nowRank;
	/**
	 * 売上合計（今回）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long nowSalSaleProceeds;
	/**
	 * 売上合計（前回）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long previousSalSaleProceeds;
	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String tenpoGroupName;
	/**
	 * ユーザ名
	 */
	@PageScope
	public String haUserName;
	/**
	 * 順位変動
	 */
	@PageScope
	public int rankFluctuation;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 単独店舗フラグ
	 */
	@PageScope
	public boolean tenpoGroupKbnOneFlg;

	/**
	 * 店舗売上ランキング表示可否
	 */
	@PageScope
	public boolean tenpoRankingDisp;

	/**
	 * 売上管理-閲覧権限
	 */
	@PageScope
	public boolean uriageReadAuthFlg;
	/**
	 * 目標管理-利用権限
	 */
	@PageScope
	public boolean objectivesUseAuthFlg;
	/**
	 * 営業分析-閲覧権限
	 */
	@PageScope
	public boolean analyzeUseAuthFlg;
	/**
	 * 商品管理-閲覧権限
	 */
	@PageScope
	public boolean goodsReadAuthFlg;
	/**
	 * 商品管理-追加・編集・削除権限
	 */
	@PageScope
	public boolean goodsEditAuthFlg;
	/**
	 * マスタメンテ-利用権限
	 */
	@PageScope
	public boolean menteUseAuthFlg;
	/**
	 * マスタメンテ-営業管理権限
	 */
	@PageScope
	public boolean menteEigyoAuthFlg;
	/**
	 * マスタメンテ-POSレジ設定権限
	 */
	@PageScope
	public boolean mentePosRegAuthFlg;
	/**
	 * ご要望利用権限
	 */
	@PageScope
	public boolean demandUseAuthFlg;

	/**
	 * 今月フラグ
	 */
	@PageScope
	public boolean thisMonthFlag;

	/**
	 * 選択可能な最初の月
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/M")
	public Timestamp firstMonth;

	/**
	 * 選択可能な最後の月（今月）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/M")
	public Timestamp lastMonth;

	/**
	 * 営業分析の契約有無
	 */
	@PageScope
	public boolean businessAnalyzeFlg;

	/**
	 * 有効機能
	 */
	@PageScope
	public String[] appFunctionCds;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma030_hmma03000";

	/**
	 * 画面ロジック
	 */
	public transient Hmma03000Logic hmma03000Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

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

		//店舗グループセット
		this.initTenpoGroup(true);

		this.firstMonth = this.hmma03000Logic.getFirstMonth(this.getHansokuUserDto().getCompanyCd());
		this.lastMonth = GrDate.getSysTimestamp();

		//分析日付設定
		if(this.analyzeMonth == null)this.analyzeMonth = GrDate.getSysTimestamp();

		//営業分析の契約有無
		businessAnalyzeFlg = hmma03000Logic.isContractAble(this.getHansokuUserDto().getCompanyCd(), HmConst.SERVICE_CD_ANALYZE);

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma03000Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender(){

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			return null;
		}

		//権限設定
		this.setAuthority();

		//店舗グループ名設定
		this.setTenpoGroupName();

		//今日フラグ設定
		this.thisMonthFlag = GrDate.timestampToStr(this.analyzeMonth,HmConst.FORMAT_YYYYMM).equals(GrDate.timestampToStr(GrDate.getSysTimestamp(),HmConst.FORMAT_YYYYMM));

		//表示コメント取得
		this.ppcdItems = new ArrayList<PosPortalCommentDisplayDto>();
		if(this.thisMonthFlag){
			//今月を選択している時は通常コメントを表示
			this.ppcdItems.add(this.hmma03000Logic.selectPosPortalCommentDisplay(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup)));
		}else{
			//今月以外は過去日のコメントを表示
			this.ppcdItems.add(this.hmma03000Logic.getPosPortalCommentDisplayDate(this.analyzeDate()));
		}

		//先月、今月、昨日の売上設定
		this.setSales();

		//年のグラフ用の売上設定
		this.salesGraphDataYear = JSON.encode(this.hmma03000Logic.selectSalesGraphYear(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup),this.analyzeDate()));
		//月のグラフ用の売上
		this.salesGraphDataMonth = JSON.encode(this.hmma03000Logic.selectSalesGraphMonth(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup),this.analyzeDate()));

		//商品グループ別売上の円グラフ用のデータ（全体）
		this.goodsGroupSalesPieGraphDataAll = JSON.encode(this.hmma03000Logic.selectGoodsGroupSalesPieGraph(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup),null,this.analyzeDate()));
		//商品グループ別売上の円グラフ用のデータ（男性）
		this.goodsGroupSalesPieGraphDataMan = JSON.encode(this.hmma03000Logic.selectGoodsGroupSalesPieGraph(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup),HmConst.SEX_MAN,this.analyzeDate()));
		//商品グループ別売上の円グラフ用のデータ（女性）
		this.goodsGroupSalesPieGraphDataWoman = JSON.encode(this.hmma03000Logic.selectGoodsGroupSalesPieGraph(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup),HmConst.SEX_WOMAN,this.analyzeDate()));

		//商品別売上の円グラフ用のデータ（全体）
		this.goodsSalesPieGraphDataAll = JSON.encode(this.hmma03000Logic.selectGoodsSalesPieGraph(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup),null,this.analyzeDate()));
		//商品別売上の円グラフ用のデータ（男性）
		this.goodsSalesPieGraphDataMan = JSON.encode(this.hmma03000Logic.selectGoodsSalesPieGraph(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup),HmConst.SEX_MAN,this.analyzeDate()));
		//商品別売上の円グラフ用のデータ（女性）
		this.goodsSalesPieGraphDataWoman = JSON.encode(this.hmma03000Logic.selectGoodsSalesPieGraph(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup),HmConst.SEX_WOMAN,this.analyzeDate()));

		//ニュースレター取得（今月の場合だけ）
		if(this.thisMonthFlag)this.newsletterItems = this.hmma03000Logic.selectNewsLetter(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup));

		//2店舗以上有る時、店舗売上ランキング表示する　1店舗以下の時、店舗売上ランキング表示しない
		this.tenpoRankingDisp = (this.hmma03000Logic.selectOfficeCnt(this.getHansokuUserDto().getCompanyCd()) > 1);
		//店舗売上ランキング取得
		if(this.tenpoRankingDisp)this.tenpoRankingItems = this.hmma03000Logic.selectTenpoRanking(this.getHansokuUserDto().getCompanyCd(),this.analyzeDate());

		//担当別売上ランキング取得
		this.haUserRankingItems = this.hmma03000Logic.selectHaUserRanking(this.getHansokuUserDto().getCompanyCd(),this.analyzeDate());

		//単独店舗フラグ設定
		this.tenpoGroupKbnOneFlg = HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn);

		//単独店舗の時の処理
		if(this.tenpoGroupKbnOneFlg){
			//選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

			//最終同期日取得
			Timestamp posSybcDateTime = this.hmma03000Logic.selectPosSyncDate(this.getHansokuUserDto().getCompanyCd(),officeCd);
			if(posSybcDateTime != null)this.posSyncDate = GrDate.timestampToStr(posSybcDateTime,"yyyy/M/d HH:mm:ss");
			else this.posSyncDate = "-";

			//予約状況取得（今月の場合だけ）
			if(this.thisMonthFlag)this.reservationItems = this.hmma03000Logic.selectReservation(this.getHansokuUserDto().getCompanyCd(),officeCd);
		}

		return null;
	}

	/**
	 * 店舗グループ変更処理
	 * @return
	 */
	public Class doTenpoGroupChange() {
		return null;
	}

	/**
	 * 日付選択処理
	 * @return
	 */
	public Class doAnalyze(){
		return null;
	}

	/**
	 * 先月、今月、昨日の売上設定
	 */
	private void setSales(){
		//今月、先月、昨日の売上取得
		List<SalesPortalDto> spList = this.hmma03000Logic.selectSalesPortal(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup),this.analyzeDate());

		//今月の売上取得
		SalesPortalDto thisMonthDto = spList.get(0);
		//今月の売上設定
		this.thisMonthSalTotal = thisMonthDto.getSalSaleProceeds();
		//今月の入客数設定
		this.thisMonthSalHeadCount = thisMonthDto.getSalHeadCount();
		//今月の客単価設定
		if(thisMonthDto.getSalHeadCount() != 0){
			this.thisMonthSalTotalPerHeadCnt = new BigDecimal(thisMonthDto.getSalSaleProceeds()).divide(new BigDecimal(thisMonthDto.getSalHeadCount()), 0, BigDecimal.ROUND_HALF_UP);
		}else{
			this.thisMonthSalTotalPerHeadCnt = new BigDecimal(0);
		}
		//今月の目標達成率設定
		if(thisMonthDto.getObjectives() != 0){
			this.thisMonthAchievement = new BigDecimal(thisMonthDto.getSalSaleProceeds()).multiply(new BigDecimal(100)).divide(new BigDecimal(thisMonthDto.getObjectives()),1,BigDecimal.ROUND_HALF_UP);
		}else{
			this.thisMonthAchievement = new BigDecimal(0);
		}

		//先月の売上取得
		SalesPortalDto lastMonthDto = spList.get(1);
		//先月の売上設定
		this.lastMonthSalTotal = lastMonthDto.getSalSaleProceeds();
		//先月の入客数設定
		this.lastMonthSalHeadCount = lastMonthDto.getSalHeadCount();
		//先月の客単価設定
		if(lastMonthDto.getSalHeadCount() != 0){
			this.lastMonthSalTotalPerHeadCnt = new BigDecimal(lastMonthDto.getSalSaleProceeds()).divide(new BigDecimal(lastMonthDto.getSalHeadCount()), 0, BigDecimal.ROUND_HALF_UP);
		}else{
			this.lastMonthSalTotalPerHeadCnt = new BigDecimal(0);
		}
		//先月の目標達成率設定
		if(lastMonthDto.getObjectives() != 0){
			this.lastMonthAchievement = new BigDecimal(lastMonthDto.getSalSaleProceeds()).multiply(new BigDecimal(100)).divide(new BigDecimal(lastMonthDto.getObjectives()),1,BigDecimal.ROUND_HALF_UP);
		}else{
			this.lastMonthAchievement = new BigDecimal(0);
		}

		//昨日の売上取得
		SalesPortalDto yesterdayDto = spList.get(2);
		//昨日の売上設定
		this.yesterdaySalTotal = yesterdayDto.getSalSaleProceeds();
		//昨日の入客数設定
		this.yesterdaySalHeadCount = yesterdayDto.getSalHeadCount();

	}

	/**
	 * 分析日付取得
	 * @return
	 */
	private Timestamp analyzeDate(){
		//今月の時今日、過去の時、その月の月末
		return this.thisMonthFlag ? GrDate.getSysTimestamp() : GrDate.endMonth(this.analyzeMonth);
	}

	/**
	 * マスコットの行動のリンク
	 * @return
	 */
	public Class doMascotAction(){
		Integer commentGroup = this.ppcdItems.get(0).getPosPortalCommentGroup();
		Integer commentCd = this.ppcdItems.get(0).getPosPortalCommentCd();

		//売上
		if(commentGroup == 1){
			//今日の曜日が最高曜日 or 今日の曜日が最低曜日
			if(commentCd == 11 || commentCd == 12){
				//会計別売上（曜日別）に遷移
				Date date = GrDate.addMonth(GrDate.getSysDate(),-1);
				this.nextSalesStartEnd(
						HMMA02109,
						this.schTenpoGroup,
						GrDate.changeDate(Integer.valueOf(GrDate.dateToStr(date,"yyyy")),Integer.valueOf(GrDate.dateToStr(date,"MM")),1),
						GrDate.getSysDate()
						);
				return Hmma03001Page.class;
			}
			//商品別最下位商品（今月） or 商品別最上位商品（今月）
			else if(commentCd == 13 || commentCd == 14){
				//商品別売上に遷移
				this.nextSalesMonth(
						HMMA02115,
						this.schTenpoGroup,
						GrDate.getNowYear(),
						GrDate.getNowMonth()
						);
				return Hmma03001Page.class;
			}
			//担当者別最上位（今月）
			else if(commentCd == 15){
				//担当別売上に遷移
				this.nextSalesMonth(
						HMMA02182,
						this.schTenpoGroup,
						GrDate.getNowYear(),
						GrDate.getNowMonth()
						);
				return Hmma03001Page.class;
			}
		}
		//レコメンド
		else if(commentGroup == 2){
			//客層毎の最高売上
			if(commentCd == 1){
				//レコメンド分析に遷移
				this.nextAnalyze(
						HMMA02203,
						this.schTenpoGroup,
						GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMM + "/01"), HmConst.FORMAT_YYYYMMDD),
						GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMMDD), HmConst.FORMAT_YYYYMMDD)
						);
				return Hmma03001Page.class;
			}
		}
		//目標1
		else if(commentGroup == 3){
			//今月100％以上 or 今月95～99.9％
			if(commentCd == 1 || commentCd == 2){
				//今月の予算実績に遷移
				this.nextSalesMonth(
						HMMA02180,
						this.schTenpoGroup,
						GrDate.getNowYear(),
						GrDate.getNowMonth()
						);
				return Hmma03001Page.class;
			}
			//今月未設定（単独店舗）
			else if(commentCd == 3){
				//目標に遷移
				this.nextPage = HMMA02700;
				this.nextSchTenpoGroup = this.schTenpoGroup;
				return Hmma03001Page.class;
			}
		}
		//目標2
		else if(commentGroup == 4){
			//前月100％以上 or 前月95～99.9％
			if(commentCd == 1 || commentCd == 2){
				//前月の予算実績に遷移
				Date date = GrDate.addMonth(GrDate.getSysDate(),-1);
				this.nextSalesMonth(
						HMMA02180,
						this.schTenpoGroup,
						Integer.valueOf(GrDate.dateToStr(date,"yyyy")),
						Integer.valueOf(GrDate.dateToStr(date,"MM"))
						);
				return Hmma03001Page.class;
			}
		}
		//予約
		else if(commentGroup == 5){
			//予約の埋まり率が70％以上
			if(commentCd == 1){
				//予約確認へ遷移
				this.nextReservation(
						HMMA02800,
						this.schTenpoGroup,
						GrDate.getSysTimestamp()
						);
				return Hmma03001Page.class;
			}
		}
		return null;
	}

	/**
	 * グラフの月選択時の会計別売上（日別）画面へ移動
	 * @return
	 */
	public Class doSelectGraphMonth(){
		if(this.selectGraphTimestamp == null)return null;
		this.nextSalesMonth(
				HMMA02105,
				this.schTenpoGroup,
				Integer.valueOf(GrDate.timestampToStr(this.selectGraphTimestamp,"yyyy")),
				Integer.valueOf(GrDate.timestampToStr(this.selectGraphTimestamp,"MM"))
				);
		return Hmma03001Page.class;
	}
	/**
	 * グラフの日選択時の会計別売上（時間別）画面へ移動
	 * @return
	 */
	public Class doSelectGraphDay() throws ParseException{
		if(this.selectGraphTimestamp == null)return null;
		Date kijyunDate = GrDate.timestampToDate(this.selectGraphTimestamp);
		this.nextSalesDay(
				HMMA02103,
				this.schTenpoGroup,
				kijyunDate
				);
		return Hmma03001Page.class;
	}

	/**
	 * 会計別別予算実績（日別）へ移動
	 * @return
	 */
	public Class doGoodsGroup(){
		this.nextSalesMonth(
				HMMA02180,
				this.schTenpoGroup,
				Integer.valueOf(GrDate.timestampToStr(this.analyzeDate(),"yyyy")),
				Integer.valueOf(GrDate.timestampToStr(this.analyzeDate(),"MM"))
				);
		return Hmma03001Page.class;
	}
	/**
	 * 商品別売上（日別）へ移動
	 * @return
	 */
	public Class doGoods(){
		this.nextSalesMonth(
				HMMA02115,
				this.schTenpoGroup,
				Integer.valueOf(GrDate.timestampToStr(this.analyzeDate(),"yyyy")),
				Integer.valueOf(GrDate.timestampToStr(this.analyzeDate(),"MM"))
				);
		return Hmma03001Page.class;
	}

	/**
	 * ニュースレター詳細へ移動
	 * @return
	 */
	public Class doNewsLetter(){
		NewsLetterDto nlDto = this.newsletterItems.get(this.newsletterIndex);
		this.nextNewsLetter(
				HMMA02611,
				nlDto.getTenpoGroupNo().toString(),
				nlDto,
				nlDto.getRfgCd()
				);
		return Hmma03001Page.class;
	}
	/**
	 * ニュースレター編集へ移動
	 * @return
	 */
	public Class doNewsLetterEdit(){
		NewsLetterDto nlDto = this.newsletterItems.get(this.newsletterIndex);
		this.nextNewsLetter(
				HMMA02609,
				nlDto.getTenpoGroupNo().toString(),
				nlDto,
				nlDto.getRfgCd()
				);
		return Hmma03001Page.class;
	}

	/**
	 * 予約確認画面へ移動
	 * @return
	 */
	public Class doReservationMove() {
		Timestamp openDate;
		if(this.reservationItems != null &&
				this.reservationItems.size() != 0 &&
				this.reservationItems.get(0) != null &&
				this.reservationItems.get(0).getReservationDate() != null){
			openDate = this.reservationItems.get(0).getReservationDate();
		}else{
			openDate = GrDate.getSysTimestamp();
		}
		this.nextReservation(
				HMMA02800,
				this.schTenpoGroup,
				openDate
				);
		return Hmma03001Page.class;
	}

	/**
	 * 店舗別予算実績（月別）画面へ移動
	 * @return
	 */
	public Class doTenpo(){
		this.nextSalesMonth(
				HMMA021A1,
				this.schTenpoGroup,
				Integer.valueOf(GrDate.timestampToStr(this.analyzeDate(),"yyyy")),
				Integer.valueOf(GrDate.timestampToStr(this.analyzeDate(),"MM"))
				);
		this.nextGroupFlg = false;
		return Hmma03001Page.class;
	}
	/**
	 * 担当別予算実績（日別）画面へ移動
	 * @return
	 */
	public Class doHaUser(){
		this.nextSalesMonth(
				HMMA02182,
				this.schTenpoGroup,
				Integer.valueOf(GrDate.timestampToStr(this.analyzeDate(),"yyyy")),
				Integer.valueOf(GrDate.timestampToStr(this.analyzeDate(),"MM"))
				);
		return Hmma03001Page.class;
	}

	/**
	 * 売上管理メニュー画面へ移動
	 * @return
	 */
	public Class doHmma02100(){
		this.nextPage = HMMA02100;
		return Hmma03001Page.class;
	}
	/**
	 * 会計別売上（日別）画面へ移動
	 * @return
	 */
	public Class doHmma02105(){
		this.nextSalesMonth(
				HMMA02105,
				this.schTenpoGroup,
				GrDate.getNowYear(),
				GrDate.getNowMonth()
				);
		return Hmma03001Page.class;
	}
	/**
	 * 会計別売上（月別）画面へ移動
	 * @return
	 */
	public Class doHmma02107(){
		this.nextSalesAccountingPeriod(
				HMMA02107,
				this.schTenpoGroup,
				this.hmma03000Logic.getNowAccountingPeriod(this.getHansokuUserDto().getCompanyCd()));
		return Hmma03001Page.class;
	}
	/**
	 * 担当者別売上（日別）画面へ移動
	 * @return
	 */
	public Class doHmma02125(){
		this.nextSalesMonth(
				HMMA02125,
				this.schTenpoGroup,
				GrDate.getNowYear(),
				GrDate.getNowMonth()
				);
		return Hmma03001Page.class;
	}
	/**
	 * 商品別売上（日別）画面へ移動
	 * @return
	 */
	public Class doHmma02115(){
		this.nextSalesMonth(
				HMMA02115,
				this.schTenpoGroup,
				GrDate.getNowYear(),
				GrDate.getNowMonth()
				);
		return Hmma03001Page.class;
	}
	/**
	 * 目標管理画面へ移動
	 * @return
	 */
	public Class doHmma02700(){
		this.nextPage = HMMA02700;
		this.nextSchTenpoGroup = this.schTenpoGroup;
		return Hmma03001Page.class;
	}
	/**
	 * 営業分析メニュー画面へ移動
	 * @return
	 */
	public Class doHmma02200(){
		this.nextAnalyze(
				HMMA02200,
				this.schTenpoGroup,
				GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMM + "/01"), HmConst.FORMAT_YYYYMMDD),
				GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMMDD), HmConst.FORMAT_YYYYMMDD)
				);
		return Hmma03001Page.class;
	}
	/**
	 * 売上動向分析画面へ移動
	 * @return
	 */
	public Class doHmma02219(){
		this.nextAnalyze(
				HMMA02219,
				this.schTenpoGroup,
				GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMM + "/01"), HmConst.FORMAT_YYYYMMDD),
				GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMMDD), HmConst.FORMAT_YYYYMMDD)
				);
		return Hmma03001Page.class;
	}
	/**
	 * RF分析画面へ移動
	 * @return
	 */
	public Class doHmma02500(){
		this.nextAnalyze(
				HMMA02500,
				this.schTenpoGroup,
				GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMM + "/01"), HmConst.FORMAT_YYYYMMDD),
				GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMMDD), HmConst.FORMAT_YYYYMMDD)
				);
		return Hmma03001Page.class;
	}
	/**
	 * 再来店分析画面へ移動
	 * @return
	 */
	public Class doHmma02206(){
		this.nextAnalyze(
				HMMA02206,
				this.schTenpoGroup,
				GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMM + "/01"), HmConst.FORMAT_YYYYMMDD),
				GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMMDD), HmConst.FORMAT_YYYYMMDD)
				);
		return Hmma03001Page.class;
	}
	/**
	 * レコメンド分析画面へ移動
	 * @return
	 */
	public Class doHmma02203(){
		this.nextAnalyze(
				HMMA02203,
				this.schTenpoGroup,
				GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMM + "/01"), HmConst.FORMAT_YYYYMMDD),
				GrDate.strToTimestamp(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMMDD), HmConst.FORMAT_YYYYMMDD)
				);
		return Hmma03001Page.class;
	}
	/**
	 * 商品一覧画面へ移動
	 * @return
	 */
	public Class doHmma02400(){
		this.nextPage = HMMA02400;
		return Hmma03001Page.class;
	}
	/**
	 * 商品追加画面へ移動
	 * @return
	 */
	public Class doHmma02401(){
		this.nextPage = HMMA02401;
		return Hmma03001Page.class;
	}
	/**
	 * 商品グループ画面へ移動
	 * @return
	 */
	public Class doHmma02420(){
		this.nextPage = HMMA02420;
		return Hmma03001Page.class;
	}
	/**
	 * マスタメンテ画面へ移動
	 * @return
	 */
	public Class doHmma09000(){
		this.nextPage = HMMA09000;
		return Hmma03001Page.class;
	}
	/**
	 * 営業設定画面へ移動
	 * @return
	 */
	public Class doHmma09033(){
		this.nextPage = HMMA09033;
		return Hmma03001Page.class;
	}
	/**
	 * 天候設定画面へ移動
	 * @return
	 */
	public Class doHmma09035(){
		this.nextPage = HMMA09035;
		return Hmma03001Page.class;
	}
	/**
	 * ポイント設定画面へ移動
	 * @return
	 */
	public Class doHmma09044(){
		this.nextPage = HMMA09044;
		return Hmma03001Page.class;
	}
	/**
	 * 会員募集設定画面へ移動
	 * @return
	 */
	public Class doHmma09049(){
		this.nextPage = HMMA09049;
		return Hmma03001Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.uriageReadAuthFlg = this.hmmaCommonLogic.isUserServicePart(this.getHansokuUserDto().getHaUserId(),this.getHansokuUserDto().getCompanyCd(),HmConst.SERVICE_CD_URIAGE,HmConst.FUNC_CD_URIAGE_READ);
		this.objectivesUseAuthFlg = this.hmmaCommonLogic.isUserServicePart(this.getHansokuUserDto().getHaUserId(),this.getHansokuUserDto().getCompanyCd(),HmConst.SERVICE_CD_OBJECTIVES,HmConst.FUNC_CD_OBJECTIVES_USE);
		this.analyzeUseAuthFlg = this.hmmaCommonLogic.isUserServicePart(this.getHansokuUserDto().getHaUserId(),this.getHansokuUserDto().getCompanyCd(),HmConst.SERVICE_CD_ANALYZE, HmConst.FUNC_CD_ANALYZE_READ);
		this.goodsReadAuthFlg = this.hmmaCommonLogic.isUserServicePart(this.getHansokuUserDto().getHaUserId(),this.getHansokuUserDto().getCompanyCd(),HmConst.SERVICE_CD_GOODS,HmConst.FUNC_CD_GOODS_READ);
		this.goodsEditAuthFlg = this.hmmaCommonLogic.isUserServicePart(this.getHansokuUserDto().getHaUserId(),this.getHansokuUserDto().getCompanyCd(),HmConst.SERVICE_CD_GOODS,HmConst.FUNC_CD_GOODS_EDIT);
		this.menteEigyoAuthFlg = this.hmmaCommonLogic.isUserServicePart(this.getHansokuUserDto().getHaUserId(),this.getHansokuUserDto().getCompanyCd(),HmConst.SERVICE_CD_MENTE,HmConst.FUNC_CD_MENTE_EIGYO);
		this.mentePosRegAuthFlg = this.hmmaCommonLogic.isUserServicePart(this.getHansokuUserDto().getHaUserId(),this.getHansokuUserDto().getCompanyCd(),HmConst.SERVICE_CD_MENTE,HmConst.FUNC_CD_MENTE_POSREG);
		this.menteUseAuthFlg = false;
		if (this.menteEigyoAuthFlg || this.mentePosRegAuthFlg) {
			this.menteUseAuthFlg = true;
		}
		this.demandUseAuthFlg = true;
	}

	/**
	 * 売上管理（時間帯別）へ画面遷移の共通設定
	 * @param page
	 * @param schTenpoGroup
	 * @param kijyunDate
	 */
	private void nextSalesDay(String page,String schTenpoGroup,Date kijyunDate){
		this.nextPage = page;
		this.nextSchTenpoGroup = schTenpoGroup;
		this.nextKijyunDate = kijyunDate;
	}

	/**
	 * 売上管理（日別）へ画面遷移の共通設定
	 * @param page
	 * @param schTenpoGroup
	 * @param year
	 * @param month
	 */
	private void nextSalesMonth(String page,String schTenpoGroup,Integer year,Integer month){
		this.nextPage = page;
		this.nextSchTenpoGroup = schTenpoGroup;
		this.nextYear = year;
		this.nextMonth = month;
	}

	/**
	 * 売上管理（月別）へ画面遷移の共通設定
	 * @param page
	 * @param schTenpoGroup
	 * @param accountingPeriod
	 */
	private void nextSalesAccountingPeriod(String page,String schTenpoGroup,Integer accountingPeriod){
		this.nextPage = page;
		this.nextSchTenpoGroup = schTenpoGroup;
		this.nextAccountingPeriod = accountingPeriod;
	}

	/**
	 * 売上管理（曜日別・時間別）へ画面遷移の共通設定
	 * @param page
	 * @param schTenpoGroup
	 * @param kijyunDateStart
	 * @param kijyunDateEnd
	 */
	private void nextSalesStartEnd(String page,String schTenpoGroup,Date kijyunDateStart,Date kijyunDateEnd){
		this.nextPage = page;
		this.nextSchTenpoGroup = schTenpoGroup;
		this.nextKijyunDateStart = kijyunDateStart;
		this.nextKijyunDateEnd = kijyunDateEnd;
	}

	/**
	 * 営業分析へ画面遷移の共通設定
	 * @param page
	 * @param schTenpoGroup
	 * @param analyzeSta
	 * @param analyzeEnd
	 */
	private void nextAnalyze(String page,String schTenpoGroup,Timestamp analyzeSta,Timestamp analyzeEnd){
		this.nextPage = page;
		this.nextSchTenpoGroup = schTenpoGroup;
		this.nextAnalyzeSta = analyzeSta;
		this.nextAnalyzeEnd = analyzeEnd;
	}

	/**
	 * ニュースレターへ画面遷移の共通設定
	 * @param page
	 * @param schTenpoGroup
	 * @param nlDto
	 * @param rfgCd
	 */
	private void nextNewsLetter(String page,String schTenpoGroup,NewsLetterDto nlDto,Integer rfgCd){
		this.nextPage = page;
		this.nextSchTenpoGroup = schTenpoGroup;
		this.nextNlDto = nlDto;
		this.nextRfgCd = rfgCd;
	}

	/**
	 * 予約確認へ画面遷移の共通設定
	 * @param page
	 * @param schTenpoGroup
	 * @param openDate
	 */
	private void nextReservation(String page,String schTenpoGroup,Timestamp openDate){
		this.nextPage = page;
		this.nextSchTenpoGroup = schTenpoGroup;
		this.nextOpenDate = openDate;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean isTenpoGroup(){
		return !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn);
	}

	/**
	 * マスコット表示可否
	 * @return
	 */
	public boolean isMascotDisp(){
		return (this.ppcdItems != null && this.ppcdItems.size() > 0 && this.ppcdItems.get(0) != null);
	}

	/**
	 * マスコットのコメント
	 * @return
	 */
	public String getMascotComment(){
		if(this.ppcdItems != null && this.ppcdItems.size() > 0 && this.ppcdItems.get(0) != null)return this.ppcdItems.get(0).getPosPortalCommentBody();
		else return "";
	}

	/**
	 * マスコットのアクションの表示可否
	 * @return
	 */
	public boolean isActionDisp(){
		if(this.ppcdItems != null && this.ppcdItems.size() > 0 && this.ppcdItems.get(0) != null
				&& this.ppcdItems.get(0).getPpcdActionTitle() != null && !this.ppcdItems.get(0).getPpcdActionTitle().equals("") )return true;
		return false;
	}

	/**
	 * マスコットのアクション（表示名）
	 * @return
	 */
	public String getMascotAction(){
		if(this.ppcdItems != null && this.ppcdItems.size() > 0 && this.ppcdItems.get(0) != null
				&& this.ppcdItems.get(0).getPpcdActionTitle() != null && !this.ppcdItems.get(0).getPpcdActionTitle().equals("") )return this.ppcdItems.get(0).getPpcdActionTitle();
		return "";
	}

	/**
	 * ニュースレターが0件の時の表示切り替え
	 * @return
	 */
	public boolean isNewsletterDisp(){
		return (this.newsletterItems != null && this.newsletterItems.size() > 0);
	}

	/**
	 * 予約が0件の時の表示切り替え
	 * @return
	 */
	public boolean isReservationDisp(){
		return (this.reservationItems != null && this.reservationItems.size() > 0);
	}

	/**
	 * ランキングのカップの画像表示可否
	 * @return
	 */
	public boolean isRankImgDisp(){
		return this.nowRank == 1 || this.nowRank == 2 || this.nowRank == 3;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * マスコットのクラス
	 * @return
	 */
	public String getMascotStyleClass(){
		String ret = "hmma030Serihu ";
		if(this.ppcdItems != null && this.ppcdItems.size() > 0 && this.ppcdItems.get(0) != null)ret += this.ppcdItems.get(0).getPpcCssClass();
		return ret;
	}

	/**
	 * ニュースレターの顧客種別の画像
	 * @return
	 */
	public String getnlStateSrc(){
		if(this.rfgCd == 1)return "../../../img/hmma030/news_state01.png";
		else if(this.rfgCd == 2)return "../../../img/hmma030/news_state02.png";
		else if(this.rfgCd == 3)return "../../../img/hmma030/news_state03.png";
		else if(this.rfgCd == 4)return "../../../img/hmma030/news_state04.png";
		else if(this.rfgCd == 5)return "../../../img/hmma030/news_state05.png";
		else if(this.rfgCd == 6)return "../../../img/hmma030/news_state06.png";
		else if(this.rfgCd == 7)return "../../../img/hmma030/news_state07.png";
		else return "";
	}

	/**
	 * 予約の担当者のアイコン
	 * @return
	 */
	public String gettantouSexIconSrc(){
		if(HmConst.SEX_MAN.equals(this.tantouSex))return "../../../img/hmma/icon/e_man_s.png";
		else if(HmConst.SEX_WOMAN.equals(this.tantouSex))return "../../../img/hmma/icon/e_woman_s.png";
		else return "../../../img/hmma/icon/e_man_s.png";
	}

	/**
	 * ランキングの行のクラス
	 * @return
	 */
	public String getrankRowStyleClass(){
		if(this.nowRank == 1)return "rank1";
		else if(this.nowRank == 2)return "rank2";
		else if(this.nowRank == 3)return "rank3";
		else return "rank_etc";
	}

	/**
	 * ランキングの順位の画像
	 * @return
	 */
	public String getnowRankImgSrc(){
		if(this.nowRank == 1)return "../../../img/hmma030/rank01.png";
		else if(this.nowRank == 2)return "../../../img/hmma030/rank02.png";
		else if(this.nowRank == 3)return "../../../img/hmma030/rank03.png";
		else return "";
	}

	/**
	 * ランキング順位変動矢印
	 * @return
	 */
	public String getrankFluctuationImgSrc(){
		if(this.rankFluctuation == 0)return "../../../img/hmma/icon/same.png";
		else if(this.rankFluctuation > 0)return "../../../img/hmma/icon/up.png";
		else if(this.rankFluctuation < 0)return "../../../img/hmma/icon/down.png";
		else return "";
	}

	/**
	 * ポイント設定の有効
	 * @return
	 */
	public boolean isHmma09044able() {

		if (ArrayUtils.indexOf(appFunctionCds, HmConst.APP_FUNCTION_CTRL_POINT) >= 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 会員募集設定の有効
	 * @return
	 */
	public boolean isHmma09049able() {

		if (ArrayUtils.indexOf(appFunctionCds, HmConst.APP_FUNCTION_CTRL_KAIIN_BOSYU) >= 0) {
			return true;
		} else {
			return false;
		}
	}

}
