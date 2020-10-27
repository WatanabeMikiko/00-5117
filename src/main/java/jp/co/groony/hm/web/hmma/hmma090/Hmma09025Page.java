/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

/**
 * 休日 ページ
 */
public class Hmma09025Page extends Hmma090Page  {
	
	/**
	 * Logger
	 */
	private static Logger logger = Logger.getLogger(Hmma09025Page.class);

	/**
	 * 選択されている年
	 */
	@PageScope
	public boolean yearSelected;

	/**
	 * 年
	 */
	@PageScope
	@Required
	public String year;

	/**
	 * 曜日(表示用)
	 */
	@PageScope
	public String weekText;

	/**
	 * 年リスト
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 休日設定（入力用）
	 */
	@TimestampConverter(pattern="yyyy/MM/dd",target="doInsert")
	@PageScope
	public Timestamp holHolidayIns;

	/**
	 * 休日設定（表示用）
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@PageScope
	public Timestamp holHoliday;

	/**
	 * 自動登録フラグ
	 */
	@PageScope
	public boolean autoRegFlg;

	/**
	 * 休日設定（表示以外の項目含む）
	 */
	@PageScope
	public List<HolidayDto> holHolidayItems;

	/**
	 * 休日設定INDEX
	 */
	@PageScope
	public int holHolidayIndex;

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

	/**
	 * 売上フラグ
	 * true:有り
	 * false:なし
	 */
	@PageScope
	public boolean salesFlg;

	/**
	 * 休日設定期間 選択リスト
	 */
	@PageScope
	public List<FormListDto> psmAvailableReserveTermItems;

	/**
	 * 休日設定期間
	 */
	@Required
	@PageScope
	public String psmAvailableReserveTerm;

	/*----------------------------------------------*/
	/* 更新用保持リスト								*/
	/*----------------------------------------------*/
	/**
	 * 休日リスト
	 */
	@PageScope
	public List<HolidayDto> holidayList;

	/*----------------------------------------------*/
	/* 削除リスト									*/
	/*----------------------------------------------*/
	/**
	 * 削除リスト
	 */
	public List<HolidayDto> delHolidayList;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09025";

	/**
	 * 画面ロジック
	 */
	public transient Hmma09025Logic hmma09025Logic;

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
		this.syozokuTenpoGroupName =
			this.hmma09025Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.yearItems = this.hmma09025Logic.getYearFormList(this.getHansokuUserDto().getCompanyCd(),this.selectOffice);
		//初期年取得(現年)
		if( null == this.year )this.year = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy");

		this.holHolidayItems = this.hmma09025Logic.selectHol(this.getHansokuUserDto().getCompanyCd(),this.year,this.selectOffice);

		this.holidayList =  this.hmma09025Logic.selectAllHol(this.getHansokuUserDto().getCompanyCd(),this.selectOffice);
		
