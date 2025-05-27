/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;


import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.context.FacesContext;

import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.helper.DownloadHelper;
import jp.co.groony.hm.logic.CompanyLogic;
import jp.co.groony.util.GrStr;


/**
 * 顧客データエクスポートページ
 * @author matuda
 *
 */
public class Hmma01763Page extends Hmma017Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01763";

	private FacesContext facesContext;

	private DownloadHelper downloadHelper;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
		/**
		 * 出力項目
		 */
		@PageScope
		public int[] exColumn;

		/**
		 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
		 */
		@PageScope
		public boolean OffsetTop = false;


//出力項目
		/**
		 * 個人
		 */
		@SubapplicationScope
		public boolean kojinFlg;
		/**
		 * 企業
		 */
		@SubapplicationScope
		public boolean kigyouFlg;
		/**
		 * 表示型
		 */
		@PageScope
		public boolean dispFlg;
		/**
		 * コード型
		 */
		@PageScope
		public boolean codeFlg;
		/**
		 * 結合型
		 */
		@PageScope
		public boolean ketugouFlg;
		/**
		 * 分割型
		 */
		@PageScope
		public boolean bunkatuFlg;
		/**
		 * 姓・名
		 */
		@PageScope
		public boolean seimeiFlg;
		/**
		 * 敬称
		 */
		@PageScope
		public boolean keisyouFlg;
		/**
		 * ホームページ
		 */
		@PageScope
		public boolean hpFlg;
		/**
		 * メール
		 */
		@PageScope
		public boolean mailFlg;
		/**
		 * 電話番号フラグ
		 */
		@PageScope
		public boolean telFlg;
		/**
		 * 携帯番号フラグ
		 */
		@PageScope
		public boolean mTelFlg;
		/**
		 * FAXフラグ
		 */
		@PageScope
		public boolean faxFlg;
		/**
		 * カルテ
		 */
		@PageScope
		public boolean karteFlg;
		/**
		 * 最新来店日
		 */
		@PageScope
		public boolean lastPurchaseDateFlg;
		/**
		 * 会員番号
		 */
		@PageScope
		public boolean KaiinNoFlg;
		/**
		 * 個人詳細
		 */
		@PageScope
		public boolean kojinSyousaiFlg;
		/**
		 * 勤務先名フラグ
		 */
		@PageScope
		public boolean kinmuSakiMeiFlg;
		/**
		 * 勤務先基本フラグ
		 */
		@PageScope
		public boolean kinmuSakiKihonFlg;
		/**
		 * 勤務先詳細フラグ
		 */
		@PageScope
		public boolean kinmuSakiSyousaiFlg;
		/**
		 * 連名フラグ
		 */
		@PageScope
		public boolean renmeiFlg;
		/**
		 * 企業詳細エクスポートフラグ
		 */
		@PageScope
		public boolean kigyouSyousaiFlg;
		/**
		 * 担当者・決裁者・代表者氏名
		 */
		@PageScope
		public boolean tanNameFlg;
		/**
		 * 担当者・決裁者・代表者連絡先
		 */
		@PageScope
		public boolean tanRenrakuFlg;
		/**
		 * 担当者・決裁者・代表者詳細
		 */
		@PageScope
		public boolean tanSyousaiFlg;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
		/**
		 * 処理状況
		 */
		@PageScope
		public String syori;
		/**
		 * エクスポート日時
		 */
		@PageScope
		@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
		public Timestamp exportDatetime;
		/**
		 * 出力項目リスト
		 */
		@PageScope
		public List<FormListDto> exColumnItems;
		/**
		 * プログレスパーセント
		 */
		@PageScope
		public String percent;
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
//		/**
//		 * エクスポートファイル名表示フラグ
//		 */
//		@PageScope
//		public boolean fileNameDspFlg;
//		/**
//		 * エクスポート結果表示フラグ
//		 */
//		@PageScope
//		public boolean resultDspFlg;
//		/**
//		 * エクスポートステータス
//		 */
//		@PageScope
//		public String exportStatus;
//		/**
//		 * エクスポート結果表示フラグ
//		 */
//		@PageScope
//		public boolean progressDspFlg;
//		/**
//		 * エクスポートボタンフラグ
//		 */
//		@PageScope
//		public boolean exButFlg;

		/**
		 * POSを使用しているかどうかフラグ
		 */
		@PageScope
		public boolean doPosUseFlg;

		/**
		 * 他社レセコン連携の有無
		 */
		@PageScope
		public boolean outsideRezeptLinkFlg;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
		/**
		 * 画面ロジック
		 */
		public transient Hmma01763Logic hmma01763Logic;
		/**
		 * アプリ利用会社共通ロジック
		 */
		public transient CompanyLogic companyLogic;

		/**
		 * プログレスバー表示フラグ
		 */
		@PageScope
		public boolean expProgressDspFlg;
		/**
		 * 最終エクスポートファイル名
		 */
		public String exportFileName;
		/**
		 * 処理ステータス名称
		 */
		@PageScope
		public String exportStatusName;
		/**
		 * エクスポート処理結果
		 */
		@PageScope
		public String exportResult;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


		/**
		 * @return
		 */
		public Class<?> initialize()throws Exception {

			//たまに取れないときがあるのでセッションオブジェクトの再設定
			this.setSessionObjects();


			//画面権限のチェック
			if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
				throw new Exception(this.labelHelper.getLabelValue("E0000002"));
			}

			// POSを契約しているかどうか
			this.doPosUseFlg = this.hmma01763Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

			this.exColumnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYKU_EXPORT_COLUMN);

			this.exColumn = this.hmma01763Logic.getAllItemCd(HmConst.HCD_KOKYKU_EXPORT_COLUMN);

			// エクスポートボタン押下時のスクロール先フラグOFF
			this.OffsetTop = false;

			//エクスポート表示項目フラグ全てチェック
			this.allCheck();

			// メールの閲覧権限がない場合はOFF
			if (!this.doHmma017MailRefAuthFlg) {
				this.mailFlg = false;
			}

			//他社レセコン連携の有無
			if (!GrStr.isBlank(this.getOutsideRezeptCd())) {
				this.outsideRezeptLinkFlg = true;
			}

			return null;
		}

		/**
		 * @return
		 */
		public Class<?> prerender() throws IOException {

			//たまに取れないときがあるのでセッションオブジェクトの再設定
			this.setSessionObjects();

			//レイアウト情報設定
			this.setInfoForLayout();

			//会社情報取得
			CompanyDto coDto = this.hmKokyakuDataIOLogic.selectKokyakuDataTransition(this.hansokuUserDto.getCompanyCd());

			// 画面表示項目を設定
			this.exportStatusName = coDto.getKokyakuExportStatusName();
			this.exportDatetime = coDto.getExportDatetime();
			this.exportResult = coDto.getKokyakuExportResult();

			// プログレスバー表示フラグ設定
			this.expProgressDspFlg = false;
			if( null != coDto
					&& ( HmConst.EXPORT_STATUS_EXPECTED.equals( coDto.getExportStatus() )
							|| HmConst.EXPORT_STATUS_IN.equals( coDto.getExportStatus() ) ) ) {
				// ステータスが「処理中」または「処理指示」の場合に表示する。
				this.expProgressDspFlg = true;
			}

			// 過去にCSV出力を行ったかどうか(出力されたCSVファイルが存在するかどうか)
			boolean exsistsCsvFile =
				this.hmKokyakuDataIOLogic.isExistKokyakuExportFile( this.getHansokuUserDto().getCompanyCd() );
			if( true == exsistsCsvFile ) {
				this.exportFileName = "expdata.csv";
			}

			return null;
		}

