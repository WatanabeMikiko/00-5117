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
import jp.co.groony.hm.dto.CouponTemplateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * クーポンテンプレート一覧
 * @author ikemoto
 *
 */
public class Hmma00412Page extends Hmma004Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00412;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00412;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00412;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00412;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00412;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * クーポンテンプレート一覧のIndex
	 */
	@PageScope
	public int cTemplateIndex;
	/**
	 * クーポンテンプレート一覧
	 */
	@PageScope
	public List<CouponTemplateDto> cTemplateItems;
	/**
	 * クーポンテンプレート一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * クーポンテンプレート一覧項目（テンプレート名）
	 */
	@PageScope
	public String ctName;
	/**
	 * クーポンテンプレート一覧項目（登録日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit00412Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00412Index;

	/**
	 * 最終更新者
	 */
	@PageScope
	public String updUserName;

	/**
	 * 最終更新日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp timestamp;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 今月配信可能件数
	 */
	@PageScope
	public int monthsendAbleCnt;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * クーポンテンプレート一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * クーポンテンプレート一覧項目（テンプレートコード）
	 */
	@SubapplicationScope
	public Integer ctNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00412Logic hmma00412Logic;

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

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00412Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType00412)){
			//デフォルトソートはテンプレート名の昇順
			this.sortType00412 = HmConst.SORT_CTNAME_ASC;
		}
		this.mgctSerch(false);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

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

		// 限定検索設定の取得
		boolean isLimitedDisplayKokyaku1 = super.isLimitedDisplayKokyaku1() & !isAllTenpoUser(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId());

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
		this.mgctSerch(true);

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
	 * 登録日付ソートボタン処理
	 * @return
	 */
	public Class<?> doRegDateSort() {

		// データ検索
		this.sortType00412 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType00412 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.mgctSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 登録日付ソート（昇順）表示・非表示
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType00412 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 登録日付ソート（降順）表示・非表示
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType00412 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * テンプレート名ソートボタン処理
	 * @return
	 */
	public Class<?> doMgctNameSort() {

		//データ検索
		this.sortType00412 = true == HmConst.SORT_CTNAME_ASC.equals( this.sortType00412 ) ? HmConst.SORT_CTNAME_DESC : HmConst.SORT_CTNAME_ASC;
		this.mgctSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * テンプレート名ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgctNameSortAscStyle(){

		return true == HmConst.SORT_CTNAME_ASC.equals( this.sortType00412 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * テンプレート名ソート（降順）表示・非表示
	 * @return
	 */
	public String getMgctNameSortDescStyle(){

		return true == HmConst.SORT_CTNAME_DESC.equals( this.sortType00412 ) ? "display:inline;" : "display:none;";
	}
	/**
	 * テンプレート一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void mgctSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00412Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.hmma00412Logic.selectMgctDataCnt(this.hansokuUserDto.getCompanyCd(), this.schCtName);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//テンプレート名一覧の取得（ページ単位）
		this.cTemplateItems = this.hmma00412Logic.selectMgctPage(this);

	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00412Items.get( this.pageLimit00412Index );

		this.pageLimit00412 = formListDto.getValue();

		//再検索
		this.mgctSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00412Form:pageLimit00412Items:" + this.pageLimit00412Index + ":doSelectPageLimit');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma00412Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00412 == null ? 0 : this.page00412;
		this.clkPrevFlg = this.clkPrevFlg00412 == null ? false : this.clkPrevFlg00412;
		this.clkNextFlg = this.clkNextFlg00412 == null ? false : this.clkNextFlg00412;
		this.clkLastFlg = this.clkLastFlg00412 == null ? false : this.clkLastFlg00412;
		this.lastPageNum = this.lastPageNum00412 == null ? 0 : this.lastPageNum00412;

		this.page00412 = null;
		this.clkPrevFlg00412 = null;
		this.clkNextFlg00412 = null;
		this.clkLastFlg00412 = null;
		this.lastPageNum00412 = null;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage004('00412','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage004('00412','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00412Items.get( this.pageLimit00412Index );

		if( null == this.pageLimit00412 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00412 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 削除ボタン処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> doDelete() throws Exception {

		//データ削除
		int cnt = this.hmma00412Logic.deleteMgct(this.cTemplateItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.mgctSerch(true);

		return null;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00412 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00412;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00412;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00412 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMgctrowStyleClass() {
		return (cTemplateIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}
