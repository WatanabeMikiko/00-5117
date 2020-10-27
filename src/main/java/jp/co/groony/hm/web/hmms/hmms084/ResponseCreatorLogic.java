package jp.co.groony.hm.web.hmms.hmms084;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.fileupload.FileItem;
import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AlbumInfoDao;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.DeviceInfoDao;
import jp.co.groony.hm.dao.ExtendedProfileDao;
import jp.co.groony.hm.dao.FavoriteListDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ParamMastDao;
import jp.co.groony.hm.dao.PersonalGoalsDao;
import jp.co.groony.hm.dao.PostFilesDao;
import jp.co.groony.hm.dao.PostInfoDao;
import jp.co.groony.hm.dao.PostStampDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.RinxEventDao;
import jp.co.groony.hm.dao.RinxEventOfficeGrantedPointDao;
import jp.co.groony.hm.dao.RinxEventPointDao;
import jp.co.groony.hm.dao.RinxEventTeamDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesDailySummaryDao;
import jp.co.groony.hm.dao.SalesRinxOfficeSummaryDao;
import jp.co.groony.hm.dao.SalesRinxStaffSummaryDao;
import jp.co.groony.hm.dao.StreetDao;
import jp.co.groony.hm.dao.StreetGalleryDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.PostFilesDto;
import jp.co.groony.hm.web.hmms.HmmsLogic;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

public abstract class ResponseCreatorLogic extends HmmsLogic{

	//子クラス用のロガー
	private static Logger clog = Logger.getLogger(ShopGettingLogic.class);

