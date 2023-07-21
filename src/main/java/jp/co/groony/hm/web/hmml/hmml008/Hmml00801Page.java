/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml008;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KarteDto;
import jp.co.groony.hm.dto.KarteImgDto;
import jp.co.groony.hm.dto.SalesDetailsExpDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesGroupDto;
import jp.co.groony.hm.web.hmml.HmmlPage;

/**
 * モバイル－来店履歴詳細　ページ
 *
 *
 * @author fukuie
 *
 */
//public class Hmml00801Page extends HmmlPage {
public class Hmml00801Page extends Hmml00800Page {
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

		/**
		 * オフィスコード
		 */
		@SubapplicationScope
		public Integer officeCd;

		/**
		 * 端末ID
		 */
		@SubapplicationScope
		public String salTermId;

		/**
		 * 売上No
		 */
		@SubapplicationScope
		public Integer salesNo;

		
		/**
		 * paramDisplayHistoryPriceFlg
		 */
		@SubapplicationScope
		public boolean paramDisplayHistoryPriceFlg;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

		/**
		 * 売上明細リスト
		 */
		@PageScope
		public List<SalesDetailsExpDto> salesDetailsExpItems;
		/**
		 * 商品名
		 */
		@PageScope
		public String sadGoodsName;
		/**
		 * 売上時商品価格セール適用後
		 */
		@PageScope
		@NumberConverter(pattern="￥###0")
		public Integer salDataPrice;
		/**
		 * 数量
		 */
		@PageScope
		public Integer sadAmount;
		/**
		 * 売上明細売上小計(売上時商品価格セール適用後×数量)
		 */
		@PageScope
		@NumberConverter(pattern="￥###0")
		public Integer salDataSubtotal;
		/**
		 * 割引額
		 */
		@PageScope
		@NumberConverter(pattern="￥###0;-￥###0")
		public Integer sadDiscount;

		/**
		 * 売上グループリスト
		 */
		@PageScope
		public List<SalesGroupDto> salesGroupItems;
		/**
		 * 商品グループ名
		 */
		@PageScope
		public String sagGoodsGroupName;
		/**
		 * 割引額
		 */
		@PageScope
		@NumberConverter(pattern="￥###0;-￥###0")
		public Integer sagDiscount;

		//売上(sales)項目
		/**
		 * 売上日時
		 */
		@PageScope
		@TimestampConverter(pattern = "yyyy/MM/dd")
		public Timestamp salSalesDate;
		/**
		 * 売上小計（商品別割引後）
		 */
		@PageScope
		@NumberConverter(pattern="￥###0")
		public Integer salGoodsDiscountSubtotal;
		/**
		 * 割引額
		 */
		@PageScope
		@NumberConverter(pattern="￥###0;-￥###0")
		public Integer salDiscount;
		/**
		 * 売上合計
		 */
		@PageScope
		@NumberConverter(pattern="￥###0")
		public Integer salTotal;
		/**
		 * 小計合計
		 */
		@PageScope
		@NumberConverter(pattern="￥###0")
		public Integer salSubTotal;
		/**
		 * 売上金額
		 */
		@PageScope
		@NumberConverter(pattern="￥###0;-￥###0")
		public Integer salSaleProceeds;

		/**
		 * 金種：現金
		 */
		@PageScope
		@NumberConverter(pattern="￥###0")
		public Integer cashTotal;

		/**
		 * 金種：クレジット
		 */
		@PageScope
		@NumberConverter(pattern="￥###0")
		public Integer cregitTotal;

		/**
		 * 金種：商品券
		 */
		@PageScope
		@NumberConverter(pattern="￥###0")
		public Integer ticketTotal;

		/**
		 * 金種：利用チャージ
		 */
		@PageScope
		@NumberConverter(pattern="￥###0")
		public Integer chargeTotal;

		/**
		 * 割引額合計
		 */
		@PageScope
		@NumberConverter(pattern="￥###0;-￥###0")
		public Integer totalDiscount;

		/**
		 * 会計割引額合計
		 */
		@PageScope
		@NumberConverter(pattern="￥###0;-￥###0")
		public Integer salesDiscount;

		/**
		 * 会計クーポン割引額合計
		 */
		@PageScope
		@NumberConverter(pattern="￥###0;-￥###0")
		public Integer salKmDiscount;

