/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.lowagie.text.Font;

import au.com.bytecode.opencsv.CSVReader;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AccountingPeriodDao;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsSectionDao;
import jp.co.groony.hm.dao.HaUserAttendanceDao;
import jp.co.groony.hm.dao.HaUserGroupDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.SalesDailySummaryDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesExpDao;
import jp.co.groony.hm.dao.SalesReportTantouDao;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketGoodsDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketGoodsExpDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketTotalDto;
import jp.co.groony.hm.dto.SalesTechSellDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.logic.HmTenpoGroupLogic;
import jp.co.groony.hm.logic.SalesDailySummaryLogic;
import jp.co.groony.hm.logic.SeikyuToukeiSummaryLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 売上分析　スーパークラス
 * @author matuda
 *
 */
public class Hmma021Logic extends HmmaLogic {

	private static Logger clog = Logger.getLogger(Hmma021Logic.class);

	/**
	 * 店舗実績集計表Dao
	 */
	public TenpoJissekiDao tenpoJissekiDao;

	/**
	 * 表示する小数点以下桁数（PDF用）
	 */
	final protected int fraction = 1;

	/**
	 * 割り切れた場合の小数点以下桁数まで埋めるスペース文字（PDF用）
	 */
	final protected String space = "";

	/**
	 * カンマ付き表示可否（PDF用）
	 */
	final protected boolean comma = true;

	/**
	 * 日付時刻フォーマット文字列
	 */
	private static final String FORMAT_YYYYMMDDHHMM = "yyyyMMddHHmm";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 購入サービスTBL DAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 営業時間TBL DAO
	 */
	public ChangeDateTimeDao changeDateTimeDao;

	/**
	 * 販促ユーザグループDAO
	 */
	public HaUserGroupDao haUserGroupDao;

	/**
	 * 会計期間DAO
	 */
	public AccountingPeriodDao accountingPeriodDao;

	/**
	 * 休日TBL DAO
	 */
	public HolidayDao holidayDao;

	/**
	 * 売上明細TBL DAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 売上テーブル拡張DAO
	 */
	public SalesExpDao salesExpDao;

	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 販促ユーザーDAO（担当）
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 商品部門DAO
	 */
	public GoodsSectionDao goodsSectionDao;

	/* Add start n.shinki 年代マスタの設定 */
	/**
	 * 年代種別マスタDAO
	 */
	public ConsumerKbnDao consumerKbnDao;
	/* Add end n.shinki 年代マスタの設定 */

	public SalesDailySummaryDao salesDailySummaryDao;
	/**
	 * 売上集計一覧
	 */
	public SalesAddDao salesAddDao;

	/**
	 * 勤怠簿
	 */
	public HaUserAttendanceDao haUserAttendanceDao;

	/**
	 * 担当者ごと帳票
	 */
	public SalesReportTantouDao salesReportTantouDao;

	/**
	 * 店舗グループ用Dao
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 担当別売上実績Dao
	 */
	public SalesResultsTantouHikakuDao salesResultsTantouHikakuDao;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public HmTenpoGroupLogic hmTenpoGroupLogic;

	/**
	 * 販売数(合計)
	 */
	protected Long totalSadAmount;

	/**
	 * 来店組数(合計)
	 */
	protected Long totalSalGroupCount;

	/**
	 * 来店人数(合計)
	 */
	protected Long totalSalHeadCount;

	/**
	 * 新規(合計)
	 */
	protected Long totalSalFirstHeadCount;

	/**
	 * リピート(合計)
	 */
	protected Long totalSalRepeaterHeadCount;

	/**
	 * 指名数(合計)
	 */
	protected Long totalSalNominateCount;

	/**
	 * 客単価(合計)
	 */
	protected BigDecimal totalSalTotalPerHeadCnt;

	/**
	 * 購入金額(合計)
	 */
	protected Long totalSalTotal;

	/**
	 * 販売数(合計平均)
	 */
	protected float totalAveSadAmount;

	/**
	 * 来店組数(合計平均)
	 */
	protected float totalAveSalGroupCount;

	/**
	 * 来店人数(合計平均)
	 */
	protected float totalAveSalHeadCount;

	/**
	 * 新規(合計平均)
	 */
	protected float totalAveSalFirstHeadCount;
	/**
	 * リピート(合計平均)
	 */
	protected float totalAveSalRepeaterHeadCount;

	/**
	 * 指名数(合計平均)
	 */
	protected float totalAveSalNominateCount;

	/**
	 * 購入金額(合計平均)
	 */
	protected float totalAveSalTotal;

	/**
	 * (合計)比較表1
	 */
	protected Long totalCount1;

	/**
	 * (合計)比較表2
	 */
	protected Long totalCount2;

	/**
	 * (合計)比較表3
	 */
	protected Long totalCount3;

	/**
	 * (合計)比較表4
	 */
	protected Long totalCount4;

	/**
	 * (合計)比較表5
	 */
	protected Long totalCount5;

	/**
	 * 最大値比較表1
	 */
	protected Long max1;

	/**
	 * 最大値比較表2
	 */
	protected Long max2;

	/**
	 * 最大値比較表3
	 */
	protected Long max3;

	/**
	 * 最大値比較表4
	 */
	protected Long max4;

	/**
	 * 最大値比較表5
	 */
	protected Long max5;

	/**
	 * ゴシック25pt(太字)
	 */
    protected Font font_title;
	/**
	 * ゴシック15pt(太字)
	 */
    protected Font font_header;
	/**
	 * ゴシック8pt
	 */
    protected Font font_gm;
	/**
	 * 明朝8pt
	 */
    protected Font font_mm;

	/**
	 * ゴシック15pt
	 */
    protected Font font_g15;
	/**
	 * ゴシック13pt
	 */
    protected Font font_g13;
	/**
	 * 明朝15pt
	 */
    protected Font font_m15;
	/**
	 * 明朝13pt
	 */
    protected Font font_m13;
	/**
	 * ゴシック8pt赤
	 */
    protected Font font_gm_red;
	/**
	 * ゴシック8pt青
	 */
    protected Font font_gm_blue;
	/**
	 * ゴシック8ptグレイ
	 */
    protected Font font_gm_gray;

	/**
	 * ダイナミックタスク情報DAO
	 */
	public DynamicTaskDao dynamicTaskDao;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * 売上集計(パーティショニング)タスク機能ID
	 */
	public static final String DTASK_PSD_FID = "hmma021CA";

	/**
	 * 売上集計(パーティショニング)タスク
	 */
	public static final String DTASK_PSD_NOTE = "売上集計(パーティショニング)タスク";

	/**
	 * 売上集計(パーティショニング)作成ロジック
	 */
	public SalesDailySummaryLogic salesDailySummaryLogic;

	/**
	 * 年フォーマット
	 */
	public static final DecimalFormat YEAR_FORMAT = new DecimalFormat("0000");
	/**
	 * 月フォーマット
	 */
	public static final DecimalFormat MONTH_FORMAT = new DecimalFormat("00");

	/**
	 * 請求統計表集計タスク機能ID
	 */
	public static final String DTASK_STS_FID = "hmma021O0";

	/**
	 * 請求統計表集計タスク
	 */
	public static final String DTASK_STS_NOTE = "請求統計表集計タスク";

	/**
	 * 請求統計表集計計作成ロジック
	 */
	public SeikyuToukeiSummaryLogic seikyuToukeiSummaryLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 商品グループ内での有無
	 * @param companyCd 			[必須] 会社コード
	 * @param tenpoGroupCd 			[必須] 店舗グループ
	 * @param schGoodsGroup			[任意]　商品グループID　null：全商品グループ指定
	 * @param gdsGoodsId			[任意]　商品ＩＤ	null:false返す
	 * @return 商品存在する：true　存在しない・商品指定ない：false
	 */
	public boolean goodsGroupCheck(
			Integer companyCd,
			Integer officeCd,
			String gdsGoodsGroup,
			String gdsGoodsId ){

		//商品コード指定無い場合false
		if(GrStr.isBlank(gdsGoodsId))return false;

		//グループ内でのチェック
		if(this.goodsDao.selCheckGroupByGoodsId(companyCd, officeCd, gdsGoodsGroup, gdsGoodsId) == 0 ){
			//商品グループ内に存在しない。
			return false;
		}else{
			//商品グループ内に存在する。
			return true;
		}

	}

	/**
	 * 販促ユーザグループ内での有無
	 * @param companyCd 			[必須] 会社コード
	 * @param schGoodsGroup			[任意]　販促ユーザグループID　null：全販促ユーザグループ指定
	 * @param haUserId				[任意]　販促ユーザＩＤ	null:false返す
	 * @return 販促ユーザ存在する：true　存在しない・販促ユーザ指定ない：false
	 */
	public boolean haUserGroupCheck( Integer companyCd, String haUserGrpCd, String haUserId ){

		//商品コード指定無い場合false
		if( null == haUserId )return false;

		int cnt = 0;

		if( GrStr.isBlank( haUserGrpCd ) ){
			//現販促ユーザでチェック
			cnt = this.hansokuUserDao.selCheckGroupByHaUserId(companyCd, null, haUserId);
			//現販促ユーザに登録無い場合
			if( cnt == 0 )cnt = this.hansokuUserDao.selCheckObByHaUserId(companyCd, haUserId);
		}else{
			if( HmConst.TANGROUP_OB_VALUE.equals( haUserGrpCd ) ){
				//過去の販促ユーザ有無
				cnt = this.hansokuUserDao.selCheckObByHaUserId(companyCd, haUserId);
			}else{
				if( HmConst.TANGROUP_MUSYOZOKU_VALUE.equals( haUserGrpCd ) )haUserGrpCd = HmConst.TANGROUP_MUSYOZOKU_CD;
				//過去以外の販促ユーザーグループ指定
				//現販促ユーザでチェック
				cnt = this.hansokuUserDao.selCheckGroupByHaUserId(companyCd, Integer.valueOf( haUserGrpCd ), haUserId);
			}
		}


		//グループ内でのチェック
		if( cnt == 0 ){
			//販促ユーザグループ内に存在しない。
			return false;
		}else{
			//販促ユーザーグループ内に存在する。
			return true;
		}

	}



	//------------------検索キーセット(hmma02115&02125&)-----------------------

	/**
	 *比較月毎の検索キー取得
	 * @param companyCd [必須]：会社コード　schMonthly [必須]：yyyy/MM
	 * @return
	 */
	public SalesSKey getMonthlySkey( Integer companyCd, Integer officeCd, String schMonthly, boolean firstAndRepeaterFlg, boolean nominateFlg, boolean isZeinuki ){

		SalesSKey skey = new SalesSKey();
		//検索キーにセット
		skey.setSchCompanyCd(companyCd);					//会社コード
		skey.setSchOfficeCd(officeCd);						//支店コード
		skey.setSchOpenMonth(schMonthly);					//検索営業月
		skey.setFormat(HmConst.FORMAT_YYYYMM);				//検索フォーマット
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg);	//新規・リピート取得フラグ
		skey.setNominateFlg(nominateFlg);					//指名数取得フラグ
		skey.setIsZeinuki(isZeinuki);						//税抜フラグ

		return skey;
	}

	/**
	 *比較月毎の検索キー取得
	 * @param companyCd [必須]：会社コード　schMonthly [必須]：yyyy/MM
	 * @return
	 */
	public SalesSKey getRangeSkey( Integer companyCd, Integer officeCd, Date startDate, Date endDate, boolean firstAndRepeaterFlg, boolean nominateFlg, boolean isZeinuki ){

		SalesSKey skey = new SalesSKey();
		//検索キーにセット
		skey.setSchCompanyCd(companyCd);					//会社コード
		skey.setSchOfficeCd(officeCd);						//支店コード
		skey.setStartOpenDate(startDate);					//検索営業月
		skey.setEndOpenDate(endDate);						//検索営業月
		skey.setFormat(HmConst.FORMAT_YYYYMM);				//検索フォーマット
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg);	//新規・リピート取得フラグ
		skey.setNominateFlg(nominateFlg);					//指名数取得フラグ
		skey.setIsZeinuki(isZeinuki);						//税抜フラグ

		return skey;
	}

	/**
	 *比較月毎の検索キー取得（同時期）
	 * @param companyCd [必須]：会社コード　schMonthly [必須]：yyyy/MM
	 * @return
	 * @throws ParseException
	 */
	public SalesSKey getMonthlyDouzikiSkey( Integer companyCd, Integer officeCd, String schMonthly, boolean firstAndRepeaterFlg, boolean nominateFlg, boolean isZeinuki ) throws ParseException{

		Date startOpenDate = GrDate.strToDate3(schMonthly + "/01", HmConst.FORMAT_YYYYMMDD);
		Date endOpenDate = this.getMonthlyDouzikiEndDate(schMonthly);

		SalesSKey skey = new SalesSKey();
		//検索キーにセット
		skey.setSchCompanyCd(companyCd);					//会社コード
		skey.setSchOfficeCd(officeCd);						//支店コード
//		skey.setSchOpenMonth(schMonthly);					//検索営業月
//		skey.setFormat(HmConst.FORMAT_YYYYMM);				//検索フォーマット
		skey.setStartOpenDate(startOpenDate);
		skey.setEndOpenDate(endOpenDate);
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg);	//新規・リピート取得フラグ
		skey.setNominateFlg(nominateFlg);					//指名数取得フラグ
		skey.setIsZeinuki(isZeinuki);						//税抜フラグ

		return skey;
	}

	/**
	 * 集計項目取得
	 */
	public SalesSKey getAccountingPeriodSkey( Integer companyCd, Integer officeCd, Integer schApNo, boolean firstAndRepeaterFlg, boolean nominateFlg, boolean isZeinuki ){

		// 2010/10/13 hamada add
		if (schApNo == null) {
			return null;
		}

		//会計期間を取得
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd,schApNo);

		SalesSKey skey = new SalesSKey();
		//検索キーにセット
		skey.setSchCompanyCd(companyCd);					//会社コード
		skey.setSchOfficeCd(officeCd);						//支店コード
		skey.setStartOpenDate(apDto.getBeginning());		//検索開始売上営業日（会計期間 期首）
		skey.setEndOpenDate(apDto.getEnding());				//検索終了開始（会計期間 期末）
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg);	//新規・リピート取得フラグ
		skey.setNominateFlg(nominateFlg);					//指名数取得フラグ
		skey.setIsZeinuki(isZeinuki);						//税抜フラグ

		return skey;
	}

	/**
	 * 集計項目取得（同時期）
	 * @throws ParseException
	 */
	public SalesSKey getAccountingPeriodDouzikiSkey( Integer companyCd, Integer officeCd, Integer schApNo, boolean firstAndRepeaterFlg, boolean nominateFlg, boolean isZeinuki ) throws ParseException{

		// 2010/10/13 hamada add
		if (schApNo == null) {
			return null;
		}

		//会計期間を取得
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd,schApNo);

		//同時期の終了日
		Date douzikiEndOpenDate = this.getAccountingPeriodDouzikiEndDate(companyCd, apDto);

		SalesSKey skey = new SalesSKey();
		//検索キーにセット
		skey.setSchCompanyCd(companyCd);					//会社コード
		skey.setSchOfficeCd(officeCd);						//支店コード
		skey.setStartOpenDate(apDto.getBeginning());		//検索開始売上営業日（会計期間 期首）
		skey.setEndOpenDate(douzikiEndOpenDate);				//検索終了開始（会計期間 期末）
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg);	//新規・リピート取得フラグ
		skey.setNominateFlg(nominateFlg);					//指名数取得フラグ
		skey.setIsZeinuki(isZeinuki);						//税抜フラグ

		return skey;
	}

	/**
	 * 検索キー取得
	 */
	public SalesSKey getSKey( Integer companyCd, Integer officeCd, Date schDate, boolean firstAndRepeaterFlg, boolean nominateFlg, boolean isZeinuki){

		SalesSKey skey = new SalesSKey();

		//検索キーにセット
		skey.setSchCompanyCd(companyCd);	//会社コード
		skey.setSchOfficeCd(officeCd);		//支店コード
		skey.setSchOpenDate(schDate);		//営業日セット
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg);//新規・リピート取得フラグ
		skey.setNominateFlg(nominateFlg);	//指名数取得フラグ
		skey.setIsZeinuki(isZeinuki);		//税抜フラグ

		return skey;
	}

	/**
	 * 検索キー取得
	 */
	public SalesSKey getSKey( Integer companyCd, Integer officeCd, Date startDate, Date endDate, boolean firstAndRepeaterFlg, boolean nominateFlg, boolean isZeinuki){

		SalesSKey skey = new SalesSKey();

		//検索キーにセット
		skey.setSchCompanyCd(companyCd);	//会社コード
		skey.setSchOfficeCd(officeCd);		//支店コード
		skey.setStartOpenDate(startDate);		//営業日セット
		skey.setEndOpenDate(endDate);		//営業日セット
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg);//新規・リピート取得フラグ
		skey.setNominateFlg(nominateFlg);	//指名数取得フラグ
		skey.setIsZeinuki(isZeinuki);		//税抜フラグ

		return skey;
	}

	/**
	 * カウント追加24時→0時
	 * @param i
	 * @return
	 */
	public int addI( int i ){

		i ++;

		return 24 == i ? 0 : i ;

	}

	/**
	 * 曜日コード追加8→1
	 * @param i
	 * @return
	 */
	public int addWeekCd( int i ){

		i ++;

		return 8 == i ? 1 : i ;

	}

	/**
	 * 担当者一覧
	 * @param itemCd
	 * @return
	 */
	public String getHaUserGrpName( String itemCd ){

		if( HmConst.TANGROUP_MUSYOZOKU_VALUE.equals(itemCd) ){
			//無所属
			return HmConst.TANGROUP_MUSYOZOKU_LABEL;
		}
		if( HmConst.TANGROUP_OB_VALUE.endsWith(itemCd) ){
			//過去の担当者
			return HmConst.TANGROUP_OB_LABEL;
		}
		//販促ユーザーグループ名取得
		return this.haUserGroupDao.selectById(Integer.valueOf(itemCd)).getHaUserGrpName();

	}

	/**
	 * 担当者名取得（過去の担当者含む）
	 */
	public HansokuUserDto getHansokuUserDto( Integer companyCd, String haUserId ){

		HansokuUserDto haDto = new HansokuUserDto();

		if( GrStr.isBlank(haUserId) ){
			//担当者無し名セット
			haDto.setHaUserName( this.hmCommonLogic.getStrParam(null, null, "hmma021.tantou.null") );

			return haDto;
		}

		//販促ユーザ取得
		haDto = this.hansokuUserDao.selectById( companyCd, haUserId );

		if( null == haDto ){
			//販促ユーザＴＢＬから取得できない場合は、売上データから取得
			haDto = this.hansokuUserDao.selectSalTanById( companyCd, haUserId );
		}
		//販促ユーザー名を返す
		return haDto;
	}


	/**
	 * 汎用マスター（会社用）アイテムテキスト取得
	 */
	public String getCompanyItemText( Integer companyCd, String hanyouCd, String itemCd ){
		//汎用データ取得
		CHanyouMastDto dto = this.hmCommonLogic.cHanyouMastDao.selectById(companyCd, hanyouCd, itemCd);
		//アイテム名を返す
		return null == dto ? null : dto.getItemName();
	}

//	/**
//	 * 検索キーによる売上情報件数取得　売上テーブル主キー返品フラグ仕様変更時未使用の為コメント09-12-16 matuda
//	 * @param SalesSKey
//	 */
//	public int getSalesExpCnt( SalesSKey skey ){
//		return this.salesExpDao.selCntBySchKey( skey );
//	}

	/**
	 * 検索キーによる売上情報取得
	 * @param SalesSKey
	 */
	public List<SalesExpDto> getSalesExpLis( SalesSKey skey, String sortType, int dispCntFrom, int dispCnt  ){
		return this.salesExpDao.selPageBySchKey( skey, sortType, dispCntFrom, dispCnt );
	}

	/**
	 * 営業日売上情報取得
	 */
	public SalesExpDto getSelectById( Integer companyCd, Integer officeCd, String salTermId, Integer salesNo,int cutSalHuNameSize, int cutKyaNameSize){
		return this.salesExpDao.selectById(companyCd, officeCd, salTermId, salesNo, cutSalHuNameSize, cutKyaNameSize);
	}

