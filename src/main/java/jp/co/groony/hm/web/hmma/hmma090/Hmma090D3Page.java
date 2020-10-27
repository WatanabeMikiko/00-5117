/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.RinxEventDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * RINX イベント一覧
 *
 * @author ikemoto
 *
 */
public class Hmma090D3Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * イベント 一覧
	 */
	@PageScope
	public List<RinxEventDto> rinxEventItems;
	@PageScope
	public int rinxEventIndex;

	/**
	 * イベントID
	 */
	@PageScope
	public Integer eventId;

	/**
	 * タイトル
	 */
	@PageScope
	public String eventTitle;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit090D3Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	@PageScope
	public String label;
	@PageScope
	public boolean selectedFlg;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit090D3Index;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

	/**
	 * 検索条件 イベントタイトル
	 */
	@SubapplicationScope
	public String schEventTitle;

	/**
	 * 検索条件 イベント開催年
	 */
	@SubapplicationScope
	@Length(maximum=9999, target="doSerch")
	public String schYear;

	/**
	 * 検索条件 イベント開催月
	 */
	@PageScope
	public List<FormListDto> schMonthItems;
	@SubapplicationScope
	public String schMonth;

	/**
	 * 検索条件 対象項目
	 */
	@PageScope
	public List<FormListDto> schTargetDataKbnItems;
	@PageScope
	public int schTargetDataKbnIndex;

	/**
	 * 検索条件 対象職種
	 */
	@PageScope
	public List<FormListDto> schUserRoleItems;
	@PageScope
	public int schUserRoleIndex;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum090D3;
	/**
	 * ソートタイプ
	 */
	@SubapplicationScope
	public String sortType090D3;
	/**
	 * １ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit090D3;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090D3;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090D3;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090D3;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090D3;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090D3;

	/**
	 * 検索オープンフラグ
	 */
	@SubapplicationScope
	public boolean searchOpenFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090D3Logic hmma090D3Logic;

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

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090D3Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType090D3)){
			this.sortType090D3 = HmConst.SORT_SMG_SENDDATE_DESC;
		}

		//検索条件 開催月
		this.schMonthItems = new ArrayList<FormListDto>();
		for (int i = 1; i <13; i++) {
			this.schMonthItems.add(new FormListDto(i + "月", GrStr.fixStr(String.valueOf(i), 2, "0")));
		}


		//検索条件 対象項目
		this.schTargetDataKbnItems = new ArrayList<FormListDto>();
		this.schTargetDataKbnItems.add(new FormListDto("売上", "1"));
		this.schTargetDataKbnItems.add(new FormListDto("アビリティ", "2"));
		this.schTargetDataKbnItems.add(new FormListDto("新規売上", "3"));
		this.schTargetDataKbnItems.add(new FormListDto("追加売上", "4"));

		//検索条件 対象職種
		this.schUserRoleItems = this.hmma090D3Logic.getUserRoleDtoList(this.getHansokuUserDto().getCompanyCd());

		this.smgSerch(false);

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

		return null;
	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class<?> doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.smgSerch(true);

		return null;
	}

	/**
	 * 新規作成
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="eventId")
	public Class<?> doHmma090D4() {
		this.eventId = null;
		return Hmma090D4Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma090D3Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){


	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090D3 == null ? 0 : this.page090D3;
		this.clkPrevFlg = this.clkPrevFlg090D3 == null ? false : this.clkPrevFlg090D3;
		this.clkNextFlg = this.clkNextFlg090D3 == null ? false : this.clkNextFlg090D3;
		this.clkLastFlg = this.clkLastFlg090D3 == null ? false : this.clkLastFlg090D3;
		this.lastPageNum = this.lastPageNum090D3 == null ? 0 : this.lastPageNum090D3;

		this.page090D3 = null;
		this.clkPrevFlg090D3 = null;
		this.clkNextFlg090D3 = null;
		this.clkLastFlg090D3 = null;
		this.lastPageNum090D3 = null;
	}

	/**
	 * メルマガ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void smgSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();


		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090D3Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.hmma090D3Logic.selectEventListCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.rinxEventItems = this.hmma090D3Logic.selectEventList(this);

	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class<?> doUpdSmgDelflg() throws IOException {

		int delTrueCnt = this.hmma090D3Logic.delete(this.rinxEventItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(delTrueCnt);
		FacesMessageUtil.addInfoMessage("Iapp0010", olist.toArray());
		//再検索
		this.smgSerch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090D3Items.get( this.pageLimit090D3Index );

		this.pageLimit090D3 = formListDto.getValue();

		//再検索
		this.smgSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090D3Form:pageLimit090D3Items:" + this.pageLimit090D3Index + ":doSelectPageLimit');";
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090D3','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090D3','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090D3','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090D3','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage090('090D3','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage090('090D3','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090D3Items.get( this.pageLimit090D3Index );

		if( null == this.pageLimit090D3 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090D3 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.pageNum090D3 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090D3;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit090D3;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090D3 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSmgrowStyleClass() {
		return (this.rinxEventIndex + 1) % 2 == 0 ? "table_alt" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 開催月ソートボタン処理
	 * @return
	 */
	public Class<?> doEventYYYYMMSort() {

		// データ検索
		this.sortType090D3 = true == HmConst.SORT_SMG_SENDDATE_ASC.equals( this.sortType090D3 ) ? HmConst.SORT_SMG_SENDDATE_DESC : HmConst.SORT_SMG_SENDDATE_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 開催月ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoEventYYYYMMSortLinkStyleClass(){
		if(HmConst.SORT_SMG_SENDDATE_ASC.equals( this.sortType090D3)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SMG_SENDDATE_DESC.equals( this.sortType090D3)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * タイトルソートボタン処理
	 * @return
	 */
	public Class<?> doRoTitleSort() {

		// データ検索
		this.sortType090D3 = true == HmConst.SORT_SMG_TITLE_ASC.equals( this.sortType090D3 ) ? HmConst.SORT_SMG_TITLE_DESC : HmConst.SORT_SMG_TITLE_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * タイトルソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoRoTitleSortLinkStyleClass(){
		if(HmConst.SORT_SMG_TITLE_ASC.equals( this.sortType090D3)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SMG_TITLE_DESC.equals( this.sortType090D3)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 対象項目ソートボタン処理
	 * @return
	 */
	public Class<?> doTargetDataKbnSort() {

		// データ検索
		this.sortType090D3 = true == HmConst.SORT_STMG_ITEM_CD_ASC.equals( this.sortType090D3 ) ? HmConst.SORT_STMG_ITEM_CD_DESC : HmConst.SORT_STMG_ITEM_CD_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 対象項目ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoTargetDataKbnSortLinkStyleClass(){
		if(HmConst.SORT_STMG_ITEM_CD_ASC.equals( this.sortType090D3)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_STMG_ITEM_CD_DESC.equals( this.sortType090D3)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 一覧項目 開催月
	 * @return
	 */
	public String getEventYYYYMM() {

		if (this.rinxEventItems != null && this.rinxEventItems.size() > 0) {
			return GrDate.timestampToStr(this.rinxEventItems.get(rinxEventIndex).getEventStartDate(), "yyyy年M月");
		}
		return "";
	}

	/**
	 * 一覧項目 対象項目
	 *
	 * @return
	 */
	public String getTargetDataKbnName() {

		if (this.rinxEventItems != null && this.rinxEventItems.size() > 0) {
			if ("1".equals(this.rinxEventItems.get(rinxEventIndex).getTargetDataKbn())) {
				return "売上";
			} else if ("2".equals(this.rinxEventItems.get(rinxEventIndex).getTargetDataKbn())) {
				return "アビリティ";
			} else if ("3".equals(this.rinxEventItems.get(rinxEventIndex).getTargetDataKbn())) {
				return "新規売上";
			} else if ("4".equals(this.rinxEventItems.get(rinxEventIndex).getTargetDataKbn())) {
				return "追加売上";
			}
		}
		return "";
	}

	/**
	 * 一覧項目 対象職種
	 *
	 * @return
	 */
	public String getEventUserRoleName() {

		if (this.rinxEventItems != null && this.rinxEventItems.size() > 0) {
			RinxEventDto rinxEventDto = this.rinxEventItems.get(rinxEventIndex);
			return this.hmma090D3Logic.getEventUserRoleName(rinxEventDto.getCompanyCd(), rinxEventDto.getEventId());
		}
		return "";
	}

	/**
	 * 付与総ポイント
	 *
	 * @return
	 */
	@NumberConverter(pattern="#,##0")
	public Integer getPointSum() {

		if (this.rinxEventItems != null && this.rinxEventItems.size() > 0) {
			RinxEventDto rinxEventDto = this.rinxEventItems.get(rinxEventIndex);
			return this.hmma090D3Logic.getPointSum(rinxEventDto.getCompanyCd(), rinxEventDto.getEventId());
		}
		return null;
	}

	/**
	 * 削除チェックdisabled属性
	 *
	 * @return
	 */
	public boolean getDelflgDisabled() {

		if (this.rinxEventItems != null && this.rinxEventItems.size() > 0) {
			RinxEventDto rinxEventDto = this.rinxEventItems.get(rinxEventIndex);
			if (Integer.parseInt(GrDate.getSysDateTimeStr("yyyyMM")) > Integer.parseInt(GrDate.timestampToStr(rinxEventDto.getEventStartDate(), "yyyyMM"))) return true;
		}
		return false;
	}
}
