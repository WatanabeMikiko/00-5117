package jp.co.groony.hm.web.hmms.hmms084;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.PostFilesDto;
import jp.co.groony.hm.dto.PostInfoDto;

/**
 * ニュースフィード・シリーズ漫画一覧取得ロジッククラス
 * @author k.nishikawa
 *
 */
public class NewsFeedSeriesCartoonListGettingLogic extends ResponseCreatorLogic {

	/**
	 * パラメーター　投稿時間
	 */
	private static final String RES_PARAM_POST_TIME = "post_time";
	/**
	 * パラメーター　投稿店舗名
	 */
	private static final String RES_PARAM_POST_SHOP = "post_shop";
	/**
	 * パラメーター　投稿タイトル
	 */
	private static final String RES_PARAM_TITLE = "title";
	/**
	 * パラメーター　投稿テキスト
	 */
	private static final String RES_PARAM_BODY = "body";
	/**
	 * パラメーター　ファイルリスト
	 */
	private static final String RES_PARAM_FILE_LIST = "file_list";
	/**
	 * パラメーター　記事ID
	 */
	private static final String RES_PARAM_N_ID = "n_id";
	/**
	 * パラメーター　投稿タイプ(ニュースフィード)
	 */
	private static final String POST_TYPE_NEWSFEED = "4";
	/**
	 * パラメーター　投稿タイプ(シリーズ漫画)
	 */
	private static final String POST_TYPE_MANGA = "5";
	/**
	 * パラメーター　投稿タイプ(男の豆知識)
	 */
	private static final String POST_TYPE_MAMETISIKI = "6";

	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {

		//パラメーター取得
		String token = request.getParameter(PARAM_ITEM_T);

		//投稿タイプ取得
		String posttype = request.getParameter(PARAM_ITEM_Z);

		//対象年取得
		Integer targetYear = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_Y)) != null) {
			targetYear = Integer.parseInt(request.getParameter(PARAM_ITEM_Y));
		}

		//投稿店舗コード
		String postTenpoCd = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_I)) != null) {
			postTenpoCd = request.getParameter(PARAM_ITEM_I);
		}

		Integer limit = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_L)) != null) {
			limit = Integer.parseInt(request.getParameter(PARAM_ITEM_L));
		}

		Integer offset = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_O)) != null) {
			offset = Integer.parseInt(request.getParameter(PARAM_ITEM_O));
		}

		//記事ID
		Integer postId = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_E)) != null) {
			postId = Integer.parseInt(request.getParameter(PARAM_ITEM_E));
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
			//デバイス情報を取得できなかった場合result_cd=2、message="該当する会員がいません" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER_RESERVATION, RESULT_BLANK);
		}
		int idnumber = deviceInfoDto.getIdNumber();

		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		List<PostInfoDto> postInfoDtoList = null;
		List<HashMap<String, Object>> dataArrayMapList;
		if (posttype.equals(POST_TYPE_NEWSFEED)) {
			//投稿タイプがニュースフィードのとき
			if (postTenpoCd == null) {
				//投稿店舗コードが指定されていないとき
				//パラメーターからレスポンスに必要なデータを取得する。
				postInfoDtoList = postInfoDao.selectNewsFeedByKokyaku(companyCdInt, idnumber, targetYear, limit,
						offset, postId);

			} else {
				//投稿店舗コードが指定されているとき
				//パラメーターからレスポンスに必要なデータを取得する。
				postInfoDtoList = postInfoDao.selectNewsFeedByTenpoGroup(companyCdInt, targetYear, limit,
						offset, postId,
						Integer.parseInt(postTenpoCd));
			}

		} else if (posttype.equals(POST_TYPE_MANGA) || posttype.equals(POST_TYPE_MAMETISIKI)) {
			//投稿タイプがシリーズ漫画、豆知識の場合
			//パラメーターからレスポンスに必要なデータを取得する。
			postInfoDtoList = postInfoDao.selectByVarious2(companyCdInt, posttype, targetYear, null, limit, offset,
					postId);

		}
		//投稿情報取得および格納
		dataArrayMapList = postInfoToMap(companyCdInt, postInfoDtoList);
		resultmap.put(PARAM_DATA_ARRAY, dataArrayMapList);

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);
	}

	/**
	 * 投稿情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<PostInfoDto>
	 * @return　詰め替えた投稿情報
	 * @throws Exception 
	 */
	private List<HashMap<String, Object>> postInfoToMap(Integer companyCd,
			List<PostInfoDto> postInfoDtoList) throws Exception {

		List<HashMap<String, Object>> postInfoList = new ArrayList<HashMap<String, Object>>();

		for (PostInfoDto postInfoDto : postInfoDtoList) {
			HashMap<String, Object> postInfoMap = new HashMap<String, Object>();

			//投稿時間格納
			postInfoMap.put(RES_PARAM_POST_TIME,
					new SimpleDateFormat("yyyy/MM/dd HH:mm").format(postInfoDto.getRegDate()));

			//投稿店舗グループ名
			postInfoMap.put(RES_PARAM_POST_SHOP, covertNullIntoBlank(postInfoDto.getTenpoGroupName()));

			//投稿タイトル
			postInfoMap.put(RES_PARAM_TITLE, covertNullIntoBlank(postInfoDto.getPostTitle()));

			//投稿テキスト
			postInfoMap.put(RES_PARAM_BODY, covertNullIntoBlank(postInfoDto.getPostBody()));

			//ファイル情報格納
			//投稿IDからファイル情報を抽出する。
			List<PostFilesDto> postFilesDtoList = postFilesDao.selectByPostId(companyCd, postInfoDto.getPostId());
			
			//ファイル情報取得および格納
			List<HashMap<String, Object>> postFilesToMapList = postFilesToMap(companyCd, postFilesDtoList);
			postInfoMap.put(RES_PARAM_FILE_LIST, postFilesToMapList);
			
			//記事ID格納
			postInfoMap.put(RES_PARAM_N_ID, covertNullIntoBlank(postInfoDto.getPostId()));
			
			postInfoList.add(postInfoMap);
		}
		return postInfoList;
	}

	/**
	 * ファイル情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<PostFilesDto>
	 * @return　詰め替えたファイル情報
	 * @throws Exception 
	 */
	private List<HashMap<String, Object>> postFilesToMap(Integer companyCd,
			List<PostFilesDto> postFilesDtoList) throws Exception {

		List<HashMap<String, Object>> postFilesList = new ArrayList<HashMap<String, Object>>();

		for (PostFilesDto postFilesDto : postFilesDtoList) {
			HashMap<String, Object> postFilesMap = new HashMap<String, Object>();

			//url格納
			if (!isEmpty(postFilesDto.getFileName())) {
				//ファイル名が空もしくはnullではない場合はファイルのURLを取得する

				String url =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
								HmConst.COMPANY_FOLDER_NAME + File.separator +
								companyCd + File.separator +
								SNS_UP_FOLDER_NAME + File.separator +
								postFilesDto.getFileName();
				postFilesMap.put(PARAM_URL, url);
			} else {
				postFilesMap.put(PARAM_URL, PARAM_BLANK);
			}

			postFilesList.add(postFilesMap);
		}
		return postFilesList;
	}
}
