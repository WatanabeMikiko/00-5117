/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 会計別売上－日別
 * @author matuda
 */
public class Hmma02103Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ）				*/
	/*----------------------------------------------*/

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02103";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 内訳選択表示日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date selDateDsp;

	/**
	 * 選択曜日
	 */
	@PageScope
	public String selWeekDsp;
	// ↓↓↓↓↓↓↓↓比較表↓↓↓↓↓↓↓↓
	//------基準日-----
//	/**
//	 * 基準日
//	 */
//	@SubapplicationScope
//	@DateTimeConverter(pattern="yyyy/MM/dd")
//	public Date kijyunDate;
	/**
	 * 基準日曜日
	 */
	@PageScope
	public String kijyunWeekDsp;
	/**
	 * 基準日売上合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long kijyunSalTotalSum;
	/**
	 * 基準日組数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long kijyunSalGroupCountSum;
	/**
	 * 基準日人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long kijyunSalHeadCountSum;
	/**
	 * 基準日新規人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long kijyunSalFirstHeadCountSum;
	/**
	 * 基準日リピーター人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long kijyunSalRepeaterHeadCountSum;
	/**
	 * 基準日客単価
	 */
	@PageScope
	public BigDecimal kijyunSalTotalPerHeadCnt;
	/**
	 * 基準日客単価（表示用）
	 */
	@PageScope
	public String kijyunSalTotalPerHeadCntDisp;

	//------前日-----
	/**
	 * 前日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date zenjituDate;
	/**
	 * 前日曜日
	 */
	@PageScope
	public String zenjituWeekDsp;
	/**
	 * 前日売上合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zenjituSalTotalSum;
	/**
	 * 前日売上割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zenjituSalTotalPer;
	/**
	 * 前日組数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long zenjituSalGroupCountSum;
	/**
	 * 前日組数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zenjituSalGroupCountPer;
	/**
	 * 前日人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zenjituSalHeadCountSum;
	/**
	 * 前日入店数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zenjituSalHeadCountPer;
	/**
	 * 前日新規人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zenjituSalFirstHeadCountSum;
	/**
	 * 前日新規人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zenjituSalFirstHeadCountPer;
	/**
	 * 前日リピーター人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zenjituSalRepeaterHeadCountSum;
	/**
	 * 前日リピーター人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zenjituSalRepeaterHeadCountPer;
	/**
	 * 前日客単価
	 */
	@PageScope
	public BigDecimal zenjituSalTotalPerHeadCnt;
	/**
	 * 前日客単価（表示用）
	 */
	@PageScope
	public String zenjituSalTotalPerHeadCntDisp;
	/**
	 * 前日客単価割合
	 */
	@PageScope
	public Integer zenjituSalTotalPerHeadCntPer;

	//------前週-----
	/**
	 * 前週
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date zensyuDate;
	/**
	 * 前週曜日
	 */
	@PageScope
	public String zensyuWeekDsp;
	/**
	 * 前週売上合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zensyuSalTotalSum;
	/**
	 * 前週売上割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zensyuSalTotalPer;
	/**
	 * 前週組数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long zensyuSalGroupCountSum;
	/**
	 * 前週組数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zensyuSalGroupCountPer;
	/**
	 * 前週人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zensyuSalHeadCountSum;
	/**
	 * 前週人数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zensyuSalHeadCountPer;
	/**
	 * 前日新規人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zensyuSalFirstHeadCountSum;
	/**
	 * 前日新規人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zensyuSalFirstHeadCountPer;
	/**
	 * 前日リピーター人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zensyuSalRepeaterHeadCountSum;
	/**
	 * 前日リピーター人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zensyuSalRepeaterHeadCountPer;
	/**
	 * 前日客単価
	 */
	@PageScope
	public BigDecimal zensyuSalTotalPerHeadCnt;
	/**
	 * 前日客単価（表示用）
	 */
	@PageScope
	public String zensyuSalTotalPerHeadCntDisp;
	/**
	 * 前日客単価割合
	 */
	@PageScope
	public Integer zensyuSalTotalPerHeadCntPer;

	//------前月-----
	/**
	 * 前月
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date zentukiDate;
	/**
	 * 前月曜日
	 */
	@PageScope
	public String zentukiWeekDsp;
	/**
	 * 前月売上合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiSalTotalSum;
	/**
	 * 前月売上割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zentukiSalTotalPer;
	/**
	 * 前月組合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long zentukiSalGroupCountSum;
	/**
	 * 前月組割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zentukiSalGroupCountPer;
	/**
	 * 前月人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiSalHeadCountSum;
	/**
	 * 前月人数割合
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer zentukiSalHeadCountPer;
	/**
	 * 前月新規人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiSalFirstHeadCountSum;
	/**
	 * 前月新規人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zentukiSalFirstHeadCountPer;
	/**
	 * 前月リピーター人数合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long zentukiSalRepeaterHeadCountSum;
	/**
	 * 前月リピーター人数合計割合
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer zentukiSalRepeaterHeadCountPer;
	/**
	 * 前月客単価
	 */
	@PageScope
	public BigDecimal zentukiSalTotalPerHeadCnt;
	/**
	 * 前月客単価（表示用）
	 */
	@PageScope
	public String zentukiSalTotalPerHeadCntDisp;
	/**
	 * 前月客単価割合
	 */
	@PageScope
	public Integer zentukiSalTotalPerHeadCntPer;

	// ↑↑↑↑↑↑↑↑比較表↑↑↑↑↑↑↑↑



	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 売上時間別のIndex
	 */
	@PageScope
	public int timelyIndex;

	/**
	 * 売上時間別リスト
	 */
	@PageScope
	public List<AnalyzeDataDto> timelyItems;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	// ↓↓↓↓↓↓↓内訳合計↓↓↓↓↓↓↓
	/**
	 * 来店組数(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalGroupCount;

	/**
	 * 来店人数(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalHeadCount;

	/**
	 * 新規(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalFirstHeadCount;

	/**
	 * リピート(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalRepeaterHeadCount;

	/**
	 * 客単価(合計)
	 */
	@PageScope
	public BigDecimal totalSalTotalPerHeadCnt;

	/**
	 * 客単価(合計)表示用
	 */
	@PageScope
	public String totalSalTotalPerHeadCntDisp;

	/**
	 * 購入金額(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalTotal;

	// ↑↑↑↑↑↑↑内訳合計↑↑↑↑↑↑↑

	/**
	 * 最大値
	 */
	@PageScope
	public Long max1;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 内訳選択区分[1:基準日 2:前日 3:前週 4:前月]
	 */
	@SubapplicationScope
	public String selDateKbn;

	/**
	 * 内訳基準日選択フラグ
	 */
	@PageScope
	public boolean kijyunFlg;

	/**
	 * 内訳前日選択フラグ
	 */
	@PageScope
	public boolean zenjituFlg;

	/**
	 * 内訳前週選択フラグ
	 */
	@PageScope
	public boolean zensyuFlg;

	/**
	 * 内訳前月選択フラグ
	 */
	@PageScope
	public boolean zentukiFlg;

	/*----------------------------------------------*/
	/*PDF印刷										*/
	/*----------------------------------------------*/

	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

