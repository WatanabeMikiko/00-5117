package jp.co.groony.hm.web.hmms.hmms084;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.RinxEventDto;
import jp.co.groony.hm.dto.RinxEventTeamDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;

/**
 * イベント一覧取得ロジッククラス
 * @author k.nishikawa
 *
 */
public class EventListGettingLogic extends ResponseCreatorLogic {

	/**
	 * パラメーター　イベントID
	 */
	private static final String RES_PARAM_E_ID = "e_id";
	/**
	 * パラメーター　イベント名
	 */
	private static final String RES_PARAM_EVENT_NAME = "event_name";
	/**
	 * パラメーター　イベントバナー
	 */
	private static final String RES_PARAM_E_BANNER = "e_banner";
	/**
	 * パラメーター　イベント開始日
	 */
	private static final String RES_PARAM_S_DATE = "s_date";
	/**
	 * パラメーター　イベント開始年
	 */
	private static final String RES_PARAM_S_YEAR = "s_year";
	/**
	 * パラメーター　イベント開始月
	 */
	private static final String RES_PARAM_S_MONTH = "s_month";
	/**
	 * パラメーター　イベント開始日
	 */
	private static final String RES_PARAM_S_DAY = "s_day";
	/**
	 * パラメーター　イベント終了日
	 */
	private static final String RES_PARAM_E_DATE = "e_date";
	/**
	 * パラメーター　イベント終了年
	 */
	private static final String RES_PARAM_E_YEAR = "e_year";
	/**
	 * パラメーター　イベント終了月
	 */
	private static final String RES_PARAM_E_MONTH = "e_month";
	/**
	 * パラメーター　イベント終了日
	 */
	private static final String RES_PARAM_E_DAY = "e_day";
	/**
	 * パラメーター　イベント概要
	 */
	private static final String RES_PARAM_OVERVIEW = "overview";
	/**
	 * パラメーター　本人獲得point
	 */
	private static final String RES_PARAM_GET_USER_POINT = "get_user_point";
	/**
	 * パラメーター　店舗獲得総point
	 */
	private static final String RES_PARAM_GET_SHOP_POINT_ALL = "get_shop_point_all";
	/**
	 * パラメーター　店舗獲得point
	 */
	private static final String RES_PARAM_GET_SHOP_POINT = "get_shop_point";
	/**
	 * パラメーター　順位
	 */
	private static final String RES_PARAM_RANK = "rank";
	/**
	 * パラメーター　イベントチームID
	 */
	private static final String RES_PARAM_TEAM_ID = "team_id";
	/**
	 * パラメーター　イベントチーム名
	 */
	private static final String RES_PARAM_TEAM_NAME = "team_name";
	/**
	 * パラメーター　店舗CD
	 */
	private static final String RES_PARAM_OFFICE_CD = "office_cd";
	/**
	 * パラメーター　店舗名
	 */
	private static final String RES_PARAM_OFFICE_NAME = "office_name";
	/**
	 * パラメーター　獲得point
	 */
	private static final String RES_PARAM_SHOP_POINT = "shop_point";
	/**
	 * パラメーター　コメント枠
	 */
	private static final String RES_PARAM_L_COMMENT = "l_comment";
	/**
	 * パラメーター　一覧用バナー
	 */
	private static final String RES_PARAM_L_BANNER = "l_banner";
	/**
	 * 開催中フラグ
	 */
	private static final String IN_SESSION_FLG = "in_session_flg";
	/**
	 * 日付フォーマット
	 */
	private static final String DATE_PATTERN = "yyyy.MM.dd";
	/**
	 * 日付フォーマット(年)
	 */
	private static final String YYYY_PATTERN = "yyyy";
	/**
	 * 日付フォーマット（月）
	 */
	private static final String MM_PATTERN = "MM";
	/**
	 * 日付フォーマット（日）
	 */
	private static final String DD_PATTERN = "dd";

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

