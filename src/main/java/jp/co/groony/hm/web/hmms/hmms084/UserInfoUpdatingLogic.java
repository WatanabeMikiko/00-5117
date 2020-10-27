package jp.co.groony.hm.web.hmms.hmms084;

import java.io.IOException;
import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.ExtendedProfileDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

/**
 * ユーザー情報更新ロジッククラス
 * @author k.nishikawa
 *
 */
public class UserInfoUpdatingLogic extends ResponseCreatorLogic {

	/**
	 * ユーザー情報更新レスポンス作成
	 * @param request
	 * @return　JSON方式に変換したレスポンス
	 * @throws Exception
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		// リクエストパラメータ取得
		RequestParameter reqParams = getRequestParameter(request);

		// リクエストパラメータチェック
		String checkeResult = checkRequestParameter(reqParams);
		if (null != checkeResult) {
			return checkeResult;
		}

		//トークンからデバイス情報を取得
		DeviceInfoDto deviceInfoDto = this.deviceInfoDao.selectByCompanyCdToken(reqParams.getCompnayCdInt(), reqParams.token);
		if (deviceInfoDto == null) {
			//デバイス情報を取得できなかった場合result_cd=2、message="該当するメンバーがいません" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER, RESULT_BLANK);
		}

		// ユーザーID取得
		reqParams.userId = deviceInfoDto.getIdString();

		// 更新処理実行
		HashMap<String, Object> resultmap = doUpdate(reqParams);

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);

	}

	/**
	 * @inheritDoc
	 */
	@Override
	protected RequestParameter getRequestParameter(HttpServletRequest request) {
		RequestParameter reqParams = super.getRequestParameter(request);
		// 更新タイプ
		reqParams.updateType = request.getParameter(PARAM_ITEM_P);
		// 更新項目
		reqParams.updateItems = request.getParameterValues(PARAM_ITEM_C);
		// 更新値
		reqParams.updateValues = request.getParameterValues(PARAM_ITEM_V);
		return reqParams;
	}

	/**
	 * 更新処理
	 * @param companyCdInt
	 * @param tenpoCdInt
	 * @param limitInt
	 * @param offsetInt
	 * @return
	 * @throws Exception
	 * @throws IOException
	 */
	private HashMap<String, Object> doUpdate(RequestParameter reqParams) throws Exception, IOException {
		if (null != reqParams.updateItems) {
			// リクエストパラメータ分繰り返す(c, vの数分)
			for (int i = 0; i < reqParams.updateItems.length; i++) {
				// 更新項目取得
				String updateItem = reqParams.updateItems[i];
				// 更新値取得
				String updateValue = reqParams.updateValues[i];

				// 更新項目が"1"(性別)の場合、販売促進アプリユーザの性別を更新
				if (UPDATE_ITEM_SEX.equals(updateItem)) {
					// 販促ユーザ情報取得
					HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(reqParams.getCompnayCdInt(), reqParams.userId);
					// 性別更新
					if (null != hansokuUserDto) {
						// 販促ユーザー更新
						updateHansokuUser(reqParams, hansokuUserDto, updateValue);
					}
				// 更新項目が上記以外の場合、リクエストパラメータの更新項目に該当する拡張プロフィールを更新
				} else {
					// 更新項目が"2"(パーソナルカラー)の場合、検索用拡張IDに"0000000000"(パーソナルカラー)を設定
					if (UPDATE_ITEM_PERSONAL_COLOR.equals(updateItem)) {
						updateItem = EX_ID_PARSONAL_COLOR;
					}
					// 拡張プロフィール取得
					ExtendedProfileDto extendedProfileDto = extendedProfileDao.selectById(reqParams.getCompnayCdInt(), reqParams.userId, updateItem);
					// 更新対象の拡張プロフィールが存在する場合、拡張プロフィールを更新
					if (null != extendedProfileDto) {
						// 拡張プロフィール更新
						updateExtendedProfile(reqParams, extendedProfileDto, updateValue);
					// 更新対象の拡張プロフィールが存在しない場合、新規で拡張プロフィールを登録する
					} else {
						// 拡張プロフィール登録
						insertExtendedProfile(reqParams, updateItem, updateValue);
					}
				}
			}
		}

		return null;
	}

	/**
	 * 販促ユーザー更新
	 * @param reqParams
	 * @param hansokuUserDto
	 * @param updateValue
	 */
	protected void updateHansokuUser(RequestParameter reqParams, HansokuUserDto hansokuUserDto, String updateValue) {
		if (RESULT_EX_SEX_MAN.equals(updateValue)) {
			hansokuUserDto.setHaUserSex(EX_SEX_CODE_MAN);
			hansokuUserDto.setUpdUser(reqParams.userId);
			// ユーザー情報更新
			hansokuUserDao.update(hansokuUserDto);
		} else if (RESULT_EX_SEX_WOMAN.equals(updateValue)) {
			hansokuUserDto.setHaUserSex(EX_SEX_CODE_WOMAN);
			hansokuUserDto.setUpdUser(reqParams.userId);
			// ユーザー情報更新
			hansokuUserDao.update(hansokuUserDto);
		}
	}

	/**
	 * 拡張プロフィール更新
	 * @param reqParams
	 * @param extendedProfileDto
	 * @param updateValue
	 */
	protected void updateExtendedProfile(RequestParameter reqParams, ExtendedProfileDto extendedProfileDto,
			String updateValue) {
		// 拡張プロフィール更新値設定
		extendedProfileDto.setExtendedValue(updateValue);
		extendedProfileDto.setUpdUser(reqParams.userId);
		// 拡張プロフィール更新
		extendedProfileDao.update(extendedProfileDto);
	}

	/**
	 * 拡張プロフィール登録
	 * @param reqParams
	 * @param updateItem
	 * @param updateValue
	 */
	protected void insertExtendedProfile(RequestParameter reqParams, String updateItem, String updateValue) {
		ExtendedProfileDto extendedProfileDto = new ExtendedProfileDto();
		// 会社コード
		extendedProfileDto.setCompanyCd(reqParams.getCompnayCdInt());
		// ユーザID
		extendedProfileDto.setHaUserId(reqParams.userId);
		// 拡張ID
		extendedProfileDto.setExtendedId(updateItem);
		// 拡張内容
		extendedProfileDto.setExtendedValue(updateValue);
		// 登録ユーザ
		extendedProfileDto.setRegUser(reqParams.userId);
		// 登録日時
		extendedProfileDto.setRegDate(GrDate.getSysTimestamp());
		// 更新ユーザ
		extendedProfileDto.setUpdUser(reqParams.userId);
		// 更新日時
		extendedProfileDto.setTimestamp(GrDate.getSysTimestamp());
		// 拡張プロフィール登録
		extendedProfileDao.insert(extendedProfileDto);
	}

}
