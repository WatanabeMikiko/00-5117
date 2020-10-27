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
import jp.co.groony.hm.dto.ApproachGoodsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アプローチ商品設定（店舗ごと）
 * @author ikemoto
 */
public class Hmma02471Page extends Hmma024Page {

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
	 * 商品明細リストIndex
	 */
	@PageScope
	public int approachGoodsIndex;

	/**
	 * アプローチ商品リスト
	 */
	@PageScope
	public List<GoodsDto> officeApproachGoodsItems;
	@PageScope
	public int officeApproachGoodsIndex;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 選択アプローチ商品一覧
	 */
	@SubapplicationScope
	public List<GoodsDto> selected02481GoodsDtoItems;

	/**
	 * アプローチ商品対象店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd02471;

	/**
	 * アプローチ商品対象店舗名
	 */
	@SubapplicationScope
	public String officeName02471;

	/**
	 * アプローチ商品対象店舗リストインデックス
	 */
	@SubapplicationScope
	public Integer editApproachGoods02471Index;

	/**
	 * 店舗ごとアプローチ商品明細リスト（バックアップ）
	 */
	@SubapplicationScope
	public List<ApproachGoodsDto> approachGoodsBackupItems;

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

/*----------------------------------------------*/
/* メンバ変数	/							*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02471Logic hmma02471Logic;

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
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		if (GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02401.html") || GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02403.html")) {

    		//所属店舗グループが変更された場合に店舗一覧を取り直す
    		if ((this.tenpoGroup != null && this.tenpoGroupHid != null && !tenpoGroupHid.equals(tenpoGroup)) || approachGoodsItems == null) {
    			this.approachGoodsItems = hmma02471Logic.getOfficeList(Integer.valueOf(this.tenpoGroup));
    		}

    		//バックアップ
    		this.approachGoodsBackupItems = new ArrayList<ApproachGoodsDto>();
    		for (ApproachGoodsDto approachGoodsDto : this.approachGoodsItems) {
    			this.approachGoodsBackupItems.add(approachGoodsDto.clone());
    		}

		}

    	//店舗ごとアプローチ商品
		if(GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02481.html")){
			if (selected02481GoodsDtoItems != null && approachGoodsItems != null && editApproachGoods02471Index != null) {
				//選択されたアプローチ商品を受け取る
				approachGoodsItems.get(editApproachGoods02471Index).setOfficeApproachGoodsItems(null);
				approachGoodsItems.get(editApproachGoods02471Index).setOfficeApproachGoodsItems(new ArrayList<GoodsDto>());
                for (GoodsDto goodsDto : selected02481GoodsDtoItems) {
                	approachGoodsItems.get(editApproachGoods02471Index).getOfficeApproachGoodsItems().add(goodsDto.clone());
        		}
                selected02481GoodsDtoItems = null;
			}
    	}

		//アプローチ商品対象店舗を初期化
		officeCd02471 = null;
		officeName02471 = null;
		editApproachGoods02471Index = null;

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
	 * 一括アプローチ商品設定画面遷移
	 * @return
	 */
	public Class<?> doHmma02481() {

        //アプローチ商品を選択画面に渡す
        selected02481GoodsDtoItems = new ArrayList<GoodsDto>();
        if (approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems() != null) {
            for (GoodsDto goodsDto : approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems()) {
            	selected02481GoodsDtoItems.add(goodsDto.clone());
    		}
        }

        //アプローチ商品対象店舗
        officeCd02471 = approachGoodsItems.get(approachGoodsIndex).getOfficeCd();
        officeName02471 = approachGoodsItems.get(approachGoodsIndex).getOfName();
        editApproachGoods02471Index = approachGoodsIndex;

		//商品価格画面に遷移
		return Hmma02481Page.class;
	}


	/**
	 * 設定ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg,goodsId")
	public Class doSetValue() {

		//遷移元画面に遷移
		Class page = null;
		if (this.editKbn == 0) {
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
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg,goodsId")
	public Class doBack() {

		//バックアップから戻す。
		this.approachGoodsItems = this.approachGoodsBackupItems;

		//遷移元画面に遷移
		Class page = null;
		if (this.editKbn == null) {
			// ifを抜ける。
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

		return "linkSubmit('includeChildBody:hmma02471Form:approachGoodsItems:" + approachGoodsIndex + ":doHmma02481')";
	}

	/**
	 * POS端末が無ければ非表示
	 * @return　cssのクラス名
	 */
	public String getapproachGoodsRowsStyle() {

		if (approachGoodsItems.get(approachGoodsIndex).isOfUsePosTerm()) {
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

		if (approachGoodsItems.get(approachGoodsIndex).isOfUsePosTerm()) {
    		ret = (dspIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
    		dspIndex++;
		}
		return ret;
	}

	/**
	 * アプローチ商品名
	 * @return
	 */
	public String getapproachGoodsNameDsp() {
		return approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems().get(officeApproachGoodsIndex).getGdsGoodsName();
	}

	/**
	 * アプローチ商品一覧の最後か否か
	 * @return
	 */
	public boolean isLastOfficeApproachGoodsItems() {

		if (approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems() == null) {
			return true;
		}
		if (approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems().size()-1 == officeApproachGoodsIndex) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * アプローチ商品の有無
	 *
	 * @return
	 */
	public boolean isExistsOfficeApproachGoodsItems() {

		if (approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems() != null &&
				approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems().size() > 0) {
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
