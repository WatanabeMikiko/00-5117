package jp.co.groony.hm.web.hmms.hmms084;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PostFilesDto;
import jp.co.groony.hm.dto.PostInfoDto;
import jp.co.groony.hm.dto.PostStampDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmTenpoGroupLogic;
import jp.co.groony.util.GrDate;

/**
 * プレスリリース・RINXフィード一覧取得ロジッククラス
 * @author k.sekihara
 *
 */
public class PressReleaseGettingLogic extends ResponseCreatorLogic {

	/**
	 * パラメーター　ユーザID
	 */
	private static final String PARAM_USER_ID = "user_id";
	/**
	 * パラメーター　ユーザ名
	 */
	private static final String PARAM_USER_NAME = "user_name";
	/**
	 * パラメーター　プロフィール画像URL
	 */
	private static final String PARAM_PROFILE_IMAGE = "profile_image";
	/**
	 * パラメーター　投稿時間
	 */
	private static final String PARAM_POST_TIME = "post_time";
	/**
	 * パラメーター　投稿テキスト
	 */
	private static final String PARAM_BODY = "body";
	/**
	 * パラメーター　ファイル
	 */
	private static final String PARAM_FILE = "file";
	/**
	 * パラメーター　url
	 */
	private static final String PARAM_URL = "url";
	/**
	 * パラメーター id
	 */
	private static final String PARAM_ID = "id";
	/**
	 * パラメーター type
	 */
	private static final String PARAM_TYPE = "type";
	/**
	 * パラメーター プレリリースID
	 */
	private static final String PARAM_P_ID = "p_id";
	/**
	 * パラメーター フィードID
	 */
	private static final String PARAM_F_ID = "f_id";
	/**
	 * パラメーター スタンプ種別
	 */
	private static final String PARAM_STAMP_COUNT = "stamp_count";
	/**
	 * パラメーター スタンプ数
	 */
	private static final String PARAM_COUNT = "count";
	/**
	 * パラメーター 自分のスタンプ
	 */
	private static final String PARAM_MY_STAMP = "my_stamp";
	/**
	 * パラメーター タグID
	 */
	private static final String PARAM_TAG_ID = "tag_id";
	/**
	 * パラメーター タグ名
	 */
	private static final String PARAM_TAG_NAME = "tag_name";
	/**
	 * パラメーター タグ一覧
	 */
	private static final String PARAM_TAG_LIST = "tag_list";
	/**
	 * パラメーター 表示順（タグ）
	 */
	private static final String PARAM_DISP_ORDER = "dsp_no";
	/**
	 * パラメーター コメント
	 */
	private static final String PARAM_COMMENT = "comment";
	/**
	 * パラメーター コメントID
	 */
	private static final String PARAM_COM_ID = "com_id";
	/**
	 * パラメーター プレスリリース未読件数
	 */
	private static final String PARAM_P_CNT = "p_cnt";
	/**
	 * 投稿タイプ(プレスリリース)
	 */
	private static final String POST_TYPE_PRESS_RELEASE = "1";
	/**
	 * 投稿タイプ(RINXフィード)
	 */
	private static final String POST_TYPE_RINX_FEED = "2";
	/**
	 * 汎用コード(投稿タグ用)
	 */
	private static final String HANYOU_CODE_POST_TAG = "0000000150";

	/**
	 * ユーザ情報取得ロジック
	 */
	public transient HmTenpoGroupLogic hmTenpoGroupLogic;

