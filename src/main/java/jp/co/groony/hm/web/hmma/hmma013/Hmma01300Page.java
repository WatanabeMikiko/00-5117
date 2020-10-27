/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqueteExpDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アンケート－アンケート一覧　ページ
 * @author T.Anzawa
 *
 */
public class Hmma01300Page extends Hmma013Page{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート一覧のIndex
	 */
	@PageScope
	public int enqIndex;
	/**
	 * アンケート一覧
	 */
	@PageScope
	public List<EnqueteExpDto> enqItems;
	/**
	 * アンケート一覧項目（アンケート名）
	 */
	@PageScope
	public String enqName;
	/**
	 * アンケート一覧項目（アンケート公開開始日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp enqOpenDatetime;
	/**
	 * アンケート一覧項目（アンケート公開終了日時）
	 */
	@PageScope
	//@Required(target="doUpdCloseDatetime")
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp enqCloseDatetime;

	/**
	 * 公開終了日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	@Required(target="doUpdCloseDatetime")
	@TimestampConverter(pattern="yyyy/MM/dd", target="doUpdCloseDatetime")
	public Timestamp enqCloseDate;
	/**
	 * 公開開始時間(時)
	 */
	@PageScope
	@Required(target="doUpdCloseDatetime")
	public String enqCloseTimeHour;

	/**
	 * 公開開始時間(分)
	 */
	@PageScope
	@Required(target="doUpdCloseDatetime")
	public String enqCloseTimeMin;

	/**
	 * アンケート一覧項目（公開ステータス名称）
	 */
	@PageScope
	public String enqOpenStsName;
	/**
	 * アンケート一覧項目（最終集計日時）
	 */
	@PageScope
	public Timestamp enqTotalingDatetime;
	/**
	 * アンケート一覧項目（配信ステータス名称）
	 */
	@PageScope
	public String senqSendStatusName;
	/**
	 * アンケート一覧項目（集計ステータス名称）
	 */
	@PageScope
	public String enqTotalingStatusName;
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01300Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit01300Index;

	/**
	 * 終了時間(時)
	 */
	@PageScope
	public List<FormListDto> enqCloseTimeHourItems;

	/**
	 * 終了時間(分)
	 */
	@PageScope
	public List<FormListDto> enqCloseTimeMinItems;

