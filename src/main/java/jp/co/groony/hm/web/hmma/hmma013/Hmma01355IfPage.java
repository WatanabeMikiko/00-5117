/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ReplyAnswerDto;
import jp.co.groony.hm.logic.EnqueteLogic;

import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * フリー回答参照ウインドウ
 * @author T.Anzawa
 *
 */
public class Hmma01355IfPage extends Hmma013Page {

/*----------------------------------------------*/
/* 親画面からの入力項目							*/
/*----------------------------------------------*/
	/**
	 * 設問番号
	 * ※ページ遷移時も保持のため@SubapplicationScope
	 */
	@SubapplicationScope
	public Integer enqqNo4Param;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 設問テキスト
	 */
	@PageScope
	public String enqqText;
	/**
	 * フリー回答リスト
	 */
	@PageScope
	public List<ReplyAnswerDto> replyAnswerItems;
	/**
	 * フリー回答リストindex
	 */
	@PageScope
	public int replyAnswerIndex;
	/**
	 * 回答リスト項目（フリー回答テキスト）
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String repFreeqAns;
	/**
	 * 回答リスト項目（登録日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;


/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01355;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01355;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01355;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01355;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01355;


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum01355;
	/**
	 * １ページのデータ表示件数
	 * ※本画面では固定100
	 */
	@PageScope
	@Required
	public String pageLimit01355;

	/**
	 * アンケート番号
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
	public int pageLimit01355Index;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit01355Items;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;
	/**
	 * 画面ロジック
	 */
	public transient Hmma01355IfLogic hmma01355IfLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//設問テキストを設定
		this.enqqText = this.enqueteLogic.selEnqQuestionById(this.getHansokuUserDto().getCompanyCd(), this.enqqNo4Param).getEnqqText();

		//１ページのデータ件数パラメータ取得
		String pLim = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, "hmma01355.page.limit");

		//１ページのデータ件数設定
		//this.setPageLimit(pLim);

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit01355Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);


		replyAnswerSerch(false);


//		//フリー回答内容の全件数取得
//		this.allDataCnt = this.hmma01355IfLogic.selReplyAnswerFreeCnt(this);
//
//		//ページ遷移情報を設定
//		this.setPageMoveInfo(false);
//
//		//フリー回答内容の一覧取得（ページ単位）
//		this.replyAnswerItems = this.hmma01355IfLogic.selReplyAnswerFreePage(this);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 回答一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void replyAnswerSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		settingPageNumInfo();

		//全件数取得
		this.allDataCnt = this.hmma01355IfLogic.selReplyAnswerFreeCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.replyAnswerItems = this.hmma01355IfLogic.selReplyAnswerFreePage(this);

	}


	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01355 == null ? 0 : this.page01355;
		this.clkPrevFlg = this.clkPrevFlg01355 == null ? false : this.clkPrevFlg01355;
		this.clkNextFlg = this.clkNextFlg01355 == null ? false : this.clkNextFlg01355;
		this.clkLastFlg = this.clkLastFlg01355 == null ? false : this.clkLastFlg01355;
		this.lastPageNum = this.lastPageNum01355 == null ? 0 : this.lastPageNum01355;

		this.page01355 = null;
		this.clkPrevFlg01355 = null;
		this.clkNextFlg01355 = null;
		this.clkLastFlg01355 = null;
		this.lastPageNum01355 = null;
	}


	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01355IfPage.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01355','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01355','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01355Items.get( this.pageLimit01355Index );

		this.pageLimit01355 = formListDto.getValue();

		//再検索
		this.replyAnswerSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01355IfForm:pageLimit01355Items:" + this.pageLimit01355Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01355Items.get( this.pageLimit01355Index );

		if( null == this.pageLimit01355 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01355 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}



	/**
	 * 戻る
	 * @return
	 */
	public Class doBackPage() {

		return Hmma01331Page.class;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getReplyAnsRowStyleClass() {
		return (this.replyAnswerIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * ページ番号セッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01355 = pageNum;
	}
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01355;
	}

	/**
	 * １ページのデータ表示件数ゲッター
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01355;
	}

	/**
	 * １ページのデータ表示件数セッター
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01355 = pageLimit;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}