//	/**
//	 * 指定期間分の日付をリストに格納
//	 * @return
//	 */
//	protected List<AnalyzeDataDto> setAnalyzeTermDate(
//			final Integer companyCd,
//			final Timestamp analyzeSta,
//			final Timestamp analyzeEnd) {
//
//		final List <AnalyzeDataDto> unitPriceList = new ArrayList<AnalyzeDataDto>();
//
//		// 開始日付・終了日付をlongにキャスト
//		final String staStr = GrDate.timestampToStr( analyzeSta, "yyyyMMdd" );
//		final long staLong = Long.valueOf( staStr );
//		final String endStr = GrDate.timestampToStr( analyzeEnd, "yyyyMMdd" );
//		final long endLong = Long.valueOf( endStr );
//
//		// 期間分の日付をリストに格納
//		Timestamp ts = analyzeSta;
//		String weekCd = this.getWeekCd( ts );
//		String weekText = GrDate.getDayOfWeek( ts );
//		boolean holidayFlg = this.isHoliday( companyCd, ts );
//		//最初の1日を格納
//		AnalyzeDataDto anaDto = new AnalyzeDataDto( ts, weekCd, weekText, holidayFlg );
//		anaDto.setOpenDate(  new Date( ts.getTime() ) );
//		unitPriceList.add( anaDto );	//営業日追加
//		for( long i=staLong; i<endLong; ) {
//
//			final Calendar cal = Calendar.getInstance();
//			cal.setTime( ts );
//			cal.add( Calendar.DATE, 1 );
//			final java.util.Date date = cal.getTime();
//			ts = GrDate.dateToTimestamp( date );
//			weekCd = this.getWeekCd( ts );
//			weekText =  GrDate.getDayOfWeek( ts ) ;
//			holidayFlg = this.isHoliday( companyCd, ts );
//			anaDto = new AnalyzeDataDto( ts, weekCd, weekText, holidayFlg );
//			anaDto.setOpenDate( new Date( date.getTime() ) );	//営業日追加
//			unitPriceList.add( anaDto );
//
//			final String dateStr = GrDate.dateToStr( date, "yyyyMMdd" );
//			i = Long.valueOf( dateStr );
//		}
//
//		return unitPriceList;
//	}

	/**
	 * 曜日コードを取得
	 * @param ts
	 * @return
	 */
	protected String getWeekCd( final Timestamp ts ) {

		if( null == ts ) {
			return null;
		}

		Calendar cal = Calendar.getInstance();
        cal.setTime( ts );

		switch( cal.get( Calendar.DAY_OF_WEEK ) ) {
			case Calendar.SUNDAY:
				return HmConst.WEEK_SUNDAY;
			case Calendar.MONDAY:
				return HmConst.WEEK_MONDAY;
			case Calendar.TUESDAY:
				return HmConst.WEEK_TUESDAY;
			case Calendar.WEDNESDAY:
				return HmConst.WEEK_WEDNESDAY;
			case Calendar.THURSDAY:
				return HmConst.WEEK_THURSDAY;
			case Calendar.FRIDAY:
				return HmConst.WEEK_FRIDAY;
			case Calendar.SATURDAY:
				return HmConst.WEEK_SATURDAY;
			default:
				return null;
	    }
	}

//	/**
//	 * 休日かどうかを判断する
//	 * @param companyCd
//	 * @param ts (HH:mm=00:00)
//	 * @return true：休日 false：営業日
//	 */
//	protected boolean isHoliday( final Integer companyCd, final Timestamp ts ) {
//		//休日テーブルチェック
//		HolidayDto holidayDto =
//			this.holidayDao.selectById( companyCd, ts );
//
//		if( null != holidayDto ) {
//			return true;
//		}
//
//		return false;
//	}

//	/**
//	 * 次の営業日を取得する
//	 *
//	 */
//	protected Timestamp getNextOpenDate( final Integer companyCd, final Timestamp upSalesDate ) {
//
//		final Timestamp ret;
//		Timestamp tempTs = upSalesDate;
//		final String nowtimeStr = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMdd" );
//		final long nowtimeLong = Long.valueOf( nowtimeStr );
//
//		while( true ) {
//
//			final Calendar cal = Calendar.getInstance();
//			cal.setTime( tempTs );
//			cal.add( Calendar.DATE, 1 );
//			final java.util.Date date = cal.getTime();
//			tempTs = GrDate.dateToTimestamp( date );
//			// 未来日になったらnullを返す
//			final String timeStr = GrDate.timestampToStr( tempTs, "yyyyMMdd" );
//			final long timeLong = Long.valueOf( timeStr );
//			if( timeLong > nowtimeLong ) {
//				return null;
//			}
//
//			boolean holidayFlg = this.isHoliday( companyCd, tempTs );
//			if( true == holidayFlg ) {
//				continue;
//			}
//			final String weekCd = this.getWeekCd( tempTs );
//			ChangeDateTimeDto cdtDto = this.changeDateTimeDao.selectById( companyCd, weekCd );
//			if( null == cdtDto || null == cdtDto.getCdtStartTime() ) {
//				continue;
//			}
//			final Time openTime = cdtDto.getCdtStartTime();
//			// 年月日 + 時分でサーチ用Timestampを生成する
//			ret = this.makeTimestamp( tempTs, openTime );
//
//			break;
//		}
//
//		return ret;
//	}

	/**
	 * 年月日 + 時分でサーチ用Timestampを生成する
	 * @return
	 */
	protected Timestamp makeTimestamp( final Timestamp ymd, final Time hm ) {

		if( null == ymd ) {
			return null;
		}

		final String ymdStr = GrDate.timestampToStr( ymd, "yyyy/MM/dd" );
		String hmStr;
		if(  null == hm ) {
			hmStr = "00:00";
		} else {
			hmStr = hm.toString();
		}

		final Timestamp ts = GrDate.strToTimestamp( ymdStr + " " + hmStr, "yyyy/MM/dd HH:mm" );

		return ts;
	}

	/**
	 * 年月日 + 時分でサーチ用Timestampを生成する(String用)
	 * @return
	 */
	protected Timestamp makeTimestamp( final String ymdStr, final Time hm ){

		if( GrStr.isBlank(ymdStr) ){
			return null;
		}

		String hmStr;
		if(  null == hm ) {
			hmStr = "00:00";
		} else {
			hmStr = hm.toString();
		}

		final Timestamp ts = GrDate.strToTimestamp( ymdStr + " " + hmStr, "yyyy/MM/dd HH:mm" );

		return ts;
	}

	/**
	 * 営業時間が登録されているかどうか判断
	 * @param companyCd
	 * @return boolean
	 * true：登録されていない
	 * false：登録されている
	 */
	public boolean validateTermAnalyze( final Integer companyCd,  final Integer officeCd ) {

		int cnt =
			this.changeDateTimeDao.selectByCompanyCd( companyCd, officeCd );

		if( 0 < cnt ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 年リストをフォーム用リストで作成
	 * @author matuda
	 * @param companyCd ：会社コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getYearFormList(final Integer companyCd) throws ParseException {

		if( null == companyCd ){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//初回売上データ取得
		Timestamp salesDate = this.salesExpDao.selectBySalSalesDateFirst(companyCd);
		//初回売上データの1日を取得
		int fastYear;
		if( null == salesDate ){
			//売上ない場合現在のデータ
			fastYear = Integer.parseInt(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYY));
		}else{
			fastYear = Integer.parseInt(GrDate.timestampToStr( salesDate, HmConst.FORMAT_YYYY));
		}
		//現月の1日を取得
		int thisYear = Integer.valueOf(GrDate.dateToStr( GrDate.addDate(GrDate.getSysDate(), -1), HmConst.FORMAT_YYYY));//Integer.parseInt(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYY));

		for( int year = fastYear ; year <= thisYear ; year ++ ){
			//初回～現年までの年リスト取得
    		final FormListDto fldto = new FormListDto(Integer.toString(year), Integer.toString(year));
    		formList.add(fldto);

	     }

		return formList;
	}

//	/**
//	 * 月リストをフォーム用リストで作成
//	 * @author matuda
//	 * @param companyCd ：会社コード(必須）
//	 * @return フォーム用リスト
//	 */
//	public List<FormListDto> getMonthFormList()  {
//
//		//フォーム用リスト生成
//		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
//
//		for( int month = 1 ; month <= 12 ; month ++ ){
//			//1月～12月リスト取得
//    		final FormListDto fldto = new FormListDto(Integer.toString(month), Integer.toString(month));
//    		formList.add(fldto);
//
//	     }
//
//		return formList;
//	}

	/**
	 * 曜日リストをフォーム用リストで作成
	 * @author matuda
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getWeekFormList()  {

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

			//日曜日から土曜日のリスト作成
    		formList.add( new FormListDto("日", "1"));
    		formList.add( new FormListDto("月", "2"));
    		formList.add( new FormListDto("火", "3"));
    		formList.add( new FormListDto("水", "4"));
    		formList.add( new FormListDto("木", "5"));
    		formList.add( new FormListDto("金", "6"));
    		formList.add( new FormListDto("土", "7"));

		return formList;
	}

	/**
	 * 月間から月末Timestamp生成
	 * @param month
	 * @return
	 */
	public Timestamp monthEndTimeByMonth( String month ){

		List<String> dateLis = Arrays.asList(month.split("/"));

		int monthEnd = GrDate.getManthEnd(Integer.valueOf(dateLis.get(0)), Integer.valueOf(dateLis.get(1)));

		return GrDate.strToTimestamp( month + "/" + Integer.toString( monthEnd ) ,HmConst.FORMAT_YYYYMMDD);
	}

	/**
	 * 会計期間リストを作成
	 * @author shirokawa
	 * @param companyCd ：会社コード(必須）
	 * @return
	 */
	public List<List<AccountingPeriodDto>> getAccountingPeriodFormList(final Integer companyCd) {

		if( null == companyCd ){
			return null;
		}

		//会計期間取得
		List<AccountingPeriodDto> apItems = this.accountingPeriodDao.selectByCompanyCdNowDate(companyCd, GrDate.addDate(GrDate.getSysDate(), -1));//this.accountingPeriodDao.selectByCompanyCd(companyCd);

		//取得した会計期間を5つずつリストにし、それをさらにリスト化した2重リストを作成する
		int index = 0, listNo = 0;
		List<List<AccountingPeriodDto>> retApItemsItems = new ArrayList<List<AccountingPeriodDto>>();
		List<AccountingPeriodDto> retApItems = new ArrayList<AccountingPeriodDto>();
		for(AccountingPeriodDto apDto : apItems){
			if(index >= 5){
				index = 0;
				listNo++;
				retApItemsItems.add(retApItems);
				retApItems = new ArrayList<AccountingPeriodDto>();
			}
			apDto.setApListNo(listNo);
			apDto.setApItemIndex(index);
			retApItems.add(apDto);
			index++;
		}
		retApItemsItems.add(retApItems);

		return retApItemsItems;
	}

	/**
	 * 会計期間NOから会計期間を取得
	 * @param companyCd
	 * @param schApNo
	 * @return
	 */
	public AccountingPeriodDto getAccountingPeriod(Integer companyCd,Integer schApNo){
		//会計期間を取得
		return this.accountingPeriodDao.selectById(companyCd,schApNo);
	}

	/**
	 * 現在の会計期間NOを取得
	 * @author shirokawa
	 * @param companyCd
	 * @return
	 */
	public Integer getNowAccountingPeriod(final Integer companyCd){
		if(null == companyCd)return null;
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectByDateAndCompanyCd(companyCd, GrDate.getSysDate());
		//年度の追加は毎月2日にバッチで行っているので年度替りの1日に取得できない。その場合は前日で取得する。2日行っているのは1日がサーバ負荷が高い為。
		if (apDto==null) {
			apDto = this.accountingPeriodDao.selectByDateAndCompanyCd(companyCd, GrDate.addDate(GrDate.getSysDate(), -1));
		}
		return apDto!=null ? apDto.getApNo() : null;
	}

	/**
	 * 日付から会計期間NOを取得
	 * @author shirokawa
	 * @param companyCd
	 * @param date
	 * @return
	 */
	public Integer getAccountingPeriodByDate(final Integer companyCd, final Date date){
		if(null == companyCd)return null;
		if(null == date)return null;
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectByDateAndCompanyCd(companyCd, date);
		return apDto!=null ? apDto.getApNo() : null;
	}

	/**
	 * 前期の会計期間NOを取得
	 * @param companyCd
	 * @param apNo
	 * @return
	 */
	public Integer getPrecedingPeriod(final Integer companyCd,final Integer apNo){
		if(null == companyCd || null == apNo)return null;
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectPrecedingPeriod(companyCd,apNo);
		return apDto!=null ? apDto.getApNo() : null;
	}

	/**
	 * 会計期間NOから期を取得
	 * @author shirokawa
	 * @param companyCd
	 * @param apNo
	 * @return
	 */
	public String getAccountingPeriodDsp(final Integer companyCd,final Integer apNo){
		if(null == companyCd || null == apNo)return null;
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd,apNo);
		if(null == apDto)return null;
		return apDto.getPeriod() + "期(" + GrDate.dateToStr(apDto.getBeginning(),HmConst.FORMAT_YYYYMM) + "～" + GrDate.dateToStr(apDto.getEnding(),HmConst.FORMAT_YYYYMM) + ")";
	}

	/**
	 * 月間の同時期の表示を取得
	 * @param schMonthly
	 * @return
	 * @throws ParseException
	 */
	public String getMonthlyDouzikiDsp(String schMonthly) throws ParseException{
		Date startOpenDate = GrDate.strToDate3(schMonthly + "/01", HmConst.FORMAT_YYYYMMDD);
		Date endOpenDate = this.getMonthlyDouzikiEndDate(schMonthly);
		return GrDate.dateToStr(startOpenDate,HmConst.FORMAT_YYYYMMDD) + "～" + GrDate.dateToStr(endOpenDate,HmConst.FORMAT_YYYYMMDD);
	}

	/**
	 * 会計期間の同時期の表示を取得
	 * @param companyCd
	 * @param apNo
	 * @return
	 * @throws ParseException
	 */
	public String getAccountingPeriodDouzikiDsp(Integer companyCd, Integer apNo) throws ParseException{
		if(null == companyCd || null == apNo)return null;
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd,apNo);
		Date endDate = this.getAccountingPeriodDouzikiEndDate(companyCd, apDto);
		return GrDate.dateToStr(apDto.getBeginning(),HmConst.FORMAT_YYYYMMDD) + "～" + GrDate.dateToStr(endDate,HmConst.FORMAT_YYYYMMDD);
	}

//日別SQL対応の為コメント 2010-01-18 shirokawa
//	/**
//	 * 月間の売上リスト取得
//	 *Hmma02207Logic
//	 */
//	public List<AnalyzeDataDto> getAnalyzeDataInfo(
//			final Integer companyCd, final String monthly ) {
//
//		// 指定期間分の日付をリストに格納
//		final List<AnalyzeDataDto> analyzeDataList =
//			this.setAnalyzeTermDate( companyCd, GrDate.strToTimestamp( monthly + "/01" , "yyyy/MM/dd"), monthEndTimeByMonth(monthly));
//
//		// 集計
//		List<AnalyzeDataDto> ret =
//			this.analyzeTargetData( companyCd, analyzeDataList );
//
//		return ret;
//	}
//
//	/**
//	 * 月間の集計処理
//	 * @param analyzeDataList
//	 * @return
//	 */
//	private List<AnalyzeDataDto> analyzeTargetData( final Integer companyCd, final List<AnalyzeDataDto> analyzeDataList ) {
//
//		this.totalSalGroupCount = 0L;
//		this.totalSalHeadCount = 0L;
//		this.totalSalTotal = 0L;
//		this.max1 = 0L;
//
//		SalesSKey skey = new SalesSKey();
//		//会社コードセット
//		skey.setSchCompanyCd(companyCd);
//		Date openDate = null;
//		for( AnalyzeDataDto adDto : analyzeDataList ) {
//			 try {
//				openDate = GrDate.timestampToDate( adDto.getUpSalesDate());
//
//					//集計営業日セット
//					skey.setSchOpenDate( openDate );
//					SalesExpDto salDto = this.salesExpDao.selectSalesSum(skey);
//
//					if(  null == salDto.getSalHeadCountSum() ) {
//						//小計に0セット
//						adDto.setSumSalGroupCount( 0L );
//						adDto.setSumSalHeadCount( 0L );
//						adDto.setSumSalTotal( 0L );
//					} else {
//						//小計にセット
//						adDto.setSumSalGroupCount( salDto.getSalGroupCountSum() );
//						adDto.setSumSalHeadCount( salDto.getSalHeadCountSum() );
//						adDto.setSumSalTotal( salDto.getSalTotalSum() );
//						//合計に加算
//						this.totalSalGroupCount = this.totalSalGroupCount + salDto.getSalGroupCountSum();
//						this.totalSalHeadCount = this.totalSalHeadCount + salDto.getSalHeadCountSum();
//						this.totalSalTotal = this.totalSalTotal + salDto.getSalTotalSum();
//						if( this.max1 < salDto.getSalTotalSum() )this.max1 = salDto.getSalTotalSum();
//					}
//				} catch (Exception e) {
//					//小計に0セット
//					adDto.setSumSalGroupCount( 0L );
//					adDto.setSumSalHeadCount( 0L );
//					adDto.setSumSalTotal( 0L );
//				}
//		}
//
//		return analyzeDataList;
//	}
//


	/**
	 * String型yyyy/MMに月加算
	 * @param monthly String( 'yyyy/MM' )
	 * @param addMonth
	 * @return String( 'yyyy/MM' )
	 */
	public String addMonthly(String monthly , int addMonth){

		if( GrStr.isBlank(monthly) )return null;

		return GrDate.dateToStr( GrDate.addMonth(this.makeTimestamp( monthly + "/01", null),addMonth) , HmConst.FORMAT_YYYYMM);
	}

//	/**
//	 * 月の初営業日時取得
//	 * @param companyCd
//	 * @param monthly
//	 * @return
//	 */
//	public Timestamp getFastMonthOpen( Integer companyCd, String monthly ){
//
//		//パラメータチェック
//		if( GrStr.isBlank(monthly) )return null;
//		//月初取得
//		Timestamp ts =GrDate.strToTimestamp( monthly + "/01", HmConst.FORMAT_YYYYMMDD);
//
//		return this.thisDayOpenTime(companyCd, ts);
//
//	}

//	/**
//	 * 年の初営業日時取得
//	 * @param companyCd
//	 * @param year
//	 * @return
//	 */
//	public Timestamp getFastYearOpen( Integer companyCd, Integer year ){
//
//		//パラメータチェック
//		if( null == year )return null;
//		//月初取得
//		Timestamp ts =GrDate.strToTimestamp( year + "/01/01", HmConst.FORMAT_YYYYMMDD);
//		return this.thisDayOpenTime(companyCd, ts);
//
//	}

//	/**
//	 * 指定日の営業開始時間取得(休日考慮)
//	 * @param companyCd
//	 * @param ts
//	 * @return
//	 */
//	public Timestamp thisDayOpenTime( Integer companyCd, Timestamp ts ){
//
//		//１日の営業開始時間から休日チェック
//		if(this.isHoliday(companyCd, ts)){
//			//休日の場合は次営業時間取得
//			return this.getNextOpenDate(companyCd, ts);
//		}else{
//			//当日営業開始時間取得
//			return this.makeTimestamp(ts, this.changeDateTimeDao.selectById( companyCd, this.getWeekCd(ts)).getCdtStartTime());
//		}
//	}

