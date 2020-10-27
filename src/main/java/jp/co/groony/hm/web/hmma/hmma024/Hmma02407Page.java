/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02407Page.java,v 1.3 2010/08/12 10:49:14 hamada Exp $
 * VERSION   : $Revision: 1.3 $
 * DATE      : $Date: 2010/08/12 10:49:14 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * ポイント設定
 * @author kakuta
 */
public class Hmma02407Page extends Hmma024Page {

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
	 * 商品明細リストIndex
	 */
	@PageScope
	public int goodsDetailsIndex;
	/**
	 * 商品明細リスト（バックアップ）
	 */
	@PageScope
	public List<GoodsDetailsDto> goodsDetailsItemsBackup;


	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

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
	public transient Hmma02407Logic hmma02407Logic;

	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02407";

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

		// 呼び出し元で選択された店舗グループを元に表示するように変更
		// 2010/09/23 hamada add
		//商品明細リストの設定
//		if (this.goodsDetailsItems == null) {
//			this.goodsDetailsItems =
//				goodsDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroup));
//		}
		if (this.goodsDetailsItems == null) {
			if (this.tenpoGroup != null) {
				this.goodsDetailsItems =
					goodsDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroup));
			}
		}
		//バックアップ
		this.goodsDetailsItemsBackup = new ArrayList<GoodsDetailsDto>();
		for (GoodsDetailsDto gdDto : this.goodsDetailsItems) {
			this.goodsDetailsItemsBackup.add(gdDto.clone());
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
			             TAKE_OVER_PROPERTIES_02406070809  + ",blnInitFlg")
	public Class doSetValue() {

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
	 * 遷移元画面に遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class doBack() {

		//バックアップから戻す。
		this.goodsDetailsItems = this.goodsDetailsItemsBackup;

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
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * ポイント区分にonclickイベントを設定
	 * @return
	 */
	public String getgddPointRadio0Onclick() {
		return "pk0Click('hmma02407Form','" + this.goodsDetailsIndex + "');";
	}
	/**
	 * ポイント区分にonclickイベントを設定
	 * @return
	 */
	public String getgddPointRadio1Onclick() {
		return "pk1Click('hmma02407Form','" + this.goodsDetailsIndex + "');";
	}
	/**
	 * ポイント区分にonclickイベントを設定
	 * @return
	 */
	public String getgddPointRadio2Onclick() {
		return "pk2Click('hmma02407Form','" + this.goodsDetailsIndex + "');";
	}
	/**
	 * ポイント区分にforを設定
	 * @return
	 */
	public String getgddPointLabel0For() {
		return "includeChildBody:hmma02406Form:goodsDetailsItems:" + this.goodsDetailsIndex + ":gddPriceInputFlg0";
	}
	/**
	 * ポイント区分にforを設定
	 * @return
	 */
	public String getgddPointLabel1For() {
		return "includeChildBody:hmma02406Form:goodsDetailsItems:" + this.goodsDetailsIndex + ":gddPriceInputFlg1";
	}
	/**
	 * ポイント区分にforを設定
	 * @return
	 */
	public String getgddPointLabel2For() {
		return "includeChildBody:hmma02406Form:goodsDetailsItems:" + this.goodsDetailsIndex + ":gddPriceInputFlg2";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsDetailsRowsClass() {
		return (goodsDetailsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
}
