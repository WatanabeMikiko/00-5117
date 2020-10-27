/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.text.ParseException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuGroupItemLayoutDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 顧客グループ項目顧客データ登録
 * @author ikemoto
 *
 */
public class Hmma01794Page extends Hmma01790Page {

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
	public transient Hmma01794Logic hmma01794Logic;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/

	/**
	 * チェックボックスの値が取れないのでhiddenとcheckboxを使う
	 * この変数はcheckbox用。
	 */
	public boolean itemColumnCheck;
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

		//登録済項目の取得
		kokyakuGroupItemLayoutDtoItems = hmma01794Logic.getKokyakuGroupItemLayoutList(this.hansokuUserDto.getCompanyCd(), kokyakuCd, selKokyakuGroupCode);

		//顧客管理グループリンク情報の取得
		kokyakuKanriGroupDtoItems = this.hmma01794Logic.getKokyakuGrpTub(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);

		//顧客区分
		KokyakuDto kokyakuDto = hmma01794Logic.getKokyakuInfo(hansokuUserDto.getCompanyCd(), kokyakuCd);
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

		return null;
	}

	/**
	 * 顧客グループ項目更新
	 * @return
	 */
	public Class doUpdate() throws ParseException {

		//入力チェック
		if (hmma01794Logic.validateErr(this.hansokuUserDto.getCompanyCd(), kokyakuCd, selKokyakuGroupCode, kokyakuGroupItemLayoutDtoItems)) {
			return null;
		}

		// 更新
		hmma01794Logic.doUpdate(this.hansokuUserDto.getCompanyCd(), kokyakuCd, selKokyakuGroupCode, kokyakuGroupItemLayoutDtoItems);

		return Hmma01793Page.class;
	}

	/**
	 * 顧客グループタブ項目
	 * @return
	 */
	public Class doHmma01793() {

		if (kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {
        	selKokyakuGroupCode = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
    		return Hmma01793Page.class;
		} else {
			return null;
		}
	}

	/**
	 * 詳細画面に戻る
	 * @return
	 */
	public Class doBackHmma01793() {

		return Hmma01793Page.class;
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

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * 入力チェック
	 * @return
	 */
	public boolean isValidateErr() {

		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

		if (kokyakuGroupItemLayoutDto == null || kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems() == null) {
			return false;
		}

		if (kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems().get(kokyakuGroupItemDtoIndex).isValidateErrFlg()) {
			return true;
		} else {
			return false;
		}
	}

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
		return 	"linkSubmit('includeChildBody:hmma01794Form:kokyakuKanriGroupDtoItems:" + this.kokyakuKanriGroupDtoIndex + ":doHmma01793');";
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * @return itemColumnCheck
	 */
	public boolean isItemColumnCheck() {

		//hiddenへの出力はHmma01790Pageでやる
		//ここでは、同じ値をcheckboxにも出力する
		if (kokyakuGroupItemLayoutDtoItems != null) {
    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

    		if (kokyakuGroupItemLayoutDto == null || kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems() == null) {
    			return false;
    		}

    		if ("true".equals(kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems().get(kokyakuGroupItemDtoIndex).getItemColumnValue())) {
    			return true;
    		} else {
    			return false;
    		}
		}
		return false;
	}


}
