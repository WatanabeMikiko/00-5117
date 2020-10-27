package jp.co.groony.hm.web.hmms.hmms084;

import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * リンクス向け社内SNSアプリページ
 * @author sekihara
 */
public class Hmms08401Page extends Hmms084Page {
	/*----------------------------------------------*/
	/* 変数		    								*/
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08401Page.class);
	/**
	 * メソッドID　uli
	 */
	protected static final String METHOD_ID_ULI = "uli";
	/**
	 * メソッドID　uif
	 */
	protected static final String METHOD_ID_UIF = "uif";
	/**
	 * メソッドID　dli
	 */
	protected static final String METHOD_ID_DLI = "dli";
	/**
	 * メソッドID　den
	 */
	protected static final String METHOD_ID_DEN = "den";
	/**
	 * メソッドID　sif
	 */
	protected static final String METHOD_ID_SIF = "sif";
	/**
	 * メソッドID　pli
	 */
	protected static final String METHOD_ID_PLI = "pli";
	/**
	 * メソッドID　pen
	 */
	protected static final String METHOD_ID_PEN = "pen";
	/**
	 * メソッドID　men
	 */
	protected static final String METHOD_ID_MEN = "men";
	/**
	 * メソッドID　mli
	 */
	protected static final String METHOD_ID_MLI = "mli";
	/**
	 * メソッドID　fen
	 */
	protected static final String METHOD_ID_FEN = "fen";
	/**
	 * メソッドID　fif
	 */
	protected static final String METHOD_ID_FIF = "fif";
	/**
	 * メソッドID　uen
	 */
	protected static final String METHOD_ID_UEN = "uen";
	/**
	 * メソッドID　eli
	 */
	protected static final String METHOD_ID_ELI = "eli";
	/**
	 * メソッドID　rif
	 */
	protected static final String METHOD_ID_RIF = "rif";
	/**
	 * メソッドID　iup
	 */
	protected static final String METHOD_ID_IUP = "iup";
	/**
	 * メソッドID　gen
	 */
	protected static final String METHOD_ID_GEN = "gen";
	/**
	 * メソッドID　gen
	 */
	protected static final String METHOD_ID_KLI = "kli";

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * メンバーログイン更新ロジック
	 */
	public transient UserLoginLogic userLoginLogic;
	/**
	 * ユーザ情報取得ロジック
	 */
	public transient UserInfoGettingLogic userInfoGettingLogic;
	/**
	 *  夢リスト取得ロジック
	 */
	public transient DreamListGettingLogic dreamListGettingLogic;
	/**
	 * 夢リスト更新ロジック
	 */
	public transient DreamListUpdatingLogic dreamListUpdatingLogic;
	/**
	 * 店舗一覧取得ロジック(SNS用)
	 */
	public transient ShopListGettingSNSLogic shopListGettingSNSLogic;
	/**
	 * 店舗情報取得ロジック
	 */
	public transient ShopInfoGettingLogic shopInfoGettingLogic;
	/**
	 * プレスリリース・RINXフィード一覧取得ロジック
	 */
	public transient PressReleaseGettingLogic pressReleaseGettingLogic;
	/**
	 * プレスリリース・RINXフィード情報更新ロジック
	 */
	public transient PressReleaseUpdatingLogic pressReleaseUpdatingLogic;
	/**
	 * メモリーズ情報更新ロジック
	 */
	public transient MemoriesUpdatingLogic memoriesUpdatingLogic;
	/**
	 * メモリーズ情報一覧取得ロジック
	 */
	public transient MemoriesGettingLogic memoriesGettingLogic;
	/**
	 * お気に入り情報更新
	 */
	public transient FavoriteInfoUpdatingLogic favoriteInfoUpdatingLogic;
	/**
	 * お気に入り情報取得
	 */
	public transient FavoriteInfoGettingLogic favoriteInfoGettingLogic;
	/**
	 * ユーザ情報更新
	 */
	public transient UserInfoUpdatingLogic userInfoUpdatingLogic;
	/**
	 * イベント一覧取得
	 */
	public transient EventListGettingLogic eventListGettingLogic;
	/**
	 * ランキング取得
	 */
	public transient RankingGettingLogic rankingGettingLogic;
	/**
	 * ファイルアップロード
	 */
	public transient FileUploadLogic fileUploadLogic;
	/**
	 * 今月の目標更新
	 */
	public transient GoalMonthUpdatingLogic goalMonthUpdatingLogic;
	/**
	 * 幹部一覧取得
	 */
	public transient LeadersGettingLogic leadersGettingLogic;


	/*----------------------------------------------*/
	/* メソッド 									*/
	/*----------------------------------------------*/
	public Class<Hmms08401Page> prerender() throws Exception {
		String response = null;
		ResponseCreatorLogic responseCreaterLogic = null;
		try {

			// リクエストデータ解析
			analyzeRequest();

			//メソッドID取得
			String methodId = (String) (
					null == this.request.getParameter(ResponseCreatorLogic.PARAM_ITEM_M) ?
					this.request.getAttribute(ResponseCreatorLogic.PARAM_ITEM_M) :
					this.request.getParameter(ResponseCreatorLogic.PARAM_ITEM_M));

			// 処理クラス取得
			responseCreaterLogic = getResponseClass(methodId);

			// レスポンス文字列取得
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

	/**
	 * 処理クラス取得
	 * @param methodId
	 * @return
	 */
	private ResponseCreatorLogic getResponseClass(String methodId) {
		ResponseCreatorLogic responseCreaterLogic;
		if (GrStr.isBlank(methodId)) {
			responseCreaterLogic = createErrResponseLogic(ResponseCreatorLogic.RESULT_CODE_AUTH_ERR,
					ResponseCreatorLogic.MESSAGE_NG_RIQPARA, ResponseCreatorLogic.RESULT_BLANK);
		}

		if (methodId.equals(METHOD_ID_ULI)) {
			// メンバーログインデータ作成
			responseCreaterLogic = userLoginLogic;
		} else if (methodId.equals(METHOD_ID_VCK)) {
			//バージョン情報確認
			VerInfoConfirmationLogic versionInfoConfirmationLogic = verInfoConfirmationLogic;
			versionInfoConfirmationLogic.setBaseVerParaCd(VerInfoConfirmationLogic.PARAMCD_BASE_VER_SNS);
			responseCreaterLogic = versionInfoConfirmationLogic;

		} else if (methodId.equals(METHOD_ID_UIF)) {
			//ユーザ情報取得
			responseCreaterLogic = userInfoGettingLogic;
		} else if (methodId.equals(METHOD_ID_DLI)) {
			//夢リスト取得
			responseCreaterLogic = dreamListGettingLogic;
		} else if (methodId.equals(METHOD_ID_DEN)) {
			//夢リスト情報更新
			responseCreaterLogic = dreamListUpdatingLogic;
		} else if (methodId.equals(METHOD_ID_SLI)) {
			//店舗一覧取得
			responseCreaterLogic = shopListGettingSNSLogic;
		} else if (methodId.equals(METHOD_ID_SIF)) {
			//店舗情報取得
			responseCreaterLogic = shopInfoGettingLogic;
		} else if (methodId.equals(METHOD_ID_PLI)) {
			//プレスリリース・RINXフィード一覧取得
			responseCreaterLogic = pressReleaseGettingLogic;
		} else if (methodId.equals(METHOD_ID_PEN)) {
			//プレスリリース・RINXフィード情報更新
			responseCreaterLogic = pressReleaseUpdatingLogic;
		} else if (methodId.equals(METHOD_ID_MEN)) {
			//メモリーズ情報更新
			responseCreaterLogic = memoriesUpdatingLogic;
		} else if (methodId.equals(METHOD_ID_MLI)) {
			//メモリーズ情報取得
			responseCreaterLogic = memoriesGettingLogic;
		} else if (methodId.equals(METHOD_ID_FEN)) {
			//お気に入り情報更新
			responseCreaterLogic = favoriteInfoUpdatingLogic;
		} else if (methodId.equals(METHOD_ID_FIF)) {
			//お気に入り取得
			responseCreaterLogic = favoriteInfoGettingLogic;
		} else if (methodId.equals(METHOD_ID_UEN)) {
			//ユーザ情報更新
			responseCreaterLogic = userInfoUpdatingLogic;
		} else if (methodId.equals(METHOD_ID_ELI)) {
			//イベント一覧取得
			responseCreaterLogic = eventListGettingLogic;
		} else if (methodId.equals(METHOD_ID_RIF)) {
			//ランキング取得
			responseCreaterLogic = rankingGettingLogic;
		} else if (methodId.equals(METHOD_ID_IUP)) {
			//ファイルアップロード
			responseCreaterLogic = fileUploadLogic;
		} else if (methodId.equals(METHOD_ID_GEN)) {
			//今月の目標
			responseCreaterLogic = goalMonthUpdatingLogic;
		} else if (methodId.equals(METHOD_ID_KLI)) {
			//幹部一覧取得
			responseCreaterLogic = leadersGettingLogic;
		} else {
			//メソッドIDが不正の場合result_cd=2、message="リクエストパラメータが不正です。" 結果=空のレスポンスを返す
			responseCreaterLogic = createErrResponseLogic(ResponseCreatorLogic.RESULT_CODE_AUTH_ERR,
					ResponseCreatorLogic.MESSAGE_NG_RIQPARA, ResponseCreatorLogic.RESULT_BLANK);
		}
		return responseCreaterLogic;
	}



}
