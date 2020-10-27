/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 特定機材登録
 *
 * @author ikemoto
 *
 */
public class Hmma02496Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 機材名
	 */
	@SubapplicationScope
	@Required(target="doInsertHmma02496")
	@Length(maximum=100, target="doInsertHmma02496")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsertHmma02496")
	public String seEquipmentName;

	/**
	 * 機材名フリガナ
	 */
	@SubapplicationScope
	@Required(target="doInsertHmma02496")
	@Length(maximum=100, target="doInsertHmma02496")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　０-９]*$", target="doInsertHmma02496")
	public String seEquipmentNameFurigana;

	/**
	 * 機材名略称
	 */
	@SubapplicationScope
	@Length(maximum=5, target="doInsertHmma02496")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsertHmma02496")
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
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02496Logic hmma02496Logic;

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
	public Class<?> doHmma02497(){
		return Hmma02497Page.class;
	}

	/**
	 * 保存
	 * @return
	 */
	public Class<?> doInsertHmma02496(){

		//店舗ごと機材数量が未設定ならばエラー
		if (this.specificEquipmentQuantityItems == null) {

			throw new SRuntimeException("Eapp1265");
		}

		//特定機材登録
		hmma02496Logic.insSpecificEquipment(this);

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

		return Hmma02495Page.class;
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

