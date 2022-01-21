package jp.co.groony.hm.web.hmma.hmma060;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.mail.MessagingException;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AttendanceRoundoffDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;


public class Hmma06003Page extends Hmma060Page{

	/**
	 * Attendance login logout time roundoff list
	 */
	@SubapplicationScope
	@Required
	public List<FormListDto> roundOffValueItems;

	/**
	 * Index for roundoff items
	 */
	@PageScope
	public int roundOffValueIndex;

	/**
	 * Place holder for search string of office
	 */
	@PageScope
	public Integer searchOfficeCd;

	@PageScope
	public List<FormListDto> searchOfficeCdItems;

	/**
	 * 所属店舗リスト
	 */
	@PageScope
	public List<FormListDto> tenpoGroupItems;

	/**
	 * Login logout round off value
	 */
	@PageScope
	@Required
	public Integer roundOffValue;

	/**
	 * 出勤前残業
	 */
	@PageScope
	@Required
	public boolean morningOvertime;

	/**
	 * 退勤後残業
	 */
	@PageScope
	@Required
	public boolean eveningOvertime;

	/**
	 * 休憩時間を引く為の最低勤務時間
	 */
	@PageScope
	@Required
	public Integer workingMinutesRequiredToSubtractBreakTime;

	/**
	 * 勤務時間から引く休憩時間
	 */
	@PageScope
	@Required
	public String breakTimeSubtractedFromWorkingHours;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/**
	 * Logic object
	 */
	public transient Hmma06003Logic hmma06003Logic;

	/**
	 * Page limit set to render the list
	 */
	@PageScope
	public List<FormListDto> pageLimit06003Items;

	/**
	 * Pagination items index
	 */
	@PageScope
	public int pageLimit06003Index;

	/**
	 * Office name
	 */
	@PageScope
	public String ofName;

	/**
	 * Office list
	 */
	@SubapplicationScope
	public List<AttendanceRoundoffDto> officeListItems;

	/**
	 * Index for office list
	 */
	@PageScope
	public int officeListIndex;


	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page06003;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg06003;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum06003;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg06003;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg06003;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg06003;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg06003;

	/**
	 * 勤怠管理一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum06003;
	/**
	 * 勤怠管理一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType06003;
	/**
	 * 勤怠管理一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit06003;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;


	/**
	 * Getter for roundoff items
	 * @return
	 */
	public List<FormListDto> getRoundOffValueItems() {
		return roundOffValueItems;
	}

	/**
	 * Setter for roundOffValueItems
	 * @param roundOffValueItems
	 */
	public void setRoundOffValueItems(List<FormListDto> roundOffValueItems) {
		this.roundOffValueItems = roundOffValueItems;
	}

	/**
	 * Getter for roundOffValue
	 * @return
	 */
	public Integer getRoundOffValue() {
		return roundOffValue;
	}

	/**
	 * Setter for roundOffValue
	 *
	 * @param roundOffValue
	 */
	public void setRoundOffValue(Integer roundOffValue) {
		this.roundOffValue = roundOffValue;
	}

	/**
	 * Getter for pageLimit06003Index
	 * @return
	 */
	public int getPageLimit06003Index() {
		return pageLimit06003Index;
	}

	/**
	 * Setter for pageLimit06003Index
	 * @param pageLimit06003Index
	 */
	public void setPageLimit06003Index(int pageLimit06003Index) {
		this.pageLimit06003Index = pageLimit06003Index;
	}

	/**
	 * Getter for officeListIndex
	 * @return
	 */
	public int getOfficeListIndex() {
		return officeListIndex;
	}

	/**
	 * Setter for officeListIndex
	 * @param officeListIndex
	 */
	public void setOfficeListIndex(int officeListIndex) {
		this.officeListIndex = officeListIndex;
	}

	/**
	 * Getter for page06003
	 * @return
	 */
	public Integer getPage06003() {
		return page06003;
	}

	/**
	 * Setter for page06003
	 * @param page06003
	 */
	public void setPage06003(Integer page06003) {
		this.page06003 = page06003;
	}

	/**
	 * Getter for clkLastFlg06003
	 * @return
	 */
	public Boolean getClkLastFlg06003() {
		return clkLastFlg06003;
	}

	/**
	 * Setter for clkLastFlg06003
	 * @param clkLastFlg06003
	 */
	public void setClkLastFlg06003(Boolean clkLastFlg06003) {
		this.clkLastFlg06003 = clkLastFlg06003;
	}

	/**
	 * Getter for lastPageNum06003
	 * @return
	 */
	public Integer getLastPageNum06003() {
		return lastPageNum06003;
	}

