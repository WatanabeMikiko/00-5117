/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.logic.GoodsGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 商品別売上－時間帯別
 * @author matuda
 */
public class Hmma02111Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 子画面との連携項目								*/
	/*----------------------------------------------*/
//	/**
//	 * レシートＮｏ（購入商品詳細画面・ポイント詳細画面）
//	 */
//	@PageScope
//	public Integer salesNo;
//	/**
//	 * サブウインドウの戻り先
//	 */
//	@PageScope
//	public Class windowRetPage3;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02111";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * ～
	 */
	@PageScope
	public String kara = "～";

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

	/**
	 * 時間帯
	 */
	@PageScope
	public Integer timely;

	/**
	 * 販売数(小計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSadAmount;

	/**
	 * 購入金額(小計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalTotal;

	/**
	 * 販売数(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public float aveSadAmount;

	/**
	 * 購入金額(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public float aveSalTotal;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	// ↓↓↓↓↓↓↓内訳合計↓↓↓↓↓↓↓

	/**
	 * 販売数(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public float totalAveSadAmount;

	/**
	 * 購入金額(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public float totalAveSalTotal;
	/**
	 * 販売数(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSadAmount;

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


	/**
	 * 検索条件項目（商品グループリスト）
	 */
	@PageScope
	public List<FormListDto> schGoodsGroupItems;

	//---------------商品リストSTERT-------------

	/**
	 * 商品リストのIndex
	 */
	@PageScope
	public int goodsIndex;

	/**
	 * 商品リスト
	 */
	@PageScope
	public List<GoodsDto> goodsItems;

	/**
	 * 検索条件項目（商品リスト）
	 */
	@PageScope
	public List<FormListDto> gdsGoodsIdItems;

	/**
	 * 商品ID（オフィスコード+"-"+端末ID+"-"+シリアル）
	 * バックエンドから作成時 オフィスコード=0 端末ID=0
	 */
	@PageScope
	@Required
	public String gdsGoodsId;

	/**
	 * 商品名
	 */
	@PageScope
	@Required
	public String gdsGoodsIdLabel;

	/**
	 * 商品名文字数カット
	 */
	@PageScope
	public String gdsCutGoodsNameDsp;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

//	---------------商品リストEND-------------

//	/**
//	 * 選択中商品名
//	 */
//	@PageScope
//	public String selectGoodsName;
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 内訳詳細リンク制御日数
	 */
	@PageScope
	public Integer daysLimit;

	/**
	 * 内訳詳細画面遷移制御
	 * true リンク許可
	 * false リンク制御
	 */
	@PageScope
	public boolean nextDataFlg;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 売上TBL 検索キー
	 */
	@PageScope
	public SalesSKey skey;

	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;

	/**
	 * カレンダー選択した事を示すフラグ（共通）
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件を商品グループリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 検索条件を商品リスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean goodsListSelected;

//	/**
//	 * 一覧絞込みキー（商品グループ）
//	 */
//	@SubapplicationScope
//	public String schGoodsGroup;

	/**
	 * 商品名カットサイズ
	 */
	@PageScope
	public Integer cutGdsGoodsNameSize;

	/**
	 * 店舗グループバックアップ
	 */
	@PageScope
	public String schTenpoGroupBackUp;

	/**
	 * 商品グループバックアップ
	 */
	@PageScope
	public String schGoodsGroupBackUp;

//	/**
//	 * 選択中商品ＩＤ
//	 */
//	@SubapplicationScope
//	public String selectGoodsId;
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
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02111Logic hmma02111Logic;

	/**
	 *　商品グループ共通ロジック
	 */
	public transient GoodsGroupLogic goodsGroupLogic;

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
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID )) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//戻り値セット
//		this.windowRetPage3 = Hmma02111Page.class;
		//基準日(start)初期値セット
		if( null == this.kijyunDateStart )this.kijyunDateStart = GrDate.getSysDate();
		//基準日(end)初期値セット
		if( null == this.kijyunDateEnd )this.kijyunDateEnd = GrDate.getSysDate();

