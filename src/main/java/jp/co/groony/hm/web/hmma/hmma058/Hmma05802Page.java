/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.ScheduleDto;
import jp.co.groony.util.GrDate;

/**
 * スケジュールポータル
 * @author shimajiri
 *
 */
public class Hmma05802Page extends Hmma058Page {


	/*----------------------------------------------*/
	/* 表示項目 									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 一覧表示項目 								*/
	/*----------------------------------------------*/
	/**
	 * スケジュールインデックス
	 */
	public int scheduleIndex;

	/**
	 * スケジュールリスト
	 */
	public List<ScheduleDto> scheduleItems;

	/**
	 * スケジュール開始日付
	 */
	public Timestamp scheduleDate;

	/**
	 * スケジュールインデックス(日付単位)
	 */
	public int scheduleMiniIndex;

	/**
	 * スケジュールリスト(日付単位)
	 */
	public List<ScheduleDto> scheduleMiniItems;

	/**
	 * 開始時間
	 */
	public String schStartTimeStr;

	/**
	 * スケジュール内容
	 */
	public String schText;
	/**
	 * 基準日付
	 */
	public Date today; 
	/*----------------------------------------------*/
	/* 定数		    								*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma05802Logic hmma05802Logic;
	/*----------------------------------------------*/
	/* 制御項目 									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 保持項目										*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド 									*/
	/*----------------------------------------------*/

	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize()throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		// 初期は今日に設定
		this.today = GrDate.getSysDate();
		this.scheduleItems = this.hmma05802Logic.getscheduleList(this);
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception{
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		return null;
	}

	/**
	 * 次週
	 * @return
	 */
	public Class doNext() throws Exception{
		// 一週間後の日付から一週間のスケジュール
		this.scheduleItems = this.hmma05802Logic.getscheduleNextList(this);
		return null;
	}

	/**
	 * 前週
	 * @return
	 */
	public Class doPrev() throws Exception{
		// 前日から一週間前のスケジュール
		this.scheduleItems = this.hmma05802Logic.getschedulePrevList(this);
		return null;
	}

	/**
	 * 今週
	 * @return
	 */
	public Class doNow() throws Exception{
		// 今日から一週間のスケジュール
		this.scheduleItems = this.hmma05802Logic.getscheduleList(this);
		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	
	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return null;
	}
}
