package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CHanyouMastDto;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 月間領収書設定
 * @author h.takahashi
 */
public class Hmma090L1Page extends Hmma090Page {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * レシート印字内容区分
	 */
	@PageScope
	public String receiptDetailKbn;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 領収書区分名称一覧
	 */
	@SubapplicationScope
	public List<CHanyouMastDto> receiptKbnNameItems;

	/**
	 * 領収書区分名称一覧 インデックス
	 */
	@PageScope
	public Integer receiptKbnNameIndex;

	/**
	 * アイテムコード
	 */
	@PageScope
	public Integer itemCd;

	/**
	 * アイテム名
	 */
	@Required(target="doUpdate")
	@Length(maximum=10)
	@PageScope
	public String itemName;



/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090L1Logic hmma090L1Logic;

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

		this.receiptDetailKbn = this.hmma090L1Logic.getReceiptDetailKbn(this.hansokuUserDto.getCompanyCd());

		this.receiptKbnNameItems = this.hmma090L1Logic.getReceiptKbnNameItems(this.hansokuUserDto.getCompanyCd());
		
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
		
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority() {

	}

	/**
	 * 更新ボタンクリック
	 * @return
	 */
	public Class<?> doUpdate() {

		//更新処理
		hmma090L1Logic.update(this.receiptDetailKbn, this.receiptKbnNameItems, this.hansokuUserDto);

		FacesMessageUtil.addInfoMessage("Iapp1979");

		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（対応不可能商品）
	 * @return　cssのクラス名
	 */
	public String getHelprowsStyleClass() {
		return (this.receiptKbnNameIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * レシート印字内容区分－総額表示のみ(デフォルト)のValue
	 */
	public String getReceiptDetailKbn0Value(){

		return HmConst.RECEIPT_DETAIL_KBN_DEFAULT;
	}

	/**
	 * レシート印字内容区分－総額表示＋来店月日のValue
	 */
	public String getReceiptDetailKbn1Value(){

		return HmConst.RECEIPT_DETAIL_KBN_ADD_VISIT_DAY;
	}

	/**
	 * レシート印字内容区分－総額表示＋来店月日・保険診療金額のValue
	 */
	public String getReceiptDetailKbn2Value(){

		return HmConst.RECEIPT_DETAIL_KBN_ADD_VISIT_DAY_AND_MONEY;
	}

	/**
	 * 領収書但書きの入力可否
	 */
	public boolean getItemNameDisabled(){
		
		if(this.receiptKbnNameItems.get(this.receiptKbnNameIndex).getItemCd().equals(HmConst.RECEIPT_GROUPING_CD_OF_SALES_OF_GOODS) ||
				this.receiptKbnNameItems.get(this.receiptKbnNameIndex).getItemCd().equals(HmConst.RECEIPT_GROUPING_CD_OF_CARD_USE)){
			return true;
		}else{
			return false;
		}
		
	}

}
