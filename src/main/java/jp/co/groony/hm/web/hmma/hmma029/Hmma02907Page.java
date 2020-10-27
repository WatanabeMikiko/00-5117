package jp.co.groony.hm.web.hmma.hmma029;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.dto.SalesReportTotalUpGoodsDto;
import jp.co.groony.util.GrStr;

/**
 * 会計情報ウィンドウ
 * @author shirokawa
 */
public class Hmma02907Page extends HmmaPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 集計データ
	 */
	@PageScope
	public List<SalesReportTotalUpDataDto> salReportTotalUpDtoItems;
	/**
	 * 集計データインデックス
	 */
	@PageScope
	public Integer salReportTotalUpDtoIndex;

	/**
	 * 店舗名
	 */
	@PageScope
	public String of_name;
	/**
	 * 売上日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp sal_sales_date;
	/**
	 * 売上営業日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date sal_open_date;
	/**
	 * レジ担当
	 */
	@PageScope
	public String reg_user_name;
	/**
	 * 顧客名
	 */
	@PageScope
	public String kya_name;
	/**
	 * 送料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salPostage;
	/**
	 * 手数料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salSettlementFee;
	/**
	 * 小計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_subtotal;
	/**
	 * 総割引額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_discount_all;
	/**
	 * 利用ポイント
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_use_point;
	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds;
	/**
	 * 消費税額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_consumption_tax;
	/**
	 * コースチケット利用
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_course_used;
	/**
	 * 担当者
	 */
	@PageScope
	public String sal_ha_user_name;
	/**
	 * 施術時間
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_working_mins;
	/**
	 * 指名/フリー
	 */
	@PageScope
	public String sal_nominate_flg_name;
	/**
	 * 前受け金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sal_deposit;
	/**
	 * 売掛金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds_receivable;
	/**
	 * 売上金額[現金]
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds_cash;
	/**
	 * 売上金額[クレジット]
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds_credit;
	/**
	 * 売上金額[金券]
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds_ticket;
	/**
	 * 利用チャージ
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_use_charge;
	/**
	 * 売上金額[非課税商品券売上]
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds_taxfree;


	/**
	 * 商品 List
	 */
	@PageScope
	public List<SalesReportTotalUpGoodsDto> salReportTotalUpGoodsDtoItems;
	/**
	 * salReportTotalUpGoodsDto Index
	 */
	@PageScope
	public Integer salReportTotalUpGoodsDtoIndex;
	/**
	 * 商品名
	 */
	@PageScope
	public String sad_goods_name;
	/**
	 * 商品ごと技術/店販
	 */
	@PageScope
	public String gds_sales_kbn_name;
	/**
	 * 価格
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_goods_price;
	/**
	 * 数量
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_amount;
	/**
	 * 商品合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_goods_total;
	/**
	 * 商品ごと割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_discount;
	/**
	 * 商品ごと商品売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_proceeds;
	/**
	 * コースチケット利用
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_course_used;
	/**
	 * 商品ごと施術担当者名
	 */
	@PageScope
	public String sad_ha_user_name;
	/**
	 * 商品ごと施術時間(スタッフ売上 施術時間)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sad_working_mins;
	/**
	 * 商品ごと指名/フリー
	 */
	@PageScope
	public String sad_nominate_flg_name;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 端末ID
	 */
	@PageScope
	public String salTermId;

	/**
	 * 売上No
	 */
	@PageScope
	public Integer salesNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ECサイトの契約有無
	 */
	@PageScope
	public boolean ecSiteAble;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

