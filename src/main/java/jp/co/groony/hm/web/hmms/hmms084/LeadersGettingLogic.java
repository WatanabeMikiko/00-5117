package jp.co.groony.hm.web.hmms.hmms084;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PostFilesDto;

/**
 *  幹部一覧取得ロジッククラス
 * @author k.sekihara
 *
 */
public class LeadersGettingLogic extends ResponseCreatorLogic {

	/**
	 * パラメーター	 ユーザーリスト
	 */
	private static final String RES_PARAM_USER_LIST = "user_list";
	/**
	 * パラメーター	 ユーザーID
	 */
	private static final String RES_PARAM_U_ID = "u_id";
	/**
	 * パラメーター	 ユーザー名
	 */
	private static final String RES_PARAM_USER_NAME = "user_name";
	/**
	 * パラメーター	 所属店舗
	 */
	private static final String RES_PARAM_BELONG_OFFICE = "belong_office";
	/**
	 * パラメーター	 職種
	 */
	private static final String RES_PARAM_USER_ROLE = "user_role";
	/**
	 * パラメーター	 画像ファイル
	 */
	private static final String RES_PARAM_PROFILE_IMAGE = "profile_image";
	/**
	 * パラメーター	 ファイルurl(幹部画像)
	 */
	private static final String RES_PARAM_URL = "url";
	/**
	 * パラメーター	 ファイルID(幹部画像)
	 */
	private static final String RES_PARAM_FILE_ID = "file_id";

	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		//パラメーター取得
		String token = request.getParameter(PARAM_ITEM_T);
		Integer limit = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_L)) != null) {
			limit = Integer.parseInt(request.getParameter(PARAM_ITEM_L));
		}

		Integer offset = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_O)) != null) {
			offset = Integer.parseInt(request.getParameter(PARAM_ITEM_O));
		}

		//会社コード取得			
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();

		//必須パラメーターが設定されていない場合、
		if (isEmpty(companyCd) || isEmpty(token)) {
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

		//幹部情報を取得する
		List<HansokuUserDto> hansokuUserDtoList = hansokuUserDao.selectByLeaders(companyCdInt, limit, offset);

		//幹部情報を格納
		List<HashMap<String, Object>> daraArrayToMapList = dataArrayToMapList(companyCdInt, hansokuUserDtoList);

		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		resultmap.put(PARAM_DATA_ARRAY, daraArrayToMapList);

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);
	}

	/**
	 * dataArrayをHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<HansokuUserDto>
	 * @return　詰め替えたアルバム情報
	 * @throws Exception 
	 */
	private List<HashMap<String, Object>> dataArrayToMapList(Integer companyCd,
			List<HansokuUserDto> leaderDtoList) throws Exception {

		List<HashMap<String, Object>> dataArrayList = new ArrayList<HashMap<String, Object>>();
		List<HashMap<String, Object>> leadersToMapList = leadersToMapList(companyCd, leaderDtoList);
		HashMap<String, Object> leadersToMap = new HashMap<String, Object>();
		leadersToMap.put(RES_PARAM_USER_LIST, leadersToMapList);

		PostFilesDto postFilesDto = postFilesDao.selectByPostId2(companyCd, POST_TYPE_KANBU_LIST, 0);
		if (postFilesDto != null) {
			leadersToMap.put(RES_PARAM_URL, getPostFileUrl(postFilesDto));
			leadersToMap.put(RES_PARAM_FILE_ID, covertNullIntoBlank(postFilesDto.getFileId()));
		}

		dataArrayList.add(leadersToMap);
		return dataArrayList;
	}

	/**
	 * 幹部情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<HansokuUserDto>
	 * @return　詰め替えたアルバム情報
	 * @throws Exception 
	 */
	private List<HashMap<String, Object>> leadersToMapList(Integer companyCd,
			List<HansokuUserDto> leadersDtoList) throws Exception {

		List<HashMap<String, Object>> leadersList = new ArrayList<HashMap<String, Object>>();

		for (HansokuUserDto leadersDto : leadersDtoList) {
			HashMap<String, Object> leadersMap = new HashMap<String, Object>();
			//ユーザID格納
			leadersMap.put(RES_PARAM_U_ID, covertNullIntoBlank(leadersDto.getHaUserId()));
			//ユーザ名格納
			leadersMap.put(RES_PARAM_USER_NAME, covertNullIntoBlank(leadersDto.getHaUserName()));
			//所属店舗格納
			leadersMap.put(RES_PARAM_BELONG_OFFICE, covertNullIntoBlank(leadersDto.getTenpoGroupName()));
			//職種
			leadersMap.put(RES_PARAM_USER_ROLE, covertNullIntoBlank(leadersDto.getUserRoleName()));
			//画像ファイル
			if (!isEmpty(leadersDto.getHaUserImage())) {
				//画像ファイル名が空もしくはnullではない場合は画像ファイルのURIを取得する

				String userImgUrl =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
								HmConst.COMPANY_FOLDER_NAME + File.separator +
								leadersDto.getCompanyCd() + File.separator +
								HmConst.USER_FOLDER_NAME + File.separator +
								leadersDto.getHaUserDataDir() + File.separator +
								HmConst.USER_IMG_FOLDER_NAME + File.separator +
								leadersDto.getHaUserImage();
				leadersMap.put(RES_PARAM_PROFILE_IMAGE, userImgUrl);
			} else {
				leadersMap.put(RES_PARAM_PROFILE_IMAGE, PARAM_BLANK);
			}
			leadersList.add(leadersMap);
		}
		return leadersList;
	}

}