//-----------------商品別比較表取得共通関数---------------

	/**
	 * 比較表合計初期化
	 */
	protected void totalCountClear(){

		this.totalCount1 = 0L;
		this.totalCount2 = 0L;
		this.totalCount3 = 0L;
		this.totalCount4 = 0L;
		this.totalCount5 = 0L;
	}

	/**
	 * 比較表最大値初期化
	 */
	protected void maxDataClear(){

		this.max1 = 0L;
		this.max2 = 0L;
		this.max3 = 0L;
		this.max4 = 0L;
		this.max5 = 0L;

	}

//	/**
//	 * 比較表合計セット
//	 * @param hikakuDto
//	 */
//	private void totalCountSet( HikakuDto hikakuDto ){
//		this.totalCount1 = this.totalCount1 + hikakuDto.getSalCnt1();
//		this.totalCount2 = this.totalCount2 + hikakuDto.getSalCnt2();
//		this.totalCount3 = this.totalCount3 + hikakuDto.getSalCnt3();
//		this.totalCount4 = this.totalCount4 + hikakuDto.getSalCnt4();
//		this.totalCount5 = this.totalCount5 + hikakuDto.getSalCnt5();
//	}


//	/**
//	 * 比較表取得
//	 * @param page
//	 * @return
//	 */
//	protected List<HikakuDto> goodsHikakuListDataSet(
//			Integer companyCd,
//			Integer officeCd,
//			String schGoodsGroup,
//			Integer cutGdsGoodsNameSize,
//			SalesSKey skey1,
//			SalesSKey skey2 ,
//			SalesSKey skey3 ,
//			SalesSKey skey4 ,
//			SalesSKey skey5 ){
//
//		//比較表合計
//		this.totalCountClear();
//		//比較表最大値初期化
//		this.maxDataClear();
//
//		//比較リスト生成
//		List<HikakuDto> hikakuLis = new ArrayList<HikakuDto>();
//		//商品リスト取得
//		List<GoodsDto> goodsLis =
//			this.goodsDao.selectByGgrpNameCut(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize );
//		if( GrStr.isBlank( schGoodsGroup ) || HmConst.GOSGROUP_OLD_VALUE.equals( schGoodsGroup ) ){
//			//過去の商品リスト取得(全グループOR過去の商品選択)
//			goodsLis.addAll(this.goodsDao.selectByGgrpNameCutByOld(companyCd, officeCd, cutGdsGoodsNameSize));
//		}
//		SalesExpDto dto = new SalesExpDto();
//
//		//商品毎の売上取得
//		for( GoodsDto goodsDto : goodsLis ){
//
//			//比較項目セット
//			HikakuDto hikakuDto = this.hikakuSetByGoods( goodsDto );
//			//比較1(基準)
//			dto = this.getSalesDetaByGoods(skey1, goodsDto.getGdsGoodsId());
//			hikakuDto.setSalCnt1( dto.getSadAmountSum() );	//売上数セット
//			hikakuDto.setSalTotal1( dto.getSalTotalSum() );		//売上合計セット
//			//比較2
//			if( null != skey2 ){
//				dto = this.getSalesDetaByGoods(skey2, goodsDto.getGdsGoodsId());
//				hikakuDto.setSalCnt2( dto.getSadAmountSum() );	//売上数セット
//				hikakuDto.setSalTotal2( dto.getSalTotalSum() );		//売上合計セット
//				hikakuDto.setSalPercent2( this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal2()));		//基準日売上比較パーセント
//			}
//			//比較3
//			if( null != skey3 ){
//				dto = this.getSalesDetaByGoods(skey3, goodsDto.getGdsGoodsId());
//				hikakuDto.setSalCnt3( dto.getSadAmountSum() );	//売上数セット
//				hikakuDto.setSalTotal3( dto.getSalTotalSum() );		//売上合計セット
//				hikakuDto.setSalPercent3( this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal3()));		//基準日売上比較パーセント
//			}
//			//比較4
//			if( null != skey4 ){
//				dto = this.getSalesDetaByGoods(skey4, goodsDto.getGdsGoodsId());
//				hikakuDto.setSalCnt4( dto.getSadAmountSum() );	//売上数セット
//				hikakuDto.setSalTotal4( dto.getSalTotalSum() );		//売上合計セット
//				hikakuDto.setSalPercent4( this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal4()));		//基準日売上比較パーセント
//			}
//			//比較5
//			if( null != skey5 ){
//			dto = this.getSalesDetaByGoods(skey5, goodsDto.getGdsGoodsId());
//				hikakuDto.setSalCnt5( dto.getSadAmountSum() );	//売上数セット
//				hikakuDto.setSalTotal5( dto.getSalTotalSum() );		//売上合計セット
//				hikakuDto.setSalPercent5( this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal5()));		//基準日売上比較パーセント
//			}
//			//売上データの有無
//			if( 0 ==
//				hikakuDto.getSalCnt1()
//				+ hikakuDto.getSalCnt2()
//				+ hikakuDto.getSalCnt3()
//				+ hikakuDto.getSalCnt4()
//				+ hikakuDto.getSalCnt5() ){
//				//売上データ無し
//				hikakuDto.setDataFlg( false );
//			}else{
//				//売上データ有り
//				hikakuDto.setDataFlg( true );
//				//比較表合計にセット
//				this.totalCountSet(hikakuDto);
//				//最大値にセット
//				if( this.max1 < hikakuDto.getSalCnt1() )this.max1 = hikakuDto.getSalCnt1();
//				if( this.max2 < hikakuDto.getSalCnt2() )this.max2 = hikakuDto.getSalCnt2();
//				if( this.max3 < hikakuDto.getSalCnt3() )this.max3 = hikakuDto.getSalCnt3();
//				if( this.max4 < hikakuDto.getSalCnt4() )this.max4 = hikakuDto.getSalCnt4();
//				if( this.max5 < hikakuDto.getSalCnt5() )this.max5 = hikakuDto.getSalCnt5();
//			}
//			//比較リストにセット
//			hikakuLis.add(hikakuDto);
//		}
//		return hikakuLis;
//	}

	/**
	 * 比較項目セット
	 * @param goodsDto
	 * @return
	 */
	protected HikakuDto hikakuSetByGoods( GoodsDto goodsDto ){

		HikakuDto hikakuDto = new HikakuDto();

			hikakuDto.setKbnCd(goodsDto.getGdsGoodsId());					//コードセット(商品コード)
			hikakuDto.setKbnName(goodsDto.getGdsGoodsName());				//区分名（商品名）
			hikakuDto.setKbnCutNameDsp(goodsDto.getGdsCutGoodsNameDsp());	//区分名文字数カット（商品名文字数カット）
			hikakuDto.setSalCnt1( 0L );										//販売数初期値0セット
			hikakuDto.setSalCnt2( 0L );										//販売数初期値0セット
			hikakuDto.setSalCnt3( 0L );										//販売数初期値0セット
			hikakuDto.setSalCnt4( 0L );										//販売数初期値0セット
			hikakuDto.setSalCnt5( 0L );										//販売数初期値0セット
			hikakuDto.setSalTotal1( 0L );									//売上高合計初期値0セット
			hikakuDto.setSalTotal2( 0L );									//売上高合計初期値0セット
			hikakuDto.setSalTotal3( 0L );									//売上高合計初期値0セット
			hikakuDto.setSalTotal4( 0L );									//売上高合計初期値0セット
			hikakuDto.setSalTotal5( 0L );									//売上高合計初期値0セット

		return hikakuDto;

	}

	/**
	 * 売上データ取得
	 * @param skey
	 * @param gdsGoodsId
	 * @return
	 */
	protected SalesExpDto getSalesDetaByGoods( SalesSKey skey, String gdsGoodsId ){

		SalesExpDto dto = new SalesExpDto();

		if( null == skey){
			//検索キーない場合0返す（非営業日）
			dto.setSadAmountSum( 0L );
			dto.setSalTotalSum( 0L );
		}else{
			//売上情報取得
			dto = this.salesExpDao.selectSumBySkeyGoodsId(skey, gdsGoodsId, isDbVerUnder9());
			if( null == dto.getSadAmountSum() )dto.setSadAmountSum( 0L );
			if( null == dto.getSalTotalSum() )dto.setSalTotalSum( 0L );
		}
		return dto;
	}


	/**
	 * 比較値取得
	 */
	protected Integer getPercent( Long kijyun, Long hikaku ){

		//比較値ない場合null返す
		if( null == kijyun && null == hikaku )return null;

		//null対応
		if( null == kijyun )kijyun = 0L;
		if( null == hikaku || 0 == hikaku )return null;

		int per = (int)Math.round( ( kijyun /  (double)hikaku ) * 100 );

		return per == 0 ? null: per;


	}

	/**
	 * 商品一覧取得
	 * @param companyCd 			[必須]	会社コード
	 * @param schTenpoGroupCd		[必須]	店舗グループコード
	 * @param schGoodsGroup			[任意]　商品グループID
	 * @param cutSalGdsNameSize		[任意]　商品名のカットサイズ
	 * @return 商品リスト 商品グループ表示順 + 商品カナ昇順
	 */
	public List<GoodsDto> getGoodsLis( Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize ){

		return this.goodsDao.selectByGgrpNameCut(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize);
	}
	/**
	 * 商品一覧取得(過去の商品)
	 * @param companyCd 			[必須]	会社コード
	 * @param cutSalGdsNameSize		[任意]　商品名のカットサイズ
	 * @return 商品リスト 商品グループ表示順 + 商品カナ昇順
	 */
	public List<GoodsDto> getOldGoodsLis( Integer companyCd, Integer officeCd, Integer cutGdsGoodsNameSize ){

		return this.goodsDao.selectByGgrpNameCutByOld(companyCd, officeCd, cutGdsGoodsNameSize);
	}

	/**
	 * 販促ユーザ一覧取得
	 * @param companyCd
	 * @param haUserGrpCd
	 * @param cutHaUserNameSize
	 * @param haUserId
	 * @param capacity0NonDisplayFlg
	 * @return
	 */
	public List<HansokuUserDto> getHaUserList( Integer companyCd, String haUserGrpCd, Integer cutHaUserNameSize, String haUserId, boolean capacity0NonDisplayFlg ){

		List<HansokuUserDto> haUserLis;

		if( GrStr.isBlank( haUserGrpCd ) ){
			//過去を含む全販促ユーザ取得
			haUserLis = this.hansokuUserDao.selectSalTanByCompanyHaUserId(companyCd, null, cutHaUserNameSize,haUserId, capacity0NonDisplayFlg);
			//担当者無し追加
//			haUserLis.add( new HansokuUserDto() );
		}else{
			if( HmConst.TANGROUP_OB_VALUE.equals( haUserGrpCd ) ){
				//過去の販促ユーザ取得
				haUserLis = this.hansokuUserDao.selectSalTanByCompanyHaUserId(companyCd, 0, cutHaUserNameSize,haUserId, capacity0NonDisplayFlg);
			}else{
				if( HmConst.TANGROUP_MUSYOZOKU_VALUE.equals( haUserGrpCd ) )haUserGrpCd = HmConst.TANGROUP_MUSYOZOKU_CD;
				//過去以外の販促ユーザーグループ指定
				haUserLis = this.hansokuUserDao.selectByCompanyHaUserId(companyCd, Integer.valueOf( haUserGrpCd ), cutHaUserNameSize,haUserId, capacity0NonDisplayFlg);
			}
		}

		return haUserLis;
	}

////-----------------担当別比較表取得共通関数---------------
//
//	/**
//	 * 比較表取得
//	 * @param page
//	 * @return
//	 */
//	protected List<HikakuDto> haUserHikakuListDataSet( Integer companyCd, String haUserGrpCd, Integer cutHaUserNameSize, SalesSKey skey1, SalesSKey skey2 , SalesSKey skey3 , SalesSKey skey4 , SalesSKey skey5 , String haUserId, boolean capacity0NonDisplayFlg){
//
//		//比較表合計
//		this.totalCountClear();
//		//比較表最大値
//		this.maxDataClear();
//
//		//比較リスト生成
//		List<HikakuDto> hikakuLis = new ArrayList<HikakuDto>();
//		List<HansokuUserDto> haUserLis = this.getHaUserList(companyCd, haUserGrpCd, cutHaUserNameSize, haUserId, capacity0NonDisplayFlg);
//
//
//		SalesExpDto dto = new SalesExpDto();
//
//		//担当者毎の売上取得
//		for( HansokuUserDto haUserDto : haUserLis ){
//
//			//比較項目セット(休日の場合skey=null 休日は0を返す)
//			HikakuDto hikakuDto = this.hikakuSetByHnUser( haUserDto );
//			//比較1(基準)
//			dto = this.getSalesDetaByHnUser(skey1, haUserDto.getHaUserId() );
//			hikakuDto.setGroupCount1( dto.getSalGroupCountSum() );	//組数セット
//			hikakuDto.setHeadCount1( dto.getSalHeadCountSum() );		//人数セット
//			hikakuDto.setFirstHeadCount1(dto.getSalFirstHeadCountSum());		//新規セット
//			hikakuDto.setRepeaterHeadCount1(dto.getSalRepeaterHeadCountSum());	//リピートセット
//			hikakuDto.setSalTotalPerHeadCnt1(dto.getSalTotalPerHeadCnt());		//客単価セット
//			hikakuDto.setNominateCount1(dto.getSalNominateCountSum());			//指名数セット
//			hikakuDto.setSalTotal1( dto.getSalTotalSum() );			//売上合計セット
//			// 返品(負数)対応
//			if(0 > dto.getSalTotalSum() || 0 > dto.getSalHeadCountSum()) {
//				hikakuDto.setSalTotalPerHeadCnt1(BigDecimal.ZERO);		//客単価セット
//			}
//
//			//比較2
//			dto = this.getSalesDetaByHnUser(skey2, haUserDto.getHaUserId());
//			hikakuDto.setGroupCount2( dto.getSalGroupCountSum() );	//組数セット
//			hikakuDto.setHeadCount2( dto.getSalHeadCountSum() );		//人数セット
//			hikakuDto.setFirstHeadCount2(dto.getSalFirstHeadCountSum());		//新規セット
//			hikakuDto.setRepeaterHeadCount2(dto.getSalRepeaterHeadCountSum());	//リピートセット
//			hikakuDto.setSalTotalPerHeadCnt2(dto.getSalTotalPerHeadCnt());		//客単価セット
//			hikakuDto.setNominateCount2(dto.getSalNominateCountSum());			//指名数セット
//			hikakuDto.setSalTotal2( dto.getSalTotalSum() );			//売上合計セット
//			hikakuDto.setSalPercent2( this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal2()));		//基準日売上比較パーセント
//			// 返品(負数)対応
//			if(0 > dto.getSalTotalSum() || 0 > dto.getSalHeadCountSum()) {
//				hikakuDto.setSalTotalPerHeadCnt2(BigDecimal.ZERO);		//客単価セット
//			}
//			if(0 > hikakuDto.getSalTotal1() || 0 > hikakuDto.getSalTotal2()) {
//				hikakuDto.setSalPercent2( null );		//基準日売上比較パーセント
//			}
//
//			//比較3
//			dto = this.getSalesDetaByHnUser(skey3, haUserDto.getHaUserId());
//			hikakuDto.setGroupCount3( dto.getSalGroupCountSum() );	//組数セット
//			hikakuDto.setHeadCount3( dto.getSalHeadCountSum() );		//人数セット
//			hikakuDto.setFirstHeadCount3(dto.getSalFirstHeadCountSum());		//新規セット
//			hikakuDto.setRepeaterHeadCount3(dto.getSalRepeaterHeadCountSum());	//リピートセット
//			hikakuDto.setSalTotalPerHeadCnt3(dto.getSalTotalPerHeadCnt());		//客単価セット
//			hikakuDto.setNominateCount3(dto.getSalNominateCountSum());			//指名数セット
//			hikakuDto.setSalTotal3( dto.getSalTotalSum() );			//売上合計セット
//			hikakuDto.setSalPercent3( this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal3()));		//基準日売上比較パーセント
//			// 返品(負数)対応
//			if(0 > dto.getSalTotalSum() || 0 > dto.getSalHeadCountSum()) {
//				hikakuDto.setSalTotalPerHeadCnt3(BigDecimal.ZERO);		//客単価セット
//			}
//			if(0 > hikakuDto.getSalTotal1() || 0 > hikakuDto.getSalTotal3()) {
//				hikakuDto.setSalPercent3( null );		//基準日売上比較パーセント
//			}
//
//			//比較4
//			dto = this.getSalesDetaByHnUser(skey4, haUserDto.getHaUserId());
//			hikakuDto.setGroupCount4( dto.getSalGroupCountSum() );	//組数セット
//			hikakuDto.setHeadCount4( dto.getSalHeadCountSum() );		//人数セット
//			hikakuDto.setFirstHeadCount4(dto.getSalFirstHeadCountSum());		//新規セット
//			hikakuDto.setRepeaterHeadCount4(dto.getSalRepeaterHeadCountSum());	//リピートセット
//			hikakuDto.setSalTotalPerHeadCnt4(dto.getSalTotalPerHeadCnt());		//客単価セット
//			hikakuDto.setNominateCount4(dto.getSalNominateCountSum());			//指名数セット
//			hikakuDto.setSalTotal4( dto.getSalTotalSum() );			//売上合計セット
//			hikakuDto.setSalPercent4( this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal4()));		//基準日売上比較パーセント
//			// 返品(負数)対応
//			if(0 > dto.getSalTotalSum() || 0 > dto.getSalHeadCountSum()) {
//				hikakuDto.setSalTotalPerHeadCnt4(BigDecimal.ZERO);		//客単価セット
//			}
//			if(0 > hikakuDto.getSalTotal1() || 0 > hikakuDto.getSalTotal4()) {
//				hikakuDto.setSalPercent4( null );		//基準日売上比較パーセント
//			}
//
//			//比較5
//			dto = this.getSalesDetaByHnUser(skey5, haUserDto.getHaUserId());
//			hikakuDto.setGroupCount5( dto.getSalGroupCountSum() );	//組数セット
//			hikakuDto.setHeadCount5( dto.getSalHeadCountSum() );	//人数セット
//			hikakuDto.setFirstHeadCount5(dto.getSalFirstHeadCountSum());		//新規セット
//			hikakuDto.setRepeaterHeadCount5(dto.getSalRepeaterHeadCountSum());	//リピートセット
//			hikakuDto.setSalTotalPerHeadCnt5(dto.getSalTotalPerHeadCnt());		//客単価セット
//			hikakuDto.setNominateCount5(dto.getSalNominateCountSum());			//指名数セット
//			hikakuDto.setSalTotal5( dto.getSalTotalSum() );		//売上合計セット
//			hikakuDto.setSalPercent5( this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal5()));		//基準日売上比較パーセント
//			// 返品(負数)対応
//			if(0 > dto.getSalTotalSum() || 0 > dto.getSalHeadCountSum()) {
//				hikakuDto.setSalTotalPerHeadCnt5(BigDecimal.ZERO);		//客単価セット
//			}
//			if(0 > hikakuDto.getSalTotal1() || 0 > hikakuDto.getSalTotal5()) {
//				hikakuDto.setSalPercent5( null );		//基準日売上比較パーセント
//			}
//
//			//売上データの有無
//			if( 0 ==
//				hikakuDto.getHeadCount1()
//				+ hikakuDto.getHeadCount2()
//				+ hikakuDto.getHeadCount3()
//				+ hikakuDto.getHeadCount4()
//				+ hikakuDto.getHeadCount5() ){
//				//売上データ無し
//				hikakuDto.setDataFlg( false );
//			}else{
//				//売上データ有り
//				hikakuDto.setDataFlg( true );
//				//比較表合計にセット
//				//this.totalCountSet(hikakuDto);
//				this.totalCount1 = this.totalCount1 + hikakuDto.getHeadCount1();
//				this.totalCount2 = this.totalCount2 + hikakuDto.getHeadCount2();
//				this.totalCount3 = this.totalCount3 + hikakuDto.getHeadCount3();
//				this.totalCount4 = this.totalCount4 + hikakuDto.getHeadCount4();
//				this.totalCount5 = this.totalCount5 + hikakuDto.getHeadCount5();
//				//比較表最大にセット（最大値の色違い表示の為）
//				if( this.max1 < hikakuDto.getSalTotal1() )this.max1 = hikakuDto.getSalTotal1();
//				if( this.max2 < hikakuDto.getSalTotal2() )this.max2 = hikakuDto.getSalTotal2();
//				if( this.max3 < hikakuDto.getSalTotal3() )this.max3 = hikakuDto.getSalTotal3();
//				if( this.max4 < hikakuDto.getSalTotal4() )this.max4 = hikakuDto.getSalTotal4();
//				if( this.max5 < hikakuDto.getSalTotal5() )this.max5 = hikakuDto.getSalTotal5();
//			}
//			//比較リストにセット
//			hikakuLis.add(hikakuDto);
//		}
//		return hikakuLis;
//	}

	/**
	 * 比較項目セット
	 * @param goodsDto
	 * @return
	 */
	protected HikakuDto hikakuSetByHnUser( HansokuUserDto haUserDto ){

		HikakuDto hikakuDto = new HikakuDto();

			hikakuDto.setKbnCd( haUserDto.getHaUserId() );						//コードセット(販促ユーザーコード)
			if( null != haUserDto.getHaUserId() ){
				hikakuDto.setKbnName( haUserDto.getHaUserName() );				//区分名（ユーザー名）
				hikakuDto.setKbnCutNameDsp( haUserDto.getHaUserCutNameDsp());	//区分名文字数カット（ユーザー名文字数カット）
			}else{
				//担当無し項目名セット
				hikakuDto.setKbnName( this.hmCommonLogic.getStrParam(null, null, "hmma021.tantou.null") );
				hikakuDto.setKbnCutNameDsp( hikakuDto.getKbnName());
			}
			hikakuDto.setSalCnt1( 0L );							//販売数初期値0セット
			hikakuDto.setSalCnt2( 0L );							//販売数初期値0セット
			hikakuDto.setSalCnt3( 0L );							//販売数初期値0セット
			hikakuDto.setSalCnt4( 0L );							//販売数初期値0セット
			hikakuDto.setSalCnt5( 0L );							//販売数初期値0セット

		return hikakuDto;

	}

