/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Timestamp;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ご予約 希望日 日付と時間帯の選択 ページクラス(OMG用)
 *
 * @author kakuta
 *
 */
public class Hmmk01024Page extends Hmmk010Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 予約年月日リスト
	 */
	@PageScope
	public List<FormListDto> reservationDateItems;

	/**
	 * 予約希望日時(時間)
	 */
	@SubapplicationScope
	@Required
	public String revPreDatehour;

	/**
	 * 予約希望日時(分)
	 */
	@SubapplicationScope
	@Required
	public String revPreDatemin;


	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/


	/**
	 * 予約希望日時(時間)選択ボックス
	 */
	@PageScope
	public List<FormListDto> revPreDatehourItems;

	/**
	 * 予約希望日時(分)選択ボックス
	 */
	@PageScope
	public List<FormListDto> revPreDateminItems;



	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * オフィスDao
	 */
	public transient OfficeDao officeDao;

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01024Logic hmmk01024Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		if ("".equals(this.tantouId)) this.tantouId = null;

		//予約日リストを設定
		if (this.reservationDateItems == null)
			this.reservationDateItems =
				this.hmmk01024Logic.getReservationDateFormList(
						this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.reservationDateYM );

		//予約日にリストの一番上の日付を設定
		this.reservationDate = this.hmmk01024Logic.getFrontDate( reservationDateYM );
		this.reservationDto.setReservationDate(this.reservationDate);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		// 時間入力用選択リスト設定
		this.setTimeListBox();

		return null;
	}

	/**
	 *  「ご予約 コースの選択」画面遷移
	 *
	 * @return
	 */
	@SuppressWarnings("deprecation")
	public Class<?> doNextPage() {
			// 希望日時の値を格納する
			this.preferredDate = (Timestamp)this.reservationDate.clone();
			this.preferredDate.setHours(Integer.parseInt(revPreDatehour));
			this.preferredDate.setMinutes(Integer.parseInt(revPreDatemin));

			if(this.isCustomizeOMG()){
				// 日時選択初期表示ON
				this.initialFlg = true;
			}
			if(this.isCustomizeHotyoga()) {
				return Hmmk01025Page.class;
			} else {
				// 未消化チケット
				if (this.courseTicketFlg) {
					return Hmmk01027Page.class; // コースチケット選択へ
				} else {
					return Hmmk01025Page.class;
				}
			}
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

	/**
	 * 希望日時 関連アイテム諸設定 (OMGカスタマイズ用)
	 * @return String
	 */
	public void setTimeListBox(){

		// 戻るボタン使用時
		if(null != this.preferredDate){
			this.reservationDate = this.preferredDate;

		// 日付初期化
		}else{
			Calendar cal = Calendar.getInstance();

			// 「分」選択リストの初期値設定
			// 5分刻みにする
			int i;
			int cnt;
			i=cal.get(Calendar.MINUTE);
			//繰上げ
			for(cnt=0 ; i%5 != 0; i++, cnt++);
			if(i==60){
				i=0;
			}else{
				revPreDatemin = String.valueOf(i);
			}
			if(i < 10){
				revPreDatemin = "0" + revPreDatemin;
			}

			// 時間・日付の繰上げに対応する為、繰上げ分を加算
			if(0 < cnt){
				cal.add(Calendar.MINUTE, cnt);
			}

			// 「時間」選択リストの初期値設定
			i=cal.get(Calendar.HOUR_OF_DAY);
			revPreDatehour = String.valueOf(i);
			if(revPreDatehour.length()==1)
				revPreDatehour = "0" + revPreDatehour;

			this.reservationDate.setTime(cal.getTimeInMillis());
		}

        // 選択リストの要素設定
		if(null == this.revPreDatehourItems || null == this.revPreDatehourItems){
			this.revPreDatehourItems = this.hmmk01024Logic.getHourFormList();
			this.revPreDateminItems = this.hmmk01024Logic.getMinFormList();
		}
	}
}
