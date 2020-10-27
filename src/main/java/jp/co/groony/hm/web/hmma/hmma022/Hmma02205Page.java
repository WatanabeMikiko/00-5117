/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 原材料分析
 * @author shimajiri
 *
 */
public class Hmma02205Page extends Hmma022Page{
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma022_hmma02205";

	/**
	 * 画面ロジック
	 */
	public Hmma02205Logic hmma02205Logic;
	
	/**
	 * 適正値圏内メッセージID
	 */
	private static final String MSG_CHECK_OK = "1";
	
	/**
	 * 適正値圏外メッセージID
	 */
	private static final String MSG_CHECK_NG = "2";
	
	/**
	 * 初期在庫量未入力時のメッセージID
	 */
	private static final String MSG_GOODS_STOCK_FAST_INS_NULL = "3";
	
	/**
	 * 最終時点の在庫量未入力時のメッセージID
	 */
	private static final String MSG_GOODS_STOCK_INS_NULL = "4";
	
	/**
	 * 仕入量未入力時のメッセージID
	 */
	private static final String MSG_MONTH_RECEIVED_NULL = "5";
	
	/**
	 * 複数項目未入力時のメッセージID
	 */
	private static final String MSG_NULL_CHECK_NG = "6";
	
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 分析開始日(戻るボタン用パラメータ)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeStaPara;

	/**
	 * 分析終了日(戻るボタン用パラメータ)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEndPara;

	/**
	 * 分析開始日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析終了日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEnd;
	
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 原材料使用量グラフパス
	 */
	@PageScope
	public String materialGraphImg;

	/**
	 * 原材料使用量チャートマップ
	 */
	@PageScope
	public String materialGraphChartMap;

	/**
	 * 原材料（SELECTの中身）
	 */
	@PageScope
	public List<FormListDto> materialItems;
	/**
	 * 原材料コード
	 */
	@PageScope
	public Integer materialCd;
	
	/**
	 * 
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 原材料（OPTIONの中身）
	 */
	@Required
	@PageScope
	public String material;
	
	/**
	 * 現在表示中の原材料
	 */
	@PageScope
	public Integer dispMaterialCd;
	
	/**
	 * 現在表示中の店舗グループコード
	 */
	@PageScope
	public Integer dispTenpoGroup;
	
	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String tenpoGroupName;
	
	/**
	 * 原材料名
	 */
	@PageScope
	public String materialName;
	
	/**
	 * 表示用最終時点の在庫量
	 */
	@PageScope
	public Integer goodsStockInsDisp;
	
	/**
	 * 計算上の在庫量
	 */
	@PageScope
	public Integer culculateStock;
	
	/**
	 * 在庫量差分
	 */
	@PageScope
	public Integer stockDifference;
	
	/*----------------------------------------------*/
	/* 原材料分析入力項目							*/
	/*----------------------------------------------*/
	/**
	 * 
	 */
	@PageScope
	public int goodsMaterialIndex;

	/**
	 * 原材料リスト
	 */
	@PageScope
	public List<MaterialAnalyzeDto> goodsMaterialItems;

	/**
	 * 商品名（選ばれた原材料を使用した商品）
	 */
	@PageScope
	public String goodsName;

	/**
	 * 商品Id（選ばれた原材料を使用した商品）
	 */
	@PageScope
	public String goodsId;
	
	/**
	 * 原材料使用量（選ばれた原材料を使用した商品に入っている）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public BigDecimal materialAmount;

	/**
	 * 原材料使用量リスト
	 */
	@PageScope
	public List<MaterialAnalyzeDataDto> monthMaterialAmountItems;

	/**
	 * 
	 */
	@PageScope
	public int monthMaterialAmountIndex;
	/**
	 * 月ごとの原材料合計使用量
	 */
	@NumberConverter(pattern="#,###")
	public BigDecimal sumMaterialAmount;
	/**
	 * 原材料を使用した月
	 */
	public String month;
	
	/**
	 * 算出初期在庫
	 */
	@PageScope
	public Integer fastStock;
	/**
	 * 算出現在在庫
	 */
	@PageScope
	public Integer nowStock;
	
	/*----------------------------------------------*/
	/* 入荷入力										*/
	/*----------------------------------------------*/

	/**
	 * 入荷量リスト
	 */
	@PageScope
	public List<MonthReceivedDto> monthReceivedItems;
	/**
	 * 
	 */
	@PageScope
	public Integer monthReceivedIndex;
	/**
	 * 入荷月
	 */
	@PageScope
	public String monthly;
	/**
	 * 入荷量
	 */
	@PageScope
	public Integer monthReceived;

