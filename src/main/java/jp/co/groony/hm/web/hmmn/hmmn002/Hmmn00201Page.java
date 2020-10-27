/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 契約-作業進捗画面
 * 
 * @author ootsubo
 *
 */
public class Hmmn00201Page extends Hmmn002Page {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public Hmmn00201Logic hmmn00201Logic;

	/**
	 * 検索条件項目（状態）
	 */
	@SubapplicationScope
	public String khStatCond;
	
	/**
	 * 検索条件項目（状態リスト）
	 */
	@PageScope
	public List<FormListDto> khStatCondItems;

	/**
	 * 検索条件項目（作業種別）
	 */
	@SubapplicationScope
	public String khSyubetuCond;
	
	/**
	 * 検索条件項目（作業種別リスト）
	 */
	@PageScope
	public List<FormListDto> khSyubetuCondItems;
	
	/**
	 * 検索条件項目（担当者コード）
	 */
	@SubapplicationScope
	public String coTaEigyoCdCond;
	
	/**
	 * 検索条件項目(担当者リスト)
	 */
	@PageScope
	public List<FormListDto> coTaEigyoCdCondItems;
	
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00201Items;
	
	/**
	 * 削除選択フラグ
	 */
	public boolean delflg;

	/**
	 * 契約一覧のIndex
	 */
	public int keiyakuIndex;
	
	/**
	 * 契約一覧
	 */
	@PageScope
	public List<KeiyakuHoukokuDto> keiyakuItems;
	
	// 09/01/14 仕変の為、
	// 一覧に表示するのは契約日付から登録日付に変更
//	/**
//	 * 契約一覧表示項目（報告日付）
//	 */
//	@PageScope
//	public Timestamp khKeiyakuDate;
	/**
	 * 契約一覧表示項目（登録日付）
	 */
	@PageScope
	public Timestamp regDate;
	
	/**
	 * 契約一覧表示項目（状態）
	 */
	@PageScope
	public String khStatName;
	
	/**
	 * 契約一覧表示項目（利用者名）
	 */
	@PageScope
	public String coSyaMei;
	
	/**
	 * 契約一覧表示項目（作業種別）
	 */
	@PageScope
	public String khSyubetuName;
	
	/**
	 * 契約一覧表示項目（作業確認）
	 */
	@PageScope
	public boolean khSagyoKakunin;
	
	/**
	 * 契約一覧表示項目（経理確認）
	 */
	@PageScope
	public boolean khKeiriKakunin;
	
	/**
	 * 契約一覧表示項目（備考）
	 */
	@PageScope
	public String khBikouDisp;
	
	/**
	 * 契約報告コード
	 */
	@SubapplicationScope
	public Integer khCd;
	
	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;
	
	/**
	 * 編集が行われたことを示すフラグ
	 */
	@SubapplicationScope
	public boolean editedFlg;
	
	/**
	 * バッチ処理状況
	 */
	@SubapplicationScope
	public String khBatchStatName;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/		
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		// 検索条件の取得 //
		// １ページのデータ件数リストの設定
		this.pageLimit00201Items = 
			this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		// 契約状態リストを取得
		this.khStatCondItems = 
			this.hmCommonLogic.getFormList(null, HmConst.HCD_KH_WORK_STAT);
		// 作業種別リストの取得
		this.khSyubetuCondItems = 
			this.hmCommonLogic.getFormList(null, HmConst.HCD_KH_SYUBETU);
		// 担当者リストを取得
		this.coTaEigyoCdCondItems = 
			this.hmTantouEigyouLogic.getTaEigyouList( null );
		
		// 初期検索
		if(GrStr.isBlank(this.sortType00201)) {
			// デフォルトソートは契約報告日(登録日付)の降順
			this.sortType00201 = HmConst.SORT_KH_KEIYAKUDATE_DESC;
		}
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		this.keiyakuSerch(false);
		
		//レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}
	
	/**
	 * 検索ボタン処理
	 */
	public Class doSerch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.keiyakuSerch(true);
		
