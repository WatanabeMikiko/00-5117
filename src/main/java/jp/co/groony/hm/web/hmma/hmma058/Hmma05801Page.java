/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ShiftInfoDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * シフト表ガジェット
 * @author shimajiri
 *
 */
public class Hmma05801Page extends Hmma058Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05801Logic hmma05801Logic;
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/	
	/**
	 * 個人のシフト表
	 */
	@PageScope
	public List<ShiftInfoDto> shiftItems;

	/**
	 * シフト表インデックス
	 */
	public int shiftIndex;

	/**
	 * シフト
	 */
	public String shiftKbn;

	/**
	 * シフト日付
	 */
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date shiftDate;

	/**
	 * シフト曜日
	 */
	public String shiftWeek;

	public String today;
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
	public Class initialize() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		//画面権限のチェック
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}
		// 月初日
		this.today = GrDate.getSysDateTimeStr("yyyy/MM/01");
		// シフトリスト
		this.shiftItems = this.hmma05801Logic.getShift(this);
		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender()  {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
//		this.setInfoForLayout();
		// 不要なメッセージを消去
		this.clearMessages();
		
		return null;
	}
	/**
	 * 次月
	 * @return
	 * @throws Exception
	 */
	public Class doNext() throws Exception{
		Date day = GrDate.addMonth(GrDate.strToDate3(this.today, "yyyy/MM/dd"), 1);
		this.today = GrDate.dateToStr(day, "yyyy/MM/dd");
		this.shiftItems = this.hmma05801Logic.getShift(this);
		return null;
	}
	/**
	 * 当月
	 * @return
	 * @throws Exception
	 */
	public Class doNow() throws Exception{
		this.today = GrDate.getSysDateTimeStr("yyyy/MM/01");
		this.shiftItems = this.hmma05801Logic.getShift(this);
		return null;
	}
	/**
	 * 前月
	 * @return
	 * @throws Exception
	 */
	public Class doPriv() throws Exception{
		Date day = GrDate.addMonth(GrDate.strToDate3(this.today, "yyyy/MM/dd"), -1);
		this.today = GrDate.dateToStr(day, "yyyy/MM/dd");
		this.shiftItems = this.hmma05801Logic.getShift(this);
		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 土曜日・日曜日は文字色変え
	 */
	public String getshiftrowStyleClass(){
		// 日付を文字列変換
		Date date = this.shiftItems.get(this.shiftIndex).getShiftDate();
		String week = GrDate.getDayOfWeekNumber(date);
		// 日曜日
		if(week.equals("1")){
			return HmConst.CLASS_SUNDAY;
		}
		// 土曜日
		if(week.equals("7")){
			return HmConst.CLASS_SATURDAY;
		}
		// 平日
		return (this.shiftIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN :HmConst.CLASS_ODD;
	}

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
