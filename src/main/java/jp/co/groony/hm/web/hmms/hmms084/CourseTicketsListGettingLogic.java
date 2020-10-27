package jp.co.groony.hm.web.hmms.hmms084;

import java.io.File;
import java.io.IOException;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.util.GrDate;

/**
 * コースチケット一覧取得ロジッククラス
 * @author k.nishikawa
 *
 */
public class CourseTicketsListGettingLogic extends ResponseCreatorLogic {

	/**
	 * パラメーター　データリスト
	 */
	private static final String RES_PARAM_DATA_ARRAY = "data_array";
	/**
	 * パラメーター　利用可能コース
	 */
	private static final String RES_PARAM_COURSE_LIST = "course_list";
	/**
	 * パラメーター　コースID
	 */
	private static final String RES_PARAM_C_ID = "c_id";
	/**
	 * パラメーター　コース名
	 */
	private static final String RES_PARAM_C_NAME = "c_name";
	/**
	 * パラメーター　契約回数
	 */
	private static final String RES_PARAM_C_COUNT = "c_count";
	/**
	 * パラメーター　有効期限
	 */
	private static final String RES_PARAM_C_LIMIT = "c_limit";
	/**
	 * パラメーター　チケットID
	 */
	private static final String RES_PARAM_T_ID = "t_id";
	/**
	 * パラメーター　明細リスト
	 */
	private static final String RES_PARAM_R_LIST = "r_list";
	/**
	 * パラメーター　明細ID
	 */
	private static final String RES_PARAM_R_ID = "r_id";
	/**
	 * パラメーター　施術名
	 */
	private static final String RES_PARAM_R_NAME = "r_name";
	/**
	 * パラメーター　施術アイコン
	 */
	private static final String RES_PARAM_R_IMAGE = "r_image";
	/**
	 * パラメーター　利用済み区分
	 */
	private static final String RES_PARAM_R_USED = "r_used";
	/**
	 * パラメーター　利用日
	 */
	private static final String RES_PARAM_R_U_DATE = "r_u_date";
	/**
	 * パラメーター　施術周期
	 */
	private static final String RES_PARAM_R_INTERVAL = "r_interval";

	/**
	 * パラメータ　商品グループリスト
	 */
	private static final String RES_PARAM_GG_LIST = "gg_list";

	/**
	 * パラメータ　商品グループＩＤ
	 */
	private static final String RES_PARAM_GG_ID = "gg_id";

	/**
	 * パラメータ　商品グループ名
	 */
	private static final String RES_PARAM_GG_NAME = "gg_name";

	/**
	 * パラメータ　チケットアイコン
	 */
	private static final String RES_PARAM_T_IMAGE = "t_image";

	/**
	 * チケットアイコン用URLフォーマット
	 */
	private static final String IMAGE_URL_TICKET = "{0}" + HmConst.COMPANY_FOLDER_NAME   + File.separator + "{1}" + File.separator //  company/{1:会社コード}/
			                                             + HmConst.GOODS_FOLDER_NAME     + File.separator + "{2}" + File.separator //  goods/{2:商品ID}/
			                                             + HmConst.GOODS_IMG_FOLDER_NAME + File.separator + "{3}";                 //  image/{3:画像ファイル名}

	/**
	 * 施術アイコン用URLフォーマット
	 */
	private static final String IMAGE_URL_ROUND  = "{0}" + HmConst.COMPANY_FOLDER_NAME                  + File.separator + "{1}" + File.separator //  company/{1:会社コード}/
			                                             + HmConst.GOODS_FOLDER_NAME                    + File.separator + "{2}" + File.separator //  goods/{2:商品ID}/
			                                             + HmConst.COURSE_TICKETS_ROUND_IMG_FOLDER_NAME + File.separator + "{3}" + File.separator //  course_tickets/{3:回目}/
			                                             + HmConst.GOODS_IMG_FOLDER_NAME                + File.separator + "{4}";                 //  image/{4:画像ファイル名}