//		/**
//		 * エクスポート結果のダイナミックプロパティ
//		 * @return
//		 * @throws IOException
//		 */
//		public String getResultSrc() throws IOException {
//
//			String ret = null;
//			ret = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
//					HmConst.COMPANY_FOLDER_NAME + "/" +
//					this.hansokuUserDto.getCompanyCd() + "/" +
//					HmConst.KKANRI_FOLDER_NAME + "/" +
//					HmConst.EXPORT_DATA_FOLDER_NAME + "/" +
//					HmConst.RESULT_TXT_PATH;
//
//			return ret;
//		}

		/**
		 * チェックボックス全てチェック
		 */
		private void allCheck(){

			this.kojinFlg = true;
			this.kigyouFlg = true;
			this.dispFlg = true;
			this.codeFlg = true;
			this.ketugouFlg = true;
			this.bunkatuFlg = true;
//			this.seimeiFlg = true;
//			this.keisyouFlg = true;
//			this.hpFlg = true;
			this.mailFlg = true;
//			this.telFlg = true;
//			this.mTelFlg = true;
//			this.faxFlg = true;
//			this.karteFlg = true;
//			this.lastPurchaseDateFlg = true;
//			this.KaiinNoFlg = true;
//			this.kojinSyousaiFlg = true;
//			this.kinmuSakiMeiFlg = true;
//			this.kinmuSakiKihonFlg = true;
//			this.kinmuSakiSyousaiFlg = true;
//			this.renmeiFlg = true;
//			this.kigyouSyousaiFlg = true;
//			this.tanNameFlg = true;
//			this.tanRenrakuFlg = true;
//			this.tanSyousaiFlg = true;
		}

		/**
		 * 一覧画面遷移
		 * @return
		 */
		@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
		public Class<?> doHmma01700() {

			//一覧画面に遷移
			return Hmma01700Page.class;
		}
		/**
		 * エクスポートボタン
		 * @return
		 */
		public Class<?> doExport()throws IOException {

			//vacuum実行中チェック
			this.hmma01763Logic.checkVacuum();

			//項目チェック
			this.hmma01763Logic.validateData(this);
			this.hmma01763Logic.getExColumnStr(this);
			this.hmma01763Logic.export(this);
//			//scriptで使用
//			this.exButFlg = true;
			// エクスポートボタン押下時のスクロール先フラグON
			this.OffsetTop = true;

			return null;
			//自画面表示
			//return Hmma01763Page.class;
		}

		/**
		 * csvファイルダウンロード
		 * @throws IOException
		 */
		public void doDownload() throws IOException {

			String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator  +
			HmConst.COMPANY_FOLDER_NAME + File.separator  +
			this.hansokuUserDto.getCompanyCd() + File.separator  +
			HmConst.KKANRI_FOLDER_NAME + File.separator  +
			HmConst.EXPORT_DATA_FOLDER_NAME + File.separator  +
			HmConst.EXPDATA_CSV_PATH;

			// エクスポートボタン押下時のスクロール先フラグOFF
			this.OffsetTop = false;

//			String name = filename;
//			if (!filename.endsWith(".csv")) {
//				name = filename + ".csv";
//			}
//			final File file = downloadHelper.getFile(name);
			final File file = new File(filename);
			// 09/12/01 ootsubo
			// "application/octet-stream"だとsafariはファイルの種類を判断できず、勝手に拡張子を付けてしまう。
//			this.response.setContentType( "application/octet-stream" );
			this.response.setContentType( "binary/octet-stream" );

			String disHeader = "Attachment;Filename=\"" + file.getName();
			String ret = this.getEncodedStringByBrowser( file.getName() );
			if( false == GrStr.isBlank( ret ) ) {
				disHeader = "Attachment;Filename=\"" + ret + "\"";
			}
			this.response.setHeader( "Content-Disposition", disHeader );
			OutputStream os = null;
			try {
				os = response.getOutputStream();
				os.write(FileUtil.getBytes(file));
			} catch (IOException e) {
				Throwable cause = e.getCause();
				if (!CancelUtil.isCancelled(cause)) {
					throw new AppFacesException("E0000002");
				} else {
//					System.out.println("user cancelled....");
				}
			} finally {
				try {
					os.close();
				} catch (final IOException e) {
				}
			}
			this.facesContext.responseComplete();
		}

		/**
		 * HMMA用のレイアウトHTML指定
		 * @return
		 */
		public String getLayout(){

			return HmConst.HMMA_LAYOUT_HTML;
		}