	/**
	 * プレスリリース・RINXフィード一覧取得レスポンス取得
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {

		//パラメーター取得
		String token = request.getParameter(PARAM_ITEM_T);
		String postType = request.getParameter(PARAM_ITEM_Z);
		Integer targetYear = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_Y)) != null) {
			targetYear = Integer.parseInt(request.getParameter(PARAM_ITEM_Y));
		}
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

		Integer postId = null;
		if (convertParaInToNull(request.getParameter(PARAM_ITEM_E)) != null) {
			postId = Integer.parseInt(request.getParameter(PARAM_ITEM_E));
		}

		//会社コード取得
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();

		//必須パラメーターが設定されていない場合、
		if (isEmpty(companyCd) || isEmpty(token) || isEmpty(postType)) {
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
		HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(companyCdInt, deviceInfoDto.getIdString());
		List<PostInfoDto> postInfoDtoList = new ArrayList<PostInfoDto>();

		//パラメーターからレスポンスに必要なデータを取得する。
		if (postType.equals(POST_TYPE_PRESS_RELEASE)) {
			postInfoDtoList = postInfoDao.selectByVarious(companyCdInt, postType, targetYear, postUserId,
					limit, offset, postId);

		} else if (postType.equals(POST_TYPE_RINX_FEED)) {
			//ログインユーザ店舗グループ番号取得。リンクスフィード投稿閲覧範囲が無ければ通常の店舗グループコードを使う。
			Integer tenpoGroupNo = hansokuUserDto.getTenpoGroupNo();
			Integer rinxFeedTenpoGroupNo = hansokuUserDto.getRinxFeedTenpoGroupNo();
			if (rinxFeedTenpoGroupNo != null) {
				tenpoGroupNo = rinxFeedTenpoGroupNo;
			}

			//ログインユーザーの所属店舗の上位下位権限の店舗グループ一覧取得
			List<TenpoGroupDto> loginUserTenpoGroupDtoList = hmTenpoGroupLogic.getUpDownTenpoGroupList(companyCdInt,
					tenpoGroupNo);
			Integer[] tenpoGroup = new Integer[loginUserTenpoGroupDtoList.size()];
			int i = 0;
			for (TenpoGroupDto loginUserTenpoGroupDto : loginUserTenpoGroupDtoList) {
				tenpoGroup[i] = loginUserTenpoGroupDto.getTenpoGroupNo();
				i++;
			}
			if (tenpoGroup.length > 0) {
				postInfoDtoList = postInfoDao.selectByTenpoGroup(tenpoGroup, companyCdInt, postType, targetYear, postUserId,
						limit, offset, postId);
			}
		}
		//投稿情報取得および格納
		List<HashMap<String, Object>> postInfoToMapList = postInfoToMap(companyCdInt,
				postInfoDtoList, postType, hansokuUserDto.getHaUserId());

		HashMap<String, Object> resultmap = new HashMap<String, Object>();
		resultmap.put(PARAM_DATA_ARRAY, postInfoToMapList);

		// RINXフィードの場合にタグ一覧を格納およびプレスリリースの件数を取得
		if (postType.equals(POST_TYPE_RINX_FEED)) {
			List<CHanyouMastDto> tagList = cHanyouMastDao.selectByHanyouCd(companyCdInt, HANYOU_CODE_POST_TAG);
			if (tagList != null && tagList.size() > 0) {
				List<HashMap<String, Object>> postTagDtoToMapList = postTagListToMap(companyCdInt, tagList);
				if (postTagDtoToMapList != null && postTagDtoToMapList.size() > 0) {
					resultmap.put(PARAM_TAG_LIST, postTagDtoToMapList);
				}
			}
			
			//プレスリリース取得日時より後に投稿されたプレスリリースの件数を取得
			int cnt = postInfoDao.selectPressReleaseCnt(companyCdInt, hansokuUserDto.getPrGetDatetime());
			resultmap.put(PARAM_P_CNT, cnt);
			
		} else if(postType.equals(POST_TYPE_PRESS_RELEASE)) {
			resultmap.put(PARAM_P_CNT, PARAM_BLANK);
			
			//プレスリリース取得日時を更新する。
			hansokuUserDto.setPrGetDatetime(GrDate.getSysTimestamp());
			hansokuUserDao.update(hansokuUserDto);
		}
				
		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, resultmap);
	}

	/**
	 * 投稿情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<PostInfoDto>
	 * @param  postType
	 * @return　詰め替えた投稿情報
	 * @throws Exception 
	 */
	private List<HashMap<String, Object>> postInfoToMap(Integer companyCd,
			List<PostInfoDto> postInfoDtoList, String postType, String haUserId) throws Exception {

		List<HashMap<String, Object>> postInfoList = new ArrayList<HashMap<String, Object>>();

		for (PostInfoDto postInfoDto : postInfoDtoList) {
			HashMap<String, Object> dataArrayMap = new HashMap<String, Object>();

			//ユーザID格納
			dataArrayMap.put(PARAM_USER_ID, postInfoDto.getRegUser());

			//ユーザ名格納
			dataArrayMap.put(PARAM_USER_NAME, covertNullIntoBlank(postInfoDto.getHaUserName()));

			//プロフィール画像URL格納
			if (!isEmpty(postInfoDto.getHaUserImage())) {
				//画像ファイル名が空もしくはnullではない場合は画像ファイルのURIを取得する

				String userImgUrl =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
								HmConst.COMPANY_FOLDER_NAME + File.separator +
								postInfoDto.getCompanyCd() + File.separator +
								HmConst.USER_FOLDER_NAME + File.separator +
								postInfoDto.getHaUserDataDir() + File.separator +
								HmConst.USER_IMG_FOLDER_NAME + File.separator +
								postInfoDto.getHaUserImage();
				dataArrayMap.put(PARAM_PROFILE_IMAGE, userImgUrl);
			} else {
				dataArrayMap.put(PARAM_PROFILE_IMAGE, PARAM_BLANK);
			}

			//投稿時間格納
			dataArrayMap.put(PARAM_POST_TIME,
					new SimpleDateFormat("yyyy/MM/dd HH:mm").format(postInfoDto.getRegDate()));

			//投稿テキスト格納
			dataArrayMap.put(PARAM_BODY, covertNullIntoBlank(postInfoDto.getPostBody()));

			//ファイル情報格納
			//投稿IDからファイル情報を抽出する。
			List<PostFilesDto> postFilesDtoList = postFilesDao.selectByPostId(companyCd, postInfoDto.getPostId());
			//ファイル情報取得および格納
			List<HashMap<String, Object>> postFilesToMapList = postFilesToMap(companyCd, postFilesDtoList);
			dataArrayMap.put(PARAM_FILE, postFilesToMapList);

			//プレリリースID格納
			if (postInfoDto.getPostType().equals(POST_TYPE_PRESS_RELEASE)) {
				dataArrayMap.put(PARAM_P_ID, postInfoDto.getPostId());
			} else {
				dataArrayMap.put(PARAM_P_ID, "");
			}

			//RINXフィード専用レスポンス
			if (postInfoDto.getPostType().equals(POST_TYPE_RINX_FEED)) {

				//リンクスフィードID格納
				dataArrayMap.put(PARAM_F_ID, postInfoDto.getPostId());
				//スタンプ情報を取得
				List<PostStampDto> postStampDtoList = postStampDao.selectStampCntByid(companyCd,
						haUserId, postInfoDto.getPostId());
				//スタンプ数等取得および格納
				List<HashMap<String, Object>> postStampToMapList = postStampToMap(postStampDtoList);
				dataArrayMap.put(PARAM_STAMP_COUNT, postStampToMapList);

				//タグID格納
				dataArrayMap.put(PARAM_TAG_ID, postInfoDto.getPostTagId());
				//タグ名格納
				String tag_name = null;
				if (cHanyouMastDao.selectById(companyCd, HANYOU_CODE_POST_TAG, postInfoDto.getPostTagId()) != null) {
					tag_name = cHanyouMastDao.selectById(companyCd, HANYOU_CODE_POST_TAG, postInfoDto.getPostTagId())
							.getItemName();
				}
				dataArrayMap.put(PARAM_TAG_NAME, tag_name);

				//コメント情報を取得
				//コメント情報を抽出する。
				List<PostInfoDto> postCommentDtoList = postInfoDao.selectCommentByPostOwnerId(companyCd,
						postInfoDto.getPostId());
				//ファイル情報取得および格納
				List<HashMap<String, Object>> postCommentDtoToMapList = postCommentToMap(companyCd, postCommentDtoList);
				dataArrayMap.put(PARAM_COMMENT, postCommentDtoToMapList);
			}

			postInfoList.add(dataArrayMap);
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

			//ファイルID格納
			postFilesMap.put(PARAM_ID, postFilesDto.getFileId());

			//ファイルタイプ格納
			postFilesMap.put(PARAM_TYPE, covertNullIntoBlank(postFilesDto.getFileType()));

			postFilesList.add(postFilesMap);
		}
		return postFilesList;
	}

