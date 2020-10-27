/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * ラインアップ機能制限インターセプター
 */
package jp.co.groony.hm.interceptor;

import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.aopalliance.intercept.MethodInvocation;
import org.seasar.framework.aop.interceptors.AbstractInterceptor;

import jp.co.groony.hm.dao.AppFunctionCtrlDao;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.AppFunctionCtrlDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01000Page;
import jp.co.groony.util.GrFile;

/**
 * @author abe
 *
 */
public class HmmlLineupControlInterceptor extends AbstractInterceptor {

	/*----------------------------------------------*/
	/* 定数		    								*/
	/*----------------------------------------------*/
	/**
	 * シリアル・バージョンID
	 */
	private static final long serialVersionUID = 4340285302461619918L;

	/**
	 * 機能コード。汎用マスタ（"0000000099"）を参照
	 *    hanyou_mastテーブルの「ホームページ連動予約」汎用マスタ("0000000099";"9")
	 */
	private static final String APP_FUNCTION_CD = "9";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 予約ページ設定
	 */
	public ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * 有効機能 Dao
	 */
	public AppFunctionCtrlDao appFunctionCtrlDao;

	/**
	 * 販促ユーザTBL DAO
	 */
	public KokyakuLoginDao kokyakuLoginDao;

	/**
	 * HttpServletRequest
	 */
	public HttpServletRequest request;

	/*----------------------------------------------*/
	/* メソッド 									*/
	/*----------------------------------------------*/
	/**
	 * invoke 実装
	 * ラインアップ機能制限インターセプター
	 * (非 Javadoc)
	 * @see org.aopalliance.intercept.MethodInterceptor#invoke(org.aopalliance.intercept.MethodInvocation)
	 */
	public Object invoke(MethodInvocation invocation) throws Throwable {

		//LMアプリの場合、処理を行わない。
		if(this.isLiveMembersApp()) {
			// チェーン内の次のインターセプタへ
			return invocation.proceed();
		}

		HmmlPage hmmlPage = (HmmlPage)invocation.getThis();

		Boolean availableReservation = (Boolean) hmmlPage.availableReservation;
		// 機能が使用可能か判定
		if(null != hmmlPage.sCompanyCd && null != hmmlPage.sOfficeCd && (null == availableReservation || true != availableReservation)) {
			//  判定結果が存在しないか false の場合のみデータを取得して機能が使用可能か判定する
			if(0 >= this.reservationTextManagementDao.selectCountByKaiinPageReservationFlag(hmmlPage.sCompanyCd, hmmlPage.sOfficeCd)) {
				// TOP画面へ
				return Hmml01000Page.class;
			}
			AppFunctionCtrlDto appFunctionCtrlDto = appFunctionCtrlDao.selectById(hmmlPage.sCompanyCd, HmmlLineupControlInterceptor.APP_FUNCTION_CD);
			if(null == appFunctionCtrlDto) {
				// TOP画面へ
				return Hmml01000Page.class;
			}
			hmmlPage.availableReservation = true;
		}

		// チェーン内の次のインターセプタへ
		return invocation.proceed();
	}

	/**
	 * LiveMembersアプリか？
	 *  hmml02 hmml03ならLiveMembersアプリ
	 * @return
	 */
	private boolean isLiveMembersApp(){
		String html = GrFile.getFnameFromUrl(this.request.getServletPath());
		return Pattern.compile("^hmml0[2-3].{3,}\\.html$").matcher(html).find();
	}

}
