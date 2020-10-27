/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma024A7Page.java,v 1.2 2010/08/02 10:02:33 anzawa Exp $
 * VERSION   : $Revision: 1.2 $
 * DATE      : $Date: 2010/08/02 10:02:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.ProcessDetailsDao;
import jp.co.groony.hm.dto.ProcessDetails4DspDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 商品価格詳細
 * @author kakuta
 */
public class Hmma024A7Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 *
	 */
	@PageScope
	public String goodsName;
	/**
	 * 工程詳細一覧
	 */
	@PageScope
	public List<ProcessDetailsDto> processDetailsItems;

	/**
	 * 一覧表示用DTO
	 */
	public List<ProcessDetails4DspDto> processDetails4DspDto;

	/**
	 * オフィス名()
	 */
	@PageScope
	public String ofName;
	/**
	 * 表示用オフィス名
	 */
	@PageScope
	public String ofNameDisp;
	/**
	 * 商品の金額(gd)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer goodsPrice;

	//工程関連項目
	/**
	 * 工程施術名(p)
	 */
	@PageScope
	public String processName;
	/**
	 * 金額分配率（pd）
	 */
	@PageScope
	public Integer moneyDivision;
	/**
	 * スコア（pd）
	 */
	@PageScope
	public Integer workPoint;
	/**
	 * 工程分配率（１：金額  ２：パーセント）
	 */
	@PageScope
	public Integer moneyDivisionKbn;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 商品明細リストIndex
	 * POS端末有りのみ表示するので行の色を変える場合にgoodsDetailsIndexを使わず
	 * この変数を使う
	 */
//	@PageScope
//	public int dspIndex;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma024A7Logic hmma024A7Logic;

	/**
	 * 工程詳細TBL DAO
	 */
	public ProcessDetailsDao processDetailsDao;
	/**
	 * 商品詳細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 工程詳細TBL DTO
	 */
//	public List<ProcessDetailsDto> processDetailsDtoList;
	public List<ProcessDetails4DspDto> processDetails4DspItems;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024A7";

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

//		//工程情報の取得
////		List<ProcessDetailsDto> pDto =
//		this.processDetailsItems =
//			processDetailsDao.getProcessListByGoodsId(this.getHansokuUserDto().getCompanyCd(), this.goodsId);
//
//		//商品詳細情報の取得
////		List<GoodsDetailsDto> gDto =
//		this.goodsDetailsItems =
//			goodsDetailsDao.selectByTenpoGroupNo2(this.getHansokuUserDto().getCompanyCd(), this.goodsId, this.tenpoGroup) ;

		//表示用情報の生成
		this.processDetails4DspItems = this.hmma024A7Logic.selectList( this );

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
	 * POS端末有り
	 */
//	public boolean isPosTenpo() {
//
//		return goodsDetailsItems.get(goodsDetailsIndex).isOfUsePosTerm();
//	}

	/**
	 * POS端末が無ければ非表示
	 * @return　cssのクラス名
	 */
//	public String getGoodsDetailsrowStyle() {
//
//		if (goodsDetailsItems.get(goodsDetailsIndex).isOfUsePosTerm()) {
//			return "";
//		} else {
//			return "display:none;";
//		}
//	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
//	public String getGoodsDetailsrowClass() {
//
//		String ret = "";
//
//		if (goodsDetailsItems.get(goodsDetailsIndex).isOfUsePosTerm()) {
//    		ret = (dspIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
//    		dspIndex++;
//		}
//		return ret;
//	}
	/**
	 * 金額分配率区分が「円」の場合にtrue
	 *
	 * @return
	 */
	public boolean isMoneyDivisionMoney() {
		if (HmConst.MONEY_DIVISION_PRICE.equals(this.moneyDivisionKbn)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 金額分配率区分が「%」の場合にtrue
	 *
	 * @return
	 */
	public boolean isMoneyDivisionDivision() {
		if (HmConst.MONEY_DIVISION_PERCENT.equals(this.moneyDivisionKbn)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 金額分配率が null以外はtrue
	 *
	 * @return
	 */
	public boolean isMoneyDivisionValue() {
		if (this.moneyDivision != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 作業ポイントが null以外はtrue
	 *
	 * @return
	 */
	public boolean isWorkPointValue() {
		if (this.workPoint != null) {
			return true;
		} else {
			return false;
		}
	}
}
