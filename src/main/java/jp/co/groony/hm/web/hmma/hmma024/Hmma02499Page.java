/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02410Page.java,v 1.2 2010/08/02 10:02:33 anzawa Exp $
 * VERSION   : $Revision: 1.2 $
 * DATE      : $Date: 2010/08/02 10:02:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 特定機材 店舗ごと機材数量 詳細
 *
 * @author ikemoto
 */
public class Hmma02499Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 機材名
	 */
	@PageScope
	public String seEquipmentName;

	/**
	 * オフィス名
	 */
	@PageScope
	public String ofName;

	/**
	 * 表示用オフィス名
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * 店舗ごと機材数量
	 */
	@PageScope
	public Integer seqEquipmentQuantity;

	/**
	 * 特定機材数量一覧Index
	 */
	@PageScope
	public int specificEquipmentQuantityIndex;

	/**
	 * 特定機材数量一覧
	 */
	@PageScope
	public List<SpecificEquipmentQuantityDto> specificEquipmentQuantityItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 機材ID（パラメータ用）
	 */
	@SubapplicationScope
	public Integer equipmentId4Param;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02499Logic hmma02499Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェク	トの再設定
		this.setSessionObjects();

		//特定機材名の取得
		this.hmma02499Logic.getSpecificEquipment(this);

		//店舗ごと機材数量
		this.specificEquipmentQuantityItems = this.hmma02499Logic.getSpecificEquipmentQuantityDtoList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(), this.equipmentId4Param);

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
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSpecificEquipmentQuantityrowClass() {

		return (specificEquipmentQuantityIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;

	}
}
