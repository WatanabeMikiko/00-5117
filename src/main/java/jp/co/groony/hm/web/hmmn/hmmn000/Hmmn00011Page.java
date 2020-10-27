/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn000;


import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmmn.HmmnPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * アプリ購入会社詳細ウインドウ
 * @author matuda
 *
 */
public class Hmmn00011Page extends HmmnPage {
	
/*----------------------------------------------*/
/* 親画面との連携項目							*/
/*----------------------------------------------*/	
	/**
	 * 一覧項目（会社コード）
	 */
	@PageScope
	public Integer companyCd;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 担当営業名
	 */
	@PageScope
	public String coTaName;
	/**
	 * 契約区分名
	 */
	 @PageScope
	public String coKeiyakuKbnName;
	/**
	 * 会社名
	 */
	@SubapplicationScope
	public String coSyaMei;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	public String coFurigana;
	/**
	 * 頭文字
	 */
	@SubapplicationScope
	public String coKashira;
	/**
	 * 郵便番号
	 */
	@PageScope
	public String coPostNo;
	/**
	 * 住所
	 */
	@PageScope
	public String coAddress;
	/**
	 * 業種名
	 */
	 @PageScope
	public String coGyousyuName;
	/**
	 * 電話番号
	 */
	 @PageScope
	public String mCoTel;
	/**
	 * メールアドレス
	 */
	 @PageScope
	public String coMailAddress;
	/**
	 * 備考
	 */
	 @PageScope
	public String coBikou;
	/**
	 * 担当者名
	 */
	 @PageScope
	public String haUserName;
	/**
	 * 決裁者名
	 */
	 @PageScope
	public String coKetName;
	/**
	 * 担当者電話番号(表示用)
	 */
	 @PageScope
	public String coTanTel;
	/**
	 * 担当者携帯番号(表示用)
	 */
	 @PageScope
	public String coTanMTel;
	/**
	 * 登録日付Ｍ
	 */
	 @PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp mRegDate;

	
	
	//↓↓↓↓↓グループ企業一覧↓↓↓↓↓↓↓↓
	/**
	 * 会社グループリストのIndex（グループ企業）
	 */
	 @PageScope
	public int companyGroupIndex;
	/**
	 * 会社グループリスト（グループ企業）
	 */
	 @PageScope
	public List<CompanyDto> companyGroupItems;
	/**
	 * グループ会社コード
	 */
	@PageScope
	public Integer grpCompanyCd;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 一覧表示項目（顧客名表示用）
	 */
	@PageScope
	public String coCutSyaMeiDsp;
	/**
	 * 一覧表示項目（住所表示用）
	 */
	@PageScope
	public String coCutAddDsp;
	/**
	 * 一覧表示項目(電話番号)
	 */
	@PageScope
	public String coTel;
	/**
	 * 一覧表示項目(当社担当名)
	 */
	@PageScope
	public String coCutTaNameDsp;
	/**
	 * グループ企業ソート
	 */
	@PageScope
	public String gkiSort;

