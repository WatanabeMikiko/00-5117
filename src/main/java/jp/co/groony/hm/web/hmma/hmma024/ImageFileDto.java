/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.Serializable;


/**
 * 画像ファイル
 * @author ikemoto
 *
 */
public class ImageFileDto  implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -6352652646729439885L;

	private String imageId;
	private String imageIda;

	private String imageUrl;

	/**
	 * @return imageId
	 */
	public String getImageId() {
		return imageId;
	}

	/**
	 * @param imageId セットする imageId
	 */
	public void setImageId(String imageId) {
		this.imageId = imageId;
	}

	/**
	 * @return imageUrl
	 */
	public String getImageUrl() {
		return imageUrl;
	}

	/**
	 * @param imageUrl セットする imageUrl
	 */
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	/**
	 * @return imageIda
	 */
	public String getImageIda() {
		return imageIda;
	}

	/**
	 * @param imageIda セットする imageIda
	 */
	public void setImageIda(String imageIda) {
		this.imageIda = imageIda;
	}

}
