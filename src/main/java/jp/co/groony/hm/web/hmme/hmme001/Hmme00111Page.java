package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import jp.co.groony.util.GrStr;


/**
 * ECサイト － 検索画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00111Page extends Hmme00101Page {

	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		super.prerender();

		//商品グループでの検索
		if (!GrStr.isBlank(selGoodsGroup)) {
        	//タイトル
        	titleValue = selGoodsGroupName + "│" + hmme00101Logic.getOfficeName(eOfficeCd);
		} else if (!GrStr.isBlank(searchKeyWord)) {

        	//タイトル
        	titleValue = searchKeyWord + "│" + hmme00101Logic.getOfficeName(eOfficeCd);
		} else {

        	//タイトル
        	titleValue = "全商品を見る│" + hmme00101Logic.getOfficeName(eOfficeCd);
		}

		return null;

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmme00111Page.class;
	}

}

