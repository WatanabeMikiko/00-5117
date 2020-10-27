/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma029;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


/**
 * 店舗グループ拡張DTOリストDTO
 * @author shirokawa
 *
 */
public class TenpoGroupExpListDto implements Serializable  {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1135899009992973183L;

	/**
	 * 店舗グループ拡張DTOリスト
	 */
	private List<TenpoGroupExpDto> tgeItems;
	
	/**
	 * 横線行モードフラグ
	 */
	private boolean tgelBorderModeFlg;
	
	/**
	 * 横線の階層レベル
	 */
	private Integer tgelBorderHierarchyLevel;
	
	/**
	 * コンストラクタ
	 */
	public TenpoGroupExpListDto() {
		super();
		this.tgelBorderModeFlg = false;
		this.tgelBorderHierarchyLevel = 0;
		this.tgeItems = new ArrayList<TenpoGroupExpDto>();
	}

	/**
	 * @return tgeItems
	 */
	public List<TenpoGroupExpDto> getTgeItems() {
		return tgeItems;
	}

	/**
	 * @param tgeItems 設定する tgeItems
	 */
	public void setTgeItems(List<TenpoGroupExpDto> tgeItems) {
		this.tgeItems = tgeItems;
	}

	/**
	 * @return tgelBorderHierarchyLevel
	 */
	public Integer getTgelBorderHierarchyLevel() {
		return tgelBorderHierarchyLevel;
	}

	/**
	 * @param tgelBorderHierarchyLevel 設定する tgelBorderHierarchyLevel
	 */
	public void setTgelBorderHierarchyLevel(Integer tgelBorderHierarchyLevel) {
		this.tgelBorderHierarchyLevel = tgelBorderHierarchyLevel;
	}

	/**
	 * @return tgelBorderModeFlg
	 */
	public boolean isTgelBorderModeFlg() {
		return tgelBorderModeFlg;
	}

	/**
	 * @param tgelBorderModeFlg 設定する tgelBorderModeFlg
	 */
	public void setTgelBorderModeFlg(boolean tgelBorderModeFlg) {
		this.tgelBorderModeFlg = tgelBorderModeFlg;
	}
	
	/**
	 * 店舗グループ拡張DTOをリストの先頭に追加する
	 * @param tgeDto
	 */
	public void firstAddTenpoGroupExp(TenpoGroupExpDto tgeDto){
		this.tgeItems.add(0,tgeDto);
	}
	
}