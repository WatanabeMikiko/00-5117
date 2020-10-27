/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CreditSettlePostageDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 送料一覧
 * @author ikemoto
 *
 */
public class Hmma09074Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 配送会社
	 */
	@PageScope
	public String cspDeliveryCompanyName;

	/**
	 * 送料一覧
	 */
	@PageScope
	public List<CreditSettlePostageDto> creditSettlePostageItems;
	@PageScope
	public int creditSettlePostageIndex;

	/**
	 * 一律料金
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer cspUniformlyPostage;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 編集画面へ渡す送料コード
	 */
	@SubapplicationScope
	public Integer paramCspPostageCd;

	/**
	 * 画面ロジック
	 */
	public transient Hmma09074Logic hmma09074Logic;
	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma09033";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		//決済手数料一覧の取得
		creditSettlePostageItems = hmma09074Logic.getCreditSettlePostageDtoList(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 新規追加画面遷移
	 * @return
	 */
	public Class doHmma09075() {

		return Hmma09075Page.class;
	}

	/**
	 * 編集ボタン
	 * @return
	 */
	public Class doHmma09077() {

		paramCspPostageCd = creditSettlePostageItems.get(creditSettlePostageIndex).getCspPostageCd();

		return Hmma09077Page.class;
	}

	/**
	 * 削除ボタン
	 *
	 * @return
	 */
	public Class doDelete() {

		hmma09074Logic.deleteCreditSettlePostageDto(getHansokuUserDto().getCompanyCd(),
				creditSettlePostageItems.get(creditSettlePostageIndex).getCspPostageCd());

		return Hmma09074Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/

	public String getPostagerowStyleClass(){

		return (this.creditSettlePostageIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "" ;
	}

	/**
	 * 配送種別が送料無料
	 * @return
	 */
	public boolean isFree(){

		if (creditSettlePostageItems == null) {
			return false;
		}
		if (creditSettlePostageItems.get(creditSettlePostageIndex).getCspPostageKbn() == 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 配送種別が全国一律
	 * @return
	 */
	public boolean isUniformly(){

		if (creditSettlePostageItems == null) {
			return false;
		}
		if (creditSettlePostageItems.get(creditSettlePostageIndex).getCspPostageKbn() == 2) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 配送種別が都道府県別
	 * @return
	 */
	public boolean isByAddress(){

		if (creditSettlePostageItems == null) {
			return false;
		}
		if (creditSettlePostageItems.get(creditSettlePostageIndex).getCspPostageKbn() == 3) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 配送種別が商品合計金額別
	 * @return
	 */
	public boolean isByGoodsPrice(){

		if (creditSettlePostageItems == null) {
			return false;
		}
		if (creditSettlePostageItems.get(creditSettlePostageIndex).getCspPostageKbn() == 4) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 配送種別が別途連絡
	 * @return
	 */
	public boolean isContact(){

		if (creditSettlePostageItems == null) {
			return false;
		}
		if (creditSettlePostageItems.get(creditSettlePostageIndex).getCspPostageKbn() == 5) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma09077LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09074Form:creditSettlePostageItems:" + creditSettlePostageIndex + ":doHmma09077');";

	}

	/**
	 * 削除ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoDeleteLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09074Form:creditSettlePostageItems:" + creditSettlePostageIndex + ":doDelete');";

	}



}