//	/**
//	 * テンプレート一覧画面のページ番号
//	 */
//	@SubapplicationScope
//	public int pageNum02103;
	/**
	 * テンプレート一覧画面のソートタイプ(集計ページパラメータ)
	 */
	@PageScope
	public String sortType02103;
//	/**
//	 * テンプレート一覧画面の１ページのデータ表示件数
//	 */
//	@SubapplicationScope
//	@Required
//	public String pageLimit02103;
//	/**
//	 * 売上TBL 検索キー(売上集計で使用の為@SubapplicationScope)
//	 */
//	@PageScope
//	public SalesSKey skey;
	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;

	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean listSelected;
//	/**
//	 * １ページ目表示フラグ(ページ遷移:false比較表選択:true)
//	 */
//	@SubapplicationScope
//	public boolean initPageFlg;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02103Logic hmma02103Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//基準日初期値セット
		if( null == this.kijyunDate )this.kijyunDate = GrDate.getSysDate();
		//内訳表示日付初期値セット
		if( GrStr.isBlank(this.selDateKbn) ){
			this.selDateKbn = "1";
		}
		//店舗グループセット
		this.initTenpoGroup(false);
		//比較表項目セット
		this.hikakuSet();
		//内訳選択日付フラグセット
		this.dateFlgSet();
		//検索
		this.serch();
		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

