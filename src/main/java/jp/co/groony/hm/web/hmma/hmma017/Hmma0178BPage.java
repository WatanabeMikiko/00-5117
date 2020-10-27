/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 売上インポート（項目の関連付け）
 * @author hamada
 *
 */
public class Hmma0178BPage extends Hmma017Page{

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
	public UploadedFile uploadedSalesFile;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile uploadedDetailFile;

	/**
	 * 売上明細項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> salesColumnItems;

	/**
	 * 売上項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> salesDetailColumnItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客項目一覧のIndex
	 */
	@PageScope
	public int salesDetailSelColumnIndex;
	/**
	 * 顧客項目一覧
	 */
	@PageScope
	public List<HanyouMastDto> salesDetailSelColumnItems;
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
	public int salesDetailDataIndex;
	/**
	 * データファイル一覧
	 */
	@PageScope
	public List<FormListDto> salesDetailDataItems;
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
	public Integer[] colSalesOrderList;

	/**
	 * csvファイル項目対応付け
	 */
	@SubapplicationScope
	public Integer[] colDetailOrderList;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客項目で選択されたインデックス
	 */
	@PageScope
	public Integer salesDetailColSelIdx;
	/**
	 * 顧客項目で取消されたインデックス
	 */
	@PageScope
	public Integer salesDetailColDelIdx;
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
	public transient Hmma0178BLogic hmma0178BLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01764";

