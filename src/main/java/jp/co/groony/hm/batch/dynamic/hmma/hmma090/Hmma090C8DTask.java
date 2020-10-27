package jp.co.groony.hm.batch.dynamic.hmma.hmma090;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.ShiftPatternTransitionDto;
import jp.co.groony.hm.logic.ShiftPatternLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;


/**
 * シフトパターンエクスポートタスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 *
 * @author ube
*/
public class Hmma090C8DTask extends HmDTask{

	//子クラス用のロガー
	private static Logger clog = Logger.getLogger(Hmma090C8DTask.class);

	//処理結果ファイルのライター
	private BufferedWriter resultWriter;

	//キャンセル有無
	private boolean cancelFlg;

	//予期しない例外有無
	private boolean exceptionFlg;

	//会社コード（パラメータ）
	private Integer pCompanyCd;

	//オフィスコード（パラメータ）
	private Integer pOfficeCd;

	//年（パラメータ）
	private String pYear;

	//月（パラメータ）
	private String pMonth;

	/**
	 * 販促ユーザTBL DAO
	 *
	 */
	private HansokuUserDao hansokuUserDao;

	/**
	 * 休日TBL DAO
	 *
	 */
	private HolidayDao holidayDao;

	/**
	 * 定員休日時間TBL DAO
	 */
	private HaUserHolidayTimeDao holidayTimeDao;

	/**
	 * シフトパターン共通ロジック
	 */
	private ShiftPatternLogic shiftPatternLogic;

	/**
	 * 定休・店休日リスト
	 */
	private List<HolidayDto> teikyuTenkyubiList;

	/**
	 * 販促ユーザリスト
	 */
	private List<HansokuUserDto> hansokuUserList;

