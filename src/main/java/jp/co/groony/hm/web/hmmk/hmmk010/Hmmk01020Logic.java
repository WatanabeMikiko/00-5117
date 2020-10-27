/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.util.GrDate;


/**
 * ご予約 日付と時間帯の選択 ロジッククラス
 *
 * @author kakuta
 *
 */
public class Hmmk01020Logic extends Hmmk010Logic {

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 開始日から予約可能日数分の年月リストを取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param st		開始日
	 * @return
	 */
	public List<FormListDto> getReservationDateFormList( Integer companyCd, Integer officeCd, Timestamp st ) {

		List<FormListDto> formListList = new ArrayList<FormListDto>();

		// 予約可能範囲期間
		int psmAvailableReserveTerm = this.getPsmAvailableReserveTerm( companyCd, officeCd );

		Timestamp ed = null;
		//30で割り切れる場合は月単位、割り切れない場合は日単位にする。45日対応。
		if (psmAvailableReserveTerm % 30 == 0) {
			int monthTerm = psmAvailableReserveTerm / 30;
			ed = GrDate.addMonthTs( st, monthTerm );
		} else {
			ed = GrDate.addDate(st, psmAvailableReserveTerm);
		}

		String temp = null;
		while( st.before(ed) ) {

			String ym = GrDate.timestampToStr(st, "yyyy/MM");

			if( ym.equals( temp ) == false ) {
				formListList.add( new FormListDto( ym, ym ) );
			}

			st = GrDate.addDate( st, 1 );

			temp = ym;
		}

		return formListList;
	}

	/**
	 * 担当者がヘルプの場合、ヘルプ可能な予約対象年月リストを取得する
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param formListList
	 * @return
	 */
	public List<FormListDto> getHelpReservationDateFormList(Integer companyCd, Integer officeCd, String tantouId, List<FormListDto> formListList) {
		List<FormListDto> formHelpDateList = new ArrayList<FormListDto>();

		// 他店舗所属はヘルプユーザとみなす
		int nExistOffice = tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, tantouId);
		boolean isHelpUser = nExistOffice == 0 ? true:false;
		if(!isHelpUser) {
			// ヘルプ担当者でない場合は、そのままのリストを返却する
			formHelpDateList.addAll(formListList);
		} else {
			// ヘルプの場合
			int psmAvailableReserveTerm = this.getPsmAvailableReserveTerm( companyCd, officeCd );
			Date startDate = GrDate.getSysDate();
			Date endDate = GrDate.addDate(startDate, psmAvailableReserveTerm);

			List<HaUserHelpDto> lstHelpUser = this.haUserHelpDao.selectListByHelpDateTerm(
					companyCd, officeCd, tantouId, startDate, endDate
					);

			String ym = null;
			for(HaUserHelpDto dtoHelpUser : lstHelpUser) {
				String helpYm = GrDate.timestampToStr(dtoHelpUser.getHelpDate(), HmConst.FORMAT_YYYYMM);
				if(null != ym && ym.equals(helpYm)) continue;

				// formリストを検索
				for(FormListDto formList : formListList) {
					if(formList.getValue().equals(helpYm)) {
						formHelpDateList.add(formList);
						break;
					}
				}
				ym = helpYm;
			}
		}

		return formHelpDateList;
	}
}
