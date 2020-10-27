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
 * アプローチ商品DTO
 * @author h.ikemoto
 *
 */
@Bean(table="approach_goods")
public class ApproachGoodsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2489398282608672573L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * アプローチ商品NO
	 */
	private Integer approachGoodsNo;
	/**
	 * 販売商品ID
	 */
	private String sellGoodsId;
	/**
	 * アプローチ商品ID
	 */
	private String approachGoodsId;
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

//以下DB以外の項目

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 表示用店舗名
	 */
	private String ofNameDisp;

	/**
	 * アプローチ商品名
	 */
	private String approachGoodsName;

	/**
	 * POS端末有り
	 */
	private boolean ofUsePosTerm;

	/**
	 * アプローチ商品リスト
	 */
	private List<GoodsDto> officeApproachGoodsItems;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * クローン
	 */
	public ApproachGoodsDto clone() {

		ApproachGoodsDto cloneDto = new ApproachGoodsDto();

		cloneDto.companyCd = this.companyCd;							//会社コード

    	cloneDto.officeCd = this.officeCd;
    	cloneDto.approachGoodsNo = this.approachGoodsNo;
    	cloneDto.sellGoodsId = this.sellGoodsId;
    	cloneDto.approachGoodsId = this.approachGoodsId;
    	cloneDto.regUser = this.regUser;
    	cloneDto.regDate = this.regDate;
    	cloneDto.updUser = this.updUser;
    	cloneDto.timestamp = this.timestamp;
    	cloneDto.ofName = this.ofName;
    	cloneDto.ofNameDisp = this.ofNameDisp;
    	cloneDto.approachGoodsName = this.approachGoodsName;
    	cloneDto.ofUsePosTerm = this.ofUsePosTerm;

    	if (this.officeApproachGoodsItems != null) {
        	List<GoodsDto> GoodsDtoList = new ArrayList<GoodsDto>();
        	for (GoodsDto GoodsDto : this.officeApproachGoodsItems) {
    			GoodsDtoList.add(GoodsDto.clone());
    		}
        	cloneDto.officeApproachGoodsItems = GoodsDtoList;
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
	 * @return approachGoodsNo
	 */
	@Column("approach_goods_no")
	public Integer getApproachGoodsNo() {
		return approachGoodsNo;
	}

	/**
	 * @param approachGoodsNo セットする approachGoodsNo
	 */
	public void setApproachGoodsNo(Integer approachGoodsNo) {
		this.approachGoodsNo = approachGoodsNo;
	}

	/**
	 * @return sellGoodsId
	 */
	@Column("sell_goods_id")
	public String getSellGoodsId() {
		return sellGoodsId;
	}

	/**
	 * @param sellGoodsId セットする sellGoodsId
	 */
	public void setSellGoodsId(String sellGoodsId) {
		this.sellGoodsId = sellGoodsId;
	}

	/**
	 * @return approachGoodsId
	 */
	@Column("approach_goods_id")
	public String getApproachGoodsId() {
		return approachGoodsId;
	}

	/**
	 * @param approachGoodsId セットする approachGoodsId
	 */
	public void setApproachGoodsId(String approachGoodsId) {
		this.approachGoodsId = approachGoodsId;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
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
	 * @return approachGoodsName
	 */
	public String getApproachGoodsName() {
		return approachGoodsName;
	}


	/**
	 * @param approachGoodsName セットする approachGoodsName
	 */
	public void setApproachGoodsName(String approachGoodsName) {
		this.approachGoodsName = approachGoodsName;
	}


	/**
	 * @return officeApproachGoodsItems
	 */
	public List<GoodsDto> getOfficeApproachGoodsItems() {
		return officeApproachGoodsItems;
	}


	/**
	 * @param officeApproachGoodsItems セットする officeApproachGoodsItems
	 */
	public void setOfficeApproachGoodsItems(List<GoodsDto> officeApproachGoodsItems) {
		this.officeApproachGoodsItems = officeApproachGoodsItems;
	}




}