	//↑↑↑↑↑↑↑グループ企業一覧↑↑↑↑↑↑↑↑
	
	
	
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
	public transient Hmmn00011Logic hmmn00011Logic;
			
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * @return
	 */
	public Class initialize()throws Exception {

		//画面入力パラメータチェック
		if(null == this.companyCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
		CompanyDto coDto = this.hmmn00011Logic.companySelectById( this.companyCd );
		HansokuUserDto huDto = this.hmmn00011Logic.hansokuUserSelectByCompanyCd(this.companyCd);
		//テーブルDTOからページ情報を設定する
		this.hmmn00011Logic.setPageInfo(this, coDto, huDto);
		
		//グループ企業取得
		this.companyGroup();
		
		return null;
	}

	/**
	 * グループ企業取得
	 */
	public void companyGroup(){
		
		//初期表示名前の昇順
		if( GrStr.isBlank(this.gkiSort) )this.gkiSort = HmConst.SORT_CO_SYAMEI_ASC;
		//社名カットサイズの取得
		Integer coSyaMeiCutSize = this.hmCommonLogic.getIntegerParam(null, null, "hmmn00011.coSyaMei.cutsize");
		//住所カットサイズの取得
		Integer coAddCutSize = this.hmCommonLogic.getIntegerParam(null, null, "hmmn00011.coAdd.cutsize");
		//営業当者名カットサイズの取得
		Integer coTaNameCutSize = this.hmCommonLogic.getIntegerParam(null, null, "hmmn00011.coTaEigyoName.cutsize");
		
		//グループ企業
		this.companyGroupItems = this.hmmn00011Logic.companyGroup( this.companyCd, coSyaMeiCutSize, coAddCutSize, coTaNameCutSize,gkiSort);
		
	}
	
	
	
	/**
	 * 描画前処理
	 */
	public Class prerender() {
		//レイアウト情報設定
		this.setInfoForLayout();
		  
		return null;
	}
		
//	↓↓↓↓↓↓↓↓グループ企業一覧↓↓↓↓↓↓↓↓↓↓↓
	

	
	/**
	 * 登録日付ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doRegDateSortAsc(){
		
		this.gkiSort = HmConst.SORT_REGDATE_ASC;
		//グループ企業取得
		this.companyGroup();
		return null;
	}
	
	/**
	 * 登録日付ソートボタン▼（降順）処理
	 * @return
	 */
	public Class doRegDateSortDesc(){
		
		this.gkiSort = HmConst.SORT_REGDATE_DESC;
		//グループ企業取得
		this.companyGroup();
		return null;
	}
	
	/**
	 * 社名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doCoSyaMeiSortAsc(){

		this.gkiSort = HmConst.SORT_CO_SYAMEI_ASC;
		//グループ企業取得
		this.companyGroup();
		return null;
	}
	
	/**
	 * 社名ソートボタン▼（降順）処理
	 * @return
	 */
	public Class doCoSyaMeiSortDesc() throws Exception {

		this.gkiSort = HmConst.SORT_CO_SYAMEI_DESC;
		//グループ企業取得
		this.companyGroup();
		return null;
	}
	

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(グループ企業)
	 * @return　cssのクラス名
	 */
	public String getCompanyGrouprow_1StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getCompanyGrouprow_2StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getCompanyGrouprow_3StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getCompanyGrouprow_4StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getCompanyGrouprow_5StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getCompanyGrouprow_6StyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
 
	/**
	 *  グループ企業（社名）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoSyaMeiTpTitle() {
		return this.companyGroupItems.get(this.companyGroupIndex).getCoSyaMei();
	}
	
	/**
	 *  グループ企業（住所）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoAddTpTitle() {
		return this.companyGroupItems.get(this.companyGroupIndex).getCoAddress();
	}

	/**
	 *  グループ企業（当社担当者名)ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoTaNameTpTitle() {
		return this.companyGroupItems.get(this.companyGroupIndex).getCoTaName();
	}
	
	/**
	 * 登録日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoRegDateSortAscDisabled(){

		if(HmConst.SORT_REGDATE_ASC.equals(this.gkiSort)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 登録日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoRegDateSortDescDisabled(){

		if(HmConst.SORT_REGDATE_DESC.equals(this.gkiSort)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 社名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoSyaMeiSortAscDisabled(){

		if(HmConst.SORT_CO_SYAMEI_ASC.equals(this.gkiSort)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 社名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoSyaMeiSortDescDisabled(){

		if(HmConst.SORT_CO_SYAMEI_DESC.equals(this.gkiSort)){
			return true;
		}else{
			return false;
		}
	}
	
//	↑↑↑↑↑↑↑↑グループ企業一覧↑↑↑↑↑↑↑↑↑↑↑
}
