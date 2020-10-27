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

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;
import jp.co.groony.util.GrFile;

/**
 * 業務商品設定（店舗ごと）
 * @author ikemoto
 */
public class Hmma024D4Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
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
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;


	/**
	 * 店舗が変更された時のフラグ
	 */
	@SubapplicationScope
	public boolean blnChangeTenpoFlg;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 業務商品一覧インデックス
	 */
	@PageScope
	public Integer goodsWorkLinkIndex;

	/**
	 * 業務商品リスト
	 */
	@PageScope
	public List<GoodsWorkDto> goodsWorkDtoItems;
	@PageScope
	public int goodsWorkDtoIndex;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗選択業務商品一覧
	 */
	@SubapplicationScope
	public List<GoodsWorkLinkDto> selectedGoodsWorkLinkItems;

	/**
	 * 業務商品紐付一覧
	 */
	@SubapplicationScope
	public List<GoodsWorkDto> selectedGoodsWorkListItems;

	/**
	 * 業務商品紐付対象店舗リストインデックス
	 */
	@SubapplicationScope
	public Integer editGoodsWork024D3Index;

	/**
	 * 店舗ごと業務商品明細リスト（バックアップ）
	 */
	@SubapplicationScope
	public List<GoodsWorkLinkDto> goodsWorkLinkBackupItems;

	/**
	 * 業務商品紐付対象店舗
	 */
	@SubapplicationScope
	public Integer officeCd024D4;
	/**
	 * 業務商品紐付対象店舗名
	 */
	@SubapplicationScope
	public String officeName024D4;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 商品明細リストIndex
	 * POS端末有りのみ表示するので行の色を変える場合にapproachGoodsIndexを使わず
	 * この変数を使う
	 */
	@PageScope
	public int dspIndex;

	/**
	 * 選択した商品グループ
	 */
	public String selectGoodsGroup;

	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public String goodsId4Param;

/*----------------------------------------------*/
/* メンバ変数	/							*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma024D4Logic hmma024D4Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02406";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		if (GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02401.html") || GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02403.html")) {

    		//所属店舗グループが変更された場合に店舗一覧を取り直す
    		if ((this.tenpoGroup != null && this.tenpoGroupHid != null && !tenpoGroupHid.equals(tenpoGroup)) || goodsWorkLinkItems == null) {
    			this.goodsWorkLinkItems = hmma024D4Logic.getOfficeList(Integer.valueOf(this.tenpoGroup));
    		}

    		//バックアップ
    		this.goodsWorkLinkBackupItems = new ArrayList<GoodsWorkLinkDto>();
    		for (GoodsWorkLinkDto goodsWorkLinkDto : this.goodsWorkLinkBackupItems) {
    			this.goodsWorkLinkBackupItems.add(goodsWorkLinkDto.clone());
    		}

		}

    	//店舗ごと業務商品
		if(GrFile.getFnameFromUrl(this.previousViewId).equals("hmma024D3.html")){

			if (goodsWorkLinkItems != null || selectedGoodsWorkLinkItems != null) {
				//選択された業務商品を受け取る
				goodsWorkLinkItems.get(editGoodsWork024D3Index).setGoodsWorkDtoItems(null);
				goodsWorkLinkItems.get(editGoodsWork024D3Index).setGoodsWorkDtoItems(new ArrayList<GoodsWorkDto>());
				for (GoodsWorkDto goodsWorkDto : selectedGoodsWorkListItems) {
                	goodsWorkLinkItems.get(editGoodsWork024D3Index).getGoodsWorkDtoItems().add(goodsWorkDto.clone());
        		}
				selectedGoodsWorkListItems = null;
			}
    	}

		//業務商品対象店舗を初期化
		officeCd024D4 = null;
		officeName024D4 = null;
		editGoodsWork024D3Index = null;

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
	 * 一括業務商品設定画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ", officeCd024D4, goodsWorkLinkIndex, editGoodsWork024D3Index, selectedGoodsWorkListItems")
	public Class<?> doHmma024D3() {

		//紐付け業務商品を選択画面に渡す
		selectedGoodsWorkListItems = new ArrayList<GoodsWorkDto>();
        if (goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems() != null) {
            for (GoodsWorkDto goodsWorkDto : goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems()) {
            	selectedGoodsWorkListItems.add(goodsWorkDto.clone());
    		}
        }

        //業務商品対象店舗
        officeCd024D4 = goodsWorkLinkItems.get(goodsWorkLinkIndex).getOfficeCd();
        officeName024D4 = goodsWorkLinkItems.get(goodsWorkLinkIndex).getOfName();
        editGoodsWork024D3Index = goodsWorkLinkIndex;

		//業務商品選択画面に遷移
		return Hmma024D3Page.class;
	}


	/**
	 * 設定ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ", goodsId4Param, goodsDto4Upd")
	public Class doSetValue() {


		//遷移元画面に遷移
		Class page = null;
		if (this.editKbn == null) {
			this.goodsId = this.goodsDto4Upd.getGdsGoodsId();
			this.goodsId4Param = this.goodsDto4Upd.getGdsGoodsId();
			return Hmma02402Page.class;
		} else if (this.editKbn == 0) {
			page = Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			page = Hmma02403Page.class;
		}

		return page;
	}

	/**
	 * 遷移元画面に遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg,goodsId, goodsId4Param")
	public Class doBack() {

		//遷移元画面に遷移
		Class page = null;
		if (this.editKbn == null) {
			this.goodsId = this.goodsDto4Upd.getGdsGoodsId();
			return Hmma02402Page.class;
		} else if (this.editKbn == 0) {
			page = Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			page = Hmma02403Page.class;
		}

		return page;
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
	 * 商品選択ボタンにonclickイベントを設定
	 * @return
	 */
	public String getapproachGoodsListLnkOnclick() {

		return "linkSubmit('includeChildBody:hmma024D4Form:goodsWorkLinkItems:" + goodsWorkLinkIndex + ":doHmma024D3')";
	}

	/**
	 * POS端末が無ければ非表示
	 * @return　cssのクラス名
	 */
	public String getapproachGoodsRowsStyle() {

		if (goodsWorkLinkItems.get(goodsWorkLinkIndex).isOfUsePosTerm()) {
			return "";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getapproachGoodsRowsClass() {

		String ret = "";

		if (goodsWorkLinkItems.get(goodsWorkLinkIndex).isOfUsePosTerm()) {
    		ret = (dspIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
    		dspIndex++;
		}
		return ret;
	}

	/**
	 * 業務商品名
	 * @return
	 */
	public String getgoodsWorkNameDsp() {
		return goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems().get(goodsWorkDtoIndex).getGwGoodsWorkName();
	}

	/**
	 * 業務商品商品一覧の最後か否か
	 * @return
	 */
	public boolean isLastgoodsWorkLinkDtoItems() {

		if (goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems() == null) {
			return true;
		}
		if (goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems().size()-1 == goodsWorkDtoIndex) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 業務商品の有無
	 *
	 * @return
	 */
	public boolean isExistsOfficeGoodsWorkLinkItems() {

		if (goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems() != null &&
				goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems().size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品名の有無
	 * @return
	 */
	public boolean isExistsGoodsName() {
		if (goodsName != null) {
			return true;
		} else {
			return false;
		}
	}
}