//	/**
//	 * 売上データ取得
//	 * @param skey
//	 * @param gdsGoodsId
//	 * @return
//	 */
//	protected SalesExpDto getSalesDetaByHnUser( SalesSKey skey, String haUserId ){
//		SalesExpDto dto = new SalesExpDto();
//		if( null == skey){
//			//検索キーない場合0返す（非営業日）
//			dto.setSalGroupCountSum( 0L );
//			dto.setSalHeadCountSum( 0L );
//			dto.setSalFirstHeadCountSum( 0L );
//			dto.setSalRepeaterHeadCountSum( 0L );
//			dto.setSalTotalPerHeadCnt( new BigDecimal( 0 ) );
//			dto.setSalNominateCountSum( 0L );
//			dto.setSalTotalSum( 0L );
//		}else{
//			//売上情報取得
//			dto = this.salesExpDao.selectSumBySkeyHaUserId(skey, haUserId);
//			if( null == dto.getSalGroupCountSum() )dto.setSalGroupCountSum( 0L );
//			if( null == dto.getSalHeadCountSum() )dto.setSalHeadCountSum( 0L );
//			if( null == dto.getSalFirstHeadCountSum() )dto.setSalFirstHeadCountSum( 0L );
//			if( null == dto.getSalRepeaterHeadCountSum() )dto.setSalRepeaterHeadCountSum( 0L );
//			if( null == dto.getSalTotalPerHeadCnt() )dto.setSalTotalPerHeadCnt( new BigDecimal( 0 ) );
//			if( null == dto.getSalNominateCountSum() )dto.setSalNominateCountSum( 0L );
//			if( null == dto.getSalTotalSum() )dto.setSalTotalSum( 0L );
//		}
//		return dto;
//	}

//	/**
//	 * 時間帯の集計処理
//	 * @param analyzeDataList
//	 * @return
//	 */
//	protected List<AnalyzeDataDto> analyzeTargetDataByTimely( final Integer companyCd, final Integer officeCd, final Integer timely, final List<AnalyzeDataDto> analyzeDataList, final String selectHaUserId, final String selectSalConsumerKbn) {
//
//		this.totalSalGroupCount = 0L;
//		this.totalSalHeadCount = 0L;
//		this.totalSalFirstHeadCount = 0L;
//		this.totalSalRepeaterHeadCount = 0L;
//		this.totalSalNominateCount = 0L;
//		this.totalSalTotal = 0L;
//		this.max1 = 0L;
//
//		SalesSKey skey = new SalesSKey();
//		//会社コードセット
//		skey.setSchCompanyCd(companyCd);
//		//検索顧客担当コード(任意)
//		skey.setSchSalKyaTantouCd( selectHaUserId );
//		//検索消費者種別（任意）
//		skey.setSchSalConsumerKbn( selectSalConsumerKbn );
//		//支店コードセット（店舗コード）
//		skey.setSchOfficeCd( officeCd );
//		Date openDate = null;
//		//時間帯String生成
//		if( timely <= 9 ){
//			skey.setTimely( "0" + Integer.toString(timely) );
//		}else{
//			skey.setTimely( Integer.toString(timely) );
//		}
//		for( AnalyzeDataDto adDto : analyzeDataList ) {
//			//詳細リンク様に時間帯セット
//			adDto.setTimely(timely);
//			 try {
//				openDate = GrDate.timestampToDate( adDto.getUpSalesDate());
//
//					//集計営業日セット
//					skey.setSchOpenDate( openDate );
//					SalesExpDto salDto = this.salesExpDao.selectSalesSum(skey);
//
//					if(  null == salDto.getSalHeadCountSum() ) {
//						//小計に0セット
//						adDto.setSumSalGroupCount( 0L );
//						adDto.setSumSalHeadCount( 0L );
//						adDto.setSumSalTotal( 0L );
//					} else {
//						//小計にセット
//						adDto.setSumSalGroupCount( salDto.getSalGroupCountSum() );
//						adDto.setSumSalHeadCount( salDto.getSalHeadCountSum() );
//						adDto.setSumSalTotal( salDto.getSalTotalSum() );
//						//合計に加算
//						this.totalSalGroupCount = this.totalSalGroupCount + salDto.getSalGroupCountSum();
//						this.totalSalHeadCount = this.totalSalHeadCount + salDto.getSalHeadCountSum();
//						this.totalSalTotal = this.totalSalTotal + salDto.getSalTotalSum();
//						if( this.max1 < salDto.getSalTotalSum() )this.max1 = salDto.getSalTotalSum();
//					}
//				} catch (Exception e) {
//					//小計に0セット
//					adDto.setSumSalGroupCount( 0L );
//					adDto.setSumSalHeadCount( 0L );
//					adDto.setSumSalTotal( 0L );
//				}
//
//		}
//
//		return analyzeDataList;
//	}

//	/**
//	 * 指定期間分の日付をリストに格納(曜日指定)
//	 * @return
//	 */
//	protected List<AnalyzeDataDto> setAnalyzeTermDateByWeek( final Integer companyCd, final Timestamp analyzeSta, final Timestamp analyzeEnd, final String weekCd ) {
//
//		final List <AnalyzeDataDto> unitPriceList = new ArrayList<AnalyzeDataDto>();
//
//		// 開始日付・終了日付をlongにキャスト
//		final String staStr = GrDate.timestampToStr( analyzeSta, "yyyyMMdd" );
//		final long staLong = Long.valueOf( staStr );
//		final String endStr = GrDate.timestampToStr( analyzeEnd, "yyyyMMdd" );
//		final long endLong = Long.valueOf( endStr );
//
//		// 期間分の日付をリストに格納
//		Timestamp ts = analyzeSta;
//		String newWeekCd = this.getWeekCd( ts );
//		String weekText = GrDate.getDayOfWeek( ts );
//		boolean holidayFlg = this.isHoliday( companyCd, ts );
//		AnalyzeDataDto anaDto;
//		if( newWeekCd.equals(weekCd) ){
//			anaDto =  new AnalyzeDataDto( ts, newWeekCd, "(" + weekText + ")", holidayFlg );
//			anaDto.setOpenDate( new Date( ts.getTime() ) );
//			unitPriceList.add( anaDto );	// 最初の1日を格納
//		}
//		for( long i=staLong; i<endLong; ) {
//
//			final Calendar cal = Calendar.getInstance();
//			cal.setTime( ts );
//			cal.add( Calendar.DATE, 1 );
//			final java.util.Date date = cal.getTime();
//			ts = GrDate.dateToTimestamp( date );
//			newWeekCd = this.getWeekCd( ts );
//			if( newWeekCd.equals(weekCd) ){
//				weekText = "(" + GrDate.getDayOfWeek( ts ) + ")";
//				holidayFlg = this.isHoliday( companyCd, ts );
//				anaDto =  new AnalyzeDataDto( ts, newWeekCd, weekText, holidayFlg );
//				anaDto.setOpenDate( new Date( date.getTime() ) );
//				unitPriceList.add( anaDto );
//			}
//
//			final String dateStr = GrDate.dateToStr( date, "yyyyMMdd" );
//			i = Long.valueOf( dateStr );
//		}
//
//		return unitPriceList;
//	}


