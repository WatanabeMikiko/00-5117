/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma030;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;

import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02100Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02103Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02105Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02107Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02109Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02115Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02180Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02182Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021A1Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02200Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02203Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02206Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02219Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02400Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02401Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02420Page;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.hm.web.hmma.hmma026.Hmma02609Page;
import jp.co.groony.hm.web.hmma.hmma026.Hmma02611Page;
import jp.co.groony.hm.web.hmma.hmma027.Hmma02700Page;
import jp.co.groony.hm.web.hmma.hmma028.Hmma02800Page;
import jp.co.groony.hm.web.hmma.hmma090.Hmma09000Page;
import jp.co.groony.hm.web.hmma.hmma090.Hmma09033Page;
import jp.co.groony.hm.web.hmma.hmma090.Hmma09035Page;
import jp.co.groony.hm.web.hmma.hmma090.Hmma09044Page;
import jp.co.groony.hm.web.hmma.hmma090.Hmma09049Page;

/**
 * POSポータル 転送ページ
 * @author shirokawa
 */
public class Hmma03001Page extends Hmma030Page {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	
	/**
	 * 次画面の検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@RedirectScope
	public String schTenpoGroup;
	
	/**
	 * 次画面の選択した日付
	 *   →予約確認
	 */
	@RedirectScope
	public Timestamp openDate;
	
	/**
	 * 基準日
	 *   →売上管理の各画面（日単位の画面）
	 */
	@RedirectScope
	public Date kijyunDate;
	
	/**
	 * 次画面の年(基準年)
	 *   →売上管理の各画面（月単位の画面）
	 */
	@RedirectScope
	public Integer year;
	
	/**
	 * 次画面の月(基準月)
	 *   →売上管理の各画面（月単位の画面）
	 */
	@RedirectScope
	public Integer month;
	
	/**
	 * 次画面の会計期間(基準会計期間)
	 *   →売上管理の各画面（会計期間単位の画面）
	 */
	@RedirectScope
	public Integer accountingPeriod;
	
	/**
	 * 次画面の開始日（基準日(start)）
	 *   →売上管理の各画面（曜日別・時間帯別の画面）
	 */
	@RedirectScope
	public Date kijyunDateStart;
	
	/**
	 * 次画面の終了日（基準日(end)）
	 *   →売上管理の各画面（曜日別・時間帯別の画面）
	 */
	@RedirectScope
	public Date kijyunDateEnd;
	
	/**
	 * 次画面の店舗グループ単位表示フラグ
	 *   →店舗別予算実績
	 */
	@RedirectScope
	public boolean groupFlg;
	
	/**
	 * 次画面の分析開始年月日
	 *   →営業分析の各画面
	 */
	@RedirectScope
	public Timestamp analyzeSta;

	/**
	 * 次画面の分析終了年月日
	 *   →営業分析の各画面
	 */
	@RedirectScope
	public Timestamp analyzeEnd;
	
	/**
	 * 次画面のRFMグループ
	 *   →ニュースレターの各画面
	 */
	@RedirectScope
	public Integer rfgCd;
	
