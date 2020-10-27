/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;

import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 売上メモダイアログ（iframeで各画面を呼ぶだけ）
 * @author yamada
 *
 */
public class Hmma017A3Page extends Hmma017Page{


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
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 端末ID
	 */
	@SubapplicationScope
	public String termId;

	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * レシート番号
	 */
	@SubapplicationScope
	public Integer salesNo;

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
	public String gethmma017A3frameSrc() {

		if (GrStr.isBlank(pageId)) {
			return null;
		}

		StringBuffer sb = new StringBuffer();
		sb.append(pageId);
		sb.append(".html?companyCd=");
		sb.append(companyCd);
		sb.append("&officeCd=");
		sb.append(officeCd);
		sb.append("&termId=");
		sb.append(termId);
		sb.append("&salesNo=");
		sb.append(salesNo);
		sb.append("&kokyakuCd=");
		sb.append(kokyakuCd);

		return sb.toString();

	}

}