	/**
	 * 月末日
	 */
	private Integer lastDay;


	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma090C8DTask(String name) {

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
	public boolean executeTask() throws Exception{

		clog.info("[executeTask]シフトパターンエクスポートタスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;

		//カウンタ
		int allcnt = 0;			//エクスポート予定件数
		int endcnt = 0;			//トータルエクスポート済み件数

		CSVWriter csvWriter = null;
		try{
			if(this.initProc()){	//タスク初期処理

				//店舗に所属している担当者のリストを取得
				hansokuUserList = this.hansokuUserDao.selectPosTermTantouOrderDsp(this.pCompanyCd, this.pOfficeCd, null);

				//店舗の定休日を取得
				teikyuTenkyubiList = this.holidayDao.selectAllNotCancelHolidayList(this.pCompanyCd, this.pOfficeCd);

				allcnt = hansokuUserList.size();
				writeResultFile("エクスポート予定件数 = " + allcnt + "件");
				this.shiftPatternLogic.shiftPatternTransitionDao.updateExportAllcnt(this.pCompanyCd, new Integer(allcnt), HmConst.BATCH_SYSTEM_USERID);

				//エクスポートファイルを削除
				GrFile.del(this.shiftPatternLogic.getExportFilePath(this.pCompanyCd));

				//エクスポートCSVファイルライターの生成
				csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(this.shiftPatternLogic.getExportFilePath(this.pCompanyCd)), "windows-31J"), ',',CSVWriter.NO_QUOTE_CHARACTER, CSVWriter.NO_QUOTE_CHARACTER);

				// 月末日を取得
				Calendar calendar = Calendar.getInstance();
				calendar.set(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth) -1, 1);
				lastDay = calendar.getActualMaximum(Calendar.DATE);

				//ヘッダを出力
				List<String> headerLine = new ArrayList<String>();	//1行

				headerLine.add("スタッフ名");

				for(int day = 1; day <= lastDay; day++){
					headerLine.add(String.format("%d日", day));
				}

				csvWriter.writeNext((String[])headerLine.toArray(new String[0]));

				//////////////////////////////////////////////////////////////
				// エクスポートループ
				//////////////////////////////////////////////////////////////
				for(HansokuUserDto huDto : (List<HansokuUserDto>) hansokuUserList){
					//担当者のリスト分繰り返す

					//CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
					List<String> tmpLine = setShiftLine(huDto);

					//CSV出力
					csvWriter.writeNext((String[])tmpLine.toArray(new String[0]));

					endcnt += 1;

					if((0 != endcnt && 0 == endcnt%100) || (allcnt == endcnt) ){
						//エクスポート進捗を更新
						this.updExportProgress(allcnt, endcnt);
						writeResultFile("エクスポート中 ： " + endcnt + "件完了");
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

			if(this.exceptionFlg){
				writeResultFile("シフトパターンエクスポート処理完了（予期しない例外）");
				clog.error("[executeTask]シフトパターンエクスポートタスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				writeResultFile("シフトパターンエクスポート処理完了（キャンセル）");
				clog.warn("[executeTask]シフトパターンエクスポートタスクを終了します。（キャンセル）-------------------------------");
			}else{
				writeResultFile("シフトパターンエクスポート処理完了（正常）");
				clog.info("[executeTask]シフトパターンエクスポートタスクを終了します。（正常）-------------------------------------");
			}

			if(null != csvWriter){
				csvWriter.close();	//エクスポートCSVファイルのクローズ
			}
			if(null != this.resultWriter){
				this.resultWriter.close();	//処理結果ファイルのクローズ
			}

		}

		return true;
	}

	/**
	 * シフト行設定
	 * @param huDto
	 * @return
	 */
	private List<String> setShiftLine(HansokuUserDto huDto){
		List<String> shiftLine = new ArrayList<String>();

		//1列目に担当者の名称
		shiftLine.add(huDto.getHaUserName());

		//2列目以降、日にちに該当するデータを出力
		for(int day = 1; day <= lastDay; day++){
			Date date = this.shiftPatternLogic.getDay(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day);
			Integer weekCd = this.shiftPatternLogic.getWeekDayCd(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), day);
			String addLine = "";

			if(true == this.isHolHoliday(date)){
				//店舗定休日の場合
				shiftLine.add(this.setLineHolKoliday());
				continue;
			}

			HaUserHolidayTimeDto[] userHolidayDtoRecs = this.holidayTimeDao.selectByUserId(
					this.pCompanyCd, this.pOfficeCd, huDto.getHaUserId());
			for(int i = 0; i < userHolidayDtoRecs.length; i++){
				HaUserHolidayTimeDto rec = userHolidayDtoRecs[i];

				String strDay = GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD);
				String strHuhDay = GrDate.dateToStr(rec.getHuhDay(), ShiftPatternLogic.FORMAT_YYYYMMDD);
				String strHuhEndDay = GrDate.dateToStr(rec.getHuhEndDay(), ShiftPatternLogic.FORMAT_YYYYMMDD);

				if(rec.getHuhHolidayFlg()){
					//休日レコードの場合
					if(rec.getHuhDayWeekFlg()){
						//日付指定の場合
						if(GrDate.timestampToStr(rec.getHuhDay(), ShiftPatternLogic.FORMAT_YYYYMMDD).equals(
								GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD))){
							//一致する日付がある場合
							addLine = this.setLineHuhHoliday();
							break;
						}
					} else {
						//曜日指定の場合
						if(Integer.parseInt(rec.getHuhWeekCd()) == weekCd){
							if(rec.getHuhEveryWeekFlg()){
								if(!(strDay.compareTo(strHuhDay) >= 0)) continue;
								// 開始期間から最終期間内であれば処理
								if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;
								// 曜日コードと一致する場合
								addLine = this.setLineHuhHoliday();
								break;
							} else {
								if(rec.getHuhFirstWeekFlg()){
									if(GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD).equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 1, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay ||strDay.compareTo(strHuhEndDay) <= 0)) continue;

										//出力日付が第１週で曜日コードと一致する場合
										addLine = this.setLineHuhHoliday();
										break;
									}
								}
								if(rec.getHuhSecondWeekFlg()){
									if(GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD).equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 2, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay ||strDay.compareTo(strHuhEndDay) <= 0)) continue;
										//出力日付が第２週で曜日コードと一致する場合
										addLine = this.setLineHuhHoliday();
										break;
									}
								}
								if(rec.getHuhThirdWeekFlg()){
									if(GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD).equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 3, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay ||strDay.compareTo(strHuhEndDay) <= 0)) continue;
										//出力日付が第３週で曜日コードと一致する場合
										addLine = this.setLineHuhHoliday();
										break;
									}
								}
								if(rec.getHuhFourthWeekFlg()){
									if(GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD).equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 4, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay ||strDay.compareTo(strHuhEndDay) <= 0)) continue;
										//出力日付が第４週で曜日コードと一致する場合
										addLine = this.setLineHuhHoliday();
										break;
									}
								}
								if(rec.getHuhFifthWeekFlg()){
									if(GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD).equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 5, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay ||strDay.compareTo(strHuhEndDay) <= 0)) continue;

										//出力日付が第５週で曜日コードと一致する場合
										addLine = this.setLineHuhHoliday();
										break;
									}
								}
							}
						}
					}
				} else {
					//勤務時間レコードの場合
					if(rec.getHuhDayWeekFlg()){
						//日付指定の場合
						if (GrDate.timestampToStr(rec.getHuhDay(), ShiftPatternLogic.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD))) {
							//一致する日付がある場合
							addLine = this.setLineWorkday(rec);
							break;
						}
					} else {
						//曜日指定の場合
						if(Integer.parseInt(rec.getHuhWeekCd()) == weekCd){
							//曜日が一致
							if(rec.getHuhEveryWeekFlg()){
								if(!(strDay.compareTo(strHuhDay) >= 0)) continue;
								// 開始期間から最終期間内であれば処理
								if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;

								//出力日付が曜日コードと一致する場合
								addLine = this.setLineWorkday(rec);
								break;
							} else {
								if(rec.getHuhFirstWeekFlg()){
									//第1フラグ
									if(GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD).equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 1, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay ||strDay.compareTo(strHuhEndDay) <= 0)) continue;
										//出力日付が第１週で曜日コードと一致する場合
										addLine = this.setLineWorkday(rec);
										break;
									}
								}
								if(rec.getHuhSecondWeekFlg()){
									//第2フラグ
									if(GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD).equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 2, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay ||strDay.compareTo(strHuhEndDay) <= 0)) continue;
										//出力日付が第２週で曜日コードと一致する場合
										addLine = this.setLineWorkday(rec);
										break;
									}
								}
								if(rec.getHuhThirdWeekFlg()){
									//第3フラグ
									if(GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD).equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 3, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay ||strDay.compareTo(strHuhEndDay) <= 0)) continue;
										//出力日付が第３週で曜日コードと一致する場合
										addLine = this.setLineWorkday(rec);
										break;
									}
								}
								if(rec.getHuhFourthWeekFlg()){
									//第4フラグ
									if(GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD).equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 4, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay ||strDay.compareTo(strHuhEndDay) <= 0)) continue;
										//出力日付が第４週で曜日コードと一致する場合
										addLine = this.setLineWorkday(rec);
										break;
									}
								}
								if(rec.getHuhFifthWeekFlg()){
									//第5フラグ
									if(GrDate.dateToStr(date, ShiftPatternLogic.FORMAT_YYYYMMDD).equals(this.shiftPatternLogic.getWeekInMonth(Integer.parseInt(this.pYear), Integer.parseInt(this.pMonth), 5, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay ||strDay.compareTo(strHuhEndDay) <= 0)) continue;

										//出力日付が第５週で曜日コードと一致する場合
										addLine = this.setLineWorkday(rec);
										break;
									}
								}
							}
						}
					}
				}
			}
			//データ追加
			shiftLine.add(addLine);
		}
		return shiftLine;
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
	 * 定休日出力
	 * @return
	 */
	private String setLineHolKoliday(){
		return "定休日";
	}

	/**
	 * 休日出力
	 * @return
	 */
	private String setLineHuhHoliday(){
		return "休日";
	}

	/**
	 * 出勤出力
	 * @param dto
	 * @return
	 */
	private String setLineWorkday(HaUserHolidayTimeDto dto){
		String tmpLine = "";
		if(null != dto.getShiftPatternNm()){
			// パターンコードを持つ場合、出力内容の前にパターン名を出力
			tmpLine += String.format("%s\n",
					dto.getShiftPatternNm());
		}
		// 出勤時間と退勤時間を「出勤時間 HH:mm～HH:mm」の形式で出力
		tmpLine += String.format("出勤時間\n%s～%s",
				GrDate.timestampToStr(dto.getHuhWorkStartTime(), ShiftPatternLogic.FORMAT_HHMM),
				GrDate.timestampToStr(dto.getHuhWorkEndTime(), ShiftPatternLogic.FORMAT_HHMM));
		if(dto.getHuhReservationImpossibleFirstFlg()){
			// 予約不可１フラグがONの場合、　予約不可時間１を「予約不可 HH:mm～HH:mm]の形式で出力
			tmpLine += String.format("\n予約不可\n%s～%s",
					GrDate.timestampToStr(dto.getHuhReservationImpossibleFirstStartTime(), ShiftPatternLogic.FORMAT_HHMM),
					GrDate.timestampToStr(dto.getHuhReservationImpossibleFirstEndTime(), ShiftPatternLogic.FORMAT_HHMM));
		}
		if(dto.getHuhReservationImpossibleSecondFlg()){
			// 予約不可２フラグがONの場合、　予約不可時間２を「予約不可 HH:mm～HH:mm]の形式で出力
			tmpLine += String.format("\n予約不可\n%s～%s",
					GrDate.timestampToStr(dto.getHuhReservationImpossibleSecondStartTime(), ShiftPatternLogic.FORMAT_HHMM),
					GrDate.timestampToStr(dto.getHuhReservationImpossibleSecondEndTime(), ShiftPatternLogic.FORMAT_HHMM));
		}
		return "\"" + tmpLine + "\"";
	}

	/**
	 * 処理結果ファイルの書き込み
	 * @throws IOException
	 * @throws FileNotFoundException
	 * @throws UnsupportedEncodingException
	 */
	private void writeResultFile(final String text) throws IOException{

		if(null == this.resultWriter){
			if(!GrFile.isExistFile( this.shiftPatternLogic.getExportResultFilePath(this.pCompanyCd) )){
				//ディレクトリ生成
				GrFile.makeDirectory( this.getExportResultDirectoryPath(this.pCompanyCd) );
				//空ファイル生成
				GrFile.createFile( this.shiftPatternLogic.getExportResultFilePath(this.pCompanyCd));
			}

			this.resultWriter = GrFile.getBufferedWriter( this.shiftPatternLogic.getExportResultFilePath(this.pCompanyCd), "UTF-8", true );
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}

	/**
	 * シフトパターンエクスポート処理結果ディレクトリーパスの取得
	 * @throws IOException
	 */
	public String getExportResultDirectoryPath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.SHIFT_FOLDER_NAME + File.separator +
			HmConst.GOODS_EXPORT_FOLDER_NAME + File.separator ;

		return ret;
	}

	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 *		true : 正常
	 *		false : タスクキャンセル（のため）
	 * @throws IOException
	 */
	public boolean initProc() throws IOException{

		//タスクパラメータ１の会社コードを設定
		this.pCompanyCd = this.getDtParamInteger(1);

		//タスクパラメータ２のオフィスコードを設定
		this.pOfficeCd = this.getDtParamInteger(2);

		//タスクパラメータ３の年を設定
		this.pYear = this.getDtParamString(3);

		//タスクパラメータ４の月を設定
		this.pMonth = this.getDtParamString(4);

		writeResultFile("シフトパターンエクスポート処理開始");

		//シフトパターン移行管理レコードの取得
		ShiftPatternTransitionDto sptDto = this.shiftPatternLogic.shiftPatternTransitionDao.selectById(this.pCompanyCd);

		//エクスポートステータスの更新
		if(HmConst.GOODS_IMPEXP_STS_INDICATE.equals(sptDto.getSptExportStatus())){
			//[処理指示]　→　[処理中]に更新
			this.shiftPatternLogic.shiftPatternTransitionDao.updateExportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_IN, HmConst.BATCH_SYSTEM_USERID);
		}else{
			//[処理指示]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]エクスポートステータス不正[" + sptDto.getSptExportStatus() + "]");
			return false;
		}

		clog.info("[initProc]シフトパターンエクスポートタスク初期処理完了[会社CD=" + this.pCompanyCd + "]" );

		return true;
	}

	/**
	 * 進捗更新（エクスポート済み件数、進捗(%)）
	 * ※トランザクション
	 */
	public void updExportProgress(final int allcnt, final int endcnt) {

		int per = 0;	//進捗(%)
		if(0 != allcnt || 0 != endcnt){
			//計算用に変換
			BigDecimal bTotalCnt = new BigDecimal(allcnt);
			BigDecimal bTotalExportEndCnt = new BigDecimal(endcnt);

			BigDecimal bPer = ((bTotalExportEndCnt.multiply(new BigDecimal(100))).divide(bTotalCnt, BigDecimal.ROUND_HALF_UP));	//四捨五入
			per = bPer.intValue();
			if(100 == per){
				per = 99;	//このタイミングでは100%にしない。ステータスを処理済みに更新するのと同じタイミングで100%にする。
			}
		}

		this.shiftPatternLogic.shiftPatternTransitionDao.updateExportCnt(this.pCompanyCd, new Integer(endcnt), HmConst.BATCH_SYSTEM_USERID);
		this.shiftPatternLogic.shiftPatternTransitionDao.updateExportPercent(this.pCompanyCd, per, HmConst.BATCH_SYSTEM_USERID);

		return;
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){

		//エクスポートステータスの更新
		if(this.exceptionFlg){
			//[処理エラー]に更新
			this.shiftPatternLogic.shiftPatternTransitionDao.updateExportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_ERR, HmConst.BATCH_SYSTEM_USERID);
		}else if(this.cancelFlg){
			//[処理キャンセル]に更新
			this.shiftPatternLogic.shiftPatternTransitionDao.updateExportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_CANCEL, HmConst.BATCH_SYSTEM_USERID);
		}else{
			//[処理済み]に更新
			this.shiftPatternLogic.shiftPatternTransitionDao.updateExportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_END, HmConst.BATCH_SYSTEM_USERID);
		}
		//進捗を100%に更新
		this.shiftPatternLogic.shiftPatternTransitionDao.updateExportPercent(this.pCompanyCd, 100, HmConst.BATCH_SYSTEM_USERID);
		//エクスポート日時を更新
		this.shiftPatternLogic.shiftPatternTransitionDao.updateExportDatetime(this.pCompanyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID);

		clog.info("[endProc]シフトパターンエクスポートタスク終了処理完了[会社CD:" + this.pCompanyCd + "]" );

		return;
	}

	public void setShiftPatternLogic(ShiftPatternLogic shiftPatternLogic) {
		this.shiftPatternLogic = shiftPatternLogic;
	}

	public void setHansokuUserDao(HansokuUserDao hansokuUserDao) {
		this.hansokuUserDao = hansokuUserDao;
	}

	public void setHolidayDao(HolidayDao holidayDao) {
		this.holidayDao = holidayDao;
	}

	public void setHolidayTimeDao(HaUserHolidayTimeDao holidayTimeDao) {
		this.holidayTimeDao = holidayTimeDao;
	}

}