//	/**
//	 * 曜日の集計処理
//	 * @param analyzeDataList
//	 * @return
//	 */
//	public List<AnalyzeDataDto> analyzeTargetDataByWeekly( final Integer companyCd, final List<AnalyzeDataDto> analyzeDataList, final String selectHaUserId, final String selectSalConsumerKbn ) {
//		//最大値初期化
//		this.max1 = 0L;
//
//		SalesSKey skey = new SalesSKey();
//		//会社コードセット
//		skey.setSchCompanyCd(companyCd);
//		//検索顧客担当コード(任意)
//		skey.setSchSalKyaTantouCd( "".equals(selectHaUserId) ? null : selectHaUserId );
//		//検索消費者種別（任意）
//		skey.setSchSalConsumerKbn( "".equals(selectSalConsumerKbn) ? null : selectSalConsumerKbn );
//		Date openDate = null;
//		for( AnalyzeDataDto adDto : analyzeDataList ) {
//			 try {
//				openDate = GrDate.timestampToDate( adDto.getUpSalesDate());
//
//					//集計営業日セット
//					skey.setSchOpenDate( openDate );
//					SalesExpDto salDto = this.salesExpDao.selectSalesSum(skey);
//
//					if(  null == salDto.getSalHeadCountSum() ) {
//						//小計に0セット
//						adDto.setSumSalGroupCount( 0L );
//						adDto.setSumSalHeadCount( 0L );
//						adDto.setSumSalTotal( 0L );
//					} else {
//						//小計にセット
//						adDto.setSumSalGroupCount( salDto.getSalGroupCountSum() );
//						adDto.setSumSalHeadCount( salDto.getSalHeadCountSum() );
//						adDto.setSumSalTotal( salDto.getSalTotalSum() );
//						if( this.max1 < salDto.getSalTotalSum() )this.max1 = salDto.getSalTotalSum();
//					}
//				} catch (Exception e) {
//					//小計に0セット
//					adDto.setSumSalGroupCount( 0L );
//					adDto.setSumSalHeadCount( 0L );
//					adDto.setSumSalTotal( 0L );
//				}
//		}
//
//		return analyzeDataList;
//	}


	/**
	 * 店舗のFastOpenTime取得
	 * @param companyCd
	 * @return
	 */
	public Time getFastOpenTime(Integer companyCd,Integer officeCd){

		return this.changeDateTimeDao.selFastOpenTimeByCompanyCdOfficeCd(companyCd,officeCd);

	}

	/**
	 * 一番早い営業開始時間から時間帯リスト２４時間分取得
	 * 	曜日毎に営業開始日登録可能の為、営業開始時間の一番早いのを基準に設定
	 * @return
	 */
	public List<AnalyzeDataDto> setAnalyzeTermTimely( final Integer companyCd, final Integer officeCd ) {
		//時間帯リスト生成
		final List <AnalyzeDataDto> unitPriceList = new ArrayList<AnalyzeDataDto>();
		//営業時間のチェック(営業開始時間)
		int fastInt = 0;
		if( !this.validateTermAnalyze(companyCd, officeCd) ){

			//FastOpenTime取得
			final String fastStr = this.getFastOpenTime(companyCd,officeCd).toString().substring(0, 2);
			fastInt = Integer.valueOf(fastStr);
		}
		//開始日セット
		AnalyzeDataDto anaDto = new AnalyzeDataDto(null,null,null,false);
		//時間対セット
		anaDto.setTimely(fastInt);
		//グループ小計初期化
		anaDto.setSumSalGroupCount(0L);
		//来店数小計初期化
		anaDto.setSumSalHeadCount(0L);
		//売上高小計初期化
		anaDto.setSumSalTotal(0L);
		//初回リストに追加
		unitPriceList.add(anaDto);
		for( int i = this.addI(fastInt) ; i != fastInt ; i = this.addI(i) ){
			anaDto = new AnalyzeDataDto(null,null,null,false);
			//時間対セット
			anaDto.setTimely(i);
			//グループ小計初期化
			anaDto.setSumSalGroupCount(0L);
			//来店数小計初期化
			anaDto.setSumSalHeadCount(0L);
			//売上高小計初期化
			anaDto.setSumSalTotal(0L);
			//リストにセット
			unitPriceList.add(anaDto);
		}
		return unitPriceList;
	}

	/**
	 * 売上集計項目クリア
	 */
	private void saleDataClear(){
		this.totalSadAmount = 0L;
		this.totalSalGroupCount = 0L;
		this.totalSalHeadCount = 0L;
		this.totalSalFirstHeadCount = 0L;
		this.totalSalRepeaterHeadCount = 0L;
		this.totalSalNominateCount = 0L;
		this.totalSalTotalPerHeadCnt = new BigDecimal(0);
		this.totalSalTotal = 0L;
		this.totalAveSadAmount = 0F;
		this.totalAveSalGroupCount = 0F;
		this.totalAveSalHeadCount = 0F;
		this.totalAveSalTotal = 0F;
		this.max1 = 0L;

	}

	/**
	 * 売上集計項目クリア
	 */
	private void saleDataClearByGoods(){

		this.totalSadAmount = 0L;
		this.totalSalTotal = 0L;
		this.totalAveSadAmount = 0F;
		this.totalAveSalTotal = 0F;
		this.max1 = 0L;

	}

	/**
	 *　売上集計データセット
	 */
	private void analyzeDataDtoSet( AnalyzeDataDto adDto, SalesExpDto salDto ){

		if(  null == salDto.getSalHeadCountSum() ) {
			//小計に0セット
			adDto.setSumSalGroupCount( 0L );
			adDto.setSumSalHeadCount( 0L );
			adDto.setSumSalTotal( 0L );
			adDto.setSumSalFirstHeadCount( 0L );
			adDto.setSumSalRepeaterHeadCount( 0L );
			adDto.setSumSalNominateCount( 0L );
			adDto.setSumSalTotalPerHeadCnt( new BigDecimal(0) );
			adDto.setAveSalGroupCount( 0F );
			adDto.setAveSalHeadCount( 0F );
			adDto.setAveSalTotal( 0F );
			adDto.setAveSalFirstHeadCount( 0F );
			adDto.setAveSalRepeaterHeadCount( 0F );
			adDto.setAveSalNominateCount( 0F );
			adDto.setDetailDispFlg(false);
		} else {
			//小計にセット
			adDto.setSumSalGroupCount( salDto.getSalGroupCountSum() );
			adDto.setSumSalHeadCount( salDto.getSalHeadCountSum() );
			adDto.setSumSalTotal( salDto.getSalTotalSum() );
			adDto.setSumSalFirstHeadCount( salDto.getSalFirstHeadCountSum() );
			adDto.setSumSalRepeaterHeadCount( salDto.getSalRepeaterHeadCountSum() );
			adDto.setSumSalNominateCount( salDto.getSalNominateCountSum() );
			adDto.setSumSalTotalPerHeadCnt(salDto.getSalTotalPerHeadCnt());
			adDto.setAveSalGroupCount( salDto.getSalGroupCountAve() );
			adDto.setAveSalHeadCount( salDto.getSalHeadCountAve() );
			adDto.setAveSalTotal( salDto.getSalTotalAve() );
			adDto.setAveSalFirstHeadCount( salDto.getSalFirstHeadCountAve() );
			adDto.setAveSalRepeaterHeadCount( salDto.getSalRepeaterHeadCountAve() );
			adDto.setAveSalNominateCount( salDto.getSalNominateCountAve() );
			adDto.setDetailDispFlg(true);


			// 返品(負数)対応
			if(0 > adDto.getSumSalHeadCount() || 0 > adDto.getSumSalTotal()) {
				// 客単価は算出しない
				adDto.setSumSalTotalPerHeadCnt( BigDecimal.ZERO );
			}


			//合計に加算
			this.totalSalGroupCount += salDto.getSalGroupCountSum();
			this.totalSalHeadCount += salDto.getSalHeadCountSum();
			if (salDto.getSalFirstHeadCountSum() != null) this.totalSalFirstHeadCount += salDto.getSalFirstHeadCountSum();
			if (salDto.getSalRepeaterHeadCountSum() != null) this.totalSalRepeaterHeadCount += salDto.getSalRepeaterHeadCountSum();
			if (salDto.getSalNominateCountSum() != null) this.totalSalNominateCount += salDto.getSalNominateCountSum();
			this.totalSalTotal = this.totalSalTotal + salDto.getSalTotalSum();
			//売上高が最大値を超える場合代入
			if( this.max1 < salDto.getSalTotalSum() )this.max1 = salDto.getSalTotalSum();
		}

	}

	/**
	 *　売上集計データセット（商品別）
	 */
	private void analyzeDataDtoSetByGoods( AnalyzeDataDto adDto, SalesExpDto salDto ){

		// 販売数・合計金額取得
		if(  null == salDto.getSadAmountSum() ) {
			//小計に0セット
			adDto.setSumSadAmount( 0L );
			adDto.setSumSalTotal( 0L );
			adDto.setAveSadAmount( 0F );
			adDto.setAveSalTotal( 0F );
		} else {
			//小計にセット
			adDto.setSumSadAmount( salDto.getSadAmountSum() );
			adDto.setSumSalTotal( salDto.getSalTotalSum() );
			adDto.setAveSadAmount( salDto.getSadAmountAve() );
			adDto.setAveSalTotal( salDto.getSalTotalAve() );
			//合計に加算
			this.totalSadAmount = this.totalSadAmount +  salDto.getSadAmountSum() ;
			this.totalSalTotal = this.totalSalTotal + salDto.getSalTotalSum();
			//販売数が最大値を超える場合代入
			if( this.max1 < salDto.getSadAmountSum() )this.max1 = salDto.getSadAmountSum();
		}
	}

	/**
	 * 合計平均値セット
	 * @param SchAveCount　平均母体数
	 */
	private void totalAveSet( Integer SchAveCount ){

		if( null == SchAveCount || 0 == SchAveCount) return;

		this.totalAveSalGroupCount = this.totalSalGroupCount.floatValue() / SchAveCount;
		this.totalAveSalHeadCount = this.totalSalHeadCount.floatValue() / SchAveCount;
		this.totalAveSalTotal = this.totalSalTotal.floatValue() / SchAveCount;
		this.totalAveSalFirstHeadCount = this.totalSalFirstHeadCount.floatValue() / SchAveCount;
		this.totalAveSalRepeaterHeadCount = this.totalSalRepeaterHeadCount.floatValue() / SchAveCount;
		this.totalAveSalNominateCount = this.totalSalNominateCount.floatValue() / SchAveCount;
		this.totalSalTotalPerHeadCnt = new Long(0).equals(this.totalSalHeadCount) ? new BigDecimal(0) : new BigDecimal(this.totalSalTotal).divide(new BigDecimal(this.totalSalHeadCount),1,BigDecimal.ROUND_HALF_UP);

	}

	/**
	 * 合計平均値セット（商品別）
	 * @param SchAveCount　平均母体数
	 */
	private void totalAveSetByGoods( Integer SchAveCount ){

		if( null == SchAveCount || 0 == SchAveCount) return;

		this.totalAveSadAmount = (float)this.totalSadAmount / (float)SchAveCount;
		this.totalAveSalTotal = (float)this.totalSalTotal / (float)SchAveCount;

	}


	/**
	 * 時間帯売上リスト取得
	 * @param companyCd
	 * @param kijyunDate
	 * @param kijyunDateEnd
	 * @param haUserId			[任意]　全検索：null
	 * @param schSalConsumerKbn	[任意]　全検索：null
	 * @return
	 */
	public List<AnalyzeDataDto> getAnalyzeTermTimely(
			final Integer companyCd,
			final Integer officeCd,
			final Date kijyunDate,
			final Date kijyunDateEnd,
			final String haUserId,
			final String schSalConsumerKbn,
			final boolean firstAndRepeaterFlg,
			final boolean nominateFlg,
			final boolean isZeinuki){

		//売上集計データクリア
		this.saleDataClear();

		//時間帯リスト生成
		final List<AnalyzeDataDto> analyzeDataList = this.setAnalyzeTermTimely(companyCd, officeCd);
		//検索キーセット
		SalesSKey skey = new SalesSKey();
		//会社コードセット
		skey.setSchCompanyCd( companyCd );
		//支店コードセット（店舗コード）
		skey.setSchOfficeCd( officeCd );
		//販促ユーザＩＤセット（任意:検索顧客担当ID）
		skey.setSchSalKyaTantouCd( haUserId );
		//消費者種別セット（任意：検索消費者種別）
		skey.setSchSalConsumerKbn(schSalConsumerKbn);
		//集計開始営業日セット
		skey.setStartOpenDate( kijyunDate );
		//集計終了営業日セット
		skey.setEndOpenDate( kijyunDateEnd );
		//参照期間定休日取得
		int holCnt = this.holidayDao.selHolidayListByBiteen(companyCd, officeCd, kijyunDate, kijyunDateEnd, "yyyy-MM-dd", null );
		//集計母体数セット
		skey.setSchAveCount( GrDate.differenceDays( kijyunDateEnd, kijyunDate ) - holCnt + 1  );
		//新規・リピート取得フラグ
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg);
		//指名数取得フラグ
		skey.setNominateFlg(nominateFlg);
		//指名数取得フラグ
		skey.setNominateFlg(nominateFlg);
		//税抜フラグ
		skey.setIsZeinuki(isZeinuki);
		//集計開始
		for( AnalyzeDataDto adDto : analyzeDataList ) {

			//時間帯String生成
			if( adDto.getTimely() <= 9 ){
				skey.setTimely( "0" + Integer.toString(adDto.getTimely()) );
			}else{
				skey.setTimely( Integer.toString(adDto.getTimely()) );
			}

			SalesExpDto salDto = this.salesExpDao.selectSalesSum(skey, isDbVerUnder9());

			//売上データセット
			this.analyzeDataDtoSet( adDto, salDto );

		}

		//合計平均セット
		this.totalAveSet( skey.getSchAveCount() );

		return analyzeDataList;
	}

	public Long getTotalSalGroupCount() {
		return totalSalGroupCount;
	}

	/**
	 * 曜日毎集計表作成
	 * @return
	 */
	public List<AnalyzeDataDto> setAnalyzeTermWeekly(
			final Integer companyCd,
			final Integer officeCd,
			final Date kijyunDate,
			final Date kijyunDateEnd,
			final Integer fastWeekCd) {

		//時間帯リスト生成
		final List <AnalyzeDataDto> unitPriceList = new ArrayList<AnalyzeDataDto>();

		//開始日セット
		AnalyzeDataDto anaDto = new AnalyzeDataDto(null,null,null,false);
		//初回曜日コードセット
		anaDto.setWeekCd(fastWeekCd.toString());
		//曜日テキストセット
		anaDto.setWeekText( this.getWeekText(fastWeekCd));
		//参照曜日数取得
		this.searchWeekCnt(companyCd, officeCd, kijyunDate, kijyunDateEnd, anaDto);
		//グループ小計初期化
		anaDto.setSumSalGroupCount(0L);
		//来店数小計初期化
		anaDto.setSumSalHeadCount(0L);
		//売上高小計初期化
		anaDto.setSumSalTotal(0L);
		//初回リストに追加
		unitPriceList.add(anaDto);
		for( Integer i = this.addWeekCd(fastWeekCd) ; !i.equals(fastWeekCd) ; i = this.addWeekCd(i) ){
			anaDto = new AnalyzeDataDto(null,null,null,false);
			//曜日コードセット
			anaDto.setWeekCd( i.toString() );
			//曜日テキストセット
			anaDto.setWeekText( this.getWeekText(i));
			//参照曜日数取得
			this.searchWeekCnt(companyCd, officeCd, kijyunDate, kijyunDateEnd, anaDto);
			//グループ小計初期化
			anaDto.setSumSalGroupCount(0L);
			//来店数小計初期化
			anaDto.setSumSalHeadCount(0L);
			//売上高小計初期化
			anaDto.setSumSalTotal(0L);
			//リストにセット
			unitPriceList.add(anaDto);
		}
		return unitPriceList;
	}

	/**
	 * 参照期間内曜日数取得
	 * @param companyCd
	 * @param kijyunDate
	 * @param kijyunDateEnd
	 * @param anaDto
	 */
	private void searchWeekCnt(final Integer companyCd, final Integer officeCd, final Date kijyunDate, final Date kijyunDateEnd ,AnalyzeDataDto anaDto){
		//参照期間定休日取得
		int holCnt = this.holidayDao.selHolidayListByBiteen(companyCd, officeCd, kijyunDate, kijyunDateEnd, HmConst.FORMAT_YYYYMMDD, Integer.valueOf( anaDto.getWeekCd() ) - 1  );
		//対象曜日数取得
		Integer weekCnt = this.salesExpDao.selectWeekCount( kijyunDate, kijyunDateEnd , Integer.valueOf(anaDto.getWeekCd()) );
		//対象曜日数セット
		anaDto.setWeekCount( weekCnt - holCnt );
	}

	/**
	 * 曜日コードから表示曜日取得
	 * @param i
	 * @return
	 */
	public String getWeekText(Integer i) {

		switch (i) {
		case 1:
			return "日";
		case 2:
			return "月";
		case 3:
			return "火";
		case 4:
			return "水";
		case 5:
			return "木";
		case 6:
			return "金";
		case 7:
			return "土";
		default:
			return null;
		}

	}

	/**
	 * 曜日帯売上リスト取得
	 * @param companyCd
	 * @param kijyunDate
	 * @param kijyunDateEnd
	 * @return
	 */
	public List<AnalyzeDataDto> getAnalyzeTermWeekly(
			final Integer companyCd,
			final Integer officeCd,
			final Date kijyunDate,
			final Date kijyunDateEnd,
			final Integer fastWeekCd,
			final String haUserId,
			final String schSalConsumerKbn,
			final boolean firstAndRepeaterFlg,
			final boolean nominateFlg,
			final boolean isZeinuki){

		Integer aveCount = 0;

		//集計データクリア
		this.saleDataClear();

		//曜日リスト生成
		final List<AnalyzeDataDto> analyzeDataList =
			this.setAnalyzeTermWeekly(companyCd, officeCd, kijyunDate, kijyunDateEnd, fastWeekCd);

		//検索キーセット
		SalesSKey skey = new SalesSKey();
		//会社コードセット
		skey.setSchCompanyCd( companyCd );
		//支店コードセット（店舗コード）
		skey.setSchOfficeCd( officeCd );
		//販促ユーザＩＤセット（任意:検索顧客担当ID）
		skey.setSchSalKyaTantouCd( haUserId );
		//検索消費者種別（任意）
		skey.setSchSalConsumerKbn( schSalConsumerKbn );
		//集計開始営業日セット
		skey.setStartOpenDate( kijyunDate );
		//集計終了営業日セット
		skey.setEndOpenDate( kijyunDateEnd );
		//新規・リピート取得フラグ
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg);
		//指名数取得フラグ
		skey.setNominateFlg(nominateFlg);
		//税抜フラグ
		skey.setIsZeinuki(isZeinuki);
		//集計開始
		for( AnalyzeDataDto adDto : analyzeDataList ) {
			//曜日コードセット
			skey.setWeekCd( adDto.getWeekCd() );
			//平均母体数セット
			skey.setSchAveCount( adDto.getWeekCount() );
			//平均母体数合計（合計平均用）
			aveCount = aveCount + adDto.getWeekCount();
			//会計集計
			SalesExpDto salDto = this.salesExpDao.selectSalesSum(skey, isDbVerUnder9());

			//集計データセット
			this.analyzeDataDtoSet( adDto, salDto );

		}

		//合計平均セット
		this.totalAveSet( aveCount );

		return analyzeDataList;

	}

	/**
	 * 商品DTO取得(過去の商品も対応)
	 * @param companyCd 	[必須]会社コード
	 * @param goodsId		[必須]商品コード
	 * @return　商品DTO
	 */
	public GoodsDto getGoodsDto( Integer companyCd, String goodsId ){
		//商品テーブル参照
		GoodsDto dto = this.goodsDao.selectById(companyCd, goodsId);

		if( null == dto ){
			//売上テーブルから取得
			dto = this.goodsDao.selectSalGdsById(companyCd, goodsId);
		}
		return dto;

	}

	/**
	 * 時間帯売上リスト取得
	 * @param companyCd
	 * @param officeCd
	 * @param kijyunDate
	 * @param kijyunDateEnd
	 * @param kijyunDateEnd
	 * @param schSalConsumerKbn	[任意]　全検索：null
	 * @return
	 */
	public List<AnalyzeDataDto> getAnalyzeTermTimelyByGoods(
			final Integer companyCd,
			final Integer officeCd,
			final Date kijyunDate,
			final Date kijyunDateEnd,
			final String gdsGoodsId,
			final String schSalConsumerKbn,
			final boolean isZeinuki){

		//集計データクリア
		this.saleDataClearByGoods();

		//営業時間のチェック
		if( this.validateTermAnalyze(companyCd, officeCd) )return null;
		//時間帯リスト生成
		final List<AnalyzeDataDto> analyzeDataList = this.setAnalyzeTermTimely(companyCd, officeCd);
		//検索期間セット
		SalesSKey skey = new SalesSKey();
		//会社コード
		skey.setSchCompanyCd(companyCd);
		//オフィスコード
		skey.setSchOfficeCd(officeCd);
		//参照開始日
		skey.setStartOpenDate( kijyunDate );
		//参照終了日
		skey.setEndOpenDate( kijyunDateEnd );
		//消費者種別セット（任意：検索消費者種別）
		skey.setSchSalConsumerKbn(schSalConsumerKbn);
		//参照期間定休日取得
		int holCnt =
			this.holidayDao.selHolidayListByBiteen(companyCd, officeCd, kijyunDate, kijyunDateEnd, "yyyy-MM-dd", null );
		//集計母体数セット
		skey.setSchAveCount( GrDate.differenceDays( kijyunDateEnd, kijyunDate ) - holCnt + 1  );
		//税抜フラグセット
		skey.setIsZeinuki( isZeinuki );

		//集計開始
		for( AnalyzeDataDto adDto : analyzeDataList ) {

			//時間帯String生成
			if( adDto.getTimely() <= 9 ){
				skey.setTimely("0" + Integer.toString(adDto.getTimely()));
			}else{
				skey.setTimely(Integer.toString(adDto.getTimely()));
			}

			SalesExpDto salDto = this.salesExpDao.selectSumBySkeyGoodsId( skey, gdsGoodsId, isDbVerUnder9() );

			//集計データをセット
			this.analyzeDataDtoSetByGoods(adDto, salDto);


		}

		//合計平均取得
		this.totalAveSetByGoods( skey.getSchAveCount() );

		return analyzeDataList;

	}

	/**
	 * 時間帯売上リスト取得
	 * @param companyCd
	 * @param kijyunDate
	 * @param kijyunDateEnd
	 * @return
	 */
	public List<AnalyzeDataDto> getAnalyzeTermWeeklyByGoods(
			final Integer companyCd,
			final Integer officeCd,
			final Date kijyunDate,
			final Date kijyunDateEnd,
			final Integer fastWeekCd,
			final String gdsGoodsId ,
			final String schSalConsumerKbn,
			final boolean isZeinuki){

		//集計データクリア
		this.saleDataClearByGoods();

		//営業時間のチェック
		if( this.validateTermAnalyze(companyCd, officeCd) )return null;
		//曜日リスト生成
		final List<AnalyzeDataDto> analyzeDataList =
			this.setAnalyzeTermWeekly(companyCd, officeCd, kijyunDate, kijyunDateEnd, fastWeekCd);
		//検索条件セット
		SalesSKey skey = new SalesSKey();
		skey.setSchCompanyCd(companyCd);		//会社コード
		skey.setSchOfficeCd(officeCd);			//オフィスコード
		skey.setStartOpenDate( kijyunDate );	//参照開始日
		skey.setEndOpenDate( kijyunDateEnd );	//参照終了日
		//消費者種別セット（任意：検索消費者種別）
		skey.setSchSalConsumerKbn(schSalConsumerKbn);

		//集計開始
		for( AnalyzeDataDto adDto : analyzeDataList ) {
			//参照期間定休日取得
			int holCnt = this.holidayDao.selHolidayListByBiteen(
					companyCd,
					officeCd,
					kijyunDate,
					kijyunDateEnd,
					"yyyy-MM-dd",
					Integer.valueOf( adDto.getWeekCd() ) - 1  );
			//対象曜日数取得
			Integer weekCnt = this.salesExpDao.selectWeekCount(
					kijyunDate,
					kijyunDateEnd ,
					Integer.valueOf(adDto.getWeekCd()) );
			//対象曜日数セット
			adDto.setWeekCount( weekCnt - holCnt );
			//曜日コードセット
			skey.setWeekCd(adDto.getWeekCd());
			//集計母体数セット
			skey.setSchAveCount( adDto.getWeekCount() );
			//税抜フラグセット
			skey.setIsZeinuki(isZeinuki);
			//集計
			SalesExpDto salDto = this.salesExpDao.selectSumBySkeyGoodsId( skey, gdsGoodsId, isDbVerUnder9() );

			//集計データセット
			this.analyzeDataDtoSetByGoods(adDto, salDto);

		}
		//合計平均セット
		this.totalAveSetByGoods( GrDate.differenceDays(kijyunDateEnd, kijyunDate) + 1  );


		return analyzeDataList;

	}

//	/**
//	 * 時間帯集計（商品用）
//	 * @param analyzeDataList
//	 * @return
//	 */
//	public List<AnalyzeDataDto> analyzeTargetDataByTimelyGoods(
//			final Integer companyCd,
//			final Integer officeCd,
//			final String selectGoodsId,
//			final Integer timely,
//			final List<AnalyzeDataDto> analyzeDataList ) {
//
//		//最大値初期化
//		this.max1 = 0L;
//
//		//時間帯曜日帯共にnullの場合
//		if( null == timely )return null;
//
//		//会計日一覧内データセット
//		for( AnalyzeDataDto adDto : analyzeDataList ) {
//
//			//検索条件セットセット
//			SalesSKey skey = new SalesSKey();
//			skey.setSchCompanyCd(companyCd);
//			skey.setSchOfficeCd(officeCd);
//			skey.setSchOpenDate( adDto.getOpenDate() );
//
//			//詳細リンク様に時間帯セット
//			adDto.setTimely(timely);
//			//時間帯String生成
//			String timelyStr;
//			if( timely <= 9 ){
//				timelyStr = "0" + Integer.toString(timely);
//			}else{
//				timelyStr = Integer.toString(timely);
//			}
//			//時間帯セット
//			skey.setTimely(timelyStr);
//
//			// 販売数・合計金額取得
//			SalesExpDto salDto = this.salesExpDao.selectSumBySkeyGoodsId(skey, selectGoodsId);
//
//			if(  null == salDto || null == salDto.getSadAmountSum() ) {
//				//小計に0セット
//				adDto.setSumSadAmount( 0L );
//				adDto.setSumSalTotal( 0L );
//			} else {
//				//小計にセット
//				adDto.setSumSadAmount( salDto.getSadAmountSum() );
//				adDto.setSumSalTotal( salDto.getSalTotalSum() );
//				//販売数が最大を超える場合セット
//				if( this.max1 < salDto.getSadAmountSum() )this.max1 = salDto.getSadAmountSum();
//			}
//
//		}
//
//		return analyzeDataList;
//	}

//	/**
//	 * 曜日の集計処理（商品用）
//	 * @param analyzeDataList
//	 * @return
//	 */
//	public List<AnalyzeDataDto> analyzeTargetDataByWeeklyGoods(
//			final Integer companyCd,
//			final Integer officeCd,
//			final String selectGoodsId,
//			final String weekCd,
//			final List<AnalyzeDataDto> analyzeDataList ) {
//
//		//最大値初期化
//		this.max1 = 0L;
//
//		for( AnalyzeDataDto adDto : analyzeDataList ) {
//
////			検索条件セットセット
//			SalesSKey skey = new SalesSKey();
//			skey.setSchCompanyCd(companyCd);
//			skey.setSchOfficeCd(officeCd);
//			skey.setSchOpenDate( adDto.getOpenDate() );
//
//			// 販売数・合計金額取得
//			SalesExpDto salDto = this.salesExpDao.selectSumBySkeyGoodsId(skey, selectGoodsId);
//
//			if(  null == salDto || null == salDto.getSadAmountSum() ) {
//				//小計に0セット
//				adDto.setSumSadAmount( 0L );
//				adDto.setSumSalTotal( 0L );
//			} else {
//				//小計にセット
//				adDto.setSumSadAmount( salDto.getSadAmountSum() );
//				adDto.setSumSalTotal( salDto.getSalTotalSum() );
//				//販売数が最大値を超えたときにセット
//				if( this.max1 < salDto.getSadAmountSum() )this.max1 = salDto.getSadAmountSum();
//			}
//
//		}
//
//		return analyzeDataList;
//	}

	/**
	 * 時間帯リストをフォーム用リストで作成
	 * @author matuda
	 * @param companyCd ：会社コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getTimelyFormList( Integer companyCd, Integer officeCd )  {

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//営業開始時間内で一番早時間取得
		int fastInt = 1;
		if( !this.validateTermAnalyze( companyCd, officeCd ) ){
			//FastOpenTime取得
			final String fastStr = this.getFastOpenTime(companyCd,officeCd).toString().substring(0, 2);
			fastInt = Integer.valueOf(fastStr);
		}
		//全時間帯リストセット
		FormListDto fldto = new FormListDto( "全時間帯", "99" );
		formList.add(fldto);
		//基準の営業開始時間から２４時間取得
		for( int i = fastInt ; formList.size() <= 24 ; i = this.addI(i) ){
			fldto = new FormListDto(Integer.toString(i) + "時台", Integer.toString(i) );
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 比較表取得（グラフ）
	 * @param page
	 * @return
	 */
	protected List<SalesExpDto> goodsHikakuListDataGraphSet(SalesSKey skey ){

		if( HmConst.GOSGROUP_OLD_VALUE.equals( skey.getSchGoodsGroup() ) ){
			//過去商品比較リスト生成（売上データから取得）
			return this.salesExpDao.selectSalGoodsSumBySkey(skey);
		}else{
			//過去以外の商品比較リスト生成
			return this.salesExpDao.selectGoodsSumBySkey(skey, isDbVerUnder9());
		}
	}

