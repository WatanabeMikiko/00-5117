/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 商品予約可能日時テンポラリ DTO
 * @author kakuta
 *
 */
@Bean(table="goods_reservation_datetime_temp")
public class GoodsReservationDatetimeTempDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3353039332522125704L;
	/**
	 * セッションID
	 */
	private String sessionId;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 商品予約可能日時No
	 */
	private Integer grdNo;
	/**
	 * 商品予約可能日付
	 */
	private Timestamp grdDate;
	/**
	 * 商品予約可能開始時刻
	 */
	private Timestamp grdStartTime;
	/**
	 * 商品予約可能終了時刻
	 */
	private Timestamp grdEndTime;
	/**
	 * 追加フラグ
	 */
	private boolean addFlg;
	/**
	 * 削除フラグ
	 */
	private boolean delFlg;

	/*----------------------------------------------*/
	/* 表示項目										*/
	/*----------------------------------------------*/
	/**
	 * 削除チェック
	 */
	private boolean delchk;
	/**
	 * 店舗名
	 */
	private String ofName;
	/**
	 * 表示用店舗名
	 */
	private String ofNameDisp;
	/**
	 * 商品グループ
	 */
	private String goodsGroupName;
	/**
	 * 商品
	 */
	private String gdsGoodsName;

	/**
	 * @return sessionId
	 */
	@Column("session_id")
	public String getSessionId() {
		return sessionId;
	}

	/**
	 * @param sessionId セットする sessionId
	 */
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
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
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return grdNo
	 */
	@Column("grd_no")
	public Integer getGrdNo() {
		return grdNo;
	}

	/**
	 * @param grdNo セットする grdNo
	 */
	public void setGrdNo(Integer grdNo) {
		this.grdNo = grdNo;
	}

	/**
	 * @return grdDate
	 */
	@Column("grd_date")
	public Timestamp getGrdDate() {
		return grdDate;
	}

	/**
	 * @param grdDate セットする grdDate
	 */
	public void setGrdDate(Timestamp grdDate) {
		this.grdDate = grdDate;
	}

	/**
	 * @return grdStartTime
	 */
	@Column("grd_start_time")
	public Timestamp getGrdStartTime() {
		return grdStartTime;
	}

	/**
	 * @param grdStartTime セットする grdStartTime
	 */
	public void setGrdStartTime(Timestamp grdStartTime) {
		this.grdStartTime = grdStartTime;
	}

	/**
	 * @return grdEndTime
	 */
	@Column("grd_end_time")
	public Timestamp getGrdEndTime() {
		return grdEndTime;
	}

	/**
	 * @param grdEndTime セットする grdEndTime
	 */
	public void setGrdEndTime(Timestamp grdEndTime) {
		this.grdEndTime = grdEndTime;
	}

	/**
	 * @return addFlg
	 */
	@Column("add_flg")
	public boolean isAddFlg() {
		return addFlg;
	}

	/**
	 * @param addFlg セットする addFlg
	 */
	public void setAddFlg(boolean addFlg) {
		this.addFlg = addFlg;
	}

	/**
	 * @return delFlg
	 */
	@Column("del_flg")
	public boolean isDelFlg() {
		return delFlg;
	}

	/**
	 * @param delFlg セットする delFlg
	 */
	public void setDelFlg(boolean delFlg) {
		this.delFlg = delFlg;
	}

	/**
	 * @param goodsGroupName セットする goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return goodsGroupName
	 */
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param gdsGoodsName セットする gdsGoodsName
	 */
	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
	}

	/**
	 * @return gdsGoodsName
	 */
	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	/**
	 * @param delchk セットする delchk
	 */
	public void setDelchk(boolean delchk) {
		this.delchk = delchk;
	}

	/**
	 * @return delchk
	 */
	public boolean isDelchk() {
		return delchk;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofNameDisp セットする ofNameDisp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}

	/**
	 * @return ofNameDisp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}
}
