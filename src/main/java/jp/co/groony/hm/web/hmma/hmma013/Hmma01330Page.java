/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ReplyEnqueteDto;
import jp.co.groony.hm.logic.KokyakuLogic;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アンケート回答一覧
 * @author T.Anzawa
 *
 */
public class Hmma01330Page extends Hmma013Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * アンケート番号（必須）
	 * ※ページ遷移リンクによる自画面遷移時に保持しなければならないので@SubapplicationScopeで保持。
	 */
	@SubapplicationScope
	public Integer enqNo4Param;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート名
	 */
	@PageScope
	public String enqName;
	/**
	 * 公開開始日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp enqOpenDatetime;
	/**
	 * 公開終了日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp enqCloseDatetime;
	/**
	 * 公開期間無期限フラグ
	 */
	@PageScope
	public boolean enqNoTermLimit;
	/**
	 * 公開ステータス名称
	 */
	@PageScope
	public String enqOpenStsName;
	/**
	 * 回答一覧のIndex
	 */
	@PageScope
	public int replyEnqueteIndex;
	/**
	 * 回答一覧
	 */
	@PageScope
	public List<ReplyEnqueteDto> replyEnqueteItems;
	/**
	 * 回答一覧項目（登録日付）
	 */
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	@PageScope
	public Timestamp regDate;
	/**
	 * 回答一覧項目（回答者メールアドレス）
	 */
	@PageScope
	public String repMail;
	/**
	 * 回答一覧項目（回答者氏名）
	 */
	@PageScope
	public String repName;
	/**
	 * 回答一覧項目（回答者ニックネーム）
	 */
	@PageScope
	public String repNick;
	/**
	 * 回答一覧項目（顧客コード）
	 */
	@PageScope
	public Integer kokyakuCd;
	/**
	 * 回答一覧項目（回答者への備考）
	 */
	@PageScope
	public String repNote;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit01330Items;
	/**
	 * href表示用文字列
	 */
	@PageScope
	public String strDetail;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01330;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01330;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01330;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01330;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01330;


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 回答者メルアド（検索キー）
	 * ※ページ遷移リンクによる自画面遷移時に保持しなければならないので@SubapplicationScopeで保持。
	 */
	@SubapplicationScope
	public String schRepMail;
	/**
	 * 回答者氏名（検索キー）
	 * ※ページ遷移リンクによる自画面遷移時に保持しなければならないので@SubapplicationScopeで保持。
	 */
	@SubapplicationScope
	public String schRepName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum01330;
	/**
	 * １ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01330;
	/**
	 * アンケート番号（分析画面に渡す用）
	 */
	@SubapplicationScope
	public Integer enqNo;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit01330Index;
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
	public transient Hmma01330Logic hmma01330Logic;
	/**
	 * 顧客ロジック（共通）
	 */
	public transient KokyakuLogic kokyakuLogic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01300";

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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit01330Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//回答一覧の検索
		this.replyEnqueteSerch(false);

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		//画面表示項目設定
		this.setPageInfo();

		return null;
	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.replyEnqueteSerch(true);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01330 == null ? 0 : this.page01330;
		this.clkPrevFlg = this.clkPrevFlg01330 == null ? false : this.clkPrevFlg01330;
		this.clkNextFlg = this.clkNextFlg01330 == null ? false : this.clkNextFlg01330;
		this.clkLastFlg = this.clkLastFlg01330 == null ? false : this.clkLastFlg01330;
		this.lastPageNum = this.lastPageNum01330 == null ? 0 : this.lastPageNum01330;

		this.page01330 = null;
		this.clkPrevFlg01330 = null;
		this.clkNextFlg01330 = null;
		this.clkLastFlg01330 = null;
		this.lastPageNum01330 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01330Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01330','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01330','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01330Items.get( this.pageLimit01330Index );

		this.pageLimit01330 = formListDto.getValue();

		//再検索
		this.replyEnqueteSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01330Form:pageLimit01330Items:" + this.pageLimit01330Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01330Items.get( this.pageLimit01330Index );

		if( null == this.pageLimit01330 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01330 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}


	/**
	 * 検索ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getdoSerchDisabled() {
		//2010/08/02 ikemoto リストがなくても検索できるように変更
		/*
		if (this.replyEnqueteItems.size() > 0) {
			return false;
		} else {
			return true;
		}
		*/
		return false;
	}


	/**
	 * 回答一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void replyEnqueteSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		settingPageNumInfo();

		//全件数取得
		this.allDataCnt = this.hmma01330Logic.selReplyEnqueteCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.replyEnqueteItems = this.hmma01330Logic.selReplyEnquetePage(this);
	}

	/**
	 * 画面情報設定
	 * @throws IOException
	 */
	private void setPageInfo() throws IOException {

		//アンケート情報の取得
		EnqueteDto enqDto = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);

		//画面表示項目に設定
		this.enqName = enqDto.getEnqName();
		this.enqNoTermLimit = enqDto.isEnqNoTermLimit();
		this.enqOpenDatetime = enqDto.getEnqOpenDatetime();
		this.enqCloseDatetime = enqDto.getEnqCloseDatetime();
		this.enqOpenStsName = enqDto.getEnqOpenStsName();

	}

