/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.TicketTypeDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 商品券種類のメンテナンス
 * @author ikemoto
 *
 */
public class Hmma09100Page extends Hmma090Page {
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
	 * 商品券名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=12, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String ticketNameForIns;
	/**
	 * 商品券金額（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=8, target="doInsert")
	@RegularExpression( messageId="Wapp0010",pattern = "[0-9]+", target="doInsert")
	@PageScope
	public Integer ticketPriceForIns;
	/**
	 * 商品券区分（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String ticketKbnForIns;

	/**
	 * 商品券種類リストインデックス
	 */
	@PageScope
	public int ticketTypeDtoIndex;
	/**
	 * 商品券種類リスト項目（商品券種類コード）
	 */
	@PageScope
	public Integer ticketTypeCd;
	/**
	 * 商品券種類リスト項目（商品券名）
	 */
	@Required(target="doUpdate")
	@Length(maximum=12, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String ticketName;
	/**
	 * 商品券種類リスト項目（商品券金額）
	 */
	@Required(target="doUpdate")
	@Length(maximum=8, target="doUpdate")
	@RegularExpression( messageId="Wapp0010",pattern = "[0-9]+", target="doUpdate")
	@PageScope
	public Integer ticketPrice;
	/**
	 * 商品券種類リスト項目（順序）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer dispOrder;
	/**
	 * 商品券種類リスト項目（商品券区分）
	 */
	@Required(target="doUpdate")
	@PageScope
	public String ticketKbn;
	/**
	 * 商品券種類リスト
	 */
	@PageScope
	public List<TicketTypeDto> ticketTypeDtoItems;

	/**
	 * 全てチェックフラグ
	 */
	@PageScope
	public boolean allChk;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 商品券区分リスト（追加用）
	 */
	@PageScope
	public List<FormListDto> ticketKbnForInsItems;

	/**
	 * 商品券区分リスト
	 */
	@PageScope
	public List<FormListDto> ticketKbnItems;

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
	public transient Hmma09100Logic hmma09100Logic;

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
			this.hmma09100Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (this.appFunctionCds == null) {
			this.appFunctionCds = hmma09100Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//カード区分リスト取得
		this.ticketKbnItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_TICKET_KBN);
		this.ticketKbnForInsItems = ticketKbnItems;
		if (this.ticketKbnForIns == null) {
			this.ticketKbnForIns = HmConst.CARD_KBN_OTHER;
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
		this.ticketTypeDtoItems = this.hmma09100Logic.getTicketTypeDtoList(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 追加
	 */
	public Class<?> doInsert(){
		//登録
		this.hmma09100Logic.insTicketType(this);

		//入力領域のクリア
		this.dispOrderForIns	= null;
		this.ticketNameForIns	= null;
		this.ticketPriceForIns	= null;
		this.ticketKbnForIns	= null;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate() {
		//カード種類リストの取得
		List<TicketTypeDto> tempTicketTypeDtoItems = this.hmma09100Logic.getTicketTypeDtoList(this.getHansokuUserDto().getCompanyCd());

		//変更されている場合のみ更新
		for(TicketTypeDto ticketTypeDto : this.ticketTypeDtoItems){
			//同一エントリを検索する
			for(TicketTypeDto tempTicketTypeDto : tempTicketTypeDtoItems){
				if(	ticketTypeDto.getCompanyCd().equals(tempTicketTypeDto.getCompanyCd()) &&
					ticketTypeDto.getTicketTypeCd().equals(tempTicketTypeDto.getTicketTypeCd()))
				{
					//変更されている場合更新する
					if(!(ticketTypeDto.getTicketName().equals(tempTicketTypeDto.getTicketName()) &&
						ticketTypeDto.getTicketPrice().equals(tempTicketTypeDto.getTicketPrice()) &&
						ticketTypeDto.getTicketKbn().equals(tempTicketTypeDto.getTicketKbn()) &&
						ticketTypeDto.getDispOrder().equals(tempTicketTypeDto.getDispOrder()) &&
						ticketTypeDto.getRegUser().equals(tempTicketTypeDto.getRegUser()) &&
						ticketTypeDto.getRegDate().equals(tempTicketTypeDto.getRegDate()) &&
						ticketTypeDto.getUpdUser().equals(tempTicketTypeDto.getUpdUser()) &&
						ticketTypeDto.getTimestamp().equals(tempTicketTypeDto.getTimestamp()) ))
					{
						//更新
						this.hmma09100Logic.updTicketType(ticketTypeDto,this.getHansokuUserDto().getHaUserId());
					}
					break;
				}
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1935");

		return null;

	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?> doDelete() {
		//削除
		this.hmma09100Logic.delTicketType(this.ticketTypeDtoItems.get(this.ticketTypeDtoIndex));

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
	public String getTicketTypeDelLinkOnclick(){
		return "linkTicketTypeDelRow('"+ this.ticketTypeDtoIndex +"');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {
		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((ticketTypeDtoIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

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
