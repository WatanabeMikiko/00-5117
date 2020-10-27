/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 商品インポート（項目選択） ページクラス
 * @author ootsubo
 *
 */
public class Hmma02404Page extends Hmma024Page{

/*----------------------------------------------*/
/* 他画面の項目保持変数							*/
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

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 商品項目一覧のIndex
	 */
	@PageScope
	public int goodsColumnIndex;
	/**
	 * 商品項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> goodsColumnItems;
	/**
	 * 商品項目一覧 項目（選択チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 商品項目一覧 項目（項目名）
	 */
	@PageScope
	public String itemName;
	/**
	 * 商品項目一覧 項目（備考）
	 */
	@PageScope
	public String haNote;

	/**
	 * チェックボックスダミー
	 */
	@PageScope
	public String dummyChk;

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02404";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * initialize
	 * 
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

		//商品項目の設定
		if (this.goodsColumnItems == null) {
    		List<FormListDto>fList = this.hmCommonLogic.getFormList(null, HmConst.HCD_GOODS_COLUMN);
    		this.goodsColumnItems = new ArrayList<HanyouMastDto>();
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
            	
            	this.goodsColumnItems.add(hDto);
            }
		}

		return null;
	}

	/**
	 * prerender
	 * 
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
	 * [次のステップへ]ボタン
	 * 
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="goodsColumnItems,encode,importType,"+TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02490() {

       	HanyouMastDto hanyouMastDto;
       	
		//商品区分は必須なため選択する
       	hanyouMastDto = (HanyouMastDto)this.goodsColumnItems.get(0);
       	hanyouMastDto.setDelflg(true);
       	this.goodsColumnItems.set(0, hanyouMastDto);
		//商品名は必須なため選択する
       	hanyouMastDto = (HanyouMastDto)this.goodsColumnItems.get(1);
       	hanyouMastDto.setDelflg(true);
       	this.goodsColumnItems.set(1, hanyouMastDto);
		//商品グループIDは必須なため選択する
       	hanyouMastDto = (HanyouMastDto)this.goodsColumnItems.get(3);
       	hanyouMastDto.setDelflg(true);
       	this.goodsColumnItems.set(3, hanyouMastDto);
       	//商品金額は必須なため選択する
       	hanyouMastDto = (HanyouMastDto)this.goodsColumnItems.get(4);
       	hanyouMastDto.setDelflg(true);
       	this.goodsColumnItems.set(4, hanyouMastDto);
		//帳票区分は必須なため選択する
       	hanyouMastDto = (HanyouMastDto)this.goodsColumnItems.get(5);
       	hanyouMastDto.setDelflg(true);
       	this.goodsColumnItems.set(5, hanyouMastDto);
       	//LiveMembersへの表示は必須なため選択する
       	hanyouMastDto = (HanyouMastDto)this.goodsColumnItems.get(7);
       	hanyouMastDto.setDelflg(true);
       	this.goodsColumnItems.set(7, hanyouMastDto);

		//項目設定画面に遷移
		return Hmma02490Page.class;
	}

	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsColrowStyleClass() {
		return (goodsColumnIndex + 1) % 2 == 0 ? "altCellNormal" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
