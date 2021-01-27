/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrNumeric;

/**
 * 割引マスタのメンテナンス
 * @author t.mukaiyama
 */
public class Hmma09102Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * [新規追加用] 順序
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer dispOrderForIns;
	/**
	 * [新規追加用] 割引券名称
	 */
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String discountTicketTitleForIns;
		/**
	 * [新規追加用] 割引内容(割引区分)
	 */
	@Required(target="doInsert")
	@PageScope
	public String discountTicketKbnForIns;
	/**
	 * [新規追加用] 割引額
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=6, target="doInsert")
	@PageScope
	public Integer discountTicketPriceForIns;
	/**
	 * [新規追加用] 割引率
	 */
	@Required(target="doInsert")
	@LongRange(minimum=0, maximum=100, target="doInsert")
	@PageScope
	public Integer discountTicketPercentForIns;
	/**
	 * [新規追加用] 割引範囲(割引種別)
	 */
	@Required(target="doInsert")
	@PageScope
	public String discountTicketSyuForIns;
	/**
	 * [新規追加用] ポイント利用
	 */
	@NumberLength(integralMax=6, target="doInsert")
	@PageScope
	public Integer discountTicketUsePointForIns;


	/**
	 * [割引マスタ] リストインデックス
	 */
	@PageScope
	public int discountTicketDtoIndex;
	/**
	 * [割引マスタリスト項目] 割引券ID
	 */
	@PageScope
	public Integer discountTicketId;
	/**
	 * [割引マスタリスト項目] 順序
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer dispOrder;
	/**
	 * [割引マスタリスト項目] 割引券名称
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String discountTicketTitle;
	/**
	 * [割引マスタリスト項目] 割引内容(割引区分)
	 */
	@Required(target="doUpdate")
	@PageScope
	public String discountTicketKbn;
	/**
	 * [割引マスタリスト項目] 割引額
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=6, target="doUpdate")
	@PageScope
	public Integer discountTicketPrice;
	/**
	 * [割引マスタリスト項目] 割引率
	 */
	@Required(target="doUpdate")
	@LongRange(minimum=0, maximum=100, target="doUpdate")
	@PageScope
	public Integer discountTicketPercent;
	/**
	 * [割引マスタリスト項目] 割引範囲(割引種別)
	 */
	@Required(target="doUpdate")
	@PageScope
	public String discountTicketSyu;
	/**
	 * [割引マスタリスト項目] ポイント利用
	 */
	@NumberLength(integralMax=6, target="doUpdate")
	@PageScope
	public Integer discountTicketUsePoint;

	/**
	 * 割引マスタリスト
	 */
	@PageScope
	public List<DiscountTicketDto> discountTicketDtoItems;

	/**
	 * 全てチェックフラグ
	 */
	@PageScope
	public boolean allChk;

	//スプレッド add 20210118 start
	public boolean isDiscountAtSales;
	//スプレッド add 20210118 end

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * [新規追加用] 割引範囲(割引種別)リスト
	 */
	@PageScope
	public List<FormListDto> discountTicketSyuForInsItems;

	/**
	 * [割引マスタリスト用] 割引範囲(割引種別)リスト
	 */
	@PageScope
	public List<FormListDto> discountTicketSyuItems;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09102Logic hmma09102Logic;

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

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09102Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09102Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//割引内容(割引区分)
		if (discountTicketKbnForIns == null) {
			discountTicketKbnForIns = HmConst.DISCOUNT_TICKET_KBN_BY_PRICE;
		}

		//割引範囲(割引種別)リスト取得 ( 新規追加用 および 割引マスタリスト用に同値を設定 )
		discountTicketSyuItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_DISCOUNT_TICKET_SYU );
		discountTicketSyuForInsItems = discountTicketSyuItems;
		if (discountTicketSyuForIns == null) {
    		discountTicketSyuForIns = HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL;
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

		//スプレッド add 20210118 start
		this.isDiscountAtSales = HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA_TOTAL_DISCOUNT));
		//割引マスタリストの取得
		this.discountTicketDtoItems = this.hmma09102Logic.getDiscountTicketDtoList(this.getHansokuUserDto().getCompanyCd(),isDiscountAtSales);
		//スプレッド add 20210118 end

		return null;
	}

	/**
	 * 新規追加
	 */
	public Class doInsert(){

		//割引内容(割引区分)で設定されなかった方の値を消す
		if (HmConst.DISCOUNT_TICKET_KBN_AT_SALES.equals(this.discountTicketKbnForIns)){
			this.discountTicketPriceForIns = null;
			this.discountTicketPercentForIns = null;
			this.discountTicketUsePointForIns = null;

			//割引内容(割引区分)で設定されなかった方の値を消す
		}else if(HmConst.DISCOUNT_TICKET_KBN_BY_PRICE.equals(this.discountTicketKbnForIns)){
			//割引内容(割引区分)が「割引額」の場合、割引率の値を消す
			this.discountTicketPercentForIns = null;
		} else if (HmConst.DISCOUNT_TICKET_KBN_BY_PERCENT.equals(this.discountTicketKbnForIns)) {
			//割引内容(割引区分)が「割引率」の場合、割引額の値を消す
			this.discountTicketPriceForIns = null;
			this.discountTicketUsePointForIns = null;
		}
		if(HmConst.DISCOUNT_TICKET_KBN_BY_PERCENT.equals(this.discountTicketKbnForIns) ||
				HmConst.DISCOUNT_TICKET_SYU_BY_GOODS.equals(this.discountTicketSyuForIns)){
			this.discountTicketUsePointForIns = null;
		}

		//登録
		this.hmma09102Logic.insDiscountTicket(this);

		//入力領域のクリア
		this.dispOrderForIns = null;
		this.discountTicketTitleForIns = null;
		//this.discountTicketKbnForIns = null;	// 直前の選択値をそのまま活かす
		this.discountTicketPriceForIns = null;
		this.discountTicketPercentForIns = null;
		this.discountTicketSyuForIns = null;
		this.discountTicketUsePointForIns = null;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		//割引マスタリストの取得
		List<DiscountTicketDto> tempDiscountTicketDtoItems = this.hmma09102Logic.getDiscountTicketDtoList(this.getHansokuUserDto().getCompanyCd(),isDiscountAtSales);

		//変更されている場合のみ更新
		for(DiscountTicketDto discountTicketDto : this.discountTicketDtoItems){

			//同一エントリを検索する
			for(DiscountTicketDto tempDiscountTicketDto : tempDiscountTicketDtoItems){

				if(	discountTicketDto.getCompanyCd().equals(tempDiscountTicketDto.getCompanyCd()) &&
					discountTicketDto.getDiscountTicketId().equals(tempDiscountTicketDto.getDiscountTicketId()))
				{
					if (HmConst.DISCOUNT_TICKET_KBN_BY_PRICE.equals(discountTicketDto.getDiscountTicketKbn())) {
						discountTicketDto.setDiscountTicketPercent(null);
					} else if (HmConst.DISCOUNT_TICKET_KBN_BY_PERCENT.equals(discountTicketDto.getDiscountTicketKbn())) {
						discountTicketDto.setDiscountTicketPrice(null);
						discountTicketDto.setDiscountTicketUsePoint(null);
					}
					if(HmConst.DISCOUNT_TICKET_KBN_BY_PERCENT.equals(discountTicketDto.getDiscountTicketKbn()) ||
							HmConst.DISCOUNT_TICKET_SYU_BY_GOODS.equals(discountTicketDto.getDiscountTicketSyu())){
						discountTicketDto.setDiscountTicketUsePoint(null);
					}
					//変更されている場合更新する
					if(!(discountTicketDto.getDiscountTicketTitle().equals(tempDiscountTicketDto.getDiscountTicketTitle()) &&
						discountTicketDto.getDiscountTicketKbn().equals(tempDiscountTicketDto.getDiscountTicketKbn()) &&
						GrNumeric.compareInteger(discountTicketDto.getDiscountTicketPrice(),tempDiscountTicketDto.getDiscountTicketPrice()) &&
						GrNumeric.compareInteger(discountTicketDto.getDiscountTicketPercent(),tempDiscountTicketDto.getDiscountTicketPercent()) &&
						discountTicketDto.getDiscountTicketSyu().equals(tempDiscountTicketDto.getDiscountTicketSyu()) &&
						discountTicketDto.getDispOrder().equals(tempDiscountTicketDto.getDispOrder()) &&
						discountTicketDto.getRegUser().equals(tempDiscountTicketDto.getRegUser()) &&
						discountTicketDto.getRegDate().equals(tempDiscountTicketDto.getRegDate()) &&
						discountTicketDto.getUpdUser().equals(tempDiscountTicketDto.getUpdUser()) &&
						discountTicketDto.getTimestamp().equals(tempDiscountTicketDto.getTimestamp()) &&
						GrNumeric.compareInteger(discountTicketDto.getDiscountTicketUsePoint(),tempDiscountTicketDto.getDiscountTicketUsePoint())))
					{
						//更新
						this.hmma09102Logic.updDiscountTicket(discountTicketDto,this.getHansokuUserDto().getHaUserId());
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
		this.hmma09102Logic.delDiscountTicket(this.discountTicketDtoItems.get(this.discountTicketDtoIndex));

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
	public String getDiscountTicketDelLinkOnclick(){
		return "linkDiscountTicketDelRow('"+ this.discountTicketDtoIndex +"');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((discountTicketDtoIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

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

	//スプレッド add 20210118 start
	/**
	 *
	 * @return
	 */
	public boolean isDiscountAtSalesDisp() {
		return isDiscountAtSales;
	}
	//スプレッド add 20210118 end

}
