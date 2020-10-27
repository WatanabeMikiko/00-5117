package jp.co.groony.hm.logic;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.util.GrDate;

/**
 * 和暦ロジック
 * @author shirokawa
 */
public class JapaneseDateLogic {

	/**
	 * 和暦の元号一覧の定数
	 */
	private static final List<JapaneseEraName> JAPANESE_ERA_NAME_LIST = new ArrayList<JapaneseEraName>(
			Arrays.asList(
					new JapaneseEraName("明治",
							1868,1,25,
							1912,7,29),
					new JapaneseEraName("大正",
							1912,7,30,
							1926,12,24),
					new JapaneseEraName("昭和",
							1926,12,25,
							1989,1,7),
					new JapaneseEraName("平成",
							1989,1,8,
							2019,4,30),
					new JapaneseEraName("令和",
							2019,5,1)
			)
	);

	/**
	 * Timestamp型の値から和暦の元号名を返す
	 * @param timestamp
	 * @return
	 */
	public static String getJapaneseEraName(Timestamp timestamp){
		if(timestamp == null)return null;
		JapaneseEraName jen = getJapaneseEraNameClass(timestamp.getTime());
		if(jen == null)return null;
		return jen.eraName;
	}

	/**
	 * Timestamp型の値から和暦の年を返す
	 * @param timestamp
	 * @return
	 */
	public static Integer getJapaneseDateYear(Timestamp timestamp){
		if(timestamp == null)return null;
		JapaneseEraName jen = getJapaneseEraNameClass(timestamp.getTime());
		if(jen == null)return null;
		Calendar calendar = Calendar.getInstance();
		calendar.setTimeInMillis(timestamp.getTime());
		return calendar.get(Calendar.YEAR) - jen.startYear + 1;
	}

	/**
	 * 「和暦元号y年MM月dd日」のフォーマットで取得する
	 * 　和暦変換不可の場合（明治未満）は西暦フォーマット「yyyy年MM月dd日」で返す
	 * @param timestamp
	 * @return
	 */
	public static String getJapaneseDateFormat(Timestamp timestamp){
		if(timestamp == null)return null;
		String eraName = getJapaneseEraName(timestamp);
		Integer year = getJapaneseDateYear(timestamp);
		if(eraName == null || year == null){
			return GrDate.timestampToStr(timestamp, "yyyy年MM月dd日");
		}else{
			return eraName + (year == 1 ? "元" : year.toString()) + "年" + GrDate.timestampToStr(timestamp, "MM月dd日");
		}
	}


	/*
	 * 以下privateメソッドやクラス
	 */

	/**
	 * Long型の時間から和暦の元号の情報を入れるクラスを取得する
	 * @param time
	 * @return
	 */
	private static JapaneseEraName getJapaneseEraNameClass(Long time){
		for(JapaneseEraName jen : JAPANESE_ERA_NAME_LIST){
			if(jen.startTime <= time && time <= jen.endTime)return jen;
		}
		return null;
	}

	/**
	 * 和暦の元号の情報を入れるクラス
	 * @author shirokawa
	 */
	private static class JapaneseEraName{
		//和暦の元号名
		String eraName;
		//開始年
		int startYear;
		//開始月
		int startMonth;
		//開始日
		int startDay;
		//開始時間
		long startTime;
		//終了日
		int endYear;
		//終了月
		int endMonth;
		//終了日
		int endDay;
		//終了時間
		long endTime;
		JapaneseEraName(String eraName,
				int startYear, int startMonth, int startDay){
			this.eraName = eraName;
			this.startYear = startYear;
			this.startMonth = startMonth;
			this.startDay = startDay;
			//終了日が無い場合
			this.endYear = 9999;
			this.endMonth = 12;
			this.endDay = 31;
			this.initialize();
		}
		JapaneseEraName(String eraName,
				int startYear, int startMonth, int startDay,
				int endYear, int endMonth, int endDay){
			this.eraName = eraName;
			this.startYear = startYear;
			this.startMonth = startMonth;
			this.startDay = startDay;
			this.endYear = endYear;
			this.endMonth = endMonth;
			this.endDay = endDay;
			this.initialize();
		}
		private void initialize(){
			//開始時間を設定
			Calendar calendar = Calendar.getInstance();
			calendar.set(this.startYear, this.startMonth - 1, this.startDay, 0, 0, 0);
			calendar.set(Calendar.MILLISECOND,0);
			this.startTime = calendar.getTimeInMillis();
			//終了時間を設定
			calendar.set(this.endYear, this.endMonth - 1, this.endDay, 23, 59, 59);
			calendar.set(Calendar.MILLISECOND,999);
			this.endTime = calendar.getTimeInMillis();
		}
	}

}