/*----------------------------------------------*/
/* ページ遷移メソッド						　　*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		//一覧画面に遷移
		return Hmma01300Page.class;
	}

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
		this.enqNo = this.enqNo4Param;

		//一覧画面に遷移
		return Hmma01331Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ					　　*/
/*----------------------------------------------*/
//	/**
//	 * 顧客リンクhrefのダイナミックプロパティ
//	 * @return
//	 */
//	public String getgoHmmaKokyakuDetailHref() throws IOException {
//
//		String ret = null;
//
//		//顧客情報の取得
//		KokyakuDto koDto = this.kokyakuLogic.selectById(this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd());
//
//		if(null != koDto){
//			if(HmConst.KYA_KBN_KOJIN.equals(koDto.getKyaKbn())){
//				//顧客詳細（個人）
//				ret =
//					"hmma013KokyakuDetailKojin.html?kokyakuCd=" + koDto.getKokyakuCd() +
//					"&viewKbn=" + HmConst.OKYAKU_VIEWKBN_ENQ + "&windowRetPage=" + PAGE_ID;
//			}else{
//				//顧客詳細（企業）
//				ret =
//					"hmma013KokyakuDetailKigyo.html?kokyakuCd=" + koDto.getKokyakuCd() +
//					"&viewKbn=" + HmConst.OKYAKU_VIEWKBN_ENQ + "&windowRetPage=" + PAGE_ID;
//			}
//		}
//
//		return ret;
//	}
	/**
	 * 顧客リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMaddLinkOnclick(){

		String ret = null;

		//顧客情報の取得
		KokyakuDto koDto = this.kokyakuLogic.selectById(
				this.replyEnqueteItems.get(this.replyEnqueteIndex).getCompanyCd(),
				this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd());

		if(null != koDto){
			if(HmConst.KYA_KBN_KOJIN.equals(koDto.getKyaKbn())){
				//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
				ret = HmConst.JS_CALL_KOKYAKUKJ + "(" + koDto.getKokyakuCd() + "," + HmConst.OKYAKU_VIEWKBN_ENQ + ")";
			}else{
				//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
				ret = HmConst.JS_CALL_KIGYO + "(" + koDto.getKokyakuCd() + "," + HmConst.OKYAKU_VIEWKBN_ENQ + ")";
			}
		}

		return ret;
	}

	/**
	 * 回答詳細hrefのダイナミックプロパティ
	 * @return
	 */
	public String getgoHmma01354Href(){

		String ret = null;

		//回答詳細ウインドウの呼び出し
		ret =
			"hmma01354.html" +
			"?replyNo=" + this.replyEnqueteItems.get(this.replyEnqueteIndex).getReplyNo() +
			"&enqNo4Param=" + this.enqNo4Param +
			"&pageLimit01330=" + this.pageLimit01330;

		return ret;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getReplyEnqRowStyleClass() {
		return (this.replyEnqueteIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 顧客コードが取得できていれば顧客データのメールアドレスを表示するダイナミックプロパティ
	 * @return
	 */
	public String getRepMail() {
		if (this.replyEnqueteItems.size() > 0) {
			if(null != this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd()) {
				//顧客情報の取得
				KokyakuDto koDto = this.kokyakuLogic.selectById(
						this.replyEnqueteItems.get(this.replyEnqueteIndex).getCompanyCd(),
						this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd());
				if(null != koDto) {
					return koDto.getKyaMailAddress();
				} else {
					return this.repMail;
				}
			} else {
				return this.repMail;
			}
		} else {
			return "";
		}
	}

	/**
	 * 顧客コードが取得できていれば顧客データの氏名を表示するダイナミックプロパティ
	 * @return
	 */
	public String getRepName() {
		if (this.replyEnqueteItems.size() > 0) {
			if(null != this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd()) {
				//顧客情報の取得
				KokyakuDto koDto = this.kokyakuLogic.selectById(
						this.replyEnqueteItems.get(this.replyEnqueteIndex).getCompanyCd(),
						this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd());
				if(null != koDto) {
					return koDto.getKyaName();
				} else {
					return this.repName;
				}
			} else {
				return this.repName;
			}
		} else  {
			return "";
		}

	}

	/**
	 * 顧客コードが取得できていれば文字列：詳細を見るを表示するダイナミックプロパティ
	 * @return
	 */
	public String getStrDetail() {
		if (this.replyEnqueteItems.size() > 0) {
			if(null != this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd()) {
				//顧客情報の取得
				KokyakuDto koDto = this.kokyakuLogic.selectById(
						this.replyEnqueteItems.get(this.replyEnqueteIndex).getCompanyCd(),
						this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd());
				if(null != koDto) {
					return "詳細を見る";
				} else {
					return "";
				}
			} else {
				return "";
			}
		} else {
			return "";
		}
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


/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * 顧客データが紐づいているか
	 */
	public boolean isExistKokyaku(){
		if (this.replyEnqueteItems.size() > 0) {
			if(null != this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd()){
				//顧客情報の取得
				KokyakuDto koDto = this.kokyakuLogic.selectById(
						this.replyEnqueteItems.get(this.replyEnqueteIndex).getCompanyCd(),
						this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd());
				if(null == koDto){
					return false;
				}else{
					return true;
				}
			}else{
				return false;
			}
		} else {
			return false;
		}
	}

	/**
	 * 顧客データが紐づいていないか
	 */
	public boolean isNotExistKokyaku(){
		if (this.replyEnqueteItems.size() > 0) {
			if(null == this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd()){
				return true;
			}else{
				//顧客情報の取得
				KokyakuDto koDto = this.kokyakuLogic.selectById(
						this.replyEnqueteItems.get(this.replyEnqueteIndex).getCompanyCd(),
						this.replyEnqueteItems.get(this.replyEnqueteIndex).getKokyakuCd());
				if(null == koDto){
					return true;
				}else{
					return false;
				}
			}
		} else {
			return true;
		}
	}

	/**
	 * 無期限アンケートの場合
	 * @return
	 */
	public boolean isEnqNoTerm() {

		if( false == this.enqNoTermLimit ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 期限有りアンケートの場合
	 * @return
	 */
	public boolean isNotEnqNoTerm() {

		if( false == this.enqNoTermLimit ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号セッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01330 = pageNum;
	}
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01330;
	}

	/**
	 * １ページのデータ表示件数ゲッター
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01330;
	}

	/**
	 * １ページのデータ表示件数セッター
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01330 = pageLimit;
	}


}
