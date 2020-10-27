/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ChangeDateTimeOpenDateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;

/**
 *
 * 日付指定営業時間 ページ
 *
 */
public class Hmma09022Page extends Hmma090Page  {
	
	/**
	 * Logger
	 */
	@SuppressWarnings("unused")
	private static Logger logger = Logger.getLogger(Hmma09022Page.class);

	/**
	 * 選択されている年
	 */
	@PageScope
	public boolean yearSelected;

	/**
	 * 営業時間[日付指定]リスト
	 */
	@PageScope
	public List<ChangeDateTimeOpenDateDto> changeDateTimeOpenDateItems;
	/**
	 * 営業時間[日付指定]INDEX
	 */
	@PageScope
	public int changeDateTimeOpenDateIndex;
	/**
	 * 営業日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd(E)")
	public Date openDate;
	/**
	 * 営業開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time cdtodStartTime;
	/**
	 * 営業終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time cdtodEndTime;
	/**
	 * 午前午後切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time amPmSwitchingTime;
	/**
	 * 予約可能開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time cdtodReservationPossibleStartTime;
	/**
	 * 予約可能終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time cdtodReservationPossibleEndTime;
	/**
	 * 営業日切替時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time cdtodSwitchingTime;
	/**
	 * 稼動率
	 */
	@PageScope
	@NumberConverter(pattern="0.0")
	public Float operatingRate;

	/**
	 * 営業日(入力)
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd",target="doInsert")
	public Date openDateIn;
	/**
	 * 営業開始時間(入力)
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doInsert")
	public Timestamp cdtodStartTimeIn;
	/**
	 * 営業終了時間(入力)
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doInsert")
	public Timestamp cdtodEndTimeIn;
	/**
	 * 午前午後切替時刻(入力)
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doInsert")
	public Timestamp amPmSwitchingTimeIn;
	/**
	 * 予約可能開始時間(入力)
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doInsert")
	public Timestamp cdtodReservationPossibleStartTimeIn;
	/**
	 * 予約可能終了時間(入力)
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doInsert")
	public Timestamp cdtodReservationPossibleEndTimeIn;
	/**
	 * 営業日切替時刻(入力)
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doInsert")
	public Timestamp cdtodSwitchingTimeIn;
	/**
	 * 稼動率(入力)
	 */
	@PageScope
	@NumberConverter(pattern="0.0",target="doInsert")
	@Required(target="doInsert")
	public Float operatingRateIn;

	/**
	 * 年
	 */
	@PageScope
	@Required
	public String year;
	/**
	 * 年リスト
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer selectOffice;
	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09022";

	/**
	 * 画面ロジック
	 */
	public transient Hmma09022Logic hmma09022Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName = this.hmma09022Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//店舗名設定
		this.officeName = this.hmma09022Logic.officeDao.selectById(this.selectOffice).getOfName();

		//初期年取得(現年)設定
		this.yearItems = this.hmma09022Logic.getYearFormList(this.getHansokuUserDto().getCompanyCd(),this.selectOffice);
		if( null == this.year )this.year = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy");

