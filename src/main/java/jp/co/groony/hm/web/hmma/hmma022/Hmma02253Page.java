/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 来店動機別反響分析
 * @author hyamada
 *
 */
public class Hmma02253Page extends Hmma022Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02253Logic hmma02253Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02253";

	/**
	 * 税抜表示判定
	 */
	@SubapplicationScope
	public boolean dispZeinuki;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/
	/**
	 * 分析開始年月日
	 */
	@SubapplicationScope
	@Required(target="doOutput")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doOutput")
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 */
	@SubapplicationScope
	@Required(target="doOutput")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doOutput")
	public Timestamp analyzeEnd;

	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeStaPara;

	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeEndPara;

	/**
	 * 来店動機グループ
	 */
	@PageScope
	public Integer raitenDokiGroupCd;

	/**
	 * 来店動機グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> raitenDokiGroupCdItems;

/*----------------------------------------------*/
/* 分析表項目									*/
/*----------------------------------------------*/
	/**
	 * 分析表リスト
	 */
	@PageScope
	public List<RaitenDokiHankyoBunsekiDto> bunsekiItems;

	/**
	 * 分析表リストインデックス
	 */
	@PageScope
	public Integer bunsekiIndex;

	/**
	 * 来店動機グループ名
	 */
	@PageScope
	public String raitenDokiGroupName;

	/**
	 * 来店動機名
	 */
	@PageScope
	public String raitenDokiName;

	/**
	 * 反響数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long hankyoCount;

	/**
	 * 予約数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long reservationCount;

	/**
	 * 予約率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Float reservationPer;

	/**
	 * 実来店数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long raitenCount;

	/**
	 * 実来店率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Float raitenPer;

	/**
	 * 初回時総売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long firstTotalSales;

	/**
	 * 初回客単価
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long firstTotalTanka;

	/**
	 * 初回契約総売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long firstKeiyakuTotalSales;

	/**
	 * 契約数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long keiyakuCount;

	/**
	 * 契約単価
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long keiyakuTanka;

	/**
	 * 契約率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Float keiyakuPer;

//	/**
//	 * CSV tempフォルダ(エクスポート)
//	 */
//	@PageScope
//	public String tmpFolder = "";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<Hmma02253Page> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		this.checkAuthority();

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// 店舗グループセット
		this.initTenpoGroup(true);

		// 表を表示
		this.doCreate(false);

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<Hmma02253Page> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 店舗グループ名セット
		//this.setTenpoGroupName();

		// 分析期間を保持変数に格納する
		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		//　来店動機グループを取得する
		this.raitenDokiGroupCdItems = hmma02253Logic.selectRaitenDokiGroup(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 画面権限チェック
	 */
	private void checkAuthority() throws Exception {

		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue( "E0000002" ) );
		}
	}

/*----------------------------------------------*/
/* 画面操作イベントメソッド						*/
/*----------------------------------------------*/
	/**
	 * 表の作成メソッド
	 * @return
	 */
	public Class<Hmma02253Page> doCreate(final boolean initPageFlg) {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		// リストを取得する
		this.bunsekiItems = this.hmma02253Logic.selectList(this);

		return null;

	}

	/**
	 * 店舗選択時の表の作成メソッド
	 * @return
	 * @throws ParseException
	 */
	public Class<Hmma02253Page> doSelectTenpoGroup() throws Exception {

		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		// 店舗グループ名セット
		this.setTenpoGroupName();

		this.doCreate(true);

		return null;
	}

	/**
	 * クーポン分析への遷移
	 * @return
	 */
	@Override
	public Class<Hmma02212Page> doHmma02212() {

		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02212Page.class;
	}

	/**
	 * 税込表示
	 * @return
	 */
	public Class<?> doDispInTax() {
		this.dispZeinuki = false;
//		this.dispZeinukiChanged = true;
		return null;
	}

	/**
	 * 税抜表示
	 * @return
	 */
	public Class<?> doDispExTax() {
		this.dispZeinuki = true;
//		this.dispZeinukiChanged = true;
		return null;
	}

	/**
	 * 出力
	 * @return
	 */
	public Class<?> doOutput() {

		// 分析期間を保持変数に格納する
		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		// 表を表示
		this.doCreate(false);

		return null;
	}

	/**
	 * CSVエクスポート
	 * @return
	 */
	public Class<?> doExport() throws IOException {
		exportCSV(this.tmpFolder);
		return null;
	}

	/**
	 * CSVエクスポート
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @return
	 * @throws IOException
	 */
	private void exportCSV(String tmpFolder) throws IOException {


		if (this.bunsekiItems == null || this.bunsekiItems.size() <= 0) {
			return;
		}

		this.createExportFile(tmpFolder);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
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
	 * エクスポートするデータのCSVファイルを作成
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @throws IOException
	 */
	private void createExportFile(String tmpFolder) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		boolean isExistTikect = isExistTicket();

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////
		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("来店動機グループ");
		ttmpLine.add("来店動機");
		ttmpLine.add("反響数");
		ttmpLine.add("予約数");
		ttmpLine.add("予約率");
		ttmpLine.add("実来店数");
		ttmpLine.add("実来店率");
		ttmpLine.add("初回時総売上");
		ttmpLine.add("初回客単価");
		if(isExistTikect) {
			ttmpLine.add("初回契約総売上");
			ttmpLine.add("契約数");
			ttmpLine.add("契約単価");
			ttmpLine.add("契約率");
		}

		// CSV出力
		csvWriter.writeNext( ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( RaitenDokiHankyoBunsekiDto dto : this.bunsekiItems ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			// 来店動機グループ
			tmpLine.add(dto.getRaitenDokiGroupName());
			// 来店動機
			tmpLine.add(dto.getRaitenDokiName());
			// 反響数
			tmpLine.add(String.valueOf(dto.getHankyoCount()));
			// 予約数
			tmpLine.add(String.valueOf(dto.getReservationCount()));
			// 予約率
			tmpLine.add(String.valueOf(dto.getReservationPer()));
			// 実来店数
			tmpLine.add(String.valueOf(dto.getRaitenCount()));
			// 実来店率
			tmpLine.add(String.valueOf(dto.getRaitenPer()));
			// 初回時総売上
			tmpLine.add(String.valueOf(dto.getFirstTotalSales()));
			// 初回客単価
			tmpLine.add(String.valueOf(dto.getFirstTotalTanka()));
			if(isExistTikect) {
				// 初回契約総売上
				tmpLine.add(String.valueOf(dto.getFirstKeiyakuTotalSales()));
				// 契約数
				tmpLine.add(String.valueOf(dto.getKeiyakuCount()));
				// 契約単価
				tmpLine.add(String.valueOf(dto.getKeiyakuTanka()));
				// 契約率
				tmpLine.add(String.valueOf(dto.getKeiyakuPer()));
			}

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getbunsekiRowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.bunsekiIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;

	}
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * チケットの登録チェック
	 * @return
	 */
	public boolean isExistTicket() {
		return this.hmma02253Logic.isTicket(this.getHansokuUserDto().getCompanyCd());
	}

}
