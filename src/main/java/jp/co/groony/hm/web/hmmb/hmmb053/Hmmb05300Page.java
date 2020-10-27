/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb053;

import java.io.IOException;

import jp.co.groony.hm.dto.DailyReportDto;
import jp.co.groony.hm.web.hmmb.HmmbPage;
import jp.co.groony.hm.web.hmmb.hmmb000.Hmmb00001Page;
import jp.co.groony.util.GrDate;

/**
 * 勤怠管理
 * @author shimajiri
 * Date:2010/04/14
 */
public class Hmmb05300Page extends HmmbPage{
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/	
	/**
	 * 出退勤ステータス
	 */
	public String asStatus;

	/**
	 * 在席区分
	 */
	public String asWorkingStatus;
	
	/**
	 * 出退勤時間
	 */
	public String drTime;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック 
	 */
	public Hmmb05300Logic hmmb05300Logic;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @author shimajiri
	 * @return
	 */
	public Class initialize() {
		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @author shimajiri
	 * @return
	 */
	public Class prerender() {
		// 勤務状況（休憩中or勤務中）
		this.asWorkingStatus = this.hmmb05300Logic.getAsWorkingStatus(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
		// 出退勤ステータス（出勤or退勤）
		this.asStatus = this.hmmb05300Logic.getAsStatus(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
		// 時間(出勤時間or退勤時間)
		DailyReportDto dailyReportDto = new DailyReportDto();
		dailyReportDto = this.hmmb05300Logic.getDailyReportDto(this);
		if(dailyReportDto != null){
			// 出勤時間
			if(this.asStatus.equals(this.hmmb05300Logic.getStatusWork())){
				this.drTime = GrDate.timeToStr(dailyReportDto.getDrAttendanceTime(),"HH:mm");
			}
			// 退勤時間
			if(this.asStatus.equals(this.hmmb05300Logic.getStatusNotWork())){
				this.drTime = GrDate.timeToStr(dailyReportDto.getDrGoHomeTime(),"HH:mm");
			}
		}else{
			// DB登録なし
			this.drTime = "";
		}

		return null;
	}
	
	/**
	 * 在席区分の更新
	 * @author shimajiri
	 * @return
	 */
	public Class doUpWorkStatus() {
		this.hmmb05300Logic.updateWorkingStatus(this.getHansokuUserDto().getCompanyCd(),this.getHansokuUserDto().getHaUserId());
		return null;
	}
	
	/**
	 * 出退勤ステータスの更新
	 * @author shimajiri
	 * @return
	 */
	public Class doUpStatus() {
		this.hmmb05300Logic.updateStatus(this.getHansokuUserDto().getCompanyCd(),this.getHansokuUserDto().getHaUserId());
		return null;
	}
	
	/*----------------------------------------------*/
	/* 画面遷移										*/
	/*----------------------------------------------*/
	/**
	 * メニュー画面へ遷移
	 * @author shimajiri
	 * @return
	 */
	public Class doHmmb00001(){
		return Hmmb00001Page.class;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 出退勤変更ボタン
	 * @author shimajiri
	 * @return
	 */
	public String getdoUpStatusValue(){
		
		return this.asStatus.equals(this.hmmb05300Logic.getStatusWork()) ?
				this.hmmb05300Logic.getStatusNotWork():this.hmmb05300Logic.getStatusWork();
	}
	/**
	 * ボタン表示
	 * @author shimajiri
	 * @return
	 */
	public String getdoUpWorkStatusValue(){
		return this.asWorkingStatus.equals(this.hmmb05300Logic.getWorkingStatusOnSeat()) ?
				this.hmmb05300Logic.getWorkingStatusLeaveSeat() : this.hmmb05300Logic.getWorkingStatusOnSeat() ;
	}
	/**
	 * メニューへ戻る
	 * @author shimajiri
	 * @return
	 * @throws IOException
	 */
	public String getdoHmmb00001Href()throws IOException{
		String sessionid = this.request.getRequestedSessionId();
		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmb/hmmb000/hmmb00001.html;jsessionid=" + sessionid + "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&te-uniquekey=" + teUniquekey;
	}

}
