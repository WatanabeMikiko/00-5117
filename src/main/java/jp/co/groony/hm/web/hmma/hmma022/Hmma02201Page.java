/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * FLコストの算出
 * @author shimajiri
 *
 */
public class Hmma02201Page extends Hmma022Page{
	
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02201Logic hmma02201Logic;
	
	
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma022_hmma02201";

//	/**
//	 * 店舗リスト
//	 */
//	@PageScope
//	public List<FormListDto> selOffiseItems;

	/**
	 * 業種リスト
	 */
	@PageScope
	public List<FormListDto> itemNameItems;

	/**
	 * 業種
	 */
	@PageScope
	@Required
	public String itemName;
	
//	/**
//	 * 店舗
//	 */
//	@PageScope
//	@Required
//	public String selOffise;
	
	/**
	 * 選択業種
	 */
	public String selectCategory;
	
//	/**
//	 * 選択店舗
//	 */
//	public String selectOffise;
	
	/**
	 * 分析開始日
	 */
	@TimestampConverter(pattern = "yyyy/MM/dd",target="doCalculate")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析終了日
	 */
	@TimestampConverter(pattern = "yyyy/MM/dd",target="doCalculate")
	@SubapplicationScope
	public Timestamp analyzeEnd;

	/**
	 * 原材料費
	 */
	@PageScope
	public BigDecimal materialsCost;

	/**
	 * 人件費
	 */
	@PageScope
	public BigDecimal personnelExpenses;
	
	/**
	 * 売上高合計
	 */
	@PageScope
	@NumberConverter(pattern="#,###円")
	public BigDecimal sumSales;
	
	/**
	 * 売上高対原価率
	 */
	@PageScope
	public BigDecimal sumSalesMaterialsCost;
	
	/**
	 * 売上高対人件費率
	 */
	@PageScope
	public BigDecimal sumSalesPersonnelExpenses;
	
	/**
	 * FLコスト
	 */
	@PageScope
	public BigDecimal flCost;
	
	/**
	 * FLコストグラフマップ
	 */
	public String flCostGraphChartMap;
	/**
	 * FLコストグラフパス
	 */
	public String flCostGraphImg;
	/**
	 * FLコストグラフ表示フラグ
	 */
	public boolean flCostGraphDispFlg;
	
	/**
	 * 選択業種FLコストグラフマップ
	 */
	public String baseFlCostGraphChartMap;
	/**
	 * 選択業種FLコストグラフパス
	 */
	public String baseFlCostGraphImg;
	/**
	 * 選択業種FLコストグラフ表示フラグ
	 */
	public boolean baseFlCostGraphDispFlg;
	
	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	public Timestamp analyzeStaPara;
	
	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	public Timestamp analyzeEndPara;
	
	/*----------------------*/
	/*-アドバイス文章表示用-*/
	/*----------------------*/
	/**
	 * FLコスト52％未満のアドバイス
	 */
	@PageScope
	public boolean flCostOKAuthFlg;
	
	/**
	 * FLコスト52％以上で66％未満のアドバイス
	 */
	@PageScope
	public boolean flCostAuthFlg;
	
