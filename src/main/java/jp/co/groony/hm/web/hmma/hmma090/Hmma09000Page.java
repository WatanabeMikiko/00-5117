/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;


import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.web.hmma.hmma028.CustomizeReservationReceptFunction;
import jp.co.groony.hm.web.hmma.logic.KarteLogic;
import jp.co.groony.hm.web.layout.UserServiceExpDto;

/**
 * マスタメンテTOP
 * @author T.Anzawa
 *
 */
public class Hmma09000Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 利用会社DTO
	 */
	public KounyuServiceDto kounyuServiceDto;

	/**
	 * ECサイトの契約有無
	 */
	@PageScope
	public boolean ecSiteAble;

	/**
	 * 権限(スタッフ管理)
	 */
	@PageScope
	public boolean doHmma090StaffAuthFlg;

	/**
	 * 権限(営業管理)
	 */
	@PageScope
	public boolean doHmma090EigyoAuthFlg;

	/**
	 * 権限(予約管理設定)
	 */
	@PageScope
	public boolean doHmma090ReserveAuthFlg;

	/**
	 * 権限(POSレジ用設定)
	 */
	@PageScope
	public boolean doHmma090PosRegAuthFlg;

	/**
	 * 権限(POSレジ用初期設定)
	 */
	@PageScope
	public boolean doHmma090PosRegInitAuthFlg;

	/**
	 * 権限(電子カルテ用初期設定)
	 */
	@PageScope
	public boolean doHmma090TabletInitAuthFlg;

	/**
	 * 権限(顧客用設定)
	 */
	@PageScope
	public boolean doHmma090CustomAuthFlg;

	/**
	 * 権限(商品用設定)
	 */
	@PageScope
	public boolean doHmma090GoodsAuthFlg;

	/**
	 * 権限(特定継続的役務提供用設定)
	 */
	@PageScope
	public boolean doHmma090ServiceAuthFlg;

	/**
	 * ECサイト表示権限用
	 */
	@PageScope
	public List<UserServiceExpDto> ecPotalItems;

	/**
	 * 最強管理者フラグ
	 */
	@PageScope
	public boolean haAdminUserFlgMenu;

	/**
	 * 売上レポートメール設定カスタマイズ
	 */
	@PageScope
	public boolean hmma09012Customize;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09000";

	/**
	 * 画面ロジック
	 */
	public transient Hmma09000Logic hmma09000Logic;

	/**
	 * 電子カルテ用共通ロジック
	 */
	public transient KarteLogic karteLogic;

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

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09000Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

    	//ECサイトの契約有無
    	ecSiteAble = hmma09000Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_EC);

    	//最強管理者フラグ
    	this.haAdminUserFlgMenu = this.getHansokuUserDto().isHaAdminUserFlg();

	    //最高管理者じゃなければECサイト設定の利用権限確認
	    if(this.haAdminUserFlgMenu != true){
			this.ecPotalItems =
				this.hmma09000Logic.selectByDisp(
					this.hansokuUserDto.getHaUserId(),
					this.hansokuUserDto.getCompanyCd(),
					HmConst.FUNC_CD_EC_SITE_AUTH
				);
	    }

    	boolean isPosUsed = this.hmmaCommonLogic.isOwn(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_POS);
    	boolean isKarteUsed = this.hmmaCommonLogic.isOwn(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_TABLET);
    	boolean isUserKarte = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(),
    			this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_TABLET, HmConst.FUNC_CD_KARTE_AUTH);

    	// 権限の取得
    	this.doHmma090StaffAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma090Staff");
    	this.doHmma090EigyoAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma090Eigyo");
    	this.doHmma090ReserveAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma090Reserve");
    	//LM設定の権限
    	this.hmma09000Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	if (isPosUsed) {
    		// POSのサービス権限がある場合
        	this.doHmma090PosRegAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma090PosReg");
        	this.doHmma090PosRegInitAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma090PosRegInit");
    	}
    	if ((isKarteUsed && this.hansokuUserDto.isHaAdminUserFlg()) || (isKarteUsed && isUserKarte)) {
    		// 責任者権限または電子カルテのサービス権限がある場合
        	this.doHmma090TabletInitAuthFlg = this.karteLogic.isHaveAuthority(this.hansokuUserDto.getTenpoGroupNo(), HmConst.SERVICE_CD_TABLET);
    	}
    	this.doHmma090CustomAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma090Custom");
    	this.doHmma090GoodsAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma090Goods");
    	this.doHmma090ServiceAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma090Service");

    	// メニュー表示が１つもなくなってしまうので、会員ページ予約受付設定が非表示の場合はエリアごと表示しない
    	if(!isHmma09080able()) {
    		this.doHmma090ReserveAuthFlg = false;
    	}

    	// カスタマイズ受付票番号設定ボタン表示設定
		CustomizeReservationReceptFunction customizeReservationReceptFunction = this.hmma09000Logic
				.isCustomizeReservationReceptDisplay(this.getHansokuUserDto().getCompanyCd());
    	this.customDispON = customizeReservationReceptFunction.getCustomDispON();

		this.hmma09012Customize = HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_SALESMAIL));

		return null;
	}
	@PageScope
	public boolean customDispON;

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

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		return null;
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
	 * ECサイト設定表示の有無
	 * @return
	 */
	public boolean isEcPotal() {

		//ECサイトポータルかECサイト設定の契約有の場合、権限チェックをする
		if(ecSiteAble == true) {
			//ECサイトの契約有の場合、且つ最高管理者の場合は表示
			if(this.haAdminUserFlgMenu != true){
				////ECサイトの契約有の場合、且つ最高管理者でない場合、且つECサイト設定権限がある場合は表示
				if(this.ecPotalItems.size() != 0 ){
					 return true;
				} else {
					return false;
				}
			} else {
				return true;
			}
		} else {
			return false;
		}
	}
}
