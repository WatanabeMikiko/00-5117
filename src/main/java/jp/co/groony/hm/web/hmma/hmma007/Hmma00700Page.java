/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma007;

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
import jp.co.groony.hm.dto.MgTemplateDto;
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
 * メルマガテンプレート一覧
 * @author T.Anzawa
 *
 */
public class Hmma00700Page extends Hmma007Page {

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
	public Integer page00700;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00700;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00700;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00700;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00700;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガテンプレート一覧のIndex
	 */
	@PageScope
	public int mgTemplateIndex;
	/**
	 * メルマガテンプレート一覧
	 */
	@PageScope
	public List<MgTemplateDto> mgTemplateItems;
	/**
	 * メルマガテンプレート一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * メルマガテンプレート一覧項目（メルマガ名）
	 */
	@PageScope
	public String mgtMgName;
	/**
	 * メルマガテンプレート一覧項目（メルマガテンプレート名）
	 */
	@PageScope
	public String mgtName;
	/**
	 * メルマガテンプレート一覧項目（登録日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit00700Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00700Index;

	/**
	 * 最終更新者
	 */
	@PageScope
	public String updUserName;

	/**
	 * 最終更新日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm:ss")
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
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガテンプレート一覧項目（テンプレートコード）
	 */
	@SubapplicationScope
	public Integer mgtNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00700Logic hmma00700Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma007_hmma00700";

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

		/*
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		*/

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00700Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

//		FormListDto formListDto =
//			this.pageLimit00700Items.get( this.pageLimit00700Index );
//
//		this.pageLimit00700 = formListDto.getValue();

		//初期検索
		if(GrStr.isBlank(this.sortType00700)){
			//デフォルトソートはテンプレート名の昇順
			this.sortType00700 = HmConst.SORT_MGTNAME_ASC;
		}
		this.mgtSerch(false);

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

		// 限定検索設定を取得する
		boolean isLimitedDisplayKokyaku1 = super.isLimitedDisplayKokyaku1() & !isAllTenpoUser(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());

		//配信月に配信予定の配信対象顧客数の合計を取得
		int kokyakuCnt2 = this.mailMagazineLogic.getTotalCntForSendExpectedMg(
				hansokuUserDto.getCompanyCd(), GrDate.getSysTimestamp(), isLimitedDisplayKokyaku1, this.hansokuUserDto.getHaUserId());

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
	 * 新規登録画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgtName,pageNum00700,sortType00700,pageLimit00700")
	public Class<?> doHmma00701() {

		return Hmma00701Page.class;
	}


	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class<?> doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.mgtSerch(true);

		return null;
	}

	/**
	 * 登録日付ソートボタン処理
	 * @return
	 */
	public Class<?> doRegDateSort() {

		// データ検索
		this.sortType00700 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType00700 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.mgtSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 登録日付ソート（昇順）表示・非表示
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType00700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 登録日付ソート（降順）表示・非表示
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType00700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * テンプレート名ソートボタン処理
	 * @return
	 */
	public Class<?> doMgtNameSort() {

		//データ検索
		this.sortType00700 = true == HmConst.SORT_MGTNAME_ASC.equals( this.sortType00700 ) ? HmConst.SORT_MGTNAME_DESC : HmConst.SORT_MGTNAME_ASC;
		this.mgtSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * テンプレート名ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgtNameSortAscStyle(){

		return true == HmConst.SORT_MGTNAME_ASC.equals( this.sortType00700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * テンプレート名ソート（降順）表示・非表示
	 * @return
	 */
	public String getMgtNameSortDescStyle(){

		return true == HmConst.SORT_MGTNAME_DESC.equals( this.sortType00700 ) ? "display:inline;" : "display:none;";
	}
	/**
	 * メルマガテンプレート一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void mgtSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00700Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.hmma00700Logic.selectMgtDataCnt(this.hansokuUserDto.getCompanyCd(), this.schMgtName);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//メルマガテンプレート名一覧の取得（ページ単位）
		this.mgTemplateItems = this.hmma00700Logic.selectMgtPage(this);

	}

	/**
	 * 削除ボタン処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> doDelete() throws Exception {

		//データ削除
		int cnt = this.hmma00700Logic.deleteMgt(this.mgTemplateItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.mgtSerch(true);

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00700 == null ? 0 : this.page00700;
		this.clkPrevFlg = this.clkPrevFlg00700 == null ? false : this.clkPrevFlg00700;
		this.clkNextFlg = this.clkNextFlg00700 == null ? false : this.clkNextFlg00700;
		this.clkLastFlg = this.clkLastFlg00700 == null ? false : this.clkLastFlg00700;
		this.lastPageNum = this.lastPageNum00700 == null ? 0 : this.lastPageNum00700;

		this.page00700 = null;
		this.clkPrevFlg00700 = null;
		this.clkNextFlg00700 = null;
		this.clkLastFlg00700 = null;
		this.lastPageNum00700 = null;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00700 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00700;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00700;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00700 = pageLimit;
	}

	/**
	 * テンプレートを登録するボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoHmma00701Disabled(){

		/*2009/04/03 ikemoto 構成変更 テンプレートはメルマガに依存させない
		//メルマガが1つもなければ使用不可（削除フラグ=trueは除く）
		List<FormListDto> tmpList = this.mailMagazineLogic.getMgFormList2(this.hansokuUserDto.getCompanyCd());
		if(null == tmpList || 0 == tmpList.size()){
			return true;
		}
		*/
		return false;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00700Items.get( this.pageLimit00700Index );

		this.pageLimit00700 = formListDto.getValue();

		//再検索
		this.mgtSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00700Form:pageLimit00700Items:" + this.pageLimit00700Index + ":doSelectPageLimit');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma00700Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage007('00700','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage007('00700','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00700Items.get( this.pageLimit00700Index );

		if( null == this.pageLimit00700 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00700 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMgtrowStyleClass() {
		return (mgTemplateIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}
