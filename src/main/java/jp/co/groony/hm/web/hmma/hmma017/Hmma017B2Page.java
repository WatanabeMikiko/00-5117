package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.web.hmma.hmma090.Hmma090Page;

/**
 * マイレージ登録
 *
 * @author kyoya
 */
public class Hmma017B2Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma017B2";

//	private static final String KM_SALES_KBN_SEJUTSU = "1";
//
//	private static final String KM_SALES_KBN_TENPAN = "2";

	private static final String KM_SALES_KBN_BOTH = "3";

	public static final Integer KM_DISCOUNT_SELECT_PRICE = 1;

	public static final Integer KM_DISCOUNT_SELECT_PERCENT = 2;

	public static final Integer KM_POINT_SELECT_MULTI = 1;

	public static final Integer KM_POINT_SELECT_FIX = 2;

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * 名称
	 */
	@PageScope
	@Required(target = "doInsert")
	public String kyaMileageName;

	/**
	 * 期間
	 */
	@PageScope
	@Required(target = "doInsert")
	@LongRange(minimum = 0, maximum = 9999, target = "doInsert")
	public Integer mileageTerm;

	/**
	 * 店舗
	 */
	@PageScope
	@Required(target = "doInsert")
	public Integer tenpoGroupNo;

	/**
	 * 優先度
	 */
	@PageScope
	@Required(target = "doInsert")
	@LongRange(minimum = 0, maximum = 999, target = "doInsert")
	public Integer mileagePriority;

	/**
	 * 売上区分(1:施術 2:店販 3:両方)
	 */
	@PageScope
	@Required(target = "doInsert")
	public String kmSalesKbn;

	/**
	 * 売上高開始
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999999999, target = "doInsert")
	public Integer kmSalesUriS;

	/**
	 * 売上高終了
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999999999, target = "doInsert")
	public Integer kmSalesUriE;

	/**
	 * 来店数開始
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999, target = "doInsert")
	public Integer kmComeCountS;

	/**
	 * 来店数終了
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999, target = "doInsert")
	public Integer kmComeCountE;

	/**
	 * 顧客グループ
	 */
	public Integer[] kokyakuGroup;

	/**
	 * 付加割引
	 */
	@PageScope
	public Boolean kmDiscountFlg;

	/**
	 * 円割引／％割引選択
	 */
	@PageScope
	public Integer kmDiscountSelect;

	/**
	 * 円割引
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999999999, target = "doInsert")
	public Integer kmDiscountPrice;

	/**
	 * ％割引
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999, target = "doInsert")
	public Integer kmDiscountPercent;

	/**
	 * 付加ポイント
	 */
	@PageScope
	public Boolean kmPointFlg;

	/**
	 * 倍ポイント／固定ポイント選択
	 */
	@PageScope
	public Integer kmPointSelect;

	/**
	 * 倍ポイント
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999, target = "doInsert")
	public Integer kmPointMulti;

	/**
	 * 固定ポイント
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999999, target = "doInsert")
	public Integer kmPointFix;

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 店舗グループ
	 */
	@PageScope
	public List<FormListDto> tenpoGroupNoItems;

	/**
	 * 顧客グループ
	 */
	@PageScope
	public List<FormListDto> kokyakuGroupItems;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma017B2Logic hmma017B2Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗グループNOリスト取得
		this.tenpoGroupNoItems =hmma017B2Logic.getTenpoGroupLis(this);

		//顧客グループリストの取得
		this.kokyakuGroupItems = this.hmma017B2Logic.getKokyakuGroupList(this.hansokuUserDto.getCompanyCd());

		// デフォルト値設定
		this.kmSalesKbn = KM_SALES_KBN_BOTH;
		this.kmDiscountFlg = false;
		this.kmPointFlg = false;
		this.kmDiscountSelect = KM_DISCOUNT_SELECT_PRICE;
		this.kmPointSelect = KM_POINT_SELECT_MULTI;

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();
		// 権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 登録ボタンクリック
	 *
	 * @return
	 */
	public Class doInsert() {

		hmma017B2Logic.insKokyakuMileage(this);

		//一覧画面に遷移
		return Hmma017B1Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