	/**
	 * 作成日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート一覧項目（削除指示フラグ）
	 */
	@PageScope
	public boolean enqDelflg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート一覧項目（アンケート番号）
	 */
	@SubapplicationScope
	public Integer enqNo;
	/**
	 * アンケート番号（他画面引継ぎ用）
	 */
	@SubapplicationScope
	public Integer enqNo4Param;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート回答クーポン権限フラグ
	 */
	@PageScope
	public boolean doHmma01380999AuthFlg;
	/**
	 * 結果分析権限フラグ
	 */
	@PageScope
	public boolean doHmma01330999AuthFlg;
	/**
	 * アンケート作成権限フラグ
	 */
	@PageScope
	public boolean doHmma01301999AuthFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01300Logic hmma01300Logic;
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01300;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01300;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01300;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01300;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01300;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//終了時間（時）リストの設定
		if(null == this.enqCloseTimeHourItems) this.enqCloseTimeHourItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_HOUR_CD);
		//終了時間（時）リストの設定
		if(null == this.enqCloseTimeMinItems) this.enqCloseTimeMinItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_MIN_CD);

		//テンポラリ配信リストの削除
		enqueteLogic.delTmpIndividualBySessionId(this.request.getRequestedSessionId());

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//画面権限のチェック（アンケート関連権限のいづれかがあればOK）
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		//権限設定
		this.setAuthority();

		//１ページのデータ件数リストの設定
		this.pageLimit01300Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.enqSerch(false);

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		//クーポン作成　権限コード決定後仕様
		this.doHmma01380999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "hmma_hmma013_hmma01300");
		//結果分析権限
		this.doHmma01330999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01330");
		//アンケート作成権限
		this.doHmma01301999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01301");

	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.enqSerch(true);

		return null;
	}


	/**
	 * アンケート一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void enqSerch(final boolean initPageFlg){


		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit01300Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//初期検索
		if(GrStr.isBlank(this.sortType01300)){
			//デフォルトソートはアンケート公開開始日時（降順）
			this.sortType01300 = HmConst.SORT_ENQOPENDT_DESC;
		}

		//全件数取得
		this.allDataCnt = this.hmma01300Logic.selectEnqDataCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//アンケート一覧の取得（ページ単位）
		this.enqItems = this.hmma01300Logic.selectEnqPage(this);


	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01300 == null ? 0 : this.page01300;
		this.clkPrevFlg = this.clkPrevFlg01300 == null ? false : this.clkPrevFlg01300;
		this.clkNextFlg = this.clkNextFlg01300 == null ? false : this.clkNextFlg01300;
		this.clkLastFlg = this.clkLastFlg01300 == null ? false : this.clkLastFlg01300;
		this.lastPageNum = this.lastPageNum01300 == null ? 0 : this.lastPageNum01300;

		this.page01300 = null;
		this.clkPrevFlg01300 = null;
		this.clkNextFlg01300 = null;
		this.clkLastFlg01300 = null;
		this.lastPageNum01300 = null;
	}

	/**
	 * アンケート削除フラグ更新ボタン処理
	 * @return
	 */
	public Class doUpdEnqDelflg() {

		//アンケート削除フラグの更新
		int delTrueCnt = this.hmma01300Logic.updEnqDelFlg(this.enqItems, this.hansokuUserDto);
		List<Object> olist = new ArrayList<Object>();
		olist.add(delTrueCnt);
		FacesMessageUtil.addInfoMessage("Iapp0010", olist.toArray());
		//再検索
		this.enqSerch(false);

		return null;
	}

	/**
	 * 公開終了日時の更新
	 * @return
	 */
	public Class doUpdCloseDatetime(){

		//現在日以降かチェック
		if(0 < GrDate.getSysTimestamp().compareTo(this.enqItems.get(this.enqIndex).getEnqCloseDatetime())){
			FacesMessageUtil.addInfoMessage("Iapp1136");
			return null;
		}

		//更新
		int cnt = this.hmma01300Logic.updEnqCloseDatetime(
				this.enqItems.get(this.enqIndex).getCompanyCd(),
				this.enqItems.get(this.enqIndex).getEnqNo(),
				this.enqItems.get(this.enqIndex).getEnqCloseDatetime(),
				this.getHansokuUserDto());

		//再検索
		this.enqSerch(false);

		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0002", olist.toArray() );

		return null;
	}