	/**
	 * 顧客項目との関連付けのセッションキー
	 */
	public static final String SALES_COL_LIST_KEY = "hmma01791_sales_col";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		if (this.salesImportAuth == null) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}
		if (this.hmma0178BLogic.chkAuthorityPassword(salesImportAuth) == false) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma0178BLogic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//１ページのデータ件数リスト（プルダウン）の設定
		this.salesDetailSelColumnItems = new ArrayList<HanyouMastDto>();
        for(HanyouMastDto hDto : (List<HanyouMastDto>) this.salesDetailColumnItems){
        	if (hDto.isDelflg()) {
        		this.salesDetailSelColumnItems.add(hDto);
        	}
        }

        //csvからデータリストを取得する。
        this.csvFPath = this.hmma0178BLogic.uploadSaleImpTmp(this.uploadedDetailFile, getHansokuUserDto().getCompanyCd(), getHansokuUserDto().getHaUserId());
        this.salesDetailDataItems = this.hmma0178BLogic.getCsvData(this.csvFPath, this.encode);
        //GrFile.del(this.csvFPath);

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma0178BPage.SALES_COL_LIST_KEY, null);

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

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
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		this.colDetailOrderList = (Integer[])this.session.getAttribute(Hmma0178BPage.SALES_COL_LIST_KEY);
		if (this.colDetailOrderList != null) {
    		for (int i = 0; i < this.salesDetailSelColumnItems.size(); i++) {
    			if (colDetailOrderList[i] != null) {
    				FormListDto fDto = this.salesDetailDataItems.get(colDetailOrderList[i]);
    				HanyouMastDto hDto = this.salesDetailSelColumnItems.get(i);
    				hDto.setColLab("　" + fDto.getLabel());
    				hDto.setColNum(fDto.getValue());
    			} else {
    				HanyouMastDto hDto = this.salesDetailSelColumnItems.get(i);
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
	public Class doHmma01700() {

		// 一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma0178B() {
		return null;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma0178A() {

		//項目設定画面に遷移
		return Hmma0178APage.class;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01789() {

		//項目設定画面に遷移
		return Hmma01789Page.class;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01788() {

		//項目設定画面に遷移
		return Hmma01788Page.class;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01787() {

		//項目設定画面に遷移
		return Hmma01787Page.class;
	}


	/**
	 * インポート開始ボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma0178C() {

		//関連付けがなにもされていない場合はエラー
		this.colDetailOrderList = (Integer[])this.session.getAttribute(Hmma0178BPage.SALES_COL_LIST_KEY);
		if (this.colDetailOrderList == null) {
			throw new SRuntimeException("店舗コードが関連付けられていません。");
		}
		//店舗コードが関連付けられていない場合はエラー
		if (this.colDetailOrderList[0] == null) {
			throw new SRuntimeException("店舗コードが関連付けられていません。");
		}
		//端末IDが関連付けられていない場合はエラー
		if (this.colDetailOrderList[1] == null) {
			throw new SRuntimeException("端末IDが関連付けられていません。");
		}
		//レシート番号が関連付けられていない場合はエラー
		if (this.colDetailOrderList[2] == null) {
			throw new SRuntimeException("レシート番号が関連付けられていません。");
		}
		//売上明細NOが関連付けられていない場合はエラー
		if (this.colDetailOrderList[3] == null) {
			throw new SRuntimeException("売上明細NOが関連付けられていません。");
		}
		//数量が関連付けられていない場合はエラー
		if (this.colDetailOrderList[4] == null) {
			throw new SRuntimeException("数量が関連付けられていません。");
		}
		//売上時商品価格が関連付けられていない場合はエラー
		if (this.colDetailOrderList[5] == null) {
			throw new SRuntimeException("売上時商品価格が関連付けられていません。");
		}
		//割引区分が関連付けられていて円割引、％割引が関連付けられていないとエラー
		if (this.colDetailOrderList[6] != null) {
			//円割引が関連付けられていない場合はエラー
			if (this.colDetailOrderList[7] == null) {
				throw new SRuntimeException("円割引が関連付けられていません。");
			}
			//％割引が関連付けられていない場合はエラー
			if (this.colDetailOrderList[8] == null) {
				throw new SRuntimeException("％割引が関連付けられていません。");
			}
		}
		//売上時ポイント区分が関連付けられていない場合はエラー
		if (this.colDetailOrderList[11] == null) {
			throw new SRuntimeException("売上時ポイント区分が関連付けられていません。");
		}
		//割引額（商品割引）が関連付けられていない場合はエラー
		if (this.colDetailOrderList[15] == null) {
			throw new SRuntimeException("割引額（商品割引）が関連付けられていません。");
		}
		//クーポン割引額が関連付けられていない場合はエラー
		if (this.colDetailOrderList[16] == null) {
			throw new SRuntimeException("クーポン割引額が関連付けられていません。");
		}
		//クーポン割引数量が関連付けられていない場合はエラー
		if (this.colDetailOrderList[17] == null) {
			throw new SRuntimeException("クーポン割引数量が関連付けられていません。");
		}
		//商品IDが関連付けられていない場合はエラー
		if (this.colDetailOrderList[18] == null) {
			throw new SRuntimeException("商品IDが関連付けられていません。");
		}
		//売上時商品合計金額が関連付けられていない場合はエラー
		if (this.colDetailOrderList[19] == null) {
			throw new SRuntimeException("売上時商品合計金額が関連付けられていません。");
		}
		//商品グループが関連付けられていない場合はエラー
		if (this.colDetailOrderList[20] == null) {
			throw new SRuntimeException("商品グループが関連付けられていません。");
		}
		//売上営業日が関連付けられていない場合はエラー
		if (this.colDetailOrderList[22] == null) {
			throw new SRuntimeException("売上営業日が関連付けられていません。");
		}

		return Hmma0178CPage.class;
	}

	/**
	 * CSVデータの選択ボタン押下処理
	 * @return
	 */
	public void ajaxSelCsvData() {

		this.colDetailOrderList = (Integer[])this.session.getAttribute(Hmma0178BPage.SALES_COL_LIST_KEY);
		if (this.colDetailOrderList == null) {
			this.colDetailOrderList = new Integer[100];
		}
		//顧客項目が選択されていない場合は終了
		if (this.salesDetailColSelIdx == null) {
			return;
		}
		if (this.csvSelIdx == null) {
			return;
		}

		this.colDetailOrderList[this.salesDetailColSelIdx] = this.csvSelIdx;

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma0178BPage.SALES_COL_LIST_KEY, this.colDetailOrderList);

		return;
	}

	/**
	 * 顧客項目の取消ボタン押下処理
	 * @return
	 */
	public void ajaxCancelSaleCol() {

		this.colDetailOrderList = (Integer[])this.session.getAttribute(Hmma0178BPage.SALES_COL_LIST_KEY);
		//設定リストがなければ終了
		if (this.colDetailOrderList == null) {
			return;
		}
		//顧客項目が選択されていない場合は終了
		if (this.salesDetailColDelIdx == null) {
			return;
		}

		this.colDetailOrderList[this.salesDetailColDelIdx] = null;

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma0178BPage.SALES_COL_LIST_KEY, this.colDetailOrderList);

		return;
	}

	/**
	 * CSVの並び順で自動設定
	 * @return
	 */
	public Class doAutoSet() {


		this.colDetailOrderList = (Integer[])this.session.getAttribute(Hmma0178BPage.SALES_COL_LIST_KEY);
		if (this.colDetailOrderList == null) {
			this.colDetailOrderList = new Integer[100];
		}

        for(int i = 0; i < this.salesDetailDataItems.size(); i++){

        	if (this.salesDetailSelColumnItems != null && this.salesDetailSelColumnItems.size() > i) {
        		HanyouMastDto hanDto = this.salesDetailSelColumnItems.get(i);
        		FormListDto fDto = this.salesDetailDataItems.get(i);
        		hanDto.setColNum(fDto.getValue());
        		hanDto.setColLab(fDto.getLabel());
        	}
        	if (i >= this.colDetailOrderList.length) {
        		break;
        	}
        	this.colDetailOrderList[i] = i;
        }

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma0178BPage.SALES_COL_LIST_KEY, this.colDetailOrderList);

		return null;
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSalesDetailColrowStyleClass() {
		return (salesDetailSelColumnIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSalesDetailDatrowStyleClass() {
		return (salesDetailDataIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 顧客項目の選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddSalesDetailColOnclick() {

		String label = salesDetailSelColumnItems.get(salesDetailSelColumnIndex).getItemName();
		String value = salesDetailSelColumnItems.get(salesDetailSelColumnIndex).getItemCd();

		return "onSalesDetailColButton('" + value + "', '" + label + "', '" + salesDetailSelColumnIndex + "');";

	}

	/**
	 * 顧客項目の取消ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoDelSalesDetailColOnclick() {

		String label = salesDetailSelColumnItems.get(salesDetailSelColumnIndex).getItemName();
		String value = salesDetailSelColumnItems.get(salesDetailSelColumnIndex).getItemCd();

		return "onSalesDetailColButtonDel('" + value + "', '" + label + "', '" + salesDetailSelColumnIndex + "');";
	}

	/**
	 * CSVデータの選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddDataOnclick() {

		String label = salesDetailDataItems.get(salesDetailDataIndex).getLabel();
		String value = salesDetailDataItems.get(salesDetailDataIndex).getValue();

		return "onDataButton('" + value + "', '" + label + "', '" + salesDetailDataIndex + "');";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
