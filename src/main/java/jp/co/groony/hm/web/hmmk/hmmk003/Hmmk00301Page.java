/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk003;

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
import jp.co.groony.hm.web.hmmk.HmmkPage;

/**
 * モバイル－来店履歴詳細　ページ
 *
 *
 * @author fukuie
 *
 */
public class Hmmk00301Page extends HmmkPage {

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
	@NumberConverter(pattern="\\###0")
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
	@NumberConverter(pattern="\\###0")
	public Integer salDataSubtotal;
	/**
	 * 割引額
	 */
	@PageScope
	@NumberConverter(pattern="\\###0;-\\###0")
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
	@NumberConverter(pattern="\\###0;-\\###0")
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
	@NumberConverter(pattern="\\###0")
	public Integer salGoodsDiscountSubtotal;
	/**
	 * 割引額
	 */
	@PageScope
	@NumberConverter(pattern="\\###0;-\\###0")
	public Integer salDiscount;
	/**
	 * 売上合計
	 */
	@PageScope
	@NumberConverter(pattern="\\###0")
	public Integer salTotal;
	/**
	 * 小計合計
	 */
	@PageScope
	@NumberConverter(pattern="￥###0")
	public Integer salSubTotal;
	/**
	 * 割引額合計
	 */
	@PageScope
	@NumberConverter(pattern="\\###0;-\\###0")
	public Integer totalDiscount;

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
	public int pageNum00300;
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
	public transient Hmmk00301Logic hmmk00301Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//売上取得
		SalesDto salDto = this.hmmk00301Logic.getSales(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.salTermId, this.salesNo);

		//売上明細取得
		this.salDataSubtotalItems = this.hmmk00301Logic.getSalesDetailsExpDataList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.salTermId, this.salesNo, 0);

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
		this.salDataSubtotal = salDataSubtotalItems.get(salDataSubtotalIndex).getSalDataSubtotal();
		this.salSaleProceeds =salDto.getSalSaleProceeds();
		this.salKmDiscount = salDto.getSalDiscountKm();

		//売上明細取得
		this.salesDetailsExpItems = this.hmmk00301Logic.getSalesDetailsExpList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.salTermId, this.salesNo, 0);

		//売上グループ取得
		this.salesGroupItems = this.hmmk00301Logic.getSalesGroupList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.salTermId, this.salesNo);

		//this.totalDiscount = this.hmmk00301Logic.calculateTotalDiscount(salDto,this.salesDetailsExpItems,this.salesGroupItems);

		//割引合計取得
		this.salesDiscount = this.hmmk00301Logic.calculateSalesDiscount(salDto,this.salesDetailsExpItems,this.salesGroupItems);

		this.karteType = this.hmmk00301Logic.selectKarteType(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);

		this.karte = this.hmmk00301Logic.getKarte(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.salTermId, this.salesNo);

		this.karteImgItems = this.hmmk00301Logic.getKarteImgItems(this.karte);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		this.JudgmentCustomizeCompany();

		return null;
	}

	/**
	 * 来店履歴に遷移
	 * @return
	 */
	public Class<?> doHmmk00300() {

		return Hmmk00300Page.class;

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
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		this.addUrlParam();

		return HmConst.HMMK_LAYOUT_HTML;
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
	public String getKarteImage1Href(){
		if(this.karte == null)return "";
		if(!this.karte.isImage1LiveMembersDispFlag())return "";
		return this.hmmk00301Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath1(), this.karteType, this.karte.getKyaSex(), 1);
	}
	/**
	 * カルテ画像2
	 * @return
	 */
	public String getKarteImage2Href(){
		if(this.karte == null)return "";
		if(!this.karte.isImage2LiveMembersDispFlag())return "";
		return this.hmmk00301Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath2(), this.karteType, this.karte.getKyaSex(), 2);
	}
	/**
	 * カルテ画像3
	 * @return
	 */
	public String getKarteImage3Href(){
		if(this.karte == null)return "";
		if(!this.karte.isImage3LiveMembersDispFlag())return "";
		return this.hmmk00301Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath3(), this.karteType, this.karte.getKyaSex(), 3);
	}
	/**
	 * カルテ画像4
	 * @return
	 */
	public String getKarteImage4Href(){
		if(this.karte == null)return "";
		if(!this.karte.isImage4LiveMembersDispFlag())return "";
		return this.hmmk00301Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(), this.karte.isImageServerSaveFlag(), this.karte.getImagePath4(), this.karteType, this.karte.getKyaSex(), 4);
	}
	/**
	 * カルテ画像Href
	 * @return
	 */
	public String getKarteImageHref(){
		if(this.karteImgItems == null)return "";
		if(this.karteImgItems.get(this.karteImgIndex) == null)return "";
		return this.hmmk00301Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(),
				this.karte.isImageServerSaveFlag(), this.karteImgItems.get(this.karteImgIndex).getImagePath(),
				this.karteType, this.karte.getKyaSex(), this.karteImgItems.get(this.karteImgIndex).getImageNo());
	}
	/**
	 * カルテ画像名
	 * @return
	 */
	public String getKarteImageName(){
		if(this.karteImgItems == null)return "";
		if(this.karteImgItems.get(this.karteImgIndex) == null)return "";
		return "画像" + String.valueOf(this.karteImgItems.get(this.karteImgIndex).getImageNo());
	}
}
