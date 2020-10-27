/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ECサイト商品説明文のiframe
 * @author ikemoto
 *
 */
public class Hmma02402IfPage extends Hmma024Page {


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 商品説明
	 */
	@SubapplicationScope
	public String goodsText;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		return null;
	}

}
