package jp.co.groony.hm.web.hmms.hmms084;

import java.io.File;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PostFilesDto;
import jp.co.groony.hm.dto.StreetDto;
import jp.co.groony.hm.dto.StreetGalleryDto;

/**
 * 街角フォトギャラリー一覧取得ロジッククラス
 * @author k.nishikawa
 *
 */
public class StreetCornerPhotoGalleryListGettingLogic extends ResponseCreatorLogic {

	/**
	 * パラメーター　投稿時間
	 */
	private static final String RES_PARAM_POST_TIME = "post_time";
	/**
	 * パラメーター　街角ID
	 */
	private static final String RES_PARAM_S_ID = "s_id";
	/**
	 * パラメーター　街角名
	 */
	private static final String RES_PARAM_S_MEI = "s_mei";
	/**
	 * パラメーター　街角名(カナ)
	 */
	private static final String RES_PARAM_S_KANA = "s_kana";
	/**
	 * パラメーター　街角名(英字)
	 */
	private static final String RES_PARAM_S_NAME = "s_name";
	/**
	 * パラメーター　ｲﾝﾀﾋﾞｭｰｲｰ
	 */
	private static final String RES_PARAM_INTERVIEWEE = "interviewee";
	/**
	 * パラメーター　投稿テキスト
	 */
	private static final String RES_PARAM_BODY = "body";
	/**
	 * パラメーター　ファイルリスト
	 */
	private static final String RES_PARAM_FILE_LIST = "file_list";
	/**
	 * パラメーター　街角ギャラリーリスト
	 */
	private static final String RES_PARAM_G_LIST = "g_list";
	/**
	 * パラメーター　ギャラリーID
	 */
	private static final String RES_PARAM_G_ID = "g_id";
	/**
	 * パラメーター　街角リスト
	 */
	private static final String RES_PARAM_S_LIST = "s_list";

	/**
	 * 街角ギャラリー投稿画像用URLフォーマット
	 */
	private static final String IMAGE_URL_STREET_GALLERY = "{0}" + HmConst.COMPANY_FOLDER_NAME + File.separator + "{1}" + File.separator  //  company/{1:会社コード}/
			                                                     + HmConst.SNS_IMG_FOLDER_NAME + File.separator + "{2}" + File.separator; //  sns/{3:画像ファイル名}

	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		//パラメーター取得
		String token = request.getParameter(PARAM_ITEM_T);

