/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 業務商品明細DTO
 * @author shirokawa
 */
@Bean(table="goods_work_details")
public class GoodsWorkDetailsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3955687331235455387L;

	//DB項目
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 業務商品ID（オフィスコード+"-"+端末ID+"-"+シリアル）
	 */
	private String gwdGoodsWorkId;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 仕入先コード
	 */
	private Integer gwdSupplierCd;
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
	 * 同一店販用商品ID
	 */
	private String gwdSameGoodsSellId;
	/**
	 * 全店商品登録時業務商品非登録店舗フラグ
	 */
	private boolean gwdGoodsExcludeShop;
	/**
	 * 商品原価
	 */
	private Integer gwdGoodsCost;
	/**
	 * 使用回数算出区分
	 */
	private boolean goodsWorkUsageCountKbn;
	/**
	 * 使用回数算出表示順
	 */
	private Integer goodsWorkUsageCountDspOrder;

	//表示項目等
	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 表示用店舗名
	 */
	private String ofNameDisp;

	/**
	 * 一括フラグ（t：一括、f：店舗ごと）
	 */
	private boolean allFlg;

	/**
	 * 業務商品名
	 */
	private String gwGoodsWorkName;

//	/**
//	 * 商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
//	 */
//	private String gdsGoodsId;
//	/**
//	 * 商品グループ
//	 */
//	private String gdsGoodsGroup;
//	/**
//	 * 商品グループ名称
//	 */
//	private String gdsGoodsGroupName;
//	/**
//	 *商品名
//	 */
//	private String gdsGoodsName;
//	/**
//	 * フリガナ
//	 */
//	private String gdsGoodsNameKana;

	/**
	 * POS端末有り
	 */
	private boolean ofUsePosTerm;

	/**
	 * 仕入先コード
	 */
	private String gwdSupplierName;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * クローン
	 */
	public GoodsWorkDetailsDto clone() {

		GoodsWorkDetailsDto cloneDto = new GoodsWorkDetailsDto();

		cloneDto.companyCd = this.companyCd;							//会社コード
		cloneDto.gwdGoodsWorkId = this.gwdGoodsWorkId;							//商品ID（オフィスコード+"-"+端末ID+"-"+シリアル）
		cloneDto.officeCd = this.officeCd;								//オフィスコード
		cloneDto.regUser = this.regUser;								//登録ユーザ
		cloneDto.regDate = this.regDate;								//登録日付
		cloneDto.updUser = this.updUser;								//更新ユーザ
		cloneDto.timestamp = this.timestamp;							//更新日付
		cloneDto.ofName = this.ofName;									//店舗名
		cloneDto.ofNameDisp = this.ofNameDisp;							//表示用店舗名
		cloneDto.ofUsePosTerm = this.ofUsePosTerm;						//POS端末有り

		cloneDto.gwdSupplierCd = this.gwdSupplierCd;					// 仕入先コード
		cloneDto.gwdGoodsExcludeShop = this.gwdGoodsExcludeShop;		// 全店商品登録時業務商品非登録店舗フラグ

		cloneDto.gwdGoodsCost = this.gwdGoodsCost;						// 商品原価
		cloneDto.goodsWorkUsageCountKbn = this.goodsWorkUsageCountKbn;
		cloneDto.goodsWorkUsageCountDspOrder = this.goodsWorkUsageCountDspOrder;

		return cloneDto;
	}

	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}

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
	 * @return gwdGoodsWorkId
	 */
	@Column("gwd_goods_work_id")
	public String getGwdGoodsWorkId() {
		return gwdGoodsWorkId;
	}

	/**
	 * @param gwdGoodsWorkId セットする gwdGoodsWorkId
	 */
	public void setGwdGoodsWorkId(String gwdGoodsWorkId) {
		this.gwdGoodsWorkId = gwdGoodsWorkId;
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
	 * @return gwdSupplierCd
	 */
	@Column("gwd_supplier_cd")
	public Integer getGwdSupplierCd() {
		return gwdSupplierCd;
	}

	/**
	 * @param gwdSupplierCd セットする gwdSupplierCd
	 */
	public void setGwdSupplierCd(Integer gwdSupplierCd) {
		this.gwdSupplierCd = gwdSupplierCd;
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

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName 設定する ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return ofNameDisp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}

	/**
	 * @param ofNameDisp 設定する ofNameDisp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}

	/**
	 * @return ofUsePosTerm
	 */
	public boolean isOfUsePosTerm() {
		return ofUsePosTerm;
	}

	/**
	 * @param ofUsePosTerm セットする ofUsePosTerm
	 */
	public void setOfUsePosTerm(boolean ofUsePosTerm) {
		this.ofUsePosTerm = ofUsePosTerm;
	}

	/**
	 * @return gwdSupplierName
	 */
	public String getGwdSupplierName() {
		return gwdSupplierName;
	}

	/**
	 * @param gwdSupplierName セットする gwdSupplierName
	 */
	public void setGwdSupplierName(String gwdSupplierName) {
		this.gwdSupplierName = gwdSupplierName;
	}

	/**
	 * @return gwdSameGoodsSellId
	 */
	@Column("gwd_same_goods_sell_id")
	public String getGwdSameGoodsSellId() {
		return gwdSameGoodsSellId;
	}

	/**
	 * @param gwdSameGoodsSellId セットする gwdSameGoodsSellId
	 */
	public void setGwdSameGoodsSellId(String gwdSameGoodsSellId) {
		this.gwdSameGoodsSellId = gwdSameGoodsSellId;
	}

	/**
	 * @return gwdGoodsExcludeShop
	 */
	public Boolean isGwdGoodsExcludeShop() {
		return gwdGoodsExcludeShop;
	}

	/**
	 * @param gwdGoodsExcludeShop セットする gwdGoodsExcludeShop
	 */
	public void setGwdGoodsExcludeShop(Boolean gwdGoodsExcludeShop) {
		this.gwdGoodsExcludeShop = gwdGoodsExcludeShop;
	}

	/**
	 * @return gwdGoodsCost
	 */
	@Column("gwd_goods_cost")
	public Integer getGwdGoodsCost() {
		if(gwdGoodsCost == null){
			return 0;
		}else{
			return gwdGoodsCost;
		}
	}

	/**
	 * @param gwdGoodsCost セットする gwdGoodsCost
	 */
	public void setGwdGoodsCost(Integer gwdGoodsCost) {
		this.gwdGoodsCost = gwdGoodsCost;
	}

	/**
	 * @return goodsWorkUsageCountKbn
	 */
	@Column("usage_count_kbn")
	public Boolean getGoodsWorkUsageCountKbn() {
		return goodsWorkUsageCountKbn;
	}

	/**
	 * @param goodsWorkUsageCountKbn セットする goodsWorkUsageCountKbn
	 */
	public void setGoodsWorkUsageCountKbn(Boolean goodsWorkUsageCountKbn) {
		this.goodsWorkUsageCountKbn = goodsWorkUsageCountKbn;
	}

	/**
	 * @return goodsWorkUsageCountDspOrder
	 */
	@Column("usage_count_dsp_order")
	public Integer getGoodsWorkUsageCountDspOrder() {
		return goodsWorkUsageCountDspOrder;
	}

	/**
	 * @param goodsWorkUsageCountDspOrder セットする goodsWorkUsageCountDspOrder
	 */
	public void setGoodsWorkUsageCountDspOrder(Integer goodsWorkUsageCountDspOrder) {
		this.goodsWorkUsageCountDspOrder = goodsWorkUsageCountDspOrder;
	}

	public boolean isAllFlg() {
		return allFlg;
	}

	public void setAllFlg(boolean allFlg) {
		this.allFlg = allFlg;
	}

	public String getGwGoodsWorkName() {
		return gwGoodsWorkName;
	}

	public void setGwGoodsWorkName(String gwGoodsWorkName) {
		this.gwGoodsWorkName = gwGoodsWorkName;
	}


}
