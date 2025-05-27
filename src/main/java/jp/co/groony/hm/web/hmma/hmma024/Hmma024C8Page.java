/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;

/**
 * 販売済みチャージチケットインポート（項目の関連付け）
 *
 * @author ikemoto
 *
 */
public class Hmma024C8Page extends Hmma024Page{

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
	 * 項目一覧のIndex
	 */
	@PageScope
	public int receivableSelColumnIndex;
	/**
	 * 項目一覧項目（項目名）
	 */
	@PageScope
	public String itemName;
	/**
	 * 項目一覧項目（備考）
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
	 * 項目一覧項目（項目番号）
	 */
	@PageScope
	public String colNum;
	/**
	 * 項目一覧項目（データ内容）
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
	 * 項目一覧
	 */
	@PageScope
	public List<HanyouMastDto> receivableSelColumnItems;
	/**
	 * 項目で選択されたインデックス
	 */
	@PageScope
	public Integer receivableColSelIdx;
	/**
	 * 項目で取消されたインデックス
	 */
	@PageScope
	public Integer receivableColDelIdx;
	/**
	 * CSVデータで選択されたインデックス
	 */
	@PageScope
	public Integer csvSelIdx;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma024C8Logic hmma024C8Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02400";

	/**
	 * 項目との関連付けのセッションキー
	 */
	public final String RECEIVABLE_COL_LIST_KEY = "hmma024C8_receivable_col";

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

		this.receivableSelColumnItems = new ArrayList<HanyouMastDto>();
        for(HanyouMastDto hDto : (List<HanyouMastDto>) this.receivableColumnItems){
        	if (hDto.isDelflg()) {
        		this.receivableSelColumnItems.add(hDto);
        	}
        }

        //csvからデータリストを取得する。
        this.csvFPath = this.hmma024C8Logic.uploadSaleImpTmp(this.uploadedReceivableFile, getHansokuUserDto().getCompanyCd(), getHansokuUserDto().getHaUserId());
        this.receivableDataItems = this.hmma024C8Logic.getCsvData(this.csvFPath, this.encode);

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
	 * 「インポート項目の選択」画面遷移処理
	 * @return
	 */
	public Class<?> doHmma024C6() {
		return Hmma024C6Page.class;
	}

	/**
	 * 「CSVファイルのアップロード」画面遷移処理
	 * @return
	 */
	public Class<?> doHmma024C7() {
		return Hmma024C7Page.class;
	}

	/**
	 * インポート開始ボタン
	 * @return
	 */
	public Class<?> doHmma024C9() {

		//vacuum実行中チェック
		this.hmma024C8Logic.checkVacuum();

		//関連付けがなにもされていない場合はエラー
		this.colReceivableOrderList = (Integer[])this.session.getAttribute(RECEIVABLE_COL_LIST_KEY);
		if (this.colReceivableOrderList == null) {
			throw new SRuntimeException("Eapp1306");
		}

		// 必須項目の関連付けをチェックする
		for( int i = 0; i < this.receivableSelColumnItems.size(); i++ ) {
			HanyouMastDto hanyouMastDto = (HanyouMastDto) this.receivableSelColumnItems.get(i);

			if(hanyouMastDto.getItemName().equals("顧客コード")) {

				if( this.colReceivableOrderList[i] == null ) {
					throw new SRuntimeException("Eapp1306");
		        }
			}

			if(hanyouMastDto.getItemName().equals("店舗コード")) {

				if( this.colReceivableOrderList[i] == null ) {
					throw new SRuntimeException("Eapp1307");
		        }
			}

			if(hanyouMastDto.getItemName().equals("商品コード")) {

				if( this.colReceivableOrderList[i] == null ) {
					throw new SRuntimeException("Eapp1308");
		        }
			}
		}

		return Hmma024C9Page.class;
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
		//項目が選択されていない場合は終了
		if (this.receivableColSelIdx == null) {
			return;
		}
		if (this.csvSelIdx == null) {
			return;
		}

		this.colReceivableOrderList[this.receivableColSelIdx] = this.csvSelIdx;

		//選択リストをセッションに保持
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
		//項目が選択されていない場合は終了
		if (this.receivableColDelIdx == null) {
			return;
		}

		this.colReceivableOrderList[this.receivableColDelIdx] = null;

		//選択リストをセッションに保持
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

		//選択リストをセッションに保持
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
	 * 項目の選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddReceivableColOnclick() {

		String label = receivableSelColumnItems.get(receivableSelColumnIndex).getItemName();
		String value = receivableSelColumnItems.get(receivableSelColumnIndex).getItemCd();

		return "onReceivableColButton('" + value + "', '" + label + "', '" + receivableSelColumnIndex + "');";

	}

	/**
	 * 項目の取消ボタンのクリックダイナミックプロパティ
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