	/**
	 * 次画面のニュースレターリスト（値保存用）
	 *   →ニュースレターの詳細画面
	 */
	@RedirectScope
	public List<NewsLetterDto> nlDtoList;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma030_hmma03000";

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
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//次画面NULLチェック
		if(this.nextPage == null){
			return Hmma03000Page.class;
		}
		//会計別売上（日別）
		else if(this.nextPage.equals(HMMA02105)){
			if(this.nextSchTenpoGroup != null && this.nextYear != null && this.nextMonth != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.year = this.nextYear;
				this.month = this.nextMonth;
				return Hmma02105Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//会計別売上（時間別）
		else if(this.nextPage.equals(HMMA02103)){
			if(this.nextSchTenpoGroup != null && this.nextKijyunDate != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.kijyunDate = this.nextKijyunDate;
				return Hmma02103Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//会計別売上（曜日別）
		else if(this.nextPage.equals(HMMA02109)){
			if(this.nextSchTenpoGroup != null && this.nextKijyunDateStart != null && this.nextKijyunDateEnd != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.kijyunDateStart = this.nextKijyunDateStart;
				this.kijyunDateEnd = this.nextKijyunDateEnd;
				return Hmma02109Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//会計別別予算実績（日別）
		else if(this.nextPage.equals(HMMA02180)){
			if(this.nextSchTenpoGroup != null && this.nextYear != null && this.nextMonth != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.year = this.nextYear;
				this.month = this.nextMonth;
				return Hmma02180Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//商品別売上（日別）
		else if(this.nextPage.equals(HMMA02115)){
			if(this.nextSchTenpoGroup != null && this.nextYear != null && this.nextMonth != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.year = this.nextYear;
				this.month = this.nextMonth;
				return Hmma02115Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//ニュースレター詳細
		else if(this.nextPage.equals(HMMA02611)){
			if(this.nextSchTenpoGroup != null && this.nextNlDto != null && this.nextRfgCd != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.rfgCd = this.nextRfgCd;
				this.nlDtoList = new ArrayList<NewsLetterDto>();
				this.nlDtoList.add(this.nextNlDto);
				return Hmma02611Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//ニュースレター編集
		else if(this.nextPage.equals(HMMA02609)){
			if(this.nextSchTenpoGroup != null && this.nextNlDto != null && this.nextRfgCd != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.rfgCd = this.nextRfgCd;
				this.nlDtoList = new ArrayList<NewsLetterDto>();
				this.nlDtoList.add(this.nextNlDto);
				return Hmma02609Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//予約確認
		else if(this.nextPage.equals(HMMA02800)){
			if(this.nextSchTenpoGroup != null && this.nextOpenDate != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.openDate = this.nextOpenDate;
				return Hmma02800Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//店舗別予算実績（月別）
		else if(this.nextPage.equals(HMMA021A1)){
			if(this.nextSchTenpoGroup != null && this.nextYear != null && this.nextMonth != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.year = this.nextYear;
				this.month = this.nextMonth;
				this.groupFlg = this.nextGroupFlg;
				return Hmma021A1Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//担当別予算実績（日別）
		else if(this.nextPage.equals(HMMA02182)){
			if(this.nextSchTenpoGroup != null && this.nextYear != null && this.nextMonth != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.year = this.nextYear;
				this.month = this.nextMonth;
				return Hmma02182Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//売上管理メニュー
		else if(this.nextPage.equals(HMMA02100)){
			return Hmma02100Page.class;
		}
		//会計別売上（月別）
		else if(this.nextPage.equals(HMMA02107)){
			if(this.nextSchTenpoGroup != null && this.nextAccountingPeriod != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.accountingPeriod = this.nextAccountingPeriod;
				return Hmma02107Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
//		//担当者別売上（日別）
//		else if(this.nextPage.equals(HMMA02125)){
//			if(this.nextSchTenpoGroup != null && this.nextYear != null && this.nextMonth != null){
//				this.schTenpoGroup = this.nextSchTenpoGroup;
//				this.year = this.nextYear;
//				this.month = this.nextMonth;
//				return Hmma02125Page.class;
//			}else{
//				return Hmma03000Page.class;
//			}
//		}
		//目標管理
		else if(this.nextPage.equals(HMMA02700)){
			if(this.nextSchTenpoGroup != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				return Hmma02700Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//営業分析メニュー
		else if(this.nextPage.equals(HMMA02200)){
			if(this.nextSchTenpoGroup != null && this.nextAnalyzeSta != null && this.nextAnalyzeEnd != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.analyzeSta = this.nextAnalyzeSta;
				this.analyzeEnd = this.nextAnalyzeEnd;
				return Hmma02200Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//売上動向分析
		else if(this.nextPage.equals(HMMA02219)){
			if(this.nextSchTenpoGroup != null && this.nextAnalyzeSta != null && this.nextAnalyzeEnd != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.analyzeSta = this.nextAnalyzeSta;
				this.analyzeEnd = this.nextAnalyzeEnd;
				return Hmma02219Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//RF分析
		else if(this.nextPage.equals(HMMA02500)){
			if(this.nextSchTenpoGroup != null && this.nextAnalyzeSta != null && this.nextAnalyzeEnd != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.analyzeSta = this.nextAnalyzeSta;
				this.analyzeEnd = this.nextAnalyzeEnd;
				return Hmma02500Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//再来店分析
		else if(this.nextPage.equals(HMMA02206)){
			if(this.nextSchTenpoGroup != null && this.nextAnalyzeSta != null && this.nextAnalyzeEnd != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.analyzeSta = this.nextAnalyzeSta;
				this.analyzeEnd = this.nextAnalyzeEnd;
				return Hmma02206Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//レコメンド分析
		else if(this.nextPage.equals(HMMA02203)){
			if(this.nextSchTenpoGroup != null && this.nextAnalyzeSta != null && this.nextAnalyzeEnd != null){
				this.schTenpoGroup = this.nextSchTenpoGroup;
				this.analyzeSta = this.nextAnalyzeSta;
				this.analyzeEnd = this.nextAnalyzeEnd;
				return Hmma02203Page.class;
			}else{
				return Hmma03000Page.class;
			}
		}
		//商品一覧
		else if(this.nextPage.equals(HMMA02400)){
			return Hmma02400Page.class;
		}
		//商品追加
		else if(this.nextPage.equals(HMMA02401)){
			return Hmma02401Page.class;
		}
		//商品グループ
		else if(this.nextPage.equals(HMMA02420)){
			return Hmma02420Page.class;
		}
		//マスタメンテメニュー
		else if(this.nextPage.equals(HMMA09000)){
			return Hmma09000Page.class;
		}
		//営業設定
		else if(this.nextPage.equals(HMMA09033)){
			return Hmma09033Page.class;
		}
		//天候設定
		else if(this.nextPage.equals(HMMA09035)){
			return Hmma09035Page.class;
		}
		//ポイント設定
		else if(this.nextPage.equals(HMMA09044)){
			return Hmma09044Page.class;
		}
		//会員募集設定
		else if(this.nextPage.equals(HMMA09049)){
			return Hmma09049Page.class;
		}
		
		return Hmma03000Page.class;
	}
	
//	/**
//	 * 描画前処理
//	 * @return
//	 */
//	public Class prerender(){
//		
//		//たまに取れないときがあるのでセッションオブジェクトの再設定
//		this.setSessionObjects();
//		
//		// レイアウト情報設定
//		this.setInfoForLayout();
//		
//		return null;
//	}
	
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	
//	/**
//	 * HMMA用のレイアウトHTML指定
//	 * @return
//	 */
//	public String getLayout(){
//		
//		return HmConst.HMMA_LAYOUT_HTML;
//	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
}
