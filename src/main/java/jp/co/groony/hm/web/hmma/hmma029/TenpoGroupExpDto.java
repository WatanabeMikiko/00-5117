/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma029;

import java.io.Serializable;

import jp.co.groony.hm.dto.TenpoGroupDto;


/**
 * 店舗グループ 拡張DTO
 * @author shirokawa
 *
 */
public class TenpoGroupExpDto extends TenpoGroupDto implements Serializable  {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -205473948161342636L;

	/**
	 * 店舗グループ名文字数カット
	 */
	private String tenpoGroupCutNameDsp;
	
	/**
	 * 縦幅数
	 */
	private Integer tgeRowCnt;
	
	/**
	 * 横線数
	 */
	private Integer tgeBorderCnt;
	
	/**
	 * 階層レベル
	 */
	private Integer tgeHierarchyLevel;
	
	/**
	 * 子店舗グループ追加済みフラグ
	 */
	private boolean childAddFlg;
	
	/**
	 * 横線追加済みフラグ
	 */
	private boolean borderAddFlg;
	
	/**
	 * コンストラクタ
	 */
	public TenpoGroupExpDto() {
		super();
		this.tgeRowCnt = 0;
		this.tgeHierarchyLevel = 0;
		this.childAddFlg = false;
		this.borderAddFlg = false;
	}
	
	/**
	 * @return childAddFlg
	 */
	public boolean isChildAddFlg() {
		return childAddFlg;
	}

	/**
	 * @param childAddFlg 設定する childAddFlg
	 */
	public void setChildAddFlg(boolean childAddFlg) {
		this.childAddFlg = childAddFlg;
	}

	/**
	 * @return tgeRowCnt
	 */
	public Integer getTgeRowCnt() {
		return tgeRowCnt;
	}

	/**
	 * @param tgeRowCnt 設定する tgeRowCnt
	 */
	public void setTgeRowCnt(Integer tgeRowCnt) {
		this.tgeRowCnt = tgeRowCnt;
	}

	/**
	 * @return tgeHierarchyLevel
	 */
	public Integer getTgeHierarchyLevel() {
		return tgeHierarchyLevel;
	}

	/**
	 * @param tgeHierarchyLevel 設定する tgeHierarchyLevel
	 */
	public void setTgeHierarchyLevel(Integer tgeHierarchyLevel) {
		this.tgeHierarchyLevel = tgeHierarchyLevel;
	}

	/**
	 * @return borderAddFlg
	 */
	public boolean isBorderAddFlg() {
		return borderAddFlg;
	}

	/**
	 * @param borderAddFlg 設定する borderAddFlg
	 */
	public void setBorderAddFlg(boolean borderAddFlg) {
		this.borderAddFlg = borderAddFlg;
	}

	/**
	 * @return tgeBorderCnt
	 */
	public Integer getTgeBorderCnt() {
		return tgeBorderCnt;
	}

	/**
	 * @param tgeBorderCnt 設定する tgeBorderCnt
	 */
	public void setTgeBorderCnt(Integer tgeBorderCnt) {
		this.tgeBorderCnt = tgeBorderCnt;
	}
	
	/**
	 * @return tenpoGroupCutNameDsp
	 */
	public String getTenpoGroupCutNameDsp() {
		return tenpoGroupCutNameDsp;
	}

	/**
	 * @param tenpoGroupCutNameDsp 設定する tenpoGroupCutNameDsp
	 */
	public void setTenpoGroupCutNameDsp(String tenpoGroupCutNameDsp) {
		this.tenpoGroupCutNameDsp = tenpoGroupCutNameDsp;
	}

	/**
	 * 縦幅数カウント
	 * @param tgeRowCnt
	 */
	public void addTgeRowCnt(Integer tgeRowCnt) {
		if(this.tgeRowCnt == null)this.tgeRowCnt = 0;
		this.tgeRowCnt += tgeRowCnt;
	}
	
	/**
	 * 横線数カウント
	 * @param tgeRowCnt
	 */
	public void addTgeBorderCnt(Integer tgeBorderCnt) {
		if(this.tgeBorderCnt == null)this.tgeBorderCnt = 0;
		this.tgeBorderCnt += tgeBorderCnt;
	}
}