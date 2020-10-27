/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.logic.KarteLogic;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 端末設定―店舗一覧
 * @author y.tamura:2014/08/06
 *
 */
public class Hmma090F0Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* ページ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author y.tamura:2014/08/06
	 */
	public transient Hmma090F0Logic hmma090F0Logic;

	/**
	 * 電子カルテ用共通ロジック
	 */
	public transient KarteLogic karteLogic;

	/**
	 * 画面ID
	 * @author y.tamura:2014/08/06
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090F0";
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * ログイン者所属
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public String attachName;

	/**
	 * 店舗一覧インデックス
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public int officeIndex;

	/**
	 * 店舗一覧
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	/**
	 * 店舗名
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用店舗名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * オフィスコード
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 選択店舗
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public Integer selectOffice;

	/**
	 * 所属店舗グループ有無フラグ
	 * @author y.tamura:2014/08/06
	 */
	public boolean officeFlg;

	/**
	 * ポス端末合計台数(店舗グループ)
	 * @author y.tamura:2014/08/06
	 */
	public Integer ptTgAllCnt;

	/**
	 * ポス端末合計台数(会社)
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public Integer ptAllCnt;

	/**
	 * ポス端末契約可能数
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public Integer cPosTermCnt;

	/**
	 * ポス端末台数（店舗ごと）
	 * @author y.tamura:2014/08/06
	 */
	public Integer ptCnt;

	/**
	 * 端末台数上限（店舗ごと）
	 * @author
	 */
	public Integer serviceAccount;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public Integer page090F0;

	/**
	 * 最終ページクリックフラグ
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090F0;

	/**
	 * 最終ページ番号
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public Integer lastPageNum090F0;

	/**
	 * 前へクリックフラグ
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090F0;

	/**
	 * 次へクリックフラグ
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090F0;

	/**
	 * 店舗グループ一覧画面のページ番号
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public int pageNum090F0;

	/**
	 * １ページのデータ件数リスト
	 * @author y.tamura:2014/08/06
	 */
	@PageScope
	public List<FormListDto> pageLimit090F0Items;

	/**
	 * １ページのデータ件数リストインデックス
	 * @author y.tamura:2014/08/06
	 */
	@PageScope
	public int pageLimit090F0Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 * @author y.tamura:2014/08/06
	 */
	@SubapplicationScope
	public String pageLimit090F0;

	/**
	 * １ページのデータ件数リスト value
	 * @author y.tamura:2014/08/06
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @author y.tamura:2014/08/06
	 */
	public Class<?> initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090F0Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());
		this.serch(false);

		this.isbackBtnFlg = false;

		return null;
	}

	/**
	 * @return
	 * @author y.tamura:2014/08/06
	 */
	public Class<?> prerender() {
//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();

		return null;
	}

	/**
	 *
	 * @author y.tamura:2014/08/06
	 * @param initPageFlg
	 */
	public void serch(final boolean initPageFlg) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090F0Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 表示データ取得
		this.allDataCnt = this.karteLogic.selectToOfficeCnt(this.getHansokuUserDto().getTenpoGroupNo());

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		if(this.getHansokuUserDto().getTenpoGroupNo() == null){
			this.officeFlg = false;
		}else{
			this.officeFlg = true;
			this.attachName = this.hmma090F0Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());
			this.officeItems = this.karteLogic.selectToOffice(this.getHansokuUserDto().getTenpoGroupNo(), this.dispCntFrom, this.dispCntTo);
		}
	}

	/**
	 * 表示件数選択時処理
	 * @author y.tamura:2014/08/06
	 * @return
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090F0Items.get( this.pageLimit090F0Index );

		this.pageLimit090F0 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}


	/**
	 * 自画面内ページ遷移
	 * @author y.tamura:2014/08/06
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma090F0Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 * @author y.tamura:2014/08/06
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090F0 == null ? 0 : this.page090F0;
		this.clkPrevFlg = this.clkPrevFlg090F0 == null ? false : this.clkPrevFlg090F0;
		this.clkNextFlg = this.clkNextFlg090F0 == null ? false : this.clkNextFlg090F0;
		this.clkLastFlg = this.clkLastFlg090F0 == null ? false : this.clkLastFlg090F0;
		this.lastPageNum = this.lastPageNum090F0 == null ? 0 : this.lastPageNum090F0;

		this.page090F0 = null;
		this.clkPrevFlg090F0 = null;
		this.clkNextFlg090F0 = null;
		this.clkLastFlg090F0 = null;
		this.lastPageNum090F0 = null;
	}

	/**
	 * 端末設定画面
	 * @author y.tamura:2014/08/06
	 * @return
	 */
	public Class<?> doHmma090F1() {
		OfficeDto officeDto =
			this.officeItems.get( this.officeIndex );

		this.officeCd = officeDto.getOfficeCd();
		this.ofName = officeDto.getOfName();

		return Hmma090F1Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @author y.tamura:2014/08/06
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/
	/**
	 *
	 * @author y.tamura:2014/08/06
	 */
	public String getOfficerowStyleClass(){

		return (this.officeIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "" ;
	}

	/**
	 * onclickイベント：javascliptパラメータ変更ダイナミックプロパティ
	 * @author y.tamura:2014/08/06
	 */
	public String getdoConfigurationrowOnclick(){

		return "callHmma090F0(" + this.officeIndex + ")";
	}
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @author y.tamura:2014/08/06
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090F0','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090F0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @author y.tamura:2014/08/06
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090F0Items.get( this.pageLimit090F0Index );

		if( null == this.pageLimit090F0 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090F0 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @author y.tamura:2014/08/06
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090F0Form:pageLimit090F0Items:" + this.pageLimit090F0Index + ":doSelectPageLimit');";
	}

//	/**
//	 * 登録数限界メッセージの表示
//	 * @author shimajiri;2010/12/07
//	 * @return
//	 */
//	public boolean isLimitTermCount(){
//		if(this.ptAllCnt.equals(this.cPosTermCnt)){
//			return true;
//		}
//		return false;
//	}

	/*-----------ページ遷移操作-----------*/
	/**
	 * ページ番号ゲッター
	 * @author y.tamura:2014/08/06
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum090F0 = pageNum;
	}
	/**
	 * ページ番号セッター
	 * @author y.tamura:2014/08/06
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090F0;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 * @author y.tamura:2014/08/06
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit090F0;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 * @author y.tamura:2014/08/06
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090F0 = pageLimit;
	}

}
