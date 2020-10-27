package jp.co.groony.hm.web.hmms.hmms084;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;

/**
 * 店舗一覧取得ロジッククラス
 * @author k.nishikawa
 *
 */
public abstract class ShopListGettingLogic extends ShopGettingLogic {

	/**
	 * パラメーター　データリスト
	 */
	private static final String RES_PARAM_DATA_ARRAY = "data_array";
	/**
	 * パラメーター　エリア
	 */
	private static final String RES_PARAM_AREA = "area";
	/**
	 * パラメーター　店舗一覧
	 */
	private static final String RES_PARAM_SHOP_LIST = "shop_list";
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
	 * パラメーター　店舗電話番号
	 */
	private static final String RES_PARAM_S_TEL = "s_tel";
	/**
	 * パラメーター　店舗E-Mail
	 */
	private static final String RES_PARAM_S_MAIL = "s_mail";
	/**
	 * パラメーター　店舗郵便番号
	 */
	private static final String RES_PARAM_S_ZIP = "s_zip";
	/**
	 * パラメーター　店舗住所
	 */
	private static final String RES_PARAM_S_ADDRESS = "s_address";
	/**
	 * パラメーター　店舗位置情報
	 */
	private static final String RES_PARAM_S_LOCATION = "s_location";
	/**
	 * パラメーター　予約可能数
	 */
	private static final String RES_PARAM_R_LIMIT = "r_limit";
	/**
	 * パラメーター　営業日リスト
	 */
	private static final String RES_PARAM_B_DAY_LIST = "b_day_list";
	/**
	 * パラメーター　日付
	 */
	private static final String RES_PARAM_B_DAY = "b_day";
	/**
	 * パラメーター　営業判定
	 */
	private static final String RES_PARAM_B_CHECK = "b_check";
	/**
	 * パラメーター	 売上表示フラグ
	 */
	private static final String PARAM_SAL_DISP_FLG = "sal_disp_flg";

	/**
	 * 営業日抽出期間(14日:2週間)
	 */
	private static final int TARGET_RANGE = 14;
	/**
	 * 営業日判定("1":営業日)
	 */
	private static final String FLG_OPEN_DATE = "1";
	/**
	 * 営業日判定("0":休業日)
	 */
	private static final String FLG_HOLIDAY = "0";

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
		DeviceInfoDto deviceInfoDto = this.deviceInfoDao.selectByCompanyCdToken(reqParams.getCompnayCdInt(), reqParams.token);
		if (deviceInfoDto == null) {
			// SNS向けとネット予約アプリで返却メッセージが異なるので抽象化
			return createIsNotMemberResponse();
		}

		// メンバーID取得
		reqParams.userId = deviceInfoDto.getIdString();
		// 会員ID取得
		reqParams.memberId = deviceInfoDto.getIdNumber();

