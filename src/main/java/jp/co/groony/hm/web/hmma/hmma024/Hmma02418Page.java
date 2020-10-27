package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 店舗ごと仕入先設定
 * @author shirokawa
 */
public class Hmma02418Page extends Hmma024Page {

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
	 * 業務商品明細リストIndex
	 */
	@PageScope
	public int goodsWorkDetailsIndex;
	/**
	 * 業務商品明細リスト（バックアップ）
	 */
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
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 仕入先リスト
	 */
	@PageScope
	public List<FormListDto> gddSupplierCdItems;
	
	/**
	 * 仕入先コード
	 */
	@PageScope
	public Integer gddSupplierCd;
	
	/**
	 * 仕入先リスト（業務用）
	 */
	@PageScope
	public List<FormListDto> gwdSupplierCdItems;
	
	/**
	 * 仕入先コード（業務用）
	 */
	@PageScope
	public Integer gwdSupplierCd;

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

/*----------------------------------------------*/
/* メンバ変数	/							*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02418Logic hmma02418Logic;

	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;
	
	/**
	 * 業務商品明細TBL DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * 画面ID
	 */
//	private static final String PAGE_ID = "hmma_hmma024_hmma02418";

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

		//店販（業務以外）と業務の場合で処理をわける
		if(!HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSalesKbn)){
			//店販商品
			//所属店舗グループが変更された場合に店舗一覧を取り直す
			if ((this.tenpoGroup != null && this.tenpoGroupHid != null && !tenpoGroupHid.equals(tenpoGroup)) || goodsDetailsItems == null) {
				this.goodsDetailsItems =
					goodsDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroup));
			}
			//バックアップ
			this.goodsDetailsItemsBackup = new ArrayList<GoodsDetailsDto>();
			for (GoodsDetailsDto gdDto : this.goodsDetailsItems) {
				this.goodsDetailsItemsBackup.add(gdDto.clone());
			}
			//仕入先リストの所得
			this.gddSupplierCdItems =
				this.hmma02418Logic.getSupplierList(this.getHansokuUserDto().getCompanyCd());
		}else{
			//業務商品
			//所属店舗グループが変更された場合に店舗一覧を取り直す
			if ((this.tenpoGroupWork != null && this.tenpoGroupWorkHid != null && !tenpoGroupWorkHid.equals(tenpoGroupWork)) || goodsWorkDetailsItems == null) {
				this.goodsWorkDetailsItems =
					goodsWorkDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroupWork));
			}
			//バックアップ
			this.goodsWorkDetailsItemsBackup = new ArrayList<GoodsWorkDetailsDto>();
			for (GoodsWorkDetailsDto gwdDto : this.goodsWorkDetailsItems) {
				this.goodsWorkDetailsItemsBackup.add(gwdDto.clone());
			}
			//仕入先リストの所得
			this.gwdSupplierCdItems =
				this.hmma02418Logic.getSupplierList(this.getHansokuUserDto().getCompanyCd());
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

		//店販（業務以外）と業務の場合で処理をわける
		if(!HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSalesKbn)){
			//バックアップから戻す。
			this.goodsDetailsItems = this.goodsDetailsItemsBackup;
		}else{
			//バックアップから戻す。
			this.goodsWorkDetailsItems = this.goodsWorkDetailsItemsBackup;
		}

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
	
	/**
	 * 業務商品の場合true、それ以外の場合false
	 * @return
	 */
	public boolean isGoodsSalesKbnWork(){
		if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSalesKbn)){
			return true;
		}else{
			return false;
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/

	/**
	 * POS端末が無ければ非表示
	 * @return　cssのクラス名
	 */
	public String getGoodsDetailsrowStyle() {

		if (goodsDetailsItems.get(goodsDetailsIndex).isOfUsePosTerm()) {
			return "";
		} else {
			return "display:none;";
		}
	}
	
	/**
	 * POS端末が無ければ非表示（業務商品用）
	 * @return　cssのクラス名
	 */
	public String getGoodsWorkDetailsrowStyle() {

		if (goodsWorkDetailsItems.get(goodsWorkDetailsIndex).isOfUsePosTerm()) {
			return "";
		} else {
			return "display:none;";
		}
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getGoodsDetailsrowClass() {

		String ret = "";

		if (goodsDetailsItems.get(goodsDetailsIndex).isOfUsePosTerm()) {
    		ret = (dspIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
    		dspIndex++;
		}
		return ret;
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（業務商品用）
	 * @return　cssのクラス名
	 */
	public String getGoodsWorkDetailsrowClass() {

		String ret = "";

		if (goodsWorkDetailsItems.get(goodsWorkDetailsIndex).isOfUsePosTerm()) {
    		ret = (dspIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
    		dspIndex++;
		}
		return ret;
	}
	
}
