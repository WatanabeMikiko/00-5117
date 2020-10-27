package jp.co.groony.hm.web.hmms.hmms084;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.ExtendedProfileDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PostFilesDto;

/**
 * ユーザー情報取得ロジッククラス
 * @author k.sekihara
 *
 */
public class UserInfoGettingLogic extends ResponseCreatorLogic {

	/**
	　* 画像ファイル　空
	　*/
	private static final String PROFILE_IMAGE_BLANK = "";
	/**
	 * パラメーター　ユーザID
	 */
	private static final String PARAM_USER_ID = "user_id";
	/**
	 * パラメーター　ユーザ名
	 */
	private static final String PARAM_USER_NAME = "user_name";
	/**
	 * パラメーター　所属店舗
	 */
	private static final String PARAM_BELONG_OFFICE = "belong_office";
	/**
	 * パラメーター　ユーザー区分
	 */
	private static final String PARAM_USER_TYPE = "user_type";
	/**
	 * パラメーター　ユーザーの性別
	 */
	private static final String PARAM_USER_SEX = "user_sex";
	/**
	 * パラメーター　画像ファイル
	 */
	private static final String PARAM_PROFILE_IMAGE = "profile_image";
	/**
	 * パラメーター　拡張プロフィール
	 */
	private static final String PARAM_EX_PROFILE = "ex_profile";
	/**
	 * パラメーター　拡張ID
	 */
	private static final String PARAM_EX_ID = "ex_id";
	/**
	 * パラメーター	 項目名
	 */
	private static final String PARAM_TITLE = "title";
	/**
	 * パラメーター	 プロフィール値
	 */
	private static final String PARAM_VALUE = "value";
	/**
	 * パラメーター	 パーソナルカラー
	 */
	private static final String PARAM_P_COLOR = "p_color";
	/**
	 * パラメーター	 職種
	 */
	private static final String PARAM_USER_ROLE = "user_role";
	/**
	 * パラメーター	 幹部フラグ
	 */
	private static final String PARAM_EXECUTIVE_FLG = "executive_flg";
	/**
	 * パラメーター	 売上表示フラグ
	 */
	private static final String PARAM_SAL_DISP_FLG = "sal_disp_flg";
	/**
	 * 拡張プロフィール拡張ID(パーソナルカラー用)　
	 */
	private static final String EX_ID_PARSONAL_COLOR = "0000000000";
	/**
	 * 拡張プロフィール用汎用コード　
	 */
	private static final String EX_HANYOU_CODE = "0000000152";
	/**
	 * 拡張プロフィール非表示用表示順　
	 */
	private static final Integer EX_DSP_ORDER_NONDSP = 999;
	/**
	 * 拡張プロフィール性別コード(男性)　
	 */
	private static final String EX_SEX_CODE_MAN = "1";
	/**
	 * 拡張プロフィール性別コード(女性)
	 */
	private static final String EX_SEX_CODE_WOMAN = "2";
	/**
	 * 結果表示用拡張プロフィール性別(男性)　
	 */
	private static final String RESULT_EX_SEX_MAN = "男性";
	/**
	 * 結果表示用拡張プロフィール性別(女性)　
	 */
	private static final String RESULT_EX_SEX_WOMAN = "女性";

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;
	/**
	 * 汎用マスタ(会社単位)DAO
	 */
	public CHanyouMastDao cHanyouMastDao;

