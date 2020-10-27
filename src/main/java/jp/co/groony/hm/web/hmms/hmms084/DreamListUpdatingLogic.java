package jp.co.groony.hm.web.hmms.hmms084;

import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.PersonalGoalsDto;
import jp.co.groony.util.GrDate;

/**
 * 夢リスト情報更新ロジッククラス
 * @author k.sekihara
 *
 */
public class DreamListUpdatingLogic extends ResponseCreatorLogic {
	/**
	 * パラメーター　夢ID
	 */
	private static final String PARAM_DREAM_ID = "dream_id";
	/**
	 * 個人目標　期限(文字長)
	 */
	private static final int PERSONAL_GOALS_EXPIRATION_DATE_LENGTH = 30;
	/**
	 * 個人目標　目標内容(文字長)
	 */
	private static final int PERSONAL_GOALS_GOAL_BODY_LENGTH = 200;

	/**
	 * 夢リスト情報更新レスポンス作成
	 * @param request
	 * @return　JSON方式に変換したレスポンス
	 * @throws Exception 
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {

		//パラメーター取得
		String token = request.getParameter(PARAM_ITEM_T);
		String updType = request.getParameter(PARAM_ITEM_P);
		String dreamId = request.getParameter(PARAM_ITEM_I);
		String expirationDate = request.getParameter(PARAM_ITEM_G);
		String dreamBody = request.getParameter(PARAM_ITEM_V);
		String memo = request.getParameter(PARAM_ITEM_N);
		String dspOrd = request.getParameter(PARAM_ITEM_O);
		String completedFlag = request.getParameter(PARAM_ITEM_C);

		//会社コード取得
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();

		//必須パラメーターが設定されていない場合、
		if (isEmpty(companyCd) || isEmpty(token)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		//更新タイプごとのパラメーターチェック
		if (updType.equals(UPD_TYPE_INSERT)) {
			//追加時
			if (isEmpty(expirationDate) || isEmpty(dreamBody) || isEmpty(memo)
					|| isEmpty(dspOrd)) {
				//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す			
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
			}
			if (expirationDate.length() > PERSONAL_GOALS_EXPIRATION_DATE_LENGTH
					|| dreamBody.length() > PERSONAL_GOALS_GOAL_BODY_LENGTH) {
				//入力フィールドの値がDBの制限値を超えていた場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
			}

		} else if (updType.equals(UPD_TYPE_UPDATE)) {
			//更新時
			if (isEmpty(dreamId) || isEmpty(expirationDate) || isEmpty(memo)
					|| isEmpty(dreamBody) || isEmpty(dspOrd)) {
				//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す			
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
			}
			if (expirationDate.length() > PERSONAL_GOALS_EXPIRATION_DATE_LENGTH
					|| dreamBody.length() > PERSONAL_GOALS_GOAL_BODY_LENGTH) {
				//入力フィールドの値がDBの制限値を超えていた場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
			}

		} else if (updType.equals(UPD_TYPE_DELETE)) {
			//削除時
			if (isEmpty(dreamId)) {
				//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す			
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
			}

		}

		Integer companyCdInt = Integer.parseInt(companyCd);

		//トークンからデバイス情報を取得
		DeviceInfoDto deviceInfoDto = this.deviceInfoDao.selectByCompanyCdToken(companyCdInt, token);
		if (deviceInfoDto == null) {
			//デバイス情報を取得できなかった場合result_cd=2、message="該当するメンバーがいません" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER, RESULT_BLANK);
		}

		//デバイス情報からユーザーID(識別子(文字))を取得
		String userId = deviceInfoDto.getIdString();
		PersonalGoalsDto personalGoalsDto = new PersonalGoalsDto();
		//更新タイプごとに更新処理をかける
		if (updType.equals(UPD_TYPE_INSERT)) {
			//追加時
			personalGoalsDto.setCompanyCd(companyCdInt);
			personalGoalsDto.setHaUserId(userId);
			personalGoalsDto.setGoalId(personalGoalsDao.getNextvalGoalIdSeq());
			personalGoalsDto.setExpirationDate(expirationDate);
			personalGoalsDto.setGoalBody(dreamBody);
			personalGoalsDto.setMemo(memo);
			personalGoalsDto.setDispOrder(Integer.parseInt(dspOrd));
			if (completedFlag != null && ("true".equals(completedFlag) || "false".equals(completedFlag))) {
				personalGoalsDto.setCompletedFlag(Boolean.parseBoolean(completedFlag));
			}
			personalGoalsDto.setRegUser(userId);
			personalGoalsDto.setRegDate(GrDate.getSysTimestamp());
			personalGoalsDto.setUpdUser(userId);
			personalGoalsDto.setTimestamp(GrDate.getSysTimestamp());
			personalGoalsDao.insert(personalGoalsDto);
			//夢ID取得
			dreamId = String.valueOf(personalGoalsDao.getCurrvalGoalIdSeq());

		} else if (updType.equals(UPD_TYPE_UPDATE)) {
			//更新時
			personalGoalsDto = personalGoalsDao.selectById(companyCdInt, userId, Integer.parseInt(dreamId));
			personalGoalsDto.setExpirationDate(expirationDate);
			personalGoalsDto.setGoalBody(dreamBody);
			personalGoalsDto.setMemo(memo);
			personalGoalsDto.setDispOrder(Integer.parseInt(dspOrd));
			if (completedFlag != null && ("true".equals(completedFlag) || "false".equals(completedFlag))) {
				personalGoalsDto.setCompletedFlag(Boolean.parseBoolean(completedFlag));
			}
			personalGoalsDto.setUpdUser(userId);
			personalGoalsDao.update(personalGoalsDto);

		} else if (updType.equals(UPD_TYPE_DELETE)) {
			//削除時
			personalGoalsDao.delete(personalGoalsDao.selectById(companyCdInt, userId, Integer.parseInt(dreamId)));
		}
		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		//夢ID格納
		resultmap.put(PARAM_DREAM_ID, Integer.parseInt(dreamId));
		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);
	}

}
