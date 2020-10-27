/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 月別店舗来店集計表
 * @author nishiki
 */
public class Hmma021G1Page extends Hmma021Page {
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

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 店舗来店集計表リスト
	 */
	@SubapplicationScope
	public List<TenpoRaitenDto> tjItems;

	/**
	 * 売上実績リストインデックス
	 */
	@PageScope
	public Integer tjIndex;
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
	/**
	 * 客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thHeadCount;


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
	 * 手数料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salSettlementFee;

	/**
	 * 送料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salPostage;

	/**
	 * 店舗CD
	 */
	@PageScope
	public Integer thOfficeCd;

	/**
	 * 柔整保険(新患)客数
	 */
	@PageScope
	public Long juseiSinkanKyakusu;

	/**
	 * 柔整保険(再診)客数
	 */
	@PageScope
	public Long juseiSaisinKyakusu;

	/**
	 * 柔整保険(再来)客数
	 */
	@PageScope
	public Long juseiSairaiKyakusu;

	/**
	 * 柔整保険(合計)客数
	 */
	@PageScope
	public Long juseiGoukeiKyakusu;

	/**
	 * 鍼灸院内(新患)客数
	 */
	@PageScope
	public Long sinkyuInnaiSinkanKyakusu;

	/**
	 * 鍼灸院内(再診)客数
	 */
	@PageScope
	public Long sinkyuInnaiSaisinKyakusu;

	/**
	 * 鍼灸院内(再来)客数
	 */
	@PageScope
	public Long sinkyuInnaiSairaiKyakusu;
	/**
	 * 鍼灸院内(合計)客数
	 */
	@PageScope
	public Long sinkyuInnaiGoukeiKyakusu;


	/**
	 * 鍼灸訪問(新患)客数
	 */
	@PageScope
	public Long sinkyuHoumonSinkanKyakusu;

	/**
	 * 鍼灸訪問(再診)客数
	 */
	@PageScope
	public Long sinkyuHoumonSaisinKyakusu;

	/**
	 * 鍼灸訪問(再来)客数
	 */
	@PageScope
	public Long sinkyuHoumonSairaiKyakusu;

	/**
	 * 鍼灸訪問(合計)客数
	 */
	@PageScope
	public Long sinkyuHoumonGoukeiKyakusu;


	/**
	 * 交通事故(新患)客数
	 */
	@PageScope
	public Long jikoSinkanKyakusu;

	/**
	 * 交通事故(再診)客数
	 */
	@PageScope
	public Long jikoSaisinKyakusu;

	/**
	 * 交通事故(再来)客数
	 */
	@PageScope
	public Long jikoSairaiKyakusu;

	/**
	 * 交通事故(中止)客数
	 */
	@PageScope
	public Long jikoChuusiKyakusu;

	/**
	 * 交通事故(合計)客数
	 */
	@PageScope
	public Long jikoGoukeiKyakusu;


	/**
	 * 売上実績開始日
	 */
	@PageScope
	public Timestamp uriageStartDate;

	/**
	 * 売上実績終了日
	 */
	@PageScope
	public Timestamp uriageEndDate;


	/**
	 * 助成・生保・労災 グループ
	 */
	@PageScope
	public List<GoodsGroupDto> goodsGroupDtoItems;
	@PageScope
	public GoodsGroupDto goodsGroupDto;
	@PageScope
	public Integer goodsGroupDtoIndex;

	/**
	 *
	 */
	@PageScope
	public List<GoodsGroupForKeizDto> subsidyEtcItems;
	@PageScope
	public Integer subsidyEtcIndex;
	@PageScope
	public GoodsGroupForKeizDto subsidyEtc;

	@PageScope
	public Long headCount;
	@PageScope
	public String goodsGroupName;
	@PageScope
	public int goodsGroupCount;
	@PageScope
	public String goodsGroupCountColspan;
	@PageScope
	public boolean exitGoodsGroupFlg = false;

	/**
	 * 集計グループ名リスト
	 */
	@PageScope
	public List<RepHmma021g0SummaryGroupDto> groupHeaderItems;

	/**
	 * 集計グループ名リストインデックス
	 */
	@PageScope
	public Integer groupHeaderIndex;