		// レスポンスデータ作成
		HashMap<String, Object> resultmap = createResponse(reqParams);

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);

	}

	/**
	 * レスポンスデータ作成
	 * @param companyCdInt
	 * @param tenpoCdInt
	 * @param limitInt
	 * @param offsetInt
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private HashMap<String, Object> createResponse(RequestParameter reqParams) {
		// 店舗情報一覧取得
		List<OfficeDto> officeDtoList = getShopList(reqParams);
		// フィード投稿閲覧範囲店舗コードリスト取得
		List<Integer> rinxFeedOfficeCdList = getRinxFeedTenpoGroupOfficeCd(reqParams.getCompnayCdInt(), reqParams.userId);

		// レスポンスデータ作成
		// root配列データ
		List<Map<String, Object>> dataArray = new ArrayList<Map<String,Object>>();
		// エリア情報
		Map<String, Object> areaMap = new HashMap<String, Object>();
		// 店舗情報
		Map<String, Object> shopMap;
		// 店舗一覧
		List<Map<String, Object>> shopList = new ArrayList<Map<String,Object>>();

		// エリア名称(作業用)
		String workCurrentArea = "";

		// 店舗数分繰り返す
		for (int i = 0; i < officeDtoList.size(); i++) {
			OfficeDto officeDto = officeDtoList.get(i);
			// エリア名称をブレイクキーとする
			if (!workCurrentArea.equals(officeDto.getAreaName())) {
				areaMap = new HashMap<String, Object>();

				// エリア名をエリア情報に設定
				areaMap.put(RES_PARAM_AREA, officeDto.getAreaName());

				// 店舗情報作成
				shopMap = createShopMap(officeDto, rinxFeedOfficeCdList);
				// 店舗情報を店舗一覧に設定
				shopList = new ArrayList<Map<String, Object>>();
				shopList.add(shopMap);
				// 店舗一覧をエリア情報に設定
				areaMap.put(RES_PARAM_SHOP_LIST, shopList);

				// エリア情報をデータリストに設定
				dataArray.add(areaMap);
			} else {
				// 現在編集中のエリアの店舗一覧を取得
				shopList = (List<Map<String, Object>>) areaMap.get(RES_PARAM_SHOP_LIST);
				// 店舗情報作成
				shopMap = createShopMap(officeDto, rinxFeedOfficeCdList);
				// 店舗情報を店舗一覧に設定
				shopList.add(shopMap);
			}
			// 現在編集中のエリア名を退避
			workCurrentArea = officeDto.getAreaName();
		}

		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		// データリスト設定
		resultmap.put(RES_PARAM_DATA_ARRAY, dataArray);
		return resultmap;
	}

	/**
	 * 店舗一覧取得
	 * @param reqParams
	 * @return
	 */
	protected abstract List<OfficeDto> getShopList(RequestParameter reqParams);

	/**
	 * 店舗情報作成
	 * @param officeDto
	 * @return
	 */
	private Map<String, Object> createShopMap(OfficeDto officeDto, List<Integer> rinxFeedOfficeCdList) {
		// 店舗情報設定
		Map<String, Object> shopMap = new HashMap<String, Object>();
		// 店舗CD設定
		shopMap.put(RES_PARAM_S_CD, covertNullIntoBlank(officeDto.getOfficeCd()));
		// 店舗名設定
		shopMap.put(RES_PARAM_S_NAME, covertNullIntoBlank(officeDto.getOfName()));
		// 店舗バナー設定
		shopMap.put(RES_PARAM_S_BANNER, getOfficeBannerUrl(officeDto));
		// 店舗電話番号設定
		shopMap.put(RES_PARAM_S_TEL, covertNullIntoBlank(officeDto.getOfTel1()));
		// 店舗E-Mail設定
		shopMap.put(RES_PARAM_S_MAIL, covertNullIntoBlank(officeDto.getOfMail()));
		// 店舗郵便番号設定
		shopMap.put(RES_PARAM_S_ZIP, covertNullIntoBlank(officeDto.getOfPostNo1()));
		// 店舗住所設定
		shopMap.put(RES_PARAM_S_ADDRESS, covertNullIntoBlank(officeDto.getOfAddress1()) + covertNullIntoBlank(officeDto.getOfAddress2()));
		// 店舗位置情報設定
		shopMap.put(RES_PARAM_S_LOCATION, covertNullIntoBlank(officeDto.getSyoukaiMapUrl()));
		// 予約可能数設定
		shopMap.put(RES_PARAM_R_LIMIT, covertNullIntoBlank(officeDto.getPossibleCount()));
		// 営業日リスト設定
		shopMap.put(RES_PARAM_B_DAY_LIST, createOpenDateList(officeDto));
		// 売上表示フラグ
		shopMap.put(PARAM_SAL_DISP_FLG, rinxFeedOfficeCdList.contains(officeDto.getOfficeCd()));

		return shopMap;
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

	/**
	 * 営業日リスト作成
	 * @param officeDto
	 * @return
	 */
	private List<Map<String, Object>> createOpenDateList(OfficeDto officeDto) {
		// 当日以降の休業日を取得
		List<HolidayDto> holidayDtoList = holidayDao.selectHolidayListByNowOver(officeDto.getCompanyCd(), officeDto.getOfficeCd());

		// 営業日リスト
		List<Map<String, Object>> dayList = new ArrayList<Map<String,Object>>();
		// 営業日リスト作成
		for (int i = 0; i < TARGET_RANGE; i++) {
			// 営業日情報作成
			Map<String, Object> dayMap = new HashMap<String, Object>();
			// 対象日を取得
			String openDate = GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), i), "yyyyMMdd");

			// 日付設定
			dayMap.put(RES_PARAM_B_DAY, openDate);
			// 営業日判定("1":営業日)
			dayMap.put(RES_PARAM_B_CHECK, FLG_OPEN_DATE);

			// 休業日判定
			for (HolidayDto holidayDto : holidayDtoList) {
				if (openDate.equals(GrDate.timestampToStr(holidayDto.getHolHoliday(), "yyyyMMdd"))) {
					// 営業日判定設定("0":休業日で上書き)
					dayMap.put(RES_PARAM_B_CHECK, FLG_HOLIDAY);
					break;
				}
			}
			// 営業日リストに追加
			dayList.add(dayMap);
		}
		return dayList;
	}

	/**
	 * メンバー及び会員が存在しない場合のレスポンスを作成
	 * @return
	 * @throws Exception
	 */
	protected abstract String createIsNotMemberResponse() throws Exception;

}
