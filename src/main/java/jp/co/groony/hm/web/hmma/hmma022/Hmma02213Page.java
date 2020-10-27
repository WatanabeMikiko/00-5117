/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.CouponListDto;
import jp.co.groony.hm.dto.PCouponTicketDto;

/**
 * クーポン別利用率
 * @author shirokawa
 *
 */
public class Hmma02213Page extends Hmma022Page {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 分析開始年月日
	 */
	@SubapplicationScope
	@Required(target="doCreate")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 */
	@SubapplicationScope
	@Required(target="doCreate")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 発行クーポン一覧DTOリスト
	 */
	@SubapplicationScope
	public List<CouponListDto> clItems;

	/**
	 * 発行クーポン一覧DTO
	 */
	@PageScope
	public CouponListDto clDto;

	/**
	 * 発行時自動設定or手動設定
	 */
	@PageScope
	public String pctCouponKbn;

	/**
	 * 発行時タイトル
	 */
	@PageScope
	public String pctTitle;

	/**
	 * 発行時適応期限有無
	 */
	@PageScope
	public boolean pctLimitFlg;

	/**
	 * 発行時適応期限
	 */
	@PageScope
	public Timestamp pctLimitDate;

	/**
	 * 発行時割引種別
	 */
	@PageScope
	public String pctWariSyu;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 発行時割引区分
	 */
	@PageScope
	public String pctDiscountKbn;

	/**
	 * 発行時割引円
	 */
	@PageScope
	public Integer pctDiscountPrice;

	/**
	 * 発行時割引％引き
	 */
	@PageScope
	public Integer pctDiscountPercent;

	/**
	 * 発行時レシートに印字する備考
	 */
	@PageScope
	public String pctNote;

	/**
	 * 店舗グループNO
	 */
	@PageScope
	public Integer tenpoGroupNo;

	/**
	 * 発行時タイトル（表示用）
	 */
	@PageScope
	public String pctTitleDisp;

	/**
	 * 発行時割引種別・商品名 or 会計（表示用）
	 */
	@PageScope
	public String pctWariSyuGoodsDisp;

	/**
	 * 発行時割引区分・～円引 or ～％引（表示用）
	 */
	@PageScope
	public String pctDiscountDisp;

	/**
	 * 発行クーポン一覧データフラグ（リンク判断に使用）
	 * true:データ有り false:データ無し
	 */
	@PageScope
	public boolean clDataFlg;


	/**
	 * 横方向テーブル情報DTOリスト
	 */
	@PageScope
	public List<WidthTableDto> wtItems;

	/**
	 * 横方向テーブル情報DTO
	 */
	@PageScope
	public WidthTableDto wtDto;

	/**
	 * タイトル
	 */
	@PageScope
	public String wtTitle;

	/**
	 * 横方向テーブル情報DTOIndex
	 */
	@PageScope
	public int wtDataIndex;

	/**
	 * 内容リスト
	 */
	@PageScope
	public List<String> wtDataItems;

	/**
	 * 内容
	 */
	@PageScope
	public String wtData;

	/**
	 * 横方向テーブルデータフラグ（リンク判断に使用）
	 * true:データ有り false:データ無し
	 */
	@PageScope
	public boolean wtDataFlg;

	/**
	 * 発行クーポン一覧リストインデックス
	 */
	@PageScope
	public int clIndex;

	/**
	 * 横方向テーブルインデックス
	 */
	@PageScope
	public int wtIndex;

	/**
	 * 発行なし、利用ありの時のフラグ
	 */
	@PageScope
	public boolean infinityFlg;

	/**
	 * データフラグ（リンク判断に使用）
	 * true:データ有り false:データ無し
	 */
	@PageScope
	public boolean dataFlg;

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

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/



/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02213Logic hmma02213Logic;

	/**
	 * クーポン分析共通ロジック
	 */
	public CouponAnalyzeLogic couponAnalyzeLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02213";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		this.checkAuthority();

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		//グラフへのパラメータ
		this.graphParaSet();
		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//選択された表示用の店舗グループセット
		this.initTenpoGroup(true);

