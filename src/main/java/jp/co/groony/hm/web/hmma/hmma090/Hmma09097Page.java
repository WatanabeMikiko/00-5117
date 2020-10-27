/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CardTypeDto;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 電子マネー・クレジットカード種類のメンテナンス
 * @author ikemoto
 *
 */
public class Hmma09097Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 順序（追加用）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer dispOrderForIns;
	/**
	 * カード名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String cardNameForIns;
	/**
	 * カード区分（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String cardKbnForIns;

	/**
	 * ブランド（追加用）
	 * 20140617 ADD T.Ohuchi
	 */
	@Required(target="doInsert")
	@PageScope
	public String cardBrandForIns;

	/**
	 * カード種類リストインデックス
	 */
	@PageScope
	public int cardTypeDtoIndex;
	/**
	 * カード種類リスト項目（カード種類コード）
	 */
	@PageScope
	public Integer cardTypeCd;
	/**
	 * カード種類リスト項目（カード名）
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String cardName;
	/**
	 * カード種類リスト項目（順序）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer dispOrder;
	/**
	 * カード種類リスト項目（カード区分）
	 */
	@Required(target="doUpdate")
	@PageScope
	public String cardKbn;

	/**
	 * ブランドリスト項目（ブランド）
	 */
	@Required(target="doUpdate")
	@PageScope
	public String cardBrand;

	/**
	 * カード種類リスト
	 */
	@PageScope
	public List<CardTypeDto> cardTypeDtoItems;

	/**
	 * 全てチェックフラグ
	 */
	@PageScope
	public boolean allChk;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * カード区分リスト（追加用）
	 */
	@PageScope
	public List<FormListDto> cardKbnForInsItems;

	/**
	 * カード区分リスト
	 */
	@PageScope
	public List<FormListDto> cardKbnItems;


	/**
	 * ブランドリスト（追加用）
	 */
	@PageScope
	public List<FormListDto> cardBrandForInsItems;

	/**
	 * ブランドリスト
	 */
	@PageScope
	public List<FormListDto> cardBrandItems;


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
	public transient Hmma09097Logic hmma09097Logic;
	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma09041";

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

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09097Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09097Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//カード区分リスト取得
		cardKbnItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_CARD_KBN);
		cardKbnForInsItems = cardKbnItems;
		if (cardKbnForIns == null) {
    		cardKbnForIns = HmConst.CARD_KBN_OTHER;
		}

		//ブランドリスト取得
		cardBrandItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_CARD_BRAND);
		cardBrandForInsItems = cardBrandItems;
		if (cardBrandForIns == null) {
    		cardBrandForIns = HmConst.CARD_BRAND_ZERO;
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
		//権限設定
		this.setAuthority();

		//カード種類リストの取得
		this.cardTypeDtoItems = this.hmma09097Logic.getCardTypeDtoList(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 追加
	 */
	public Class<?> doInsert(){

		//登録
		this.hmma09097Logic.insCardType(this);

		FacesMessageUtil.addInfoMessage("Iapp1969"); // [電子マネー・クレジットカード種類を追加しました。]

		//入力領域のクリア
		this.dispOrderForIns = null;
		this.cardNameForIns = null;
		this.cardKbnForIns = null;
		this.cardBrandForIns = null;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate() {

		//カード種類リストの取得
		List<CardTypeDto> tempCardTypeDtoItems = this.hmma09097Logic.getCardTypeDtoList(this.getHansokuUserDto().getCompanyCd());

		//変更されている場合のみ更新
		for(CardTypeDto cardTypeDto : this.cardTypeDtoItems){
			//同一エントリを検索する
			for(CardTypeDto tempCardTypeDto : tempCardTypeDtoItems){
				if(	cardTypeDto.getCompanyCd().equals(tempCardTypeDto.getCompanyCd()) &&
					cardTypeDto.getCardTypeCd().equals(tempCardTypeDto.getCardTypeCd()))
				{
					//変更されている場合更新する
					if(!(cardTypeDto.getCardName().equals(tempCardTypeDto.getCardName()) &&
						cardTypeDto.getCardKbn().equals(tempCardTypeDto.getCardKbn()) &&
						cardTypeDto.getCardBrand().equals(tempCardTypeDto.getCardBrand()) &&
						cardTypeDto.getDispOrder().equals(tempCardTypeDto.getDispOrder()) &&
						cardTypeDto.getRegUser().equals(tempCardTypeDto.getRegUser()) &&
						cardTypeDto.getRegDate().equals(tempCardTypeDto.getRegDate()) &&
						cardTypeDto.getUpdUser().equals(tempCardTypeDto.getUpdUser()) &&
						cardTypeDto.getTimestamp().equals(tempCardTypeDto.getTimestamp()) ))
					{

						if(cardTypeDto.getCardBrand().equals(HmConst.HCD_NOT_CARD_BRAND)){
							cardTypeDto.setCardBrand("0");
						}

						//更新
						this.hmma09097Logic.updCardType(cardTypeDto,this.getHansokuUserDto().getHaUserId());
					}
					break;
				}
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1925"); // [電子マネー・クレジットカード種類を保存しました。]

		return null;

	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?> doDelete() {

		//削除
		this.hmma09097Logic.delCardType(this.cardTypeDtoItems.get(this.cardTypeDtoIndex), this.getHansokuUserDto().getHaUserId());

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getCardTypeDelLinkOnclick(){
		return "linkCardTypeDelRow('"+ this.cardTypeDtoIndex +"');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {
//
//		String ret = HmConst.CLASS_CELL_RIGHT;
//
//		//奇数行
//		if((cardTypeDtoIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;
//
//		return ret;
		return ((cardTypeDtoIndex + 1) % 2 == 0) ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * ブランドセレクトタグ 活性・不活性化指定
	 * @return
	 * @throws IOException
	 */
	public boolean getcardBrandForInsDisabled() throws IOException{

		//カード区分がクレジットなら活性
		if(HmConst.CARD_KBN_CREDIT_CARD.equals(this.cardKbnForIns)){
			return false;
		}

		return true;
	}

	/**
	 * 一覧　ブランドセレクトタグ 活性・不活性化指定
	 * @return
	 * @throws IOException
	 */
	public boolean getcardBrandDisabled() throws IOException{

		//カード区分がクレジットなら活性
		if(HmConst.CARD_KBN_CREDIT_CARD.equals(this.cardBrand)){
			return false;
		}

		return true;
	}

	/**
	 * 空サブミット用のダミー
	 * @return
	 */
	public Class<?> doReflesh() {
		return null;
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

}
