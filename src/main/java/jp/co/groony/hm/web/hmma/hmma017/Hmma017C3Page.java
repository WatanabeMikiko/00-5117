/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02100Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021E1Page;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 売掛金インポート（項目の関連付け）
 *
 * @author k.watabe
 *
 */
public class Hmma017C3Page extends Hmma017Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 文字コード
	 */
	@SubapplicationScope
	public String encode;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile uploadedReceivableFile;

	/**
	 * 売掛金項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> receivableColumnItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 売掛金項目一覧のIndex
	 */
	@PageScope
	public int receivableSelColumnIndex;
	/**
	 * 売掛金項目一覧項目（項目名）
	 */
	@PageScope
	public String itemName;
	/**
	 * 売掛金項目一覧項目（備考）
	 */
	@PageScope
	public String haNote;

	/**
	 * データファイル項目一覧のIndex
	 */
	@PageScope
	public int receivableDataIndex;
	/**
	 * データファイル一覧
	 */
	@PageScope
	public List<FormListDto> receivableDataItems;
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
	 * 売掛金項目一覧項目（項目番号）
	 */
	@PageScope
	public String colNum;
	/**
	 * 売掛金項目一覧項目（データ内容）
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
	public Integer[] colReceivableOrderList;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 売掛金項目一覧
	 */
	@PageScope
	public List<HanyouMastDto> receivableSelColumnItems;
	/**
	 * 売掛金項目で選択されたインデックス
	 */
	@PageScope
	public Integer receivableColSelIdx;
	/**
	 * 売掛金項目で取消されたインデックス
	 */
	@PageScope
	public Integer receivableColDelIdx;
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
	public transient Hmma017C3Logic hmma017C3Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma017C3";

	/**
	 * 売掛金項目との関連付けのセッションキー
	 */
	public final String RECEIVABLE_COL_LIST_KEY = "hmma017C3_receivable_col";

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

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma017C3Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//１ページのデータ件数リスト（プルダウン）の設定
		this.receivableSelColumnItems = new ArrayList<HanyouMastDto>();
        for(HanyouMastDto hDto : (List<HanyouMastDto>) this.receivableColumnItems){
        	if (hDto.isDelflg()) {
        		this.receivableSelColumnItems.add(hDto);
        	}
        }

        //csvからデータリストを取得する。
        this.csvFPath = this.hmma017C3Logic.uploadSaleImpTmp(this.uploadedReceivableFile, getHansokuUserDto().getCompanyCd(), getHansokuUserDto().getHaUserId());
        this.receivableDataItems = this.hmma017C3Logic.getCsvData(this.csvFPath, this.encode);

		//選択売掛金リストをセッションに保持
		this.session.setAttribute(this.RECEIVABLE_COL_LIST_KEY, null);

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

		this.colReceivableOrderList = (Integer[])this.session.getAttribute(this.RECEIVABLE_COL_LIST_KEY);
		if (this.colReceivableOrderList != null) {
    		for (int i = 0; i < this.receivableSelColumnItems.size(); i++) {
    			if (colReceivableOrderList[i] != null) {
    				FormListDto fDto = this.receivableDataItems.get(colReceivableOrderList[i]);
    				HanyouMastDto hDto = this.receivableSelColumnItems.get(i);
    				hDto.setColLab("　" + fDto.getLabel());
    				hDto.setColNum(fDto.getValue());
    			} else {
    				HanyouMastDto hDto = this.receivableSelColumnItems.get(i);
    				hDto.setColLab(null);
    				hDto.setColNum(null);
    			}
    		}
		}

		return null;
	}

	/**
	 * 売上管理Top
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02100(){
		return Hmma02100Page.class;
	}

	/**
	 * クレジットカード消込画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021E1() {
		return Hmma021E1Page.class;
	}

	/**
	 * 「インポート項目の選択」画面遷移処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="receivableColumnItems,encode,uploadedReceivableFile,colReceivableOrderList,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017C1() {
		return Hmma017C1Page.class;
	}

	/**
	 * 「CSVファイルのアップロード」画面遷移処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="receivableColumnItems,encode,uploadedReceivableFile,colReceivableOrderList,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017C2() {
		return Hmma017C2Page.class;
	}

	/**
	 * 「CSVファイルのアップロード」画面遷移処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="receivableColumnItems,encode,uploadedReceivableFile,colReceivableOrderList,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017C3() {
		return null;
	}

	/**
	 * インポート開始ボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="receivableColumnItems,encode,uploadedReceivableFile,colReceivableOrderList,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017C4() {
		//関連付けがなにもされていない場合はエラー
		this.colReceivableOrderList = (Integer[])this.session.getAttribute(this.RECEIVABLE_COL_LIST_KEY);
		if (this.colReceivableOrderList == null) {
			throw new SRuntimeException("店舗コードが関連付けられていません。");
		}
		//店舗コードが関連付けられていない場合はエラー
		if (this.colReceivableOrderList[0] == null) {
			throw new SRuntimeException("店舗コードが関連付けられていません。");
		}
		//顧客コードが関連付けられていない場合はエラー
		if (this.colReceivableOrderList[1] == null) {
			throw new SRuntimeException("顧客コードが関連付けられていません。");
		}
		//商品コードが関連付けられていない場合はエラー
		if (this.colReceivableOrderList[2] == null) {
			throw new SRuntimeException("商品コードが関連付けられていません。");
		}
		//購入金額が関連付けられていない場合はエラー
		if (this.colReceivableOrderList[3] == null) {
			throw new SRuntimeException("購入金額が関連付けられていません。");
		}
		//売掛残金が関連付けられていない場合はエラー
		if (this.colReceivableOrderList[4] == null) {
			throw new SRuntimeException("売掛残金が関連付けられていません。");
		}
		int idx = 0;
		for (HanyouMastDto hmDto: this.receivableSelColumnItems) {
			//購入日が関連付けられていない場合はエラー
			if ("購入日".equals(hmDto.getItemName()) && this.colReceivableOrderList[idx] == null) {
				throw new SRuntimeException("購入日が関連付けられていません。");
			}
			//契約担当コードが関連付けられていない場合はエラー
			if ("契約担当コード".equals(hmDto.getItemName()) && this.colReceivableOrderList[idx] == null) {
				throw new SRuntimeException("契約担当コードが関連付けられていません。");
			}
			idx++;
		}
		return Hmma017C4Page.class;
	}

	/**
	 * CSVデータの選択ボタン押下処理
	 * @return
	 */
	public void ajaxSelCsvData() {

		this.colReceivableOrderList = (Integer[])this.session.getAttribute(this.RECEIVABLE_COL_LIST_KEY);
		if (this.colReceivableOrderList == null) {
			this.colReceivableOrderList = new Integer[100];
		}
		//売掛金項目が選択されていない場合は終了
		if (this.receivableColSelIdx == null) {
			return;
		}
		if (this.csvSelIdx == null) {
			return;
		}

		this.colReceivableOrderList[this.receivableColSelIdx] = this.csvSelIdx;

		//選択売掛金リストをセッションに保持
		this.session.setAttribute(this.RECEIVABLE_COL_LIST_KEY, this.colReceivableOrderList);

		return;
	}

	/**
	 * 売掛金項目の取消ボタン押下処理
	 * @return
	 */
	public void ajaxCancelReceivableCol() {

		this.colReceivableOrderList = (Integer[])this.session.getAttribute(this.RECEIVABLE_COL_LIST_KEY);
		//設定リストがなければ終了
		if (this.colReceivableOrderList == null) {
			return;
		}
		//売掛金項目が選択されていない場合は終了
		if (this.receivableColDelIdx == null) {
			return;
		}

		this.colReceivableOrderList[this.receivableColDelIdx] = null;

		//選択売掛金リストをセッションに保持
		this.session.setAttribute(this.RECEIVABLE_COL_LIST_KEY, this.colReceivableOrderList);

		return;
	}

	/**
	 * CSVの並び順で自動設定
	 * @return
	 */
	public Class<?> doAutoSet() {


		this.colReceivableOrderList = (Integer[])this.session.getAttribute(this.RECEIVABLE_COL_LIST_KEY);
		if (this.colReceivableOrderList == null) {
			this.colReceivableOrderList = new Integer[100];
		}

        for(int i = 0; i < this.receivableDataItems.size(); i++){

        	if (this.receivableSelColumnItems != null && this.receivableSelColumnItems.size() > i) {
        		HanyouMastDto hanDto = this.receivableSelColumnItems.get(i);
        		FormListDto fDto = this.receivableDataItems.get(i);
        		hanDto.setColNum(fDto.getValue());
        		hanDto.setColLab(fDto.getLabel());
        	}
        	if (i >= this.colReceivableOrderList.length) {
        		break;
        	}
        	this.colReceivableOrderList[i] = i;
        }

		//選択売掛金リストをセッションに保持
		this.session.setAttribute(this.RECEIVABLE_COL_LIST_KEY, this.colReceivableOrderList);

		return null;
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getReceivableColrowStyleClass() {
		return (receivableSelColumnIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getReceivableDatrowStyleClass() {
		return (receivableDataIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 売掛金項目の選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddReceivableColOnclick() {

		String label = receivableSelColumnItems.get(receivableSelColumnIndex).getItemName();
		String value = receivableSelColumnItems.get(receivableSelColumnIndex).getItemCd();

		return "onReceivableColButton('" + value + "', '" + label + "', '" + receivableSelColumnIndex + "');";

	}

	/**
	 * 売掛金項目の取消ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoDelReceivableColOnclick() {

		String label = receivableSelColumnItems.get(receivableSelColumnIndex).getItemName();
		String value = receivableSelColumnItems.get(receivableSelColumnIndex).getItemCd();

		return "onReceivableColButtonDel('" + value + "', '" + label + "', '" + receivableSelColumnIndex + "');";
	}

	/**
	 * CSVデータの選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddDataOnclick() {

		String label = receivableDataItems.get(receivableDataIndex).getLabel();
		String value = receivableDataItems.get(receivableDataIndex).getValue();

		return "onDataButton('" + value + "', '" + label + "', '" + receivableDataIndex + "');";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}