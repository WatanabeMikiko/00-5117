/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma029;

import java.io.IOException;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.web.hmma.HmmaPage;

/**
 * 商品移動情報指定ウィンドウ
 * @author kubota
 */
public class Hmma02902Page extends HmmaPage {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 移動元の商品ID
	 */
	@PageScope
	public String goodsId;
	/**
	 * 移動元の商品名
	 */
	@PageScope
	public String goodsName;
	/**
	 * 移動元の商品区分
	 */
	@PageScope
	public String goodsKbn;
	/**
	 * 移動元の商品区分名
	 */
	@PageScope
	public String fromGoodsKbnName;
	/**
	 * 移動先の商品区分名
	 */
	@PageScope
	public String toGoodsKbnName;
	/**
	 * 商品の在庫数
	 */
	@PageScope
	public Integer goodsStockCnt;
	/**
	 * 移動元の店舗グループ番号
	 */
	@PageScope
	public Integer tenpoGroupNo;

	@PageScope
	public String moveGoodsCode ;

	@PageScope
	public String moveGoodsKbn ;

	@PageScope
	public Integer selfTenpoGroupNo ;

	@PageScope
	public String move ;

	@PageScope
	public String moveTitle ;

	@PageScope
	public String moveGoodsSalesOtherTitle ;

	@PageScope
	public String moveGoodsShopOtherTitle ;

	@PageScope
	public String movingDirection ;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 移動先（店舗）（プルダウン）
	 */
	@PageScope
	public String outShopList;

	/**
	 * 移動先（店舗）
	 */
	@PageScope
	public List<FormListDto> outShopListItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 店舗グループ拡張リストのリスト
	 */
	public List<TenpoGroupExpListDto> tgelItems;

	/**
	 * 業務商品追加選択肢の表示有無制御
	 */
	private Boolean	useGoodsWork	;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
//	public transient Hmma02900Logic hmma02900Logic;

	/**
	 * 画面ロジック
	 */
	public transient Hmma02902Logic hmma02902Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.movingDirection = this.move ;
		if (this.move.toString().equals("out")) {
			this.moveTitle					= "出庫" ;
			this.moveGoodsSalesOtherTitle	= "移動先" ;
			this.moveGoodsShopOtherTitle	= "移動先" ;
		} else if (this.move.toString().equals("in")) {
			this.moveTitle					= "入庫" ;
			this.moveGoodsSalesOtherTitle	= "移動元" ;
			this.moveGoodsShopOtherTitle	= "移動元" ;
		} else {
		}

		this.moveGoodsCode		= this.goodsId ;
		this.selfTenpoGroupNo	= this.tenpoGroupNo ;
		Integer gTenpoGroupNo = null;

		// 商品名・商品区分（移動元、移動先）設定
//		if ( this.goodsKbn.toString().equals("icoItemGoods") ) {
		if ( HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsKbn) ) {
			// 移動元商品が店販用の場合
			GoodsDto goods = this.hmma02902Logic.getGoodsSellDto(this.getHansokuUserDto().getCompanyCd(), this.goodsId);
			if ( null != goods ) {
				this.goodsName = goods.getGdsGoodsName() ;
				gTenpoGroupNo = goods.getTenpoGroupNo();
			}
			this.fromGoodsKbnName	= "店販" ;
			this.toGoodsKbnName		= "業務" ;
			this.moveGoodsKbn = HmConst.GOODS_SALES_KBN_SELL.toString() ;
			this.useGoodsWork = false ;
//		} else if ( this.goodsKbn.toString().equals("icoItemUses") ) {
		} else if ( HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsKbn) ) {
			// 移動元商品が業務用の場合
			GoodsWorkDto goods = this.hmma02902Logic.getGoodsWorkDto(this.getHansokuUserDto().getCompanyCd(), this.goodsId);
			if ( null != goods ) {
				this.goodsName = goods.getGwGoodsWorkName() ;
				gTenpoGroupNo = goods.getTenpoGroupNo();
			}
			this.fromGoodsKbnName	= "業務" ;
			this.toGoodsKbnName		= "店販" ;
			this.moveGoodsKbn = HmConst.GOODS_SALES_KBN_WORK ;
			if (this.move.toString().equals("out")) {
				this.useGoodsWork = true ;
			} else {
				this.useGoodsWork = false ;
			}
		} else {
		}

//		// 移動先店舗リスト設定
//		FormListDto fldto ;
//		//同一商品リストの設定
//		ArrayList<FormListDto> formWorkList = new ArrayList<FormListDto>();
//		this.tgelItems = this.hmma02900Logic.selectTenpoGroupList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());									//権限内単独店舗表示
//		int i = 0 ;
//		for(TenpoGroupExpListDto goodsInfo : this.tgelItems) {
//			TenpoGroupDto tenpoGroupDto = null;
//			if (0 == i) {
//				// 全店データの場合
//				Integer size = goodsInfo.getTgeItems().size();
//				if (1 < size) {
//					tenpoGroupDto = goodsInfo.getTgeItems().get(1);
//				} else {
//					break ;
//				}
//			} else {
//				// 全店データ以外の場合
//				tenpoGroupDto = goodsInfo.getTgeItems().get(0);
//			}
//
//			if (null != tenpoGroupDto && tenpoGroupDto.getTenpoGroupKbn() != null && tenpoGroupDto.getTenpoGroupKbn().equals(HmConst.TENPO_GROUP_KBN_ONE)) {
//				Integer no	= tenpoGroupDto.getTenpoGroupNo() ;
//				if ( this.tenpoGroupNo != no ) {
//					String name	= tenpoGroupDto.getTenpoGroupName() ;
//					if (null != no) {
//						fldto = new FormListDto(name, no.toString());
//						formWorkList.add(fldto);
//					}
//				}
//			}
//
//			i++ ;
//		}
//		this.outShopListItems = formWorkList ;

		// 移動先店舗リスト設定
		this.outShopListItems = this.hmma02902Logic.getOutShopListItems(
				this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(), gTenpoGroupNo, this.selfTenpoGroupNo);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsKbn)){
			return "itemTxtTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsKbn)){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsKbn)){
			return "icoItemUses";
		}
		return "";
//		return this.goodsKbn ;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * 「承認依頼」ボタンのの有効無効化
	 * @return
	 */
	public boolean isUseGoodsWork(){
		return this.useGoodsWork ;
	}

}
