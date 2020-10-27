package jp.co.groony.hm.web.hmms.hmms084;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Locale;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.plugins.jpeg.JPEGImageWriteParam;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.fileupload.FileItem;
import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AlbumInfoDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.PostFilesDao;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PostFilesDto;
import jp.co.groony.util.GrDate;

/**
 * ファイルアップロードロジッククラス
 * @author k.nishikawa
 *
 */
public class FileUploadLogic extends ResponseCreatorLogic {

	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(FileUploadLogic.class);
	/**
	 * 更新項目：プロフィール画像
	 */
	private static final String UPDATE_ITEM_PROFIEL = "1";
	/**
	 * 更新項目：プレスリリース
	 */
	private static final String UPDATE_ITEM_PRESS_RELEASE = "2";
	/**
	 * 更新項目：RINXフィード
	 */
	private static final String UPDATE_ITEM_RINX_FEED = "3";
	/**
	 * 更新項目：メモリーズ
	 */
	private static final String UPDATE_ITEM_MEMORIES = "4";
	/**
	 * 更新項目：ショップファイル
	 */
	private static final String UPDATE_ITEM_SHOP_FILE = "5";
	/**
	 * 更新項目：パーソナルファイル
	 */
	private static final String UPDATE_ITEM_PERSONAL_FILE = "6";
	/**
	 * 更新項目：夢リスト
	 */
	private static final String UPDATE_ITEM_DREAM_LIST = "7";
	/**
	 * 更新項目：幹部一覧
	 */
	private static final String UPDATE_ITEM_KANBU_LIST = "8";
	/**
	 * 更新項目：メモリーズ背景
	 */
	private static final String UPDATE_ITEM_MEMORIES_COVER = "9";