		// 休日設定期間 選択リスト取得
		this.psmAvailableReserveTermItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_AVAILABLE_RESERVE_TERM );

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09025Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//営業時間・営業切替時間・定休日の設定
		this.format();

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
		//権限設定
		//this.setAuthority();

		for(HolidayDto dto:this.holHolidayItems){
			boolean salCntFlg = this.hmma09025Logic.isSalesOpenDateCheck(this.getHansokuUserDto().getCompanyCd(), this.selectOffice, dto.getHolHoliday());
			dto.setSalesFlg(salCntFlg);

		}

		return null;

	}

	/**
	 * 初期化処理
	 * @author shimajiri;2010/12/09
	 */
	public void format(){

		//店舗名
		this.officeName = this.hmma09025Logic.officeDao.selectById(this.selectOffice).getOfName();

		//POS管理取得
		PosSystemManageDto psm = this.hmma09025Logic.getPosSystemManage(this.getHansokuUserDto().getCompanyCd(), this.selectOffice);

		// 休日設定期間
		Integer temp = psm.getPsmAvailableReserveTerm();
		if( null != temp  ) {
			this.psmAvailableReserveTerm = String.valueOf( temp );
		}
	}

	/**
	 * 年を選択したらリスト内容の変更
	 * @return
	 */
	public Class doChangeYear(){
		this.holHolidayItems = this.hmma09025Logic.selectHol(this.getHansokuUserDto().getCompanyCd(),this.year,this.selectOffice);

		this.holidayList =  this.hmma09025Logic.selectAllHol(this.getHansokuUserDto().getCompanyCd(),this.selectOffice);
		return null;
	}
	/**
	 * 休日を更新
	 *
	 * @return
	 */
	public Class doUpdateToHoliday() {
		
		// 休日設定期間の更新
		try {
			this.hmma09025Logic.updatePsmAvailableReserveTerm( this.getHansokuUserDto().getCompanyCd(), this.selectOffice, this.getHansokuUserDto().getHaUserId(), this.psmAvailableReserveTerm );
		} catch( Exception e ) {
			StackTraceElement[] list = e.getStackTrace();
			String stackTrace = e.getClass() + ":" + e.getMessage() + "\n";
			for( StackTraceElement StackTraceElement : list ) {
				stackTrace += StackTraceElement.toString() + "\n";
			}
			logger.warn( "[会社コード：" + this.getHansokuUserDto().getCompanyCd() + "、オフィスコード：" + this.selectOffice + "、操作ユーザ：" + this.getHansokuUserDto().getHaUserId() + "] 休日設定期間の更新に失敗。\n" + stackTrace  );
		}

		//更新メソッドへ
		this.hmma09025Logic.updateToHoliday(this);
		FacesMessageUtil.addInfoMessage("Iapp1905");

		this.yearItems = this.hmma09025Logic.getYearFormList(this.getHansokuUserDto().getCompanyCd(),this.selectOffice);

		//初期年取得(現年)
		if( this.hmma09025Logic.isInFormYear(this.year, this.yearItems) )this.year = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy");

		this.holHolidayItems = this.hmma09025Logic.selectHol(this.getHansokuUserDto().getCompanyCd(),this.year,this.selectOffice);

		this.holidayList =  this.hmma09025Logic.selectAllHol(this.getHansokuUserDto().getCompanyCd(),this.selectOffice);

		this.delHolidayList = null;
		return null;
	}
	/**
	 * 休日選択後、表示
	 *
	 */
	public void doInsert() throws ParseException{
		HolidayDto hDto = new HolidayDto();

		//textがnullじゃないかチェック
		if(this.holHolidayIns != null){
			hDto.setHolHoliday(this.holHolidayIns);
			hDto.setWeekText(GrDate.getDayOfWeek(this.holHolidayIns));
			hDto.setInsFlg(true);
			int i;
			for(i=0;i<this.holHolidayItems.size();i++){
				//リストの中に選択された日付がないかチェック
				if(this.holHolidayIns.equals(this.holHolidayItems.get(i).getHolHoliday())){
					//メッセージ設定
					throw new SRuntimeException("Eapp1910");
				}
			}

			//追加する日に売上があった場合エラーにする
			if(this.hmma09025Logic.isSalesOpenDateCheck(this.getHansokuUserDto().getCompanyCd(),this.selectOffice,this.holHolidayIns))
				throw new SRuntimeException("Eapp1911");

			//リスト内に選択された日付がなかったのでリストに表示
			if(i == this.holHolidayItems.size()){
				this.holHolidayItems.add(0,hDto);
			}
			this.delHolidayList = this.hmma09025Logic.deleteList(delHolidayList, this.holHolidayIns);
			//選択した日付をTextから削除
			this.holHolidayIns = null;
		}else{
			throw new SRuntimeException("Eapp1906");
		}
	}

	/**
	 * いらない休日を削除
	 *
	 */
	public void doDelete() {

		if (this.delHolidayList == null) this.delHolidayList = new ArrayList<HolidayDto>();

		HolidayDto dto = this.holHolidayItems.get(this.holHolidayIndex);
		if( dto.getTimestamp() != null){
			this.delHolidayList.add(this.holHolidayItems.get(this.holHolidayIndex));
		}

		this.holHolidayItems.remove(this.holHolidayIndex);
	}

	/**
	 * TimeをTimestampに変換する。
	 *
	 * @param time
	 * @return 日時文字列
	 */
	public Timestamp timeToTimestamp(Time time) {

		if (time == null) {
			return null;
		}
		return new Timestamp(time.getTime());

	}

	/*----------------------------------------------*/
	/* メソッド										*/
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
	public String getholHolidayrowStyleClass() {

		String ret = "";

		Timestamp timeOfDay = GrDate.rdownTimestamp(GrDate.getSysTimestamp(),"HOUR");
		if(this.holHolidayItems.get(this.holHolidayIndex).getHolHoliday().compareTo(timeOfDay) < 0)return HmConst.CLASS_TABLE_OLD_ITEM;
		//奇数行
		if((holHolidayIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getholDelLinkOnclick(){
		return "linkholDelRow('"+ this.holHolidayIndex +"');";
	}
}