		String targetDate = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_Y)) != null) {
			targetDate = request.getParameter(PARAM_ITEM_Y);
		}

		Integer limit = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_L)) != null) {
			limit = Integer.parseInt(request.getParameter(PARAM_ITEM_L));
		}

		Integer offset = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_O)) != null) {
			offset = Integer.parseInt(request.getParameter(PARAM_ITEM_O));
		}

		Integer streetId = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_S)) != null) {
			streetId = Integer.parseInt(request.getParameter(PARAM_ITEM_S));
		}

		Integer gyaId = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_E)) != null) {
			gyaId = Integer.parseInt(request.getParameter(PARAM_ITEM_E));
		}

		//会社コード取得
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();

		//必須パラメーターが設定されていない場合、
		if (isEmpty(companyCd) || isEmpty(token)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		Integer companyCdInt = Integer.parseInt(companyCd);

		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		List<StreetGalleryDto> streetGalleryDtoList = streetGalleryDao.selectByTargetDate(companyCdInt, streetId, targetDate, limit, offset, gyaId);

		//街角ギャラリー情報取得および格納
		Map<String, Object> streetGalleryToMap = streetGalleryToMapOfTenpo(streetGalleryDtoList);

		resultmap.put(PARAM_DATA_ARRAY, streetGalleryToMap);

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);
	}

	/**
	 * 街角ギャラリー情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<StreetGalleryDto>
	 * @return　詰め替えた投稿情報
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private Map<String, Object> streetGalleryToMapOfTenpo(List<StreetGalleryDto> streetGalleryDtoList) throws Exception {
		Map<StreetDto, Object> streetGalleryMap = new TreeMap<StreetDto, Object>(); // 街角リストのソートを行うために TreeMap を使用する
		Map<Integer, StreetDto> streetMap = new HashMap<Integer, StreetDto>();
		for (StreetGalleryDto streetGalleryDto : streetGalleryDtoList) {
			if (!streetMap.containsKey(streetGalleryDto.getStreetId())) {
				Map<String, Object> newStreet = new HashMap<String, Object>();
				StreetDto street = streetDao.selectById(streetGalleryDto.getCompanyCd(), streetGalleryDto.getStreetId());

				// 街角ID
				newStreet.put(RES_PARAM_S_ID, covertNullIntoBlank(street.getStreetId()));
				//街角名
				newStreet.put(RES_PARAM_S_MEI, covertNullIntoBlank(street.getStreetMei()));
				//街角名(カナ)
				newStreet.put(RES_PARAM_S_KANA, covertNullIntoBlank(street.getStreetKana()));
				//街角名(英字)
				newStreet.put(RES_PARAM_S_NAME, covertNullIntoBlank(street.getStreetName()));
				// 街角ギャラリーリスト
				newStreet.put(RES_PARAM_G_LIST, new ArrayList<Map<String, Object>>());

				streetGalleryMap.put(street, newStreet);
				streetMap.put(streetGalleryDto.getStreetId(), street);
			}

			Map<String, Object> galleryMap = new HashMap<String, Object>();

			// 投稿ID
			galleryMap.put(RES_PARAM_G_ID, covertNullIntoBlank(streetGalleryDto.getGalleryId()));
			// 投稿時間
			galleryMap.put(RES_PARAM_POST_TIME, new SimpleDateFormat("MMMM yyyy", Locale.ENGLISH).format(streetGalleryDto.getRegDate()));
			// インタビューイー
			galleryMap.put(RES_PARAM_INTERVIEWEE, covertNullIntoBlank(streetGalleryDto.getInterviewee()));
			// 投稿テキスト
			galleryMap.put(RES_PARAM_BODY, covertNullIntoBlank(streetGalleryDto.getGalleryBody()));

			//ファイル情報格納
			//投稿IDからファイル情報を抽出する。
			List<PostFilesDto> postFilesDtoList = postFilesDao.selectByGyaId(streetGalleryDto.getCompanyCd(), streetGalleryDto.getGalleryId());

			//ファイル情報取得および格納
			List<HashMap<String, Object>> postFilesToMapList = postFilesToMap(postFilesDtoList);
			galleryMap.put(RES_PARAM_FILE_LIST, postFilesToMapList);

			StreetDto key = streetMap.get(streetGalleryDto.getStreetId());
			List<Map<String, Object>> galleryList = (List<Map<String, Object>>)((Map<String, Object>)streetGalleryMap.get(key)).get(RES_PARAM_G_LIST);
			galleryList.add(galleryMap);
		}

		Map<String, Object> result = new HashMap<String, Object>();
		result.put(RES_PARAM_S_LIST, new ArrayList<Object>(streetGalleryMap.values()));
		return result;
	}

	/**
	 * ファイル情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<PostFilesDto>
	 * @return　詰め替えたファイル情報
	 * @throws Exception
	 */
	private List<HashMap<String, Object>> postFilesToMap(List<PostFilesDto> postFilesDtoList) throws Exception {

		List<HashMap<String, Object>> postFilesList = new ArrayList<HashMap<String, Object>>();

		for (PostFilesDto postFilesDto : postFilesDtoList) {
			HashMap<String, Object> postFilesMap = new HashMap<String, Object>();

			//url格納
			if (!isEmpty(postFilesDto.getFileName())) {
				//ファイル名が空もしくはnullではない場合はファイルのURLを取得する
				String url = MessageFormat.format(IMAGE_URL_STREET_GALLERY, hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY), postFilesDto.getCompanyCd(), postFilesDto.getFileName());
				postFilesMap.put(PARAM_URL, url);
			} else {
				postFilesMap.put(PARAM_URL, PARAM_BLANK);
			}

			postFilesList.add(postFilesMap);
		}
		return postFilesList;
	}

}
