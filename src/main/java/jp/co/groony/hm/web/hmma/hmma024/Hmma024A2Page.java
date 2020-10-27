/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02406Page.java,v 1.3 2010/08/12 10:49:13 hamada Exp $
 * VERSION   : $Revision: 1.3 $
 * DATE      : $Date: 2010/08/12 10:49:13 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 特定機材の店舗ごと数量設定 編集
 *
 * @author ikemoto
 *
 */
public class Hmma024A2Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 店舗ごと機材数量
	 */
	@PageScope
	@Required(target="doSaveValue")
	@LongRange(minimum = 0, maximum = 99, target="doSaveValue")
	public Integer seqEquipmentQuantity;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗ごと数量一覧のIndex
	 */
	@PageScope
	public int specificEquipmentQuantityIndex;
	/**
	 * 店舗ごと数量一覧
	 */
	@SubapplicationScope
	public List<SpecificEquipmentQuantityDto> specificEquipmentQuantityItems;

	/**
	 * 店舗ごと数量一覧（バックアップ）
	 */
	@PageScope
	public List<SpecificEquipmentQuantityDto> specificEquipmentQuantityItemsBack;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 表示用店舗名
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * 未使用
	 */
	@PageScope
	public boolean noUseFlg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 機材名
	 */
	@SubapplicationScope
	public String seEquipmentName;

	/**
	 * 機材名フリガナ
	 */
	@SubapplicationScope
	public String seEquipmentNameFurigana;

	/**
	 * 機材名略称
	 */
	@SubapplicationScope
	public String seEquipmentNameShort;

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

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数	/							*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma024A2Logic hmma024A2Logic;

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

		//店舗ごと数量リスト
		if (this.specificEquipmentQuantityItems == null) {
			this.specificEquipmentQuantityItems = hmma024A2Logic.getOfficeDtoList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(), this.equipmentId4Param);
		}

		//バックアップ
		this.specificEquipmentQuantityItemsBack = new ArrayList<SpecificEquipmentQuantityDto>();
		for (SpecificEquipmentQuantityDto specificEquipmentQuantityDto : this.specificEquipmentQuantityItems) {
			this.specificEquipmentQuantityItemsBack.add(specificEquipmentQuantityDto.clone());
		}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}


	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		this.specificEquipmentQuantityItems = null;
		this.specificEquipmentQuantityItems = this.specificEquipmentQuantityItemsBack;

		return Hmma024A1Page.class;
	}

	/**
	 * 設定
	 * @return
	 */
	public Class<?> doSaveValue(){

		this.specificEquipmentQuantityItemsBack = null;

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
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEquipmentQuantityRowsClass() {

		return (specificEquipmentQuantityIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 未使用の場合、disablesにする。
	 * @return 未使用：true、使用：false
	 */
	public boolean getSeqEquipmentQuantityDisabled() {

		return specificEquipmentQuantityItems.get(specificEquipmentQuantityIndex).isNoUseFlg();
	}

	/**
	 * 未使用の場合、disablesにする。
	 * @return 未使用：true、使用：false
	 */
	public String getNoUseFlgOnchange() {

		return "changeSeqEquipmentQuantity(" + String.valueOf(specificEquipmentQuantityIndex) + ")";
	}
}
