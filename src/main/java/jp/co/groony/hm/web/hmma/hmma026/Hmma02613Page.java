/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;


import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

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
 * レコメンド分析用クーポン
 * @author shirokawa
 *
 */
public class Hmma02613Page extends Hmma026Page {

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
	@TimestampConverter(pattern="yyyy/MM/dd",target="doSetting")
	@PageScope
	public Timestamp mcLimitDate;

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

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 自動マーケティング期間（表示用）
	 */
	@SubapplicationScope
	public String psmAutoMarketingDisp;
//	/**
//	 * 自動マーケティング管理
//	 */
//	@PageScope
//	public AutoMarketingDto amDto;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * マーケティングクーポンマスタ
	 */
	@PageScope
	public MarketingCouponDto mcDto;
	
//	/**
//	 * マーケティングクーポンマスタ リスト
//	 */
//	@PageScope
//	public List<MarketingCouponDto> mcDtoList;
	
//	/**
//	 * 店舗グループネーム
//	 */
//	@SubapplicationScope
//	public String selectTenpoGroupName;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02613Logic hmma02613Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02613";
	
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
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//登録済みのマーケティングクーポン（自動）を取得
		this.mcDto = this.hmma02613Logic.selectMarketingCouponAuto(this.getHansokuUserDto().getCompanyCd(),Integer.valueOf(this.schTenpoGroup));
		
//		//マーケティングクーポンマスタの保存（値が消えてしまう時のため）
//		this.mcDtoList = new ArrayList<MarketingCouponDto>();
//		this.mcDtoList.add(this.mcDto);
		
		if(this.mcDto == null){
			//登録済みマーケティングクーポン（自動）が無い場合、初期値を設定
			this.mcLimitFlg = true;
			this.mcDiscountKbn = HmConst.MC_DISCOUNT_KBN_YEN;
			this.mcActive = true;
		}else{
			//登録済みマーケティングクーポン（自動）が有る場合、その値を設定。
			this.mcLimitFlg = this.mcDto.isMcLimitFlg();
			this.mcLimitDate = this.mcDto.getMcLimitDate();
			this.mcDiscountKbn = this.mcDto.getMcDiscountKbn();
			this.mcDiscountPercent = this.mcDto.getMcDiscountPercent();
			this.mcDiscountPrice = this.mcDto.getMcDiscountPrice();
			this.mcNote = this.mcDto.getMcNote();
			this.mcActive = this.mcDto.isMcActive();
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
		
		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
		
		//自動マーケティング期間の設定
		//this.amDto = this.hmma02613Logic.selAutoMarketingByTenpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		if(this.psmAutoMarketingPFrom != null && this.psmAutoMarketingPTo != null){
			this.psmAutoMarketingDisp = "自動マーケティング期間  " + GrDate.timestampToStr(this.psmAutoMarketingPFrom,"yyyy/MM/dd") + " ～ " + GrDate.timestampToStr(this.psmAutoMarketingPTo,"yyyy/MM/dd");
		}
		
		return null;
	}
	
	/**
	 * 登録
	 */
	public Class doSetting() throws Exception{
		
//		//マーケティングクーポンマスタの復元
//		this.mcDto = this.mcDtoList.get(0);
		
		//適応期限無の場合、適応期限の値を消す
		if(!this.mcLimitFlg){
			this.mcLimitDate = null;
		}
		
		//割引区分で設定されなかった方の値を消す
		if(this.mcDiscountKbn.equals("1")){
			//割引区分が円の場合、割引％引きの値を消す
			this.mcDiscountPercent = null;
		}else{
			//割引区分が％引きの場合、割引円の値を消す
			this.mcDiscountPrice = null;
		}
		
		//マーケティングクーポンマスタ設定
		this.hmma02613Logic.setMarketingCoupon(this);
		
		return Hmma02613Page.class;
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
	
}