package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.util.GrStr;

/**
 * Live Membersアプリ利用状況確認画面
 *
 */
public class Hmma01713Page extends Hmma017Page{

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01713";

	/**
	 * 画面ロジック
	 */
	public transient Hmma01713Logic hmma01713Logic;

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * LMアプリ使用可能フラグ
	 */
	@PageScope
	public boolean lmAppUseFlag;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01713;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01713;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01713;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01713;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01713;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg01713;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg01713;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum01713;
	/**
	 * ソートタイプ
	 */
	@SubapplicationScope
	public String sortType01713;
	/**
	 * １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01713;



/*----------------------------------------------*/
/* 表示のみ										*/
/*----------------------------------------------*/

	/**
	 * LMApp登録情報
	 */
	@PageScope
	public List<KokyakuLmappRegistrationDto> lmappKokyakuRegistItems;

	public int lmappKokyakuRegistIndex;

	/**
	 * アプリ状態区分（1:利用中、2:制限中、3:要認証）
	 */
	public String appStatusKbn;

	/**
	 * 登録日
	 */
	public Timestamp signUpDate;

	/**
	 * 最終利用日
	 */
	public Timestamp lastUseDate;

	/**
	 * アプリ端末機種情報
	 */
	public String appModelInfoDisp;

	/**
	 * 店舗名
	 */
	public String ofName;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit01713Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01713Index;


/*----------------------------------------------*/
/* ＤＢ項目										*/
/*----------------------------------------------*/



/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客情報（個人の場合はこの変数に値が渡される）
	 */
	@SubapplicationScope
	public KokyakuDto kyaDtoForUpd;

	/**
	 * 顧客情報（企業の場合はこの変数に値が渡される）
	 */
	@SubapplicationScope
	public KokyakuDto kyaDtoFor;

	/**
	 * 顧客情報（hmma01713用）
	 */
	@PageScope
	public KokyakuDto kyaDtoFor01713;

	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * Live Membersアプリ利用状況確認画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma01713BackPage;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客編集（個人）ボタンの権限フラグ
	 */
	@PageScope
	public boolean doHmma01705999AuthFlg;
	/**
	 * ホームページリンクフラグ
	 */
	@PageScope
	public boolean goKyaHpUrlFlg;

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

	/**
	 * 顧客グループ項目の編集有効
	 */
	@PageScope
	public boolean itemAble;

	/**
	 * メルマガ用表示フラグ（購読メルマガリンクの表示）
	 */
	@PageScope
	public boolean mgDspFlg;

	/**
	 * メルマガ用表示フラグ（配信履歴リンクの表示）
	 */
	@PageScope
	public boolean mgSendDspFlg;

	/**
	 * 購入用表示フラグ
	 */
	@PageScope
	public boolean salesDspFlg;

	/**
	 * コースチケット用表示フラグ
	 */
	@PageScope
	public boolean ticketsDspFlg;

	/**
	 * チャージチケット用表示フラグ
	 */
	@PageScope
	public boolean chargeDspFlg;

	/**
	 * カルテ編集の権限フラグ
	 */
	@PageScope
	public boolean doKarteEditFlg;

	/**
	 * クレジットカード消込用表示フラグ
	 */
	@PageScope
	public boolean crDspFlg;

	/**
	 * 所属店舗顧客検索フラグ
	 */
	@PageScope
	public boolean kokyakuOfficeSearchFlag;

	/**
	 * 電子カルテ権限フラグ
	 */
	@PageScope
	public boolean karteAuthFlg;

	/**
	 * 顧客管理編集権限フラグ
	 */
	@PageScope
	public boolean authKokyakuEdit;

	/**
	 * 売上管理閲覧権限フラグ
	 */
	@PageScope
	public boolean authUriageBrowse;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * 会員ランク 有効期間表示有無
	 */
	@PageScope
	public boolean rankLimitDspFlg;


	/**
	 * 他社レセコン連携の有無
	 */
	@PageScope
	public boolean outsideRezeptLinkFlg;

	/**
	 * 他社レセコン連携の種別
	 */
	@PageScope
	public String outsideRezeptCd;
/*----------------------------------------------*/
/* 他機能連携									*/
/*----------------------------------------------*/