		/**
		 * 売掛金
		 */
		@PageScope
		@NumberConverter(pattern="￥###0;-￥###0")
		public Integer salSaleProceedsReceivable;

		/**
		 * 利用ポイント
		 */
		@PageScope
		@NumberConverter(pattern="￥###0;-￥###0")
		public Integer salUsePoint;

		/**
		 * 売上明細売上小計リスト
		 */
		@PageScope
		public List<SalesDetailsExpDto> salDataSubtotalItems;

		/**
		 * 売上明細売上小計リストINDEX
		 */
		@PageScope
		public int salDataSubtotalIndex;
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
		/**
		 * 一覧画面のページ番号（戻った時同じページが表示される）
		 */
		@SubapplicationScope
		public int pageNum00800;
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
		/**
		 * 画像表示用の電子カルテ情報
		 */
		@PageScope
		public KarteDto karte;
		/**
		 * 電子カルテ画像リスト
		 */
		@PageScope
		public List<KarteImgDto> karteImgItems;
		/**
		 * 電子カルテ画像インデックス
		 */
		@PageScope
		public int karteImgIndex;
		/**
		 * 店舗のカルテ種別
		 */
		@PageScope
		public Integer karteType;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
		/**
		 * 画面ロジック
		 */
		public transient Hmml00801Logic hmml00801Logic;

		/**
		 * 売上区分タブ名「すべて」
		 */
		public static final String SALES_KBN_TAB_ALL = "salesKbnTabAll";

		/**
		 * 売上区分タブ名「技術・店販」
		 */
		public static final String SALES_KBN_TAB_TECH_AND_SELL = "salesKbnTabTechAndSell";

		/**
		 * 売上区分タブ名「技術」
		 */
		public static final String SALES_KBN_TAB_TECH = "salesKbnTabTech";

		/**
		 * 売上区分タブ名「店販」
		 */
		public static final String SALES_KBN_TAB_SELL = "salesKbnTabSell";

		/**
		 * 売上区分タブ名「業務」
		 */
		public static final String SALES_KBN_TAB_WORK = "salesKbnTabWork";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
		/**
		 * @return
		 * @throws Exception
		 */
		public Class<?> initialize() throws Exception {

			//売上取得
			SalesDto salDto = this.hmml00801Logic.getSales(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.salTermId, this.salesNo);
			//売上明細取得
			this.salDataSubtotalItems = this.hmml00801Logic.getSalesDetailsExpDataList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.salTermId, this.salesNo, 100);

			//売上の項目設定
			this.salSalesDate = salDto.getSalSalesDate();
			this.salGoodsDiscountSubtotal = salDto.getSalGoodsDiscountSubtotal();
			this.salDiscount = salDto.getSalDiscount();
			this.salTotal = salDto.getSalTotal();
			this.salSubTotal = salDto.getSalSubtotal();
			this.cashTotal = salDto.getSalSaleProceedsCash();
			this.cregitTotal = salDto.getSalSaleProceedsCredit();
			this.ticketTotal = salDto.getSalSaleProceedsTicket();
			this.chargeTotal = salDto.getSalUseCharge();
			this.salSaleProceedsReceivable = salDto.getSalSaleProceedsReceivable();
			this.salUsePoint = salDto.getSalUsePoint();
			if (salDataSubtotalItems != null && salDataSubtotalItems.size() > 0) {
				this.salDataSubtotal = salDataSubtotalItems.get(salDataSubtotalIndex).getSalDataSubtotal();
			} else {
				this.salDataSubtotal = 0;
			}
			this.salSaleProceeds =salDto.getSalSaleProceeds();
			this.salKmDiscount = salDto.getSalDiscountKm();

