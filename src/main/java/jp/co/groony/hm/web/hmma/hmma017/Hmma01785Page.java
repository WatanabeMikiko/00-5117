/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrStr;

/**
 * 顧客インポート（項目の関れ付け）
 * @author ikemoto
 *
 */
public class Hmma01785Page extends Hmma017Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 文字コード
	 */
	@SubapplicationScope
	public String encode;

	/**
	 * インポートタイプ
	 */
	@SubapplicationScope
	public String importType;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile uploadedFile;

	/**
	 * 顧客項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> kyaColumnItems;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客項目一覧のIndex
	 */
	@PageScope
	public int kyaSelColumnIndex;
	/**
	 * 顧客項目一覧
	 */
	@PageScope
	public List<HanyouMastDto> kyaSelColumnItems;
	/**
	 * 顧客項目一覧項目（項目名）
	 */
	@PageScope
	public String itemName;
	/**
	 * 顧客項目一覧項目（備考）
	 */
	@PageScope
	public String haNote;

	/**
	 * データファイル項目一覧のIndex
	 */
	@PageScope
	public int kyaDataIndex;
	/**
	 * データファイル一覧
	 */
	@PageScope
	public List<FormListDto> kyaDataItems;
	/**
	 * データファイル一覧項目（項目番号）
	 */
	@PageScope
	public String value;
	/**
	 * データファイル一覧項目（データ内容）
	 */
	@PageScope
	public String label;

	/**
	 * 顧客項目一覧項目（項目番号）
	 */
	@PageScope
	public String colNum;
	/**
	 * 顧客項目一覧項目（データ内容）
	 */
	@PageScope
	public String colLab;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * csv保存先ファイル名
	 */
	@SubapplicationScope
	public String csvFPath;

	/**
	 * csvファイル項目対応付け
	 */
	@SubapplicationScope
	public Integer[] colOrderList;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客項目で選択されたインデックス
	 */
	@PageScope
	public Integer kyaColSelIdx;
	/**
	 * 顧客項目で取消されたインデックス
	 */
	@PageScope
	public Integer kyaColDelIdx;
	/**
	 * CSVデータで選択されたインデックス
	 */
	@PageScope
	public Integer csvSelIdx;

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01785Logic hmma01785Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01764";

	/**
	 * 顧客項目との関連付けのセッションキー
	 */
	public static final String KOKYAKU_COL_LIST_KEY = "hmma01785_kokyaku_col";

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

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		//権限設定
		this.setAuthority();

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01785Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//１ページのデータ件数リスト（プルダウン）の設定
		this.kyaSelColumnItems = new ArrayList<HanyouMastDto>();
        for(HanyouMastDto hDto : (List<HanyouMastDto>) this.kyaColumnItems){
        	if (hDto.isDelflg()) {
        		this.kyaSelColumnItems.add(hDto);
        	}
        }

        //csvからデータリストを取得する。
        this.csvFPath = this.hmma01785Logic.uploadKyaImpTmp(this.uploadedFile, getHansokuUserDto().getCompanyCd(), getHansokuUserDto().getHaUserId());
        this.kyaDataItems = this.hmma01785Logic.getCsvData(this.csvFPath, this.encode);
        //GrFile.del(this.csvFPath);

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma01785Page.KOKYAKU_COL_LIST_KEY, null);

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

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

		this.colOrderList = (Integer[])this.session.getAttribute(Hmma01785Page.KOKYAKU_COL_LIST_KEY);
		if (this.colOrderList != null) {
    		for (int i = 0; i < this.kyaSelColumnItems.size(); i++) {
    			if (colOrderList[i] != null) {
    				FormListDto fDto = this.kyaDataItems.get(colOrderList[i]);
    				HanyouMastDto hDto = this.kyaSelColumnItems.get(i);
    				hDto.setColLab("　" + fDto.getLabel());
    				hDto.setColNum(fDto.getValue());
    			} else {
    				HanyouMastDto hDto = this.kyaSelColumnItems.get(i);
    				hDto.setColLab(null);
    				hDto.setColNum(null);
    			}
    		}
		}

		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01700() {

		// 一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kyaColumnItems,encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01785() {
		return null;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kyaColumnItems,encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01784() {

		//項目設定画面に遷移
		return Hmma01784Page.class;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kyaColumnItems,encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01783() {

		//項目設定画面に遷移
		return Hmma01783Page.class;
	}

	/**
	 * インポート開始ボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kyaColumnItems,encode,importType,uploadedFile,colOrderList,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01764() {

		//vacuum実行中チェック
		this.hmma01785Logic.checkVacuum();

		//関連付けがなにもされていない場合はエラー
		this.colOrderList = (Integer[])this.session.getAttribute(Hmma01785Page.KOKYAKU_COL_LIST_KEY);
		if (this.colOrderList == null) {
			throw new SRuntimeException("Eapp117a");
		}
		//顧客コードが関連付けられていない場合はエラー
		if (this.colOrderList[0] == null) {
			throw new SRuntimeException("Eapp117e");
		}
		//顧客区分が関連付けられていない場合はエラー
		if (this.colOrderList[1] == null) {
			throw new SRuntimeException("Eapp117a");
		}
		//顧客名またはメールアドレスが関連付けられていない場合はエラー
		boolean refFlg = false;
		Integer mailAddIdx = null;
//		Integer kyaIdx = null;
		Integer kyasIdx = null;
		Integer kyamIdx = null;
        for(int i = 0; i < this.kyaSelColumnItems.size(); i++){
        	HanyouMastDto hDto = (HanyouMastDto) this.kyaSelColumnItems.get(i);
        	if (hDto.getItemName().equals("メールアドレス")) {
        		mailAddIdx = i;
        	}
        	/*
        	if (hDto.getItemName().equals("顧客名")) {
        		kyaIdx = i;
        	}
        	*/
        	if (hDto.getItemName().equals("顧客名（姓）")) {
        		kyasIdx = i;
        	}
        	if (hDto.getItemName().equals("顧客名（名）")) {
        		kyamIdx = i;
        	}
        }
        if (mailAddIdx != null && this.colOrderList[mailAddIdx] != null) {
        	refFlg = true;
        }
        if (kyasIdx != null && this.colOrderList[kyasIdx] != null) {
        	refFlg = true;
        }
        if (kyamIdx != null && this.colOrderList[kyamIdx] != null) {
        	refFlg = true;
        }
        /*
        if (kyaIdx != null && kyasIdx != null && kyamIdx != null
        		&& this.colOrderList[kyaIdx] != null && this.colOrderList[kyasIdx] != null && this.colOrderList[kyamIdx] != null) {
        	refFlg = true;
        }
        */

		if (!refFlg) {
			throw new SRuntimeException("Eapp117b");
		}

		return Hmma01764Page.class;
	}

	/**
	 * CSVデータの選択ボタン押下処理
	 * @return
	 */
	public void ajaxSelCsvData() {

		this.colOrderList = (Integer[])this.session.getAttribute(Hmma01785Page.KOKYAKU_COL_LIST_KEY);
		if (this.colOrderList == null) {
			this.colOrderList = new Integer[100];
		}
		//顧客項目が選択されていない場合は終了
		if (this.kyaColSelIdx == null) {
			return;
		}
		if (this.csvSelIdx == null) {
			return;
		}

		this.colOrderList[this.kyaColSelIdx] = this.csvSelIdx;

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma01785Page.KOKYAKU_COL_LIST_KEY, this.colOrderList);

		return;
	}

	/**
	 * 顧客項目の取消ボタン押下処理
	 * @return
	 */
	public void ajaxCancelKyaCol() {

		this.colOrderList = (Integer[])this.session.getAttribute(Hmma01785Page.KOKYAKU_COL_LIST_KEY);
		//設定リストがなければ終了
		if (this.colOrderList == null) {
			return;
		}
		//顧客項目が選択されていない場合は終了
		if (this.kyaColDelIdx == null) {
			return;
		}

		this.colOrderList[this.kyaColDelIdx] = null;

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma01785Page.KOKYAKU_COL_LIST_KEY, this.colOrderList);

		return;
	}

	/**
	 * CSVの並び順で自動設定
	 * @return
	 */
	public Class<?> doAutoSet() {


		this.colOrderList = (Integer[])this.session.getAttribute(Hmma01785Page.KOKYAKU_COL_LIST_KEY);
		if (this.colOrderList == null) {
			this.colOrderList = new Integer[100];
		}

        for(int i = 0; i < this.kyaDataItems.size(); i++){

        	if (this.kyaSelColumnItems != null && this.kyaSelColumnItems.size() > i) {
        		HanyouMastDto hanDto = this.kyaSelColumnItems.get(i);
        		FormListDto fDto = this.kyaDataItems.get(i);
        		hanDto.setColNum(fDto.getValue());
        		hanDto.setColLab(fDto.getLabel());
        	}
        	if (i >= this.colOrderList.length) {
        		break;
        	}
        	this.colOrderList[i] = i;
        }

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma01785Page.KOKYAKU_COL_LIST_KEY, this.colOrderList);

		return null;
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKyaColrowStyleClass() {
		return (kyaSelColumnIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKyaDatrowStyleClass() {
		return (kyaDataIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 顧客項目の選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddKyaColOnclick() {

		String label = kyaSelColumnItems.get(kyaSelColumnIndex).getItemName();
		String value = kyaSelColumnItems.get(kyaSelColumnIndex).getItemCd();

		return "onKyaColButton('" + value + "', '" + label + "', '" + kyaSelColumnIndex + "');";

	}

	/**
	 * 顧客項目の取消ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoDelKyaColOnclick() {

		String label = kyaSelColumnItems.get(kyaSelColumnIndex).getItemName();
		String value = kyaSelColumnItems.get(kyaSelColumnIndex).getItemCd();

		return "onKyaColButtonDel('" + value + "', '" + label + "', '" + kyaSelColumnIndex + "');";
	}

	/**
	 * CSVデータの選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddDataOnclick() {

		String label = kyaDataItems.get(kyaDataIndex).getLabel();
		String value = kyaDataItems.get(kyaDataIndex).getValue();

		return "onDataButton('" + value + "', '" + label + "', '" + kyaDataIndex + "');";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