//	/**
//	 * 比較表取得（担当別グラフ用）
//	 * @param page
//	 * @return
//	 */
//	protected List<SalesExpDto> tanHikakuListDataGraphSet(SalesSKey skey, boolean capacity0NonDisplayFlg ){
//
//		if( HmConst.TANGROUP_OB_VALUE.equals( skey.getSchHaUserGrpCd() ) ){
//			//過去の販促ユーザ取得
//			return this.salesExpDao.selectObSumBySkey(skey, capacity0NonDisplayFlg);
//		}else{
//			if( HmConst.TANGROUP_MUSYOZOKU_VALUE.equals( skey.getSchHaUserGrpCd() ) )skey.setSchHaUserGrpCd( HmConst.TANGROUP_MUSYOZOKU_CD );
//			//過去以外の販促ユーザーグループ指定
//			return this.salesExpDao.selectOutObSumBySkey(skey, capacity0NonDisplayFlg);
//		}
//	}

	/**
	 * 比較表グラフ（客層別グラフ用）
	 * @param skey
	 * @param goodsFlg
	 * @return
	 */
	protected List<SalesExpDto> consumerKbnHikakuLisDataGraphSet(SalesSKey skey, boolean goodsFlg){

		List<SalesExpDto> hikakuList = new ArrayList<SalesExpDto>();

		if( goodsFlg ){
			//消費者種別一覧グラフ取得（商品指定）
			hikakuList.addAll(this.salesExpDao.selectConsumerKbnSumByGoodsSkey(skey, isDbVerUnder9()));
			SalesExpDto dto = this.salesExpDao.selectSumBySkeyGoodsIdConsumerKbn(skey, skey.getSchSadGoodsId(), null, isDbVerUnder9());
			dto.setKbnName(this.hmCommonLogic.getStrParam( null, null, "hmma021.null.consumerKbn"));
			hikakuList.add(dto);

		}else{
			//消費者種別一覧グラフ取得
			hikakuList.addAll(hikakuList = this.salesExpDao.selectConsumerKbnSumBySkey(skey, isDbVerUnder9()));
			SalesExpDto dto = this.salesExpDao.selectSumBySkeyConsumerKbn(skey, null, isDbVerUnder9());
			dto.setKbnName(this.hmCommonLogic.getStrParam( null, null, "hmma021.null.consumerKbn"));
			hikakuList.add(dto);

		}

		return hikakuList;

	}

	/**
	 * 比較表取得
	 * @param page
	 * @return
	 */
	public List<HikakuDto> hikakuListDataSet(
			SalesSKey skey1,
			SalesSKey skey2,
			SalesSKey skey3,
			SalesSKey skey4,
			SalesSKey skey5,
			boolean goodsFlg, boolean tantouFlg, String beforeKbnCd, Integer companyCd){

		//比較表最大値初期化
		this.maxDataClear();
		//比較リスト生成
		List<HikakuDto> hikakuLis = new ArrayList<HikakuDto>();

		//消費者種別
//		final List<HanyouMastDto> hanList = this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_CONSUMER_KBN);
		final List<ConsumerKbnDto> hanList = this.consumerKbnDao.selectListByCompanyCd(companyCd);

		//消費者種別未登録項目生成
//		HanyouMastDto haDto = new HanyouMastDto();
		ConsumerKbnDto haDto = new ConsumerKbnDto();
		haDto.setItemName(this.hmCommonLogic.getStrParam( null, null, "hmma021.null.consumerKbn"));

		//生成した消費者種別未登録項目をセット
		hanList.add( haDto );

		//売上テーブル拡張DTO
		SalesExpDto dto = new SalesExpDto();

		//消費者種別毎の売上取得
//		for( HanyouMastDto hanDto : hanList ){
		for( ConsumerKbnDto hanDto : hanList ){

			//比較項目セット(休日の場合skey=null 休日は0を返す)
			HikakuDto hikakuDto = this.hikakuSetByConsumerKbn( hanDto );
			//比較日1（基準日）
			dto = this.getSalesDeta( skey1, goodsFlg ,tantouFlg , beforeKbnCd, hanDto.getItemCd() );
			hikakuDto.setGroupCount1(dto.getSalGroupCountSum());				//組数セット
			hikakuDto.setHeadCount1( dto.getSalHeadCountSum() );				//人数セット
			hikakuDto.setSalCnt1( dto.getSadAmountSum() );						//販売数セット
			hikakuDto.setFirstHeadCount1(dto.getSalFirstHeadCountSum());		//新規セット
			hikakuDto.setRepeaterHeadCount1(dto.getSalRepeaterHeadCountSum());	//リピートセット
//			hikakuDto.setSalTotalPerHeadCnt1(dto.getSalTotalPerHeadCnt());		//客単価セット
			hikakuDto.setNominateCount1(dto.getSalNominateCountSum());			//指名数セット
			hikakuDto.setSalTotal1( dto.getSalTotalSum() );						//売上高合計セット
			hikakuDto.setSalTotalPerHeadCnt1( dto.getSalTotalPerHeadCnt() );	//客単価セット
			// 返品(負数)対応
			if((null != dto.getSalTotalSum() && null != dto.getSalHeadCountSum()) && (0 > dto.getSalTotalSum() || 0 > dto.getSalHeadCountSum())) {
				hikakuDto.setSalTotalPerHeadCnt1(BigDecimal.ZERO);		//客単価セット
			}

			//比較日2（前日）
			dto = this.getSalesDeta( skey2, goodsFlg ,tantouFlg , beforeKbnCd, hanDto.getItemCd() );
			hikakuDto.setGroupCount2(dto.getSalGroupCountSum());				//組数セット
			hikakuDto.setHeadCount2( dto.getSalHeadCountSum() );				//人数セット
			hikakuDto.setSalCnt2( dto.getSadAmountSum() );						//販売数セット
			hikakuDto.setFirstHeadCount2(dto.getSalFirstHeadCountSum());		//新規セット
			hikakuDto.setRepeaterHeadCount2(dto.getSalRepeaterHeadCountSum());	//リピートセット
//			hikakuDto.setSalTotalPerHeadCnt2(dto.getSalTotalPerHeadCnt());		//客単価セット
			hikakuDto.setNominateCount2(dto.getSalNominateCountSum());			//指名数セット
			hikakuDto.setSalTotal2( dto.getSalTotalSum() );						//売上高合計セット
			hikakuDto.setSalPercent2( null == skey2 ? null : this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal2()));		//基準日売上比較パーセント
			hikakuDto.setSalTotalPerHeadCnt2( dto.getSalTotalPerHeadCnt() );	//客単価セット
			// 返品(負数)対応
			if((null != dto.getSalTotalSum() && null != dto.getSalHeadCountSum()) && (0 > dto.getSalTotalSum() || 0 > dto.getSalHeadCountSum())) {
				hikakuDto.setSalTotalPerHeadCnt2(BigDecimal.ZERO);		//客単価セット
			}
			if((null != hikakuDto.getSalTotal1() && null != hikakuDto.getSalTotal2()) && (0 > hikakuDto.getSalTotal1() || 0 > hikakuDto.getSalTotal2())) {
				hikakuDto.setSalPercent2( null );		//基準日売上比較パーセント
			}

			//比較日3（前週）
			dto = this.getSalesDeta( skey3, goodsFlg ,tantouFlg , beforeKbnCd, hanDto.getItemCd() ) ;
			hikakuDto.setGroupCount3(dto.getSalGroupCountSum());				//組数セット
			hikakuDto.setHeadCount3( dto.getSalHeadCountSum() );				//人数セット
			hikakuDto.setSalCnt3( dto.getSadAmountSum() );						//販売数セット
			hikakuDto.setFirstHeadCount3(dto.getSalFirstHeadCountSum());		//新規セット
			hikakuDto.setRepeaterHeadCount3(dto.getSalRepeaterHeadCountSum());	//リピートセット
//			hikakuDto.setSalTotalPerHeadCnt3(dto.getSalTotalPerHeadCnt());		//客単価セット
			hikakuDto.setNominateCount3(dto.getSalNominateCountSum());			//指名数セット
			hikakuDto.setSalTotal3( dto.getSalTotalSum() );						//売上高合計セット
			hikakuDto.setSalPercent3( null == skey3 ? null : this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal3()));		//基準日売上比較パーセント
			hikakuDto.setSalTotalPerHeadCnt3( dto.getSalTotalPerHeadCnt() );	//客単価セット
			// 返品(負数)対応
			if((null != dto.getSalTotalSum() && null != dto.getSalHeadCountSum()) && (0 > dto.getSalTotalSum() || 0 > dto.getSalHeadCountSum())) {
				hikakuDto.setSalTotalPerHeadCnt3(BigDecimal.ZERO);		//客単価セット
			}
			if((null != hikakuDto.getSalTotal1() && null != hikakuDto.getSalTotal3()) && (0 > hikakuDto.getSalTotal1() || 0 > hikakuDto.getSalTotal3())) {
				hikakuDto.setSalPercent3( null );		//基準日売上比較パーセント
			}

			//比較日4（前月）
			dto = this.getSalesDeta( skey4, goodsFlg ,tantouFlg , beforeKbnCd, hanDto.getItemCd() );
			hikakuDto.setGroupCount4(dto.getSalGroupCountSum());				//組数セット
			hikakuDto.setHeadCount4( dto.getSalHeadCountSum() );				//人数セット
			hikakuDto.setSalCnt4( dto.getSadAmountSum() );						//販売数セット
			hikakuDto.setFirstHeadCount4(dto.getSalFirstHeadCountSum());		//新規セット
			hikakuDto.setRepeaterHeadCount4(dto.getSalRepeaterHeadCountSum());	//リピートセット
//			hikakuDto.setSalTotalPerHeadCnt4(dto.getSalTotalPerHeadCnt());		//客単価セット
			hikakuDto.setNominateCount4(dto.getSalNominateCountSum());			//指名数セット
			hikakuDto.setSalTotal4( dto.getSalTotalSum() );						//売上高合計セット
			hikakuDto.setSalPercent4( null == skey4 ? null : this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal4()));		//基準日売上比較パーセント
			hikakuDto.setSalTotalPerHeadCnt4( dto.getSalTotalPerHeadCnt() );	//客単価セット
			// 返品(負数)対応
			if((null != dto.getSalTotalSum() && null != dto.getSalHeadCountSum()) && (0 > dto.getSalTotalSum() || 0 > dto.getSalHeadCountSum())) {
				hikakuDto.setSalTotalPerHeadCnt4(BigDecimal.ZERO);		//客単価セット
			}
			if((null != hikakuDto.getSalTotal1() && null != hikakuDto.getSalTotal4()) && (0 > hikakuDto.getSalTotal1() || 0 > hikakuDto.getSalTotal4())) {
				hikakuDto.setSalPercent4( null );		//基準日売上比較パーセント
			}

			//比較日5（前年）
			dto = this.getSalesDeta( skey5, goodsFlg ,tantouFlg , beforeKbnCd, hanDto.getItemCd() );
			hikakuDto.setGroupCount5(dto.getSalGroupCountSum());				//組数セット
			hikakuDto.setHeadCount5( dto.getSalHeadCountSum() );				//人数セット
			hikakuDto.setSalCnt5( dto.getSadAmountSum() );						//販売数セット
			hikakuDto.setFirstHeadCount5(dto.getSalFirstHeadCountSum());		//新規セット
			hikakuDto.setRepeaterHeadCount5(dto.getSalRepeaterHeadCountSum());	//リピートセット