	/**
	 * 結果コード 正常
	 */
	protected static final int RESULT_CODE_OK = 0;
	/**
	 * 結果コード　TOKEN不正
	 */
	protected static final int RESULT_CODE_TOKEN_ERR = 1;
	/**
	 * 結果コード　認証エラー
	 */
	protected static final int RESULT_CODE_AUTH_ERR = 2;
	/**
	 * 結果コード　メンテナンス中
	 */
	protected static final int RESULT_CODE_MENTE = 3;
	/**
	 * 結果コード　システムエラー
	 */
	protected static final int RESULT_CODE_SYSTEM_ERR = 4;
	/**
	 * 結果コード　強制アップデート対象
	 */
	protected static final int RESULT_CODE_FORCE_UPD = 5;
	/**
	 * 結果　空欄
	 */
	protected static final String RESULT_BLANK = "";
	/**
	 * メッセージ　システムエラー
	 */
	protected static final String MESSAGE_NG_SYSTEM = "システムエラーです";
	/**
	 * メッセージ　強制アップデート対象
	 */
	protected static final String MESSAGE_NG_FORCE_UPD = "強制アップデート対象です。";
	/**
	 * メッセージ　リクエストパラメーターが不正です。
	 */
	protected static final String MESSAGE_NG_RIQPARA = "リクエストパラメーターが不正です。";	
	/**
	 * メッセージ　正常時
	 */
	protected static final String MESSAGE_OK = "";
	/**
	 * エレメント　結果コード
	 */
	protected static final String ELEMENT_RESULT_CD = "result_cd";
	/**
	 * エレメント　メッセージ
	 */
	protected static final String ELEMENT_MESSAGE = "message";
	/**
	 * エレメント　結果
	 */
	protected static final String ELEMENT_RESULT = "result";
	/**
	 * パラメーター項目　m
	 */
	protected static final String PARAM_ITEM_M = "m";
	/**
	 * パラメーター項目　c
	 */
	protected static final String PARAM_ITEM_C = "c";
	/**
	 * パラメーター項目　i
	 */
	protected static final String PARAM_ITEM_I = "i";
	/**
	 * パラメーター項目　k
	 */
	protected static final String PARAM_ITEM_K = "k";
	/**
	 * パラメーター項目　p
	 */
	protected static final String PARAM_ITEM_P = "p";
	/**
	 * パラメーター項目　u
	 */
	protected static final String PARAM_ITEM_U = "u";
	/**
	 * パラメーター項目　o
	 */
	protected static final String PARAM_ITEM_O = "o";
	/**
	 * パラメーター項目　v
	 */
	protected static final String PARAM_ITEM_V = "v";
	/**
	 * パラメーター項目　file
	 */
	protected static final String PARAM_ITEM_FILE = "file";
	/**
	 * パラメーター項目　d
	 */
	protected static final String PARAM_ITEM_D = "d";
	/**
	 * パラメーター項目　a
	 */
	protected static final String PARAM_ITEM_A = "a";
	/**
	 * パラメーター項目　t
	 */
	protected static final String PARAM_ITEM_T = "t";
	/**
	 * パラメーター項目　g
	 */
	protected static final String PARAM_ITEM_G = "g";
	/**
	 * パラメーター項目　y
	 */
	protected static final String PARAM_ITEM_Y = "y";
	/**
	 * パラメーター項目　l
	 */
	protected static final String PARAM_ITEM_L = "l";
	/**
	 * パラメーター項目　e
	 */
	protected static final String PARAM_ITEM_E = "e";
	/**
	 * パラメーター項目　z
	 */
	protected static final String PARAM_ITEM_Z = "z";
	/**
	 * パラメーター項目　s
	 */
	protected static final String PARAM_ITEM_S = "s";
	/**
	 * パラメーター項目　n
	 */
	protected static final String PARAM_ITEM_N = "n";
	/**
	 * パラメーター項目　h
	 */
	protected static final String PARAM_ITEM_H = "h";
	/**
	 * 生成するトークンの長さ
	 */
	private static int TOKEN_LENGTH = 16;//16*2=32バイト
	/**
	 * パラメーターコード　リンクス向け会社コード
	 */
	protected static final String COMPANY_CODE_RINX = HmConst.COMPANY_CODE_RINX;
	/**
	 * メッセージ　メンバーがいない
	 */
	protected static final String MESSAGE_NG_MEMBER = "該当するメンバーがいません。アプリをアンインストールしてください。";
	/**
	 * メッセージ　メンバーに権限がない
	 */
	protected static final String MESSAGE_NG_MEMBER_AUTHORITY = "該当するメンバーに権限はありません。";
	/**
	 * メッセージ　該当プレスリリースIDがない
	 */
	protected static final String MESSAGE_NG_PRESS_RELEASE_ID = "該当するプレスリリースIDがありません。";
	/**
	 * メッセージ　RINXフィードIDがない
	 */
	protected static final String MESSAGE_NG_RINX_FEED_ID = "該当するRINXフィードIDがありません。";
	/**
	 * メッセージ　メモリーズIDがない
	 */
	protected static final String MESSAGE_NG_MEM_ID = "該当するメモリーズIDがありません。";
	/**
	 * メッセージ　会員がいない
	 */
	protected static final String MESSAGE_NG_MEMBER_RESERVATION = "該当する会員がいません。";
	/**
	 * メッセージ　該当チケットなし
	 */
	protected static final String MESSAGE_NG_TICKTES = "該当するチケットがありません。";
	/**
	 * メッセージ　曜日が数値ではない
	 */
	protected static final String MESSAGE_NG_NOT_NUMERIC = "曜日が数値ではありません。";
	/**
	 * メッセージ　時間帯が数値ではない
	 */
	protected static final String MESSAGE_NG_TIME_ZONE_NOT_NUMERIC = "時間帯が数値ではありません。";
	/**
	 * メッセージ　曜日が範囲外
	 */
	protected static final String MESSAGE_NG_RANGE = "曜日の指定が範囲外です。";
	/**
	 * メッセージ　時間帯が範囲外
	 */
	protected static final String MESSAGE_NG_TIME_ZONE_RANGE = "時間帯の指定が範囲外です。";
	/**
	 * メッセージ　日付のフォーマット不正
	 */
	protected static final String MESSAGE_NG_WRONG_DATE_FORMAT = "日付のフォーマットが不正です。";
	/**
	 * メッセージ　時刻のフォーマット不正
	 */
	protected static final String MESSAGE_NG_WRONG_TIME_FORMAT = "時刻のフォーマットが不正です";
	/**
	 * メッセージ　該当するプレスリリースIDなし
	 */
	protected static final String MESSAGE_NG_NOT_PRESS_RELEASE_ID = "該当するプレスリリースIDがありません。";
	/**
	 * メッセージ　該当するRINXフィードなし
	 */
	protected static final String MESSAGE_NG_NOT_RINX_FEED = "該当するRINXフィードがありません。";
	/**
	 * メッセージ　該当するメモリーズなし
	 */
	protected static final String MESSAGE_NG_NOT_MEMORIES = "該当するメモリーズがありません。";
	/**
	 * メッセージ　該当する店舗コードなし
	 */
	protected static final String MESSAGE_NG_NOT_OFFICE_CD = "該当する店舗コードがありません。";
	/**
	 * メッセージ　該当する夢IDなし
	 */
	protected static final String MESSAGE_NG_NOT_GOLE_ID = "該当する夢IDがありません。";
	/**
	 * 販促ユーザ　ユーザID文字長
	 */
	protected static final int HANSOKU_USERID_LENGTH = 30;
	/**
	 * 販促ユーザ　パスワード文字長
	 */
	protected static final int HANSOKU_PASS_LENGTH = 30;
	/**
	 * 更新タイプ(追加)　
	 */
	protected static final String UPD_TYPE_INSERT = "1";
	/**
	 * 更新タイプ(更新)　
	 */
	protected static final String UPD_TYPE_UPDATE = "2";
	/**
	 * 更新タイプ(削除)　
	 */
	protected static final String UPD_TYPE_DELETE = "3";
	/**
	 * SNSアップロードデータフォルダ名
	 */
	protected static final String SNS_UP_FOLDER_NAME = "sns";
	/**
	 * パラメーター　データ配列
	 */
	protected static final String PARAM_DATA_ARRAY = "data_array";
	/**
	 * パラメーター　空欄
	 */
	protected static final String PARAM_BLANK = "";
	/**
	 * パラメーター　url
	 */
	protected static final String PARAM_URL = "url";
	/**
	 * ファイルID　file_id
	 */
	protected static final String PARAM_FILE_ID = "file_id";
	/**
	 * ファイルID　file_list
	 */
	protected static final String PARAM_FILE_LIST = "file_list";
	
