/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.util.GrDate;

/**
 *
 * 座席・営業時間・休日メンテナンス
 * @author shimajiri
 *
 */
public class Hmma09029Page extends Hmma090Page  {

	/**
	 * 選択されている年
	 */
	@PageScope
	public boolean yearSelected;
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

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
	 * 売上フラグ
	 * true:有り
	 * false:なし
	 */
	@PageScope
	public boolean salesFlg;

	/**
	 * 休日設定（表示以外の項目含む）
	 */
	@PageScope
	public List<HolidayDto> holHolidayItems;

	/**
	 * 挿入フラグ
	 */
	@PageScope
	public boolean insFlg;
	/**
	 * 休日設定INDEX
	 */
	@PageScope
	public int holHolidayIndex;

	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/**
	 * 休日リスト
	 */
	@PageScope
	public List<HolidayDto> holidayList;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 休日削除一覧
	 */
	@PageScope
	public List<HolidayDto> delHolidayList;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09034";
	/**
	 * 画面ロジック
	 */
	public transient Hmma09029Logic hmma09029Logic;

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

		//
		this.yearItems = this.hmma09029Logic.getYearFormList(this.getHansokuUserDto().getCompanyCd(),this.getHansokuUserDto().getTenpoGroupNo());

		//初期年取得(現年)
		if( null == this.year )this.year = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy");

		this.officeName = this.hmma09029Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//休日再取得
		this.reloadHoliday();

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09029Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws ParseException{
//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();
		for(HolidayDto dto:this.holHolidayItems){
			boolean salCntFlg = this.hmma09029Logic.isSalesOpenDateCheck(this.getHansokuUserDto().getCompanyCd(), dto.getHolHoliday());
			if(salCntFlg){
				dto.setSalesFlg(true);
			}else{
				dto.setSalesFlg(false);
			}
		}

		return null;

	}

	/**
	 * 年を選択したらリスト内容の変更
	 * @return
	 */
	public Class doChangeYear()throws ParseException{

		//休日再取得
		this.reloadHoliday();

		return null;
	}

	/**
	 * 休日を更新
	 *
	 * @return
	 */
	public Class doUpdateToHoliday() throws ParseException{

		//更新メソッドへ
		this.hmma09029Logic.updateToHoliday(this);
		FacesMessageUtil.addInfoMessage("Iapp1905");

		//休日再取得
		this.reloadHoliday();

		return null;
	}
	/**
	 * 休日選択後、表示
	 *
	 */
	public void doInsert()throws ParseException {
		HolidayDto hDto = new HolidayDto();

		//textがnullじゃないかチェック
		if(this.holHolidayIns != null){
			// 売上の有無
			boolean insertFlg = this.hmma09029Logic.isSalesOpenDateCheck(this.getHansokuUserDto().getCompanyCd(),  this.holHolidayIns);
			if(insertFlg){
				throw new SRuntimeException("Eapp1911");
			}

			hDto.setHolHoliday(this.holHolidayIns);
			hDto.setWeekText(GrDate.getDayOfWeek(this.holHolidayIns));
			int i;
			for(i=0;i<this.holHolidayItems.size();i++){
				//リストの中に選択された日付がないかチェック
				if(this.holHolidayIns.equals(this.holHolidayItems.get(i).getHolHoliday())){
					//メッセージ設定
					throw new SRuntimeException("Eapp1910");
				}
			}

			//リスト内に選択された日付がなかったのでリストに表示
			if(i == this.holHolidayItems.size()){
				hDto.setInsFlg(false);
				this.holHolidayItems.add(0,hDto);
			}
			this.delHolidayList = this.hmma09029Logic.deleteList(delHolidayList, holHolidayIns);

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
		if(this.delHolidayList == null){
			this.delHolidayList = new ArrayList<HolidayDto>();
		}

		if(this.holHolidayItems.get(this.holHolidayIndex).isInsFlg()){

			this.delHolidayList.add(this.holHolidayItems.get(this.holHolidayIndex));
		}
		this.holHolidayItems.remove(this.holHolidayIndex);
	}

	/**
	 * 所属店舗グループ内の全店舗休日一覧を取得
	 */
	private void reloadHoliday(){

		this.yearItems = this.hmma09029Logic.getYearFormList(this.getHansokuUserDto().getCompanyCd(),this.getHansokuUserDto().getTenpoGroupNo());
		//初期年取得(現年)
		if( this.hmma09029Logic.isInFormYear(this.year, this.yearItems) )this.year = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy");
		//所属店舗グループ内店舗の店舗数を取得
		Integer amountOffice = this.hmma09029Logic.tenpoGroupMappingDao.selectByTenpoGroupNo(this.getHansokuUserDto().getTenpoGroupNo()).size();
		//
		this.holHolidayItems = this.hmma09029Logic.holidayDao.selectHolidayAllCoCd(this.getHansokuUserDto().getCompanyCd(), year.toString(), amountOffice,this.getHansokuUserDto().getTenpoGroupNo());
		for(HolidayDto dto:this.holHolidayItems){
			dto.setInsFlg(true);
		}
		this.holidayList =  this.hmma09029Logic.selectAllHol(this.getHansokuUserDto().getCompanyCd(), amountOffice, this.getHansokuUserDto().getTenpoGroupNo());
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
	 * @author shimajiri;2010/07/28
	 * @return
	 */
	public String getholDelLinkOnclick(){
		return "linkholDelRow('"+ this.holHolidayIndex +"');";
	}

}