/*----------------------------------------------*/
/* ソートメソッド 								*/
/*----------------------------------------------*/

	/**
	 * 公開終了日付ソートボタン処理
	 * @return
	 */
	public Class doEnqCloseDtSort() {

		//データ検索
		this.sortType01300 = true == HmConst.SORT_ENQCLOSEDT_ASC.equals( this.sortType01300 ) ? HmConst.SORT_ENQCLOSEDT_DESC : HmConst.SORT_ENQCLOSEDT_ASC;
		this.enqSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 作成開始日付ソートボタン処理
	 * @return
	 */
	public Class doEnqRegDtSort() {

		//データ検索
		this.sortType01300 = true == HmConst.SORT_ENQREGDT_ASC.equals( this.sortType01300 ) ? HmConst.SORT_ENQREGDT_DESC : HmConst.SORT_ENQREGDT_ASC;
		this.enqSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

	/**
	 * 通知メール配信（参照）画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="enqNo4Param,schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01312() {

		//次画面パラメータを設定
		this.enqNo4Param = this.enqItems.get(this.enqIndex).getEnqNo();

		return Hmma01312Page.class;
	}

	/**
	 * 回答フォーム作成画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="enqNo4Param,schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01320() {

		//次画面パラメータを設定
		this.enqNo4Param = this.enqItems.get(this.enqIndex).getEnqNo();

		return Hmma01320Page.class;
	}

	/**
	 * アンケート回答一覧画面遷移
	 * @return
	 */
/*
	@TakeOver(type=TakeOverType.INCLUDE, properties="enqNo4Param,schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01330() {

		//次画面パラメータを設定
		this.enqNo4Param = this.enqItems.get(this.enqIndex).getEnqNo();

		return Hmma01330Page.class;
	}
*/

	/**
	 * 分析画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"enqNo,schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01331() {

		//パラメータ用
		this.enqNo = this.enqItems.get(this.enqIndex).getEnqNo();

		//一覧画面に遷移
		return Hmma01331Page.class;
	}




	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01300Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 作成日時ソート（昇順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoEnqRegDtSortAscStyle(){

		return true == HmConst.SORT_ENQREGDT_ASC.equals( this.sortType01300 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 作成日時ソート（降順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoEnqRegDtSortDescStyle(){

		return true == HmConst.SORT_ENQREGDT_DESC.equals( this.sortType01300 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 公開終了日時ソート（昇順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoEnqCloseDtSortAscStyle(){

		return true == HmConst.SORT_ENQCLOSEDT_ASC.equals( this.sortType01300 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 公開終了日時ソート（降順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoEnqCloseDtSortDescStyle(){

		return true == HmConst.SORT_ENQCLOSEDT_DESC.equals( this.sortType01300 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 作成ボタン 活性・不活性化
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma01301Disabled() throws IOException{

		//権限チェック（アンケート管理）
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01301")){
			return true;
		}
		return false;
	}

	/**
	 * 削除ボタン 活性・不活性化
	 * @return
	 * @throws IOException
	 */
	public boolean getDoUpdEnqDelflgDisabled() throws IOException{

		//権限チェック（アンケート管理）
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01301")){
			return true;
		}
		return false;
	}

	/**
	 * 公開終了日時更新ボタン 活性・不活性化
	 * @return
	 * @throws IOException
	 */
	public boolean getDoUpdCloseDatetimeDisabled() throws IOException{

		//権限チェック（アンケート管理）
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01301")){
			return true;
		}

		//削除フラグチェック
		if(this.enqItems.get(this.enqIndex).isEnqDelflg()){
			return true;
		}

		return false;
	}

	/**
	 * 設置ボタン 活性・不活性化
	 * @return
	 * @throws IOException
	 */
	public boolean isDoHmma01320Disabled() throws IOException{

		//権限チェック（フォーム管理ＡＮＤアンケート通知）
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01320")
				&& false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01310")){
			return true;
		}

//		//公開終了なら設置不可
//		if(HmConst.ENQ_OPEN_STS_END.equals(this.enqItems.get(this.enqIndex).getEnqOpenSts())){
//			return true;
//		}

		//削除フラグチェック
		if(this.enqItems.get(this.enqIndex).isEnqDelflg()){
			return true;
		}

		return false;
	}
	/**
	 * 設置ボタン 名称
	 * @return
	 * @throws IOException
	 */
	public String getDoHmma01320Value() throws IOException{

		//権限チェック（フォーム管理と通知メール）
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01320")
				&& false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01310")){
			return "参照";
		}

		//公開終了なら設置不可
		if(HmConst.ENQ_OPEN_STS_END.equals(this.enqItems.get(this.enqIndex).getEnqOpenSts())){
			return "参照";
		}

		//削除フラグチェック
		if(this.enqItems.get(this.enqIndex).isEnqDelflg()){
			return "参照";
		}

		return "設置";
	}

	/**
	 * 設置ボタン 名称
	 * @return
	 * @throws IOException
	 */
	public String getGoHmma01320Value() throws IOException{

		//権限チェック（フォーム管理と通知メール）
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01320")
				&& false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01310")){
			return "参照";
		}

		//公開終了なら設置不可
		if(HmConst.ENQ_OPEN_STS_END.equals(this.enqItems.get(this.enqIndex).getEnqOpenSts())){
			return "参照";
		}

		//削除フラグチェック
		if(this.enqItems.get(this.enqIndex).isEnqDelflg()){
			return "参照";
		}

		return "設置";
	}

	/**
	 * 結果ボタン 活性・不活性化
	 * @return
	 * @throws IOException
	 */
