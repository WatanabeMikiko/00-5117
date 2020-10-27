/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02410Page.java,v 1.2 2010/08/02 10:02:33 anzawa Exp $
 * VERSION   : $Revision: 1.2 $
 * DATE      : $Date: 2010/08/02 10:02:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma040;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcSalesTemporaryDetailDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 購入商品詳細
 * @author ikemoto
 */
public class Hmma04001Page extends HmmaPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 仮売上番号
	 */
	@PageScope
	public BigDecimal ecstNo;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer ecstOfficeCd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 商品ID
	 */
	@PageScope
	public String ecstdGoodsId;

	/**
	 * 公開商品コード
	 */
	@PageScope
	public String ecstdPublicGoodsCd;

	/**
	 * 氏名（姓）
	 */
	@PageScope
    public String ecstKyaNameSei;

	/**
	 * 氏名（名）
	 */
	@PageScope
    public String ecstKyaNameMei;

	/**
	 * 購入商品リスト
	 */
	@PageScope
	public List<EcSalesTemporaryDetailDto> EcSalesTemporaryDetailDtoItems;
	@PageScope
	public int EcSalesTemporaryDetailDtoIndex;

	/**
	 * 商品名
	 */
	@PageScope
	public String ecstdGoodsName;
	/**
	 * 数量
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer ecstdAmount;
	/**
	 * 単価
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer ecstdGoodsPrice;
	/**
	 * 商品合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer ecstdGoodsTotal;

	/**
	 * 備考
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecstNotes;

	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecstdNotes;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma04001Logic hmma04001Logic;

	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma024_hmma02410";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェク	トの再設定
		this.setSessionObjects();

		//購入商品の取得
		EcSalesTemporaryDetailDtoItems = hmma04001Logic.getEcSalesTemporaryDetailDtoList(getHansokuUserDto().getCompanyCd(), ecstOfficeCd, ecstNo);

		//備考の取得
		EcSalesTemporaryDto ecSalesTemporaryDto = hmma04001Logic.getEcSalesTemporaryDto(getHansokuUserDto().getCompanyCd(), ecstOfficeCd, ecstNo);

		//氏名（姓）
		ecstKyaNameSei = ecSalesTemporaryDto.getEcstKyaNameSei();
    	//氏名（名）
        ecstKyaNameMei = ecSalesTemporaryDto.getEcstKyaNameMei();

		ecSalesTemporaryDto = null;

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender() throws IOException {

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
	public String getGoodsDetailsrowClass() {

		//奇数行
		return (EcSalesTemporaryDetailDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 送料有無
	 * @return
	 */
	public boolean isFreePostage() {

		if (EcSalesTemporaryDetailDtoItems != null && EcSalesTemporaryDetailDtoItems.size() > 0) {
			if (EcSalesTemporaryDetailDtoItems.get(EcSalesTemporaryDetailDtoIndex).isEcstdPostageFreeFlg()) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	/**
	 * 備考の有無
	 * @return
	 */
	public boolean isNullEcstNotes() {
		if (GrStr.isBlank(ecstNotes)) {
			return true;
		} else {
			return false;
		}
	}

}
