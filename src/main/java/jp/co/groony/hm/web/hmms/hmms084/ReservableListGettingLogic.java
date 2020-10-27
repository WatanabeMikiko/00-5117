package jp.co.groony.hm.web.hmms.hmms084;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.DeviceInfoDto;

/**
 * 予約可能開始一覧取得ロジッククラス
 * @author k.nishikawa
 *
 */
public class ReservableListGettingLogic extends ResponseCreatorLogic {
	/**
	 * パラメーター　データリスト
	 */
	private static final String RES_PARAM_DATA_ARRAY = "data_array";
	/**
	 * パラメーター　開始時間リスト
	 */
	private static final String RES_PARAM_START_LIST = "start_list";
	/**
	 * パラメーター　開始時間
	 */
	private static final String RES_PARAM_START_TIME = "start_time";
	/**
	 * パラメーター　別部位可能
	 */
	private static final String RES_PARAM_DIFFERENT_OK = "different_ok";
	/**
	 * あり
	 */
	private static final String OK = "1";
	/**
	 * なし
	 */
	private static final String NG = "0";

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

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);

	}

	/**
	 * リクエストパラメータ取得
	 */
	@Override
	protected RequestParameter getRequestParameter(HttpServletRequest request) {
		RequestParameter reqParams = super.getRequestParameter(request);
		// 対象日(YYYYMMDD)
		reqParams.targetDate = request.getParameter(PARAM_ITEM_Y);
		// チケットID取得
		reqParams.ticketId = request.getParameter(PARAM_ITEM_E);
		// 明細ID取得
		reqParams.detailId = request.getParameter(PARAM_ITEM_D);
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
		if (isEmpty(reqParams.targetDate) || isEmpty(reqParams.ticketId) || isEmpty(reqParams.detailId)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
			checkResult = createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		return checkResult;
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
		// レスポンスデータ作成
		// root配列データ
		List<Map<String, Object>> dataArray = new ArrayList<Map<String,Object>>();
		// rootデータ
		Map<String, Object> dataMap = new HashMap<String, Object>();

		// TODO:未確定のため、ダミー返却
		List<Map<String, Object>> startList = getStartList(reqParams);
		// TODO:未確定のため、ダミー返却
		String differentOk = getDifferentOkMap(reqParams);

		// 開始時間リストをデータ情報に設定
		dataMap.put(RES_PARAM_START_LIST, startList);
		// 別部位可能をデータ情報に設定
		dataMap.put(RES_PARAM_DIFFERENT_OK, covertNullIntoBlank(differentOk));

		// rootデータ情報をデータリストに設定
		dataArray.add(dataMap);

		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		// データリスト設定
		resultmap.put(RES_PARAM_DATA_ARRAY, dataArray);

		return resultmap;
	}


	/**
	 * 開始時間リスト取得
	 * @param reqParams
	 * @return
	 */
	private List<Map<String, Object>> getStartList(RequestParameter reqParams) {

		List<Map<String, Object>> startList = new ArrayList<Map<String,Object>>();

		// TODO:開始時間は昇順
		for (int i = 0; i < 10; i++) {
			Map<String, Object> startMap = new HashMap<String, Object>();
			// 開始時間設定
			startMap.put(RES_PARAM_START_TIME, String.format("%02d", i) + "00");
			startList.add(startMap);
		}

		return startList;
	}

	/**
	 * 別部位可能取得
	 * @param reqParams
	 * @return
	 */
	private String getDifferentOkMap(RequestParameter reqParams) {
		return OK;
	}

}