	/**
	 * スタンプ情報をHashMapのリストに詰め替える
	 * @param  List<PersonalGoalsDto>
	 * @return　詰め替えたスタンプ情報
	 * @throws Exception 
	 */
	private List<HashMap<String, Object>> postStampToMap(List<PostStampDto> postStampDtoList)
			throws Exception {

		List<HashMap<String, Object>> postStampList = new ArrayList<HashMap<String, Object>>();

		for (PostStampDto postStampDto : postStampDtoList) {
			HashMap<String, Object> postStampMap = new HashMap<String, Object>();

			//スタンプ種別格納
			postStampMap.put(PARAM_TYPE, postStampDto.getStampType());

			//スタンプ回数を格納
			postStampMap.put(PARAM_COUNT, postStampDto.getStampcount());

			//自分のスタンプを格納
			postStampMap.put(PARAM_MY_STAMP, String.valueOf(postStampDto.getPostUserStamp()));

			postStampList.add(postStampMap);
		}
		return postStampList;
	}

	/**
	 * コメント情報をHashMapのリストに詰め替える
	 * @param  companyCd
	 * @param  List<PostInfoDto>
	 * @return　詰め替えたスタンプ情報
	 * @throws Exception 
	 */
	private List<HashMap<String, Object>> postCommentToMap(Integer companyCd, List<PostInfoDto> postCommentDtoList)
			throws Exception {

		List<HashMap<String, Object>> postCommentList = new ArrayList<HashMap<String, Object>>();

		for (PostInfoDto postCommentDto : postCommentDtoList) {
			HashMap<String, Object> postCommentMap = new HashMap<String, Object>();

			//ユーザID格納
			postCommentMap.put(PARAM_USER_ID, postCommentDto.getRegUser());

			//コメントID格納
			postCommentMap.put(PARAM_COM_ID, postCommentDto.getPostId());

			//ユーザ名格納
			postCommentMap.put(PARAM_USER_NAME, postCommentDto.getHaUserName());

			//プロフィール画像URL格納
			if (!isEmpty(postCommentDto.getHaUserImage())) {
				//画像ファイル名が空もしくはnullではない場合は画像ファイルのURIを取得する

				String userImgUrl =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
								HmConst.COMPANY_FOLDER_NAME + File.separator +
								postCommentDto.getCompanyCd() + File.separator +
								HmConst.USER_FOLDER_NAME + File.separator +
								postCommentDto.getHaUserDataDir() + File.separator +
								HmConst.USER_IMG_FOLDER_NAME + File.separator +
								postCommentDto.getHaUserImage();
				postCommentMap.put(PARAM_PROFILE_IMAGE, userImgUrl);
			} else {
				postCommentMap.put(PARAM_PROFILE_IMAGE, PARAM_BLANK);
			}

			//投稿時間格納
			postCommentMap.put(PARAM_POST_TIME,
					new SimpleDateFormat("yyyy/MM/dd HH:mm").format(postCommentDto.getRegDate()));

			//投稿テキスト格納
			postCommentMap.put(PARAM_BODY, covertNullIntoBlank(postCommentDto.getPostBody()));

			postCommentList.add(postCommentMap);
		}
		return postCommentList;
	}

	/**
	 * タグ一覧をHashMapのリストに詰め替える
	 *
	 * @param companyCd
	 * @param  List<CHanyouMastDto>
	 * @return タグ一覧
	 * @throws Exception
	 */
	private List<HashMap<String, Object>> postTagListToMap(Integer companyCd, List<CHanyouMastDto> tagList)
			throws Exception {
		List<HashMap<String, Object>> postTagMapList = new ArrayList<HashMap<String, Object>>();

		for (CHanyouMastDto cHanyouMastDto : tagList) {
			HashMap<String, Object> postTagMap = new HashMap<String, Object>();

			// タグID格納
			postTagMap.put(PARAM_TAG_ID, cHanyouMastDto.getItemCd());

			// タグ名格納
			postTagMap.put(PARAM_TAG_NAME, cHanyouMastDto.getItemName());

			// 表示順を格納
			postTagMap.put(PARAM_DISP_ORDER, String.valueOf(cHanyouMastDto.getDspOrder()));

			postTagMapList.add(postTagMap);
		}
		return postTagMapList;
	}
}
