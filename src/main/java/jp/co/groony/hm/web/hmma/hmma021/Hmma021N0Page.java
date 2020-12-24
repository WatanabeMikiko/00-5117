/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;

/**
 * 割引集計表
 * @author kakuta
 */
public class Hmma021N0Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 検索条件										*/
	/*----------------------------------------------*/
	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 出力対象開始日
	 */
	@PageScope
	public Date outputDateStart;

	/**
	 * 出力対象開始日の曜日
	 */
	@PageScope
	public String outputWeekDspStart;

	/**
	 * 出力対象終了日
	 */
	@PageScope
	public Date outputDateEnd;

	/**
	 * 出力対象終了日の曜日
	 */
	@PageScope
	public String outputWeekDspEnd;

	/**
	 * 店舗実績集計表リスト
	 */
	@PageScope
	public List<DiscountSummaryDto> tjItems;

	/**
	 * 店舗実績集計表リスト
	 */
	@PageScope
	public TenpoJissekiDto tjRow;

	/**
	 * 売上実績リストインデックス
	 */
	@PageScope
	public Integer tjIndex;

	/**
	 * 来店店舗
	 */
	@PageScope
	public String ofName;

	/**
	 * 来店日
	 */
	@PageScope
	public Date salOpenDate;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 新規
	 */
	@PageScope
	public String first;

	/**
	 * 特定クーポン
	 */
	@PageScope
	public String discountTicketTitle;

	/**
	 * 金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salTotal;

	/**
	 * 割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long discountTicketAll;

	/**
	 * 計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salSaleProceeds;
	/**
	 * 担当者
	 */
	@PageScope
	public String haUserName;

	/**
	 * 指名
	 */
	@PageScope
	public String nominate;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;
	/**
	 * 選択可能最小日
	 */
	@PageScope
	public Date selMinDate;

	/**
	 * 店舗グループ単位表示フラグ
	 */
	@PageScope
	public boolean groupFlg = true;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page021N0;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg021N0;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum021N0;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg021N0;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg021N0;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum021N0;

	/**
	 １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit021N0;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit021N0Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit021N0Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021N0";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021N0Logic hmma021N0Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗グループセット
		this.initTenpoGroup(true);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws ParseException
	 */
	public Class<?> prerender() throws ParseException{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit021N0Items)
			this.pageLimit021N0Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//表示件数リスト選択時処理
		if(this.listSelected )this.doCreate();
		this.listSelected = false;

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021N0Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		if(null == this.analyzeSta || null == this.analyzeEnd) {
			Timestamp defaultDate = GrDate.getSysTimestamp();
			this.analyzeSta = GrDate.rdownTimestamp(defaultDate, "HOUR");
			this.analyzeEnd = GrDate.rdownTimestamp(defaultDate, "HOUR");
		}

		//割引集計表作成
		this.createDiscount(false);

		return null;
	}

	/**
	 * 店舗売上集計表作成
	 * @throws ParseException
	 */
	public void createDiscount(final boolean initPageFlg) throws ParseException{

		// 出力対象開始日
		this.outputDateStart = GrDate.timestampToDate( this.analyzeSta );
		// 出力対象開始日の曜日
		this.outputWeekDspStart = GrDate.getDayOfWeek( this.outputDateStart );
		// 出力対象終了日
		this.outputDateEnd = GrDate.timestampToDate( this.analyzeEnd );
		// 出力対象終了日の曜日
		this.outputWeekDspEnd = GrDate.getDayOfWeek( this.outputDateEnd );

		List<Integer> officeCdList = new ArrayList<Integer>();
		List<OfficeDto> OfficeDtoList = this.officeDao.selectByTenpoGroupNo(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup));
		if (OfficeDtoList != null) {
			for (OfficeDto officeDto : OfficeDtoList) {
				officeCdList.add(officeDto.getOfficeCd());
			}
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma021N0Logic.getDiscountCount(this.hansokuUserDto.getCompanyCd(), this.outputDateStart, this.outputDateEnd, officeCdList);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//日別店舗実績取得
		this.tjItems = this.hmma021N0Logic.getDiscountList(this.hansokuUserDto.getCompanyCd(), this.outputDateStart, this.outputDateEnd, officeCdList, this.dispCntFrom, this.dispCntTo);
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page021N0 == null ? 0 : this.page021N0;
		this.clkPrevFlg = this.clkPrevFlg021N0 == null ? false : this.clkPrevFlg021N0;
		this.clkNextFlg = this.clkNextFlg021N0 == null ? false : this.clkNextFlg021N0;

		this.page021N0 = null;
		this.clkPrevFlg021N0 = null;
		this.clkNextFlg021N0 = null;
	}

	/**
	 * 表作成ボタン（非表示、日付変更時押される）
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doCreate() throws ParseException{

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		//店舗実績集計表作成
		this.createDiscount(true);

		return null;

	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum021N0 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum021N0;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit021N0;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit021N0 = pageLimit;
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
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String gettjRowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.tjIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;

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
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma021N0Page.class;
	}

	/**
	 * 開始日と終了日が同じ場合はtrue、それ以外はfalse
	 * @author kakuta
	 *
	 * @return
	 */
	public boolean isEqualsOutputDate() {

		if (this.outputDateStart == null || this.outputDateEnd == null) return false;

		if (this.outputDateStart.equals(this.outputDateEnd)) {
			return true;
		}
		return false;
	}


	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021L0','doMoveSelfPage',0,false,false);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021N0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021N0','doMoveSelfPage',0,false,false);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021N0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021N0Form:pageLimit021N0Items:" + this.pageLimit021N0Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws ParseException
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException, ParseException {

		FormListDto formListDto =
			this.pageLimit021N0Items.get( this.pageLimit021N0Index );

		this.pageLimit021N0 = formListDto.getValue();

		//再検索
		this.createDiscount(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit021N0Items.get( this.pageLimit021N0Index );

		if( null == this.pageLimit021N0 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit021N0 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}
}
