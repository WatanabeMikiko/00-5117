/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;


import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.CouponTargetConsumerDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.util.GrDate;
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
public class Hmma02631Page extends Hmma026Page {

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
	 * 消費者種別インデックス
	 */
	@PageScope
	public Integer consumerKbnIndex;

	/**
	 * 消費者種別リスト
	 */
	@PageScope
	public List<ConsumerKbnDto> consumerKbnItems;

	/**
	 * 消費者種別ON/OFF
	 */
	@PageScope
	public boolean chkConsumerKbn;

	/**
	 * 消費者種別コード
	 */
	@PageScope
	public String consumerKbnCd;

	/**
	 * 消費者種別名
	 */
	@PageScope
	public String consumerKbnName;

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
	 * 商品一覧項目（公開商品コード）
	 */
	@PageScope
	public String gdsPublicGoodsCd;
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

	/**
	 * 商品選択フラグ
	 */
	@PageScope
	public boolean goodsFlg;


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
	public transient Hmma02631Logic hmma02631Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02631";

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

		// 消費者種別を取得
		this.consumerKbnItems = this.hmma02631Logic.selectListConsumerKbn(this.getHansokuUserDto().getCompanyCd());

		//登録済みのマーケティングクーポン（手動）を取得
		doMarketingCouponSet();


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

		if(this.psmAutoMarketingPFrom != null && psmAutoMarketingPTo != null){
			this.psmAutoMarketingDisp = "自動マーケティング期間  " + GrDate.timestampToStr(this.psmAutoMarketingPFrom,"yyyy/MM/dd") + " ～ " + GrDate.timestampToStr(this.psmAutoMarketingPTo,"yyyy/MM/dd");
		}

		return null;
	}

	/**
	 * 登録
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
	public Class doSetting(){

		//マーケティングクーポンマスタの復元
		if(this.mcDtoList != null)this.mcDto = this.mcDtoList.get(0);

		//適応期限無の場合、適応期限の値を消す
		if(!this.mcLimitFlg){
			this.mcLimitDate = null;
		}

		//割引種別が会計の場合、商品情報の値を消す
		if(!this.mcWariSyu.equals(HmConst.MC_WARI_SYU_GOODS)){
			//割引種別が会計の場合、商品情報の値を消す
			this.mcGoodsId = null;
			this.gdsGoodsId = null;
			this.gdsPublicGoodsCd = null;
			this.gdsGoodsGroupName = null;
			this.gdsGoodsName = null;
			this.gddGoodsPrice = null;
		}

		//割引区分で設定されなかった方の値を消す
		if(this.mcDiscountKbn.equals(HmConst.MC_DISCOUNT_KBN_YEN)){
			//割引区分が円の場合、割引％引きの値を消す
			this.mcDiscountPercent = null;
		}else{
			//割引区分が％引きの場合、割引円の値を消す
			this.mcDiscountPrice = null;
		}

		//マーケティングクーポンマスタ設定
		this.hmma02631Logic.setMarketingCoupon(this);

		return Hmma02614Page.class;
	}


	/**
	 * 商品IDで商品情報を設定
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
	public Class doGoodsSet() {

		if(this.mcGoodsId != null){
			GoodsDto gDto = this.hmma02631Logic.selectGoods(this.getHansokuUserDto().getCompanyCd(), this.mcGoodsId);

			if(gDto != null){
				this.gdsGoodsId = gDto.getGdsGoodsId();
				this.gdsPublicGoodsCd = gDto.getGdsPublicGoodsCd();
				this.gdsGoodsGroupName = gDto.getGdsGoodsGroupName();
				this.gdsGoodsName = gDto.getGdsGoodsName();

				if(HmConst.REGISTER_ALL.equals(gDto.getGdsGoodsPriceFlg())){
					this.goodsPriceFlg = true;
					this.gddGoodsPrice = gDto.getGddGoodsPrice();
					this.gddPriceInputFlg = gDto.isGddPriceInputFlg();
				}else{
					this.goodsPriceFlg = false;
				}
			}
		}

		return null;
	}

	/**
	 * 選択されたマーケティングクーポンマスタを入力画面に設定
	 * @return
	 */
	private void doMarketingCouponSet(){

		//マーケティングクーポンマスタの保存（値が消えてしまう時のため）
		this.mcDtoList = new ArrayList<MarketingCouponDto>();
		this.mcDtoList.add(this.mcDto);

		//マーケティングクーポンマスタの値を画面に設定
		this.mcLimitFlg = this.mcDto.isMcLimitFlg();
		this.mcLimitDate = this.mcDto.getMcLimitDate();
		this.mcWariSyu = this.mcDto.getMcWariSyu();
		this.mcTitle = this.mcDto.getMcTitle();
		this.mcDiscountKbn = this.mcDto.getMcDiscountKbn();
		this.mcDiscountPrice = this.mcDto.getMcDiscountPrice();
		this.mcDiscountPercent = this.mcDto.getMcDiscountPercent();
		this.mcNote = this.mcDto.getMcNote();
		this.mcActive = this.mcDto.isMcActive();

		if (HmConst.MC_WARI_SYU_GOODS.equals(this.mcWariSyu)) {
			this.mcGoodsId = this.mcDto.getMcGoodsId();
			this.doGoodsSet();
		}
		if (HmConst.MC_WARI_SYU_ACCOUNT.equals(this.mcWariSyu)) {
			this.mcGoodsId = null;
			this.gdsGoodsId = null;
			this.gdsPublicGoodsCd = null;
			this.gdsGoodsName = null;
			this.gdsGoodsGroupName = null;
			this.gddGoodsPrice = null;
			this.goodsPriceFlg = true;
			this.gddPriceInputFlg = false;
		}

		//手動設定クーポン対象者消費者種別取得
		List<CouponTargetConsumerDto> ctcItems = this.hmma02631Logic.selectCouponTargetConsumer(this.getHansokuUserDto().getCompanyCd(), this.mcDto.getMcCouponMastNo());

		//手動設定クーポン対象者消費者種別により対応する各チェックボックスの設定を行う
		for(CouponTargetConsumerDto ctcDto : (List<CouponTargetConsumerDto>) ctcItems){

			for(ConsumerKbnDto dtoConsumerKbnDto : this.consumerKbnItems) {
				if(ctcDto.getCtcConsumerKbn().equals(dtoConsumerKbnDto.getConsumerKbnCd())){
					dtoConsumerKbnDto.setChkConsumerKbn(true);
					break;
				}
			}
		}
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

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup,psmAutoMarketingDisp,selectTenpoGroupName")
	public Class doHmma02614() {

		//手動クーポン画面
		return Hmma02614Page.class;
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
	 * 消費者種別クラス
	 * @return
	 */
	public String getConsumerKbnAreaStyleClass() {
		String style = "fleft checkboxColor ";
		String sex = this.consumerKbnItems.get(this.consumerKbnIndex).getSex();
		if(HmConst.SEX_MAN.equals(sex)) {
			style += "checkMan";
		} else if(HmConst.SEX_WOMAN.equals(sex)) {
			style += "checkWoman";
		}
		return style;
	}

	/**
	 * 年代種別改行判定
	 * @return
	 */
	public boolean isConsumerKbnBr() {
		int mod = (consumerKbnIndex + 1) % CONSUMER_KBN_BR_SIZE;
		if(0 == mod) return true;
		return false;
	}

}