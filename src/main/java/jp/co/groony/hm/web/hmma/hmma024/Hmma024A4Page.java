/**
 * マスタメンテ
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 特定機材並び替え 画面
 *
 * @author ikemoto
 *
 */
public class Hmma024A4Page extends Hmma024Page {


    /*----------------------------------------------*/
    /* 画面保持項目									*/
    /*----------------------------------------------*/

	/**
	 * オフィスコード（パラメータ用）
	 */
	@SubapplicationScope
	public Integer officeCd4Param;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma024A4Logic hmma024A4Logic;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 特定機材表示順一覧
	 */
	@PageScope
	public List<SpecificEquipmentQuantityDto> specificEquipmentQuantityItems;

	/**
	 * 特定機材表示順 Index
	 */
	@PageScope
	public int specificEquipmentQuantityIndex;

	/**
	 * 機材ID
	 */
	@PageScope
	public Integer equipmentId;

	/**
	 * 機材名
	 */
	@PageScope
	public String seEquipmentName;

	/**
	 * 店舗ごと機材数量
	 */
	@PageScope
	public Integer seqEquipmentQuantity;

	/**
	 * 表示順序
	 */
	@PageScope
	public Integer dspOrder;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化
	 * @return Class
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){

			//店舗名
			OfficeDto officeDto = this.hmma024A4Logic.getOffceDto(this.officeCd4Param);
			this.ofName = officeDto.getOfName();
			officeDto = null;

			//特定機材一覧
			this.specificEquipmentQuantityItems = this.hmma024A4Logic.getSpecificEquipmentQuantityDtoList(this.getHansokuUserDto().getCompanyCd(), this.officeCd4Param);

		}

		return null;
	}

	/**
	 * 保存
	 * @return Class
	 */
	public Class<?> doUpdateHmma024A4() {

		this.hmma024A4Logic.updSpecificEquipmentQuantity(this);

		//システム更新OKのときメッセージの表示
		FacesMessageUtil.addInfoMessage("Iapp000e");

		return null;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		return Hmma024A3Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* レイアウト									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return HMMAレイアウトHTML 文字列
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}
}
