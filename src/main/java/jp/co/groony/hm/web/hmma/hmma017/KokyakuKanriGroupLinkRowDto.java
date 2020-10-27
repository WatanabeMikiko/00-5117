package jp.co.groony.hm.web.hmma.hmma017;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;

/**
 * @author kakuta
 *
 */
public class KokyakuKanriGroupLinkRowDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8937142087907081710L;
	
	/**
	 * 行のリスト 
	 */
	public List<KokyakuKanriGroupLinkDto> kokyakuKanriGroupLinkColItems;

	/**
	 * @return kokyakuKanriGroupLinkColItems
	 */
	public List<KokyakuKanriGroupLinkDto> getKokyakuKanriGroupLinkColItems() {
		return kokyakuKanriGroupLinkColItems;
	}

	/**
	 * @param kokyakuKanriGroupLinkColItems 設定する kokyakuKanriGroupLinkColItems
	 */
	public void setKokyakuKanriGroupLinkColItems(List<KokyakuKanriGroupLinkDto> kkglColItems) {
		this.kokyakuKanriGroupLinkColItems = kkglColItems;
	}	
}
