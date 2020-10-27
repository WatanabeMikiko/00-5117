package jp.co.groony.hm.web.hmms.hmms084;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.FavoriteListDto;
import jp.co.groony.hm.dto.HansokuUserDto;

/**
 * お気に入り情報取得ロジッククラス
 * @author k.sekihara
 *
 */
public class FavoriteInfoGettingLogic extends ResponseCreatorLogic {

	/**
	 * パラメーター ユーザーID
	 */
	private static final String PARAM_U_ID = "u_id";
	/**
	 * パラメーター ユーザー名
	 */
	private static final String PARAM_U_NAME = "u_name";

	/**
	 * お気に入り情報取得レスポンス取得
	 * @param request
	 * @return
	 * @throws Exception
	 */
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
		//デバイス情報からユーザーID(識別子(文字))を取得
		String userId = deviceInfoDto.getIdString();

		//お気に入り情報取得および格納
		List<FavoriteListDto> favoriteListDtoList = favoriteListDao.selectByUserid(companyCdInt, userId, limit, offset);
		List<HashMap<String, Object>> favoriteInfoToMapList = favoriteInfoToMap(companyCdInt, favoriteListDtoList);
		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		resultmap.put(PARAM_DATA_ARRAY, favoriteInfoToMapList);

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);
	}

	/**
	 * お気に入りユーザ情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<FavoriteListDto>
	 * @return　詰め替えたお気に入りユーザ情報
	 * @throws Exception 
	 */
	private List<HashMap<String, Object>> favoriteInfoToMap(Integer companyCd,
			List<FavoriteListDto> favoriteListDtoList) throws Exception {

		List<HashMap<String, Object>> favoriteList = new ArrayList<HashMap<String, Object>>();

		for (FavoriteListDto favoriteListDto : favoriteListDtoList) {
			HashMap<String, Object> favoriteListMap = new HashMap<String, Object>();

			HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(companyCd, favoriteListDto.getFavoriteId());

			if (hansokuUserDto != null) {
				//お気に入りユーザID格納
				favoriteListMap.put(PARAM_U_ID, hansokuUserDto.getHaUserId());

				//お気に入りユーザ名格納
				favoriteListMap.put(PARAM_U_NAME, hansokuUserDto.getHaUserName());

				favoriteList.add(favoriteListMap);
			}
		}
		return favoriteList;
	}

}
