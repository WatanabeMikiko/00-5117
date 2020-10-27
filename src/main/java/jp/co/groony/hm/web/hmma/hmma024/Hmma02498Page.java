/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;

import java.io.IOException;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 特定機材詳細
 * @author ikemoto
 *
 */
public class Hmma02498Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 機材名
	 */
	@PageScope
	public String seEquipmentName;

	/**
	 * 機材名フリガナ
	 */
	@PageScope
	public String seEquipmentNameFurigana;

	/**
	 * 機材名略称
	 */
	@PageScope
	public String seEquipmentNameShort;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 機材ID（パラメータ用）
	 */
	@SubapplicationScope
	public Integer equipmentId4Param;

	/**
	 * 初期表示フラグ（次画面での画面項目を初期表示のみ取得するために使用）
	 */
	@SubapplicationScope
	public boolean initFlg;

	/**
	 * 商品管理編集権限フラグ
	 */
	@PageScope
	public boolean authGoodsEdit;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02498Logic hmma02498Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02400";


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(!this.isTenpo()){

			throw new SRuntimeException("Wapp0015");
		}

		//特定機材の取得
		if (equipmentId4Param != null) {
			hmma02498Logic.getSpecificEquipment(this);
		}

		this.initFlg = false;

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//商品管理編集権限取得
		this.authGoodsEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_EDIT);


		if(this.isTenpo()){



		}

		return null;
	}

	/**
	 * 店舗ごと最大数設定
	 * @return
	 */
	public Class<?> doHmma02499(){
		return Hmma02497Page.class;
	}

	/**
	 * 編集
	 * @return
	 */
	public Class<?> doHmma024A1(){

		this.initFlg = true;
		return Hmma024A1Page.class;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02499Onclick() {

		return "callHmma02499(" + equipmentId4Param + ");";
	}

	/**
	 * 略称の有無
	 * @return
	 */
	public boolean isBlankNameShort() {

		if (GrStr.isBlank(this.seEquipmentNameShort)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 特定機材追加ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoInsertLinkClass() {

		if (this.authGoodsEdit) {
			return "btn btn_4c centerAuto";
		} else {
			return "btn btn_4c_disabled centerAuto";
		}

	}

	/**
	 * 特定機材並び替えのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma024A1Disabled() {

		//権限チェック
		if(this.authGoodsEdit){
			return false;
		}
		return true;
	}


}

