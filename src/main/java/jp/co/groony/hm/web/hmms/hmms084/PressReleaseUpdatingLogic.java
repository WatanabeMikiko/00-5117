package jp.co.groony.hm.web.hmms.hmms084;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PostInfoDto;
import jp.co.groony.hm.dto.PostStampDto;
import jp.co.groony.util.GrDate;

/**
 * プレスリリース・RINXフィード情報更新ロジッククラス
 * @author k.sekihara
 *
 */
public class PressReleaseUpdatingLogic extends ResponseCreatorLogic {

	/**
	 * 投稿タイプ(プレスリリース)
	 */
	private static final String POST_TYPE_PRESS_RELEASE = "1";
	/**
	 * 投稿タイプ(リンクスフィード)
	 */
	private static final String POST_TYPE_RINX_FEED = "2";
	/**
	 * 投稿タイプ(タグ)
	 */
	private static final String POST_TYPE_TAG = "3";
	/**
	 * 投稿タイプ(スタンプ)
	 */
	private static final String POST_TYPE_STAMP = "4";
	/**
	 * 投稿タイプ(コメント)
	 */
	private static final String POST_TYPE_COMMENT = "5";
	/**
	 * 投稿本文(文字列)
	 */
	private static final int POST_INFO_BODY_LENGTH = 3000;
	/**
	 * 投稿ID(0)
	 */
	private static final String POST_ID_ZERO = "0";
	/**
	 * メッセージ　投稿文字数が{POST_INFO_BODY_LENGTH}文字をオーバーしています。
	 */
	protected static final String MESSAGE_NG_MAXLENGTH = "投稿文字数が" + POST_INFO_BODY_LENGTH + "文字をオーバーしています。";	
	/**
	 * 投稿情報テーブル 投稿タイプ(コメント)
	 */
	private static final String POST_INFO_POST_TYPE_COMMENT = "3";

