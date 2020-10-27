/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 売上管理－店舗売上集計表－月別[モック用]
 * @author kakuta
 */
public class Hmma021K0Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 検索条件										*/
	/*----------------------------------------------*/
	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 出力対象開始日
	 */
	@PageScope
	public Date outputDateStart;

	/**
	 * 出力対象開始日の曜日
	 */
	@PageScope
	public String outputWeekDspStart;

	/**
	 * 出力対象終了日
	 */
	@PageScope
	public Date outputDateEnd;

	/**
	 * 出力対象終了日の曜日
	 */
	@PageScope
	public String outputWeekDspEnd;

	/**
	 * 店舗実績集計表リスト
	 */
	@PageScope
	public List<TenpoJissekiDto> tjItems;

	/**
	 * 店舗実績集計表リスト
	 */
	@PageScope
	public TenpoJissekiDto tjRow;

	/**
	 * 売上実績リストインデックス
	 */
	@PageScope
	public Integer tjIndex;

	/**
	 * 順位
	 */
	@PageScope
	public Integer rankingNo;

	/**
	 * 店舗グループNO
	 */
	@PageScope
	public Integer thTenpoGroupNo;

	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String thTenpoGroupName;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	@PageScope
	public String thTenpoGroupKbn;

	/**
	 * 技術売上(チケット込み)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long gijutsuUriage;

	/**
	 * 店販売上(社販込み)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanUriage;

	/**
	 * 総売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thSalTotal;

	/**
	 * 総客数(売上客数)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thHeadCount;

	/**
	 * 技術客数(チケット込み)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long gijutsuKyakusu;

	/**
	 * 店販客数(社販込み)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanKyakusu;

	/**
	 * 女性売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sexFemaleCustomerSales;
	/**
	 * 男性売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sexManCustomerSales;
	/**
	 * 性別不明売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sexOtherCustomerSales;
	/**
	 * 女性客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sexFemaleCount;
	/**
	 * 男性客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sexManCount;
	/**
	 * 性別不明客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sexOtherCount;
	/**
	 * 客単価
	 */
	@PageScope
	public String thSalTotalPerHeadCntDisp;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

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

	/**
	 * 店舗グループ単位表示フラグ
	 */
	@PageScope
	public boolean groupFlg = true;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021K0";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021K0Logic hmma021K0Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗グループセット
		this.initTenpoGroup(true);

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws ParseException 
	 */
	public Class<?> prerender() throws ParseException{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//カレンダー日付選択時処理
		if( true == this.calendarSelected ) {
			this.doCreate();
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doCreate();
		}
		this.calendarSelected = false;
		this.listSelected = false;

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021K0Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		if(null == this.analyzeSta || null == this.analyzeEnd) {
			Timestamp defaultDate = this.isCustomizeDefaultToday() ? GrDate.getSysTimestamp() : GrDate.addDate(GrDate.getSysTimestamp(), -1);
			this.analyzeSta = GrDate.rdownTimestamp(defaultDate, "HOUR");
			this.analyzeEnd = GrDate.rdownTimestamp(defaultDate, "HOUR");
		}

		//店舗実績集計表作成
		this.createJisseki(false);

		return null;
	}

	/**
	 * 店舗売上集計表作成
	 * @throws ParseException 
	 */
	public void createJisseki(final boolean initPageFlg) throws ParseException{

		// 出力対象開始日
		this.outputDateStart = GrDate.timestampToDate( this.analyzeSta );
		// 出力対象開始日の曜日
		this.outputWeekDspStart = GrDate.getDayOfWeek( this.outputDateStart );
		// 出力対象終了日
		this.outputDateEnd = GrDate.timestampToDate( this.analyzeEnd );
		// 出力対象終了日の曜日
		this.outputWeekDspEnd = GrDate.getDayOfWeek( this.outputDateEnd );

		// 全件数取得
		this.allDataCnt = this.hmma021K0Logic.selectJissekiCnt(this, this.hansokuUserDto);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//日別店舗実績取得
		this.tjItems = this.hmma021K0Logic.selectJisseki(this, this.hansokuUserDto, false, this.dispZeinuki);

		//店舗略称が設定されている場合は店舗名称を上書
		for (TenpoJissekiDto dto: this.tjItems){
			if (!GrStr.isBlank(dto.getOfShortName())){
				dto.setThTenpoGroupName(dto.getOfShortName());
			}
		}

	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		List<TenpoJissekiDto> tjItem = this.hmma021K0Logic.selectJisseki(this, this.hansokuUserDto, true, this.dispZeinuki);
		this.exportCSVMock(this.tmpFolder,tjItem, false);
	}

	/**
	 * 表作成ボタン（非表示、日付変更時押される）
	 * @return
	 * @throws ParseException 
	 */
	public Class<?> doCreate() throws ParseException{

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		//店舗実績集計表作成
		this.createJisseki(true);

		return null;

	}

	/**
	 * 店舗グループのリンク処理
	 * @return
	 * @throws ParseException 
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="year,month,schTenpoGroup,kijyunDate")
	public Class<?> doSelectTenpoGroup() throws ParseException {
		// 店舗実績集計表作成
		this.createJisseki(true);

		this.schTenpoGroup = this.tjItems.get(this.tjIndex).getThTenpoGroupNo().toString();

		this.year = Integer.valueOf(GrDate.dateToStr(this.kijyunDate,"yyyy"));

		this.month = Integer.valueOf(GrDate.dateToStr(this.kijyunDate,"MM"));

		return Hmma02181Page.class;
	}

	/**
	 * 月別店舗実績集計表画面遷移
	 * @return
	 */
	public Class<?> doHmma021K1() {
		return Hmma021K1Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 店舗グループリンクのonclick設定
	 * @return
	 */
	public String gettenpoGroupLinkOnclick(){

		return "linkSubmitNewWindow('hmma021K0Form','includeChildBody:hmma021K0Form:tjItems:" + this.tjIndex + ":doSelectTenpoGroup');";

	}

	/**
	 * 店舗グループ表示⇔単独店舗表示　切替表示可否
	 */
	public boolean getgroupFlgDisp(){

		//単独店舗表示の場合は表示する
		if(this.groupFlg == false){
			return true;
		}else{
			for(TenpoJissekiDto thDto:this.tjItems){
				if(!HmConst.TENPO_GROUP_KBN_ONE.equals(thDto.getThTenpoGroupKbn())){
					//グループ単位の店舗グループが１つでもある場合は表示
					return true;
				}
			}
			//全て単独店舗の場合表示しない
			return false;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String gettjRowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.tjIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;

	}

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 店舗グループアイコン設定
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma021K0Page.class;
	}

	/**
	 * タブ列結合数
	 * @return
	 */
	public String getChangeTabColspan() {
		if(getTenpoGroup()) return "3";
		return "2";
	}

	/**
	 * 開始日と終了日が同じ場合はtrue、それ以外はfalse
	 * @author kakuta
	 *
	 * @return
	 */
	public boolean isEqualsOutputDate() {

		if (this.outputDateStart == null || this.outputDateEnd == null) return false;

		if (this.outputDateStart.equals(this.outputDateEnd)) {
			return true;
		}
		return false;
	}
}
