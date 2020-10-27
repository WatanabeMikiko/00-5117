/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * カルテ画像ダイアログ
 * @author yamada
 */
public class Hmma017A7Page extends HmmaPage {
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

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ダイアログウィンドウ閉じるフラグ
	 */
	@PageScope
	public boolean windowCloseFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma017A7Logic hmma017A7Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.windowCloseFlg = false;

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * カルテ画像の存在チェック
	 * @param filename
	 * @return
	 */
	private Boolean isExistKarteImage(String filename, boolean uploadImgFlg) {

		StringBuffer sbFullPath = new StringBuffer();
		if(null == filename) return false;

		String folderPath = getKarteImageFolderPath(uploadImgFlg, true);
		if(null == folderPath) return false;
		sbFullPath.append(folderPath);
		sbFullPath.append(filename);

		return GrFile.isExistFile(sbFullPath.toString());
	}

	/**
	 * カルテ画像フォルダのパスを取得する
	 * @return
	 */
	private String getKarteImageFolderPath(boolean uploadImgFlg, boolean isFull) {
		try {
			StringBuffer sbFullPath = new StringBuffer();
			if(isFull) {
				sbFullPath.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
				sbFullPath.append(File.separator);
			}
			sbFullPath.append(HmConst.COMPANY_FOLDER_NAME);
			sbFullPath.append(File.separator);
			sbFullPath.append(this.getHansokuUserDto().getCompanyCd());
			sbFullPath.append(File.separator);
			sbFullPath.append(HmConst.KKANRI_FOLDER_NAME);
			sbFullPath.append(File.separator);
			sbFullPath.append(HmConst.KOKYAKU_KARTE_FOLDER_NAME);
			sbFullPath.append(File.separator);
			String kokyakuFolder = String.format("%06d", this.kokyakuCd / HmConst.KOKYAKU_KARTE_SEPARATE_SIZE);
			sbFullPath.append(kokyakuFolder);
			sbFullPath.append(File.separator);
			sbFullPath.append(this.kokyakuCd);
			sbFullPath.append(File.separator);
			if(uploadImgFlg) {
				sbFullPath.append(HmConst.TEMP_FOLDER_NAME);
				sbFullPath.append(File.separator);
			}
			return sbFullPath.toString();
		} catch (IOException e) {
			return null;
		}
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 画像のソース
	 */
	public String getkarteImageSrc() throws IOException {
		String src = null;
		boolean flag = false;
		if(this.upl == 1) {
			flag = true;
		}
		if(isExistKarteImage(this.filename, flag)) {
			String folderPath = getKarteImageFolderPath(flag, false);
			folderPath = folderPath.replace(File.separator, "/");
			StringBuffer sbSrc = new StringBuffer();
			sbSrc.append("hmma017A5.html?printType=");
			sbSrc.append(HmConst.PRINT_TYPE_BINARY );
			sbSrc.append("&dataPath=");
			sbSrc.append(folderPath);
			sbSrc.append(this.filename);
			sbSrc.append("&newwindow=true");
			src = sbSrc.toString();
		}
		return src;
	}

}
