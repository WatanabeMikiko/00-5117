/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;


import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CouponListDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * クーポン詳細
 * @author shirokawa
 *
 */
public class Hmma02220Page extends HmmaPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
	/**
	 * 発行クーポン一覧DTOリスト
	 */
	@SubapplicationScope
	public List<CouponListDto> clItems;
	
	/**
	 * 発行クーポン一覧リストインデックス
	 */
	@PageScope
	public int clIndex;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	
	/**
	 * 自動設定or手動設定（表示用）
	 */
	@PageScope
	public String pctCouponKbnDisp;
	
	/**
	 * タイトル（表示用）
	 */
	@PageScope
	public String pctTitleDisp;
	
	/**
	 * 適応期限（表示用）
	 */
	@PageScope
	public String pctLimitDisp;
	
	/**
	 * 割引種別（表示用）
	 */
	@PageScope
	public String pctWariSyuGoodsDisp;
	
	/**
	 * 割引（表示用）
	 */	
	@PageScope
	public String pctDiscountDisp;
	
	/**
	 * 備考（表示用）
	 */
	@PageScope
	public String pctNoteDisp;
	
	/**
	 * 店舗グループNO（表示用）
	 */
	@PageScope
	public String tenpoGroupNameDisp;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	
	/**
	 * 発行時自動設定or手動設定
	 */
	@PageScope
	public String pctCouponKbn;
	
	/**
	 * 発行時タイトル
	 */
	@PageScope
	public String pctTitle;
	
	/**
	 * 発行時適応期限有無
	 */
	@PageScope
	public boolean pctLimitFlg;
	
	/**
	 * 発行時適応期限
	 */
	@PageScope
	public Timestamp pctLimitDate;
	
	/**
	 * 発行時割引種別
	 */
	@PageScope
	public String pctWariSyu;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;
	
	/**
	 * 発行時割引区分
	 */	
	@PageScope
	public String pctDiscountKbn;

	/**
	 * 発行時割引円
	 */	
	@PageScope
	public Integer pctDiscountPrice;
	
	/**
	 * 発行時割引％引き
	 */	
	@PageScope
	public Integer pctDiscountPercent;
	
	/**
	 * 発行時レシートに印字する備考
	 */
	@PageScope
	public String pctNote;
	
	/**
	 * 店舗グループNO
	 */
	@PageScope
	public Integer tenpoGroupNo;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 自動設定フラグ
	 */
	@PageScope
	public boolean autoFlg;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02220";
	
	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;
	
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
		
		
		CouponListDto clDto = this.clItems.get(this.clIndex);
		this.pctCouponKbn = clDto.getPctCouponKbn();
		this.pctTitle = clDto.getPctTitle();
		this.pctLimitFlg = clDto.isPctLimitFlg();
		this.pctLimitDate = clDto.getPctLimitDate();
		this.pctWariSyu = clDto.getPctWariSyu();
		this.gdsGoodsName = clDto.getGdsGoodsName();
		this.pctDiscountKbn = clDto.getPctDiscountKbn();
		this.pctDiscountPrice = clDto.getPctDiscountPrice();
		this.pctDiscountPercent = clDto.getPctDiscountPercent();
		this.pctNote = clDto.getPctNote();
		this.tenpoGroupNo = clDto.getTenpoGroupNo();
		
		if(this.pctCouponKbn.equals(HmConst.MC_COUPON_KBN_AUTO)){
			this.pctCouponKbnDisp = "自動設定";
			this.autoFlg = true;
		}else{
			this.pctCouponKbnDisp = "手動設定";
			this.autoFlg = false;
		}
		
		if(!this.autoFlg){
			this.pctTitleDisp = this.pctTitle;
		}
		
		if(this.pctLimitFlg){
			this.pctLimitDisp = GrDate.timestampToStr(this.pctLimitDate, "yyyy/MM/dd");
		}else{
			this.pctLimitDisp = "無期限";
		}
		
		if(!this.autoFlg){
			if(this.pctWariSyu.equals(HmConst.MC_WARI_SYU_GOODS)){
				this.pctWariSyuGoodsDisp = "商品　" + this.gdsGoodsName;
			}else{
				this.pctWariSyuGoodsDisp = "会計";
			}
		}
		
		if(this.pctDiscountKbn.equals(HmConst.MC_DISCOUNT_KBN_YEN)){
			this.pctDiscountDisp = this.pctDiscountPrice + "円引き";
		}else{
			this.pctDiscountDisp = this.pctDiscountPercent + "%引き";
		}
		
		this.pctNoteDisp = this.pctNote;
		
		this.tenpoGroupNameDisp = this.tenpoGroupLogic.getTenpoGroupDto(this.tenpoGroupNo).getTenpoGroupName();
		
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
		
		return null;
	}
		
	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
	}
	
}