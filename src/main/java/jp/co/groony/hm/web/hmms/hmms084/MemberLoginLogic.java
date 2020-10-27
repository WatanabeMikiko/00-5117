package jp.co.groony.hm.web.hmms.hmms084;

import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrDate;

/**
 * 会員ログインロジッククラス
 * @author k.nishikawa
 */
public class MemberLoginLogic extends ResponseCreatorLogic {
	/**
	 * パラメーター　トークン
	 */
	private static final String PARAM_TOKEN = "token";
	/**
	 * 識別子(文字)デフォルト値
	 */
	private static final String ID_STRING_DEFALT = " ";

	/**
	 * 会員ログインレスポンス作成
	 * @param request
	 * @return　JSON方式に変換したレスポンス
	 * @throws Exception
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		HashMap<String, Object> resultMap = null;

		//パラメーター取得
		String memberId = request.getParameter(PARAM_ITEM_I);
		String birthday = request.getParameter(PARAM_ITEM_P);
		String tenpoCd = request.getParameter(PARAM_ITEM_O);
		String deviceUuid = request.getParameter(PARAM_ITEM_U);

		//会社コード取得
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();

		//必須パラメーターが設定されていない場合、
		if (isEmpty(companyCd) || isEmpty(memberId) || isEmpty(birthday) ||isEmpty(tenpoCd) || isEmpty(deviceUuid)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		//会員ＩＤで顧客を抽出
		int companyCdInt = Integer.parseInt(companyCd);
		int memberIdInt = Integer.parseInt(memberId);
		int tenpoCdInt = Integer.parseInt(tenpoCd);
		KokyakuDto kokyakuDto = this.kokyakuDao.selectById(companyCdInt, memberIdInt);

		if (kokyakuDto == null) {

			//メンバーがいない場合はresult_cd=2、message="該当する会員がいません。" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER_RESERVATION, RESULT_BLANK);

		} else {

			//会員ＩＤ、パスワードでログイン会員を抽出
			kokyakuDto = this.kokyakuDao.selectMemberCertificationData(companyCdInt, memberIdInt, birthday, tenpoCdInt);

			if (kokyakuDto == null) {
				//会員ＩＤ、店舗、生年月日が一致しない場合result_cd=2、message="店舗もしくは生年月日が一致しません。" 結果=空のレスポンスを返す
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_TENPO_BIRTHDAY, RESULT_BLANK);
			} else {
				//ログインユーザーがいた場合はresult_cd=0、message=空、結果トークンのレスポンスを返す

				//tokenの生成
				String token = this.getDeviceToken();

				//tokenの保存
				DeviceInfoDto deviceInfoDto = deviceInfoDao.selectById(companyCdInt, DEVICE_INFO_INFO_TYPE_KOKYAKU, ID_STRING_DEFALT, memberIdInt, deviceUuid);

				if (null == deviceInfoDto) {
					//該当UUIDがない場合は追加
					deviceInfoDto = new DeviceInfoDto();
					deviceInfoDto.setCompanyCd(companyCdInt);
					deviceInfoDto.setInfoType(DEVICE_INFO_INFO_TYPE_KOKYAKU);
					deviceInfoDto.setIdString(ID_STRING_DEFALT);
					deviceInfoDto.setIdNumber(memberIdInt);
					deviceInfoDto.setDeviceUuid(deviceUuid);
					deviceInfoDto.setDeviceToken(token);
					deviceInfoDto.setRegUser(memberId);
					deviceInfoDto.setRegDate(GrDate.getSysTimestamp());
					deviceInfoDto.setUpdUser(memberId);
					deviceInfoDto.setTimestamp(GrDate.getSysTimestamp());
					deviceInfoDao.insert(deviceInfoDto);
				} else {
					//該当UUIDがある場合は更新
					deviceInfoDto.setDeviceToken(token);
					deviceInfoDto.setUpdUser(USER_DEVICE_INFO_UPD);
					this.deviceInfoDao.update(deviceInfoDto);
				}

				resultMap = new HashMap<String, Object>();
				//トークンを結果に格納
				resultMap.put(PARAM_TOKEN, covertNullIntoBlank(token));
			}
		}

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultMap);
	}

}
