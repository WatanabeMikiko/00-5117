/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HikakuJissekiDto;
import jp.co.groony.hm.dto.HikakuJissekiSubDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.GoodsGroupLogic;
import jp.co.groony.hm.logic.HmCsvByAllStoreGoodsImpl;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.HmCsvLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 商品別売上集計表－日別
 * @author T.Ohuchi
 */
public class Hmma021F1Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021F1";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	// ↓↓↓↓↓↓↓↓比較表日付↓↓↓↓↓↓↓↓
	//------基準日-----
	/**
	 * 基準日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date hikakuDate1;
	/**
	 * 基準曜日
	 */
	@PageScope
	public String hikakuWeekText1;
	//------前日-----

	// ↑↑↑↑↑↑↑↑比較表日付↑↑↑↑↑↑↑↑

	/**
	 * 検索条件項目（商品グループリスト）
	 */
	@PageScope
	public List<FormListDto> schGoodsGroupItems;

	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 比較表のIndex
	 */
	@PageScope
	public int hikakuIndex;

	/**
	 * 比較表リスト
	 */
	@PageScope
	public List<HikakuJissekiDto> hikakuItems;

	@PageScope
	public HikakuJissekiDto hikaku;

	@PageScope
	public List<HikakuJissekiSubDto> srSalesTotalCntsItems;

	@PageScope
	public HikakuJissekiSubDto srSalesTotalCnts;

	/**
	 * ２列目（販売数）可変
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salCnt2;

	/**
	 * ２列目（売上合計）可変
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salTotal2;


	/**
	 * 商品グループ売上リスト(可変） インデックス
	 */
	@PageScope
	public int srSalesTotalCntsIndex;

	@PageScope
	public HikakuJissekiDto srSalesTotalCnt;


	//-----比較リスト内項目START------
	/**
	 * 売上データの有り無し（リンク判断に使用）
	 * true:データ有り false:データ無し
	 */
	@PageScope
	public boolean dataFlg;
	/**
	 * リスト区分コード（汎用マスターと商品コード共通）
	 */
	@PageScope
	public String kbnCd;

	/**
	 * リスト区分名
	 */
	@PageScope
	public String kbnName;

	/**
	 * リスト区分名（文字数カット）
	 */
	@PageScope
	public String kbnCutNameDsp;

	/**
	 * 基準１列目（販売数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salCnt1;

	/**
	 * 基準１列目（売上合計）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salTotal1;


	//-----比較リスト内項目END------


	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * (日次明細用)出力年月日
	 */
	public String targetYMD = null;

	/**
	 * (日次明細用)通し番号 開始
	 */
	public Integer startNo = 0;
	/* Add end n.shinki 日本ビューティ対応 */

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/


	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/


	/**
	 * 比較日１検索キー
	 */
	@PageScope
	public SalesSKey skey1;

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

	/**
	 * 一覧絞込みキー（商品グループ）
	 */
	@SubapplicationScope
	@Required
	public String schGoodsGroup;

	/**
	 * 商品名カットサイズ
	 */
	@PageScope
	public Integer cutGdsGoodsNameSize;

//	/**
//	 * 比較最大値1
//	 */
//	@PageScope
//	public Long max1;
//
//	/**
//	 * 比較最大値2
//	 */
//	@PageScope
//	public Long max2;
//
//	@PageScope
//	public List<Long>  maxs2;

	/*----------------------------------------------*/
	/*検索条件　追加 20140404 T.Ohuchi  			*/
	/*----------------------------------------------*/
//	/**
//	 * 一覧タイトル（可変）販売数
//	 */
//	private String thUriCnt;
//
//	/**
//	 * 一覧タイトル（可変）売上高合計
//	 */
//	private String thUriTotal;

	/**
	 * 店舗グループインデックス
	 */
	@PageScope
	public Integer tenpoGroup021F1Index;

	/**
	 * 店舗グループリスト
	 */
	@PageScope
	public List<HikakuJissekiDto> tenpoGroup021F1Items;

	/**
	 * 店舗グループインデックス タイトル
	 */
	@PageScope
	public Integer title021F1Index;

	/**
	 * 店舗グループリスト タイトル
	 */
	@PageScope
	public List<HikakuJissekiDto> title021F1Items;

	/**
	 * 店舗グループ会社コード
	 */
	@PageScope
	public Integer thCompanyCdTenpo;

	/**
	 * 店舗グループオフィスコード
	 */
	@PageScope
	public Integer thOfficeCd;

	/**
	 * 店舗グループNO
	 */
	@PageScope
	public Integer thTenpoGroupNo;

	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String tenpoGroupName;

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
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum021F1;

	/**
	 * 店舗グループ単位表示フラグ
	 */
	@PageScope
	public boolean groupFlg = true;

	/**
	 * 子画面タイトル
	 */
	@PageScope
	public String csvTitle;