	/**
	 * デバイス情報更新時ユーザー名(device_uuid一致時)
	 */
	protected static final String USER_DEVICE_INFO_UPD = "device_uuid";
	/**
	 * メッセージ　パスワードが一致しない。
	 */
	protected static final String MESSAGE_NG_PASS = "パスワードが一致しません。";
	/**
	 * メッセージ　店舗もしくは生年月日が一致しない。
	 */
	protected static final String MESSAGE_NG_TENPO_BIRTHDAY = "店舗もしくは生年月日が一致しません。";
	/**
	 * デバイス情報　情報タイプ(顧客)
	 */
	protected static final String DEVICE_INFO_INFO_TYPE_KOKYAKU = "2";
	/**
	 * 更新項目(性別)
	 */
	protected static final String UPDATE_ITEM_SEX = "1";
	/**
	 * 更新項目(パーソナルカラー)
	 */
	protected static final String UPDATE_ITEM_PERSONAL_COLOR = "2";
	/**
	 * 拡張プロフィール性別コード(男性)　
	 */
	protected static final String EX_SEX_CODE_MAN = "1";
	/**
	 * 拡張プロフィール性別コード(女性)
	 */
	protected static final String EX_SEX_CODE_WOMAN = "2";
	/**
	 * 結果表示用拡張プロフィール性別(男性)　
	 */
	protected static final String RESULT_EX_SEX_MAN = "男性";
	/**
	 * 結果表示用拡張プロフィール性別(女性)　
	 */
	protected static final String RESULT_EX_SEX_WOMAN = "女性";
	/**
	 * 拡張プロフィール拡張ID(パーソナルカラー用)　
	 */
	protected static final String EX_ID_PARSONAL_COLOR = "0000000000";
	/**
	 * 投稿タイプ　1:記事
	 */
	protected static final String POST_TYPE_POST = "1";
	/**
	 * 投稿タイプ　2:アルバム
	 */
	protected static final String POST_TYPE_ALBUM = "2";
	/**
	 * 投稿タイプ　3:ギャラリー
	 */
	protected static final String POST_TYPE_GALLERY = "3";
	/**
	 * 投稿タイプ　4:ショップファイル
	 */
	protected static final String POST_TYPE_SHOPFILE = "4";
	/**
	 * 投稿タイプ　5:パーソナルファイル
	 */
	protected static final String POST_TYPE_PERSONALFILE = "5";
	/**
	 * 投稿タイプ　6:夢リスト
	 */
	protected static final String POST_TYPE_DREAM_LIST = "6";
	/**
	 * 投稿タイプ　7:幹部一覧
	 */
	protected static final String POST_TYPE_KANBU_LIST = "7";
	/**
	 * 投稿タイプ　8:メモリーズ背景
	 */
	protected static final String POST_TYPE_MEMORIES_COVER = "8";
	/**
	 * デバイス情報 DAO
	 */
	public DeviceInfoDao deviceInfoDao;
	/**
	 * 販促ユーザ DAO
	 */
	public HansokuUserDao hansokuUserDao;
	/**
	 * 個人目標DAO
	 */
	public PersonalGoalsDao personalGoalsDao;
	/**
	 * パラメータマスタDAO
	 */
	public ParamMastDao paramMastDao;
	/**
	 * 汎用マスタ(会社)DAO
	 */
	public CHanyouMastDao cHanyouMastDao;
	/**
	 * 投稿情報DAO
	 */
	public PostInfoDao postInfoDao;
	/**
	 * 投稿スタンプDAO
	 */
	public PostStampDao postStampDao;
	/**
	 * 投稿ファイルDAO
	 */
	public PostFilesDao postFilesDao;
	/**
	 * 店舗DAO
	 */
	public OfficeDao officeDao;
	/**
	 * 日別売上集計DAO
	 */
	public SalesDailySummaryDao salesDailySummaryDao;
	/**
	 * 汎用マスタDAO
	 */
	public HanyouMastDao hanyouMastDao;
	/**
	 * アルバム情報DAO
	 */
	public AlbumInfoDao albumInfoDao;
	/**
	 * 顧客DAO
	 */
	public KokyakuDao kokyakuDao;
	/**
	 * 予約DAO
	 */
	public ReservationDao reservationDao;
	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;
	/**
	 * 販売済みコースチケット明細DAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;
	/**
	 * 休業日DAO
	 */
	public HolidayDao holidayDao;
	/**
	 * お気に入り一覧DAO
	 */
	public FavoriteListDao favoriteListDao;
	/**
	 * 拡張プロフィールDAO
	 */
	public ExtendedProfileDao extendedProfileDao;
	/**
	 * リンクスイベントDAO
	 */
	public RinxEventDao rinxEventDao;
	/**
	 * リンクスイベントポイントDAO
	 */
	public RinxEventPointDao rinxEventPointDao;
	/**
	 * 店舗獲得ポイントDAO
	 */
	public RinxEventOfficeGrantedPointDao rinxEventOfficeGrantedPointDao;
	/**
	 * イベントに参加するチームDAO
	 */
	public RinxEventTeamDao rinxEventTeamDao;
	/**
	 * 街角DAO
	 */
	public StreetDao streetDao;
	/**
	 * 街角ギャラリーDAO
	 */
	public StreetGalleryDao streetGalleryDao;
	/**
	 * 店舗グループマッピングDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;
	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;
	/**
	 * 売上集計(店舗／RINX様専用)DAO
	 */
	public SalesRinxOfficeSummaryDao salesRinxOfficeSummaryDao;
	/**
	 * 売上集計(担当者／RINX様専用)DAO
	 */
	public SalesRinxStaffSummaryDao salesRinxStaffSummaryDao;

