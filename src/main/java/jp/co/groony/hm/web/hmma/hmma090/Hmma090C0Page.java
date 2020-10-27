/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.PosSystemManageDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 新規客簡易登録設定
 * @author M.Kayahara
 *
 */
public class Hmma090C0Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit090C0Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit090C0Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090C0;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090C0;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090C0;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090C0;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090C0;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090C0;

	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090C0;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗インデックス
	 */
	@PageScope
	public int posSystemManageIndex;
	
	/**
	 * 店舗リスト（表示用）
	 */
	@PageScope
	public List<PosSystemManageDto> posSystemManageItems;
	
	/**
	 * 店舗リストIndex（表示用）
	 */
	@PageScope
	public int tempoGroupDisplayIndex;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 削除猶予期間選択リスト
	 */
	@SubapplicationScope
	public List<FormListDto> psmSimpleKyaDelGracePeriodKbnItems;

	/**
	 * 削除猶予期間選択リスト
	 */
	@SubapplicationScope
	@Required
	public String psmSimpleKyaDelGracePeriodKbn;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090C0Logic hmma090C0Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090C0";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}
		
		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090C0Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		
		//権限設定
		this.setAuthority();

		//職種リスト取得
		psmSimpleKyaDelGracePeriodKbnItems = this.hmma090C0Logic.getDelGracePeriodKbnList();

		// 表示用検索を実行
		search(false);

		return null;
	}

	/**
	 * 表示データ検索処理
	 * @return
	 */
	public void search(final boolean initPageFlg) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090C0Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		Integer companyCd =  this.getHansokuUserDto().getCompanyCd();

		// 全件取得
		this.allDataCnt = hmma090C0Logic.getTotalTenpoCount( companyCd );

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		
		// 表示データ取得
		this.posSystemManageItems = hmma090C0Logic.selectToPosSystemManage(this);
		
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma090C0Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090C0 == null ? 0 : this.page090C0;
		this.clkPrevFlg = this.clkPrevFlg090C0 == null ? false : this.clkPrevFlg090C0;
		this.clkNextFlg = this.clkNextFlg090C0 == null ? false : this.clkNextFlg090C0;
		this.clkLastFlg = this.clkLastFlg090C0 == null ? false : this.clkLastFlg090C0;
		this.lastPageNum = this.lastPageNum090C0 == null ? 0 : this.lastPageNum090C0;

		this.page090C0 = null;
		this.clkPrevFlg090C0 = null;
		this.clkNextFlg090C0 = null;
		this.clkLastFlg090C0 = null;
		this.lastPageNum090C0 = null;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090C0','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090C0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090C0Items.get( this.pageLimit090C0Index );

		if( null == this.pageLimit090C0 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090C0 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090C0Items.get( this.pageLimit090C0Index );

		this.pageLimit090C0 = formListDto.getValue();

		//再検索
		this.search(false);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090C0Form:pageLimit090C0Items:" + this.pageLimit090C0Index + ":doSelectPageLimit');";
	}

	/**
	 * 色変え
	 */
	public String getPosSystemManageRowStyleClass(){
		return (this.posSystemManageIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}
	
	/**
	 *
	 * @return
	 */
	public Class doUpdate() {
		this.hmma090C0Logic.update(this);
		FacesMessageUtil.addInfoMessage("Iapp1936");
		return null;
	}
	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum090C0 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090C0;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit090C0;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090C0 = pageLimit;
	}

}
