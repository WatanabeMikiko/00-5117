/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;



import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.logic.EnqueteLogic;
import jp.co.groony.hm.logic.HmKokyakuDataIOLogic;
import jp.co.groony.hm.logic.HmKokyakuKanriGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アンケート機能　スーパークラス
 * @author T.Anzawa
 *
 */
public abstract class Hmma013Page extends HmmaPage{

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 通知メール配信（編集）画面ID
	 */
	protected static final String HMMA01313_VIEWID = "hmma01313.html";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 存在チェック用のアンケート名（ajaxパラメータ）
	 */
	@PageScope
	public String chkEnqName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート一覧画面のアンケート名【検索キー】
	 */
	@SubapplicationScope
	public String schEnqName;
	/**
	 * アンケート一覧画面の公開開始日FROM【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSerch,doEnqOpenDtSortAsc,doEnqOpenDtSortDesc,doEnqCloseDtSortAsc,doEnqCloseDtSortDesc")
	public Timestamp schEnqOpenDtFrom;
	/**
	 * アンケート一覧画面の公開開始日TO【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSerch,doEnqOpenDtSortAsc,doEnqOpenDtSortDesc,doEnqCloseDtSortAsc,doEnqCloseDtSortDesc")
	public Timestamp schEnqOpenDtTo;
	/**
	 * アンケート一覧画面の公開終了日FROM【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSerch,doEnqOpenDtSortAsc,doEnqOpenDtSortDesc,doEnqCloseDtSortAsc,doEnqCloseDtSortDesc")
	public Timestamp schEnqCloseDtFrom;
	/**
	 * アンケート一覧画面の公開終了日TO【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSerch,doEnqOpenDtSortAsc,doEnqOpenDtSortDesc,doEnqCloseDtSortAsc,doEnqCloseDtSortDesc")
	public Timestamp schEnqCloseDtTo;
	/**
	 * アンケート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01300;
	/**
	 * アンケート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01300;
	/**
	 * アンケート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01300;

	/**
	 * アンケート署名一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01370;
	/**
	 * アンケート署名一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01370;
	/**
	 * アンケート署名一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01370;

	/**
	 * アンケートメールテンプレート一覧画面のテンプレート名【検索キー】
	 */
	@SubapplicationScope
	public String schEnqtName;
	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01390;
	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01390;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01390;

	/**
	 * クーポンテンプレート一覧画面のテンプレート名【検索キー】
	 */
	@SubapplicationScope
	public String schCtName;
	/**
	 * クーポンテンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01382;
	/**
	 * クーポンテンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01382;
	/**
	 * クーポンテンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01382;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma013_hmma01300";

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;

	/**
	 * 顧客グループテーブル共通ロジック
	 */
	public transient HmKokyakuKanriGroupLogic hmKokyakuKanriGroupLogic;

	/**
	 * 顧客移行処理共通ロジック
	 */
	public transient HmKokyakuDataIOLogic hmKokyakuDataIOLogic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * QRコードファイルの存在チェック
	 * @param companyCd
	 * @param enqNo
	 * @return 存在すればtrue
	 * @throws IOException
	 */
	protected boolean existQrCode(Integer companyCd, Integer enqNo )throws IOException{

		String rootDir = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		String enqQrPath =rootDir + File.separator + HmConst.COMPANY_FOLDER_NAME + File.separator
				+ companyCd + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator + enqNo;


       	String moEnqQrPath = enqQrPath + File.separator + "mo_" + HmConst.ENQ_QR_FILE_NAME;
       	//フォルダ生成
       	if (GrFile.isExistFile(moEnqQrPath)) {
       		return true;
       	} else {
       		return false;
       	}

	}

	/**
	 * QRコードファイルの生成
	 * @param companyCd
	 * @param enqNo
	 * @throws IOException
	 */
	protected void createQrCode(Integer companyCd, Integer enqNo )throws IOException{

		//QRコードの作成
		String hmmaSvurl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);

    	//PCテキストリンク
       	String pcEnqUrl = hmmaSvurl + "enquete/link/?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + enqNo;

    	//モバイルテキストリンク
       	String moEnqUrl = hmmaSvurl + "enquete/mobile/?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + enqNo;