//		/**
//		 * エクスポートボタンのダイナミックプロパティ
//		 * @return
//		 */
//		public boolean getDoHmma01790Disabled(){
//			if( HmConst.EXPORT_STATUS_IN.equals(this.exportStatus)){
//				return true;
//			}else{
//				return false;
//			}
//		}



		/**
		 * ダウンロードボタンのダイナミックプロパティ
		 * @return
		 */
		public boolean getDoDownloadDisabled() throws IOException {

			if( this.hmKokyakuDataIOLogic.isExistKokyakuExportFile( this.getHansokuUserDto().getCompanyCd() ) ) {
				// エクスポートファイルが存在する場合に有効。
				return false;
			} else {
				return true;
			}
		}

		/**
		 * ダウンロードリンクボタンのダイナミックプロパティ
		 * @return
		 */
		public boolean getDoDownloadLinkDisabled() throws IOException {

			if( this.hmKokyakuDataIOLogic.isExistKokyakuExportFile( this.getHansokuUserDto().getCompanyCd() ) ) {
				// エクスポートファイルが存在する場合に有効。
				return false;
			} else {
				return true;
			}
		}

		/**
		 * メールチェックボックスのdisabledダイナミックプロパティ
		 * @return
		 * @throws IOException
		 */
		public boolean getMailFlgDisabled() throws IOException {
			return !this.doHmma017MailRefAuthFlg;
		}


		public DownloadHelper getDownloadHelper() {
			return downloadHelper;
		}

		public FacesContext getFacesContext() {
			return facesContext;
		}

		public void setDownloadHelper(DownloadHelper downloadHelper) {
			this.downloadHelper = downloadHelper;
		}

		public void setFacesContext(FacesContext facesContext) {
			this.facesContext = facesContext;
		}

		/**
		 * Ajaxエクスポートステータス取得
		 * @return exportStatus
		 */
		public String ajaxStatus(){

			//存在チェック
			String ret = this.companyLogic.getCompanyById(this.hansokuUserDto.getCompanyCd()).getExportStatus();
			return ret;
		}

//		/**
//		 * Ajaxエクスポート日付
//		 * @return
//		 */
//		public String ajaxExDate(){
//
//			CompanyDto coDto = this.companyLogic.getCompanyById(this.hansokuUserDto.getCompanyCd());
//
//			String dateStr = GrDate.timestampToStr(coDto.getExportDatetime(), "yyyy年MM月dd日 HH時mm分ss秒");
//
//			return dateStr;
//		}


}