	/**
	 * ユーザー情報取得レスポンス取得
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		HashMap<String, Object> resultmap = new HashMap<String, Object>();

		//パラメーター取得
		String token = request.getParameter(PARAM_ITEM_T);
		String userIdPara = request.getParameter(PARAM_ITEM_U);

		//会社コード取得
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();
		//必須パラメーターが設定されていない場合、
		if (isEmpty(companyCd) || isEmpty(token)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		if (!isEmpty(userIdPara)) {
			//入力フィールドの文字長チェック
			if (userIdPara.length() > HANSOKU_USERID_LENGTH) {
				//入力フィールドの文字長がDBの制限値を超えていた場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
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

		//ユーザーID指定(Uパラメーター)がない場合はデバイス情報からユーザーID(識別子(文字))を取得
		String userId = null;
		if (isEmpty(userIdPara)) {
			userId = deviceInfoDto.getIdString();
		} else {
			userId = userIdPara;
		}

		//ユーザーIDからユーザ情報取得し結果に格納
		HansokuUserDto hansokuUserDto = hansokuUserDao.selectById3(companyCdInt, userId);
		if (hansokuUserDto == null) {
			//ユーザ情報を取得できなかった場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		//ユーザID格納
		resultmap.put(PARAM_USER_ID, covertNullIntoBlank(hansokuUserDto.getHaUserId()));
		//ユーザ名格納
		resultmap.put(PARAM_USER_NAME, covertNullIntoBlank(hansokuUserDto.getHaUserName()));

		//所属店舗を取得し、格納
		resultmap.put(PARAM_BELONG_OFFICE, covertNullIntoBlank(hansokuUserDto.getTenpoGroupName()));

		//ユーザ名区分格納
		resultmap.put(PARAM_USER_TYPE, covertNullIntoBlank(hansokuUserDto.getRoleKbn()));

		//画像ファイル
		if (!isEmpty(hansokuUserDto.getHaUserImage())) {
			//画像ファイル名が空もしくはnullではない場合は画像ファイルのURIを取得する

			String userImgUrl =
					hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
							HmConst.COMPANY_FOLDER_NAME + File.separator +
							hansokuUserDto.getCompanyCd() + File.separator +
							HmConst.USER_FOLDER_NAME + File.separator +
							hansokuUserDto.getHaUserDataDir() + File.separator +
							HmConst.USER_IMG_FOLDER_NAME + File.separator +
							hansokuUserDto.getHaUserImage();
			resultmap.put(PARAM_PROFILE_IMAGE, userImgUrl);
		} else {
			resultmap.put(PARAM_PROFILE_IMAGE, PROFILE_IMAGE_BLANK);
		}

		//ユーザ性別格納
		String haUserSex = null;
		if (hansokuUserDto.getHaUserSex() != null) {
			if (hansokuUserDto.getHaUserSex().equals(EX_SEX_CODE_MAN)) {
				haUserSex = RESULT_EX_SEX_MAN;
			} else if (hansokuUserDto.getHaUserSex().equals(EX_SEX_CODE_WOMAN)) {
				haUserSex = RESULT_EX_SEX_WOMAN;
			}
		}
		resultmap.put(PARAM_USER_SEX, covertNullIntoBlank(haUserSex));

		//拡張プロフィール取得および格納
		List<ExtendedProfileDto> extendedProfileDtoList = extendedProfileDao.selectByCompanyCdUserId(companyCdInt,
				userId, EX_HANYOU_CODE, EX_DSP_ORDER_NONDSP);
		List<HashMap<String, Object>> extendedProfileToMapList = extendedProfileToMap(companyCdInt,
				extendedProfileDtoList);
		resultmap.put(PARAM_EX_PROFILE, extendedProfileToMapList);

		//パーソナルカラー取得
		ExtendedProfileDto extendedProfileDto = extendedProfileDao.selectById(companyCdInt, userId,
				EX_ID_PARSONAL_COLOR);

		if (extendedProfileDto != null) {
			resultmap.put(PARAM_P_COLOR, covertNullIntoBlank(extendedProfileDto.getExtendedValue()));
		} else {
			resultmap.put(PARAM_P_COLOR, "");
		}

		//パーソナルファイルリスト取得
		List<PostFilesDto> postFilesDtoList = postFilesDao.selectByRegUser(companyCdInt,
				ResponseCreatorLogic.POST_TYPE_PERSONALFILE, userId);
		List<HashMap<String, Object>> postFilesToMapList = personalFilesToMap(companyCdInt, postFilesDtoList);
		resultmap.put(PARAM_FILE_LIST, postFilesToMapList);
		
		//職種を格納
		resultmap.put(PARAM_USER_ROLE, covertNullIntoBlank(hansokuUserDto.getUserRoleName()));
		//幹部フラグ格納
		resultmap.put(PARAM_EXECUTIVE_FLG, hansokuUserDto.isExecutiveFlg());
		//売上表示フラグ格納
		resultmap.put(PARAM_SAL_DISP_FLG, getSalDispFlg(companyCdInt, deviceInfoDto.getIdString(), hansokuUserDto.getTenpoGroupNo()));

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);
	}

	/**
	 * 売上表示フラグ取得
	 * @author kakuta
	 * 
	 * @param ユーザID
	 * @param 店舗グループNO
	 * @return
	 */
	private boolean getSalDispFlg(Integer companyCd, String userId, Integer tenpoGroupNo) {
		return this.hansokuUserDao.isRinxFeedTenpoGroup(companyCd, userId, tenpoGroupNo);
	}

	/**
	 * 拡張プロフィールをHashMapのリストに詰め替える
	 * @param  List<ExtendedProfileDto>
	 * @return　詰め替えた拡張プロフィール
	 * @throws Exception
	 */
	private List<HashMap<String, Object>> extendedProfileToMap(Integer companyCd,
			List<ExtendedProfileDto> extendedProfileDtoList) throws Exception {

		List<HashMap<String, Object>> extendedProfileMapList = new ArrayList<HashMap<String, Object>>();

		for (ExtendedProfileDto extendedProfileDto : extendedProfileDtoList) {
			HashMap<String, Object> extendedProfileMap = new HashMap<String, Object>();
			//拡張ID格納
			extendedProfileMap.put(PARAM_EX_ID, covertNullIntoBlank(extendedProfileDto.getExtendedId()));

			//項目名取得
			CHanyouMastDto cHanyouMastDto = cHanyouMastDao.selectById(companyCd, EX_HANYOU_CODE,
					extendedProfileDto.getExtendedId());
			extendedProfileMap.put(PARAM_TITLE, covertNullIntoBlank(cHanyouMastDto.getItemName()));

			//プロフィール値格納
			extendedProfileMap.put(PARAM_VALUE, covertNullIntoBlank(extendedProfileDto.getExtendedValue()));

			extendedProfileMapList.add(extendedProfileMap);
		}
		return extendedProfileMapList;
	}

	/**
	 * パーソナルファイル情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<PostFilesDto>
	 * @return　詰め替えたパーソナルファイル情報
	 * @throws Exception
	 */
	private List<HashMap<String, Object>> personalFilesToMap(Integer companyCd,
			List<PostFilesDto> PostFilesDtoList) throws Exception {

		List<HashMap<String, Object>> personalFilesMapList = new ArrayList<HashMap<String, Object>>();

		for (PostFilesDto postFilesDto : PostFilesDtoList) {
			HashMap<String, Object> personalFilesMap = new HashMap<String, Object>();
			String userImgDir =
					hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
							HmConst.COMPANY_FOLDER_NAME + File.separator +
							companyCd + File.separator +
							SNS_UP_FOLDER_NAME + File.separator;

			personalFilesMap.put(PARAM_URL, userImgDir + postFilesDto.getFileName());
			personalFilesMap.put(PARAM_FILE_ID, postFilesDto.getFileId());
			personalFilesMapList.add(personalFilesMap);
		}
		return personalFilesMapList;
	}
}
