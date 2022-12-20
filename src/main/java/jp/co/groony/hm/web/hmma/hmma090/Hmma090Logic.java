/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AppFunctionCtrlDao;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.CardBrandInfoDao;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.CreditCardReaderTypeDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dao.UserGrpServicePartDao;
import jp.co.groony.hm.dao.UserServicePartDao;
import jp.co.groony.hm.dto.AppFunctionCtrlDto;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.CardBrandInfoDto;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.CreditCardReaderTypeDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.UserGrpServicePartDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.hm.logic.ShiftPatternLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.FacesMessageHelper;

/**
 * マスタメンテ機能 スーパークラス
 *
 * @author T.Anzawa
 *
 */
public class Hmma090Logic extends HmmaLogic {

	/**
	 * 汎用マスタ
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 汎用マスタ（会社単位）DAO
	 */
	public CHanyouMastDao cHanyouMastDao;

	/**
	 * PosシステムDao
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 休日Dao
	 */
	public HolidayDao holidayDao;

	/**
	 * 営業時間Dao
	 */
	public ChangeDateTimeDao changeDateTimeDao;

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 店舗グループマッピングDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 購入サービスTBL DAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 有効機能TBL DAO
	 */
	public AppFunctionCtrlDao appFunctionCtrlDao;

	/**
	 * シフト共通ロジック
	 */
	public ShiftPatternLogic shiftPatternLogic;

	/**
	 * 定員休日時間dao
	 */
	public HaUserHolidayTimeDao holidayTimeDao;

	/**
	 * 日付フォーマット文字列
	 */
	protected static final String FORMAT_YYYYMMDD = "yyyyMMdd";

	/**
	 * バリデーション違反を検出した場合に メッセージを設定するためのヘルパー
	 */
	public transient FacesMessageHelper facesMessageHelper;

	/**
	 * 販促ユーザグループサービス権限TBL DAO
	 */
	public transient UserGrpServicePartDao userGrpServicePartDao;

	/**
	 * ユーザ個別使用サービス権限テーブルDAO
	 */
	public transient UserServicePartDao userServicePartDao;

	/**
	 * クレジットカード決済 Dao
	 */
	public CardBrandInfoDao cardBrandInfoDao;

	/**
	 * クレジックカードリーダー種類Dao
	 */
	public CreditCardReaderTypeDao creditCardReaderTypeDao;

	/**
	 * 予約ページ設定Dao
	 */
	public transient ReservationTextManagementDao reservationTextManagementDao;


	/**
	 * 汎用マスタ（会社単位）リスト取得
	 */
	public List<CHanyouMastDto> selCHanyouMastByHcd(final Integer companyCd, final String hanyouCd) {

		return this.cHanyouMastDao.selectByHanyouCd(companyCd, hanyouCd);
	}

	/**
	 * 汎用マスタ（会社単位）更新
	 */
	public int updCHanyouMast(final CHanyouMastDto chmDto, final HansokuUserDto huDto) {

		// データ設定
		chmDto.setSysInfo(chmDto.getRegUser(), chmDto.getRegDate(), huDto.getHaUserId(), chmDto.getTimestamp());

		int updcnt = this.cHanyouMastDao.update(chmDto);

		return updcnt;
	}

	/**
	 * ポイントシステムマスタ挿入
	 */
	public int updPosSystemManage(final PosSystemManageDto posDto, final CHanyouMastDto chmDto,
			final HansokuUserDto huDto) {

		int updcnt = this.posSystemManageDao.insert(posDto);

		return updcnt;
	}

	/**
	 * エラーチェック
	 *
	 * @param 営業開始時刻(openTime)
	 * @param 営業終了時刻(closeTime)
	 * @param 営業日切替時刻(switchingTime)
	 * @param 曜日名(weekName)
	 * @param 予約可能開始時刻(rsPossibleSta)
	 * @param 予約可能終了時刻(rsPossibleEnd)
	 * @param 稼動率(operatingRate)
	 * @param 午前午後切替時刻(amPmSwitchingTime)
	 * @param 定休日ラジオボタン(teikyuRadio)
	 * @param 定休日特定曜日第1(teikyu1)
	 * @param 定休日特定曜日第2(teikyu2)
	 * @param 定休日特定曜日第3(teikyu3)
	 * @param 定休日特定曜日第4(teikyu4)
	 * @param 定休日特定曜日第5(teikyu5)
	 * @param エクスパンド向けカスタマイズフラグ(customizeExpandFlg)
	 */
	public int validate(Timestamp openTime, Timestamp closeTime, Timestamp switchingTime, String weekName,
			Timestamp rsPossibleSta, Timestamp rsPossibleEnd, Float operatingRate, Timestamp amPmSwitchingTime,
			String teikyuRadio, boolean teikyu1, boolean teikyu2, boolean teikyu3, boolean teikyu4, boolean teikyu5,
			boolean customizeExpandFlg) {

		// エラーカウンタ
		int errCnt = 0;

		// 営業時間のnullチェック
		if (openTime == null || closeTime == null) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(weekName);
			olist.add("営業時間");
			this.facesMessageHelper.addErrorMessage("Eapp0049", olist.toArray());
			errCnt++;
		}