	/**
	 * FLコスト66％以上のアドバイス
	 */
	@PageScope
	public boolean flCostOUTAuthFlg;
	
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception{
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
//		this.validation();
		
		// 画面初期値設定
		this.flCostAuthFlg=false;
		this.flCostOUTAuthFlg=false;
		this.flCostOKAuthFlg=false;
		
		//店舗グループセット
		this.tenpoGroup(false);
//		this.selOffiseItems = this.hmma02201Logic.getSelOffiseFormList(this.getHansokuUserDto().getCompanyCd());
//		if(this.selOffiseItems.get(0).getValue() != null){
//			this.selectOffise = this.selOffiseItems.get(0).getValue();
//		}
		
		this.sumSales = this.hmma02201Logic.selectSales(this);
		this.itemNameItems = this.hmma02201Logic.getSelCategoryFormList();
		
//		if(this.itemNameItems.get(0).getValue() != null){
//			this.selectCategory = this.itemNameItems.get(0).getValue();
//		}
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		this.selectCategory = this.itemName = this.hmma02201Logic.selectOffice(officeCd).getOfBusType();
		
		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
		
		//
		
		//FLコストグラフ表示フラグの設定
		if(this.flCostGraphImg != null){
			this.flCostGraphDispFlg = true;
		}else{
			this.flCostGraphDispFlg = false;
		}
		
		//選択業種FLコストグラフ表示フラグの設定
		if(this.baseFlCostGraphImg != null){
			this.baseFlCostGraphDispFlg = true;
		}else{
			this.baseFlCostGraphDispFlg = false;
		}
		
		return null;
	}
//	/**
//	 * 初期化
//	 */
//	public void validation() throws Exception{
//		//エラーチェック
//		this.hmma02201Logic.validata(this.analyzeSta, this.analyzeEnd);
//		final String endStr = GrDate.timestampToStr( this.analyzeEnd, "yyyyMMdd" );
//		final long endLong = Long.valueOf( endStr );
//		// 分析を行う限界の期間(月単位)を取得
//		final Integer limitMonth = 
//			this.hmCommonLogic.getIntegerParam( null, null, "analyze.limit.month" );
//		if( null == limitMonth || 0 == limitMonth) {
//			// 限界期間が設定されていない場合はエラーなし
//			return;
//		}
//		// 開始日付から分析期間の限界の日時を取得
//		final Calendar staCal = Calendar.getInstance(); 
//		staCal.setTime( this.analyzeSta );
//		staCal.add( Calendar.MONTH, limitMonth );
//		final java.util.Date limitDate = staCal.getTime();
//		final String limitDateStr = GrDate.dateToStr( limitDate, "yyyyMMdd" );
//		final long limitDateLong = Long.valueOf( limitDateStr );
//		// 分析最大期間を超過している場合は入力エラー
//		if( limitDateLong <= endLong ) {
//			final List<Integer> li = new ArrayList<Integer>();
//			li.add( limitMonth );
//			throw new SRuntimeException( "Iapp1222", li.toArray() );
//		}
//
//		
//	}
	/**
	 * 算出する
	 */
	public Class doCalculate() throws Exception{
		
		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		
		this.sumSales = hmma02201Logic.selectSales(this);
//		this.validation();
		this.hmma02201Logic.calculate(this);
		this.flCostGraphImg = this.hmma02201Logic.createSimpleChart(this, "FLコスト(原材料費+人件費)","原材料費","人件費");
		
		this.baseFlCostGraphImg = this.hmma02201Logic.createSimpleBaseChart(this);
		
		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;
		
		return null;
	}
	/*----------------------------------------------*/
	/* ページ遷移								　　*/
	/*----------------------------------------------*/
	public Class doHmma02200()  throws Exception{
		
		//分析せず戻る場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;
		
		return Hmma02200Page.class;
	}
	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/
	/**
	 * グラフのURLを隠すダイナミックプロパティ
	 * @return
	 */
	public String getFlCostGraphImgSrc() {
		
		return "hmma02299.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + this.flCostGraphImg;
	}
	/**
	 * Usemap設定
	 * @return
	 * @throws IOException 
	 */
	public String getFlCostGraphImgUsemap() {
		
		return "#" + this.hmma02201Logic.getChartMapName();
	}
	/**
	 * グラフのURLを隠すダイナミックプロパティ
	 * @return
	 */
	public String getBaseFlCostGraphImgSrc() {
		
		return "hmma02299.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + this.baseFlCostGraphImg;
	}
	/**
	 * Usemap設定
	 * @return
	 * @throws IOException 
	 */
	public String getBaseFlCostGraphImgUsemap() {
		
		return "#" + this.hmma02201Logic.getBaseChartMapName();
	}
	
	/**
	 * 店舗グループリスト
	 * @return 単独店舗権限以外表示
	 */
	public String getTenpoGroupStyle(){
		
		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
		
	}
	
	/**
	 * 業種設定
	 * @return 業種コード
	 */
	public String ajaxSetBusType(){
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		return this.hmma02201Logic.selectOffice(officeCd).getOfBusType();
	}

}
