package jp.co.groony.hm.web.hmms.hmms084;

import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.HansokuUserDto;

/**
 * 今月の目標取得ロジッククラス
 * @author k.sekihara
 *
 */
public class GoalMonthUpdatingLogic extends ResponseCreatorLogic {

	/**
	 * 今月の目標更新レスポンス作成
	 * @param request
	 * @return　JSON方式に変換したレスポンス
	 * @throws Exception 
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		HashMap<String, Object> resultmap = new HashMap<String, Object>();

		//パラメーター取得
		String token = request.getParameter(PARAM_ITEM_T);
		String updType = request.getParameter(PARAM_ITEM_P);
		String goalMonth = request.getParameter(PARAM_ITEM_G);

		//会社コード取得			
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();

		//必須パラメーターが設定されていない場合、
		if (isEmpty(companyCd) || isEmpty(token) || isEmpty(goalMonth)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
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
		
		if(updType.equals(UPD_TYPE_UPDATE)){
			//会社コードとユーザIDから今月の目標を更新
			HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(companyCdInt, userId);
			hansokuUserDto.setGoalMonth(goalMonth);
			hansokuUserDao.update(hansokuUserDto);
		} else {
			//更新タイプが「更新」以外の場合、result_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);			
		}

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);

	}

}
