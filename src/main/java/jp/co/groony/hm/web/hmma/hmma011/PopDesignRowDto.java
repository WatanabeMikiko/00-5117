/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.PopDesignDto;

/**
 * @author h.ikemoto
 *
 */
public class PopDesignRowDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7701111301329374887L;
	
	/**
	 * 行のリスト 
	 */
	public List<PopDesignDto> popDesignColItems;

	/**
	 * @return popDesignColItems
	 */
	public List<PopDesignDto> getPopDesignColItems() {
		return popDesignColItems;
	}

	/**
	 * @param popDesignColItems 設定する popDesignColItems
	 */
	public void setPopDesignColItems(List<PopDesignDto> popDesignColItems) {
		this.popDesignColItems = popDesignColItems;
	}


}
