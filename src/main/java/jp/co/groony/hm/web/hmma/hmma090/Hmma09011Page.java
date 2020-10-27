package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewReservationFormTimeDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 新規予約フォーム
 * 予約受付時間の登録 （全店一括登録）
 *
 */
public class Hmma09011Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * 開始時刻(時)
	 */
	@PageScope
	@Required(target="doUpdate")
	public String startHour;
	/**
	 * 開始時刻(分)（5分単位）
	 */
	@PageScope
	@Required(target="doUpdate")
	public String startMinute;
	/**
	 * 終了時刻(時)
	 */
	@PageScope
	@Required(target="doUpdate")
	public String endHour;
	/**
	 * 終了時刻(分)（5分単位）
	 */
	@PageScope
	@Required(target="doUpdate")
	public String endMinute;

	/**
	 * 日曜予約可(true)
	 */
	@PageScope
	public boolean sunFlg;
	/**
	 * 月曜予約可(true)
	 */
	@PageScope
	public boolean monFlg;
	/**
	 * 火曜予約可(true)
	 */
	@PageScope
	public boolean tueFlg;
	/**
	 * 水曜予約可(true)
	 */
	@PageScope
	public boolean wedFlg;
	/**
	 * 木曜予約可(true)
	 */
	@PageScope
	public boolean thursFlg;
	/**
	 * 金曜予約可(true)
	 */
	@PageScope
	public boolean friFlg;
	/**
	 * 土曜予約可(true)
	 */
	@PageScope
	public boolean satFlg;

	/**
	 * 注意事項
	 */
	@PageScope
	@Length(maximum = 500, target="doUpdate")
	public String cautionText;

	/**
	 * 予約完了メール挿入文
	 */
	@PageScope
	@Length(maximum = 2000, target="doUpdate")
	public String completeMailText;


	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * フォーム番号
	 */
	@SubapplicationScope
	public Integer formNo;

	/**
	 * フォームタイトル
	 */
	@SubapplicationScope
	public String formTitle;

	/**
	 * 予約受付時間
	 */
	@PageScope
	public List<NewReservationFormTimeDto> newReservationFormTimeDtoItems;
	@PageScope
	public int newReservationFormTimeDtoIndex;

	/**
	 * 開始時刻(時)リスト
	 */
	@PageScope
	public List<FormListDto> startHourItems;
	/**
	 * 開始時刻(分)リスト
	 */
	@PageScope
	public List<FormListDto> startMinuteItems;
	/**
	 * 終了時刻(時)リスト
	 */
	@PageScope
	public List<FormListDto> endHourItems;
	/**
	 * 終了時刻(分)リスト
	 */
	@PageScope
	public List<FormListDto> endMinuteItems;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09011Logic hmma09011Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090I1";

	/**
	 * 店舗一覧インデックス 前画面（hmma090I0から遷移で対象データを特定する為）
	 */
	@SubapplicationScope
	public int officeIndex;

	/**
	 * 店舗一覧 前画面（hmma090I0から遷移で対象データを特定する為）
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	@SubapplicationScope
	public OfficeDto office;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		List<FormListDto> hourItems = this.hmma09011Logic.getHourList();
		List<FormListDto> minuteItems = this.hmma09011Logic.getMinList();
		//時間入力リスト
		this.startHourItems = hourItems;
		this.startMinuteItems = minuteItems;
		this.endHourItems = hourItems;
		this.endMinuteItems = minuteItems;

    	//LM設定の権限
    	this.hmma09011Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	//フル権限
    	this.lMServiceFuncEdit = this.hmma09011Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "22");

    	//フル権限が無ければ、予約受付時間のみの権限
    	if (!this.lMServiceFuncEdit) {
			this.lMServiceFuncEdit = this.hmma09011Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
				"29", "23");
    	}

		//時間
    	this.newReservationFormTimeDtoItems = new ArrayList<NewReservationFormTimeDto>();
		this.newReservationFormTimeDtoItems.add(this.hmma09011Logic.createNewReservationFormTimeDto());

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//ofNameDisp = office.getOfNameDisp();
		return null;
	}

//	/**
//	 * 権限設定
//	 */
//	private void setAuthority() {
//
//	}

	/**
	 * 開始・終了時刻 追加
	 * @return
	 */
	public Class<?> doAddTime() {

		this.newReservationFormTimeDtoItems.add(this.hmma09011Logic.createNewReservationFormTimeDto());

		return null;
	}

	/**
	 * 開始・終了時刻 削除
	 * @return
	 */
	public Class<?> doDelTime() {

		this.newReservationFormTimeDtoItems.remove(this.newReservationFormTimeDtoIndex);

		return null;
	}

	/**
	 * onclickイベント：javascliptパラメータ変更ダイナミックプロパティ
	 */
	public String getdoDelTimeLinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma09011Form:newReservationFormTimeDtoItems:" + this.newReservationFormTimeDtoIndex + ":doDelTime');";
	}

	/**
	 * 設定ボタン
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doUpdate() throws Exception {


		//予約受付時間のチェック
		//必須
		if (this.newReservationFormTimeDtoItems.size() == 0) {
			Object[] args = {"予約受付時間を入力してください。"};
			throw new SRuntimeException("Eapp0051", args);
		}

		//大小
		for (NewReservationFormTimeDto dto : this.newReservationFormTimeDtoItems) {
			String startTime = dto.getStartHour()+":"+dto.getStartMinute();
			String endTime = dto.getEndHour()+":"+dto.getEndMinute();
			dto.setStartTime(GrDate.strToTime(startTime, "HH:mm"));
			dto.setEndTime(GrDate.strToTime(endTime, "HH:mm"));

			if (dto.getStartTime().after(dto.getEndTime())) {
				Object[] args = {"終了時刻は開始時刻以降で入力してください。（" + startTime+"-"+endTime + "）"};
				throw new SRuntimeException("Eapp0051", args);
			}
		}

		//重複
		int idx1 = 0; int idx2 = 0;
		Time calStart = null; Time calEnd = null;
		Time calRsvStTime = null; Time calRsvEdTime = null;
		for (NewReservationFormTimeDto dto1 : this.newReservationFormTimeDtoItems) {

			calStart = dto1.getStartTime();
			calEnd = dto1.getEndTime();
			idx2 = 0;
			for (NewReservationFormTimeDto dto2 : this.newReservationFormTimeDtoItems) {

				if (idx1 != idx2) {
					calRsvStTime = dto2.getStartTime();
					calRsvEdTime = dto2.getEndTime();
					//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
					//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
					//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
					//(判定終了時刻 = 予約終了時刻))
					if((calStart.equals(calRsvStTime) ||
							(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
							(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
							(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
							(calEnd.equals(calRsvEdTime)))) {

						//曜日が同じ
						if ((dto1.isSunFlg() && dto2.isSunFlg()) ||
								(dto1.isMonFlg() && dto2.isMonFlg()) ||
								(dto1.isTueFlg() && dto2.isTueFlg()) ||
								(dto1.isWedFlg() && dto2.isWedFlg()) ||
								(dto1.isThursFlg() && dto2.isThursFlg()) ||
								(dto1.isFriFlg() && dto2.isFriFlg()) ||
								(dto1.isSatFlg() && dto2.isSatFlg())) {

							Object[] args = {"予約受付時間が重複しています。（" + GrDate.timeToStr(calStart, "HH:mm")+"-"+GrDate.timeToStr(calEnd, "HH:mm") + "と" + GrDate.timeToStr(calRsvStTime, "HH:mm")+"-"+GrDate.timeToStr(calRsvEdTime, "HH:mm") +"）"};
							throw new SRuntimeException("Eapp0051", args);
						}
					}
				}
				idx2++;
			}
			idx1++;
		}

		this.hmma09011Logic.update(this);

		return Hmma09007Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> doBack() {

		return Hmma09007Page.class;
	}
}
