/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;


import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 手動設定用クーポン
 * @author shirokawa
 *
 */
public class Hmma02614Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 自動マーケティング期間(from)
	 */
	@SubapplicationScope
	public Timestamp psmAutoMarketingPFrom;
	/**
	 * 自動マーケティング期間(to)
	 */
	@SubapplicationScope
	public Timestamp psmAutoMarketingPTo;

	/**
	 * 適応期限有無
	 */
	@Required(target="doSetting")
	@PageScope
	public boolean mcLimitFlg;

	/**
	 * 適応期限
	 */
	@Required(target="doSetting")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doSetting,doMarketingCouponSet,doEditClear")
	@PageScope
	public Timestamp mcLimitDate;

	/**
	 * 割引種別
	 */
	@PageScope
	public String mcWariSyu;

	/**
	 * 商品ID
	 */
	@Required(target="doSetting")
	@PageScope
	public String mcGoodsId;

	/**
	 * タイトル
	 */
	@Length(maximum=100, target="doSetting")
	@Required(target="doSetting")
	@PageScope
	public String mcTitle;

	/**
	 * 割引区分(１：円、２：％)
	 */
	@Required(target="doSetting")
	@PageScope
	public String mcDiscountKbn;

	/**
	 * 割引円
	 */
	@Required(target="doSetting")
	@NumberLength(integralMax=6, target="doSetting")
	@PageScope
	public Integer mcDiscountPrice;

	/**
	 * 割引％引き
	 */
	@Required(target="doSetting")
	@LongRange(minimum=0, maximum=100, target="doSetting")
	@PageScope
	public Integer mcDiscountPercent;

	/**
	 * レシートに印字する備考
	 */
	@Length(maximum=300, target="doSetting")
	@PageScope
	public String mcNote;

	/**
	 * 有効
	 */
	@PageScope
	public boolean mcActive;

	/**
	 * マーケティングクーポンマスタリスト
	 */
	@PageScope
	public List<MarketingCouponDto> mcItems;

	/**
	 * マーケティングクーポンマスタリストインデックス
	 */
	@PageScope
	public int mcIndex;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 自動マーケティング期間（表示用）
	 */
	@PageScope
	public String psmAutoMarketingDisp;
//	/**
//	 * 自動マーケティング管理
//	 */
//	@PageScope
//	public AutoMarketingDto amDto;
	/**
	 * 商品一覧項目（商品ID）
	 */
	@PageScope
	public String gdsGoodsId;
	/**
	 * 商品一覧項目（商品名）
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 商品一覧項目（商品グループ名称）
	 */
	@PageScope
	public String gdsGoodsGroupName;

//	/**
//	 * 商品一覧項目（金額）
//	 */
//	@NumberConverter(pattern="\\#,##0")
//	@PageScope
//	public Integer gdsGoodsPrice;

	/**
	 * 商品金額フラグ（true：一括、false：店舗ごと）
	 */
	@PageScope
	public boolean goodsPriceFlg;

	/**
	 * 商品金額
	 */
	@NumberConverter(pattern="#,##0円")
	@PageScope
	public Integer gddGoodsPrice;
	/**
	 * 金額手動入力フラグ
	 */
	@PageScope
	public boolean gddPriceInputFlg;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * マーケティングクーポンマスタ
	 */
	@SubapplicationScope
	public MarketingCouponDto mcDto;

	/**
	 * マーケティングクーポンマスタ リスト
	 */
	@PageScope
	public List<MarketingCouponDto> mcDtoList;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02614Logic hmma02614Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02614";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//初期値を設定
		this.goodsPriceFlg = true;
		this.mcLimitFlg = true;
		this.mcWariSyu = HmConst.MC_WARI_SYU_GOODS;
		this.mcDiscountKbn = HmConst.MC_DISCOUNT_KBN_YEN;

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

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//自動マーケティング期間の設定
		//this.amDto = this.hmma02614Logic.selPosSystemManageByCompanyCd(this.getHansokuUserDto().getCompanyCd());

//		if(this.psmAutoMarketingPFrom != null && psmAutoMarketingPTo != null){
//			this.psmAutoMarketingDisp = "自動マーケティング期間  " + GrDate.timestampToStr(this.psmAutoMarketingPFrom,"yyyy/MM/dd") + " ～ " + GrDate.timestampToStr(this.psmAutoMarketingPTo,"yyyy/MM/dd");
//		}

		//登録済みのマーケティングクーポン（手動）を取得
		this.mcItems = this.hmma02614Logic.selectMarketingCoupon(this.getHansokuUserDto().getCompanyCd(), HmConst.MC_COUPON_KBN_MANUAL,Integer.valueOf(this.schTenpoGroup));

		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete(){

		//データ削除
		int cnt = this.hmma02614Logic.delMarketingCoupon(this.mcItems.get(this.mcIndex));

		//一覧再取得
		//登録済みのマーケティングクーポン（手動）を取得
		this.mcItems = this.hmma02614Logic.selectMarketingCoupon(this.getHansokuUserDto().getCompanyCd(), HmConst.MC_COUPON_KBN_MANUAL,Integer.valueOf(this.schTenpoGroup));

		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

		return null;
	}

	/**
	 * マーケティングクーポンマスタonclickのダイナミックプロパティ
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup,mcDto")
	public String getmcLinkOnclick(){

		return "linkMcSelectRow('"+ this.mcIndex +"');";

		//return 	"linkSubmit('includeChildBody:hmma02614Form:mcItems:" + this.mcIndex + ":doMarketingCouponSet');";
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
	public Class doHmma02600() {

		//自動マーケティングTOP画面に遷移
		return Hmma02600Page.class;
	}

//	/**
//	 * 一覧画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
//	public Class doHmma02620() {
//
//		//ニュースレター
//		return Hmma02620Page.class;
//	}

//	/**
//	 * 一覧画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup,psmAutoMarketingDisp,selectTenpoGroupName")
//	public Class doHmma02613() {
//
//		//自動クーポン画面
//		return Hmma02613Page.class;
//	}

//	/**
//	 * 一覧画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup,psmAutoMarketingDisp,selectTenpoGroupName")
//	public Class doHmma02614() {
//
//		//手動クーポン画面
//		return Hmma02614Page.class;
//	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup,psmAutoMarketingDisp,selectTenpoGroupName, excludeGoodsId")
	public Class doHmma02630() {

		//手動クーポン画面
		return Hmma02630Page.class;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup,psmAutoMarketingDisp,selectTenpoGroupName,mcDto")
	public Class doHmma02631() {

		this.mcDto = this.mcItems.get(this.mcIndex);

		//手動クーポン画面
		return Hmma02631Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02616Onclick() {

		return "callHmma02616('" + this.gdsGoodsId + "'," + this.schTenpoGroup + ");";
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @author fukuie;2010/07/28
	 * @return
	 */
	public String getmcDelLinkOnclick(){
		return "linkMcDelRow('"+ this.mcIndex +"');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getmcrowStyleClass() {
		return (( this.mcIndex + 1) % 2 == 0) ? HmConst.CLASS_TABLE_ALT : "";
	}
}