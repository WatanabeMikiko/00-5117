package jp.co.groony.hm.web.hmms.hmms084;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.PostFilesDto;
import jp.co.groony.hm.dto.SalesRinxOfficeSummaryDto;
import jp.co.groony.hm.dto.SalesRinxStaffSummaryDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrDate;

/**
 * ランキング取得ロジッククラス
 * @author k.sekihara
 *
 */
public class RankingGettingLogic extends ResponseCreatorLogic {

	/**
	 * パラメーター　年月
	 */
	private static final String RES_PARAM_RANK_YM = "rank_ym";
	/**
	 * パラメーター　順位
	 */
	private static final String RES_PARAM_RANK = "rank";
	/**
	 * パラメーター　店舗/ユーザID
	 */
	private static final String RES_PARAM_ID = "id";
	/**
	 * パラメーター　店舗/ユーザ名
	 */
	private static final String RES_PARAM_NAME = "name";
	/**
	 * パラメーター　所属店舗名
	 */
	private static final String RES_PARAM_BELONG_OFFICE = "belong_office";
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
	private static final String RES_PARAM_MAX_SALES = "sales_data1";
	/**
	 * パラメーター　当月月間最高新規単価
	 */
	private static final String RES_PARAM_MAX_SALES_NEW = "sales_data2";
	/**
	 * パラメーター　当月月間最高追加額
	 */
	private static final String RES_PARAM_MAX_ADD = "sales_data3";
	/**
	 * パラメーター　当月月間最高紹介人数
	 */
	private static final String RES_PARAM_MAX_INTRODUCTION = "sales_data4";
	/**
	 * パラメーター　先月月間最高新規単価
	 */
	private static final String RES_PARAM_LM_MAX_SALES_NEW = "sales_data5";
	/**
	 * パラメーター　先月月間最高追加額
	 */
	private static final String RES_PARAM_LM_MAX_ADD = "sales_data6";
	/**
	 * パラメーター　先月月間最高紹介人数
	 */
	private static final String RES_PARAM_LM_MAX_INTRODUCTION = "sales_data7";
	/**
	 * パラメーター　今月のイベントランキング
	 */
	private static final String RES_PARAM_EVENT_RANKING = "sales_data8";
	/**
	 * パラメーター　サロンレジェンド
	 */
	private static final String RES_PARAM_SALON_LEGEND = "sales_data9";
	/**
	 * パラメーター　アビリティレジェンド
	 */
	private static final String RES_PARAM_ABILITY_LEGEND = "sales_data10";
	/**
	 * パラメーター　先月のイベントランキング
	 */
	private static final String RES_PARAM_LM_EVENT_RANKING = "sales_data11";
	/**
	 * パラメーター　以前のサロンレジェンド
	 */
	private static final String RES_PARAM_LM_SALON_LEGEND = "sales_data12";
	/**
	 * パラメーター　以前のアビリティレジェンド
	 */
	private static final String RES_PARAM_LM_ABILITY_LEGEND = "sales_data13";
	/**
	 * パラメーター　今月総お役立ち
	 */
	private static final String RES_PARAM_TOTAL_USEFULNESS = "sales_data14";
	/**
	 * パラメーター　先月総お役立ち
	 */
	private static final String RES_PARAM_LM_TOTAL_USEFULNESS = "sales_data15";
	/**
	 * パラメーター　今月新規単価
	 */
	private static final String RES_PARAM_NEW_UNIT_PRICE = "sales_data16";
	/**
	 * パラメーター　先月新規単価
	 */
	private static final String RES_PARAM_LM_NEW_UNIT_PRICE = "sales_data17";
	/**
	 * パラメーター　今月追加お役立ち
	 */
	private static final String RES_PARAM_ADDITIONAL_HELPFUL = "sales_data18";
	/**
	 * パラメーター　先月追加お役立ち
	 */
	private static final String RES_PARAM_LM_ADDITIONAL_HELPFUL = "sales_data19";
	/**
	 * パラメーター　今月アビリティ単価
	 */
	private static final String RES_PARAM_ABILITY_UNIT_PRICE = "sales_data20";
	/**
	 * パラメーター　先月アビリティ単価
	 */
	private static final String RES_PARAM_LM_ABILITY_UNIT_PRICE = "sales_data21";
	/**
	 * パラメーター　今月追加件数
	 */
	private static final String RES_PARAM_ADDITIONAL_NUMBER = "sales_data22";
	/**
	 * パラメーター　先月追加件数
	 */
	private static final String RES_PARAM_LM_ADDITIONAL_NUMBER = "sales_data23";
	/**
	 * パラメーター　ファイルID
	 */
	private static final String RES_PARAM_FILE_ID = " file_id";
	/**
	 * パラメーター　管理者区分
	 */
	private static final String RES_PARAM_ROLE_KBN = "role_kbn";
	/**
	 * パラメーター　今月の目標
	 */
	private static final String RES_PARAM_GOAL_MONTH = "goal_month";
	/**
	 * 日付表示形式
	 */
	private static final String DATE_FORMAT = "yyyy年MM月";
	/**
	 * ランキングタイプ(ショップ詳細)
	 */
	private static final String RANKING_TYPE_SHOP_DETAIL = "1";
	/**
	 * ランキングタイプ(パーソナルトップ)
	 */
	private static final String RANKING_TYPE_PERSONAL_TOP = "2";
	/**
	 * ランキングタイプ(店舗ランキング（当月）)
	 */
	private static final String RANKING_TYPE_SHOP_RANKING_CURRENT = "3";
	/**
	 * ランキングタイプ(店舗ランキング（前月）)
	 */
	private static final String RANKING_TYPE_SHOP_RANKING_LAST = "4";
	/**
	 * ランキングタイプ(店舗ランキング（当月）)
	 */
	private static final String RANKING_TYPE_PERSONAL_RANKING_CURRENT = "5";
	/**
	 * ランキングタイプ(店舗ランキング（前月）)
	 */
	private static final String RANKING_TYPE_PERSONAL_RANKING_LAST = "6";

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

