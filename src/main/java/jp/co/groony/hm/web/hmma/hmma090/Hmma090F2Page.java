package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 電子カルテダウンロード
 */
public class Hmma090F2Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* ページ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090F2Logic hmma090F2Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090F2";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * チャートtempフォルダー
	 */
	@PageScope
	public String tmpFolder = "";

	@SubapplicationScope
	public String apkDownload;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//チャートtempフォルダの作成
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
			GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
			this.getHansokuUserDto().getCompanyCd() + "_" +
			this.getHansokuUserDto().getHaUserId() + "_" +
			GrStr.getRandomStr();
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws IOException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		// APKの置き場
		StringBuilder src = new StringBuilder(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
		src.append(File.separator);
		src.append(HmConst.SQLITE_DIRECTORY);
		src.append(File.separator);
		src.append(HmConst.SQLITE_SUB_DIRECTORY);
		src.append(File.separator);
		src.append(HmConst.TABLET_APK_FILE);

		// APKのコピー先
		StringBuilder builder = new StringBuilder(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
		builder.append(File.separator);
		builder.append(HmConst.PUT_TABLET_DIRECTORY);
		builder.append(File.separator);
		builder.append(this.tmpFolder);

		String apk = builder.toString() + File.separator + "pk_tablet.apk";

		// ファイルを複写
		jp.co.groony.hm.util.FileUtil.copyFile(src.toString(), apk, true);

		// APKのコピー先
		StringBuilder url = new StringBuilder(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
		url.append(HmConst.PUT_TABLET_DIRECTORY);
		url.append(File.separator);
		url.append(this.tmpFolder);
		url.append(File.separator);
		url.append("pk_tablet.apk");

		this.apkDownload = url.toString();

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/

	/**
	 * URL
	 * @return
	 */
	public String getApkDownloadHref() {

		return this.apkDownload;
	}

}