	/**
	 * 在庫量
	 */
	@PageScope
	public Integer goodsStockIns;

	/**
	 * 初期在庫量
	 */
	@PageScope
	public Integer goodsStockFastIns;
	/**
	 * 総入荷量
	 */
	@PageScope
	public Integer sumMonthReceived;
	/**
	 * 総入荷量
	 */
	@PageScope
	public Integer received;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
	/**
	 * 表示メッセージ
	 */
	@PageScope
	public String messageId;
	
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * ページ初期呼び出し表示
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		this.format();
		
		//店舗グループセット
		this.tenpoGroup(false);
		
		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		
		this.materialCd = Integer.parseInt(this.materialItems.get(0).getValue());
		//データ取得
		this.monthMaterialAmountItems = 
			this.hmma02205Logic.materialAnalyzeDao.selectSumMaterial(
					this.getHansokuUserDto().getCompanyCd(), 
					this.materialCd,
					GrDate.timestampToStr(this.analyzeSta, HmConst.FORMAT_YYYYMMDD),
					GrDate.timestampToStr(this.analyzeEnd, HmConst.FORMAT_YYYYMMDD),
					this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		this.goodsMaterialItems = 
			this.hmma02205Logic.materialAnalyzeDao.selectGoods(
					this.getHansokuUserDto().getCompanyCd(), 
					this.materialCd,
					this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		this.materialGraphImg = this.hmma02205Logic.culculate(this);
		
		this.monthReceivedItems = this.hmma02205Logic.getMonthReceivedList(this);
		
		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;
		
		//現在表示している原材料コードと店舗グループコードを設定
		this.dispMaterialCd = this.materialCd;
		this.dispTenpoGroup = Integer.valueOf(this.schTenpoGroup);
		
		//原材料名設定
		this.materialName = 
			this.hmma02205Logic.materialDao.selectById(
					this.getHansokuUserDto().getCompanyCd(), dispMaterialCd).getMatMaterialName();
		//店舗グループ名設定
		this.tenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(this.dispTenpoGroup).getTenpoGroupName();
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}

	/**
	 * 初期化
	 */
	public void format() throws Exception{
		this.materialItems = this.hmma02205Logic.getMaterialFormList(this.getHansokuUserDto().getCompanyCd());
		
	}

	/**
	 * 表示ボタン押したとき
	 * @return
	 */
	public Class doAnalyze() throws Exception {
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		this.format();
		this.materialGraphImg = this.hmma02205Logic.culculate(this);
		//データ取得
		this.goodsMaterialItems = 
			this.hmma02205Logic.materialAnalyzeDao.selectGoods(
					this.getHansokuUserDto().getCompanyCd(), 
					this.materialCd,
					this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		this.materialGraphImg = this.hmma02205Logic.culculate(this);
		this.monthMaterialAmountItems = 
			this.hmma02205Logic.materialAnalyzeDao.selectSumMaterial(
					this.getHansokuUserDto().getCompanyCd(), 
					this.materialCd,
					GrDate.timestampToStr(this.analyzeSta, HmConst.FORMAT_YYYYMMDD),
					GrDate.timestampToStr(this.analyzeEnd, HmConst.FORMAT_YYYYMMDD),
					this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		this.monthReceivedItems = this.hmma02205Logic.getMonthReceivedList(this);
		this.goodsStockFastIns =this.goodsStockIns = null;
		
		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;
		
		//現在表示している原材料コードと店舗グループコードを設定
		this.dispMaterialCd = this.materialCd;
		this.dispTenpoGroup = Integer.valueOf(this.schTenpoGroup);
		
		//原材料名設定
		this.materialName = 
			this.hmma02205Logic.materialDao.selectById(
					this.getHansokuUserDto().getCompanyCd(), 
					dispMaterialCd).getMatMaterialName();
		//店舗グループ名設定
		this.tenpoGroupName = 
			this.tenpoGroupLogic.getTenpoGroupDto(this.dispTenpoGroup).getTenpoGroupName();
		
		return null;
	}
	/**
	 * 更新ボタン押したとき
	 * @return
	 */
	public Class doMaterialUpDate() throws Exception{
		
		//原材料と店舗が変更されている可能性があるためグラフ表示時の値を使用
		this.materialCd = this.dispMaterialCd;
		this.material = this.materialCd.toString();
		this.schTenpoGroup = this.dispTenpoGroup.toString();
		//原材料名設定
		this.materialName = this.hmma02205Logic.materialDao.selectById(this.getHansokuUserDto().getCompanyCd(), dispMaterialCd).getMatMaterialName();
		//店舗グループ名設定
		this.tenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(this.dispTenpoGroup).getTenpoGroupName();
		
		this.validate(this);
		this.hmma02205Logic.upDate(this);
		
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		this.format();
		//データ取得
		this.goodsMaterialItems = this.hmma02205Logic.materialAnalyzeDao.selectGoods(this.getHansokuUserDto().getCompanyCd(), this.materialCd,this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		this.materialGraphImg = this.hmma02205Logic.culculate(this);
		this.monthMaterialAmountItems = 
			this.hmma02205Logic.materialAnalyzeDao.selectSumMaterial(
					this.getHansokuUserDto().getCompanyCd(),
					this.materialCd,
					GrDate.timestampToStr(this.analyzeSta, HmConst.FORMAT_YYYYMMDD),
					GrDate.timestampToStr(this.analyzeEnd, HmConst.FORMAT_YYYYMMDD),
					this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		this.monthReceivedItems = this.hmma02205Logic.getMonthReceivedList(this);
		this.goodsStockFastIns =this.goodsStockIns = null;
		
		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;
		
		//現在表示している原材料コードと店舗グループコードを設定
		this.dispMaterialCd = this.materialCd;
		this.dispTenpoGroup = Integer.valueOf(this.schTenpoGroup);
		
		return null;
	}
	
	/**
	 * 計算するボタン押したとき
	 */
	public Class doCulculate(){
		
		//初期在庫入力フラグ設定
		boolean goodsStockFastInsSetFlg = (this.goodsStockFastIns != null);
		
		//最終時点在庫入力フラグ設定
		boolean goodsStockInsSetFlg = (this.goodsStockIns != null);
		
		//仕入量入力フラグ設定
		boolean monthReceivedSetFlg = true;
		for(MonthReceivedDto mrDto:this.monthReceivedItems){
			if(mrDto.getMonthReceived() == null){
				monthReceivedSetFlg = false;
				break;
			}
		}
		
		//仕入量合計設定
		this.sumMonthReceived = this.hmma02205Logic.getMonthReceived(this);
		
		//使用原材料合計設定
		Integer sum = this.hmma02205Logic.getMarketingMaterial(this);
		
		//入力状況により処理を分ける
		if(goodsStockFastInsSetFlg && goodsStockInsSetFlg && monthReceivedSetFlg){
			//全て入力
			//計算上の在庫量計算　(仕入量合計+初期在庫量)-使用原材料合計
			this.culculateStock = (this.sumMonthReceived + this.goodsStockFastIns) - sum;
			//表示用最終時点の在庫量設定
			this.goodsStockInsDisp = this.goodsStockIns;
			//在庫量差分設定 計算上の在庫量 - 最終時点の在庫量
			this.stockDifference = this.goodsStockIns - this.culculateStock;
			//計算在庫量／最終在庫量の割合設定
			double per = 0d;
			if(this.goodsStockIns != 0){
				per = (this.culculateStock.doubleValue() / this.goodsStockIns.doubleValue()) * 100d;
			}else{
				per = (this.culculateStock == 0) ? 100d : 0d;
			}
			//適正範囲上限設定
			double max = 100d + 15d;
			//適正範囲下限設定
			double min = 100d - 15d;
			//適正範囲判定
			if(min <= per && per <= max){
				//適正範囲圏内
				this.messageId = MSG_CHECK_OK;
			}else{
				//適正範囲圏外
				this.messageId = MSG_CHECK_NG;
			}
		}else if(!goodsStockFastInsSetFlg && goodsStockInsSetFlg && monthReceivedSetFlg){
			//初期在庫のみ未入力
			this.messageId = MSG_GOODS_STOCK_FAST_INS_NULL;
			//初期在庫計算　使用原材料合計-(仕入量合計-最終在庫量)
			this.culculateStock = sum - (this.sumMonthReceived - this.goodsStockIns);
		}else if(goodsStockFastInsSetFlg && !goodsStockInsSetFlg && monthReceivedSetFlg){
			//最終時点在庫のみ未入力
			this.messageId = MSG_GOODS_STOCK_INS_NULL;
			//最終時点在庫計算　(仕入量合計+初期在庫量)-使用原材料合計
			this.culculateStock = (this.sumMonthReceived + this.goodsStockFastIns) - sum;
		}else if(goodsStockFastInsSetFlg && goodsStockInsSetFlg && !monthReceivedSetFlg){
			//仕入量のみ未入力
			this.messageId = MSG_MONTH_RECEIVED_NULL;
			//未入力仕入量計算　(仕入量合計+初期在庫量-最終在庫量)-使用原材料合計
			this.culculateStock = sum - (this.sumMonthReceived + this.goodsStockFastIns - this.goodsStockIns);
		}else{
			//複数未入力
			this.messageId = MSG_NULL_CHECK_NG;
		}
		
		return null;
	}
	
	/**
	 * エラーチェック
	 * @return
	 */
	public void validate(Hmma02205Page page){
		boolean errFlg = false;
		List<Object> olist = new ArrayList<Object>();
		for(MaterialAnalyzeDto mateAnaDto:this.goodsMaterialItems){
			if(mateAnaDto.getMaterialAmount() == null && errFlg != true){
				olist.add("原材料使用量");
				
				errFlg = true;
			}
		}
		if(errFlg == true){
			throw new SRuntimeException("Eapp1223", olist.toArray());
		}
	}
	
	/*----------------------------------------------*/
	/* ページ遷移								　　*/
	/*----------------------------------------------*/	
	public Class doHmma02200() {
		
		//分析せず画面遷移する場合は分析した時のデータに戻す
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
	/*- ダイナミックプロパティ　　　　　　　　　　 -*/
	/*----------------------------------------------*/
	
	/**
	 * 原材料使用量の表示・非表示
	 * @return
	 */
	public boolean isDispFlgUnit(){
		
		boolean dispFlg=true;
		
		for(MaterialAnalyzeDto maDto :this.goodsMaterialItems){
			
			BigDecimal amount;
			
			amount = maDto.getMaterialAmount();
			
			if(amount == null){
				dispFlg = false;
			}else{
				dispFlg = true;
			}
		}
		return dispFlg;
	}
	
	/**
	 * 原材料使用量の表示・非表示
	 * @return
	 */
	public String getgoodsDispStyle(){
		if(this.goodsMaterialItems != null && this.goodsMaterialItems.size() != 0){
			return "display:inline";
		}else{
			return "display:none";
		}
	}
	/**
	 * 画像の表示・非表示
	 * @return
	 */
	public String getimgDispStyle(){
		if(this.monthMaterialAmountItems != null && this.monthMaterialAmountItems.size() != 0){
			return "display:inline";
		}else{
			return "display:none";
		}
	}
	
	/**
	 * 偶数行・奇数行の色分け
	 * @return
	 */
	public String getGoodsMaterialrowClass() {
			
		return (this.goodsMaterialIndex+1) % 2 == 0 ? HmConst.CLASS_ODD:HmConst.CLASS_EVEN;
	}
	/**
	 * 偶数行・奇数行の色分け
	 * @return
	 */
	public String getMonthMaterialAmountrowClass() {
		
		return (this.monthMaterialAmountIndex + 1) % 2 == 0? HmConst.CLASS_ODD:HmConst.CLASS_EVEN;
	}
	/**
	 * 画像のソース
	 */
	public String getMaterialGraphImgSrc(){
		
		return  "hmma02299.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + this.materialGraphImg;
	}
	
	/**
	 * Usemap設定
	 * @return
	 * @throws IOException 
	 */
	public String getMaterialGraphImgUsemap() {
		
		return "#materialGraphMap";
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
	 * 入荷月のColspan数設定
	 * @return
	 */
	public Integer getmonthlyThColspan(){
		//入荷月数+1（+1は合計のため）
		return this.monthReceivedItems.size() + 1;
	}
	
	/**
	 * 適正値圏内メッセージの表示可否
	 * @return
	 */
	public boolean getmsgCheckOk(){
		return MSG_CHECK_OK.equals(this.messageId);
	}
	
	/**
	 * 適正値圏外メッセージの表示可否
	 * @return
	 */
	public boolean getmsgCheckNg(){
		return MSG_CHECK_NG.equals(this.messageId);
	}
	
	/**
	 * 初期在庫量未入力時のメッセージの表示可否
	 * @return
	 */
	public boolean getmsgGoodsStockFastInsNull(){
		return MSG_GOODS_STOCK_FAST_INS_NULL.equals(this.messageId);
	}
	
	/**
	 * 最終時点の在庫量未入力時のメッセージの表示可否
	 * @return
	 */
	public boolean getmsgGoodsStockInsNull(){
		return MSG_GOODS_STOCK_INS_NULL.equals(this.messageId);
	}
	
	/**
	 * 仕入量未入力時のメッセージ表示可否
	 * @return
	 */
	public boolean getmsgMonthReceivedNull(){
		return MSG_MONTH_RECEIVED_NULL.equals(this.messageId);
	}
	
	/**
	 * 複数項目未入力時のメッセージの表示可否
	 * @return
	 */
	public boolean getmsgNullCheckNg(){
		return MSG_NULL_CHECK_NG.equals(this.messageId);
	}

}
