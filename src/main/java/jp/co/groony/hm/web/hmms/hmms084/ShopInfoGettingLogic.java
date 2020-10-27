package jp.co.groony.hm.web.hmms.hmms084;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesRinxOfficeSummaryDto;

/**
 * 店舗情報取得ロジッククラス
 * @author k.nishikawa
 *
 */
public class ShopInfoGettingLogic extends ShopGettingLogic {

	/**
	 * パラメーター　店舗CD
	 */
	private static final String RES_PARAM_S_CD = "s_cd";
	/**
	 * パラメーター　店舗名
	 */
	private static final String RES_PARAM_S_NAME = "s_name";
	/**
	 * パラメーター　店舗バナー
	 */
	private static final String RES_PARAM_S_BANNER = "s_banner";
	/**
	 * パラメーター　当月売上
	 */
	private static final String RES_PARAM_C_SALES = "c_sales";
	/**
	 * パラメーター　前月売上
	 */
	private static final String RES_PARAM_P_SALES = "p_sales";
	/**
	 * パラメーター　月間最高売上
	 */
	private static final String RES_PARAM_MAX_SALES = "max_sales";
	/**
	 * パラメーター　月間最高新規単価
	 */
	private static final String RES_PARAM_MAX_UNIT = "max_unit";
	/**
	 * パラメーター　月間最高追加額
	 */
	private static final String RES_PARAM_MAX_ADD = "max_add";
	/**
	 * パラメーター　月間最高紹介人数
	 */
	private static final String RES_PARAM_MAX_INTRO = "max_intro";
	/**
	 * パラメーター　ユーザーリスト
	 */
	private static final String RES_PARAM_USER_LIST = "user_list";
	/**
	 * パラメーター　ユーザーID
	 */
	private static final String RES_PARAM_U_ID = "u_id";
	/**
	 * パラメーター　ユーザー名
	 */
	private static final String RES_PARAM_U_NAME = "u_name";
	/**
	 * パラメーター　ユーザーアイコン
	 */
	private static final String RES_PARAM_U_ICON = "u_icon";
	/**
	 * パラメーター　役割
	 */
	private static final String RES_PARAM_U_ROLE = "u_role";
	/**
	 * パラメーター　職種
	 */
	private static final String RES_PARAM_USER_ROLE = "user_role";
	/**
	 * パラメーター　売上表示フラグ
	 */
	private static final String RES_PARAM_SAL_DISP_FLG = "sal_disp_flg";
	/**
	 * メッセージ　該当する店舗がありません。
	 */
	private static final String MESSAGE_NG_SHOP_NOT_FOUND = "該当する店舗がありません。";
	/**
	 * 表示用権限(一般)
	 */
	private static final String DISP_USER_ROLE_NORMAL = "一般";
	/**
	 * 表示用権限(管理者)
	 */
	private static final String DISP_USER_ROLE_ADMIN = "管理者";

	/**
	 * 店舗一覧取得レスポンス作成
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
		DeviceInfoDto deviceInfoDto = this.deviceInfoDao.selectByCompanyCdToken(reqParams.getCompnayCdInt(),
				reqParams.token);
		if (deviceInfoDto == null) {
			//デバイス情報を取得できなかった場合result_cd=2、message="該当するメンバーがいません" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER, RESULT_BLANK);
		}
		// メンバーID取得
		reqParams.userId = deviceInfoDto.getIdString();

		// レスポンスデータ作成
		HashMap<String, Object> resultmap = createResponse(reqParams);

		if (resultmap.containsKey(MESSAGE_NG_SHOP_NOT_FOUND)) {
			//該当する店舗が存在しない場合はresult_cd=2、message="該当する店舗がありません" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_SHOP_NOT_FOUND, RESULT_BLANK);
		}

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);

	}

	/**
	 * リクエストパラメータチェック(共通 + 機能固有)
	 * @param reqParams
	 * @return
	 * @throws Exception
	 */
	@Override
	protected String checkRequestParameter(RequestParameter reqParams) throws Exception {
		// 共通パラメータチェック(必須項目)
		String checkResult = super.checkRequestParameter(reqParams);
		if (null != checkResult) {
			return checkResult;
		}

		//パラメータの店舗が設定されていない場合
		if (isEmpty(reqParams.tenpoCd)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="該当する店舗がありません" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_SHOP_NOT_FOUND, RESULT_BLANK);
		}

