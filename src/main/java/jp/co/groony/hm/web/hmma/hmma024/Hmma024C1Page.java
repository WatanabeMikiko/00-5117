/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 販売済みコースチケットインポート（項目選択）
 * @author ikemoto
 *
 */
public class Hmma024C1Page extends Hmma024Page{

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

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 項目一覧のIndex
	 */
	@PageScope
	public int receivableColumnIndex;
	/**
	 * 項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> receivableColumnItems;
	/**
	 * 項目一覧項目（選択チェック）
	 */
	@PageScope
	public boolean delflg;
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
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * csvファイル項目対応付け
	 */
	@SubapplicationScope
	public Integer[] colReceivableOrderList;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	protected static final String PAGE_ID = "hmma_hmma024_hmma02400";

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

		//項目の設定
		if (this.receivableColumnItems == null || GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma02474.html" )) {
    		List<FormListDto>fList = this.hmCommonLogic.getFormList(null, HmConst.HCD_SALES_COURSE_TICKETS_COLUMN);
    		this.receivableColumnItems = new ArrayList<HanyouMastDto>();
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
            	this.receivableColumnItems.add(hDto);
            }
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

		return null;
	}

	/**
	 * 次へボタン
	 * @return
	 */
	public Class<?> doHmma024C2() {

       	HanyouMastDto hDto;
		//顧客コードは必須なため選択する
       	hDto = (HanyouMastDto)this.receivableColumnItems.get(0);
       	hDto.setDelflg(true);
       	this.receivableColumnItems.set(0, hDto);

       	//商品コードは必須なため選択する
       	hDto = (HanyouMastDto)this.receivableColumnItems.get(1);
       	hDto.setDelflg(true);
       	this.receivableColumnItems.set(1, hDto);

       	//店舗コードは必須なため選択する
       	hDto = (HanyouMastDto)this.receivableColumnItems.get(2);
       	hDto.setDelflg(true);
       	this.receivableColumnItems.set(2, hDto);

		//項目設定画面に遷移
		return Hmma024C2Page.class;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getReceivableColrowStyleClass() {
		return (receivableColumnIndex + 1) % 2 == 0 ? "altCellNormal" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}