	@SubapplicationScope
	public boolean posUsed;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws IOException,Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面入力パラメータチェック
		if(null == this.kokyakuCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//１ページのデータ件数リストの設定
		this.pageLimit01713Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//遷移元画面により顧客情報の入る場所が違うので対応する
		this.kyaDtoFor01713 = null;
		if(Hmma01703Page.class.equals(this.hmma01713BackPage)) {
			this.kyaDtoFor01713 = this.kyaDtoForUpd;
		}else if(Hmma01704Page.class.equals(this.hmma01713BackPage)) {
			this.kyaDtoFor01713 = this.kyaDtoFor;
		}
		//上記処理で値が設定されなかったときのための保険
		if(this.kyaDtoFor01713 == null) {
			if(this.kyaDtoForUpd != null) {
				this.kyaDtoFor01713 = this.kyaDtoForUpd;
			}else if(this.kyaDtoFor != null) {
				this.kyaDtoFor01713 = this.kyaDtoFor;
			}
		}

		return null;
	}
	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		//デフォルトソートを設定
		if(GrStr.isBlank(this.sortType01713)){
			//デフォルトソートはLMアプリ利用状況の昇順
			this.sortType01713 = HmConst.SORT_LMAPP_STATUS_ASC;
		}
		//LMApp登録情報を取得
		search(false);


