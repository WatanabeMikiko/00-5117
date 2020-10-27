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
import jp.co.groony.hm.dto.KokyakuGroupGoodsAmountDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.NumberLength;

/**
 * 顧客グループごと商品金額登録
 * @author ikemoto
 */
public class Hmma02423Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客グループごと商品金額（この画面での編集用）
	 */
	@PageScope
	public List<KokyakuGroupGoodsAmountDto> editKokyakuGroupGoodsAmountItems;
	@PageScope
	public int editKokyakuGroupGoodsAmountIndex;

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;

	/**
	 * 顧客グループごと商品金額
	 */
	@PageScope
	@NumberLength(integralMax=6, target="doSetValue")
	@NumberConverter(pattern="#,###")
	public Integer kgaGoodsPrice;

	/**
	 * 顧客グループごと送料無料フラグ
	 */
	@PageScope
	public boolean kgaPostageFreeFlg;

	/**
	 * 顧客グループごと商品金額の設定有無
	 */
	@PageScope
	public boolean selected;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数	/							*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02423Logic hmma02423Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02401";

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

		this.blnInitFlg = true;

		//編集用にDTOリストをコピー
		editKokyakuGroupGoodsAmountItems = new ArrayList<KokyakuGroupGoodsAmountDto>();
		//顧客グループ取得
		List<KokyakuKanriGroupDto> KokyakuKanriGroupDtoList = hmma02423Logic.selectKokyakuGrpList(this.getHansokuUserDto().getCompanyCd());
		for (KokyakuKanriGroupDto kokyakuKanriGroupDto : KokyakuKanriGroupDtoList) {

			KokyakuGroupGoodsAmountDto kokyakuGroupGoodsAmountDto = new KokyakuGroupGoodsAmountDto();

            kokyakuGroupGoodsAmountDto.setCompanyCd(kokyakuKanriGroupDto.getCompanyCd());
            kokyakuGroupGoodsAmountDto.setKokyakuGroupCode(kokyakuKanriGroupDto.getKokyakuGroupCode());
            kokyakuGroupGoodsAmountDto.setKokyakuGroupName(kokyakuKanriGroupDto.getKokyakuGroupName());

            //金額の設定
    		for (KokyakuGroupGoodsAmountDto amountDto : kokyakuGroupGoodsAmountItems) {
    			if (amountDto.getKgaGoodsPrice() != null && kokyakuKanriGroupDto.getKokyakuGroupCode().equals(amountDto.getKokyakuGroupCode())) {
    				kokyakuGroupGoodsAmountDto.setKgaGoodsPrice(amountDto.getKgaGoodsPrice());
    				kokyakuGroupGoodsAmountDto.setKgaPostageFreeFlg(amountDto.isKgaPostageFreeFlg());
    				kokyakuGroupGoodsAmountDto.setSelected(true);
    				break;
    			}
    		}

			editKokyakuGroupGoodsAmountItems.add(kokyakuGroupGoodsAmountDto);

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
	 * 設定ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class doSetValue() {

		boolean errFlg = false;

		//入力チェック
		for (KokyakuGroupGoodsAmountDto kokyakuGroupGoodsAmountDto : editKokyakuGroupGoodsAmountItems) {
			if (kokyakuGroupGoodsAmountDto.isSelected()) {
				//選択されていて、金額が設定されていない
				if (kokyakuGroupGoodsAmountDto.getKgaGoodsPrice() == null) {
                    kokyakuGroupGoodsAmountDto.setErrSelectedAmountNull(true);
                    errFlg = true;
				} else {
                    kokyakuGroupGoodsAmountDto.setErrSelectedAmountNull(false);
				}
			}
		}
		//エラー有り
		if (errFlg) {
			return null;
		}

		//編集用を戻りDTOリストにコピー
		kokyakuGroupGoodsAmountItems = new ArrayList<KokyakuGroupGoodsAmountDto>();
		for (KokyakuGroupGoodsAmountDto kokyakuGroupGoodsAmountDto : editKokyakuGroupGoodsAmountItems) {
			if (kokyakuGroupGoodsAmountDto.isSelected()) {
				kokyakuGroupGoodsAmountItems.add(kokyakuGroupGoodsAmountDto.clone());
			}
		}
		//遷移元画面に遷移
		if (goodsDto4Upd == null) {
			return Hmma02401Page.class;
		} else {
			return Hmma02403Page.class;
		}
	}

	/**
	 * 遷移元画面に遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class doBack() {

		if (goodsDto4Upd == null) {
			return Hmma02401Page.class;
		} else {
			return Hmma02403Page.class;
		}
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/

	/**
	 * 「設定する」がチェックされているが、商品金額が設定されていない
	 */
	public boolean iserrSelectedAmountNull() {
		return editKokyakuGroupGoodsAmountItems.get(editKokyakuGroupGoodsAmountIndex).isErrSelectedAmountNull();
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKokyakuGroupRowsClass() {
		return (editKokyakuGroupGoodsAmountIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
}
