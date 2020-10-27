package jp.co.groony.hm.web.hmms.hmms084;

import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

/**
 * メンバーログインロジッククラス
 * @author sekihara
 */
public class UserLoginLogic extends ResponseCreatorLogic {
	/**
	 * メッセージ　メンバーがいない
	 */
	private static final String MESSAGE_NG_MEMBER = "該当するメンバーがいません。アプリをアンインストールしてください。";
	/**
	 * メッセージ　パスワードが一致しない。
	 */
	private static final String MESSAGE_NG_PASS = "パスワードが一致しません。";
	/**
	 * デバイス情報　情報タイプ(販促ユーザ)
	 */
	private static final String DEVICE_INFO_INFO_TYPE_HANSOKU = "1";
	/**
	 * パラメーター　トークン
	 */
	private static final String PARAM_TOKEN = "token";
	/**
	 * デバイス情報更新時ユーザー名(device_uuid一致時)
	 */
	private static final String USER_DEVICE_INFO_UPD = "device_uuid";
	/**
	 * 識別子(数値)デフォルト値
	 */
	private static final int ID_NUMBER_DEFALT = 0;

	/**
	 * メンバーログインレスポンス作成
	 * @param request
	 * @return　JSON方式に変換したレスポンス
	 * @throws Exception 
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		//パラメーター取得
		String userId = request.getParameter(PARAM_ITEM_I);
		String pass = request.getParameter(PARAM_ITEM_P);
		String deviceUuid = request.getParameter(PARAM_ITEM_U);

		//会社コード取得
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();

		//必須パラメーターが設定されていない場合、
		if (isEmpty(companyCd) || isEmpty(userId) || isEmpty(pass) || isEmpty(deviceUuid)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		//入力フィールドの文字長チェック
		if (userId.length() > HANSOKU_USERID_LENGTH || pass.length() > HANSOKU_PASS_LENGTH) {
			//入力フィールドの文字長がDBの制限値を超えていた場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		//ユーザーＩＤで販促ユーザーを抽出
		int companyCdInt = Integer.parseInt(companyCd);
		HansokuUserDto hansokuUser = this.hansokuUserDao.selectById(companyCdInt, userId);

		if (hansokuUser == null) {

			//メンバーがいない場合はresult_cd=2、message="該当するメンバーがいません。" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER, RESULT_BLANK);

		} else {

			//ユーザーＩＤ、パスワードでログインユーザーを抽出
			HansokuUserDto loginUser = this.hansokuUserDao.selectByIdPass(companyCdInt, userId, pass);

			if (loginUser == null) {
				//パスワードが一致しない場合result_cd=2、message="パスワードが一致しません。" 結果=空のレスポンスを返す
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_PASS, RESULT_BLANK);
			} else {
				//ログインユーザーがいた場合はresult_cd=0、message=空、結果トークンのレスポンスを返す

				//tokenの生成
				String token = this.getDeviceToken();

				//tokenの保存				
				int cnt = deviceInfoDao.selectCntByid(companyCdInt, deviceUuid, userId);
				if (cnt == 0) {
					//該当UUIDがない場合は追加
					DeviceInfoDto deviceInfoDto = new DeviceInfoDto();
					deviceInfoDto.setCompanyCd(companyCdInt);
					deviceInfoDto.setInfoType(DEVICE_INFO_INFO_TYPE_HANSOKU);
					deviceInfoDto.setIdString(userId);
					deviceInfoDto.setIdNumber(ID_NUMBER_DEFALT);
					deviceInfoDto.setDeviceUuid(deviceUuid);
					deviceInfoDto.setDeviceToken(token);
					deviceInfoDto.setRegUser(userId);
					deviceInfoDto.setRegDate(GrDate.getSysTimestamp());
					deviceInfoDto.setUpdUser(userId);
					deviceInfoDto.setTimestamp(GrDate.getSysTimestamp());
					deviceInfoDao.insert(deviceInfoDto);
				} else if (cnt >= 1) {
					//該当UUIDがある場合は更新
					this.deviceInfoDao.updateMembarLoginDeviceToken(companyCdInt, deviceUuid, userId,
							USER_DEVICE_INFO_UPD, token);

				}

				//tokenの結果への格納
				DeviceInfoDto deviceInfodto = this.deviceInfoDao.selectByCompanyCdDeviceuuid(companyCdInt, userId,
						deviceUuid);

				//トークンを結果に格納
				resultMap.put(PARAM_TOKEN, covertNullIntoBlank(deviceInfodto.getDeviceToken()));
			}
		}

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultMap);
	}

}