	/**
	 * アイコン無しチャージチケット用デフォルト画像URL
	 */
	private static final String IMAGE_URL_NOT_FOUND = "{0}" + "hm-hmma" + File.separator + HmConst.IMAGE_FOLDER__NAME + File.separator + HmConst.COMMON_FOLDER_NAME + File.separator + "courseticket_thumb.png";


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
			//デバイス情報を取得できなかった場合result_cd=2、message="該当する会員がいません" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER_RESERVATION, RESULT_BLANK);
		}

		// 会員ID取得
		reqParams.memberId = deviceInfoDto.getIdNumber();

		// レスポンスデータ作成
		HashMap<String, Object> resultmap = createResponse(reqParams);
		// 返却値にエラーが設定されている場合、エラー用レスポンスを作成して返す
		if (resultmap.containsKey(MESSAGE_NG_MEMBER_RESERVATION)) {
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER_RESERVATION, RESULT_BLANK);
		} else if (resultmap.containsKey(MESSAGE_NG_TICKTES)) {
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_TICKTES, RESULT_BLANK);
		}

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);

	}

	/**
	 * リクエストパラメータ取得
	 */
	@Override
	protected RequestParameter getRequestParameter(HttpServletRequest request) {
		RequestParameter reqParams = super.getRequestParameter(request);
		// チケットID取得
		reqParams.ticketId = request.getParameter(PARAM_ITEM_E);
		return reqParams;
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
	@SuppressWarnings("unchecked")
	private HashMap<String, Object> createResponse(RequestParameter reqParams) throws Exception, IOException {
		// 顧客を取得
		KokyakuDto kokyakuDto = kokyakuDao.selectById(reqParams.getCompnayCdInt(), reqParams.memberId);
		if (null == kokyakuDto) {
			//該当する顧客が存在しない場合はresult_cd=2、message="該当する会員がいません。" 結果=空のレスポンスを返す
			HashMap<String, Object> errMap = new HashMap<String, Object>();
			errMap.put(MESSAGE_NG_MEMBER_RESERVATION, null);
			return errMap;
		}

		// コースチケット明細取得
		List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList = salesCourseTicketsDetailsDao.selectCourseTicketsList(reqParams.getCompnayCdInt(), reqParams.getTicketIdInt(), kokyakuDto.getKyaKaiinNo());
		if (null == salesCourseTicketsDetailsDtoList || 0 == salesCourseTicketsDetailsDtoList.size()) {
			//該当するチケットが存在しない場合はresult_cd=2、message="該当するチケットがありません。" 結果=空のレスポンスを返す
			HashMap<String, Object> errMap = new HashMap<String, Object>();
			errMap.put(MESSAGE_NG_TICKTES, null);
			return errMap;
		}

		// レスポンスデータ作成
		// root配列データ
		List<Map<String, Object>> dataArray = new ArrayList<Map<String,Object>>();
		// rootデータ
		Map<String, Object> dataMap = new HashMap<String, Object>();
		// コース情報
		Map<String, Object> courseMap = new HashMap<String, Object>();
		// 明細リスト
		List<Map<String, Object>> detailList = new ArrayList<Map<String,Object>>();
		// 明細情報
		Map<String, Object> detailMap = new HashMap<String, Object>();

		// 販売済みコースチケット番号(作業用)
		Integer workCurrentCourseTicketsNo = -1;

		// 利用可能コース数分繰り返す
		Map<String, Object> goodsGroupMap = new LinkedHashMap<String, Object>();
		for (int i = 0; i < salesCourseTicketsDetailsDtoList.size(); i++) {
			SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = salesCourseTicketsDetailsDtoList.get(i);

			// 商品グループ単位にまとめるための Map に新規エントリーを追加
			String goodsGroup = salesCourseTicketsDetailsDto.getGoodsGroup();
			if (!goodsGroupMap.containsKey(goodsGroup)) {
				Map<String, Object> newGoodsGroup = new HashMap<String, Object>();
				newGoodsGroup.put(RES_PARAM_GG_ID      , goodsGroup);
				newGoodsGroup.put(RES_PARAM_GG_NAME    , salesCourseTicketsDetailsDto.getGoodsGroupName());
				newGoodsGroup.put(RES_PARAM_COURSE_LIST, new ArrayList<Map<String,Object>>());

				goodsGroupMap.put(goodsGroup, newGoodsGroup);
			}

			// 販売済みコースチケット番号をブレイクキーとする
			if (!workCurrentCourseTicketsNo.equals(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo())) {
				// コース情報作成
				courseMap = createCourseMap(salesCourseTicketsDetailsDto);

				// 明細情報作成
				detailMap = createDetailMap(salesCourseTicketsDetailsDto);
				// 明細情報を明細リストに設定
				detailList = new ArrayList<Map<String, Object>>();
				detailList.add(detailMap);
				// 明細リストをコース情報に設定
				courseMap.put(RES_PARAM_R_LIST, detailList);

				// コース情報を利用可能コースに設定
				List<Map<String, Object>> courseList = (List<Map<String,Object>>)((Map<String, Object>)goodsGroupMap.get(goodsGroup)).get(RES_PARAM_COURSE_LIST);
				courseList.add(courseMap);
			} else {
				// 現在編集中のコースの明細リストを取得
				detailList = (List<Map<String, Object>>) courseMap.get(RES_PARAM_R_LIST);
				// 明細情報作成
				detailMap = createDetailMap(salesCourseTicketsDetailsDto);
				// 明細情報を明細リストに設定
				detailList.add(detailMap);
			}

			// 現在編集中の販売済みコースチケット番号を退避
			workCurrentCourseTicketsNo = salesCourseTicketsDetailsDto.getSalesCourseTicketsNo();
		}

		// 利用可能コースをrootデータ情報に設定
		dataMap.put(RES_PARAM_GG_LIST, new ArrayList<Object>(goodsGroupMap.values()));
		// rootデータ情報をデータリストに設定
		dataArray.add(dataMap);

		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		// データリスト設定
		resultmap.put(RES_PARAM_DATA_ARRAY, dataArray);
		return resultmap;
	}

	/**
	 * コース情報取得
	 * @param dto
	 * @return
	 */
	private Map<String, Object> createCourseMap(SalesCourseTicketsDetailsDto dto) throws IOException {
		// コース情報
		Map<String, Object> courseMap = new HashMap<String, Object>();

		// コースID設定
		courseMap.put(RES_PARAM_C_ID, covertNullIntoBlank(dto.getGoodsId()));
		// コース名設定
		courseMap.put(RES_PARAM_C_NAME, covertNullIntoBlank(dto.getGoodsName()));
		// 契約回数設定
		courseMap.put(RES_PARAM_C_COUNT, covertNullIntoBlank(dto.getTotalRound()));
		// 有効期限設定
		courseMap.put(RES_PARAM_C_LIMIT, covertNullIntoBlank(GrDate.timestampToStr(dto.getLimitDate(), "yyyyMMdd")));
		// チケットID
		courseMap.put(RES_PARAM_T_ID, covertNullIntoBlank(dto.getSalesCourseTicketsNo()));
		// チケットアイコン
		courseMap.put(RES_PARAM_T_IMAGE, covertNullIntoBlank(getImagePath(dto.getCompanyCd(), dto.getGoodsId(), null, dto.getGoodsImage())));

		return courseMap;
	}

	/**
	 * 明細情報取得
	 * @param dto
	 * @return
	 * @throws IOException
	 */
	private Map<String, Object> createDetailMap(SalesCourseTicketsDetailsDto dto) throws IOException {
		// 明細情報
		Map<String, Object> detailMap = new HashMap<String, Object>();

		// 明細ID設定
		detailMap.put(RES_PARAM_R_ID, covertNullIntoBlank(dto.getSalesRoundNo()));
		// 施術名設定
		detailMap.put(RES_PARAM_R_NAME, covertNullIntoBlank(dto.getCtdName()));
		// 施術アイコン設定
		detailMap.put(RES_PARAM_R_IMAGE, covertNullIntoBlank(getImagePath(dto.getCompanyCd(), dto.getGoodsId(), dto.getSalesRoundNo(), dto.getRoundBanner())));
		// 利用済み区分設定
		detailMap.put(RES_PARAM_R_USED, covertNullIntoBlank(dto.getUsedKbn()));
		// 利用日設定
		detailMap.put(RES_PARAM_R_U_DATE, covertNullIntoBlank(GrDate.timestampToStr(dto.getUsedDate(), "yyyyMMdd")));
		// 施術周期設定 TODO:未定
//		detailMap.put(RES_PARAM_R_INTERVAL, covertNullIntoBlank(salesCourseTicketsDetailsDto.getGoodsId()));
		detailMap.put(RES_PARAM_R_INTERVAL, 0);

		return detailMap;
	}

	/**
	 * 画像ファイル用URLを取得
	 * @param companyCd 会社コード
	 * @param goodsId 商品ID
	 * @param roundNo 回目
	 * @param imageName 画像ファイル名
	 * @return 画像ファイル用URL
	 * @throws IOException
	 */
	private String getImagePath(Integer companyCd, String goodsId, Integer roundNo, String imageName) throws IOException {
		String url = null;
		if (roundNo == null) {
			// 画像のファイル名が未設定の場合はURL編集を行わない
			if (imageName == null) return "";
			// チケット画像の場合
			url = MessageFormat.format(IMAGE_URL_TICKET, hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY), companyCd, goodsId, imageName);
		} else {
			// 施術アイコンの場合
			if (imageName != null) {
				// 施術アイコンが設定されている場合
				url = MessageFormat.format(IMAGE_URL_ROUND, hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY), companyCd, goodsId, roundNo, imageName);
			} else {
				// 施術アイコンが設定されていない場合
				url = MessageFormat.format(IMAGE_URL_NOT_FOUND, hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY));
			}
		}

		return url;
	}
}