//			hikakuDto.setSalTotalPerHeadCnt5(dto.getSalTotalPerHeadCnt());		//客単価セット
			hikakuDto.setNominateCount5(dto.getSalNominateCountSum());			//指名数セット
			hikakuDto.setSalTotal5( dto.getSalTotalSum() );						//売上高合計セット
			hikakuDto.setSalPercent5( null == skey5 ? null : this.getPercent(hikakuDto.getSalTotal1(), hikakuDto.getSalTotal5()));		//基準日売上比較パーセント
			hikakuDto.setSalTotalPerHeadCnt5( dto.getSalTotalPerHeadCnt() );	//客単価セット
			// 返品(負数)対応
			if((null != dto.getSalTotalSum() && null != dto.getSalHeadCountSum()) && (0 > dto.getSalTotalSum() || 0 > dto.getSalHeadCountSum())) {
				hikakuDto.setSalTotalPerHeadCnt5(BigDecimal.ZERO);		//客単価セット
			}
			if((null != hikakuDto.getSalTotal1() && null != hikakuDto.getSalTotal5()) && (0 > hikakuDto.getSalTotal1() || 0 > hikakuDto.getSalTotal5())) {
				hikakuDto.setSalPercent5( null );		//基準日売上比較パーセント
			}

			//売上データの有無
			if( goodsFlg ){
				//商品別売上詳細の場合購入数で判断
				if( 0 ==
					  hikakuDto.getSalCnt1()
					+ hikakuDto.getSalCnt2()
					+ hikakuDto.getSalCnt3()
	//				+ hikakuDto.getSalCnt4() //比較日4（前月）は非表示の為未チェック
					+ hikakuDto.getSalCnt5() ){
					//売上データ無し
					hikakuDto.setDataFlg( false );
				}else{
					//売上データ有り
					hikakuDto.setDataFlg( true );
					//最大値にセット
					if( this.max1 < hikakuDto.getSalCnt1() )this.max1 = hikakuDto.getSalCnt1();
					if( this.max2 < hikakuDto.getSalCnt2() )this.max2 = hikakuDto.getSalCnt2();
					if( this.max3 < hikakuDto.getSalCnt3() )this.max3 = hikakuDto.getSalCnt3();
					if( this.max4 < hikakuDto.getSalCnt4() )this.max4 = hikakuDto.getSalCnt4();
					if( this.max5 < hikakuDto.getSalCnt5() )this.max5 = hikakuDto.getSalCnt5();
				}

			}else{
//				客層別売上OR担当別詳細の場合人数で判断
				if( 0 ==
					  hikakuDto.getHeadCount1()
					+ hikakuDto.getHeadCount2()
					+ hikakuDto.getHeadCount3()
	//				+ hikakuDto.getHeadCount4() //比較日4（前月）は非表示の為未チェック
					+ hikakuDto.getHeadCount5() ){
					//売上データ無し
					hikakuDto.setDataFlg( false );
				}else{
					//売上データ有り
					hikakuDto.setDataFlg( true );
					//比較表最大にセット（最大値の色違い表示の為）
					if( this.max1 < hikakuDto.getSalTotal1() )this.max1 = hikakuDto.getSalTotal1();
					if( this.max2 < hikakuDto.getSalTotal2() )this.max2 = hikakuDto.getSalTotal2();
					if( this.max3 < hikakuDto.getSalTotal3() )this.max3 = hikakuDto.getSalTotal3();
					if( this.max4 < hikakuDto.getSalTotal4() )this.max4 = hikakuDto.getSalTotal4();
					if( this.max5 < hikakuDto.getSalTotal5() )this.max5 = hikakuDto.getSalTotal5();
				}
			}
			//比較リストにセット
			hikakuLis.add(hikakuDto);
		}
		return hikakuLis;
	}

	/**
	 * 比較項目セット
	 * @param hanDto
	 * @return
	 */
	private HikakuDto hikakuSetByConsumerKbn( ConsumerKbnDto hanDto ){

		HikakuDto hikakuDto = new HikakuDto();

		hikakuDto.setKbnCd( hanDto.getItemCd() );		//コードセット(汎用アイテムコード)
		hikakuDto.setKbnName( hanDto.getItemName() );	//区分名（汎用アイテムネーム）

		return hikakuDto;

	}

	/**
	 * 売上データ取得
	 * @param skey
	 * @param gdsGoodsId
	 * @return
	 */
	private SalesExpDto getSalesDeta( SalesSKey skey, boolean goodsFlg, boolean tantouFlg, String beforeKbnCd, String consumerKbn ){

		SalesExpDto dto = new SalesExpDto();

		if( null == skey){
				//検索キーない場合0返す（非営業日）
				dto.setSadAmountSum( 0L );
				dto.setSalGroupCountSum( 0L );
				dto.setSalHeadCountSum( 0L );
				dto.setSalFirstHeadCountSum( 0L );
				dto.setSalRepeaterHeadCountSum( 0L );
				dto.setSalNominateCountSum( 0L );
				dto.setSalTotalSum( 0L );
				dto.setSalTotalPerHeadCnt( new BigDecimal(0) );
		}else{
			//売上情報取得
			if( goodsFlg ){
				//商品IDから割引後売上高合計金額取得(商品別売上詳細で使用)
				dto = this.salesExpDao.selectSumBySkeyGoodsIdConsumerKbn(skey, beforeKbnCd, consumerKbn, isDbVerUnder9());
				if( null == dto.getSadAmountSum() )dto.setSadAmountSum( 0L );
				if( null == dto.getSalTotalSum() )dto.setSalTotalSum( 0L );
				if( null == dto.getSalTotalPerHeadCnt() )dto.setSalTotalPerHeadCnt( new BigDecimal(0) );
				return dto;
			}
//			if( tantouFlg ){
//				//担当コードから割引後売上高合計金額取得（担当別詳細で使用)
//				dto = this.salesExpDao.selectSumBySkeyTantouCdConsumerKbn(skey, beforeKbnCd, consumerKbn);
//				if( null == dto.getSalGroupCountSum() )dto.setSalGroupCountSum( 0L );
//				if( null == dto.getSalHeadCountSum() )dto.setSalHeadCountSum( 0L );
//				if( null == dto.getSalFirstHeadCountSum() )dto.setSalFirstHeadCountSum( 0L );
//				if( null == dto.getSalRepeaterHeadCountSum() )dto.setSalRepeaterHeadCountSum( 0L );
//				if( null == dto.getSalNominateCountSum() )dto.setSalNominateCountSum( 0L );
//				if( null == dto.getSalTotalSum() )dto.setSalTotalSum( 0L );
//				if( null == dto.getSalTotalPerHeadCnt() )dto.setSalTotalPerHeadCnt( new BigDecimal(0) );
//				return dto;
//			}
			//割引後売上高合計金額取得
			dto = this.salesExpDao.selectSumBySkeyConsumerKbn(skey, consumerKbn, isDbVerUnder9());
			if( null == dto.getSalGroupCountSum() )dto.setSalGroupCountSum( 0L );
			if( null == dto.getSalHeadCountSum() )dto.setSalHeadCountSum( 0L );
			if( null == dto.getSalTotalSum() )dto.setSalTotalSum( 0L );
			if( null == dto.getSalTotalPerHeadCnt() )dto.setSalTotalPerHeadCnt( new BigDecimal(0) );
		}
		return dto;
	}

	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param timely（任意：nullの場合設定しない）
	 * @param kijyunDateStart
	 * @param kijyunDateEnd
	 * @return
	 */
	public SalesSKey setSkey(
			Integer companyCd,
			Integer officeCd,
			Integer timely,
			Date kijyunDateStart,
			Date kijyunDateEnd,
			boolean firstAndRepeaterFlg,
			boolean nominateFlg,
			boolean isZeinuki) {

		//検索キーセット
		SalesSKey skey = new SalesSKey();
		//会社コードセット
		skey.setSchCompanyCd(companyCd);
		//オフィスコードセット
		skey.setSchOfficeCd(officeCd);

		//時間帯セット
		if(timely != null){
			skey.setTimely(new DecimalFormat("00").format(timely));
		}

		//検索開始営業日セット
		skey.setStartOpenDate(kijyunDateStart);
		//検索最終営業日セット
		skey.setEndOpenDate(kijyunDateEnd);

		//新規・リピート取得フラグ
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg);
		//指名数取得フラグ
		skey.setNominateFlg(nominateFlg);
		//税抜フラグ
		skey.setIsZeinuki(isZeinuki);

		return skey;
	}

	/**
	 * 売上集計リスト取得
	 * @param skey
	 * @return
	 */
	public List<SalesAddDto> getSalesAdd( final SalesSKey skey ){;
		//売上集計リスト取得
		return this.salesAddDao.selectDaysSum(skey);

	}

	/**
	 * 売上集計最大値取得
	 * @param skey
	 * @return
	 */
	public SalesAddDto getSalesAddMax( final SalesSKey skey ){
		//売上集計最大値取得
		return this.salesAddDao.selectMaxByOpenDateWeekCd(skey);

	}

	/**
	 * 売上集計合計値取得
	 * @param skey
	 * @return
	 */
	public SalesAddDto getSalesAddSum( final SalesSKey skey ){
		//売上集計合計値取得
		return this.salesAddDao.selectSumByOpenDateWeekCd(skey);

	}

	public List<SalesAddDto> getSalesAddByGoods(
			SalesSKey skey,
			String selectGoodsId) {

		//売上集計リスト取得
		return this.salesAddDao.selectSumBySkeyGoodsId(skey, selectGoodsId);
	}

	public SalesAddDto getSalesAddMaxByGoods(
		SalesSKey skey,
		String selectGoodsId) {

		//売上集計最大値取得
		return this.salesAddDao.selectMaxBySkeyGoodsId(skey, selectGoodsId);
	}

	public SalesSKey setSkeyByWeek(
			Integer companyCd,
			Integer officeCd,
			String weekCd,
			Date kijyunDateStart,
			Date kijyunDateEnd,
			boolean firstAndRepeaterFlg,
			boolean nominateFlg,
			boolean isZeinuki) {

		//検索キーセット
		SalesSKey skey = new SalesSKey();
		//会社コードセット
		skey.setSchCompanyCd(companyCd);
		//オフィスコードセット
		skey.setSchOfficeCd(officeCd);
		//曜日コードセット
		skey.setWeekCd(weekCd);
		//検索開始営業日セット
		skey.setStartOpenDate(kijyunDateStart);
		//検索最終営業日セット
		skey.setEndOpenDate(kijyunDateEnd);

		//新規・リピート取得フラグ
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg);

		//指名取得フラグ
		skey.setNominateFlg(nominateFlg);

		//税抜きフラグ
		skey.setIsZeinuki(isZeinuki);

		return skey;
	}

	public List<SalesAddDto> getSalesAddByWeek(
			SalesSKey skey,
			String selectGoodsId) {

		//売上集計リスト取得
		return this.salesAddDao.selectSumBySkeyGoodsId(skey, selectGoodsId);
	}

	public SalesAddDto getSalesAddMaxByWeek(
			SalesSKey skey,
			String selectGoodsId) {

		//売上集計最大値取得
		return this.salesAddDao.selectMaxBySkeyGoodsId(skey, selectGoodsId);
	}

	/**
	 * 商品存在チェック
	 * @param companyCd
	 * @param officeCd
	 * @param goodsGroup
	 * @return true：商品あり false：商品なし
	 */
	public boolean checkGoods(Integer companyCd, Integer officeCd, String goodsGroup) {

		//商品リスト取得
		List<GoodsDto> goodsList =
			this.getGoodsLis(
					companyCd,
					officeCd,
					goodsGroup,
					null);

		//過去の商品リスト追加
		if( GrStr.isBlank( goodsGroup ) || HmConst.GOSGROUP_OLD_VALUE.equals( goodsGroup ) ){
			goodsList.addAll( this.getOldGoodsLis(companyCd, officeCd, null) );
		}

		if (goodsList !=null && goodsList.size() > 0) {
			return true;
		}

		return false;
	}

	/**
	 * 担当存在チェック
	 * @param companyCd
	 * @param haUserGrpCd
	 * @param haUserId
	 * @return true：担当あり false：担当なし
	 */
	public boolean checkTantou(Integer companyCd, String haUserGrpCd, String haUserId) {

		//販促ユーザリスト取得
		List<HansokuUserDto> haUserList =
			this.getHaUserList(companyCd, haUserGrpCd, null, haUserId, false);

		if (haUserList !=null && haUserList.size() > 0) {
			return true;
		}

		return false;
	}

	/**
	 * ECサイトの契約有無
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 */
	public boolean isEcSiteAble(Integer companyCd, String serviceCd) {
		KounyuServiceDto kounyuServiceDto = this.kounyuServiceDao.selectById(companyCd, serviceCd);
		if (kounyuServiceDto != null) {
			return true;
		} else {
			return false;
		}
	}

	public Long getTotalSadAmount() {
		return totalSadAmount;
	}

	public Long getTotalSalHeadCount() {
		return totalSalHeadCount;
	}

	public Long getTotalSalTotal() {
		return totalSalTotal;
	}

	public float getTotalAveSadAmount() {
		return totalAveSadAmount;
	}

	public float getTotalAveSalGroupCount() {
		return totalAveSalGroupCount;
	}

	public float getTotalAveSalHeadCount() {
		return totalAveSalHeadCount;
	}

	public float getTotalAveSalTotal() {
		return totalAveSalTotal;
	}

	public Long getTotalCount1() {
		return totalCount1;
	}

	public Long getTotalCount2() {
		return totalCount2;
	}

	public Long getTotalCount3() {
		return totalCount3;
	}

	public Long getTotalCount4() {
		return totalCount4;
	}

	public Long getTotalCount5() {
		return totalCount5;
	}

	public Long getMax1() {
		return max1;
	}

	public Long getMax2() {
		return max2;
	}

	public Long getMax3() {
		return max3;
	}

	public Long getMax4() {
		return max4;
	}

	public Long getMax5() {
		return max5;
	}

	public void setMax1(Long max1) {
		this.max1 = max1;
	}

	public void setMax2(Long max2) {
		this.max2 = max2;
	}

	public void setMax3(Long max3) {
		this.max3 = max3;
	}

	public void setMax4(Long max4) {
		this.max4 = max4;
	}

	public void setMax5(Long max5) {
		this.max5 = max5;
	}


	public void setTotalAveSadAmount(float totalAveSadAmount) {
		this.totalAveSadAmount = totalAveSadAmount;
	}


	public void setTotalAveSalGroupCount(float totalAveSalGroupCount) {
		this.totalAveSalGroupCount = totalAveSalGroupCount;
	}


	public void setTotalAveSalHeadCount(float totalAveSalHeadCount) {
		this.totalAveSalHeadCount = totalAveSalHeadCount;
	}


	public void setTotalAveSalTotal(float totalAveSalTotal) {
		this.totalAveSalTotal = totalAveSalTotal;
	}


	public void setTotalSadAmount(Long totalSadAmount) {
		this.totalSadAmount = totalSadAmount;
	}


	public void setTotalSalGroupCount(Long totalSalGroupCount) {
		this.totalSalGroupCount = totalSalGroupCount;
	}


	public void setTotalSalHeadCount(Long totalSalHeadCount) {
		this.totalSalHeadCount = totalSalHeadCount;
	}


	public void setTotalSalTotal(Long totalSalTotal) {
		this.totalSalTotal = totalSalTotal;
	}

	public Long getTotalSalFirstHeadCount() {
		return totalSalFirstHeadCount;
	}

	public void setTotalSalFirstHeadCount(Long totalSalFirstHeadCount) {
		this.totalSalFirstHeadCount = totalSalFirstHeadCount;
	}

	public Long getTotalSalRepeaterHeadCount() {
		return totalSalRepeaterHeadCount;
	}

	public void setTotalSalRepeaterHeadCount(Long totalSalRepeaterHeadCount) {
		this.totalSalRepeaterHeadCount = totalSalRepeaterHeadCount;
	}

	public BigDecimal getTotalSalTotalPerHeadCnt() {
		return totalSalTotalPerHeadCnt;
	}

	public void setTotalSalTotalPerHeadCnt(BigDecimal totalSalTotalPerHeadCnt) {
		this.totalSalTotalPerHeadCnt = totalSalTotalPerHeadCnt;
	}
	/**
	 * @return totalAveSalFirstHeadCount
	 */
	public float getTotalAveSalFirstHeadCount() {
		return totalAveSalFirstHeadCount;
	}

	/**
	 * @param totalAveSalFirstHeadCount セットする totalAveSalFirstHeadCount
	 */
	public void setTotalAveSalFirstHeadCount(float totalAveSalFirstHeadCount) {
		this.totalAveSalFirstHeadCount = totalAveSalFirstHeadCount;
	}

	/**
	 * @return totalAveSalRepeaterHeadCount
	 */
	public float getTotalAveSalRepeaterHeadCount() {
		return totalAveSalRepeaterHeadCount;
	}

	/**
	 * @return totalSalNominateCount
	 */
	public Long getTotalSalNominateCount() {
		return totalSalNominateCount;
	}

	/**
	 * @param totalSalNominateCount セットする totalSalNominateCount
	 */
	public void setTotalSalNominateCount(Long totalSalNominateCount) {
		this.totalSalNominateCount = totalSalNominateCount;
	}

	/**
	 * @return totalAveSalNominateCount
	 */
	public float getTotalAveSalNominateCount() {
		return totalAveSalNominateCount;
	}

	/**
	 * @param totalAveSalNominateCount セットする totalAveSalNominateCount
	 */
	public void setTotalAveSalNominateCount(float totalAveSalNominateCount) {
		this.totalAveSalNominateCount = totalAveSalNominateCount;
	}

	/**
	 * @param totalAveSalRepeaterHeadCount セットする totalAveSalRepeaterHeadCount
	 */
	public void setTotalAveSalRepeaterHeadCount(float totalAveSalRepeaterHeadCount) {
		this.totalAveSalRepeaterHeadCount = totalAveSalRepeaterHeadCount;
	}

	/* Add start n.shinki 年代マスタの設定 */
	/**
	 * 年代種別名の取得
	 */
	public String getConsumerKbnName( Integer companyCd, String consumerKbnCd ){

		ConsumerKbnDto consumerKbnDto = this.consumerKbnDao.selectByConsumerKbnCd(companyCd, consumerKbnCd);

		return consumerKbnDto.getConsumerKbnName();

	}
	/**
	 * 年代種別リストの取得
	 */
	public List<ConsumerKbnDto> getCutItemNameLis( Integer companyCd, Integer cutItemNameSize ){

		return this.consumerKbnDao.selectCutConsumerKbnNameDsp(companyCd, cutItemNameSize);

	}
	/* Add end n.shinki 年代マスタの設定 */


	/***
	 * 店舗件数取得
	 * @author kakuta
	 *
	 * @param page
	 * @param huDto
	 * @return
	 */
	public int selectJissekiCnt(final Hmma021A0Page page, final HansokuUserDto huDto) {

		return this.tenpoJissekiDao.selectTenpoJissekiCnt(huDto.getCompanyCd(),Integer.valueOf(page.schTenpoGroup));
	}

	/**
	 * (勤怠簿)勤怠時間情報の取得
	 * @param companyCd
	 * @param haUserId
	 * @param sTime
	 * @param eTime
	 * @return
	 */
	public HaUserAttendanceDto selectTotalAttendanceTimeByTerm(Integer companyCd, String haUserId,
			Integer officeCd , String sTime, String eTime) {
		return this.haUserAttendanceDao.selectTotalAttendanceTimeByTerm(companyCd, haUserId, officeCd , sTime, eTime);
	}


//その場集計はやめる
//	/**
//	 * 売上集計作成
//	 * @param companyCd
//	 * @param officeCd
//	 * @param startDate
//	 * @param endDate
//	 * @param haUserId
//	 */
//	public void createSalesDailySummary(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId){
//		if(this.isRealTimeSummary(companyCd, startDate))return;
//		//店舗が指定されていて、1営業日の場合のみ再集計する
//		if(companyCd != null && officeCd != null && !GrStr.isBlank(startDate) && !GrStr.isBlank(endDate) && GrStr.compareString(startDate, endDate)){
//			this.salesDailySummaryLogic.insertSalesDailySummaryTask(companyCd, officeCd, startDate, endDate, haUserId);
//			this.salesDailySummaryLogic.create(companyCd, officeCd, startDate, endDate, haUserId);
//		}
//	}

	/**
	 * 今月か？
	 *  今月:true
	 *  今月以外:false
	 * @return
	 */
	protected boolean isThisMonth(Integer year, Integer month){
		if(year == null)return false;
		if(month == null)return false;
		//年(基準年)が今年で月(基準月)が今月の場合trueを返す それ以外falseを返す
		return GrDate.getNowYear() == year && GrDate.getNowMonth() == month;
	}

	/**
	 * 最初の営業日の年の1月1日を取得する
	 * @param companyCd
	 * @return
	 */
	public Date getFirstOpenDateYear(Integer companyCd){

		Date firstOpenDate = this.salesExpDao.selectFirstOpenDate(companyCd);

		if(firstOpenDate == null)return GrDate.getSysDate();

		Calendar cal = Calendar.getInstance();
		cal.setTime(firstOpenDate);

		Integer firstOpenDateYear = cal.get(Calendar.YEAR);

		return GrDate.changeDate(firstOpenDateYear, 1, 1);
	}

	/**
	 * 売掛金前日残高
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kijyunDate
	 * @return
	 */
	public Long selectBeforeReceivable(Integer companyCd, Integer officeCd, Date kijyunDate) {
		String openDate = GrDate.dateToStr(GrDate.addDate(kijyunDate, -1), "yyyyMMdd");
		Long beforeReceivable = this.salesDailySummaryDao.selectBeforeReceivable(companyCd, officeCd, openDate);
		return beforeReceivable == null ? 0 : beforeReceivable;
	}

	/**
	 * 商品部門取得
	 */
	public List<GoodsSectionDto> selectGoodsSection(Integer companyCd){
		return this.goodsSectionDao.selectListByExistGoodsGroup(companyCd);
	}

	/**
	 * 帳票からの売上集計を実行しない true
	 * @param companyCd
	 * @return
	 */
	public boolean isNoExecuteWebSalesDailySummary(Integer companyCd) {
		return salesDailySummaryLogic.isNoExecuteWebSalesDailySummary(companyCd);
	}

	/**
	 * 未処理データが存在するか？ true:存在する false:存在しない
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	public boolean isSalesUnattended(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId) {
		return salesDailySummaryLogic.isSalesUnattended(companyCd, officeCd, startDate, endDate, haUserId);
	}

	/**
	 * 累計設定
	 * @author kakuta
	 */
	public void setCumulative(List<SalesTechSellDto> salesTechSellItems) {
		SalesTechSellDto prevStsDto = new SalesTechSellDto();
		for (SalesTechSellDto stsDto: salesTechSellItems) {
			//客数累計
			stsDto.setSalHeadCountCumulative(prevStsDto.getSalHeadCountCumulative() + stsDto.getSalHeadCount());
			//技術累計：金種別：現金
			stsDto.setSalDepositCashSumCumulative1(prevStsDto.getSalDepositCashSumCumulative1() + stsDto.getSalDepositCashSum1());
			//技術累計：金種別：クレジット
			stsDto.setSalDepositCreditSumCumulative1(prevStsDto.getSalDepositCreditSumCumulative1() + stsDto.getSalDepositCreditSum1());
			//技術累計：金種別：金券
			stsDto.setSalDepositTicketSumCumulative1(prevStsDto.getSalDepositTicketSumCumulative1() + stsDto.getSalDepositTicketSum1());
			//技術累計：金種別：売掛金
			stsDto.setSalDepositReceivableSumCumulative1(prevStsDto.getSalDepositReceivableSumCumulative1() + stsDto.getSalDepositReceivableSum1());
			//店販累計：金種別：現金
			stsDto.setSalDepositCashSumCumulative2(prevStsDto.getSalDepositCashSumCumulative2() + stsDto.getSalDepositCashSum2());
			//店販累計：金種別：クレジット
			stsDto.setSalDepositCreditSumCumulative2(prevStsDto.getSalDepositCreditSumCumulative2() + stsDto.getSalDepositCreditSum2());
			//店販累計：金種別：金券
			stsDto.setSalDepositTicketSumCumulative2(prevStsDto.getSalDepositTicketSumCumulative2() + stsDto.getSalDepositTicketSum2());
			//店販累計：金種別：売掛金
			stsDto.setSalDepositReceivableSumCumulative2(prevStsDto.getSalDepositReceivableSumCumulative2() + stsDto.getSalDepositReceivableSum2());
			//合計累計：金種別：現金
			stsDto.setSalDepositCashSumCumulative3(prevStsDto.getSalDepositCashSumCumulative3() + stsDto.getSalDepositCashSum3());
			//合計累計：金種別：クレジット
			stsDto.setSalDepositCreditSumCumulative3(prevStsDto.getSalDepositCreditSumCumulative3() + stsDto.getSalDepositCreditSum3());
			//合計累計：金種別：金券
			stsDto.setSalDepositTicketSumCumulative3(prevStsDto.getSalDepositTicketSumCumulative3() + stsDto.getSalDepositTicketSum3());
			//合計累計：金種別：売掛金
			stsDto.setSalDepositReceivableSumCumulative3(prevStsDto.getSalDepositReceivableSumCumulative3() + stsDto.getSalDepositReceivableSum3());

			prevStsDto = stsDto;
		}
	}

	/**
	 * 使用割引券 割引額・客数取得
	 * @param companyCd			会社コード
	 * @param kijyunDateFrom	基準日(自)
	 * @param kijyunDateTo		基準日(至)
	 * @param srthItems			日別集計データ
	 * @param dtGoodsTitleItems 割引券 商品割引名称リスト
	 * @param dtTotalTitleItems 割引券 合計割引名称リスト
	 * @param srth
	 * @return
	 */
    public void getDiscountTicketList(Integer companyCd, String kijyunDateFrom, String kijyunDateTo, List<SalesResultsTantouHikakuDto> srthItems, List<DiscountTicketDto> dtGoodsTitleItems, List<DiscountTicketDto> dtTotalTitleItems, SalesResultsTantouHikakuDao srth,boolean dispZeinuki) {
    	try {
	    	try {
	    		//一時テーブルが存在する場合消す
	    		if(srth.selectExistTable()){
	    			srth.deleteTableDiscountTicketTotalCountAndPrice();
	    		}
				if (hmCommonLogic.isCustomizeESALON(companyCd)) {
					srth.createTableDiscountTicketTotalCountAndPricePerpetuation(companyCd,
							GrDate.dateToStr(GrDate.strToDate3(kijyunDateFrom, "yyyyMMdd"), "yyyy-MM-dd"),
							GrDate.dateToStr(GrDate.strToDate3(kijyunDateTo, "yyyyMMdd"), "yyyy-MM-dd"));
				} else {
					if (kijyunDateFrom.equals(kijyunDateTo)) {
						srth.createTableDiscountTicketTotalCountAndPrice(companyCd,
								GrDate.dateToStr(GrDate.strToDate3(kijyunDateFrom, "yyyyMMdd"), "yyyy/MM/dd"),
								GrDate.dateToStr(GrDate.strToDate3(kijyunDateTo, "yyyyMMdd"), "yyyy/MM/dd"),dispZeinuki);
					} else {
						srth.createTableDiscountTicketTotalCountAndPriceMonth(companyCd,
								GrDate.dateToStr(GrDate.strToDate3(kijyunDateFrom, "yyyyMMdd"), "yyyy/MM/dd"), dispZeinuki);
					}
				}
			} catch (ParseException e) {	// 自動生成された catch ブロック
				e.printStackTrace();
			}
			srth.createIndexDiscountTicketTotalCountAndPrice();

			// 使用割引券IDをListに詰める
			List<Integer> discountTicketIds = new ArrayList<Integer>();
			for (DiscountTicketDto dtdList : dtGoodsTitleItems) {
				discountTicketIds.add(dtdList.getDiscountTicketId());
			}
			// クエリ用のスタッフ名Listを詰める & Mapの枠を作る
			List<String> srthHaUserIds = new ArrayList<String>();
			Map<String, ArrayList<SalesReportDiscountTicketGoodsDto>> srdtgGoodsListMap = new HashMap<String, ArrayList<SalesReportDiscountTicketGoodsDto>>();
			for (SalesResultsTantouHikakuDto srthItem : srthItems) {
				srthHaUserIds.add(srthItem.getSrthHaUserId());
				srdtgGoodsListMap.put(srthItem.getSrthHaUserId(), new ArrayList<SalesReportDiscountTicketGoodsDto>());
			}

			//取得した使用割引券IDより件数・金額を取得
			List<SalesReportDiscountTicketGoodsExpDto> tmpGoodsList = null;
			if (kijyunDateFrom.equals(kijyunDateTo)) {
				tmpGoodsList = srth.selectDiscountTicketGoodsCountAndPrice(companyCd, kijyunDateFrom, kijyunDateTo, srthHaUserIds, discountTicketIds,dispZeinuki);
			} else {
				tmpGoodsList = srth.selectDiscountTicketGoodsCountAndPriceMonth(companyCd, kijyunDateFrom, srthHaUserIds, discountTicketIds,dispZeinuki);
			}
			if (null == tmpGoodsList) {
				tmpGoodsList = new ArrayList<SalesReportDiscountTicketGoodsExpDto>();
			}

			// スタッフ名別の割引券ID一覧を作成する

			// MapのValueに割引券IDを詰める
			for (SalesReportDiscountTicketGoodsExpDto srdtgItem : tmpGoodsList) {
				List<SalesReportDiscountTicketGoodsDto> l = srdtgGoodsListMap.get(srdtgItem.getSrdtgHaUserId());
				if (null != l) {
					l.add(srdtgItem.getSalesReportDiscountTicketGoodsDto());
				}
			}
			// スタッフが使用しなかった割引券ID分の空値をListに追加する
			for (String haUserId : srthHaUserIds) {
				List<SalesReportDiscountTicketGoodsDto> l = srdtgGoodsListMap.get(haUserId);
				Integer lSize = l.size();
				for (Integer addCnt = 0; addCnt < discountTicketIds.size() - lSize; addCnt++) {
					SalesReportDiscountTicketGoodsDto tmpItem = new SalesReportDiscountTicketGoodsDto();
					tmpItem.setDiscountTicketGoodsSumCnt(0);
					tmpItem.setDiscountTicketGoodsSumPrice(0L);
					l.add(tmpItem);
				}
			}

			for (SalesResultsTantouHikakuDto dto : srthItems) {
				//取得した使用割引券IDより件数・金額を取得
				List<SalesReportDiscountTicketTotalDto> tmpTotalList = new ArrayList<SalesReportDiscountTicketTotalDto>();
				for (DiscountTicketDto dtdList : dtTotalTitleItems) {
				//	SalesReportDiscountTicketTotalDto dtT = srth.selectDiscountTicketTotalCountAndPrice(companyCd, kijyunDateFrom, kijyunDateTo,  dto.getSrthHaUserId(), dtdList.getDiscountTicketId());
					SalesReportDiscountTicketTotalDto dtT = srth.selectDiscountTicketTotalCountAndPriceTemp(dto.getSrthHaUserId(), dtdList.getDiscountTicketId());
					if (dtT == null) {
						SalesReportDiscountTicketTotalDto tmpItem = new SalesReportDiscountTicketTotalDto();
						tmpItem.setDiscountTicketTotalSumCnt(0);
						tmpItem.setDiscountTicketTotalSumPrice(0L);
						tmpTotalList.add(tmpItem);
					} else {
						tmpTotalList.add(dtT);
					}
				}

				dto.setDiscountTicketGoodsItems(srdtgGoodsListMap.get(dto.getSrthHaUserId()));
				dto.setDiscountTicketTotalItems(tmpTotalList);
			}
    	} finally {
			srth.deleteTableDiscountTicketTotalCountAndPrice();
    	}
    }

    /**
     * 売上集計(パーティショニング)タスク登録
     * @param companyCd
     * @param officeCd
     * @param openDate
     * @return dtaskId
     */
	public Integer registSalesDailySummaryDTask(Integer companyCd, Integer officeCd, String openDate) {

		//売上集計(パーティショニング)タスクを取得
		List<DynamicTaskDto> dTaskList = this.dynamicTaskDao.selectByFunctionId(DTASK_PSD_FID);

		//売上集計(パーティショニング)タスクに同じ店舗の同じ営業日が無いか確認する。
		Integer dtaskId = null;
		for(DynamicTaskDto dTask : dTaskList){
			if(GrStr.compareString(companyCd.toString(), dTask.getDtParam1())
					&& GrStr.compareString(officeCd.toString(), dTask.getDtParam2())
					&& GrStr.compareString(openDate, dTask.getDtParam3()) ){
				//初期状態又は即時起動中のデータがあればそのidを取得する
				if(HmConst.TK_STS_INIT.equals(dTask.getDtStatus())
						|| HmConst.TK_STS_NONDELAY_BOOT.equals(dTask.getDtStatus())){
					dtaskId = dTask.getDtaskId();
				}
			}
		}

		//同じ店舗、同じ営業日のデータがすでにあるので、新たに登録しない
		if(dtaskId != null){
			return dtaskId;
		}

		//POS同期（下り）一時テーブル作成タスクのパラメータ作成
		List<String> dtParamList = new ArrayList<String>();
		//会社コード
		dtParamList.add(companyCd.toString());
		//オフィスコード
		dtParamList.add(officeCd.toString());
		//端末ID
		dtParamList.add(openDate);
		//即時起動
		return this.hmDynamicTaskLogic.registNonDelayDTask( DTASK_PSD_FID, companyCd, DTASK_PSD_NOTE, dtParamList, HmConst.WEB_SYSTEM_USERID);

	}

	/**
	 * 売上集計(パーティショニング)タスク終了確認
	 * @param dTaskId
	 * @return
	 */
	public boolean isEndSalesDailySummaryDTaskStatus(Integer dTaskId){

		if(dTaskId == null)return false;

		DynamicTaskDto dTask = this.hmDynamicTaskLogic.selectById(dTaskId);

		if(dTask == null)return false;

		if(HmConst.TK_STS_END.equals(dTask.getDtStatus())){
			return true;
		}else if(HmConst.TK_STS_STOPEND.equals(dTask.getDtStatus())){
			return true;
		}else if(HmConst.TK_STS_ERREND.equals(dTask.getDtStatus())){
			return true;
		}else{
			return false;
		}

	}

	/**
	 * ユーザリストをフォーム用リストで作成
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付
	 * @param 対象 終了日付
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getHaUserNameFormList(final Integer companyCd, final Integer officeCd, Timestamp startMonth, Timestamp endMonth) {

		/* Change start n.shinki 担当別営業報告スタッフ表示 */