//	/**
//	 * 店舗グループ処理
//	 */
//	private void tenpoGroup(){
//		//店舗グループリスト取得
//		this.schTenpoGroupItems =
//			this.tenpoGroupLogic.getTenpoGroupLis(
//					this.getHansokuUserDto().getCompanyCd(),	//会社コード
//					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
//					false,										//所属権限グループ表示
//					false, 										//権限内店舗グループ表示
//					true);										//権限内単独店舗表示
//		//店舗グループ初期値セット(リスト存在する場合)
//		if( GrStr.isBlank(this.schTenpoGroup) && this.schTenpoGroupItems.size() >= 1 )this.schTenpoGroup = this.schTenpoGroupItems.get(0).getValue();
//		//選択店舗グループ名取得
//		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
//		//権限店舗グループ区分セット
//		if( this.schTenpoGroupItems.size() >= 1 )this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();
//	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//カレンダー日付選択時処理
		if( true == this.calendarSelected ) {
			//基準日の詳細表示に設定
			this.selDateKbn = "1";
//			this.graphDspFlg = false;
			this.doSerch();
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doSerch();
		}
		//消費税表示変更時処理
		if( true == this.dispZeinukiChanged ){
			this.doSerch();
		}
		this.calendarSelected = false;
		this.listSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 比較一覧をセット
	 */
	private void hikakuSet(){

		SalesExpDto sumDto = new SalesExpDto();
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

	//---------基準日----------
		//曜日取得
		this.kijyunWeekDsp = GrDate.getDayOfWeek( this.kijyunDate );
		//集計
		sumDto = this.hmma02103Logic.getSumDto(this.hansokuUserDto.getCompanyCd(),officeCd,this.kijyunDate,this.dispZeinuki);
		//売上高
		this.kijyunSalTotalSum = sumDto.getSalTotalSum();
		//入店組数
		this.kijyunSalGroupCountSum = sumDto.getSalGroupCountSum();
		//入店数合計
		this.kijyunSalHeadCountSum = sumDto.getSalHeadCountSum();
		//新規
		this.kijyunSalFirstHeadCountSum = sumDto.getSalFirstHeadCountSum();
		//リピート
		this.kijyunSalRepeaterHeadCountSum = sumDto.getSalRepeaterHeadCountSum();
		//客単価
		this.kijyunSalTotalPerHeadCnt = sumDto.getSalTotalPerHeadCnt();
		this.kijyunSalTotalPerHeadCntDisp = GrStr.fractionSpace(sumDto.getSalTotalPerHeadCnt().toString(), 1, "&nbsp;", true);

		// 返品(負数)対応
		if(null == this.kijyunSalTotalSum || null == this.kijyunSalHeadCountSum || 0 > this.kijyunSalTotalSum || 0 > this.kijyunSalHeadCountSum) {
			this.kijyunSalTotalPerHeadCnt = BigDecimal.ZERO;
			this.kijyunSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.kijyunSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
		}

	//---------前日-----------
		//日付取得
		this.zenjituDate = GrDate.addDate(this.kijyunDate, -1 );
		//曜日取得
		this.zenjituWeekDsp = GrDate.getDayOfWeek( this.zenjituDate );
		//初期化
		sumDto = new SalesExpDto();
		//集計
		sumDto = this.hmma02103Logic.getSumDto(this.hansokuUserDto.getCompanyCd(),officeCd,this.zenjituDate,this.dispZeinuki);
		//売上高
		this.zenjituSalTotalSum = sumDto.getSalTotalSum();
		//売上比較
		this.zenjituSalTotalPer = this.percent( this.kijyunSalTotalSum, this.zenjituSalTotalSum);
		//入店組数
		this.zenjituSalGroupCountSum = sumDto.getSalGroupCountSum();
		//入店組数比較
		this.zenjituSalGroupCountPer = this.percent( this.kijyunSalGroupCountSum,  this.zenjituSalGroupCountSum );
		//入店人数合計
		this.zenjituSalHeadCountSum = sumDto.getSalHeadCountSum();
		//入店人数比較
		this.zenjituSalHeadCountPer = this.percent( this.kijyunSalHeadCountSum,  this.zenjituSalHeadCountSum );
		//新規
		this.zenjituSalFirstHeadCountSum = sumDto.getSalFirstHeadCountSum();
		//新規比較
		this.zenjituSalFirstHeadCountPer = this.percent(this.kijyunSalFirstHeadCountSum,this.zenjituSalFirstHeadCountSum);
		//リピート
		this.zenjituSalRepeaterHeadCountSum = sumDto.getSalRepeaterHeadCountSum();
		//リピート比較
		this.zenjituSalRepeaterHeadCountPer = this.percent(this.kijyunSalRepeaterHeadCountSum,this.zenjituSalRepeaterHeadCountSum);
		//客単価
		this.zenjituSalTotalPerHeadCnt = sumDto.getSalTotalPerHeadCnt();
		this.zenjituSalTotalPerHeadCntDisp = GrStr.fractionSpace(sumDto.getSalTotalPerHeadCnt().toString(), 1, "&nbsp;", true);
		//客単価比較
		this.zenjituSalTotalPerHeadCntPer = this.percent(this.kijyunSalTotalPerHeadCnt.longValue(),this.zenjituSalTotalPerHeadCnt.longValue());

		// 返品(負数)対応
		if(null == this.kijyunSalTotalSum || null == this.kijyunSalHeadCountSum || null == this.zenjituSalTotalSum || null == this.zenjituSalHeadCountSum
				|| 0 > this.kijyunSalTotalSum || 0 > this.kijyunSalHeadCountSum || 0 > this.zenjituSalTotalSum || 0 > this.zenjituSalHeadCountSum) {

			//売上比較
			this.zenjituSalTotalPer = null;
			//入店人数比較
			this.zenjituSalHeadCountPer = null;
			//新規比較
			this.zenjituSalFirstHeadCountPer = null;
			//リピート比較
			this.zenjituSalRepeaterHeadCountPer = null;
			//客単価
			this.zenjituSalTotalPerHeadCnt = BigDecimal.ZERO;
			this.zenjituSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.zenjituSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
			//客単価比較
			this.zenjituSalTotalPerHeadCntPer = null;
		}


	//---------前週-----------
		//日付取得
		this.zensyuDate = GrDate.addDate(this.kijyunDate, -7 );
		//曜日取得
		this.zensyuWeekDsp = GrDate.getDayOfWeek( this.zensyuDate );
		//初期化
		sumDto = new SalesExpDto();
		//集計
		sumDto = this.hmma02103Logic.getSumDto(this.hansokuUserDto.getCompanyCd(),officeCd,this.zensyuDate,this.dispZeinuki);
		//売上高
		this.zensyuSalTotalSum =sumDto.getSalTotalSum();
		//売上比較
		this.zensyuSalTotalPer = this.percent( this.kijyunSalTotalSum, this.zensyuSalTotalSum ) ;
		//入店組数
		this.zensyuSalGroupCountSum = sumDto.getSalGroupCountSum();
		//入店組数比較
		this.zensyuSalGroupCountPer = this.percent( this.kijyunSalGroupCountSum,  this.zensyuSalGroupCountSum );
		//入店人数合計
		this.zensyuSalHeadCountSum = sumDto.getSalHeadCountSum();
		//入店人数比較
		this.zensyuSalHeadCountPer = this.percent( this.kijyunSalHeadCountSum, this.zensyuSalHeadCountSum );
		//新規
		this.zensyuSalFirstHeadCountSum = sumDto.getSalFirstHeadCountSum();
		//新規比較
		this.zensyuSalFirstHeadCountPer = this.percent(this.kijyunSalFirstHeadCountSum,this.zensyuSalFirstHeadCountSum);
		//リピート
		this.zensyuSalRepeaterHeadCountSum = sumDto.getSalRepeaterHeadCountSum();
		//リピート比較
		this.zensyuSalRepeaterHeadCountPer = this.percent(this.kijyunSalRepeaterHeadCountSum,this.zensyuSalRepeaterHeadCountSum);
		//客単価
		this.zensyuSalTotalPerHeadCnt = sumDto.getSalTotalPerHeadCnt();
		this.zensyuSalTotalPerHeadCntDisp = GrStr.fractionSpace(sumDto.getSalTotalPerHeadCnt().toString(), 1, "&nbsp;", true);
		//客単価比較
		this.zensyuSalTotalPerHeadCntPer = this.percent(this.kijyunSalTotalPerHeadCnt.longValue(),this.zensyuSalTotalPerHeadCnt.longValue());

		// 返品(負数)対応
		if(null == this.kijyunSalTotalSum || null == this.kijyunSalHeadCountSum || null == this.zensyuSalTotalSum || null == this.zensyuSalHeadCountSum
				|| 0 > this.kijyunSalTotalSum || 0 > this.kijyunSalHeadCountSum || 0 > this.zensyuSalTotalSum || 0 > this.zensyuSalHeadCountSum) {

			//売上比較
			this.zensyuSalTotalPer = null;
			//入店人数比較
			this.zensyuSalHeadCountPer = null;
			//新規比較
			this.zensyuSalFirstHeadCountPer = null;
			//リピート比較
			this.zensyuSalRepeaterHeadCountPer = null;
			//客単価
			this.zensyuSalTotalPerHeadCnt = BigDecimal.ZERO;
			this.zensyuSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.zensyuSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
			//客単価比較
			this.zensyuSalTotalPerHeadCntPer = null;

		}


	//---------前月-----------
		//日付取得
		this.zentukiDate = GrDate.addMonth(this.kijyunDate, -1 );
		//曜日取得
		this.zentukiWeekDsp = GrDate.getDayOfWeek( this.zentukiDate );
		//初期化
		sumDto = new SalesExpDto();
		//集計
		sumDto = this.hmma02103Logic.getSumDto(this.hansokuUserDto.getCompanyCd(),officeCd,this.zentukiDate,this.dispZeinuki);
		//売上高
		this.zentukiSalTotalSum = sumDto.getSalTotalSum();
		//売上比較
		this.zentukiSalTotalPer = this.percent( this.kijyunSalTotalSum, this.zentukiSalTotalSum) ;
		//入店組数
		this.zentukiSalGroupCountSum = sumDto.getSalGroupCountSum();
		//入店組数比較
		this.zentukiSalGroupCountPer = this.percent( this.kijyunSalGroupCountSum,  this.zentukiSalGroupCountSum );
		//入店人数合計
		this.zentukiSalHeadCountSum = sumDto.getSalHeadCountSum();
		//入店人数比較
		this.zentukiSalHeadCountPer = this.percent( this.kijyunSalHeadCountSum, this.zentukiSalHeadCountSum );
		//新規
		this.zentukiSalFirstHeadCountSum = sumDto.getSalFirstHeadCountSum();
		//新規比較
		this.zentukiSalFirstHeadCountPer = this.percent(this.kijyunSalFirstHeadCountSum,this.zentukiSalFirstHeadCountSum);
		//リピート
		this.zentukiSalRepeaterHeadCountSum = sumDto.getSalRepeaterHeadCountSum();
		//リピート比較
		this.zentukiSalRepeaterHeadCountPer = this.percent(this.kijyunSalRepeaterHeadCountSum,this.zentukiSalRepeaterHeadCountSum);
		//客単価
		this.zentukiSalTotalPerHeadCnt = sumDto.getSalTotalPerHeadCnt();
		this.zentukiSalTotalPerHeadCntDisp = GrStr.fractionSpace(sumDto.getSalTotalPerHeadCnt().toString(), 1, "&nbsp;", true);
		//客単価比較
		this.zentukiSalTotalPerHeadCntPer = this.percent(this.kijyunSalTotalPerHeadCnt.longValue(),this.zentukiSalTotalPerHeadCnt.longValue());


		// 返品(負数)対応
		if(null == this.kijyunSalTotalSum || null == this.kijyunSalHeadCountSum || null == this.zentukiSalTotalSum || null == this.zentukiSalHeadCountSum
				|| 0 > this.kijyunSalTotalSum || 0 > this.kijyunSalHeadCountSum || 0 > this.zentukiSalTotalSum || 0 > this.zentukiSalHeadCountSum) {

			//売上比較
			this.zentukiSalTotalPer = null ;
			//入店人数比較
			this.zentukiSalHeadCountPer = null;
			//新規比較
			this.zentukiSalFirstHeadCountPer = null;
			//リピート比較
			this.zentukiSalRepeaterHeadCountPer = null;
			//客単価
			this.zentukiSalTotalPerHeadCnt = BigDecimal.ZERO;
			this.zentukiSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.zentukiSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
			//客単価比較
			this.zentukiSalTotalPerHeadCntPer = null;

		}


	}

	/**
	 * 再表示ボタン処理
	 */
	public Class<?> doSerch() {

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//比較表項目セット
		this.hikakuSet();
		//内訳選択日付フラグセット
		this.dateFlgSet();
		//購入履歴取得
		this.serch();
		//PDF表示フラグ初期化(PDF印刷)
		this.pdfPrintFlg = false;

		return null;
	}

	/**
	 * 比較値取得
	 */
	private Integer percent( Long kijyun, Long hikaku ){

		//比較値ない場合null返す
		if( null == kijyun && null == hikaku )return null;

		//null対応
		if( null == kijyun )kijyun = 0L;
		if( null == hikaku || 0 == hikaku )return null;

		Long per = Math.round( ( kijyun /  (double)hikaku ) * 100 );

		return per == 0 ? null: Math.round(per);


	}


	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 */
	private void serch(){

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		//会計リスト取得
		this.timelyItems =
			this.hmma02103Logic.getAnalyzeTermTimely(this.hansokuUserDto.getCompanyCd(), officeCd , this.selDateDsp, this.selDateDsp, null, null, true, false, this.dispZeinuki);

		//売上データある場合グラフ表示
		if( new Long(0).compareTo(this.hmma02103Logic.getTotalSalHeadCount()) != 0 ){
			this.totalSalGroupCount = this.hmma02103Logic.getTotalSalGroupCount();
			this.totalSalHeadCount = this.hmma02103Logic.getTotalSalHeadCount();
			this.totalSalFirstHeadCount = this.hmma02103Logic.getTotalSalFirstHeadCount();
			this.totalSalRepeaterHeadCount = this.hmma02103Logic.getTotalSalRepeaterHeadCount();
			this.totalSalTotalPerHeadCnt = this.hmma02103Logic.getTotalSalTotalPerHeadCnt();

			// 返品(負数)対応
			if(0 > this.hmma02103Logic.getTotalSalTotal() || 0 > this.hmma02103Logic.getTotalSalHeadCount())
				this.totalSalTotalPerHeadCnt = BigDecimal.ZERO;

			this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.totalSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
			this.totalSalTotal = this.hmma02103Logic.getTotalSalTotal();
		}else{
			this.totalSalGroupCount = 0L;
			this.totalSalHeadCount = 0L;
			this.totalSalFirstHeadCount = 0L;
			this.totalSalRepeaterHeadCount = 0L;
			this.totalSalTotalPerHeadCnt = new BigDecimal(0);
			this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace("0", 1, "&nbsp;", true);;
			this.totalSalTotal = 0L;
		}
		this.max1 = this.hmma02103Logic.getMax1();

	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		//ブラウザー戻るボタンでnullの場合再度検索
		if( null == this.max1)this.doSerch();

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);
		//pdfに最大値セット
		this.hmma02103Logic.setMax1(this.max1);

		//pdfデータ生成
		this.hmma02103Logic.createPdf( this.hansokuUserDto.getHaUserName(), this.selectTenpoGroupName ,tmpFolder, "会計別売上集計（" + GrDate.dateToStr( selDateDsp, "yyyy/MM/dd") + "）\n会計時間帯別一覧（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）", timelyItems, totalSalGroupCount, totalSalHeadCount, totalSalFirstHeadCount, totalSalRepeaterHeadCount, totalSalTotalPerHeadCnt, totalSalTotal, isPosKbn());

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