	/**
	 * 集計グループ名
	 */
	@PageScope
	public String groupName;

	/**
	 * 集計グループ詳細名リスト
	 */
	@PageScope
	public List<RepHmma021g0SummaryGroupDto> groupHeaderDetailItems;

	/**
	 * 集計グループ詳細名
	 */
	@PageScope
	public String detailKbnName;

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

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 店舗グループ単位表示フラグ
	 */
	@PageScope
	public boolean groupFlg = true;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page021G1;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg021G1;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum021G1;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg021G1;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg021G1;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum021G1;

	/**
	 １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit021G1;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit021G1Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit021G1Index;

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
	private static final String PAGE_ID = "hmma_hmma021_hmma021G1";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021G1Logic hmma021G1Logic;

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

		//年リスト取得
		this.yearItems = this.hmma021G1Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));

//    	//ECサイトの契約有無
//    	this.ecSiteAble = this.hmma021G1Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());

		//店舗グループセット
		this.initTenpoGroup(true);

		//店舗来店集計表作成
		this.createJisseki(false);

		// 診療詳細区分設定
		this.hmCommonLogic.setMedicalDetailKbnList(this.hansokuUserDto.getCompanyCd());
		this.medicalDetailKbnLabel1 = this.hmCommonLogic.getMedicalDetailKbn1();
		this.medicalDetailKbnLabel2 = this.hmCommonLogic.getMedicalDetailKbn2();
		this.medicalDetailKbnLabel3 = this.hmCommonLogic.getMedicalDetailKbn3();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender()throws ParseException, IOException{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit021G1Items)
			this.pageLimit021G1Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			this.doCreate();
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doCreate();
		}
		this.monthlySelected = false;
		this.listSelected = false;

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 店舗来店集計表作成
	 * @throws IOException
	 */
	public void createJisseki(final boolean initPageFlg)throws ParseException, IOException{

		// ページ遷移操作情報セット
		//this.settingPageNumInfo();

		boolean isCustomizeKeiz = this.isCustomizeKeiz();

		//バッチで作成されたCSVからデータを読み込む
		if (this.isHmma02104CSV()) {

    		if(isCustomizeKeiz){
        		// 助成・生保・労災商品グループリスト取得
        		this.goodsGroupDtoItems = this.hmma021G1Logic.getTenpoGroupInSubsidyEtcByCsv(this.getBatchCsvFilePath());
    		} else {

    			//集計グループ詳細名の取得
    			this.groupHeaderDetailItems = this.hmma021G1Logic.getGroupHeaderDetailByCsv(this.getBatchCsvFilePath());

    			//集計グループ名の取得
    			this.groupHeaderItems = this.hmma021G1Logic.getGroupHeaderByCsv(this.groupHeaderDetailItems);

    		}

    		//月別売上実績取得
    		this.tjItems = this.hmma021G1Logic.readCSVFile(this.hansokuUserDto.getCompanyCd(), this.getBatchCsvFilePath(),
    				this.goodsGroupDtoItems, this.schTenpoGroup, this.year, this.month, isCustomizeKeiz, this.groupHeaderDetailItems);

		} else {

    		// 全件数取得
    		//this.allDataCnt = this.hmma021G1Logic.selectJissekiCnt(this, this.hansokuUserDto);

    		if(isCustomizeKeiz){
    			// 助成・生保・労災商品グループリスト取得
    			this.goodsGroupDtoItems = this.hmma021G1Logic.selectTenpoGroupInSubsidyEtc(this.hansokuUserDto);
    		}else{

    			//集計グループ名の取得
    			this.groupHeaderItems = this.hmma021G1Logic.selectGroupHeader(this.hansokuUserDto.getCompanyCd());

    			//集計グループ詳細名の取得
    			this.groupHeaderDetailItems = this.hmma021G1Logic.selectGroupHeaderDetail(this.hansokuUserDto.getCompanyCd());
    		}

    		// ページ遷移情報を設定
    		//this.setPageMoveInfo(initPageFlg);

    		//月別売上実績取得
    		//this.tjItems = this.hmma021G1Logic.selectJisseki(this, this.hansokuUserDto, false);
    		this.tjItems = this.hmma021G1Logic.selectJisseki(this, this.hansokuUserDto, true);
		}

   		if(this.isCustomizeKeiz()){
    		if(0 < goodsGroupDtoItems.size()){
    			this.goodsGroupCountColspan = String.valueOf(this.goodsGroupDtoItems.size());
    			this.exitGoodsGroupFlg = true;
    		}
   		}
	}

