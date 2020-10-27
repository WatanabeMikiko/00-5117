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

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 売上インポート（項目選択）
 * @author hamada
 *
 */
public class Hmma01788Page extends Hmma017Page{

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

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 売上項目一覧のIndex
	 */
	@PageScope
	public int salesDetailColumnIndex;
	/**
	 * 売上明細項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> salesDetailColumnItems;

	/**
	 * 売上項目一覧項目（選択チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 項目一覧項目（項目名）
	 */
	@PageScope
	public String itemName;
	/**
	 * 売上項目一覧項目（備考）
	 */
	@PageScope
	public String haNote;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 売上項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> salesColumnItems;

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
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01764";

	/**
	 * 画面ロジック
	 */
	public transient Hmma01788Logic hmma01788Logic;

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
		if (this.hmma01788Logic.chkAuthorityPassword(salesImportAuth) == false) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01788Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//売上項目の設定
		if (this.salesDetailColumnItems == null) {
    		List<FormListDto>fList = this.hmCommonLogic.getFormList(null, HmConst.HCD_SALES_DETAIL_COLUMN);
    		this.salesDetailColumnItems = new ArrayList<HanyouMastDto>();
            for(FormListDto fDto : (List<FormListDto>) fList){
            	int idx = fDto.getLabel().indexOf("^");
            	HanyouMastDto hDto = new HanyouMastDto();
            	hDto.setItemCd(fDto.getValue());
            	hDto.setItemName(fDto.getLabel());
            	hDto.setHaNote("");
            	if (idx > 0) {
            		String buf1 = fDto.getLabel().substring(0, idx);
            		String buf2 = fDto.getLabel().substring(idx+1, fDto.getLabel().length());
            		hDto.setItemName(buf1);
            		hDto.setHaNote(buf2);
            	}
            	this.salesDetailColumnItems.add(hDto);
            }
		}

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
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01788() {

		// 一覧画面に遷移
		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01787() {

		// 一覧画面に遷移
		return Hmma01787Page.class;
	}

	/**
	 * 次へボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01789() {

       	HanyouMastDto hDto;
		//店舗コードは必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(0);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(0, hDto);

		//端末IDは必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(1);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(1, hDto);

		//レシート番号は必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(2);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(2, hDto);

		//売上明細Noは必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(3);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(3, hDto);

		//数量は必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(4);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(4, hDto);

		//売上時商品価格は必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(5);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(5, hDto);

		//売上時ポイント区分は必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(11);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(11, hDto);

		//割引額（商品割引）は必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(15);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(15, hDto);

		//クーポン割引額は必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(16);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(16, hDto);

		//クーポン割引数量は必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(17);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(17, hDto);

		//商品IDは必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(18);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(18, hDto);

		//売上時商品合計金額は必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(19);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(19, hDto);

		//商品グループは必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(20);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(20, hDto);

		//売上営業日は必須なため選択する
       	hDto = (HanyouMastDto)this.salesDetailColumnItems.get(22);
       	hDto.setDelflg(true);
       	this.salesDetailColumnItems.set(22, hDto);

		//項目設定画面に遷移
		return Hmma01789Page.class;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSaleDetailColrowStyleClass() {
		return (salesDetailColumnIndex + 1) % 2 == 0 ? "altCellNormal" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
