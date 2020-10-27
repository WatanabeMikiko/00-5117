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

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 売掛金インポート（項目選択）
 * @author k.watabe
 *
 */
public class Hmma017C1Page extends Hmma017Page{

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
	 * 売掛金項目一覧のIndex
	 */
	@PageScope
	public int receivableColumnIndex;
	/**
	 * 売掛金項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> receivableColumnItems;
	/**
	 * 売掛金項目一覧項目（選択チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 項目一覧項目（項目名）
	 */
	@PageScope
	public String itemName;
	/**
	 * 売掛金項目一覧項目（備考）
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
	private static final String PAGE_ID = "hmma_hmma017_hmma017C1";

	/**
	 * 画面ロジック
	 */
	public transient Hmma017C1Logic hmma017C1Logic;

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
		this.doPosUseFlg = this.hmma017C1Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//売掛金項目の設定
		if (this.receivableColumnItems == null) {
    		List<FormListDto>fList = this.hmCommonLogic.getFormList(null, HmConst.HCD_RECEIVABLE_COLUMN);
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
	 * 次へボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="receivableColumnItems,encode,uploadedReceivableFile,colReceivableOrderList,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017C2() {

       	HanyouMastDto hDto;
		//店舗コードは必須なため選択する
       	hDto = (HanyouMastDto)this.receivableColumnItems.get(0);
       	hDto.setDelflg(true);
       	this.receivableColumnItems.set(0, hDto);

       	//会員番号は必須なため選択する
       	hDto = (HanyouMastDto)this.receivableColumnItems.get(1);
       	hDto.setDelflg(true);
       	this.receivableColumnItems.set(1, hDto);

       	//商品コードは必須なため選択する
       	hDto = (HanyouMastDto)this.receivableColumnItems.get(2);
       	hDto.setDelflg(true);
       	this.receivableColumnItems.set(2, hDto);

       	//購入金額は必須なため選択する
       	hDto = (HanyouMastDto)this.receivableColumnItems.get(3);
       	hDto.setDelflg(true);
       	this.receivableColumnItems.set(3, hDto);

       	//売掛残金は必須なため選択する
       	hDto = (HanyouMastDto)this.receivableColumnItems.get(4);
       	hDto.setDelflg(true);
       	this.receivableColumnItems.set(4, hDto);

		//項目設定画面に遷移
		return Hmma017C2Page.class;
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