package jp.co.groony.hm.batch.dynamic.hmma.hmma090;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

import au.com.bytecode.opencsv.CSVReader;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.ShiftPatternDao;
import jp.co.groony.hm.dao.ShiftPatternTransitionDao;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.ShiftPatternDto;
import jp.co.groony.hm.dto.ShiftPatternTransitionDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.ShiftPatternLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * シフトパターンインポートタスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 *
 * @author ube
*/
public class Hmma090C7DTask extends HmDTask{

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma090C7DTask.class);

    //処理結果ファイルのライター
	private BufferedWriter resultWriter;

    //会社コード（パラメータ）
    private Integer pCompanyCd;

	//オフィスコード（パラメータ）
	private Integer pOfficeCd;

    //文字コード（パラメータ）
    private String pImpCharset;

    //インポートタイプ（パラメータ）
    private String pImpType;

	//年（パラメータ）
	private String pYear;

	//月（パラメータ）
	private String pMonth;

	// 月末日
	private Integer lastDay;

	// 実施日
	private Date today;

	// 定休・店休日リスト
	private List<HolidayDto> teikyuTenkyubiList;

	// 商品項目との関連付けインデックス
    private String pColRefStr;

    //インポートエラー有無
	private boolean importErrFlg;

    //キャンセル有無
	private boolean cancelFlg;

	//予期しない例外有無
	private boolean exceptionFlg;

	//同一商品名があるためスキップした商品IDリスト（※スキップモード時のみ）
	private String skipDateList = "";

	/**
	 * システム共通ロジック(S2コンポーネント)
	 */
	private HmCommonLogic hmCommonLogic;

	/**
	 * シフトパターン共通ロジック(S2コンポーネント)
	 */
	private ShiftPatternLogic shiftPatternLogic;

	/**
	 * 休日TBL DAO
	 */
	private HolidayDao holidayDao;

	/**
	 * 定員休日時間TBL DAO
	 */
	private HaUserHolidayTimeDao holidayTimeDao;

	/**
	 * シフトパターンテーブルDAO
	 */
	public ShiftPatternDao shiftPatternDao;

	/**
	 * シフトパターンインポートタスク情報テーブルDAO
	 */
	public ShiftPatternTransitionDao shiftPatternTransitionDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma090C7DTask(String name) {

		//スレッド名称を設定
		super(name);
	}

	/**
	 * タスクメイン処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	@Override
	public boolean executeTask() throws Exception{

		clog.info("[executeTask]シフトパターンインポートタスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;
		this.importErrFlg = false;

		//カウンタ
		int allcnt = 0;		//インポート予定件数（CSVファイル行数）
		int endcnt = 0;		//処理済み件数（正常、エラー含むトータル処理件数）
		int errcnt = 0;		//処理エラー件数
		int stfcnt = 0;

		CSVReader csvReader = null;
		try{
			if(this.initProc()){	//タスク初期処理

				//店舗の定休日を取得
				teikyuTenkyubiList = this.holidayDao.selectAllNotCancelHolidayList(this.pCompanyCd, this.pOfficeCd);

				//店舗に所属している担当者のリストを取得
//				hansokuUserList = this.hansokuUserDao.selectPosTermTantouOrderDsp(this.pCompanyCd, this.pOfficeCd, null);

				//実施日を取得
				Calendar calendar = Calendar.getInstance();
				this.today = new Date(calendar.getTimeInMillis());

				//月末日を取得
				calendar.set(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth) -1, 1);
				this.lastDay = calendar.getActualMaximum(Calendar.DATE);

				String[] colNum = this.pColRefStr.split(",");


				//インポートCSVファイルリーダーの生成
				csvReader = new CSVReader(new InputStreamReader(new FileInputStream(this.shiftPatternLogic.getImportFilePath(this.pCompanyCd)), this.pImpCharset));

				//////////////////////////////////////////////////////////////
				// インポートループ
				//////////////////////////////////////////////////////////////
				List<String[]> csvLines = null;
				if(null != csvReader){
					csvReader.readNext();	// 先頭1行を読み捨てる
					csvLines = csvReader.readAll();
					csvReader.close();
				}
				allcnt = csvLines == null ? 0 : csvLines.size();
				writeResultFile("予定件数 = " + String.valueOf(allcnt) + "件");
				this.shiftPatternTransitionDao.updateImportAllcnt(this.pCompanyCd, Integer.valueOf(allcnt), HmConst.BATCH_SYSTEM_USERID);		//コミットでOK
				for( String[] line : csvLines ) {
					try{

						//1レコードのカラム単位でリスト作成。
						List<String> shiftColumns = this.reOrderColumns(Arrays.asList( line ), colNum[stfcnt]);

						//スタッフカウンタ
						stfcnt++;

						//データチェック
						String valiMessage;
						if(null != (valiMessage = this.validateData(shiftColumns))){
			        		writeResultFile("データ不正[行番号=" + String.valueOf(endcnt+1) + "]" + valiMessage);
							this.importErrFlg = true;
							errcnt += 1;
							continue;
						}

						//レコード処理
						this.importShiftRecord(shiftColumns);

		        	}catch(NotSingleRowUpdatedRuntimeException e){
						this.exceptionPrint(e);
						this.importErrFlg = true;
						errcnt += 1;
						clog.error("[executeTask]排他制御エラー[行番号=" + endcnt+1 + "]");
		        		continue;
		        	}catch(Exception e){
						this.exceptionPrint(e);
						this.importErrFlg = true;
						errcnt += 1;
						clog.error("[executeTask]予期しない例外発生のためスキップ[行番号=" + endcnt+1 + "]");
		        		continue;
		        	}finally{
		        		endcnt++;
			        	if((0 != endcnt && 0 == endcnt%100) || (allcnt == endcnt) ){
				        	//進捗を更新
			        		this.updImportProgress(allcnt, endcnt, errcnt);
			        		writeResultFile("進捗 ： " + endcnt + "件完了（内" + String.valueOf(errcnt) + "件エラー）");
			        	}
		        	}
				}//ループエンド
			}else{
				this.cancelFlg = true;
			}

		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("[executeTask]予期しない例外発生[会社CD=" + this.pCompanyCd + "]");
			this.exceptionFlg = true;

		}finally{
			try{
				//タスク終了処理
				this.endProc();
			}catch(Exception e){
				this.exceptionPrint(e);
				clog.error("[executeTask]タスク終了処理で例外発生[会社CD=" + this.pCompanyCd + "]");
				this.exceptionFlg = true;
			}

			if(HmConst.GOODS_IMPORTTYPE_NOTOVERWRITE.equals(this.pImpType) && GrStr.isBlank( this.skipDateList ) == false){
				writeResultFile("同一シフトパターンありのためスキップ[日付=" + this.skipDateList + "]");
			}

			if(this.exceptionFlg){
				writeResultFile("シフトパターンインポート処理完了（予期しない例外）");
				clog.error("[executeTask]シフトパターンインポートタスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				writeResultFile("シフトパターンインポート処理完了（キャンセル）");
				clog.warn("[executeTask]シフトパターンインポートタスクを終了します。（キャンセル）-------------------------------");
			}else if(this.importErrFlg){
				writeResultFile("シフトパターンインポート処理完了（エラーあり）");
				clog.warn("[executeTask]シフトパターンインポートタスクを終了します。（エラーあり）---------------------------");
			}else{
				writeResultFile("シフトパターンインポート処理完了（正常）");
				clog.info("[executeTask]シフトパターンインポートタスクを終了します。（正常）-------------------------------------");
			}

			if(null != this.resultWriter){
				this.resultWriter.close();	//処理結果ファイルのクローズ
			}

		}

		return true;
	}

	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（のため）
	 * @throws IOException
	 */
	public boolean initProc() throws IOException{

		//タスクパラメータを設定
		this.pCompanyCd = this.getDtParamInteger(1);
		this.pImpCharset = this.getDtParamString(2);
		this.pImpType = this.getDtParamString(3);
		this.pOfficeCd = this.getDtParamInteger(4);
		this.pYear = this.getDtParamString(7);
		this.pMonth = this.getDtParamString(8);
		this.pColRefStr = this.getDtParamString(9);

		writeResultFile("シフトパターンインポート処理開始[" + this.pImpCharset + "," + this.hmCommonLogic.getItemName(HmConst.HCD_GOODS_IMPORT_TYPE, this.pImpType) + "]");

		//シフトパターン移行管理レコードの取得
		ShiftPatternTransitionDto sptDto = this.shiftPatternTransitionDao.selectById(this.pCompanyCd);

		//インポートステータスの更新
		if(HmConst.GOODS_IMPEXP_STS_INDICATE.equals(sptDto.getSptImportStatus())){
			//[処理指示]　→　[処理中]に更新
			this.shiftPatternTransitionDao.updateImportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_IN, HmConst.BATCH_SYSTEM_USERID);
		}else{
			//[処理指示]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]インポートステータス不正[" + sptDto.getSptImportStatus() + "]");
			return false;
		}

		clog.info("[initProc]シフトパターンインポートタスク初期処理完了[会社CD=" + this.pCompanyCd + "]" );

		return true;
	}

	/**
	 * シフト項目の関連付けにより項目の並び順を変える
	 *
	 * @param shiftPatternColumns
	 * @param colRefStr
	 * @return
	 */
	private List<String> reOrderColumns(List<String> shiftPatternColumns, String staffId) {

		List<String> bufList = new ArrayList<String>();

		for(Integer i = 0; i < shiftPatternColumns.size(); i++){
			if(0 == i){
				bufList.add(staffId);
			} else {
				bufList.add(shiftPatternColumns.get(i));
			}
		}

		return bufList;
	}

	/**
	 * データチェック
	 * @return
	 * 		エラーなし : null
	 * 		エラーあり : エラーメッセージ文字列
	 * @throws IOException
	 */
	private String validateData(List<String> shiftPatternColumns) throws IOException{

		String retMessage = "";
		int idx = 1;

		if((this.lastDay + 1) != shiftPatternColumns.size()){
			return retMessage += "{項目数不正}";
		}

		for( String columnData : shiftPatternColumns ) {

			switch( idx ) {

			// 1.販促ユーザ
			case 1:
				// 存在チェック(販促ユーザ)
				if( null == columnData ) {
					// エラー
					retMessage += "{販促ユーザ：データ不正}";
				}
				break;
			}
			idx++;
		}

		if(GrStr.isBlank(retMessage)) return null; else return retMessage;
	}

	/**
	 * シフトパターンインポート処理(1行）
	 * ※トランザクション
	 * @throws IOException
	 */
	public void importShiftRecord(List<String> shiftColumns) throws IOException,NotSingleRowUpdatedRuntimeException{

		Date startDate = this.shiftPatternLogic.getDay(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 1);
		Date endDate = this.shiftPatternLogic.getDay(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), this.lastDay);

		//店員休日時間から休日設定を取得
		HaUserHolidayTimeDto[] haUserHolidayTimeList = this.holidayTimeDao.selectHaUserHolidayList(
				this.pCompanyCd, this.pOfficeCd, shiftColumns.get(0), startDate, endDate);

		//曜日指定の出退勤日を取得
		HaUserHolidayTimeDto[] haUserWorkWeekList = this.holidayTimeDao.selectHaUserWorkWeekList(
				this.pCompanyCd, this.pOfficeCd, shiftColumns.get(0), startDate, endDate);

		writeResultFile("販促ユーザID[" + shiftColumns.get(0) + "]");

		for(int day = 1; day <= this.lastDay; day++){
			Date date = this.shiftPatternLogic.getDay(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day);
			Integer weekCd = this.shiftPatternLogic.getWeekDayCd(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day);

			if(true == shiftColumns.get(day).isEmpty()){
				//空の場合
				continue;
			}

			if(true == isHolHoliday(date)){
				//該当日付が店舗定休日の場合
        		writeResultFile("定休日が設定されています" + String.format("[%04d/%02d/%02d]",Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day));
				continue;
			}

			if(true == isPastday(date)){
				//該当日付が過去日の場合
        		writeResultFile("過去日のためインポートできません" + String.format("[%04d/%02d/%02d]",Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day));
				continue;
			}

			// 休日曜日指定
			boolean isHolidayWeek = false;
			for(HaUserHolidayTimeDto dtoWeek : haUserHolidayTimeList) {
				if(!checkDbWeek(dtoWeek, date, weekCd)) {
					//該当日付が休日の場合
	        		writeResultFile("特定曜日設定により休日が設定されています" + String.format("[%04d/%02d/%02d]",Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day));
	        		isHolidayWeek = true;
	        		break;
				}
			}
			if(isHolidayWeek) continue;

			boolean isWorkWeek = false;
			for(HaUserHolidayTimeDto dtoWeek : haUserWorkWeekList) {
				if(!checkDbWeek(dtoWeek, date, weekCd)) {
					// 曜日設定されている場合
	        		writeResultFile("特定曜日設定により出勤日が設定されています" + String.format("[%04d/%02d/%02d]",Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day));
	        		isWorkWeek = true;
	        		break;
				}
			}
			if(isWorkWeek) continue;

			// 休日判定
			String strDate = GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD);
			HaUserHolidayTimeDto dtoDeleteHoliday = null;
			for(HaUserHolidayTimeDto dto : haUserHolidayTimeList) {
				// 日付指定
				if (dto.getHuhDayWeekFlg()) {
					if(GrDate.timestampToStr(dto.getHuhDay(), ShiftPatternLogic.FORMAT_YYYYMMDD).equals(
							strDate)){
						dtoDeleteHoliday = dto;
						break;
					}
				}
			}
			if(null != dtoDeleteHoliday){
				if(!HmConst.IMPORT_TYPE_OVERWRITE.equals(this.pImpType)){
					//同一データが登録済み場合
					writeResultFile("休日設定がされています。" + String.format("[%04d/%02d/%02d]",Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day));
					continue;
				}
			}

			// シフト設定判定
			HaUserHolidayTimeDto dtoDeleteWorkday= null;
			for(HaUserHolidayTimeDto dto : haUserWorkWeekList) {
				// 日付指定
				if (dto.getHuhDayWeekFlg()) {
					if(GrDate.timestampToStr(dto.getHuhDay(), ShiftPatternLogic.FORMAT_YYYYMMDD).equals(
							strDate)){
						dtoDeleteWorkday = dto;
						break;
					}
				}
			}
			if(null != dtoDeleteWorkday){
				if(!HmConst.IMPORT_TYPE_OVERWRITE.equals(this.pImpType)){
					//同一データが登録済み場合
					writeResultFile("出勤日が設定がされています。" + String.format("[%04d/%02d/%02d]",Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day));
					continue;
				}
			}

			HaUserHolidayTimeDto haUserHolidayTimeDto = new HaUserHolidayTimeDto();
			if(0 == shiftColumns.get(day).compareTo("休日")){
				//「休日」の場合

				if(null != dtoDeleteWorkday){
					//休日設定がされていて、上書きの場合
	        		writeResultFile("出勤日が設定がされています。新しいシフトに上書きされます。" + String.format("[%04d/%02d/%02d]",Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day));
	        		// 設定を削除
	        		this.holidayTimeDao.delete(dtoDeleteWorkday);
				}

				if(null != dtoDeleteHoliday) continue;

				//シフトパターンを登録
				haUserHolidayTimeDto.setCompanyCd(this.pCompanyCd);						//会社コード
				haUserHolidayTimeDto.setHuhOfficeCd(this.pOfficeCd);					//オフィスコード
				haUserHolidayTimeDto.setHuhUserId(shiftColumns.get(0));					//販促ユーザID
				haUserHolidayTimeDto.setHuhHolidayFlg(true);							//休日区分
				haUserHolidayTimeDto.setHuhDayWeekFlg(true);							//日付区分
				haUserHolidayTimeDto.setHuhDay(GrDate.dateToTimestamp(date));			//日付
				haUserHolidayTimeDto.setHuhEveryWeekFlg(false);							//毎週フラグ
				haUserHolidayTimeDto.setHuhFirstWeekFlg(false);							//第1フラグ
				haUserHolidayTimeDto.setHuhSecondWeekFlg(false);						//第2フラグ
				haUserHolidayTimeDto.setHuhThirdWeekFlg(false);							//第3フラグ
				haUserHolidayTimeDto.setHuhFourthWeekFlg(false);						//第4フラグ
				haUserHolidayTimeDto.setHuhFifthWeekFlg(false);							//第5フラグ
				haUserHolidayTimeDto.setHuhWeekCd("0");									//曜日コード(日曜:1～土曜:7）
				haUserHolidayTimeDto.setHuhWorkStartTime(null);							//出勤時間
				haUserHolidayTimeDto.setHuhWorkEndTime(null);							//退勤時間
				haUserHolidayTimeDto.setHuhReservationImpossibleFirstFlg(false);		//予約不可1フラグ
				haUserHolidayTimeDto.setHuhReservationImpossibleFirstStartTime(null);	//予約不可1開始時間
				haUserHolidayTimeDto.setHuhReservationImpossibleFirstEndTime(null);		//予約不可1終了時間
				haUserHolidayTimeDto.setHuhReservationImpossibleSecondFlg(false);		//予約不可2フラグ
				haUserHolidayTimeDto.setHuhReservationImpossibleSecondStartTime(null);	//予約不可2開始時間
				haUserHolidayTimeDto.setHuhReservationImpossibleSecondEndTime(null);	//予約不可2終了時間
				haUserHolidayTimeDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);			//登録ユーザ
				haUserHolidayTimeDto.setRegDate(GrDate.getSysTimestamp());				//登録日付
				haUserHolidayTimeDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);			//更新ユーザ
				haUserHolidayTimeDto.setUpdDate(GrDate.getSysTimestamp());				//更新日付
				haUserHolidayTimeDto.setSyncKeyDate(GrDate.getSysTimestamp());			//同期日時
				haUserHolidayTimeDto.setSyncKbn("0");									//同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
				haUserHolidayTimeDto.setHuhRestStartTime(null);							//休憩開始時間
				haUserHolidayTimeDto.setHuhRestStartTimeNextDayFlg(false);				//休憩開始時間 翌日フラグ
				haUserHolidayTimeDto.setHuhRestEndTime(null);							//休憩終了時間
				haUserHolidayTimeDto.setHuhRestEndTimeNextDayFlg(false);				//休憩終了時間 翌日フラグ
				haUserHolidayTimeDto.setHuhRestStartTime2(null);						//休憩2開始時間
				haUserHolidayTimeDto.setHuhRestStartTime2nextDayFlag(false);			//休憩2開始時間 翌日フラグ
				haUserHolidayTimeDto.setHuhRestEndTime2(null);							//休憩終了2時間
				haUserHolidayTimeDto.setHuhRestEndTime2nextDayFlag(false);				//休憩終了2時間 翌日フラグ
				haUserHolidayTimeDto.setHuhRestStartTime3(null);						//休憩3開始時間
				haUserHolidayTimeDto.setHuhRestStartTime3nextDayFlag(false);			//休憩3開始時間 翌日フラグ
				haUserHolidayTimeDto.setHuhRestEndTime3(null);							//休憩終了3時間
				haUserHolidayTimeDto.setHuhRestEndTime3nextDayFlag(false);				//休憩終了時間 翌日フラグ
				haUserHolidayTimeDto.setHuhOtherStartTime(null);						//折衝・その他開始時間
				haUserHolidayTimeDto.setHuhOtherStartTimeNextDayFlg(false);				//折衝・その他開始時間 翌日フラグ
				haUserHolidayTimeDto.setHuhOtherEndTime(null);							//折衝・その他終了時間
				haUserHolidayTimeDto.setHuhOtherEndTimeNextDayFlg(false);				//折衝・その他終了時間 翌日フラグ

				HaUserHolidayTimeDto existDto =
					this.holidayTimeDao.selectById(
							haUserHolidayTimeDto.getCompanyCd()
							, haUserHolidayTimeDto.getHuhOfficeCd()
							, haUserHolidayTimeDto.getHuhUserId()
							, haUserHolidayTimeDto.getHuhHolidayFlg()
							, haUserHolidayTimeDto.getHuhDayWeekFlg()
							, haUserHolidayTimeDto.getHuhDay()
							, haUserHolidayTimeDto.getHuhWeekCd());

				if(HmConst.GOODS_IMPORTTYPE_NOTOVERWRITE.equals(this.pImpType)) {
					if(null != existDto) continue;
					else {
						//店員休日時間テーブルに登録
						this.holidayTimeDao.insert(haUserHolidayTimeDto);
					}
				} else {
					if(null != existDto) {
						//店員休日時間テーブルに更新
						this.holidayTimeDao.update(haUserHolidayTimeDto);
					} else {
						//店員休日時間テーブルに登録
						this.holidayTimeDao.insert(haUserHolidayTimeDto);
					}
				}

			} else if(true != shiftColumns.get(day).isEmpty()){
				//パターン名が入力されている場合

				//会社コード、パターン名称からパターンコードを取得
				ShiftPatternDto spDto = this.shiftPatternDao.selectByShiftPatternName(this.pCompanyCd, shiftColumns.get(day));

				if(null == spDto){
					//パターンコードがない場合
	        		writeResultFile("シフトパターンが登録されていません" + String.format("[%04d/%02d/%02d]",Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day));
					continue;
				}

				if(null != dtoDeleteHoliday){
					//休日設定がされていて、上書きの場合
	        		writeResultFile("休日設定がされています。新しいシフトに上書きされます。" + String.format("[%04d/%02d/%02d]",Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day));
	        		// 設定を削除
	        		this.holidayTimeDao.delete(dtoDeleteHoliday);
				}

				//シフトパターンを更新
				haUserHolidayTimeDto.setCompanyCd(this.pCompanyCd);						//会社コード
				haUserHolidayTimeDto.setHuhOfficeCd(this.pOfficeCd);					//オフィスコード
				haUserHolidayTimeDto.setHuhUserId(shiftColumns.get(0));					//販促ユーザID
				haUserHolidayTimeDto.setHuhHolidayFlg(false);							//休日区分
				haUserHolidayTimeDto.setHuhDayWeekFlg(true);							//日付区分
				haUserHolidayTimeDto.setHuhDay(GrDate.dateToTimestamp(date));			//日付
				haUserHolidayTimeDto.setHuhEveryWeekFlg(false);							//毎週フラグ
				haUserHolidayTimeDto.setHuhFirstWeekFlg(false);							//第1フラグ
				haUserHolidayTimeDto.setHuhSecondWeekFlg(false);						//第2フラグ
				haUserHolidayTimeDto.setHuhThirdWeekFlg(false);							//第3フラグ
				haUserHolidayTimeDto.setHuhFourthWeekFlg(false);						//第4フラグ
				haUserHolidayTimeDto.setHuhFifthWeekFlg(false);							//第5フラグ
				haUserHolidayTimeDto.setHuhWeekCd("0");									//曜日コード(日曜:1～土曜:7）
				haUserHolidayTimeDto.setHuhWorkStartTime(spDto.getWork_start_time());	//出勤時間
				haUserHolidayTimeDto.setHuhWorkEndTime(spDto.getWork_end_time());		//退勤時間
				haUserHolidayTimeDto.setHuhReservationImpossibleFirstFlg( spDto.getImpossible_first_start_time() != null ? true : false );
																						//予約不可1フラグ
				haUserHolidayTimeDto.setHuhReservationImpossibleFirstStartTime(spDto.getImpossible_first_start_time());
																						//予約不可1開始時間
				haUserHolidayTimeDto.setHuhReservationImpossibleFirstEndTime(spDto.getImpossible_first_end_time());
																						//予約不可1終了時間
				haUserHolidayTimeDto.setHuhReservationImpossibleSecondFlg( spDto.getImpossible_second_start_time() != null ? true : false );
																						//予約不可2フラグ
				haUserHolidayTimeDto.setHuhReservationImpossibleSecondStartTime(spDto.getImpossible_second_start_time());
																						//予約不可2開始時間
				haUserHolidayTimeDto.setHuhReservationImpossibleSecondEndTime(spDto.getImpossible_second_end_time());
																						//予約不可2終了時間
				haUserHolidayTimeDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);			//登録ユーザ
				haUserHolidayTimeDto.setRegDate(GrDate.getSysTimestamp());				//登録日付
				haUserHolidayTimeDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);			//更新ユーザ
				haUserHolidayTimeDto.setUpdDate(GrDate.getSysTimestamp());				//更新日付
				haUserHolidayTimeDto.setSyncKeyDate(GrDate.getSysTimestamp());			//同期日時
				haUserHolidayTimeDto.setSyncKbn("0");									//同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
				haUserHolidayTimeDto.setHuhRestStartTime(spDto.getRest_start_time());	//休憩開始時間
				haUserHolidayTimeDto.setHuhRestStartTimeNextDayFlg(false);				//休憩開始時間 翌日フラグ
				haUserHolidayTimeDto.setHuhRestEndTime(spDto.getRest_end_time());		//休憩終了時間
				haUserHolidayTimeDto.setHuhRestEndTimeNextDayFlg(false);				//休憩終了時間 翌日フラグ
				haUserHolidayTimeDto.setHuhRestStartTime2(spDto.getRest_start_time2());	//休憩2開始時間
				haUserHolidayTimeDto.setHuhRestStartTime2nextDayFlag(false);			//休憩2開始時間 翌日フラグ
				haUserHolidayTimeDto.setHuhRestEndTime2(spDto.getRest_end_time2());		//休憩終了2時間
				haUserHolidayTimeDto.setHuhRestEndTime2nextDayFlag(false);				//休憩終了2時間 翌日フラグ
				haUserHolidayTimeDto.setHuhRestStartTime3(spDto.getRest_start_time3());	//休憩3開始時間
				haUserHolidayTimeDto.setHuhRestStartTime3nextDayFlag(false);			//休憩3開始時間 翌日フラグ
				haUserHolidayTimeDto.setHuhRestEndTime3(spDto.getRest_end_time3());		//休憩終了3時間
				haUserHolidayTimeDto.setHuhRestEndTime3nextDayFlag(false);				//休憩終了3時間 翌日フラグ
				haUserHolidayTimeDto.setHuhOtherStartTime(spDto.getOther_start_time());	//折衝・その他開始時間
				haUserHolidayTimeDto.setHuhOtherStartTimeNextDayFlg(false);				//折衝・その他開始時間 翌日フラグ
				haUserHolidayTimeDto.setHuhOtherEndTime(spDto.getOther_end_time());		//折衝・その他終了時間
				haUserHolidayTimeDto.setHuhOtherEndTimeNextDayFlg(false);				//折衝・その他終了時間 翌日フラグ
				haUserHolidayTimeDto.setShiftPatternCd(spDto.getShift_pattern_cd());	//シフトパターンコード

				HaUserHolidayTimeDto existDto =
					this.holidayTimeDao.selectById(
							haUserHolidayTimeDto.getCompanyCd()
							, haUserHolidayTimeDto.getHuhOfficeCd()
							, haUserHolidayTimeDto.getHuhUserId()
							, haUserHolidayTimeDto.getHuhHolidayFlg()
							, haUserHolidayTimeDto.getHuhDayWeekFlg()
							, haUserHolidayTimeDto.getHuhDay()
							, haUserHolidayTimeDto.getHuhWeekCd());

				if(null == existDto){

					//店員休日時間テーブルに登録
					this.holidayTimeDao.insert(haUserHolidayTimeDto);

				} else {
					if(HmConst.IMPORT_TYPE_OVERWRITE.equals(this.pImpType)){
						//インポート区分が「上書き」の場合は更新。

						//店員休日時間テーブルに登録
						this.holidayTimeDao.update(haUserHolidayTimeDto);

					}else{

						//同一データが登録済み場合
		        		writeResultFile("出勤日が設定されています" + String.format("[%04d/%02d/%02d]",Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day));
						continue;
					}
				}
			}
		}
	}

	/**
	 * 定休日、店休日の判定
	 * @param day
	 * @return true/false
	 */
	private boolean isHolHoliday(Date day){
		boolean flg = false;

		for(HolidayDto dto : teikyuTenkyubiList){
			if(day.equals(dto.getHolHoliday())){
				flg = true;
				break;
			}
		}
		return flg;
	}

	/**
	 * 過去日の判定
	 * @param day
	 * @return true/false
	 */
	private boolean isPastday(Date day){
		boolean flg = false;

		if(1 == this.today.compareTo(day)){
			//引数のほうが過去の場合
			flg = true;
		}

		return flg;
	}

	/**
	 * 追加しようとするデータが既存曜日レコードに存在するかチェックする
	 * @param dto
	 * @return
	 */
	private boolean checkDbWeek(HaUserHolidayTimeDto dto, Date date, Integer weekCd) {
		String strDate = GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD);

		// huh_dayからhuh_end_dayの範囲に含まれない場合はチェックをスキップ
		if (GrDate.timestampToStr(dto.getHuhDay(), ShiftPatternLogic.FORMAT_YYYYMMDD).compareTo(strDate) > 0) {
			return true;
		}
		if (dto.getHuhEndDay() != null) {
			if (GrDate.timestampToStr(dto.getHuhEndDay(), ShiftPatternLogic.FORMAT_YYYYMMDD).compareTo(strDate) < 0) {
				return true;
			}
		}
		// DBレコードが曜日指定
		if (Integer.parseInt(dto.getHuhWeekCd()) == weekCd) {
			// 曜日コードが同一
			if (dto.getHuhEveryWeekFlg()) {
				// 毎週
				return false;
			} else {
				if (dto.getHuhFirstWeekFlg()) {
					if(strDate.equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 1, weekCd))){
						// 第1曜日
						return false;
					}
				}
				if (dto.getHuhSecondWeekFlg()) {
					if(strDate.equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 2, weekCd))){
						// 第2曜日
						return false;
					}
				}
				if (dto.getHuhThirdWeekFlg()) {
					if(strDate.equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 3, weekCd))){
						// 第3曜日
						return false;
					}
				}
				if (dto.getHuhFourthWeekFlg()) {
					if(strDate.equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 4, weekCd))){
						// 第4曜日
						return false;
					}
				}
				if (dto.getHuhFifthWeekFlg()) {
					if(strDate.equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 5, weekCd))){
						// 第5曜日
						return false;
					}
				}
			}
		}
		return true;
	}

	/**
	 * 進捗更新（インポート済み件数、エラー件数、進捗(%)）
	 * ※トランザクション
	 */
	public void updImportProgress(final int allcnt, final int endcnt, final int errcnt) {

    	this.shiftPatternTransitionDao.updateImportCnt(this.pCompanyCd, new Integer(endcnt), HmConst.BATCH_SYSTEM_USERID);
    	this.shiftPatternTransitionDao.updateImportErrcnt(this.pCompanyCd, new Integer(errcnt), HmConst.BATCH_SYSTEM_USERID);

		int per = 0;	//進捗(%)
    	if(0 != allcnt || 0 != (endcnt + errcnt) ){
    		//計算用に変換
    		BigDecimal bTotalCnt = new BigDecimal(allcnt);
    		BigDecimal bTotalImportEndCnt = new BigDecimal(endcnt + errcnt);

    		BigDecimal bPer = ((bTotalImportEndCnt.multiply(new BigDecimal(100))).divide(bTotalCnt, BigDecimal.ROUND_HALF_UP));	//四捨五入
    		per = bPer.intValue();
    		if(100 == per){
    			per = 99;	//このタイミングでは100%にしない。ステータスを処理済みに更新するのと同じタイミングで100%にする。
    		}
    	}
    	this.shiftPatternTransitionDao.updateImportPercent(this.pCompanyCd, per, HmConst.BATCH_SYSTEM_USERID);

		return;
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){

		//インポートステータスの更新
		if(this.exceptionFlg || this.importErrFlg){
			//[処理エラー]に更新
			this.shiftPatternTransitionDao.updateImportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_ERR, HmConst.BATCH_SYSTEM_USERID);
		}else if(this.cancelFlg){
			//[処理キャンセル]に更新
			this.shiftPatternTransitionDao.updateImportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_CANCEL, HmConst.BATCH_SYSTEM_USERID);
		}else{
			//[処理済み]に更新
			this.shiftPatternTransitionDao.updateImportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_END, HmConst.BATCH_SYSTEM_USERID);
		}
		//進捗を100%に更新
		this.shiftPatternTransitionDao.updateImportPercent(this.pCompanyCd, 100, HmConst.BATCH_SYSTEM_USERID);
		//インポート日時を更新
		this.shiftPatternTransitionDao.updateImportDatetime(this.pCompanyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID);

		clog.info("[endProc]シフトパターンインポートタスク終了処理完了[会社CD:" + this.pCompanyCd + "]" );

		return;
	}

	/**
	 * 処理結果ファイルの書き込み
	 * @throws IOException
	 * @throws FileNotFoundException
	 * @throws UnsupportedEncodingException
	 */
	private void writeResultFile(final String text) throws IOException{

		if(null == this.resultWriter){
			if(!GrFile.isExistFile( this.shiftPatternLogic.getImportResultFilePath(this.pCompanyCd)) ){
				//ディレクトリ生成
				GrFile.makeDirectory( this.getImportResultDirectoryPath(this.pCompanyCd) );
				//空ファイル生成
				GrFile.createFile( this.shiftPatternLogic.getImportResultFilePath(this.pCompanyCd) );
			}

			this.resultWriter = GrFile.getBufferedWriter( this.shiftPatternLogic.getImportResultFilePath(this.pCompanyCd), "UTF-8", true );
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}

	/**
	 * シフトパターンインポート処理結果ファイルパスの取得
	 * @throws IOException
	 */
	public String getImportResultDirectoryPath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.SHIFT_FOLDER_NAME + File.separator +
			HmConst.GOODS_IMPORT_FOLDER_NAME + File.separator ;

		return ret;
	}

	public void setShiftPatternLogic(ShiftPatternLogic shiftPatternLogic) {
		this.shiftPatternLogic = shiftPatternLogic;
	}

	public void setHmCommonLogic(HmCommonLogic hmCommonLogic) {
		this.hmCommonLogic = hmCommonLogic;
	}

	public void setHolidayDao(HolidayDao holidayDao) {
		this.holidayDao = holidayDao;
	}

	public void setHolidayTimeDao(HaUserHolidayTimeDao holidayTimeDao) {
		this.holidayTimeDao = holidayTimeDao;
	}

}