	/**
	 * ファイルアップロードレスポンス作成
	 * @param request
	 * @return　JSON方式に変換したレスポンス
	 * @throws Exception
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
//		Appender appender = new ConsoleAppender();
//		Layout layout = new PatternLayout(PatternLayout.DEFAULT_CONVERSION_PATTERN);
//		appender.setLayout(layout);
//		logger.addAppender(appender);

		logger.info(String.format("■□■ ファイルアップロード 【START】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));

		// リクエストパラメータ取得
		RequestParameter reqParams = getAttribute(request);

		// リクエストパラメータチェック
		String checkeResult = checkRequestParameter(reqParams);
		if (null != checkeResult) {
			return checkeResult;
		}

		//トークンからデバイス情報を取得
		DeviceInfoDto deviceInfoDto = this.deviceInfoDao.selectByCompanyCdToken(reqParams.getCompnayCdInt(), reqParams.token);
		if (deviceInfoDto == null) {
			//デバイス情報を取得できなかった場合result_cd=2、message="該当するメンバーがいません" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER, RESULT_BLANK);
		}

		// ユーザーID取得
		reqParams.userId = deviceInfoDto.getIdString();

		// レスポンスデータ作成
		FileUploadResult result = doUpdate(reqParams);

		logger.info(String.format("■□■ ファイルアップロード 【END】 [CLASS:%S METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		//正常終了レスポンスを返す
		return createResponse(result.resultCode, result.resultMessage, result.result);

	}

	@Override
	protected RequestParameter getAttribute(HttpServletRequest request) {
		RequestParameter reqParams = super.getAttribute(request);
		// 更新タイプ
		reqParams.updateTypes = (String[]) getAttributes(request, PARAM_ITEM_P);
		// 投稿ID
		reqParams.postIds = (String[]) getAttributes(request, PARAM_ITEM_E);
		// ファイルID
		reqParams.fileIds = (String[]) getAttributes(request, PARAM_ITEM_I);
		// 更新項目
		reqParams.updateItems = (String[]) getAttributes(request, PARAM_ITEM_C);
		// ファイルタイプ
		reqParams.fileTypes = (String[]) getAttributes(request, PARAM_ITEM_K);
		// 更新値
		reqParams.fileItems = (FileItem[]) getAttributes(request, PARAM_ITEM_FILE);
		return reqParams;
	}

	/**
	 * 主処理
	 * @param companyCdInt
	 * @param tenpoCdInt
	 * @param limitInt
	 * @param offsetInt
	 * @return
	 * @throws Exception
	 * @throws IOException
	 */
	private FileUploadResult doUpdate(RequestParameter reqParams) throws Exception, IOException {
		FileUploadResult ret = new FileUploadResult();

		logger.info(String.format("■□■ 主処理ループ 【START】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));

		for (int i = 0; i < reqParams.updateItems.length; i++) {
			// 主処理実行結果生成
			ret = new FileUploadResult();

			// 現在の処理データ設定
			setCurrentProcData(reqParams, i);

			FileUploadMainLogic logic = null;
			if (UPDATE_ITEM_PROFIEL.equals(reqParams.updateItem)) {
				// プロフィール画像
				logic = new ProfileLogic(hansokuUserDao);
			} else if (UPDATE_ITEM_PRESS_RELEASE.equals(reqParams.updateItem)) {
				// プレスリリース
				logic = new PressReleaseLogic(postFilesDao);
			} else if (UPDATE_ITEM_RINX_FEED.equals(reqParams.updateItem)) {
				// RINXフィード
				logic = new RinxFeedLogic(postFilesDao);
			} else if (UPDATE_ITEM_MEMORIES.equals(reqParams.updateItem)) {
				// メモリーズ
				logic = new MemoriesLogic(postFilesDao);
			} else if(UPDATE_ITEM_SHOP_FILE.equals(reqParams.updateItem)) {
				// ショップファイル
				logic = new ShopFileLogic(postFilesDao);
			} else if(UPDATE_ITEM_PERSONAL_FILE.equals(reqParams.updateItem)) {
				// パーソナルファイル
				logic = new PersonalFileLogic(postFilesDao);
			} else if(UPDATE_ITEM_DREAM_LIST.equals(reqParams.updateItem)) {
				// 夢リスト
				logic = new DreamListLogic(postFilesDao);
			} else if(UPDATE_ITEM_KANBU_LIST.equals(reqParams.updateItem)) {
				// 幹部一覧
				logic = new KanbuListLogic(postFilesDao);
			} else if(UPDATE_ITEM_MEMORIES_COVER.equals(reqParams.updateItem)) {
				// メモリーズ背景
				logic = new MemoriesCoverLogic(postFilesDao, albumInfoDao);
			} else {
				// 何もしない
			}

			// 更新項目が指定されていれば、更新項目に応じた処理を実行する
			if (null != logic) {
				ret = logic.execute(reqParams);
			}

			if (null != ret && ResponseCreatorLogic.RESULT_CODE_OK != Integer.parseInt(String.valueOf(ret.resultCode))) {
				return ret;
			}
		}

		logger.info(String.format("■□■ 主処理ループ 【END】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));

		return ret;
	}

	/**
	 * n件目の処理データ設定
	 * @param reqParams
	 * @param i
	 */
	private void setCurrentProcData(RequestParameter reqParams, int i) {
		logger.info(String.format("●処理データ%1$d件目[CLASS:%2$s METHOD:%3$s LINE:%4$d]", i + 1, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));

		// 更新タイプ
		reqParams.updateType = reqParams.updateTypes.length > i ? reqParams.updateTypes[i] : null;
		// 投稿ID
		reqParams.postId = reqParams.postIds.length > i ?  reqParams.postIds[i] : null;
		// ファイルID
		reqParams.fileId = reqParams.fileIds.length > i ? reqParams.fileIds[i] : null;
		// 更新項目
		reqParams.updateItem = reqParams.updateItems.length > i ? reqParams.updateItems[i] : null;
		// ファイルタイプ
		reqParams.fileType = reqParams.fileTypes.length > i ? reqParams.fileTypes[i] : null;
		// 更新値(ファイル情報)
		if (reqParams.fileItems != null) {
			reqParams.fileItem = reqParams.fileItems.length > i ? reqParams.fileItems[i] : null;
		} else {
			reqParams.fileItem = null;
		}

		logger.info(String.format("●処理データ%1$d件目[更新タイプ]=%2$s [CLASS:%3$s METHOD:%4$s LINE:%5$d]", i + 1, reqParams.updateType, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		logger.info(String.format("●処理データ%1$d件目[投稿ID]=%2$s [CLASS:%3$s METHOD:%4$s LINE:%5$d]", i + 1, reqParams.postId, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		logger.info(String.format("●処理データ%1$d件目[ファイルID]=%2$s [CLASS:%3$s METHOD:%4$s LINE:%5$d]", i + 1, reqParams.fileId, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		logger.info(String.format("●処理データ%1$d件目[更新項目]=%2$s [CLASS:%3$s METHOD:%4$s LINE:%5$d]", i + 1, reqParams.updateItem, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		logger.info(String.format("●処理データ%1$d件目[ファイルタイプ]=%2$s [CLASS:%3$s METHOD:%4$s LINE:%5$d]", i + 1, reqParams.fileType, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		logger.info(String.format("●処理データ%1$d件目[ファイル名]=%2$s [CLASS:%3$s METHOD:%4$s LINE:%5$d]", i + 1, null == reqParams.fileItem ? null : reqParams.fileItem.getName(), getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
	}

	/**
	 * ファイルアップロード主処理クラス
	 * @author k.nishikawa
	 *
	 */
	private abstract class FileUploadMainLogic {
		/**
		 * チェック結果正常
		 */
		protected static final int CHECK_OK = 0;
		/**
		 * チェック結果異常：該当するプレスリリースIDなし
		 */
		protected static final int CHECK_NG_NOT_PRESS_RELEASE_ID = -1;
		/**
		 * チェック結果異常：該当するRINXフィードなし
		 */
		protected static final int CHECK_NG_NOT_RINX_FEED = -2;
		/**
		 * チェック結果異常：該当するメモリーズなし
		 */
		protected static final int CHECK_NG_NOT_MEMORIES = -3;
		/**
		 * チェック結果異常：該当する店舗コードなし
		 */
		protected static final int CHECK_NG_NOT_OFFICE_CD = -4;
		/**
		 * チェック結果異常：該当する夢IDなし
		 */
		protected static final int CHECK_NG_NOT_GOLE_ID = -5;
		/**
		 * チェック結果異常：リクエストパラメーター不正
		 */
		protected static final int CHECK_NG_RIQPARA = -6;
		/**
		 * 販促ユーザーDAO
		 */
		protected HansokuUserDao hansokuUserDao;
		/**
		 * 投稿ファイルDAO
		 */
		protected PostFilesDao postFilesDao;
		/**
		 * アルバム情報DAO
		 */
		protected AlbumInfoDao albumInfoDao;

		/**
		 * 主処理
		 * @param reqParams
		 * @return
		 * @throws Exception
		 */
		private FileUploadResult execute(RequestParameter reqParams) throws Exception {

			FileUploadResult ret = new FileUploadResult();

//			// パラメータの個別チェック
//			int checkResult = check(reqParams);
//
//			// パラメータエラーの場合、エラーメッセージを返却
//			if (checkResult > 0) {
//				ret.resultCode = ResponseCreatorLogic.RESULT_CODE_AUTH_ERR;
//				ret.resultMessage = getMessage(checkResult);
//				return ret;
//			}

			logger.info(String.format("■□■ 更新タイプ別処理 【START】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			int updateResult = 0;
			// 更新タイプによる処理判定
			if (UPD_TYPE_INSERT.equals(reqParams.updateType)) {
				logger.info(String.format("■□■ 追加処理 【START】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
				// 追加処理
				updateResult = insert(reqParams);
				logger.info(String.format("■□■ 追加処理 【END】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			} else if (UPD_TYPE_UPDATE.equals(reqParams.updateType)) {
				logger.info(String.format("■□■ 更新処理 【START】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
				// 更新処理
				updateResult = update(reqParams);
				logger.info(String.format("■□■ 更新処理 【END】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			} else if (UPD_TYPE_DELETE.equals(reqParams.updateType)) {
				logger.info(String.format("■□■ 削除処理 【START】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
				// 削除処理
				updateResult = delete(reqParams);
				logger.info(String.format("■□■ 削除処理 【END】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			} else {
				// 何もしない
			}
			logger.info(String.format("■□■ 更新タイプ別 【END】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));

			if (0 > updateResult) {
				ret.resultCode = ResponseCreatorLogic.RESULT_CODE_AUTH_ERR;
				ret.resultMessage = getMessage(updateResult);
				ret.result = RESULT_BLANK;
				return ret;
			}

			if (UPD_TYPE_DELETE.equals(reqParams.updateType)) {
				// ファイル削除処理
				logger.info(String.format("■□■ ファイル削除処理 【START】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
				deleteFile(reqParams);
				logger.info(String.format("■□■ ファイル削除処理 【END】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			} else {
				// ファイル保存処理
				logger.info(String.format("■□■ ファイル保存処理 【START】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
				deleteFile(reqParams);
				saveFile(reqParams);
				logger.info(String.format("■□■ ファイル保存処理 【END】 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			}

			// 正常
			ret.resultCode = ResponseCreatorLogic.RESULT_CODE_OK;
			ret.resultMessage = ResponseCreatorLogic.MESSAGE_OK;
			ret.result = ResponseCreatorLogic.RESULT_BLANK;

			return ret;
		}

		/**
		 * エラーメッセージ取得処理
		 * @param checkResult
		 * @return
		 */
		private String getMessage(int checkResult) {

			String message = "";

			switch (checkResult) {
			case CHECK_NG_NOT_PRESS_RELEASE_ID:
				// 該当するプレスリリースIDがありません。
				message = ResponseCreatorLogic.MESSAGE_NG_NOT_PRESS_RELEASE_ID;
				break;
			case CHECK_NG_NOT_RINX_FEED:
				// 該当するRINXフィードがありません。
				message = ResponseCreatorLogic.MESSAGE_NG_NOT_RINX_FEED;
				break;
			case CHECK_NG_NOT_MEMORIES:
				// 該当するメモリーズがありません。
				message = ResponseCreatorLogic.MESSAGE_NG_NOT_MEMORIES;
				break;
			case CHECK_NG_NOT_OFFICE_CD:
				//該当する店舗コードがありません。
				message = ResponseCreatorLogic.MESSAGE_NG_NOT_OFFICE_CD;
				break;
			case CHECK_NG_NOT_GOLE_ID:
				//該当する夢IDがありません。
				message = ResponseCreatorLogic.MESSAGE_NG_NOT_GOLE_ID;
				break;
			case CHECK_NG_RIQPARA:
				//リクエストパラメーターが不正です。
				message = ResponseCreatorLogic.MESSAGE_NG_RIQPARA;
				break;
			default:
				message = ResponseCreatorLogic.MESSAGE_OK;
				break;
			}

			return message;
		}

		/**
		 * 更新項目別チェック処理
		 * @param reqParams
		 * @return
		 */
		protected abstract int check(RequestParameter reqParams);
		/**
		 * 追加処理
		 * @param reqParams
		 * @param data
		 * @return
		 */
		protected abstract int insert(RequestParameter reqParams);
		/**
		 * 更新処理
		 * @param reqParams
		 * @param data
		 * @return
		 */
		protected abstract int update(RequestParameter reqParams);
		/**
		 * 削除処理
		 * @param reqParams
		 * @param data
		 * @return
		 * @throws IOException
		 */
		protected abstract int delete(RequestParameter reqParams) throws IOException;
		/**
		 * ファイル保存ディレクトリ取得
		 * @param reqParams
		 * @param data
		 * @return
		 * @throws IOException
		 */
		protected abstract File getDirectory(RequestParameter reqParams) throws IOException;
		/**
		 * 存在チェックエラーコード返却
		 * @return
		 */
		protected abstract int getNotExistsErrorCode();

		/**
		 * 投稿ファイル登録処理
		 * @param reqParams
		 * @param postFilesDao
		 * @return
		 */
		protected int insertPostFile(RequestParameter reqParams, String postType) {
			PostFilesDto postFilesDto = createPostFiles(reqParams, postType);
			int ret = postFilesDao.insert(postFilesDto);
			return ret;
		}

		/**
		 * 新規登録用投稿ファイル情報作成
		 * @param reqParams
		 * @param postType
		 * @return
		 */
		private PostFilesDto createPostFiles(RequestParameter reqParams, String postType) {
			PostFilesDto postFilesDto = new PostFilesDto();
			// 会社コード
			postFilesDto.setCompanyCd(reqParams.getCompnayCdInt());
			// 投稿タイプ
			postFilesDto.setPostType(postType);
			// 投稿ID
			if(postType.equals(ResponseCreatorLogic.POST_TYPE_PERSONALFILE) || postType.equals(ResponseCreatorLogic.POST_TYPE_KANBU_LIST)){
				postFilesDto.setPostId(0);
			} else {
				postFilesDto.setPostId(reqParams.getPostIdInt());
			}
			// ファイルID
			if (null == reqParams.getFileIdInt()) {
				// ファイルIDシーケンス新規設定
				postFilesDto.setFileId(postFilesDao.getNextvalFileIdSeq());
				// ファイルIDを採番したものに設定しなおす
				reqParams.fileId = String.valueOf(postFilesDto.getFileId());
			} else {
				// リクエストのファイルID
				postFilesDto.setFileId(reqParams.getFileIdInt());
			}

			// 表示順
			if(postType.equals(ResponseCreatorLogic.POST_TYPE_PERSONALFILE)){
				postFilesDto.setDispOrder(postFilesDao.selectMaxDispOrder2(postFilesDto.getCompanyCd(), postType, reqParams.userId)+1);
			} else {
				postFilesDto.setDispOrder(postFilesDao.selectMaxDispOrder(postFilesDto.getCompanyCd(), postFilesDto.getPostType(), postFilesDto.getPostId()) + 1);
			}

			// ファイルタイプ
			postFilesDto.setFileType(reqParams.fileType);
			// リクエストファイル名をファイルID名に置き換え
			String fileIdName = getSaveFileName(reqParams);
			// ファイル名
			postFilesDto.setFileName(fileIdName);
			// 登録ユーザ
			postFilesDto.setRegUser(reqParams.userId);
			// 登録日時
			postFilesDto.setRegDate(GrDate.getSysTimestamp());
			// 更新ユーザ
			postFilesDto.setUpdUser(reqParams.userId);
			// 登録日時
			postFilesDto.setTimestamp(GrDate.getSysTimestamp());

			return postFilesDto;
		}

		/**
		 * 投稿ファイル更新処理
		 * @param reqParams
		 * @param postFilesDao
		 * @return
		 */
		protected int updatePostFile(RequestParameter reqParams, String postType) {

			PostFilesDto postFilesDto =null;

			if(postType.equals(ResponseCreatorLogic.POST_TYPE_PERSONALFILE) || postType.equals(ResponseCreatorLogic.POST_TYPE_KANBU_LIST)){
				//パーソナルファイル情報の取得
				postFilesDto = postFilesDao.selectByFileIdDate(reqParams.getCompnayCdInt(), postType ,reqParams.getFileIdInt());
			} else {
				// 投稿順が最新のデータを取得する
				postFilesDto = postFilesDao.selectByLatestData(reqParams.getCompnayCdInt(), postType, reqParams.getPostIdInt(), reqParams.getFileIdInt());
			}

			int ret = 0;
			if (null != postFilesDto) {
				// 削除対象ファイル名退避
				reqParams.deleteFileName = postFilesDto.getFileName();
				postFilesDto.setFileType(reqParams.fileType);
				// リクエストファイル名をファイルID名に置き換え
				String fileIdName = getSaveFileName(reqParams);
				postFilesDto.setFileName(fileIdName);
				postFilesDto.setUpdUser(reqParams.userId);
				ret = postFilesDao.update(postFilesDto);
			} else {
				ret = getNotExistsErrorCode();
			}
			return ret;

		}

		/**
		 * 実ファイル名をファイルIDでリネーム
		 * @param orgFileName
		 * @param fileId
		 * @return
		 */
		private String getFileIdName(String orgFileName, String fileId) {
			logger.info(String.format("●[ファイルID]=%1$s [CLASS:%2$s METHOD:%3$s LINE:%4$d]", fileId, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			logger.info(String.format("●[変換前ファイル名]=%1$s [CLASS:%2$s METHOD:%3$s LINE:%4$d]", orgFileName, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			String retStr = "";
			if (null == orgFileName) {
				return retStr;
			}
			// 拡張子取得
			int point = orgFileName.lastIndexOf(".");
		    if (point != -1) {
		    	retStr = orgFileName.substring(point);
		    }

//			retStr = orgFileName.replaceFirst(orgFileName.split("\\.")[0], fileId);
			retStr = fileId + retStr;
			logger.info(String.format("●[変換後ファイル名]=%1$s [CLASS:%2$s METHOD:%3$s LINE:%4$d]", retStr, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			return retStr;
		}

		/**
		 * 投稿ファイル削除処理
		 * @param reqParams
		 * @param postFilesDao
		 * @return
		 */
		protected int deletePostFile(RequestParameter reqParams, String postType) {
			PostFilesDto postFilesDto =null;

			if(postType.equals(ResponseCreatorLogic.POST_TYPE_PERSONALFILE) || postType.equals(ResponseCreatorLogic.POST_TYPE_KANBU_LIST)){
				//パーソナルファイル情報の取得
				postFilesDto = postFilesDao.selectByFileIdDate(reqParams.getCompnayCdInt(), postType ,reqParams.getFileIdInt());
			} else {
				// 投稿順が最新のデータを取得する
				postFilesDto = postFilesDao.selectByLatestData(reqParams.getCompnayCdInt(), postType, reqParams.getPostIdInt(), reqParams.getFileIdInt());
			}
			int ret = 0;
			if (null != postFilesDto) {
				// 削除対象ファイル名退避
				reqParams.deleteFileName = postFilesDto.getFileName();
				ret = postFilesDao.delete(postFilesDto);
			} else {
				ret = getNotExistsErrorCode();
			}
			return ret;
		}

		/**
		 * ファイル削除処理
		 * @param reqParams
		 * @throws IOException
		 */
		private void deleteFile(RequestParameter reqParams) throws IOException {
			if (!isEmpty(reqParams.deleteFileName)) {
				String deleteFilePath = getDirectory(reqParams).getAbsolutePath() + File.separator + reqParams.deleteFileName;
				logger.info(String.format("●[削除ファイル名]=%1$s [CLASS:%2$s METHOD:%3$s LINE:%4$d]", deleteFilePath, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
				File file = new File(deleteFilePath);
				if (file.exists()) {
					file.delete();
				}
			}
		}

		/**
		 * ファイル保存処理
		 * @param reqParams
		 * @throws Exception
		 */
		private void saveFile(RequestParameter reqParams) throws Exception {
			FileItem fileItem = reqParams.fileItem;
			if (!isEmpty(fileItem.getName())) {
				// リクエストファイル名をファイルID名に置き換え
				String fileIdName = getSaveFileName(reqParams);
				logger.info(String.format("●[保存ファイル名]=%1$s [CLASS:%2$s METHOD:%3$s LINE:%4$d]", fileIdName, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
				File file1 = new File(fileIdName);
				// アップロードファイル保存場所取得
				String tempFolder = getDirectory(reqParams).getAbsolutePath();
				logger.info(String.format("●[保存先]=%1$s [CLASS:%2$s METHOD:%3$s LINE:%4$d]", tempFolder, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
				File file = new File(tempFolder + File.separator + file1.getName());
				File parentFile = file.getParentFile();
				if (!parentFile.exists()) {
					parentFile.mkdirs();
				}
				logger.info(String.format("●[保存パス]=%1$s [CLASS:%2$s METHOD:%3$s LINE:%4$d]", file.getAbsolutePath(), getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
				fileItem.write(file);
				resizeImage(file, 1024, 800, 0.7f);
			}
		}

		/**
		 * 更新または保存ファイル名取得
		 * @param reqParams
		 * @return
		 */
		protected abstract String getSaveFileName(RequestParameter reqParams);

		/**
		 * 更新または保存ファイル名取得(プロフィール画像・ショップファイル以外)
		 * @param reqParams
		 * @return
		 */
		protected String getPostFileName(RequestParameter reqParams) {
			return getFileIdName(getFileName(reqParams.fileItem), reqParams.fileId);
		}

		/**
		 * @throws IOException
		 * @inheritDoc
		 */
		protected File getPostFileDirectory(RequestParameter reqParams) throws IOException {
			//アップロードファイルの保存場所を取得する
			 String userImgDir =
					hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
							HmConst.COMPANY_FOLDER_NAME + File.separator +
							reqParams.companyCd + File.separator +
							SNS_UP_FOLDER_NAME + File.separator;
//							reqParams.fileId + File.separator;
			return new File(userImgDir);
		}

		/**
		 * 画像のリサイズ
		 *  maxWidth、maxHeightにおさまるように比率を維持して縮小する。
		 * @param imageFile
		 * @param maxWidth
		 * @param maxHeight
		 */
		private void resizeImage(File imageFile, int maxWidth, int maxHeight, float quality){
			try{
				//元画像
				BufferedImage orgImage = ImageIO.read(imageFile);
				int orgWidth = orgImage.getWidth();
				int orgHeight = orgImage.getHeight();
				int imgWidth;
				int imgHeight;
				if(orgWidth <= maxWidth && orgHeight <= maxHeight) {
					//指定サイズより小さい場合は何もしない
					return;
				}
				//横幅と縦幅で拡縮率が小さい方に合わせ、結果のサイズを求める
				if(Integer.valueOf(maxWidth).doubleValue() / orgWidth < Integer.valueOf(maxHeight).doubleValue() / orgHeight){
					//横幅に合わせる
					imgWidth = maxWidth;
					imgHeight = orgHeight * maxWidth / orgWidth;
				}else{
					//縦幅に合わせる
					imgWidth = orgWidth * maxHeight / orgHeight;
					imgHeight = maxHeight;
				}

				//画像を作成する
				BufferedImage image = new BufferedImage(imgWidth, imgHeight, BufferedImage.TYPE_INT_RGB);
				Graphics g = image.getGraphics();
				//元画像を描画する
				g.drawImage(orgImage.getScaledInstance(imgWidth, imgHeight, Image.SCALE_AREA_AVERAGING), 0, 0, imgWidth, imgHeight, null);
				g.dispose();
				//jpegで出力する
				JPEGImageWriteParam param = new JPEGImageWriteParam(Locale.getDefault());
				param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
				if(quality > 1)quality = 1;
				param.setCompressionQuality(quality);
				ImageWriter writer = ImageIO.getImageWritersByFormatName("jpeg").next();
				writer.setOutput(ImageIO.createImageOutputStream(imageFile));
				writer.write(null, new IIOImage(image, null, null), param);
				writer.dispose();
			}catch(Exception e){
				e.printStackTrace();
			}
		}

	}

	/**
	 * 返却値クラス
	 * @author k.nishikawa
	 *
	 */
	private class FileUploadResult {
		private Object resultCode = "";
		private Object resultMessage = "";
		private Object result = "";
	}

	/**
	 * プロフィール画像処理クラス
	 * @author k.nishikawa
	 *
	 */
	private class ProfileLogic extends FileUploadMainLogic {

		/**
		 * コンストラクタ
		 * @param HansokuUserDao
		 */
		public ProfileLogic(HansokuUserDao dao) {
			logger.info(String.format("■□■ プロフィール画像処理 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			this.hansokuUserDao = dao;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// チェックなし(固定で0返却)
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int insert(RequestParameter reqParams) {
			// TODO:何もしない？更新と同じ？
			return update(reqParams);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams) {
			HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(reqParams.getCompnayCdInt(), reqParams.userId);
			int ret = 0;
			if (null != hansokuUserDto) {
				// 削除対象ファイル名退避
				reqParams.deleteFileName = hansokuUserDto.getHaUserImage();
				// プロフィール画像名称
				hansokuUserDto.setHaUserImage(getSaveFileName(reqParams));
				// 更新ユーザ
				hansokuUserDto.setUpdUser(reqParams.userId);
				// 更新処理
				ret = hansokuUserDao.update(hansokuUserDto);
			}

			return ret;
		}

		/**
		 * @throws IOException
		 * @inheritDoc
		 */
		@Override
		protected int delete(RequestParameter reqParams) throws IOException {
			HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(reqParams.getCompnayCdInt(), reqParams.userId);
			int ret = 0;
			if (null != hansokuUserDto) {
				// 削除対象ファイル名退避
				reqParams.deleteFileName = hansokuUserDto.getHaUserImage();
				// プロフィール画像名称
				hansokuUserDto.setHaUserImage(null);
				// 更新ユーザ
				hansokuUserDto.setUpdUser(reqParams.userId);
				// 更新処理
				ret = hansokuUserDao.update(hansokuUserDto);
			}
			return ret;
		}

		/**
		 * @throws IOException
		 * @inheritDoc
		 */
		@Override
		protected File getDirectory(RequestParameter reqParams) throws IOException {
			HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(reqParams.getCompnayCdInt(), reqParams.userId);
			return getDirectory(hansokuUserDto);
		}

		/**
		 * プロフィール画像保存場所取得
		 * @param hansokuUserDto
		 * @return
		 * @throws IOException
		 */
		protected File getDirectory(HansokuUserDto hansokuUserDto) throws IOException {
			String userImgDir = "";
			//画像ファイル
			if (null != hansokuUserDto) {
				//画像ファイルの保存ディレクトリを取得する
				userImgDir =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
								HmConst.COMPANY_FOLDER_NAME + File.separator +
								hansokuUserDto.getCompanyCd() + File.separator +
								HmConst.USER_FOLDER_NAME + File.separator +
								hansokuUserDto.getHaUserDataDir() + File.separator +
								HmConst.USER_IMG_FOLDER_NAME + File.separator;
			}
			return new File(userImgDir);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int getNotExistsErrorCode() {
			// 存在チェックなし
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected String getSaveFileName(RequestParameter reqParams) {
			return getFileName(reqParams.fileItem);
		}

	}

	/**
	 * プレスリリース処理クラス
	 * @author k.nishikawa
	 *
	 */
	private class PressReleaseLogic extends FileUploadMainLogic {

		/**
		 * コンストラクタ
		 * @param PostFilesDao
		 */
		public PressReleaseLogic(PostFilesDao dao) {
			logger.info(String.format("■□■ プレスリリース処理 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			this.postFilesDao = dao;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// チェックなし(固定で0返却)
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int insert(RequestParameter reqParams) {
			return insertPostFile(reqParams, ResponseCreatorLogic.POST_TYPE_POST);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams) {
			return updatePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_POST);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int delete(RequestParameter reqParams) {
			return deletePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_POST);
		}

		/**
		 * @throws IOException
		 * @inheritDoc
		 */
		@Override
		protected File getDirectory(RequestParameter reqParams) throws IOException {
			return getPostFileDirectory(reqParams);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int getNotExistsErrorCode() {
			return CHECK_NG_NOT_PRESS_RELEASE_ID;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected String getSaveFileName(RequestParameter reqParams) {
			return getPostFileName(reqParams);
		}

	}

	/**
	 * RINXフィード処理クラス
	 * @author k.nishikawa
	 *
	 */
	private class RinxFeedLogic extends FileUploadMainLogic {

		/**
		 * コンストラクタ
		 * @param PostFilesDao
		 */
		public RinxFeedLogic(PostFilesDao dao) {
			logger.info(String.format("■□■ RINXフィード処理 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			this.postFilesDao = dao;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// チェックなし(固定で0返却)
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int insert(RequestParameter reqParams) {
			return insertPostFile(reqParams, ResponseCreatorLogic.POST_TYPE_POST);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams) {
			return updatePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_POST);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int delete(RequestParameter reqParams) {
			return deletePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_POST);
		}

		/**
		 * @throws IOException
		 * @inheritDoc
		 */
		@Override
		protected File getDirectory(RequestParameter reqParams) throws IOException {
			return getPostFileDirectory(reqParams);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int getNotExistsErrorCode() {
			return CHECK_NG_NOT_RINX_FEED;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected String getSaveFileName(RequestParameter reqParams) {
			return getPostFileName(reqParams);
		}

	}

	/**
	 * メモリーズ処理クラス
	 * @author k.nishikawa
	 *
	 */
	private class MemoriesLogic extends FileUploadMainLogic {

		/**
		 * コンストラクタ
		 * @param PostFilesDao
		 */
		public MemoriesLogic(PostFilesDao dao) {
			logger.info(String.format("■□■ メモリーズ処理 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			this.postFilesDao = dao;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// チェックなし(固定で0返却)
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int insert(RequestParameter reqParams) {
			return insertPostFile(reqParams, ResponseCreatorLogic.POST_TYPE_ALBUM);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams) {
			return updatePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_ALBUM);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int delete(RequestParameter reqParams) {
			return deletePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_ALBUM);
		}

		/**
		 * @throws IOException
		 * @inheritDoc
		 */
		@Override
		protected File getDirectory(RequestParameter reqParams) throws IOException {
			return getPostFileDirectory(reqParams);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int getNotExistsErrorCode() {
			return CHECK_NG_NOT_MEMORIES;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected String getSaveFileName(RequestParameter reqParams) {
			return getPostFileName(reqParams);
		}

	}

	/**
	 * ショップファイル処理クラス
	 * @author k.sekihara
	 *
	 */
	private class ShopFileLogic extends FileUploadMainLogic {

		/**
		 * コンストラクタ
		 * @param PostFilesDao
		 */
		public ShopFileLogic(PostFilesDao dao) {
			logger.info(String.format("■□■ ショップファイル処理 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			this.postFilesDao = dao;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// チェックなし(固定で0返却)
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int insert(RequestParameter reqParams) {
			// TODO:何もしない？更新と同じ？
			return update(reqParams);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams) {
			OfficeDto officeDto = officeDao.selectByCompanyCdOfficeCd(reqParams.getCompnayCdInt(), reqParams.getPostIdInt());
			int ret = 0;
			if (null != officeDto) {
				// 削除対象ファイル名退避
				reqParams.deleteFileName = officeDto.getOfficeBanner();
				// 店舗バナー名称
				officeDto.setOfficeBanner(getSaveFileName(reqParams));
				// 更新ユーザ
				officeDto.setUpdUser(reqParams.userId);
				// 更新処理
				ret = officeDao.update(officeDto);
			}

			return ret;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int delete(RequestParameter reqParams) {
			OfficeDto officeDto = officeDao.selectByCompanyCdOfficeCd(reqParams.getCompnayCdInt(), reqParams.getPostIdInt());
			int ret = 0;
			if (null != officeDto) {
				// 削除対象ファイル名退避
				reqParams.deleteFileName = officeDto.getOfficeBanner();
				// 店舗バナー名称
				officeDto.setOfficeBanner(null);
				// 更新ユーザ
				officeDto.setUpdUser(reqParams.userId);
				// 更新処理
				ret = officeDao.update(officeDto);
			}
			return ret;
		}

		/**
		 * @throws IOException
		 * @inheritDoc
		 */
		@Override
		protected File getDirectory(RequestParameter reqParams) throws IOException {
			OfficeDto officeDto = officeDao.selectByCompanyCdOfficeCd(reqParams.getCompnayCdInt(), reqParams.getPostIdInt());
			return getDirectory(officeDto);
		}

		/**
		 * 店舗バナー画像保存場所取得
		 * @param hansokuUserDto
		 * @return
		 * @throws IOException
		 */
		protected File getDirectory(OfficeDto officeDto) throws IOException {
			String officeBannerDir = "";
			//画像ファイル
			if (null != officeDto) {
				//画像ファイルの保存ディレクトリを取得する
				officeBannerDir =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
								HmConst.COMPANY_FOLDER_NAME + File.separator +
								officeDto.getCompanyCd() + File.separator +
								HmConst.OFFICE_FOLDER_NAME + File.separator +
								officeDto.getOfficeCd() + File.separator +
								HmConst.OFFICE_BANNER_FOLDER_NAME + File.separator;
			}
			return new File(officeBannerDir);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int getNotExistsErrorCode() {
			return CHECK_NG_NOT_OFFICE_CD;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected String getSaveFileName(RequestParameter reqParams) {
			return getFileName(reqParams.fileItem);
		}
	}

	/**
	 * パーソナルファイル処理クラス
	 * @author k.sekihara
	 *
	 */
	private class PersonalFileLogic extends FileUploadMainLogic {

		/**
		 * コンストラクタ
		 * @param PostFilesDao
		 */
		public PersonalFileLogic(PostFilesDao dao) {
			logger.info(String.format("■□■ パーソナルファイル処理 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			this.postFilesDao = dao;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// チェックなし(固定で0返却)
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int insert(RequestParameter reqParams) {
			return insertPostFile(reqParams, ResponseCreatorLogic.POST_TYPE_PERSONALFILE);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams) {
			return updatePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_PERSONALFILE);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int delete(RequestParameter reqParams) {
			return deletePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_PERSONALFILE);
		}

		/**
		 * @throws IOException
		 * @inheritDoc
		 */
		@Override
		protected File getDirectory(RequestParameter reqParams) throws IOException {
			return getPostFileDirectory(reqParams);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int getNotExistsErrorCode() {
			return CHECK_NG_RIQPARA;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected String getSaveFileName(RequestParameter reqParams) {
			return getPostFileName(reqParams);
		}

	}

	/**
	 * 夢リスト処理クラス
	 * @author k.sekihara
	 *
	 */
	private class DreamListLogic extends FileUploadMainLogic {

		/**
		 * コンストラクタ
		 * @param PostFilesDao
		 */
		public DreamListLogic(PostFilesDao dao) {
			logger.info(String.format("■□■ 夢リスト処理 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			this.postFilesDao = dao;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// チェックなし(固定で0返却)
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int insert(RequestParameter reqParams) {
			return insertPostFile(reqParams, ResponseCreatorLogic.POST_TYPE_DREAM_LIST);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams) {
			return updatePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_DREAM_LIST);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int delete(RequestParameter reqParams) {
			return deletePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_DREAM_LIST);
		}

		/**
		 * @throws IOException
		 * @inheritDoc
		 */
		@Override
		protected File getDirectory(RequestParameter reqParams) throws IOException {
			return getPostFileDirectory(reqParams);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int getNotExistsErrorCode() {
			return CHECK_NG_NOT_GOLE_ID;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected String getSaveFileName(RequestParameter reqParams) {
			return getPostFileName(reqParams);
		}

	}
	
	/**
	 * 幹部一覧処理クラス
	 * @author k.sekihara
	 *
	 */
	private class KanbuListLogic extends FileUploadMainLogic {

		/**
		 * コンストラクタ
		 * @param PostFilesDao
		 */
		public KanbuListLogic(PostFilesDao dao) {
			logger.info(String.format("■□■ 幹部一覧処理 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			this.postFilesDao = dao;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// チェックなし(固定で0返却)
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int insert(RequestParameter reqParams) {
			return insertPostFile(reqParams, ResponseCreatorLogic.POST_TYPE_KANBU_LIST);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams) {
			return updatePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_KANBU_LIST);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int delete(RequestParameter reqParams) {
			return deletePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_KANBU_LIST);
		}

		/**
		 * @throws IOException
		 * @inheritDoc
		 */
		@Override
		protected File getDirectory(RequestParameter reqParams) throws IOException {
			return getPostFileDirectory(reqParams);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int getNotExistsErrorCode() {
			return CHECK_NG_RIQPARA;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected String getSaveFileName(RequestParameter reqParams) {
			return getPostFileName(reqParams);
		}

	}

	/**
	 * メモリーズ背景処理クラス
	 *
	 */
	private class MemoriesCoverLogic extends FileUploadMainLogic {

		/**
		 * コンストラクタ
		 * @param PostFilesDao
		 */
		public MemoriesCoverLogic(PostFilesDao dao, AlbumInfoDao dao2) {
			logger.info(String.format("■□■ メモリーズ背景処理 [CLASS:%s METHOD:%s LINE:%d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			this.postFilesDao = dao;
			this.albumInfoDao = dao2;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int check(RequestParameter reqParams) {
			// チェックなし(固定で0返却)
			return CHECK_OK;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int insert(RequestParameter reqParams) {
			int cnt = insertPostFile(reqParams, ResponseCreatorLogic.POST_TYPE_MEMORIES_COVER);
			Integer fileId = this.postFilesDao.getCurrvalFileIdSeq();
			this.albumInfoDao.updateCoverId(reqParams.getCompnayCdInt(), fileId, reqParams.userId, reqParams.getPostIdInt());
			return cnt;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int update(RequestParameter reqParams) {
			int cnt = updatePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_MEMORIES_COVER);
			this.albumInfoDao.updateCoverId(reqParams.getCompnayCdInt(), reqParams.getFileIdInt(), reqParams.userId, reqParams.getPostIdInt());
			return cnt;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int delete(RequestParameter reqParams) {
			int cnt = deletePostFile(reqParams, ResponseCreatorLogic.POST_TYPE_MEMORIES_COVER);
			this.albumInfoDao.updateCoverId(reqParams.getCompnayCdInt(), null, reqParams.userId, reqParams.getPostIdInt());
			return cnt;
		}

		/**
		 * @throws IOException
		 * @inheritDoc
		 */
		@Override
		protected File getDirectory(RequestParameter reqParams) throws IOException {
			return getPostFileDirectory(reqParams);
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected int getNotExistsErrorCode() {
			return CHECK_NG_RIQPARA;
		}

		/**
		 * @inheritDoc
		 */
		@Override
		protected String getSaveFileName(RequestParameter reqParams) {
			return getPostFileName(reqParams);
		}

	}

	/**
	 * スタックトレースの情報を取得
	 * @return
	 */
	protected static StackTraceElement getStackTraceElement() {
        return Thread.currentThread().getStackTrace()[2];
	}

	/**
	 * FileItemオブジェクトからファイル名を取得
	 * @param fileItem
	 * @return
	 */
	private String getFileName(FileItem fileItem) {
		File file = null;
		if (null != fileItem) {
			file = new File(fileItem.getName());
		} else {
			return null;
		}
		return file.getName();
	}

}