	/**
	 * バッチで作成したCSVファイルパス
	 *
	 * @return
	 * @throws IOException
	 */
	private String getBatchCsvFilePath() throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		//所属店舗グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator + "Hmma021G1STask";
		String filename = dir + File.separator + "expdata_" + String.format("%1$04d", this.year) + String.format("%1$02d", this.month) + ".csv";

		return filename;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page021G1 == null ? 0 : this.page021G1;
		this.clkPrevFlg = this.clkPrevFlg021G1 == null ? false : this.clkPrevFlg021G1;
		this.clkNextFlg = this.clkNextFlg021G1 == null ? false : this.clkNextFlg021G1;
		this.clkLastFlg = this.clkLastFlg021G1 == null ? false : this.clkLastFlg021G1;
		this.lastPageNum = this.lastPageNum021G1 == null ? 0 : this.lastPageNum021G1;

		this.page021G1 = null;
		this.clkPrevFlg021G1 = null;
		this.clkNextFlg021G1 = null;
		this.clkLastFlg021G1 = null;
		this.lastPageNum021G1 = null;
	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 * @throws ParseException
	 */
	public void doExport() throws IOException, ParseException {

		List<TenpoRaitenDto> tjItem = null;

		//バッチで作成されたCSVをダウンロード
		if (this.isHmma02104CSV()) {

			//月別売上実績取得
    		tjItem = this.hmma021G1Logic.readCSVFile(this.hansokuUserDto.getCompanyCd(), this.getBatchCsvFilePath(),
    				this.goodsGroupDtoItems, this.schTenpoGroup, this.year, this.month, this.isCustomizeKeiz(), this.groupHeaderDetailItems);
		} else {

			//月別売上実績取得
    		tjItem = this.hmma021G1Logic.selectJisseki(this, this.hansokuUserDto, true);
		}

   		this.exportTenpoRaitenCSV(this.tmpFolder,tjItem);
	}

	/**
	 * 表作成ボタン（非表示、年・月変更時押される）
	 * @return
	 * @throws IOException
	 */
	public Class<?> doCreate()throws ParseException, IOException{

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		//店舗来店集計表作成
		this.createJisseki(true);

		return null;

	}

	/**
	 * 店舗グループのリンク処理
	 * @return
	 */
	public Class<?> doSelectTenpoGroup(){

		this.schTenpoGroup = this.tjItems.get(this.tjIndex).getThTenpoGroupNo().toString();

		return Hmma02180Page.class;

	}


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

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * 集計グループ名のcolspan
	 * @return
	 */
	public String getGroupHeaderTdColspan() {

		return this.groupHeaderItems.get(this.groupHeaderIndex).getColSpan().toString();
	}

