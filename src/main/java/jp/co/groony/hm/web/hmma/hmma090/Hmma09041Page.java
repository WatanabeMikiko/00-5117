/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.RaitenDokiGroupMappingDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 来店動機のメンテナンス
 * @author T.Anzawa
 *
 */
public class Hmma09041Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 順序（追加用）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer dspOrderForIns;
	/**
	 * 来店動機（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=25, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String raitenDokiNmForIns;

	/**
	 * 来店動機グループ（追加用）
	 */
	@PageScope
	public Integer raitenDokiGroupCdForIns;

	/**
	 * 来店動機グループリスト(追加用)
	 */
	@SubapplicationScope
	public List<FormListDto> raitenDokiGroupCdForInsItems;

	/**
	 * 分類（追加用）
	 */
	@PageScope
	@Required(target="doInsert")
	public String itemCategoryCdForIns;

	/**
	 * 分類リスト(追加用)
	 */
	@SubapplicationScope
	public List<FormListDto> itemCategoryCdForInsItems;

	/**
	 * 紹介元店舗（追加用）
	 */
	@PageScope
	public String introductionOfficeCdForIns;

	/**
	 * 紹介元店舗リスト(追加用)
	 */
	@SubapplicationScope
	public List<FormListDto> introductionOfficeCdForInsItems;

	/**
	 * 来店動機リストインデックス
	 */
	@PageScope
	public int raitenIndex;
	/**
	 * 来店動機リスト項目（来店動機ID）
	 */
	@PageScope
	public String itemCd;
	/**
	 * 来店動機リスト項目（商品名）
	 */
	@Required(target="doUpdate")
	@Length(maximum=25, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String raitenDokiNm;
	/**
	 * 来店動機リスト項目（順序）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer dspOrder;

	/**
	 * 来店動機グループ
	 */
	@PageScope
	public Integer raitenDokiGroupCd;

	/**
	 * 来店動機グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> raitenDokiGroupCdItems;

	/**
	 * 分類
	 */
	@PageScope
	@Required(target="doUpdate")
	public String itemCategoryCd;

	/**
	 * 分類リスト
	 */
	@SubapplicationScope
	public List<FormListDto> itemCategoryCdItems;

	/**
	 * 紹介元店舗
	 */
	@PageScope
	public String introductionOfficeCd;

	/**
	 * 紹介元店舗リスト
	 */
	@SubapplicationScope
	public List<FormListDto> introductionOfficeCdItems;
	/**
	 * 来店動機リスト
	 */
	@SubapplicationScope
	public List<RaitenDokiGroupMappingDto> raitenItems;

	/**
	 * 全てチェックフラグ
	 */
	@PageScope
	public boolean allChk;

	/**
	 * true Eサロン
	 */
	@PageScope
	public boolean customizeESALON = false;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09041Logic hmma09041Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09041";

	/**
	 * 分類コンボボックスの「その他」に設定する仮の値
	 */
	static final String NULL_VALUE = "NullValue";

	/**
	 * オフィスグループリスト
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	/**
	 * オフィスグループ一覧のインデックス
	 */
	public int officeIndex;

	/**
	 * オフィスコード
	 * 編集画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 来店動機必須設定
	 */
	@SubapplicationScope
	public boolean psmRaitenDouki;

	/**
	 * オフィス名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用オフィス名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit09041Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit09041Index;

	/**
	 * 一括設定用フラグ
	 */
	@SubapplicationScope
	public boolean allSetSW;

	/**
	 * ユーザグループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum09041;
	/**
	 * ユーザグループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType09041;
	/**
	 * ユーザグループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit09041;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page09041;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg09041;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum09041;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg09041;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg09041;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;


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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09041Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//１ページのデータ件数リストの設定
		this.pageLimit09041Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.posUserGrpSerch(false);

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09041Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		// 来店動機グループを取得する
		this.raitenDokiGroupCdForInsItems = hmma09041Logic.selectRaitenDokiGroup(this.getHansokuUserDto().getCompanyCd());
		this.raitenDokiGroupCdItems = hmma09041Logic.selectRaitenDokiGroup(this.getHansokuUserDto().getCompanyCd());

		if (isCustomizeRinx()) {
			// 分類コンボボックス
			this.itemCategoryCdForInsItems = createItemCategoryList();
			this.itemCategoryCdItems = createItemCategoryList();

			// 紹介元店舗コンボボックス
			this.introductionOfficeCdForInsItems = hmma09041Logic.selectIntroductionOffice(this.getHansokuUserDto().getCompanyCd());
			this.introductionOfficeCdItems = hmma09041Logic.selectIntroductionOffice(this.getHansokuUserDto().getCompanyCd());
		}

		//Eサロン
		this.customizeESALON = hmCommonLogic.isCustomizeESALON(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//来店動機の取得
		this.raitenItems = this.hmma09041Logic.selectRaitenDoki(
				this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_RAITEN_CD);

		return null;
	}

	/**
	 * 追加
	 */
	public Class<?> doInsert(){

		if (validate(this.itemCategoryCdForIns, this.introductionOfficeCdForIns)) {
			//登録（汎用マスタ）
			this.hmma09041Logic.insRaitenDoki(this);

			//入力領域のクリア
			this.dspOrderForIns = null;
			this.raitenDokiNmForIns = null;
			this.raitenDokiGroupCdForIns = null;
			this.itemCategoryCdForIns = null;
			this.introductionOfficeCdForIns = null;
		} else {
			throw new SRuntimeException("Eapp0050");
		}

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate() {

		boolean isCheckSuccess = true;
		for (RaitenDokiGroupMappingDto raiten : this.raitenItems) isCheckSuccess &= validate(raiten.getItemCategoryCd(), raiten.getIntroductionOfficeCd());

		if (isCheckSuccess) {
			//変更されている場合のみ更新
			for(RaitenDokiGroupMappingDto raiten : this.raitenItems){
				//更新
				this.hmma09041Logic.updRaitenDoki(raiten, this.getHansokuUserDto());
			}
		} else {
			throw new SRuntimeException("Eapp0050");
		}

		return null;

	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?> doDelete() {
		int ret = this.hmma09041Logic.isCanDeleteRaitenDouki(this);
		if (1 == ret) {
			throw new SRuntimeException("Eapp1939");
		}

		//削除
		this.hmma09041Logic.delRaitenDoki(this.raitenItems.get(this.raitenIndex));

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 店舗グループ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void posUserGrpSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//初期検索
		if(GrStr.isBlank(this.sortType09041)){
			//デフォルトソートは表示順の昇順
			this.sortType09041 = HmConst.SORT_OF_SORT_NO_ASC;
		}

		// 全件数取得
		this.allDataCnt =
			this.hmma09041Logic.selectPosCoGrpAllCnt( this.hansokuUserDto.getTenpoGroupNo() );

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 店舗一覧の取得（ページ単位）
		this.officeItems = this.hmma09041Logic.selectCoGrp( this );

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page09041 == null ? 0 : this.page09041;
		this.clkPrevFlg = this.clkPrevFlg09041 == null ? false : this.clkPrevFlg09041;
		this.clkNextFlg = this.clkNextFlg09041 == null ? false : this.clkNextFlg09041;
		this.clkLastFlg = this.clkLastFlg09041 == null ? false : this.clkLastFlg09041;
		this.lastPageNum = this.lastPageNum09041 == null ? 0 : this.lastPageNum09041;

		this.page09041 = null;
		this.clkPrevFlg09041 = null;
		this.clkNextFlg09041 = null;
		this.clkLastFlg09041 = null;
		this.lastPageNum09041 = null;
	}

	private boolean validate(String itemCategoryCd, String introductionOfficeCd) {
		boolean result = true;
		if ("2".equals(itemCategoryCd)) {
			result = (introductionOfficeCd != null && !"".equals(introductionOfficeCd));
		}
		return result;
	}


	/*----------------------------------------------*/
	/* ソートメソッド								*/
	/*----------------------------------------------*/

	/**
	 * 店舗名ソートボタン
	 * @return
	 */
	public Class<?> doPosUserGrpNameSort() {

		//データ検索
		this.sortType09041 = true == HmConst.SORT_OF_SORT_NO_ASC.equals( this.sortType09041 ) ? HmConst.SORT_OF_SORT_NO_DESC : HmConst.SORT_OF_SORT_NO_ASC;
		this.posUserGrpSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/**
	 * ユーザ一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class<?> doHmma09000() {

		return Hmma09000Page.class;
	}

	/**
	 * 初回来店動機必須設定画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class<?> doHmma09042() {

		if( null == this.officeItems.get( officeIndex ) ) {
			return null;
		}
		OfficeDto officeDto =
			this.officeItems.get( officeIndex );

		this.officeCd = officeDto.getOfficeCd();
		this.ofName = officeDto.getOfName();

		//店舗を選ばれた場合は、一括設定フラグをFALSEにする。
		this.allSetSW = false;

		return Hmma09042Page.class;
	}

	/**
	 * 一括設定用ポイント付与画面への遷移
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class<?> doAllSelect() {

		this.ofName = "一括設定";

		//一括設定が呼ばれた時はTRUEになる。
		this.allSetSW = true;

		return Hmma09042Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @author shimajiri;2010/07/28
	 * @return
	 */
	public String getraitenDelLinkOnclick(){
		return "linkRaitenDelRow('"+ this.raitenIndex +"');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((raitenIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * 店舗名ソートボタン▲（昇順）活性・不活性
	 * @return
	 */
	public String getPosUserGrpNameSortAscStyle(){

		return true == HmConst.SORT_OF_SORT_NO_ASC.equals(this.sortType09041) ? "display:inline;" : "display:none;";
	}

	/**
	 * 店舗名ソートボタン▼（降順）活性・不活性
	 * @return
	 */
	public String getPosUserGrpNameSortDescStyle(){

		return true == HmConst.SORT_OF_SORT_NO_DESC.equals(this.sortType09041) ? "display:inline;" : "display:none;";
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09041','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('09041','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09041','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('09041','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage090('09041','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage090('09041','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09041Form:pageLimit09041Items:" + this.pageLimit09041Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit09041Items.get( this.pageLimit09041Index );

		this.pageLimit09041 = formListDto.getValue();

		//再検索
		this.posUserGrpSerch(false);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit09041Items.get( this.pageLimit09041Index );

		if( null == this.pageLimit09041 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit09041 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma09042LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09041Form:officeItems:" + this.officeIndex + ":doHmma09042');";

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma09041Page.class;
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
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum09041 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum09041;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit09041;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit09041 = pageLimit;
	}

    public List<FormListDto> createItemCategoryList() {
    	List<FormListDto> result = new ArrayList<FormListDto>();
    	result.add(new FormListDto("自店舗紹介", "1"));
    	result.add(new FormListDto("他店舗紹介", "2"));
    	result.add(new FormListDto("その他", NULL_VALUE));
    	return result;
    }

    /**
     * 「分類」が「他店舗紹介」以外の場合、「紹介元店舗」を非活性にする（追加用）
     * @return
     */
    public boolean getIntroductionOfficeCdForInsDisabled() {
    	return !"2".equals(this.itemCategoryCdForIns);
    }

    /**
     * 「分類」が「他店舗紹介」以外の場合、「紹介元店舗」を非活性にする（明細用）
     * @return
     */
    public boolean getIntroductionOfficeCdDisabled() {
    	return !"2".equals(this.raitenItems.get(this.raitenIndex).getItemCategoryCd());
    }

    /**
     * 選択された「分類」によって「他店舗紹介」プルダウンメニューの活性状態を変更する（明細用）
     * @return
     */
    public String getItemCategoryCdOnchange() {
    	String id = "includeChildBody:hmma09041Form:raitenItems:" + this.raitenIndex + ":introductionOfficeCd";
    	return "if (this.value=='2') document.getElementById('" + id + "').disabled=false; else document.getElementById('" + id + "').disabled=true;";
    }
}
