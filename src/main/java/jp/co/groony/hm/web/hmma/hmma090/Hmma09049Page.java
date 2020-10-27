/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma090/Hmma09049Page.java,v 1.5 2010/09/07 03:53:33 anzawa Exp $
 * VERSION   : $Revision: 1.5 $
 * DATE      : $Date: 2010/09/07 03:53:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PosSystemManageDto;

/**
 * 会員募集設定 ロジック
 * @author kakuta
 */
public class Hmma09049Page extends Hmma090Page{
	/*-----------------------------------------------*/
	/*-画面入力項目									-*/
	/*-----------------------------------------------*/
	/**
	 * 会員募集区分(TRUE:する、FLASE:しない)
	 */
	@PageScope
	public boolean psmKaiinRecruitKbn;

	/*-----------------------------------------------*/
	/*-画面表示項目									-*/
	/*-----------------------------------------------*/
	/**
	 * 店舗インデックス
	 */
	@PageScope
	public int posSystemManageIndex;

	/**
	 * 会員募集設定リスト
	 */
	@SubapplicationScope
	public List<PosSystemManageDto> posSystemManageItems;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用店舗名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

//	/**
//	 * LiveMembersアプリ版 QRコード印字(TRUE:使用する、FALSE:使用しない)
//	 */
//	@SubapplicationScope
//	public boolean psmLiveMembersQrKbn;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

	/*-----------------------------------------------*/
	/*-画面メンバ									-*/
	/*-----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09049";

	/**
	 * 画面ロジック
	 */
	public  Hmma09049Logic hmma09049Logic;

	/*-----------------------------------------------*/
	/*-メソッド										-*/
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
			this.hmma09049Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		if (this.posSystemManageItems == null) {
			this.posSystemManageItems = this.hmma09049Logic.getPosSystemManage(this.getHansokuUserDto());
		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = this.hmma09049Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

    	//LM設定の権限
    	this.hmma09049Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma09049Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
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
	 * 設定するボタン
	 * @return
	 */
	public Class doSetPsmKaiinrecruitKbn() {
		this.hmma09049Logic.update(this);
		FacesMessageUtil.addInfoMessage("Iapp1909");
		return null;
	}


	/*-----------------------------------------------*/
	/*-画面遷移										-*/
	/*-----------------------------------------------*/

	/**
	 * 新規会員用クーポン設定遷移
	 * @return
	 */
	public Class doHmma09054() {

		this.officeCd = this.posSystemManageItems.get(this.posSystemManageIndex).getOfficeCd();
		this.ofName = this.posSystemManageItems.get(this.posSystemManageIndex).getOfName();

		return Hmma09054Page.class;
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

	/**
	 * クーポンを発行
	 * @return
	 */
	public boolean isCoupon(){
		if(this.posSystemManageItems.get(this.posSystemManageIndex).getPsmKaiinCouponMastNo() != null){

			return 0 != this.posSystemManageItems.get(this.posSystemManageIndex).getPsmKaiinCouponMastNo();
		}
		return false;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 色変え
	 */
	public String getPosSystemManageRowStyleClass(){

		String ret = "";

		//奇数行
		if((this.posSystemManageIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * 会員募集クリック
	 */
	public String getPsmKaiinRecruitKbnOnclick(){

		return "pkkClick(" + this.posSystemManageIndex + ");";
	}

	/**
	 * 削除ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma09054LinkClass() {

		if (this.posSystemManageItems.get(this.posSystemManageIndex).isPsmKaiinRecruitKbn()) {
			return "btn_s btn_4c_s";
		} else {
			return "btn_s btn_4c_s_disabled";
		}
	}

//	/**
//	 * 活性・不活性化によるクラス指定
//	 * @return
//	 */
//	public String getPsmLiveMembersQrKbnCodeClass() {
//
//		if (this.posSystemManageItems.get(this.posSystemManageIndex).isPsmKaiinRecruitKbn()) {
//			return "ml2";
//		} else {
//			return "ml2 disabled";
//		}
//	}
//
//	/**
//	 * disabled判定
//	 * @return
//	 */
//	public boolean getPsmLiveMembersQrKbnDisabled(){
//
//		if (this.posSystemManageItems.get(this.posSystemManageIndex).isPsmKaiinRecruitKbn()){
//			return false;
//		}else{
//			return true;
//		}
//	}

	/**
	 * 新規会員用クーポン設定ボタン使用可/不可
	 * @return
	 */
	public boolean getDoHmma09054Disabled(){

		return !this.posSystemManageItems.get(this.posSystemManageIndex).isPsmKaiinRecruitKbn();
	}

	/**
	 * 新規会員用クーポン設定ボタンのオンクリックイベント
	 * @return
	 */
	public String getDoHmma09054LinkOnclick(){

		return "linkSubmit('includeChildBody:hmma09049Form:posSystemManageItems:" + this.posSystemManageIndex + ":doHmma09054')";
	}
}
