/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AfterFollowMailTemplateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アフターフォロー分析
 * テンプレートの選択
 *
 * @author kakuta
 *
 */
public class Hmma02234Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレート名（検索条件）
	 */
	@PageScope
	public String schAfmtName;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレートリスト
	 */
	@PageScope
	public List<AfterFollowMailTemplateDto> afterFollowMailTemplateItems;

	/**
	 * テンプレートインデックス
	 */
	@PageScope
	public int afterFollowMailTemplateIndex;

	/**
	 * テンプレート名
	 */
	@PageScope
	public String afmtName;

/*----------------------------------------------*/
/* 画面保持項目									*/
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
	 * アフターフォローメールテンプレート番号（選択）
	 */
	@SubapplicationScope
	public Integer afmtNoTemp;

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
	public Integer page02234;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02234;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02234;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02234;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02234;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit02234Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@SubapplicationScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@SubapplicationScope
	public int pageLimit02234Index;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum02234;
	/**
	 * ソートタイプ
	 */
	@SubapplicationScope
	public String sortType02234;
	/**
	 * １ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02234;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02234Logic hmma02234Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02234";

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

		if (GrStr.isBlank(this.pageLimit02234)) {
			this.pageLimit02234 = "10";
		}
		//テンプレートの検索
		this.serch(false);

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

		return null;
	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() throws IOException {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
	}

	/**
	 * テンプレートの検索
	 * @return
	 * @throws IOException
	 */
	public Class serch(final boolean initPageFlg) throws IOException {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02234Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt =
			this.hmma02234Logic.getAfterFollowMailTemplateCount(this.getHansokuUserDto().getCompanyCd(), this.schAfmtName);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		this.afterFollowMailTemplateItems =
			this.hmma02234Logic.getAfterFollowMailTemplateList(
					this.getHansokuUserDto().getCompanyCd(), this.schAfmtName,
					this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02234 == null ? 0 : this.page02234;
		this.clkPrevFlg = this.clkPrevFlg02234 == null ? false : this.clkPrevFlg02234;
		this.clkNextFlg = this.clkNextFlg02234 == null ? false : this.clkNextFlg02234;
		this.clkLastFlg = this.clkLastFlg02234 == null ? false : this.clkLastFlg02234;
		this.lastPageNum = this.lastPageNum02234 == null ? 0 : this.lastPageNum02234;

		this.page02234 = null;
		this.clkPrevFlg02234 = null;
		this.clkNextFlg02234 = null;
		this.clkLastFlg02234 = null;
		this.lastPageNum02234 = null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02234Items.get( this.pageLimit02234Index );

		this.pageLimit02234 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * テンプレート詳細画面への遷移
	 * @return
	 * @throws IOException
	 */
	public Class doHmma02249() {

		return Hmma02249Page.class;
	}

	/**
	 * [RFM分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02234Page.class;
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
		this.pageNum02234 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02234;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02234;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02234 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSmgrowStyleClass() {
		return (afterFollowMailTemplateIndex + 1) % 2 == 0 ? "table_alt" : "";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02234Form:pageLimit02234Items:" + this.pageLimit02234Index + ":doSelectPageLimit');";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage022('02234','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage022('02234','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * テンプレート名のオンクリックイベント
	 * @return
	 */
	public String getAfmtNameLinkOnclick() {

		return 	"gotoHmma02249('" + this.afterFollowMailTemplateItems.get(this.afterFollowMailTemplateIndex).getAfmtNo() + "');";
	}

	/**
	 * 選択ボタンのオンクリックイベント
	 * @return
	 */
	public String getAfmtNameButtonOnclick() {

		return 	"gotoHmma02236('" + this.afterFollowMailTemplateItems.get(this.afterFollowMailTemplateIndex).getAfmtNo() + "');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02234Items.get( this.pageLimit02234Index );

		if( null == this.pageLimit02234 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02234 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}
	
	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	@Override
	public String getstep3to4ImgSrc() {
		
		if (this.hmma02238Flg) {
			return "../../../img/hmma/step/step_on_end.gif";
		} else {
			return "../../../img/hmma/step/step_on_off_.gif";
		}
	}
}
