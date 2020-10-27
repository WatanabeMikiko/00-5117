/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.StaffSalesListDto;
import jp.co.groony.hm.logic.HmCsvBase;
import jp.co.groony.hm.logic.HmCsvByStaffSalesListImpl;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.HmCsvLogic;
import jp.co.groony.util.GrDate;

/**
 * スタッフ別売上一覧－日別ロジッククラス
 * @author kakuta
 *
 */
public class Hmma021M3Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 基準日曜日
	 */
	@PageScope
	public String kijyunWeekDsp;
	
	/**
	 * 店舗別売上一覧DTOリスト
	 */
	@PageScope
	public List<StaffSalesListDto> sslItems;
	
	/**
	 * 店舗別売上一覧DTOインデックス
	 */
	@PageScope
	public Integer sslIndex;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * スタッフ名
	 */
	@PageScope
	public String haUserName;

	/**
	 * 入金ベース売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer nyukinBase;

	/**
	 * 販売金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer hanbaiKingaku;

	/**
	 * 解約・返品
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer kaiyakuHenpin;

	/**
	 * 売掛金（預かり金種売上）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer urikake;

	/**
	 * 売掛入金金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer urikakeNyukin;

	/**
	 * ポイント割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer pointWaribiki;

	/**
	 * 入金ベース売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer nyukinBaseSum;

	/**
	 * 販売金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer hanbaiKingakuSum;

	/**
	 * 解約・返品
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer kaiyakuHenpinSum;

	/**
	 * 売掛金（預かり金種売上）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer urikakeSum;

	/**
	 * 売掛入金金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer urikakeNyukinSum;

	/**
	 * ポイント割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer pointWaribikiSum;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;
	/**
	 * 選択可能最小日
	 */
	@PageScope
	public Date selMinDate;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma021M3Logic hmma021M3Logic;

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//日付が設定されていない場合設定
		if(this.kijyunDate == null) this.kijyunDate = GrDate.getSysDate();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender(){

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//カレンダー最終日設定
		this.selMaxDate = GrDate.getSysDate();

		//カレンダー最小日設定
		this.selMinDate = this.hmma021M3Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		//曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		//店舗別売上一覧作成
		this.createTenpoSalesList();

		return null;
	}

	/**
	 * スタッフ別売上一覧作成
	 * @author kakuta
	 *
	 */
	private void createTenpoSalesList() {
		this.sslItems = this.hmma021M3Logic.getDailyStaffSalesList(this.hansokuUserDto.getCompanyCd(), this.kijyunDate);
		this.nyukinBaseSum = 0;
		this.hanbaiKingakuSum = 0;
		this.kaiyakuHenpinSum = 0;
		this.urikakeSum = 0;
		this.urikakeNyukinSum = 0;
		this.pointWaribikiSum = 0;
		for (StaffSalesListDto sslDto : this.sslItems) {
			//販売金額 - 解約・返品 - 売掛金（預かり金種売上） + 売掛入金金額 + ポイント割引
			sslDto.setNyukinBase(sslDto.getHanbaiKingaku() + sslDto.getKaiyakuHenpin() + sslDto.getUrikake() +
					sslDto.getUrikakeNyukin() + sslDto.getPointWaribiki());
			this.nyukinBaseSum += sslDto.getNyukinBase();
			this.hanbaiKingakuSum += sslDto.getHanbaiKingaku();
			this.kaiyakuHenpinSum += sslDto.getKaiyakuHenpin();
			this.urikakeSum += sslDto.getUrikake();
			this.urikakeNyukinSum += sslDto.getUrikakeNyukin();
			this.pointWaribikiSum += sslDto.getPointWaribiki();
		}
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		this.kijyunDate = GrDate.addDate(this.kijyunDate, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.kijyunDate = GrDate.addDate(this.kijyunDate, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

		if(this.selMinDate == null || GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMMDD)) <= 0){
			return false;
		}else{
			return true;
		}

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		if(GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD)) >= 0){
			return false;
		}else{
			return true;
		}

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSslRowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.sslIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;

	}

	/**
	 * エクスポート
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		HmCsvInterface impl = new HmCsvByStaffSalesListImpl(HmCsvBase.SelectType.TYPE_DATE, this.kijyunDate, false, false,
				this.sslItems, GrDate.getSysDate(), this.hansokuUserDto.getHaUserName());

		// CSVファイル出力パスの作成
		StringBuilder builder = new StringBuilder(
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
		builder.append(File.separator);
		builder.append(HmConst.SALES_TOTAL_CHART_FOLDER_NAME);
		builder.append(File.separator);
		builder.append(this.tmpFolder);

		// ディレクトリパス
		String dir = builder.toString();

		builder.append(File.separator);
		builder.append(HmConst.EXPDATA_CSV_PATH);

		// ブラウザ用ファイル名
		String browser = getEncodedStringByBrowser(HmConst.EXPDATA_CSV_PATH);

		// CSV出力ロジックのインスタンス
		HmCsvLogic csvLogic = new HmCsvLogic(this.facesContext, this.response, impl);

		// CSV出力
		csvLogic.execute(dir, builder.toString(), browser);
	}
}