	/**
	 * レスポンス取得
	 * @param request
	 * @return
	 * @throws Exception
	 */
	protected abstract String getResponse(HttpServletRequest request) throws Exception;

	/**
	 * nullを空文字に変換、nullでない場合は引数をそのまま返す
	 * @param obj
	 * @return　変換後の文字列
	 * @throws Exception
	 */
	protected String covertNullIntoBlank(Object obj) {
		String covertStr = null;
		if (obj == null) {
			covertStr = "";
		} else {
			covertStr = String.valueOf(obj);
		}
		return covertStr;

	}

	/**
	 * 空文字またはNULLの判断。
	 * @param 文字列
	 * @return true:nullもしくは空文字、false：nullもしくは空文字以外
	 */
	protected static boolean isEmpty(String str) {

		if (str == null) {
			return true;
		}

		if (str.length() == 0) {
			return true;
		}
		return false;
	}

	/**
	 * JSON方式レスポンスデータ取得
	 * @param resultCdkey
	 * @param resultCd
	 * @param messagekey
	 * @param message
	 * @param resultkey
	 * @param result
	 * @return　JSON方式に変換したレスポンス
	 * @throws Exception
	 */
	protected String createResponse(Object resultCd, Object message, Object result) throws Exception {
		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put(ELEMENT_RESULT_CD, resultCd);
		map.put(ELEMENT_MESSAGE, message);
		map.put(ELEMENT_RESULT, result);
		return JSON.encode(map);

	}

	/**
	 * デバイストークンの生成
	 * *@return トークン文字列(32桁)
	 */
	protected String getDeviceToken() throws NoSuchAlgorithmException {
		byte token[] = new byte[TOKEN_LENGTH];
		StringBuffer buf = new StringBuffer();
		SecureRandom random = null;

		random = SecureRandom.getInstance("SHA1PRNG");
		random.nextBytes(token);

		for (int i = 0; i < token.length; i++) {
			buf.append(String.format("%02x", token[i]));
		}
		return buf.toString();
	}