		// 午前午後切替時刻のnullチェック
		if (customizeExpandFlg && amPmSwitchingTime == null) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(weekName);
			olist.add("午前午後切替時刻");
			this.facesMessageHelper.addErrorMessage("Eapp0049", olist.toArray());
			errCnt++;
		}

		// 営業日切替時刻のnullチェック
		if (switchingTime == null) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(weekName);
			olist.add("営業日切替時刻");
			this.facesMessageHelper.addErrorMessage("Eapp0049", olist.toArray());
			errCnt++;
		}

		// 予約可能開始時刻、予約可能終了時刻の片方だけの入力はエラー
		if ((rsPossibleSta != null && rsPossibleEnd == null) || (rsPossibleSta == null && rsPossibleEnd != null)) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(weekName);
			olist.add("予約可能時間");
			this.facesMessageHelper.addErrorMessage("Eapp1918", olist.toArray());
			errCnt++;
		}

		// 午前午後切替時刻が入力されている場合、午前午後切替時刻が営業時間内であることをチェックする
		if (customizeExpandFlg && amPmSwitchingTime != null && !this.isTimeCheck(openTime, closeTime, amPmSwitchingTime)) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(weekName);
			olist.add("午前午後切替時刻");
			olist.add("営業時間");
			this.facesMessageHelper.addErrorMessage("Eapp1920", olist.toArray());
			errCnt++;
		}

		// 予約可能開始時刻、予約可能終了時刻が入力されている場合
		if (rsPossibleSta != null || rsPossibleEnd != null) {
			// 予約可能時間が営業時間内であることをチェックする
			if (!this.isTimeCheck(openTime, closeTime, rsPossibleSta, rsPossibleEnd)) {
				List<Object> olist = new ArrayList<Object>();
				olist.add(weekName);
				olist.add("予約可能時間");
				olist.add("営業時間");
				this.facesMessageHelper.addErrorMessage("Eapp1920", olist.toArray());
				errCnt++;
			}
		}

		if (operatingRate != null) {
			// 稼働率が0.0～1.0の範囲内であるとこをチェックする。
			if (operatingRate < 0F || operatingRate > 1F) {
				List<Object> olist = new ArrayList<Object>();
				olist.add(weekName);
				this.facesMessageHelper.addErrorMessage("Eapp1970", olist.toArray());
				errCnt++;
			}
		} else {
			operatingRate = 1F;
		}

		// 定休日が特定曜日場合、最低1つ以上選択されていること
		if (Hmma090Page.TEIKYU_RADIO_SPECIFICATION.equals(teikyuRadio)) {
			// 全て選択されていない場合
			if (!teikyu1 && !teikyu2 && !teikyu3 && !teikyu4 && !teikyu5) {
				List<Object> olist = new ArrayList<Object>();
				olist.add(weekName);
				this.facesMessageHelper.addErrorMessage("Eapp1921", olist.toArray());
				errCnt++;
			}
		}
		return errCnt;
	}

	/**
	 * 内側時間が外側時間内に収まっているかチェックを行う
	 *
	 * @param 外側開始時間(outStaTime)
	 * @param 外側終了時間(outEndTime)
	 * @param 内側開始時間(inStaTime)
	 * @param 内側終了時間(inEndTime)
	 * @return true:収まっている、false:収まっていない
	 */
	protected boolean isTimeCheck(Timestamp outStaTime, Timestamp outEndTime, Timestamp inStaTime,
			Timestamp inEndTime) {

		Long outStaTimeLong = outStaTime.getTime();
		Long outEndTimeLong = outEndTime.getTime();
		if (outStaTimeLong > outEndTimeLong) {
			outEndTimeLong = GrDate.addDate(outEndTime, 1).getTime();
		}

		Long inStaTimeLong = inStaTime.getTime();
		Long inEndTimeLong = inEndTime.getTime();
		if (inStaTimeLong > inEndTimeLong) {
			inEndTimeLong = GrDate.addDate(inEndTime, 1).getTime();
		}

		// 外側開始時間 <= 内側開始時間 < 内側終了時間 <= 外側終了時間
		if (outStaTimeLong <= inStaTimeLong && inStaTimeLong < inEndTimeLong && inEndTimeLong <= outEndTimeLong) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 時間内(開始時刻～終了時刻)に指定時刻が収まっているかチェックを行う
	 *
	 * @param 開始時刻(outStaTime)
	 * @param 終了時刻(outEndTime)
	 * @param 指定時刻(inTime)
	 * @return true:収まっている、false:収まっていない
	 */
	protected boolean isTimeCheck(Timestamp outStaTime, Timestamp outEndTime, Timestamp inTime) {

		Long outStaTimeLong = outStaTime.getTime();
		Long outEndTimeLong = outEndTime.getTime();
		if (outStaTimeLong > outEndTimeLong) {
			outEndTimeLong = GrDate.addDate(outEndTime, 1).getTime();
		}

		Long inTimeLong = inTime.getTime();

		// 開始時刻 <= 指定時刻 <= 終了時刻
		if (outStaTimeLong <= inTimeLong && inTimeLong <= outEndTimeLong) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 店舗グループ名取得
	 *
	 * @param 店舗グループNO(tenpoGroupNo)
	 * @return 店舗グループ名
	 */
	public String getTenpoGroupName(Integer tenpoGroupNo) {
		if (tenpoGroupNo == null)
			return null;
		return this.tenpoGroupDao.selectById(tenpoGroupNo).getTenpoGroupName();
	}

	/**
	 * 有効機能の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public String[] getAppFunctionCdArray(Integer companyCd) {

		List<AppFunctionCtrlDto> dtoList = appFunctionCtrlDao.selectByCompanyCd(companyCd);
		List<String> list = new ArrayList<String>();

		for (AppFunctionCtrlDto dto : dtoList) {
			list.add(dto.getAppFunctionCd());
		}

		return (String[]) list.toArray(new String[0]);
	}

//	/**
//	 * 店舗グループ機能有無の取得
//	 *
//	 * @param companyCd
//	 * @return
//	 */
//	public boolean groupTenpoDispOn(final Integer companyCd) {
//		String[] customizeTenpogroupCompanyCdList;
//		try {
//			customizeTenpogroupCompanyCdList = this.hmProp.rPropStr(HmConst.HMMA_TENPOGROUP_COMPANY_PROPKEY).split(",");
//			for (String customizeTenpogroupCompanyCd : customizeTenpogroupCompanyCdList) {
//				Integer cCompanyCd = Integer.parseInt(customizeTenpogroupCompanyCd);
//				if (companyCd.equals(cCompanyCd)) {
//					// 店舗グループ機能あり
//					return true;
//				}
//			}
//		} catch (IOException e) {
//			return false;
//		}
//		return false;
//	}
//
	/**
	 * 特定曜日設定の期間から対象日付を外す
	 *
	 * @param companyCd
	 * @param huhOfficeCcd
	 * @param huhUserId
	 * @param 対象日付(targetday)
	 */
	public void breakOffHaUserHolidayTime(Integer companyCd, Integer huhOfficeCcd, String huhUserId,
			Timestamp targetday, String loginUser) {

		Calendar cl = Calendar.getInstance();

		List<HaUserHolidayTimeDto> haUserHolidayTimeDtoList = this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(
				companyCd, huhOfficeCcd, huhUserId, GrDate.timestampToStr(targetday, "yyyyMMdd"),
				GrDate.getDayOfWeekNumber(targetday));
		for (HaUserHolidayTimeDto haUserHolidayTimeDto : haUserHolidayTimeDtoList) {

			cl.setTimeInMillis(targetday.getTime());
			if (haUserHolidayTimeDto.getHuhEveryWeekFlg()) { // 毎週フラグ
				// 元レコード削除
				this.holidayTimeDao.delete(haUserHolidayTimeDto);

				haUserHolidayTimeDto.setRegUser(loginUser);
				haUserHolidayTimeDto.setRegDate(new Timestamp(System.currentTimeMillis()));
				haUserHolidayTimeDto.setUpdUser(loginUser);
				haUserHolidayTimeDto.setUpdDate(new Timestamp(System.currentTimeMillis()));

				Timestamp huhDay = haUserHolidayTimeDto.getHuhDay();
				Timestamp huhEndDay = haUserHolidayTimeDto.getHuhEndDay();

				// 期間開始日付が対象日付と同じ
				if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"),
						GrDate.timestampToStr(huhDay, "yyyyMMdd"))) {

					// //対象日付の翌日を期間開始にして登録
					// haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday,
					// 1));
					// 対象日付から次の予定日を期間開始にして登録
					haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
							Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
					// 開始日付 <= 終了日付の場合だけ登録
					if (haUserHolidayTimeDto.getHuhDay() != null
							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(),
									haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
						this.holidayTimeDao.insert(haUserHolidayTimeDto);
					}

					// 期間終了日付が対象日付と同じ
				} else if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"),
						GrDate.timestampToStr(huhEndDay, "yyyyMMdd"))) {

					// //対象日付の前日を期間終了にして登録
					// haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday,
					// -1));
					// 対象日付から前の予定日を期間開始にして登録
					haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
							Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
					// 開始日付 <= 終了日付の場合だけ登録
					if (haUserHolidayTimeDto.getHuhDay() != null
							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(),
									haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
						this.holidayTimeDao.insert(haUserHolidayTimeDto);
					}
				} else {
					// 対象日付で特定曜日設定の期間を区切る

					// //対象日付の前日を期間終了にして登録
					// haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday,
					// -1));
					// 対象日付から前の予定日を期間開始にして登録
					haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
							Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
					// 開始日付 <= 終了日付の場合だけ登録
					if (haUserHolidayTimeDto.getHuhDay() != null
							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(),
									haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
						this.holidayTimeDao.insert(haUserHolidayTimeDto);
					}

					// //対象日付の翌日を期間開始にして登録
					// haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday,
					// 1));
					// 対象日付から次の予定日を期間開始にして登録
					haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
							Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
					haUserHolidayTimeDto.setHuhEndDay(huhEndDay);
					// 開始日付 <= 終了日付の場合だけ登録
					if (haUserHolidayTimeDto.getHuhDay() != null
							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(),
									haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
						this.holidayTimeDao.insert(haUserHolidayTimeDto);
					}
				}
			} else {

				boolean[] weekFlg = new boolean[6];
				weekFlg[0] = haUserHolidayTimeDto.getHuhEveryWeekFlg();
				weekFlg[1] = haUserHolidayTimeDto.getHuhFirstWeekFlg();
				weekFlg[2] = haUserHolidayTimeDto.getHuhSecondWeekFlg();
				weekFlg[3] = haUserHolidayTimeDto.getHuhThirdWeekFlg();
				weekFlg[4] = haUserHolidayTimeDto.getHuhFourthWeekFlg();
				weekFlg[5] = haUserHolidayTimeDto.getHuhFifthWeekFlg();

				// 選択日と登録レコードの日にちが一緒の場合
				if (GrDate.timestampToStr(haUserHolidayTimeDto.getHuhDay(), FORMAT_YYYYMMDD)
						.equals(GrDate.timestampToStr(targetday, FORMAT_YYYYMMDD))) {
					// 元レコード削除
					this.holidayTimeDao.delete(haUserHolidayTimeDto);

					haUserHolidayTimeDto.setRegUser(loginUser);
					haUserHolidayTimeDto.setRegDate(new Timestamp(System.currentTimeMillis()));
					haUserHolidayTimeDto.setUpdUser(loginUser);
					haUserHolidayTimeDto.setUpdDate(new Timestamp(System.currentTimeMillis()));

					Timestamp huhDay = haUserHolidayTimeDto.getHuhDay();
					Timestamp huhEndDay = haUserHolidayTimeDto.getHuhEndDay();

					// 期間開始日付が対象日付と同じ
					if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"),
							GrDate.timestampToStr(huhDay, "yyyyMMdd"))) {

						// //対象日付の翌日を期間開始にして登録
						// haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday,
						// 1));
						// 対象日付から次の予定日を期間開始にして登録
						haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
						// 開始日付 <= 終了日付の場合だけ登録
						if (haUserHolidayTimeDto.getHuhDay() != null
								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(),
										haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
							this.holidayTimeDao.insert(haUserHolidayTimeDto);
						}

						// 期間終了日付が対象日付と同じ
					} else if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"),
							GrDate.timestampToStr(huhEndDay, "yyyyMMdd"))) {

						// //対象日付の前日を期間終了にして登録
						// haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday,
						// -1));
						// 対象日付から前の予定日を期間開始にして登録
						haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
						// 開始日付 <= 終了日付の場合だけ登録
						if (haUserHolidayTimeDto.getHuhDay() != null
								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(),
										haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
							this.holidayTimeDao.insert(haUserHolidayTimeDto);
						}

					} else {
						// 対象日付で特定曜日設定の期間を区切る

						// //対象日付の前日を期間終了にして登録
						// haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday,
						// -1));
						// 対象日付から前の予定日を期間開始にして登録
						haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
						// 開始日付 <= 終了日付の場合だけ登録
						if (haUserHolidayTimeDto.getHuhDay() != null
								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(),
										haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
							this.holidayTimeDao.insert(haUserHolidayTimeDto);
						}

						// //対象日付の翌日を期間開始にして登録
						// haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday,
						// 1));
						// 対象日付から次の予定日を期間開始にして登録
						haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
						haUserHolidayTimeDto.setHuhEndDay(huhEndDay);
						// 開始日付 <= 終了日付の場合だけ登録
						if (haUserHolidayTimeDto.getHuhDay() != null
								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(),
										haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
							this.holidayTimeDao.insert(haUserHolidayTimeDto);
						}
					}
					// 選択日が登録レコードと紐付いている場合
					// 選択日が月の第何曜日か確認
				} else if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1 || cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2
						|| cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3 || cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4
						|| cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5 || cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 6
						|| cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 7) {
					// 登録レコードと一緒の月の曜日であればfalseが返ってくる
					if (!this.checkWeekDayInMonth(cl, haUserHolidayTimeDto.getHuhEveryWeekFlg(),
							haUserHolidayTimeDto.getHuhFirstWeekFlg(), haUserHolidayTimeDto.getHuhSecondWeekFlg(),
							haUserHolidayTimeDto.getHuhThirdWeekFlg(), haUserHolidayTimeDto.getHuhFourthWeekFlg(),
							haUserHolidayTimeDto.getHuhFifthWeekFlg())) {

						// 元レコード削除
						this.holidayTimeDao.delete(haUserHolidayTimeDto);

						haUserHolidayTimeDto.setRegUser(loginUser);
						haUserHolidayTimeDto.setRegDate(new Timestamp(System.currentTimeMillis()));
						haUserHolidayTimeDto.setUpdUser(loginUser);
						haUserHolidayTimeDto.setUpdDate(new Timestamp(System.currentTimeMillis()));

						// Timestamp huhDay = haUserHolidayTimeDto.getHuhDay();
						Timestamp huhEndDay = haUserHolidayTimeDto.getHuhEndDay();

						// 対象日付で特定曜日設定の期間を区切る

						// //対象日付の前日を期間終了にして登録
						// haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday,
						// -1));
						// 対象日付から前の予定日を期間開始にして登録
						haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
						// 開始日付 <= 終了日付の場合だけ登録
						if (haUserHolidayTimeDto.getHuhDay() != null
								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(),
										haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
							this.holidayTimeDao.insert(haUserHolidayTimeDto);
						}
						// //対象日付の翌日を期間開始にして登録
						// haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday,
						// 1));
						// 対象日付から次の予定日を期間開始にして登録
						haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
						haUserHolidayTimeDto.setHuhEndDay(huhEndDay);
						// 開始日付 <= 終了日付の場合だけ登録
						if (haUserHolidayTimeDto.getHuhDay() != null
								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(),
										haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
							this.holidayTimeDao.insert(haUserHolidayTimeDto);
						}
					}
				}
			}
		}
	}

	/**
	 * 月内の曜日チェックを行う
	 *
	 * @param 対象日(cl)
	 * @return true:OK,false:NG
	 */
	protected boolean checkWeekDayInMonth(Calendar cl, boolean maisyu, boolean dai1, boolean dai2, boolean dai3,
			boolean dai4, boolean dai5) {
		if (maisyu) {
			// 毎週
			return false;
		} else {
			if (dai1) {
				// 第1曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
					return false;
				}
			}
			if (dai2) {
				// 第2曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
					return false;
				}
			}
			if (dai3) {
				// 第3曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
					return false;
				}
			}
			if (dai4) {
				// 第4曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
					return false;
				}
			}
			if (dai5) {
				// 第5曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
					return false;
				}
			}
		}
		return true;
	}

	/**
	 * 引数rtnのcloneに引数dai1-dai6を設定して返す
	 *
	 * @param rtn
	 * @param dai1
	 * @param dai2
	 * @param dai3
	 * @param dai4
	 * @param dai5
	 * @return
	 */
	protected HaUserHolidayTimeDto weekeveryDto(HaUserHolidayTimeDto rtn, boolean dai1, boolean dai2, boolean dai3,
			boolean dai4, boolean dai5) {

		HaUserHolidayTimeDto haUserHolidayTimeDto = null;

		// huh_dayを最初にスケジュールが発生する日付に矯正する。
		Timestamp startTs = this.getFirstActiveDate(rtn.getHuhDay(), rtn.getHuhEndDay(), false, dai1, dai2, dai3, dai4,
				dai5, Integer.parseInt(rtn.getHuhWeekCd()));
		if (startTs != null) {
			haUserHolidayTimeDto = rtn.clone();
			haUserHolidayTimeDto.setHuhFirstWeekFlg(dai1);
			haUserHolidayTimeDto.setHuhSecondWeekFlg(dai2);
			haUserHolidayTimeDto.setHuhThirdWeekFlg(dai3);
			haUserHolidayTimeDto.setHuhFourthWeekFlg(dai4);
			haUserHolidayTimeDto.setHuhFifthWeekFlg(dai5);
			haUserHolidayTimeDto.setHuhDay(startTs);

			boolean[] weekFlg = new boolean[6];
			weekFlg[0] = false;
			weekFlg[1] = dai1;
			weekFlg[2] = dai2;
			weekFlg[3] = dai3;
			weekFlg[4] = dai4;
			weekFlg[5] = dai5;

			haUserHolidayTimeDto.setHuhEndDay(
					GrDate.getPrevWeekDay(rtn.getHuhEndDay(), Integer.parseInt(rtn.getHuhWeekCd()), weekFlg));
		}

		return haUserHolidayTimeDto;
	}

	/**
	 * start～endの中で、最初にシフトが発生する日を返す。
	 *
	 * @param 開始(start)
	 * @param 終了(end)
	 * @param 毎週フラグ(everyWeekFlg)
	 * @param 第１週フラグ(firstWeekFlg)
	 * @param 第２週フラグ(secondWeekFlg)
	 * @param 第３週フラグ(thirdWeekFlg)
	 * @param 第４週フラグ(fourthWeekFlg)
	 * @param 第５週フラグ(fifthWeekFlg)
	 * @param 週コード(weekCd)
	 * @return 最初にシフトが発生する日（存在しない場合はnull）
	 */
	public Timestamp getFirstActiveDate(Timestamp start, Timestamp end, boolean everyWeekFlg, boolean firstWeekFlg,
			boolean secondWeekFlg, boolean thirdWeekFlg, boolean fourthWeekFlg, boolean fifthWeekFlg, int weekCd) {

		Calendar cl = GrDate.cnvTimestamp2Calendar(start);

		List<Integer> activeDayOfWeekInMonth = new ArrayList<Integer>();
		if (everyWeekFlg || firstWeekFlg)
			activeDayOfWeekInMonth.add(1);
		if (everyWeekFlg || secondWeekFlg)
			activeDayOfWeekInMonth.add(2);
		if (everyWeekFlg || thirdWeekFlg)
			activeDayOfWeekInMonth.add(3);
		if (everyWeekFlg || fourthWeekFlg)
			activeDayOfWeekInMonth.add(4);
		if (everyWeekFlg || fifthWeekFlg)
			activeDayOfWeekInMonth.add(5);

		while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
			if (activeDayOfWeekInMonth.contains(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH))) {
				if (cl.get(Calendar.DAY_OF_WEEK) == weekCd) {
					return GrDate.calendarToTimestamp(cl);
				}
			}
			cl.add(Calendar.DATE, 1);
		}
		if (GrDate.calendarToTimestamp(cl).equals(end)) {
			if (activeDayOfWeekInMonth.contains(cl.getActualMaximum(Calendar.DAY_OF_WEEK_IN_MONTH))) {
				if (cl.get(Calendar.DAY_OF_WEEK) == weekCd) {
					return GrDate.calendarToTimestamp(cl);
				}
			}
		}

		return null;
	}

	/**
	 * 曜日による日付の検索・更新
	 *
	 * @param 定休日フラグ(weekFlg)
	 * @param 曜日コード(weekCd)
	 * @param 会社コード(companyCd)
	 * @param ユーザID(haUserId)
	 * @param 会社コード(officeCd)
	 * @param 定休日フラグ第1(teikyuFirstFlg)
	 * @param 定休日フラグ第2(teikyuSecondFlg)
	 * @param 定休日フラグ第3(teikyuThirdFlg)
	 * @param 定休日フラグ第4(teikyuFourthFlg)
	 * @param 定休日フラグ第5(teikyuFifthFlg)
	 * @return
	 */
	public HolidayDto nextWeekDay(boolean weekFlg, String weekCd, Integer companyCd, String haUserId, Integer officeCd,
			boolean teikyuFirstFlg, boolean teikyuSecondFlg, boolean teikyuThirdFlg, boolean teikyuFourthFlg,
			boolean teikyuFifthFlg) {

		// POS管理取得
		PosSystemManageDto psm = this.posSystemManageDao.selectById2(companyCd, officeCd);
		if (psm == null || psm.getPsmAvailableReserveTerm() == null) {
			return null;
		}

		Timestamp tsStsrt = GrDate.getSysTimestamp();
		Timestamp tsEnd = GrDate.addDate(tsStsrt, psm.getPsmAvailableReserveTerm());

		while (tsStsrt.compareTo(tsEnd) < 0) {

			tsStsrt = GrDate.rdownTimestamp(this.date(weekCd, tsStsrt), "HOUR");

			// 休日の有無チェック
			HolidayDto holi = new HolidayDto();
			try {
				holi = this.holidayDao.selectByIdToOfficeCd(companyCd, GrDate.timestampToStr(tsStsrt, "yyyy/MM/dd"),
						officeCd);
			} catch (NullPointerException e) {
			}

			// 定休日の判定を行う
			boolean teikyuFlg;
			if (weekFlg) {
				// 毎週の場合は定休日とする
				teikyuFlg = true;
			} else if (teikyuFirstFlg || teikyuSecondFlg || teikyuThirdFlg || teikyuFourthFlg || teikyuFifthFlg) {
				// 特定曜日のいずれかが指定されていれば、特定曜日の判定を行う
				teikyuFlg = GrDate.isSpecificWeek(tsStsrt, teikyuFirstFlg, teikyuSecondFlg, teikyuThirdFlg,
						teikyuFourthFlg, teikyuFifthFlg);
			} else {
				// 毎週、特定曜日のいずれも設定していない場合は、定休日ではない
				teikyuFlg = false;
			}

			if (teikyuFlg) {
				if (null == holi) {
					// 休日未登録の為新規登録
					holi = new HolidayDto();
					holi.setCompanyCd(companyCd);
					holi.setHolHoliday(tsStsrt);
					holi.setOfficeCd(officeCd);
					holi.setSysInfo(haUserId, GrDate.getSysTimestamp(), haUserId, GrDate.getSysTimestamp());
					holi.setAutoRegFlg(teikyuFlg);
					try {
						this.holidayDao.insert(holi);
					} catch (NotSingleRowUpdatedRuntimeException e) {
						// 排他エラー
						throw new SRuntimeException("Wapp0001");
					}
				} else if (holi.isCancelFlg() == true) {
					// 休日未登録の為新規登録
					holi.setAutoRegFlg(teikyuFlg);
					holi.setCancelFlg(false);
					try {
						this.holidayDao.update(holi);
					} catch (NotSingleRowUpdatedRuntimeException e) {
						// 排他エラー
						throw new SRuntimeException("Wapp0001");
					}
				}
			} else {
				if (null != holi && holi.isAutoRegFlg()) {
					// 定休日チェックがfalseでオート登録された休日の場合削除
					holi.setCancelFlg(true);
					try {
						this.holidayDao.update(holi);
					} catch (NotSingleRowUpdatedRuntimeException e) {
						throw new SRuntimeException("Wapp0001");
					}
				}
			}
			tsStsrt = GrDate.addDate(tsStsrt, 1);
		}

		return null;
	}

	/**
	 * ７日後までの休日の検索メソッド
	 *
	 * @param 曜日コード(weekCd)
	 * @param 日付(ts)
	 */
	public Timestamp date(String weekCd, Timestamp ts) {
		String weekNumber = GrDate.getDayOfWeekNumber(ts);
		int weekNumberInt = Integer.parseInt(weekNumber);
		int weekCdInt = Integer.parseInt(weekCd);
		// 曜日間の日数を求めて日付検索
		if (weekCdInt == weekNumberInt) {
			return GrDate.addDate(GrDate.rdownTimestamp(ts, "HOUR"), 7);
		} else if (weekNumberInt < weekCdInt) {
			return GrDate.addDate(GrDate.rdownTimestamp(ts, "HOUR"), weekCdInt - weekNumberInt);
		} else {
			return GrDate.addDate(GrDate.rdownTimestamp(ts, "HOUR"), 7 - (weekNumberInt - weekCdInt));
		}
	}

	/**
	 * 店舗コードを条件に営業時間テーブルからレコードの取得
	 *
	 * @author kakuta
	 * @param 会社コード(companyCd）
	 * @param 店舗コード(officeCd）
	 * @return 営業時間レコードのリスト
	 */
	public List<ChangeDateTimeDto> selectCdtList(Integer companyCd, Integer officeCd) {
		return this.changeDateTimeDao.selectByOfficeCd(companyCd, officeCd);
	}

	/**
	 * LiveMembers 設定権限
	 *
	 * @param page
	 * @param companyCd
	 * @param haUserId
	 * @param haUserGrpCd
	 * @return
	 */
	public void setLMServiceFunc(Hmma090Page page, Integer companyCd, String haUserId, Integer haUserGrpCd) {

    	//LM設定の権限
    	//ユーザグループ
    	if (haUserGrpCd != null) {

    		List<UserGrpServicePartDto> userGrpServicePartDtoList = userGrpServicePartDao.selectByGrpServiceCd(companyCd, haUserGrpCd, "29");
    		if (userGrpServicePartDtoList != null) {

        		for (UserGrpServicePartDto userGrpServicePartDto : userGrpServicePartDtoList) {

        			//権限(基本設定 閲覧)
        			if ("1".equals(userGrpServicePartDto.getFuncCd())) {
        				page.kihonBtnFlg = true;

        			//権限(店舗情報設定 閲覧)
        			} else if ("3".equals(userGrpServicePartDto.getFuncCd())) {
        				page.tenpoBtnFlg = true;

        			//権限(会員募集設定 閲覧)
        			} else if ("5".equals(userGrpServicePartDto.getFuncCd())) {
        				page.kaiinBtnFlg = true;

        			//権限(座席数設定 閲覧)
        			} else if ("7".equals(userGrpServicePartDto.getFuncCd())) {
        				page.zasekiBtnFlg = true;

        			//権限(お知らせ管理 閲覧)
        			} else if ("9".equals(userGrpServicePartDto.getFuncCd())) {
        				page.oshiraseBtnFlg = true;

        			//権限(バナー設定 閲覧)
        			} else if ("11".equals(userGrpServicePartDto.getFuncCd())) {
        				page.banerBtnFlg = true;

        			//権限(テキスト設定 閲覧)
        			} else if ("13".equals(userGrpServicePartDto.getFuncCd())) {
        				page.textBtnFlg = true;

        			//権限(予約メール事前通知日数初期値 閲覧)
        			} else if ("15".equals(userGrpServicePartDto.getFuncCd())) {
        				page.jizenMailBtnFlg = true;

        			//権限(会員ランク 閲覧)
        			} else if ("17".equals(userGrpServicePartDto.getFuncCd())) {
        				page.memberRankBtnFlg = true;

        			//権限(トラッキングタグ 閲覧)
        			} else if ("19".equals(userGrpServicePartDto.getFuncCd())) {
        				page.trackingBtnFlg = true;

        			//権限(新規予約フォーム 閲覧)
        			} else if ("21".equals(userGrpServicePartDto.getFuncCd())) {
        				page.newReservationFormBtnFlg = true;
        				page.newReservationFormFlg = true;

        			//権限(デジタル診察券 閲覧)
        			} else if ("24".equals(userGrpServicePartDto.getFuncCd())) {
        				page.patientRegistrationCardBtnFlg = true;
        			}
        		}
    		}

    	//ユーザ権限
    	} else {

        	List<UserServicePartDto> userServicePartDtoList = userServicePartDao.selectByService( haUserId, companyCd, "29");
        	if (userServicePartDtoList != null) {
        		for (UserServicePartDto userServicePartDto : userServicePartDtoList) {

        			//権限(基本設定 閲覧)
        			if ("1".equals(userServicePartDto.getFuncCd())) {
        				page.kihonBtnFlg = true;

        			//権限(店舗情報設定 閲覧)
        			} else if ("3".equals(userServicePartDto.getFuncCd())) {
        				page.tenpoBtnFlg = true;

        			//権限(会員募集設定 閲覧)
        			} else if ("5".equals(userServicePartDto.getFuncCd())) {
        				page.kaiinBtnFlg = true;

        			//権限(座席数設定 閲覧)
        			} else if ("7".equals(userServicePartDto.getFuncCd())) {
        				page.zasekiBtnFlg = true;

        			//権限(お知らせ管理 閲覧)
        			} else if ("9".equals(userServicePartDto.getFuncCd())) {
        				page.oshiraseBtnFlg = true;

        			//権限(バナー設定 閲覧)
        			} else if ("11".equals(userServicePartDto.getFuncCd())) {
        				page.banerBtnFlg = true;

        			//権限(テキスト設定 閲覧)
        			} else if ("13".equals(userServicePartDto.getFuncCd())) {
        				page.textBtnFlg = true;

        			//権限(予約メール事前通知日数初期値 閲覧)
        			} else if ("15".equals(userServicePartDto.getFuncCd())) {
        				page.jizenMailBtnFlg = true;

        			//権限(会員ランク 閲覧)
        			} else if ("17".equals(userServicePartDto.getFuncCd())) {
        				page.memberRankBtnFlg = true;

        			//権限(トラッキングタグ 閲覧)
        			} else if ("19".equals(userServicePartDto.getFuncCd())) {
        				page.trackingBtnFlg = true;

        			//権限(新規予約フォーム 閲覧)
        			} else if ("21".equals(userServicePartDto.getFuncCd())) {
        				page.newReservationFormBtnFlg = true;
        				page.newReservationFormFlg = true;

            		//権限(デジタル診察券 閲覧)
            		} else if ("24".equals(userServicePartDto.getFuncCd())) {
            			page.patientRegistrationCardBtnFlg = true;
        			}
        		}
        	}
    	}

	}

	/**
	 * LiveMembers 設定権限
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param haUserGrpCd
	 * @param serviceCd
	 * @param funcCd
	 * @return
	 */
	public boolean isLMServiceFunc(Integer companyCd, String haUserId, Integer haUserGrpCd, String serviceCd, String funcCd) {

    	//LM設定の権限
    	//ユーザグループ
    	if (haUserGrpCd != null) {

    		UserGrpServicePartDto dto = this.userGrpServicePartDao.selectByIdCompanyCd(companyCd, haUserGrpCd, serviceCd, funcCd);
    		if (dto != null) {
    			return true;
    		} else {
    			return false;
    		}

    	//ユーザ権限
    	} else {

    		UserServicePartDto dto = this.userServicePartDao.selectByServiceFunc(haUserId, companyCd, serviceCd, funcCd);
    		if (dto != null) {
    			return true;
    		} else {
    			return false;
    		}
    	}
	}

	/**
	 * クレジットカード決済関連設定のチェックエラー種類
	 */
	public enum CreditCardSettlementCheckErrorType {
		  NONE  /** エラー：なし */
		, USE   /** エラー：クレジット決済＝利用する   かつ クレジットカードリーダー＝なし */
		, UNUSE /** エラー：クレジット決済＝利用しない かつ クレジットカードリーダー≠なし */
	}

	/**
	 * クレジットカード決済を使用するカードブランドの有無とクレジットカードリーダーの設定をチェックする
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo ログインユーザー
	 * @return クレジットカード決済を使用するカードブランド件数
	 */
	public Set<CreditCardSettlementCheckErrorType> checkCardSettlementSettings(Integer companyCd, String haUserId) {

		// クレジットカード決済を行うカードブランドの件数を店舗ごとにカウントする
		List<CardBrandInfoDto> cardBrandList = cardBrandInfoDao.selectCardBrand(companyCd, haUserId);
		Map<Integer, Integer> cardSettlementUseCountMap = new HashMap<Integer, Integer>();
		for (CardBrandInfoDto row : cardBrandList) {
			Integer officeCd = row.getOfficeCd();

			if (!cardSettlementUseCountMap.containsKey(officeCd)) cardSettlementUseCountMap.put(officeCd, 0);
			int newCount = cardSettlementUseCountMap.get(officeCd) + (HmConst.CARD_SETTLEMENT_KBN_USE.equals(row.getCardSettlementKbn()) ? 1 : 0);
			cardSettlementUseCountMap.put(officeCd, newCount);
		}

		// 設定済みのクレジットーカードリーダーの種類を取得する
		List<CreditCardReaderTypeDto> creditCardReaderTypeList = creditCardReaderTypeDao.selectByStaff(companyCd, haUserId);

		// 店舗ごとに設定内容の論理チェックを行う
		Set<CreditCardSettlementCheckErrorType> resultSet = new HashSet<CreditCardSettlementCheckErrorType>();
		for (CreditCardReaderTypeDto row : creditCardReaderTypeList) {
			Integer officeCd = row.getOfficeCd();
			Integer count = cardSettlementUseCountMap.containsKey(officeCd) ? cardSettlementUseCountMap.get(officeCd) : 0;
			Integer creditCardReaderTypeCd = row.getCreditCardReaderTypeCd();
			CreditCardSettlementCheckErrorType errorType = CreditCardSettlementCheckErrorType.NONE;
			if (count != 0 &&  HmConst.CREDIT_CARD_READER_TYPE_NONE.equals(creditCardReaderTypeCd)) errorType = CreditCardSettlementCheckErrorType.USE;
			if (count == 0 && !HmConst.CREDIT_CARD_READER_TYPE_NONE.equals(creditCardReaderTypeCd)) errorType = CreditCardSettlementCheckErrorType.UNUSE;
			resultSet.add(errorType);
		}

		return resultSet;
	}

	/**
	 * クレジットカード決済情報を取得
	 */
	public List<CardBrandInfoDto> selectCardBrandInfo(Integer companyCd, Integer officeCd) {
		return cardBrandInfoDao.selectEnableBrandByOfficeCd(companyCd, officeCd);
	}

	public CreditCardReaderTypeDto selectCreditCardReaderType(Integer companyCd, Integer officeCd) {
		return creditCardReaderTypeDao.selectByOfficeCd(companyCd, officeCd);
	}

	/**
	 * ベリトランスの3Dセキュア設定値バリデーションを行う
	 * @param csaivUse3dsecure
	 * @param csaiv3dsecureVersion
	 */
	protected Boolean validate3dsecureParamVeritrans(Boolean csaivUse3dsecure, String csaiv3dsecureVersion) {
		if (true == csaivUse3dsecure && null == csaiv3dsecureVersion) {
			return false;
		}
		return true;
	}

	/**
	 * イプシロンの3Dセキュア設定値バリデーションを行う
	 * @param csaiUse3dsecure
	 * @param csai3dsecureVersion
	 */
	protected Boolean validate3dsecureParamEpsilon(Boolean csaiUse3dsecure, String csai3dsecureVersion) {
		if (true == csaiUse3dsecure && null == csai3dsecureVersion) {
			return false;
		}
		return true;
	}
}