//	/*----------------------------------------------*/
//	/*PDF印刷										*/
//	/*----------------------------------------------*/
//	/**
//	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
//	 */
//	@PageScope
//	public boolean pdfPrintFlg = false;
//
//	/**
//	 * ユーザデータURL（PDF印刷）
//	 */
//	@PageScope
//	public String hmDataUrl = "";

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma021F1Logic hmma021F1Logic;

	/**
	 *　商品グループ共通ロジック
	 */
	public GoodsGroupLogic goodsGroupLogic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック　権限未定の為コメント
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

		//戻り値セット
//		this.windowRetPage = Hmma02113Page.class;


		//店舗グループセット
		this.initTenpoGroup(true);

		//商品グループリストの設定
		if(null == this.schGoodsGroupItems){
			//選択中の単独店舗グループコードから店舗コード取得

			this.schGoodsGroupItems =
				this.goodsGroupLogic.getFormList2(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());

		}
		if (schGoodsGroup == null && this.schGoodsGroupItems != null && this.schGoodsGroupItems.size() > 0) {
			schGoodsGroup = schGoodsGroupItems.get(0).getValue();
		}

		//基準日初期値セット
		if( null == this.kijyunDate )this.kijyunDate = GrDate.getSysDate();

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if(this.isTenpo()){

			// 2010/10/05 hamada add
			setschGoodsGroupItems();

			//カレンダー日付選択時処理
//			if( true == this.calendarSelected ) {
//				//基準日の詳細表示に設定
//				this.hikakuSet();
//			}
			//表示件数リスト選択時処理
			if( true == this.listSelected ){
				this.setTenpoGroupName(); // //選択店舗グループ名取得
//				this.hikakuSet();
			}

			//比較日付セット
			this.hikakuSet();

			this.calendarSelected = false;
			this.listSelected = false;

			// レイアウト情報設定
			this.setInfoForLayout();
		}

		return null;
	}



	// 2010/10/05 hamada add
	private void setschGoodsGroupItems() {
		//選択中の単独店舗グループコードから店舗コード取得

		if (null != this.schTenpoGroup) {
			this.schGoodsGroupItems =
				this.goodsGroupLogic.getFormList2(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.schTenpoGroup));
		} else {
			this.schGoodsGroupItems =
				this.goodsGroupLogic.getFormList2(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());
		}

	}


	/**
	 * 店舗グループ設定
	 * @return
	 */
	public String getthTenpoGroupName(){
		if(null != this.tenpoGroup021F1Index){
			return this.tenpoGroup021F1Items.get(this.tenpoGroup021F1Index).getThTenpoGroupName();
		}else{
			return  null;
		}
	}

	/**
	 * 一覧タイトル（可変）販売数
	 * @return
	 */
	public String getthUriCnt(){
		if(null != this.title021F1Index){
			return this.title021F1Items.get(this.title021F1Index).getThUriCnt();
		}else{
			return  null;
		}
	}
	/**
	 * 一覧タイトル（可変）売上高合計
	 * @return
	 */
	public String getthUriTotal(){
		if(null != this.title021F1Index){
			return this.title021F1Items.get(this.title021F1Index).getThUriTotal();
		}else{
			return  null;
		}
	}


	/**
	 * 店舗グループ別売上のColspan数設定
	 * @return
	 */
	public String gettenpoGroupSalesColumnColspan(){
		return Integer.toString(this.tenpoGroup021F1Items.size());
	}


	/**
	 * 比較日付をセット
	 */
	private void hikakuSet(){

		//商品別日別のリアルタイム集計
		hmma021F1Logic.goodsDailySalesTotal(this.getHansokuUserDto().getCompanyCd());

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) ){
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
		}

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//選択した商品グループが商品グループリストあるかチェックしてない場合はリストの先頭を設定する。
		if (!this.hmma021F1Logic.chkSchGoodsGroup(this.schGoodsGroup, this.schGoodsGroupItems)) {
			this.schGoodsGroup = this.schGoodsGroupItems.get(0).getValue();
		}

		//商品名カットサイズセット（比較表区分名）
		this.cutGdsGoodsNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma021F1.KbnName.cutsize");


		//---------基準日----------
		//日付取得
		this.hikakuDate1 = this.kijyunDate;
		//曜日取得
		this.hikakuWeekText1 = GrDate.getDayOfWeek( this.hikakuDate1 );
		//検索キー取得
		this.skey1 = this.hmma021F1Logic.getSKey(this.getHansokuUserDto().getCompanyCd(), officeCd, this.hikakuDate1, false, false, this.dispZeinuki);

		Integer tenpoGroupNo = new Integer(Integer.valueOf(this.schTenpoGroup));
		Integer compCd = this.getHansokuUserDto().getCompanyCd();

		//---------比較表対象店舗グループ名称セット-----------
		this.tenpoGroup021F1Items =
			this.hmma021F1Logic.getTenpoGroup021F1Items(
					compCd,
					officeCd,
					schGoodsGroup,
					cutGdsGoodsNameSize,
					skey1, tenpoGroupNo);

		List<HikakuJissekiDto> itemsTmp = new ArrayList<HikakuJissekiDto>();
		this.hikakuItems = null;
		this.hikakuItems = new ArrayList<HikakuJissekiDto>();
		List<Long> data =  new ArrayList<Long>();
		data.add(0L);

		itemsTmp =
		this.hmma021F1Logic.goodsHikakuListDataSet(
			compCd,
			officeCd,
			schGoodsGroup,
			cutGdsGoodsNameSize,
			skey1, tenpoGroupNo, null, this.dispZeinuki);

		int index = 0;
		int loopcount = 0;
		Long salesTotal = new Long(0L);
		Long salesCnt = new Long(0L);
		// 総計行 編集
		for(HikakuJissekiDto itDto : itemsTmp){
			String kbnCdBase = null;
			String kbnCdNext = null;
			if(itemsTmp.size()>index){
				// 商品コード
				kbnCdBase = itemsTmp.get(index).getKbnCd();
				if(index + 1 < itemsTmp.size())
					kbnCdNext = itemsTmp.get(index + 1).getKbnCd();
				else
					kbnCdNext = itemsTmp.get(index).getKbnCd();

				if(kbnCdBase.toString().equals(kbnCdNext.toString())){
					if(0 == loopcount){
						this.hikakuItems.add(itDto); //総計行開始
						loopcount ++;
					}
					//売上総計
					salesTotal = salesTotal + itDto.getSalTotal1();
					salesCnt = salesCnt + itDto.getSalCnt1();

					if( index +1 == itemsTmp.size() ){
						// 最終データ処理
						int i = this.hikakuItems.size();

						this.hikakuItems.get(i-1).setSalCnt1(salesCnt);
						this.hikakuItems.get(i-1).setSalTotal1(salesTotal);
					}
				}else{
					// 店舗選択時（単独）
					if(0 == loopcount){
						this.hikakuItems.add(itDto); //総計行開始
					}
					//売上総計
					salesTotal = salesTotal + itDto.getSalTotal1();
					salesCnt = salesCnt + itDto.getSalCnt1();

					if( 0 < this.hikakuItems.size() ){
						int i = this.hikakuItems.size();

						this.hikakuItems.get(i-1).setSalCnt1(salesCnt);
						this.hikakuItems.get(i-1).setSalTotal1(salesTotal);
					}
					loopcount = 0;
					salesTotal = new Long(0L);
					salesCnt = new Long(0L);

				}
			}
			index ++;

		}


		int dataIdx = 0;
		index = 0;
		loopcount = 0;
		List<HikakuJissekiSubDto> totalSubItems= new ArrayList<HikakuJissekiSubDto>();
		HikakuJissekiSubDto totalItems = new HikakuJissekiSubDto();
		salesTotal = new Long(0L);
		salesCnt = new Long(0L);
		// 店舗行開始 編集
		for(HikakuJissekiDto itListDto : itemsTmp){
			String kbnCdBase = null;
			String kbnCdNext = null;
			if(itemsTmp.size()>index){
				// 商品コード
				kbnCdBase = itemsTmp.get(index).getKbnCd();
				if(index + 1 < itemsTmp.size())
					kbnCdNext = itemsTmp.get(index + 1).getKbnCd();
				else
					kbnCdNext = itemsTmp.get(index).getKbnCd();

				if(kbnCdBase.toString().equals(kbnCdNext.toString())){
					if(0 == loopcount){
						loopcount ++;
					}
					//商品グループ別売上設定
					totalItems.setSalCnt2(itListDto.getSalCnt2());
					totalItems.setSalTotal2(itListDto.getSalTotal2());
					totalSubItems.add(totalItems);


					if( index +1 == itemsTmp.size() ){
						// 最終データ処理
						this.hikakuItems.get(dataIdx).setSrSalesTotalCntsItems(totalSubItems);
					}
				}else{

					// 店舗選択時（単独）
					// 商品グループ別売上設定
					totalItems.setSalCnt2(itListDto.getSalCnt2());
					totalItems.setSalTotal2(itListDto.getSalTotal2());

					totalSubItems.add(totalItems);

					if( 0 < this.hikakuItems.size() ){

						if(dataIdx < this.hikakuItems.size()){
							this.hikakuItems.get(dataIdx).setSrSalesTotalCntsItems(totalSubItems);
						}
					}
					// 商品コードが変わったタイミング
					dataIdx ++;

					loopcount = 0;
					totalSubItems = null;
					totalSubItems= new ArrayList<HikakuJissekiSubDto>();

				}
				totalItems = null;
				totalItems = new HikakuJissekiSubDto();
			}
			index ++;

		}

		// 重複店舗情報の削除
		if (1 < this.tenpoGroup021F1Items.size()) {
			List<Integer> indexList = new ArrayList<Integer>() ;
			Integer oldThOfficeCd = this.tenpoGroup021F1Items.get(0).getThOfficeCd() ;
			for(int i=1 ; i < this.tenpoGroup021F1Items.size() ; i++) {
				Integer newThOfficeCd = this.tenpoGroup021F1Items.get(i).getThOfficeCd() ;
				if (oldThOfficeCd.equals(newThOfficeCd)) {
					indexList.add(i) ;
				}
				oldThOfficeCd = newThOfficeCd ;
			}

			for(int i=indexList.size()-1 ; 0 <= i ; i--) {
				int no = indexList.get(i) ;
				this.tenpoGroup021F1Items.remove(no) ;
				for(HikakuJissekiDto hikakuJissekiDto:this.hikakuItems) {
					Long salCnt1 = hikakuJissekiDto.getSalCnt1() ;
					Long salCnt2 = hikakuJissekiDto.getSrSalesTotalCntsItems().get(no).getSalCnt2() ;
					hikakuJissekiDto.setSalCnt1(salCnt1-salCnt2) ;

					Long salTotal1 = hikakuJissekiDto.getSalTotal1() ;
					Long salTotal2 = hikakuJissekiDto.getSrSalesTotalCntsItems().get(no).getSalTotal2() ;
					hikakuJissekiDto.setSalTotal1(salTotal1-salTotal2) ;

					hikakuJissekiDto.getSrSalesTotalCntsItems().remove(no)  ;
				}
			}
		}

		// 一覧タイトル情報
		if(null != this.tenpoGroup021F1Items){
			this.title021F1Items = new ArrayList<HikakuJissekiDto>();
			for(HikakuJissekiDto jissekiDto : this.tenpoGroup021F1Items){
				this.title021F1Items.add(jissekiDto);
			}
		}

	}

	/**
	 * CSV出力
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public void doExport() throws Exception {

		if (this.hikakuItems != null && !this.hikakuItems.isEmpty()) {

			HmCsvInterface impl = new HmCsvByAllStoreGoodsImpl(
					this.tenpoGroup021F1Items, this.hikakuItems,
					this.selectTenpoGroupName,
					HmCsvByAllStoreGoodsImpl.SelectType.TYPE_DATE,
					this.kijyunDate, this.isPosKbn(), this.ecSiteAble, this.dispZeinuki);

			// CSVファイル出力パスの作成
			StringBuilder builder = new StringBuilder(
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
			builder.append(File.separator);
			builder.append(HmConst.SALES_TOTAL_CHART_FOLDER_NAME);
			builder.append(File.separator);
			builder.append(this.tmpFolder);

			// ディレクトリパス
			String dir = builder.toString();

			builder.append(File.separator);
			builder.append(HmConst.EXPDATA_CSV_PATH);

			// ブラウザ用ファイル名
			String browser = getEncodedStringByBrowser(HmConst.EXPDATA_CSV_PATH);

			// CSV出力ロジックのインスタンス
			HmCsvLogic csvLogic = new HmCsvLogic(this.facesContext,
					this.response, impl);

			// CSV出力
			csvLogic.execute(dir, builder.toString(), browser);
		}

	}

	/**
	 * 店舗グループ名・区分設定処理
	 */
	@Override
	protected void setTenpoGroupName(){
		//選択店舗グループ名・区分取得
		if( !GrStr.isBlank(this.schTenpoGroup) ){
			TenpoGroupDto selTenpoGroupDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
			//選択店舗グループ名設定
			this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();
			//選択店舗グループ区分設定
			this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();
		}

	}

	/**
	 * メニュー画面遷移
	 * @return
	 */
	@Override
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02100() {

		//メニュー画面に遷移
		return Hmma02100Page.class;
	}
	/**
	 * 会計集計（日別）遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER, properties="kijyunDate" )
	@Override
	public Class<?> doHmma02103() {


		return Hmma02103Page.class;
	}
//
//	/**
//	 * 担当別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER)
//	@Override
//	public Class<?> doHmma02123() {
//
//		return Hmma02123Page.class;
//	}
	/**
	 * 客層別売上画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	@Override
	public Class<?> doHmma02133() {

		return Hmma02133Page.class;
	}

	/**
	 * 日別画面遷移
	 * @return
	 */
	@Override
	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma021F1() {

		return Hmma021F1Page.class;
	}

	/**
	 * 月別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma021F2() {

		return Hmma021F2Page.class;
	}


	/**
	 * 売上実績画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
	public Class<?> doHmma02180() {
		return Hmma02180Page.class;
	}

	/**
	 * 店舗比較表画面遷移
	 * @return
	 */
	@Override
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021A0() {
		return Hmma021A0Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 商品名onclickのダイナミックプロパティ
	 * @return
	 */
	public String getGoHmma02133Onclick(){

		//客層別集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_CUSTOMERTYPE_DAY + "('" + this.hikakuItems.get(this.hikakuIndex).getKbnCd() + "', true, false )";

	}



	/**
	 * リンク無し（詳細）
	 * @return 売上データない場合表示
	 */
	public String getLinkoutStyle(){

		if( this.hikakuItems.get(this.hikakuIndex).isDataFlg() ){
			//非表示
			return "display:none;";
		}else{
			//表示
			return "";
		}

	}


	/**
	 * 比較表の項目名ツールチップのダイナミックプロパティ(詳細リンク有)
	 * @return
	 */
	public String getKbnNameTpTitle() {
		return this.hikakuItems.get(this.hikakuIndex).getKbnName();
	}

	/**
	 * 比較項目1販売数の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalCnt1Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma021F1Logic.getMax1()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt1().equals(this.hmma021F1Logic.getMax1()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}
	/**
	 * 比較項目1売上高の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalTotal1Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma021F1Logic.getMax1()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt1().equals(this.hmma021F1Logic.getMax1()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakurowStyleClass() {
		return (hikakuIndex + 1) % 2 == 0 ? HmConst.CLASS_CELL_RIGHT
				: HmConst.CLASS_CELL_RIGHT + HmConst.CLASS_TABLE_ALT;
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

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 日次明細CSVエクスポート
	 * @throws IOException
	 */
	public Class<?> doExportBeauty() throws IOException {

		List<HikakuJissekiDto> exList = this.hmma021F1Logic.selectDailyDetailInfo(
				this.hansokuUserDto.getCompanyCd(),
				targetYMD);

		this.exportTantouSalesCSV(
				this.tmpFolder,
				exList);
		return null;
	}
	/**
	 * CSVエクスポート（担当別実績集計表）
	 * @author n.shinki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	protected void exportTantouSalesCSV(String tmpFolder, List<HikakuJissekiDto> srthItems) throws IOException {

		if (srthItems == null || srthItems.size() <= 0) {
			return;
		}

		this.createTantouSalesExportFile(tmpFolder, srthItems);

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
	 * エクスポートするデータのCSVファイルを作成（日次明細）
	 * @author n.shinki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @throws IOException
	 */
	private void createTantouSalesExportFile(String tmpFolder,  List<HikakuJissekiDto> srthItems) throws IOException {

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
		ttmpLine.add("会計明細日付");
		ttmpLine.add("通し番号");
		ttmpLine.add("売上区分");
		ttmpLine.add("店舗番号");
		ttmpLine.add("店舗名");
		ttmpLine.add("商品コード");
		ttmpLine.add("商品名");
		ttmpLine.add("販売個数");
		ttmpLine.add("数量単位");
		ttmpLine.add("単価");
		ttmpLine.add("会計金額");
		ttmpLine.add("税種別");
		ttmpLine.add("消費税率");
		ttmpLine.add("消費税額");
		ttmpLine.add("");
		ttmpLine.add("");
		ttmpLine.add("");
		ttmpLine.add("");
		ttmpLine.add("");
		ttmpLine.add("");

		// CSV出力
		csvWriter.writeNext( ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;
		Integer seqNo = this.startNo;

		for( HikakuJissekiDto dto : srthItems ) {

			//売上区分=1は出力
			//それ以外はデータフラグ=trueの場合のみ出力
			if(!dto.getGdsSalesKbn().equals("1") && !dto.isDataFlg()){
				continue;
			}

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行
			//会計明細日付
			tmpLine.add(String.valueOf(this.targetYMD.replaceAll("/", "")));
			//通し番号
			tmpLine.add(String.valueOf(String.format("%1$06d",seqNo)));
			seqNo ++;

			//売上区分
			tmpLine.add(String.valueOf(dto.getGdsSalesKbn()));
			//店舗番号
			if(dto.getThOfficeCd() == null) {
				tmpLine.add("");
			} else {
				tmpLine.add(String.valueOf(dto.getThOfficeCd()));
			}
			//店舗名
			tmpLine.add(String.valueOf(GrStr.rightPad(dto.getThTenpoGroupName(),32)));
			//商品コード
			if (dto.getGdsSalesKbn().equals(HmConst.GOODS_SALES_KBN_TECH)) {
				tmpLine.add(String.valueOf(GrStr.conStr(25, " ")));
			} else {
				if(dto.getKbnCd() == null){
					tmpLine.add("");
				} else {
					tmpLine.add(String.valueOf(dto.getKbnCd()));
				}
			}
			//商品名
			tmpLine.add(String.valueOf(GrStr.rightPad(dto.getKbnName(),36)));
			//販売個数
			tmpLine.add(String.valueOf(dto.getSalCnt1()));
			//数量単位
			tmpLine.add(String.valueOf(GrStr.conStr(4, " ")));
			//単価
			tmpLine.add(String.valueOf(GrStr.conStr(8, " ")));
			//会計金額
			tmpLine.add(String.valueOf(dto.getSalTotal1()));
			//税種別
			tmpLine.add(dto.getConsumptionTaxKbn());
			//消費税率
			tmpLine.add(String.valueOf(dto.getConsumptionTaxRate()));
			//消費税額
			tmpLine.add(String.valueOf(dto.getConsumptionTax()));

			//ダミー欄１
			tmpLine.add(String.valueOf(GrStr.conStr(11, " ")));
			//ダミー欄２
			tmpLine.add(String.valueOf(GrStr.conStr(5, " ")));
			//ダミー欄３
			tmpLine.add(String.valueOf(GrStr.conStr(12, " ")));
			//ダミー欄４
			tmpLine.add(String.valueOf(GrStr.conStr(12, " ")));
			//ダミー欄５
			tmpLine.add(String.valueOf(GrStr.conStr(5, " ")));
			//ダミー欄６
			tmpLine.add(String.valueOf(GrStr.conStr(36, " ")));

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}
//	/**
//	 * 日本ビューティ協会か
//	 * @author n.shinki
//	 *
//	 * @return
//	 */
//	public boolean isJapanBeauty() {
//
//		try {
//			if( this.hmProp.rPropStr(HmConst.JAPAN_BEAUTY_COMPANYCD).equals(this.hansokuUserDto.getCompanyCd().toString()) ) {
//				return true;
//			}
//		} catch (IOException e) {
//			return false;
//		}
//		return false;
//	}
//	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * タブ列結合数
	 * @return
	 */
	public String getChangeTabColspan() {
		if(getTenpoGroup()) return "4";
		return "3";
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
