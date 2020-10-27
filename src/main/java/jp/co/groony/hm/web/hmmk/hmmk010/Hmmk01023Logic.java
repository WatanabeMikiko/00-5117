/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;


/**
 * ご予約 日付と時間帯の選択 ロジッククラス
 *
 * @author kakuta
 *
 */
public class Hmmk01023Logic extends Hmmk010Logic {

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
		int monthTerm = psmAvailableReserveTerm / 30;

		Timestamp ed = GrDate.addMonthTs( st, monthTerm );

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
}
