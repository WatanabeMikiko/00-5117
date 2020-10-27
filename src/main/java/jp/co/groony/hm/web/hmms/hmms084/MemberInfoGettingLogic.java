package jp.co.groony.hm.web.hmms.hmms084;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReservationDto;

/**
 * 会員情報取得ロジッククラス
 * @author k.nishikawa
 *
 */
public class MemberInfoGettingLogic extends ResponseCreatorLogic {

	/**
	 * パラメーター　会員名
	 */
	private static final String RES_PARAM_KAIIN_NAME = "kaiin_name";
	/**
	 * パラメーター　次回予約日時
	 */
	private static final String RES_PARAM_NEXT_RESERVATION_DT = "next_reservation_dt";
	/**
	 * パラメーター　次回予約コース名
	 */
	private static final String RES_PARAM_NEXT_COURSE = "next_course";
	/**
	 * 取得カラム名(gds_goods_name)
	 */
	private static final String COL_GDS_GOODS_NAME = "gdsgoodsname";
	/**
	 * 取得カラム名(ctd_name)
	 */
	private static final String COL_CTD_NAME = "ctdname";

	/**
	 * 店舗一覧取得レスポンス作成
	 * @param request
	 * @return　JSON方式に変換したレスポンス
	 * @throws Exception
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		// リクエストパラメータ取得
		RequestParameter reqParams = getRequestParameter(request);

		// リクエストパラメータチェック
		String checkeResult = checkRequestParameter(reqParams);
		if (null != checkeResult) {
			return checkeResult;
		}

		//トークンからデバイス情報を取得
		DeviceInfoDto deviceInfoDto = this.deviceInfoDao.selectByCompanyCdToken(reqParams.getCompnayCdInt(), reqParams.token);
		if (deviceInfoDto == null) {
			//デバイス情報を取得できなかった場合result_cd=2、message="該当する会員がいません" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER_RESERVATION, RESULT_BLANK);
		}

		// 会員ID取得
		reqParams.memberId = deviceInfoDto.getIdNumber();

		// レスポンスデータ作成
		HashMap<String, Object> resultmap = createResponse(reqParams);
		if (resultmap.containsKey(MESSAGE_NG_MEMBER_RESERVATION)) {
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER_RESERVATION, RESULT_BLANK);
		}

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);

	}

	/**
	 * レスポンスデータ作成
	 * @param companyCdInt
	 * @param tenpoCdInt
	 * @param limitInt
	 * @param offsetInt
	 * @return
	 * @throws Exception
	 * @throws IOException
	 */
	private HashMap<String, Object> createResponse(RequestParameter reqParams) throws Exception, IOException {
		// 顧客取得
		KokyakuDto kokyakuDto = kokyakuDao.selectById(reqParams.getCompnayCdInt(), reqParams.memberId);
		if (null == kokyakuDto) {
			//該当する顧客が存在しない場合はresult_cd=2、message="該当する会員がいません。" 結果=空のレスポンスを返す
			HashMap<String, Object> errMap = new HashMap<String, Object>();
			errMap.put(MESSAGE_NG_MEMBER_RESERVATION, null);
			return errMap;
		}

		// 顧客の直近の予約情報を取得
		ReservationDto reservationDto = reservationDao.selectLatestReservation(kokyakuDto.getCompanyCd(), kokyakuDto.getKyaKaiinNo());

		Map<String, String> nextCourse = null;
		if (null != reservationDto) {
			// 次回予約コース名を取得
			nextCourse = salesCourseTicketsDetailsDao.selectNextCourse(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
		}

		HashMap<String, Object> resultmap = new HashMap<String, Object>();

		// 会員名設定
		resultmap.put(RES_PARAM_KAIIN_NAME, covertNullIntoBlank(kokyakuDto.getKyaName()));
		// 次回予約日時設定
		resultmap.put(RES_PARAM_NEXT_RESERVATION_DT, covertNullIntoBlank(null == reservationDto ? null : reservationDto.getReservationStartTime()));
		// 次回予約コース名設定 TODO:未定[nextCourse.get("gdsgoodsname") or nextCourse.get("ctdname")]
		resultmap.put(RES_PARAM_NEXT_COURSE, covertNullIntoBlank(null == nextCourse ? null : nextCourse.get(COL_GDS_GOODS_NAME)));

		return resultmap;
	}

}
