package jp.co.groony.hm.web.hmms.hmms084;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約情報更新ロジッククラス
 * @author k.nishikawa
 *
 */
public class ReservationUpdatingLogic extends ResponseCreatorLogic {

	/**
	 * 更新タイプ：予約登録
	 */
	private static final String UPDATE_TYPE_RESERVATION_REGIST = "1";
	/**
	 * 更新タイプ：キャンセル待ち登録
	 */
	private static final String UPDATE_TYPE_WAITING_LIST_REGIST = "2";
	/**
	 * 更新タイプ：キャンセル待ち取り消し
	 */
	private static final String UPDATE_TYPE_WAITING_LIST_DELETE = "3";
	/**
	 * 更新タイプ：予約取り消し
	 */
	private static final String UPDATE_TYPE_RESERVATION_DELETE = "9";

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

		// 更新処理
		ReservationUpdatingResult result = doUpdate(reqParams);

		//正常終了レスポンスを返す
		return createResponse(result.resultCode, result.resultMessage, result.result);

	}

	/**
	 * リクエストパラメータ取得
	 */
	@Override
	protected RequestParameter getRequestParameter(HttpServletRequest request) {
		RequestParameter reqParams = super.getRequestParameter(request);
		// 更新タイプ "1":予約登録、"2":キャンセル待ち登録、"3":キャンセル待ち取り消し、"9":予約取り消し
		reqParams.updateType = request.getParameter(PARAM_ITEM_P);
		// チケットID取得
		reqParams.ticketId = request.getParameter(PARAM_ITEM_E);
		// 明細ID取得
		reqParams.detailId = request.getParameter(PARAM_ITEM_D);
		// 日付か曜日
		reqParams.dateOrDayOfTheWeek = request.getParameter(PARAM_ITEM_V);
		// 時刻か時間帯
		reqParams.timeOrTimeZone = request.getParameter(PARAM_ITEM_C);

		return reqParams;
	}

	/**
	 * リクエストパラメータチェック
	 */
	@Override
	protected String checkRequestParameter(RequestParameter reqParams) throws Exception {
		String checkResult = super.checkRequestParameter(reqParams);
		if (null != checkResult) {
			return checkResult;
		}

		//必須パラメーターが設定されていない場合、
		if (isEmpty(reqParams.ticketId) || isEmpty(reqParams.detailId)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
			checkResult = createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		// 更新タイプによる相関チェックは個別クラスで実施

		return checkResult;
	}

	/**
	 * 主処理
	 * @param companyCdInt
	 * @param tenpoCdInt
	 * @param limitInt
	 * @param offsetInt
	 * @return
	 * @throws Exception
	 * @throws IOException
	 */
	private ReservationUpdatingResult doUpdate(RequestParameter reqParams) throws Exception, IOException {

		// 主処理実行結果生成
		ReservationUpdatingResult ret = new ReservationUpdatingResult();

		ReservationUpdatingMainLogic logic = null;
		if (UPDATE_TYPE_RESERVATION_REGIST.equals(reqParams.updateType)) {
			// 予約登録
			logic = new ReservationRegistLogic(salesCourseTicketsDetailsDao);
		} else if (UPDATE_TYPE_WAITING_LIST_REGIST.equals(reqParams.updateType)) {
			// キャンセル待ち登録
			logic = new WaitingListRegistLogic(salesCourseTicketsDetailsDao);
		} else if (UPDATE_TYPE_WAITING_LIST_DELETE.equals(reqParams.updateType)) {
			// キャンセル待ち取り消し
			logic = new WaitingListDeleteLogic(salesCourseTicketsDetailsDao);
		} else if (UPDATE_TYPE_RESERVATION_DELETE.equals(reqParams.updateType)) {
			// 予約取り消し
			logic = new ReservationDeleteLogic(salesCourseTicketsDetailsDao);
		} else {
			// 何もしない
		}

		// 更新タイプが指定されていれば、更新タイプに応じた処理を実行する
		if (null != logic) {
			ret = logic.execute(reqParams);
		}

		return ret;
	}


	/**
	 * 予約情報更新主処理クラス
	 * @author k.nishikawa
	 *
	 */
	private abstract class ReservationUpdatingMainLogic {

		/**
		 * チェック結果正常
		 */
		protected static final int CHECK_OK = 0;
		/**
		 * チェック結果異常：チケットなし
		 */
		protected static final int CHECK_NG_NOT_TICKET = 1;
		/**
		 * チェック結果異常：曜日が数値ではない
		 */
		protected static final int CHECK_NG_NOT_NUMERIC = 2;
		/**
		 * チェック結果異常：時間帯が数値ではない
		 */
		protected static final int CHECK_NG_TIME_ZONE_NOT_NUMERIC = 3;
		/**
		 * チェック結果異常：曜日が正常な範囲ないではない
		 */
		protected static final int CHECK_NG_RANGE = 4;
		/**
		 * チェック結果異常：時間帯が正常な範囲ないではない
		 */
		protected static final int CHECK_NG_TIME_ZONE_RANGE = 5;
		/**
		 * チェック結果異常：不正な日付フォーマット
		 */
		protected static final int CHECK_NG_WRONG_DATE_FORMAT = 6;
		/**
		 * チェック結果異常：不正な時刻フォーマット
		 */
		protected static final int CHECK_NG_WRONG_TIME_FORMAT = 7;

		/**
		 * 販売済みコースチケット明細DAO
		 */
		protected SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

		/**
		 * コンストラクタ
		 * @param salesCourseTicketsDetailsDao
		 */
		public ReservationUpdatingMainLogic(SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao) {
			this.salesCourseTicketsDetailsDao = salesCourseTicketsDetailsDao;
		}

		/**
		 * 主処理
		 * @param reqParams
		 * @return
		 */
		private ReservationUpdatingResult execute(RequestParameter reqParams) {

			ReservationUpdatingResult ret = new ReservationUpdatingResult();

			// パラメータの個別チェック
			int checkResult = check(reqParams);

			// パラメータエラーの場合、エラーメッセージを返却
			if (checkResult > 0) {
				ret.resultCode = ResponseCreatorLogic.RESULT_CODE_AUTH_ERR;
				ret.resultMessage = getMessage(checkResult);
				return ret;
			}

			// チケットと明細に紐づくデータを取得
			List<SalesCourseTicketsDetailsDto> dataList = getDataList(reqParams);

			// 該当するチケットがありません
			if (null == dataList || 0 == dataList.size()) {
				ret.resultCode = ResponseCreatorLogic.RESULT_CODE_AUTH_ERR;
				ret.resultMessage = getMessage(CHECK_NG_NOT_TICKET);
				return ret;
			}

			// 予約可能であればアップデート TODO:予約可能かどうかはロジック未定
			update(reqParams, dataList);

			// 正常
			ret.resultCode = ResponseCreatorLogic.RESULT_CODE_OK;
			ret.resultMessage = ResponseCreatorLogic.MESSAGE_OK;
			ret.result = ResponseCreatorLogic.RESULT_BLANK;

			return ret;
		}

		/**
		 * 更新タイプ別チェック処理
		 * @param reqParams
		 * @return
		 */
		protected abstract int check(RequestParameter reqParams);

		/**
		 * エラーメッセージ取得処理
		 * @param checkResult
		 * @return
		 */
		private String getMessage(int checkResult) {

			String message = "";

			switch (checkResult) {
			case CHECK_NG_NOT_TICKET:
				// 該当チケットなし
				message = ResponseCreatorLogic.MESSAGE_NG_TICKTES;
				break;
			case CHECK_NG_NOT_NUMERIC:
				// 曜日が数値ではない
				message = ResponseCreatorLogic.MESSAGE_NG_NOT_NUMERIC;
				break;
			case CHECK_NG_TIME_ZONE_NOT_NUMERIC:
				// 時間帯が数値ではない
				message = ResponseCreatorLogic.MESSAGE_NG_TIME_ZONE_NOT_NUMERIC;
				break;
			case CHECK_NG_RANGE:
				// 曜日が範囲外
				message = ResponseCreatorLogic.MESSAGE_NG_RANGE;
				break;
			case CHECK_NG_TIME_ZONE_RANGE:
				// 時間帯が範囲外
				message = ResponseCreatorLogic.MESSAGE_NG_TIME_ZONE_RANGE;
				break;
			case CHECK_NG_WRONG_DATE_FORMAT:
				// 日付のフォーマット不正
				message = ResponseCreatorLogic.MESSAGE_NG_WRONG_DATE_FORMAT;
				break;
			case CHECK_NG_WRONG_TIME_FORMAT:
				// 時刻のフォーマット不正
				message = ResponseCreatorLogic.MESSAGE_NG_WRONG_TIME_FORMAT;
				break;
			default:
				message = ResponseCreatorLogic.MESSAGE_OK;
				break;
			}

			return message;
		}

		/**
		 * コースチケット明細取得処理
		 * @param reqParams
		 * @return
		 */
		private List<SalesCourseTicketsDetailsDto> getDataList(RequestParameter reqParams) {
			List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList = salesCourseTicketsDetailsDao.selectSalesCourseTicketsDetails(
					reqParams.getCompnayCdInt(), reqParams.getTicketIdInt(), reqParams.getDetailIdInt(), reqParams.memberId
					);
			return salesCourseTicketsDetailsDtoList;
		}

		/**
		 * 予約情報更新処理
		 * @param reqParams
		 * @param data
		 * @return
		 */
		protected abstract int update(RequestParameter reqParams, Object data);
	}

	/**
	 * 返却値クラス
	 * @author k.nishikawa
	 *
	 */
	private class ReservationUpdatingResult {
		private Object resultCode = "";
		private Object resultMessage = "";
		private Object result = "";
	}

	/**
	 * 予約登録処理クラス
	 * @author k.nishikawa
	 *
	 */
	private class ReservationRegistLogic extends ReservationUpdatingMainLogic {

		/**
		 * コンストラクタ
		 * @param salesCourseTicketsDetailsDao
		 */
		public ReservationRegistLogic(SalesCourseTicketsDetailsDao dao) {
			super(dao);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// 日付がyyyymmdd形式になっているか
			if (!GrDate.isParseDate(reqParams.dateOrDayOfTheWeek, "yyyyMMdd")) {
				return CHECK_NG_WRONG_DATE_FORMAT;
			}

			// 時刻が24hhmm形式になっているか
			if (!GrDate.isParseDate(reqParams.timeOrTimeZone, "HHmm")) {
				return CHECK_NG_WRONG_TIME_FORMAT;
			}

			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams, Object data) {
			// TODO:未確定のため、固定で0を返却する
			return 0;
		}

	}

	/**
	 * キャンセル待ち登録処理クラス
	 * @author k.nishikawa
	 *
	 */
	private class WaitingListRegistLogic extends ReservationUpdatingMainLogic {

		/**
		 * コンストラクタ
		 * @param salesCourseTicketsDetailsDao
		 */
		public WaitingListRegistLogic(SalesCourseTicketsDetailsDao dao) {
			super(dao);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// 曜日のコードが数値か
			if (!GrStr.isNumeric(reqParams.dateOrDayOfTheWeek)) {
				return CHECK_NG_NOT_NUMERIC;
			}

			// 曜日
			int dayOfTheWeek = Integer.parseInt(reqParams.dateOrDayOfTheWeek);

			// 曜日が1～7の範囲にあるか
			if (1 > dayOfTheWeek || 7 < dayOfTheWeek) {
				return CHECK_NG_RANGE;
			}

			// 時間帯が数値か
			if (!GrStr.isNumeric(reqParams.timeOrTimeZone)) {
				return CHECK_NG_TIME_ZONE_NOT_NUMERIC;
			}

			// 時間帯
			int timeZone = Integer.parseInt(reqParams.timeOrTimeZone);

			// 時間帯が"1","2","3","4"のいずれかか
			if (1 != timeZone && 2 != timeZone &&
					3 != timeZone && 4 != timeZone) {
				return CHECK_NG_TIME_ZONE_RANGE;
			}

			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams, Object data) {
			// TODO:未確定のため、固定で0を返却する
			return 0;
		}

	}

	/**
	 * キャンセル待ち取り消し処理クラス
	 * @author k.nishikawa
	 *
	 */
	private class WaitingListDeleteLogic extends ReservationUpdatingMainLogic {

		/**
		 * コンストラクタ
		 * @param salesCourseTicketsDetailsDao
		 */
		public WaitingListDeleteLogic(SalesCourseTicketsDetailsDao dao) {
			super(dao);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// チェックなし(固定で0返却)
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams, Object data) {
			// TODO:未確定のため、固定で0を返却する
			return 0;
		}

	}

	/**
	 * 予約取り消し処理クラス
	 * @author k.nishikawa
	 *
	 */
	private class ReservationDeleteLogic extends ReservationUpdatingMainLogic {

		/**
		 * コンストラクタ
		 * @param salesCourseTicketsDetailsDao
		 */
		public ReservationDeleteLogic(SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao) {
			super(salesCourseTicketsDetailsDao);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// チェックなし(固定で0返却)
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams, Object data) {
			// TODO:未確定のため、固定で0を返却する
			return 0;
		}

	}

}