		return null;
	}

	/**
	 * レスポンスデータ作成
	 * @param companyCdInt
	 * @param tenpoCdInt
	 * @param limitInt
	 * @param offsetInt
	 * @return
	 * @throws Exception
	 * @throws IOException
	 */
	private HashMap<String, Object> createResponse(RequestParameter reqParams) throws Exception, IOException {
		// 店舗情報取得
		OfficeDto officeDto = officeDao.selectById(reqParams.getTenpoCdInt());
		if (null == officeDto) {
			//該当する店舗が存在しない場合はresult_cd=2、message="該当する店舗がありません" 結果=空のレスポンスを返す
			HashMap<String, Object> errMap = new HashMap<String, Object>();
			errMap.put(MESSAGE_NG_SHOP_NOT_FOUND, null);
			return errMap;
		}

		// 売上取得
		SalesRinxOfficeSummaryDto salesRinxOfficeSummaryDto = this.salesRinxOfficeSummaryDao.selectById(
				reqParams.getCompnayCdInt(), reqParams.getTenpoCdInt());

		// ユーザーリスト取得
		List<HansokuUserDto> hansokuUserDtoList = hansokuUserDao.selectByCompanyCdAndOfficeCdOrderDsp(
				reqParams.getCompnayCdInt(), reqParams.getTenpoCdInt(), reqParams.getOffsetInt(),
				reqParams.getLimitInt());

		// ユーザーリスト変換
		List<Map<String, Object>> usertList = dtoListToMapList(hansokuUserDtoList);

		HashMap<String, Object> resultmap = new HashMap<String, Object>();

		// 店舗CD設定
		resultmap.put(RES_PARAM_S_CD, covertNullIntoBlank(officeDto.getOfficeCd()));
		// 店舗名設定
		resultmap.put(RES_PARAM_S_NAME, covertNullIntoBlank(officeDto.getOfName()));
		// 店舗バナー設定
		resultmap.put(RES_PARAM_S_BANNER, getOfficeBannerUrl(officeDto));
		// 当月売上設定
		resultmap.put(RES_PARAM_C_SALES, covertNullIntoBlank(null == salesRinxOfficeSummaryDto ? 0
				: salesRinxOfficeSummaryDto.getCurrentMonthSales()));
		// 前月売上設定
		resultmap.put(RES_PARAM_P_SALES, covertNullIntoBlank(null == salesRinxOfficeSummaryDto ? 0
				: salesRinxOfficeSummaryDto.getLastMonthSales()));
		// 月間最高売上設定
		resultmap.put(RES_PARAM_MAX_SALES, covertNullIntoBlank(null == salesRinxOfficeSummaryDto ? 0
				: salesRinxOfficeSummaryDto.getMaxSales()));

		// 月間最高新規単価設定
		resultmap.put(
				RES_PARAM_MAX_UNIT,
				covertNullIntoBlank(null == salesRinxOfficeSummaryDto ? 0 : Math.round(salesRinxOfficeSummaryDto
						.getMaxNewUnitPrice())));
		// 月間最高追加額設定
		resultmap.put(
				RES_PARAM_MAX_ADD,
				covertNullIntoBlank(null == salesRinxOfficeSummaryDto ? 0 : Math.round(salesRinxOfficeSummaryDto
						.getMaxAdditionalAmount())));
		// 月間最高紹介人数設定
		resultmap.put(RES_PARAM_MAX_INTRO, covertNullIntoBlank(null == salesRinxOfficeSummaryDto ? 0
				: salesRinxOfficeSummaryDto.getMaxIntroductionNumber()));
		// ユーザーリスト設定
		resultmap.put(RES_PARAM_USER_LIST, usertList);
		// 売上表示フラグ設定
		List<Integer> rinxFeedOfficeCdList = getRinxFeedTenpoGroupOfficeCd(reqParams.getCompnayCdInt(), reqParams.userId);
		resultmap.put(RES_PARAM_SAL_DISP_FLG, rinxFeedOfficeCdList.contains(officeDto.getOfficeCd()));

		return resultmap;
	}

	/**
	 * ユーザーリストをDTOからMAP形式に変換
	 * @param hansokuUserDtoList
	 * @return
	 * @throws IOException
	 */
	private List<Map<String, Object>> dtoListToMapList(List<HansokuUserDto> hansokuUserDtoList) throws IOException {
		// 店舗DTOのリストをマップリストに変換
		List<Map<String, Object>> usertList = new ArrayList<Map<String, Object>>();
		for (int i = 0; i < hansokuUserDtoList.size(); i++) {
			HansokuUserDto hansokuUserDto = hansokuUserDtoList.get(i);
			Map<String, Object> userMap = new LinkedHashMap<String, Object>();
			// ユーザーID設定
			userMap.put(RES_PARAM_U_ID, covertNullIntoBlank(hansokuUserDto.getHaUserId()));
			// ユーザー名設定
			userMap.put(RES_PARAM_U_NAME, covertNullIntoBlank(hansokuUserDto.getHaUserName()));
			// ユーザーアイコン設定
			userMap.put(RES_PARAM_U_ICON, covertNullIntoBlank(getImagePath(hansokuUserDto)));
			// 役割設定
			userMap.put(RES_PARAM_U_ROLE, covertNullIntoBlank(HmConst.USER_ROLE_NORMAL.equals(hansokuUserDto
					.getRoleKbn()) ? DISP_USER_ROLE_NORMAL : DISP_USER_ROLE_ADMIN));
			// 職種設定
			userMap.put(RES_PARAM_USER_ROLE, covertNullIntoBlank(hansokuUserDto.getUserRoleName()));

			usertList.add(userMap);
		}
		return usertList;
	}

	/**
	 * 画像用ファイルパスを取得
	 * @param hansokuUserDto
	 * @return
	 * @throws IOException
	 */
	private String getImagePath(HansokuUserDto hansokuUserDto) throws IOException {

		String userImgUrl;
		if (null != hansokuUserDto.getHaUserImage()) {
			userImgUrl =
					hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
							HmConst.COMPANY_FOLDER_NAME + File.separator +
							hansokuUserDto.getCompanyCd() + File.separator +
							HmConst.USER_FOLDER_NAME + File.separator +
							hansokuUserDto.getHaUserDataDir() + File.separator +
							HmConst.USER_IMG_FOLDER_NAME + File.separator +
							hansokuUserDto.getHaUserImage();
		} else {
			userImgUrl = hansokuUserDto.getHaUserImage();
		}

		return userImgUrl;

	}

	/**
	 * フィード投稿閲覧範囲店舗コードリスト取得
	 * @author kakuta
	 * 
	 * @param 会社コード
	 * @param ユーザID
	 * @return
	 */
	protected List<Integer> getRinxFeedTenpoGroupOfficeCd(Integer companyCd, String userId) {
		return this.hansokuUserDao.getRinxFeedTenpoGroupOfficeCd(companyCd, userId);
	}
}
