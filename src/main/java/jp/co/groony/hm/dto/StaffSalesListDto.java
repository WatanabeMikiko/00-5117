/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Column;

/**
 * スタッフ別売上一覧DTO
 * @author kakuta
 *
 */
public class StaffSalesListDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5804371113742001041L;

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * スタッフ名
	 */
	private String haUserName;

	/**
	 * 入金ベース売上
	 */
	private Integer nyukinBase;

	/**
	 * 販売金額
	 */
	private Integer hanbaiKingaku;

	/**
	 * 解約・返品
	 */
	private Integer kaiyakuHenpin;

	/**
	 * 売掛金（預かり金種売上）
	 */
	private Integer urikake;

	/**
	 * 売掛入金金額
	 */
	private Integer urikakeNyukin;

	/**
	 * ポイント割引
	 */
	private Integer pointWaribiki;

	/**
	 * @return ofName
	 */
	@Column("of_name")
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
	 * @return haUserName
	 */
	@Column("ha_user_name")
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName セットする haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return nyukinBase
	 */
	@Column("nyukin_base")
	public Integer getNyukinBase() {
		return nyukinBase;
	}

	/**
	 * @param nyukinBase セットする nyukinBase
	 */
	public void setNyukinBase(Integer nyukinBase) {
		this.nyukinBase = nyukinBase;
	}

	/**
	 * @return hanbaiKingaku
	 */
	@Column("hanbai_kingaku")
	public Integer getHanbaiKingaku() {
		return hanbaiKingaku;
	}

	/**
	 * @param hanbaiKingaku セットする hanbaiKingaku
	 */
	public void setHanbaiKingaku(Integer hanbaiKingaku) {
		this.hanbaiKingaku = hanbaiKingaku;
	}

	/**
	 * @return kaiyakuHenpin
	 */
	@Column("kaiyaku_henpin")
	public Integer getKaiyakuHenpin() {
		return kaiyakuHenpin;
	}

	/**
	 * @param kaiyakuHenpin セットする kaiyakuHenpin
	 */
	public void setKaiyakuHenpin(Integer kaiyakuHenpin) {
		this.kaiyakuHenpin = kaiyakuHenpin;
	}

	/**
	 * @return urikake
	 */
	@Column("urikake")
	public Integer getUrikake() {
		return urikake;
	}

	/**
	 * @param urikake セットする urikake
	 */
	public void setUrikake(Integer urikake) {
		this.urikake = urikake;
	}

	/**
	 * @return urikakeNyukin
	 */
	@Column("urikake_nyukin")
	public Integer getUrikakeNyukin() {
		return urikakeNyukin;
	}

	/**
	 * @param urikakeNyukin セットする urikakeNyukin
	 */
	public void setUrikakeNyukin(Integer urikakeNyukin) {
		this.urikakeNyukin = urikakeNyukin;
	}

	/**
	 * @return pointWaribiki
	 */
	@Column("point_waribiki")
	public Integer getPointWaribiki() {
		return pointWaribiki;
	}

	/**
	 * @param pointWaribiki セットする pointWaribiki
	 */
	public void setPointWaribiki(Integer pointWaribiki) {
		this.pointWaribiki = pointWaribiki;
	}
}
