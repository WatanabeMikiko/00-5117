/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;
import jp.co.groony.hm.dto.KokyakuGroupItemLayoutDto;
import jp.co.groony.hm.dto.KokyakuGroupItemOptionDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 顧客グループ項目詳細
 * @author ikemoto
 *
 */
public class Hmma01793Page extends Hmma01790Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01703";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01793Logic hmma01793Logic;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/

	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;

	/**
	 * 顧客区分
	 */
	@PageScope
	public String kyaKbn;

	/**
	 * 電子カルテ権限フラグ
	 */
	@PageScope
	public boolean karteAuthFlg;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//権限設定
		this.setAuthority();

		//顧客区分
		KokyakuDto kokyakuDto = hmma01793Logic.getKokyakuInfo(hansokuUserDto.getCompanyCd(), kokyakuCd);
		if (kokyakuDto != null) {
			kyaKbn = kokyakuDto.getKyaKbn();
		}

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//登録済項目の取得
		kokyakuGroupItemLayoutDtoItems = hmma01793Logic.getKokyakuGroupItemLayoutList(this.hansokuUserDto.getCompanyCd(), kokyakuCd, selKokyakuGroupCode);

		//顧客管理グループリンク情報の取得
		kokyakuKanriGroupDtoItems = this.hmma01793Logic.getKokyakuGrpTub(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);

		this.karteAuthFlg = this.hmma01793Logic.getDspRole(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_TABLET)
				&& HmConst.KYA_KBN_KOJIN.equals(kyaKbn);

		return null;
	}

	/**
	 * 顧客グループタブ項目
	 * @return
	 */
	public Class doHmma01793() {

		if (kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {
        	selKokyakuGroupCode = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
    		return null;
		} else {
			return null;
		}
	}

	/**
	 * 顧客グループ項目情報更新画面に遷移
	 * @return
	 */
	public Class doHmma01794() {

		return Hmma01794Page.class;
	}

	/**
	 * 基本情報詳細画面に遷移
	 * @return
	 */
	public Class doKokyakuInfo() {

        selKokyakuGroupCode = null;
        if (HmConst.KYA_KBN_KOJIN.equals(kyaKbn)) {
        	return Hmma01703Page.class;
        } else {

        	return Hmma01704Page.class;
        }
	}

	/**
	 * @param リスト形式の入力値を返す
	 */
	public String getItemColumnSelectValue() {

		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

		if (kokyakuGroupItemLayoutDto != null) {
			kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();
			if (kokyakuGroupItemDtoItems != null) {
        		KokyakuGroupItemDto kokyakuGroupItemDto = kokyakuGroupItemDtoItems.get(kokyakuGroupItemDtoIndex);
        		if (kokyakuGroupItemDto != null) {
        			if (kokyakuGroupItemDto.getKokyakuGroupItemOptionDtoItems() != null) {
            			for (KokyakuGroupItemOptionDto kokyakuGroupItemOptionDto : kokyakuGroupItemDto.getKokyakuGroupItemOptionDtoItems()) {
            				if (kokyakuGroupItemOptionDto.getValue().equals(kokyakuGroupItemDto.getItemColumnValue())) {
            					return kokyakuGroupItemOptionDto.getLabel();
            				}
    					}
        			}
        		}
			}
		}
		return null;
	}

	/**
	 * 電子カルテ画面遷移
	 * @return
	 */
	public Class doHmma01709() {
		return Hmma01709Page.class;
	}

	/**
	 * 電子カルテ画面遷移
	 * @return
	 */
	public Class doHmma01710() {
		
		return Hmma01710Page.class;
	}
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * 顧客グループタブオンクリックイベント
	 * @return
	 */
	public String getkokyakuGroupTubOnclick() {

		//自画面以外はオンクリック可能
		if (kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {

        	Integer tubKGrpCd = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
			if (selKokyakuGroupCode != null && tubKGrpCd.compareTo(selKokyakuGroupCode) == 0) {
				return "";
			}
		}
		return 	"linkSubmit('includeChildBody:hmma01793Form:kokyakuKanriGroupDtoItems:" + this.kokyakuKanriGroupDtoIndex + ":doHmma01793');";
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}