	/**
	 * プレスリリース・RINXフィード情報更新レスポンス作成
	 * @param request
	 * @return　JSON方式に変換したレスポンス
	 * @throws Exception 
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {

		//パラメーター取得
		String token = request.getParameter(PARAM_ITEM_T);
		String updType = request.getParameter(PARAM_ITEM_P);
		String postType = request.getParameter(PARAM_ITEM_Z);
		String updValue = request.getParameter(PARAM_ITEM_V);
		String postId = request.getParameter(PARAM_ITEM_E);
		if (isEmpty(postId)) {
			postId = POST_ID_ZERO;
		}
		if (updType.equals(UPD_TYPE_UPDATE) || updType.equals(UPD_TYPE_DELETE)) {
			if (postId.equals(POST_ID_ZERO)) {
				//更新、削除であるのに投稿IDが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す			
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
			}
		}
		Integer postIdInt = 0;
		postIdInt = Integer.parseInt(postId);

		//会社コード取得
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();
		Integer companyCdInt = Integer.parseInt(companyCd);

		//必須パラメーターが設定されていない場合、
		if (isEmpty(companyCd) || isEmpty(token) || isEmpty(updType) || isEmpty(postType)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		//投稿タイプがプレスリリース、RINXフィード、コメントの場合の投稿本文の長さチェック
		if (postType.equals(POST_TYPE_PRESS_RELEASE) || postType.equals(POST_TYPE_RINX_FEED)
				|| postType.equals(POST_TYPE_COMMENT)) {
			//アプリ側では800文字で制限している。APIではカラムの最大値(3000文字)を指定する。
			if ((UPD_TYPE_INSERT.equals(updType) || UPD_TYPE_UPDATE.equals(updType)) && updValue.length() > POST_INFO_BODY_LENGTH) {
				//入力フィールドの値がDBの制限値を超えていた場合はresult_cd=2、message="投稿文字数が{POST_INFO_BODY_LENGTH}文字をオーバーしています。" 結果=空のレスポンスを返す			
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MAXLENGTH, RESULT_BLANK);
			}
		}

		//トークンからデバイス情報を取得
		DeviceInfoDto deviceInfoDto = this.deviceInfoDao.selectByCompanyCdToken(companyCdInt, token);
		if (deviceInfoDto == null) {
			//デバイス情報を取得できなかった場合result_cd=2、message="該当するメンバーがいません" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER, RESULT_BLANK);
		}

		//デバイス情報からユーザーID(識別子(文字))を取得
		String userId = deviceInfoDto.getIdString();

		HansokuUserDto hansokuhansokuUserDto = hansokuUserDao.selectById(companyCdInt, userId);

		if (!hansokuhansokuUserDto.isExecutiveFlg()) {
			if (postType.equals(POST_TYPE_PRESS_RELEASE)) {
				//ユーザが幹部以外で投稿タイプがプレスリリースの場合result_cd=2、message="該当するメンバーに権限はありません。" 結果=空のレスポンスを返す			
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER_AUTHORITY, RESULT_BLANK);
			}

		}

		//更新タイプごとに更新処理をかける
		PostInfoDto postInfoDto = new PostInfoDto();
		PostStampDto postStampDto = new PostStampDto();
		Integer insertId = null;
		if (updType.equals(UPD_TYPE_INSERT)) {
			//追加時

			//該当IDの有無のチェック
			int cnt = postInfoDao.selectCntByid(companyCdInt, postIdInt);
			if (cnt == 0) {
				if (postType.equals(POST_TYPE_TAG) || postType.equals(POST_TYPE_COMMENT)
						|| postType.equals(POST_TYPE_STAMP)) {
					return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
				}
			}

			if (postType.equals(POST_TYPE_PRESS_RELEASE) || postType.equals(POST_TYPE_RINX_FEED)) {
				//プレスリリースまたはRINXフィードの場合
				insertId = postInfoDao.getNextvalPostIdSeq();
				postInfoDto.setCompanyCd(companyCdInt);
				postInfoDto.setPostId(insertId);
				postInfoDto.setPostType(postType);
				postInfoDto.setPostBody(updValue);
				if (postType.equals(POST_TYPE_RINX_FEED)) {
					//投稿ユーザの店舗グループを取得
					HansokuUserDto hansohansokuUserDto = hansokuUserDao.selectById(companyCdInt, userId);
					if (hansohansokuUserDto.getRinxFeedTenpoGroupNo() == null) {
						postInfoDto.setTenpoGroupNo(hansohansokuUserDto.getTenpoGroupNo());
					} else {
						postInfoDto.setTenpoGroupNo(hansohansokuUserDto.getRinxFeedTenpoGroupNo());
					}
				}
				postInfoDto.setRegUser(userId);
				postInfoDto.setRegDate(GrDate.getSysTimestamp());
				postInfoDto.setUpdUser(userId);
				postInfoDto.setTimestamp(GrDate.getSysTimestamp());
				postInfoDao.insert(postInfoDto);
			} else if (postType.equals(POST_TYPE_TAG)) {
				//タグの場合
				postInfoDao.updatePostInfoTag(companyCdInt, postIdInt, updValue, userId);
			} else if (postType.equals(POST_TYPE_STAMP)) {
				//スタンプの場合
				//レコードが存在するかチェック
				int stampExistCnt = postStampDao.selectCntByid(companyCdInt, postIdInt, updValue, userId);
				if (stampExistCnt == 0) {
					postStampDto.setCompanyCd(companyCdInt);
					postStampDto.setPostId(postIdInt);
					postStampDto.setStampType(updValue);
					postStampDto.setRegUser(userId);
					postStampDto.setRegDate(GrDate.getSysTimestamp());
					postStampDto.setUpdUser(userId);
					postStampDto.setTimestamp(GrDate.getSysTimestamp());
					postStampDao.insert(postStampDto);
				}

			} else if (postType.equals(POST_TYPE_COMMENT)) {
				//コメントの場合
				insertId = postInfoDao.getNextvalPostIdSeq();
				postInfoDto.setCompanyCd(companyCdInt);
				postInfoDto.setPostId(insertId);
				postInfoDto.setPostType(POST_INFO_POST_TYPE_COMMENT);
				postInfoDto.setPostOwnerId(postIdInt);
				postInfoDto.setPostBody(updValue);
				postInfoDto.setRegUser(userId);
				postInfoDto.setRegDate(GrDate.getSysTimestamp());
				postInfoDto.setUpdUser(userId);
				postInfoDto.setTimestamp(GrDate.getSysTimestamp());
				postInfoDao.insert(postInfoDto);
			}

		} else if (updType.equals(UPD_TYPE_UPDATE)) {
			//更新時

			//該当IDの有無のチェック
			int cnt = postInfoDao.selectCntByid(companyCdInt, postIdInt);
			if (cnt == 0) {
				if (postType.equals(POST_TYPE_PRESS_RELEASE)) {
					return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_PRESS_RELEASE_ID, RESULT_BLANK);
				} else if (postType.equals(POST_TYPE_RINX_FEED)) {
					return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RINX_FEED_ID, RESULT_BLANK);
				} else if (postType.equals(POST_TYPE_TAG) || postType.equals(POST_TYPE_COMMENT)) {
					return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
				}
			}

			if (postType.equals(POST_TYPE_PRESS_RELEASE) || postType.equals(POST_TYPE_RINX_FEED)
					|| postType.equals(POST_TYPE_COMMENT)) {
				//プレスリリースまたはRINXフィードまたはコメントの場合
				postInfoDao.updatePostInfoBody(companyCdInt, postIdInt, updValue, userId);
			} else if (postType.equals(POST_TYPE_TAG)) {
				//タグの場合
				postInfoDao.updatePostInfoTag(companyCdInt, postIdInt, updValue, userId);
			} else if (postType.equals(POST_TYPE_STAMP)) {
				//スタンプの場合、更新はないのでパラメーターエラーとする
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
			}
		} else if (updType.equals(UPD_TYPE_DELETE)) {
			//削除時

			//該当IDの有無のチェック
			int cnt = postInfoDao.selectCntByid(companyCdInt, postIdInt);
			if (cnt == 0) {
				if (postType.equals(POST_TYPE_PRESS_RELEASE)) {
					return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_PRESS_RELEASE_ID, RESULT_BLANK);
				} else if (postType.equals(POST_TYPE_RINX_FEED)) {
					return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RINX_FEED_ID, RESULT_BLANK);
				} else if (postType.equals(POST_TYPE_TAG) || postType.equals(POST_TYPE_COMMENT)
						|| postType.equals(POST_TYPE_STAMP)) {
					return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
				}
			}

			if (postType.equals(POST_TYPE_PRESS_RELEASE) || postType.equals(POST_TYPE_RINX_FEED)
					|| postType.equals(POST_TYPE_COMMENT)) {
				//プレスリリースまたはRINXフィードまたはコメントの場合
				postInfoDao.deletePostInfo(companyCdInt, postIdInt);
			} else if (postType.equals(POST_TYPE_TAG)) {
				//タグの場合
				postInfoDao.updatePostInfoTag(companyCdInt, postIdInt, null, userId);
			} else if (postType.equals(POST_TYPE_STAMP)) {
				//スタンプの場合
				//レコードが存在するかチェック
				int stampExistCnt = postStampDao.selectCntByid(companyCdInt, postIdInt, updValue, userId);
				if (stampExistCnt != 0) {
					postStampDao.deletePostStamp(companyCdInt, postIdInt, updValue, userId);
				}
			}
		}
		//正常終了レスポンスを返す
		if (insertId != null) {
			return createResponse(RESULT_CODE_OK, MESSAGE_OK, String.valueOf(insertId));
		} else {
			return createResponse(RESULT_CODE_OK, MESSAGE_OK, RESULT_BLANK);
		}
	}

}
