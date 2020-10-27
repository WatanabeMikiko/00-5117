/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 店舗情報設定-店舗選択画面
 * @author a.satou
 *
 */
public class Hmma090M20Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090M20Logic hmma090M20Logic;

	/**
	 * POS管理（会社単位）Dao
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090M20";

	/**
	 * オフィスグループリスト
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	/**
	 * オフィスグループ一覧のインデックス
	 */
	public int officeIndex;

	/**
	 * オフィスグループリスト
	 */
	@SubapplicationScope
	public List<OfficeDto> officeLmUrlItems;

	/**
	 * オフィスグループ一覧のインデックス
	 */
	public int officeLmUrlIndex;

	/**
	 * オフィスコード
	 * 編集画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * オフィス名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用オフィス名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit090M20Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit090M20Index;

	/**
	 * 一括設定用フラグ
	 */
	@SubapplicationScope
	public boolean allSetSW;

	/**
	 * ユーザグループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090M20;
	/**
	 * ユーザグループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType090M20;
	/**
	 * ユーザグループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090M20;

	/**
	 * Live Member URL
	 */
	@PageScope
	public String liveMemberUrl;

	/**
	 * 会員ページ予約受付フラグ
	 */
	@PageScope
	public Boolean reservationFlag;

	/**
	 * 店舗DTO
	 */
	@PageScope
	public OfficeDto officeDto;
	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090M20;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090M20;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090M20;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090M20;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090M20;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 画面タイトル
	 */
	@PageScope
	public String titleValue;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		//画面権限のチェック
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090M20Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//１ページのデータ件数リストの設定
		this.pageLimit090M20Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.posUserGrpSerch(false);

    	//LM設定の権限
    	this.hmma090M20Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma090M20Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "4");

    	// 画面タイトルを変更
    	this.titleValue = (this.lmSetting) ? "LiveMembers 店舗情報設定" : "マスタメンテTOP > 店舗情報設定";

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		this.officeLmUrlItems = new ArrayList<OfficeDto>();
//    	// 会員ページ予約受付フラグ と Live Member URL 設定
//		if(0 >= this.hmma090M20Logic.getCountByKaiinPageReservationFlag(this.hansokuUserDto.getCompanyCd())) {
//			this.reservationFlag = false;
//			// Live Member URL
//			this.liveMemberUrl = "";
//		} else {
//			this.reservationFlag = true;
//			try {
				// Live Member URL
				for(OfficeDto oDto : this.officeItems) {
					if(0 >= this.hmma090M20Logic.getCountByKaiinPageReservationFlag(this.hansokuUserDto.getCompanyCd(), oDto.getOfficeCd())) {
						this.reservationFlag = false;
						// Live Member URL
						this.liveMemberUrl = "";
					} else {
						this.reservationFlag = true;
						try {
							this.liveMemberUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "llogin/" + this.hansokuUserDto.getCompanyCd().toString() + "/" + oDto.getOfficeCd().toString() + "/";

							if(liveMemberUrl != null){
								oDto.setLiveMemberUrl(liveMemberUrl);
								oDto.setOfficeCd(oDto.getOfficeCd());
								oDto.setOfNameDisp(oDto.getOfName());
								this.officeLmUrlItems.add(oDto);
							} else {
								this.liveMemberUrl = "";
								oDto.setOfficeCd(oDto.getOfficeCd());
								oDto.setOfNameDisp(oDto.getOfName());
								this.officeLmUrlItems.add(oDto);
							}
						} catch (Exception e) {
							// データベースに登録されていない場合は例外が発生する。
							this.liveMemberUrl = "";
						}
					}
					if(liveMemberUrl.equals("")){
						oDto.setLiveMemberUrl(liveMemberUrl);
						oDto.setOfficeCd(oDto.getOfficeCd());
						oDto.setOfNameDisp(oDto.getOfName());
						this.officeLmUrlItems.add(oDto);
					}
				}

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 店舗グループ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void posUserGrpSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//初期検索
		if(GrStr.isBlank(this.sortType090M20)){
			//デフォルトソートは表示順の昇順
			this.sortType090M20 = HmConst.SORT_OF_SORT_NO_ASC;
		}

		// 全件数取得
		this.allDataCnt =
			this.hmma090M20Logic.selectPosCoGrpAllCnt( this.hansokuUserDto.getTenpoGroupNo() );

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 店舗一覧の取得（ページ単位）
		this.officeItems = this.hmma090M20Logic.selectCoGrp( this );

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090M20 == null ? 0 : this.page090M20;
		this.clkPrevFlg = this.clkPrevFlg090M20 == null ? false : this.clkPrevFlg090M20;
		this.clkNextFlg = this.clkNextFlg090M20 == null ? false : this.clkNextFlg090M20;
		this.clkLastFlg = this.clkLastFlg090M20 == null ? false : this.clkLastFlg090M20;
		this.lastPageNum = this.lastPageNum090M20 == null ? 0 : this.lastPageNum090M20;

		this.page090M20 = null;
		this.clkPrevFlg090M20 = null;
		this.clkNextFlg090M20 = null;
		this.clkLastFlg090M20 = null;
		this.lastPageNum090M20 = null;
	}

	/*----------------------------------------------*/
	/* ソートメソッド								*/
	/*----------------------------------------------*/

		/**
		 * 店舗名ソートボタン
		 * @return
		 */
	public Class<?> doPosUserGrpNameSort() {

		//データ検索
		this.sortType090M20 = true == HmConst.SORT_OF_SORT_NO_ASC.equals( this.sortType090M20 ) ? HmConst.SORT_OF_SORT_NO_DESC : HmConst.SORT_OF_SORT_NO_ASC;
		this.posUserGrpSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/**
	 * ユーザ一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class<?> doHmma09000() {

		return Hmma09000Page.class;
	}

	/**
	 * 店舗情報設定画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class<?> doHmma090M21() {

		if( null == this.officeLmUrlItems.get( officeLmUrlIndex ) ) {
			return null;
		}
		OfficeDto officeDto =
			this.officeLmUrlItems.get( officeLmUrlIndex );

		this.officeCd = officeDto.getOfficeCd();
		this.ofName = officeDto.getOfName();

		return Hmma090M21Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getofficeLmUrlStyleClass() {

		//奇数行
		return(officeLmUrlIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;

	}

	/**
	 * 店舗名ソートボタン▲（昇順）活性・不活性
	 * @return
	 */
	public String getPosUserGrpNameSortAscStyle(){

		return true == HmConst.SORT_OF_SORT_NO_ASC.equals(this.sortType090M20) ? "display:inline;" : "display:none;";
	}

	/**
	 * 店舗名ソートボタン▼（降順）活性・不活性
	 * @return
	 */
	public String getPosUserGrpNameSortDescStyle(){

		return true == HmConst.SORT_OF_SORT_NO_DESC.equals(this.sortType090M20) ? "display:inline;" : "display:none;";
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090M20','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090M20','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090M20','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090M20','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage090('090M20','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage090('090M20','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090M20Form:pageLimit090M20Items:" + this.pageLimit090M20Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090M20Items.get( this.pageLimit090M20Index );

		this.pageLimit090M20 = formListDto.getValue();

		//再検索
		this.posUserGrpSerch(false);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090M20Items.get( this.pageLimit090M20Index );

		if( null == this.pageLimit090M20 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090M20 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma090M21LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090M20Form:officeLmUrlItems:" + this.officeLmUrlIndex + ":doHmma090M21');";

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma090M20Page.class;
	}

	/**
	 *
	 */
	public String getGoLiveMemberTopHref() {
		return liveMemberUrl;
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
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
		this.pageNum090M20 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090M20;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit090M20;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090M20 = pageLimit;
	}

    /**
	 * LM URLの有無
	 *
	 * @return
	 */
	public boolean isLmNotFlag() {
		if(this.officeLmUrlItems.get(officeLmUrlIndex).getLiveMemberUrl().equals("")){
			return true;
		} else {
			return false;
		}
	}
}
