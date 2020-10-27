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
public class Hmma0178APage extends Hmma017Page{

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
	public int salesSelColumnIndex;
	/**
	 * 顧客項目一覧
	 */
	@PageScope
	public List<HanyouMastDto> salesSelColumnItems;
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
	public int salesDataIndex;
	/**
	 * データファイル一覧
	 */
	@PageScope
	public List<FormListDto> salesDataItems;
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
	public Integer saleColSelIdx;
	/**
	 * 顧客項目で取消されたインデックス
	 */
	@PageScope
	public Integer saleColDelIdx;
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
	public transient Hmma0178ALogic hmma0178ALogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01764";

	/**
	 * 顧客項目との関連付けのセッションキー
	 */
	public static final String SALES_COL_LIST_KEY = "hmma01790_sales_col";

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
		if (this.hmma0178ALogic.chkAuthorityPassword(salesImportAuth) == false) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma0178ALogic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//１ページのデータ件数リスト（プルダウン）の設定
		this.salesSelColumnItems = new ArrayList<HanyouMastDto>();
        for(HanyouMastDto hDto : (List<HanyouMastDto>) this.salesColumnItems){
        	if (hDto.isDelflg()) {
        		this.salesSelColumnItems.add(hDto);
        	}
        }

        //csvからデータリストを取得する。
        this.csvFPath = this.hmma0178ALogic.uploadSaleImpTmp(this.uploadedSalesFile, getHansokuUserDto().getCompanyCd(), getHansokuUserDto().getHaUserId());
        this.salesDataItems = this.hmma0178ALogic.getCsvData(this.csvFPath, this.encode);
        //GrFile.del(this.csvFPath);

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma0178APage.SALES_COL_LIST_KEY, null);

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

		this.colSalesOrderList = (Integer[])this.session.getAttribute(Hmma0178APage.SALES_COL_LIST_KEY);
		if (this.colSalesOrderList != null) {
    		for (int i = 0; i < this.salesSelColumnItems.size(); i++) {
    			if (colSalesOrderList[i] != null) {
    				FormListDto fDto = this.salesDataItems.get(colSalesOrderList[i]);
    				HanyouMastDto hDto = this.salesSelColumnItems.get(i);
    				hDto.setColLab("　" + fDto.getLabel());
    				hDto.setColNum(fDto.getValue());
    			} else {
    				HanyouMastDto hDto = this.salesSelColumnItems.get(i);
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
	public Class doHmma0178A() {
		return null;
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
	public Class doHmma0178B() {
		//関連付けがなにもされていない場合はエラー
		this.colSalesOrderList = (Integer[])this.session.getAttribute(Hmma0178APage.SALES_COL_LIST_KEY);
		if (this.colSalesOrderList == null) {
			throw new SRuntimeException("店舗コードが関連付けられていません。");
		}
		//店舗コードが関連付けられていない場合はエラー
		if (this.colSalesOrderList[0] == null) {
			throw new SRuntimeException("店舗コードが関連付けられていません。");
		}
		//端末IDが関連付けられていない場合はエラー
		if (this.colSalesOrderList[1] == null) {
			throw new SRuntimeException("端末IDが関連付けられていません。");
		}
		//レシート番号が関連付けられていない場合はエラー
		if (this.colSalesOrderList[2] == null) {
			throw new SRuntimeException("レシート番号が関連付けられていません。");
		}
		//売上日時が関連付けられていない場合はエラー
		if (this.colSalesOrderList[3] == null) {
			throw new SRuntimeException("売上日時が関連付けられていません。");
		}
		//会員NOが関連付けられていない場合はエラー
		if (this.colSalesOrderList[5] == null) {
			throw new SRuntimeException("会員NOが関連付けられていません。");
		}
		//来店人数が関連付けられていない場合はエラー
		if (this.colSalesOrderList[6] == null) {
			throw new SRuntimeException("来店人数が関連付けられていません。");
		}
		//セール適応フラグが関連付けられていない場合はエラー
		if (this.colSalesOrderList[7] == null) {
			throw new SRuntimeException("セール適応フラグが関連付けられていません。");
		}
		//担当者IDが関連付けられていない場合はエラー
		if (this.colSalesOrderList[8] == null) {
			throw new SRuntimeException("担当者IDが関連付けられていません。");
		}
		//売上時消費税率が関連付けられていない場合はエラー
		if (this.colSalesOrderList[9] == null) {
			throw new SRuntimeException("売上時消費税率が関連付けられていません。");
		}
		//売上小計（セールタイムセール後）が関連付けられていない場合はエラー
		if (this.colSalesOrderList[10] == null) {
			throw new SRuntimeException("売上小計（セール・タイムセール後）が関連付けられていません。");
		}
		//預かり金（現金）が関連付けられていない場合はエラー
		if (this.colSalesOrderList[14] == null) {
			throw new SRuntimeException("預かり金（現金）が関連付けられていません。");
		}
		//預かり金（クレジット）が関連付けられていない場合はエラー
		if (this.colSalesOrderList[15] == null) {
			throw new SRuntimeException("預かり金（クレジット）が関連付けられていません。");
		}
		//預かり金（金券）が関連付けられていない場合はエラー
		if (this.colSalesOrderList[16] == null) {
			throw new SRuntimeException("預かり金（金券）が関連付けられていません。");
		}
		//利用ポイントが関連付けられていない場合はエラー
		if (this.colSalesOrderList[17] == null) {
			throw new SRuntimeException("利用ポイントが関連付けられていません。");
		}
		//売上合計が関連付けられていない場合はエラー
		if (this.colSalesOrderList[18] == null) {
			throw new SRuntimeException("売上合計が関連付けられていません。");
		}
		//おつりが関連付けられていない場合はエラー
		if (this.colSalesOrderList[19] == null) {
			throw new SRuntimeException("おつりが関連付けられていません。");
		}
		//今回発生ポイントが関連付けられていない場合はエラー
		if (this.colSalesOrderList[20] == null) {
			throw new SRuntimeException("今回発生ポイントが関連付けられていません。");
		}
		//売上時累計ポイントが関連付けられていない場合はエラー
		if (this.colSalesOrderList[21] == null) {
			throw new SRuntimeException("売上時累計ポイントが関連付けられていません。");
		}
		//返品伝票区分が関連付けられていない場合はエラー
		if (this.colSalesOrderList[22] == null) {
			throw new SRuntimeException("返品伝票区分が関連付けられていません。");
		} else {
			//返品元レシート番号が関連付けられていない場合はエラー
			if (this.colSalesOrderList[23] == null) {
				throw new SRuntimeException("返品元レシート番号が関連付けられていません。");
			}
			//返品元店舗コードが関連付けられていない場合はエラー
			if (this.colSalesOrderList[35] == null) {
				throw new SRuntimeException("返品元店舗コードが関連付けられていません。");
			}
			//返品元端末IDが関連付けられていない場合はエラー
			if (this.colSalesOrderList[36] == null) {
				throw new SRuntimeException("返品元端末IDが関連付けられていません。");
			}
			//返品営業日が関連付けられていない場合はエラー
			if (this.colSalesOrderList[45] == null) {
				throw new SRuntimeException("返品営業日が関連付けられていません。");
			}
		}
		//売上時ポイントシステム有効が関連付けられていない場合はエラー
		if (this.colSalesOrderList[24] == null) {
			throw new SRuntimeException("売上時ポイントシステム有効が関連付けられていません。");
		} else {
			//売上時ポイント対象が関連付けられていない場合はエラー
			if (this.colSalesOrderList[25] == null) {
				throw new SRuntimeException("売上時ポイント対象が関連付けられていません。");
			}
			//売上時ポイント付与単価が関連付けられていない場合はエラー
			if (this.colSalesOrderList[26] == null) {
				throw new SRuntimeException("売上時ポイント付与単価が関連付けられていません。");
			}
			//売上時ポイント付与単価％が関連付けられていない場合はエラー
			if (this.colSalesOrderList[27] == null) {
				throw new SRuntimeException("売上時ポイント付与単価％が関連付けられていません。");
			}

			//売上時ポイント付与が関連付けられていない場合はエラー
			if (this.colSalesOrderList[28] == null) {
				throw new SRuntimeException("売上時ポイント付与が関連付けられていません。");
			}

			//売上時ポイント付与現金区分が関連付けられていない場合はエラー
			if (this.colSalesOrderList[29] == null) {
				throw new SRuntimeException("売上時ポイント付与現金区分が関連付けられていません。");
			}
			//売上時ポイント付与クレジット区分が関連付けられていない場合はエラー
			if (this.colSalesOrderList[30] == null) {
				throw new SRuntimeException("売上時ポイント付与クレジット区分が関連付けられていません。");
			}
			//売上時ポイント付与金券区分が関連付けられていない場合はエラー
			if (this.colSalesOrderList[31] == null) {
				throw new SRuntimeException("売上時ポイント付与金券区分が関連付けられていません。");
			}
			//売上時ポイント付与金券区分が関連付けられていない場合はエラー
			if (this.colSalesOrderList[32] == null) {
				throw new SRuntimeException("売上時ポイント付与金券区分が関連付けられていません。");
			}
			//売上時ポイント付与割引区分が関連付けられていない場合はエラー
			if (this.colSalesOrderList[33] == null) {
				throw new SRuntimeException("売上時ポイント付与割引区分が関連付けられていません。");
			}
			//売上時ポイント付与クーポン区分が関連付けられていない場合はエラー
			if (this.colSalesOrderList[34] == null) {
				throw new SRuntimeException("売上時ポイント付与クーポン区分が関連付けられていません。");
			}
		}
		//割引額（会計割引）が関連付けられていない場合はエラー
		if (this.colSalesOrderList[37] == null) {
			throw new SRuntimeException("割引額（会計割引）が関連付けられていません。");
		}
		//クーポン割引額が関連付けられていない場合はエラー
		if (this.colSalesOrderList[38] == null) {
			throw new SRuntimeException("クーポン割引額が関連付けられていません。");
		}
		//売上小計（商品別割引後）が関連付けられていない場合はエラー
		if (this.colSalesOrderList[39] == null) {
			throw new SRuntimeException("売上小計（商品別割引後）が関連付けられていません。");
		}
		//担当顧客コードが関連付けられていない場合はエラー
		if (this.colSalesOrderList[40] == null) {
			throw new SRuntimeException("担当顧客コードが関連付けられていません。");
		}
		//売上営業日が関連付けられていない場合はエラー
		if (this.colSalesOrderList[41] == null) {
			throw new SRuntimeException("売上営業日が関連付けられていません。");
		}
		//組番号が関連付けられていない場合はエラー
		if (this.colSalesOrderList[42] == null) {
			throw new SRuntimeException("組番号が関連付けられていません。");
		}
		//売上小計（セール・タイムセール・割引前）が関連付けられていない場合はエラー
		if (this.colSalesOrderList[44] == null) {
			throw new SRuntimeException("売上小計（セール・タイムセール・割引前）が関連付けられていません。");
		}
		//売上時金券お釣り区分が関連付けられていない場合はエラー
		if (this.colSalesOrderList[46] == null) {
			throw new SRuntimeException("売上時金券お釣り区分が関連付けられていません。");
		}
		return Hmma0178BPage.class;
	}

	/**
	 * CSVデータの選択ボタン押下処理
	 * @return
	 */
	public void ajaxSelCsvData() {

		this.colSalesOrderList = (Integer[])this.session.getAttribute(Hmma0178APage.SALES_COL_LIST_KEY);
		if (this.colSalesOrderList == null) {
			this.colSalesOrderList = new Integer[100];
		}
		//顧客項目が選択されていない場合は終了
		if (this.saleColSelIdx == null) {
			return;
		}
		if (this.csvSelIdx == null) {
			return;
		}

		this.colSalesOrderList[this.saleColSelIdx] = this.csvSelIdx;

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma0178APage.SALES_COL_LIST_KEY, this.colSalesOrderList);

		return;
	}

	/**
	 * 顧客項目の取消ボタン押下処理
	 * @return
	 */
	public void ajaxCancelSaleCol() {

		this.colSalesOrderList = (Integer[])this.session.getAttribute(Hmma0178APage.SALES_COL_LIST_KEY);
		//設定リストがなければ終了
		if (this.colSalesOrderList == null) {
			return;
		}
		//顧客項目が選択されていない場合は終了
		if (this.saleColDelIdx == null) {
			return;
		}

		this.colSalesOrderList[this.saleColDelIdx] = null;

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma0178APage.SALES_COL_LIST_KEY, this.colSalesOrderList);

		return;
	}

	/**
	 * CSVの並び順で自動設定
	 * @return
	 */
	public Class doAutoSet() {


		this.colSalesOrderList = (Integer[])this.session.getAttribute(Hmma0178APage.SALES_COL_LIST_KEY);
		if (this.colSalesOrderList == null) {
			this.colSalesOrderList = new Integer[100];
		}

        for(int i = 0; i < this.salesDataItems.size(); i++){

        	if (this.salesSelColumnItems != null && this.salesSelColumnItems.size() > i) {
        		HanyouMastDto hanDto = this.salesSelColumnItems.get(i);
        		FormListDto fDto = this.salesDataItems.get(i);
        		hanDto.setColNum(fDto.getValue());
        		hanDto.setColLab(fDto.getLabel());
        	}
        	if (i >= this.colSalesOrderList.length) {
        		break;
        	}
        	this.colSalesOrderList[i] = i;
        }

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma0178APage.SALES_COL_LIST_KEY, this.colSalesOrderList);

		return null;
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSaleColrowStyleClass() {
		return (salesSelColumnIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSaleDatrowStyleClass() {
		return (salesDataIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 顧客項目の選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddSaleColOnclick() {

		String label = salesSelColumnItems.get(salesSelColumnIndex).getItemName();
		String value = salesSelColumnItems.get(salesSelColumnIndex).getItemCd();

		return "onSaleColButton('" + value + "', '" + label + "', '" + salesSelColumnIndex + "');";

	}

	/**
	 * 顧客項目の取消ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoDelSaleColOnclick() {

		String label = salesSelColumnItems.get(salesSelColumnIndex).getItemName();
		String value = salesSelColumnItems.get(salesSelColumnIndex).getItemCd();

		return "onSaleColButtonDel('" + value + "', '" + label + "', '" + salesSelColumnIndex + "');";
	}

	/**
	 * CSVデータの選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddDataOnclick() {

		String label = salesDataItems.get(salesDataIndex).getLabel();
		String value = salesDataItems.get(salesDataIndex).getValue();

		return "onDataButton('" + value + "', '" + label + "', '" + salesDataIndex + "');";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
