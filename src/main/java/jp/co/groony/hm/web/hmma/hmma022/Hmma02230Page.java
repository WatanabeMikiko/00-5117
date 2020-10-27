/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アフターフォロー分析 ロジック
 * @author kakuta
 */
public class Hmma02230Page extends Hmma022Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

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

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * すべて選択
	 */
	@SubapplicationScope
	public boolean allchk;

	/**
	 * チェックフラグ（チェック時に渡される）
	 */
	@PageScope
	public String chk;

	/**
	 * 顧客コード（チェック時に渡される）
	 */
	@PageScope
	public Integer kokyakuCd;

	/*----------------------------------------------*/
	/* 画面選択項目									*/
	/*----------------------------------------------*/

	/**
	 * 担当者ID
	 */
	@SubapplicationScope
	public String haUserId;

	/**
	 * 担当者IDリスト
	 */
	@PageScope
	public List<FormListDto> haUserIdItems;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 一覧表示項目（インデックス）
	 */
	@PageScope
	public Integer kokyakuAfterFollowIndex;

	/**
	 * 一覧表示項目（選択）
	 */
	@PageScope
	public boolean kyaCheck;

	/**
	 * 一覧表示項目（来店日）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date firstDate;

	/**
	 * 一覧表示項目（会員番号）
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 一覧表示項目（公開会員番号）
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * 一覧表示項目（名前）
	 */
	@PageScope
	public String kyaName;

	/**
	 * 一覧表示項目（年齢）
	 */
	@PageScope
	public Integer kyaAge;

	/**
	 * 一覧表示項目（電話番号）
	 */
	@PageScope
	public String kyaTel1;

	/**
	 * 一覧表示項目（携帯電話番号）
	 */
	@PageScope
	public String kyaMTel1;

	/**
	 * 一覧表示項目（メール）
	 */
	@PageScope
	public String kyaMailAddress;

	/**
	 * 一覧表示項目（担当者）
	 */
	@PageScope
	public String haUserName;

	/**
	 * 一覧表示項目（顧客区分）
	 */
	@PageScope
	public String kyaKbn;

	/**
	 * 一覧表示項目（性別）
	 */
	@PageScope
	public String kyaSex;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit02230Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02230Index;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 店舗グループコード
	 */
	@PageScope
	public String schTenpoGroupBackUp;
	
	/**
	 * 来店開始時期（すべて選択）
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@PageScope
	public Timestamp comingStoreStartBackup;

	/**
	 * 来店終了時期（すべて選択）
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@PageScope
	public Timestamp comingStoreEndBackup;

	/**
	 * 担当者ID（すべて選択）
	 */
	@PageScope
	public String haUserIdBackup;

	/**
	 * 顧客一覧
	 */
	@PageScope
	public List<KokyakuDto> kokyakuAfterFollowItems;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum02230;

	/**
	 * データ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02230;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * アフターフォローメール配信数
	 */
	@PageScope
	public Integer afterFollowMailSendCount;

	/**
	 * 営業分析編集権限フラグ
	 */
	@PageScope
	public boolean authAnalyzeEdit;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma022_hmma02230";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02230Logic hmma02230Logic;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02230;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02230;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02230;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02230;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02230;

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
		this.checkAuthority();

		if(this.comingStoreStart == null || this.comingStoreEnd == null){
			this.comingStoreStart = GrDate.addMonthTs( GrDate.getSysTimestamp(), -1 );
			this.comingStoreEnd = GrDate.getSysTimestamp();
		}

		//他サブアプリケーションから分析開始・終了年月日が受け渡された場合設定する
		if(this.analyzeStaRedirect != null && this.analyzeEndRedirect != null){
			this.analyzeSta = this.analyzeStaRedirect;
			this.analyzeStaRedirect = null;
			this.analyzeEnd = this.analyzeEndRedirect;
			this.analyzeEndRedirect = null;
		}

		//１ページのデータ件数リストの設定
		this.pageLimit02230Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗グループセット
		this.initTenpoGroup(true);

		this.serch(false);

		return null;
	}

	/**
	 * 画面権限チェック
	 *
	 */
	private void checkAuthority() throws Exception {

		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, PAGE_ID ) ) {
			throw new Exception( this.labelHelper.getLabelValue( "E0000002" ) );
		}
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws ParseException 
	 */
	public Class prerender() throws ParseException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//店舗グループ名セット
		this.setTenpoGroupName();

		this.afterFollowMailSendCount = 
			this.hmma02230Logic.getKokyakuAfterFollowCount(this.request.getRequestedSessionId());

		this.authAnalyzeEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_ANALYZE, HmConst.FUNC_CD_ANALYZE_EDIT);
		
		return null;
	}

	/**
	 * 店舗選択時メソッド
	 * @return
	 * @throws ParseException
	 */
	public Class doSelectTenpoGroup() throws ParseException{

		this.haUserId = null;

		this.allchkClear();

		this.serch(true);
		
		return null;
	}

	/**
	 * 検索するメソッド
	 * @return
	 * @throws ParseException
	 */
	public Class doSerch02230() throws ParseException{

		this.allchkClear();

		this.serch(true);

		return null;
	}

	/**
	 * すべて選択クリア
	 * @param initPageFlg
	 * @throws ParseException 
	 */
	private void allchkClear() {
		this.allchk = false;
		this.hmma02230Logic.allSelectOff(this.request.getRequestedSessionId());
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @throws ParseException 
	 */
	private void serch( final boolean initPageFlg) throws ParseException{

		this.haUserIdItems = 
			this.hmma02230Logic.getHaUserNameFormList(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.schTenpoGroup));

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.hmma02230Logic.getKokyakuAfterFollowCount(
					this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup), 
					this.comingStoreStart, this.comingStoreEnd, this.haUserId);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		this.kokyakuAfterFollowItems = 
			this.hmma02230Logic.getKokyakuAfterFollowList(
					this.request.getRequestedSessionId(),
					this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup), 
					this.comingStoreStart, this.comingStoreEnd, this.haUserId,
					this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

		this.schTenpoGroupBackUp = this.schTenpoGroup;
		this.comingStoreStartBackup = this.comingStoreStart;
		this.comingStoreEndBackup = this.comingStoreEnd;
		this.haUserIdBackup = this.haUserId;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02230 == null ? 0 : this.page02230;
		this.clkPrevFlg = this.clkPrevFlg02230 == null ? false : this.clkPrevFlg02230;
		this.clkNextFlg = this.clkNextFlg02230 == null ? false : this.clkNextFlg02230;
		this.clkLastFlg = this.clkLastFlg02230 == null ? false : this.clkLastFlg02230;
		this.lastPageNum = this.lastPageNum02230 == null ? 0 : this.lastPageNum02230;

		this.page02230 = null;
		this.clkPrevFlg02230 = null;
		this.clkNextFlg02230 = null;
		this.clkLastFlg02230 = null;
		this.lastPageNum02230 = null;
	}

	/**
	 * すべて選択
	 * @return
	 * @throws ParseException 
	 */
	public Class doAllSelect() throws ParseException {
		
		this.hmma02230Logic.allSelectOn(
				this.allchk, this.request.getRequestedSessionId(), 
				this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroupBackUp), 
				this.comingStoreStartBackup, this.comingStoreEndBackup, this.haUserIdBackup, this.hansokuUserDto.getHaUserId());
		
		this.serch(false);
		
		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02230Page.class;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/**
	 * RFM分析への遷移
	 * @return
	 */
	public Class doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

	/**
	 * 配信対象の選択への遷移
	 * @return
	 */
	public Class doHmma02231() {
		
		//次ページにページ番号が引き継がれてしまうのでクリアする
		this.pageNum02230 = 0;
		
		return Hmma02231Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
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
	 * 年齢null判定
	 * @return
	 */
	public boolean isNullKyaAge() {
		
		return this.kyaAge == null ? true : false;
	}
	
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02230 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02230;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit02230;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02230 = pageLimit;
	}
	
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	@Override
	protected int getIniPageLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma02230.defalt.page.limit.page.limit");
		return integerParam.intValue();
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 *  追加ボタンの押下ダイナミックプロパティ
	 * @return　function名
	 */
	public String getKyaCheckOnclick() {
		return "addAfterFollowMailSendTemp(" + this.kokyakuAfterFollowIndex + ", " + this.kokyakuAfterFollowItems.get(this.kokyakuAfterFollowIndex).getKokyakuCd() + ");";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getkokyakuAfterFollowRowStyleClass() {
		return (kokyakuAfterFollowIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * 顧客によってアイコンを変えるダイナミックプロパティ
	 * @return　srcのアイコンパス
	 */
	public String getKyaSexImgSrc() {
		
		if( HmConst.KYA_KBN_KIGYO.equals(this.kyaKbn) ) return "../../../img/hmma/icon/company.png";
		if( HmConst.SEX_MAN.equals(this.kyaSex) ) return "../../../img/hmma/icon/personal.png";
		if( HmConst.SEX_WOMAN.equals(this.kyaSex) ) return "../../../img/hmma/icon/woman.png";

		return "../../../img/hmma/icon/othersex.png";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage022('02230','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage022('02230','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02230Form:pageLimit02230Items:" + this.pageLimit02230Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws ParseException 
	 *
	 */
	public Class doSelectPageLimit() throws IOException, ParseException {

		FormListDto formListDto =
			this.pageLimit02230Items.get( this.pageLimit02230Index );

		this.pageLimit02230 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02230Items.get( this.pageLimit02230Index );

		if( null == this.pageLimit02230 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02230 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * アフターフォローメール配信リストへ追加
	 * @return
	 */
	public String ajaxAddAfterFollowMailSendTemp() {

		if ( Boolean.valueOf(this.chk) ) {
			this.hmma02230Logic.selectOn(this.request.getRequestedSessionId(), this.kokyakuCd, this.hansokuUserDto.getHaUserId());
		} else {
			this.hmma02230Logic.selectOff(this.request.getRequestedSessionId(), this.kokyakuCd);
		}

		return String.valueOf(this.hmma02230Logic.getKokyakuAfterFollowCount(this.request.getRequestedSessionId()));
	}
}