	/**
	 * リクエストパラメータ取得
	 * @param request
	 * @return
	 */
	protected RequestParameter getRequestParameter(HttpServletRequest request) {
		RequestParameter reqParams = new RequestParameter();
		// トークン取得
		reqParams.token = request.getParameter(PARAM_ITEM_T);
		// リミット取得
		reqParams.limit = request.getParameter(PARAM_ITEM_L);
		// オフセット取得
		reqParams.offset = request.getParameter(PARAM_ITEM_O);
		//会社コード取得
		reqParams.companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();
		return reqParams;
	}

	/**
	 * リクエストパラメータ取得
	 * @param request
	 * @return
	 */
	protected RequestParameter getAttribute(HttpServletRequest request) {
		RequestParameter reqParams = new RequestParameter();
		// トークン取得
		reqParams.token = (String) request.getAttribute(PARAM_ITEM_T);
		if (reqParams.token == null) reqParams.token = (String) request.getParameter(PARAM_ITEM_T);
		// リミット取得
		reqParams.limit = (String) request.getAttribute(PARAM_ITEM_L);
		if (reqParams.limit == null) reqParams.limit = (String) request.getParameter(PARAM_ITEM_L);
		// オフセット取得
		reqParams.offset = (String) request.getAttribute(PARAM_ITEM_O);
		if (reqParams.offset == null) reqParams.offset = (String) request.getParameter(PARAM_ITEM_O);
		//会社コード取得
		reqParams.companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();
		return reqParams;
	}


	/**
	 * リクエストパラメータチェック
	 * @param reqParams
	 * @return
	 * @throws Exception
	 */
	protected String checkRequestParameter(RequestParameter reqParams) throws Exception {
		//必須パラメーターが設定されていない場合、
		if (isEmpty(reqParams.companyCd) || isEmpty(reqParams.token)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		return null;
	}

	/**
	 * パラメータ未設定をnullで返す
	 * @param obj
	 * @return　変換後の文字列
	 * @throws Exception
	 */
	protected String convertParaInToNull(String str) {
		if (isEmpty(str) || str.equals("0")) {
			return null;
		}
		return str;
	}

	/**
	 * 属性値取得(複数値)
	 * @param request
	 * @param key
	 * @return
	 */
	protected Object[] getAttributes(HttpServletRequest request, String key) {
		// 属性値取得
		Object obj = request.getAttribute(key);
		if (null == obj) obj = request.getParameter(key);
		if (null == obj) {
			return null;
		}

		// 属性値の配列判定
		Object[] attributes = null;
		if (obj.getClass().isArray()) {
			attributes = (Object[]) obj;
		} else {
			// 配列ではない(単一項目)場合はサイズ1の配列に詰めなおす
			Object[] objArray = new Object[1];
			objArray[0] = obj;
			attributes = objArray;
		}

		// 配列要素が存在しない場合nullで返却
		if (attributes.length == 0) {
			return null;
		}

		// 属性値の型判定
		// Stringの場合
		if (attributes[0] instanceof String) {
			String[] strAttributes = new String[attributes.length];
			for (int i = 0; i < attributes.length; i++) {
				Object attribute = attributes[i];
				strAttributes[i] = (String) attribute;
			}
			attributes = strAttributes;
		// FileItem(アップロードファイル)の場合
		} else if (attributes[0] instanceof FileItem) {
			FileItem[] fileItems = new FileItem[attributes.length];
			for (int i = 0; i < attributes.length; i++) {
				Object attribute = attributes[i];
				fileItems[i] = (FileItem) attribute;
			}
			attributes = fileItems;
		}

		return attributes;
	}

	/**
	 * 投稿ファイルURL取得
	 * 
	 * @param 投稿ファイルDTO
	 * @return 投稿ファイルURL
	 */
	protected String getPostFileUrl(PostFilesDto postFilesDto) {
		try {
			if (!GrStr.isBlank(postFilesDto.getFileName())) {
				return hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				postFilesDto.getCompanyCd() + "/" +
				SNS_UP_FOLDER_NAME + "/" +
				postFilesDto.getFileName();
			} else {
				return "";
			}
		} catch (IOException e) {
			clog.error("投稿ファイルURL取得", e);
			throw new SRuntimeException("Eapp0001");
		}
	}
}