/*
	public boolean getDoHmma01330Disabled() throws IOException{

		//権限チェック（分析）
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01330")){
			return true;
		}

		//公開前なら無効
		if(HmConst.ENQ_OPEN_STS_BEFORE.equals(this.enqItems.get(this.enqIndex).getEnqOpenSts())){
			return true;
		}

		//削除フラグチェック
		if(this.enqItems.get(this.enqIndex).isEnqDelflg()){
			return true;
		}

		return false;
	}
*/

	/**
	 * 結果ボタン 活性・不活性化
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma01331Disabled() throws IOException{

		//権限チェック（分析）
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01330")){
			return true;
		}

		// 20100512 hamada 要望により公開日付がなくなるためコメントアウト
		//公開前なら無効
		/*
		if(HmConst.ENQ_OPEN_STS_BEFORE.equals(this.enqItems.get(this.enqIndex).getEnqOpenSts())){
			return true;
		}
		*/

		//削除フラグチェック
		if(this.enqItems.get(this.enqIndex).isEnqDelflg()){
			return true;
		}

		return false;
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEnqrowStyleClass() {
		return (this.enqIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01300','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01300','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01300','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01300','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage013('01300','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage013('01300','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma01331LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01300Form:enqItems:" + this.enqIndex + ":doHmma01331');";

	}

	/**
	 * 公開終了日更新ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoUpdCloseDatetimeLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01300Form:enqItems:" + this.enqIndex + ":doUpdCloseDatetime');";

	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01300Items.get( this.pageLimit01300Index );

		this.pageLimit01300 = formListDto.getValue();

		//再検索
		this.enqSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01300Form:pageLimit01300Items:" + this.pageLimit01300Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01300Items.get( this.pageLimit01300Index );

		if( null == this.pageLimit01300 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01300 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * アンケートがクローズしているか
	 * @return　
	 */
	public boolean isEnqClose() {

		if( null == this.enqItems || 1 > this.enqItems.size() ) {
			return false;
		}

		if(HmConst.ENQ_OPEN_STS_END.equals(this.enqItems.get(this.enqIndex).getEnqOpenSts())){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * アンケートがクローズしていないか
	 * @return　
	 */
	public boolean isNotEnqClose() {

		if( null == this.enqItems || 1 > this.enqItems.size() ) {
			return true;
		}

		if(!HmConst.ENQ_OPEN_STS_END.equals(this.enqItems.get(this.enqIndex).getEnqOpenSts())){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 無期限アンケートの場合
	 * @return
	 */
	public boolean isEnqNoTerm() {

		if( null == this.enqItems || 1 > this.enqItems.size() ) {
			return false;
		} else {
			if( false == this.enqItems.get(this.enqIndex).isEnqNoTermLimit() ) {
				return false;
			} else {
				return true;
			}
		}
	}

	/**
	 * 期限有りアンケートの場合
	 * @return
	 */
	public boolean isNotEnqNoTerm() {
		if( null == this.enqItems || 1 > this.enqItems.size() ) {
			return false;
		} else {
			if( false == this.enqItems.get(this.enqIndex).isEnqNoTermLimit() ) {
				return true;
			} else {
				return false;
			}
		}
	}

	/**
	 * アンケート配信データがあるか（配信ボタン用）
	 * @return　
	 */
	public boolean isExistSenq() {

		if( null == this.enqItems || 1 > this.enqItems.size() ) {
			return false;
		}

		if(!GrStr.isBlank(this.enqItems.get(this.enqIndex).getSenqSubject())){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * アンケート配信データがないか（配信ボタン用）
	 * @return　
	 */
	public boolean isNotExistSenq() {

		if( null == this.enqItems || 1 > this.enqItems.size() ) {
			return true;
		}

		if(GrStr.isBlank(this.enqItems.get(this.enqIndex).getSenqSubject())){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 配信STSリンクの制御
	 */
	public boolean isSenqSendStsLink(){

		if( null == this.enqItems || 1 > this.enqItems.size() ) {
			return false;
		}

		//配信データなし、もしくは権限なし（配信管理）の場合、非リンク
		if(GrStr.isBlank(this.enqItems.get(this.enqIndex).getSenqSubject()) ||
			false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "goHmma01315")){
			return false;
		}else{
			return true;
		}
	}
	/**
	 * 配信STS非リンクの制御
	 */
	public boolean isNotSenqSendStsLink(){

		if( null == this.enqItems || 1 > this.enqItems.size() ) {
			return true;
		}

		//配信データなし、もしくは権限なし（配信管理）の場合、非リンク
		if(GrStr.isBlank(this.enqItems.get(this.enqIndex).getSenqSubject()) ||
			false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "goHmma01315")){
			return true;
		}else{
			return false;
		}
	}

//	/**
//	 * 回答クーポン作成リンクの制御
//	 * @return
//	 */
//	public boolean isEnqCouponLink(){
//
//		if( null == this.enqItems || 1 > this.enqItems.size() ) {
//			return false;
//		}
//
//		if( true == this.doHmma01380999AuthFlg &&
//				false == HmConst.ENQ_OPEN_STS_END.equals(this.enqItems.get(this.enqIndex).getEnqOpenSts())){
//			return true;
//		}else{
//			return false;
//		}
//
//
//	}
//	/**
//	 * 回答クーポン作成リンクの制御
//	 * @return
//	 */
//	public boolean isNotEnqCouponLink(){
//
//		if( null == this.enqItems || 1 > this.enqItems.size() ) {
//			return true;
//		}
//
//		if( true == this.doHmma01380999AuthFlg &&
//				false == HmConst.ENQ_OPEN_STS_END.equals(this.enqItems.get(this.enqIndex).getEnqOpenSts())){
//			return false;
//		}else{
//			return true;
//		}
//	}

	/**
	 * メール設定の登録有無
	 * @return
	 */
	public boolean isRegMail(){

		if( null == this.enqItems || 1 > this.enqItems.size() ) {
			return false;
		}

		if (GrStr.isBlank(this.enqItems.get(this.enqIndex).getSenqSubject())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * クーポンの登録有無
	 * @return
	 */
	public boolean isRegCoupon(){

		if( null == this.enqItems || 1 > this.enqItems.size() ) {
			return false;
		}

		if (GrStr.isBlank(this.enqItems.get(this.enqIndex).getEnqCouponHtml())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * クーポンの編集可否
	 * @return
	 */
	public boolean isMakeCoupon(){

		if( null == this.enqItems || 1 > this.enqItems.size() ) {
			return true;
		}

		//公開終了なら無効
		if( true == HmConst.ENQ_OPEN_STS_END.equals(this.enqItems.get(this.enqIndex).getEnqOpenSts())
				|| false == this.doHmma01380999AuthFlg ){
			return false;
		} else if( false == HmConst.ENQ_OPEN_STS_END.equals(this.enqItems.get(this.enqIndex).getEnqOpenSts())
				&& true == this.doHmma01380999AuthFlg ){
			return true; //公開終了で無く権限があるユーザーはクーポン作成許可に変更 09-08-25matu
		}

		return false;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01300 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01300;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01300;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01300 = pageLimit;
	}
}