	/**
	 * Setter for lastPageNum06003
	 * @param lastPageNum06003
	 */
	public void setLastPageNum06003(Integer lastPageNum06003) {
		this.lastPageNum06003 = lastPageNum06003;
	}

	/**
	 * Getter for clkPrevFlg06003
	 * @return
	 */
	public Boolean getClkPrevFlg06003() {
		return clkPrevFlg06003;
	}

	/**
	 * Setter for clkPrevFlg06003
	 * @param clkPrevFlg06003
	 */
	public void setClkPrevFlg06003(Boolean clkPrevFlg06003) {
		this.clkPrevFlg06003 = clkPrevFlg06003;
	}

	/**
	 * Getter for clkNextFlg06003
	 * @return
	 */
	public Boolean getClkNextFlg06003() {
		return clkNextFlg06003;
	}

	/**
	 * Setter for clkNextFlg06003
	 * @param clkNextFlg06003
	 */
	public void setClkNextFlg06003(Boolean clkNextFlg06003) {
		this.clkNextFlg06003 = clkNextFlg06003;
	}

	/**
	 * Getter for clkPrevBlockFlg06003
	 * @return
	 */
	public Boolean getClkPrevBlockFlg06003() {
		return clkPrevBlockFlg06003;
	}

	/**
	 * Setter for clkPrevBlockFlg06003
	 * @param clkPrevBlockFlg06003
	 */
	public void setClkPrevBlockFlg06003(Boolean clkPrevBlockFlg06003) {
		this.clkPrevBlockFlg06003 = clkPrevBlockFlg06003;
	}

	/**
	 * Getter for clkNextBlockFlg06003
	 * @return
	 */
	public Boolean getClkNextBlockFlg06003() {
		return clkNextBlockFlg06003;
	}

	/**
	 * Setter for clkNextBlockFlg06003
	 * @param clkNextBlockFlg06003
	 */
	public void setClkNextBlockFlg06003(Boolean clkNextBlockFlg06003) {
		this.clkNextBlockFlg06003 = clkNextBlockFlg06003;
	}

	/**
	 * Getter for pageNum06003
	 * @return
	 */
	public int getPageNum06003() {
		return pageNum06003;
	}

	/**
	 * Setter for pageNum06003
	 * @param pageNum06003
	 */
	public void setPageNum06003(int pageNum06003) {
		this.pageNum06003 = pageNum06003;
	}

	/**
	 * Getter for sortType06003
	 * @return
	 */
	public String getSortType06003() {
		return sortType06003;
	}

	/**
	 * Setter for sortType06003
	 * @param sortType06003
	 */
	public void setSortType06003(String sortType06003) {
		this.sortType06003 = sortType06003;
	}

	/**
	 * Getter for pageLimit06003
	 * @return
	 */
	public String getPageLimit06003() {
		return pageLimit06003;
	}

	/**
	 * Setter for pageLimit06003
	 * @param pageLimit06003
	 */
	public void setPageLimit06003(String pageLimit06003) {
		this.pageLimit06003 = pageLimit06003;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum06003 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum06003;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit06003;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit06003 = pageLimit;
	}

    /**
     * CSS class for pagination list
     * @return
     */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit06003Items.get( this.pageLimit06003Index );

