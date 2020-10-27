package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 書面設定 店舗一覧
 * @author shirokawa
 */
public class Hmma090J0Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090J0Logic hmma090J0Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090J0";
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * ログイン者所属
	 */
	@SubapplicationScope
	public String attachName;

	/**
	 * 店舗一覧インデックス
	 */
	@SubapplicationScope
	public int officeIndex;

	/**
	 * 店舗一覧
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	/**
	 * 店舗名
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
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 選択店舗
	 */
	@SubapplicationScope
	public Integer selectOffice;

	/**
	 * 所属店舗グループ有無フラグ
	 */
	public boolean officeFlg;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090J0;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090J0;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090J0;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090J0;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090J0;

	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090J0;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit090J0Items;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit090J0Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090J0;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception{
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
			this.hmma090J0Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.serch(false);

		this.isbackBtnFlg = false;
		// 店舗が1店舗しかないとき
		if(this.allDataCnt == 1){
			this.selectOffice = this.officeItems.get(this.officeIndex).getOfficeCd();
			this.isbackBtnFlg = true;
			return Hmma090J1Page.class;
		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma090J0Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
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
	 * @param initPageFlg
	 */
	public void serch(final boolean initPageFlg) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090J0Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		List<OfficeDto> officeCnt;

		// 表示データ取得
		officeCnt =
			this.hmma090J0Logic.selectToOfficeCnt(this);

		//全件数取得
		if (officeCnt != null) {
			this.allDataCnt = officeCnt.size();
		} else {
			this.allDataCnt = 0;
		}

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		if(this.getHansokuUserDto().getTenpoGroupNo() == null){
			this.officeFlg = false;
		}else{
			this.officeFlg = true;
			this.attachName = this.hmma090J0Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());
			this.officeItems = this.hmma090J0Logic.selectToOffice(this);
		}
		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090J0Items.get( this.pageLimit090J0Index );

		this.pageLimit090J0 = formListDto.getValue();

		//再検索
		this.serch(false);

		return null;
	}


	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma090J0Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090J0 == null ? 0 : this.page090J0;
		this.clkPrevFlg = this.clkPrevFlg090J0 == null ? false : this.clkPrevFlg090J0;
		this.clkNextFlg = this.clkNextFlg090J0 == null ? false : this.clkNextFlg090J0;
		this.clkLastFlg = this.clkLastFlg090J0 == null ? false : this.clkLastFlg090J0;
		this.lastPageNum = this.lastPageNum090J0 == null ? 0 : this.lastPageNum090J0;

		this.page090J0 = null;
		this.clkPrevFlg090J0 = null;
		this.clkNextFlg090J0 = null;
		this.clkLastFlg090J0 = null;
		this.lastPageNum090J0 = null;
	}

	/**
	 *
	 * @return
	 */
	public Class doAllConfiguration() {
		this.selectOffice = null;
		return Hmma090J1Page.class;
	}
	/**
	 *
	 * @return
	 */
	public Class doConfiguration() {
		this.selectOffice = this.officeItems.get(this.officeIndex).getOfficeCd();
		return Hmma090J1Page.class;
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
	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/

	public String getOfficerowStyleClass(){

		return (this.officeIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "" ;
	}

	/**
	 * onclickイベント：javascliptパラメータ変更ダイナミックプロパティ
	 */
	public String getdoConfigurationrowOnclick(){

		return "linkSubmit('includeChildBody:hmma090J0Form:officeItems:" + Integer.valueOf(this.officeIndex).toString() + ":doConfiguration');";
	}
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090J0','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090J0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090J0Items.get( this.pageLimit090J0Index );

		if( null == this.pageLimit090J0 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090J0 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090J0Form:pageLimit090J0Items:" + this.pageLimit090J0Index + ":doSelectPageLimit');";
	}
	/*-----------ページ遷移操作-----------*/
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum090J0 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090J0;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit090J0;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090J0 = pageLimit;
	}

}
