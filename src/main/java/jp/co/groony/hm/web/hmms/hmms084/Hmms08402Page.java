package jp.co.groony.hm.web.hmms.hmms084;

import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * リンクス向けネット予約アプリページ
 * @author sekihara
 */
public class Hmms08402Page extends Hmms084Page {
	/*----------------------------------------------*/
	/* 変数		    								*/
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08402Page.class);
	/**
	 * メソッドID　cif
	 */
	private static final String METHOD_ID_CIF = "cif";
	/**
	 * メソッドID　oli
	 */
	private static final String METHOD_ID_OLI = "oli";
	/**
	 * メソッドID　tli
	 */
	private static final String METHOD_ID_TLI = "tli";
	/**
	 * メソッドID　ren
	 */
	private static final String METHOD_ID_REN = "ren";
	/**
	 * メソッドID　nli
	 */
	private static final String METHOD_ID_NIL = "nli";
	/**
	 * メソッドID　cli
	 */
	private static final String METHOD_ID_CLI = "cli";
	/**
	 * メソッドID　gli
	 */
	private static final String METHOD_ID_GLI = "gli";
	/**
	 * 店舗一覧取得ロジック(ネット予約アプリ用)
	 */
	public transient ShopListGettingReservationLogic shopListGettingReservationLogic;
	/**
	 * 会員情報取得ロジック
	 */
	public transient MemberInfoGettingLogic memberInfoGettingLogic;
	/**
	 * コースチケット一覧取得ロジック
	 */
	public transient CourseTicketsListGettingLogic courseTicketsListGettingLogic;
	/**
	 * 予約可能開始一覧取得ロジック
	 */
	public transient ReservableListGettingLogic reservableListGettingLogic;
	/**
	 * 予約情報更新ロジック
	 */
	public transient ReservationUpdatingLogic reservationUpdatingLogic;
	/**
	 * ニュースフィード・シリーズ漫画一覧取得ロジック
	 */
	public transient NewsFeedSeriesCartoonListGettingLogic newsFeedSeriesCartoonListGettingLogic;
	/**
	 * 会員ログインロジック
	 */
	public transient MemberLoginLogic memberLoginLogic;
	/**
	 * 街角フォトギャラリー一覧取得
	 */
	public transient StreetCornerPhotoGalleryListGettingLogic streetCornerPhotoGalleryListGettingLogic;

	/*----------------------------------------------*/
	/* メソッド 									*/
	/*----------------------------------------------*/
	public Class<Hmms08402Page> prerender() throws Exception {
		String response = null;
		ResponseCreatorLogic responseCreaterLogic = null;
		try {

			//メソッドID取得
			String methodId = this.request.getParameter(ResponseCreatorLogic.PARAM_ITEM_M);

			responseCreaterLogic = getResponseClass(methodId);
			response = responseCreaterLogic.getResponse(this.request);

		} catch (AppVersionException e) {
			//強制アップデート例外が発生した場合result_cd=5、message="強制アップデート対象です。" 結果=空のレスポンスを返す
			responseCreaterLogic = createErrResponseLogic(ResponseCreatorLogic.RESULT_CODE_FORCE_UPD,
					ResponseCreatorLogic.MESSAGE_NG_FORCE_UPD, ResponseCreatorLogic.RESULT_BLANK);
			response = responseCreaterLogic.getResponse(this.request);

			//エラーログを出力する。
			logger.error(this.getParameterLog(), e);

		} catch (Exception e) {
			//例外が発生した場合result_cd=4、message="システムエラーです" 結果=空のレスポンスを返す
			responseCreaterLogic = createErrResponseLogic(ResponseCreatorLogic.RESULT_CODE_SYSTEM_ERR,
					ResponseCreatorLogic.MESSAGE_NG_SYSTEM, ResponseCreatorLogic.RESULT_BLANK);
			response = responseCreaterLogic.getResponse(this.request);

			//エラーログを出力する。
			logger.error(this.getParameterLog(), e);

		} finally {

			//処理結果出力
			this.responseWrite(response);

			// レスポンス出力が完了したことを通知する。
			this.responseComplete();

		}

		return null;
	}

	private ResponseCreatorLogic getResponseClass(String methodId) {
		ResponseCreatorLogic responseCreaterLogic;
		if (GrStr.isBlank(methodId)) {
			//メソッドIDがnullの場合result_cd=2、message="リクエストパラメータが不正です。" 結果=空のレスポンスを返す
			responseCreaterLogic = createErrResponseLogic(ResponseCreatorLogic.RESULT_CODE_AUTH_ERR,
					ResponseCreatorLogic.MESSAGE_NG_RIQPARA, ResponseCreatorLogic.RESULT_BLANK);
		}

		if (methodId.equals(METHOD_ID_VCK)) {
			//バージョン情報確認
			VerInfoConfirmationLogic versionInfoConfirmationLogic = verInfoConfirmationLogic;
			versionInfoConfirmationLogic.setBaseVerParaCd(VerInfoConfirmationLogic.PARAMCD_BASE_VER_RESERVATION);
			responseCreaterLogic = versionInfoConfirmationLogic;
		} else if (methodId.equals(METHOD_ID_SLI)) {
			//店舗一覧取得
			responseCreaterLogic = shopListGettingReservationLogic;
		} else if (methodId.equals(METHOD_ID_CIF)) {
			//会員情報取得
			responseCreaterLogic = memberInfoGettingLogic;
		} else if (methodId.equals(METHOD_ID_OLI)) {
			//コースチケット一覧取得
			responseCreaterLogic = courseTicketsListGettingLogic;
		} else if (methodId.equals(METHOD_ID_TLI)) {
			//予約可能開始一覧取得
			responseCreaterLogic = reservableListGettingLogic;
		} else if (methodId.equals(METHOD_ID_REN)) {
			//予約情報更新
			responseCreaterLogic = reservationUpdatingLogic;
		} else if (methodId.equals(METHOD_ID_NIL)) {
			//ニュースフィード・シリーズ漫画一覧取得
			responseCreaterLogic = newsFeedSeriesCartoonListGettingLogic;
		} else if (methodId.equals(METHOD_ID_CLI)) {
			//会員ログイン
			responseCreaterLogic = memberLoginLogic;
		} else if (methodId.equals(METHOD_ID_GLI)) {
			//街角フォトギャラリー一覧取得
			responseCreaterLogic = streetCornerPhotoGalleryListGettingLogic;
		} else {
			//メソッドIDが不正の場合result_cd=2、message="リクエストパラメータが不正です。" 結果=空のレスポンスを返す
			responseCreaterLogic = createErrResponseLogic(ResponseCreatorLogic.RESULT_CODE_AUTH_ERR,
					ResponseCreatorLogic.MESSAGE_NG_RIQPARA, ResponseCreatorLogic.RESULT_BLANK);
		}
		return responseCreaterLogic;
	}
}