//	/**
//	 * 画面ID
//	 */
//	@PageScope
//	private static final String PAGE_ID = "hmma_hmma029_hmma02907";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02907Logic hmma02907Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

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

		//ECサイトの契約有無
		this.ecSiteAble = this.hmma02907Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_EC);

		this.salReportTotalUpDtoItems = this.hmma02907Logic.selectSalesReportTotalUpBySalesNo(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.salTermId, this.salesNo);

		return null;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * レシート番号
	 * @return
	 */
	public String getReceiptNo() {

		SalesReportTotalUpDataDto srtudDto = this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex);
		String receiptNo;
		try {
			if(srtudDto.getSal_group_sales_no() == null) {
				receiptNo = srtudDto.getOffice_cd().toString() + "-" + srtudDto.getSal_term_id() + "-" + srtudDto.getSales_no().toString();
			} else {
				receiptNo = srtudDto.getOffice_cd().toString() + "-" + srtudDto.getSal_term_id() + "-" + srtudDto.getSal_group_sales_no().toString();
			}
		} catch (Exception e) {
			receiptNo = "";
		}
		return receiptNo;
	}

	/**
	 * 明細の購入商品、区分、単価、数量、小計、割引、商品売上、コースチケットを表示するか？
	 * @return
	 */
	public boolean isDetailsMainDisp(){
		//最初の行なら<td>を表示する
		if (salReportTotalUpGoodsDtoIndex == 0) {
			return true;
		}
		//現在の売上明細Noが直前の行と異なる場合は<td>を表示する
		Integer beforeNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex-1).getSales_details_no();
		Integer currentNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSales_details_no();
		String beforeName = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex-1).getSad_goods_name();
		String currentName = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSad_goods_name();
		String beforeRoundNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex-1).getSales_round_no_ctd_name();
		String currentRoundNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSales_round_no_ctd_name();
		if(beforeNo.equals(currentNo) && GrStr.compareString(beforeName, currentName) && GrStr.compareString(beforeRoundNo, currentRoundNo))
			return false;

		return true;
	}

//	/**
//	 * HMMN用のレイアウトHTML指定
//	 * @return
//	 */
//	public String getLayout(){
//
//		return HmConst.HMMA_LAYOUT_HTML;
//	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 明細の購入商品、区分、単価、数量、小計、割引、商品売上、コースチケットのrowspan
	 */
	public int getDetailsTd1Rowspan(){return this.getDetailsTdRowspan();}
	public int getDetailsTd2Rowspan(){return this.getDetailsTdRowspan();}
	public int getDetailsTd3Rowspan(){return this.getDetailsTdRowspan();}
	public int getDetailsTd4Rowspan(){return this.getDetailsTdRowspan();}
	public int getDetailsTd5Rowspan(){return this.getDetailsTdRowspan();}
	public int getDetailsTd6Rowspan(){return this.getDetailsTdRowspan();}
	public int getDetailsTd7Rowspan(){return this.getDetailsTdRowspan();}
	public int getDetailsTd8Rowspan(){return this.getDetailsTdRowspan();}
	/**
	 * 明細の購入商品、区分、単価、数量、小計、割引、商品売上、コースチケットのrowspan
	 * @return
	 */
	private int getDetailsTdRowspan(){
		//現在の売上明細Noと同じカテゴリ名が連続する行数を返す
		int rowspan = 1;
		Integer beforeNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSales_details_no();
		String beforeName = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSad_goods_name();
		String beforeRoundNo = salReportTotalUpGoodsDtoItems.get(salReportTotalUpGoodsDtoIndex).getSales_round_no_ctd_name();
		for (int i = salReportTotalUpGoodsDtoIndex + 1; i < salReportTotalUpGoodsDtoItems.size(); i++) {
			Integer currentNo = salReportTotalUpGoodsDtoItems.get(i).getSales_details_no();
			String currentName = salReportTotalUpGoodsDtoItems.get(i).getSad_goods_name();
			String currentRoundNo = salReportTotalUpGoodsDtoItems.get(i).getSales_round_no_ctd_name();

			if(!beforeNo.equals(currentNo) || !GrStr.compareString(beforeName, currentName) || !GrStr.compareString(beforeRoundNo, currentRoundNo))
				break;

			++rowspan;
		}
		return rowspan;
	}

}