		//ランキングタイプ
		String rankingtype = request.getParameter(PARAM_ITEM_Y);

		//店舗コード
		Integer officeCd = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_S)) != null) {
			officeCd = Integer.parseInt(request.getParameter(PARAM_ITEM_S));
		}

		//ユーザID
		String userId = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_U)) != null) {
			userId = request.getParameter(PARAM_ITEM_U);
		}

		//会社コード取得
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();

		//必須パラメーターが設定されていない場合、
		if (isEmpty(companyCd) || isEmpty(token) || isEmpty(rankingtype)) {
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
		if (userId == null || "0".equals(userId)) {
			userId = deviceInfoDto.getIdString();
		}

		//ユーザーの所属店舗IDを導く
		if (officeCd == null || officeCd == 0) {
			TenpoGroupMappingDto tenpoGroupMappingDto = tenpoGroupMappingDao.selectOfficeCdByUserId(companyCdInt, userId);
			officeCd = tenpoGroupMappingDto.getOfficeCd();
		}

		List<HashMap<String, Object>> dataArrayList = null;
		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		//今月の目標
		String goleManth = "";
		if (rankingtype.equals(RANKING_TYPE_SHOP_DETAIL)) {
			//ショップ詳細の場合

			//対象年月格納
			resultmap.put(RES_PARAM_RANK_YM, GrDate.getSysDateTimeStr(DATE_FORMAT));

			//ショップ詳細取得および格納
			SalesRinxOfficeSummaryDto salesRinxOfficeSummaryDto = salesRinxOfficeSummaryDao.selectTenpoDetail(
					companyCdInt, officeCd, limit, offset);

			List<SalesRinxOfficeSummaryDto> salesRinxOfficeSummaryDtoList = new ArrayList<SalesRinxOfficeSummaryDto>();
			salesRinxOfficeSummaryDtoList.add(salesRinxOfficeSummaryDto);
			salesRinxOfficeSummaryDtoList.add(salesRinxOfficeSummaryDto);

			dataArrayList = tenpoDetailToMap(salesRinxOfficeSummaryDtoList);

		} else if (rankingtype.equals(RANKING_TYPE_PERSONAL_TOP)) {
			//パーソナルトップの場合

			//対象年月格納
			resultmap.put(RES_PARAM_RANK_YM, GrDate.getSysDateTimeStr(DATE_FORMAT));
			
			//パーソナルトップの取得および格納
			SalesRinxStaffSummaryDto salesRinxStaffSummaryDto = salesRinxStaffSummaryDao.selectPersonalTop(
					companyCdInt, userId, limit, offset);
			List<SalesRinxStaffSummaryDto> salesRinxStaffSummaryDtoList = new ArrayList<SalesRinxStaffSummaryDto>();
			salesRinxStaffSummaryDtoList.add(salesRinxStaffSummaryDto);
			salesRinxStaffSummaryDtoList.add(salesRinxStaffSummaryDto);

			dataArrayList =  personalTopToMap(salesRinxStaffSummaryDtoList,companyCdInt);

			goleManth = hansokuUserDao.selectById(companyCdInt, userId).getGoalMonth();

		} else if (rankingtype.equals(RANKING_TYPE_SHOP_RANKING_CURRENT)) {
			//店舗ランキング（当月)

			//対象年月格納
			resultmap.put(RES_PARAM_RANK_YM, GrDate.getSysDateTimeStr(DATE_FORMAT));

			List<SalesRinxOfficeSummaryDto> salesRinxOfficeSummaryDtoList = salesRinxOfficeSummaryDao
					.selectTenpoRankLastMonth(companyCdInt, limit,
							offset);

			//ランキング取得および格納
			dataArrayList = tenpoRankingToMapOfCurrentMonth(salesRinxOfficeSummaryDtoList);

		} else if (rankingtype.equals(RANKING_TYPE_SHOP_RANKING_LAST)) {
			//店舗ランキング（前月)

			//対象年月格納
			resultmap.put(RES_PARAM_RANK_YM, GrDate.dateToStr(GrDate.addMonth(GrDate.getSysDate(), -1), DATE_FORMAT));

			List<SalesRinxOfficeSummaryDto> salesRinxOfficeSummaryDtoList = salesRinxOfficeSummaryDao
					.selectTenpoRankCurrentMonth(companyCdInt, limit,
							offset);

			//ランキング取得および格納
			dataArrayList = tenpoRankingToMapOfLastMonth(salesRinxOfficeSummaryDtoList);

		} else if (rankingtype.equals(RANKING_TYPE_PERSONAL_RANKING_CURRENT)) {
			//個人追加ランキング（当月)

			//対象年月格納
			resultmap.put(RES_PARAM_RANK_YM, GrDate.getSysDateTimeStr(DATE_FORMAT));

			List<SalesRinxStaffSummaryDto> SalesRinxStaffSummaryDtoList = salesRinxStaffSummaryDao
					.selectPersonalRankCurrentMonth(companyCdInt, userId, limit, offset);

			//ランキング取得および格納
			dataArrayList = personalRankingToMapOfCurrentMonth(companyCdInt,
					SalesRinxStaffSummaryDtoList);
		} else if (rankingtype.equals(RANKING_TYPE_PERSONAL_RANKING_LAST)) {
			//個人追加ランキング（前月)
			//対象年月格納
			resultmap.put(RES_PARAM_RANK_YM, GrDate.dateToStr(GrDate.addMonth(GrDate.getSysDate(), -1), DATE_FORMAT));

			List<SalesRinxStaffSummaryDto> SalesRinxStaffSummaryDtoList = salesRinxStaffSummaryDao
					.selectPersonalRankCurrentMonth(companyCdInt, userId, limit, offset);

			//ランキング取得および格納
			dataArrayList = personalRankingToMapOfLastMonth(companyCdInt,
					SalesRinxStaffSummaryDtoList);

		}

		resultmap.put(PARAM_DATA_ARRAY, dataArrayList);

		//ショップファイル(1件)
		PostFilesDto postFilesDto = postFilesDao.selectByPostId2(companyCdInt,ResponseCreatorLogic.POST_TYPE_SHOPFILE, officeCd);
		String userImgDir =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						companyCd + File.separator +
						SNS_UP_FOLDER_NAME + File.separator;

		if(postFilesDto==null){
			resultmap.put(PARAM_URL, PARAM_BLANK);
			resultmap.put(RES_PARAM_FILE_ID, PARAM_BLANK);
		} else {
			resultmap.put(PARAM_URL, userImgDir + postFilesDto.getFileName());
			resultmap.put(RES_PARAM_FILE_ID, postFilesDto.getFileId());
		}

		//今月の目標
		resultmap.put(RES_PARAM_GOAL_MONTH, goleManth);

		//ユーザ権限
		resultmap.put(RES_PARAM_ROLE_KBN, hansokuUserDao.selectById(companyCdInt, userId).getRoleKbn());

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);
	}

	/**
	 * 店舗詳細Mapのリストに詰め替える
	 * @param  List<SalesRinxOfficeSummaryDto>
	 * @return　詰め替えたランキング
	 */
	private List<HashMap<String, Object>> tenpoDetailToMap(List<SalesRinxOfficeSummaryDto> salesRinxOfficeSummaryDtoList)
			throws Exception {

		List<HashMap<String, Object>> salesRinxOfficeSummaryList = new ArrayList<HashMap<String, Object>>();

		for (int i = 0; i < salesRinxOfficeSummaryDtoList.size(); i++) {
			SalesRinxOfficeSummaryDto salesRinxOfficeSummaryDto = salesRinxOfficeSummaryDtoList.get(i);
			if (null != salesRinxOfficeSummaryDto) {
				HashMap<String, Object> dataArrayMap = new HashMap<String, Object>();
				//順位を格納
				dataArrayMap.put(RES_PARAM_RANK, PARAM_BLANK);
				//店舗CDを格納
				dataArrayMap.put(RES_PARAM_ID, salesRinxOfficeSummaryDto.getOfficeCd());
				//店舗名を格納
				dataArrayMap.put(RES_PARAM_NAME, officeDao.selectById(salesRinxOfficeSummaryDto.getOfficeCd()).getOfName());
				//所属店舗名を格納
				dataArrayMap.put(RES_PARAM_BELONG_OFFICE, PARAM_BLANK);
				//当月売上を格納
				dataArrayMap.put(RES_PARAM_C_SALES,
						(i == 0 ? salesRinxOfficeSummaryDto.getCurrentMonthSales()
						: PARAM_BLANK));
				//先月売上を格納
				dataArrayMap.put(RES_PARAM_P_SALES,
						(i == 0 ? salesRinxOfficeSummaryDto.getLastMonthSales()
						: PARAM_BLANK));
				//月間最高売上を格納
				dataArrayMap.put(RES_PARAM_MAX_SALES,
						(i == 0 ? salesRinxOfficeSummaryDto.getMaxSales()
						: PARAM_BLANK));
				//当月月間最高新規単価を格納
				dataArrayMap.put(RES_PARAM_MAX_SALES_NEW,
						(i == 0 ? Math.round(salesRinxOfficeSummaryDto.getMaxNewUnitPrice())
						: Math.round(salesRinxOfficeSummaryDto.getRhMaxNewUnitPrice())));
				//当月月間最高追加額を格納
				dataArrayMap.put(RES_PARAM_MAX_ADD,
						(i == 0 ? Math.round(salesRinxOfficeSummaryDto.getMaxAdditionalAmount())
						: Math.round(salesRinxOfficeSummaryDto.getRhMaxAdditionalAmount())));
				//当月月間最高紹介人数を格納
				dataArrayMap.put(RES_PARAM_MAX_INTRODUCTION,
						(i == 0 ? salesRinxOfficeSummaryDto.getMaxIntroductionNumber()
						: salesRinxOfficeSummaryDto.getRhMaxIntroductionNumber()));
				//先月月間最高新規単価を格納
				dataArrayMap.put(RES_PARAM_LM_MAX_SALES_NEW,
						(i == 0 ? Math.round(salesRinxOfficeSummaryDto.getLmMaxNewUnitPrice())
						: Math.round(salesRinxOfficeSummaryDto.getPrRhMaxNewUnitPrice())));
				//先月月間最高追加額を格納
				dataArrayMap.put(RES_PARAM_LM_MAX_ADD,
						(i == 0 ? Math.round(salesRinxOfficeSummaryDto.getLmMaxAdditionalAmount())
						: Math.round(salesRinxOfficeSummaryDto.getPrRhMaxAdditionalAmount())));
				//先月月間最高紹介人数を格納
				dataArrayMap.put(RES_PARAM_LM_MAX_INTRODUCTION,
						(i == 0 ? salesRinxOfficeSummaryDto.getLmMaxIntroductionNumber()
						: salesRinxOfficeSummaryDto.getPrRhMaxIntroductionNumber()));
				// 今月のイベントランキング
				dataArrayMap.put(RES_PARAM_EVENT_RANKING,
						(i == 0 ? salesRinxOfficeSummaryDto.getEventRanking()
						: PARAM_BLANK));
				// サロンレジェンドを格納
				dataArrayMap.put(RES_PARAM_SALON_LEGEND,
						(i == 0 ? PARAM_BLANK
						: salesRinxOfficeSummaryDto.getSalonLegend()));
				// アビリティレジェンドを格納
				dataArrayMap.put(RES_PARAM_ABILITY_LEGEND,
						(i == 0 ? PARAM_BLANK
						: salesRinxOfficeSummaryDto.getAbilityLegend()));
				// 先月のイベントランキング
				dataArrayMap.put(RES_PARAM_LM_EVENT_RANKING,
						(i == 0 ? salesRinxOfficeSummaryDto.getLmEventRanking()
						: PARAM_BLANK));
				// 以前のサロンレジェンドを格納
				dataArrayMap.put(RES_PARAM_LM_SALON_LEGEND,
						(i == 0 ? PARAM_BLANK
						: salesRinxOfficeSummaryDto.getLmSalonLegend()));
				// 以前のアビリティレジェンドを格納
				dataArrayMap.put(RES_PARAM_LM_ABILITY_LEGEND,
						(i == 0 ? PARAM_BLANK
						: salesRinxOfficeSummaryDto.getLmAbilityLegend()));
				// 今月総お役立ちを格納
				dataArrayMap.put(RES_PARAM_TOTAL_USEFULNESS,
						(i == 0 ? salesRinxOfficeSummaryDto.getTotalUsefulness()	//今月総お役立ち
						: salesRinxOfficeSummaryDto.getRhTotalUsefulness()));		//最高総お役立ち
				// 先月総お役立ちを格納
				dataArrayMap.put(RES_PARAM_LM_TOTAL_USEFULNESS,
						(i == 0 ? salesRinxOfficeSummaryDto.getLmTotalUsefulness()	//先月総お役立ち
						: salesRinxOfficeSummaryDto.getPrRhTotalUsefulness()));		//以前の最高総お役立ち
				// 今月新規単価を格納
				dataArrayMap.put(RES_PARAM_NEW_UNIT_PRICE,
						(i == 0 ? salesRinxOfficeSummaryDto.getNewUnitPrice()		//今月新規単価
						: salesRinxOfficeSummaryDto.getRhNewUnitPrice()));			//最高新規単価
				// 先月新規単価を格納
				dataArrayMap.put(RES_PARAM_LM_NEW_UNIT_PRICE,
						(i == 0 ? salesRinxOfficeSummaryDto.getLmNewUnitPrice()		//先月新規単価
						: salesRinxOfficeSummaryDto.getPrRhNewUnitPrice()));		//以前の最高新規単価
				// 今月追加お役立ちを格納
				dataArrayMap.put(RES_PARAM_ADDITIONAL_HELPFUL,
						(i == 0 ? salesRinxOfficeSummaryDto.getAdditionalHelpful()	//今月追加お役立ち
						: salesRinxOfficeSummaryDto.getRhAdditionalHelpful()));		//最高追加お役立ち
				// 先月追加お役立ちを格納
				dataArrayMap.put(RES_PARAM_LM_ADDITIONAL_HELPFUL,
						(i == 0 ? salesRinxOfficeSummaryDto.getLmAdditionalHelpful()	//先月追加お役立ち
						: salesRinxOfficeSummaryDto.getPrRhAdditionalHelpful()));		//以前の最高追加お役立ち
				// 今月アビリティ単価を格納
				dataArrayMap.put(RES_PARAM_ABILITY_UNIT_PRICE,
						(i == 0 ? salesRinxOfficeSummaryDto.getAbilityUnitPrice()	//今月アビリティ単価
						: salesRinxOfficeSummaryDto.getRhAbilityUnitPrice()));		//最高アビリティ単価
				// 先月アビリティ単価を格納
				dataArrayMap.put(RES_PARAM_LM_ABILITY_UNIT_PRICE,
						(i == 0 ? salesRinxOfficeSummaryDto.getLmAbilityUnitPrice()	//先月アビリティ単価
						: salesRinxOfficeSummaryDto.getPrRhAbilityUnitPrice()));	//以前の最高アビリティ単価
				// 今月追加件数を格納
				dataArrayMap.put(RES_PARAM_ADDITIONAL_NUMBER, PARAM_BLANK);
				// 先月追加件数を格納
				dataArrayMap.put(RES_PARAM_LM_ADDITIONAL_NUMBER, PARAM_BLANK);

				salesRinxOfficeSummaryList.add(dataArrayMap);
			}
		}

		return salesRinxOfficeSummaryList;
	}

	/**
	 * パーソナルトップのリストに詰め替える
	 * @param  companyCd
	 * @param  List<SalesRinxOfficeSummaryDto>
	 * @param  List<SalesRinxStaffSummaryDto>
	 * @return　詰め替えたランキング
	 */
	private List<HashMap<String, Object>> personalTopToMap(List<SalesRinxStaffSummaryDto> salesRinxStaffSummaryDtoList,Integer companyCd)
			throws Exception {

		List<HashMap<String, Object>> salesRinxStaffSummaryList = new ArrayList<HashMap<String, Object>>();

		for (int i = 0; i < salesRinxStaffSummaryDtoList.size(); i++) {
			SalesRinxStaffSummaryDto salesRinxStaffSummaryDto = salesRinxStaffSummaryDtoList.get(i);
			if (null != salesRinxStaffSummaryDto) {
				HashMap<String, Object> dataArrayMap = new HashMap<String, Object>();
				//順位を格納
				dataArrayMap.put(RES_PARAM_RANK, PARAM_BLANK);
				//担当者CDを格納
				dataArrayMap.put(RES_PARAM_ID, salesRinxStaffSummaryDto.getHaUserId());
				//担当者名を格納
				dataArrayMap.put(RES_PARAM_NAME, hansokuUserDao.selectById(companyCd, salesRinxStaffSummaryDto.getHaUserId())
						.getHaUserName());
				//所属店舗名を格納
				dataArrayMap.put(
						RES_PARAM_BELONG_OFFICE,
						tenpoGroupDao.selectById(
								hansokuUserDao.selectById(companyCd, salesRinxStaffSummaryDto.getHaUserId()).getTenpoGroupNo())
								.getTenpoGroupName());
				//当月売上を格納
				dataArrayMap.put(RES_PARAM_C_SALES,
						(i == 0 ?  salesRinxStaffSummaryDto.getCurrentMonthSales()
						: PARAM_BLANK));
				//先月売上を格納
				dataArrayMap.put(RES_PARAM_P_SALES,
						(i == 0 ?  salesRinxStaffSummaryDto.getLastMonthSales()
						: PARAM_BLANK));
				//月間最高売上を格納
				dataArrayMap.put(RES_PARAM_MAX_SALES,
						(i == 0 ?  salesRinxStaffSummaryDto.getMaxSales()
						: PARAM_BLANK));
				//当月月間最高新規単価を格納
				dataArrayMap.put(RES_PARAM_MAX_SALES_NEW,
						(i == 0 ? Math.round( salesRinxStaffSummaryDto.getMaxNewUnitPrice())
						: Math.round( salesRinxStaffSummaryDto.getRhMaxNewUnitPrice())));
				//当月月間最高追加額を格納
				dataArrayMap.put(RES_PARAM_MAX_ADD,
						(i == 0 ? Math.round( salesRinxStaffSummaryDto.getMaxAdditionalAmount())
						: Math.round( salesRinxStaffSummaryDto.getRhMaxAdditionalAmount())));
				//当月月間最高紹介人数を格納
				dataArrayMap.put(RES_PARAM_MAX_INTRODUCTION,
						(i == 0 ?  salesRinxStaffSummaryDto.getMaxIntroductionNumber()
						:  salesRinxStaffSummaryDto.getRhMaxIntroductionNumber()));
				//先月月間最高新規単価を格納
				dataArrayMap.put(RES_PARAM_LM_MAX_SALES_NEW,
						(i == 0 ? Math.round( salesRinxStaffSummaryDto.getLmMaxNewUnitPrice())
						: Math.round( salesRinxStaffSummaryDto.getPrRhMaxNewUnitPrice())));
				//先月月間最高追加額を格納
				dataArrayMap.put(RES_PARAM_LM_MAX_ADD,
						(i == 0 ? Math.round( salesRinxStaffSummaryDto.getLmMaxAdditionalAmount())
						: Math.round( salesRinxStaffSummaryDto.getPrRhMaxAdditionalAmount())));
				//先月月間最高紹介人数を格納
				dataArrayMap.put(RES_PARAM_LM_MAX_INTRODUCTION,
						(i == 0 ?  salesRinxStaffSummaryDto.getLmMaxIntroductionNumber()
						:  salesRinxStaffSummaryDto.getPrRhMaxIntroductionNumber()));
				// 今月のイベントランキング
				dataArrayMap.put(RES_PARAM_EVENT_RANKING,
						(i == 0 ? salesRinxStaffSummaryDto.getEventRanking()
						: PARAM_BLANK));
				// サロンレジェンドを格納
				dataArrayMap.put(RES_PARAM_SALON_LEGEND,
						(i == 0 ? PARAM_BLANK
						: salesRinxStaffSummaryDto.getSalonLegend()));
				// アビリティレジェンドを格納
				dataArrayMap.put(RES_PARAM_ABILITY_LEGEND,
						(i == 0 ? PARAM_BLANK
						: salesRinxStaffSummaryDto.getAbilityLegend()));
				// 先月のイベントランキング
				dataArrayMap.put(RES_PARAM_LM_EVENT_RANKING,
						(i == 0 ? salesRinxStaffSummaryDto.getLmEventRanking()
						: PARAM_BLANK));
				// 以前のサロンレジェンドを格納
				dataArrayMap.put(RES_PARAM_LM_SALON_LEGEND,
						(i == 0 ? PARAM_BLANK
						: salesRinxStaffSummaryDto.getLmSalonLegend()));
				// 以前のアビリティレジェンドを格納
				dataArrayMap.put(RES_PARAM_LM_ABILITY_LEGEND,
						(i == 0 ? PARAM_BLANK
						: salesRinxStaffSummaryDto.getLmAbilityLegend()));
				// 今月総お役立ちを格納
				dataArrayMap.put(RES_PARAM_TOTAL_USEFULNESS,
						(i == 0 ? salesRinxStaffSummaryDto.getTotalUsefulness()		//今月総お役立ち
						: salesRinxStaffSummaryDto.getRhTotalUsefulness()));		//最高総お役立ち
				// 先月総お役立ちを格納
				dataArrayMap.put(RES_PARAM_LM_TOTAL_USEFULNESS,
						(i == 0 ? salesRinxStaffSummaryDto.getLmTotalUsefulness()	//先月総お役立ち
						: salesRinxStaffSummaryDto.getPrRhTotalUsefulness()));		//以前の最高総お役立ち
				// 今月新規単価を格納
				dataArrayMap.put(RES_PARAM_NEW_UNIT_PRICE,
						(i == 0 ? salesRinxStaffSummaryDto.getNewUnitPrice()		//今月新規単価
						: salesRinxStaffSummaryDto.getRhNewUnitPrice()));			//最高新規単価
				// 先月新規単価を格納
				dataArrayMap.put(RES_PARAM_LM_NEW_UNIT_PRICE,
						(i == 0 ? salesRinxStaffSummaryDto.getLmNewUnitPrice()		//先月新規単価
						: salesRinxStaffSummaryDto.getPrRhNewUnitPrice()));			//以前の最高新規単価
				// 今月追加お役立ちを格納
				dataArrayMap.put(RES_PARAM_ADDITIONAL_HELPFUL,
						(i == 0 ? salesRinxStaffSummaryDto.getAdditionalHelpful()	//今月追加お役立ち
						: salesRinxStaffSummaryDto.getRhAdditionalHelpful()));		//最高追加お役立ち
				// 先月追加お役立ちを格納
				dataArrayMap.put(RES_PARAM_LM_ADDITIONAL_HELPFUL,
						(i == 0 ? salesRinxStaffSummaryDto.getLmAdditionalHelpful()	//先月追加お役立ち
						: salesRinxStaffSummaryDto.getPrRhAdditionalHelpful()));	//以前の最高追加お役立ち
				// 今月アビリティ単価を格納
				dataArrayMap.put(RES_PARAM_ABILITY_UNIT_PRICE, PARAM_BLANK);
				// 先月アビリティ単価を格納
				dataArrayMap.put(RES_PARAM_LM_ABILITY_UNIT_PRICE, PARAM_BLANK);
				// 今月追加件数を格納
				dataArrayMap.put(RES_PARAM_ADDITIONAL_NUMBER,
						(i == 0 ? salesRinxStaffSummaryDto.getAdditionalNumber()	//今月追加件数
						: salesRinxStaffSummaryDto.getRhAdditionalNumber()));		//最高追加件数
				// 先月追加件数を格納
				dataArrayMap.put(RES_PARAM_LM_ADDITIONAL_NUMBER,
						(i == 0 ? salesRinxStaffSummaryDto.getLmAdditionalNumber()	//先月追加件数
						: salesRinxStaffSummaryDto.getPrRhAdditionalNumber()));		//以前の最高追加件数

				salesRinxStaffSummaryList.add(dataArrayMap);
			}
		}

		return salesRinxStaffSummaryList;
	}

	/**
	 * 店舗ランキング(当月)Mapのリストに詰め替える
	 * @param  List<SalesRinxSummaryDto>
	 * @return　詰め替えたランキング
	 */
	private List<HashMap<String, Object>> tenpoRankingToMapOfCurrentMonth(
			List<SalesRinxOfficeSummaryDto> salesRinxOfficeSummaryDtoList)
			throws Exception {

		List<HashMap<String, Object>> salesRinxSummarList = new ArrayList<HashMap<String, Object>>();

		for (SalesRinxOfficeSummaryDto salesRinxOfficeSummaryDto : salesRinxOfficeSummaryDtoList) {
			HashMap<String, Object> dataArrayMap = new HashMap<String, Object>();
			//順位を格納
			dataArrayMap.put(RES_PARAM_RANK, salesRinxOfficeSummaryDto.getRank());
			//店舗CDを格納
			dataArrayMap.put(RES_PARAM_ID, salesRinxOfficeSummaryDto.getOfficeCd());
			//店舗名を格納
			dataArrayMap.put(RES_PARAM_NAME, officeDao.selectById(salesRinxOfficeSummaryDto.getOfficeCd()).getOfName());
			//所属店舗名を格納
			dataArrayMap.put(RES_PARAM_BELONG_OFFICE, PARAM_BLANK);
			//当月売上を格納
			dataArrayMap.put(RES_PARAM_C_SALES, salesRinxOfficeSummaryDto.getCurrentMonthSales());
			//先月売上を格納
			dataArrayMap.put(RES_PARAM_P_SALES, PARAM_BLANK);
			//月間最高売上を格納
			dataArrayMap.put(RES_PARAM_MAX_SALES, PARAM_BLANK);
			//月間最高新規単価を格納
			dataArrayMap.put(RES_PARAM_MAX_SALES_NEW, PARAM_BLANK);
			//月間最高追加額を格納
			dataArrayMap.put(RES_PARAM_MAX_ADD, PARAM_BLANK);
			//月間最高紹介人数を格納
			dataArrayMap.put(RES_PARAM_MAX_INTRODUCTION, PARAM_BLANK);

			salesRinxSummarList.add(dataArrayMap);
		}
		return salesRinxSummarList;
	}

	/**
	 * 店舗ランキング(前月)Mapのリストに詰め替える
	 * @param  List<SalesRinxOfficeSummaryDto>
	 * @return　詰め替えたランキング
	 */
	private List<HashMap<String, Object>> tenpoRankingToMapOfLastMonth(
			List<SalesRinxOfficeSummaryDto> salesRinxOfficeSummaryDtoList)
			throws Exception {

		List<HashMap<String, Object>> salesRinxSummarList = new ArrayList<HashMap<String, Object>>();

		for (SalesRinxOfficeSummaryDto salesRinxOfficeSummaryDto : salesRinxOfficeSummaryDtoList) {
			HashMap<String, Object> dataArrayMap = new HashMap<String, Object>();
			//順位を格納
			dataArrayMap.put(RES_PARAM_RANK, salesRinxOfficeSummaryDto.getRank());
			//店舗CDを格納
			dataArrayMap.put(RES_PARAM_ID, salesRinxOfficeSummaryDto.getOfficeCd());
			//店舗名を格納
			dataArrayMap.put(RES_PARAM_NAME, officeDao.selectById(salesRinxOfficeSummaryDto.getOfficeCd()).getOfName());
			//所属店舗名を格納
			dataArrayMap.put(RES_PARAM_BELONG_OFFICE, PARAM_BLANK);
			//当月売上を格納
			dataArrayMap.put(RES_PARAM_C_SALES, PARAM_BLANK);
			//先月売上を格納
			dataArrayMap.put(RES_PARAM_P_SALES, salesRinxOfficeSummaryDto.getLastMonthSales());
			//月間最高売上を格納
			dataArrayMap.put(RES_PARAM_MAX_SALES, PARAM_BLANK);
			//月間最高新規単価を格納
			dataArrayMap.put(RES_PARAM_MAX_SALES_NEW, PARAM_BLANK);
			//月間最高追加額を格納
			dataArrayMap.put(RES_PARAM_MAX_ADD, PARAM_BLANK);
			//月間最高紹介人数を格納
			dataArrayMap.put(RES_PARAM_MAX_INTRODUCTION, PARAM_BLANK);

			salesRinxSummarList.add(dataArrayMap);
		}
		return salesRinxSummarList;
	}

	/**
	 * 個人追加ランキング(当月)Mapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<SalesRinxSummaryDto>
	 * @return　詰め替えたランキング
	 */
	private List<HashMap<String, Object>> personalRankingToMapOfCurrentMonth(Integer companyCd,
			List<SalesRinxStaffSummaryDto> salesRinxStaffSummaryDtoList)
			throws Exception {

		List<HashMap<String, Object>> salesRinxSummaryList = new ArrayList<HashMap<String, Object>>();

		for (SalesRinxStaffSummaryDto salesRinxStaffSummaryDto : salesRinxStaffSummaryDtoList) {
			HashMap<String, Object> dataArrayMap = new HashMap<String, Object>();
			//順位を格納
			dataArrayMap.put(RES_PARAM_RANK, salesRinxStaffSummaryDto.getRank());
			//担当者CDを格納
			dataArrayMap.put(RES_PARAM_ID, salesRinxStaffSummaryDto.getHaUserId());
			//担当者名を格納
			dataArrayMap.put(RES_PARAM_NAME,
					hansokuUserDao.selectById(companyCd, salesRinxStaffSummaryDto.getHaUserId()).getHaUserName());
			//所属店舗名を格納
			dataArrayMap.put(
					RES_PARAM_BELONG_OFFICE,
					tenpoGroupDao.selectById(
							hansokuUserDao.selectById(companyCd, salesRinxStaffSummaryDto.getHaUserId())
									.getTenpoGroupNo())
							.getTenpoGroupName());
			//当月売上を格納
			dataArrayMap.put(RES_PARAM_C_SALES, salesRinxStaffSummaryDto.getCurrentMonthSales());
			//先月売上を格納
			dataArrayMap.put(RES_PARAM_P_SALES, PARAM_BLANK);
			//月間最高売上を格納
			dataArrayMap.put(RES_PARAM_MAX_SALES, PARAM_BLANK);
			//月間最高新規単価を格納
			dataArrayMap.put(RES_PARAM_MAX_SALES_NEW, PARAM_BLANK);
			//月間最高追加額を格納
			dataArrayMap.put(RES_PARAM_MAX_ADD, PARAM_BLANK);
			//月間最高紹介人数を格納
			dataArrayMap.put(RES_PARAM_MAX_INTRODUCTION, PARAM_BLANK);

			salesRinxSummaryList.add(dataArrayMap);
		}
		return salesRinxSummaryList;
	}

	/**
	 * 店舗ランキング(前月)Mapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<SalesRinxStaffSummaryDto>
	 * @return　詰め替えたランキング
	 */
	private List<HashMap<String, Object>> personalRankingToMapOfLastMonth(Integer companyCd,
			List<SalesRinxStaffSummaryDto> salesRinxStaffSummaryDtoList)
			throws Exception {

		List<HashMap<String, Object>> salesRinxSummaryList = new ArrayList<HashMap<String, Object>>();

		for (SalesRinxStaffSummaryDto salesRinxStaffSummaryDto : salesRinxStaffSummaryDtoList) {
			HashMap<String, Object> dataArrayMap = new HashMap<String, Object>();
			//順位を格納
			dataArrayMap.put(RES_PARAM_RANK, salesRinxStaffSummaryDto.getRank());
			//担当者CDを格納
			dataArrayMap.put(RES_PARAM_ID, salesRinxStaffSummaryDto.getHaUserId());
			//担当者名を格納
			dataArrayMap.put(RES_PARAM_NAME,
					hansokuUserDao.selectById(companyCd, salesRinxStaffSummaryDto.getHaUserId()).getHaUserName());
			//所属店舗名を格納
			dataArrayMap.put(
					RES_PARAM_BELONG_OFFICE,
					tenpoGroupDao.selectById(
							hansokuUserDao.selectById(companyCd, salesRinxStaffSummaryDto.getHaUserId())
									.getTenpoGroupNo())
							.getTenpoGroupName());
			//当月売上を格納
			dataArrayMap.put(RES_PARAM_C_SALES, PARAM_BLANK);
			//先月売上を格納
			dataArrayMap.put(RES_PARAM_P_SALES, salesRinxStaffSummaryDto.getLastMonthSales());
			//月間最高売上を格納
			dataArrayMap.put(RES_PARAM_MAX_SALES, PARAM_BLANK);
			//月間最高新規単価を格納
			dataArrayMap.put(RES_PARAM_MAX_SALES_NEW, PARAM_BLANK);
			//月間最高追加額を格納
			dataArrayMap.put(RES_PARAM_MAX_ADD, PARAM_BLANK);
			//月間最高紹介人数を格納
			dataArrayMap.put(RES_PARAM_MAX_INTRODUCTION, PARAM_BLANK);

			salesRinxSummaryList.add(dataArrayMap);
		}
		return salesRinxSummaryList;
	}

}
