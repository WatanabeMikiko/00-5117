/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アフターフォロー分析
 * 送信対象の確認
 *
 * @author kakuta
 */
public class Hmma02231Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 一覧表示項目（インデックス）
	 */
	@PageScope
	public Integer kokyakuAfterFollowIndex;

	/**
	 * 一覧表示項目（会員番号）
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 一覧表示項目（公開会員番号）
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * 一覧表示項目（名前）
	 */
	@PageScope
	public String kyaName;

	/**
	 * 一覧表示項目（年齢）
	 */
	@PageScope
	public Integer kyaAge;

	/**
	 * 一覧表示項目（電話番号）
	 */
	@PageScope
	public String kyaTel1;

	/**
	 * 一覧表示項目（携帯電話番号）
	 */
	@PageScope
	public String kyaMTel1;

	/**
	 * 一覧表示項目（メール）
	 */
	@PageScope
	public String kyaMailAddress;

	/**
	 * 一覧表示項目（担当者）
	 */
	@PageScope
	public String haUserName;

	/**
	 * 一覧表示項目（顧客区分）
	 */
	@PageScope
	public String kyaKbn;

	/**
	 * 一覧表示項目（性別）
	 */
	@PageScope
	public String kyaSex;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit02231Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02231Index;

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
	 * 顧客一覧
	 */
	@PageScope
	public List<KokyakuDto> kokyakuAfterFollowItems;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum02231;

	/**
	 * データ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02231;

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
public Integer page02231;

/**
 * 最終ページクリックフラグ
 */
@SubapplicationScope
public Boolean clkLastFlg02231;

/**
 * 最終ページ番号
 */
@SubapplicationScope
public Integer lastPageNum02231;

/**
 * 前へクリックフラグ
 */
@SubapplicationScope
public Boolean clkPrevFlg02231;

/**
 * 次へクリックフラグ
 */
@SubapplicationScope
public Boolean clkNextFlg02231;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02231Logic hmma02231Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02231";

	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;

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
		
		//１ページのデータ件数リストの設定
		this.pageLimit02231Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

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
	 * 権限設定
	 */
	private void setAuthority(){
		this.hmma02231Flg = true;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @throws ParseException 
	 */
	private void serch(boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.hmma02231Logic.getKokyakuAfterFollowCount(this.request.getRequestedSessionId(), this.getHansokuUserDto().getCompanyCd());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		this.kokyakuAfterFollowItems = 
			this.hmma02231Logic.getKokyakuAfterFollowList(
					this.request.getRequestedSessionId(), this.getHansokuUserDto().getCompanyCd(),
					this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02231 == null ? 0 : this.page02231;
		this.clkPrevFlg = this.clkPrevFlg02231 == null ? false : this.clkPrevFlg02231;
		this.clkNextFlg = this.clkNextFlg02231 == null ? false : this.clkNextFlg02231;
		this.clkLastFlg = this.clkLastFlg02231 == null ? false : this.clkLastFlg02231;
		this.lastPageNum = this.lastPageNum02231 == null ? 0 : this.lastPageNum02231;

		this.page02231 = null;
		this.clkPrevFlg02231 = null;
		this.clkNextFlg02231 = null;
		this.clkLastFlg02231 = null;
		this.lastPageNum02231 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02231Page.class;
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
	 * 年齢null判定
	 * @return
	 */
	public boolean isNullKyaAge() {
		
		return this.kyaAge == null ? true : false;
	}
	
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02231 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02231;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit02231;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02231 = pageLimit;
	}
	
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	@Override
	protected int getIniPageLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma02230.defalt.page.limit.page.limit");
		return integerParam.intValue();
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getkokyakuAfterFollowRowStyleClass() {
		return (kokyakuAfterFollowIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * 顧客によってアイコンを変えるダイナミックプロパティ
	 * @return　srcのアイコンパス
	 */
	public String getKyaSexImgSrc() {
		
		if( HmConst.KYA_KBN_KIGYO.equals(this.kyaKbn) ) return "../../../img/hmma/icon/company.png";
		if( HmConst.SEX_MAN.equals(this.kyaSex) ) return "../../../img/hmma/icon/personal.png";
		if( HmConst.SEX_WOMAN.equals(this.kyaSex) ) return "../../../img/hmma/icon/woman.png";

		return "../../../img/hmma/icon/othersex.png";
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage022('02231','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage022('02231','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage022('02231','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage022('02231','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage022('02231','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage022('02231','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02231Form:pageLimit02231Items:" + this.pageLimit02231Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws ParseException 
	 *
	 */
	public Class doSelectPageLimit() throws IOException, ParseException {

		FormListDto formListDto =
			this.pageLimit02231Items.get( this.pageLimit02231Index );

		this.pageLimit02231 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02231Items.get( this.pageLimit02231Index );

		if( null == this.pageLimit02231 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02231 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * step1と2の矢印画像
	 * @return　
	 */
	public String getstep1to2ImgSrc() {
		
		if (this.hmma02232Flg) {
			return "../../../img/hmma/step/step_on_end.gif";
		} else {
			return "../../../img/hmma/step/step_on_off_.gif";
		}
	}
}
