package jp.co.groony.hm.web.hmms.hmms084;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;

/**
 * バージョン情報確認ロジッククラス
 * @author k.sekihara
 *
 */
public class VerInfoConfirmationLogic extends ResponseCreatorLogic {
	/**
	 * パラメーターコード　基底バージョン(社内SNSアプリ)
	 */
	protected static final String PARAMCD_BASE_VER_SNS = "base_ver.jp.rinx.mens.sns";
	/**
	 * パラメーターコード　基底バージョン(ネット予約アプリ)
	 */
	protected static final String PARAMCD_BASE_VER_RESERVATION = "base_ver.jp.rinx.mens.reservation";
	/**
	 * 基底バージョンコード
	 */
	private String baseVerParaCd;
	/**
	 * 例外ログメッセージ(バージョン情報がない場合)
	 */
	private static final String EXCEPTION_VER_NG = "バージョン情報がありません。";
	/**
	 * 例外ログメッセージ(強制アップデート対象の場合)
	 */
	private static final String EXCEPTION_FORCE_UPD = "強制アップデート対象です。";
	/**
	 * デバイス情報　デバイスOS文字長
	 */
	private static final int DEVICEINFO_DEVICE_OS_LENGTH = 32;
	/**
	 * デバイス情報　デバイスOSバージョン文字長
	 */
	private static final int DEVICEINFO_DEVICE_OS_VERSION_LENGTH = 32;
	/**
	 * デバイス情報　デバイス名の文字長
	 */
	private static final int DEVICEINFO_DEVICE_NAME_VERSION_LENGTH = 32;
	/**
	 * デバイス情報　アプリバージョン文字長
	 */
	private static final int DEVICEINFO_APP_VERSION_LENGTH = 16;
	/**
	 * デバイス情報　PUSH用オブジェクトIDの文字長
	 */
	private static final int DEVICEINFO_PUSH_OBJECT_ID_LENGTH = 32;
	/**
	 * デバイス情報更新時ユーザー名(device_uuid一致時)
	 */
	private static final String USER_DEVICE_INFO_UPD = "device_uuid";

	/**
	 * バージョン情報確認レスポンス取得
	 *  @param request
	 * @return　JSON方式に変換したレスポンス
	 * @throws Exception 
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {

		//パラメーター取得
		String deviceUUID = request.getParameter(PARAM_ITEM_U);
		String deviceOS = request.getParameter(PARAM_ITEM_O);
		String deviceOSVersion = request.getParameter(PARAM_ITEM_V);
		String deviceName = request.getParameter(PARAM_ITEM_D);
		String appVer = request.getParameter(PARAM_ITEM_A);
		String pushObjectId = request.getParameter(PARAM_ITEM_P);

		//会社コード取得			
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();

		//必須パラメーターが設定されていない場合、
		if (isEmpty(deviceUUID) || isEmpty(deviceOS) || isEmpty(deviceOSVersion)
				|| isEmpty(deviceName) || isEmpty(appVer) || isEmpty(pushObjectId)
				|| isEmpty(companyCd)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		//パラメータ長さチェック(チェックしないとUpdate文でSQLエラーとなる可能性があるため)
		if (deviceOS.length() > DEVICEINFO_DEVICE_OS_LENGTH
				|| deviceOSVersion.length() > DEVICEINFO_DEVICE_OS_VERSION_LENGTH
				|| deviceName.length() > DEVICEINFO_DEVICE_NAME_VERSION_LENGTH
				|| appVer.length() > DEVICEINFO_APP_VERSION_LENGTH
				|| pushObjectId.length() > DEVICEINFO_PUSH_OBJECT_ID_LENGTH) {
			//パラメータの文字長がDBの制限値より長い場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		//基底バージョン情報取得。取得できない場合はシステムエラー扱いとする。			
		String baseVersion = paramMastDao.selectById(baseVerParaCd).getParamValue();
		if (isEmpty(baseVersion)) {
			throw new Exception(EXCEPTION_VER_NG);
		}

		//アプリバージョンを基底バージョンと比較し、下回っていた場合例外処理とする。
		String[] baseVersplit = baseVersion.split("\\.", 0);
		String[] appVersplit = appVer.split("\\.", 0);
		int i = 0;
		for (String baseVer : baseVersplit) {
			if (!GrStr.isMatchRegularExpression(appVersplit[i], HmConst.PATTERN_HNKAKU_SUJI)) {
				//入力バージョンが数字で設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);

			}
			if (Integer.parseInt(appVersplit[i]) < Integer.parseInt(baseVer)) {
				throw new AppVersionException(EXCEPTION_FORCE_UPD);
			} else if (Integer.parseInt(appVersplit[i]) > Integer.parseInt(baseVer)) {
				break;
			}
			i = i + 1;
		}

		//デバイス情報の格納
		deviceInfoDao.updateDeviceInfo(Integer.parseInt(companyCd), deviceUUID, deviceOS,
				deviceOSVersion, deviceName, appVer, pushObjectId, USER_DEVICE_INFO_UPD);

		//バージョンを正常に取得できた場合result_cd=0、message=空、結果=空のレスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, RESULT_BLANK);

	}

	/**
	 * baseVerParaCdをセットする
	 * @param baseVerParaCd
	 */
	public void setBaseVerParaCd(String baseVerParaCd) {
		this.baseVerParaCd = baseVerParaCd;
	}

}