		String rootDir = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		String enqQrPath =rootDir + File.separator + HmConst.COMPANY_FOLDER_NAME + File.separator
				+ companyCd + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator + enqNo;

       	//フォルダ生成
       	if (!GrFile.isExistFile(enqQrPath)) {
       		GrFile.makeDirectory(enqQrPath);
       	}
       	//ファイルの削除
       	String pcEnqQrPath = enqQrPath + File.separator + "pc_" + HmConst.ENQ_QR_FILE_NAME;
       	if (GrFile.isExistFile(pcEnqQrPath)) {
       		GrFile.del(pcEnqQrPath);
       	}
		//GrStr.createQRCode(pcEnqUrl, pcEnqQrPath);

       	String moEnqQrPath = enqQrPath + File.separator + "mo_" + HmConst.ENQ_QR_FILE_NAME;
       	if (GrFile.isExistFile(moEnqQrPath)) {
       		GrFile.del(moEnqQrPath);
       	}
		GrStr.createQRCode(moEnqUrl, moEnqQrPath);
	}


	/**
	 * 一時添付フォルダーパス取得
	 * @param tempDir
	 * @return 一時ファイルパス
	 * @throws IOException
	 */
	protected String enqTempPath(Integer companyCd, String tempDir )throws IOException{

		String path = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.COMPANY_FOLDER_NAME + File.separator +
		companyCd + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator +
		HmConst.TEMP_FOLDER_NAME + File.separator + tempDir ;

		return path;
	}

	/**
	 * 作成ボタン 活性・不活性化
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma01301Disabled() throws IOException{

		//権限チェック（アンケート管理）
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01301")){
			return true;
		}
		return false;
	}

	/**
	 * 一意の添付ファイル名を返す
	 * ※ファイル名が重複した場合は末尾に連番を振る
	 * @param fileName
	 * @return
	 */
	protected String getAttachFileName( final String fileName, final List<String> attachFileNameList )
	throws IOException {

		String extNew = GrFile.getExtention( fileName );
		String noExtNameNew = GrFile.getNoExtencionFileName( fileName );

		Integer max = null;
		for( String oldFileName : attachFileNameList ) {

			String extOld = GrFile.getExtention( oldFileName );
			String noExtNameOld = GrFile.getNoExtencionFileName( oldFileName );

			if( -1 < noExtNameOld.indexOf( noExtNameNew )
					&& extNew.equals( extOld ) ) {

				String numStr =
					noExtNameOld.substring( noExtNameNew.length() );

				if( GrStr.isBlank( numStr ) ) {
					max = 0;
					continue;
				}

				// 末尾の文字が数値以外の場合は、無視する。
				// (マイナスや少数以下も無視)
				if( true == GrStr.isMatchRegularExpression( numStr, "^[0-9]+$" ) ) {

					if( null == max || max < Integer.valueOf( numStr ) ) {
						max = Integer.valueOf( numStr );
					}
				}
			}
		}

		if( null != max ) {
			max++;
			String retName = noExtNameNew + max.toString() + "." + extNew;
			return retName;
		} else {
			return fileName;
		}
	}

	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void dlAttachFile( final String fileName, final String attachFilePath ) throws IOException {

		this.dlFile( fileName, attachFilePath );
	}

	/**
	 * アンケート一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqtName,pageNum01390,sortType01390,pageLimit01390")
	public Class doFinishHmma01300() throws IOException {

		return Hmma01300Page.class;
	}

	/**
	 * アンケート新規作成画面遷移
	 * @return
	 */
	public Class doFinishHmma013100() {

		return Hmma013100Page.class;
	}

	/**
	 * アンケート署名一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doFinishHmma01370() {

		return Hmma01370Page.class;
	}

	/**
	 * アンケートメールテンプレート一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doFinishHmma01390() {

		return Hmma01390Page.class;
	}

	/**
	 * アンケートメールテンプレート新規登録画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01391() {

		return Hmma01391Page.class;
	}

	/**
	 * アンケートメールテンプレート登録内容確認画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01392() {

		return Hmma01392Page.class;
	}

	/**
	 * クーポンテンプレート一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doFinishHmma01382() {

		return Hmma01382Page.class;
	}

	/**
	 * クーポンテンプレート新規登録画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01383() {

		return Hmma01383Page.class;
	}
}