			//売上明細取得
			this.salesDetailsExpItems = this.hmml00801Logic.getSalesDetailsExpList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.salTermId, this.salesNo, 0);

			//売上グループ取得
			this.salesGroupItems = this.hmml00801Logic.getSalesGroupList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.salTermId, this.salesNo);

			//this.totalDiscount = this.hmmk00301Logic.calculateTotalDiscount(salDto,this.salesDetailsExpItems,this.salesGroupItems)

			//割引合計取得
			this.salesDiscount = this.hmml00801Logic.calculateSalesDiscount(salDto,this.salesDetailsExpItems,this.salesGroupItems);

			this.karteType = this.hmml00801Logic.selectKarteType(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);

			this.karte = this.hmml00801Logic.getKarte(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.salTermId, this.salesNo);

			this.karteImgItems = this.hmml00801Logic.getKarteImgItems(this.karte);

			return null;
		}

		/**
		 * @return
		 */
		public Class<? extends HmmlPage> prerender() throws IOException {

			this.JudgmentCustomizeCompany();

			return null;
		}

		/**
		 * 来店履歴に遷移
		 * @return
		 */
		public Class<?> doHmml00800() {

			return Hmml00800Page.class;

		}

		/**
		 * 商品のアイコンのクラス指定
		 * @return
		 */
		public String getGoodsSalesKbnIconStyleClass(){
			//アイコンが美容室特化になっている為、一旦コメントアウト
//			if(HmConst.GOODS_SALES_KBN_TECH.equals(this.salesDetailsExpItems.get(this.dispCntFrom).getSadSalesKbn())){
//				return "icoItemTeq";
//			}
//			else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.salesDetailsExpItems.get(this.dispCntFrom).getSadSalesKbn())){
//				return "icoItemGoods";
//			}
//			else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.salesDetailsExpItems.get(this.dispCntFrom).getSadSalesKbn())){
//				return "icoItemUses";
//			}
			return "";
		}

		/**
		 * 商品割引表示可否
		 * @return
		 */
		public boolean isSadDiscountDisp(){
			if (this.sadDiscount != null) {
	    		return this.sadDiscount != 0;
			} else {
				return false;
			}
		}

		/**
		 * グループ割引表示可否
		 * @return
		 */
		public boolean isSagDiscountDisp(){
			if (this.sagDiscount != null) {
	    		return this.sagDiscount != 0;
			} else {
				return false;
			}
		}

		/**
		 * グループ表示可否
		 * @return
		 */
		public boolean isSalesGroupDisp(){
			for(SalesGroupDto sagDto:this.salesGroupItems) {
				if(sagDto.getSagDiscount() != null && sagDto.getSagDiscount() != 0)return true;
			}
			return false;
		}

		/**
		 * 利用チャージ分表示可否
		 * @return
		 */
		public boolean isChargeDisp(){
			if (this.chargeTotal != null) {
	    		return this.chargeTotal != 0;
			} else {
				return false;
			}
		}

		/**
		 * ポイント利用表示可否
		 * @return
		 */
		public boolean isUsePointDisp(){
			if (this.salUsePoint != null) {
	    		return this.salUsePoint != 0;
			} else {
				return false;
			}
		}

		/**
		 * 会計割引表示可否
		 * @return
		 */
		public boolean isSalDiscountDisp(){
			if (this.salDiscount != null) {
	    		return this.salDiscount != 0;
			} else {
				return false;
			}
		}

		/**
		 * 会計割引表示可否
		 * @return
		 */
		public boolean isSalesDiscountDisp(){
			if (this.salesDiscount != null) {
	    		return this.salesDiscount != 0;
			} else {
				return false;
			}
		}

		/**
		 * マイレージ割引表示可否
		 * @return
		 */
		public boolean isSalKmDiscountDisp(){
			if (this.salKmDiscount != null) {
	    		return this.salKmDiscount != 0;
			} else {
				return false;
			}
		}

		/**
		 * 割引合計表示可否
		 * @return
		 */
		public boolean isTtalDiscountDisp(){
			if (this.totalDiscount != null) {
				return this.totalDiscount != 0;
			} else {
				return false;
			}
		}

		/**
		 * HMML用のレイアウトHTML指定
		 * @return
		 */
		public String getLayout(){

//			this.addUrlParam();

			return HmConst.HMML_LAYOUT_HTML;
		}

		/**
		 * 電子カルテあるか？
		 * @return
		 */
		public boolean isKarte(){
			return this.karte != null;
		}

		/**
		 * カルテ画像1 Live Members表示フラグ
		 * @return
		 */
		public boolean isImage1LiveMembersDispFlag(){
			if(this.karte == null)return false;
			return this.karte.isImage1LiveMembersDispFlag();
		}
		/**
		 * カルテ画像2 Live Members表示フラグ
		 * @return
		 */
		public boolean isImage2LiveMembersDispFlag(){
			if(this.karte == null)return false;
			return this.karte.isImage2LiveMembersDispFlag();
		}
		/**
		 * カルテ画像3 Live Members表示フラグ
		 * @return
		 */
		public boolean isImage3LiveMembersDispFlag(){
			if(this.karte == null)return false;
			return this.karte.isImage3LiveMembersDispFlag();
		}
		/**
		 * カルテ画像4 Live Members表示フラグ
		 * @return
		 */
		public boolean isImage4LiveMembersDispFlag(){
			if(this.karte == null)return false;
			return this.karte.isImage4LiveMembersDispFlag();
		}

		/**
		 * カルテ画像1
		 * @return
		 */
		public String getKarteImage1Src(){
			if(this.karte == null)return "";
			if(!this.karte.isImage1LiveMembersDispFlag())return "";
			return this.hmml00801Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath1(), this.karteType, this.karte.getKyaSex(), 1);
		}
		/**
		 * カルテ画像2
		 * @return
		 */
		public String getKarteImage2Src(){
			if(this.karte == null)return "";
			if(!this.karte.isImage2LiveMembersDispFlag())return "";
			return this.hmml00801Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath2(), this.karteType, this.karte.getKyaSex(), 2);
		}
		/**
		 * カルテ画像3
		 * @return
		 */
		public String getKarteImage3Src(){
			if(this.karte == null)return "";
			if(!this.karte.isImage3LiveMembersDispFlag())return "";
			return this.hmml00801Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath3(), this.karteType, this.karte.getKyaSex(), 3);
		}
		/**
		 * カルテ画像4
		 * @return
		 */
		public String getKarteImage4Src(){
			if(this.karte == null)return "";
			if(!this.karte.isImage4LiveMembersDispFlag())return "";
			return this.hmml00801Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath4(), this.karteType, this.karte.getKyaSex(), 4);
		}
		/**
		 * カルテ画像Src
		 * @return
		 */
		public String getKarteImageSrc(){
			if(this.karteImgItems == null)return "";
			if(this.karteImgItems.get(this.karteImgIndex) == null)return "";
			return this.hmml00801Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(),
					this.karte.isImageServerSaveFlag(), this.karteImgItems.get(this.karteImgIndex).getImagePath(),
					this.karteType, this.karte.getKyaSex(), this.karteImgItems.get(this.karteImgIndex).getImageNo());
		}
		/**
		 * カルテ画像1リンク
		 * @return
		 */
		public String getKarteImage1LinkHref(){
			if(this.karte == null)return "";
			if(!this.karte.isImage1LiveMembersDispFlag())return "";
			return this.hmml00801Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath1(), this.karteType, this.karte.getKyaSex(), 1);
		}
		/**
		 * カルテ画像2リンク
		 * @return
		 */
		public String getKarteImage2LinkHref(){
			if(this.karte == null)return "";
			if(!this.karte.isImage2LiveMembersDispFlag())return "";
			return this.hmml00801Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath2(), this.karteType, this.karte.getKyaSex(), 2);
		}
		/**
		 * カルテ画像3リンク
		 * @return
		 */
		public String getKarteImage3LinkHref(){
			if(this.karte == null)return "";
			if(!this.karte.isImage3LiveMembersDispFlag())return "";
			return this.hmml00801Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath3(), this.karteType, this.karte.getKyaSex(), 3);
		}
		/**
		 * カルテ画像4リンク
		 * @return
		 */
		public String getKarteImage4LinkHref(){
			if(this.karte == null)return "";
			if(!this.karte.isImage4LiveMembersDispFlag())return "";
			return this.hmml00801Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath4(), this.karteType, this.karte.getKyaSex(), 4);
		}
		/**
		 * カルテ画像リンク
		 * @return
		 */
		public String getKarteImageLinkHref(){
			if(this.karteImgItems == null)return "";
			if(this.karteImgItems.get(this.karteImgIndex) == null)return "";
			return this.hmml00801Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(),
					this.karte.isImageServerSaveFlag(), this.karteImgItems.get(this.karteImgIndex).getImagePath(),
					this.karteType, this.karte.getKyaSex(), this.karteImgIndex);
		}
		/**
		 * paramDisplayHistoryPriceFlg
		 *
		 * @return
		 */
		public boolean isDisplayHistoryPriceFlgEnable() {
			return this.paramDisplayHistoryPriceFlg;
		}
}