//		//選択中商品ID初期化
//		this.selectGoodsId = null;
//		//選択中商名初期化
//		this.selectGoodsName = null;

		//店舗グループセット
		this.initTenpoGroup(false);
		//商品グループリストの設定
		if(null == this.schGoodsGroupItems){

			//選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

			this.schGoodsGroupItems =
				goodsGroupLogic.getGoodsGroupList(
						this.getHansokuUserDto().getCompanyCd(),
						officeCd);

			//過去の商品グループを追加
			this.schGoodsGroupItems.add(new FormListDto(HmConst.GOSGROUP_OLD_LABEL,HmConst.GOSGROUP_OLD_VALUE));
		}

		//商品グループの初期値
		if ((this.schGoodsGroup == null || "0".equals(this.schGoodsGroup)) && this.schGoodsGroupItems != null && this.schGoodsGroupItems.size() > 0) {
			this.schGoodsGroup = this.schGoodsGroupItems.get(0).getValue();
		}

		//商品リスト取得
		this.goodsLis();
		if( !GrStr.isBlank(this.selectGoodsId) ) this.gdsGoodsId = this.selectGoodsId;

		//検索
		this.serch();
		//カレンダーセット
		this.calendarSet();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//店舗グループバックアップ
		this.schTenpoGroupBackUp = this.schTenpoGroup;

		return null;
	}

	// 2010/10/05 hamada add
	private void setschGoodsGroupItems() {
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		this.schGoodsGroupItems =
			goodsGroupLogic.getGoodsGroupList(
					this.getHansokuUserDto().getCompanyCd(),
					officeCd);

		//過去の商品グループを追加
		this.schGoodsGroupItems.add(new FormListDto(HmConst.GOSGROUP_OLD_LABEL,HmConst.GOSGROUP_OLD_VALUE));
	}

	/**
	 * カレンダーセット
	 */
	private void calendarSet(){

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		//選択期間曜日取得
		this.weekTextStart = GrDate.getDayOfWeek(this.kijyunDateStart);
		this.weekTextEnd = GrDate.getDayOfWeek(this.kijyunDateEnd);

	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		if (this.hmma02111Logic.checkGoods(this.getHansokuUserDto().getCompanyCd(), officeCd, this.schGoodsGroup)) {

			// 2010/10/05 hamada add
			setschGoodsGroupItems();

			//カレンダー日付選択時処理
			if( true == this.calendarSelected ) {
				//時間帯売上取得
				this.doSerch();
				//PDF表示フラグ初期化(PDF印刷)
				this.pdfPrintFlg = false;
			}
			//商品グル―プリストの商品グル―プ選択時処理
			if( true == this.listSelected ){
				// 2010/10/27 hamada add
				// 店舗変更時に商品リストが変更されていない事があるので変更
	//			//店舗グループが変更されていない時は商品リストの変更
	//			if(this.schTenpoGroup.equals(this.schTenpoGroupBackUp)){
	//				//選択中商品ID初期化
	//				this.selectGoodsId = null;
	//				//選択中商名初期化
	//				this.selectGoodsName = null;
	//				//商品リスト再取得
	//				this.goodsLis();
	//			}else{
	//				//店舗グループバックアップ
	//				this.schTenpoGroupBackUp = this.schTenpoGroup;
	//			}
				if(!this.schTenpoGroup.equals(this.schTenpoGroupBackUp)){
					//店舗グループバックアップ
					this.schTenpoGroupBackUp = this.schTenpoGroup;
				}


				//商品グループ
				this.schGoodsGroupBackUp = this.schGoodsGroup;

				//選択中商品ID初期化
				this.selectGoodsId = null;
				//選択中商名初期化
				this.selectGoodsName = null;
				//商品リスト再取得
				this.goodsLis();


				//時間帯別売上取得
				this.doSerch();
				//PDF表示フラグ初期化(PDF印刷)
				this.pdfPrintFlg = false;
			}

			//商品リスト選択時処理
			if( true == this.goodsListSelected ){
				//商品リストからのパラメータを受け取った場合に選択中商品項目にセット
				this.selectGoodsId = this.gdsGoodsId;
				this.selectGoodsName = this.gdsGoodsIdLabel;
				//曜日別売上取得
				this.doSerch();
				//PDF表示フラグ初期化(PDF印刷)
				this.pdfPrintFlg = false;
			}

			//消費税表示変更時処理
			if( true == this.dispZeinukiChanged ){
				this.doSerch();
				//PDF表示フラグ初期化(PDF印刷)
				this.pdfPrintFlg = false;
			}
		} else {

			//店舗グループ
			this.schTenpoGroup = this.schTenpoGroupBackUp;
			//商品グループ
			this.schGoodsGroup = this.schGoodsGroupBackUp;
			//担当なしメッセージ
			FacesMessageUtil.addInfoMessage("Eapp1213");
		}

		this.calendarSelected = false;
		this.listSelected = false;
		this.goodsListSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 再表示ボタン処理
	 */
	public Class<?> doSerch() {

		//購入履歴取得
		this.serch();
		//カレンダーセット
		this.calendarSet();

		return null;
	}

	/**
	 * 商品リスト取得
	 */
	private void goodsLis(){

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//商品名カットサイズセット
		this.cutGdsGoodsNameSize = this.hmCommonLogic.getIntegerParam(null,null, "hmma02111.KbnName.cutsize");

		//商品リスト取得
		this.goodsItems =
			this.hmma02111Logic.getGoodsLis(
					this.getHansokuUserDto().getCompanyCd(),
					officeCd,
					this.schGoodsGroup,
					this.cutGdsGoodsNameSize);

		if( GrStr.isBlank( this.schGoodsGroup ) || HmConst.GOSGROUP_OLD_VALUE.equals( this.schGoodsGroup ) ){
			//過去の商品リスト追加
			this.goodsItems.addAll( this.hmma02111Logic.getOldGoodsLis(this.getHansokuUserDto().getCompanyCd(), officeCd, this.cutGdsGoodsNameSize) );
		}

		this.gdsGoodsIdItems = new ArrayList<FormListDto>();
		for (GoodsDto goodsDto : this.goodsItems) {
			gdsGoodsIdItems.add(new FormListDto(goodsDto.getGdsGoodsName(), goodsDto.getGdsGoodsId()));
		}
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void serch(){

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 初期商品選択
		if( 0 < this.goodsItems.size()
				&& !this.hmma02111Logic.goodsGroupCheck(
						this.hansokuUserDto.getCompanyCd(),
						officeCd,
						this.schGoodsGroup,
						this.selectGoodsId) ){
			//商品リスト先
			this.selectGoodsId = this.goodsItems.get(0).getGdsGoodsId();
		}
		//選択商品名をDBから取得
		if( !GrStr.isBlank(this.selectGoodsId) )
			try{
				this.selectGoodsName =
					this.hmma02111Logic.getGoodsDto(
							this.hansokuUserDto.getCompanyCd(),
							this.selectGoodsId).getGdsGoodsName();
			}catch(Exception e){
				FacesMessageUtil.addErrorMessage("Eapp1211");
			}


		this.timelyItems =
			this.hmma02111Logic.getAnalyzeTermTimelyByGoods(
					this.hansokuUserDto.getCompanyCd(),
					officeCd,
					this.kijyunDateStart,
					this.kijyunDateEnd,
					this.selectGoodsId,
					null,
					this.dispZeinuki);

		//売上データある場合グラフ表示
		if( new Long(0).compareTo(this.hmma02111Logic.getTotalSadAmount()) != 0 ){
			this.totalSadAmount = this.hmma02111Logic.getTotalSadAmount();
			this.totalSalTotal = this.hmma02111Logic.getTotalSalTotal();
			this.totalAveSadAmount = this.hmma02111Logic.getTotalAveSadAmount();
			this.totalAveSalTotal = this.hmma02111Logic.getTotalAveSalTotal();
			this.max1 = this.hmma02111Logic.getMax1();

			//内訳詳細リンクリミット取得
			daysLimit = this.hmCommonLogic.getIntegerParam(null, null,"hmma02111.dsys.limit");

			//参照期間を取得
			long days = ( (this.kijyunDateEnd.getTime() - this.kijyunDateStart.getTime()) / 86400000 ) + 1 ;

			if ( days > daysLimit) {
				//詳細リンク制御
				this.nextDataFlg = false;
			} else {
				//詳細リンク許可
				this.nextDataFlg = true;
			}

		}else{
			this.totalSadAmount = 0L;
			this.totalSalTotal = 0L;
			this.totalAveSadAmount = 0F;
			this.totalAveSalTotal = 0F;
		}
	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		//ブラウザー戻るボタンでnullの場合再度検索
		if( null == this.max1)this.serch();

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//pdfに最大値セット
		this.hmma02111Logic.setMax1( null == this.max1 ? 0L : this.max1 );
		//pdfに合計値セット
		this.hmma02111Logic.setTotalSadAmount(this.totalSadAmount);
		this.hmma02111Logic.setTotalAveSadAmount(this.totalAveSadAmount);
		this.hmma02111Logic.setTotalSalTotal(this.totalSalTotal);
		this.hmma02111Logic.setTotalAveSalTotal(this.totalAveSalTotal);
		//pdfデータ生成
		int table_width[] = null;
			table_width = new int[]{30,30,40};
		//タイトル用期間
		String kikan = GrDate.dateToStr(this.kijyunDateStart, "yyyy/MM/dd") + "～" + GrDate.dateToStr(this.kijyunDateEnd, "yyyy/MM/dd");
		this.hmma02111Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName,
				tmpFolder,
				this.selectGoodsName + "会計時間帯一覧"  + kikan + "（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）",
				timelyItems,
				8,
				3,
				table_width,
				true);
		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}
//	/**
//	 * グラフ画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.EXCLUDE)
//	public Class doHmma02112() {
//
//		return Hmma02112Page.class;
//	}

//	/**
//	 * メニュー画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma02100() {
//
//		//メニュー画面に遷移
//		return Hmma02100Page.class;
//	}

	/**
	 * 会計売上画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02103() {

		return Hmma02103Page.class;
	}

//	/**
//	 * 担当別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER)
//	public Class<?> doHmma02123() {
//
//		return Hmma02123Page.class;
//	}
	/**
	 * 客層別売上画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02133() {

		return Hmma02133Page.class;
	}

	/**
	 * 日別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02113() {

		return Hmma02113Page.class;
	}

	/**
	 * 月別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02115() {

		return Hmma02115Page.class;
	}

	/**
	 * 年別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02117() {

		return Hmma02117Page.class;
	}

	/**
	 * 時間別（自画面初期表示）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02111() {

		return Hmma02111Page.class;
	}

	/**
	 * 曜日別画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.EXCLUDE)
	public Class<?> doHmma02119() {

		this.timely = null;

		return Hmma02119Page.class;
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
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021A0() {
		return Hmma021A0Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 会計別集計onclickのダイナミックプロパティ
	 * @return
	 */
	public String getDoHmma02153Onclick(){
		AnalyzeDataDto timeDto = this.timelyItems.get(this.timelyIndex);
		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return "callHmma02153(" + timeDto.getTimely() + "," + timeDto.getSumSadAmount() + "," + timeDto.getSumSalTotal() + ")";

	}

//	/**
//	 * 商品リスト商品名ツールチップのダイナミックプロパティ
//	 * @return
//	 */
//	public String getGoodsNameTpTitle() {
//		return this.goodsItems.get(this.goodsIndex).getGdsGoodsName();
//	}

//	/**
//	 * リンク有り（商品リスト）
//	 * @return 選択外の商品
//	 */
//	public String getGoodsLinkStyle(){
//
//		if( !this.goodsItems.get(this.goodsIndex).getGdsGoodsId().equals(this.selectGoodsId) ){
//			//表示
//			return "";
//		}else{
//			//非表示
//			return "display:none;";
//		}
//
//	}

//	/**
//	 * リンク無し（商品リスト）
//	 * @return 選択中の商品
//	 */
//	public String getGoodsLinkoutStyle(){
//
//		if( this.goodsItems.get(this.goodsIndex).getGdsGoodsId().equals(this.selectGoodsId) ){
//			//表示
//			return "";
//		}else{
//			//非表示
//			return "display:none;";
//		}
//
//	}

	/**
	 * リンク有（グラフ）
	 * @return 売上データ存在する場合グラフへのリンク表示
	 */
	public String getGraphLinkStyle(){

		if( this.hmma02111Logic.getTotalSadAmount() != null && new Long(0).compareTo(this.hmma02111Logic.getTotalSadAmount()) != 0 ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * 詳細画面遷移
	 * @return 売上がある場合表示
	 */
	public String getDoHmma02153Style(){

		if( this.timelyItems.get(this.timelyIndex).getSumSadAmount().longValue() != 0 ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getTimelyrowStyleClass() {
		//販売数最大値の場合
		if( null != this.max1 && this.timelyItems.get(this.timelyIndex).getSumSadAmount().equals(this.max1) )return HmConst.CLASS_TR_MAX + HmConst.CLASS_CELL_RIGHT ;
		return (timelyIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT + HmConst.CLASS_CELL_RIGHT
				: HmConst.CLASS_CELL_RIGHT;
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
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		this.kijyunDateStart = GrDate.addDate(this.kijyunDateStart, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.kijyunDateStart = GrDate.addDate(this.kijyunDateStart, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

//		if(GrDate.dateToStr(this.kijyunDateStart, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMMDD)) <= 0){
//			return true;
//		}else{
//			return false;
//		}

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		if(GrDate.dateToStr(this.kijyunDateStart, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.kijyunDateEnd, HmConst.FORMAT_YYYYMMDD)) >= 0){
			return false;
		}else{
			return true;
		}

	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate2() throws Exception {

		this.kijyunDateEnd = GrDate.addDate(this.kijyunDateEnd, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate2() throws Exception {

		this.kijyunDateEnd = GrDate.addDate(this.kijyunDateEnd, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate2(){

		if(this.kijyunDateStart == null || GrDate.dateToStr(this.kijyunDateEnd, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.kijyunDateStart, HmConst.FORMAT_YYYYMMDD)) <= 0){
			return false;
		}else{
			return true;
		}

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate2(){

		if(GrDate.dateToStr(this.kijyunDateEnd, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD)) >= 0){
			return false;
		}else{
			return true;
		}

	}

}