		if( null == this.pageLimit06003 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit06003 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception, IOException, MessagingException {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		this.setInfoForLayout();
		this.blnInitFlg = true;

		/* 画面権限のチェック
				if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
					throw new Exception(this.labelHelper.getLabelValue("E0000002"));
				}
		*/
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		List<OfficeDto> officeList =  hmma06003Logic.getAllOfficeName(this.hansokuUserDto.getCompanyCd());
		searchOfficeCdItems = new ArrayList<FormListDto>();
		if(officeList != null && officeList.size() > 0) {
			for(OfficeDto office : officeList) {
				searchOfficeCdItems.add(new FormListDto(office.getOfName(),""+office.getOfficeCd()));
			}
		}

		roundOffValueItems = hmma06003Logic.getRoundOffValuesList();


		if(null == this.pageLimit06003Items) {
			this.pageLimit06003Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		this.search(false);

		return null;
	}

	public void search( final boolean initPageFlg) throws NumberFormatException, ParseException {

		/*
		 *  ページ遷移操作情報セット
		 */
		this.settingPageNumInfo();

		/*
		 *  全件数取得
		 */
		List<AttendanceRoundoffDto> totalAttendanceCount = hmma06003Logic.getAttendanceOfAllStores(this.getHansokuUserDto().getCompanyCd(),
				this.searchOfficeCd,0, 0);
		this.allDataCnt =  totalAttendanceCount == null ? 0: totalAttendanceCount.size() ;


		/*
		 *  ページ遷移情報を設定
		 */
		this.setPageMoveInfo(initPageFlg);

		/*
		 *  一覧の取得（ページ単位）
		 */
		officeListItems = hmma06003Logic.getAttendanceOfAllStores(this.getHansokuUserDto().getCompanyCd(),this.searchOfficeCd,
				this.dispCntFrom - 1, this.dispCntTo - this.dispCntFrom + 1);

	}

	/**
	 * Save roundoff configuration into database
	 * @return
	 */
	public Class<?> doSaveConfig(){

		AttendanceRoundoffDto attendanceDto = officeListItems.get(officeListIndex);

		if(attendanceDto.getCurrOfficeCd() == null ) {
			attendanceDto.setRegUser(this.getHansokuUserDto().getHaUserId());
			attendanceDto.setRegDate(GrDate.getSysTimestamp());
			attendanceDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
			attendanceDto.setTimestamp(GrDate.getSysTimestamp());
			hmma06003Logic.addNewAttendanceRoundoff(attendanceDto);
		}else {
			hmma06003Logic.updateAttendanceRoundoff(attendanceDto);
		}
		FacesMessageUtil.addInfoMessage("Iapp000e");

		return null;
	}

	/**
	 * Onclick operation for save button
	 * @return
	 */
	public String getdoSaveConfiglinkOnclick() {
		return "linkSubmit('includeChildBody:hmma06003Form:officeListItems:" + officeListIndex + ":doSaveConfig');";
	}

	/**
	 * CSS style class for each row of table
	 * @return
	 */
	public String getOfficerowStyleClass(){

		return (this.officeListIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "" ;
	}

	/**
	 * Onclick operation for pagelimit list
	 * @return
	 */
	public String getdoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma06003Form:pageLimit06003Items:" + this.pageLimit06003Index + ":doSelectPageLimit');";
	}

	/**
	 * Setting page limit based on the total count of rows
	 * @return
	 * @throws IOException
	 * @throws NumberFormatException
	 * @throws ParseException
	 */
	public Class<?> doSelectPageLimit() throws IOException, NumberFormatException, ParseException {

		FormListDto formListDto =
			this.pageLimit06003Items.get( this.pageLimit06003Index );

		this.pageLimit06003 = formListDto.getValue();

		/*
		 * 再検索
		 */
		this.search(true);

		return null;
	}


	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page06003 == null ? 0 : this.page06003;
		this.clkPrevFlg = this.clkPrevFlg06003 == null ? false : this.clkPrevFlg06003;
		this.clkNextFlg = this.clkNextFlg06003 == null ? false : this.clkNextFlg06003;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg06003 == null ? false : this.clkPrevBlockFlg06003;
		this.clkNextBlockFlg = this.clkNextBlockFlg06003 == null ? false : this.clkNextBlockFlg06003;
		this.clkLastFlg = this.clkLastFlg06003 == null ? false : this.clkLastFlg06003;
		this.lastPageNum = this.lastPageNum06003 == null ? 0 : this.lastPageNum06003;

		this.page06003 = null;
		this.clkPrevFlg06003 = null;
		this.clkNextFlg06003 = null;
		this.clkPrevBlockFlg06003 = null;
		this.clkNextBlockFlg06003 = null;
		this.clkLastFlg06003 = null;
		this.lastPageNum06003 = null;
	}

	/**
	 * Redirect to attendance view page
	 * @return
	 */
	public Class<?> doHmma06004() {

		return Hmma06004Page.class;
	}

	/**
	 * Redirect to current page
	 * @return
	 */
	public Class<?> doHmma06003(){
		return Hmma06003Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma06003Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage060('06003','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage060('06003','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage060('06003','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage060('06003','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage060('06003','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage060('06003','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * 表作成ボタン（非表示、年・月変更時押される）
	 * @return
	 * @throws ParseException
	 * @throws NumberFormatException
	 */
	public Class<?> doCreate() throws NumberFormatException, ParseException{

		/*
		 * 売上実績表作成
		 */
		this.search(true);

		return null;

	}

	/**
	 * Search operation based on office name
	 * @return
	 */
	public Class<?> dosearchOfName(){
		try{
			search(true);
		}catch(NumberFormatException ne) {
			ne.printStackTrace();
		}catch(ParseException pe) {
			pe.printStackTrace();
		}
		return null;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
