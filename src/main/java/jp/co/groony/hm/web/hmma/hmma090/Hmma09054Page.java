/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma090/Hmma09054Page.java,v 1.3 2010/09/07 03:53:33 anzawa Exp $
 * VERSION   : $Revision: 1.3 $
 * DATE      : $Date: 2010/09/07 03:53:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.hm.dto.PosSystemManageDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 会員募集設定 ロジック
 * @author kakuta
 */
public class Hmma09054Page extends Hmma090Page{
/*-----------------------------------------------*/
/* 画面入力項目									 */
/*-----------------------------------------------*/

/*-----------------------------------------------*/
/* 画面表示項目									 */
/*-----------------------------------------------*/
	/**
	 * 会員募集設定リスト
	 */
	@SubapplicationScope
	public List<PosSystemManageDto> posSystemManageItems;


	/**
	 * マーケティングクーポンインデックス
	 */
	@PageScope
	public int marketingCouponIndex;

	/**
	 * マーケティングクーポンリスト
	 */
	@PageScope
	public List<MarketingCouponDto> marketingCouponItems;

	/**
	 * タイトル
	 */
	@PageScope
	public String mcTitle;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * クーポンマスタ番号
	 */
	@SubapplicationScope
	public Integer mcCouponMastNoSelected;

/*-----------------------------------------------*/
/* 画面メンバ										 */
/*-----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09054";

	/**
	 * 画面ロジック
	 */
	public  Hmma09054Logic hmma09054Logic;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 画面モード
	 */
	@SubapplicationScope
	public String screenMode;

	/**
	 * マーケティングクーポンDto
	 */
	@SubapplicationScope
	public MarketingCouponDto marketingCouponDto;

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;
/*-----------------------------------------------*/
/* メソッド											 */
/*-----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
/*
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
*/
		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09054Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//新規会員用クーポン一覧取得
		this.marketingCouponItems =
			hmma09054Logic.getCouponList(this.getHansokuUserDto().getCompanyCd());

		//発行するクーポンを選択
		if (this.mcCouponMastNoSelected == null) {
			for (PosSystemManageDto psmDto : this.posSystemManageItems) {
				if (this.officeCd.equals(psmDto.getOfficeCd())) {
					this.mcCouponMastNoSelected = psmDto.getPsmKaiinCouponMastNo();
				}
			}
		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = this.hmma09054Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

    	//LM設定の権限
    	this.hmma09054Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma09054Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "6");

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 削除ボタン
	 * @return
	 */
	public Class doDelete() {

		MarketingCouponDto mcDto = this.marketingCouponItems.get(this.marketingCouponIndex);

		if (hmma09054Logic.chkUseMcCouponMastNo(
				this.getHansokuUserDto().getCompanyCd(), this.officeCd, mcDto.getMcCouponMastNo())) {
			FacesMessageUtil.addInfoMessage("Wapp1910");
		} else {

			//選択しているクーポンを削除する場合、「クーポンを発行しない」にする。
			if (mcDto.getMcCouponMastNo().equals(this.mcCouponMastNoSelected)) {
				this.mcCouponMastNoSelected = 0;
			}

			//クーポン削除
			this.hmma09054Logic.delMarketingCoupon(mcDto);

			//新規会員用クーポン一覧取得
			this.marketingCouponItems =
				hmma09054Logic.getCouponList(this.getHansokuUserDto().getCompanyCd());

			List<Object> olist = new ArrayList<Object>();
			olist.add(mcDto.getMcTitle());
			FacesMessageUtil.addInfoMessage("Iapp1910", olist.toArray());
		}

		return null;
	}

	/**
	 * 設定するボタン
	 * @return
	 */
	@TakeOver(type = TakeOverType.EXCLUDE, properties = "mcCouponMastNoSelected")
	public Class doSetCoupon() {

		for (PosSystemManageDto psmDto : posSystemManageItems) {
			if (this.officeCd.equals(psmDto.getOfficeCd())) {
				psmDto.setPsmKaiinCouponMastNo(this.mcCouponMastNoSelected);
				break;
			}
		}

		return Hmma09049Page.class;
	}

/*-----------------------------------------------*/
/* 画面遷移										 */
/*-----------------------------------------------*/

	/**
	 * 新規会員用クーポンの追加遷移
	 * @return
	 */
	public Class doHmma09055() {

		this.screenMode = HmConst.MC_INPUT_MODE;

		this.marketingCouponDto = null;

		return Hmma09055Page.class;
	}

	/**
	 * 新規会員用クーポンの追加遷移
	 * @return
	 */
	public Class doHmma09055Edit() {

		this.screenMode = HmConst.MC_EDIT_MODE;

		this.marketingCouponDto =
			this.marketingCouponItems.get(this.marketingCouponIndex);

		return Hmma09055Page.class;
	}

/*----------------------------------------------*/
/* プロパティ								　　		*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * クーポンを発行
	 * @return
	 */
	public boolean isCoupon(){

		return 0 != this.marketingCouponItems.get(this.marketingCouponIndex).getMcCouponMastNo();
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/
	/**
	 * 色変え
	 */
	public String getMarketingCouponrowStyleClass(){

		return (this.marketingCouponIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null ;
	}

	/**
	 * クーポンマスタ番号
	 * @return
	 */
	public String getMcCouponMastNoValue(){

		return this.marketingCouponItems.get(this.marketingCouponIndex).getMcCouponMastNo().toString();
	}

	/**
	 * クーポン編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getDoHmma09055EditLinkOnclick(){

		return "linkSubmit('includeChildBody:hmma09054Form:marketingCouponItems:" + this.marketingCouponIndex + ":doHmma09055Edit')";
	}

	/**
	 * 削除ボタンのオンクリックイベント
	 * @return
	 */
	public String getDoDeleteLinkOnclick(){

		return "linkSubmit('includeChildBody:hmma09054Form:marketingCouponItems:" + this.marketingCouponIndex + ":doDelete')";
	}
}