//	/**
//	 * 商品別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER, properties="kijyunDate" )
//	public Class doHmma02113() {
//
//		//商品別日付売上
//		return Hmma02113Page.class;
//	}
//	/**
//	 * 担当別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER, properties="kijyunDate" )
//	public Class doHmma02123() {
//
//		return Hmma02123Page.class;
//	}
//	/**
//	 * 客層別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER, properties="kijyunDate" )
//	public Class doHmma02133() {
//
//		return Hmma02133Page.class;
//	}
//
//	/**
//	 * 日別画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma02103() {
//
//		return Hmma02103Page.class;
//	}

	/**
	 * 月別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02105() {

		return Hmma02105Page.class;
	}

	/**
	 * 年別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02107() {

		return Hmma02107Page.class;
	}

	/**
	 * 時間帯別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02101() {

		return Hmma02101Page.class;
	}

	/**
	 * 曜日別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02109() {

		return Hmma02109Page.class;
	}

//	/**
//	 * 売上実績画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
//	public Class doHmma02180() {
//		return Hmma02180Page.class;
//	}
//
//	/**
//	 * 店舗比較表画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
//	public Class doHmma021A0() {
//		return Hmma021A0Page.class;
//	}

	/**
	 * 内訳表示日付セット
	 */
	private void dateFlgSet(){

		//基準日選択
		if( "1".equals(this.selDateKbn) ){
			this.selDateDsp = this.kijyunDate;
			this.kijyunFlg = true;
			this.zenjituFlg = false;
			this.zensyuFlg = false;
			this.zentukiFlg = false;
		}
		//前日選択
		if( "2".equals(this.selDateKbn) ){
			this.selDateDsp = this.zenjituDate;
			this.kijyunFlg = false;
			this.zenjituFlg = true;
			this.zensyuFlg = false;
			this.zentukiFlg = false;
		}
		//前週選択
		if( "3".equals(this.selDateKbn) ){
			this.selDateDsp = this.zensyuDate;
			this.kijyunFlg = false;
			this.zenjituFlg = false;
			this.zensyuFlg = true;
			this.zentukiFlg = false;
		}
		//前月選択
		if( "4".equals(this.selDateKbn) ){
			this.selDateDsp = this.zentukiDate;
			this.kijyunFlg = false;
			this.zenjituFlg = false;
			this.zensyuFlg = false;
			this.zentukiFlg = true;
		}
		//集計日の曜日取得
		this.selWeekDsp = GrDate.getDayOfWeek( this.selDateDsp );
	}


	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/



	/**
	 * 会計別集計onclickのダイナミックプロパティ
	 * @return
	 */
	public String getDoHmma02142Onclick(){

		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_SALES_DAY + "('" + GrDate.dateToStr( selDateDsp,"yyyy/MM/dd" ) + "'," + this.timely + ")";

	}


	/**
	 * リンク有（グラフ）
	 * @return 売上データ存在する場合グラフへのリンク表示
	 */
	public boolean getGraphLink(){

		if (timelyItems == null) {
			return false;
		}

		for (AnalyzeDataDto adDto: this.timelyItems) {
			if (adDto.isDetailDispFlg()) {
				return true;
			}

		}

		return false;
	}

	/**
	 * 詳細画面遷移
	 * @return 売上がある場合表示
	 */
	public boolean getDoHmma02142Disp(){

		return  this.detailDispFlg;
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getTimelyrowStyleClass() {

		String ret = "";

		//最大値
		if( !new Long( 0 ).equals( this.max1 ) && this.sumSalTotal.equals(this.max1) )ret += HmConst.CLASS_TR_MAX;
		//偶数行
		else if(( this.timelyIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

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
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 比較表の当日行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getkijyunrowStyleClass() {
		String ret = "";
		if(this.kijyunFlg)ret += HmConst.CLASS_TR_HILIGHT_BLUE;
		return ret;
	}

	/**
	 * 比較表の前日行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getzenjiturowStyleClass() {
		String ret = "";
		if(this.zenjituFlg)ret += HmConst.CLASS_TR_HILIGHT_BLUE;
		else ret += HmConst.CLASS_TABLE_ALT;
		return ret;
	}

	/**
	 * 比較表の前週行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getzensyurowStyleClass() {
		String ret = "";
		if(this.zensyuFlg)ret += HmConst.CLASS_TR_HILIGHT_BLUE;
		return ret;
	}

	/**
	 * 比較表の前月行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getzentukirowStyleClass() {
		String ret = "";
		if(this.zentukiFlg)ret += HmConst.CLASS_TR_HILIGHT_BLUE;
		else ret += HmConst.CLASS_TABLE_ALT;
		return ret;
	}

	/**
	 * タブ列結合数
	 * @return
	 */
	public String getChangeTabColspan() {
		if(getTenpoGroup()) return "3";
		return "2";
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

//		if(GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMMDD)) <= 0){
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

		if(GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD)) >= 0){
			return false;
		}else{
			return true;
		}

	}
}
