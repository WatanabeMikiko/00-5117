/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SpecialDiscountDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 特定割引名目のメンテナンス
 * @author ikemoto
 *
 */
public class Hmma09094Page extends Hmma090Page {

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
	 * 特別割引名目（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String specialDiscountNameForIns;
	/**
	 * 特別割引範囲（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String specialDiscountRangeForIns;

	/**
	 * 特別割引名目リストインデックス
	 */
	@PageScope
	public int specialDiscountDtoIndex;
	/**
	 * 特別割引名目リスト項目（特別割引名目ID）
	 */
	@PageScope
	public Integer specialDiscountId;
	/**
	 * 特別割引名目リスト項目（特別割引名目）
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String specialDiscountName;
	/**
	 * 特別割引名目リスト項目（順序）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer dispOrder;
	/**
	 * 特別割引名目リスト項目（特別割引範囲）
	 */
	@Required(target="doUpdate")
	@PageScope
	public String specialDiscountRange;
	/**
	 * 特別割引名目リスト
	 */
	@PageScope
	public List<SpecialDiscountDto> specialDiscountDtoItems;

	/**
	 * 全てチェックフラグ
	 */
	@PageScope
	public boolean allChk;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 特別割引範囲リスト（追加用）
	 */
	@PageScope
	public List<FormListDto> specialDiscountRangeForInsItems;

	/**
	 * 特別割引範囲リスト
	 */
	@PageScope
	public List<FormListDto> specialDiscountRangeItems;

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
	public transient Hmma09094Logic hmma09094Logic;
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
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09094Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09094Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//特別割引範囲リスト取得
		specialDiscountRangeItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_SPECIAL_DISCOUNT_RANGE );
		specialDiscountRangeForInsItems = specialDiscountRangeItems;
		if (specialDiscountRangeForIns == null) {
    		specialDiscountRangeForIns = HmConst.SPECIAL_DISCOUNT_RANGE_BY_TOTAL;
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
		//権限設定
		this.setAuthority();

		//特別割引名目リストの取得
		this.specialDiscountDtoItems = this.hmma09094Logic.getSpecialDiscountDtoList(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 追加
	 */
	public Class doInsert(){

		//登録
		this.hmma09094Logic.insSpecialDiscount(this);

		//入力領域のクリア
		this.dispOrderForIns = null;
		this.specialDiscountNameForIns = null;
		this.specialDiscountRangeForIns = null;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		//特別割引名目リストの取得
		List<SpecialDiscountDto> tempSpecialDiscountDtoItems = this.hmma09094Logic.getSpecialDiscountDtoList(this.getHansokuUserDto().getCompanyCd());

		//変更されている場合のみ更新
		for(SpecialDiscountDto specialDiscountDto : this.specialDiscountDtoItems){
			//同一エントリを検索する
			for(SpecialDiscountDto tempSpecialDiscountDto : tempSpecialDiscountDtoItems){
				if(	specialDiscountDto.getCompanyCd().equals(tempSpecialDiscountDto.getCompanyCd()) &&
					specialDiscountDto.getSpecialDiscountId().equals(tempSpecialDiscountDto.getSpecialDiscountId()))
				{
					//変更されている場合更新する
					if(!(specialDiscountDto.getSpecialDiscountName().equals(tempSpecialDiscountDto.getSpecialDiscountName()) &&
						specialDiscountDto.getSpecialDiscountRange().equals(tempSpecialDiscountDto.getSpecialDiscountRange()) &&
						specialDiscountDto.getDispOrder().equals(tempSpecialDiscountDto.getDispOrder()) &&
						specialDiscountDto.getRegUser().equals(tempSpecialDiscountDto.getRegUser()) &&
						specialDiscountDto.getRegDate().equals(tempSpecialDiscountDto.getRegDate()) &&
						specialDiscountDto.getUpdUser().equals(tempSpecialDiscountDto.getUpdUser()) &&
						specialDiscountDto.getTimestamp().equals(tempSpecialDiscountDto.getTimestamp()) ))
					{
						//更新
						this.hmma09094Logic.updSpecialDiscount(specialDiscountDto,this.getHansokuUserDto().getHaUserId());
					}
					break;
				}
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1924");

		return null;

	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {

		//削除
		this.hmma09094Logic.delSpecialDiscount(this.specialDiscountDtoItems.get(this.specialDiscountDtoIndex));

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
	public String getSpecialDiscountDelLinkOnclick(){
		return "linkSpecialDiscountDelRow('"+ this.specialDiscountDtoIndex +"');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((specialDiscountDtoIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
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
