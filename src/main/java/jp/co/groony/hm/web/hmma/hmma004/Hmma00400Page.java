/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * メルマガ管理－メルマガ一覧　ページ
 * @author T.Anzawa
 *
 */
public class Hmma00400Page extends Hmma004Page{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 現在までの総配信数
	 */
	@PageScope
	public int allSendCnt;
	/**
	 * 最大配信可能件数
	 */
	@PageScope
	public int maxSendCnt;
	/**
	 * メルマガ一覧のIndex
	 */
	@PageScope
	public int mgIndex;
	/**
	 * メルマガ一覧
	 */
	@PageScope
	public List<MailMagazineDto> mgItems;
	/**
	 * メルマガ一覧項目（メルマガ名）
	 */
	@PageScope
	public String mgName;
	/**
	 * メルマガ一覧項目（配信先区分名称）
	 */
	@PageScope
	public String mgTargetKbnName;
	/**
	 * メルマガ一覧項目（総配信件数）
	 */
	@PageScope
	public Integer mgAllSendCnt;
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00400Items;

	/**
	 * 購読希望者に配信フラグ
	 */
	@PageScope
	public boolean mgSubscribeFlg;

	/**
	 * 最終更新者
	 */
	@PageScope
	public String updUserName;

	/**
	 * 最終更新日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp timestamp;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00400Index;

	/**
	 * 今月配信可能件数
	 */
	@PageScope
	public int monthsendAbleCnt;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ一覧項目（メルマガ削除フラグ）
	 */
	@PageScope
	public boolean mgDelflg;
	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ一覧項目（メルマガ番号）
	 */
	@PageScope
	public Integer mgNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00400;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00400;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00400;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00400;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00400;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00400Logic hmma00400Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma004_hmma00400";

	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 月別配信総数(DI対象)
	 */
	public MgsmSendCountDao mgsmSendCountDao;

	/**
	 * 限定検索設定
	 */
	@PageScope
	public boolean isLimitedDisplayKokyaku1;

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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 限定検索設定の取得
		isLimitedDisplayKokyaku1 = super.isLimitedDisplayKokyaku1() & !isAllTenpoUser(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId());

		//１ページのデータ件数リストの設定
		this.pageLimit00400Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		//デフォルトソートはメルマガ名の昇順
		this.sortType00400 = HmConst.SORT_MGNAME_ASC;

		//メルマガ登録画面の共通初期処理
		mailMagazineLogic.regMailMagazineInit(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId(), this.request.getRequestedSessionId(), this.hmProp);

		this.mgSerch(false);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() throws IOException  {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//現在までのメルマガ総配信数の設定
		this.allSendCnt = this.mailMagazineLogic.getAllSendCnt(this.hansokuUserDto.getCompanyCd());
		//メルマガ最大配信可能件数
		this.maxSendCnt = this.mailMagazineLogic.getMaxSendCnt(this.hansokuUserDto.getCompanyCd());

		//権限設定
		this.setAuthority();

		//月間配信可能数
		Integer monthlyCnt = this.hmCommonLogic.getIntegerParam(hansokuUserDto.getCompanyCd(), null, "mg.init.purchase.cnt");
		CompanyDto coDto = this.companyDao.selectById(hansokuUserDto.getCompanyCd());

		//配信月のメルマガ総配信数を取得
		int allMgSendCnt = 0;
		MgsmSendCountDto mgsmSendCountDto = mgsmSendCountDao.selectById(hansokuUserDto.getCompanyCd(),
				mailMagazineLogic.getSendMonth(hansokuUserDto.getCompanyCd(), GrDate.getSysTimestamp()));
		if (mgsmSendCountDto != null) {
			allMgSendCnt = mgsmSendCountDto.getMgsmCount();
		}

		//配信月に配信予定の配信対象顧客数の合計を取得
		int kokyakuCnt2 = this.mailMagazineLogic.getTotalCntForSendExpectedMg(
				hansokuUserDto.getCompanyCd(), GrDate.getSysTimestamp(), isLimitedDisplayKokyaku1, hansokuUserDto.getHaUserId());

		//回数券の利用回数から回数券の残数を取得
		Integer addCnt = this.hmCommonLogic.getIntegerParam(hansokuUserDto.getCompanyCd(), null, "mg.adda.purchase.cnt");
		addCnt = coDto.getCoMgKounyuCnt().intValue() * addCnt.intValue();
		if (coDto.getCoMgKounyuCntUse() == null) {
			coDto.setCoMgKounyuCntUse(0);
		}
		Integer kaisuuZan = addCnt - coDto.getCoMgKounyuCntUse();
		//今月配信可能件数（３００-今月配信数-今月配信予定数＋回数件の残数)
		//配信済み、予定が３００以内ならば（３００-今月配信数-今月配信予定数＋回数券の残数)
		if ((monthlyCnt - allMgSendCnt - kokyakuCnt2) > 0) {
			this.monthsendAbleCnt = monthlyCnt - allMgSendCnt - kokyakuCnt2 + kaisuuZan;

		//超えている場合は回数券の残数
		} else {
			this.monthsendAbleCnt = kaisuuZan;
		}
		if (this.monthsendAbleCnt < 0) {
			this.monthsendAbleCnt = 0;
		}

		return null;
	}


	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class<?> doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.mgSerch(true);

