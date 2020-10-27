/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PriceCoefficientDto;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 単価係数設定(ケイズカスタマイズ)
 * @author nishiki
 *
 */
public class Hmma09037Page extends Hmma090Page {
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 順序（追加用）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=99, target="doInsert")
	@PageScope
	public Integer dispOrderForIns;
	/**
	 * 売上分類名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=12, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String salesGroupingNameForIns;
	/**
	 * 単価（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=8, target="doInsert")
	@RegularExpression( messageId="Wapp0010",pattern = "[0-9]+", target="doInsert")
	@PageScope
	public Integer unitPriceForIns;

	/**
	 * 単価係数リストインデックス
	 */
	@PageScope
	public int priceCoefficientDtoIndex;
	/**
	 * 単価係数リスト項目（単価係数コード）
	 */
	@PageScope
	public String salesGroupingCd;
	/**
	 * 単価係数リスト項目（売上分類名）
	 */
	@Required(target="doUpdate")
	@Length(maximum=12, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String salesGroupingName;
	/**
	 * 単価係数リスト項目（単価）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9999999, target="doUpdate")
	@RegularExpression( messageId="Wapp0010",pattern = "[0-9]+", target="doUpdate")
	@PageScope
	public Integer unitPrice;
	/**
	 * 単価係数リスト項目（順序）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer dispOrder;

	/**
	 * 単価係数リスト
	 */
	@PageScope
	public List<PriceCoefficientDto> priceCoefficientDtoItems;

	/**
	 * 全てチェックフラグ
	 */
	@PageScope
	public boolean allChk;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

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
	public transient Hmma09037Logic hmma09037Logic;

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

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09037Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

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

		//単価係数リストの取得
		this.priceCoefficientDtoItems = this.hmma09037Logic.getPriceCoefficientDtoList(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

//	/**
//	 * 追加
//	 */
//	public Class<?> doInsert(){
//		//登録
//		return null;
//	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate() {
		//単価係数リストの取得
		List<PriceCoefficientDto> tempPriceCoefficientDtoItems = this.hmma09037Logic.getPriceCoefficientDtoList(this.getHansokuUserDto().getCompanyCd());

		for(PriceCoefficientDto priceCoefficientDto : this.priceCoefficientDtoItems){
			//同一エントリを検索する
			for(PriceCoefficientDto tempPriceCoefficientDto : tempPriceCoefficientDtoItems){
				if(	priceCoefficientDto.getCompanyCd().equals(tempPriceCoefficientDto.getCompanyCd()))
				{
					//変更されている場合更新する
					if(!(priceCoefficientDto.getSalesGroupingName().equals(tempPriceCoefficientDto.getSalesGroupingName()) &&
							priceCoefficientDto.getUnitPrice().equals(tempPriceCoefficientDto.getUnitPrice()) &&
							priceCoefficientDto.getDispOrder().equals(tempPriceCoefficientDto.getDispOrder()) &&
							priceCoefficientDto.getRegUser().equals(tempPriceCoefficientDto.getRegUser()) &&
							priceCoefficientDto.getRegDate().equals(tempPriceCoefficientDto.getRegDate()) &&
							priceCoefficientDto.getUpdUser().equals(tempPriceCoefficientDto.getUpdUser()) &&
							priceCoefficientDto.getTimestamp().equals(tempPriceCoefficientDto.getTimestamp()) ))
					{
						//更新
						this.hmma09037Logic.updPriceCoefficient(priceCoefficientDto,this.getHansokuUserDto().getHaUserId());
					}
					break;
				}
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1941");

		return null;

	}

	/**
	 * 削除
	 * @return
	 */
//	public Class<?> doDelete() {
//		//削除
//		this.hmma09037Logic.delTicketType(this.ticketTypeDtoItems.get(this.ticketTypeDtoIndex));
//
//		return null;
//	}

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
	public String getTicketTypeDelLinkOnclick(){
		return "linkTicketTypeDelRow('"+ this.priceCoefficientDtoIndex +"');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getSgrowStyleClass() {
		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((priceCoefficientDtoIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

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
