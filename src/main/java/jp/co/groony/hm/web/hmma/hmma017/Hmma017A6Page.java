/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;

import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * カルテ画像ダイアログ（iframeで各画面を呼ぶだけ）
 * @author yamada
 *
 */
public class Hmma017A6Page extends Hmma017Page{


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * ファイル名
	 */
	@SubapplicationScope
	public String filename;

	/**
	 * アップロード
	 */
	@SubapplicationScope
	public Integer upl;

	/**
	 * ページ番号
	 */
	@PageScope
	public String pageId;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws IOException,Exception{

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		return null;
	}


	/**
	 * 表示画面
	 * @return
	 */
	public String gethmma017A6frameSrc() {

		if (GrStr.isBlank(pageId)) {
			return null;
		}

		return pageId + ".html?kokyakuCd=" + kokyakuCd + "&filename=" + filename + "&upl=" + upl;

	}

}