		return null;
	}

	/**
	 * 自画面遷移処理
	 * @return
	 */
	public Class<?> doHmma00400() {

		return null;
	}

	/**
	 * 新規登録画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgName,pageNum00400,sortType00400,pageLimit00400")
	public Class<?> doHmma00405() {

		return Hmma00405Page.class;
	}

	/**
	 * メルマガ名ソートボタン処理
	 * @return
	 */
	public Class<?> doMgNameSort() {

		// データ検索
		this.sortType00400 = true == HmConst.SORT_MGNAME_ASC.equals( this.sortType00400 ) ? HmConst.SORT_MGNAME_DESC : HmConst.SORT_MGNAME_ASC;
		this.mgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * メルマガ名ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgNameSortAscStyle(){

		return true == HmConst.SORT_MGNAME_ASC.equals( this.sortType00400 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メルマガ名ソート（降順）表示・非表示
	 * @return
	 */
	public String getMgNameSortDescStyle(){

		return true == HmConst.SORT_MGNAME_DESC.equals( this.sortType00400 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メルマガ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void mgSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00400Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.hmma00400Logic.selectMgDataCnt(this.hansokuUserDto.getCompanyCd(), this.schMgName, this.isLimitedDisplayKokyaku1, this.hansokuUserDto.getHaUserId());

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//メルマガ名一覧の取得（ページ単位）
		this.mgItems = this.hmma00400Logic.selectMgPage(this);

	}

	/**
	 * メルマガ削除フラグ更新ボタン処理
	 * @return
	 */
	public Class<?> doUpdMgDelflg() throws IOException {

		//メルマガ削除フラグの更新
		int delTrueCnt = this.hmma00400Logic.updMgDelFlg(this.mgItems, this.isLimitedDisplayKokyaku1, this.hansokuUserDto);
		List<Object> olist = new ArrayList<Object>();
		olist.add(delTrueCnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索
		this.mgSerch(false);

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00460-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma00400Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage004('00400','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage004('00400','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00400Form:pageLimit00400Items:" + this.pageLimit00400Index + ":doSelectPageLimit');";
	}


	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00400Items.get( this.pageLimit00400Index );

		this.pageLimit00400 = formListDto.getValue();

		//再検索
		this.mgSerch(true);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00400 == null ? 0 : this.page00400;
		this.clkPrevFlg = this.clkPrevFlg00400 == null ? false : this.clkPrevFlg00400;
		this.clkNextFlg = this.clkNextFlg00400 == null ? false : this.clkNextFlg00400;
		this.clkLastFlg = this.clkLastFlg00400 == null ? false : this.clkLastFlg00400;
		this.lastPageNum = this.lastPageNum00400 == null ? 0 : this.lastPageNum00400;

		this.page00400 = null;
		this.clkPrevFlg00400 = null;
		this.clkNextFlg00400 = null;
		this.clkLastFlg00400 = null;
		this.lastPageNum00400 = null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00400Items.get( this.pageLimit00400Index );

		if( null == this.pageLimit00400 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00400 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00400 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00400;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00400;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00400 = pageLimit;
	}

	/**
	 * 配信状態画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getMgStatusSrc() throws IOException{

		String ret = null;
		ret = this.hmma00400Logic.getMgStatusSrc(this.mgItems.get(this.mgIndex).getMgNo(), this.hansokuUserDto);

		return ret;
	}

	/**
	 * 配信状態画像ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getMgStatusAlt(){

		String ret = null;

		ret = this.hmma00400Logic.getMgStatusText(
				this.mgItems.get(this.mgIndex).getMgNo(), this.hansokuUserDto);

		return ret;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMgrowStyleClass() {
		return (this.mgIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 登録フォーム作成画面のリンク名
	 * @return
	 * @throws IOException
	 */
	public boolean isExistRegForm() {

		//設置タイプがnullならば存在しない
		if (GrStr.isBlank(this.mgItems.get(this.mgIndex).getMgHtmltype())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * クーポン作成画面のリンク名
	 * @return
	 * @throws IOException
	 */
	public boolean isExistCupon() throws IOException{

		//クーポン本文がnullならば存在しない
		if (GrStr.isBlank(this.mgItems.get(this.mgIndex).getMgCouponHtml())) {
			return false;
		} else {
			return true;
		}
	}

}