		//イベントID
		Integer eventId = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_E)) != null) {
			eventId = Integer.parseInt(request.getParameter(PARAM_ITEM_E));
		}
		//イベント開始年
		String eventStartYear = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_Y)) != null) {
			eventStartYear = request.getParameter(PARAM_ITEM_Y);
		}
		//イベント開始月
		String eventStartMonth = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_H)) != null) {
			eventStartMonth = request.getParameter(PARAM_ITEM_H);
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
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER_RESERVATION, RESULT_BLANK);
		}
		//ユーザIDの取得
		String userId = deviceInfoDto.getIdString();

		//所属店舗コード所得
		Integer aloneOfficeCd = hansokuUserDao.getAloneOfficeCd(companyCd, userId);

		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		List<RinxEventDto> rinxEventDtoList = rinxEventDao.selectListByCompanyCd(companyCdInt, limit, offset, eventId, eventStartYear, eventStartMonth, userId);
		List<HashMap<String, Object>> dataArrayMapList;

		//リンクスイベントの取得および格納
		dataArrayMapList = rinxEventToMap(companyCdInt, aloneOfficeCd, rinxEventDtoList);
		resultmap.put(PARAM_DATA_ARRAY, dataArrayMapList);

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);
	}

	/**
	 * イベント情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<RinxEventDto>
	 * @return　詰め替えた投稿情報
	 * @throws Exception
	 */
	private List<HashMap<String, Object>> rinxEventToMap(Integer companyCd, Integer officeCd, List<RinxEventDto> rinxEventDtoList) throws Exception {

		List<HashMap<String, Object>> rinxEventList = new ArrayList<HashMap<String, Object>>();

		for (RinxEventDto rinxEventDto : rinxEventDtoList) {
			HashMap<String, Object> rinxEventMap = new HashMap<String, Object>();

			//イベントID格納
			rinxEventMap.put(RES_PARAM_E_ID, rinxEventDto.getEventId());
			//イベント名格納
			rinxEventMap.put(RES_PARAM_EVENT_NAME, covertNullIntoBlank(rinxEventDto.getEventTitle()));
			//イベントバナー格納
			if (!isEmpty(rinxEventDto.getEventBanner())) {
				//ファイル名が空もしくはnullではない場合はファイルのURLを取得する
				String url = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + HmConst.COMPANY_FOLDER_NAME + "/" +
						companyCd + "/" + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + "/" + rinxEventDto.getEventBanner();
				rinxEventMap.put(RES_PARAM_E_BANNER, url);
			} else {
				rinxEventMap.put(RES_PARAM_E_BANNER, PARAM_BLANK);
			}

			//イベント開始日格納
			if (rinxEventDto.getEventStartDate() != null) {
				rinxEventMap.put(RES_PARAM_S_DATE,
						new SimpleDateFormat(DATE_PATTERN).format(rinxEventDto.getEventStartDate()));
				rinxEventMap.put(RES_PARAM_S_YEAR,
						new SimpleDateFormat(YYYY_PATTERN).format(rinxEventDto.getEventStartDate()));
				rinxEventMap.put(RES_PARAM_S_MONTH,
						new SimpleDateFormat(MM_PATTERN).format(rinxEventDto.getEventStartDate()));
				rinxEventMap.put(RES_PARAM_S_DAY,
						new SimpleDateFormat(DD_PATTERN).format(rinxEventDto.getEventStartDate()));
			} else {
				rinxEventMap.put(RES_PARAM_S_DATE,	PARAM_BLANK);
				rinxEventMap.put(RES_PARAM_S_YEAR,	PARAM_BLANK);
				rinxEventMap.put(RES_PARAM_S_MONTH,	PARAM_BLANK);
				rinxEventMap.put(RES_PARAM_S_DAY,	PARAM_BLANK);
			}

			//イベント終了日格納
			if (rinxEventDto.getEventEndDate() != null) {
				rinxEventMap.put(RES_PARAM_E_DATE,
						new SimpleDateFormat(DATE_PATTERN).format(rinxEventDto.getEventEndDate()));
				rinxEventMap.put(RES_PARAM_E_YEAR,
						new SimpleDateFormat(YYYY_PATTERN).format(rinxEventDto.getEventEndDate()));
				rinxEventMap.put(RES_PARAM_E_MONTH,
						new SimpleDateFormat(MM_PATTERN).format(rinxEventDto.getEventEndDate()));
				rinxEventMap.put(RES_PARAM_E_DAY,
						new SimpleDateFormat(DD_PATTERN).format(rinxEventDto.getEventEndDate()));
			} else {
				rinxEventMap.put(RES_PARAM_E_DATE, PARAM_BLANK);
				rinxEventMap.put(RES_PARAM_E_YEAR,	PARAM_BLANK);
				rinxEventMap.put(RES_PARAM_E_MONTH,	PARAM_BLANK);
				rinxEventMap.put(RES_PARAM_E_DAY,	PARAM_BLANK);
			}

			//イベント概要格納
			rinxEventMap.put(RES_PARAM_OVERVIEW, covertNullIntoBlank(rinxEventDto.getEventOverview()));
			//本人獲得point格納
			rinxEventMap.put(RES_PARAM_GET_USER_POINT, covertNullIntoBlank(rinxEventOfficeGrantedPointDao.getShoptPoint(companyCd, officeCd,
					rinxEventDto.getEventId())));

			//店舗獲得point格納
			//イベントIDからランキングを抽出する。
			List<RinxEventTeamDto> tenpoPointDtoList = rinxEventTeamDao.selectRanking(companyCd, rinxEventDto.getEventId());
			
			Integer shopPointAll = 0;
			for (RinxEventTeamDto retDto: tenpoPointDtoList) {
				shopPointAll += GrNumeric.convNull(retDto.getPoint(), 0);
			}

			//店舗獲得総point格納
			rinxEventMap.put(RES_PARAM_GET_SHOP_POINT_ALL, shopPointAll);

			//店舗獲得pointランキング取得および格納
			List<HashMap<String, Object>> tenpoPointToMapList = tenpoPointRankingToMap(companyCd, tenpoPointDtoList);
			rinxEventMap.put(RES_PARAM_GET_SHOP_POINT, tenpoPointToMapList);

			//コメント枠格納
			rinxEventMap.put(RES_PARAM_L_COMMENT, rinxEventDto.getListComment());

			//一覧用バナー格納
			if (!isEmpty(rinxEventDto.getListBanner())) {
				//ファイル名が空もしくはnullではない場合はファイルのURLを取得する
				String url = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + HmConst.COMPANY_FOLDER_NAME + "/" +
						companyCd + "/" + HmConst.RINX_LIST_BANNER_FOLDER_NAME + "/" + rinxEventDto.getListBanner();
				rinxEventMap.put(RES_PARAM_L_BANNER, url);
			} else {
				rinxEventMap.put(RES_PARAM_L_BANNER, PARAM_BLANK);
			}

			//開催中フラグ格納
			if (rinxEventDto.getEventStartDate() != null && rinxEventDto.getEventEndDate() != null
					&& GrDate.checkLimit(rinxEventDto.getEventStartDate(), rinxEventDto.getEventEndDate()) ) {
				rinxEventMap.put(IN_SESSION_FLG, true);
			} else {
				rinxEventMap.put(IN_SESSION_FLG, false);				
			}

			rinxEventList.add(rinxEventMap);
		}

		return rinxEventList;
	}

	/**
	 * 店舗point情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<RinxEventDto>
	 * @return　詰め替えた投稿情報
	 * @throws Exception
	 */
	private List<HashMap<String, Object>> tenpoPointRankingToMap(Integer companyCd,
			List<RinxEventTeamDto> tenpoPointRankingList) throws Exception {

		List<HashMap<String, Object>> tenpoPointRankingMapList = new ArrayList<HashMap<String, Object>>();

		for (RinxEventTeamDto retDto : tenpoPointRankingList) {
			HashMap<String, Object> tenpoPointRankingMap = new HashMap<String, Object>();

			//順位格納
			tenpoPointRankingMap.put(RES_PARAM_RANK,		retDto.getRank());
			//イベントチームID格納
			tenpoPointRankingMap.put(RES_PARAM_TEAM_ID,		retDto.getEventTeamId());
			//イベントチーム名格納
			tenpoPointRankingMap.put(RES_PARAM_TEAM_NAME,	retDto.getEventTeamName());
			//店舗コード格納
			tenpoPointRankingMap.put(RES_PARAM_OFFICE_CD,	retDto.getEventTeamId());	//以前のイベント機能との互換性の為に設定
			//店舗名格納
			tenpoPointRankingMap.put(RES_PARAM_OFFICE_NAME,	retDto.getEventTeamName());	//以前のイベント機能との互換性の為に設定
			//獲得ポイント格納
			tenpoPointRankingMap.put(RES_PARAM_SHOP_POINT,	retDto.getPoint());

			tenpoPointRankingMapList.add(tenpoPointRankingMap);
		}
		return tenpoPointRankingMapList;
	}
}
