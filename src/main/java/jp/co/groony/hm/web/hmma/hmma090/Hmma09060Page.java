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

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 端末設定―店舗一覧
 * @author shimajiri:2010/12/03
 *
 */
public class Hmma09060Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* ページ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri:2010/12/03
	 */
	public transient Hmma09060Logic hmma09060Logic;
	/**
	 * 画面ID
	 * @author shimajiri:2010/12/03
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09060";
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * ログイン者所属
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public String attachName;

	/**
	 * 店舗一覧インデックス
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public int officeIndex;

	/**
	 * 店舗一覧
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	/**
	 * 店舗名
	 * @author shimajiri:2010/12/03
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
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 選択店舗
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Integer selectOffice;

	/**
	 * 所属店舗グループ有無フラグ
	 * @author shimajiri:2010/12/03
	 */
	public boolean officeFlg;
	
	/**
	 * ポス端末合計台数(店舗グループ)
	 * @author shimajiri:2010/12/03
	 */
	public Integer ptTgAllCnt;

	/**
	 * ポス端末合計台数(会社)
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Integer ptAllCnt;
	
	/**
	 * ポス端末契約可能数
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Integer cPosTermCnt;
	
	/**
	 * ポス端末台数（店舗ごと）
	 * @author shimajiri:2010/12/03
	 */
	public Integer ptCnt;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Integer page09060;

	/**
	 * 最終ページクリックフラグ
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Boolean clkLastFlg09060;

	/**
	 * 最終ページ番号
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Integer lastPageNum09060;

	/**
	 * 前へクリックフラグ
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg09060;

	/**
	 * 次へクリックフラグ
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Boolean clkNextFlg09060;

	/**
	 * 店舗グループ一覧画面のページ番号
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public int pageNum09060;

	/**
	 * １ページのデータ件数リスト
	 * @author shimajiri:2010/12/03
	 */
	@PageScope
	public List<FormListDto> pageLimit09060Items;

	/**
	 * １ページのデータ件数リストインデックス
	 * @author shimajiri:2010/12/03
	 */
	@PageScope
	public int pageLimit09060Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public String pageLimit09060;

	/**
	 * １ページのデータ件数リスト value
	 * @author shimajiri:2010/12/03
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @author shimajiri:2010/12/03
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
			this.hmma09060Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());
		this.serch(false);
		
		this.isbackBtnFlg = false;
		// 店舗が1店舗しかないとき
		if(this.allDataCnt == 1){
			this.selectOffice = this.officeItems.get(0).getOfficeCd();
			this.isbackBtnFlg = true;
			return Hmma09061Page.class;
		}
		
		return null;
	}

	/**
	 * @return
	 * @author shimajiri:2010/12/03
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
	 * @author shimajiri:2010/12/03
	 * @param initPageFlg
	 */
	public void serch(final boolean initPageFlg) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit09060Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		List<OfficeDto> officeCnt;

		// 表示データ取得
		officeCnt =
			this.hmma09060Logic.selectToOfficeCnt(this);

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
			this.attachName = this.hmma09060Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());
			this.officeItems = this.hmma09060Logic.selectToOffice(this);
		}
		// ポス端末合計台数（店舗グループ）
		this.ptTgAllCnt = this.hmma09060Logic.getAllPtCnt(this.getHansokuUserDto().getTenpoGroupNo());
		// ポス端末合計台数（会社）
		this.ptAllCnt = this.hmma09060Logic.getCAllPtCnt(this.getHansokuUserDto().getCompanyCd());
		// ポス端末契約可能台数
		this.cPosTermCnt = this.hmma09060Logic.getCPosTermCnt(this.getHansokuUserDto().getCompanyCd());

	}

	/**
	 * 表示件数選択時処理
	 * @author shimajiri:2010/12/03
	 * @return
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit09060Items.get( this.pageLimit09060Index );

		this.pageLimit09060 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}


	/**
	 * 自画面内ページ遷移
	 * @author shimajiri:2010/12/03
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma09060Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 * @author shimajiri:2010/12/03
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page09060 == null ? 0 : this.page09060;
		this.clkPrevFlg = this.clkPrevFlg09060 == null ? false : this.clkPrevFlg09060;
		this.clkNextFlg = this.clkNextFlg09060 == null ? false : this.clkNextFlg09060;
		this.clkLastFlg = this.clkLastFlg09060 == null ? false : this.clkLastFlg09060;
		this.lastPageNum = this.lastPageNum09060 == null ? 0 : this.lastPageNum09060;

		this.page09060 = null;
		this.clkPrevFlg09060 = null;
		this.clkNextFlg09060 = null;
		this.clkLastFlg09060 = null;
		this.lastPageNum09060 = null;
	}

	/**
	 * 端末設定画面
	 * @author shimajiri:2010/12/03
	 * @return
	 */
	public Class doHmma09061() {
		OfficeDto officeDto =
			this.officeItems.get( this.officeIndex );

		this.officeCd = officeDto.getOfficeCd();
		this.ofName = officeDto.getOfName();

		return Hmma09061Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @author shimajiri:2010/12/03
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
	 * @author shimajiri:2010/12/03
	 */
	public String getOfficerowStyleClass(){

		return (this.officeIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "" ;
	}

	/**
	 * onclickイベント：javascliptパラメータ変更ダイナミックプロパティ
	 * @author shimajiri:2010/12/03
	 */
	public String getdoConfigurationrowOnclick(){

		return "callHmma09060(" + this.officeIndex + ")";
	}
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @author shimajiri:2010/12/03
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09060','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('09060','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @author shimajiri:2010/12/03
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit09060Items.get( this.pageLimit09060Index );

		if( null == this.pageLimit09060 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit09060 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @author shimajiri:2010/12/03
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09060Form:pageLimit09060Items:" + this.pageLimit09060Index + ":doSelectPageLimit');";
	}

	/**
	 * 登録数限界メッセージの表示
	 * @author shimajiri;2010/12/07
	 * @return
	 */
	public boolean isLimitTermCount(){
		if(this.ptAllCnt.equals(this.cPosTermCnt)){
			return true;
		}
		return false;
	}

	/*-----------ページ遷移操作-----------*/
	/**
	 * ページ番号ゲッター
	 * @author shimajiri:2010/12/03
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum09060 = pageNum;
	}
	/**
	 * ページ番号セッター
	 * @author shimajiri:2010/12/03
	 */
    @Override
	public int getPageNum(){
		return this.pageNum09060;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 * @author shimajiri:2010/12/03
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit09060;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 * @author shimajiri:2010/12/03
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit09060 = pageLimit;
	}

}
