/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 商品棚卸DTO
 * @author shirokawa
 *
 */
@Bean(table="goods_stocktaking")
public class GoodsStocktakingDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8579377359130665247L;

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 棚卸NO
	 */
	private Integer goodsStocktakingNo;
	/**
	 * 棚卸日時
	 */
	private Timestamp goodsStocktakingDate;
	/**
	 * 棚卸担当コード（販促ユーザーＩＤ）
	 */
	private String goodsStocktakingTantouCd;
	/**
	 * 棚卸担当名（販促ユーザー名）
	 */
	private String goodsStocktakingTantouName;
	/**
	 * 棚卸ステータス区分（1:入力中,2:完了済,3:中止）
	 */
	private String goodsStocktakingStatusKbn;
	/**
	 * 集計フラグ（true:集計用棚卸,false:通常の棚卸）
	 */
	private boolean goodsStocktakingAggregateFlg;
	/**
	 * 承認ユーザ
	 */
	private String	authUser;
	private String	authUserName;
	/**
	 * 承認日付
	 */
	private Timestamp authDate;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp timestamp;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return goodsStocktakingNo
	 */
	@Column("goods_stocktaking_no")
	public Integer getGoodsStocktakingNo() {
		return goodsStocktakingNo;
	}

	/**
	 * @param goodsStocktakingNo セットする goodsStocktakingNo
	 */
	public void setGoodsStocktakingNo(Integer goodsStocktakingNo) {
		this.goodsStocktakingNo = goodsStocktakingNo;
	}

	/**
	 * @return goodsStocktakingDate
	 */
	@Column("goods_stocktaking_date")
	public Timestamp getGoodsStocktakingDate() {
		return goodsStocktakingDate;
	}

	/**
	 * @param goodsStocktakingDate セットする goodsStocktakingDate
	 */
	public void setGoodsStocktakingDate(Timestamp goodsStocktakingDate) {
		this.goodsStocktakingDate = goodsStocktakingDate;
	}

	/**
	 * @return goodsStocktakingTantouCd
	 */
	@Column("goods_stocktaking_tantou_cd")
	public String getGoodsStocktakingTantouCd() {
		return goodsStocktakingTantouCd;
	}

	/**
	 * @param goodsStocktakingTantouCd セットする goodsStocktakingTantouCd
	 */
	public void setGoodsStocktakingTantouCd(String goodsStocktakingTantouCd) {
		this.goodsStocktakingTantouCd = goodsStocktakingTantouCd;
	}

	/**
	 * @return goodsStocktakingTantouName
	 */
	@Column("goods_stocktaking_tantou_name")
	public String getGoodsStocktakingTantouName() {
		return goodsStocktakingTantouName;
	}

	/**
	 * @param goodsStocktakingTantouName セットする goodsStocktakingTantouName
	 */
	public void setGoodsStocktakingTantouName(String goodsStocktakingTantouName) {
		this.goodsStocktakingTantouName = goodsStocktakingTantouName;
	}

	/**
	 * @return goodsStocktakingStatusKbn
	 */
	@Column("goods_stocktaking_status_kbn")
	public String getGoodsStocktakingStatusKbn() {
		return goodsStocktakingStatusKbn;
	}

	/**
	 * @param goodsStocktakingStatusKbn セットする goodsStocktakingStatusKbn
	 */
	public void setGoodsStocktakingStatusKbn(String goodsStocktakingStatusKbn) {
		this.goodsStocktakingStatusKbn = goodsStocktakingStatusKbn;
	}

	/**
	 * @return goodsStocktakingAggregateFlg
	 */
	public boolean isGoodsStocktakingAggregateFlg() {
		return goodsStocktakingAggregateFlg;
	}

	/**
	 * @param goodsStocktakingAggregateFlg セットする goodsStocktakingAggregateFlg
	 */
	public void setGoodsStocktakingAggregateFlg(boolean goodsStocktakingAggregateFlg) {
		this.goodsStocktakingAggregateFlg = goodsStocktakingAggregateFlg;
	}

	/**
	 * @return authUser
	 */
	@Column("auth_user")
	public String getAuthUser() {
		return authUser;
	}

	/**
	 * @param authUser セットする authUser
	 */
	public void setAuthUser(String authUser) {
		this.authUser = authUser;
	}

	/**
	 * @return authUserName
	 */
	public String getAuthUserName() {
		return authUserName;
	}

	/**
	 * @param authUserName セットする authUserName
	 */
	public void setAuthUserName(String authUserName) {
		this.authUserName = authUserName;
	}

	/**
	 * @return authDate
	 */
	@Column("auth_date")
	public Timestamp getAuthDate() {
		return authDate;
	}

	/**
	 * @param authDate セットする authDate
	 */
	public void setAuthDate(Timestamp authDate) {
		this.authDate = authDate;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public boolean isDelflg() {
		return delflg;
	}

	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}
}
