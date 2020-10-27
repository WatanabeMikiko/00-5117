package jp.co.groony.hm.web.hmms.hmms084;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.FavoriteListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

/**
 * お気に入り情報更新ロジッククラス
 * @author k.sekihara
 *
 */
public class FavoriteInfoUpdatingLogic extends ResponseCreatorLogic {

	/**
	 * お気に入り情報更新レスポンス取得
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		//パラメーター取得
		String token = request.getParameter(PARAM_ITEM_T);
		String updType = request.getParameter(PARAM_ITEM_P);
		String favoriteUserId = request.getParameter(PARAM_ITEM_V);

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

		HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(companyCdInt, favoriteUserId);
		if (hansokuUserDto == null) {
			//お気に入りユーザーが販促アプリユーザテーブルにいない場合result_cd=2、message="該当するメンバーがいません" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER, RESULT_BLANK);
		}

		FavoriteListDto favoriteListDto = favoriteListDao.selectById(companyCdInt, userId, favoriteUserId);
		if (updType.equals(UPD_TYPE_INSERT)) {
			//追加時			
			if (favoriteListDto == null) {
				FavoriteListDto insertFavoriteListDto = new FavoriteListDto();
				insertFavoriteListDto.setCompanyCd(companyCdInt);
				insertFavoriteListDto.setHaUserId(userId);
				insertFavoriteListDto.setFavoriteId(favoriteUserId);
				insertFavoriteListDto.setRegUser(userId);
				insertFavoriteListDto.setRegDate(GrDate.getSysTimestamp());
				insertFavoriteListDto.setUpdUser(userId);
				insertFavoriteListDto.setTimestamp(GrDate.getSysTimestamp());
				favoriteListDao.insert(insertFavoriteListDto);
			}
		} else if (updType.equals(UPD_TYPE_DELETE)) {
			//削除時
			if (favoriteListDto != null) {
				favoriteListDao.deletefavoriteList(companyCdInt, userId, favoriteUserId);
			}
		}
		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, RESULT_BLANK);
	}

}
