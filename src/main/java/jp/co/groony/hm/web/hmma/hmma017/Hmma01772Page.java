/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RezeptImportKokyakuCsvDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 他社レセコン
 * 未連携顧客をレセコンから取込 詳細
 *
 * @author ikemoto
 *
 */
public class Hmma01772Page extends Hmma017Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * CSVファイル取り込みリスト
	 */
	@PageScope
	public List<RezeptImportKokyakuCsvDto> rezeptImportKokyakuCsvDtoItems;
	@PageScope
	public int rezeptImportKokyakuCsvDtoIndex;

	/**
	 * CSVファイル名
	 */
	@PageScope
	public String fileName;

	/**
	 * データ処理済み件数
	 */
	@PageScope
	public Integer finishedCount;

	/**
	 * データ件数
	 */
	@PageScope
	public Integer recordCount;

	/**
	 * エラー件数
	 */
	@PageScope
	public Integer errorCount;

	/**
	 * 処理開始日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp startTimestamp;

	/**
	 * 処理終了日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp endTimestamp;

	/**
	 * エラーファイル名
	 */
	@PageScope
	public String errorFileName;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 会社コード（詳細画面への引数）
	 */
	@SubapplicationScope
	public Integer param_companyCd;
	/**
	 * 会社名（詳細画面への引数）
	 */
	@SubapplicationScope
	public String param_companyName;

	/**
	 * 店舗コード（詳細画面への引数）
	 */
	@SubapplicationScope
	public Integer param_officeCd;
	/**
	 * 店舗名（詳細画面への引数）
	 */
	@SubapplicationScope
	public String param_officeName;

	/**
	 * ダイナミックタスクのID（詳細画面への引数）
	 */
	@SubapplicationScope
	public Integer param_dtaskId;

	/**
	 * エラーファイル名（詳細画面への引数）
	 */
	@SubapplicationScope
	public String param_errorFileName;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 前回タスクの詳細
	 */
	@SubapplicationScope
	public boolean preFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01772Logic hmma01772Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> initialize() throws IOException {

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		//店舗の取得
		return doReview();
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 再描画
	 * @return
	 * @throws IOException
	 */
	public Class<?> doReview() throws IOException {

		//CSV処理状況の取得
		this.rezeptImportKokyakuCsvDtoItems = this.hmma01772Logic.getRezeptImportKokyakuCsvDtoList(this.param_companyCd, this.param_officeCd, this.param_dtaskId);

		return null;
	}

	/**
	 * エラー有無
	 *
	 * @return
	 */
	public boolean isExistsError() {

		RezeptImportKokyakuCsvDto rezeptImportKokyakuCsvDto = this.rezeptImportKokyakuCsvDtoItems.get(this.rezeptImportKokyakuCsvDtoIndex);
		if (rezeptImportKokyakuCsvDto.getErrorCount() != null && rezeptImportKokyakuCsvDto.getErrorCount() > 0 &&
				!GrStr.isBlank(rezeptImportKokyakuCsvDto.getErrorFileName())) {
			return true;
		} else {
			return false;
		}

	}
	/**
	 * エラー表示
	 *
	 * @return
	 */
	public Class<?> doHmma01773() {

		RezeptImportKokyakuCsvDto rezeptImportKokyakuCsvDto = this.rezeptImportKokyakuCsvDtoItems.get(this.rezeptImportKokyakuCsvDtoIndex);

		//エラーファイル名（詳細画面への引数）
		this.param_errorFileName = rezeptImportKokyakuCsvDto.getErrorFileName();

		return Hmma01773Page.class;
	}

	/**
	 * 0：処理待ち、1：処理中、2:処理済み（データエラー有も含む）、3:ファイルオープンエラー終了
	 * @return
	 */
	public String getDspStatus() {

		RezeptImportKokyakuCsvDto rezeptImportKokyakuCsvDto = this.rezeptImportKokyakuCsvDtoItems.get(this.rezeptImportKokyakuCsvDtoIndex);
		if (0 == rezeptImportKokyakuCsvDto.getStatus()) {
			return "取込準備中";

		} else if (1 == rezeptImportKokyakuCsvDto.getStatus()) {
			return "処理中";

		} else if (2 == rezeptImportKokyakuCsvDto.getStatus()) {
			return "終了";

		} else if (3 == rezeptImportKokyakuCsvDto.getStatus()) {
			return "ファイルオープンエラー終了";

		} else {
			return "";
		}
	}

    /**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getOfficeExpRowStyleClass() {
		return (this.rezeptImportKokyakuCsvDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 準備中
	 *
	 * @return
	 */
	public boolean isPreparation() {
		if (this.rezeptImportKokyakuCsvDtoItems == null || this.rezeptImportKokyakuCsvDtoItems.size() == 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * エラー内容
	 *
	 * @return
	 */
	public String getdoHmma01773LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma01772Form:rezeptImportKokyakuCsvDtoItems:" + this.rezeptImportKokyakuCsvDtoIndex + ":doHmma01773');";
	}

	public int getItemsNo() {
		return this.rezeptImportKokyakuCsvDtoIndex+1;
	}
}
