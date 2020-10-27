/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.teeda.extension.util.FacesMessageHelper;

import jp.co.groony.hm.dao.ChangeDateTimeOpenDateDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.ChangeDateTimeOpenDateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrDate;

/**
 * 日付指定営業時間(一括設定) ロジック
 *
 */
public class Hmma09026Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;
	/**
	 * 営業時間[日付指定]DAO
	 */
	public ChangeDateTimeOpenDateDao changeDateTimeOpenDateDao;

	/**
	 * バリデーション違反を検出した場合に メッセージを設定するためのヘルパー
	 */
	public transient FacesMessageHelper facesMessageHelper;

	/**
	 * 年リストをフォーム用リストで作成
	 * @param companyCd	会社コード(必須）
	 * @param officeCd	店舗コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getYearFormList(final Integer companyCd){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		if(null == companyCd){
			return formList;
		}

		//最古営業時間[日付指定]取得
		ChangeDateTimeOpenDateDto firstCdtodDto = this.changeDateTimeOpenDateDao.selectFirst2(companyCd);
		int firstYear;
		int nowYear = GrDate.getNowYear();
		if( null == firstCdtodDto ){
			firstYear = nowYear;
		}else{
			firstYear = GrDate.cnvDate2Calendar(firstCdtodDto.getOpenDate()).get(Calendar.YEAR);
			if(firstYear >  nowYear) {
				firstYear = nowYear;
			}
		}

		//最新営業時間[日付指定]取得
		ChangeDateTimeOpenDateDto lastCdtodDto = this.changeDateTimeOpenDateDao.selectLast2(companyCd);
		int lastYear =0;
		if( null == lastCdtodDto ){
			lastYear = nowYear;
		}else{
			lastYear = GrDate.cnvDate2Calendar(lastCdtodDto.getOpenDate()).get(Calendar.YEAR);
			if(lastYear <  nowYear) {
				lastYear = nowYear;
			}
		}

		for( int year = firstYear ; year <= lastYear ; year ++ ){
			final FormListDto fldto = new FormListDto(Integer.toString(year), Integer.toString(year));
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * オフィスコードを条件に営業時間テーブルからレコードの取得
	 * @param companyCd ：会社コード(必須）
	 * @param officeCd	：オフィスコード(必須）
	 * @return 営業時間レコードのリスト
	 */
	public List<ChangeDateTimeDto> selectCdtList(Integer companyCd, Integer officeCd) {
		return this.changeDateTimeDao.selectByOfficeCd(companyCd, officeCd);
	}

	/**
	 * リスト内に選択年が存在するかチェック
	 * @return
	 */
	public boolean isInFormYear(String year ,List<FormListDto> list){
		boolean res = true;
		for(FormListDto dto:list){
			// ある
			if(dto.getValue().equals(year) == true){
				res = false;
				break;
			}
		}
		return res;
	}

	/**
	 * POS管理を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public PosSystemManageDto getPosSystemManage(Integer companyCd, Integer officeCd){
		return this.posSystemManageDao.selectById2(companyCd, officeCd);
	}

	/**
	 * 営業時間[日付指定]一覧取得
	 * 
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param year
	 * @return
	 */
	public List<ChangeDateTimeOpenDateDto> getChangeDateTimeOpenDateItems(Integer companyCd, String year) {
		return this.changeDateTimeOpenDateDao.selectListByYear2(companyCd, Integer.valueOf(year)) ;
	}

	/**
	 * 営業時間[日付指定]追加
	 * @author kakuta
	 * 
	 * @param hmma09022Page
	 */
	public void insertChangeDateTimeOpenDate(Hmma09026Page page) {

		//会社コード
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();

		ChangeDateTimeOpenDateDto changeDateTimeOpenDateDto = new ChangeDateTimeOpenDateDto();
		changeDateTimeOpenDateDto.setCompanyCd(companyCd);
		changeDateTimeOpenDateDto.setOpenDate(page.openDateIn);
		changeDateTimeOpenDateDto.setCdtodStartTime(GrDate.timestampToTime(page.cdtodStartTimeIn));
		changeDateTimeOpenDateDto.setCdtodEndTime(GrDate.timestampToTime(page.cdtodEndTimeIn));
		changeDateTimeOpenDateDto.setAmPmSwitchingTime(GrDate.timestampToTime(page.amPmSwitchingTimeIn));	//午前午後切替時刻
		changeDateTimeOpenDateDto.setCdtodReservationPossibleStartTime(GrDate.timestampToTime(page.cdtodReservationPossibleStartTimeIn));
		changeDateTimeOpenDateDto.setCdtodReservationPossibleEndTime(GrDate.timestampToTime(page.cdtodReservationPossibleEndTimeIn));
		changeDateTimeOpenDateDto.setCdtodSwitchingTime(GrDate.timestampToTime(page.cdtodSwitchingTimeIn));
		changeDateTimeOpenDateDto.setOperatingRate(page.operatingRateIn);	//稼働率
		changeDateTimeOpenDateDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		changeDateTimeOpenDateDto.setRegDate(GrDate.getSysTimestamp());
		changeDateTimeOpenDateDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		changeDateTimeOpenDateDto.setTimestamp(GrDate.getSysTimestamp());

		//所属店舗グループから店舗リスト作成
		Integer tenpoGroupNo = page.getHansokuUserDto().getTenpoGroupNo();
		List<TenpoGroupMappingDto> tenpoGroupMappingList= this.tenpoGroupMappingDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);

		//全店舗の営業時間[日付指定]を追加
		for(TenpoGroupMappingDto tenpoGroupMappingDto: tenpoGroupMappingList){

			changeDateTimeOpenDateDto.setOfficeCd(tenpoGroupMappingDto.getOfficeCd());
			this.changeDateTimeOpenDateDao.insert(changeDateTimeOpenDateDto);
		}
	}

	/**
	 * 営業時間[日付指定]削除
	 * 
	 * @author kakuta
	 * 
	 * @param hmma09022Page
	 */
	public void deleteChangeDateTimeOpenDate(Integer companyCd, Date openDate) {
		this.changeDateTimeOpenDateDao.deleteByOpenDate(companyCd, openDate);
	}

	/**
	 * 営業時間[日付指定]エラーチェック
	 * 
	 * @author kakuta
	 * 
	 * @param hmma09022Page
	 */
	public int validateChangeDateTimeOpenDate(Hmma09026Page page) {
		//エラーカウンタ
		int errCnt = 0;

		//営業日のnullチェック
		if (page.openDateIn == null) {
			this.facesMessageHelper.addErrorMessage("Eapp1949");
			errCnt++;
		}
		//営業日過去チェック
		if (GrDate.differenceDays(page.openDateIn, GrDate.getSysDate()) < 0) {
			this.facesMessageHelper.addErrorMessage("Eapp1951");
			errCnt++;
		}
		//登録済み
		int cnt = this.changeDateTimeOpenDateDao.selectCntByOpenDate(page.getHansokuUserDto().getCompanyCd(), page.openDateIn);
		if (cnt > 0) {
			this.facesMessageHelper.addErrorMessage("Eapp1945");
			errCnt++;
		}
		//営業時間のnullチェック
		if(page.cdtodStartTimeIn == null || page.cdtodEndTimeIn == null){
			this.facesMessageHelper.addErrorMessage("Eapp1946");
			errCnt++;
		}
		if (page.isCustomizeExpand()) {
			//午前午後切替時刻のnullチェック
			if(page.amPmSwitchingTimeIn == null){
				this.facesMessageHelper.addErrorMessage("Eapp1972");
				errCnt++;
			}
		}
		//予約可能開始時間、予約可能終了時間の片方だけの入力はエラー
		if( (page.cdtodReservationPossibleStartTimeIn != null && page.cdtodReservationPossibleEndTimeIn == null) ||
			(page.cdtodReservationPossibleStartTimeIn == null && page.cdtodReservationPossibleEndTimeIn != null)){
			this.facesMessageHelper.addErrorMessage("Eapp1947");
			errCnt++;
		}
		//予約可能開始時間、予約可能終了時間が入力されている場合
		if(page.cdtodStartTimeIn != null && page.cdtodEndTimeIn != null && 
				page.cdtodReservationPossibleStartTimeIn != null && page.cdtodReservationPossibleEndTimeIn != null){
			//予約可能時間が営業時間内であることをチェックする
			if(!this.isTimeCheck(page.cdtodStartTimeIn, page.cdtodEndTimeIn, 
					page.cdtodReservationPossibleStartTimeIn, page.cdtodReservationPossibleEndTimeIn)){
				this.facesMessageHelper.addErrorMessage("Eapp1948");
				errCnt++;
			}
		}
		//営業日切替時間のnullチェック
		if(page.cdtodSwitchingTimeIn == null){
			this.facesMessageHelper.addErrorMessage("Eapp1950");
			errCnt++;
		}
		if (page.operatingRateIn != null) {
			//稼働率が0.0～1.0の範囲内であるとこをチェックする。
			if (page.operatingRateIn < 0F || page.operatingRateIn > 1F) {
				this.facesMessageHelper.addErrorMessage("Eapp1971");
				errCnt++;
			}
		} else {
			page.operatingRateIn = 1F;
		}
		return errCnt;
	}
}