	/**
	 * 集計グループ毎の区切り線
	 * @return
	 */
	public String getSubsidyEtcTdStyleClass(){
		if(this.groupHeaderDetailItems.size() < (this.subsidyEtcIndex + 1) + 1){
			return "";
		}else{
			//バッチで作成されたCSVからデータを読み込んでる場合はコードが無いので名前で判断
			if (this.groupHeaderDetailItems.get(this.subsidyEtcIndex).getGroupCd() == null) {

    			if(!this.groupHeaderDetailItems.get(this.subsidyEtcIndex).getGroupName().equals(
    					this.groupHeaderDetailItems.get(this.subsidyEtcIndex + 1).getGroupName())){
    				return "rightBorder";
    			}else{
    				return "";
    			}
			} else {

    			if(!this.groupHeaderDetailItems.get(this.subsidyEtcIndex).getGroupCd().equals(
    					this.groupHeaderDetailItems.get(this.subsidyEtcIndex + 1).getGroupCd())){
    				return "rightBorder";
    			}else{
    				return "";
    			}
			}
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
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum021G1 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum021G1;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit021G1;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit021G1 = pageLimit;
	}

    /**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	@Override
	protected int getIniPageLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(null, null, "hmma021G.default.page.limit");
		return integerParam.intValue();
	}

	/**
	 * 店舗グループリンクのonclick設定
	 * @return
	 */
	public String gettenpoGroupLinkOnclick(){

		return "linkSubmitNewWindow('hmma021G1Form','includeChildBody:hmma021G1Form:tjItems:" + this.tjIndex + ":doSelectTenpoGroup');";

	}

	/**
	 * 店舗グループ表示⇔単独店舗表示　切替表示可否
	 */
	public boolean getgroupFlgDisp(){

		//単独店舗表示の場合は表示する
		if(this.groupFlg == false){
			return true;
		}else{
			for(TenpoRaitenDto thDto:this.tjItems){
				if(!HmConst.TENPO_GROUP_KBN_ONE.equals(thDto.getThTenpoGroupKbn())){
					//グループ単位の店舗グループが１つでもある場合は表示
					return true;
				}
			}
			//全て単独店舗の場合表示しない
			return false;
		}
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma021G1Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021G1','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021G1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021G1','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021G1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('021G1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('021G1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021G1Form:pageLimit021G1Items:" + this.pageLimit021G1Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws ParseException
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException, ParseException {

		FormListDto formListDto =
			this.pageLimit021G1Items.get( this.pageLimit021G1Index );

		this.pageLimit021G1 = formListDto.getValue();

		//再検索
		this.createJisseki(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit021G1Items.get( this.pageLimit021G1Index );

		if( null == this.pageLimit021G1 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit021G1 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String gettjRowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.tjIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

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
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021G1Form'," + this.label + ",12)";
	}

	/**
	 * CSVエクスポート
	 * @author m.nishiki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tjItem エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	 protected void exportTenpoRaitenCSV(String tmpFolder, List<TenpoRaitenDto> tjItem) throws IOException {


		if (tjItem == null || tjItem.size() <= 0) {
			return;
		}

		this.createExportFile(tmpFolder, tjItem);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tjItem エクスポートするデータ
	 * @throws IOException
	 */
	private void createExportFile(String tmpFolder,  List<TenpoRaitenDto> tjItem) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("集計開始日");
		ttmpLine.add(GrDate.timestampToStr(tjItem.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("集計終了日");
		ttmpLine.add(GrDate.timestampToStr(tjItem.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add(HmConst.CSV_CELL_TITLE_RANKINGNO);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_TH_TENPO_GROUP_NAME);
		if(this.isCustomizeKeiz()){
			/*
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JUSEI_SINKAN_KYAKUSU);
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JUSEI_SAISIN_KYAKUSU);
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JUSEI_SAIRAI_KYAKUSU);
			*/
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JUSEI_KYAKUSU + "(" + this.medicalDetailKbnLabel1 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JUSEI_KYAKUSU + "(" + this.medicalDetailKbnLabel2 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JUSEI_KYAKUSU + "(" + this.medicalDetailKbnLabel3 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JUSEI_GOUKEI_KYAKUSU);
			/*
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_INNAI_SINKAN_KYAKUSU);
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_INNAI_SAISIN_KYAKUSU);
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_INNAI_SAIRAI_KYAKUSU);
			*/
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_INNAI_KYAKUSU + "(" + this.medicalDetailKbnLabel1 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_INNAI_KYAKUSU + "(" + this.medicalDetailKbnLabel2 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_INNAI_KYAKUSU + "(" + this.medicalDetailKbnLabel3 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_INNAI_GOUKEI_KYAKUSU);
			/*
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_SINKAN_KYAKUSU);
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_SAISIN_KYAKUSU);
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_SAIRAI_KYAKUSU);
			*/
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_KYAKUSU + "(" + this.medicalDetailKbnLabel1 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_KYAKUSU + "(" + this.medicalDetailKbnLabel2 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_KYAKUSU + "(" + this.medicalDetailKbnLabel3 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_GOUKEI_KYAKUSU);
			/*
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_SINKAN_KYAKUSU);
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_SAISIN_KYAKUSU);
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_SAIRAI_KYAKUSU);
			*/
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_KYAKUSU + "(" + this.medicalDetailKbnLabel1 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_KYAKUSU + "(" + this.medicalDetailKbnLabel2 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_KYAKUSU + "(" + this.medicalDetailKbnLabel3 + ")");
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_CHUUSI_KYAKUSU);
			ttmpLine.add(HmConst.CSV_CELL_TITLE_JIKO_GOUKEI_KYAKUSU);
			// 助成・生保・労災
			for(GoodsGroupDto gg : goodsGroupDtoItems){
				ttmpLine.add(gg.getGoodsGroupName());
			}
		} else {
			for(RepHmma021g0SummaryGroupDto subItems : this.groupHeaderDetailItems){
				ttmpLine.add(String.format("%s(%s)", subItems.getGroupName(), subItems.getDetailKbnName()));
			}
		}
		ttmpLine.add(HmConst.CSV_CELL_TITLE_TH_HEAD_COUNT);

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( TenpoRaitenDto dto : tjItem ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			// 順位
			tmpLine.add(String.valueOf(dto.getRankingNo()));
			// 店舗名
			tmpLine.add(String.valueOf(dto.getThTenpoGroupName()));
			if(this.isCustomizeKeiz()){
				// 柔整保険(新患)
				tmpLine.add(String.valueOf(dto.getJuseiSinkanKyakusu()));
				// 柔整保険(再診)
				tmpLine.add(String.valueOf(dto.getJuseiSaisinKyakusu()));
				// 柔整保険(再来)
				tmpLine.add(String.valueOf(dto.getJuseiSairaiKyakusu()));
				// 柔整保険(合計)
				tmpLine.add(String.valueOf(dto.getJuseiGoukeiKyakusu()));

				// 鍼灸院内(新患)
				tmpLine.add(String.valueOf(dto.getSinkyuInnaiSinkanKyakusu()));
				// 鍼灸院内(再診)
				tmpLine.add(String.valueOf(dto.getSinkyuInnaiSaisinKyakusu()));
				// 鍼灸院内(再来)
				tmpLine.add(String.valueOf(dto.getSinkyuInnaiSairaiKyakusu()));
				// 鍼灸院内(合計)
				tmpLine.add(String.valueOf(dto.getSinkyuInnaiGoukeiKyakusu()));

				// 鍼灸訪問(新患)
				tmpLine.add(String.valueOf(dto.getSinkyuHoumonSinkanKyakusu()));
				// 鍼灸訪問(再診)
				tmpLine.add(String.valueOf(dto.getSinkyuHoumonSaisinKyakusu()));
				// 鍼灸訪問(再来)
				tmpLine.add(String.valueOf(dto.getSinkyuHoumonSairaiKyakusu()));
				// 鍼灸訪問(合計)
				tmpLine.add(String.valueOf(dto.getSinkyuHoumonGoukeiKyakusu()));

				// 交通事故
				// 交通事故(新患)
				tmpLine.add(String.valueOf(dto.getJikoSinkanKyakusu()));
				// 交通事故(再診)
				tmpLine.add(String.valueOf(dto.getJikoSaisinKyakusu()));
				// 交通事故(再来)
				tmpLine.add(String.valueOf(dto.getJikoSairaiKyakusu()));
				// 交通事故(中止)
				tmpLine.add(String.valueOf(dto.getJikoChuusiKyakusu()));
				// 交通事故(合計)
				tmpLine.add(String.valueOf(dto.getJikoGoukeiKyakusu()));

				// 助成・生保・労災
				if (dto.getSubsidyEtcItems() != null) {
    				for(GoodsGroupForKeizDto gg : dto.getSubsidyEtcItems()){
    					tmpLine.add(String.valueOf(gg.getHeadCount()));
    				}
				}
			} else {
				if (dto.getSubsidyEtcItems() != null) {
    				for(GoodsGroupForKeizDto subItems : dto.getSubsidyEtcItems()){
    					tmpLine.add(String.valueOf(subItems.getHeadCount()));
    				}
				}
			}

			// 総来店数
			tmpLine.add(String.valueOf(dto.getThHeadCount()));

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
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
}
