/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 特定機材編集
 *
 * @author ikemoto
 *
 */
public class Hmma024A1Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 機材名
	 */
	@SubapplicationScope
	@Required(target="doUpdateHmma024A1")
	@Length(maximum=100, target="doUpdateHmma024A1")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdateHmma024A1")
	public String seEquipmentName;

	/**
	 * 機材名フリガナ
	 */
	@SubapplicationScope
	@Required(target="doUpdateHmma024A1")
	@Length(maximum=100, target="doUpdateHmma024A1")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　０-９]*$", target="doUpdateHmma024A1")
	public String seEquipmentNameFurigana;

	/**
	 * 機材名略称
	 */
	@SubapplicationScope
	@Length(maximum=5, target="doUpdateHmma024A1")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdateHmma024A1")
	public String seEquipmentNameShort;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗ごと数量一覧
	 */
	@SubapplicationScope
	public List<SpecificEquipmentQuantityDto> specificEquipmentQuantityItems;

	/**
	 * 機材ID（パラメータ用）
	 */
	@SubapplicationScope
	public Integer equipmentId4Param;

	/**
	 * 初期表示フラグ
	 */
	@SubapplicationScope
	public boolean initFlg;

	/**
	 * タイトル用特定機材名
	 */
	@PageScope
	public String titleSeEquipmentName;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma024A1Logic hmma024A1Logic;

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
		if (this.equipmentId4Param != null && this.initFlg) {

			this.hmma024A1Logic.getSpecificEquipment(this);
			//店舗ごと数量の初期化
			this.specificEquipmentQuantityItems = null;

			//タイトル用特定機材名（seEquipmentNameと別にしないとバリデータに引っかからなかった）
			this.titleSeEquipmentName = this.seEquipmentName;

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

		if(this.isTenpo()){



		}

		return null;
	}


	/**
	 * 店舗ごと最大数設定
	 * @return
	 */
	public Class<?> doHmma024A2(){
		return Hmma024A2Page.class;
	}

	/**
	 * 保存
	 * @return
	 */
	public Class<?> doUpdateHmma024A1(){

		//特定機材登録
		hmma024A1Logic.updSpecificEquipment(this);

    	this.seEquipmentName = null;
    	this.seEquipmentNameFurigana = null;
    	this.seEquipmentNameShort = null;
		this.specificEquipmentQuantityItems = null;

		return Hmma02495Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

    	this.seEquipmentName = null;
    	this.seEquipmentNameFurigana = null;
    	this.seEquipmentNameShort = null;
		this.specificEquipmentQuantityItems = null;

		return Hmma02498Page.class;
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


}

