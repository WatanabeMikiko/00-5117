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
public class Hmma01787Page extends Hmma017Page{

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
	public int salesColumnIndex;
	/**
	 * 売上項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> salesColumnItems;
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
	 * 売上明細項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> salesDetailColumnItems;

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
	public transient Hmma01787Logic hmma01787Logic;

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
		if (this.hmma01787Logic.chkAuthorityPassword(salesImportAuth) == false) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01787Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//売上項目の設定
		if (this.salesColumnItems == null) {
    		List<FormListDto>fList = this.hmCommonLogic.getFormList(null, HmConst.HCD_SALES_COLUMN);
    		this.salesColumnItems = new ArrayList<HanyouMastDto>();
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
            	this.salesColumnItems.add(hDto);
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
	public Class doHmma01787() {

		// 一覧画面に遷移
		return null;
	}

	/**
	 * 次へボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01788() {

       	HanyouMastDto hDto;
		//店舗コードは必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(0);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(0, hDto);

       	//端末IDは必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(1);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(1, hDto);

       	//レシート番号は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(2);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(2, hDto);

       	//売上日時は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(3);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(3, hDto);

       	//会員NOは必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(5);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(5, hDto);

       	//来店人数は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(6);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(6, hDto);

       	//セール適応フラグは必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(7);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(7, hDto);

       	//担当者IDは必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(8);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(8, hDto);

       	//売上時消費税率は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(9);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(9, hDto);

       	//売上小計（セールタイムセール後）は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(10);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(10, hDto);

       	//預かり金（現金）は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(14);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(14, hDto);

       	//預かり金（クレジット）は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(15);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(15, hDto);

       	//預かり金（金券）は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(16);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(16, hDto);

       	//利用ポイントは必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(17);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(17, hDto);

       	//売上合計は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(18);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(18, hDto);

       	//おつりは必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(19);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(19, hDto);

       	//今回発生ポイントは必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(20);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(20, hDto);

       	//売上時累計ポイントは必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(21);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(21, hDto);

       	//返品伝票区分は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(22);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(22, hDto);

       	//売上時ポイントシステム有効は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(24);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(24, hDto);

       	//割引額（会計割引）は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(37);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(37, hDto);

       	//クーポン割引額は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(38);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(38, hDto);

       	//売上小計（商品別割引後）は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(39);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(39, hDto);

       	//顧客担当コードは必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(40);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(40, hDto);

       	//売上営業日は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(41);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(41, hDto);

       	//組番号は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(42);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(42, hDto);

       	//売上小計は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(44);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(44, hDto);

       	//売上時金券お釣り区分は必須なため選択する
       	hDto = (HanyouMastDto)this.salesColumnItems.get(46);
       	hDto.setDelflg(true);
       	this.salesColumnItems.set(46, hDto);

		//項目設定画面に遷移
		return Hmma01788Page.class;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSaleColrowStyleClass() {
		return (salesColumnIndex + 1) % 2 == 0 ? "altCellNormal" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