		return null;
	}
	/**
	 * 権限設定
	 */
	public void setAuthority(){

		super.setAuthority();

		//メルマガ用表示
		this.mgDspFlg = this.hmma01713Logic.getDspRole(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_MM);
		if (mgDspFlg) {

			//購読メルマガ件数
    		List<String> tkbnList = new ArrayList<String>();
    		tkbnList.add(HmConst.MG_TARGETKBN_FORMREGIST);
    		int mgCnt = this.hmma01713Logic.getMailMagazineLisCnt(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd, tkbnList);
    		if (mgCnt == 0) {
    			mgDspFlg = false;
    		}
    		//メルマガ配信履歴件数
    		int mgSendCnt = this.mailMagazineLogic.sendMgRirekiCnt(this.getHansokuUserDto().getCompanyCd(), kokyakuCd);
    		if (mgSendCnt == 0) {
    			mgSendDspFlg = false;
    		} else {
    			mgSendDspFlg = true;
    		}
		}

		// 電子カルテ権限の判定
//		boolean isKarteUsed = this.hmma01703Logic.getDspRole(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto
//				.getCompanyCd(), HmConst.SERVICE_CD_TABLET);

		this.salesDspFlg = true;

		this.posUsed = true;

//		if (isKarteUsed) {
//
//			// 電子カルテのサービス権限の詳細をチェックする
//			boolean isKarteAuthFlg = this.karteLogic.isHaveAuthority(this.hansokuUserDto.getTenpoGroupNo(),
//					HmConst.SERVICE_CD_TABLET);
//
//			if (isKarteAuthFlg) {
//
//				// 電子カルテ単独の権限の場合
//				int res = this.karteLogic.getPosUnUsed(this.hansokuUserDto.getTenpoGroupNo());
//
//				if (this.kokyakuOfficeItems.size() == res) {
//					// 所属店舗が全部電子カルテを使っていなかったら電子カルテ用の履歴を表示
//					this.posUsed = false;
//				}
//			}
//		}

		if (this.posUsed) {
			// 全件数取得
			int salesCnt = this.hmma01713Logic.getSalesAllCount(this.hansokuUserDto.getCompanyCd(), this.kyaDtoFor01713
					.getKyaKaiinNo());
			if (salesCnt == 0) {
				this.salesDspFlg = false;
			}

		} else {

			// 件数が0の場合は出さない
			int count = this.hmma01713Logic.getKarteCuount(this.hansokuUserDto.getCompanyCd(), this.kyaDtoFor01713
					.getKyaKaiinNo());

			if (count == 0) {
				this.salesDspFlg = false;
			}
		}

		this.karteAuthFlg = this.hmma01713Logic.getDspRole(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto
				.getCompanyCd(), HmConst.SERVICE_CD_TABLET);

		//顧客管理編集権限取得
		this.authKokyakuEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_KOKYAKU, HmConst.FUNC_CD_KOKYAKU_EDIT);

		//売上管理閲覧権限取得
		this.authUriageBrowse = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_URIAGE, HmConst.FUNC_CD_URIAGE_READ);

	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void search( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma01713Logic.selectCntKokyakuLmappRegist(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		lmappKokyakuRegistItems = hmma01713Logic.selectKokyakuLmappRegist(
				this.hansokuUserDto.getCompanyCd(), this.kokyakuCd, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1, this.sortType01713);

		return;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01713 == null ? 0 : this.page01713;
		this.clkPrevFlg = this.clkPrevFlg01713 == null ? false : this.clkPrevFlg01713;
		this.clkNextFlg = this.clkNextFlg01713 == null ? false : this.clkNextFlg01713;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg01713 == null ? false : this.clkPrevBlockFlg01713;
		this.clkNextBlockFlg = this.clkNextBlockFlg01713 == null ? false : this.clkNextBlockFlg01713;
		this.clkLastFlg = this.clkLastFlg01713 == null ? false : this.clkLastFlg01713;
		this.lastPageNum = this.lastPageNum01713 == null ? 0 : this.lastPageNum01713;

		this.page01713 = null;
		this.clkPrevFlg01713 = null;
		this.clkNextFlg01713 = null;
		this.clkPrevBlockFlg01713 = null;
		this.clkNextBlockFlg01713 = null;
		this.clkLastFlg01713 = null;
		this.lastPageNum01713 = null;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<?> doBack() {
		if(this.hmma01713BackPage != null){
			return this.hmma01713BackPage;
		}else{
			return Hmma01700Page.class;
		}
	}

	/**
	 * 店舗ID取得
	 * @return
	 */
	public String getTenpoId() {
		String tenpoId = hmma01713Logic.getTenpoId(this.hansokuUserDto.getCompanyCd(), this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex).getOfficeCd(), this.kokyakuCd);
		return tenpoId;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01713','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01713','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage017('01713','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01713Form:pageLimit01713Items:" + this.pageLimit01713Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01713Items.get( this.pageLimit01713Index );

		this.pageLimit01713 = formListDto.getValue();

		//検索結果が無い場合は終了
		if (this.lmappKokyakuRegistItems == null || this.lmappKokyakuRegistItems.size() == 0) {
			return null;
		}

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01713Items.get( this.pageLimit01713Index );

		if( null == this.pageLimit01713 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01713 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		return Hmma01713Page.class;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 顧客グループ項目日付の通知
	 *
	 * @return　cssのクラス名
	 */
	public String getlmappKokyakuRegistrowStyleClass() {

		return (lmappKokyakuRegistIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * アプリ状態区分に応じて画像表示切替
	 * @return
	 */
	public String getappStatusKbnImgSrc() {
		//利用中
		if(HmConst.KOKYAKU_LMAPP_REGISTRATION_USE.equals(this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex).getAppStatusKbn())) {
			return "/hm-hmma/img/hmma005/smgSendStatus_3.gif";
		//利用制限中
		}else if(HmConst.KOKYAKU_LMAPP_REGISTRATION_RESTRICT.equals(this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex).getAppStatusKbn())){
			return "/hm-hmma/img/hmma005/smgSendStatus_5.gif";
		//利用中（ログアウト状態）
		}else if(HmConst.KOKYAKU_LMAPP_REGISTRATION_AUTH.equals(this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex).getAppStatusKbn())){
			return "/hm-hmma/img/hmma005/smgSendStatus_7.gif";
		}
		return "none";
	}


	/**
	 * アプリ状態区分に応じてメッセージ切替
	 * @return　
	 */
	public String getAppStatusMsg() {
		//利用中
		if(HmConst.KOKYAKU_LMAPP_REGISTRATION_USE.equals(this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex).getAppStatusKbn())) {
			return "利用中";
		//利用制限中
		}else if(HmConst.KOKYAKU_LMAPP_REGISTRATION_RESTRICT.equals(this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex).getAppStatusKbn())){
			return "利用制限中";
		//利用中（ログアウト状態）
		}else if(HmConst.KOKYAKU_LMAPP_REGISTRATION_AUTH.equals(this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex).getAppStatusKbn())){
			return "利用中（ログアウト状態）";
		}
		return "";
	}

	/**
	 * LMApp登録がされている店舗ならtrue
	 * @return　
	 */
	public boolean isLmRegist() {
		if (!(this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex).getAppStatusKbn() == null)){
			return true;
		} else{
			return false;
		}

	}

	/**
	 * アプリ版利用を制限しているならtrue
	 * @return　
	 */
	public boolean isLmRestriction() {
		if(GrStr.compareString(this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex).getAppStatusKbn(), (HmConst.KOKYAKU_LMAPP_REGISTRATION_RESTRICT))) {
			//アプリ版利用制限中
			return true;
		}else{
			//それ以外のステータス
			return false;
		}
	}

	/**
	 * Itemsの削除
	 * @return
	 */
	public String getDeleteRegistLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma01713Form:lmappKokyakuRegistItems:"+this.lmappKokyakuRegistIndex+":doDeleteRegist');";
	}


	/**
	 * Itemsの制限
	 * @return
	 */
	public String getRestrictionLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma01713Form:lmappKokyakuRegistItems:"+this.lmappKokyakuRegistIndex+":doRestriction');";
	}

	/**
	 * Itemsの制限解除
	 * @return
	 */
	public String getCxlRestrictionLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma01713Form:lmappKokyakuRegistItems:"+this.lmappKokyakuRegistIndex+":doCxlRestriction');";
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate(){

		this.hmma01713Logic.update(this.hansokuUserDto.getCompanyCd(),this.kokyakuCd, this.lmAppUseFlag);
		return null;
	}

	/**
	 * 顧客のLiveMembersアプリ登録情報削除
	 * @param kokyakuLmappRegistrationDto
	 */
	public Class<?> doDeleteRegist(){

		this.hmma01713Logic.delReg(this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex), this.hansokuUserDto.getHaUserId());

		return null;
	}

	/**
	 * 利用制限を行う
	 * @param kokyakuLmappRegistrationDto
	 */
	public Class<?> doRestriction(){

		this.hmma01713Logic.updRes(this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex), this.hansokuUserDto.getHaUserId());

		return null;
	}

	/**
	 * 利用制限を解除する
	 * @param kokyakuLmappRegistrationDto
	 */
	public Class<?> doCxlRestriction(){

		this.hmma01713Logic.updCxlRes(this.lmappKokyakuRegistItems.get(this.lmappKokyakuRegistIndex), this.hansokuUserDto.getHaUserId());

		return null;
	}

	/**
	 * 状況ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doStatusKbnSort() {

		// データ検索
		this.sortType01713 = true == HmConst.SORT_LMAPP_STATUS_ASC.equals( this.sortType01713 ) ? HmConst.SORT_LMAPP_STATUS_DESC : HmConst.SORT_LMAPP_STATUS_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 状況ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoStatusKbnSortLinkStyleClass(){
		if(HmConst.SORT_LMAPP_STATUS_ASC.equals( this.sortType01713)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_LMAPP_STATUS_DESC.equals( this.sortType01713)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 店舗名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doOfficeNameSort() {

		// データ検索
		this.sortType01713 = true == HmConst.SORT_STMG_OFFICE_NAME_ASC.equals( this.sortType01713 ) ? HmConst.SORT_STMG_OFFICE_NAME_DESC : HmConst.SORT_STMG_OFFICE_NAME_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 店舗名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoOfficeNameSortLinkStyleClass(){
		if(HmConst.SORT_STMG_OFFICE_NAME_ASC.equals( this.sortType01713)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_STMG_OFFICE_NAME_DESC.equals( this.sortType01713)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 登録日ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doSignUpDateSort() {

		// データ検索
		this.sortType01713 = true == HmConst.SORT_LMAPP_REG_DATE_ASC.equals( this.sortType01713 ) ? HmConst.SORT_LMAPP_REG_DATE_DESC : HmConst.SORT_LMAPP_REG_DATE_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 店舗名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoSignUpDateSortLinkStyleClass(){
		if(HmConst.SORT_LMAPP_REG_DATE_ASC.equals( this.sortType01713)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_LMAPP_REG_DATE_DESC.equals( this.sortType01713)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 最終日利用日ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doLastUseDateSort() {

		// データ検索
		this.sortType01713 = true == HmConst.SORT_LMAPP_USE_DATE_ASC.equals( this.sortType01713 ) ? HmConst.SORT_LMAPP_USE_DATE_DESC : HmConst.SORT_LMAPP_USE_DATE_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 店舗名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoLastUseDateSortLinkStyleClass(){
		if(HmConst.SORT_LMAPP_USE_DATE_ASC.equals( this.sortType01713)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_LMAPP_USE_DATE_DESC.equals( this.sortType01713)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/*-----------ページ遷移操作-----------*/
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01713 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01713;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01713;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01713 = pageLimit;
	}



}
