package jp.co.groony.hm.web.hmms.hmms084;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AlbumInfoDto;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.PostFilesDto;

/**
 * メモリーズ情報一覧取得ロジッククラス
 * @author k.sekihara
 *
 */
public class MemoriesGettingLogic extends ResponseCreatorLogic {

	/**
	 * パラメーター　メモリーID
	 */
	private static final String PARAM_MEM_ID = "m_id";
	/**
	 * パラメーター　メモリー名
	 */
	private static final String PARAM_MEM_NAME = "memory_name";
	/**
	 * パラメーター　作成日時
	 */
	private static final String PARAM_CREATE_TIME = "create_time";
	/**
	 * パラメーター　イメージ
	 */
	private static final String PARAM_IMAGE = "imege";
	/**
	 * パラメーター　メモリー画像
	 */
	private static final String PARAM_MEM_URL = "url";
	/**
	 * パラメーター　メモリー画像ID
	 */
	private static final String PARAM_MEM_IME_ID = "id";
	/**
	 * パラメーター　ファイルタイプ
	 */
	private static final String PARAM_FILE_TYPE = "type";
	/**
	 * パラメーター　背景画像ID
	 */
	private static final String PARAM_COVER_ID = "cover_id";
	/**
	 * パラメーター　背景画像
	 */
	private static final String PARAM_COVER_URL = "cover_url";

	/**
	 * メモリーズ情報一覧取得レスポンス取得
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		//パラメーター取得
		String token = request.getParameter(PARAM_ITEM_T);
		String postUserId = null;
		if (!isEmpty(request.getParameter(PARAM_ITEM_I))) {
			postUserId = request.getParameter(PARAM_ITEM_I);
		}
		Integer limit = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_L)) != null) {
			limit = Integer.parseInt(request.getParameter(PARAM_ITEM_L));
		}

		Integer offset = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_O)) != null) {
			offset = Integer.parseInt(request.getParameter(PARAM_ITEM_O));
		}

		Integer memId = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_E)) != null) {
			memId = Integer.parseInt(request.getParameter(PARAM_ITEM_E));
		}
		
		Integer targetYear = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_Y)) != null) {
			targetYear = Integer.parseInt(request.getParameter(PARAM_ITEM_Y));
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

		//パラメーターからレスポンスに必要なデータを取得する。
		List<AlbumInfoDto> albumInfoDtoList = albumInfoDao.selectByVarious(companyCdInt, postUserId, limit, offset,
				memId,targetYear);
		//アルバム情報取得および格納
		List<HashMap<String, Object>> albumInfoToMapList = albumInfoToMap(companyCdInt, albumInfoDtoList);
		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		resultmap.put(PARAM_DATA_ARRAY, albumInfoToMapList);

		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);
	}

	/**
	 * アルバム情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<PostFilesDto>
	 * @return　詰め替えたアルバム情報
	 * @throws Exception 
	 */
	private List<HashMap<String, Object>> albumInfoToMap(Integer companyCd,
			List<AlbumInfoDto> albumInfoDtoList) throws Exception {

		List<HashMap<String, Object>> albumInfoList = new ArrayList<HashMap<String, Object>>();

		for (AlbumInfoDto albumInfoDto : albumInfoDtoList) {
			HashMap<String, Object> albumInfoMap = new HashMap<String, Object>();

			//メモリーID格納
			albumInfoMap.put(PARAM_MEM_ID, albumInfoDto.getAlbumId());

			//メモリー名格納
			albumInfoMap.put(PARAM_MEM_NAME, covertNullIntoBlank(albumInfoDto.getAlbumTitle()));

			//作成日時
			albumInfoMap.put(PARAM_CREATE_TIME,
					new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(albumInfoDto.getRegDate()));

			//パラメーターからイメージレスポンスに必要なデータを取得する。
			List<PostFilesDto> PostFilesDtoList = postFilesDao.selectBymemId(companyCd, albumInfoDto.getAlbumId());
			//アルバム情報取得および格納
			List<HashMap<String, Object>> albumInfoToMapList = imageToMap(companyCd, PostFilesDtoList);
			albumInfoMap.put(PARAM_IMAGE, albumInfoToMapList);

			//背景画像ID
			albumInfoMap.put(PARAM_COVER_ID, covertNullIntoBlank(albumInfoDto.getCoverId()));
			//背景画像
			PostFilesDto postFilesDto = postFilesDao.selectCoverBymemId(companyCd, albumInfoDto.getAlbumId(), albumInfoDto.getCoverId());
			//url格納
			if (postFilesDto != null && !isEmpty(postFilesDto.getFileName())) {
				//ファイル名が空もしくはnullではない場合はファイルのURIを取得する

				String url = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + HmConst.COMPANY_FOLDER_NAME + "/" + companyCd + "/" +
						SNS_UP_FOLDER_NAME + "/" + postFilesDto.getFileName();
				albumInfoMap.put(PARAM_COVER_URL, url);
			} else {
				albumInfoMap.put(PARAM_COVER_URL, PARAM_BLANK);
			}

			albumInfoList.add(albumInfoMap);
		}
		return albumInfoList;
	}

	/**
	 * イメージをHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<PostFilesDto>
	 * @return　詰め替えたイメージ
	 * @throws Exception 
	 */
	private List<HashMap<String, Object>> imageToMap(Integer companyCd,
			List<PostFilesDto> postFilesDtoList) throws Exception {

		List<HashMap<String, Object>> postFilesList = new ArrayList<HashMap<String, Object>>();

		for (PostFilesDto postFilesDto : postFilesDtoList) {
			HashMap<String, Object> albumInfoMap = new HashMap<String, Object>();

			//メモリー画像URL格納
			//url格納
			if (!isEmpty(postFilesDto.getFileName())) {
				//ファイル名が空もしくはnullではない場合はファイルのURIを取得する

				String url = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + HmConst.COMPANY_FOLDER_NAME + "/" + companyCd + "/" +
						SNS_UP_FOLDER_NAME + "/" + postFilesDto.getFileName();
				albumInfoMap.put(PARAM_MEM_URL, url);
			} else {
				albumInfoMap.put(PARAM_MEM_URL, PARAM_BLANK);
			}

			//メモリー画像ファイルID格納
			albumInfoMap.put(PARAM_MEM_IME_ID, postFilesDto.getFileId());
			//ファイルタイプ格納
			albumInfoMap.put(PARAM_FILE_TYPE, postFilesDto.getFileType());
			postFilesList.add(albumInfoMap);
		}
		return postFilesList;
	}

}
