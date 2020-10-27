/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 業務商品紐付DTO
 * @author kakuta
 *
 */
@Bean(table="goods_work_link")
public class GoodsWorkLinkDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2963186318292570290L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 商品ID（店舗コード+"-"+端末ID+"-"+シーケンス）
	 */
	private String goodsId;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 業務商品ID（店舗コード+"-"+端末ID+"-"+シーケンス）
	 */
	private String goodsWorkId;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
	 */
	private Timestamp timestamp;

	/*
	 * 表示項目
	 */
	/**
	 * 業務商品名
	 */
	private String gwGoodsWorkName;

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 表示用店舗名
	 */
	private String ofNameDisp;

	/**
	 * POS端末有り
	 */
	private boolean ofUsePosTerm;

	/**
	 * 業務商品リスト
	 */
	private List<GoodsWorkDto> goodsWorkDtoItems;

	public GoodsWorkLinkDto clone() {

		GoodsWorkLinkDto cloneDto = new GoodsWorkLinkDto();

    	cloneDto.companyCd = this.companyCd;
    	cloneDto.goodsId = this.goodsId;
    	cloneDto.officeCd = this.officeCd;
    	cloneDto.goodsWorkId = this.goodsWorkId;
    	cloneDto.gwGoodsWorkName = this.gwGoodsWorkName;
    	cloneDto.regUser = this.regUser;
    	cloneDto.regDate = this.regDate;
    	cloneDto.updUser = this.updUser;
    	cloneDto.timestamp = this.timestamp;
    	cloneDto.ofName = this.ofName;
    	cloneDto.ofNameDisp = this.ofNameDisp;

    	if (this.goodsWorkDtoItems != null) {
        	List<GoodsWorkDto> GoodsWorkDtoList = new ArrayList<GoodsWorkDto>();
        	for (GoodsWorkDto GoodsWorkDto : this.goodsWorkDtoItems) {
        		GoodsWorkDtoList.add(GoodsWorkDto.clone());
    		}
        	cloneDto.goodsWorkDtoItems = GoodsWorkDtoList;
    	}
    	return cloneDto;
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
	 * @return goodsWorkId
	 */
	@Column("goods_work_id")
	public String getGoodsWorkId() {
		return goodsWorkId;
	}

	/**
	 * @param goodsWorkId セットする goodsWorkId
	 */
	public void setGoodsWorkId(String goodsWorkId) {
		this.goodsWorkId = goodsWorkId;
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
	 * @return gwGoodsWorkName
	 */
	public String getGwGoodsWorkName() {
		return gwGoodsWorkName;
	}

	/**
	 * @param gwGoodsWorkName セットする gwGoodsWorkName
	 */
	public void setGwGoodsWorkName(String gwGoodsWorkName) {
		this.gwGoodsWorkName = gwGoodsWorkName;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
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
	 * @param ofNameDisp セットする ofNameDisp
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
	 * @return goodsWorkDtoItems
	 */
	public List<GoodsWorkDto> getGoodsWorkDtoItems() {
		return goodsWorkDtoItems;
	}

	/**
	 * @param goodsWorkDtoItems セットする goodsWorkDtoItems
	 */
	public void setGoodsWorkDtoItems(List<GoodsWorkDto> goodsWorkDtoItems) {
		this.goodsWorkDtoItems = goodsWorkDtoItems;
	}
}
