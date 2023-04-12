/**
 * 集計帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * 集計帳票 商品ごとデータ用 Dto
 *
 * @author abe
 */
public class SalesReportTotalUpGoodsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2356389057360134845L;

	/**
	 * 指名
	 */
	public static final String SAD_NOMINATE = "指名";
	/**
	 * フリー
	 */
	public static final String SAD_NOMINATE_FREE = "フリー";
	/**
	 * 指名/フリー以外(社販)
	 */
	public static final String SAD_NOMINATE_OTHER = "－";

	/**
	 * 技術
	 */
	public static final String GDS_SALES_TECH = "技術";
	/**
	 * 店販
	 */
	public static final String GDS_SALES_SELL = "店販";

	/**
	 * 売上明細No
	 */
	private Integer sales_details_no;
	/**
	 * 商品名
	 */
	private String sad_goods_name;
	/**
	 * 回目 + ". " + 販売時施術名称
	 */
	private String sales_round_no_ctd_name;
	/**
	 * 数量
	 */
	private Integer sad_amount;
	/**
	 * 価格
	 */
	private Integer sad_goods_price;
	/**
	 * 商品割引
	 */
	private Integer sad_discount_all;
	/**
	 * 商品合計
	 */
	private Integer sad_goods_total;
	/**
	 * 月会費利用
	 */
	private Integer sad_monthly_used;
	/**
	 * コースチケット利用
	 */
	private Integer sad_course_used;
	/**
	 * 商品ごと施術時間(スタッフ売上 施術時間)
	 */
	private Long sad_working_mins;
	/**
	 * 商品ごと施術担当者名
	 */
	private String sad_ha_user_name;
	/**
	 * 商品ごと指名フラグ(予約施術担当者の指名フラグ)
	 */
	private Boolean sad_nominate_flg;
	/**
	 * 商品ごと指名/フリー
	 */
	private String sad_nominate_flg_name;
	/**
	 * 商品ごと売上区分
	 */
	private String gds_sales_kbn;
	/**
	 * 商品ごと技術/店販
	 */
	private String gds_sales_kbn_name;
	/**
	 * 軽減税率フラグ
	 */
	private boolean vat_relief_flag;


	/**
	 * 商品ごと単価
	 */
	private String gds_unit_price;

	// 前受け機能対応にて追加（項目追加）
	/**
	 * チケット区分（明細データ）
	 */
	private String sad_tckt_kbn;
	/**
	 * 割引（明細データ）
	 */
	private Integer sad_discount;
	/**
	 * 商品売上（明細データ）
	 */
	private Integer sad_proceeds;
	/**
	 * 利用プレミア（明細データ）
	 */
	private Integer sad_use_prem;
	/**
	 * 利用プレミア控除（明細データ）
	 */
	private Integer sad_ded_prem;
	/**
	 * 公開商品コード
	 */
	private String gds_public_goods_cd;
	/**
	 * 会員番号
	 */
	private String sal_kaiin_no;
	/**
	 * 明細番号(ベンチャーバンク様CSVカスタマイズ)
	 */
	private Integer meisaiBango;

	/**
	 * @return sales_details_no
	 */
	public Integer getSales_details_no() {
		return sales_details_no;
	}
	/**
	 * @param sales_details_no 設定する
	 */
	public void setSales_details_no(Integer sales_details_no) {
		this.sales_details_no = sales_details_no;
	}

	/**
	 * @return sad_goods_name
	 */
	public String getSad_goods_name() {
		return sad_goods_name;
	}
	/**
	 * @param sad_goods_name 設定する
	 */
	public void setSad_goods_name(String sad_goods_name) {
		this.sad_goods_name = sad_goods_name;
	}

	/**
	 * @return sad_amount
	 */
	public Integer getSad_amount() {
		return sad_amount;
	}
	/**
	 * @param sad_amount 設定する
	 */
	public void setSad_amount(Integer sad_amount) {
		this.sad_amount = sad_amount;
	}

	/**
	 * @return sad_goods_price
	 */
	public Integer getSad_goods_price() {
		return sad_goods_price;
	}
	/**
	 * @param sad_goods_price 設定する
	 */
	public void setSad_goods_price(Integer sad_goods_price) {
		this.sad_goods_price = sad_goods_price;
	}

	/**
	 * @return sad_discount_all
	 */
	public Integer getSad_discount_all() {
		return sad_discount_all;
	}
	/**
	 * @param sad_discount_all 設定する
	 */
	public void setSad_discount_all(Integer sad_discount_all) {
		this.sad_discount_all = sad_discount_all;
	}

	/**
	 * @return sad_goods_total
	 */
	public Integer getSad_goods_total() {
		return sad_goods_total;
	}
	/**
	 * @param sad_goods_total 設定する
	 */
	public void setSad_goods_total(Integer sad_goods_total) {
		this.sad_goods_total = sad_goods_total;
	}

	/**
	 * @return sad_course_used
	 */
	public Integer getSad_course_used() {
		return sad_course_used;
	}
	/**
	 * @param sad_course_used 設定する
	 */
	public void setSad_course_used(Integer sad_course_used) {
		this.sad_course_used = sad_course_used;
	}

	/**
	 * @return sad_monthly_used
	 */
	public Integer getSad_monthly_used() {
		return sad_monthly_used;
	}
	/**
	 * @param sad_monthly_used 設定する
	 */
	public void setSad_monthly_used(Integer sad_monthly_used) {
		this.sad_monthly_used = sad_monthly_used;
	}
	/**
	 * @return sad_working_mins
	 */
	public Long getSad_working_mins() {
		return sad_working_mins;
	}
	/**
	 * @param sad_working_mins 設定する
	 */
	public void setSad_working_mins(Long sad_working_mins) {
		this.sad_working_mins = sad_working_mins;
	}

	/**
	 * @return sad_ha_user_name
	 */
	public String getSad_ha_user_name() {
		return sad_ha_user_name;
	}
	/**
	 * @param sad_ha_user_name 設定する
	 */
	public void setSad_ha_user_name(String sad_ha_user_name) {
		this.sad_ha_user_name = sad_ha_user_name;
	}

	/**
	 * @return sad_nominate_flg
	 */
	public Boolean getSad_nominate_flg() {
		return sad_nominate_flg;
	}
	/**
	 * @param sad_nominate_flg 設定する
	 */
	public void setSad_nominate_flg(Boolean sad_nominate_flg) {
		this.sad_nominate_flg = sad_nominate_flg;
	}

	/**
	 * @return sad_nominate_flg_name
	 */
	public String getSad_nominate_flg_name() {
		return sad_nominate_flg_name;
	}
	/**
	 * @param sad_nominate_flg_name 設定する
	 */
	public void setSad_nominate_flg_name(String sad_nominate_flg_name) {
		this.sad_nominate_flg_name = sad_nominate_flg_name;
	}


	/**
	 * @return gds_sales_kbn
	 */
	public String getGds_sales_kbn() {
		return gds_sales_kbn;
	}
	/**
	 * @param gds_sales_kbn 設定する
	 */
	public void setGds_sales_kbn(String gds_sales_kbn) {
		this.gds_sales_kbn = gds_sales_kbn;
	}

	/**
	 * @return gds_sales_kbn_name
	 */
	public String getGds_sales_kbn_name() {
		return gds_sales_kbn_name;
	}
	/**
	 * @param gds_sales_kbn_name 設定する
	 */
	public void setGds_sales_kbn_name(String gds_sales_kbn_name) {
		this.gds_sales_kbn_name = gds_sales_kbn_name;
	}

	/**
	 * @return gds_unit_price
	 */
	public String getGds_unit_price() {
		return gds_unit_price;
	}
	/**
	 * @param gds_unit_price 設定する
	 */
	public void setGds_unit_price(String gds_unit_price) {
		this.gds_unit_price = gds_unit_price;
	}

	// 前受け機能対応にて追加（項目追加）

	/**
	 * チケット区分（明細データ） setter
	 *
	 * @param String
	 */
	public void setSad_tckt_kbn(String sad_tckt_kbn) {
		this.sad_tckt_kbn = sad_tckt_kbn;
	}

	/**
	 * チケット区分（明細データ） getter
	 *
	 * @return String
	 */
	public String getSad_tckt_kbn() {
		return sad_tckt_kbn;
	}

	/**
	 * 割引（明細データ） setter
	 *
	 * @param Integer
	 */
	public void setSad_discount(Integer sad_discount) {
		this.sad_discount = sad_discount;
	}

	/**
	 * 割引（明細データ） getter
	 *
	 * @return Integer
	 */
	public Integer getSad_discount() {
		return sad_discount;
	}

	/**
	 * 商品売上（明細データ） setter
	 *
	 * @param Integer
	 */
	public void setSad_proceeds(Integer sad_proceeds) {
		this.sad_proceeds = sad_proceeds;
	}

	/**
	 * 商品売上（明細データ） getter
	 *
	 * @return Integer
	 */
	public Integer getSad_proceeds() {
		return sad_proceeds;
	}

	/**
	 * 利用プレミア（明細データ） setter
	 *
	 * @param Integer
	 */
	public void setSad_use_prem(Integer sad_use_prem) {
		this.sad_use_prem = sad_use_prem;
	}

	/**
	 * 利用プレミア（明細データ） getter
	 *
	 * @return Integer
	 */
	public Integer getSad_use_prem() {
		return sad_use_prem;
	}

	/**
	 * 利用プレミア控除（明細データ） setter
	 *
	 * @param Integer
	 */
	public void setSad_ded_prem(Integer sad_ded_prem) {
		this.sad_ded_prem = sad_ded_prem;
	}

	/**
	 * 利用プレミア控除（明細データ） getter
	 *
	 * @return Integer
	 */
	public Integer getSad_ded_prem() {
		return sad_ded_prem;
	}
	/**
	 * @return sales_round_no_ctd_name
	 */
	public String getSales_round_no_ctd_name() {
		return sales_round_no_ctd_name;
	}
	/**
	 * @param sales_round_no_ctd_name セットする sales_round_no_ctd_name
	 */
	public void setSales_round_no_ctd_name(String sales_round_no_ctd_name) {
		this.sales_round_no_ctd_name = sales_round_no_ctd_name;
	}

	/**
	 * @return vat_relief_flag
	 */
	public boolean getVatReliefFlag() {
		return vat_relief_flag;
	}
	/**
	 * @param vat_relief_flag セットする vat_relief_flag
	 */
	public void setVatReliefFlag(boolean vat_relief_flag) {
		this.vat_relief_flag = vat_relief_flag;
	}
	/**
	 * @return gds_public_goods_cd
	 */
	public String getGds_public_goods_cd() {
		return gds_public_goods_cd;
	}
	/**
	 * @param gds_public_goods_cd セットする gds_public_goods_cd
	 */
	public void setGds_public_goods_cd(String gds_public_goods_cd) {
		this.gds_public_goods_cd = gds_public_goods_cd;
	}
	/**
	 * @return sal_kaiin_no
	 */
	public String getSal_kaiin_no() {
		return sal_kaiin_no;
	}
	/**
	 * @param sal_kaiin_no セットする sal_kaiin_no
	 */
	public void setSal_kaiin_no(String sal_kaiin_no) {
		this.sal_kaiin_no = sal_kaiin_no;
	}
	/**
	 * @return meisaiBango
	 */
	public Integer getMeisaiBango() {
		return meisaiBango;
	}
	/**
	 * @param meisaiBango セットする meisaiBango
	 */
	public void setMeisaiBango(Integer meisaiBango) {
		this.meisaiBango = meisaiBango;
	}

}
