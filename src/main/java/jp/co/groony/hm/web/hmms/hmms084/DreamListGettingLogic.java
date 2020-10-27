package jp.co.groony.hm.web.hmms.hmms084;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.PersonalGoalsDto;
import jp.co.groony.hm.dto.PostFilesDto;

/**
 * 夢リスト取得ロジッククラス
 * @author k.sekihara
 *
 */
public class DreamListGettingLogic extends ResponseCreatorLogic {

	/**
	 * パラメーター　夢リスト
	 */
	private static final String PARAM_DREAM_LIST = "dream_list";
	/**
	 * パラメーター　表示順
	 */
	private static final String PARAM_DSP_NO = "dsp_no";
	/**
	 * パラメーター　夢ID
	 */
	private static final String PARAM_DREAM_ID = "dream_id";
	/**
	 * パラメーター　夢期限
	 */
	private static final String PARAM_DREAM_DATE = "dream_date";
	/**
	 * パラメーター　タイトル
	 */
	private static final String PARAM_DREAM_BODY = "dream_body";
	/**
	 * パラメーター　memo
	 */
	private static final String PARAM_DREAM_MEMO = "memo";
	/**
	 * パラメーター　達成フラグ
	 */
	private static final String PARAM_COMP_FLAG = "comp_flag";

	/**
	 * 夢リスト取得レスポンス作成
	 * @param request
	 * @return　JSON方式に変換したレスポンス
	 * @throws Exception 
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		HashMap<String, Object> resultmap = new HashMap<String, Object>();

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

		//デバイス情報からユーザーID(識別子(文字))を取得
		String userId = deviceInfoDto.getIdString();

		//夢ID取得
		String dreamId = convertParaInToNull(request.getParameter(PARAM_ITEM_I));
		Integer dreamIdInt = null;
		if (dreamId != null) {
			dreamIdInt = Integer.parseInt(dreamId);
		}

		//会社コードとユーザIDから夢リストを取得
		List<PersonalGoalsDto> personalGoalsDtoList = personalGoalsDao.selectByCompanyCdUserId(companyCdInt,
				userId, dreamIdInt, limit, offset);

		//夢リスト取得および格納
		List<HashMap<String, Object>> personalGoalsToMapList = personalGoalsToMap(companyCdInt,
				personalGoalsDtoList);
		resultmap.put(PARAM_DREAM_LIST, personalGoalsToMapList);

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);

	}

	/**
	 * 夢リストをHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<PersonalGoalsDto>
	 * @return　詰め替えた夢リスト
	 * @throws Exception 
	 */
	private List<HashMap<String, Object>> personalGoalsToMap(Integer companyCd,
			List<PersonalGoalsDto> personalGoalsDtoList) throws Exception {

		List<HashMap<String, Object>> personalGoalsList = new ArrayList<HashMap<String, Object>>();

		for (PersonalGoalsDto personalGoalsDto : personalGoalsDtoList) {
			HashMap<String, Object> personalGoalsMap = new HashMap<String, Object>();

			//表示順格納
			personalGoalsMap.put(PARAM_DSP_NO, personalGoalsDto.getDispOrder());
			//夢ID格納
			personalGoalsMap.put(PARAM_DREAM_ID, personalGoalsDto.getGoalId());
			//夢期限格納
			personalGoalsMap.put(PARAM_DREAM_DATE, covertNullIntoBlank(personalGoalsDto.getExpirationDate()));
			//タイトル
			personalGoalsMap.put(PARAM_DREAM_BODY, covertNullIntoBlank(personalGoalsDto.getGoalBody()));
			//memo
			personalGoalsMap.put(PARAM_DREAM_MEMO, covertNullIntoBlank(personalGoalsDto.getMemo()));
			//達成フラグ
			personalGoalsMap.put(PARAM_COMP_FLAG, personalGoalsDto.isCompletedFlag());
			//url
			PostFilesDto postFilesDto = postFilesDao.selectByPostId2(companyCd,
					ResponseCreatorLogic.POST_TYPE_DREAM_LIST, personalGoalsDto.getGoalId());

			if (postFilesDto != null) {
				String url =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
								HmConst.COMPANY_FOLDER_NAME + File.separator +
								companyCd + File.separator +
								SNS_UP_FOLDER_NAME + File.separator +
								postFilesDto.getFileName();
				personalGoalsMap.put(PARAM_URL, url);
				//ファイルID
				personalGoalsMap.put(PARAM_FILE_ID, postFilesDto.getFileId());
			} else {
				personalGoalsMap.put(PARAM_URL, PARAM_BLANK);
				//ファイルID
				personalGoalsMap.put(PARAM_FILE_ID, PARAM_BLANK);
			}			
			personalGoalsList.add(personalGoalsMap);
		}
		return personalGoalsList;
	}

}