		//画面データ設定
		this.setData();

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

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}

	/**
	 * 画面権限チェック
	 *
	 */
	private void checkAuthority() throws Exception {

		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue( "E0000002" ) );
		}
	}

	/**
	 * 画面にデータを設定
	 */
	private void setData() {

		//クーポン一覧取得
		this.clItems = this.couponAnalyzeLogic.selectCouponList(this.getHansokuUserDto().getCompanyCd(),this.analyzeSta,this.analyzeEnd,Integer.valueOf(this.schTenpoGroup));

		//クーポン・消費者種別別　クーポン発行数・使用数取得
		List<CouponListValueDto> clvList = this.hmma02213Logic.selectConsumerKbnCount(this.getHansokuUserDto().getCompanyCd(),this.analyzeSta,this.analyzeEnd,Integer.valueOf(this.schTenpoGroup));

		//データフラグ設定
		if(clvList.size() != 0){
			this.dataFlg = true;
		}else{
			this.dataFlg = false;
		}

		//発行クーポン一覧データフラグ設定
		this.clItems = this.hmma02213Logic.setClDataFlg(this.clItems, clvList);

		//消費者種別取得
		/* Change start n.shinki 年代マスタの設定 */
//		List<HanyouMastDto> hmList = this.couponAnalyzeLogic.selectConsumerKbn();
		List<ConsumerKbnDto> hmList = this.couponAnalyzeLogic.selectConsumerKbn(this.getHansokuUserDto().getCompanyCd());
		/* Change end n.shinki 年代マスタの設定 */

		//横方向テーブル作成
		this.wtItems = this.hmma02213Logic.selectCouponUseWtDto(this.clItems, hmList, clvList);

		this.infinityFlg = this.hmma02213Logic.isInfinityFlg();

		return;

	}

	/**
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd")
	public Class doCreate() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//グラフへのパラメータ
		this.graphParaSet();

		//画面データ設定
		this.setData();

		return null;

	}

	/**
	 * 店舗選択時
	 * @return
	 */
	public Class doSelectTenpoGroup() {

		Timestamp backUpAnalyzeSta = this.analyzeSta;
		Timestamp backUpAnalyzeEnd = this.analyzeEnd;

		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		//画面データ設定
		this.setData();

		this.analyzeSta = backUpAnalyzeSta;
		this.analyzeEnd = backUpAnalyzeEnd;

		return null;

	}

	/**
	 * グラフへのパラメータ設定
	 *
	 */
	private void graphParaSet(){

		this.analyzeStaPara = this.analyzeSta;

		this.analyzeEndPara = this.analyzeEnd;

	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd")
	public Class doHmma02212() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02212Page.class;
	}

	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd,schTenpoGroup")
	public Class doHmma02213() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02213Page.class;
	}
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd,schTenpoGroup")
	public Class doHmma02214() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02214Page.class;
	}
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd,schTenpoGroup")
	public Class doHmma02215() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02215Page.class;
	}
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeSta,analyzeEnd,schTenpoGroup")
	public Class doHmma02216() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02216Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * クーポンリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getcouponLinkOnclick(){
		return "openCoupon('" + this.clIndex + "')";
	}

	/**
	 * 消費者種別別グラフリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getgoHmma02213GraphConsumerOnclick(){
		return "callHmma02213GraphConsumer('" + this.wtItems.get(this.wtIndex).getWtTitleKbn() + "')";
	}

	/**
	 * クーポン別グラフリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getgoHmma02213GraphCouponOnclick(){

		PCouponTicketDto pctDto = this.couponAnalyzeLogic.selectPCouponTicket(this.getHansokuUserDto().getCompanyCd(),this.clItems.get(this.clIndex));

		String couponNo = pctDto.getCompanyCd() + "-" + pctDto.getOfficeCd().toString() + "-" + pctDto.getTermId() + "-" + pctDto.getPctPrintCouponNo();

		return "callHmma02213GraphCoupon('" + couponNo + "','" + this.clItems.get(this.clIndex).getPctTitleDisp() + "')";
	}
	/**
	 * クーポン別グラフリンクonclickのダイナミックプロパティ（合計）
	 * @return
	 */
	public String getgoHmma02213GraphCouponSumOnclick(){

		String couponNo = this.getHansokuUserDto().getCompanyCd() + "-SUM-SUM-SUM";

		return "callHmma02213GraphCoupon('" + couponNo + "','合計')";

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
	 * 行の色変えダイナミックプロパティ
	 * @author shimajiri;2010/07/23
	 * @return
	 */
	public String getwtrowStyleClass(){
		if(this.wtItems.size() - 1 == this.wtIndex) return HmConst.CLASS_CELL_RIGHT + HmConst.CLASS_CELL_TOTAL;
		return this.wtIndex % 2 == 0 ? HmConst.CLASS_CELL_RIGHT:HmConst.CLASS_CELL_RIGHT + HmConst.CLASS_TABLE_ALT;
	}

	public String getgoHmma02213GraphConsumerStyle(){
		if(this.wtItems.size() - 1 == this.wtIndex){
			return "color: #fff; text-decoration: underline;";
		}else{
			return "color: #085ad5; text-decoration: underline;";
		}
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

	/**
	 * 選択中の店舗グループが全店か？
	 * @return
	 */
	public boolean isSelectAllTenpoGroup(){
		return HmConst.TENPO_GROUP_KBN_ALL.equals(this.selectTenpoGroupKbn);
	}

	/**
	 * 選択中の店舗グループが単独店舗か？
	 * @return
	 */
	public boolean isSelectOneTenpoGroup(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn);
	}

	/**
	 * 右側に線を入れる
	 * @return
	 */
	public String getwtDataColStyleClass(){
		if(this.wtDataIndex % 3 == 2){
			return HmConst.CLASS_RIGHT_BORDER;
		}
		return "";
	}
}
