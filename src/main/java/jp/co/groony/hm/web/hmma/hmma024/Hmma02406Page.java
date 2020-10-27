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
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 商品価格設定
 * @author kakuta
 */
public class Hmma02406Page extends Hmma024Page {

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
	@SubapplicationScope
	public int goodsDetailsIndex;
	/**
	 * 商品明細リスト（バックアップ）
	 */
	@PageScope
	public List<GoodsDetailsDto> goodsDetailsItemsBackup;

	@PageScope
	public List<GoodsWorkDetailsDto> goodsWorkDetailsItemsBackup;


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

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer pdOfficeCd;

	/**
	 * 商品価格
	 */
	@NumberConverter(pattern="#,###")
	@SubapplicationScope
	public Integer gddGoodsPrice;

	/**
	 * 商品原価
	 */
	@NumberConverter(pattern="#,##0")
	@SubapplicationScope
	public Integer gddGoodsCost;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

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
	@PageScope
	public int dspIndex;

	/**
	 * 商品工程入力可
	 */
	@PageScope
	public boolean processAvailableFlg;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;
	
/*----------------------------------------------*/
/* メンバ変数	/							*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02406Logic hmma02406Logic;

	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;
	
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

		if(this.goodsSalesKbn.equals(HmConst.GOODS_SALES_KBN_WORK)){
			//所属店舗グループが変更された場合に店舗一覧を取り直す
			if ((this.tenpoGroupWork != null && this.tenpoGroupWorkHid != null && (!tenpoGroupWorkHid.equals(tenpoGroupWork)) || goodsWorkDetailsItems == null)) {
				this.goodsWorkDetailsItems =
					goodsWorkDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroupWork));
			}

			//バックアップ
			this.goodsWorkDetailsItemsBackup = new ArrayList<GoodsWorkDetailsDto>();
			for (GoodsWorkDetailsDto gdDto : this.goodsWorkDetailsItems) {
				this.goodsWorkDetailsItemsBackup.add(gdDto.clone());
			}
		}else{
			//所属店舗グループが変更された場合に店舗一覧を取り直す
			if ((this.tenpoGroup != null && this.tenpoGroupHid != null && (!tenpoGroupHid.equals(tenpoGroup)) || goodsDetailsItems == null)) {
				this.goodsDetailsItems =
					goodsDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroup));
			}

			//バックアップ
			this.goodsDetailsItemsBackup = new ArrayList<GoodsDetailsDto>();
			for (GoodsDetailsDto gdDto : this.goodsDetailsItems) {
				this.goodsDetailsItemsBackup.add(gdDto.clone());
			}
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
		
		//権限設定
		this.setAuthority();

		//一般技術のみ商品工程が有効
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(this.gdsTicketKbn)) {
			this.processAvailableFlg = true;
		} else {
			this.processAvailableFlg = false;
		}

		return null;
	}

	/**
	 * 自前バリデーション
	 */
	private void myValidate(){

		if(!this.goodsSalesKbn.equals(HmConst.GOODS_SALES_KBN_WORK)){
			for (GoodsDetailsDto gdDto : this.goodsDetailsItems) {
				//金額入力チェック
				if(!gdDto.isGddPriceInputFlg() && gdDto.isOfUsePosTerm()){
					if(gdDto.getGddGoodsPrice() == null){
						throw new SRuntimeException("Eapp1241");
					}
				}
			}
		}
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

		//自前バリデーション
		this.myValidate();

//		//遷移元画面に遷移
//		Class page = null;
//		if (this.editKbn == 0) {
//			page = Hmma02401Page.class;
//		} else if (this.editKbn == 1) {
//			page = Hmma02403Page.class;
//		}

		//遷移元画面に遷移
		Class page = null;
		if (this.editKbn == 0) {
			page = Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			//店販（業務以外）と業務の場合で処理をわける
			if(!HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSalesKbn)){
				//店販商品
				page = Hmma02403Page.class;
			}else{
				//業務商品
				page = Hmma02417Page.class;
			}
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
		if(this.goodsSalesKbn.equals(HmConst.GOODS_SALES_KBN_WORK)){
			this.goodsWorkDetailsItems = this.goodsWorkDetailsItemsBackup;
		}else{
			this.goodsDetailsItems = this.goodsDetailsItemsBackup;
		}

//		//遷移元画面に遷移
//		Class page = null;
//		if (this.editKbn == null) {
//			// ifを抜ける。
//		} else if (this.editKbn == 0) {
//			page = Hmma02401Page.class;
//		} else if (this.editKbn == 1) {
//			page = Hmma02403Page.class;
//		}

		//遷移元画面に遷移
		Class page = null;
		if (this.editKbn == null) {
			// ifを抜ける。
		} else if (this.editKbn == 0) {
			page = Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			//店販（業務以外）と業務の場合で処理をわける
			if(!HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSalesKbn)){
				//店販商品
				page = Hmma02403Page.class;
			}else{
				//業務商品
				page = Hmma02417Page.class;
			}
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
	 * 業務商品か否か
	 * @return
	 */
	public boolean isGoodsWowk(){
		return (this.goodsSalesKbn.equals(HmConst.GOODS_SALES_KBN_WORK)) ? true : false;
	}
	
	/**
	 * 金額手動入力フラグにonclickイベントを設定
	 * @return
	 */
	public String getgddPriceInputRadio1Onclick() {
		return "gddPriceInputFlgCheck('hmma02406Form','" + this.goodsDetailsIndex + "');";
	}

	/**
	 * 金額手動入力フラグにonclickイベントを設定
	 * @return
	 */
	public String getgddPriceInputRadio2Onclick() {
		return "gddPriceInputFlgCheck('hmma02406Form','" + this.goodsDetailsIndex + "');";
	}

	/**
	 * POS端末が無ければ非表示
	 * @return　cssのクラス名
	 */
	public String getGoodsDetailsRowsStyle() {

		if (goodsDetailsItems.get(goodsDetailsIndex).isOfUsePosTerm()) {
			return "";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsDetailsRowsClass() {

		String ret = "";

		if (goodsDetailsItems.get(goodsDetailsIndex).isOfUsePosTerm()) {
    		ret = (dspIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
    		dspIndex++;
		}
		return ret;
	}

	/**
	 * 設定するボタンオンクリックイベント
	 * @return
	 */
	public String getDoHmma02406aLinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma02406Form:goodsDetailsItems:" + this.goodsDetailsIndex + ":doHmma02406a');";
	}
	/**
	 * 商品工程分配率設定画面遷移
	 * @return
	 */
	public Class<?> doHmma02406a() {

		GoodsDetailsDto gdDto = this.goodsDetailsItems.get(this.goodsDetailsIndex);

		//金額入力チェック
		if(!gdDto.isGddPriceInputFlg() && gdDto.isOfUsePosTerm()){
			if(gdDto.getGddGoodsPrice() == null){
				facesMessageHelper.addErrorMessage(
						"includeChildBody:hmma02406Form:goodsDetailsItems:" + this.goodsDetailsIndex + ":gddGoodsPrice", 
						"Eapp1311");
				return null;
			}
		}

		this.pdOfficeCd = gdDto.getOfficeCd();
		this.gddGoodsPrice = gdDto.getGddGoodsPrice();
		this.gddGoodsCost = gdDto.getGddGoodsCost();
		this.processDetailsItems = gdDto.getProcessDetailsItems();

		return Hmma02406aPage.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}
}
