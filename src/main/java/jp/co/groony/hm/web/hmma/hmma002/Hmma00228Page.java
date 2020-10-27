/**
 * @author shimajiri;2011/02/07
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 店舗編集登録 ECサイトcssファイルのダウンロード
 */
public class Hmma00228Page extends Hmma002Page{


	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * レイアウト番号
	 */
	@PageScope
	public Integer layoutNo;

	/**
	 * 店舗がアップロードしたcssファイル
	 */
	@PageScope
	public String layoutCssFileTenpo;

	/**
	 * レイアウトcssファイル
	 */
	@PageScope
	public String layoutCssFileOrg;

	/**
	 * テンポラリにアップロードしたファイル
	 */
	@PageScope
	public String tmpCssFile;

	/**
	 * テンポラリフォルダ
	 */
	@PageScope
	public String tempFolder;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public Class initialize() throws IOException {

		String fileName = "";
		String attachFilePath = "";

		//テンポラリにアップロードしたファイルが有る
		if (!GrStr.isBlank(this.tmpCssFile)) {

			fileName = tmpCssFile;
			attachFilePath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.EC_SITE_DIR + File.separator +
				"temp" + File.separator + tempFolder + File.separator +
				"ec_site_layout" + File.separator + this.layoutNo;

		} else {

    		//店舗からのアップロードファイル有り
    		if (!GrStr.isBlank(this.layoutCssFileTenpo)) {

    			fileName = this.layoutCssFileTenpo;
    			attachFilePath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    				"company" + File.separator +
    				this.hansokuUserDto.getCompanyCd() + File.separator +
    				"ec_site" + File.separator + this.officeCd + File.separator +
    				"ec_site_layout" + File.separator + this.layoutNo;

    		} else {

    			fileName = this.layoutCssFileOrg;
    			attachFilePath = this.hmProp.rPropStr("fonts.path");
    			//サーバ
    			if (attachFilePath.indexOf("hm-hmma") > -1) {

    				attachFilePath = attachFilePath.substring(0, attachFilePath.indexOf("WEB-INF"));
    				attachFilePath += "css" + File.separator + "hmme" + File.separator + "ec_site_layout" + File.separator + this.layoutNo;

    			//ローカル
    			} else {

    				attachFilePath = attachFilePath.substring(0, attachFilePath.indexOf("resources"));
    				attachFilePath += "webapp" + File.separator + "css" + File.separator + "hmme" + File.separator + "ec_site_layout" + File.separator + this.layoutNo;
    			}
    		}
		}

		this.dlFile( fileName, attachFilePath );

		return null;
	}


}