		return null;
	}
	
	/**
	 * 契約一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void keiyakuSerch(final boolean initPageFlg){

		// 全件数取得
		this.allDataCnt = 
			this.hmmn00201Logic.selectCntByInputCond(this);
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 契約一覧の取得（ページ単位）
		this.keiyakuItems = 
			this.hmmn00201Logic.selectByInputCond(this);
	}
	
	/**
	 * 削除ボタン処理
	 */
	public Class doDelete() throws IOException {
		
		// データ削除
		this.hmmn00201Logic.doDelete(this.keiyakuItems, this.tantouEigyouDto.getTaEigyoCd());
		
		// 再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.keiyakuSerch(true);
		
		return null;
	}

	/**
	 * 状態更新ボタン処理
	 * @return
	 */
	public Class doUpdate() throws IOException {
		
		if( null == this.keiyakuItems.get( keiyakuIndex ) ) {
			return null;
		}
		
		KeiyakuHoukokuDto keiyakuHoukokuDto = 
			this.keiyakuItems.get( keiyakuIndex );
		
		// 更新
		this.hmmn00201Logic.doUpdate( keiyakuHoukokuDto, this.tantouEigyouDto.getTaEigyoCd() );
		
		// 再検索
		this.lastPageNum = 0;
		this.keiyakuSerch(false);
		
		return null;
	}
	
	/**
	 * 報告日付ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class dokhKeiyakuDateSortAsc() {
		
		//データ検索
		this.sortType00201 = HmConst.SORT_KH_KEIYAKUDATE_ASC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 報告日付ソートボタン▼（降順）処理
	 * @return
	 */
	public Class dokhKeiyakuDateSortDesc() {

		//データ検索
		this.sortType00201 = HmConst.SORT_KH_KEIYAKUDATE_DESC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 状態ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class dokhStatSortAsc() {

		//データ検索
		this.sortType00201 = HmConst.SORT_KH_STAT_ASC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 状態ソートボタン▼（降順）処理
	 * @return
	 */
	public Class dokhStatSortDesc() {
		
		//データ検索
		this.sortType00201 = HmConst.SORT_KH_STAT_DESC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 利用者名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doCoSyaMeiSortAsc() {
		
		//データ検索
		this.sortType00201 = HmConst.SORT_CO_SYAMEI_ASC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 利用者名ソートボタン▼（降順）処理
	 * @return
	 */
	public Class doCoSyaMeiSortDesc() {
		
		//データ検索
		this.sortType00201 = HmConst.SORT_CO_SYAMEI_DESC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 作業種別ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class dokhSyubetuSortAsc() {
		
		//データ検索
		this.sortType00201 = HmConst.SORT_KH_SYUBETU_ASC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 作業種別ソートボタン▼（降順）処理
	 * @return
	 */
	public Class dokhSyubetuSortDesc() {
		
		//データ検索
		this.sortType00201 = HmConst.SORT_KH_SYUBETU_DESC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 作業者確認ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class dokhSagyoKakuninSortAsc() {
		
		//データ検索
		this.sortType00201 = HmConst.SORT_KH_SAGYOKAKUNIN_ASC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 作業者確認ソートボタン▼（降順）処理
	 * @return
	 */
	public Class dokhSagyoKakuninSortDesc() {
		
		//データ検索
		this.sortType00201 = HmConst.SORT_KH_SAGYOKAKUNIN_DESC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 経理確認ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class dokhKeiriKakuninSortAsc() {
		
		//データ検索
		this.sortType00201 = HmConst.SORT_KH_KEIRIKAKUNIN_ASC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 経理確認ソートボタン▼（降順）処理
	 * @return
	 */
	public Class dokhKeiriKakuninSortDesc() {
		
		//データ検索
		this.sortType00201 = HmConst.SORT_KH_KEIRIKAKUNIN_DESC;
		this.keiyakuSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 契約日付ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getDokhKeiyakuDateSortAscDisabled(){

		if(HmConst.SORT_KH_KEIYAKUDATE_ASC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 契約日付ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getDokhKeiyakuDateSortDescDisabled(){

		if(HmConst.SORT_KH_KEIYAKUDATE_DESC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 契約作業状態ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getDokhStatSortAscDisabled(){

		if(HmConst.SORT_KH_STAT_ASC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 契約作業状態ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getdokhStatSortDescDisabled(){

		if(HmConst.SORT_KH_STAT_DESC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 利用社名ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getDoCoSyaMeiSortAscDisabled(){

		if(HmConst.SORT_CO_SYAMEI_ASC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 利用社名ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getDoCoSyaMeiSortDescDisabled(){

		if(HmConst.SORT_CO_SYAMEI_DESC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 契約種別ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getDokhSyubetuSortAscDisabled(){

		if(HmConst.SORT_KH_SYUBETU_ASC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 契約種別ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getDokhSyubetuSortDescDisabled(){

		if(HmConst.SORT_KH_SYUBETU_DESC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 作業者確認ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getDokhSagyoKakuninSortAscDisabled(){

		if(HmConst.SORT_KH_SAGYOKAKUNIN_ASC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 作業者確認ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getDokhSagyoKakuninSortDescDisabled(){

		if(HmConst.SORT_KH_SAGYOKAKUNIN_DESC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 経理確認ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getDokhKeiriKakuninSortAscDisabled(){

		if(HmConst.SORT_KH_KEIRIKAKUNIN_ASC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 経理確認ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public boolean getDokhKeiriKakuninSortDescDisabled(){

		if(HmConst.SORT_KH_KEIRIKAKUNIN_DESC.equals(this.sortType00201)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 作業者確認チェックボックス 活性・不活性
	 * @return
	 */
	public boolean getKhSagyoKakuninDisabled(){
		
		if( this.keiyakuItems.get( keiyakuIndex ) == null) return false;
		
		KeiyakuHoukokuDto dto = keiyakuItems.get( this.keiyakuIndex );
		
		// バッチ処理中の場合は入力不可
		if( HmConst.KH_BATCH_STAT_UPD.equals(dto.getKhBatchStat()) 
				|| HmConst.KH_BATCH_STAT_DEL.equals(dto.getKhBatchStat()) ) {
			return true;
		}
		
		if(  HmConst.KH_WORK_STAT_END.equals( dto.getKhStat() ) ) {
			// "処理済"の場合は作業者確認を変更できない
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * 経理確認チェックボックス 活性・不活性
	 * @return
	 */
	public boolean getKhKeiriKakuninDisabled(){

		// ログイン者の役割ごとの設定
		if( HmConst.TANTOU_ROLE_KBN_EIGYO.equals( this.tantouEigyouDto.getTaRole() ) ) {
			// 営業担当者の場合、経理確認を変更できない
			return true;
		} else {
			
			if( this.keiyakuItems.get( keiyakuIndex ) == null) return false;
			
			KeiyakuHoukokuDto dto = keiyakuItems.get( this.keiyakuIndex );
			
			// バッチ処理中の場合は入力不可
			if( HmConst.KH_BATCH_STAT_UPD.equals(dto.getKhBatchStat()) 
					|| HmConst.KH_BATCH_STAT_DEL.equals(dto.getKhBatchStat()) ) {
				return true;
			}
			
			if(  HmConst.KH_WORK_STAT_END.equals( dto.getKhStat() ) ) {
				// "処理済"の場合も経理確認を変更できない
				return true;
			} else {
				return false;
			}
		}
	}
	
	/**
	 * 削除対象チェックボックス 活性・不活性
	 * @return
	 */
	public boolean getDelflgDisabled(){

		if( this.keiyakuItems.get( keiyakuIndex ) == null) return false;
		
		KeiyakuHoukokuDto dto = this.keiyakuItems.get( keiyakuIndex );
		
		// その契約が、会社単位で最新のものならfalseを返す
		return this.hmmn00201Logic.settingDelflgDisabled( dto );
	}
	
	/**
	 * 更新ボタン 活性・不活性
	 * @return
	 */
	public boolean getdoUpdateDisabled(){

		if( this.keiyakuItems.get( keiyakuIndex ) == null) return false;
		
		KeiyakuHoukokuDto dto = keiyakuItems.get( this.keiyakuIndex );
		
		// バッチ処理中の場合は入力不可
		if( HmConst.KH_BATCH_STAT_UPD.equals(dto.getKhBatchStat()) 
				|| HmConst.KH_BATCH_STAT_DEL.equals(dto.getKhBatchStat()) ) {
			return true;
		}
		
		if(  HmConst.KH_WORK_STAT_END.equals( dto.getKhStat() ) ) {
			// "処理済"の場合はステータスを変更できない
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * 契約情報を表示している行の色を変えるダイナミックプロパティ
	 * (編集された契約情報を表示している行の色を変える)
	 * @return　cssのクラス名
	 */
	public String getkeiyakurowStyleClass() {
		
		if( this.keiyakuItems.get( keiyakuIndex ) == null) {
			return HmConst.CLASS_WHITE;
		}
		
		KeiyakuHoukokuDto dto = this.keiyakuItems.get( keiyakuIndex );
		
		// バッチ処理中の場合
		if( HmConst.KH_BATCH_STAT_UPD.equals(dto.getKhBatchStat()) 
				|| HmConst.KH_BATCH_STAT_DEL.equals(dto.getKhBatchStat()) ) {
			return HmConst.CLASS_BOOT;
		} else if( HmConst.KH_BATCH_STAT_UPDERROR.equals(dto.getKhBatchStat()) 
				|| HmConst.KH_BATCH_STAT_DELERROR.equals(dto.getKhBatchStat()) ) {
			return HmConst.CLASS_ERROR;
		}
		
		return dto.isKhEditedFlg() ? HmConst.CLASS_EDITED : HmConst.CLASS_WHITE; 
	}
	
	/**
	 * 備考表示行の色を変えるダイナミックプロパティ
	 * (編集された契約情報を表示している行の色を変える)
	 * @return　cssのクラス名
	 */
	public String getkeiyakuBikourowStyleClass() {
		
		if( this.keiyakuItems.get( keiyakuIndex ) == null) {
			return HmConst.CLASS_WHITE;
		}
		
		KeiyakuHoukokuDto dto = this.keiyakuItems.get( keiyakuIndex );
		
		// バッチ処理中の場合
		if( HmConst.KH_BATCH_STAT_UPD.equals(dto.getKhBatchStat()) 
				|| HmConst.KH_BATCH_STAT_DEL.equals(dto.getKhBatchStat()) ) {
			return dto.isKhEditedFlg() ? HmConst.CLASS_BOOT : HmConst.CLASS_WHITE;
		} else if( HmConst.KH_BATCH_STAT_UPDERROR.equals(dto.getKhBatchStat()) 
				|| HmConst.KH_BATCH_STAT_DELERROR.equals(dto.getKhBatchStat()) ) {
			return dto.isKhEditedFlg() ? HmConst.CLASS_ERROR : HmConst.CLASS_WHITE;
		}
		
		return dto.isKhEditedFlg() ? HmConst.CLASS_EDITED : HmConst.CLASS_WHITE; 
	}
	
	/**
	 * 編集画面へのリンク先を指定するダイナミックプロパティ
	 */
	public String getGoEditPageHref() {
		
		KeiyakuHoukokuDto dto = this.keiyakuItems.get( keiyakuIndex );
		
		if( HmConst.KH_SYUBETU_NEW.equals( dto.getKhSyubetu() ) ) {
			return "hmmn00212.html?companyCd=" + dto.getCompanyCd() + "&khCd=" + dto.getKhCd();
		} else {
			return "hmmn00213.html?companyCd=" + dto.getCompanyCd() + "&khCd=" + dto.getKhCd();
		}
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00201 = pageNum;
	}
    
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00201;
	}
    
	/**
	 * １ページのデータ表示件数設定
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit00201;
	}

	/**
	 * １ページのデータ表示件数取得
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00201 = pageLimit;
	}
	
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}
	
	/**
	 * 備考表示の有無
	 * @return
	 */
	public boolean isDispBikou() {
		
		if( null == keiyakuItems || 0 == keiyakuItems.size() ) {
			return false;
		} else {
			
			KeiyakuHoukokuDto keiyakuHoukokuDto = 
				this.keiyakuItems.get( this.keiyakuIndex );
			
			if( false == GrStr.isBlank( keiyakuHoukokuDto.getKhBikouDisp() ) ) {
				return true;
			} else {
				return false;
			}
		}
	}
	
}