//		List<HansokuUserDto> hansokuUserDtoList = hansokuUserDao.selectByOfficeCd(companyCd, officeCd, 0, 99999999);
//		hansokuUserDtoList.addAll(hansokuUserDao.selectHelpUserExistSales(companyCd, officeCd, startMonth, endMonth));
		List<HansokuUserDto> hansokuUserDtoList = hansokuUserDao.selectByOfficeCdAndSalesReal(companyCd, officeCd, startMonth, endMonth, 0, 99999999);
		/* Change start n.shinki 担当別営業報告スタッフ表示 */

		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		for(HansokuUserDto hansokuUserDto : (List<HansokuUserDto>) hansokuUserDtoList)
		{
			//店舗グループ所属ユーザはリストに表示しない。
			//これは店舗グループ所属ユーザは本部スタッフなので施術(会計)はしないので表示しないでほしいという要望により対応した。
			//POSレジには表示するので権限設定もしくは対応可能人数0により非表示にする。
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(hansokuUserDto.getTenpoGroupNo());
			if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
				// ユーザーの所属店舗が店舗グループでない場合
				final FormListDto fldto = new FormListDto(hansokuUserDto.getHaUserName(), hansokuUserDto.getHaUserId());
				formList.add(fldto);
			}
		}

		return formList;
	}

	/**
	 * 商品グループがリストあるかチェック
	 * @author kakuta
	 * @param	商品グループ
	 * @param	商品グループリスト
	 * @return true:ある、false:ない
	 */
	protected boolean chkSchGoodsGroup(String gg, List<FormListDto> ggList) {
		for (FormListDto flDto : ggList) {
			if(gg.equals(flDto.getValue())) {
				return true;
			}
		}
		return false;
	}


	/**
	 * 商品グループ情報読み込み
	 */
	public final List<GoodsGroupDto> readGoodsGroup(Integer companyCd, String filePath) {
		List<GoodsGroupDto> ggItems = new ArrayList<GoodsGroupDto>();
		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath ), "windows-31J") );
			csvLines = csvReader.readAll();
			csvReader.close();
		} catch (IOException e) {
			clog.error("ファイル読み込みエラー", e);
			return ggItems;
		}

		int rowCnt = 0;
		for( String[] csvline : csvLines ) {
			rowCnt++;
			//最初の1行は読み飛ばす
			if (rowCnt <= 1) {
				continue;
			}

			GoodsGroupDto dto = new GoodsGroupDto();
			int colIdx = 0;


			// 会社コード
			dto.setCompanyCd(strToInteger(csvline[colIdx++]));

			// 商品グループ
			dto.setGoodsGroup(csvline[colIdx++]);

			// 店舗グループ
			dto.setTenpoGroupNo(strToInteger(csvline[colIdx++]));

			// 商品グループ名
			dto.setGoodsGroupName(csvline[colIdx++]);

			// 表示順序
			dto.setDspOrder(strToInteger(csvline[colIdx++]));

			// 作業時間
			dto.setWorkingHours(GrDate.strToTimestamp(csvline[colIdx++], FORMAT_YYYYMMDDHHMM));

			// 売上分類CD
			dto.setSalesGroupingCd(csvline[colIdx++]);

			// 領収書区分CD
			dto.setReceiptGroupingCd(csvline[colIdx++]);

			// 登録ユーザー
			dto.setRegUser(csvline[colIdx++]);

			// 登録日付
			dto.setRegDate(GrDate.strToTimestamp(csvline[colIdx++], FORMAT_YYYYMMDDHHMM));

			// 更新ユーザー
			dto.setUpdUser(csvline[colIdx++]);

			// 更新日付
			dto.setTimestamp(GrDate.strToTimestamp(csvline[colIdx++], FORMAT_YYYYMMDDHHMM));

			// 部門コード
			dto.setSectionCd(strToInteger(csvline[colIdx++]));

			// 店舗グループネーム
			dto.setTenpoGroupName(csvline[colIdx++]);

			// 表示用店舗グループ名
			dto.setTenpoGroupNameDisp(csvline[colIdx++]);

			// 部門名
			dto.setSectionName(csvline[colIdx++]);

			ggItems.add(dto);
		}

		return ggItems;

	}

	/**
	 *
	 * @param str
	 * @return
	 */
	protected Long strToLong(String str) {

		if (GrStr.isBlank(str) || !GrStr.isNumeric(str)) {
			return null;
		} else {
			return new Long(str);
		}
	}

	/**
	 *
	 * @param str
	 * @return
	 */
	protected Integer strToInteger(String str) {

		if (GrStr.isBlank(str) || !GrStr.isNumeric(str)) {
			return 0;
		} else {
			return new Integer(str);
		}
	}

	/**
	 * 単価を計算する
	 *
	 * @param lnUriage
	 * @param lnKyakusu
	 * @return
	 */
	public Long calcTanka(Long lnUriage, Long lnKyakusu) {
		if (null == lnUriage)
			return null;
		if (null == lnKyakusu)
			return null;
		if (0L == lnKyakusu)
			return 0L;

		BigDecimal bdUriage = new BigDecimal(lnUriage);
		BigDecimal bdKyakusu = new BigDecimal(lnKyakusu);
		BigDecimal bdTanka = bdUriage.divide(bdKyakusu, 2, BigDecimal.ROUND_HALF_DOWN);
		return bdTanka.longValue();
	}

	/**
	 * 月間の同時期の集計終了日を取得
	 * @param schMonthly
	 * @return
	 * @throws ParseException
	 */
	public Date getMonthlyDouzikiEndDate(String schMonthly) throws ParseException{

		Date startOpenDate = GrDate.strToDate3(schMonthly + "/01", HmConst.FORMAT_YYYYMMDD);
		if(GrDate.monthEndDayByDate(startOpenDate) < GrDate.getNowDay()){
			//集計月の月末日より現在日が大きい場合は、集計月の月末日まで
			return GrDate.strToDate3(schMonthly + "/" + MONTH_FORMAT.format(GrDate.monthEndDayByDate(startOpenDate)) , HmConst.FORMAT_YYYYMMDD);
		}
		return GrDate.strToDate3(schMonthly + "/" + MONTH_FORMAT.format(GrDate.getNowDay()), HmConst.FORMAT_YYYYMMDD);
	}

	/**
	 * 会計期間の同時期の集計終了日を取得
	 * @param companyCd
	 * @param apDto
	 * @return
	 * @throws ParseException
	 */
	public Date getAccountingPeriodDouzikiEndDate(Integer companyCd, AccountingPeriodDto apDto) throws ParseException{

		//現在の日
		Date nowDate = GrDate.timestampToDate(GrDate.getSysTimestamp());

		//現在の会計期間を取得
		AccountingPeriodDto nowApDto = this.accountingPeriodDao.selectByDateAndCompanyCd(companyCd, nowDate);
		//年度の追加は毎月2日にバッチで行っているので年度替りの1日に取得できない。その場合は前日で取得する。2日行っているのは1日がサーバ負荷が高い為。
		if (nowApDto==null) {
			nowDate = GrDate.addDate(nowDate, -1);
			nowApDto = this.accountingPeriodDao.selectByDateAndCompanyCd(companyCd, nowDate);
		}

		//期首に現在の会計期間の経過日数（現在日-現在の会計期間の期首）を足した日付を求める
		Date endDate = new Date(apDto.getBeginning().getTime() + (nowDate.getTime() - nowApDto.getBeginning().getTime()));

		//現在の会計期間の期首から現在日までの間の2/29の日数分引く
		endDate = GrDate.addDate(endDate, -GrDate.getCntFebruary29(nowApDto.getBeginning(), nowDate));

		//期首から集計終了日までの間の2/29の日数分足す
		endDate = GrDate.addDate(endDate, GrDate.getCntFebruary29(apDto.getBeginning(), endDate));

		//集計終了日が期末を超えている場合は期末を集計終了日にする
		if(endDate.getTime() > apDto.getEnding().getTime()){
			endDate = apDto.getEnding();
		}

		return endDate;

	}

	/**
	 * 会計期間の同時期の月単位集計と日単位集計の両方を使って集計する場合の日単位の集計開始日を取得
	 * nullは日単位集計が不要
	 * @param companyCd
	 * @param douzikiEndOpenDate
	 * @return
	 * @throws ParseException
	 */
	public Date getAccountingPeriodDouzikiDailyStartOpenDate(Integer companyCd, Date douzikiEndOpenDate) throws ParseException{

		//日ごとに読み込む開始日
		Date dailyStartOpenDate;

		Calendar calEndOpenDate = Calendar.getInstance();
		calEndOpenDate.setTime(douzikiEndOpenDate);
		if(GrDate.getManthEnd(calEndOpenDate.get(Calendar.YEAR), calEndOpenDate.get(Calendar.MONTH) + 1) != calEndOpenDate.get(Calendar.DAY_OF_MONTH)){
			calEndOpenDate.set(Calendar.DAY_OF_MONTH, 1);
			//終了月の1日を日ごとに読み込む開始日にする
			dailyStartOpenDate = GrDate.calendarToDate(calEndOpenDate);
		}else{
			dailyStartOpenDate = null;
		}

		return dailyStartOpenDate;
	}

	  /**
     * 売上集計(パーティショニング)タスク登録
     * @param companyCd
     * @param officeCd
     * @param openDate
     * @return dtaskId
     */
	public Integer registSeikyuToukeiDTask(Integer companyCd, Integer officeCd, String openDate) {

		//請求統計表集計タスクを取得
		List<DynamicTaskDto> dTaskList = this.dynamicTaskDao.selectByFunctionId(DTASK_STS_FID);

		//請求統計表集計タスクに同じ店舗の同じ営業日が無いか確認する。
		Integer dtaskId = null;
		for(DynamicTaskDto dTask : dTaskList){
			if(GrStr.compareString(companyCd.toString(), dTask.getDtParam1())
					&& GrStr.compareString(officeCd.toString(), dTask.getDtParam2())
					&& GrStr.compareString(openDate, dTask.getDtParam3()) ){
				//初期状態又は即時起動中のデータがあればそのidを取得する
				if(HmConst.TK_STS_INIT.equals(dTask.getDtStatus())
						|| HmConst.TK_STS_NONDELAY_BOOT.equals(dTask.getDtStatus())){
					dtaskId = dTask.getDtaskId();
				}
			}
		}

		//同じ店舗、同じ営業日のデータがすでにあるので、新たに登録しない
		if(dtaskId != null){
			return dtaskId;
		}

		//請求統計表集計タスクのパラメータ作成
		List<String> dtParamList = new ArrayList<String>();
		//会社コード
		dtParamList.add(companyCd.toString());
		//オフィスコード
		dtParamList.add(officeCd.toString());
		//営業日
		dtParamList.add(openDate);
		//即時起動
		return this.hmDynamicTaskLogic.registNonDelayDTask( DTASK_STS_FID, companyCd, DTASK_STS_NOTE, dtParamList, HmConst.WEB_SYSTEM_USERID);

	}

	/**
	 * 月別担当別売上実績件数取得
	 *
	 * @param companyCd
	 *            会社コード
	 * @param tenpoGroupNo
	 *            店舗グループコード
	 * @param year
	 *            年
	 * @param month
	 *            月
	 * @param haUserGrpCd
	 *            販促ユーザグループコード
	 * @param capacity0NonDisplayFlg
	 *            対応人数0を表示しないフラグ
	 * @return
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	public int selectMonthlyHikakuCnt(Integer companyCd, Integer tenpoGroupNo, Integer year, Integer month,
			String haUserGrpCd, boolean capacity0NonDisplayFlg) throws ParseException, InterruptedException{

		long millis = 100L;
		try {
			millis = this.hmCommonLogic.getIntegerParam(companyCd, null,
					HmConst.HMMA021LOGIC_SELECTMONTHLYHIKAKUCNT_THREAD_SLEEP).longValue();
		} catch (Exception e) {
			clog.error("パラメータ取得エラー", e);
		}

		//集計月作成
		Timestamp startDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
		cal.set(year,month-1,1);
		int last;
		if(this.isThisMonth(year,month)){
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));//昨日
		}else{
			last = cal.getActualMaximum(Calendar.DATE);//月末
		}
		cal.set(year,month-1,last);
		Timestamp endDate = new Timestamp(cal.getTimeInMillis());

		startDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
		endDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");

		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);

		int cnt = 0;
		try {
			this.salesResultsTantouHikakuDao.createSalBetweenTemp(companyCd, startDate, endDate);
			Thread.sleep(millis);
			this.salesResultsTantouHikakuDao.createSalBetweenTempPkey();
			Thread.sleep(millis);
			cnt = this.salesResultsTantouHikakuDao.selectSalesResultsTantouCntTemp(companyCd, tenpoGroupNo, null,
				true, startDate, endDate, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn());
		} finally {
			this.salesResultsTantouHikakuDao.deleteSalBetweenTemp();
			Thread.sleep(millis);
		}

		return cnt;
	}
}