		//営業時間[日付指定]リスト
		this.changeDateTimeOpenDateItems = 
				this.hmma09022Logic.getChangeDateTimeOpenDateItems(this.getHansokuUserDto().getCompanyCd(),this.selectOffice,this.year);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws ParseException{
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 年を選択したらリスト内容の変更
	 * @return
	 */
	public Class doChangeYear(){
		this.changeDateTimeOpenDateItems = 
				this.hmma09022Logic.getChangeDateTimeOpenDateItems(this.getHansokuUserDto().getCompanyCd(),this.selectOffice,this.year);
		return null;
	}
	/**
	 * 追加
	 */
	public void doInsert() throws ParseException{

		//エラーチェック
		int errCnt = this.hmma09022Logic.validateChangeDateTimeOpenDate(this);
		if (errCnt > 0) {
			return;
		}

		//営業時間[日付指定]追加
		this.hmma09022Logic.insertChangeDateTimeOpenDate(this);

		//表示年設定
		this.yearItems = this.hmma09022Logic.getYearFormList(this.getHansokuUserDto().getCompanyCd(),this.selectOffice);
		this.year = GrDate.dateToStr(this.openDateIn, "yyyy");

		//営業時間[日付指定]リスト
		this.changeDateTimeOpenDateItems = 
				this.hmma09022Logic.getChangeDateTimeOpenDateItems(this.getHansokuUserDto().getCompanyCd(),this.selectOffice,this.year);
		this.openDate = null;

		//入力項目クリア
		this.openDateIn = null;
		this.cdtodStartTimeIn = null;
		this.cdtodEndTimeIn = null;
		this.amPmSwitchingTimeIn = null;	//午前午後切替時刻
		this.cdtodReservationPossibleStartTimeIn = null;
		this.cdtodReservationPossibleEndTimeIn = null;
		this.cdtodSwitchingTimeIn = null;
		this.operatingRateIn = null;	//稼働率
	}

	/**
	 * 削除
	 */
	public void doDelete() {
		ChangeDateTimeOpenDateDto changeDateTimeOpenDateDto = this.changeDateTimeOpenDateItems.get(this.changeDateTimeOpenDateIndex);
		//営業時間[日付指定]削除
		this.hmma09022Logic.deleteChangeDateTimeOpenDate(changeDateTimeOpenDateDto);

		//表示年設定
		this.yearItems = this.hmma09022Logic.getYearFormList(this.getHansokuUserDto().getCompanyCd(),this.selectOffice);
		boolean matchFlg = false;
		for(FormListDto formListDto: this.yearItems) {
			if (formListDto.getValue().equals(this.year)) {
				matchFlg = true;
				break;
			}
		}
		if (!matchFlg || null == this.year) {
			this.year = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy");
		}

		//営業時間[日付指定]リスト
		this.changeDateTimeOpenDateItems = 
				this.hmma09022Logic.getChangeDateTimeOpenDateItems(this.getHansokuUserDto().getCompanyCd(),this.selectOffice,this.year);		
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
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getChangeDateTimeOpenDateRowStyleClass() {

		String ret = "";

		Date sysDate = GrDate.getSysDate();
		Date openDate = this.changeDateTimeOpenDateItems.get(this.changeDateTimeOpenDateIndex).getOpenDate();

		if(GrDate.differenceDays(openDate, sysDate) < 0 ) {
			return HmConst.CLASS_TABLE_OLD_ITEM;
		}

		//奇数行
		if((this.changeDateTimeOpenDateIndex) % 2 == 0) {
			ret += HmConst.CLASS_TABLE_ALT;
		}

		return ret;
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getDoDeleteLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma09022Form:changeDateTimeOpenDateItems:"+ this.changeDateTimeOpenDateIndex +":doDelete');";
	}

	/**
	 * 予約可能時間がnull
	 * 
	 * @author kakuta
	 * 
	 * @return
	 */
	public boolean isCdtodReservationPossibleTime() {

		ChangeDateTimeOpenDateDto changeDateTimeOpenDateDto = this.changeDateTimeOpenDateItems.get(this.changeDateTimeOpenDateIndex);

		if (changeDateTimeOpenDateDto.getCdtodReservationPossibleStartTime() == null 
				|| changeDateTimeOpenDateDto.getCdtodReservationPossibleEndTime() == null) {
			return false;
		}

		return true;
	}

	/**
	 * 営業日が過去日
	 * 
	 * @author kakuta
	 * 
	 * @return
	 */
	public boolean isPastOpenDate() {

		Date sysDate = GrDate.getSysDate();
		Date openDate = this.changeDateTimeOpenDateItems.get(this.changeDateTimeOpenDateIndex).getOpenDate();

		if (GrDate.differenceDays(openDate, sysDate) < 0) {
			return true;
		}

		return false;
	}
}
