/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CrListByDayDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.hmma017.PageBackUpDto;
import jp.co.groony.util.GrStr;

/**
 * 売上管理－クレジットカード消込－日付別一覧
 *
 * @author kakuta
 */
public class Hmma021E2Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ）				*/
	/*----------------------------------------------*/

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021E2";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021E2Logic hmma021E2Logic;

	@SubapplicationScope
	public int pageNum021E2;


	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 処理日毎の消込一覧
	 */
	@PageScope
	public List<CrListByDayDto> crListByDayItems;

	/**
	 * 処理日毎の消込一覧
	 */
	@PageScope
//	public Integer crListByDayIndex;
	public int crListByDayIndex;

	/**
	 * 処理日毎の消込
	 */
	@PageScope
	public CrListByDayDto crListByDayDto;

	/**
	 * 消込日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp listDate;
	/**
	 * 支払い合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer listPaidAmount;
	/**
	 * 入金合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer listDepositAmount;
	/**
	 * 残高合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer listZandakaAmount;

	/**
	 * 消込処理日（021E1へのRedirect用）
	 */
	@SubapplicationScope
	public Timestamp listDateRD;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page021E2;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg021E2;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum021E2;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg021E2;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg021E2;


	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit021E2Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit021E2Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ表示件数
	 */
	@PageScope
	@Required
	public String pageLimit021E2;

	/**
	 * LlitBox戻りページ項目維持DTO
	 */
	@SubapplicationScope
	public PageBackUpDto pageBackUpDto;


	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if (GrStr.isBlank(this.getPageLimit()))this.setPageLimit("100");

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//初期検索
		this.crListSerch( false );

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit021E2Items){
			this.pageLimit021E2Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg/
	 * @param skey
	 */
	private void crListSerch( final boolean initPageFlg){

		int start = 0;
		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma021E2Logic.getCrListCnt(this.hansokuUserDto.getCompanyCd());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.crListByDayItems = this.hmma021E2Logic.getCrDtoListByDay(this.hansokuUserDto.getCompanyCd());

		int a = 0;
	}

	/**
	 * 消込画面遷移
	 * @return
	 */
	public Class<?> doHmma021E1() {

		return Hmma021E1Page.class;
	}

	/**
	 * 消込画面遷移
	 * @return
	 */
	public Class<?> doHmma021E2to021E1() {

		this.listDateRD = this.crListByDayItems.get(this.crListByDayIndex).getListDate();
		return Hmma021E1Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma021E2Page.class;
	}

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
		this.pageNum021E2 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum021E2;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit021E2;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit021E2 = pageLimit;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page021E2 == null ? 0 : this.page021E2;
		this.clkPrevFlg = this.clkPrevFlg021E2 == null ? false : this.clkPrevFlg021E2;
		this.clkNextFlg = this.clkNextFlg021E2 == null ? false : this.clkNextFlg021E2;
		this.clkLastFlg = this.clkLastFlg021E2 == null ? false : this.clkLastFlg021E2;
		this.lastPageNum = this.lastPageNum021E2 == null ? 0 : this.lastPageNum021E2;

		this.page021E2 = null;
		this.clkPrevFlg021E2 = null;
		this.clkNextFlg021E2 = null;
		this.clkLastFlg021E2 = null;
		this.lastPageNum021E2 = null;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/
	/**
	 * 支払いがマイナスの時、赤い字にするダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getListPaidAmountClass() {

		String ret = "";
		Integer ra =  0;

		if(this.listPaidAmount == null) {
			return null;
		}

		ra = this.listPaidAmount ;
		//赤い字
		if( ra < 0 ) ret += " fRed ";

		return ret;

	}
	/**
	 * 入金がマイナスの時、赤い字にするダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getListDepositAmountClass() {

		String ret = "";
		Integer ra =  0;

		if(this.listDepositAmount == null) {
			return null;
		}

		ra = this.listDepositAmount ;
		//赤い字
		if( ra < 0 ) ret += " fRed ";

		return ret;

	}
	/**
	 * 残高がマイナスの時、赤い字にするダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getListZandakaAmountClass() {

		String ret = "";
		Integer ra =  0;

		if(this.listZandakaAmount == null) {
			return null;
		}

		ra = this.listZandakaAmount ;
		//赤い字
		if( ra < 0 ) ret += " fRed ";

		return ret;

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getcrListByDayClass() {

		String ret = "";

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		//偶数行
		if(( this.crListByDayIndex + 1) % 2 == 0) ret += HmConst.CLASS_TABLE_ALT;

		return ret;

	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021E2','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021E2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('021E2','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021E2Form:pageLimit021E2Items:" + this.pageLimit021E2Index + ":doSelectPageLimit');";
	}

	/**
	 * 日付のリンク項目オンクリックイベント
	 * @return
	 */
	public String getDoHmma021E2LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021E2Form:crListByDayItems:" + this.crListByDayIndex + ":doHmma021E2to021E1');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit021E2Items.get( this.pageLimit021E2Index );

		this.pageLimit021E2 = formListDto.getValue();

		//再検索
		this.crListSerch( true );

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit021E2Items.get( this.pageLimit021E2Index );

		if( null == this.pageLimit021E2 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit021E2 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}




}
